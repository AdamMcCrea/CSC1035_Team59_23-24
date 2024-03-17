package test.questionTest;
import org.junit.Assert;
import org.junit.Test;
import src.question.AbstractQuestion;
import src.question.MultipleChoiceQuestion;
import src.question.Question;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MultipleChoiceQuestionTest {

    @Test
    public void testIsValidOptions(){
        //valid

        //invalid
        Assert.assertFalse(MultipleChoiceQuestion.isValidOptions(""));
        Assert.assertFalse(MultipleChoiceQuestion.isValidOptions("**^&@"));
        //too short
        Assert.assertFalse(MultipleChoiceQuestion.isValidOptions("a. I am a valid option but you cannot have a " +
                "multiple choice question with 1 option"));
        //too long
        Assert.assertFalse(MultipleChoiceQuestion.isValidOptions("a. there\nb. are\nc. too\nd. many\ne. options\nf. here\ng. to\nh. be\ni. answered\nj. with\nk. the\nl. letters\nm. in\nn. the\n o. letters\np. in\nq. the\nr. alphabet\ns. option\nt. option\nu. option\nv. option\nw. option\nx. option\ny. option\nz. option\nab.option"));
    }

    @Test
    public void testIsValidAnswers(){
        List<String> valid = List.of("a");
        String exampleOptions = "a. I am an example option\nb. I am also an example option";
        //valid
        Assert.assertTrue(MultipleChoiceQuestion.isValidAnswers(valid, exampleOptions));
        //empty list
        List<String> empty = new ArrayList<>();
        Assert.assertFalse(MultipleChoiceQuestion.isValidAnswers(empty, exampleOptions));
        //greater n.o. answers than options
        List<String> greaterThanOptions = Arrays.asList("a", "b", "c");
        Assert.assertFalse(MultipleChoiceQuestion.isValidAnswers(greaterThanOptions, exampleOptions));
        //same n.o. answers as options
        List<String> sameAsOptions = Arrays.asList("a", "b");
        Assert.assertFalse(MultipleChoiceQuestion.isValidAnswers(sameAsOptions, exampleOptions));
        //invalid characters
        List<String> invalidChars = List.of("*");
        Assert.assertFalse(MultipleChoiceQuestion.isValidAnswers(invalidChars, exampleOptions));
        //answers longer than 1 char
        List<String> longAnswers = List.of("ans");
        Assert.assertFalse(MultipleChoiceQuestion.isValidAnswers(longAnswers, exampleOptions));
    }
    @Test
    public void testGetAnswerList(){
        List<String> answer = List.of("a");
        String options = "a. I am an example option\nb. I am also an example option";
        MultipleChoiceQuestion question = MultipleChoiceQuestion.getInstance("description",
                Question.Type.MULTIPLECHOICE, options, answer);
        Assert.assertEquals(question.getAnswerList(), answer);
    }
    @Test
    public void testGetAnswer(){
        List<String> answer = List.of("a");
        String options = "a. I am an example option\nb. I am also an example option";
        MultipleChoiceQuestion question = MultipleChoiceQuestion.getInstance("description",
                Question.Type.MULTIPLECHOICE, options, answer);
        Assert.assertEquals(question.getAnswer(), answer.toString());
    }
    @Test
    public void testGetOptions(){
        List<String> answer = List.of("a");
        String options = "a. I am an example option\nb. I am also an example option";
        MultipleChoiceQuestion question = MultipleChoiceQuestion.getInstance("description",
                Question.Type.MULTIPLECHOICE, options, answer);
        Assert.assertEquals(question.getOptions(), options);
    }
    @Test
    public void testSetAnswer(){
        List<String> answer = List.of("a");
        String options = "a. I am an example option\nb. I am also an example option";
        MultipleChoiceQuestion question = MultipleChoiceQuestion.getInstance("description",
                Question.Type.MULTIPLECHOICE, options, answer);
        List<String> newAnswer = List.of("b");
        question.setAnswer(newAnswer);
        Assert.assertEquals(question.getAnswerList(), newAnswer);
    }
    @Test
    public void testSetOptions(){
        List<String> answer = List.of("a");
        String options = "a. I am an example option\nb. I am also an example option";
        MultipleChoiceQuestion question = MultipleChoiceQuestion.getInstance("description",
                Question.Type.MULTIPLECHOICE, options, answer);
        String newOptions = "a. I am a kind of example\nb. I am something to do with examples";
        question.setOptions(newOptions);
        Assert.assertEquals(question.getOptions(), newOptions);
    }
    @Test
    public void testGetInstanceNormal(){
        List<String> answer = List.of("a");
        String options = "a. I am an example option\nb. I am also an example option";
        Assert.assertNotNull(MultipleChoiceQuestion.getInstance("description",
                Question.Type.MULTIPLECHOICE, options, answer));
    }
    @Test(expected = IllegalArgumentException.class)
    public void testGetInstanceInvalidDescription(){
        List<String> answer = List.of("a");
        String options = "a. I am an example option\nb. I am also an example option";
        MultipleChoiceQuestion.getInstance("***",
                Question.Type.MULTIPLECHOICE, options, answer);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testGetInstanceInvalidOptions(){
        List<String> answer = List.of("a");
        String options = "a. I am invalid due to only having 1 option";
        MultipleChoiceQuestion question = MultipleChoiceQuestion.getInstance("description",
                Question.Type.MULTIPLECHOICE, options, answer);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testGetInstanceInvalidAnswers(){
        List<String> answer = List.of("**");
        String options = "a. I am an example option\nb. I am also an example option";
        MultipleChoiceQuestion.getInstance("description",
                Question.Type.MULTIPLECHOICE, options, answer);
    }
    @Test
    public void testCheckAnswer(){
        List<String> answer = List.of("a", "b");
        String options = "a. I am an example option\nb. I am also an example option\nc. I am too an example";
        MultipleChoiceQuestion question = MultipleChoiceQuestion.getInstance("description",
                Question.Type.MULTIPLECHOICE, options, answer);
        //correct
        Assert.assertTrue(question.checkAnswer("a"));
        //also correct
        Assert.assertTrue(question.checkAnswer("b"));
        //Incorrect
        Assert.assertFalse(question.checkAnswer("c"));
    }
}
