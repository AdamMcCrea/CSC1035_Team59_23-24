package src.quiz;

import src.question.Question;

import java.util.List;

public interface Quiz {
    int getId();
    List<Question> getQuestionList();
    List<String> getGivenList();
    int getScore();
    float getTimeTaken();
    boolean getPassed();

    void setId(int NId);
    void setQuestionList(List<Question> NQuestionList);
    void setGivenList(List<String> NGivenList);
    void setScore(int NScore);
    void setTimeTaken(float NTimeTaken);
    void setPassed(boolean NPassed);

    String toString();

    void incScore();
    int getLength();
    void addGiven(int index, String answer);
    void takeQuiz();
    void retakeQuiz();

}
