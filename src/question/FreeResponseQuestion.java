package question;

import java.io.Serializable;
import java.util.InputMismatchException;
import java.util.Objects;

/**
 * This subclass is used to create FreeResponse Question objects which are directly answered by the user, it inherits
 * the attributes and methods in the AbstractQuestion class to create a specialised type of question, this class is also
 * serializable, so it can be stored
 * @author Adam Patchett-McCrea
 */
public class FreeResponseQuestion extends AbstractQuestion implements Serializable {

    /**
     * This static method checks if the inputted Answer would create a valid FreeResponseQuestion object by making sure
     * it is not null and only contains letters, numbers and grave accents. This method will be called before a Question object is
     * created, to ensure an object can be created, and thus is static
     * @param NAnswer - the answer attribute of the new Question object
     * @return - true if the answer parameter is valid
     * @throws IllegalArgumentException - if the answer parameter is not valid
     */
    public static boolean isValidAnswer(String NAnswer){
        try{
            if(Objects.equals(NAnswer, "")){
                throw new IllegalArgumentException("Please enter a value");
            }
            //making sure answer does not contain special characters, only letters, numbers and grave accents
            for(char c : NAnswer.toCharArray())
                if(!(( c>= 65 && c <= 90) || (c >= 97 && c <= 122) || c == 32 || (c >= 48 && c <= 57) || c == 96)){
                    throw new IllegalArgumentException("Invalid character entered, try again");

            }
            return true;
        }catch (IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        }
    }
    private String answer;

    /**
     * Used to return the value of the answer attribute, overrides the other getAnswer method
     * @return - the answer attribute of the object
     */
    public String getAnswer() {
        return answer;
    }


    public String getOptions() {
        //no options to return, this method will never be called for FreeResponseQuestion
        return null;
    }

    /**
     * Used to set the value of the object's answer attribute to the parameter if it is valid
     * @param NAnswer - the new value of the answer attribute
     * @throws IllegalArgumentException when the parameter is invalid
     */
    public void setAnswer(String NAnswer){
        if(isValidAnswer(NAnswer)){
            this.answer = NAnswer;
        }
    }

    /**
     * The constructor method, used to create an object of this class, this is private as it is called through the
     * static getInstance method to enforce validation without creating an object, uses the superclass' setAll method to
     * set all superclass attributes
     * @param NId - the id of the new Question Object
     * @param NDescription - the description attribute of the new object
     * @param NAnswer - the answer attribute of the new object
     */
    private FreeResponseQuestion(int NId, String NDescription, String NAnswer){
        super.setAll(NId, NDescription, Type.FREERESPONSE);
        this.answer = NAnswer;

    }

    /**
     * static method used to validate the inputs to it and create an object if these inputs are valid, without creating
     * an object to do this, hence why it is static
     * @param NId - new id of the Question object, if it is valid
     * @param NDescription - the new description attribute of the Question, if the description attribute is valid
     * @param NAnswer - the new answer attribute of the Question, if the answer attribute is valid
     * @return - the created FreeResponseQuestion object if the parameters are valid
     * @throws IllegalArgumentException - if one or more of the parameters are not valid
     */
    public static FreeResponseQuestion getInstance(int NId, String NDescription, String NAnswer){
        try{
            if(isValidDescription(NDescription) && isValidAnswer(NAnswer) && isValidId(NId)){
                return new FreeResponseQuestion(NId, NDescription, NAnswer);
            }
        }catch (IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        }
        //will never run but needed or error thrown
        return null;

    }

    /**
     * Checks if an inputted answer is correct by comparing it with the answer attribute of the Question, this method
     * ignores cases as to be more usable
     * @param response - the inputted response to the Question
     * @return true if the response is equal to the answer (and is correct), false otherwise
     */
    public boolean checkAnswer(String response){
        return response.equalsIgnoreCase(this.answer);
    }

    /**
     * This method simply returns null, it must be implemented here as it is declared in the Question interface and not
     * defined in the abstract class, it should not be called
     * @return null
     */
    public String getOptions() {
        return null;
    }

}
