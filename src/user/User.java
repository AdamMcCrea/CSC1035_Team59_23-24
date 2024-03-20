package user;

import question.Question;
import quiz.Quiz;
import quiz.QuizImpl;
import QuizRecord.*;


import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import java.util.Scanner;


public class User {
    private HashMap<String, Integer> userScores;

    private User() {
        userScores = new HashMap<>();
    }
    public void addUser(String username) {
        Username = username;
        if (!userScores.containsKey(username)) {
            userScores.put(username, 0);
            System.out.println("src.user.User" + username + "successfully added");
        } else {
            System.out.println("src.user.User already exists. Please change to another username.");
        }
        /*
        for (question in questions) {
            //add question from file to notSeen list
        }
         */
    }
    private String Username;
    private ArrayList<Question> correct = new ArrayList<>();
    private ArrayList<Question> incorrect = new ArrayList<>();
    private ArrayList<Question> notSeen = new ArrayList<>();
    private ArrayList<Quiz> quizList = new ArrayList<Quiz>();
    private static final String LOG_File = "quiz_log.txt";

    public static void User(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your username:");
        String Username = scanner.nextLine();

        System.out.println("Entered Username" + Username);
    }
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
    public Quiz getQuiz(String Username, String quizID) {
        if (!userScores.containsKey(Username)) {
            System.out.println("User does not exists.");
            return null;
        }
        return userQuiz.get(Username).getQuiz(quizID);
    }


    public void generateQuiz() {
        Random rand = new Random();
        int numOfQuestions = rand.nextInt(5) + 5;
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

    public ArrayList<Question> combineRevisionLists() {
        ArrayList<Question> combinedList = new ArrayList<>();
        combinedList.addAll(notSeen);
        combinedList.addAll(incorrect);
        return combinedList;
    }

    public void generateRevisionQuiz() {
        Random rand = new Random();
        int numOfQuestions = rand.nextInt(5) + 5;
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

    public void setCorrect(question.Question) {
        notSeen.remove(Question);
        correct.add(Question);
    }

    public void setIncorrect(question.Question) {
        notSeen.remove(Question);
        incorrect.add(Question);
    }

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

    public void generatePenPaperFiles(String quizID) throws IOException {
        try {
            File PenPaperQuestions = new File("PenPaperQuestions.txt");
            File PenPaperQuestionsAnswers = new File("PenPaperQuestionsAnswers.txt");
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
            BufferedWriter WriteToPenPaperQuestionsAnswers = new BufferedWriter(new FileWriter("PenPaperQuestionsAnswers.txt"));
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
        String outcomes = (score >= 50) ? "Pass:" : "Fail";
        return quizID + TimeTaken + CompletedQuizzes + PassOutcome + scores;
    }
}
