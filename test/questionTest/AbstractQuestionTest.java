package test.questionTest;
import org.junit.Assert;
import org.junit.Test;
import src.question.AbstractQuestion;
//imported to test get / set methods as abstract class has no constructor
import src.question.FreeResponseQuestion;
import src.question.Question;

public class AbstractQuestionTest {

    @Test
    public void testIsValidDescriptionNormal(){
        Assert.assertTrue(AbstractQuestion.isValidDescription("This is a valid Desciption?:\n1. I am an " +
                "option as this question may be multiple choice"));
    }

    @Test
    public void testIsValidDescriptionInvalid(){
        Assert.assertFalse(AbstractQuestion.isValidDescription("I am not a valid description, *#@@____&&"));
        Assert.assertFalse(AbstractQuestion.isValidDescription(""));
    }
    @Test
    public void getId(){
        FreeResponseQuestion.g
    }
}
