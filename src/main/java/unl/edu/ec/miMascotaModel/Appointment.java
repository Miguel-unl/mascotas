package unl.edu.ec.miMascotaModel;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Appointment extends BaseEntity {
    private LocalDateTime dateTime;
    private Status status;
    private String petId;
    private String employeeId;
    private String clientId;
    private List<AppointmentDetails> details = new ArrayList<>();
    private double totalAmount;
    private String finalObservation;
    @JsonIgnore // Importante: evita que se intente guardar en el archivo
    private Pet pet;

    @JsonIgnore
    private Client client;


    public Appointment() {
        this.status = Status.PENDIENTE;
    }

    // Lógica de negocio: Recalcular total al agregar servicios
    public void addDetail(AppointmentDetails detail) {
        this.details.add(detail);
        this.recalculateTotal();
    }

    public void recalculateTotal() {
        this.totalAmount = details.stream().mapToDouble(AppointmentDetails::getPrice).sum();
    }
    public String getServiceSummary() {
        if (details == null || details.isEmpty()) return "Sin servicios";
        return details.stream()
                .map(AppointmentDetails::getServiceName)
                .collect(Collectors.joining(", "));
    }

    // --- GETTERS Y SETTERS DE LOS NUEVOS CAMPOS ---
    public Pet getPet() { return pet; }
    public void setPet(Pet pet) { this.pet = pet; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    // Getters y Setters
    public LocalDateTime getDateTime() { return dateTime; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public String getPetId() { return petId; }
    public void setPetId(String petId) { this.petId = petId; }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }

    public List<AppointmentDetails> getDetails() { return details; }
    public void setDetails(List<AppointmentDetails> details) { this.details = details; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public String getFinalObservation() { return finalObservation; }
    public void setFinalObservation(String finalObservation) { this.finalObservation = finalObservation; }
}