public class Doctor extends Person {
    private String specialization = "Not assigned";
    private double salary = 0;

    public Doctor() {
        super();
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        setSpecialization(specialization);
        setSalary(salary);
    }

    public String getSpecialization() { return specialization; }
    public double getSalary() { return salary; }

    public final boolean setSpecialization(String specialization) {
        if (specialization == null || specialization.isBlank()) {
            return false;
        }
        this.specialization = specialization.strip();
        return true;
    }

    public final void setSalary(double salary) {
        if (Double.isFinite(salary) && salary >= 0) {
            this.salary = salary;
        }
    }

    // Package-private: Appointment can use this summary without printing salary.
    String appointmentSummary() {
        return "Doctor ID: " + id + ", Name: " + getName() + ", specialty: " + specialization;
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Doctor " + super.toString()+ ", Specialization: " + specialization + ", Salary: " + salary;
    }
}
