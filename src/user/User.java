package user;

import question.Question;
import quiz.Quiz;
import quiz.QuizImpl;
import QuizRecord.*;
import user.QuizLogEntry;
import QuizRecord.*;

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
    private HashMap<String, ArrayList<QuizLogEntry>> userQuizLogs;
    private HashMap<String, Quiz> userQuiz;

    public User() {
        userQuizLogs = new HashMap<>();
        userQuiz = new HashMap<>();
    }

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


    public void takeQuiz(String Username) {
        if (!userScores.containsKey(Username)) {
            System.out.println("User does not exists. Please add user first");
            return;
        }
        // Simulate quiz - update score and quiz logs
        Quiz quiz = userQuiz.get(Username);
        int score = quiz.getScore();
        userScores.put(Username, userScores.get(Username) + score);

        QuizLogEntry logEntry = new QuizLogEntry(UUID.randomUUID().toString(), "int", score );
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
        System.out.print("Quiz ID\t\tAverageTime\tAverageMark\tPassOutcome:");
        for (QuizLogEntry entry: logs); {
            System.out.println("entry");
        }
    }
    public Quiz getQuiz(int quizID) {
        return quizList.get(quizID);
    }
    private quiz.Quiz getQuiz(String username, String quizID) {
        return null;
    }

    public ArrayList<Quiz> getQuizList() {
        return quizList;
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
    public Quiz generateQuiz() throws IllegalArgumentException {
        Random rand = new Random();
        int numOfQuestions = rand.nextInt(18) + 1;
        ArrayList<Question> usableQuestions = new ArrayList<>();
        ArrayList<Question> selectedQuestions = new ArrayList<>();
        usableQuestions.addAll(correct);
        usableQuestions.addAll(incorrect);
        usableQuestions.addAll(notSeen);
        try {
            for (int i = 0; i < numOfQuestions; i++) {
                Random tempRand = new Random();
                int questionNo = tempRand.nextInt(usableQuestions.size());
                selectedQuestions.add(usableQuestions.get(questionNo));
            }

            int quizID = quizList.size() + 1;
            Quiz newQuiz = QuizImpl.getInstance(quizID, selectedQuestions);
            quizList.add(newQuiz);
            return newQuiz;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("A bound error has occurred due to no questions loaded", e);
        }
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
    public Quiz generateRevisionQuiz() throws IllegalArgumentException {
        Random rand = new Random();
        int numOfQuestions = rand.nextInt(18) + 1;
        ArrayList<Question> usableQuestions = new ArrayList<>();
        ArrayList<Question> selectedQuestions = new ArrayList<>();
        usableQuestions.addAll(incorrect);
        usableQuestions.addAll(notSeen);
        try {
            for (int i = 0; i < numOfQuestions; i++) {
                Random tempRand = new Random();
                int questionNo = tempRand.nextInt(usableQuestions.size());
                selectedQuestions.add(usableQuestions.get(questionNo));
            }
            int quizID = quizList.size() + 1;
            Quiz newQuiz = QuizImpl.getInstance(quizID, selectedQuestions);
            quizList.add(newQuiz);
            return newQuiz;
            //select random questions from incorrect and notSeen lists until the number of questions is reached
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("A bound error has occurred due to no questions loaded", e);
        }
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

    public void setNotSeen(ArrayList<Question> Questions) {
        notSeen.addAll(Questions);
    }

    public ArrayList<Question> getNotSeen() {
        return notSeen;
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
    public void generatePenPaperFiles(int quizID) throws IOException {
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
            for (Question q : getQuiz(quizID).getQuestionList()) {
                WriteToPenPaperQuestions.write(q.toString());
                WriteToPenPaperQuestions.newLine();
            }
            for (Question q : getQuiz(quizID).getQuestionList()) {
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
            AverageTimeTaken += entry.getAverageTimeTaken();
            if (entry.getAverageMark() >= 50) {
                numPassOutcomes++;
            }
        }
        double averageTimeTaken = (numCompletedQuizzes > 0) ? AverageTimeTaken / (double) numCompletedQuizzes : 0;
        double averageMark = (numCompletedQuizzes > 0) ? AverageMark / (double) numCompletedQuizzes : 0;
        return "Performance summary for" + Username + ":\n" +
                "Average Time Taken:" + averageTimeTaken + "seconds\n" +
                "Number of Completed Quizzes:" + numCompletedQuizzes + "\n" +
                "Number of Pass Outcomes:" + numPassOutcomes + "\n" +
                "Average Mark:" + averageMark;

    }
    //The string representation of the object above. It allows the object to be returned as a string object
}
