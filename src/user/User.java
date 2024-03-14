package src.user;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;


public class User {
    private HashMap<String, Integer> userScores;

    private User() {
        userScores = new HashMap<>();
    }
    public void addUser(String username) {
        if (!userScores.containsKey(username)) {
            userScores.put(username, 0);
            System.out.println("src.user.User" + username + "successfully added");
        } else {
            System.out.println("src.user.User already exists. Please change to another username.");
        }
    }
    private String Username;
    private ArrayList<quizQuestion> correct;
    private ArrayList<quizQuestion> incorrect;
    private ArrayList<quizQuestion> notSeen;
    private ArrayList<quizQuestion> quizList;

    public User(String username, ArrayList<quizQuestion> correct, ArrayList<quizQuestion> incorrect, ArrayList<quizQuestion> notSeen, ArrayList<quizQuestion> quizList) {
        Username = username;
        this.correct = correct;
        this.incorrect = incorrect;
        this.notSeen = notSeen;
        this.quizList = quizList;
    }

    public Quiz generateQuiz() {

    }

    public Quiz generateRevisionQuiz() {

    }

    public void updateCheck() {

    }

    public String generateTable() {

    }

    public Files generatePenPaperFiles() {

    }
}
