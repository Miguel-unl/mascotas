package unl.edu.ec.miMascotaTest;

import unl.edu.ec.miMascotaModel.Client;
import unl.edu.ec.miMascotaModel.Pet;
import unl.edu.ec.miMascotaService.ClientAndPetService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TestAddPetAndSavePet {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
/*
        List<Pet> petList = new ArrayList<>();
        List<Client> clientList = new ArrayList<>();

        // ====== CLIENTES DE PRUEBA ======
        Client client1 = new Client("Axel", "Lapo", "axellapo@gmail.com", "0992506887", "0707270419");
        Client client2 = new Client("Joel", "Tene", "joeltene@gmail.com", "0993616334", "1107270419");
        Client client3 = new Client("Teresa", "Rivas", "teresarivas@gmail.com", "0993306999", "1107570419");
        Client client4 = new Client("Jorge", "Noboa", "jorgenoboa@gmail.com", "0998010024", "1107570427");

        ClientAndPetService.save(client1, clientList);
        ClientAndPetService.save(client2, clientList);
        ClientAndPetService.save(client3, clientList);
        ClientAndPetService.save(client4, clientList);

        System.out.println("----- CLIENTES -----");
        for (Client c : clientList) {
            System.out.println(c);
        }

        // ====== REGISTRO DE MASCOTA ======
        System.out.println("----- REGISTRO DE MASCOTA -----");

        System.out.print("Ingrese el nombre de la mascota: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese el apellido de la mascota: ");
        String apellido = sc.nextLine();

        System.out.print("Ingrese la especie de la mascota: ");
        String especie = sc.nextLine();

        System.out.print("Ingrese la raza de la mascota: ");
        String raza = sc.nextLine();

        String discapacidad;
        do {
            System.out.print("Ingrese si su mascota tiene discapacidad (SI/NO): ");
            discapacidad = sc.nextLine();
        } while (!discapacidad.equalsIgnoreCase("SI")
                && !discapacidad.equalsIgnoreCase("NO"));

        String id;
        do {
            System.out.print("Ingrese el ID de la mascota: ");
            id = sc.nextLine();
        } while (!ClientAndPetService.validateId(id, petList));

        Pet pet = new Pet();
        pet.setNombre(nombre);
        pet.setApellido(apellido);
        pet.setEspecie(especie);
        pet.setRaza(raza);
        pet.setDiscapacidad(discapacidad);
        pet.setId(id, petList);

        if (ClientAndPetService.validatePet(pet, petList)) {
            ClientAndPetService.save(pet, petList);
            System.out.println("Mascota registrada correctamente");
        } else {
            System.out.println("No se pudo registrar la mascota");
        }

        System.out.println(petList);

        // ====== ASIGNAR MASCOTA A CLIENTE ======
        System.out.println("----- ASIGNAR MASCOTA A CLIENTE -----");

        do {
            System.out.print("Ingrese el ID de la mascota a asignar: ");
            id = sc.nextLine();
        } while (
                !ClientAndPetService.comparateId(id, petList) ||
                        !ClientAndPetService.comprobarDuenio(
                                ClientAndPetService.buscarPorId(id, petList)
                        )
        );

        System.out.println("Clientes disponibles:");
        for (Client c : clientList) {
            System.out.println(c.getNombre() + " " + c.getApellido()
                    + " - DNI: " + c.getDNI());
        }

        String dni;
        do {
            System.out.print("Ingrese el DNI del cliente: ");
            dni = sc.nextLine();
        } while (!ClientAndPetService.comparateDNI(dni, clientList));

        ClientAndPetService.aniadirMascota(
                ClientAndPetService.buscarPorId(id, petList),
                dni,
                clientList
        );

        ClientAndPetService.aniadirDuenio(
                ClientAndPetService.buscarPorDNI(dni, clientList),
                petList,
                id
        );

        // ====== RESULTADO FINAL ======
        System.out.println("----- RESULTADO FINAL -----");
        System.out.println(petList);*/
    }
}

