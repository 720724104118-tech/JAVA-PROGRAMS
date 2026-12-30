class HospitalPatient {

    // Patient ID cannot be changed after registration
    private final int patientId;

    private String patientName;

    // Constructor
    HospitalPatient(int patientId, String patientName) {
        this.patientId = patientId;
        this.patientName = patientName;
    }

    // Common method to display patient details
    void displayRecord() {
        System.out.println("Patient ID   : " + patientId);
        System.out.println("Patient Name : " + patientName);
    }

    // Method to calculate treatment charge
    double calculateTreatmentCharge() {
        return 0.0;
    }
}

// Inpatient class
class HospitalInpatient extends HospitalPatient {

    private int numberOfDays;
    private double chargePerDay;

    HospitalInpatient(int patientId, String patientName,
                      int numberOfDays, double chargePerDay) {

        super(patientId, patientName);

        this.numberOfDays = numberOfDays;
        this.chargePerDay = chargePerDay;
    }

    // Overriding treatment charge method
    @Override
    double calculateTreatmentCharge() {
        return numberOfDays * chargePerDay;
    }

    @Override
    void displayRecord() {
        System.out.println("\n----- INPATIENT RECORD -----");

        super.displayRecord();

        System.out.println("Number of Days : " + numberOfDays);
        System.out.println("Charge Per Day : " + chargePerDay);
        System.out.println("Treatment Charge : "
                           + calculateTreatmentCharge());
    }
}

// Outpatient class
class HospitalOutpatient extends HospitalPatient {

    private double consultationFee;
    private double medicineCharge;

    HospitalOutpatient(int patientId, String patientName,
                       double consultationFee, double medicineCharge) {

        super(patientId, patientName);

        this.consultationFee = consultationFee;
        this.medicineCharge = medicineCharge;
    }

    // Overriding treatment charge method
    @Override
    double calculateTreatmentCharge() {
        return consultationFee + medicineCharge;
    }

    @Override
    void displayRecord() {
        System.out.println("\n----- OUTPATIENT RECORD -----");

        super.displayRecord();

        System.out.println("Consultation Fee : " + consultationFee);
        System.out.println("Medicine Charge  : " + medicineCharge);
        System.out.println("Treatment Charge : "
                           + calculateTreatmentCharge());
    }
}

// Main class
public class HospitalPatientSystem {

    public static void main(String[] args) {

        HospitalPatient patient1 =
            new HospitalInpatient(101, "Arun", 5, 2000);

        HospitalPatient patient2 =
            new HospitalOutpatient(102, "Priya", 500, 800);

        // Display inpatient record
        patient1.displayRecord();

        // Display outpatient record
        patient2.displayRecord();
    }
}
