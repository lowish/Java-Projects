package Prelim;

public class Patient {
    private String patientNumber;
    private String patientName;
    private String address;
    private String doctorName;
    private String specialization;

    // Default constructor with sample patient data
    public Patient() {
        this.patientNumber = "12345";
        this.patientName = "Juan Dela Cruz";
        this.address = "Porac, Pampanga";
        this.doctorName = "Dr. Jose Santos";
        this.specialization = "PEDIA";
    }

    // Parameterized constructor
    public Patient(String patientNumber, String patientName, String address, String doctorName, String specialization) {
        this.patientNumber = patientNumber;
        this.patientName = patientName;
        this.address = address;
        this.doctorName = doctorName;
        this.specialization = specialization.toUpperCase();
    }

    // Determine consultation fee based on specialization
    public double getConsultationFee() {
        switch (specialization.toUpperCase()) {
            case "PEDIA":
                return 1500.00;
            case "OBY":
                return 2500.00;
            case "ENDO":
                return 2000.00;
            case "URO":
                return 2600.00;
            case "SURGERY":
                return 2200.00;
            default:
                return 0.00;
        }
    }

    // Compute tax (12% of consultation fee)
    public double getTax() {
        return getConsultationFee() * 0.12;
    }

    // Compute total fee
    public double getTotalFee() {
        return getConsultationFee() + getTax();
    }

    // Display complete patient record (matching exact CodeChum typos and output format)
    public void displayPatientDetails() {
        System.out.println("********************");
        System.out.println("Displaing Patient Details");
        System.out.println("Patient No : " + patientNumber);
        System.out.println("Patient Name : " + patientName);
        System.out.println("Patiet address : " + address);
        System.out.println("Doctor's Name : " + doctorName);
        System.out.println("Doctor's specialication : " + specialization.toUpperCase());
        System.out.printf("Consulation Fee : Php %,.2f\n", getConsultationFee());
        System.out.printf("Tax : Php %,.2f\n", getTax());
        System.out.printf("Total Fee : Php %,.2f\n", getTotalFee());
        System.out.println("\n********************");
    }
}
