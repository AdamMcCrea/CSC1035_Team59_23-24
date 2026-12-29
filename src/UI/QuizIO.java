/*
 * need to test from 5-10 once user class is fixed
 * fix any code that needs fixing (if any)
 * write reports
 * submit
 */


package UI;

import QuizRecord.QuizRecord;
import QuizRecord.QuizRecordManager;
import user.User;
import user.UserImpl;
import question.*;
import question.Question.Type;
import quiz.Quiz;

import java.io.IOException;
import java.util.*;

/**
 * This class handles user input and allows the user to interact with the program and run commands.
 * @author Jake Stephenson
 */

public class QuizIO {

    /**
     * Outputs the prompt for the user input, returns the user's input if the input is a string, 
     * displays an error message and returns an empty string if the user input is not a string
     * @param inputMessage - The message that is displayed to the console to prompt user input
     * @param scanner - The scanner that takes in user input
     * @return - Returns the input for the user if given as a string, returns an empty string if
     * given as any other data type
     * @author - Jake Stephenson
     */
    private static String stringValidation(String inputMessage, Scanner scanner) {
        System.out.println(inputMessage);
        try {
            return scanner.nextLine();
        }
        catch (InputMismatchException e) {
            System.err.println("Please enter a string");
            scanner.nextLine();
            return "";
        }
    }

    /**
     * Outputs the prompt for the user input, returns the user's input if the input is an integer, 
     * displays an error message and returns -1 if the user input is not an integer
     * @param inputMessage - The message that is displayed to the console to prompt user input
     * @param scanner - The scanner that takes in user input
     * @return - Returns the input for the user if given as an integer, returns -1 if given as any
     * other data type
     * @author - Jake Stephenson
     */
    private static int integerValidation(String inputMessage, Scanner scanner) {
        System.out.println(inputMessage);
        try {
            int temp = scanner.nextInt();
            scanner.nextLine();
            return temp;
        } 
        catch (InputMismatchException e) {
            System.err.println("Please enter an integer");
            scanner.nextLine();
            return -1;
        }
    }

