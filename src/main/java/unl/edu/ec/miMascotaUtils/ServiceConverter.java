package unl.edu.ec.miMascotaUtils;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Named;
import unl.edu.ec.miMascotaDao.ServiceDAO;
import unl.edu.ec.miMascotaModel.Service;

@Named
@FacesConverter(value = "serviceConverter", managed = true)
public class ServiceConverter implements Converter<Service> {
    private final ServiceDAO serviceDAO = new ServiceDAO();

    @Override
    public Service getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isEmpty()) return null;
        return serviceDAO.findById(value).orElse(null);
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Service object) {
        return (object != null) ? object.getId() : null;
    }
}