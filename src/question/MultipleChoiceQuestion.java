package src.question;

import javax.print.attribute.standard.MediaSize;
import java.util.List;

public class MultipleChoiceQuestion extends AbstractQuestion {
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

