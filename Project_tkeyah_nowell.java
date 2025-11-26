import java.util.ArrayList;
import java.util.Scanner;

public class Project_tkeyah_nowell {

    public static void main(String[] args) {

        Scanner inputFile = new Scanner(System.in);
        ArrayList<Policy> policies = new ArrayList<>();
        
        PolicyHolder holder =
            new PolicyHolder(firstName, lastName, age, smokingStatus, height, weight);

        Policy policy =
            new Policy(policyNumber, providerName, holder);


        int smokerCount = 0;
        int nonSmokerCount = 0;

        while (inputFile.hasNext()) {

            int policyNumber = inputFile.nextInt();
            String providerName = inputFile.next();
            String firstName = inputFile.next();
            String lastName = inputFile.next();
            int age = inputFile.nextInt();
            String smokingStatus = inputFile.next();
            double height = inputFile.nextDouble();
            double weight = inputFile.nextDouble();

            // Create PolicyHolder
            PolicyHolder holder = new PolicyHolder(
                firstName, lastName, age, smokingStatus, height, weight
            );

            // Create Policy 
            Policy policy = new Policy(policyNumber, providerName, holder);

            policies.add(policy);

            // Count smokers and non-smokers
            if (smokingStatus.equalsIgnoreCase("smoker")) {
                smokerCount++;
            } else if (smokingStatus.equalsIgnoreCase("non-smoker")) {
                nonSmokerCount++;
            }
        }

        inputFile.close();

        
       
        // Display all policies
        for (Policy p : policies) {
            System.out.println(p);  
            System.out.println();
        }

        
        
        // Summary
        System.out.println("There were " + Policy.getPolicyCount() + "Policy objects created");
        System.out.println("The number of policies with a smoker is: " + smokerCount);
        System.out.println("The number of policies with a non-smoker is: " + nonSmokerCount);
    }
}
