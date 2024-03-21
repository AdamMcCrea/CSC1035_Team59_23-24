package question.test;
import org.junit.Assert;
import org.junit.Test;
import question.FreeResponseQuestion;


/**
 * This class tests the functionality of methods declared in the FreeResponseQuestion subclass, written for junit4
 * @author Adam Patchett-McCrea
 */
public class FreeResponseQuestionTest {
    /**
     * This test ensures that the isValidAnswer method correctly returns true if a valid answer is passed into it, and
     * false if an invalid character is used or an empty string is passed
     */
    @Test
    public void testIsValidAnswer(){
        Assert.assertTrue(FreeResponseQuestion.isValidAnswer("I am a valid answer 5"));
    }

    /**This test ensures that the IsValidAnswer method correctly throws an IllegalArgumentException when an empty
     * answer is passed into it
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidAnswerEmpty(){
       FreeResponseQuestion.isValidAnswer("");
    }

    /**
     * This test ensures that the isValidAnswer method correctly throws an IllegalArgumentException when one or more
     * invalid chars are entered
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidAnswerInvalidChar(){
        FreeResponseQuestion.isValidAnswer("I am not a valid answer, :/*&*#/.,/@");
    }


    /**
     * This test ensures that the getAnswer method returns the answer attribute of the question by creating a
     * FreeResponseQuestion object and calling the method, then checking it against an expected value
     */
    @Test
    public void testGetAnswer(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance(34, "description", "answer"
        );
        assert question != null;
        Assert.assertEquals(question.getAnswer(), "answer");
    }

    /**
     * This test ensures that the setAnswer method correctly sets the answer attribute by creating a MultipleChoiceQuestion
     * object and using the method to see if the answer string has updated
     */
    @Test
    public void testSetAnswerNormal(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance(34, "description", "answer"
        );
        assert question != null;
        question.setAnswer("new answer");
        Assert.assertEquals(question.getAnswer(), "new answer");
    }
    /**
     * This test ensures that an IllegalArgumentException is thrown when an invalid answer is passed into the method
     */
    @Test(expected = IllegalArgumentException.class)
    public void testSetAnswerInvalid(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance(34, "description", "answer"
        );
        assert question != null;
        question.setAnswer("***");
    }

    /**
     * This method ensures that a FreeResponseQuestion object is created when the getInstance method is called with
     * valid parameters
     */
    @Test
    public void testGetInstanceNormal(){
        Assert.assertNotNull(FreeResponseQuestion.getInstance(34, "description", "answer"
        ));

    }

    /**
     * This test ensures that an IllegalArgumentException is thrown when an invalid description parameter is passed
     * into the getInstance method
     */
    @Test(expected = IllegalArgumentException.class)
    public void testGetInstanceInvalidDescription(){
        FreeResponseQuestion.getInstance(34, "***", "Answer");
    }

    /**
     * This test ensures that an IllegalArgumentException is thrown when an invalid answer parameter is passed
     * into the getInstance method, type does not need to be validated in this way as it uses enums
     */
    @Test(expected = IllegalArgumentException.class)
    public void testGetInstanceInvalidAnswer(){
        FreeResponseQuestion.getInstance(34, "description", "***");
    }

    /**
     * This test ensures that the checkAnswer method returns true when the parameter is equal to the answer attribute
     * and false if not, this is done by creating a FreeResponseQuestion object and calling this method, passing in a
     * correct and incorrect answer
     */
    @Test
    public void testCheckAnswer(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance(34, "description", "answer"
        );
        //This is the correct answer
        assert question != null;
        Assert.assertTrue(question.checkAnswer("answer"));
        //This is the wrong answer
        Assert.assertFalse(question.checkAnswer("not answer"));
    }

}
