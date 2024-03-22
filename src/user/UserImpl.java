package user;

import question.Question;
import quiz.Quiz;
import quiz.QuizImpl;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class UserImpl implements User{
    String username;
    List<Question> correct = new ArrayList<>();
    List<Question> incorrect = new ArrayList<>();
    List<Question> notSeen = new ArrayList<>();
    List<Quiz> quizList = new ArrayList<>();

    /**
     * Applies validation to entered usernames to ensure that they are between 5 and 15 characters,
     * and contain at least 1 lowercase letter, 1 uppercase letter, and 1 number
     * @param username - The username to be validated
     * @return - Returns true if the username is valid, otherwise throws an IllegalArgumentException error
     * @author Adam Patchett-McCrea
     */
    public static boolean isValidUsername(String username){
        if(username.length() < 5 || username.length() > 15){
            throw new IllegalArgumentException("username is too big");
        }
        boolean oneLowerCase = false;
        boolean oneUpperCase = false;
        boolean oneNum = false;
        for(char c : username.toCharArray()){
            if(c>= 65 && c <= 90){
                oneUpperCase = true;
            } else if (c >= 97 && c <= 122) {
                oneLowerCase = true;
            } else if (c >= 48 && c <= 57) {
                oneNum = true;
            }
        }
        if(!oneNum || !oneLowerCase || !oneUpperCase){
            throw new IllegalArgumentException("username must contain at least 1 lower case letter, 1 upper case letter " +
                    "and 1 number");
        }
        return true;
    }

    /**
     * Checks if the quiz list is empty or not
     * @param quizList - The list to be checked
     * @return - Returns true if the list is not empty, otherwise throws an IllegalArgumentException error
     * @author Adam Patchett-McCrea
     */
    public static boolean isValidQuizList(List<Quiz> quizList){
        if(quizList.isEmpty()){
            throw new IllegalArgumentException("Quiz list is empty");
        }
        return true;
    }

    /**
     * Checks if the question list is empty or not
     * @param questionList - The list to be checked
     * @return - Returns true if the list is not empty, otherwise throws an IllegalArgumentException error
     * @author Adam Patchett-McCrea
     */
    public static boolean isValidQuestions(List<Question> questionList){
        if(questionList.isEmpty()){
            throw new IllegalArgumentException("Question list is empty");
        }
        return true;
    }

    /**
     * Getter method for the username attribute
     * @return - Returns the User's username attribute
     * @author Adam Patchett-McCrea
     */
    public String getUsername() {
        return username;
    }

    /**
     * Getter method for the correct attribute
     * @return - Returns the User's correct attribute
     * @author Adam Patchett-McCrea
     */
    public List<Question> getCorrectList() {
        return correct;
    }

    /**
     * Getter method for incorrect attribute
     * @return - Returns the User's incorrect attribute
     * @author Adam Patchett-McCrea
     */
    public List<Question> getIncorrectList() {
        return incorrect;
    }

    /**
     * Getter method for notSeen attribute
     * @return - Returns the User's notSeen attribute
     * @author Adam Patchett-McCrea
     */
    public List<Question> getNotSeenList() {
        return notSeen;
    }

    /**
     * Getter method for quizList attribute
     * @return - Returns the User's quizList attribute
     * @author Adam Patchett-McCrea
     */
    public List<Quiz> getQuizList() {
        return quizList;
    }

    /**
     * Setter method for username attribute
     * @param username - Given value to set the username attribute to
     * @author Adam Patchett-McCrea
     */
    public void setUsername(String username) {
        if(isValidUsername(username)){
            this.username = username;
        }
    }

    /**
     * Setter method for correct attribute
     * @param correctList - Given value to set the correct attribute to
     * @author Adam Patchett-McCrea
     */
    public void setCorrectList(List<Question> correctList) {
        if(isValidQuestions(correct))
            this.correct = correctList;
    }

    /**
     * Setter method for incorrect attribute
     * @param incorrect - Given value to set the incorrect attribute to
     * @author Adam Patchett-McCrea
     */
    public void setIncorrectList(List<Question> incorrect) {
        if(isValidQuestions(incorrect))
            this.incorrect = incorrect;
    }

    /**
     * Setter method for notSeen attribute
     * @param notSeen - Given value to set the notSeen attribute to
     * @author Adam Patchett-McCrea
     */
    public void setNotSeenList(List<Question> notSeen) {
        if(isValidQuestions(notSeen))
            this.notSeen = notSeen;
    }

    /**
     * Setter method for quizList attribute
     * @param quizList - Given value to set the quizList attribute to
     * @author Adam Patchett-McCrea
     */
    public void setQuizList(List<Quiz> quizList) {
        if(isValidQuizList(quizList))
            this.quizList = quizList;
    }

    /**
     * Method to retrieve a quiz from the quiz list by its ID
     * @param quizId - The ID of the quiz you are trying to retrieve
     * @return - If the quiz exists, it returns the quiz, otherwise it throws an IllegalArgumentException error
     * @author Adam Patchett-McCrea
     */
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

    /**
     * Combines the correct, incorrect, and notSeen lists into 1 big list to be used to generate a normal quiz
     * @return - If all 3 attributes are empty, it returns an empty list, else it returns a list of all questions
     * @author Adam Patchett-McCrea
     */
    public List<Question> combineQuestionLists(){
        //returns empty list if no questions
        if(notSeen.isEmpty() && incorrect.isEmpty() && correct.isEmpty()){
            return new ArrayList<>();
        }
        else {
            List<Question> combinedList = this.notSeen;
            if(this.incorrect != null){
                combinedList.addAll(incorrect);
            }
            if(this.correct != null){
                combinedList.addAll(correct);
            }
            return combinedList;
        }

    }

    /**
     * Generates a normal quiz randomly from a list of questions
     * @param questionList - List of questions to select from for the quiz
     * @return - Returns the generated quiz if the list is not empty, if it is then it throws an IllegalArgumentException error
     * @author Adam Patchett-McCrea
     */
    public Quiz generateQuiz(List<Question> questionList){
        if(isValidQuestions(questionList)){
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

            //adding new quiz to quizList
            Quiz quiz = QuizImpl.getInstance(this.quizList.size() + 1, chosenQuestions);
            this.quizList.add(quiz);
            return quiz;
        }
        else {
            throw new IllegalArgumentException("No questions are stored");
        }
    }

    /**
     * Combines the incorrect, and notSeen lists into 1 big list to be used to generate a normal quiz
     * @return - If both attributes are empty, it returns an empty list, else it returns a list of all questions
     * @author Adam Patchett-McCrea
     */
    public List<Question> combineRevisionLists(){
        if(notSeen.isEmpty() && incorrect.isEmpty() && correct.isEmpty()){
            return new ArrayList<>();
        }
        else {
            List<Question> revisionList = this.notSeen;
            if (this.incorrect != null) {
                revisionList.addAll(incorrect);
            }
            return revisionList;
        }
    }

    /**
     * Moves a question from notSeen to correct
     * @param question - The question that has been answered
     * @author Adam Patchett-McCrea
     */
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

    /**
     * Moves a question from notSeen to incorrect
     * @param question - The question that has been answered
     * @author Adam Patchett-McCrea
     */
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

    /**
     * This method checks if any changes have occurred between the Question lists in the DB and user object, this method
     * then ensures that changes to the DB are enforced on the lists of questions in the user object
     * @param loadedQuestionList - List of questions from DB
     * @author Adam Patchett-McCrea
     */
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

    /**
     * This method simply returns the format of one of the table rows
     * @return - the format of a row of the table
     */
    public String giveTableRowFormat(){
        return "| %-5s | %-10s | %5s | %5s |%n";
    }

    /**
     * This method prints a table to the console, displaying information about each of the quizzes the user has completed
     * @author Adam Patchett-McCrea
     */
    public void generateTable(){
        int cols = 4;
        int rows = this.quizList.size();

        //printing headings for cols:

        System.out.printf("----------------------------------------%n");
        System.out.printf(this.giveTableRowFormat(), "Id", "Time Taken", "Score", "Outcome");
        System.out.printf("----------------------------------------%n");

        for(int i = 0; i < rows; i++){
            Quiz current = this.quizList.get(i);
            String outcome;
            //handling boolean pass value
            if(current.getPassed()){ outcome = "Pass";}
            else {outcome = "Fail";}
            System.out.printf(this.giveTableRowFormat(), Integer.toString(current.getId()), Float.toString(current.getTimeTaken()),
                    Integer.toString(current.getScore()), outcome);
        }
        System.out.println("----------------------------------------%n");
    }

    /**
     * This method is used to generate 2 text files, one of which contains the string representations of all of the
     * questions in the quiz, the other contains string representations of quizzes with the answers
     * @param quizId - the id of the quiz that the files will be created for
     * @throws IOException - if the files could not be generated
     * @author Adam Patchett-McCrea
     */
    public void generatePenPaperFiles(int quizId) throws IOException {
        //finding quiz corresponding to id:
        Quiz quiz = getQuiz(quizId);

        File penPaperQuestions = new File("pen paper files/questions.txt");
        File penPaperAnswers = new File("pen paper files/answers.txt");
        try{

            FileWriter fileWriter = new FileWriter(penPaperQuestions);
            BufferedWriter f = new BufferedWriter(fileWriter);

            //writing questions:
            for(int i = 1; i <= quiz.getQuestionList().size(); i++){
                Question current = quiz.getQuestionList().get(i - 1);
                f.write(i + ". " + current + "\n");
                if(quiz.getQuestionList().get(i - 1).getType() == Question.Type.MULTIPLECHOICE){
                    f.write(current.getOptions());
                }
                f.write("\n");
            }
            f.close();

             fileWriter = new FileWriter(penPaperAnswers);
             f = new BufferedWriter(fileWriter);

            //writing answers:
            for (int i = 1; i <= quiz.getQuestionList().size(); i++){
                Question current = quiz.getQuestionList().get(i - 1);
                f.write(i + ". " + current + "\n");
                if(quiz.getQuestionList().get(i - 1).getType() == Question.Type.MULTIPLECHOICE){
                    f.write(current.getOptions());
                }
                f.write("\nAnswer(s) > " + current.getAnswer());
            }
            f.close();


        }catch (IOException e){
            throw new IOException("An error occurred while writing to the file: " + e.getMessage());
        }
    }

    /**
     * This method is called automatically when the object is printed, it returns a summary of the user's performance
     * throughout all quizzes with average statistics over these quizzes, if user has not completed any quizzes, an
     * IllegalArgumentException is thrown by isValidQuizList
     * @return - a string summary of the user's performance during every quiz they have completed
     * @author Adam Patchett-McCrea
     */
    public String toString(){
        isValidQuizList(this.quizList);

        float averageTime = 0;
        int averageScore = 0;
        int numPasses = 0;
        for (Quiz quiz : this.quizList){
            averageTime += quiz.getTimeTaken();
            averageScore += quiz.getScore();
            if(quiz.getPassed()){
                numPasses ++;
            }
        }
        averageTime = averageTime / this.quizList.size();
        averageScore = averageScore / this.quizList.size();

        return "Average Time Taken per Quiz: " + averageTime + "\n"
                + "Number of Quizzes Completed: " + this.quizList.size() + "\n"
                + "Number of Pass Outcomes: " + numPasses + "\n"
                + "Average Score: " + averageScore + "\n";
    }

    /**
     * The constructor method, used to create an object of this class, this is private as it is called through the
     * static getInstance method to enforce validation without creating an object, uses the superclass' setAll method to
     * set all superclass attributes
     * @param username the new username attribute of the user
     * @author Adam Patchett-McCrea
     */
    private UserImpl (String username){
        this.username = username;
    }

    /**
     * static method used to validate the inputs to it and create an object if these inputs are valid, without creating
     * an object to do this, hence why it is static
     * @param username - the new username of the user object
     * @return the created FreeResponseQuestion object if the parameter is valid
     */
    public static User getInstance(String username){
        try{
            if(isValidUsername(username)){
                return new UserImpl(username);
            }
        } catch (IllegalArgumentException e){
        throw new IllegalArgumentException(e.getMessage());
    }

        //needed or error thrown, code will never reach this
        return null;
    }

}
