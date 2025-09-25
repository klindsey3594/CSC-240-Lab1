package lab1;

// =====================================================================
// Auto.java
// Represents an Auto Insurance Policy
// CSC-240 Lab 1 - Insurance Policies
// =====================================================================

public class Auto {
    // ------------------------------
    // Instance Variables
    // ------------------------------
    private String firstName;
    private String lastName;
    private String make;
    private String model;
    private double liability;
    private double collision;
    private double commission; // computed value

    // ------------------------------
    // Constructor
    // ------------------------------
    public Auto(String firstName, String lastName, String make, String model, double liability, double collision) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.make = make;
        this.model = model;
        this.liability = liability;
        this.collision = collision;
    }

    // ------------------------------
    // Getters and Setters
    // ------------------------------
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public double getLiability() { return liability; }
    public double getCollision() { return collision; }
    public double getCommission() { return commission; }

    // ------------------------------
    // Business Logic
    // ------------------------------
    // Formula: commission = (liability + collision) * 0.30
    public void computeCommission() {
        commission = (liability + collision) * 0.30;
    }

    // ------------------------------
    // toString for Printing
    // ------------------------------
    public String toString() {
        return "Auto Policy\n-----------" +
               "\nName: " + firstName + " " + lastName +
               "\nMake: " + make +
               "\nModel: " + model +
               String.format("\nLiability: $%,.2f", liability) +
               String.format("\nCollision: $%,.2f", collision) +
               String.format("\nCommission: $%,.2f\n", commission);
    }
}
