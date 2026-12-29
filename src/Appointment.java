import java.util.Objects;

public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = Objects.requireNonNull(patient);
        this.doctor = Objects.requireNonNull(doctor);
        details = new AppointmentDetails(date, time, room);
    }

    public void displayInfo() {
        System.out.println("Appointment: " + details);
        System.out.println("  Patient ID: " + patient.getId() + ", Name: " + patient.getName());
        System.out.println("  " + doctor.appointmentSummary());
    }
}