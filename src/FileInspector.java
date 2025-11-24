import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileInspector {

    public static void main(String[] args) {

        // JFileChooser starts in the src directory
        JFileChooser chooser = new JFileChooser(new File("src"));
        int response = chooser.showOpenDialog(null);

        if (response == JFileChooser.APPROVE_OPTION) {

            File selectedFile = chooser.getSelectedFile();

            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            System.out.println("----- FILE CONTENTS -----");

            try {
                Scanner scanner = new Scanner(selectedFile);

                while (scanner.hasNextLine()) {
                    String line = scanner.nextLine();
                    System.out.println(line);

                    // Count lines
                    lineCount++;

                    // Count words
                    if (!line.trim().isEmpty()) {
                        String[] words = line.trim().split("\\s+");
                        wordCount += words.length;
                    }

                    // Count characters
                    charCount += line.length();
                }

                scanner.close();

                // Summary report
                System.out.println("\n----- SUMMARY REPORT -----");
                System.out.println("File Name: " + selectedFile.getName());
                System.out.println("Number of Lines: " + lineCount);
                System.out.println("Number of Words: " + wordCount);
                System.out.println("Number of Characters: " + charCount);

            } catch (FileNotFoundException e) {
                System.out.println("Error: File not found.");
            }

        } else {
            System.out.println("No file selected.");
        }
    }
}

