import java.util.Scanner;

public class EvenOddChecker {

    public static void main(String[] args) {

        // Static value test
        int staticNumber = 27;
        checkAndPrint(staticNumber);

        // User input
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEnter an integer: ");

        // Input validation
        if (!scanner.hasNextInt()) {
            System.out.println("Error: Please enter integers only.");
            return;
        }

        int userNumber = scanner.nextInt();
        checkAndPrint(userNumber);

        scanner.close();
    }

    // Method to check even or odd
    private static void checkAndPrint(int number) {
        String result = (number % 2 == 0) ? "Even" : "Odd";
        System.out.println(number + " is " + result);
    }
}
