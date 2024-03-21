package user;

import QuizRecord.QuizRecordManager;
import question.Question;
import quiz.Quiz;
import quiz.QuizImpl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class UserImpl implements User{
    String Username;
    List<Question> correct;
    List<Question> incorrect;
    List<Question> notSeen;
    List<Quiz> quizList;

    public static boolean isValidQuizList(List<Quiz> quizList){
        if(!(quizList.isEmpty())){
            throw new IllegalArgumentException("Quiz list is empty");
        }
        return true;
    }
    public static boolean isValidCombinedQuestions(List<Question> questionList){
        if(!(questionList.isEmpty())){
            throw new IllegalArgumentException("Quiz list is empty");
        }
        return true;
    }

    public String getUsername() {
        return Username;
    }

    public List<Question> getCorrectList() {
        return correct;
    }

    public List<Question> getIncorrectList() {
        return incorrect;
    }

    public List<Question> getNotSeenList() {
        return notSeen;
    }

    public List<Quiz> getQuizList() {
        return quizList;
    }

    public void setUsername(String username) {
        Username = username;
    }

    public void setCorrectList(List<Question> correct) {
        this.correct = correct;
    }

    public void setIncorrectList(List<Question> incorrect) {
        this.incorrect = incorrect;
    }

    public void setNotSeenList(List<Question> notSeen) {
        this.notSeen = notSeen;
    }

    public void setQuizList(List<Quiz> quizList) {
        this.quizList = quizList;
    }
    public Quiz getQuiz(int quizId){
        //error handling for empty quizList
        if(this.quizList.isEmpty()){
            throw new IllegalArgumentException("This user has not completed any quizzes");
        }
        boolean found = false;
        for (Quiz quiz : this.quizList) {
            if (quiz.getId() == quizId) {
                return quiz;
            }
        }
        //error handling if quiz is not in list
        if(!found){
            throw new IllegalArgumentException("Quiz corresponding to id does not exist");
        }
        //will never happen but needed for code to run:
        return null;
    }
    public List<Question> combineQuestionLists(){
        List<Question> combinedList = new ArrayList<>(this.incorrect);
        combinedList.addAll(notSeen);
        combinedList.addAll(correct);
        return combinedList;
    }
    public Quiz generateQuiz(int NId, List<Question> questionList){
        if(isValidCombinedQuestions(questionList)){
            Random r = new Random();
            int length = 0;
            if(questionList.size() < 20){
                /*
                generating random quiz between 1 and size of qu
                 */
                length = r.nextInt(questionList.size()) + 1;
            }
            else {
                /*
                generating random number between 1 and 20 if quizList has 20 or more questions as sufficient questions
                to fill list
                 */
                length = r.nextInt(20) + 1;
            }
            //list to store selected questions to ensure duplicates not present
            List<Integer> chosenQuestionNums = new ArrayList<>();
            List<Question> chosenQuestions = new ArrayList<>();
            //iterates until quiz is full of questions,
            int x = 0;
            do{
                int questionNum = r.nextInt(questionList.size());
                if(!chosenQuestionNums.contains(questionNum)){
                    chosenQuestionNums.add(questionNum);
                    chosenQuestions.add(questionList.get(questionNum));
                    x++;
                }
            }while (x < length);

            return QuizImpl.getInstance(NId, chosenQuestions);
        }
        else {
            throw new IllegalArgumentException("No questions are stored");
        }
    }
    public List<Question> combineRevisionLists(){
        List<Question> revisionList = new ArrayList<>(this.incorrect);
        revisionList.addAll(notSeen);
        return revisionList;
    }
    public void setCorrect(Question question){
        if(this.incorrect.contains(question)){
            this.incorrect.remove(question);
            this.correct.add(question);

        } else if (this.notSeen.contains(question)) {
            this.notSeen.remove(question);
            this.correct.add(question);

        }
        else {
            throw new IllegalArgumentException("Question is already correct");
        }
    }
    public void setIncorrect(Question question){
        if(this.correct.contains(question)){
            this.correct.remove(question);
            this.incorrect.add(question);
        } else if (this.notSeen.contains(question)) {
            this.notSeen.remove(question);
            this.incorrect.add(question);
        }
        else {
            throw new IllegalArgumentException("Question is already incorrect");
        }
    }
    public void updateCheck(List<Question> loadedQuestionList){
        List<Question> currentList = new ArrayList<>(this.combineQuestionLists());
        List<Question> storedList = new ArrayList<>(loadedQuestionList);
        boolean allQuestionsContained = true;
        List<Question> differenceList = new ArrayList<>();

        //checking which questions have been removed from DB
        for (Question question : currentList) {
            if (!storedList.contains(question)) {
                allQuestionsContained = false;
                differenceList.add(question);
            }
        }
        //Iterating through list of questions that aren't in DB, removing from user
        for(Question question : differenceList){
            if(this.correct.contains(question)){
                this.correct.remove(question);
            } else if (this.incorrect.contains(question)) {
                this.incorrect.remove(question);
            } else if (this.notSeen.contains(question)) {
                this.notSeen.remove(question);
            }

        }
        //checking which questions have been added to DB
        differenceList = new ArrayList<>();
        for (Question question : storedList) {
            if (!currentList.contains(question)) {
                allQuestionsContained = false;
                differenceList.add(question);
            }
        }
        //Adding new Questions in DB to user
        this.notSeen.addAll(differenceList);
    }
    public String generateTable(){
        int cols = 4;
        int rows = this.quizList.size();

        for(int i = 0; i < cols; i++){
            //quidId:
            System.out.println();

            //timeTaken:
            System.out.println();
            //score:
            System.out.println();

            //outcome (pass / fail)
            System.out.println();
        }
    }
    public void generatePenPaperFiles(int quizId){
        //generates Pen Paper quizzes in files
    }
    public String toString(){
        //returns summary of user's performance in all quizzes
    }


}
