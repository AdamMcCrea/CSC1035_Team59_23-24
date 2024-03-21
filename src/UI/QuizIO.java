package UI;

import java.util.*;

public class QuizIO {

    private static String stringValidation(String var, String inputMessage, Scanner scanner) {
        System.out.println(inputMessage);
        try {
            var = scanner.nextLine();
            return var;
        }
        catch (InputMismatchException e) {
            System.err.println("Please enter a string");
            scanner.nextLine();
            return "";
        }
    }
}
