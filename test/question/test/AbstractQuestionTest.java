package test.question.test;
import org.junit.Assert;
import org.junit.Test;
import src.question.AbstractQuestion;
//imported to test get / set methods as abstract class has no constructor
import src.question.FreeResponseQuestion;
import src.question.Question;

import java.util.Objects;

/**
 * This class tests the functionality of methods declared in the AbstractQuestion superclass
 */
public class AbstractQuestionTest {

    /**
     * This test ensures that the isValidDescription method returns true when the description is valid
     */
    @Test
    public void testIsValidDescriptionNormal(){
        Assert.assertTrue(AbstractQuestion.isValidDescription("This is a valid Description?\n1. I am an " +
                "option as this question may be multiple choice"));
    }

    /**
     * This test ensures that the isValidDescription method returns false when an invalid character is used of the
     * description is empty
     */
    @Test
    public void testIsValidDescriptionInvalid(){
        Assert.assertFalse(AbstractQuestion.isValidDescription("I am not a valid description, *#@@____&&"));
        Assert.assertFalse(AbstractQuestion.isValidDescription(""));
    }

    /**
     * This test ensures that the getId method returns the id attribute of the question by creating a question object
     * and calling the method, then checking it against an expected value
     */
    @Test
    public void testGetId(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        Assert.assertEquals(question.getId(), Objects.hash("description"));
    }

    /**
     * This test ensures that the getDescription method returns the description attribute of the question by creating
     * a question object and calling the method, then checking it against an expected value
     */
    @Test
    public void testGetDescription(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        Assert.assertEquals(question.getDescription(), "description");
    }

    /**
     * This test ensures that the getType method returns the type attribute of the question by creating a question object
     * and calling the method, then checking it against an expected value
     */
    @Test
    public void testGetType(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        Assert.assertEquals(question.getType(), Question.Type.FREERESPONSE);
    }

    /**
     * This test ensures that the setId method correctly sets the value of the id attribute by creating a question object
     * and calling the method to change id value, then checking if it has changed
     */
    @Test
    public void testSetId(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        question.setId(1);
        Assert.assertEquals(question.getId(), 1);
    }

    /**
     * This test ensures that the setDescription method correctly sets the value of the description attribute by creating a
     * question object and calling the method to change id value, then checking if it has changed
     */
    @Test
    public void testSetDescription(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        question.setDescription("desc");
        Assert.assertEquals(question.getDescription(), "desc");
    }

    /**
     * This test ensures that the setType method correctly sets the value of the type attribute by creating a question object
     * and calling the method to change id value, then checking if it has changed
     */
    @Test
    public void testSetType(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        question.setType(Question.Type.MULTIPLECHOICE);
        Assert.assertEquals(question.getType(), Question.Type.MULTIPLECHOICE);
    }

    /**
     * This test ensures that the ToString() method returns a string representation of the object (by returning the
     * description attribute), this is done by creating a Question object and checking if the toString method returns
     * an expected value
     */
    @Test
    public void testToString(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        Assert.assertEquals(question.toString(), "description");
    }

    /**
     * This test ensures that all attributes in this class are set by the setAll method, this is done by creating a
     * Question object, calling the method and checking that the values have changed against expected values
     */
    @Test
    public void testSetAll(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        question.setAll("new description", Question.Type.MULTIPLECHOICE);
        Assert.assertEquals(question.getDescription(), "new description");
        Assert.assertEquals(question.getType(), Question.Type.MULTIPLECHOICE);
    }

    /**
     * This test ensures that the equals method correctly returns true if the object being passed into it contains the
     * same attributes as the original object (or if the same object is passed) and false if the objects are not the same.
     * This is done by creating many Quiz objects, 2 of which are the same as each-other, the other Questions contain 1
     * attribute which is different from the original tests, the equals method is then ran for these
     */
    @Test
    public void testEquals(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        FreeResponseQuestion questionSame = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        FreeResponseQuestion questionDiffDesc = FreeResponseQuestion.getInstance("descriptions", "answer",
                Question.Type.FREERESPONSE);
        FreeResponseQuestion questionDiffAns = FreeResponseQuestion.getInstance("descriptions", "ans",
                Question.Type.FREERESPONSE);
        //these questions are equal
        Assert.assertTrue(question.equals(questionSame));
        //these questions are not equal, different description
        Assert.assertFalse(question.equals(questionDiffDesc));
        //these questions are not equal, different answer
        Assert.assertFalse(question.equals(questionDiffAns));
        //these questions are the same
        Assert.assertTrue(question.equals(question));
    }



}