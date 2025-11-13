import java.util.Scanner;

public class Policy {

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

    /** 
     * Constructor with arguments
     *
     * @param pNumber Policy number
     * @param pName Provider name
     * @param first Policyholder's first name
     * @param last Policyholder's last name
     * @param age Policyholder's age
     * @param smoke Policyholder's smoking status
     * @param h Policyholder's height
     * @param w Policy holder's weight
     */  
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

    /**
     * Gets the policy number
     * @return the policy number
     */
    public int getPolicyNumber() {
        return policyNumber;
    }

    /**
     * Sets the policy number
     * @param pNumber the policy number to set
     */
    public void setPolicyNumber(int pNumber) {
        policyNumber = pNumber;
    }

    /**
     * Gets the provider name
     * @return the provider name
     */
    public String getProviderName() {
        return providerName;
    }

    /**
     * Sets the provider name
     * @param pName the provider name to set
     */
    public void setProviderName(String pName) {
        providerName = pName;
    }

    /**
     * Gets the policyholder's first name
     * @return the policyholder's first name
     */
    public String getPolicyHolderFirstName() {
        return policyHolderFirstName;
    }

   /**
    * Sets the policyholder's first name
    * @param the first name to set
    */
    public void setPolicyHolderFirstName(String first) {
        policyHolderFirstName = first;
    }

    /**
     * Gets the policyholder's last name
     * @return the policyholder's last name
     */
    public String getPolicyHolderLastName() {
        return policyHolderLastName;
    }

    /**
     * Sets the policyholder's last name
     * @param the last name to set
     */
    public void setPolicyHolderLastName(String last) {
        policyHolderLastName = last;
    }

    /**
     * Get the policyholder's age
     * @return the policyholder's age
     */
    public int getPolicyHolderAge() {
        return policyHolderAge;
    }

    /**
     * Sets the policyholder's age
     * @param the age to set
     */
    public void setPolicyHolderAge(int age) {
        policyHolderAge = age;
    }

    /**
     * Gets the smoking status
     * @return the smoking status
     */
    public String getSmokingStatus() {
        return smokingStatus;
    }

    /**
     * Sets the smoking status
     * @param the smoking status to set
     */
    public void setSmokingStatus(String smoke) {
        smokingStatus = smoke;
    }
 
    /**
     * Gets the height of the policyholder
     * @return the height
     */
    public double getHeight() {
        return height;
    }

    /**
     * Sets the height of the policyholder
     * @param h the height to set
     */
    public void setHeight(double h) {
        height = h;
    }

    /**
     * Gets the weight
     * @return the weight
     */
    public double getWeight() {
        return weight;
    }

    /**
     * Sets the weight of the policyholder
     * @param w the weight to set
     */
    public void setWeight(double w) {
        weight = w;
    }


    /**
     * Calculate and return the BMI
     * @return the BMI value
     */
    public double getBMI() {
        if (height <= 0) {
            return 0.0;
        }
        return (weight * 703) / (height * height);
    }


    /**
     * Calculate and return the price of the insurance policy
     * @return the total policy price
     */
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
