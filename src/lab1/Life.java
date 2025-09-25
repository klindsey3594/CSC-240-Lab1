package lab1;

// =====================================================================
// Life.java
// Represents a Life Insurance Policy
// CSC-240 Lab 1 - Insurance Policies
// =====================================================================

public class Life {
    // ------------------------------
    // Instance Variables
    // ------------------------------
    private String firstName;
    private String lastName;
    private int age;
    private double term;
    private double commission;

    // ------------------------------
    // Constructor
    // ------------------------------
    public Life(String firstName, String lastName, int age, double term) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.term = term;
    }

    // ------------------------------
    // Getters
    // ------------------------------
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getAge() { return age; }
    public double getTerm() { return term; }
    public double getCommission() { return commission; }

    // ------------------------------
    // Business Logic
    // ------------------------------
    // Formula: commission = term * 0.20
    public void computeCommission() {
        commission = term * 0.20;
    }

    // ------------------------------
    // toString for Printing
    // ------------------------------
    public String toString() {
        return "Life Policy\n-----------" +
               "\nName: " + firstName + " " + lastName +
               "\nAge: " + age +
               String.format("\nTerm: $%,.2f", term) +
               String.format("\nCommission: $%,.2f\n", commission);
    }
}
