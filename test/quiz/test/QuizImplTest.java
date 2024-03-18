package quiz.test;
import org.junit.Assert;
import org.junit.Test;
import question.FreeResponseQuestion;
import quiz.Quiz;
import quiz.QuizImpl;
import question.Question;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;

/**
 * This class tests the functionality of methods declared in the FreeResponseQuestion subclass
 */
public class QuizImplTest {

    @Test
    public void testIsValidId(){
        //valid
        Assert.assertTrue(QuizImpl.isValidId(1));
        //invalid
        Assert.assertFalse(QuizImpl.isValidId(-1));
        Assert.assertFalse(QuizImpl.isValidId(0));
    }
    @Test
    public void testIsValidQuestionList(){
        Question question1 = FreeResponseQuestion.getInstance("description1", "answer1");
        Question question2 = FreeResponseQuestion.getInstance("description2", "answer2");
        Question question3 = FreeResponseQuestion.getInstance("description3", "answer3");
        Question question4 = FreeResponseQuestion.getInstance("description4", "answer4");
        Question question5 = FreeResponseQuestion.getInstance("description5", "answer5");
        Question question6 = FreeResponseQuestion.getInstance("description6", "answer6");
        Question question7 = FreeResponseQuestion.getInstance("description7", "answer7");
        Question question8 = FreeResponseQuestion.getInstance("description8", "answer8");
        Question question9 = FreeResponseQuestion.getInstance("description9", "answer9");
        Question question10 = FreeResponseQuestion.getInstance("description10", "answer10");
        Question question11 = FreeResponseQuestion.getInstance("description11", "answer11");
        Question question12 = FreeResponseQuestion.getInstance("description12", "answer12");
        Question question13 = FreeResponseQuestion.getInstance("description13", "answer13");
        Question question14 = FreeResponseQuestion.getInstance("description14", "answer14");
        Question question15 = FreeResponseQuestion.getInstance("description15", "answer15");
        Question question16 = FreeResponseQuestion.getInstance("description16", "answer16");
        Question question17 = FreeResponseQuestion.getInstance("description17", "answer17");
        Question question18 = FreeResponseQuestion.getInstance("description18", "answer18");
        Question question19 = FreeResponseQuestion.getInstance("description19", "answer19");
        Question question20 = FreeResponseQuestion.getInstance("description20", "answer20");
        Question question21 = FreeResponseQuestion.getInstance("description21", "answer21");

        //valid list
        List<Question> valid = Arrays.asList(question1, question2, question3);
        Assert.assertTrue(QuizImpl.isValidQuestionList(valid));
        //invalid

        //empty list
        Assert.assertFalse(QuizImpl.isValidQuestionList(new ArrayList<Question>()));
        //too big
        List<Question> tooBig = Arrays.asList(question1, question2, question3, question4, question5, question6,
                question7, question8, question9, question10, question11, question12, question13, question14, question15,
                question16, question17, question18, question19, question20, question21);
        Assert.assertFalse(QuizImpl.isValidQuestionList(tooBig));


    }
}
