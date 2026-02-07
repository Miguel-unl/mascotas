package unl.edu.ec.miMascotaDao;

import unl.edu.ec.miMascotaModel.Client;
import unl.edu.ec.miMascotaModel.Pet;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * DAO para la entidad Pet usando MongoDB.
 *
 * Mantiene la lógica de "hidratación" de dueños (owners) para
 * poblar el objeto completo del dueño en cada mascota.
 */
public class PetDAO extends MongoAbstractDAO<Pet> {

    public PetDAO() {
        super(Pet.class, "pets");
    }

    /**
     * Obtiene todas las mascotas e "hidrata" los datos del dueño.
     *
     * Esto permite acceder a pet.getOwner().getFirstName() en las vistas
     * sin necesidad de hacer consultas adicionales.
     *
     * @return Lista de mascotas con sus dueños completos
     */
    @Override
    public List<Pet> findAll() {
        // 1. Obtener las mascotas crudas de MongoDB
        List<Pet> pets = super.findAll();

        // 2. Obtener todos los clientes para cruzar datos
        ClientDAO clientDAO = new ClientDAO();
        List<Client> clients = clientDAO.findAll();

        // 3. Crear un mapa rápido (ID -> Cliente) para eficiencia
        Map<String, Client> clientMap = clients.stream()
                .collect(Collectors.toMap(Client::getId, client -> client));

        // 4. Recorrer las mascotas y asignar su dueño real
        for (Pet pet : pets) {
            if (pet.getOwnerId() != null && clientMap.containsKey(pet.getOwnerId())) {
                pet.setOwner(clientMap.get(pet.getOwnerId()));
            }
        }

        return pets;
    }

    /**
     * Obtiene todas las mascotas de un dueño específico.
     *
     * @param ownerId ID del cliente dueño
     * @return Lista de mascotas del dueño
     */
    public List<Pet> findByOwnerId(String ownerId) {
        return findAll().stream() // Usa nuestro findAll mejorado con hidratación
                .filter(p -> p.getOwnerId() != null && p.getOwnerId().equals(ownerId))
                .collect(Collectors.toList());
    }
}