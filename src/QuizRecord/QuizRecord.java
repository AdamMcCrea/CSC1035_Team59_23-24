package QuizRecord;

import question.Question;
import user.User;

import java.io.IOException;
import java.util.List;

/**
 * The {@code QuizRecord} interface defines the methods to store and load questions
 * and users, as well as accessing and modifying current question and user records.
 *
 * <p> To use this class you should import the {@code QuizRecord} package. To access the
 * quiz record manager you can run this code:
 * <pre>
 *     import QuizRecord.*;
 *     QuizRecord records = QuizRecordManager.getInstance();
 * </pre>
 *
 * @author Monty Peltenburg
 * @see QuizRecordManager
 */
public interface QuizRecord {
    // File Reading Methods ---------
    /**
     * Loads quiz questions from the questions file into the application's quiz questions record
     *
     * @throws IOException if an error occurs while attempting to read the file
     * @throws ClassNotFoundException if the file can't be properly de-serialized
     */
    void loadQuestions() throws IOException, ClassNotFoundException;

    /**
     * Writes the application's quiz questions record to the questions file.
     *
     * @throws IOException if an error occurs while writing to the file
     */
    void writeQuestions() throws IOException;

    /**
     * Loads users from the users file into the application's users record
     *
     * @throws IOException if an error occurs while reading the file
     * @throws ClassNotFoundException if the file can't be properly de-serialized
     */
    void loadUsers() throws IOException, ClassNotFoundException;

    /**
     * Writes the application's users record to the users file.
     *
     * @throws IOException if an error occurs while writing to the file
     */
    void writeUsers() throws IOException;

    // List Access Methods ---------
    /**
     * Retrieves the record of quiz questions as a list.
     *
     * @return a list of {@link Question} objects
     */
    List<Question> getQuestions();

    /**
     * Retrieves the record of users as a list.
     *
     * @return a list of {@link User} objects
     */
    List<User> getUsers();

    /**
     * Adds a new question to the application's record.
     *
     * @param question the question to be added
     * @return {@code true} if the question was added successfully,
     * {@code false} when the question is already present
     * @throws IllegalArgumentException if the question is null
     */
    boolean addQuestion(Question question);

    /**
     * Removes a question from the application's record by its ID.
     *
     * @param questionID the ID of the question to be removed
     * @return {@code true} if the question was removed successfully,
     * {@code false} when nothing was removed
     */
    boolean removeQuestion(int questionID);

    /**
     * Adds a new user to the application's record.
     *
     * @param user the user to be added
     * @return {@code true} if the user was added successfully,
     * {@code false} when the user is already present
     * @throws IllegalArgumentException if the user is null
     */
    boolean addUser(User user);

    /**
     * Removes a user from the application's record by its username.
     *
     * @param username the username of the user to be removed
     * @return {@code true} if the user was removed successfully,
     * {@code false} when nothing was removed
     */
    boolean removeUser(String username);
}
