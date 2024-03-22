package user.test;

import org.junit.Assert;
import org.junit.Test;
import question.FreeResponseQuestion;
import question.Question;
import quiz.Quiz;
import quiz.QuizImpl;
import user.User;
import user.UserImpl;

import java.util.*;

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

    @Test
    public void testGetUsername(){
        User user = UserImpl.getInstance("Username1");
        assert user != null;
        Assert.assertEquals("Username1", user.getUsername());
    }
    @Test
    public void testSetUsername(){
        User user = UserImpl.getInstance("Username1");
        assert user != null;
        user.setUsername("Username2");
        Assert.assertEquals(user.getUsername(), "Username2");
    }
    @Test
    public void testGetAndSetCorrectList(){
        Question question1 = FreeResponseQuestion.getInstance(1, "description", "answer");
        Question question2 = FreeResponseQuestion.getInstance(2, "description", "answer");
        Question question3 = FreeResponseQuestion.getInstance(3, "description", "answer");

        User user = UserImpl.getInstance("Username1");
        List<Question> correctList = Arrays.asList(question1, question2, question3);
        assert user != null;
        user.setCorrectList(correctList);

        Assert.assertEquals(user.getCorrectList(), correctList);
    }
    @Test
    public void tesGetAndSetIncorrectList(){
        Question question1 = FreeResponseQuestion.getInstance(1, "description", "answer");
        Question question2 = FreeResponseQuestion.getInstance(2, "description", "answer");
        Question question3 = FreeResponseQuestion.getInstance(3, "description", "answer");

        User user = UserImpl.getInstance("Username1");
        List<Question> incorrectList = Arrays.asList(question1, question2, question3);
        assert user != null;
        user.setIncorrectList(incorrectList);

        Assert.assertEquals(user.getIncorrectList(), incorrectList);
    }
    @Test
    public void testGetAndSetNotSeenList(){
        Question question1 = FreeResponseQuestion.getInstance(1, "description", "answer");
        Question question2 = FreeResponseQuestion.getInstance(2, "description", "answer");
        Question question3 = FreeResponseQuestion.getInstance(3, "description", "answer");

        User user = UserImpl.getInstance("Username1");
        List<Question> notSeenList = Arrays.asList(question1, question2, question3);
        assert user != null;
        user.setIncorrectList(notSeenList);

        Assert.assertEquals(user.getNotSeenList(), notSeenList);
    }
    @Test
    public void testGetAndSetQuizList(){
        Question question1 = FreeResponseQuestion.getInstance(1, "description", "answer");
        Question question2 = FreeResponseQuestion.getInstance(2, "description", "answer");
        Question question3 = FreeResponseQuestion.getInstance(3, "description", "answer");

        Quiz quiz1 = QuizImpl.getInstance(1, Arrays.asList(question1, question2));
        Quiz quiz2 = QuizImpl.getInstance(2, Collections.singletonList(question3));

        User user = UserImpl.getInstance("Username1");

        List<Quiz> quizList = Arrays.asList(quiz1, quiz2);

        user.setQuizList(quizList);
        Assert.assertEquals(user.getQuizList(), quizList);
    }
    @Test
    public void testGetQuizNormal(){
        Question question1 = FreeResponseQuestion.getInstance(1, "description", "answer");
        Question question2 = FreeResponseQuestion.getInstance(2, "description", "answer");
        Question question3 = FreeResponseQuestion.getInstance(3, "description", "answer");

        Quiz quiz1 = QuizImpl.getInstance(1, Arrays.asList(question1, question2));
        Quiz quiz2 = QuizImpl.getInstance(2, Collections.singletonList(question3));

        User user = UserImpl.getInstance("Username1");
        user.setQuizList(Arrays.asList(quiz1, quiz2));
        Assert.assertEquals(user.getQuiz(1), quiz1);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testGetQuizNoQuizzes(){
        Question question1 = FreeResponseQuestion.getInstance(1, "description", "answer");
        Question question2 = FreeResponseQuestion.getInstance(2, "description", "answer");

        Quiz quiz1 = QuizImpl.getInstance(1, Arrays.asList(question1, question2));

        User user = UserImpl.getInstance("Username1");
        assert user != null;
        user.getQuiz(1);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testGetQuizNoQuizCorrespondingToId(){
        Question question1 = FreeResponseQuestion.getInstance(1, "description", "answer");
        Question question2 = FreeResponseQuestion.getInstance(2, "description", "answer");

        Quiz quiz1 = QuizImpl.getInstance(1, Arrays.asList(question1, question2));

        User user = UserImpl.getInstance("Username1");
        assert user != null;
        user.getQuiz(3);
    }
    @Test
    public void testCombineQuestionLists(){
        Question question1 = FreeResponseQuestion.getInstance(1, "description", "answer");
        Question question2 = FreeResponseQuestion.getInstance(2, "description", "answer");
        Question question3 = FreeResponseQuestion.getInstance(3, "description", "answer");


        User user = UserImpl.getInstance("Username1");
        assert user != null;

        List<Question> correctList = new ArrayList<>();
        correctList.add(question1);
        List<Question> incorrectList =  new ArrayList<>();
        incorrectList.add(question2);
        List<Question> notSeenList = new ArrayList<>();
        notSeenList.add(question3);

        List<Question> combinedList = new ArrayList<>();
        combinedList.add(question1);
        combinedList.add(question2);
        combinedList.add(question3);

        user.setCorrectList(correctList);
        user.setIncorrectList(incorrectList);
        user.setNotSeenList(notSeenList);

        Assert.assertEquals(combinedList, user.combineQuestionLists());
    }
    @Test
    public void testGenerateQuizNormal(){
        Question question1 = FreeResponseQuestion.getInstance(1, "description", "answer");
        Question question2 = FreeResponseQuestion.getInstance(2, "description", "answer");
        Question question3 = FreeResponseQuestion.getInstance(3, "description", "answer");


        User user = UserImpl.getInstance("Username1");

        assert user != null;
        user.setNotSeenList(Arrays.asList(question1, question2, question3));
        Quiz newQuiz = user.generateQuiz(user.combineQuestionLists());
        Assert.assertNotNull(newQuiz);
    }
    @Test
    public void testGenerateQuizRevision(){
        Question question1 = FreeResponseQuestion.getInstance(1, "description", "answer");
        Question question2 = FreeResponseQuestion.getInstance(2, "description", "answer");
        Question question3 = FreeResponseQuestion.getInstance(3, "description", "answer");


        User user = UserImpl.getInstance("Username1");

        assert user != null;
        user.setNotSeenList(Arrays.asList(question1, question2, question3));
        Quiz newQuiz = user.generateQuiz(user.combineRevisionLists());
        Assert.assertNotNull(newQuiz);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testGenerateQuizNoQuestions(){
        User user = UserImpl.getInstance("Username1");

        assert user != null;
        Quiz newQuiz = user.generateQuiz(user.combineQuestionLists());
    }
    @Test
    public void testCombineRevisionLists(){
        Question question1 = FreeResponseQuestion.getInstance(1, "description", "answer");
        Question question2 = FreeResponseQuestion.getInstance(2, "description", "answer");
        Question question3 = FreeResponseQuestion.getInstance(3, "description", "answer");


        User user = UserImpl.getInstance("Username1");
        assert user != null;
        List<Question> incorrectList = Arrays.asList(question1, question2);
        incorrectList = new ArrayList<>(incorrectList);
        user.setIncorrectList(incorrectList);
        List<Question> notSeenList = Arrays.asList(question3);
        notSeenList = new ArrayList<>(notSeenList);
        user.setNotSeenList(notSeenList);
        List<Question> combinedList = incorrectList;
        System.out.println(combinedList);
        System.out.println(user.combineQuestionLists());
    }
    @Test
    public void testSetCorrectFromIncorrect(){
        Question question1 = FreeResponseQuestion.getInstance(1, "description", "answer");

        User user = UserImpl.getInstance("Username1");
        assert user != null;
        user.setIncorrectList(Arrays.asList(question1));
        user.setCorrect(question1);
        Assert.assertEquals(user.getIncorrectList(), new ArrayList<>());
        Assert.assertEquals(user.getCorrectList(), Arrays.asList(question1));
    }
}
