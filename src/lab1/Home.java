package lab1;

// =====================================================================
// Home.java
// Represents a Home Insurance Policy
// CSC-240 Lab 1 - Insurance Policies
// =====================================================================

public class Home {
    // ------------------------------
    // Instance Variables
    // ------------------------------
    private String firstName;
    private String lastName;
    private int footage;
    private double dwelling;
    private double contents;
    private double liability;
    private double commission;

    // ------------------------------
    // Default Constructor
    // ------------------------------
    public Home() {
        // no parameters, values set with setters
    }

    // ------------------------------
    // Getters and Setters
    // ------------------------------
    public void setFirstName(String fn) { firstName = fn; }
    public void setLastName(String ln) { lastName = ln; }
    public void setFootage(int footage) { this.footage = footage; }
    public void setDwelling(double dwelling) { this.dwelling = dwelling; }
    public void setContents(double contents) { this.contents = contents; }
    public void setLiability(double liability) { this.liability = liability; }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getFootage() { return footage; }
    public double getDwelling() { return dwelling; }
    public double getContents() { return contents; }
    public double getLiability() { return liability; }
    public double getCommission() { return commission; }

    // ------------------------------
    // Business Logic
    // ------------------------------
    // Formula: commission = (liability * 0.30) + ((dwelling + contents) * 0.20)
    public void computeCommission() {
        commission = (liability * 0.30) + ((dwelling + contents) * 0.20);
    }

    // ------------------------------
    // toString for Printing
    // ------------------------------
    public String toString() {
        return "Home Policy\n-----------" +
               "\nName: " + firstName + " " + lastName +
               "\nFootage: " + footage +
               String.format("\nDwelling: $%,.2f", dwelling) +
               String.format("\nContents: $%,.2f", contents) +
               String.format("\nLiability: $%,.2f", liability) +
               String.format("\nCommission: $%,.2f\n", commission);
    }
}
