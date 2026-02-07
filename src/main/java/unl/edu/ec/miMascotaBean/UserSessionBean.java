package unl.edu.ec.miMascotaBean;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import unl.edu.ec.miMascotaModel.Employee;
import unl.edu.ec.miMascotaService.AuthService;

import java.io.Serializable;

@Named // Permite usarlo en el xhtml como #{userSessionBean}
@SessionScoped // Vive mientras dure la sesión del usuario
public class UserSessionBean implements Serializable {

    private String username;
    private String password;
    private Employee currentUser;

    private final AuthService authService = new AuthService();

    // Método para Login
    public String login() {
        authService.createDefaultAdminIfNoExist();
        try {
            this.currentUser = authService.login(username, password);

            // FORMA ROBUSTA DE REDIRIGIR:
            FacesContext.getCurrentInstance().getExternalContext().redirect("index.xhtml");
            FacesContext.getCurrentInstance().responseComplete(); // Detiene el procesamiento JSF
            return null;

        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", e.getMessage()));
            return null;
        }
    }

    // Método para Logout
    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "login?faces-redirect=true";
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    // Getters y Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Employee getCurrentUser() { return currentUser; }
}