package unl.edu.ec.miMascotaBean;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import unl.edu.ec.miMascotaDao.AppointmentDAO;
import unl.edu.ec.miMascotaDao.PetDAO;
import unl.edu.ec.miMascotaDao.ServiceDAO;
import unl.edu.ec.miMascotaModel.Appointment;
import unl.edu.ec.miMascotaModel.Status; // Asegúrate de importar el Enum Status

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Named
@ViewScoped
public class DashboardBean implements Serializable {

    private final PetDAO petDAO = new PetDAO();
    private final ServiceDAO serviceDAO = new ServiceDAO();
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();

    private long appointmentsTodayCount;
    private long totalClients;
    private long totalServices;
    private double todaysIncome;

    private List<Appointment> todayAppointments;

    @PostConstruct
    public void init() {
        calculateStats();
    }

    private void calculateStats() {
        try {
            // 1. Totales Generales
            this.totalClients = petDAO.findAll().size();
            this.totalServices = serviceDAO.findAll().size();

            // 2. Citas de HOY (Lista y Conteo)
            List<Appointment> allAppointments = appointmentDAO.findAll();

            // Filtramos solo las de hoy
            this.todayAppointments = allAppointments.stream()
                    .filter(a -> a.getDateTime() != null &&
                            a.getDateTime().toLocalDate().isEqual(LocalDate.now()))
                    .collect(Collectors.toList());

            this.appointmentsTodayCount = this.todayAppointments.size();

            // 3. Ingresos (LÓGICA AGREGADA)
            // Filtramos las de hoy que estén FINALIZADA y sumamos el totalAmount
            this.todaysIncome = this.todayAppointments.stream()
                    .filter(a -> a.getStatus() == Status.FINALIZADA) // Solo las cobradas/finalizadas
                    .mapToDouble(Appointment::getTotalAmount)        // Extraemos el monto
                    .sum();                                          // Sumamos

        } catch (Exception e) {
            this.todayAppointments = new ArrayList<>();
            this.totalClients = 0;
            this.todaysIncome = 0.0;
        }
    }

    // Getters
    public long getAppointmentsTodayCount() { return appointmentsTodayCount; }
    public long getTotalClients() { return totalClients; }
    public long getTotalServices() { return totalServices; }
    public double getTodaysIncome() { return todaysIncome; }
    public List<Appointment> getTodayAppointments() { return todayAppointments; }
}