    /**
     * Allows the user to log into an existing account in the database
     * @param scanner - The scanner that takes in user input
     * @param database - The current database object in use
     * @return - Returns a string of the username of the user
     * @author - Jake Stephenson
     */
    public static String login(Scanner scanner, QuizRecord database) {
        String username = "";
        while (true) {
            do {
                username = stringValidation("Enter your username\nIf you don't have an account then type 'return' to return to the menu", scanner);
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

    /**
     * Allows the user to create a new account in the database
     * @param scanner - The scanner that takes in user input
     * @param database - The current database object in use
     * @return - Returns a string of the new username created
     * @author - Jake Stephenson
     */
    public static String createAccount(Scanner scanner, QuizRecord database) {
        Boolean lowercase = false;
        Boolean uppercase = false;
        Boolean number = false;
        String username = "";
        while (!lowercase && !uppercase && !number) {
            do {
                username = stringValidation("Create your username\nUsernames must be between 5 and 15 characters, and must include at least 1 lowercase letter, 1 uppercase letter, and 1 number\nIf you already have an account then type 'return to return to the menu", scanner);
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
    
    /**
     * Prints CLI menu for user to input commands to
     * @author - Jake Stephenson
     */
    public static void printMenu() {
        System.out.println("Please select an option from the following:\n");
        System.out.println("1: Add a question to the database");
        System.out.println("2: Remove a question from the database");
        System.out.println("3: Modify a question in the database");
        System.out.println("4: List all current questions\n");
        System.out.println("5: Generate and start a new quiz");
        System.out.println("6: Generate and start a revision quiz\n");
        System.out.println("7: Give a summary of your performance on all previous quizzes");
        System.out.println("8: View your summary table");
        System.out.println("9: Give a detailed summary of your performance on a previous quiz");
        System.out.println("10: Generate a pen and paper version of a previous quiz\n");
        System.out.println("0: Exit\n");
    }

    /**
     * Allows user to select a command and run the respective method from another class to run command Tests

     * @author - Jake Stephenson
     */
    public static void main(String[] args) {
        User user = null;
        QuizRecord database = QuizRecordManager.getInstance();

        try {
            database.loadQuestions();
        }
        catch (IOException | ClassNotFoundException e) {
            System.err.println("Warning: Error loading questions - " + e.getMessage());
        }

        try {
            database.loadUsers();
        } 
        catch (IOException | ClassNotFoundException e) {
            System.err.println("Warning: Error loading users - " + e.getMessage());
        }

        Boolean loginCheckBoolean = false;
        Scanner scanner = new Scanner(System.in);
        while (!loginCheckBoolean) {
            String loginCheckString = "";
            String username = "";

            while (!loginCheckBoolean) {
                loginCheckString = stringValidation("Do you already have an account?", scanner).toLowerCase();
                if (loginCheckString.equals("yes")) {
                    username = login(scanner, database);
                    if (!username.equals("return")) {
                        for (int i=0; i<database.getUsers().size(); i++) {
                            if (database.getUsers().get(i).getUsername().equals(username)) {
                                user = database.getUsers().get(i);
                                loginCheckBoolean = true;
                            }
                        }
                    }
                }
                else if (loginCheckString.equals("no")) {
                    username = createAccount(scanner, database);
                    if (!username.equals("return")) {
                        user = UserImpl.getInstance(username);
                        loginCheckBoolean = true;
                    }
                }
                else {
                    System.out.println("Please enter either yes or no");
                }
            }
        }
        

        Boolean exitProgram = false;
        while (!exitProgram) {
            printMenu();
            int userChoice = -1;
            try {
                userChoice = scanner.nextInt();
                scanner.nextLine();
                if (userChoice >= 0 && userChoice <= 10) {
                    switch (userChoice) {
                        case 0:
                            database.removeUser(user.getUsername());
                            database.addUser(user);

                            try {
                                database.writeQuestions();
                            }
                            catch (IOException e) {
                                System.err.println("Warning: Error writing questions - " + e.getMessage());
                            }
                    
                            try {
                                database.writeUsers();
                            } 
                            catch (IOException e) {
                                System.err.println("Warning: Error writing users - " + e.getMessage());
                            }

                            exitProgram = true;
                            break;
                        
                        case 1:
                            String questionType = "";
                            Boolean addedQuestion = false;
                            while (!addedQuestion) {
                                do {
                                    questionType = stringValidation("Would you like to add a free response or multiple choice question?", scanner).toLowerCase();
                                } 
                                while (questionType .equals(""));

                                if (questionType.equals("free response")) {
                                    int id;
                                    if (database.getQuestions().isEmpty()) {
                                        id = 1;
                                    }
                                    else {
                                        id = database.getQuestions().get(database.getQuestions().size() - 1).getId() + 1;
                                    }
                                    String description = "";
                                    String answer = "";

                                    FreeResponseQuestion newQuestion = null;
                                    Boolean existingQuestion = false;
                                    while (true) {
                                        do {
                                            try {
                                                description = stringValidation("What is the description of the question?", scanner);
                                            }catch (IllegalArgumentException e){
                                                System.out.println(e.getMessage());
                                                description = "";
                                            }
                                        }
                                        while (description.equals(""));

                                        do {
                                            try {
                                                answer = stringValidation("What is the answer to the question?", scanner);
                                            }catch (IllegalArgumentException e){
                                                System.out.println(e.getMessage());
                                                answer = "";
                                            }
                                        }
                                        while (answer.equals(""));

                                        for (int i=0; i<database.getQuestions().size(); i++) {
                                            if (database.getQuestions().get(i).getDescription().equals(description)) {
                                                System.out.println("This question already exists, please enter a new question");
                                                existingQuestion = true;
                                            }
                                        }

                                        if (!existingQuestion) {
                                            break;
                                        }
                                    }
                                    
                                    newQuestion = FreeResponseQuestion.getInstance(id, description, answer);
                                    database.addQuestion(newQuestion);
                                    List<Question> notSeen;
                                    if (user.getNotSeenList() != null) {
                                        notSeen = user.getNotSeenList();
                                        notSeen.add(newQuestion);
                                        user.setNotSeenList(notSeen);
                                    }
                                    else {
                                        notSeen = new ArrayList<Question>();
                                        notSeen.add(newQuestion);
                                        user.setNotSeenList(notSeen);
                                    }
                                    addedQuestion = true;
                                }
                                else if (questionType.equals("multiple choice")) {
                                    int id;
                                    if (database.getQuestions().isEmpty()) {
                                        id = 1;
                                    }
                                    else {
                                        id = database.getQuestions().get(database.getQuestions().size() - 1).getId() + 1;
                                    }
                                    String description = "";
                                    int numberOfOptions = -1;
                                    String options = "";
                                    List<String> answers = new ArrayList<String>();

                                    MultipleChoiceQuestion newQuestion = null;
                                    Boolean existingQuestion = false;
                                    while (true) {
                                        do {
                                            description = stringValidation("What is the description of the question?", scanner);
                                        } 
                                        while (description.equals(""));

                                        do {
                                            numberOfOptions = integerValidation("How many options does the question have? (Must be between 2 and 26)", scanner);
                                            if (numberOfOptions < 2 || numberOfOptions > 26) {
                                                System.out.println("Enter a number between 2 and 26");
                                            }
                                        } 
                                        while (numberOfOptions < 2 || numberOfOptions > 26);

                                        String nextOption = "";
                                        String correctAnswer = "";
                                        for (int i=0; i<numberOfOptions; i++) {
                                            do {
                                                nextOption = stringValidation("What is the next option?", scanner);
                                                if (i == 0) {
                                                    options = "a. " + nextOption;
                                                }
                                                else {
                                                    int optionInt = 97 + i;
                                                    char optionChar = (char) optionInt;
                                                    String optionString = "" + optionChar + ". ";
                                                    options = options + "\n" + optionString + nextOption;
                                                }
                                            } 
                                            while (nextOption.equals(""));

                                            do {
                                                correctAnswer = stringValidation("Is this option a correct answer?", scanner).toLowerCase();
                                                if (correctAnswer.equals("yes") && i < numberOfOptions - 1) {
                                                    int answerInt = 97 + i;
                                                    char answerChar = (char) answerInt;
                                                    String answerString = "" + answerChar;
                                                    answers.add(answerString);
                                                }
                                                else if (i == numberOfOptions - 1 && answers.size() == numberOfOptions - 1 && correctAnswer.equals("yes")) {
                                                    System.out.println("You cannot have all the answers as correct, so this answer will be set to wrong");
                                                }
                                                else if (!correctAnswer.equals("no")) {
                                                    System.out.println("Please enter either yes or no");
                                                    correctAnswer = "";
                                                }
                                            } 
                                            while (correctAnswer.equals(""));
                                        }

                                        for (int i = 0; i<database.getQuestions().size(); i++) {
                                            if (database.getQuestions().get(i).getDescription().equals(description)) {
                                                System.out.println("This question already exists, please enter a new question");
                                                existingQuestion = true;
                                            }
                                        }

                                        if (!existingQuestion) {
                                            break;
                                        }
                                    }

                                    newQuestion = MultipleChoiceQuestion.getInstance(id, description, options, answers);
                                    database.addQuestion(newQuestion);
                                    List<Question> notSeen = user.getNotSeenList();
                                    notSeen.add(newQuestion);
                                    user.setNotSeenList(notSeen);
                                    addedQuestion = true;
                                }
                                else {
                                    System.out.println("Please select either free response or multiple choice");
                                }
                            }
                            break;
                        
                        case 2:
                            if (database.getQuestions().isEmpty()) {
                                System.out.println("There are no questions to remove");
                                break;
                            }
                            System.out.println("Here is a list of each question and it's ID:");
                            for (int i=0; i<database.getQuestions().size(); i++) {
                                System.out.print("ID: ");
                                System.out.print(database.getQuestions().get(i).getId());
                                System.out.print(" Question: ");
                                System.out.println(database.getQuestions().get(i).getDescription());
                                System.out.println("");
                            }

                            Boolean validID = false;
                            while (!validID) {
                                int chosenQuestion = -1;
                                do {
                                    chosenQuestion = integerValidation("Enter the ID of the question that you would like to remove:", scanner);
                                } 
                                while (chosenQuestion == -1);

                                if (chosenQuestion >= 0 && chosenQuestion <= database.getQuestions().get(database.getQuestions().size() - 1).getId()) {
                                    database.removeQuestion(chosenQuestion);
                                    validID = true;
                                }
                                else {
                                    System.out.println("Please select a valid question ID");
                                }
                            }

                            break;
                        
                        case 3:
                            if (database.getQuestions().isEmpty()) {
                                System.out.println("There are no questions to modify");
                                break;
                            }
                            System.out.println("Here is a list of each question and it's ID:");
                            for (int i=0; i<database.getQuestions().size(); i++) {
                                System.out.print("ID: ");
                                System.out.print(database.getQuestions().get(i).getId());
                                System.out.print(" Question: ");
                                System.out.println(database.getQuestions().get(i).getDescription());
                                System.out.println("");
                            }

                            validID = false;
                            while (!validID) {
                                int chosenQuestion = -1;
                                do {
                                    chosenQuestion = integerValidation("Enter the ID of the question that you would like to modify", scanner);
                                } 
                                while (chosenQuestion == -1);

                                if (chosenQuestion >= 0 && chosenQuestion <= database.getQuestions().get(database.getQuestions().size() - 1).getId()) {
                                    validID = true;
                                    for (int i = 0; i<database.getQuestions().size(); i++) {
                                        if (database.getQuestions().get(i).getId() == chosenQuestion) {
                                            if (database.getQuestions().get(i).getType().equals(Type.FREERESPONSE)) {
                                                int id = database.getQuestions().get(database.getQuestions().size() - 1).getId() + 1;
                                                String description = "";
                                                String answer = "";

                                                Boolean repeatQuestion = false;
                                                while (true) {
                                                    do {
                                                        description = stringValidation("Enter the new description", scanner);
                                                    } 
                                                    while (description.equals(""));

                                                    do {
                                                        answer = stringValidation("Enter the new answer", scanner);
                                                    } 
                                                    while (answer.equals(""));

                                                    for (int j = 0; j<database.getQuestions().size(); j++) {
                                                        if (database.getQuestions().get(j).getDescription().equals(description)) {
                                                            System.out.println("This question already exists, please enter a new question");
                                                            repeatQuestion = true;
                                                        }
                                                    }

                                                    if (!repeatQuestion) {
                                                        break;
                                                    }
                                                }

                                                FreeResponseQuestion newQuestion = FreeResponseQuestion.getInstance(id, description, answer);
                                                database.removeQuestion(chosenQuestion);
                                                database.addQuestion(newQuestion);
                                                List<Question> notSeen = user.getNotSeenList();
                                                notSeen.add(newQuestion);
                                                for (int j = 0; j<notSeen.size(); j++) {
                                                    if (notSeen.get(j).getId() == chosenQuestion) {
                                                        notSeen.remove(notSeen.get(j));
                                                    }
                                                }
                                                user.setNotSeenList(notSeen);
                                            }
                                            else {
                                                int id = database.getQuestions().get(database.getQuestions().size() - 1).getId() + 1;
                                                String description = "";
                                                int numberOfOptions = -1;
                                                String options = "";
                                                List<String> answers = new ArrayList<String>();

                                                MultipleChoiceQuestion newQuestion = null;
                                                Boolean existingQuestion = false;
                                                while (true) {
                                                    do {
                                                        description = stringValidation("What is the description of the new question?", scanner);
                                                    } 
                                                    while (description.equals(""));

                                                    do {
                                                        numberOfOptions = integerValidation("How many options does the new question have? (Must be between 2 and 26)", scanner);
                                                        if (numberOfOptions < 2 || numberOfOptions > 26) {
                                                            System.out.println("Enter a number between 2 and 26");
                                                        }
                                                    } 
                                                    while (numberOfOptions < 2 || numberOfOptions > 26);

                                                    String nextOption = "";
                                                    String correctAnswer = "";
                                                    for (int j=0; j<numberOfOptions; j++) {
                                                        do {
                                                            nextOption = stringValidation("What is the next option?", scanner);
                                                            if (j == 0) {
                                                                options = "a. " + nextOption;
                                                            }
                                                            else {
                                                                int optionInt = 97 + j;
                                                                char optionChar = (char) optionInt;
                                                                String optionString = "" + optionChar + ". ";
                                                                options = options + "\n" + optionString + nextOption;
                                                            }
                                                        } 
                                                        while (nextOption.equals(""));

                                                        do {
                                                            correctAnswer = stringValidation("Is this option a correct answer?", scanner).toLowerCase();
                                                            if (correctAnswer.equals("yes")) {
                                                                int answerInt = 97 + i;
                                                                char answerChar = (char) answerInt;
                                                                String answerString = "" + answerChar;
                                                                answers.add(answerString);
                                                            }
                                                            else if (!correctAnswer.equals("no")) {
                                                                System.out.println("Please enter either yes or no");
                                                                correctAnswer = "";
                                                            }
                                                        } 
                                                        while (correctAnswer.equals(""));
                                                    }

                                                    for (int j = 0; j<database.getQuestions().size(); j++) {
                                                        if (database.getQuestions().get(j).getDescription().equals(description)) {
                                                            System.out.println("This question already exists, please enter a new question");
                                                            existingQuestion = true;
                                                        }
                                                    }

                                                    if (!existingQuestion) {
                                                        break;
                                                    }
                                                }

                                                newQuestion = MultipleChoiceQuestion.getInstance(id, description, options, answers);
                                                database.addQuestion(newQuestion);
                                                database.removeQuestion(chosenQuestion);
                                                List<Question> notSeen = user.getNotSeenList();
                                                notSeen.add(newQuestion);
                                                for (int j = 0; j<notSeen.size(); j++) {
                                                    if (notSeen.get(j).getId() == chosenQuestion) {
                                                        notSeen.remove(notSeen.get(j));
                                                    }
                                                }
                                                user.setNotSeenList(notSeen);
                                            }
                                        }
                                    }
                                }
                                else {
                                    System.out.println("Please select a valid question ID");
                                }
                            }

                            break;

                        case 4:
                            System.out.println("Here is a list of each question and it's ID:");
                            for (int i=0; i<database.getQuestions().size(); i++) {
                                System.out.print("ID: ");
                                System.out.print(database.getQuestions().get(i).getId());
                                System.out.print(" Question: ");
                                System.out.println(database.getQuestions().get(i).getDescription());
                                System.out.println("");
                            }
                            break;
                        
                        case 5:
                            if (user.combineQuestionLists().isEmpty()) {
                                System.out.println("You currently have no questions set on the system, please add at least 1 question before you start a quiz");
                                break;
                            }
                            user.generateQuiz(user.combineQuestionLists());
                            Quiz newQuiz = user.getQuizList().get(user.getQuizList().size() - 1);
                            newQuiz.takeQuiz();
                            break;
                        
                        case 6:
                            if (user.combineRevisionLists().isEmpty()) {
                                System.out.println("You currently have no questions that you haven't seen or have answered incorrectly set on the system, please add at least 1 question before you start a quiz");
                                break;
                            }
                            Quiz newRevisionQuiz = user.generateQuiz(user.combineRevisionLists());
                            newRevisionQuiz.takeQuiz();
                            break;
                        
                        case 7:
                            if (user.getQuizList().isEmpty()) {
                                System.out.println("You have not taken any quizzes yet so there is nothing to give a summary of");
                                break;
                            }
                            System.out.println(user.toString());
                            break;
                        
                        case 8:
                            if (user.getQuizList().isEmpty()) {
                                System.out.println("You have not taken any quizzes yet so there is nothing to give a summary of");
                                break;
                            }
                            user.generateTable();
                            break;
                        
                        case 9:
                            if (user.getQuizList().isEmpty()) {
                                System.out.println("You have not taken any quizzes yet so there is nothing to give a summary of");
                                break;
                            }
                            int quizIDSummary = -1;
                            do {
                                quizIDSummary = integerValidation("Enter the ID of the quiz you would like a summary of", scanner);
                            } 
                            while (quizIDSummary < 0 || quizIDSummary > user.getQuizList().get(user.getQuizList().size() - 1).getId());
                            Quiz selectedQuiz = user.getQuiz(quizIDSummary);
                            System.out.println(selectedQuiz.toString());
                            break;
                        
                        case 10:
                            if (user.getQuizList().isEmpty()) {
                                System.out.println("You have not taken any quizzes yet so there is nothing to give a summary of");
                                break;
                            }
                            int quizIDPenPaper = -1;
                            do {
                                quizIDPenPaper = integerValidation("Enter the ID of the quiz you would like a pen and paper version of", scanner);
                            }
                            while (quizIDPenPaper < 0 || quizIDPenPaper > user.getQuizList().get(user.getQuizList().size() - 1).getId());
                            try {
                                user.generatePenPaperFiles(quizIDPenPaper);
                            }
                            catch (IOException e) {
                                System.err.println("Error generating files: " + e.getMessage());
                            }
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
