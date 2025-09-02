import java.util.Scanner;

public class SafeInput {
    private static Scanner in = new Scanner(System.in);

    public static String getNonZeroLenString(String prompt) {
        String input = "";
        do {
            System.out.print(prompt + ": ");
            input = in.nextLine().trim();
        } while (input.length() == 0);
        return input;
    }

    public static int getInt(String prompt) {
        int result = 0;
        boolean done = false;
        while (!done) {
            System.out.print(prompt + ": ");
            if (in.hasNextInt()) {
                result = in.nextInt();
                in.nextLine(); // clear buffer
                done = true;
            } else {
                System.out.println("Invalid integer. Try again.");
                in.nextLine(); // clear bad input
            }
        }
        return result;
    }

    public static double getDouble(String prompt) {
        double result = 0;
        boolean done = false;
        while (!done) {
            System.out.print(prompt + ": ");
            if (in.hasNextDouble()) {
                result = in.nextDouble();
                in.nextLine(); // clear buffer
                done = true;
            } else {
                System.out.println("Invalid number. Try again.");
                in.nextLine();
            }
        }
        return result;
    }

    public static boolean getYNConfirm(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt + " [Y/N]: ");
            input = in.nextLine().trim().toUpperCase();
            if (input.equals("Y")) return true;
            if (input.equals("N")) return false;
            System.out.println("Please enter Y or N.");
        }
    }
}