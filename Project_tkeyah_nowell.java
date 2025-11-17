import java.util.ArrayList;
import java.util.Scanner;

public class Project_tkeyah_nowell {

    public static void main(String[] args) {

        Scanner inputFile = new Scanner(System.in); 
        ArrayList<Policy> policies = new ArrayList<>();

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

            Policy p = new Policy(
                policyNumber, providerName, firstName, lastName,
                age, smokingStatus, height, weight
            );

            policies.add(p);

            
            if (smokingStatus.equalsIgnoreCase("smoker")) {
                smokerCount++;
            } else if (smokingStatus.equalsIgnoreCase("non-smoker")) {
                nonSmokerCount++;
            }
        }

        inputFile.close();

        
        for (Policy p : policies) {
            System.out.println(p);
            System.out.println();
        }

        
        System.out.println("Number of Smokers: " + smokerCount);
        System.out.println("Number of Non-Smokers: " + nonSmokerCount);
    }
}
