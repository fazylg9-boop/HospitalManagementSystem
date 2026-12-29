import java.util.Scanner;

public class Main {
    private static Person findById(Person[] people, int id) {
        for (Person person : people) {
            if (person.getId() == id) {
                return person;
            }
        }
        return null;
    }

    private static void show(Person[] people) {
        for (Person person : people) {
            person.displayInfo();
        }
    }

    private static String readLine(Scanner input, String prompt) {
        System.out.print(prompt);
        return input.hasNextLine() ? input.nextLine().strip() : "";
    }

    private static void handlePerson(Scanner input, Person[] people, String choice) {
        String text = readLine(input, "Person ID: ");
        try (Scanner row = new Scanner(text)) {
            if (!row.hasNextInt()) {
                System.out.println("Invalid ID.");
                return;
            }
            int id = row.nextInt();
            if (row.hasNext()) {
                System.out.println("Invalid ID.");
                return;
            }
            Person person = findById(people, id);
            if (person == null) {
                System.out.println("ID not found.");
            } else if (choice.equals("5")) {
                person.displayInfo();
            } else if (choice.equals("8")) {
                if (person instanceof Doctor doctor) {
                    String value = readLine(input, "New specialization: ");
                    if (doctor.setSpecialization(value)) {
                        System.out.println("Specialization updated. Check option 4.");
                    } else {
                        System.out.println("Specialization cannot be blank.");
                    }
                } else {
                    System.out.println("This ID is not a doctor.");
                }
            } else if (person instanceof Patient patient) {
                handleBill(input, patient, choice);
            } else {
                System.out.println("This ID is not a patient.");
            }
        }
    }

    private static void handleBill(Scanner input, Patient patient, String choice) {
        String text = readLine(input, "Amount (use a decimal point): ");
        try (Scanner row = new Scanner(text)) {
            row.useLocale(java.util.Locale.US);
            if (!row.hasNextDouble()) {
                System.out.println("Invalid amount.");
                return;
            }
            double amount = row.nextDouble();
            if (row.hasNext()) {
                System.out.println("Invalid amount.");
                return;
            }
            Billable bill = patient;
            boolean success = choice.equals("6") ? bill.addCharge(amount) : bill.payBill(amount);
            System.out.println((success ? "Success. " : "Rejected. ") + "Balance: " + patient.getOutstandingBalance());
        }
    }

    public static void main(String[] args) {
        Patient first = new Patient();
        first.setName("Dana Karim");
        first.setAge(29);
        first.setDiagnosis("Migraine");
        first.addCharge(5000);
        Patient[] patients = {
                first,
                new Patient("Ilya Sokolov", 35, "Allergy", 1200),
                new Patient("Mira Askar", 42, "Back pain", 0)
        };

        Doctor lead = new Doctor();
        lead.setName("Ali Omar");
        lead.setAge(44);
        lead.setSpecialization("Neurology");
        lead.setSalary(610000);
        Doctor[] doctors = {
                lead,
                new Doctor("Sara Kim", 37, "Allergology", 550000),
                new Doctor("Max Lee", 39, "Physiotherapy", 520000)
        };
        Person[] people = {patients[0], patients[1], patients[2], doctors[0], doctors[1], doctors[2]};
        Department[] departments = {
                new Department("Outpatient care", new Doctor[]{doctors[0], doctors[1]}),
                new Department("Rehabilitation", new Doctor[]{doctors[2]})
        };
        Appointment[] visits = {
                new Appointment(patients[0], doctors[0], "2027-01-11", "09:30", "201"),
                new Appointment(patients[1], doctors[1], "2027-01-12", "10:00", "105"),
                new Appointment(patients[2], doctors[2], "2027-01-13", "11:30", "302")
        };

        System.out.println("Hospital directory");
        show(people);
        System.out.println("Same appointment before and after the update:");
        visits[0].displayInfo();
        lead.setSpecialization("Clinical neurology");
        visits[0].displayInfo();

        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n1 Patients | 2 Doctors | 3 Departments | 4 Appointments");
                System.out.println("5 Find by ID | 6 Add charge | 7 Pay bill | 8 Change specialty | 0 Exit");
                System.out.print("Choice: ");
                if (!input.hasNextLine()) {
                    return;
                }
                String choice = input.nextLine().strip();
                switch (choice) {
                    case "1" -> show(patients);
                    case "2" -> show(doctors);
                    case "3" -> {
                        for (Department department : departments) {
                            department.displayInfo();
                        }
                    }
                    case "4" -> {
                        for (Appointment visit : visits) {
                            visit.displayInfo();
                        }
                    }
                    case "5", "6", "7", "8" -> handlePerson(input, people, choice);
                    case "0" -> {
                        System.out.println("Goodbye.");
                        return;
                    }
                    default -> System.out.println("Invalid menu choice.");
                }
            }
        }
    }
}