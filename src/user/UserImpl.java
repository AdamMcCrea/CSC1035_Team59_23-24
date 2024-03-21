package user;

import question.Question;
import quiz.Quiz;

import java.util.List;

public class UserImpl implements User{
    String Username;
    List<Question> correct;
    List<Question> incorrect;
    List<Question> notSeen;
    List<Quiz> quizList;

    public String getUsername() {
        return Username;
    }

    public List<Question> getCorrectList() {
        return null;
    }

    public List<Question> getIncorrectList() {
        return null;
    }

    public List<Question> getNotSeenList() {
        return null;
    }

    public List<Quiz> getQuizList() {
        return quizList;
    }

    public void setUsername(String username) {
        Username = username;
    }

    public void setCorrect(List<Question> correct) {
        this.correct = correct;
    }

    public void setIncorrect(List<Question> incorrect) {
        this.incorrect = incorrect;
    }

    public void setNotSeen(List<Question> notSeen) {
        this.notSeen = notSeen;
    }

    public void setQuizList(List<Quiz> quizList) {
        this.quizList = quizList;
    }
    public Quiz getQuiz(int quizId){
        //return Quiz corresponding to id
    }
    public Quiz generateQuiz(){
        //generates and returns new quiz
    }
    public List<Question> combineRevisionLists(){
        //returns list of questions in not seen and incorrect
    }
    public Quiz generateRevisionQuiz(){
        //generates and returns list of questions not seen or incorrect
    }
    public void setCorrect(Question question){
        //adds a question to correct list
    }
    public void setIncorrect(Question question){
        //adds a question to the incorrect list
    }
    public void updateCheck(){
        //updates questions in list to reflect DB change
    }
    public String generateTable(){
        //returns string table of user progress
    }
    public void generatePenPaperFiles(int quizId){
        //generates Pen Paper quizzes in files
    }
    public String toString(){
        //returns summary of user's performance in all quizzes
    }


}
