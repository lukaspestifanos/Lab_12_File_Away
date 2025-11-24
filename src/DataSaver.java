import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DataSaver {

    public static void main(String[] args) {

        ArrayList<String> records = new ArrayList<>();

        boolean keepGoing = true;
        int idCounter = 1;  // Used to auto-generate 6-digit zero-padded ID

        System.out.println("=== DATA ENTRY PROGRAM ===");

        while (keepGoing) {

            String first = SafeInput.getNonZeroLenString("Enter First Name");
            String last = SafeInput.getNonZeroLenString("Enter Last Name");

            // Auto-generate ID number
            String id = String.format("%06d", idCounter);
            idCounter++;

            String email = SafeInput.getNonZeroLenString("Enter Email");
            int yob = SafeInput.getRangedInt("Enter Year of Birth", 1900, 2030);

            // CSV format record
            String record = first + "," + last + "," + id + "," + email + "," + yob;
            records.add(record);

            keepGoing = SafeInput.getYNConfirm("Add another record");
        }

        // Ask user for file name
        String fileName = SafeInput.getNonZeroLenString("Enter file name (without extension)");
        fileName = fileName + ".csv";

        // Save into src directory
        File outFile = new File("src/" + fileName);

        try {
            FileWriter writer = new FileWriter(outFile);

            for (String rec : records) {
                writer.write(rec + "\n");
            }

            writer.close();
            System.out.println("File saved successfully: " + outFile.getAbsolutePath());

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }
}
