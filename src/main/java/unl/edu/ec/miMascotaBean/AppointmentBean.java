package unl.edu.ec.miMascotaBean;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import unl.edu.ec.miMascotaDao.*;
import unl.edu.ec.miMascotaModel.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Named
@ViewScoped
public class AppointmentBean implements Serializable {

    private Appointment appointment;
    private List<Appointment> appointments;

    // Variables para el formulario
    private Client selectedClient;
    private List<Pet> clientPets; // Mascotas filtradas del dueño seleccionado
    private List<Service> selectedServices; // Servicios seleccionados en el UI
    private List<Employee> employees;
    private List<Service> availableServices;

    // DAOs
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();
    private final ClientDAO clientDAO = new ClientDAO();
    private final PetDAO petDAO = new PetDAO();
    private final EmployeeDAO employeeDAO = new EmployeeDAO();
    private final ServiceDAO serviceDAO = new ServiceDAO();
    private String finalObservationInput;
    private Status statusInput; // Para cambiar estado manualmente

    // ... (init y otros métodos existentes) ...

    // --- LÓGICA PARA EDITAR (MODIFICAR) ---
    public void prepareEdit(Appointment app) {
        this.appointment = app; // Asignamos la cita actual

        // 1. Recuperar el Cliente completo para el AutoComplete
        if (app.getClientId() != null) {
            this.selectedClient = clientDAO.findById(app.getClientId()).orElse(null);

            // 2. Cargar las mascotas de ese cliente
            if (this.selectedClient != null) {
                this.clientPets = petDAO.findByOwnerId(this.selectedClient.getId());
            }
        }

        // 3. Reconstruir la lista de Servicios Seleccionados (selectedServices)
        // Comparando los IDs guardados en 'details' con los servicios disponibles
        this.selectedServices = new ArrayList<>();
        if (app.getDetails() != null) {
            for (AppointmentDetails detail : app.getDetails()) {
                // Busamos el objeto servicio real por su ID
                serviceDAO.findById(detail.getServiceId())
                        .ifPresent(service -> this.selectedServices.add(service));
            }
        }
    }

    // --- LÓGICA PARA ATENDER (FINALIZAR) ---
    public void prepareAttend(Appointment app) {
        this.appointment = app;
        this.finalObservationInput = app.getFinalObservation(); // Cargar si ya existe
        this.statusInput = app.getStatus();
    }

    public void saveAttend() {
        try {
            // Actualizamos solo lo necesario
            this.appointment.setFinalObservation(this.finalObservationInput);
            this.appointment.setStatus(this.statusInput); // FINALIZADA o CANCELADA

            appointmentDAO.save(this.appointment);

            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Estado de la cita actualizado."));

            // Refrescar lista
            this.appointments = appointmentDAO.findAll();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", e.getMessage()));
        }
    }

    // GETTERS Y SETTERS NUEVOS
    public String getFinalObservationInput() { return finalObservationInput; }
    public void setFinalObservationInput(String finalObservationInput) { this.finalObservationInput = finalObservationInput; }

    public Status getStatusInput() { return statusInput; }
    public void setStatusInput(Status statusInput) { this.statusInput = statusInput; }

    // Helper para la vista (Dropdown de Estados)
    public Status[] getStatuses() {
        return Status.values();
    }
    @PostConstruct
    public void init() {
        this.appointments = appointmentDAO.findAll();
        this.employees = employeeDAO.findAll();
        this.availableServices = serviceDAO.findAll();
        prepareCreate();
    }

    public void prepareCreate() {
        this.appointment = new Appointment();
        this.appointment.setDateTime(LocalDateTime.now());
        this.selectedClient = null;
        this.clientPets = new ArrayList<>();
        this.selectedServices = new ArrayList<>();
    }

    // LISTENER: Cuando se selecciona un Cliente en el AutoComplete
    public void onClientSelect() {
        if (selectedClient != null) {
            // Buscamos solo las mascotas de ese dueño
            this.clientPets = petDAO.findByOwnerId(selectedClient.getId());
            this.appointment.setClientId(selectedClient.getId());

            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Dueño seleccionado. Elija una mascota."));
        }
    }

    // LISTENER: Cuando se marcan/desmarcan servicios -> Recalcular Total
    public void calculateTotal() {
        double total = 0;
        if (selectedServices != null) {
            for (Service s : selectedServices) {
                total += s.getPrice();
            }
        }
        this.appointment.setTotalAmount(total);
    }

    public void save() {
        try {
            // Validaciones básicas
            if (selectedClient == null || appointment.getPetId() == null) {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Debe seleccionar Cliente y Mascota"));
                return;
            }

            // 1. Convertir Servicios seleccionados a AppointmentDetails
            List<AppointmentDetails> details = new ArrayList<>();
            for (Service s : selectedServices) {
                // Creamos el detalle con el precio actual y el nombre
                details.add(new AppointmentDetails(s, "Servicio agendado"));
            }
            this.appointment.setDetails(details);
            this.appointment.recalculateTotal(); // Asegurar total correcto

            // 2. Generar ID y Guardar
            if (this.appointment.getId() == null) {
                this.appointment.setId(UUID.randomUUID().toString());
            }

            appointmentDAO.save(this.appointment);

            // 3. Refrescar tabla y cerrar
            this.appointments = appointmentDAO.findAll();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Éxito", "Cita agendada correctamente"));

            prepareCreate(); // Limpiar formulario

        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", e.getMessage()));
        }
    }

    // Helpers para mostrar nombres en la tabla (ya que Appointment solo tiene IDs)
    public String getClientName(String clientId) {
        return clientDAO.findById(clientId).map(c -> c.getFirstName() + " " + c.getLastName()).orElse("Desconocido");
    }

    public String getPetName(String petId) {
        return petDAO.findById(petId).map(Pet::getName).orElse("Desconocido");
    }

    public String getEmployeeName(String empId) {
        return employeeDAO.findById(empId).map(e -> e.getFullName()).orElse("Sin asignar");
    }

    // Getters y Setters
    public Appointment getAppointment() { return appointment; }
    public void setAppointment(Appointment appointment) { this.appointment = appointment; }
    public List<Appointment> getAppointments() { return appointments; }

    public Client getSelectedClient() { return selectedClient; }
    public void setSelectedClient(Client selectedClient) { this.selectedClient = selectedClient; }

    public List<Pet> getClientPets() { return clientPets; }

    public List<Service> getSelectedServices() { return selectedServices; }
    public void setSelectedServices(List<Service> selectedServices) { this.selectedServices = selectedServices; }

    public List<Employee> getEmployees() { return employees; }
    public List<Service> getAvailableServices() { return availableServices; }

    // Autocompletar Cliente (reutilizado)
    public List<Client> completeClient(String query) {
        String queryLowerCase = query.toLowerCase();
        return clientDAO.findAll().stream()
                .filter(c -> (c.getFirstName() + " " + c.getLastName()).toLowerCase().contains(queryLowerCase))
                .collect(Collectors.toList());
    }
}
