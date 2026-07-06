import java.util.Scanner;

public class Input {

    private final Scanner scanner;

    public Input(Scanner scanner) {
        this.scanner = scanner;
    }

    public int receive(int minimum, int maximum) {
        while (true) {

            if (scanner.hasNextInt()) {
                int typed = scanner.nextInt();
                scanner.nextLine(); // consumes leftover Enter

                if (typed >= minimum && typed <= maximum) {
                    return typed;
                }

                System.out.println(
                        "Error. Please enter a number between "
                                + minimum + " and " + maximum + "."
                );
            } else {
                String invalidInput = scanner.nextLine();

                System.out.println(
                        "Error. \"" + invalidInput
                                + "\" is not a valid integer."
                );
            }
        }
    }

    public int receiveInt() {
        while (true) {

            if (scanner.hasNextInt()) {
                int typed = scanner.nextInt();
                scanner.nextLine(); // consumes leftover Enter
                return typed;
            }

            String invalidInput = scanner.nextLine();

            System.out.println(
                    "Error. \"" + invalidInput
                            + "\" is not a valid integer."
            );
        }
    }

    public int receiveNonNegative() {
        while (true) {
            int typed = receiveInt();

            if (typed >= 0) {
                return typed;
            }

            System.out.println(
                    "Error. Please enter zero or a positive integer."
            );
        }
    }

    public int receivePositive() {
        while (true) {
            int typed = receiveInt();

            if (typed > 0) {
                return typed;
            }

            System.out.println(
                    "Error. Please enter a positive integer."
            );
        }
    }
}