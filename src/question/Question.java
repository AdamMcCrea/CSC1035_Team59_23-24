package src.question;

public interface Question {
    enum Type{
        MULTIPLECHOICE,
        FREERESPONSE
    }
    public int getId();
    public String getDescription();
    public Type getType();
    public void setId(int NId);
    public void setDescription(String NDescription);
    public void setType(Type NType);
    public int hashCode();

}
