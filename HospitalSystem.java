import java.util.Scanner;

public class HospitalSystem {

    static Patient[] patients = new Patient[100]; 
    static int count = 0;  
    static int nextId = 1;  
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== Hospital Patient Record System =====");
            System.out.println("1. Add Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Display All Patients");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1: addPatient(); break;
                case 2: searchPatient(); break;
                case 3: updatePatient(); break;
                case 4: deletePatient(); break;
                case 5: displayAll(); break;
                case 6: System.exit(0);
                default: System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // 1. Add Patient
    public static void addPatient() {
        sc.nextLine(); 
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        Patient p = new Patient(nextId, name, age, disease);
        patients[count] = p;
        count++;
        nextId++;

        System.out.println("Patient added successfully!");
    }

    // 2. Search Patient by ID
    public static void searchPatient() {
        System.out.print("Enter Patient ID to search: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (patients[i].id == id) {
                System.out.println("Patient Found:");
                patients[i].display();
                return;
            }
        }
        System.out.println("Patient not found!");
    }

    // 3. Update Patient
    public static void updatePatient() {
        System.out.print("Enter Patient ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < count; i++) {
            if (patients[i].id == id) {

                System.out.print("Enter new Age: ");
                patients[i].age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter new Disease: ");
                patients[i].disease = sc.nextLine();

                System.out.println("Record updated successfully!");
                return;
            }
        }
        System.out.println("Patient not found!");
    }

    // 4. Delete Patient
    public static void deletePatient() {
        System.out.print("Enter Patient ID to delete: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (patients[i].id == id) {

                // Shift remaining records
                for (int j = i; j < count - 1; j++) {
                    patients[j] = patients[j + 1];
                }

                count--;
                System.out.println("Patient deleted successfully!");
                return;
            }
        }
        System.out.println("Patient not found!");
    }

    // 5. Display All Patients
    public static void displayAll() {
        if (count == 0) {
            System.out.println("No patient records available!");
            return;
        }

        System.out.println("\n===== All Patient Records =====");
        for (int i = 0; i < count; i++) {
            patients[i].display();
        }
    }
}
