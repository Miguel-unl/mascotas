package unl.edu.ec.miMascotaDao;

import unl.edu.ec.miMascotaModel.Employee;
import unl.edu.ec.miMascotaModel.Role;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * DAO para la entidad Employee usando MongoDB.
 *
 * Incluye métodos para autenticación y búsqueda por rol.
 */
public class EmployeeDAO extends MongoAbstractDAO<Employee> {

    public EmployeeDAO() {
        super(Employee.class, "employees");
    }

    /**
     * Autenticación básica por username y password.
     *
     * ⚠️  NOTA DE SEGURIDAD: En producción, las contraseñas deberían estar
     * hasheadas con BCrypt o similar, no en texto plano.
     *
     * @param username Nombre de usuario
     * @param password Contraseña en texto plano
     * @return Optional con el empleado si las credenciales son válidas
     */
    public Optional<Employee> login(String username, String password) {
        return findAll().stream()
                .filter(e -> e.getUsername() != null && e.getUsername().equals(username))
                .filter(e -> e.getPassword() != null && e.getPassword().equals(password))
                .findFirst();
    }

    /**
     * Obtiene todos los empleados con un rol específico.
     * Útil para listar veterinarios, recepcionistas, etc.
     *
     * @param role Rol a buscar (ADMIN, VETERINARIO, RECEPCIONISTA)
     * @return Lista de empleados con ese rol
     */
    public List<Employee> findByRole(Role role) {
        return findAll().stream()
                .filter(e -> e.getRole() == role)
                .collect(Collectors.toList());
    }

    /**
     * Busca un empleado por su username.
     * Útil para validaciones de registro y login.
     *
     * @param username Nombre de usuario
     * @return Optional con el empleado si existe
     */
    public Optional<Employee> findByUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return Optional.empty();
        }

        return findAll().stream()
                .filter(e -> e.getUsername() != null && e.getUsername().equals(username))
                .findFirst();
    }
}