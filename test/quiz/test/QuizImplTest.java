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

/**
 * This class tests the functionality of methods declared in the FreeResponseQuestion subclass, written for junit4
 * @author Adam Patchett-McCrea
 */
public class QuizImplTest {

    /**
     * This test ensures that the isValidId method correctly returns true if a valid id is passed into it, and
     * false if an invalid id is passed (valid when positive)
     */
    @Test
    public void testIsValidIdValid(){
        Assert.assertTrue(QuizImpl.isValidId(1));

    }

    /**
     * This test ensures that an IllegalArgumentException is correctly thrown when a negative id is inputted
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidIdNegative(){
        QuizImpl.isValidId(-1);
    }

    /**
     * This test ensures that an IllegalArgumentException is correctly thrown when an id of 0 is inputted
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidIdZero(){
        QuizImpl.isValidId(0);
    }

    /**
     * This test ensures that the isValidQuestionList method correctly returns true if a valid list of questions is
     * passed into it, and false if an invalid list of questions is passed (valid when between 1 and 20 items)
     */
    @Test
    public void testIsValidQuestionListValid(){
        Question question1 = FreeResponseQuestion.getInstance(34, "description1", "answer1");
        Question question2 = FreeResponseQuestion.getInstance(34, "description2", "answer2");
        Question question3 = FreeResponseQuestion.getInstance(34, "description3", "answer3");

        List<Question> valid = Arrays.asList(question1, question2, question3);
        Assert.assertTrue(QuizImpl.isValidQuestionList(valid));



    }

    /**
     * This test ensures that an IllegalArgumentException is correctly thrown when an empty list is inputted
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidQuestionListEmpty(){
        QuizImpl.isValidQuestionList(new ArrayList<>());
    }

    /**
     * This test ensures that the isValidQuestionList method correctly throws an IllegalArgumentException when too many
     * questions are inputted
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidQuestionListTooBig(){
        Question question1 = FreeResponseQuestion.getInstance(34, "description1", "answer1");
        Question question2 = FreeResponseQuestion.getInstance(34, "description2", "answer2");
        Question question3 = FreeResponseQuestion.getInstance(34, "description3", "answer3");
        Question question4 = FreeResponseQuestion.getInstance(34, "description4", "answer4");
        Question question5 = FreeResponseQuestion.getInstance(34, "description5", "answer5");
        Question question6 = FreeResponseQuestion.getInstance(34, "description6", "answer6");
        Question question7 = FreeResponseQuestion.getInstance(34, "description7", "answer7");
        Question question8 = FreeResponseQuestion.getInstance(34, "description8", "answer8");
        Question question9 = FreeResponseQuestion.getInstance(34, "description9", "answer9");
        Question question10 = FreeResponseQuestion.getInstance(34, "description10", "answer10");
        Question question11 = FreeResponseQuestion.getInstance(34, "description11", "answer11");
        Question question12 = FreeResponseQuestion.getInstance(34, "description12", "answer12");
        Question question13 = FreeResponseQuestion.getInstance(34, "description13", "answer13");
        Question question14 = FreeResponseQuestion.getInstance(34, "description14", "answer14");
        Question question15 = FreeResponseQuestion.getInstance(34, "description15", "answer15");
        Question question16 = FreeResponseQuestion.getInstance(34, "description16", "answer16");
        Question question17 = FreeResponseQuestion.getInstance(34, "description17", "answer17");
        Question question18 = FreeResponseQuestion.getInstance(34, "description18", "answer18");
        Question question19 = FreeResponseQuestion.getInstance(34, "description19", "answer19");
        Question question20 = FreeResponseQuestion.getInstance(34, "description20", "answer20");
        Question question21 = FreeResponseQuestion.getInstance(34, "description21", "answer21");

        List<Question> tooBig = Arrays.asList(question1, question2, question3, question4, question5, question6,
                question7, question8, question9, question10, question11, question12, question13, question14, question15,
                question16, question17, question18, question19, question20, question21);
        QuizImpl.isValidQuestionList(tooBig);
    }

    /**
     * This method ensures that the getId method correctly returns the id attribute's value and that the setId method
     * correctly sets the attribute's value when it itself is valid
     */
    @Test
    public void testGetAndSetId(){
        Question question1 = FreeResponseQuestion.getInstance(34, "description1", "answer1");
        Question question2 = FreeResponseQuestion.getInstance(34, "description2", "answer2");
        Question question3 = FreeResponseQuestion.getInstance(34, "description3", "answer3");
        Quiz quiz = QuizImpl.getInstance(71, Arrays.asList(question1, question2, question3));
        quiz.setId(34);
        Assert.assertEquals(quiz.getId(), 34);
    }

