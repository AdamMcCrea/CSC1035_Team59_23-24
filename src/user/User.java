package user;

import question.Question;
import quiz.Quiz;

import java.io.IOException;
import java.util.List;

public interface User {
    /**
     * Getter method for the username attribute
     * @return - Returns the User's username attribute
     * @author Adam Patchett-McCrea
     */
    String getUsername();
    /**
     * Getter method for the correct attribute
     * @return - Returns the User's correct attribute
     * @author Adam Patchett-McCrea
     */
    List<Question> getCorrectList();
    /**
     * Getter method for incorrect attribute
     * @return - Returns the User's incorrect attribute
     * @author Adam Patchett-McCrea
     */
    List<Question> getIncorrectList();
    /**
     * Getter method for notSeen attribute
     * @return - Returns the User's notSeen attribute
     * @author Adam Patchett-McCrea
     */
    List<Question> getNotSeenList();
    /**
     * Getter method for quizList attribute
     * @return - Returns the User's quizList attribute
     * @author Adam Patchett-McCrea
     */
    List<Quiz> getQuizList();
    /**
     * Setter method for username attribute
     * @param username - Given value to set the username attribute to
     * @author Adam Patchett-McCrea
     */
    void setUsername(String username);
    /**
     * Setter method for correct attribute
     * @param correctList - Given value to set the correct attribute to
     * @author Adam Patchett-McCrea
     */
    void setCorrectList(List<Question> correctList);
    /**
     * Setter method for incorrect attribute
     * @param incorrectList - Given value to set the incorrect attribute to
     * @author Adam Patchett-McCrea
     */
    void setIncorrectList(List<Question> incorrectList);
    /**
     * Setter method for notSeen attribute
     * @param notSeenList - Given value to set the notSeen attribute to
     * @author Adam Patchett-McCrea
     */
    void setNotSeenList(List<Question> notSeenList);
    /**
     * Setter method for quizList attribute
     * @param quizList - Given value to set the quizList attribute to
     * @author Adam Patchett-McCrea
     */
    void setQuizList(List<Quiz> quizList);
    /**
     * Method to retrieve a quiz from the quiz list by its ID
     * @param quizId - The ID of the quiz you are trying to retrieve
     * @return - If the quiz exists, it returns the quiz, otherwise it throws an IllegalArgumentException error
     * @author Adam Patchett-McCrea
     */
    Quiz getQuiz(int quizId);
    /**
     * Generates a normal quiz randomly from a list of questions
     * @param questionList - List of questions to select from for the quiz
     * @return - Returns the generated quiz if the list is not empty, if it is then it throws an IllegalArgumentException error
     * @author Adam Patchett-McCrea
     */
    Quiz generateQuiz(List<Question> questionList);
    /**
     * Combines the incorrect, and notSeen lists into 1 big list to be used to generate a normal quiz
     * @return - If both attributes are empty, it returns an empty list, else it returns a list of all questions
     * @author Adam Patchett-McCrea
     */
    List<Question> combineRevisionLists();
    /**
     * Combines the correct, incorrect, and notSeen lists into 1 big list to be used to generate a normal quiz
     * @return - If all 3 attributes are empty, it returns an empty list, else it returns a list of all questions
     * @author Adam Patchett-McCrea
     */
    List<Question> combineQuestionLists();
    /**
     * Moves a question from notSeen to correct
     * @param question - The question that has been answered
     * @author Adam Patchett-McCrea
     */
    void setCorrect(Question question);
    /**
     * Moves a question from notSeen to incorrect
     * @param question - The question that has been answered
     * @author Adam Patchett-McCrea
     */
    void setIncorrect(Question question);
    /**
     * This method checks if any changes have occurred between the Question lists in the DB and user object, this method
     * then ensures that changes to the DB are enforced on the lists of questions in the user object
     * @param loadedQuestionList - List of questions from DB
     * @author Adam Patchett-McCrea
     */
    void updateCheck(List<Question> loadedQuestionList);
    /**
     * This method prints a table to the console, displaying information about each of the quizzes the user has completed
     * @author Adam Patchett-McCrea
     */
    void generateTable();
    /**
     * This method is used to generate 2 text files, one of which contains the string representations of all of the
     * questions in the quiz, the other contains string representations of quizzes with the answers
     * @param quizId - the id of the quiz that the files will be created for
     * @throws IOException - if the files could not be generated
     * @author Adam Patchett-McCrea
     */
    void generatePenPaperFiles(int quizId) throws IOException;
    /**
     * This method is called automatically when the object is printed, it returns a summary of the user's performance
     * throughout all quizzes with average statistics over these quizzes, if user has not completed any quizzes, an
     * IllegalArgumentException is thrown by isValidQuizList
     * @return - a string summary of the user's performance during every quiz they have completed
     * @author Adam Patchett-McCrea
     */
    String toString();
=======
import quiz.QuizImpl;
import QuizRecord.*;
import src.user.QuizLogEntry;


import java.io.*;
import java.util.*;

/**
 * This class contains the user constructor, methods and attributes which
 * will be used to instantiate the user corresponding to the username and will
 * contain all the quiz's the user has ever generated along with the questions
 * which have not been seen, are correct or incorrect.
 * <p>
 * There are some hard coded file names which will be overwritten if they already
 * exist, or they will be created if they don't.
 */
public class User implements Serializable {
    private HashMap<String, Integer> userScores;

