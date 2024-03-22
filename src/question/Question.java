package question;

/**
 * This is the interface for the Question classes, defining question superclass methods and
 * defining the type enum
 * @author AdamPatchett-McCrea
 */
public interface Question {
    /**
     * This enum denotes whether a question is multiple choice or free response
     */
    enum Type{
        /**
         * This denotes a multiple choice question
         */
        MULTIPLECHOICE,
        /**
         * This denotes a free response question
         */
        FREERESPONSE
    }
    /**
     * Used to return the value of the id attribute
     * @return - the id of the Question object
     */
    int getId();
    /**
     * Used to return the value of the description attribute
     * @return - the Description of the Question object
     */
    String getDescription();
    /**
     * Used to return the value of the type attribute
     * @return - the Type of the question object (whether it is a Multiple Choice question or a Free Response)
     */
    Type getType();
    /**
     * Used to set the value of the id attribute to the parameter if it is valid
     * @param NId - the new ID of the Question object
     */
    void setId(int NId);
    /**
     * Used to set the value of the Description attribute to the parameter if it is valid
     * @param NDescription - the new Description of the Question object
     * @throws IllegalArgumentException when the parameter is invalid
     */
    void setDescription(String NDescription) throws IllegalArgumentException;
    /**
     * Used to set the value of the Type attribute to the parameter, no validation needed as enums are used
     * @param NType - the new Type of the Question object
     */
    void setType(Type NType);
    /**
     * returns a string representation of the Question, in this case, this is just the description of the question
     * @return - a string representation of the Question object
     */
    String toString();
    /**
     * Used to check if one question object is equal to another
     * @param question - the other question object being compared to this one
     * @return true if the question objects are equal, false if not
     */
    boolean equals(Question question);
    /**
     * Used to return the value of the answer attribute
     * @return - the answer attribute of the object
     */
    String getAnswer();

    /**
     * Used to return the value of the options attribute if the question is multiple choice
     * @return - the options attribute of the Multiple Choice Question
     */
    String getOptions();
    /**
     * Checks if an inputted answer is correct by comparing it with the answer attribute of the Question (or checking if contained within a list of answers),
     * this method ignores cases as to be more usable
     * @param response - the inputted response to the Question
     * @return true if the response is equal to the answer (and is correct), false otherwise
     */
    boolean checkAnswer(String response);

    /**
     * Used to return the value of the options attribute of a MultipleChoiceQuestion, if used on a FreeResponseQuestion
     * (which shouldn't happen), null is returned
     * @return - the options attribute of the object if the object is MultipleChoice, null if FreeResponse
     */
    String getOptions();

}
