package src.question;

import java.io.Serializable;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Objects;

/**
 * This subclass is used to create MultipleChoice Question objects which are the user answers from a series of options,
 * it inherits the attributes and methods in the AbstractQuestion class to create a specialised type of question, this
 * class is also serializable, so it can be stored
 */
public class MultipleChoiceQuestion extends AbstractQuestion implements Serializable {

    /**
     * This static method checks if the inputted options string would create a valid MultipleChoiceQuestion object by
     * making sure it is not null, contains between 2 and 26 options (minimum 2 as that is the minimum for a multiple
     * choice question and maximum 26 as each option is represented by a letter and there are only 26 letters, also
     * ensures that the string only contains letters, numbers, fullstops and backslashes. This method will be called
     * before a Question object is created, to ensure an object can be created, and thus is static
     * @param NOptions - the options attribute of the new Question object
     * @return - true if the options parameter is valid, false if not
     * @throws IllegalArgumentException - if the options parameter is not valid
     * @throws InputMismatchException - if the options parameter is not a string
     */
    static boolean isValidOptions(String NOptions){
        //iterating through NOptions to find number of options by finding number of lines
        List<String> optionsList = List.of(NOptions.split("\n"));
        try {
            if(Objects.equals(NOptions, "")){
                throw new IllegalArgumentException();
            }
            /*
             checking n.o. options does not exceed 26 as options listed from a-z and does not subceed 2 as it must be
             multiple choice
             */
            if (optionsList.size() < 2 || optionsList.size() > 26){
                throw new IllegalArgumentException();
            }

            //making sure options only contains letters, numbers, fullstops and backslashes (for \n)
            for(char c : NOptions.toCharArray())
                if(!(( c>= 65 && c <= 90) || (c >= 97 && c <= 122) || c == 92 || c == 32 || c <= 9|| c == 46)){
                    throw new IllegalArgumentException();
                }
            return true;
        }catch (InputMismatchException | IllegalArgumentException e){
            return false;
        }
    }

    static boolean isValidAnswers(List<String> NAnswers, String NOptions){
        //iterating through NOptions to find number of questions by finding number of lines-1
        List<String> optionsList = List.of(NOptions.split("\n"));
        try{
            if(NAnswers.size() < 2 || NAnswers.size() > optionsList.size() - 1){
                throw new IllegalArgumentException();
            }
            return true;
        }catch (IllegalArgumentException | InputMismatchException e){
            return false;
        }
    }

    private String options;
    private List<String> answers;

    public List<String> getAnswerList() {
        return this.answers;
    }
    public String getAnswer(){ return this.answers.toString();}

    public String getOptions() {
        return options;
    }

    public void setAnswers(List<String> NAnswers) {
        this.answers = NAnswers;
    }

    public void setOptions(String NOptions) {
        this.options = NOptions;
    }

    private MultipleChoiceQuestion(String NDescription, Type NType, String NOptions, List<String> NAnswers) {
        super.setAll(NDescription, NType);
        this.options = NOptions;
        this.answers = NAnswers;
    }

    static MultipleChoiceQuestion getInstance(String NDescription, Type NType, String NOptions, List<String> NAnswers) {
        if(isValidDescription(NDescription) && isValidOptions(NOptions) && isValidAnswers(NAnswers, NOptions)){
            return new MultipleChoiceQuestion(NDescription, NType, NOptions, NAnswers);
        }
        else {
            throw new IllegalArgumentException();
        }
    }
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

