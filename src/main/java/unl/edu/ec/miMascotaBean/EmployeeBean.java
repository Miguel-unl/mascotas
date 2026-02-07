package unl.edu.ec.miMascotaBean;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import unl.edu.ec.miMascotaDao.EmployeeDAO;
import unl.edu.ec.miMascotaModel.Employee;
import unl.edu.ec.miMascotaModel.Role;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class EmployeeBean implements Serializable {

    // Usamos el DAO directamente aquí porque la lógica es CRUD simple administrativa
    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    private List<Employee> employees;
    private Employee currentEmployee;

    @PostConstruct
    public void init() {
        this.employees = employeeDAO.findAll();
        this.currentEmployee = new Employee();
    }

    public void prepareCreate() {
        this.currentEmployee = new Employee();
    }

    public void prepareEdit(Employee employee) {
        this.currentEmployee = employee;
    }

    public void save() {
        try {
            // Validación básica
            if(currentEmployee.getUsername() == null || currentEmployee.getUsername().isEmpty()) {
                throw new RuntimeException("El usuario es obligatorio");
            }

            employeeDAO.save(currentEmployee);

            // Refrescar lista
            this.employees = employeeDAO.findAll();
            this.currentEmployee = new Employee(); // Limpiar

            addMessage("Empleado guardado correctamente.");
        } catch (Exception e) {
            addMessage("Error: " + e.getMessage());
        }
    }

    public void delete(String id) {
        employeeDAO.delete(id);
        this.employees = employeeDAO.findAll();
        addMessage("Empleado eliminado.");
    }

    // --- Helper para el Dropdown en XHTML ---
    public Role[] getRoles() {
        return Role.values(); // Retorna [ADMIN, VETERINARIO, RECEPCIONISTA...]
    }

    private void addMessage(String msg) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Info", msg));
    }

    // Getters y Setters
    public List<Employee> getEmployees() { return employees; }
    public Employee getCurrentEmployee() { return currentEmployee; }
    public void setCurrentEmployee(Employee currentEmployee) { this.currentEmployee = currentEmployee; }
}
