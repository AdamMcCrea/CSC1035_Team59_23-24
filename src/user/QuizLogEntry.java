package src.user;

import java.util.Date;
public class QuizLogEntry {
    private String quizID;
    private  Date AverageTimeTaken;
    private int numCompletedQuiz;
    private int numPassOutcomes;
    private int AverageMark;

    public QuizLogEntry(String quizID, Date AverageTimeTaken, int numCompletedQuiz, int numPassOutcomes, int AverageMark) {
        this.quizID = quizID;
        this.AverageTimeTaken = AverageTimeTaken;
        this.numCompletedQuiz = numCompletedQuiz;
        this.numPassOutcomes = numPassOutcomes;
        this.AverageMark = AverageMark;
    }
    public String getQuizID(){
        return quizID;
    }

    public Date AverageTimeTaken(){
        return AverageTimeTaken;
    }
    public int getNumCompletedQuiz(){
        return numCompletedQuiz;
    }
    public int getNumPassOutcomes(){
        return numPassOutcomes;
    }

    public int AverageMark(){
        return AverageMark;
    }
    @Override
    public String toString() {
        String outcomes = (score >= 50) ? "Pass:" : "Fail";
        return "Quiz ID:" + quizID + "Date:" + AverageTimeTaken + "Completed Quiz:" + numCompletedQuiz+ "Pass Outcomes:" + numPassOutcomes + "Score:" + AverageMark;
    }
}
