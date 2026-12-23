package Elc;

import java.util.ArrayList;
import Blc.Patient;

public class Hospitalmanagement {

    static ArrayList<Patient> al = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {

            IO.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            IO.println("1. Add Patient");
            IO.println("2. Display All Patients");
            IO.println("3. Search Patient By ID");
            IO.println("4. Update Patient Details");
            IO.println("5. Delete Patient");
            IO.println("6. Display Patients By Disease");
            IO.println("7. Calculate Total Hospital Revenue");
            IO.println("8. Display Highest Bill Patient");
            IO.println("9. Exit");

            IO.println("Enter Your Choice: ");

            int choice = Integer.parseInt(IO.readln().trim());

            switch (choice) {

                case 1:

                    IO.println("Enter Patient ID:");
                    int id = Integer.parseInt(IO.readln().trim());

                    IO.println("Enter Patient Name:");
                    String name = IO.readln().trim();

                    IO.println("Enter Patient Age:");
                    int age = Integer.parseInt(IO.readln().trim());

                    IO.println("Enter Disease:");
                    String disease = IO.readln().trim();

                    IO.println("Enter Bill Amount:");
                    double bill = Double.parseDouble(IO.readln().trim());

                    if (age <= 0 || bill < 0) {
                        IO.println("Invalid Patient Details!");
                        break;
                    }

                    Patient newPatient =
                        new Patient(id, name, age, disease, bill);

                    addPatient(newPatient);
                    break;

                case 2:

                    displayPatient();
                    break;

                case 3:

                    IO.println("Enter Patient ID:");
                    int searchId = Integer.parseInt(IO.readln().trim());

                    Patient p = searchPatient(searchId);

                    if (p != null) {
                        IO.println(p);
                    } else {
                        IO.println("Patient Not Found!");
                    }
                    break;

                case 4:

                    IO.println("Enter Patient ID to Update:");
                    int updateId = Integer.parseInt(IO.readln().trim());

                    updatePatient(updateId);
                    break;

                case 5:

                    IO.println("Enter Patient ID to Delete:");
                    int deleteId = Integer.parseInt(IO.readln().trim());

                    deletePatient(deleteId);
                    break;

                case 6:

                    IO.println("Enter Disease Name:");
                    String searchDisease = IO.readln().trim();

                    displayDisease(searchDisease);
                    break;

                case 7:

                    calculateRevenue();
                    break;

                case 8:

                    highestBillPatient();
                    break;

                case 9:

                    IO.println("Thank You!");
                    return;

                default:

                    IO.println("Invalid Choice!");
            }
        }
    }

    // CREATE
    public static void addPatient(Patient newPatient) {

        for (Patient p : al) {

            if (p.getPatient().equals(newPatient.getPatient())) {
                IO.println("Patient Already Exists!");
                return;
            }
        }

        al.add(newPatient);

        IO.println("Patient Added Successfully!");
    }

    // READ
    public static void displayPatient() {

        if (al.isEmpty()) {
            IO.println("No Patient Found!");
            return;
        }

        for (Patient p : al) {
            IO.println(p);
        }
    }

    // SEARCH
    public static Patient searchPatient(int id) {

        for (Patient p : al) {

            if (p.getPatient() == id) {
                return p;
            }
        }

        return null;
    }

    // UPDATE
    public static void updatePatient(int id) {

        Patient p = searchPatient(id);

        if (p == null) {
            IO.println("Patient Not Found!");
            return;
        }

        IO.println("Enter New Patient Name:");
        String name = IO.readln().trim();

        IO.println("Enter New Patient Age:");
        int age = Integer.parseInt(IO.readln().trim());

        IO.println("Enter New Disease:");
        String disease = IO.readln().trim();

        IO.println("Enter New Bill Amount:");
        double bill = Double.parseDouble(IO.readln().trim());

        if (age <= 0 || bill < 0) {
            IO.println("Invalid Details!");
            return;
        }

        p.setPatientName(name);
        p.setPatientage(age);
        p.setDisease(disease);
        p.setBillAmount(bill);

        IO.println("Patient Updated Successfully!");
    }

    // DELETE
    public static void deletePatient(int id) {

        for (int i = 0; i < al.size(); i++) {

            if (al.get(i).getPatient() == id) {

                al.remove(i);

                IO.println("Patient Deleted Successfully!");
                return;
            }
        }

        IO.println("Patient Not Found!");
    }

    // DISPLAY BY DISEASE
    public static void displayDisease(String disease) {

        boolean found = false;

        for (Patient p : al) {

            if (p.getDisease().equalsIgnoreCase(disease)) {

                IO.println(p);
                found = true;
            }
        }

        if (!found) {
            IO.println("No Patient Found With This Disease!");
        }
    }

    // TOTAL REVENUE
    public static void calculateRevenue() {

        double total = 0;

        for (Patient p : al) {
            total += p.getBillAmount1();
        }

        IO.println("Total Hospital Revenue: " + total);
    }

    // HIGHEST BILL
    public static void highestBillPatient() {

        if (al.isEmpty()) {
            IO.println("No Patient Found!");
            return;
        }

        Patient highest = al.get(0);

        for (Patient p : al) {

            if (p.getBillAmount1() > highest.getBillAmount1()) {
                highest = p;
            }
        }

        IO.println("Highest Bill Patient:");
        IO.println(highest);
    }
}