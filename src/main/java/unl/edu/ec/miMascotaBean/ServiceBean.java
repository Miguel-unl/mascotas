package unl.edu.ec.miMascotaBean;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import unl.edu.ec.miMascotaDao.ServiceDAO;
import unl.edu.ec.miMascotaModel.Service;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

@Named
@ViewScoped
public class ServiceBean implements Serializable {

    private List<Service> services;
    private Service currentService;
    private final ServiceDAO serviceDAO = new ServiceDAO();

    @PostConstruct
    public void init() {
        this.services = serviceDAO.findAll();
    }

    public void prepareCreate() {
        this.currentService = new Service();
        this.currentService.setId(UUID.randomUUID().toString());
    }

    public void save() {
        serviceDAO.save(currentService);
        this.services = serviceDAO.findAll();
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage("Servicio guardado correctamente"));
        // El diálogo se cierra con PrimeFaces en el XHTML
    }

    public void delete() {
        serviceDAO.delete(currentService.getId());
        this.services = serviceDAO.findAll();
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage("Servicio eliminado"));
    }

    // Getters y Setters
    public List<Service> getServices() { return services; }
    public Service getCurrentService() { return currentService; }
    public void setCurrentService(Service currentService) { this.currentService = currentService; }
}