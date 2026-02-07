package unl.edu.ec.miMascotaModel;

import java.time.LocalDate;

public class Invoice extends BaseEntity {
    private LocalDate issueDate;
    private String appointmentId;
    private String clientId; // A quien se factura
    private String clientNameSnapshot; // Nombre del cliente en ese momento
    private double total;
    private String companyRuc; // Datos de la empresa fijos

    public Invoice() {}

    // Getters y Setters...
    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }
    public String getAppointmentId() { return appointmentId; }
    public void setAppointmentId(String appointmentId) { this.appointmentId = appointmentId; }
    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }
    public String getClientNameSnapshot() { return clientNameSnapshot; }
    public void setClientNameSnapshot(String clientNameSnapshot) { this.clientNameSnapshot = clientNameSnapshot; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    public String getCompanyRuc() { return companyRuc; }
    public void setCompanyRuc(String companyRuc) { this.companyRuc = companyRuc; }
}
