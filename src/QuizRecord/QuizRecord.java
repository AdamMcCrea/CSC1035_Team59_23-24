package src.QuizRecord;

import java.io.IOException;

//public class src.QuizRecord.src.QuizRecord implements Serializable {
//
//}

public interface QuizRecord {
    void readQuestions() throws IOException, ClassNotFoundException;
    void addQuestion(String questionText, String option1, String option2, String option3, String option4, int correctOption) throws IOException;
    void writeQuestions() throws IOException;
    void readUsers() throws IOException, ClassNotFoundException;
    void addUser(String username) throws IOException;
    void writeUsers() throws IOException;
    void removeQuestion(String questionID) throws IOException;
    void removeUser(String username) throws IOException;
    void modifyQuestion(String questionID, String newQuestionText, String newOption1, String newOption2, String newOption3, String newOption4, int newCorrectOption) throws IOException;
    void modifyUser(String username, String newUsername) throws IOException;
    void listQuestions();
    void listUsers();
}
