package quiz;

import question.Question;

import java.io.Serializable;
import java.util.*;

/**
 * This class implements the classes defined in the Quiz interface with relevant attributes, this class is serializable,
 * so it can be stored
 */
public class QuizImpl implements Quiz, Serializable {
    /**
     * This static method checks if the inputted id would create a valid Quiz object by making sure that the id is
     * positive
     * @param NId - the value of the id attribute to be checked
     * @return true if the id is valid, false if not
     * @throws IllegalArgumentException - if the id parameter is not valid
     * @throws InputMismatchException - if the id parameter is not an integer
     */
    public static boolean isValidId(int NId){
        try{
            if(NId <= 0){
                throw new IllegalArgumentException();

            }
            return true;
        }catch (IllegalArgumentException | InputMismatchException e){
            return false;
        }
    }

    /**
     * This static method checks if the inputted questionList would create a valid Quiz object by making sure that the
     * questionList is not empty and contains fewer than 20 questions,
     * @param NQuestionList - the questionList that will be checked to see if it is valid
     * @return - true if the questionList is valid and false if not
     * @throws IllegalArgumentException if the inputted questionList is not valid
     * @throws InputMismatchException if the inputted questionList is not a list of Question objects
     */
    public static boolean isValidQuestionList(List<Question> NQuestionList){
        try {
            if(NQuestionList.isEmpty()){
                throw new IllegalArgumentException();
            }
            if(NQuestionList.size() > 20){
                throw new IllegalArgumentException();
            }
            return true;
        }catch (IllegalArgumentException | InputMismatchException e){
            return false;
        }
    }

    private int id;
    private List<Question> questionList;
    private String[] givenList;
    private int score;
    private float timeTaken;
    private boolean passed;
  
    /**
     * The constructor method, used to create an object of this class and set attributes, this is private as it is
     * called through the static getInstance method to enforce validation without creating an object
     * @param NId - the id of the new Quiz object
     * @param NQuestionList - the questionList of the new Quiz object
     */
    private QuizImpl(int NId, List<Question> NQuestionList){
        this.id = NId;
        this.questionList = NQuestionList;
        this.givenList = new String[NQuestionList.size()];
        this.score = 0;
        this.timeTaken = 0.0f;
        this.passed = false;
    }

    /**
     * Used to return the value of the id attribute
     * @return - the id of the Quiz object
     */
    public int getId() {
        return id;
    }

    /**
     * Used to return the list of questions in the questionList attribute
     * @return - the questionList attribute
     */
    public List<Question> getQuestionList() {
        return questionList;
    }

    /**
     * Used to return the list of strings in the givenList attribute
     *
     * @return - the givenList attribute
     */
    public String[] getGivenList() {
        return givenList;
    }

    /**
     * Used to return the value of the score attribute
     * @return - the score attribute
     */
    public int getScore() {
        return score;
    }

    /**
     * Used to return the value of the timeTaken attribute
     * @return - the timeTaken attribute
     */
    public float getTimeTaken() {
        return timeTaken;
    }

    /**
     * Used to return the value of the passed attribute
     * @return the passed attribute
     */
    public boolean getPassed() {
        return passed;
    }

    /**
     * Used to set the value of the id attribute to the parameter if it is valid
     * @param NId - the value which the id attribute will be set to
     * @throws IllegalArgumentException - when the id parameter is invalid
     */
    public void setId(int NId) {
        if(isValidId(NId)){
            this.id = NId;
        }
        else{
            throw new IllegalArgumentException();
        }

    }

    /**
     * Used to set the list of questions in the questionList attribute to the parameter if it is valid
     * @param NQuestionList - the list of questions to be set to the questionList attribute
     * @throws IllegalArgumentException when the parameter is invalid
     */
    public void setQuestionList(List<Question> NQuestionList) {
        if(isValidQuestionList(NQuestionList)){
            this.questionList = NQuestionList;
        }
        else {
            throw new IllegalArgumentException();
        }

    }

    /**
     * Used to set the list of strings in the givenList attribute to the parameter
     * @param NGivenList - the list of strings to be set to the givenList attribute
     */
    public void setGivenList(String[] NGivenList){
        this.givenList = NGivenList;
    }

    /**
     * Used to set the value of the score attribute to the parameter
     * @param NScore - the value which the score attribute will be set to
     */
    public void setScore(int NScore) {
        this.score = NScore;
    }

