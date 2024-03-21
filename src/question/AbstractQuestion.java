package question;

import java.io.Serializable;
import java.util.InputMismatchException;
import java.util.Objects;

/**
 * This is the Question superclass which implements the methods defined in the Question interface, FreeResponseQuestion
 * and MultipleChoiceQuestion both inherit the attributes and methods from this class
 * @author Adam Patchett-McCrea
 */
public abstract class AbstractQuestion implements Question, Serializable {


    /**
     * This static method checks if the inputted id would create a valid Question object by ensuring that it is positive
     * This method will be called before a Question object is created, to ensure an object can be created, and thus is
     * static
     * @param NId - The id of the new Question object
     * @return true if the id is valid
     * @throws IllegalArgumentException - if the id is invalid
     */
    public static boolean isValidId(int NId){
        try{
            if(NId <= 0){
                throw new IllegalArgumentException("Id cannot be negative or 0, try again");
            }
            return true;
        }catch (IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    /**
     * This static method checks if the inputted description would create a valid Question object by making sure that
     * the description is not null and only contains letters, question marks, numbers  and grave accents. This
     * method will be called before a Question object is created, to ensure an object can be created, and thus is static
     * @param NDescription - The description of the new Question object
     * @return - True if the Description is valid
     * @throws IllegalArgumentException - if the Description parameter is not valid
     */
    public static boolean isValidDescription(String NDescription){

        try{
            if(Objects.equals(NDescription, "")){
                throw new IllegalArgumentException("Please enter a value");
            }
            //making sure description only contains letters, numbers, question marks and grave accents
            for(char c : NDescription.toCharArray())
                if(!(( c>= 65 && c <= 90) || (c >= 97 && c <= 122) || (c >= 48 && c <= 57) || c == 32  ||
                        c == 46 || c == 63 || c == 96)){
                    throw new IllegalArgumentException("invalid character entered, try again");


                }
            return true;
        }catch (IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        }
    }


    private int id;
    private String description;
    private Type type;

    /**
     * Used to return the value of the id attribute
     * @return - the id of the Question object
     */
    public int getId() {
        return this.id;
    }

    /**
     * Used to return the value of the description attribute
     * @return - the Description of the Question object
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * Used to return the value of the type attribute
     * @return - the Type of the question object (whether it is a Multiple Choice question or a Free Response)
     */
    public Type getType() {
        return this.type;
    }

    /**
     * Used to set the value of the id attribute to the parameter, if it is valid
     * @param NId - the new ID of the Question object
     */
    public void setId(int NId) {
        if(isValidId(NId)){
            this.id = NId;
        }
    }

    /**
     * Used to set the value of the Description attribute to the parameter if it is valid
     * @param NDescription - the new Description of the Question object
     */
    public void setDescription(String NDescription) {
        if(isValidDescription(NDescription))
                this.description = NDescription;
    }

    /**
     * Used to set the value of the Type attribute to the parameter
     * @param NType - the new Type of the Question object
     */
    public void setType(Type NType){
        // no validation needed as enums are used
        this.type = NType;
    }

    /**
     * returns a string representation of the Question, in this case, this is just the description of the question
     * @return - a string representation of the Question object
     */
    @Override
    public String toString(){
        return this.getDescription();
    }

    /**
     * Used to set all attributes decided by parameters in the superclass, this is used in the subclass' constructors to
     * easily set these attributes, no validation is
     * required here as it is only used in subclass constructors, which themselves are only ran when getInstance is run
     * which includes validation
     * @param NId - the id of the new question object
     * @param NDescription - the description of the new Question object
     * @param NType - the type attribute of the new Question object
     */
    public void setAll(int NId, String NDescription, Type NType){
        this.description = NDescription;
        this.type = NType;
        this.id = NId;
    }

    /**
     * Used to check if one question object is equal to another
     * @param question - the other question object being compared to this one
     * @return true if the question objects are equal, false if not
     */
    @Override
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
/*
TODO:
- Do we lose marks for using unnecessary interface?
- shorten interfaces (do at end)
- generate javadocs (do at end)
 */
}
