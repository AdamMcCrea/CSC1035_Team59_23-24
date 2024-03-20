package question.test;
import org.junit.Assert;
import org.junit.Test;
import question.MultipleChoiceQuestion;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * This class tests the functionality of the methods declared in the MultipleChoiceQuestion subclass, written for junit4
 * @author Adam Patchett-McCrea
 */
public class MultipleChoiceQuestionTest {

    /**
     * This test ensures that the isValidOptions method correctly returns true when a valid options string is given and
     * returns false when the string is not valid (no empty strings, special characters (except '), having only 1 option
     * or having more than 26 options or having duplicate options)
     */
    @Test
    public void testIsValidOptionsNormal(){
        Assert.assertTrue(MultipleChoiceQuestion.isValidOptions("a. I am a valid option\nb. I am also a valid " +
                "option"));

    }

    /**
     * This test ensures that the isValidOptions method throws an IllegalArgumentException when an empty options string
     * is passed into it
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidOptionsEmpty(){
        MultipleChoiceQuestion.isValidOptions("");
    }
    /**
     * This test ensures that the isValidOptions method throws an IllegalArgumentException when one or more invalid chars
     * are passed into it
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidOptionsInvalidChar(){
        MultipleChoiceQuestion.isValidOptions("**^&@");
    }
    /**
     * This test ensures that the isValidOptions method throws an IllegalArgumentException when too few options are
     * passed into it
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidOptionsTooShort(){
        MultipleChoiceQuestion.isValidOptions("a. I am a valid option but you cannot have a " +
                "multiple choice question with 1 option");
    }

    /**
     * this test ensures that the isValidOptions method throws an IllegalArgumentException when too many options are
     * passed into it
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidOptionsTooLong(){
        MultipleChoiceQuestion.isValidOptions("a. there\nb. are\nc. too\nd. many\ne. options" +
                "\nf. here\ng. to\nh. be\ni. answered\nj. with\nk. the\nl. letters\nm. in\nn. the\n o. letters\np. in\n" +
                "q. the\nr. alphabet\ns. option1\nt. option2\nu. option3\nv. option4\nw. option5\nx. option6\ny. option7\nz. " +
                "option8\nab.option9");
    }

    /**
     * This test ensures that the isValidOptions method throws an IllegalArgumentException when duplicate options are
     * passed into it
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidOptionsDuplicate(){
        MultipleChoiceQuestion.isValidOptions("a. I am an option\na. I am an option");
    }

    /**
     * This test ensures that the isValidAnswers method correctly returns true when a valid list of answers (strings) is
     * given and correctly returns false when 1 or more answers are invalid (each answer must be a single lower-case
     * letter and duplicates are not allowed)
     */
    @Test
    public void testIsValidAnswersNormal(){
        List<String> valid = List.of("a");
        String exampleOptions = "a. I am an example option\nb. I am also an example option";
        Assert.assertTrue(MultipleChoiceQuestion.isValidAnswers(valid, exampleOptions));
    }

