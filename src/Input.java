import java.util.Scanner;

public class Input {
    private final Scanner scanner;
    public Input() {
        scanner = new Scanner(System.in);
    }
    public String getValidString(String message) {
        String input;
        while (true) {
            System.out.print(message + ": ");
            input = scanner.nextLine().trim();
            if(input.isEmpty()) System.out.println("Input must not be empty!");
            else break;
        }
        return input;
    }
    public void close() {
        scanner.close();
    }
}
