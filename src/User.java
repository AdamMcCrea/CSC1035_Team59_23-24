import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;

public class User {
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
