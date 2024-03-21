package question;

import java.io.Serializable;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Objects;

/**
 * This subclass is used to create MultipleChoice Question objects which are the user answers from a series of options,
 * it inherits the attributes and methods in the AbstractQuestion class to create a specialised type of question, this
 * class is also serializable, so it can be stored
 * @author Adam Patchett-McCrea
 */
public class MultipleChoiceQuestion extends AbstractQuestion implements Serializable {

    /**
     * This static method checks if the inputted options string would create a valid MultipleChoiceQuestion object by
     * making sure it is not null, contains between 2 and 26 options (minimum 2 as that is the minimum for a multiple
     * choice question and maximum 26 as each option is represented by a letter and there are only 26 letters) also
     * ensures that the string only contains letters, numbers, fullstops, new lines and grave accents, also ensures
     * that there are no duplicate options. This method will be called before a Question object is created, to ensure an object can be created, and thus is
     * static
     * @param NOptions - the options attribute of the new Question object
     * @return - true if the options parameter is valid
     * @throws IllegalArgumentException - if the options parameter is not valid
     */
    public static boolean isValidOptions(String NOptions){
        //iterating through NOptions to find number of options by finding number of lines
        List<String> optionsList = List.of(NOptions.split("\n"));
        try {
            if(Objects.equals(NOptions, "")){
                throw new IllegalArgumentException("Please enter a value");
            }
            /*
             checking n.o. options does not exceed 26 as options listed from a-z and does not subceed 2 as it must be
             multiple choice
             */
            if (optionsList.size() < 2 || optionsList.size() > 26){
                throw new IllegalArgumentException("n.o. options is either less than 2 or greater than 26, try again");
            }
            //checking if there are duplicate options using boolean flag duplicate and iterating through the list of options
            boolean duplicate = false;
            for(int x = 0; x < optionsList.size(); x++){
                for(int y = x + 1; y < optionsList.size(); y++){
                    if(Objects.equals(optionsList.get(x), optionsList.get(y))){
                        duplicate = true;
                        break;
                    }
                }
            }
            if (duplicate){
                throw new IllegalArgumentException("duplicate options are present, try again");
            }

            //making sure options only contains letters, numbers, fullstops, new lines and grave accents
            for(char c : NOptions.toCharArray())
                if(!(( c>= 65 && c <= 90) || (c >= 97 && c <= 122) || c == 10 || c == 32 || (c >= 48 && c <= 57)||
                        c == 46 || c == 96)){
                    throw new IllegalArgumentException("One or more invalid characters has been entered, please try again");
                }
            return true;
        }catch (InputMismatchException e){
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    /**
     * This static method checks if the inputted answers string list would create a valid MultipleChoiceQuestion object
     * by making sure that the number of answers is not 0 and not greater than or equal to the number of options for
     * the question (as at least 1 option must be incorrect), also makes sure that each answer string in the list only
     * consists of a single character which is a lower-case letter, and ensures that the answers attribute is a list of
     * strings and that there are no duplicates in this list
     * @param NAnswers - the Answers attribute of the new Question object
     * @param NOptions - the options attribute of the new Question object
     * @return - true if the Answers parameter is valid
     * @throws IllegalArgumentException - if the Answers parameter is not valid
     */
    public static boolean isValidAnswers(List<String> NAnswers, String NOptions){
        //iterating through NOptions to find number of questions by finding number of lines-1
        List<String> optionsList = List.of(NOptions.split("\n"));
        try{
            if(NAnswers.isEmpty() || NAnswers.size() > optionsList.size() - 1){
                throw new IllegalArgumentException();
            }
            for (String nAnswer : NAnswers) {
                for (char c : nAnswer.toCharArray()) {
                    if (!((c >= 97 && c <= 122))) {
                        throw new IllegalArgumentException();
                    }
                }
                if (nAnswer.length() != 1) {
                    throw new IllegalArgumentException();
                }
            }
            //checking if there are duplicate answers using boolean flag duplicate and iterating through list of answers
            boolean duplicate = false;
            for(int x = 0; x < NAnswers.size(); x++){
                for(int y = x + 1; y < NAnswers.size(); y++){
                    if(Objects.equals(NAnswers.get(x), NAnswers.get(y))){
                        duplicate = true;
                        break;
                    }
                }
            }
            if (duplicate){
                throw new IllegalArgumentException();
            }
            return true;
        }catch (IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    private String options;
    private List<String> answers;

    /**
     * returns the answers attribute of the Question object
     * @return  - the answers attribute of the Question (list of possible answers)
     */
    public List<String> getAnswerList() {
        return this.answers;
    }
    /**
     * returns a string representaton of the answers to the Multiple Choice Question
     */
    public String getAnswer(){ return this.answers.toString();}

    /**
     * returns the options attribute of the Question object (string of the possible answers to the question)
     * @return - the options attribute of the question
     */
    public String getOptions() {
        return options;
    }

    /**
     * Used to set the value of the object's answers attribute to the parameter if the list of answers is valid
     * @param NAnswers - the new Answers attribute (list of answers to the question)
     * @throws IllegalArgumentException when the parameter is invalid
     */
    public void setAnswer(List<String> NAnswers, String NOptions) {
        if(isValidAnswers(NAnswers, NOptions)){
            this.answers = NAnswers;
        }
    }

    /**
     * Used to set the value of the object's options attribute to the parameter, if it is valid
     * @param NOptions - the new options attribute (list of possible answers to the question)
     * @throws IllegalArgumentException when the parameter is invalid
     */
    public void setOptions(String NOptions) {
        if(isValidOptions(NOptions)) {
            this.options = NOptions;
        }
    }


    /**
     * The constructor method, used to create an object of this class and set attributes, this is private as it is
     * called through the static getInstance method to enforce validation without creating an object, uses the
     * superclass' setAll method to set all superclass attributes
     * @param NId - the id of the new question object
     * @param NDescription - the description attribute of the new Question object
     * @param NOptions - the options attribute of the new Question object
     * @param NAnswers - the answers attribute of the new Question object
     */
    private MultipleChoiceQuestion(int NId, String NDescription, String NOptions, List<String> NAnswers) {
        super.setAll(NId, NDescription, Type.MULTIPLECHOICE);
        this.options = NOptions;
        this.answers = NAnswers;
    }

    /**
     * static method used to validate the inputs to it and create an object if these inputs are valid, without creating
     * an object to do this, hence why it is static
     * @param NId - the id of the new question object
     * @param NDescription - the description attribute of the new Question object
     * @param NOptions - the options attribute of the new Question object
     * @param NAnswers - the answers attribute of the new Question object
     * @return - the new MultipleChoiceQuestion object if the parameters are valid
     * @throws IllegalArgumentException - if one or more of the parameters are invalid
     */
    public static MultipleChoiceQuestion getInstance(int NId, String NDescription, String NOptions, List<String> NAnswers) {
        try{
            if(isValidDescription(NDescription) && isValidOptions(NOptions) && isValidAnswers(NAnswers, NOptions)){
                return new MultipleChoiceQuestion(NId, NDescription, NOptions, NAnswers);
            }
        }catch (IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        }
        //needed or error is thrown but will never run
        return null;

    }

    /**
     * Checks if an inputted answer is correct by comparing it with each answer in the answers attribute of the Question,
     * this method ignores cases as to be more usable
     * @param response - the inputted response by the user to be compared to the answers
     * @return true if the inputted answer is correct, false if not
     */
    public boolean checkAnswer(String response){
        boolean correct = false;
        for(int i = 0; i < this.getAnswerList().size(); i++){
            if (this.getAnswerList().get(i).equalsIgnoreCase(response)) {
                correct = true;
                break;
            }
        }
        return correct;
    }


}

