package src.quiz;

import src.question.Question;

import java.util.List;

/**
 * This is the interface for the Quiz class, defining which methods can be accessed by external classes
 */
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
