
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Candidate Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Percentage: ");
        double percentage = scanner.nextDouble();

        System.out.print("Enter Number of Backlogs: ");
        int backlogs = scanner.nextInt();

        System.out.print("Enter Graduation Year: ");
        int graduationYear = scanner.nextInt();

        System.out.print("Enter Number of Skills: ");
        int skillCount = scanner.nextInt();
        String[] skills = new String[skillCount];
        if (skillCount > 0) {
            System.out.print("Enter Skills (space-separated): ");
            for (int i = 0; i < skills.length; i++) {
                skills[i] = scanner.next();
            }
        }
        scanner.nextLine(); // consume leftover newline

        Candidate candidate = new Candidate(name, percentage, backlogs, graduationYear, skills);

        System.out.print("\nEnter Number of Jobs: ");
        int jobCount = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline

        Job[] jobs = new Job[jobCount];
        for (int i = 0; i < jobCount; i++) {
            System.out.println("\n--- Enter Details for Job " + (i + 1) + " ---");
            System.out.print("Enter Company Name: ");
            String company = scanner.nextLine().trim();

            System.out.print("Enter Role: ");
            String role = scanner.nextLine().trim();

            System.out.print("Enter Minimum Percentage: ");
            double minPercentage = scanner.nextDouble();

            System.out.print("Enter Maximum Backlogs: ");
            int maxBacklogs = scanner.nextInt();

            System.out.print("Enter Required Graduation Year: ");
            int reqGraduationYear = scanner.nextInt();

            System.out.print("Enter Number of Required Skills: ");
            int reqSkillCount = scanner.nextInt();
            String[] reqSkills = new String[reqSkillCount];
            if (reqSkillCount > 0) {
                System.out.print("Enter Required Skills (space-separated): ");
                for (int j = 0; j < reqSkillCount; j++) {
                    reqSkills[j] = scanner.next();
                }
            }
            scanner.nextLine(); // consume leftover newline

            jobs[i] = new Job(company, role, minPercentage, maxBacklogs, reqGraduationYear, reqSkills);
        }

        if (jobs.length == 0) {
            System.out.println("\nNo jobs available to evaluate.");
            scanner.close();
            return;
        }

        System.out.println();
        System.out.println("AVAILABLE JOBS");
        for (int i = 0; i < jobs.length; i++) {
            System.out.println((i + 1) + ". " + jobs[i].getCompany() + " - " + jobs[i].getRole());
        }

        System.out.print("Select Job Number: ");
        int selectedJobNumber = scanner.nextInt();
        if (selectedJobNumber < 1 || selectedJobNumber > jobs.length) {
            System.out.println("Invalid job selection.");
            scanner.close();
            return;
        }

        Job selectedJob = jobs[selectedJobNumber - 1];
        System.out.println();
        System.out.println("================================");
        System.out.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("================================");
        System.out.println();
        System.out.println("Candidate: " + candidate.getName());
        System.out.println("Company: " + selectedJob.getCompany());
        System.out.println("Role: " + selectedJob.getRole());
        System.out.println();

        EligibilityChecker check = new EligibilityChecker();
        boolean eligible = check.evaluate(candidate, selectedJob);

        String res = eligible ? "ELIGIBLE" : "NOT ELIGIBLE";
        System.out.println("Final Result : " + res);
        scanner.close();
    }
}