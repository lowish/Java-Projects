public class Patient {

    
    private int patientNo;
    private String patientName;
    private String address;
    private String doctorName;
    private String specialization;

    
    public Patient() {
        patientNo = 12345;
        patientName = "Juan Dela Cruz";
        address = "Porac, Pampanga";
        doctorName = "Dr. Jose Santos";
        specialization = "PEDIA";
    }

    
    public Patient(int patientNo, String patientName, String address,
                   String doctorName, String specialization) {
        this.patientNo = patientNo;
        this.patientName = patientName;
        this.address = address;
        this.doctorName = doctorName;
        this.specialization = specialization;
    }

    
    public double getConsultationFee() {
        switch (specialization.toUpperCase()) {
            case "PEDIA":
                return 1500;
            case "OBY":
                return 2500;
            case "ENDO":
                return 2000;
            case "URO":
                return 2600;
            case "SURGERY":
                return 2200;
            default:
                return 0;
        }
    }

    
    public double getTax() {
        return getConsultationFee() * 0.12;
    }

    
    public double getTotalFee() {
        return getConsultationFee() + getTax();
    }

   
    public void displayPatient() {
        
        System.out.println();
        
        System.out.println("********************");
        System.out.println("Displaing Patient Details");
        System.out.println("Patient No : " + patientNo);
        System.out.println("Patient Name : " + patientName);
        System.out.println("Patient Address : " + address);
        System.out.println("Doctor's Name : " + doctorName);
        System.out.println("Doctor's Specialization : " + specialization);
        System.out.printf("Consultation Fee : Php %,.2f%n", getConsultationFee());
        System.out.printf("Tax : Php %,.2f%n", getTax());
        System.out.printf("Total Fee : Php %,.2f%n", getTotalFee());
        System.out.println("********************");
    }
}