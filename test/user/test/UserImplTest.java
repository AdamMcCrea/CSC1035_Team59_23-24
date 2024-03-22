package user.test;

import org.junit.Assert;
import org.junit.Test;
import question.FreeResponseQuestion;
import question.Question;
import quiz.Quiz;
import quiz.QuizImpl;
import user.UserImpl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class UserImplTest {
    @Test
    public void testIsValidUsernameNormal(){
        Assert.assertTrue(UserImpl.isValidUsername("ValidUser123"));
    }
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidUsernameTooShort(){
        UserImpl.isValidUsername("Abc3");
    }
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidUsernameTooLong(){
        UserImpl.isValidUsername("IAmTooLong577777");
    }
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidUsernameNoUpperCase(){
        UserImpl.isValidUsername("iaminvalid3");
    }
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidUsernameNoLowerCase(){
        UserImpl.isValidUsername("IAMINVALID4");
    }
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidUsernameNoNum(){
        UserImpl.isValidUsername("IAmInvalid");
    }
    @Test
    public void testIsValidQuizListNormal(){
        Question question1 = FreeResponseQuestion.getInstance(1, "description", "answer");
        Question question2 = FreeResponseQuestion.getInstance(2, "description", "answer");
        Question question3 = FreeResponseQuestion.getInstance(3, "description", "answer");

        Quiz quiz1 = QuizImpl.getInstance(1, Arrays.asList(question1, question2));
        Quiz quiz2 = QuizImpl.getInstance(1, Collections.singletonList(question3));

        Assert.assertTrue(UserImpl.isValidQuizList(Arrays.asList(quiz1, quiz2)));
    }
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidQuizListEmpty(){
        UserImpl.isValidQuizList(new ArrayList<>());
    }
    @Test
    public void testIsValidQuestionsNormal(){
        Question question1 = FreeResponseQuestion.getInstance(1, "description", "answer");
        Question question2 = FreeResponseQuestion.getInstance(2, "description", "answer");
        Question question3 = FreeResponseQuestion.getInstance(3, "description", "answer");

        Assert.assertTrue(UserImpl.isValidQuestions(Arrays.asList(question1, question2, question3)));
    }
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidQuestionEmpty(){
        UserImpl.isValidQuestions(new ArrayList<>());
    }


}