    /**
     * Used to set the value of the timeTaken attribute to the parameter
     * @param NTimeTaken - the value which the timeTaken attribute will be set to
     */
    public void setTimeTaken(float NTimeTaken) {
        this.timeTaken = NTimeTaken;
    }

    /**
     * Used to set the value of the passed attribute to the parameter
     * @param NPassed - the value which the passed attribute will be set to
     */
    public void setPassed(boolean NPassed) {
        this.passed = NPassed;
    }

    /**
     * Used to generate and return a string representation of the quiz, in this case this is a summary of the user's
     * performance throughout the quiz, giving their score out of the n.o. questions, whether the user passed, the time
     * taken to finish the quiz, and each question answered incorrectly with the given response and the answer
     * (or list of answers)
     * @return a string summary of the user's performance in the quiz
     */
    public String toString(){
        StringBuilder summary = new StringBuilder("Scored " + this.score + " out of " + this.getLength() + ", ");
        if(passed){
            summary.append("Pass, ");
        }
        else {
            summary.append("Failed, ");
        }

        summary.append("Time taken: ").append(this.timeTaken).append("secs").append("\n");
        /*
        Iterating through each question in list, adding to summary if incorrect, will be correct if nothing added
        to givenList
         */
        for (int i = 0; i < this.questionList.size(); i++){
            if(!Objects.equals(this.givenList[i], null)){
                summary.append((i + 1)).append(". ").append(this.questionList.get(i)).append("\n");
                summary.append("Response Given > ").append(this.givenList[i]).append("\n");
                summary.append("Correct Answer > ").append(this.questionList.get(i).getAnswer()).append("\n");
                summary.append("\n");
            }
        }
        return summary.toString();
    }

    /**
     * Used to increment the score attribute by 1 when the user answers a question correctly
     *
     */
    public void incScore(){
        this.score += 1;
    }

    /**
     * returns the length of the quiz (n.o. Question objects in quizList attribute)
     * @return - the length of the quiz
     */
    public int getLength(){
        return this.questionList.size();
    }

    /**
     * Used to add a given response to the givenList in the position corresponding to the question of which was answered
     * @param index - the position of the question being answered in the questionList, the response will be stored in
     *              this position in the givenList
     * @param response - the response to the question that the user has given
     */
    public void addGiven(int index, String response){
        this.givenList[index] = response;

    }

    /**
     * Used to allow a user to take the quiz, iterates through the questionList, printing each question and allowing the
     * user to input a response, this response is then checked to see if it is correct, if not, the response is added to
     * the givenList at the same position as the question in the questionList, if the question was answered correctly,
     * the score is incremented, the passed attribute is then set if the percentage (score / n.o. questions) is greater
     * than 40, the user is also timed to record how long they take to complete the quiz, then a summary is given upon
     * the completion of the quiz, cannot be tested due to requiring user input
     */
    public void takeQuiz(){
        Scanner s = new Scanner(System.in);
        long startTime = System.currentTimeMillis();
        for(int i = 0; i < this.questionList.size(); i++){
            Question current = this.questionList.get(i);

            System.out.println((i + 1) + ". " + current);
            System.out.println("\n> ");
            String response = s.nextLine();
            s.nextLine();
            if(!current.checkAnswer(response)){
                this.addGiven(i, response);
            }
            else{
                this.incScore();
            }
        }
        long endTime = System.currentTimeMillis();
        this.timeTaken = (float) (endTime - startTime) /1000;
        double percentage = ((double) this.score / this.getLength())*100;
        if(percentage >= 40){
            this.passed = true;
        }
        System.out.println(this);
    }

    /**
     * Allows the user to retake the quiz by running the takeQuiz method after resetting the attributes which are set
     * during the quiz, cannot be tested due to use of user input
     */
    public void retakeQuiz(){
        this.score = 0;
        this.timeTaken = 0;
        this.givenList = new String[this.questionList.size()];
        this.passed = false;
        takeQuiz();
    }

    /**
     * static method used to validate the inputs to it and create an object if these inputs are valid, without creating
     * an object to do this, hence why it is static
     * @param NId - the id of the new Quiz object
     * @param NQuestionList - the questionList of the new Quiz object
     * @return - a new Quiz object with attributes set to the parameters if they are valid
     * @throws IllegalArgumentException - if one or more of the parameters is not valid
     */
    public static Quiz getInstance(int NId, List<Question> NQuestionList){
        if(isValidId(NId) && isValidQuestionList(NQuestionList)){
            return new QuizImpl(NId, NQuestionList);
        }
        else {
            throw new IllegalArgumentException();
        }
    }
}