    /**
     * ensures that the setId method throws an IllegalArgumentException when an invalid value is passed into it
     */
    @Test(expected = IllegalArgumentException.class)
    public void testSetIdInvalid(){
        Question question1 = FreeResponseQuestion.getInstance(34, "description1", "answer1");
        Question question2 = FreeResponseQuestion.getInstance(34, "description2", "answer2");
        Question question3 = FreeResponseQuestion.getInstance(34, "description3", "answer3");
        Quiz quiz = QuizImpl.getInstance(71, Arrays.asList(question1, question2, question3));
        quiz.setId(-67);
    }
    /**
     * This test ensures that the questionList string is correctly returned when getQuestionList is called and the value
     * of the questionList attribute is correctly set when the setGivenList method is run with a valid parameter
     */
    @Test
    public void testGetAndSetQuestionList(){
        Question question1 = FreeResponseQuestion.getInstance(34, "description1", "answer1");
        Question question2 = FreeResponseQuestion.getInstance(34, "description2", "answer2");
        Question question3 = FreeResponseQuestion.getInstance(34, "description3", "answer3");
        assert question1 != null;
        List<Question> questionList = List.of(question1);
        Quiz quiz = QuizImpl.getInstance(71, questionList);
        quiz.setQuestionList(Arrays.asList(question1, question2, question3));
        Assert.assertEquals(quiz.getQuestionList(), Arrays.asList(question1, question2, question3));
    }

    /**
     * this test ensures that an IllegalArgumentError is thrown when an invalid value is passed into setQuestionList
     */
    @Test(expected = IllegalArgumentException.class)
    public void testSetQuestionListInvalid(){
        Question question1 = FreeResponseQuestion.getInstance(34, "description1", "answer1");
        Question question2 = FreeResponseQuestion.getInstance(34, "description2", "answer2");
        Question question3 = FreeResponseQuestion.getInstance(34, "description3", "answer3");
        Quiz quiz = QuizImpl.getInstance(71, Arrays.asList(question1, question2, question3));

        quiz.setQuestionList(new ArrayList<>());

    }

    /**
     * This test ensures that the given string is correctly returned when getGivenList is called and the value of the given
     * attribute is correctly set when the setGivenList method is run with a valid parameter
     */
    @Test
    public void testGetAndSetGivenList(){
        Question question1 = FreeResponseQuestion.getInstance(34, "description1", "answer1");
        Question question2 = FreeResponseQuestion.getInstance(34, "description2", "answer2");
        Question question3 = FreeResponseQuestion.getInstance(34, "description3", "answer3");
        Quiz quiz = QuizImpl.getInstance(71, Arrays.asList(question1, question2, question3));
        String[] exampleGiven = {"a", "b", "c"};
        quiz.setGivenList(exampleGiven);
        Assert.assertEquals(quiz.getGivenList(), exampleGiven);
    }
    /**
     * This test ensures that the score value is correctly returned when getScore is called and the value of the score
     * attribute is correctly set when the setScore method is run
     */
    @Test
    public void testGetAndSetScore(){
        Question question1 = FreeResponseQuestion.getInstance(34, "description1", "answer1");
        Question question2 = FreeResponseQuestion.getInstance(34, "description2", "answer2");
        Question question3 = FreeResponseQuestion.getInstance(34, "description3", "answer3");
        Quiz quiz = QuizImpl.getInstance(71, Arrays.asList(question1, question2, question3));
        quiz.setScore(10);
        Assert.assertEquals(quiz.getScore(), 10);
    }
    /**
     * This test ensures that the timeTaken value is correctly returned when getTimeTaken is called and the value of the
     * timeTaken attribute is correctly set when the setTimeTaken method is run
     */
    @Test
    public void testGetAndSetTimeTaken(){
        Question question1 = FreeResponseQuestion.getInstance(34, "description1", "answer1");
        Question question2 = FreeResponseQuestion.getInstance(34, "description2", "answer2");
        Question question3 = FreeResponseQuestion.getInstance(34, "description3", "answer3");
        Quiz quiz = QuizImpl.getInstance(71, Arrays.asList(question1, question2, question3));
        quiz.setTimeTaken(34f);
        Assert.assertEquals(34f, quiz.getTimeTaken(), 0);
    }
    /**
     * This test ensures that the passed value is correctly returned when getPassed is called and the value of the passed
     * attribute is correctly set when the setPassed method is run
     */
    @Test
    public void testGetAndSetPassed(){
        Question question1 = FreeResponseQuestion.getInstance(34, "description1", "answer1");
        Question question2 = FreeResponseQuestion.getInstance(34, "description2", "answer2");
        Question question3 = FreeResponseQuestion.getInstance(34, "description3", "answer3");
        Quiz quiz = QuizImpl.getInstance(71, Arrays.asList(question1, question2, question3));
        quiz.setPassed(true);
        Assert.assertTrue(quiz.getPassed());
    }

