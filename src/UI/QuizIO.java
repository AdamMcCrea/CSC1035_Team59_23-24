package UI;

import QuizRecord.QuizRecord;
import QuizRecord.QuizRecordManager;
import user.User;
import question.*;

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

    private static int integerValidation(int var, String inputMessage, Scanner scanner) {
        System.out.println(inputMessage);
        try {
            var = scanner.nextInt();
            return var;
        } 
        catch (InputMismatchException e) {
            System.err.println("Please enter an integer");
            scanner.nextLine();
            return -1;
        }
    }

    public static String login(Scanner scanner, QuizRecord database) {
        String username = "";
        while (true) {
            do {
                username = stringValidation(username, "Enter your username\nIf you don't have an account then type 'return' to return to the menu", scanner);
            } 
            while (username.equals(""));

            if (username.toLowerCase().equals("return")) {
                return username;
            }

            for (int i = 0; i<database.getUsers().size(); i++) {
                if (database.getUsers().get(i).getUsername().equals(username)) {
                    return username;
                }
            }

            System.out.println("This username is not in the system, either enter a registered username or create a new account with the new username");
        }
    }

    public static String createAccount(Scanner scanner, QuizRecord database) {
        Boolean lowercase = false;
        Boolean uppercase = false;
        Boolean number = false;
        String username = "";
        while (!lowercase && !uppercase && !number) {
            do {
                username = stringValidation(username, "Create your username\nUsernames must be between 5 and 15 characters, and must include at least 1 lowercase letter, 1 uppercase letter, and 1 number\n If you already have an account then type 'return to return to the menu", scanner);
            } 
            while (username.equals(""));

            if (username.toLowerCase().equals("return")) {
                return username;
            }

            Boolean registeredUsername = false;
            for (int i = 0; i<database.getUsers().size(); i++) {
                if (database.getUsers().get(i).getUsername().equals(username)) {
                    System.out.println("This username is already on the system, either create a new username or log in with the current one");
                    registeredUsername = true;
                }
            }

            if (username.length() >=5 && username.length() <= 15 && !registeredUsername) {
                for (int i = 0; i<username.length(); i++) {
                    if ((int) username.charAt(i) >= 97 && (int) username.charAt(i) <= 122) {
                        lowercase = true;
                    }
                    else if ((int) username.charAt(i) >= 65 && (int) username.charAt(i) <= 90) {
                        uppercase = true;
                    }
                    else if ((int) username.charAt(i) >= 48 && (int) username.charAt(i) <= 57) {
                        number = true;
                    }
                }
                if (!lowercase || !uppercase || !number) {
                    System.out.println("Ensure that your username is between 5 and 15 characters, and that it contains at least 1 lowercase letter, 1 uppercase letter, and 1 number");
                    scanner.nextLine();
                }
            }
        }
        
        return username; 
    }
    
    public static void printMenu() {
        System.out.println("Please select an option from the following:\n");
        System.out.println("1: Add a quesiton to the database");
        System.out.println("2: Remove a question from the database");
        System.out.println("3: Modify a question in the database\n");
        System.out.println("4: Generate and start a new quiz");
        System.out.println("5: Generate and start a revision quiz\n");
        System.out.println("6: Give a summary of your performance on a previous quiz");
        System.out.println("7: View your summary table");
        System.out.println("8: Give a detailed summary of your performace on a previous quiz");
        System.out.println("9: Generate a pen and paper version of a previous quiz\n");
        System.out.println("0: Exit\n");
    }

    public static void main(String[] args) {
        QuizRecord database = QuizRecordManager.getInstance();
        Boolean loginCheckBoolean = false;
        Scanner scanner = new Scanner(System.in);
        while (!loginCheckBoolean) {
            System.out.println("Do you already have an account?");
            String loginCheckString = "";
            String username = "";
            User user;

            while (!loginCheckBoolean) {
                loginCheckString = stringValidation(loginCheckString, "Do you already have an account?", scanner).toLowerCase();
                if (loginCheckString.equals("yes")) {
                    username = login(scanner, database);
                    if (!username.equals("return")) {
                        for (int i=0; i<database.getUsers().size(); i++) {
                            if (database.getUsers().get(i).getUsername().equals(username)) {
                                user = database.getUsers().get(i);
                            }
                        }
                        loginCheckBoolean = true;
                    }
                }
                else if (loginCheckString.equals("no")) {
                    username = createAccount(scanner, database);
                    if (!username.equals("return")) {
                        user = User.addUser(username);
                        loginCheckBoolean = true;
                    }
                }
                else {
                    System.out.println("Please enter either yes or no");
                    scanner.nextLine();
                }
            }
        }
        

        Boolean exitProgram = false;
        while (!exitProgram) {
            printMenu();
            int userChoice = -1;
            try {
                userChoice = scanner.nextInt();
                if (userChoice >= 0 && userChoice <= 9) {
                    switch (userChoice) {
                        case 0:
                            // write everything to file
                            exitProgram = true;
                            break;
                        
                        case 1:
                            // add question
                            break;
                        
                        case 2:
                            // remove question
                            break;
                        
                        case 3:
                            // modify question
                            break;
                        
                        case 4:
                            // new quiz
                            break;
                        
                        case 5:
                            // revision quiz
                            break;
                        
                        case 6:
                            // summary of quiz performance
                            break;
                        
                        case 7:
                            // performance table
                            break;
                        
                        case 8:
                            // detailed summary of quiz
                            break;
                        
                        case 9:
                            // pen/paper version of quiz
                            break;
                        
                        default:
                            System.out.println("Please select a valid option");
                            break;
                    }
                }
                else {
                    System.out.println("Please select a valid option");
                }
            } 
            catch (InputMismatchException e) {
                System.err.println("Please enter an integer");
                scanner.nextLine();
            }
        }
    }
}
