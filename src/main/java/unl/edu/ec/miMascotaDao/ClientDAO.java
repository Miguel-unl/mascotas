package unl.edu.ec.miMascotaDao;

import com.mongodb.client.model.Filters;
import org.bson.Document;
import unl.edu.ec.miMascotaModel.Client;

import java.util.Optional;

/**
 * DAO para la entidad Client usando MongoDB.
 *
 * Mantiene la misma interfaz que la versión JSON para
 * compatibilidad con la capa de servicios existente.
 */
public class ClientDAO extends MongoAbstractDAO<Client> {

    public ClientDAO() {
        super(Client.class, "clients");
    }

    /**
     * Busca un cliente por su número de identificación/cédula.
     *
     * @param identification Número de cédula/identificación
     * @return Optional con el cliente si existe
     *//*
    public Optional<Client> findByIdentification(String identification) {
        if (identification == null || identification.trim().isEmpty()) {
            return Optional.empty();
        }

        return findAll().stream()
                .filter(c -> c.getIdentification() != null &&
                        c.getIdentification().equals(identification))
                .findFirst();
    }
*/
    /**
     * OPCIONAL: Versión optimizada usando consulta directa a MongoDB
     * (más eficiente que filtrar en memoria con findAll().stream())
     *
     * Para usar esta versión, descomenta el código y comenta el método anterior.
     */

    public Optional<Client> findByIdentification(String identification) {
        if (identification == null || identification.trim().isEmpty()) {
            return Optional.empty();
        }

        try {
            Document doc = getCollection().find(
                Filters.and(
                    Filters.eq("identification", identification),
                    Filters.ne("deleted", true)
                )
            ).first();

            if (doc != null) {
                String json = doc.toJson();
                Client client = mapper.readValue(json, Client.class);
                return Optional.of(client);
            }

        } catch (Exception e) {
            System.err.println("Error en findByIdentification: " + e.getMessage());
            e.printStackTrace();
        }

        return Optional.empty();
    }

}