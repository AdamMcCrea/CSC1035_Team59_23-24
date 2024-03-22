package user;

import question.Question;
import quiz.Quiz;

import java.io.IOException;
import java.util.List;

public interface User {
    /**
     * Getter method for the username attribute
     *
     * @return - Returns the User's username attribute
     * @author Adam Patchett-McCrea
     */
    String getUsername();

    /**
     * Getter method for the correct attribute
     *
     * @return - Returns the User's correct attribute
     * @author Adam Patchett-McCrea
     */
    List<Question> getCorrectList();

    /**
     * Getter method for incorrect attribute
     *
     * @return - Returns the User's incorrect attribute
     * @author Adam Patchett-McCrea
     */
    List<Question> getIncorrectList();

    /**
     * Getter method for notSeen attribute
     *
     * @return - Returns the User's notSeen attribute
     * @author Adam Patchett-McCrea
     */
    List<Question> getNotSeenList();

    /**
     * Getter method for quizList attribute
     *
     * @return - Returns the User's quizList attribute
     * @author Adam Patchett-McCrea
     */
    List<Quiz> getQuizList();

    /**
     * Setter method for username attribute
     *
     * @param username - Given value to set the username attribute to
     * @author Adam Patchett-McCrea
     */
    void setUsername(String username);

    /**
     * Setter method for correct attribute
     *
     * @param correctList - Given value to set the correct attribute to
     * @author Adam Patchett-McCrea
     */
    void setCorrectList(List<Question> correctList);

    /**
     * Setter method for incorrect attribute
     *
     * @param incorrectList - Given value to set the incorrect attribute to
     * @author Adam Patchett-McCrea
     */
    void setIncorrectList(List<Question> incorrectList);

    /**
     * Setter method for notSeen attribute
     *
     * @param notSeenList - Given value to set the notSeen attribute to
     * @author Adam Patchett-McCrea
     */
    void setNotSeenList(List<Question> notSeenList);

    /**
     * Setter method for quizList attribute
     *
     * @param quizList - Given value to set the quizList attribute to
     * @author Adam Patchett-McCrea
     */
    void setQuizList(List<Quiz> quizList);

    /**
     * Method to retrieve a quiz from the quiz list by its ID
     *
     * @param quizId - The ID of the quiz you are trying to retrieve
     * @return - If the quiz exists, it returns the quiz, otherwise it throws an IllegalArgumentException error
     * @author Adam Patchett-McCrea
     */
    Quiz getQuiz(int quizId);

    /**
     * Generates a normal quiz randomly from a list of questions
     *
     * @param questionList - List of questions to select from for the quiz
     * @return - Returns the generated quiz if the list is not empty, if it is then it throws an IllegalArgumentException error
     * @author Adam Patchett-McCrea
     */
    Quiz generateQuiz(List<Question> questionList);

    /**
     * Combines the incorrect, and notSeen lists into 1 big list to be used to generate a normal quiz
     *
     * @return - If both attributes are empty, it returns an empty list, else it returns a list of all questions
     * @author Adam Patchett-McCrea
     */
    List<Question> combineRevisionLists();

    /**
     * Combines the correct, incorrect, and notSeen lists into 1 big list to be used to generate a normal quiz
     *
     * @return - If all 3 attributes are empty, it returns an empty list, else it returns a list of all questions
     * @author Adam Patchett-McCrea
     */
    List<Question> combineQuestionLists();

    /**
     * Moves a question from notSeen to correct
     *
     * @param question - The question that has been answered
     * @author Adam Patchett-McCrea
     */
    void setCorrect(Question question);

    /**
     * Moves a question from notSeen to incorrect
     *
     * @param question - The question that has been answered
     * @author Adam Patchett-McCrea
     */
    void setIncorrect(Question question);

    /**
     * This method checks if any changes have occurred between the Question lists in the DB and user object, this method
     * then ensures that changes to the DB are enforced on the lists of questions in the user object
     *
     * @param loadedQuestionList - List of questions from DB
     * @author Adam Patchett-McCrea
     */
    void updateCheck(List<Question> loadedQuestionList);

    /**
     * This method prints a table to the console, displaying information about each of the quizzes the user has completed
     *
     * @author Adam Patchett-McCrea
     */
    void generateTable();

    /**
     * This method is used to generate 2 text files, one of which contains the string representations of all of the
     * questions in the quiz, the other contains string representations of quizzes with the answers
     *
     * @param quizId - the id of the quiz that the files will be created for
     * @throws IOException - if the files could not be generated
     * @author Adam Patchett-McCrea
     */
    void generatePenPaperFiles(int quizId) throws IOException;

    /**
     * This method is called automatically when the object is printed, it returns a summary of the user's performance
     * throughout all quizzes with average statistics over these quizzes, if user has not completed any quizzes, an
     * IllegalArgumentException is thrown by isValidQuizList
     *
     * @return - a string summary of the user's performance during every quiz they have completed
     * @author Adam Patchett-McCrea
     */
    String toString();
}
