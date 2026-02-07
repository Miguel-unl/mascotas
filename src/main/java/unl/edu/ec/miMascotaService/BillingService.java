package unl.edu.ec.miMascotaService;

import unl.edu.ec.miMascotaDao.AppointmentDAO;
import unl.edu.ec.miMascotaDao.ClientDAO;
import unl.edu.ec.miMascotaDao.InvoiceDAO;
import unl.edu.ec.miMascotaModel.Appointment;
import unl.edu.ec.miMascotaModel.Client;
import unl.edu.ec.miMascotaModel.Invoice;
import unl.edu.ec.miMascotaModel.Status;

import java.time.LocalDate;

public class BillingService {

    private final InvoiceDAO invoiceDAO = new InvoiceDAO();
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();
    private final ClientDAO clientDAO = new ClientDAO();

    // Datos quemados de la empresa (o podrías leerlos de un CompanyDAO)
    private static final String COMPANY_RUC = "1100000000001";

    public Invoice generateInvoiceFromAppointment(String appointmentId) throws Exception {
        // 1. Obtener datos
        Appointment app = appointmentDAO.findById(appointmentId)
                .orElseThrow(() -> new Exception("Cita no encontrada"));

        Client client = clientDAO.findById(app.getClientId())
                .orElseThrow(() -> new Exception("Cliente no encontrado"));

        // 2. Validaciones
        if (app.getStatus() != Status.FINALIZADA) {
            throw new Exception("Solo se pueden facturar citas FINALIZADAS.");
        }

        // 3. Crear la factura (Snapshot)
        Invoice invoice = new Invoice();
        invoice.setIssueDate(LocalDate.now());
        invoice.setAppointmentId(app.getId());
        invoice.setClientId(client.getId());

        // IMPORTANTE: Guardamos el nombre tal cual está HOY.
        // Si el cliente cambia de nombre mañana, la factura histórica no debe cambiar.
        invoice.setClientNameSnapshot(client.getFullName());

        invoice.setTotal(app.getTotalAmount());
        invoice.setCompanyRuc(COMPANY_RUC);

        // 4. Guardar
        invoiceDAO.save(invoice);

        return invoice;
    }
}