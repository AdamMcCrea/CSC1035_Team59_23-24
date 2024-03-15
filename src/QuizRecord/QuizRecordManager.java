package src.QuizRecord;

import java.io.IOException;

public class QuizRecordManager implements QuizRecord {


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