    /**
     * This test ensures that the addGiven method adds the response parameter to the given array at the position specified
     * by the index parameter
     */
    @Test
    public void testAddGiven(){
        Question question1 = FreeResponseQuestion.getInstance(34, "description1", "answer1");
        Question question2 = FreeResponseQuestion.getInstance(34, "description2", "answer2");
        Question question3 = FreeResponseQuestion.getInstance(34, "description3", "answer3");
        Quiz quiz = QuizImpl.getInstance(71, Arrays.asList(question1, question2, question3));

        String[] expected = {"given", null, "given also"};
        quiz.addGiven(0, "given");
        quiz.addGiven(2, "given also");
        Assert.assertArrayEquals(quiz.getGivenList(), expected);

    }

    /**
     * this test ensures that the toString method correctly generates and returns a string summary of the quiz
     */
    @Test
    public void testToString(){
        Question question1 = FreeResponseQuestion.getInstance(34, "description1", "answer1");
        Question question2 = FreeResponseQuestion.getInstance(34, "description2", "answer2");
        Question question3 = FreeResponseQuestion.getInstance(34, "description3", "answer3");
        Quiz quiz = QuizImpl.getInstance(71, Arrays.asList(question1, question2, question3));

        //setting values to how they would be after a quiz is complete
        quiz.setScore(1);
        quiz.setTimeTaken(76.2f);
        quiz.setPassed(false);
        quiz.addGiven(0, "given 1");
        quiz.addGiven(1, "given 2");
        String expected = "Scored 1 out of 3, Failed, Time taken: 76.2secs\n1. description1\nResponse Given > given 1\n" +
                "Correct Answer > answer1\n\n2. description2\nResponse Given > given 2\nCorrect Answer > answer2\n\n";
        Assert.assertEquals(quiz.toString(), expected);
    }

    /**
     * This test ensures that the incScore method increases the score attribute by 1
     */
    @Test
    public void testIncScore(){
        Question question1 = FreeResponseQuestion.getInstance(34, "description1", "answer1");
        Question question2 = FreeResponseQuestion.getInstance(34, "description2", "answer2");
        Question question3 = FreeResponseQuestion.getInstance(34, "description3", "answer3");
        Quiz quiz = QuizImpl.getInstance(71, Arrays.asList(question1, question2, question3));
        int beforeInc = quiz.getScore();
        quiz.incScore();
        int afterInc = quiz.getScore();

        //incrementing score
        Assert.assertEquals(beforeInc + 1, afterInc);
        Assert.assertNotEquals(beforeInc, afterInc);
    }

    /**
     * This test ensures that the length of the quiz is correctly returned when the getLength method is called
     */
    @Test
    public void testGetLength(){
        Question question1 = FreeResponseQuestion.getInstance(34, "description1", "answer1");
        Question question2 = FreeResponseQuestion.getInstance(34, "description2", "answer2");
        Question question3 = FreeResponseQuestion.getInstance(34, "description3", "answer3");
        Quiz quiz = QuizImpl.getInstance(71, Arrays.asList(question1, question2, question3));

        //length of quiz is 3 as there are 3 questions:
        Assert.assertEquals(quiz.getLength(), 3);
        Assert.assertNotEquals(quiz.getLength(), 1);
    }

    /**
     * This test ensures that a Quiz object is created and returned when the getInstance method is called with valid
     * parameters
     */
    @Test
    public void testGetInstanceNormal(){
        Question question1 = FreeResponseQuestion.getInstance(34, "description1", "answer1");
        Question question2 = FreeResponseQuestion.getInstance(34, "description2", "answer2");
        Question question3 = FreeResponseQuestion.getInstance(34, "description3", "answer3");

        Assert.assertNotNull(QuizImpl.getInstance(71, Arrays.asList(question1, question2, question3)));
    }

    /**
     * This test ensures that the getInstance method throws an IllegalArgumentException when an invalid id is given as
     * a parameter
     */
    @Test(expected = IllegalArgumentException.class)
    public void testGetInstanceInvalidId(){
        Question question1 = FreeResponseQuestion.getInstance(34, "description1", "answer1");
        Question question2 = FreeResponseQuestion.getInstance(34, "description2", "answer2");
        Question question3 = FreeResponseQuestion.getInstance(34, "description3", "answer3");

        QuizImpl.getInstance(-7, Arrays.asList(question1, question2, question3));
    }

    /**
     * This test ensures that the getInstance method throws an IllegalArgumentException when an invalid questionList is
     * given as a parameter
     */
    @Test(expected = IllegalArgumentException.class)
    public void testGetInstanceInvalidQuestionList(){
        QuizImpl.getInstance(1, new ArrayList<>());
    }
}
