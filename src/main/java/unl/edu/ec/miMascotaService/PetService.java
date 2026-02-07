package unl.edu.ec.miMascotaService;

import unl.edu.ec.miMascotaDao.ClientDAO;
import unl.edu.ec.miMascotaDao.PetDAO;
import unl.edu.ec.miMascotaModel.Pet;

import java.util.List;

public class PetService {

    private final PetDAO petDAO = new PetDAO();
    private final ClientDAO clientDAO = new ClientDAO();

    /**
     * Crea o actualiza una mascota.
     * REGLA DE NEGOCIO: No puede existir una mascota sin dueño (ownerId).
     */
    public void savePet(Pet pet) throws Exception {
        // 1. Validar datos mínimos
        if (pet.getName() == null || pet.getName().trim().isEmpty()) {
            throw new Exception("El nombre de la mascota es obligatorio.");
        }

        // 2. Validar que tenga un dueño asignado
        if (pet.getOwnerId() == null || pet.getOwnerId().isEmpty()) {
            throw new Exception("Error crítico: La mascota no tiene un dueño asignado.");
        }

        // 3. Validar que el dueño REALMENTE exista en la base de datos
        if (clientDAO.findById(pet.getOwnerId()).isEmpty()) {
            throw new Exception("El dueño con ID " + pet.getOwnerId() + " no existe.");
        }

        // 4. Guardar
        petDAO.save(pet);
    }

    /**
     * Obtiene una mascota por su ID.
     */
    public Pet getPetById(String petId) throws Exception {
        return petDAO.findById(petId)
                .orElseThrow(() -> new Exception("Mascota no encontrada"));
    }

    /**
     * Obtiene todas las mascotas de un cliente específico.
     */
    public List<Pet> getPetsByOwner(String ownerId) {
        return petDAO.findByOwnerId(ownerId);
    }

    /**
     * Obtiene el listado completo de mascotas registradas en el sistema.
     * Usado por la vista general de gestión de mascotas.
     */
    public List<Pet> getAllPets() {
        return petDAO.findAll();
    }

    /**
     * Eliminar mascota (Soft Delete)
     */
    public void deletePet(String petId) throws Exception {
        // Podríamos agregar validaciones aquí (ej: no borrar si tiene citas pendientes)
        petDAO.delete(petId);
    }
}