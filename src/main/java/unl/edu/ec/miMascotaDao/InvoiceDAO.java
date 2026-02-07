package unl.edu.ec.miMascotaDao;

import unl.edu.ec.miMascotaModel.Invoice;

/**
 * DAO para la entidad Invoice usando MongoDB.
 *
 * Clase simple que hereda todas las operaciones CRUD
 * del MongoAbstractDAO sin métodos adicionales.
 */
public class InvoiceDAO extends MongoAbstractDAO<Invoice> {

    public InvoiceDAO() {
        super(Invoice.class, "invoices");
    }

    // No requiere métodos adicionales por ahora.
    // Todas las operaciones CRUD se heredan de MongoAbstractDAO:
    // - findAll()
    // - findById(String id)
    // - save(Invoice invoice)
    // - delete(String id)
}