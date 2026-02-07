package unl.edu.ec.miMascotaUtils;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Named;
import unl.edu.ec.miMascotaModel.Pet;
import unl.edu.ec.miMascotaService.PetService;

@Named
@FacesConverter(value = "petConverter", managed = true)
public class PetConverter implements Converter<Pet> {
    private final PetService petService = new PetService();

    @Override
    public Pet getAsObject(FacesContext context, UIComponent component, String value) {
        if (value != null && !value.isEmpty()) {
            try {
                return petService.getPetById(value);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return null;
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Pet pet) {
        return (pet != null) ? pet.getId() : null;
    }
}