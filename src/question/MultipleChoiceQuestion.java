package src.question;

import java.io.Serializable;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Objects;

public class MultipleChoiceQuestion extends AbstractQuestion implements Serializable {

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

            //making sure options only contains letters, numbers and backslashes (for \n)
            for(char c : NOptions.toCharArray())
                if(!(( c>= 65 && c <= 90) || (c >= 97 && c <= 122) || c == 92 || c == 32 || c <= 9)){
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

