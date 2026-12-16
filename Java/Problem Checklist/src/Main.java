import java.util.*;

public class Main {

    private static final Scanner input = new Scanner(System.in);

    private static final ProblemChecklist checklist = new ProblemChecklist();

    public static void main(String[] args) {

        boolean running = true;

        System.out.println("WELCOME TO PROBLEM CHECKLIST");

        while (running) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Add a Problem");
            System.out.println("2. Solve/Remove a Problem");
            System.out.println("3. List All Problems");
            System.out.println("4. Close Problem Checklist");
            System.out.println("===============================");

            System.out.print("Choose an option: ");

            String choice = input.nextLine().trim();

            switch (choice) {

                case "1":
                    addProblem();
                    break;

                case "2":
                    removeProblem();
                    break;

                case "3":
                    listProblems();
                    break;

                case "4":
                    running = false;
                    System.out.println(
                            "Problem Checklist Closed. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        input.close();
    }

    private static ProblemChecklist.Category selectCategory() {

        ProblemChecklist.Category[] categories = ProblemChecklist.Category.values();

        System.out.println("\nSelect Problem Category:");

        for (int count = 0; count < categories.length; count++) {
            System.out.println((count + 1) + ". " + categories[count]);
        }

        System.out.print("Choose category: ");

        String choice = input.nextLine().trim();

        try {
            int selected = Integer.parseInt(choice);

            if (selected < 1 || selected > categories.length) {
                System.out.println("Invalid category.");
                return null;
            }

            return categories[selected - 1];

        } catch (NumberFormatException e) {

            System.out.println("Please enter a valid number.");
            return null;
        }
    }

    private static void addProblem() {

        ProblemChecklist.Category category = selectCategory();

        if (category == null) {
            return;
        }

        System.out.print("Enter problem name: ");

        String name = input.nextLine();

        if (checklist.addProblem(category, name)) {

            System.out.println("Problem added successfully!");

        } else {

            System.out.println(
                    "Unable to add problem. Check the name or duplicate entry.");
        }
    }

    private static void removeProblem() {

        if (checklist.isEmpty()) {
            System.out.println("There are no problems to solve.");
            return;
        }

        ProblemChecklist.Category category = selectCategory();

        if (category == null) {
            return;
        }

        System.out.print("Enter the problem name to remove: ");

        String name = input.nextLine();

        if (checklist.removeProblem(category, name)) {

            System.out.println("Problem solved and removed successfully!");

        } else {

            System.out.println("Problem not found in the selected category.");
        }
    }


    private static void listProblems() {

        Map<ProblemChecklist.Category, List<String>> allProblems = checklist.getAllProblems();

        if (checklist.isEmpty()) {
            System.out.println("\nYour Problem Checklist is empty.");
            return;
        }

        System.out.println("\n========== ALL PROBLEMS ==========");

        for (ProblemChecklist.Category category : ProblemChecklist.Category.values()) {

            List<String> categoryProblems = allProblems.get(category);

            if (!categoryProblems.isEmpty()) {

                System.out.println("\n" + category);

                for (int count = 0; count < categoryProblems.size(); count++) {

                    System.out.println(
                            (count + 1) + ". " + categoryProblems.get(count));
                }
            }
        }

        System.out.println("\n==================================");
    }
}