    /**
     * this test ensures that the isValidAnswers method correctly throws an IllegalArgumentException when an empty list
     * is passed into it
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidAnswersEmpty(){
        String exampleOptions = "a. I am an example option\nb. I am also an example option";
        MultipleChoiceQuestion.isValidAnswers(new ArrayList<>(), exampleOptions);
    }

    /**
     * This test ensures that the isValidAnswers method correctly throws an IllegalArgumentException when an answer list
     * with more answers than options is inputted
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidAnswersGreaterThanOptions(){
        String exampleOptions = "a. I am an example option\nb. I am also an example option";
        List<String> greaterThanOptions = Arrays.asList("a", "b", "c");
        MultipleChoiceQuestion.isValidAnswers(greaterThanOptions, exampleOptions);
    }

    /**
     * This test ensures that the isValidAnswers method correctly throws an IllegalArgumentException when an answer list
     * with the same n.o. answers as options is inputted
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidAnswersSameAnswersAsOptions(){
        String exampleOptions = "a. I am an example option\nb. I am also an example option";
        List<String> sameAsOptions = Arrays.asList("a", "b");
        MultipleChoiceQuestion.isValidAnswers(sameAsOptions, exampleOptions);
    }

    /**
     * This test ensures that the isValidAnswers method correctly throws an IllegalArgumentException if an answer contains
     * an invalid char
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidAnswersInvalidChar(){
        String exampleOptions = "a. I am an example option\nb. I am also an example option";
        List<String> invalidChars = List.of("*");
        MultipleChoiceQuestion.isValidAnswers(invalidChars, exampleOptions);

    }

    /**
     * this method ensures that the isValidAnswers method correctly throws an IllegalArgumentException when an answer
     * is longer than 1 char
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidAnswersTooLong(){
        String exampleOptions = "a. I am an example option\nb. I am also an example option";
        List<String> longAnswers = List.of("ans");
        MultipleChoiceQuestion.isValidAnswers(longAnswers, exampleOptions);
    }

    /**
     * This test ensures that the IsValidAnswers method correctly throws an IllegalArgumentException when duplicate
     * answers are inputted
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIsValidAnswersDuplicates(){
        String exampleOptions = "a. I am an example option\nb. I am also an example option";
        List<String> dupeAnswers = Arrays.asList("a", "a");
        Assert.assertFalse(MultipleChoiceQuestion.isValidAnswers(dupeAnswers, exampleOptions));
    }

    /**
     * This test ensures that the getAnswerList method correctly returns the list of Answers by creating a Multiple
     * ChoiceQuestion object and using the method, then checking if it is equal to the inputted answer
     */
    @Test
    public void testGetAnswerList(){
        List<String> answer = List.of("a");
        String options = "a. I am an example option\nb. I am also an example option";
        MultipleChoiceQuestion question = MultipleChoiceQuestion.getInstance(34, "description",
                options, answer);
        assert question != null;
        Assert.assertEquals(question.getAnswerList(), answer);
    }

    /**
     * This test ensures that the getAnswer method correctly returns the list of Answers as a string by creating a Multiple
     * ChoiceQuestion object and using the method, then checking if it is equal to the inputted answer
     */
    @Test
    public void testGetAnswer(){
        List<String> answer = List.of("a");
        String options = "a. I am an example option\nb. I am also an example option";
        MultipleChoiceQuestion question = MultipleChoiceQuestion.getInstance(34, "description",
                options, answer);
        assert question != null;
        Assert.assertEquals(question.getAnswer(), answer.toString());
    }

    /**
     * This test ensures that the getAnswer method correctly returns the list of Answers as a string by creating a Multiple
     * ChoiceQuestion object and using the method, then checking if it is equal to the inputted answer
     */
    @Test
    public void testGetOptions(){
        List<String> answer = List.of("a");
        String options = "a. I am an example option\nb. I am also an example option";
        MultipleChoiceQuestion question = MultipleChoiceQuestion.getInstance(34, "description",
                options, answer);
        assert question != null;
        Assert.assertEquals(question.getOptions(), options);
    }

