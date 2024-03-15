package src.QuizRecord;

import src.question.Question;
import src.user.User;

import java.io.IOException;
import java.util.List;

public interface QuizRecord {
    // File Reading Methods ---------
    void loadQuestions() throws IOException, ClassNotFoundException;
    void writeQuestions() throws IOException;
    void loadUsers() throws IOException, ClassNotFoundException;
    void writeUsers() throws IOException;
    // List Access Methods ---------
    List<Question> getQuestions();
    List<User> getUsers();
    boolean addQuestion(Question question);
    boolean removeQuestion(int questionID);
    boolean addUser(User user);
    boolean removeUser(User user);
}
