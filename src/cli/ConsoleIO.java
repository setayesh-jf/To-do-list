package cli;


import java.util.Scanner;

public final class ConsoleIO {

    private final Scanner scanner = new Scanner(System.in);

    public void println(String message) {
        System.out.println(message);
    }

    public String readLine(String message) {
        System.out.print(message + ": ");
        return scanner.nextLine();
    }

    public int readInt(String message) {
        while (true) {
            try {
                return Integer.parseInt(readLine(message).trim());
            } catch (NumberFormatException exception) {
                println("Please enter a valid number.");
            }
        }
    }

    public boolean confirm(String prompt) {
        while (true) {
            String answer = readLine(prompt + " (y/n)");

            if (answer.equalsIgnoreCase("y")
                    || answer.equalsIgnoreCase("yes")) {
                return true;
            }

            if (answer.equalsIgnoreCase("n")
                    || answer.equalsIgnoreCase("no")) {
                return false;
            }

            println("Please enter y or n.");
        }
    }
}
