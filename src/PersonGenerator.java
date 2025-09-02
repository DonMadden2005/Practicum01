import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class PersonGenerator {
    public static void main(String[] args) {
        ArrayList<String> people = new ArrayList<>();

        boolean more = true;
        while (more) {
            String id = SafeInput.getNonZeroLenString("Enter ID");
            String first = SafeInput.getNonZeroLenString("Enter first name");
            String last = SafeInput.getNonZeroLenString("Enter last name");
            String title = SafeInput.getNonZeroLenString("Enter title (Mr., Mrs., Dr., etc.)");
            int yob = SafeInput.getInt("Enter year of birth");

            String record = String.format("%s, %s, %s, %s, %d", id, first, last, title, yob);
            people.add(record);

            more = SafeInput.getYNConfirm("Add another person?");
        }

        String fileName = SafeInput.getNonZeroLenString("Enter output file name (e.g. PersonTestData.txt)");
        Path file = Path.of(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            for (String rec : people) {
                writer.write(rec);
                writer.newLine();
            }
            System.out.println("File saved to " + file.toAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
