import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class scheduleMeet {

    private static final String FILE_NAME = "meetings.txt";
  
    public static void scheduleMeeting() {
        Scanner sc = new Scanner(System.in);

        try {
            FileWriter fw = new FileWriter(FILE_NAME, true); // append mode

            System.out.print("Enter Meeting Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Date (DD-MM-YYYY): ");
            String date = sc.nextLine();

            System.out.print("Enter Time (HH:MM): ");
            String time = sc.nextLine();

            System.out.print("Enter AM or PM: ");
            String period = sc.nextLine().trim().toUpperCase();

            // Simple validation
            if (!period.equals("AM") && !period.equals("PM")) {
                System.out.println("Invalid time format! Defaulting to AM.");
                period = "AM";
            }

            System.out.print("Enter Venue: ");
            String venue = sc.nextLine();

            fw.write("Title : " + title + "\n");
            fw.write("Date  : " + date + "\n");
            fw.write("Time  : " + time + " " + period + "\n");
            fw.write("Venue : " + venue + "\n");
            fw.write("-----------------------------\n");

            fw.close();
            System.out.println("Meeting saved to file successfully ");

        } catch (IOException e) {
            System.out.println("Error while saving meeting!");
        }
    }
}
