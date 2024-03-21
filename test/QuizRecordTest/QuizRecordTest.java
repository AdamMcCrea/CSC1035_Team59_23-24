package QuizRecordTest;

import org.junit.Assert;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.io.File;

import QuizRecord.*;
import question.*;
import user.User;

public class QuizRecordTest {
    private static final Path QUESTIONS_PATH = Path.of("questions.ser");
    private static final Path USERS_PATH = Path.of("users.ser");
    private QuizRecord records;
    private Question testQuestion;
    private User testUser;

    @Before
    public void setUp() {
        this.records = QuizRecordManager.getInstance();
        testQuestion = FreeResponseQuestion.getInstance(1,"Description", "Answer");
        testUser = User.addUser("TestUser");
    }

    @After
    public void removePreviousData() {
        records.removeQuestion(testQuestion.getId());
        records.removeUser(testUser.getUsername());

        if (Files.exists(QUESTIONS_PATH)) {
            try {
                Files.delete(QUESTIONS_PATH);
            } catch (IOException e){
                System.err.println("Failed to delete questions file: " + e.getMessage());
            }
        }

        if (Files.exists(USERS_PATH)) {
            try {
                Files.delete(USERS_PATH);
            } catch (IOException e){
                System.err.println("Failed to delete users file: " + e.getMessage());
            }
        }
    }

    @Test
    public void testInstanceRetrieval() {
        Assert.assertNotNull(QuizRecordManager.getInstance());
        Assert.assertEquals(records, QuizRecordManager.getInstance());
    }

    @Test
    public void testLoadQuestionsNoFile() {
        Assert.assertThrows(IOException.class, records::loadQuestions);
    }

    @Test
    public void testLoadUsersNoFile() {
        Assert.assertThrows(IOException.class, records::loadUsers);
    }

    @Test
    public void testGetEmptyQuestions() {
        Assert.assertEquals(0, records.getQuestions().size());
    }

    @Test
    public void testGetEmptyUsers() {
        Assert.assertEquals(0, records.getUsers().size());
    }

    @Test
    public void testAddNormalQuestion() {
        int size = records.getQuestions().size();
        Assert.assertTrue(records.addQuestion(testQuestion));
        Assert.assertEquals(size + 1, records.getQuestions().size());
    }

    @Test
    public void testAddNormalUser() {
        int size = records.getUsers().size();
        Assert.assertTrue(records.addUser(testUser));
        Assert.assertEquals(size + 1, records.getUsers().size());
    }

    @Test
    public void testAddSameQuestion() {
        int size = records.getQuestions().size();
        Question identicalTestQuestion = FreeResponseQuestion.getInstance(testQuestion.getId(), testQuestion.getDescription(), testQuestion.getAnswer());
        records.addQuestion(testQuestion);
        Assert.assertFalse(records.addQuestion(identicalTestQuestion));
        Assert.assertEquals(size + 1, records.getQuestions().size());
    }

    @Test
    public void testAddSameUser() {
        int size = records.getUsers().size();
        User identicalTestUser = User.addUser(testUser.getUsername());
        records.addUser(testUser);
        Assert.assertFalse(records.addUser(identicalTestUser));
        Assert.assertEquals(size + 1, records.getUsers().size());
    }

    @Test
    public void testAddNullQuestion() {
        int size = records.getQuestions().size();
        Question nullQuestion = null;
        Assert.assertThrows(IllegalArgumentException.class, () -> records.addQuestion(nullQuestion));
        Assert.assertEquals(size, records.getQuestions().size());
    }

    @Test
    public void testAddNullUser() {
        int size = records.getUsers().size();
        User nullUser = null;
        Assert.assertThrows(IllegalArgumentException.class, () -> records.addUser(nullUser));
        Assert.assertEquals(size, records.getUsers().size());
    }

    @Test
    public void testRemoveQuestion() {
        int size = records.getQuestions().size();
        records.addQuestion(testQuestion);
        Assert.assertTrue(records.removeQuestion(testQuestion.getId()));
        Assert.assertEquals(size, records.getQuestions().size());
    }

    @Test
    public void testRemoveUser() {
        int size = records.getUsers().size();
        records.addUser(testUser);
        Assert.assertTrue(records.removeUser(testUser.getUsername()));
        Assert.assertEquals(size, records.getUsers().size());
    }

    @Test
    public void testWriteLoadQuestions() {
        List<Question> initalQuestions = new ArrayList<Question>(records.getQuestions());
        try {
            records.writeQuestions();
        } catch (Exception e) {
            Assert.fail("Writing failed with exception: " + e.getMessage());
        }
        records.addQuestion(testQuestion);
        try {
            records.loadQuestions();
        } catch (Exception e) {
            Assert.fail("Loading failed with exception: " + e.getMessage());
        }
        Assert.assertEquals(initalQuestions, records.getQuestions());
    }

    @Test
    public void testWriteLoadUsers() {
        List<User> initalUsers = new ArrayList<User>(records.getUsers());
        try {
            records.writeUsers();
        } catch (Exception e) {
            Assert.fail("Writing failed with exception: " + e.getMessage());
        }
        records.addUser(testUser);
        try {
            records.loadUsers();
        } catch (Exception e) {
            Assert.fail("Loading failed with exception: " + e.getMessage());
        }
        Assert.assertEquals(initalUsers, records.getUsers());
    }





    
    

}
