package unl.edu.ec.miMascotaBean;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import unl.edu.ec.miMascotaDao.EmployeeDAO;
import unl.edu.ec.miMascotaModel.*;
import unl.edu.ec.miMascotaService.AppointmentService;
import unl.edu.ec.miMascotaService.PetService;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@ViewScoped
public class AppointmentCreateBean implements Serializable {

    private final AppointmentService appService = new AppointmentService();
    private final PetService petService = new PetService();
    private final EmployeeDAO employeeDAO = new EmployeeDAO(); // Acceso directo para listar vets

    // Datos de la Cita
    private Appointment appointment;
    private String petId; // Parametro URL
    private Pet selectedPet;

    // Listas para la UI
    private List<Service> availableServices;
    private List<Service> selectedServices; // Selección múltiple
    private List<Employee> veterinarians;

    @PostConstruct
    public void init() {
        this.appointment = new Appointment();
        this.availableServices = appService.getAllServices();
        this.veterinarians = employeeDAO.findByRole(Role.VETERINARIO);
        this.selectedServices = new ArrayList<>();
    }

    // Se ejecuta al cargar la página (metadata)
    public void onLoad() {
        if (petId != null && !petId.isEmpty()) {
            try {
                this.selectedPet = petService.getPetById(petId);
                // Asignamos la mascota a la cita
                this.appointment.setPetId(selectedPet.getId());
                this.appointment.setClientId(selectedPet.getOwnerId());
            } catch (Exception e) {
                addMessage(FacesMessage.SEVERITY_ERROR, "Error", "Mascota no encontrada");
            }
        }
    }

    public String save() {
        try {
            // 1. Validaciones
            if (selectedPet == null) {
                addMessage(FacesMessage.SEVERITY_ERROR, "Error", "Debe seleccionar una mascota.");
                return null;
            }
            if (selectedServices == null || selectedServices.isEmpty()) {
                addMessage(FacesMessage.SEVERITY_ERROR, "Error", "Debe seleccionar al menos un servicio.");
                return null;
            }

            // 2. Convertir Servicios seleccionados a Detalles de Cita
            for (Service s : selectedServices) {
                AppointmentDetails detail = new AppointmentDetails(s, ""); // Observación vacía inicial
                appointment.addDetail(detail);
            }

            // 3. Guardar
            appService.scheduleAppointment(appointment);

            // 4. Redirigir al historial de esa mascota
            return "/appointments/history.xhtml?faces-redirect=true&petId=" + selectedPet.getId();

        } catch (Exception e) {
            addMessage(FacesMessage.SEVERITY_ERROR, "Error", e.getMessage());
            return null;
        }
    }

    // Método para autocompletar mascota (si no vinimos redirigidos)
    public List<Pet> completePet(String query) {
        // Nota: Idealmente deberías tener un método searchPets en PetService
        // Aquí simulamos un filtro simple en memoria por nombre
        String q = query.toLowerCase();
        return petService.getAllPets().stream()
                .filter(p -> p.getName().toLowerCase().contains(q))
                .toList();
    }

    // Listener para cuando seleccionan mascota en el autocomplete
    public void onPetSelect() {
        if (selectedPet != null) {
            this.appointment.setPetId(selectedPet.getId());
            this.appointment.setClientId(selectedPet.getOwnerId());
        }
    }

    private void addMessage(FacesMessage.Severity severity, String summary, String detail) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, summary, detail));
    }

    // Getters y Setters
    public Appointment getAppointment() { return appointment; }
    public String getPetId() { return petId; }
    public void setPetId(String petId) { this.petId = petId; }
    public Pet getSelectedPet() { return selectedPet; }
    public void setSelectedPet(Pet selectedPet) { this.selectedPet = selectedPet; }
    public List<Service> getAvailableServices() { return availableServices; }
    public List<Service> getSelectedServices() { return selectedServices; }
    public void setSelectedServices(List<Service> selectedServices) { this.selectedServices = selectedServices; }
    public List<Employee> getVeterinarians() { return veterinarians; }
}