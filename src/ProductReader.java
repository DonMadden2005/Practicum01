import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ProductReader {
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

        System.out.printf("%-8s %-15s %-30s %-10s%n", "ID#", "Name", "Description", "Cost");
        System.out.println("===============================================================");

        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String id = parts[0].trim();
                    String name = parts[1].trim();
                    String desc = parts[2].trim();
                    String cost = parts[3].trim();
                    System.out.printf("%-8s %-15s %-30s %-10s%n", id, name, desc, cost);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
