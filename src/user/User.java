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
    void setCorrectList(List<Question> correctList);
    void setIncorrectList(List<Question> incorrectList);
    void setNotSeenList(List<Question> notSeenList);
    void setQuizList(List<Quiz> quizList);
    Quiz getQuiz(int quizId);
    Quiz generateQuiz(int Nid, List<Question> questionList);
    List<Question> combineRevisionLists();
    List<Question> combineQuestionLists();
    void setCorrect(Question question);
    void setIncorrect(Question question);
    void updateCheck();
    String generateTable();
    void generatePenPaperFiles(int quizId);
    String toString();
}
