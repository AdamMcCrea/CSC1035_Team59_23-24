package src.question;

public abstract class AbstractQuestion implements Question{
    static boolean isValid()
    {
        //checks if parameters will create valid object
        return false;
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

}
