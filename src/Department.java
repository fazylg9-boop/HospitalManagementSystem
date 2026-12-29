public class Department {
    private final String name;
    private final Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        this.name = name == null || name.isBlank() ? "Not assigned" : name.strip();
        this.doctors = doctors.clone();
        for (Doctor doctor : this.doctors) {
            java.util.Objects.requireNonNull(doctor);
        }
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (Doctor doctor : doctors) {
            doctor.displayInfo();
        }
    }
}