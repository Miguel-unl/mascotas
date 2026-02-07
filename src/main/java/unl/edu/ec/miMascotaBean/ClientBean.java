package unl.edu.ec.miMascotaBean;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import unl.edu.ec.miMascotaModel.Client;
import unl.edu.ec.miMascotaService.ClientService;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class ClientBean implements Serializable {

    private final ClientService clientService = new ClientService();

    private List<Client> clients;
    private Client currentClient; // Para el formulario (crear/editar)

    @PostConstruct
    public void init() {
        this.clients = clientService.getAllClients();
        this.currentClient = new Client(); // Inicializar vacío
    }

    // Preparar para crear uno nuevo (limpiar formulario)
    public void prepareCreate() {
        this.currentClient = new Client();
    }

    // Preparar para editar (cargar datos al hacer clic en tabla)
    public void prepareEdit(Client client) {
        this.currentClient = client;
    }

    public void save() {
        try {
            clientService.createClient(currentClient);

            // Actualizar la lista y limpiar
            this.clients = clientService.getAllClients();
            this.currentClient = new Client();

            addMessage("Cliente guardado exitosamente");
        } catch (Exception e) {
            addMessage("Error: " + e.getMessage());
        }
    }

    // Helper para mensajes en pantalla
    private void addMessage(String summary) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Info", summary));
    }

    // Getters y Setters
    public List<Client> getClients() { return clients; }
    public Client getCurrentClient() { return currentClient; }
    public void setCurrentClient(Client currentClient) { this.currentClient = currentClient; }
}