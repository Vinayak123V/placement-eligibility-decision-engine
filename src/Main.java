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
        scanner.nextLine(); // consume leftover newline

        System.out.print("Enter your Skills: ");
        String skillsInput = scanner.nextLine().trim();
        String[] skills = skillsInput.isEmpty() ? new String[0] : skillsInput.split("\\s+");

        Candidate candidate = new Candidate(name, percentage, backlogs, graduationYear, skills);
        String[] requiredSkills = {
                "Java", "SQL"

        };
        Job job = new Job("Infosys", "Java Developer", 65.0, 0, 2026, requiredSkills);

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

        EligibilityChecker e = new EligibilityChecker();
        boolean eligible = e.evaluate(candidate, job);
        System.out.println("Final Result : " + (eligible ? "ELIGIBLE" : "NOT ELIGIBLE"));
        System.out.println("====================================");

        scanner.close();
    }
}