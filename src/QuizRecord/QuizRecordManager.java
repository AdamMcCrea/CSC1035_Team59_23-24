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

    // File Reading Methods ---------
    // Generic Method for Loading from Files
    @SuppressWarnings("unchecked")
    private <T> List<T> loadListFromFile(String filePath) throws IOException, ClassNotFoundException {
        try (FileInputStream f = new FileInputStream(filePath);
             ObjectInputStream i = new ObjectInputStream(f)) {
            Object loadedObject = i.readObject();
            if (loadedObject instanceof List<?>) {
                return (List<T>) loadedObject;
            } else {
                throw new ClassNotFoundException("File did not contain a List: " + filePath);
            }
        } catch (FileNotFoundException e) {
            throw new IOException("File not found: " + filePath, e);
        } catch (IOException e) {
            throw new IOException("Error reading file: " + filePath, e);
        } catch (ClassNotFoundException e) {
            throw new ClassNotFoundException("Error deserializing file: " + filePath, e);
        }
    }

    // Method for Saving to a File
    private void saveListToFile(String filePath, List<?> list) throws IOException {
        try (FileOutputStream f = new FileOutputStream(filePath);
             ObjectOutputStream o = new ObjectOutputStream(f)) {
            o.writeObject(list);
        } catch (FileNotFoundException e) {
            throw new IOException("File not found: " + filePath, e);
        } catch (IOException e) {
            throw new IOException("Error writing to file: " + filePath, e);
        }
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
