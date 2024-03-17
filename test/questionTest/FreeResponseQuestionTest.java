package test.questionTest;
import org.junit.Assert;
import org.junit.Test;
import src.question.FreeResponseQuestion;
import src.question.Question;

public class FreeResponseQuestionTest {
    @Test
    public void testIsValidAnswer(){
        //normal case
        Assert.assertTrue(FreeResponseQuestion.isValidAnswer("I am a valid answer 5"));
        //invalid
        Assert.assertFalse(FreeResponseQuestion.isValidAnswer("I am not a valid answer, :/*&*#/.,/@"));
        Assert.assertFalse(FreeResponseQuestion.isValidAnswer(""));
    }

    @Test
    public void testGetAnswer(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        Assert.assertEquals(question.getAnswer(), "answer");
    }

    @Test
    public void testSetAnswer(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        question.setAnswer("new answer");
        Assert.assertEquals(question.getAnswer(), "new answer");
    }

    @Test
    public void testGetInstanceNormal(){
        Assert.assertNotNull(FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE));

    }
    @Test(expected = IllegalArgumentException.class)
    public void testGetInstanceInvalidDescription(){
        FreeResponseQuestion.getInstance("***", "Answer", Question.Type.FREERESPONSE);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testGetInstanceInvalidAnswer(){
        FreeResponseQuestion.getInstance("description", "***", Question.Type.MULTIPLECHOICE);
    }
    //type does not need to be tested as is uses enums
    @Test
    public void testCheckAnswer(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        //This is the correct answer
        Assert.assertTrue(question.checkAnswer("answer"));
        //This is the wrong answer
        Assert.assertFalse(question.checkAnswer("not answer"));
    }

}
