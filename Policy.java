public class Policy {

    private int policyNumber;
    private String providerName;
    private PolicyHolder holder; 

    // Constructor
    public Policy(int policyNumber, String providerName, PolicyHolder holder) {
        this.policyNumber = policyNumber;
        this.providerName = providerName;
        this.holder = holder;
    }

    // Getters
    public int getPolicyNumber() { return policyNumber; }
    public String getProviderName() { return providerName; }
    public PolicyHolder getPolicyHolder() { return holder; }

    // Policy Price Calculation
    public double getPolicyPrice() {

        double baseFee = 600.0;
        double additionalFee = 0.0;

        if (holder.getAge() > 50) {
            additionalFee += 75.0;
        }

        if (holder.getSmokingStatus().equalsIgnoreCase("smoker")) {
            additionalFee += 100.0;
        }

        double bmi = holder.getBMI();
        if (bmi > 35) {
            additionalFee += (bmi - 35) * 20.0;
        }

        return baseFee + additionalFee;
    }

    // Display policy details
    public void displayPolicyDetails() {
        System.out.printf("Policy Number: %d%n", policyNumber);
        System.out.printf("Provider Name: %s%n", providerName);
        System.out.printf("Policyholder's First Name: %s%n", holder.getFirstName());
        System.out.printf("Policyholder's Last Name: %s%n", holder.getLastName());
        System.out.printf("Policyholder's Age: %d%n", holder.getAge());
        System.out.printf("Policyholder's Smoking Status: %s%n", holder.getSmokingStatus());
        System.out.printf("Policyholder's Height: %.1f inches%n", holder.getHeight());
        System.out.printf("Policyholder's Weight: %.1f pounds%n", holder.getWeight());
        System.out.printf("Policyholder's BMI: %.2f%n", holder.getBMI());
        System.out.printf("Policy Price: $%.2f%n", getPolicyPrice());
    }
}
