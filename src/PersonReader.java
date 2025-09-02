import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PersonReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser(".");
        String fileName = "";

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            fileName = chooser.getSelectedFile().getAbsolutePath();
        } else {
            System.out.println("No file selected. Exiting.");
            System.exit(0);
        }

        Path file = Path.of(fileName);

        System.out.printf("%-8s %-12s %-12s %-8s %-6s%n", "ID#", "First", "Last", "Title", "YOB");
        System.out.println("======================================================");

        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    String id = parts[0].trim();
                    String first = parts[1].trim();
                    String last = parts[2].trim();
                    String title = parts[3].trim();
                    String yob = parts[4].trim();
                    System.out.printf("%-8s %-12s %-12s %-8s %-6s%n", id, first, last, title, yob);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
