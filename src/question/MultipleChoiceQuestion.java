package src.question;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Objects;

public class MultipleChoiceQuestion extends AbstractQuestion {

    static boolean isValidOptions(String NOptions){

        try {
            if(Objects.equals(NOptions, "")){
                throw new IllegalArgumentException();
            }
            return true;
        }catch (InputMismatchException | IllegalArgumentException e){
            return false;
        }
    }

    static boolean isValidAnswers(List<String> NAnswers, String Noptions){
        //iterating through NOptions to find number of questions by finding number of lines-1
        List<String> optionsList = List.of(Noptions.split("\n"));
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

    public List<String> getAnswers() {
        return this.answers;
    }

    public String getOptions() {
        return options;
    }

    public void setAnswers(List<String> NAnswers) {
        this.answers = NAnswers;
    }

    public void setOptions(String NOptions) {
        this.options = NOptions;
    }

    private MultipleChoiceQuestion(int Nid, String NDescription, Type NType, String NOptions, List<String> NAnswers) {
        super.setAll(Nid, NDescription, NType);
        this.options = NOptions;
        this.answers = NAnswers;
    }

    static MultipleChoiceQuestion getInstance(int Nid, String NDescription, Type NType, String NOptions, List<String>
            NAnswers) {
        //checks if input is valid using isValid methods, creates an object if so
        return null;
    }
    public boolean checkAnswer(String response){
        //checks if inputted response is in answer list, returns true if so
        return false;

    }
    public boolean equals(MultipleChoiceQuestion question){
        //checks if inputted multiple choice question is the same as the existing question, returns true if so
        return false;
    }

}

