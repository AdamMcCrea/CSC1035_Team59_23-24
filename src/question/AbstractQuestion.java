package src.question;

import java.util.InputMismatchException;
import java.util.Objects;

public abstract class AbstractQuestion implements Question{
    static boolean isValidId(int NId)
    {

        try{
            if(NId <= 0){
                throw new IllegalArgumentException();
            }
            return true;
        }catch (IllegalArgumentException | InputMismatchException e){
            return false;
        }
    }

    static boolean isValidDescription(String NDescription){
        try{
            if(Objects.equals(NDescription, "")){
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

    public void setAll(int Nid, String NDescription, Type NType){
        this.id = hashCode();
        this.description = NDescription;
        this.type = NType;
    }

    public int hashCode(){
        return Objects.hash(description);
    }


}
