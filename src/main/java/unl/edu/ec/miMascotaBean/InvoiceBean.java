package unl.edu.ec.miMascotaBean;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import unl.edu.ec.miMascotaDao.InvoiceDAO;
import unl.edu.ec.miMascotaModel.Invoice;
import unl.edu.ec.miMascotaService.BillingService;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class InvoiceBean implements Serializable {

    private final BillingService billingService = new BillingService();
    private final InvoiceDAO invoiceDAO = new InvoiceDAO();

    private String appointmentId; // Viene por URL params
    private Invoice currentInvoice;
    private List<Invoice> allInvoices; // Para el reporte de ventas

    // Se llama al cargar la página "invoice-view.xhtml"
    public void onLoad() {
        if (appointmentId != null && !appointmentId.isEmpty()) {
            try {
                // Generamos (o recuperamos si ya existe) la factura
                // NOTA: Si ya fue facturada, el servicio debería ser inteligente
                // para no duplicarla, o aquí buscamos si ya existe.
                // Por simplicidad, llamamos al generador:
                this.currentInvoice = billingService.generateInvoiceFromAppointment(appointmentId);
            } catch (Exception e) {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo generar factura: " + e.getMessage()));
            }
        }
    }

    // Para la pantalla de "Reporte de Ventas"
    public void loadAllInvoices() {
        this.allInvoices = invoiceDAO.findAll();
    }

    // Getters y Setters
    public String getAppointmentId() { return appointmentId; }
    public void setAppointmentId(String appointmentId) { this.appointmentId = appointmentId; }

    public Invoice getCurrentInvoice() { return currentInvoice; }
    public void setCurrentInvoice(Invoice currentInvoice) { this.currentInvoice = currentInvoice; }

    public List<Invoice> getAllInvoices() { return allInvoices; }
}