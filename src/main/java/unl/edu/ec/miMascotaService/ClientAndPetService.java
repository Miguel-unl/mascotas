package unl.edu.ec.miMascotaService;

import unl.edu.ec.miMascotaModel.Client;
import unl.edu.ec.miMascotaModel.Pet;

import java.util.List;

public class ClientAndPetService {
/*


    public static void save(Client client, List<Client> clientList) {
        if (!clientList.contains(client)) {
            clientList.add(client);
        }
    }

    public static void save(Pet pet, List<Pet> petList) {
        petList.add(pet);
    }



    // Valida que el ID no esté repetido
    public static boolean validateId(String id, List<Pet> petList) {
        for (Pet pet : petList) {
            if (pet.getId().equals(id)) {
                return false;
            }
        }
        return true;
    }

    // Valida que la mascota no exista
    public static boolean validatePet(Pet pet, List<Pet> petList) {
        return !petList.contains(pet);
    }



    public static Pet buscarPorId(String id, List<Pet> petList) {
        for (Pet pet : petList) {
            if (pet.getId().equals(id)) {
                return pet;
            }
        }
        return null;
    }

    public static Client buscarPorDNI(String dni, List<Client> clientList) {
        for (Client client : clientList) {
            if (client.getDNI().equals(dni)) {
                return client;
            }
        }
        return null;
    }



    public static boolean comparateId(String id, List<Pet> petList) {
        return buscarPorId(id, petList) != null;
    }

    public static boolean comparateDNI(String dni, List<Client> clientList) {
        return buscarPorDNI(dni, clientList) != null;
    }



    // Verifica si la mascota ya tiene dueño
    public static boolean comprobarDuenio(Pet pet) {
        if (pet == null) return false;
        return pet.getDuenio() == null;
    }


    // Añadir mascota al cliente
    public static void aniadirMascota(Pet pet, String dni, List<Client> clientList) {
        Client client = buscarPorDNI(dni, clientList);
        if (client != null) {
            client.getMascotas().add(pet);
        }
    }

    // Añadir dueño a la mascota
    public static void aniadirDuenio(Client client, List<Pet> petList, String id) {
        Pet pet = buscarPorId(id, petList);
        if (pet != null && pet.getDuenio() == null) {
            pet.setDuenio(client);
        }
    }


        public static boolean validateEmail(String email, List<Client> clients) {
            if (email == null || email.isBlank()) return false;
            return clients.stream()
                    .noneMatch(c -> email.equalsIgnoreCase(c.getEmail()));
        }

        public static boolean validateTelefono(String telefono, List<Client> clients) {
            if (telefono == null || telefono.isBlank()) return false;
            return clients.stream()
                    .noneMatch(c -> telefono.equals(c.getTelefono()));
        }

        public static boolean validateDNI(String dni, List<Client> clients, String id) {
            if (dni == null || dni.isBlank()) return false;
            return clients.stream()
                    .noneMatch(c -> dni.equals(c.getDNI()) && !c.getDNI().equals(id));
        }

        public static boolean validateClient(Client client) {
            return client != null
                    && client.getNombre() != null
                    && client.getEmail() != null
                    && client.getTelefono() != null
                    && client.getDNI() != null;
        }
    public static boolean comprobarLetras(String texto) {

        if (texto == null || texto.isBlank()) {
            return false;
        }

        return texto.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+");
    }*/

}

