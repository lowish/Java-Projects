package Prelim;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Display sample patient using default constructor
        Patient defaultPatient = new Patient();
        defaultPatient.displayPatientDetails();

        Patient[] patients = new Patient[3];

        // Input data for 3 patients
        for (int i = 0; i < 3; i++) {
            System.out.println("********************");
            System.out.println("Input Patient Data");
            System.out.print("Entr patient No : ");
            String pNo = scanner.nextLine();

            System.out.print("Entr patient Name : ");
            String pName = scanner.nextLine();

            System.out.print("Entr patient Address : ");
            String pAddress = scanner.nextLine();

            System.out.print("Entr Doctor Name : ");
            String docName = scanner.nextLine();

            System.out.println("Doctor Specialization");
            System.out.println("PEDIA = Pediatric");
            System.out.println("OBY = Obstetrics and Gynecology");
            System.out.println("ENDO = Endocrinology");
            System.out.println("URO = Urology");
            System.out.println("SURGERY = General Surgery");
            System.out.print("Choose specialization : ");
            String spec = scanner.nextLine();

            patients[i] = new Patient(pNo, pName, pAddress, docName, spec);
        }

        System.out.println("************\n");

        // Display all entered patient records
        for (Patient p : patients) {
            p.displayPatientDetails();
            System.out.println();
        }

        scanner.close();
    }
}