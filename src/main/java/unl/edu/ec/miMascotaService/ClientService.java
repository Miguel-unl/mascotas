package unl.edu.ec.miMascotaService;

import unl.edu.ec.miMascotaDao.ClientDAO;
import unl.edu.ec.miMascotaDao.PetDAO;
import unl.edu.ec.miMascotaModel.Client;
import unl.edu.ec.miMascotaModel.Pet;

import java.util.List;
import java.util.Optional;
import java.util.UUID; // Importante

public class ClientService {

    private final ClientDAO clientDAO = new ClientDAO();
    private final PetDAO petDAO = new PetDAO();

    public void createClient(Client client) throws Exception {
        // 1. Validar que la cédula no sea nula o vacía
        if (client.getIdentification() == null || client.getIdentification().trim().isEmpty()) {
            throw new Exception("La cédula es obligatoria.");
        }

        // 2. Regla de Negocio: No puede haber dos clientes con la misma cédula
        Optional<Client> existing = clientDAO.findByIdentification(client.getIdentification());

        // Si existe alguien con esa cédula Y NO es el mismo cliente que estamos editando
        if (existing.isPresent() && !existing.get().getId().equals(client.getId())) {
            throw new Exception("Ya existe un cliente con la cédula " + client.getIdentification());
        }

        // 3. Generar ID si es nuevo (IMPORTANTE)
        if (client.getId() == null || client.getId().isEmpty()) {
            client.setId(UUID.randomUUID().toString());
        }

        clientDAO.save(client);
    }

    public List<Client> getAllClients() {
        return clientDAO.findAll();
    }


    // --- CLIENTES ---

    public Client getClientById(String id) throws Exception {
        return clientDAO.findById(id).orElseThrow(() -> new Exception("Cliente no encontrado"));
    }

    // --- MASCOTAS ---

    public Pet getPetById(String petId) throws Exception {
        return petDAO.findById(petId).orElseThrow(() -> new Exception("Mascota no encontrada"));
    }

    public List<Client> searchClients(String query) {
        String q = query.toLowerCase();
        return getAllClients().stream()
                .filter(c -> (c.getFirstName() + " " + c.getLastName()).toLowerCase().contains(q)
                        || c.getId().contains(q))
                .toList(); // O .collect(Collectors.toList()) si usas Java antiguo
    }
}