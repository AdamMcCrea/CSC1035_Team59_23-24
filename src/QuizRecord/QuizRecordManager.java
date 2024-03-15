package src.QuizRecord;

import src.question.Question;
import src.user.User;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class QuizRecordManager implements QuizRecord {
    private static QuizRecordManager quizRecordInstance;

    // Constants for object file paths ---------
    private static final String QUESTIONS_FILE = "questions.ser";
    private static final String USERS_FILE = "users.ser";

    // Object lists
    private List<User> users;
    private List<Question> questions;

    private QuizRecordManager() {
        this.questions = new ArrayList<>();
        this.users = new ArrayList<>();

    }

    public static synchronized QuizRecord getInstance() {
        if (quizRecordInstance == null)
            quizRecordInstance = new QuizRecordManager();
        return quizRecordInstance;
    }

    public void loadQuestions() throws IOException, ClassNotFoundException {

    }

    public void writeQuestions() throws IOException {

    }

    public void loadUsers() throws IOException, ClassNotFoundException {

    }

    public void writeUsers() throws IOException {

    }

    public List<Question> getQuestions() {
        return null;
    }

    public List<User> getUsers() {
        return null;
    }

    public boolean addQuestion(Question question) {
        return false;
    }

    public boolean removeQuestion(int questionID) {
        return false;
    }

    public boolean addUser(User user) {
        return false;
    }

    public boolean removeUser(String username) {
        return false;
    }
}
