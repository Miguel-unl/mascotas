package unl.edu.ec.miMascotaBean;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import unl.edu.ec.miMascotaModel.Client;
import unl.edu.ec.miMascotaModel.Pet;
import unl.edu.ec.miMascotaService.ClientService;
import unl.edu.ec.miMascotaService.PetService;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class PetBean implements Serializable {

    private final PetService petService = new PetService();
    private final ClientService clientService = new ClientService();

    private String ownerId; // Vendrá por URL param
    private Client owner;
    private List<Pet> pets;
    private Pet currentPet = new Pet();

    // Método que se ejecuta al cargar la página
    public void onLoad() {
        if (ownerId != null && !ownerId.isEmpty()) {
            // Caso A: Filtrar por Dueño (Vengo desde Clientes)
            try {
                this.owner = clientService.getClientById(ownerId);
                this.pets = petService.getPetsByOwner(ownerId);
                // Preparamos la mascota nueva con el dueño ya seteado
                this.currentPet = new Pet();
                this.currentPet.setOwnerId(ownerId);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            // Caso B: Mostrar TODAS las mascotas (Entré directo al menú)
            // Necesitas agregar este método en tu PetService: return petDAO.findAll();
            this.pets = petService.getAllPets();
            this.owner = null;
        }
    }

    // Y un pequeño ajuste en el Save para asegurar que no pierda el dueño si estamos en modo filtro
    public void save() {
        try {
            if(ownerId != null) {
                currentPet.setOwnerId(ownerId);
            }
            petService.savePet(currentPet);

            // Recargar la lista correcta
            onLoad();

            // Resetear
            this.currentPet = new Pet();
            if(ownerId != null) this.currentPet.setOwnerId(ownerId);

            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Guardado exitoso"));
        } catch (Exception e) {
            // manejo error
        }
    }

    public void delete(String id) {
        try {
            petService.deletePet(id);
            this.pets = petService.getPetsByOwner(ownerId);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Getters y Setters
    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }
    public Client getOwner() { return owner; }
    public List<Pet> getPets() { return pets; }
    public Pet getCurrentPet() { return currentPet; }
    public void setCurrentPet(Pet currentPet) { this.currentPet = currentPet; }
}
