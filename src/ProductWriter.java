import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class ProductWriter {
    public static void main(String[] args) {
        ArrayList<String> products = new ArrayList<>();

        boolean more = true;
        while (more) {
            String id = SafeInput.getNonZeroLenString("Enter Product ID");
            String name = SafeInput.getNonZeroLenString("Enter Product Name");
            String desc = SafeInput.getNonZeroLenString("Enter Product Description");
            double cost = SafeInput.getDouble("Enter Product Cost");

            String record = String.format("%s, %s, %s, %.2f", id, name, desc, cost);
            products.add(record);

            more = SafeInput.getYNConfirm("Add another product?");
        }

        String fileName = SafeInput.getNonZeroLenString("Enter output file name (e.g. ProductTestData.txt)");
        Path file = Path.of(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            for (String rec : products) {
                writer.write(rec);
                writer.newLine();
            }
            System.out.println("File saved to " + file.toAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
