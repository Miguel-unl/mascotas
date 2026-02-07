package unl.edu.ec.miMascotaService;

import unl.edu.ec.miMascotaDao.EmployeeDAO;
import unl.edu.ec.miMascotaModel.Employee;
import unl.edu.ec.miMascotaModel.Role;

import java.util.Optional;

public class AuthService {

    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    public Employee login(String username, String password) throws Exception {
        Optional<Employee> userOpt = employeeDAO.findByUsername(username);

        if (userOpt.isEmpty()) {
            throw new Exception("El usuario no existe.");
        }

        Employee user = userOpt.get();

        // NOTA: En un sistema real, aquí compararías Hashes (BCrypt), no texto plano.
        if (!user.getPassword().equals(password)) {
            throw new Exception("Contraseña incorrecta.");
        }

        return user;
    }

    // Método auxiliar para crear un admin por defecto si no existe nadie (Seed)
    public void createDefaultAdminIfNoExist() {
        // Buscamos si ya existe alguien con username 'admin'
        if (employeeDAO.findByUsername("admin").isEmpty()) {
            Employee admin = new Employee();
            admin.setFirstName("Administrador");
            admin.setLastName("Sistema");
            admin.setUsername("admin");
            admin.setPassword("admin123"); // Contraseña por defecto
            admin.setRole(Role.ADMIN);
            admin.setIdentification("9999999999");

            // Guardamos usando el DAO
            employeeDAO.save(admin);
            System.out.println("--- USUARIO ADMIN CREADO: admin / admin123 ---");
        }
    }
}
