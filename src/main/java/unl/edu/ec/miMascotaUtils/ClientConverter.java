package unl.edu.ec.miMascotaUtils;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Named;
import unl.edu.ec.miMascotaDao.ClientDAO;
import unl.edu.ec.miMascotaModel.Client;

@Named
@FacesConverter(value = "clientConverter", managed = true)
public class ClientConverter implements Converter<Client> {

    // Instanciamos DAO directamente (simple) o usamos @Inject si configuras CDI completo
    private final ClientDAO clientDAO = new ClientDAO();

    @Override
    public Client getAsObject(FacesContext context, UIComponent component, String value) {
        if (value != null && value.trim().length() > 0) {
            try {
                // Buscamos el cliente por ID en la lista JSON
                return clientDAO.findAll().stream()
                        .filter(c -> c.getId().equals(value))
                        .findFirst()
                        .orElse(null);
            } catch (Exception e) {
                return null;
            }
        }
        return null;
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Client object) {
        if (object != null) {
            return String.valueOf(object.getId());
        }
        return null;
    }
}