import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

public class canclemeet {

    public static void cancelMeetingByTitle() {

        Scanner sc = new Scanner(System.in);

        File inputFile = new File("meetings.txt");

        if (!inputFile.exists()) {
            System.out.println("No meetings found to cancel.");
            return;
        }

        String titleToCancel;

        // 🔥 Title input validation loop
        while (true) {
            System.out.print("Enter meeting title to cancel: ");
            titleToCancel = sc.nextLine().trim();

            if (titleToCancel.isEmpty()) {
                System.out.println("Title cannot be empty. Try again.");
            } else {
                break;
            }
        }

        File tempFile = new File("temp.txt");

        boolean found = false;
        boolean skipBlock = false;
        boolean confirmCancel = false;

        try (
            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile))
        ) {
            String line;

            while ((line = br.readLine()) != null) {

                if (line.trim().equalsIgnoreCase("Title : " + titleToCancel)) {

                    found = true;

                    // 🔥 Confirmation validation loop
                    while (true) {
                        System.out.print("Do you really want to cancel this meeting? (yes/no): ");
                        String choice = sc.nextLine().trim();

                        if (choice.equalsIgnoreCase("yes")) {
                            confirmCancel = true;
                            skipBlock = true;
                            break;
                        } 
                        else if (choice.equalsIgnoreCase("no")) {
                            bw.write(line);
                            bw.newLine();
                            break;
                        } 
                        else {
                            System.out.println("Invalid input! Please type yes or no.");
                        }
                    }

                    continue;
                }

                if (skipBlock && line.startsWith("-----------------------------")) {
                    skipBlock = false;
                    continue;
                }

                if (skipBlock) {
                    continue;
                }

                bw.write(line);
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error while processing file.");
            return;
        }

        if (!found) {
            System.out.println("Meeting not found.");
            tempFile.delete();
            return;
        }

        if (!confirmCancel) {
            System.out.println("Meeting cancellation aborted.");
            tempFile.delete();
            return;
        }

        try {
            Files.delete(inputFile.toPath());
            Files.move(
                tempFile.toPath(),
                inputFile.toPath(),
                StandardCopyOption.REPLACE_EXISTING
            );
        } catch (IOException e) {
            System.out.println("Error while replacing file.");
            return;
        }

        System.out.println("Meeting cancelled successfully.");
    }
}
