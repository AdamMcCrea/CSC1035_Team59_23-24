package src.quiz;

import src.question.Question;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Objects;

public class QuizImpl implements Quiz{
    static boolean isValidId(int NId){
        try{
            if(NId <= 0){
                throw new IllegalArgumentException();
            }
            return true;
        }catch (IllegalArgumentException | InputMismatchException e){
            return false;
        }
    }

    static boolean isValidQuestionList(List<Question> NQuestionList){
        try {
            if(NQuestionList.isEmpty()){
                throw new IllegalArgumentException();
            }
            if(NQuestionList.size() < 20){
                throw new IllegalArgumentException();
            }
            return true;
        }catch (IllegalArgumentException | InputMismatchException e){
            return false;
        }
    }

    private int id;
    private List<Question> questionList;
    private List<String> givenList;
    private int score;
    private float timeTaken;
    private boolean passed;

    private QuizImpl(int NId, List<Question> NQuestionList){
        this.id = NId;
        this.questionList = NQuestionList;
        this.givenList = new ArrayList<>();
        this.score = 0;
        this.timeTaken = 0.0f;
        this.passed = false;
    }

    public int getId() {
        return id;
    }
    public List<Question> getQuestionList() {
        return questionList;
    }
    public List<String> getGivenList() {
        return givenList;
    }
    public int getScore() {
        return score;
    }
    public float getTimeTaken() {
        return timeTaken;
    }
    public boolean getPassed() {
        return passed;
    }

    public void setId(int NId) {
        this.id = NId;
    }
    public void setQuestionList(List<Question> NQuestionList) {
        this.questionList = NQuestionList;
    }
    public void setGivenList(List<String> NGivenList){
        this.givenList = NGivenList;
    }
    public void setScore(int NScore) {
        this.score = NScore;
    }
    public void setTimeTaken(float NTimeTaken) {
        this.timeTaken = NTimeTaken;
    }
    public void setPassed(boolean NPassed) {
        this.passed = NPassed;
    }

    public String toString(){
        StringBuilder summary = new StringBuilder("Scored " + this.score + " out of " + this.getLength() + "\n");
        /*Iterating through each question in list, adding to summary if incorrect, will be incorrect if nothing added
        to givenList
         */
        for (int i = 0; i < this.questionList.size(); i++){
            if(!Objects.equals(this.givenList.get(i), "")){
                summary.append(this.questionList.get(i)).append("\n");
                summary.append("Response Given > ").append(this.givenList.get(i)).append("\n");
                summary.append("Correct Answer > ").append(this.questionList.get(i).getAnswer());
            }
        }
        return summary.toString();
    }

    public void incScore(){
        this.score += 1;
    }
    public int getLength(){
        return this.questionList.size();
    }
    public void addGiven(int index, String response){
        //adds response to givenList in same position as corresponding question in questionList

    }
    public void takeQuiz(){
        //iterates through the questions in the quiz, allowing the user to answer them and giving summary at end
    }
    static Quiz getInstance(int NId, List<Question> NQuestionList){
        if(isValidId(NId) && isValidQuestionList(NQuestionList)){
            return new QuizImpl(NId, NQuestionList);
        }
        else {
            throw new IllegalArgumentException();
        }
    }
}
