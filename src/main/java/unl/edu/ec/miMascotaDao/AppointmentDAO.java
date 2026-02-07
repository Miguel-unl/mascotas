package unl.edu.ec.miMascotaDao;

import unl.edu.ec.miMascotaModel.*;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * DAO para la entidad Appointment usando MongoDB.
 *
 * Mantiene la lógica compleja de "hidratación" para poblar:
 * - Pet completo (con su Owner dentro)
 * - Client completo
 * - Employee (si está asignado)
 */
public class AppointmentDAO extends MongoAbstractDAO<Appointment> {

    public AppointmentDAO() {
        super(Appointment.class, "appointments");
    }

    /**
     * Obtiene todas las citas e "hidrata" todos los datos relacionados.
     *
     * Esto permite acceder a:
     * - app.getPet().getName()
     * - app.getPet().getOwner().getFirstName()
     * - app.getClient().getFirstName()
     *
     * @return Lista de citas completamente hidratadas
     */
    @Override
    public List<Appointment> findAll() {
        // 1. Obtener citas crudas de MongoDB
        List<Appointment> appointments = super.findAll();

        // 2. Cargar todos los clientes
        Map<String, Client> clients = new ClientDAO().findAll().stream()
                .collect(Collectors.toMap(Client::getId, Function.identity()));

        // 3. Obtener todas las mascotas (ya vienen con sus dueños hidratados)
        List<Pet> petList = new PetDAO().findAll();
        Map<String, Pet> pets = petList.stream()
                .collect(Collectors.toMap(Pet::getId, Function.identity()));

        // 4. Hidratar las citas
        for (Appointment app : appointments) {

            // A. Asignar Mascota (que ya tiene su Owner dentro)
            if (app.getPetId() != null && pets.containsKey(app.getPetId())) {
                Pet p = pets.get(app.getPetId());

                // IMPORTANTE: También necesitamos hidratar al Dueño DENTRO de la mascota
                // para que funcione #{app.pet.owner.firstName} en la vista
                if (p.getOwnerId() != null && clients.containsKey(p.getOwnerId())) {
                    p.setOwner(clients.get(p.getOwnerId()));
                }

                app.setPet(p);
            }

            // B. Asignar Cliente directo (opcional, pero útil)
            if (app.getClientId() != null && clients.containsKey(app.getClientId())) {
                app.setClient(clients.get(app.getClientId()));
            }
        }

        return appointments;
    }

    /**
     * Obtiene el historial médico de una mascota (solo citas finalizadas).
     *
     * @param petId ID de la mascota
     * @return Lista de citas finalizadas de la mascota
     */
    public List<Appointment> findHistoryByPetId(String petId) {
        return findAll().stream()
                .filter(a -> a.getPetId() != null && a.getPetId().equals(petId))
                .filter(a -> a.getStatus() == Status.FINALIZADA)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene todas las citas de una mascota (pendientes y pasadas).
     *
     * @param petId ID de la mascota
     * @return Lista de todas las citas de la mascota
     */
    public List<Appointment> findAllByPetId(String petId) {
        return findAll().stream()
                .filter(a -> a.getPetId() != null && a.getPetId().equals(petId))
                .collect(Collectors.toList());
    }

    /**
     * Obtiene todas las citas asignadas a un empleado (veterinario).
     * Útil para mostrar la agenda del día.
     *
     * @param employeeId ID del empleado/veterinario
     * @return Lista de citas del empleado
     */
    public List<Appointment> findByEmployeeId(String employeeId) {
        return findAll().stream()
                .filter(a -> a.getEmployeeId() != null && a.getEmployeeId().equals(employeeId))
                .collect(Collectors.toList());
    }
}