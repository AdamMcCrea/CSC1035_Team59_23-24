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
            //making sure answer does not contain special characters, only letters and numbers
            for(char c : NAnswer.toCharArray())
                if(!(( c>= 65 && c <= 90) || (c >= 97 && c <= 122) || c == 32 || c <= 9)){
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
    private FreeResponseQuestion(String NDescription, Type NType, String NAnswer){
        super.setAll(NDescription, NType);
        this.answer = NAnswer;
    }
    static FreeResponseQuestion getInstance(String NDescription, String NAnswer, Type NType){
        if(isValidDescription(NDescription) && isValidAnswer(NAnswer)){
            return new FreeResponseQuestion(NDescription, NType, NAnswer);
        }
        else {
            throw new IllegalArgumentException();
        }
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
