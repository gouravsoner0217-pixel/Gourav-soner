import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

public class updatemeet {

    static final String FILE_NAME = "meetings.txt";

    public static void updateMeeting() {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Meeting Title to update: ");
        String searchTitle = sc.nextLine().trim();

        File inputFile = new File(FILE_NAME);
        File tempFile = new File("temp.txt");

        boolean found = false;
        boolean inBlock = false;

        String newDate = null, newTime = null, newVenue = null;

        try (
            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile))
        ) {
            String line;

            while ((line = br.readLine()) != null) {

                //  TITLE MATCH (flexible)
                if (line.toLowerCase().startsWith("title :")
                        && line.toLowerCase().contains(searchTitle.toLowerCase())) {

                    found = true;

                    System.out.print("Meeting found. Do you want to update it? (yes/no): ");
                    if (!sc.nextLine().equalsIgnoreCase("yes")) {
                        bw.write(line);
                        bw.newLine();
                        continue;
                    }

                    inBlock = true;
                    bw.write(line);
                    bw.newLine();

                    boolean updateMore = true;

                    while (updateMore) {
                        System.out.println("\n1.Date  2.Time  3.Venue  4.All");
                        System.out.print("Choice: ");
                        int ch = sc.nextInt();
                        sc.nextLine();

                        if (ch == 1 || ch == 4) {
                            System.out.print("New Date: ");
                            newDate = sc.nextLine();
                        }
                        if (ch == 2 || ch == 4) {
                            System.out.print("New Time: ");
                            newTime = sc.nextLine();
                            System.out.print("AM or PM: ");
                             String amPm = sc.nextLine().toUpperCase();

                          newTime = newTime + " " + amPm;

                        }
                        if (ch == 3 || ch == 4) {
                            System.out.print("New Venue: ");
                            newVenue = sc.nextLine();
                        }

                        System.out.print("Do you want to update anything else? (yes/no): ");
                        updateMore = sc.nextLine().equalsIgnoreCase("yes");
                    }

                    System.out.print("Confirm final update (yes/no): ");
                    if (!sc.nextLine().equalsIgnoreCase("yes")) {
                        newDate = newTime = newVenue = null; // rollback
                        System.out.println("Update cancelled ");
                    } else {
                        System.out.println("Update confirmed ");
                    }

                    continue;
                }

                //  INSIDE TARGET BLOCK
                if (inBlock) {

                    if (line.startsWith("Date")) {
                        bw.write("Date  : " + (newDate != null ? newDate : line.split(":")[1].trim()));
                        bw.newLine();
                        continue;
                    }

                    if (line.startsWith("Time")) {
                        bw.write("Time  : " + (newTime != null ? newTime : line.split(":")[1].trim()));
                        bw.newLine();
                        continue;
                    }

                    if (line.startsWith("Venue")) {
                        bw.write("Venue : " + (newVenue != null ? newVenue : line.split(":")[1].trim()));
                        bw.newLine();
                        continue;
                    }

                    //  END OF BLOCK
                    if (line.startsWith("-----------------------------")) {
                        inBlock = false;
                        bw.write(line);
                        bw.newLine();
                        continue;
                    }
                }

                //  NORMAL WRITE
                bw.write(line);
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("File error");
            return;
        }

        if (!found) {
            System.out.println("Meeting not found ");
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
            System.out.println("File replace error");
            return;
        }

        System.out.println("Meeting updated successfully ");
    }
}
