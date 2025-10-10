import java.util.Scanner;

public class Quiz {
    public static void main() {
        System.out.println("what is your name?");
        Scanner scanner = new Scanner(System.in);
        String userInput = scanner.next();
        System.out.println(userInput + " is a nice name.");
    }
}
