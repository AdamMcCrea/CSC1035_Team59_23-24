package src.user;

import java.util.Date;
public class QuizLogEntry {
    private String quizID;
    private  Date AverageTimeTaken;
    private int AverageMark;

    public QuizLogEntry(String quizID, Date AverageTimeTaken, int AverageMark) {
        this.quizID = quizID;
        this.AverageTimeTaken = AverageTimeTaken;
        this.AverageMark = AverageMark;
    }
    public String getQuizID(){
        return quizID;
    }

    public Date AverageTimeTaken(){
        return AverageTimeTaken;
    }

    public int AverageMark(){
        return AverageMark;
    }
}
