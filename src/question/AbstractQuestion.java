package src.question;

public abstract class AbstractQuestion implements Question{
    static boolean isValidId(int NId)
    {
        //checks if id parameter will create valid object
        return false;
    }

    static boolean isValidDescription(String NDescription){
        //checks if description parameter will create a valid object
        return false;
    }

    static boolean isValidType(Type NType){
        //checks if description parameter will create a valid object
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

    public void setAll(int Nid, String NDescription, Type NType){
        this.id = Nid;
        this.description = NDescription;
        this.type = NType;
    }


}
