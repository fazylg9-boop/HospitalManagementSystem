public class Patient extends Person implements Billable {
    private String diagnosis = "Not assigned";
    private double outstandingBalance = 0;

    public Patient() {
        super();
    }

    public Patient(String name, int age, String diagnosis, double balance) {
        super(name, age);
        setDiagnosis(diagnosis);
        if (Double.isFinite(balance) && balance >= 0) {
            outstandingBalance = balance;
        }
    }

    public String getDiagnosis() { return diagnosis; }
    public double getOutstandingBalance() { return outstandingBalance; }

    public final void setDiagnosis(String diagnosis) {
        if (diagnosis != null && !diagnosis.isBlank()) {
            this.diagnosis = diagnosis.strip();
        }
    }

    private boolean validAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!validAmount(amount) || !Double.isFinite(outstandingBalance + amount)) {
            return false;
        }
        outstandingBalance += amount;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!validAmount(amount) || amount > outstandingBalance) {
            return false;
        }
        outstandingBalance -= amount;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Patient " + super.toString() + ", Diagnosis: " + diagnosis + ", Balance: " + outstandingBalance;
    }
}