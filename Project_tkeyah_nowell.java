import java.util.Scanner;

public class Project_tkeyah_nowell {

    // Variables
    private int policyNumber;
    private String providerName;
    private String policyHolderFirstName;
    private String policyHolderLastName;
    private int policyHolderAge;
    private String smokingStatus; 
    private double height; 
    private double weight; 

    // No-arg constructor
    public Policy() {
        policyNumber = 0;
        providerName = "";
        policyHolderFirstName = "";
        policyHolderLastName = "";
        policyHolderAge = 0;
        smokingStatus = "non-smoker";
        height = 0.0;
        weight = 0.0;
    }

    // Constructor with arguments 
    public Policy(int pNumber, String pName, String first, String last,
                  int age, String smoke, double h, double w) {
        policyNumber = pNumber;
        providerName = pName;
        policyHolderFirstName = first;
        policyHolderLastName = last;
        policyHolderAge = age;
        smokingStatus = smoke;
        height = h;
        weight = w;
    }

    // Getters and setters
    public int getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(int pNumber) {
        policyNumber = pNumber;
    }

    public String getProviderName() {
        return providerName;
    }

    public void setProviderName(String pName) {
        providerName = pName;
    }

    public String getPolicyHolderFirstName() {
        return policyHolderFirstName;
    }

    public void setPolicyHolderFirstName(String first) {
        policyHolderFirstName = first;
    }

    public String getPolicyHolderLastName() {
        return policyHolderLastName;
    }

    public void setPolicyHolderLastName(String last) {
        policyHolderLastName = last;
    }

    public int getPolicyHolderAge() {
        return policyHolderAge;
    }

    public void setPolicyHolderAge(int age) {
        policyHolderAge = age;
    }

    public String getSmokingStatus() {
        return smokingStatus;
    }

    public void setSmokingStatus(String smoke) {
        smokingStatus = smoke;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double h) {
        height = h;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double w) {
        weight = w;
    }

    // Calculate BMI
    public double getBMI() {
        if (height <= 0) {
            return 0.0;
        }
        return (weight * 703) / (height * height);
    }

    // Calculate policy price
    public double getPolicyPrice() {
        double baseFee = 600.0;
        double additionalFee = 0.0;

        if (policyHolderAge > 50) {
            additionalFee += 75.0;
        }

        if (smokingStatus.equalsIgnoreCase("smoker")) {
            additionalFee += 100.0;
        }

        double bmi = getBMI();
        if (bmi > 35) {
            additionalFee += (bmi - 35) * 20.0;
        }

        return baseFee + additionalFee;
    }

    // Display results
    public void displayPolicyDetails() {
        System.out.printf("Policy Number: %d%n", policyNumber);
        System.out.printf("Provider Name: %s%n", providerName);
        System.out.printf("Policyholder's First Name: %s%n", policyHolderFirstName);
        System.out.printf("Policyholder's Last Name: %s%n", policyHolderLastName);
        System.out.printf("Policyholder's Age: %d%n", policyHolderAge);
        System.out.printf("Policyholder's Smoking Status: %s%n", smokingStatus);
        System.out.printf("Policyholder's Height: %.1f inches%n", height);
        System.out.printf("Policyholder's Weight: %.1f pounds%n", weight);
        System.out.printf("Policyholder's BMI: %.2f%n", getBMI());
        System.out.printf("Policy Price: $%.2f%n", getPolicyPrice());
    }

    // Main method 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int policyNumber;
        String providerName;
        String firstName;
        String lastName;
        int age;
        String smokingStatus;
        double height;
        double weight;

        // Prompt for user input
        System.out.print("Please enter the Policy Number: ");
        policyNumber = input.nextInt();
        input.nextLine(); 

        System.out.print("Please enter the Provider Name: ");
        providerName = input.nextLine();

        System.out.print("Please enter the Policyholder's First Name: ");
        firstName = input.nextLine();

        System.out.print("Please enter the Policyholder's Last Name: ");
        lastName = input.nextLine();

        System.out.print("Please enter the Policyholder's Age: ");
        age = input.nextInt();
        input.nextLine(); 

        System.out.print("Please enter the Policyholder's Smoking Status (smoker/non-smoker): ");
        smokingStatus = input.nextLine();

        System.out.print("Please enter the Policyholder's Height (in inches): ");
        height = input.nextDouble();

        System.out.print("Please enter the Policyholder's Weight (in pounds): ");
        weight = input.nextDouble();

        // Create and display the policy
        Policy policy = new Policy(policyNumber, providerName, firstName, lastName,
                                   age, smokingStatus, height, weight);

        System.out.println();
        policy.displayPolicyDetails();

        input.close();
    }
}