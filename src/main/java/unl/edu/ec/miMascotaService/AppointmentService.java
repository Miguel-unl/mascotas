package unl.edu.ec.miMascotaService;

import unl.edu.ec.miMascotaDao.AppointmentDAO;
import unl.edu.ec.miMascotaDao.ServiceDAO;
import unl.edu.ec.miMascotaModel.Appointment;
import unl.edu.ec.miMascotaModel.Service;
import unl.edu.ec.miMascotaModel.Status;

import java.time.LocalDateTime;
import java.util.List;

public class AppointmentService {

    private final AppointmentDAO appointmentDAO = new AppointmentDAO();
    private final ServiceDAO serviceDAO = new ServiceDAO();

    // --- SERVICIOS (Catálogo) ---

    public void saveService(Service service) {
        serviceDAO.save(service);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentDAO.findAll();
    }

    // --- MÉTODOS DE CATÁLOGO DE SERVICIOS ---

    public List<Service> getAllServices() {
        return serviceDAO.findAll();
    }

    // --- LÓGICA DE CITAS ---

    public void scheduleAppointment(Appointment appointment) throws Exception {
        // Regla: No se pueden agendar citas en el pasado
        if (appointment.getDateTime() != null && appointment.getDateTime().isBefore(LocalDateTime.now())) {
            throw new Exception("No puedes agendar una cita en una fecha pasada.");
        }

        appointment.setStatus(Status.PENDIENTE);
        appointmentDAO.save(appointment);
    }

    public void finalizeAppointment(String appointmentId, String finalObservation) throws Exception {
        Appointment app = appointmentDAO.findById(appointmentId)
                .orElseThrow(() -> new Exception("Cita no encontrada"));

        if (app.getStatus() == Status.CANCELADA) {
            throw new Exception("No se puede finalizar una cita cancelada.");
        }

        app.setFinalObservation(finalObservation);
        app.setStatus(Status.FINALIZADA);

        appointmentDAO.save(app);
    }

    public void cancelAppointment(String appointmentId) throws Exception {
        Appointment app = appointmentDAO.findById(appointmentId)
                .orElseThrow(() -> new Exception("Cita no encontrada"));

        app.setStatus(Status.CANCELADA);
        appointmentDAO.save(app);
    }

    public List<Appointment> getMedicalHistory(String petId) {
        return appointmentDAO.findHistoryByPetId(petId);
    }

    public Appointment getAppointmentById(String id) throws Exception {
        return appointmentDAO.findById(id).orElseThrow(() -> new Exception("Cita no encontrada"));
    }
    public void deleteService(String id) {
        serviceDAO.delete(id);
    }
}
