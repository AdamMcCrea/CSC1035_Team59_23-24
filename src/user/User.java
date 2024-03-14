package src.user;

import question.Question;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;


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
    private ArrayList<Question> correct;
    private ArrayList<Question> incorrect;
    private ArrayList<Question> notSeen;
    private ArrayList<Question> quizList;


    public Quiz generateQuiz() {
        Random rand = new Random();
        int numOfQuestions = rand.nextInt(5) + 5;
        //need to combine all questions from each list into one temporary list
        //the selected questions will be used to create an object of type quiz
        //select random questions from all lists until the number of questions is reached

    }

    public Quiz generateRevisionQuiz() {
        Random rand = new Random();
        int numOfQuestions = rand.nextInt(5) + 5;
        //select random questions from incorrect and notSeen lists until the number of questions is reached
    }

    public void updateCheck() {
        //check the file of questions and update the lists containing the questions accordingly

    }

    public String generateTable() {
        //generate a table with information regarding the users quizzing statistics
    }

    public Files generatePenPaperFiles() {
        //generate two files with one containing just basic questions and the other wit both questions and answers

    }
}
