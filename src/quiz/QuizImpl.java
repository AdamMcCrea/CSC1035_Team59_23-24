package src.quiz;

import src.question.Question;

import java.io.Serializable;
import java.util.*;

public class QuizImpl implements Quiz, Serializable {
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
        StringBuilder summary = new StringBuilder("Scored " + this.score + " out of " + this.getLength() + ", ");
        if(passed){
            summary.append("Pass, ");
        }
        else {
            summary.append("Failed, ");
        }
        summary.append("Time taken: ").append(this.timeTaken).append("\n");
        /*Iterating through each question in list, adding to summary if incorrect, will be incorrect if nothing added
        to givenList
         */
        for (int i = 0; i < this.questionList.size(); i++){
            if(!Objects.equals(this.givenList.get(i), "")){
                summary.append((i + 1)).append(" ").append(this.questionList.get(i)).append("\n");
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
        this.givenList.set(index, response);

    }
    public void takeQuiz(){
        Scanner s = new Scanner(System.in);
        long startTime = System.currentTimeMillis();
        for(int i = 0; i < this.questionList.size(); i++){
            Question current = this.questionList.get(i);
            System.out.println((i + 1) + " " + current);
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
    public void retakeQuiz(){
        this.score = 0;
        this.timeTaken = 0;
        this.givenList = new ArrayList<>();
        this.passed = false;
        takeQuiz();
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
