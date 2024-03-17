package test.questionTest;
import org.junit.Assert;
import org.junit.Test;
import src.question.AbstractQuestion;
//imported to test get / set methods as abstract class has no constructor
import src.question.FreeResponseQuestion;
import src.question.Question;

import java.util.Objects;

public class AbstractQuestionTest {

    @Test
    public void testIsValidDescriptionNormal(){
        Assert.assertTrue(AbstractQuestion.isValidDescription("This is a valid Description?\n1. I am an " +
                "option as this question may be multiple choice"));
    }

    @Test
    public void testIsValidDescriptionInvalid(){
        Assert.assertFalse(AbstractQuestion.isValidDescription("I am not a valid description, *#@@____&&"));
        Assert.assertFalse(AbstractQuestion.isValidDescription(""));
    }
    @Test
    public void testGetId(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        Assert.assertEquals(question.getId(), Objects.hash("description"));
    }
    @Test
    public void testGetDescription(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        Assert.assertEquals(question.getDescription(), "description");
    }
    @Test
    public void testGetType(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        Assert.assertEquals(question.getType(), Question.Type.FREERESPONSE);
    }
    @Test
    public void testSetId(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        question.setId(1);
        Assert.assertEquals(question.getId(), 1);
    }
    @Test
    public void testSetDescription(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        question.setDescription("desc");
        Assert.assertEquals(question.getDescription(), "desc");
    }
    @Test
    public void testSetType(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        question.setType(Question.Type.MULTIPLECHOICE);
        Assert.assertEquals(question.getType(), Question.Type.MULTIPLECHOICE);
    }
    @Test
    public void testToString(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        Assert.assertEquals(question.toString(), "description");
    }
    @Test
    public void testSetAll(){
        FreeResponseQuestion question = FreeResponseQuestion.getInstance("description", "answer",
                Question.Type.FREERESPONSE);
        question.setAll("new description", Question.Type.MULTIPLECHOICE);
        Assert.assertEquals(question.getDescription(), "new description");
        Assert.assertEquals(question.getType(), Question.Type.MULTIPLECHOICE);
    }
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