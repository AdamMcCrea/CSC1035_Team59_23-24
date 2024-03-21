package src.user;



public class QuizLogEntry {
    private String quizID;
    private  int AverageTimeTaken;
    private int numCompletedQuiz;
    private int numPassOutcomes;
    private int AverageMark;

    public QuizLogEntry(String quizID, int AverageTimeTaken, int numCompletedQuiz) {
        this.quizID = quizID;
        this.AverageTimeTaken = AverageTimeTaken;
        this.numCompletedQuiz = numCompletedQuiz;
        this.numPassOutcomes = numPassOutcomes;
        this.AverageMark = AverageMark;
    }

    public QuizLogEntry(String string, String AverageTimeTaken, int score) {
    }

    public String getQuizID(){
        return quizID;
    }

    public int getAverageTimeTaken(){
        return AverageTimeTaken;
    }
    public int getNumCompletedQuiz(){
        return numCompletedQuiz;
    }
    public int getNumPassOutcomes(){
        return numPassOutcomes;
    }

    public int getAverageMark(){
        return AverageMark;
    }
    @Override
    public String toString() {
        String outcomes = (AverageMark >= 50) ? "Pass:" : "Fail";
        return "Quiz ID:" + quizID + "Date:" + AverageTimeTaken + "Completed Quiz:" + numCompletedQuiz+ "Pass Outcomes:" + numPassOutcomes + "Score:" + AverageMark;
    }


}
