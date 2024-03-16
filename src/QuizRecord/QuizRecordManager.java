package src.QuizRecord;

import src.question.Question;
import src.user.User;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * This class implements the {@link QuizRecord} interface to provide
 * methods for loading, writing, and managing quiz questions and user info.
 * It acts as a singleton, ensuring only one instance is created for the application.
 *
 * <p>The file paths for the questions and users files are hardcoded by string constants
 * they therefore can't be changed in code
 *
 * @author Monty Peltenburg
 * @see QuizRecord
 *
 */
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

        try {
            loadQuestions();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Warning: Error loading questions - " + e.getMessage());
        }

        try {
            loadUsers();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Warning: Error loading users - " + e.getMessage());
        }
    }

    /**
     * A method to retrieve the singleton instance of this class.
     * If no instance exists, it creates a new one.
     *
     * @return the singleton instance of {@link QuizRecordManager}
     */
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
        this.questions = loadListFromFile(QUESTIONS_FILE);
    }

    public void writeQuestions() throws IOException {
        saveListToFile(QUESTIONS_FILE, this.questions);
    }

    public void loadUsers() throws IOException, ClassNotFoundException {
        this.users = loadListFromFile(USERS_FILE);
    }

    public void writeUsers() throws IOException {
        saveListToFile(USERS_FILE, this.users);
    }

    // List Access Methods ---------
    public List<Question> getQuestions() {
        return this.questions;
    }

    public List<User> getUsers() {
        return this.users;
    }

    public boolean addQuestion(Question q) {
        if (q == null)
            throw new IllegalArgumentException("Question cannot be null");
        if (this.questions.contains(q))
            return false;

        this.questions.add(q);
        return true;
    }

    public boolean removeQuestion(int qID) {
        return this.questions.removeIf(q -> q.getId() == qID);
    }

    public boolean addUser(User u) {
        if (u == null)
            throw new IllegalArgumentException("User cannot be null");
        if (this.users.contains(u))
            return false;

        this.users.add(u);
        return true;
    }

    public boolean removeUser(String uname) {
        if (uname == null || uname.isEmpty())
            throw new IllegalArgumentException("User cannot be null or empty");

//        return this.users.removeIf(q -> q.getUsername() == uname);
        return false;
    }

}