package unl.edu.ec.miMascotaModel;

public class AppointmentDetails {
    // No necesita ID propio necesariamente, es parte de la Cita
    private String serviceId;
    private String serviceName; // Guardamos el nombre por si borran el servicio después
    private double price; // Precio EN EL MOMENTO de la cita
    private String observation;

    public AppointmentDetails() {}

    public AppointmentDetails(Service service, String observation) {
        this.serviceId = service.getId();
        this.serviceName = service.getName();
        this.price = service.getPrice();
        this.observation = observation;
    }

    // Getters y Setters
    public String getServiceId() { return serviceId; }
    public void setServiceId(String serviceId) { this.serviceId = serviceId; }
    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getObservation() { return observation; }
    public void setObservation(String observation) { this.observation = observation; }
}