import java.util.ArrayList;
import java.util.Scanner;

public class Project_tkeyah_nowell {

    public static void main(String[] args) {

        Scanner inputFile = new Scanner(System.in); 
        ArrayList<Policy> policies = new ArrayList<>();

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
        }

        inputFile.close();

        for (Policy p : policies) {
            System.out.println(p);
            System.out.println();
        }
    }
}

