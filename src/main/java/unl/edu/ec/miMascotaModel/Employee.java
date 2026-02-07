package unl.edu.ec.miMascotaModel;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Employee extends Person {
    private String username;
    private String password;
    private Role role;

    public Employee() {}

    // Getters y Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    @JsonIgnore
    public String getFullName() {
        return this.getFirstName() + " " + this.getLastName();
    }
}