import java.io.*;
public class viewmeet {
 static final String FILE_NAME = "meetings.txt";
//  View all meetings from file
    public static void viewMeetings() {

        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            System.out.println("\n====== Scheduled Meetings ======");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();

        } catch (IOException e) {
            System.out.println("No meetings found!");
        }
    }
}
  