package unl.edu.ec.miMascotaBean;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import unl.edu.ec.miMascotaDao.ClientDAO;
import unl.edu.ec.miMascotaDao.PetDAO;
import unl.edu.ec.miMascotaModel.Client;
import unl.edu.ec.miMascotaModel.Pet;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Named
@ViewScoped
public class PetRegistrationBean implements Serializable {

    private Client client;
    private Pet pet;
    private boolean existingClientMode;
    private Client selectedExistingClient;
    private String returnTo;

    private final ClientDAO clientDAO = new ClientDAO();
    private final PetDAO petDAO = new PetDAO();

    @PostConstruct
    public void init() {
        this.client = new Client();
        this.pet = new Pet();
        this.existingClientMode = false; // Por defecto crear nuevo
    }

    // --- AGREGAR ESTE MÉTODO QUE FALTABA PARA EL MODAL ---
    public void prepareCreate() {
        this.init(); // Reinicia los objetos
        this.existingClientMode = true; // En el modal es más común buscar primero
        this.selectedExistingClient = null;
    }
    // -----------------------------------------------------

    public List<Client> completeClient(String query) {
        String queryLowerCase = query.toLowerCase();
        return clientDAO.findAll().stream()
                .filter(c -> (c.getFirstName() + " " + c.getLastName()).toLowerCase().contains(queryLowerCase) ||
                        (c.getIdentification() != null && c.getIdentification().contains(queryLowerCase)))
                .collect(Collectors.toList());
    }

    public void onClientSelect() {
        if (selectedExistingClient != null) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Cliente: " + selectedExistingClient.getFirstName()));
        }
    }

    public String saveAll() {
        try {
            Client ownerToSave;

            // 1. Determinar el Dueño
            if (existingClientMode) {
                if (selectedExistingClient == null) {
                    FacesContext.getCurrentInstance().addMessage(null,
                            new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Debe buscar y seleccionar un dueño."));
                    return null;
                }
                ownerToSave = selectedExistingClient;
            } else {
                // Crear nuevo dueño
                this.client.setId(UUID.randomUUID().toString());
                clientDAO.save(this.client);
                ownerToSave = this.client;
            }

            // 2. Configurar la Mascota
            this.pet.setId(UUID.randomUUID().toString());

            // --- CORRECCIÓN CRÍTICA AQUÍ ---
            // Debes setear AMBOS: el ID para la base de datos y el Objeto para que se vea en memoria
            this.pet.setOwnerId(ownerToSave.getId());
            this.pet.setOwner(ownerToSave); // <--- ESTO FALTABA PARA QUE SE VEA EN LA TABLA
            // -------------------------------

            petDAO.save(this.pet);

            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Éxito", "Mascota guardada correctamente."));

            // Limpieza para el modal (si se queda en la misma página)
            if (returnTo == null) {
                // Si estamos en el modal, no navegamos, solo limpiamos
                prepareCreate();
                return null;
            }

            // Redirección (si venimos de página completa)
            if ("dashboard".equals(returnTo)) {
                return "/index.xhtml?faces-redirect=true";
            }
            return "/pets/list.xhtml?faces-redirect=true";

        } catch (Exception e) {
            e.printStackTrace(); // Mira la consola para ver errores reales
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Fallo al guardar: " + e.getMessage()));
            return null;
        }
    }

    // Getters y Setters
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    public Pet getPet() { return pet; }
    public void setPet(Pet pet) { this.pet = pet; }
    public boolean isExistingClientMode() { return existingClientMode; }
    public void setExistingClientMode(boolean existingClientMode) { this.existingClientMode = existingClientMode; }
    public Client getSelectedExistingClient() { return selectedExistingClient; }
    public void setSelectedExistingClient(Client selectedExistingClient) { this.selectedExistingClient = selectedExistingClient; }
    public String getReturnTo() { return returnTo; }
    public void setReturnTo(String returnTo) { this.returnTo = returnTo; }
}