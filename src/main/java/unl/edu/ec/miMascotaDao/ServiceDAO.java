package unl.edu.ec.miMascotaDao;

import unl.edu.ec.miMascotaModel.Service;

/**
 * DAO para la entidad Service usando MongoDB.
 *
 * Clase simple que hereda todas las operaciones CRUD
 * del MongoAbstractDAO sin métodos adicionales.
 */
public class ServiceDAO extends MongoAbstractDAO<Service> {

    public ServiceDAO() {
        super(Service.class, "services");
    }

    // No requiere métodos adicionales por ahora.
    // Todas las operaciones CRUD se heredan de MongoAbstractDAO:
    // - findAll()
    // - findById(String id)
    // - save(Service service)
    // - delete(String id)
}