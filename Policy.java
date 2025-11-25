public class Policy {

   
    private static int policyCount = 0;
   
    private int policyNumber;
    private String providerName;
    private PolicyHolder holder; 

    // Constructor
    public Policy(int policyNumber, String providerName, PolicyHolder holder) {
        this.policyNumber = policyNumber;
        this.providerName = providerName;
        this.holder = holder;
        
        policyCount++;
    }
    
    
    public static int getPolicyCount() {
        return policyCount;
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

    @Override
    public String toString() {
        return String.format(
            "Policy Number: %d%n" +
            "Provider Name: %s%n" +
            "%s%n" +                 // policyholder block via PolicyHolder.toString()
            "Policy Price: $%.2f",
            policyNumber,
            providerName,
            holder.toString(),
            getPolicyPrice()        
        
        
        
    }
}
