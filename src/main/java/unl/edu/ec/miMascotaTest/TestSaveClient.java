package unl.edu.ec.miMascotaTest;

import unl.edu.ec.miMascotaModel.Client;
import unl.edu.ec.miMascotaService.ClientAndPetService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TestSaveClient {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
/*
        List<Client> clients = new ArrayList<>();

        // ================= REGISTRO CLIENTE 1 =================
        System.out.println("----- Registro de Cliente -----");

        String nombre;
        do {
            System.out.print("Ingrese el nombre: ");
            nombre = sc.nextLine();
        } while (!ClientAndPetService.comprobarLetras(nombre));

        String apellido;
        do {
            System.out.print("Ingrese el apellido: ");
            apellido = sc.nextLine();
        } while (!ClientAndPetService.comprobarLetras(apellido));

        String email;
        do {
            System.out.print("Ingrese el email: ");
            email = sc.nextLine();
        } while (!ClientAndPetService.validateEmail(email, clients));

        String telefono;
        do {
            System.out.print("Ingrese el telefono: ");
            telefono = sc.nextLine();
        } while (!ClientAndPetService.validateTelefono(telefono, clients));

        String tipo;
        do {
            System.out.print("Ingrese su tipo de identificacion (DNI/RUC/PASSPORT): ");
            tipo = sc.nextLine();
        } while (
                !tipo.equalsIgnoreCase("DNI") &&
                        !tipo.equalsIgnoreCase("RUC") &&
                        !tipo.equalsIgnoreCase("PASSPORT")
        );

        String DNI;
        do {
            System.out.print("Ingrese su documento de identificacion: ");
            DNI = sc.nextLine();
        } while (!ClientAndPetService.validateDNI(DNI, clients, tipo));

        Client client1 = new Client();
        client1.setNombre(nombre);
        client1.setApellido(apellido);
        client1.setEmail(email);
        client1.setTelefono(telefono);
        client1.setDNI(DNI);

        if (ClientAndPetService.validateClient(client1)) {
            ClientAndPetService.save(client1, clients);
            System.out.println(" Cliente registrado exitosamente");
        }

        // ================= REGISTRO CLIENTE 2 =================
        System.out.println("----- Registro de Cliente -----");

        System.out.print("Ingrese el nombre: ");
        nombre = sc.nextLine();

        System.out.print("Ingrese el apellido: ");
        apellido = sc.nextLine();

        do {
            System.out.print("Ingrese el email: ");
            email = sc.nextLine();
        } while (!ClientAndPetService.validateEmail(email, clients));

        do {
            System.out.print("Ingrese el telefono: ");
            telefono = sc.nextLine();
        } while (!ClientAndPetService.validateTelefono(telefono, clients));

        do {
            System.out.print("Ingrese su tipo de identificacion (DNI/RUC/PASSPORT): ");
            tipo = sc.nextLine();
        } while (
                !tipo.equalsIgnoreCase("DNI") &&
                        !tipo.equalsIgnoreCase("RUC") &&
                        !tipo.equalsIgnoreCase("PASSPORT")
        );

        do {
            System.out.print("Ingrese su documento de identificacion: ");
            DNI = sc.nextLine();
        } while (!ClientAndPetService.validateDNI(DNI, clients, tipo));

        Client client2 = new Client();
        client2.setNombre(nombre);
        client2.setApellido(apellido);
        client2.setEmail(email);
        client2.setTelefono(telefono);
        client2.setDNI(DNI);

        if (ClientAndPetService.validateClient(client2)) {
            ClientAndPetService.save(client2, clients);
            System.out.println("Cliente registrado exitosamente");
        }

        // ================= LISTADO FINAL =================
        System.out.println("----- CLIENTES REGISTRADOS -----");
        for (Client c : clients) {
            System.out.println(c);
        }*/
    }
}