    /**
     * This test ensures that the setAnswer method correctly sets the answer attribute by creating a MultipleChoiceQuestion
     * object and using the method to see if the answer list has updated
     */
    @Test
    public void testSetAnswerValid(){
        List<String> answer = List.of("a");
        String options = "a. I am an example option\nb. I am also an example option";
        MultipleChoiceQuestion question = MultipleChoiceQuestion.getInstance(34, "description",
                options, answer);
        List<String> newAnswer = List.of("b");
        assert question != null;
        question.setAnswer(newAnswer, options);
        Assert.assertEquals(question.getAnswerList(), newAnswer);
    }
    /**
     * This test ensures that an illegal argument exception is correctly thrown when an invalid answer list is passed
     */
    @Test(expected = IllegalArgumentException.class)
    public void testSetAnswerInvalid(){
        List<String> answer = List.of("a");
        String options = "a. I am an example option\nb. I am also an example option";
        MultipleChoiceQuestion question = MultipleChoiceQuestion.getInstance(34, "description",
                options, answer);
        assert question != null;
        question.setAnswer(List.of("**"), options);
    }
    /**
     * This test ensures that the setAnswer method correctly sets the options attribute by creating a MultipleChoiceQuestion
     * object and using the method to see if the options string has updated
     */
    @Test
    public void testSetOptionsValid(){
        List<String> answer = List.of("a");
        String options = "a. I am an example option\nb. I am also an example option";
        MultipleChoiceQuestion question = MultipleChoiceQuestion.getInstance(34, "description",
                options, answer);
        String newOptions = "a. I am a kind of example\nb. I am something to do with examples";
        assert question != null;
        question.setOptions(newOptions);
        Assert.assertEquals(question.getOptions(), newOptions);
    }
    /**
     * This test ensures that an IllegalArgumentException is thrown when the testSetOptions is called with an invalid
     * parameter
     */
    @Test(expected = IllegalArgumentException.class)
    public void testSetOptionsInvalid(){
        List<String> answer = List.of("a");
        String options = "a. I am an example option\nb. I am also an example option";
        MultipleChoiceQuestion question = MultipleChoiceQuestion.getInstance(34, "description",
                options, answer);
        assert question != null;
        question.setOptions("");
    }

    /**
     * This method ensures that a MultipleChoiceQuestion object is created when the getInstance method is called with
     * valid parameters
     */
    @Test
    public void testGetInstanceNormal(){
        List<String> answer = List.of("a");
        String options = "a. I am an example option\nb. I am also an example option";
        Assert.assertNotNull(MultipleChoiceQuestion.getInstance(34, "description",
                options, answer));
    }

    /**
     * This method ensures that an IllegalArgumentException is thrown when getInstance is called with an invalid
     * description parameter
     */
    @Test(expected = IllegalArgumentException.class)
    public void testGetInstanceInvalidDescription(){
        List<String> answer = List.of("a");
        String options = "a. I am an example option\nb. I am also an example option";
        MultipleChoiceQuestion.getInstance(34, "***",
                options, answer);
    }
    /**
     * This method ensures that an IllegalArgumentException is thrown when getInstance is called with an invalid
     * options parameter
     */
    @Test(expected = IllegalArgumentException.class)
    public void testGetInstanceInvalidOptions(){
        List<String> answer = List.of("a");
        String options = "a. I am invalid due to only having 1 option";
        MultipleChoiceQuestion.getInstance(34, "description",
                options, answer);
    }
    /**
     * This method ensures that an IllegalArgumentException is thrown when getInstance is called with an invalid
     * answers parameter
     */
    @Test(expected = IllegalArgumentException.class)
    public void testGetInstanceInvalidAnswers(){
        List<String> answer = List.of("**");
        String options = "a. I am an example option\nb. I am also an example option";
        MultipleChoiceQuestion.getInstance(34, "description",
                options, answer);
    }

    /**
     * This test ensures that the checkAnswers method returns true if a response parameter is contained within the
     * answers list and false if not by creating a MultipleChoiceQuestion object with answers "a" and "b" and making
     * sure the method returns true when "a" and "b" are passed and false if anything else is passed
     */
    @Test
    public void testCheckAnswer(){
        List<String> answer = List.of("a", "b");
        String options = "a. I am an example option\nb. I am also an example option\nc. I am too an example";
        MultipleChoiceQuestion question = MultipleChoiceQuestion.getInstance(34, "description",
                options, answer);
        //correct
        assert question != null;
        Assert.assertTrue(question.checkAnswer("a"));
        //also correct
        Assert.assertTrue(question.checkAnswer("b"));
        //Incorrect
        Assert.assertFalse(question.checkAnswer("c"));
    }
}
