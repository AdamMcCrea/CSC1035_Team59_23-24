package src.question;

import javax.print.attribute.standard.MediaSize;
import java.util.InputMismatchException;
import java.util.Objects;

public class FreeResponseQuestion extends AbstractQuestion{

    static boolean isValidAnswer(String NAnswer){
        try{
            if(Objects.equals(NAnswer, "")){
                throw new IllegalArgumentException();
            }
            return true;
        }catch (IllegalArgumentException |InputMismatchException e){
            return false;
        }
    }
    private String answer;

    public String getAnswer() {
        return answer;
    }
    public void setAnswer(String NAnswer){
        this.answer = NAnswer;
    }
    private FreeResponseQuestion(int NId, String NDescription, Type NType, String NAnswer){
        super.setAll(NId, NDescription, NType);
        this.answer = NAnswer;
    }
    static FreeResponseQuestion getInstance(int NId, String NDescription, Type NType, String NAnswer){
        //checks if input is valid (uses superclass' isValid() method), if valid, object created
        return null;
    }
    public boolean checkAnswer(String response){
        //checks if answer is equal to the response, returns true if so, false if not
    return false;
    }

    public boolean equals(FreeResponseQuestion question) {
        //checks if 2 free response questions are the same, returns true if so
        return false;
    }
}