    private User(String username) {
        Username = username;
        userScores = new HashMap<>();
        QuizRecord records = QuizRecordManager.getInstance();
        notSeen.addAll(records.getQuestions());
    }

    /**
     * The method used to access the constructor
     * @param username This is the username of the user
     * @return The new User object
     */
    public static User addUser(String username) {
        return new User(username);
    }
    private String Username;
    private ArrayList<Question> correct = new ArrayList<>();
    private ArrayList<Question> incorrect = new ArrayList<>();
    private ArrayList<Question> notSeen = new ArrayList<>();
    private ArrayList<Quiz> quizList = new ArrayList<Quiz>();
    private static final String LOG_File = "quiz_log.txt";

    public void takeQuiz(String Username) {
        if (!userScores.containsKey(Username)) {
            System.out.println("User does not exists. Please add user first");
            return;
        }
        // Simulate quiz - update score and quiz logs
        int score = QuizImpl();
        userScores.put(Username, userScores.get(Username) + score);
        QuizLogEntry logEntry = new QuizLogEntry(UUID.randomUUID().toString(), new Date(), score);
        userQuizLogs.get(Username).add(logEntry);
        System.out.println("This quiz for user" + Username + "has been completed.");
    }
    public void viewQuizLogs(String username) {
        if (!userScores.containsKey(Username)) {
            System.out.println("User does not exists.");
            return;
        }
        ArrayList<QuizLogEntry> logs = userQuizLogs.get(username);
        System.out.println("Quiz logs for user" + username);
        System.out.println("Quiz ID:", "AverageTimeTaken", "AverageMark");
        for (QuizLogEntry entry: logs); {
            System.out.println("entry");
        }
    }
    public Quiz getQuiz(String Username, String quizID) {
        if (!userScores.containsKey(Username)) {
            System.out.println("User does not exists.");
            return null;
        }
        return userQuiz.get(Username).getQuiz(quizID);
    }

    /**
     * Used to get the username of the user
     * @return The users Username
     */
    public String getUsername() {
        return Username;
    }

    /**
     * This method is used to generate a new quiz containing all questions
     * The generated quiz is added to the quiz list belonging to the user
     */
    public void generateQuiz() {
        Random rand = new Random();
        int numOfQuestions = rand.nextInt(18) + 1;
        ArrayList<Question> usableQuestions = new ArrayList<>();
        ArrayList<Question> selectedQuestions = new ArrayList<>();
        usableQuestions.addAll(correct);
        usableQuestions.addAll(incorrect);
        usableQuestions.addAll(notSeen);
        for (int i=0; i < numOfQuestions; i++) {
            Random tempRand = new Random();
            int questionNo = tempRand.nextInt(usableQuestions.size());
            selectedQuestions.add(usableQuestions.get(questionNo));
        }

        int quizID = quizList.size();
        Quiz newQuiz = QuizImpl.getInstance(quizID, selectedQuestions); //This use of getInstance() will need to be discussed later
        quizList.add(newQuiz);
    }

