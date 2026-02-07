package unl.edu.ec.miMascotaBean;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import unl.edu.ec.miMascotaDao.PetDAO;
import unl.edu.ec.miMascotaModel.Pet;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class PetListBean implements Serializable {

    private List<Pet> pets;
    private final PetDAO petDAO = new PetDAO();

    @PostConstruct
    public void init() {
        // Carga las mascotas y ejecuta la lógica de "unión" con dueños
        this.pets = petDAO.findAll();
    }

    // Método para refrescar la lista después de guardar en el modal
    public void refresh() {
        this.pets = petDAO.findAll();
    }

    public List<Pet> getPets() {
        return pets;
    }
}