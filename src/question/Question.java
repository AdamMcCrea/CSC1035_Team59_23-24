package src.question;

/**
 * This is the interface for the Question classes, defining which methods can be accessed by external classes and
 * defining the type enum
 */
public interface Question {
    /**
     * This enum denotes whether a question is multiple choice or free response
     */
    enum Type{
        MULTIPLECHOICE,
        FREERESPONSE
    }
    int getId();
    String getDescription();
    Type getType();
    void setId(int NId);
    void setDescription(String NDescription);
    void setType(Type NType);
    int hashCode();
    String getAnswer();
    boolean checkAnswer(String response);

}