    /**
     * Combines the lists notSeen and Incorrect into one list of revision questions
     * @return The combined list of questions
     */
    public ArrayList<Question> combineRevisionLists() {
        ArrayList<Question> combinedList = new ArrayList<>();
        combinedList.addAll(notSeen);
        combinedList.addAll(incorrect);
        return combinedList;
    }

    /**
     * This method is used to generate a quiz of not seen and incorrect questions only
     * The generated quiz is added to the quiz list belonging to the user containing all previous quiz's
     */
    public void generateRevisionQuiz() {
        Random rand = new Random();
        int numOfQuestions = rand.nextInt(18) + 1;
        ArrayList<Question> usableQuestions = new ArrayList<>();
        ArrayList<Question> selectedQuestions = new ArrayList<>();
        usableQuestions.addAll(incorrect);
        usableQuestions.addAll(notSeen);
        for (int i=0; i < numOfQuestions; i++) {
            Random tempRand = new Random();
            int questionNo = tempRand.nextInt(usableQuestions.size());
            selectedQuestions.add(usableQuestions.get(questionNo));
        }
        int quizID = quizList.size();
        Quiz newQuiz = QuizImpl.getInstance(quizID, selectedQuestions); //This use of getInstance() will need to be discussed later
        quizList.add(newQuiz);

        //select random questions from incorrect and notSeen lists until the number of questions is reached
    }

    /**
     * This method is used to set a question in notSeen as correct
     * @param Question The question being set a correct
     */
    public void setCorrect(Question Question) {
        notSeen.remove(Question);
        correct.add(Question);
    }

    /**
     * This method is used to set a question in notSeen as incorrect
     * @param Question The question being set as incorrect
     */
    public void setIncorrect(Question Question) {
        notSeen.remove(Question);
        incorrect.add(Question);
    }

    /**
     * This method is used to update the lists of questions used by the user
     * - If a question has been removed from the questions database it will be removed from the users accessible questions
     * - If a question has been added to the questions database it will be added to the not seen questions
     */
    public void updateCheck() {
        QuizRecord records = QuizRecordManager.getInstance();
        ArrayList<Question> allQuestions = new ArrayList<>();
        ArrayList<Question> fileQuestions = new ArrayList<>(records.getQuestions());
        allQuestions.addAll(correct);
        allQuestions.addAll(incorrect);
        allQuestions.addAll(notSeen);
        for (Question f : fileQuestions) {
            if (!allQuestions.contains(f)) {
                notSeen.add(f);
            }
        }
        for (Question f : allQuestions) {
            if (!fileQuestions.contains(f)) {
                if (correct.contains(f)) {
                    correct.remove(f);
                } else if (incorrect.contains(f)) {
                    incorrect.remove(f);
                } else {
                    notSeen.remove(f);
                }
            }
        }
        /*
        1. needs to check if any questions from the questions file are not in allQuestions
           - if any are missing add them to notSeen list
        2. need to check if any questions have been removed from the question file but not allQuestions
           - if any have been removed, check each list until the question is found and remove it
         */
    }

    /**
     * This method is used to generate a table containing stats about the user and their completed quiz's
     * The output is printed to the command line in a table like format
     */
    public void generateTable() {
        String TableAlignmentFormat = "| %6s | %7s | %6s | %7s | %n";
        System.out.format("+--------+---------+--------+---------+%n");
        System.out.format("| QuizID | Time /s | Score  | Outcome | %n");
        System.out.format("+--------+---------+--------+---------+%n");
        for (Quiz nextQuiz : quizList) {
            System.out.format(TableAlignmentFormat, nextQuiz.getId(), nextQuiz.getTimeTaken(), nextQuiz.getScore(), nextQuiz.getPassed());
        }
        System.out.format("+--------+---------+--------+---------+%n");
        //generate a table with information regarding the users quizzing statistics
    }

