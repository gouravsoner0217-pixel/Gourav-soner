import java.util.Scanner;

public class meeting {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {   // outer loop for login system

            String role = Login.loginUser();

            if (role == null) {
                System.out.println("Program Closed.");
                break;
            }

            boolean exitProgram = false;

            while (!exitProgram) {

                System.out.println("\n<^.^>----------><|Welcome To Office Meeting Schedule|><---------<^.^>");
                System.out.println("1. Schedule Meeting");
                System.out.println("2. Update Meeting");
                System.out.println("3. Cancel Meeting");
                System.out.println("4. View Meetings");
                System.out.println("5. Logout");
                System.out.print("Enter your choice: ");

                // 🔥 Input Validation
                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input! Please enter a number.");
                    sc.nextLine(); // clear wrong input
                    continue;
                }

                int choice = sc.nextInt();
                sc.nextLine(); // clear buffer

                switch (choice) {

                    case 1:
                        if (role.equals("HR")) {
                            scheduleMeet.scheduleMeeting();
                            System.out.println("Meeting Scheduled Successfully");
                        } else {
                            System.out.println("Access Denied (HR only)");
                        }
                        break;

                    case 2:
                        if (role.equals("HR")) {
                            updatemeet.updateMeeting();
                        } else {
                            System.out.println("Access Denied (HR only)");
                        }
                        break;

                    case 3:
                        if (role.equals("HR")) {
                            canclemeet.cancelMeetingByTitle();
                        } else {
                            System.out.println("Access Denied (HR only)");
                        }
                        break;

                    case 4:
                        viewmeet.viewMeetings();
                        break;

                    case 5:
                        System.out.println("Logging out...");
                        System.out.println("----------------");
                        exitProgram = true;
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            }
        }
    }
}
