package src.question;

import java.io.Serializable;
import java.util.InputMismatchException;
import java.util.Objects;

public abstract class AbstractQuestion implements Question, Serializable {

    static boolean isValidDescription(String NDescription){
        try{
            if(Objects.equals(NDescription, "")){
                throw new IllegalArgumentException();
            }
            //making sure description only contains letters, question marks and backslashed (for \n)
            for(char c : NDescription.toCharArray())
                if(!(( c>= 65 && c <= 90) || (c >= 97 && c <= 122) || c == 63 || c == 32 || c <= 9)){
                    throw new IllegalArgumentException();
                }
            return true;
        }catch (InputMismatchException | IllegalArgumentException e){
            return false;
        }
    }


    private int id;
    private String description;
    private Type type;

    public int getId() {
        return this.id;
    }

    public String getDescription() {
        return this.description;
    }

    public Type getType() {
        return this.type;
    }

    public void setId(int NId) {
        this.id = NId;
    }

    public void setDescription(String NDescription) {
        this.description = NDescription;
    }

    public void setType(Type NType){
        this.type = NType;
    }
    @Override
    public String toString(){
        return this.getDescription();
    }

    public void setAll(String NDescription, Type NType){
        this.id = hashCode();
        this.description = NDescription;
        this.type = NType;
    }

    public int hashCode(){
        return Objects.hash(description);
    }

    public boolean equals(Question question){
        if(this == question){
            return true;
        }
        else if(question == null || getClass() != question.getClass()){
            return false;
        }
        AbstractQuestion that = (AbstractQuestion) question;
        return Objects.equals(description, that.description);
    }

}
