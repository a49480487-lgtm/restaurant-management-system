import java.util.Locale;
import java.util.Scanner;

public class ConsoleInput {
    static Scanner scanner = new Scanner(System.in);

    static void close() {
        scanner.close();
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            }
            System.out.println("Invalid input. Please enter a whole number.");
            scanner.nextLine();
        }
    }

    static int readPositiveInt(String prompt) {
        int value = readInt(prompt);
        while (value <= 0) {
            System.out.println("Please enter a quantity greater than zero.");
            value = readInt(prompt);
        }
        return value;
    }

    static double readPositivePrice(String prompt) {
        scanner.useLocale(Locale.US);
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine();
                if (value > 0 && !Double.isInfinite(value) && !Double.isNaN(value)) {
                    return value;
                }
                System.out.println("Price must be a positive number.");
            } else {
                System.out.println("Invalid price. Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    static String readNonEmptyText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (value.length() > 0) return value;
            System.out.println("This field cannot be empty.");
        }
    }
}