    /**
     * This method is used to generate two files for pen and paper use
     * One of the files contains only questions while the other also has the answers
     *
     * @param quizID The Unique ID given to each quiz
     * @throws IOException when it fails to create or write to the files
     */
    public void generatePenPaperFiles(String quizID) throws IOException {
        try {
            File PenPaperQuestions = new File("src/user/PenPaperQuestions.txt");
            File PenPaperQuestionsAnswers = new File("src/user/PenPaperQuestionsAnswers.txt");
            if (PenPaperQuestions.createNewFile() && PenPaperQuestionsAnswers.createNewFile()) {
                System.out.println("Files created: " + PenPaperQuestions.getName() + PenPaperQuestionsAnswers);
            } else {
                System.out.println("Files already exist an will be overwritten.");
            }
        } catch (IOException e) {
            throw new IOException("An error occurred when creating the files.", e);

        }
        try {
            BufferedWriter WriteToPenPaperQuestions = new BufferedWriter(new FileWriter("PenPaperQuestions.txt", true));
            BufferedWriter WriteToPenPaperQuestionsAnswers = new BufferedWriter(new FileWriter("PenPaperQuestionsAnswers.txt", true));
            for (Question q : getQuiz(Username,quizID).getQuestionList()) {
                WriteToPenPaperQuestions.write(q.toString());
                WriteToPenPaperQuestions.newLine();
            }
            for (Question q : getQuiz(Username,quizID).getQuestionList()) {
                WriteToPenPaperQuestionsAnswers.write(q.toString());
                WriteToPenPaperQuestionsAnswers.newLine();
                WriteToPenPaperQuestionsAnswers.write("Answer = ");
                WriteToPenPaperQuestionsAnswers.write(q.getAnswer());
                WriteToPenPaperQuestionsAnswers.newLine();
            }
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            throw new IOException("An error occurred writing the files.", e);
        }
        //generate two files with one containing just basic questions and the other wit both questions and answers
    }

    public String toString(String Username) {
        if (!userScores.containsKey(Username)) {
            return "User does not exist.";
        }
        ArrayList<QuizLogEntry> logs = userQuizLogs.get(Username);
        int AverageTimeTaken = 0;
        int numCompletedQuizzes = logs.size();
        int numPassOutcomes = 0;
        int AverageMark = userScores.get(Username);
        for (QuizLogEntry entry : logs) {
            totalTime += entry.getAverageTimeTaken();
            if (entry.getScore() >= 50) {
                passOutcomes++;
            }
        }
        double averageTimeTaken = (numCompletedQuizzes > 0) ? totalTime / (double) numCompletedQuizzes : 0;
        double averageMark = (numCompletedQuizzes > 0) ? totalScore / (double) numCompletedQuizzes : 0;
        return "Performance summary for" + Username + ":\n" +
                "Average Time Taken:" + averageTimeTaken + "seconds\n" +
                "Number of Completed Quizzes:" + numCompletedQuizzes + "\n" +
                "Number of Pass Outcomes:" + numPassOutcomes + "\n" +
                "Average Mark:" + averageMark;

    }


    @Override
    public String toString() {
         float averageTime = 0;
        int averageScore = 0;
        int numPasses = 0;
        for (Quiz quiz : this.quizList){
            averageTime += quiz.getTimeTaken();
            averageScore += quiz.getScore();
            if(quiz.getPassed()){
                numPasses ++;
            }
        }
        averageTime = averageTime / this.quizList.size();
        averageScore = averageScore / this.quizList.size();

        return "Average Time Taken per Quiz: " + averageTime + "\n"
                + "Number of Quizzes Completed: " + this.quizList.size() + "\n"
                + "Number of Pass Outcomes: " + numPasses + "\n"
                + "Average Score: " + averageScore + "\n";
    }
}
