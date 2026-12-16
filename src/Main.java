import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read candidate details with prompts
        System.out.print("Enter Candidate Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Percentage: ");
        double percentage = scanner.nextDouble();

        System.out.print("Enter Number of Backlogs: ");
        int backlogs = scanner.nextInt();

        System.out.print("Enter Graduation Year: ");
        int graduationYear = scanner.nextInt();

        Candidate candidate = new Candidate(name, percentage, backlogs, graduationYear);
        Job job = new Job("Infosys", "Java Developer", 65.0, 0, 2026);

        // Evaluate criteria
        boolean percentagePass = candidate.getPercentage() >= job.getMinimumPercentage();
        boolean backlogPass = candidate.getBacklogs() <= job.getMaximumBacklogs();
        boolean yearPass = candidate.getGraduationYear() == job.getRequiredGraduationYear();
        boolean eligible = percentagePass && backlogPass && yearPass;

        // Display formatted output
        System.out.println();
        System.out.println("====================================");
        System.out.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("====================================");
        System.out.println();
        System.out.println("Candidate : " + candidate.getName());
        System.out.println("Company   : " + job.getCompany());
        System.out.println("Role      : " + job.getRole());
        System.out.println();
        System.out.println("Percentage      : " + (percentagePass ? "PASS" : "FAIL"));
        System.out.println("Backlogs        : " + (backlogPass ? "PASS" : "FAIL"));
        System.out.println("Graduation Year : " + (yearPass ? "PASS" : "FAIL"));
        System.out.println();
        System.out.println("Final Result : " + (eligible ? "ELIGIBLE" : "NOT ELIGIBLE"));
        System.out.println("====================================");

        scanner.close();
    }
}