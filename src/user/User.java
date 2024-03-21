package user;

import question.Question;
import quiz.Quiz;

import java.util.List;

public interface User {
    String getUsername();
    List<Question> getCorrectList();
    List<Question> getIncorrectList();
    List<Question> getNotSeenList();
    List<Quiz> getQuizList();
    void setUsername(String username);
    void setcorrectList(List<Question> correctList);
    void setIncorrectList(List<Question> incorrectList);
    void setNotSeenList(List<Question> notSeenList);
    void setquizList();
    Quiz getQuiz(int quizId);
    Quiz generateQuiz();
    List<Question> combineRevisionLists();
    Quiz generateRevisionQuiz();
    void setCorrect(Question question);
    void setIncorrect(Question question);
    void updateCheck();
    String generateTable();
    void generatePenPaperFiles(int quizId);
    String toString();
}
