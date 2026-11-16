import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        TV tv = new TV();

        String choice = "";

        while (!choice.equals("6")) {

            System.out.println("""
            ===== TELEVISION =====
            Current Channel: """ + tv.getCurrentChannel()+ """

            1. Next Channel
            2. Previous Channel
            3. Input Channel Number
            4. Random Channel
            5. Display Current Channel
            6. Turn Off TV"

            Enter your choice: """);
            choice = input.nextLine();

            switch (choice) {

                case "1":
                    tv.nextChannel();
                    System.out.println("Now showing channel: " + tv.getCurrentChannel());
                    break;

                case "2":
                    tv.previousChannel();
                    System.out.println("Now showing channel: " + tv.getCurrentChannel());
                    break;

                case "3":
                    System.out.print("Enter channel number (1-13): ");
                    int channel = Integer.parseInt(input.nextLine());

                    if (tv.inputChannel(channel)) {
                        System.out.println("Channel changed to: " + tv.getCurrentChannel());
                    } else {
                        System.out.println("Invalid channel. Please enter a number between 1 and 13.");
                    }
                    break;

                case "4":
                    tv.randomChannel();
                    System.out.println("Random channel selected: " + tv.getCurrentChannel());
                    break;

                case "5":
                    System.out.println("Current channel: " + tv.getCurrentChannel());
                    break;

                case "6":
                    System.out.println("Turning off television...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        input.close();
        System.out.println("Television turned off.");
    }
}