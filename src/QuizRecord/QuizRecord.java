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
    void addQuestion(Question question);
    void removeQuestion(int questionID);
    void addUser(User user);
    void removeUser(User user);
    void modifyQuestion(int questionID, Question newQuestion);
    void modifyUser(String username, User newUser);
}
