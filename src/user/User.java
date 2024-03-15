package src.user;

import question.Question;

import java.io.File;
import java.nio.file.Files;
import java.util.*;
import java.util.regex.Pattern;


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


    public Quiz generateQuiz() {
        Random rand = new Random();
        int numOfQuestions = rand.nextInt(5) + 5;
        ArrayList<Question> allQuestions = new ArrayList<>();
        ArrayList<Question> selectedQuestions = new ArrayList<>();
        allQuestions.addAll(correct);
        allQuestions.addAll(incorrect);
        allQuestions.addAll(notSeen);
        for (int i=0; i < numOfQuestions; i++) {
            Random tempRand = new Random();
            int questionNo = tempRand.nextInt(allQuestions.size());
            selectedQuestions.add(allQuestions.get(questionNo));
        }
        return new Quiz(selectedQuestions); //This is only a placeholder until given access to Quiz class

        //need to combine all questions from each list into one temporary list
        //the selected questions will be used to create an object of type quiz
        //select random questions from all lists until the number of questions is reached

    }

    public Quiz generateRevisionQuiz() {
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
        return new Quiz(selectedQuestions); //This is a placeholder until given access to Quiz class

        //select random questions from incorrect and notSeen lists until the number of questions is reached
    }

    public void updateCheck() {
        ArrayList<Question> allQuestions = new ArrayList<>();
        allQuestions.addAll(correct);
        allQuestions.addAll(incorrect);
        allQuestions.addAll(notSeen);
        /*
        1. needs to check if any questions from the questions file are not in allQuestions
           - if any are missing add them to notSeen list
        2. need to check if any questions have been removed from the question file but not allQuestions
           - if any have been removed, check each list until the question is found and remove it
         */
    }

    public String generateTable() {
        //generate a table with information regarding the users quizzing statistics
    }

    public Files generatePenPaperFiles() {
        //generate two files with one containing just basic questions and the other wit both questions and answers

    }
}
