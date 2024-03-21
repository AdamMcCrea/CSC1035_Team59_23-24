package quiz;

import question.Question;

import java.util.List;

/**
 * This is the interface for the Quiz class, defining which methods can be accessed by external classes
 * @author Adam Patchett-McCrea
 */
public interface Quiz {
    /**
     * Used to return the value of the id attribute
     * @return - the id of the Quiz object
     */
    int getId();
    /**
     * Used to return the list of questions in the questionList attribute
     * @return - the questionList attribute
     */
    List<Question> getQuestionList();
    /**
     * Used to return the list of strings in the givenList attribute
     * @return - the givenList attribute
     */
    String[] getGivenList();
    /**
     * Used to return the value of the score attribute
     * @return - the score attribute
     */
    int getScore();
    /**
     * Used to return the value of the timeTaken attribute
     * @return - the timeTaken attribute
     */
    float getTimeTaken();
    /**
     * Used to return the value of the passed attribute
     * @return the passed attribute
     */
    boolean getPassed();
    /**
     * Used to set the value of the id attribute to the parameter
     * @param NId - the value which the id attribute will be set to
     * @throws IllegalArgumentException when the parameter is invalid
     */
    void setId(int NId) throws IllegalArgumentException;
    /**
     * Used to set the list of questions in the questionList attribute to the parameter
     * @param NQuestionList - the list of questions to be set to the questionList attribute
     * @throws IllegalArgumentException when the parameter is invalid
     */
    void setQuestionList(List<Question> NQuestionList) throws IllegalArgumentException;
    /**
     * Used to set the list of strings in the givenList attribute to the parameter
     * @param NGivenList - the list of strings to be set to the givenList attribute
     */
    void setGivenList(String[] NGivenList);
    /**
     * Used to set the value of the score attribute to the parameter
     * @param NScore - the value which the score attribute will be set to
     */
    void setScore(int NScore);
    /**
     * Used to set the value of the timeTaken attribute to the parameter
     * @param NTimeTaken - the value which the timeTaken attribute will be set to
     */
    void setTimeTaken(float NTimeTaken);
    /**
     * Used to set the value of the passed attribute to the parameter
     * @param NPassed - the value which the passed attribute will be set to
     */
    void setPassed(boolean NPassed);

    /**
     * Used to generate and return a string representation of the quiz, in this case this is a summary of the user's
     * performance throughout the quiz, giving their score out of the n.o. questions, whether the user passed, the time
     * taken to finish the quiz, and each question answered incorrectly with the given response and the answer
     * (or list of answers)
     * @return a string summary of the user's performance in the quiz
     */
    String toString();

    /**
     * Used to increment the score attribute by 1 when the user answers a question correctly
     *
     */
    void incScore();
    /**
     * returns the length of the quiz (n.o. Question objects in quizList attribute)
     * @return - the length of the quiz
     */
    int getLength();
    /**
     * Used to add a given response to the givenList in the position corresponding to the question of which was answered
     * @param index - the position of the question being answered in the questionList, the response will be stored in
     *              this position in the givenList
     * @param response - the response to the question that the user has given
     */
    void addGiven(int index, String response);
    /**
     * Used to allow a user to take the quiz, iterates through the questionList, printing each question and allowing the
     * user to input a response, this response is then checked to see if it is correct, if not, the response is added to
     * the givenList at the same position as the question in the questionList, if the question was answered correctly,
     * the score is incremented, the passed attribute is then set if the percentage (score / n.o. questions) is greater
     * than 40, the user is also timed to record how long they take to complete the quiz, then a summary is given upon
     * the completion of the quiz
     */
    void takeQuiz();
    /**
     * Allows the user to retake the quiz by running the takeQuiz method after resetting the attributes which are set
     * during the quiz
     */
    void retakeQuiz();


}
