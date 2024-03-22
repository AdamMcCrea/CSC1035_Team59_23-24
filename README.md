# CSC1035_Team59_23-24 

****Update diagram****
****Add text to Illegal Argument Exceptions****

Overview
===============
This program is a Quiz Generator, It generates quizzes between 1 and 19 questions (as to not generate a quiz that is too big, 
and allows users to take the quizzes it generates. After a quiz is complete, the user is given a short summary of their 
performance in the performance in the quiz (score out of n.o. questions, whether the user passed (scored 40% or more), 
the time taken to complete the quiz and each question answered incorrectly with their response and the actual answer printed)


Their performance is also stored against their username so users can be given a detailed review of their performance in 
a specific quiz or a general overview of their performance in all the quizzes, this can be in the form:
- A summary of the user's **average performance on every quiz** they have completed
- A table containing information about the user's **performance in each quiz they have completed**
where each row represents a different quiz


The program also stores information about questions which individual users have answered correctly, answered incorrectly
or not seen and allows users to generate a revision quiz, containing only questions which they have not seen or which
they have answered incorrectly in the past.


The program also allows users to generate 2 pen / paper versions of the quiz, one with answers and one without


There are 2 types of Questions which can be used by this program:
- **Free Response** - the user must enter short, exact answers to questions
- **Multiple Choice** - the user must select one of the printed options to answer the question, up to 26 options 
are available and variable number of correct answers

Each Question type can appear in each quiz


This program uses OOP to represent Quizzes, Questions and users due to its scalable nature

This program also uses serialisation to store information about the user's performance in quizzes and existing questions, 
the user also has the option to Add, remove, modify and list the questions which have been stored

To run this program, simply run the main method in the QuizIO class, this will print a menu and allow users
to choose what command they wish to perform

Interface
---------------------------------
The program uses a text based UI, allowing users to execute commands by entering a desired command number to the console

The list of available commands is printed when the program starts or whenever a command is completed, so the user can 
select another

The list of commands is as follows:
1. **Manage Database**:
   1. **Add Question** - Allows the user to enter question information, if it is valid, a new question object is created
   and stored in the DB
   2. **Remove Question** - Allows the user to enter a question's id and remove it from the DB if it exists
   3. **Modify Question** - Allows the user to enter a question's id and change the description / answer of the question
   4. **List all Questions** - Lists all Questions stored in the DB
   5. **Go back to Main Menu** - returns to the main menu
2. Generate and Start Quiz:
   1. **New Quiz** - Generates a quiz from all questions and allows the user to take it
   2. **Revision Quiz** - generates a revision quiz generated from questions which the user has not seen or has answered
   incorrectly previously
3. **Give Summary:**
   1. **Give Summary of Quiz Performance** - prints a summary of the user's average performance in quizzes, including 
   the average time taken per quiz, n.o. quizzes completed, n.o. pass outcomes and average score
   2. **Give Performance Table** - prints a table with information about the user's performance is each quiz, including
   the id of the quiz they have done, score achieved in the quiz, whether the user passed or failed and time taken to 
   complete the quiz
   3. **Give Detailed Summary of Quiz** - allows the user to enter a quiz id, then detailed information about the user's
   performance in the quiz is given, including score out of n.o. questions, whether the user passed (scored above 40%) 
   or failed, the time taken to complete the quiz, the questions they answered incorrectly with given and correct answers
   4. **Generate Pen / Paper Quiz** - Allows the user to enter a quiz id, then generates 2 human readable text files, 1 
   of which containing the questions of the quiz and the others containing the answers 

Classes, Attributes and Methods:
----------------------------------
![diagram.png](img/diagram.png)

## question:

### Question Interface -

This interface defines methods which are implemented in the AbstractQuestion superclass (and some in the subclasses) 
and the Type enum to represent a Question

**Methods:**
- Type enum - denotes the type of question which the object represents (Free response or Multiple choice)
- get / set id, description type - get / set methods for attributes in AbstractQuestion class, description and id are 
validated, there is no validation for type as it is an enum and 
does not require any, if an input to a set method is not valid, an IllegalArgumentException is thrown
- toString - returns string representation of question (description attribute)
- equals - checks if an object is equal to an inputted object, returns true if so
- getAnswer - returns the answer to the question, implemented in subclasses
- checkAnswer - returns true if the inputted response is the same as the answer and thus correct, false if not, 
implemented in subclasses

### AbstractQuestion Class -

This class implements the methods defined in the question interface (except getAnswer and checkAnswer as they are unique
to the subclasses as they handle answers in a different way)

**Attributes:**
- id - the id of the question, generated by hashing the description attribute
- description - the description of the Question, i.e. the actual question itself being asked
- type - the type of question being asked

**Methods not declared by interface:**
- isValidId - returns true if the id parameter is valid (positive), throws an IllegalArgumentException if not
- isValidDescription - returns true if the description is valid (only contains letters, numbers, spaces, question marks 
and grave accents and is not empty), throws exception if not, static so it can be used without creating an object
- setAll - sets all attributes in superclass with validation for description

### FreeResponseQuestion class - 

This subclass inherits the attributes and methods of the superclass and implements its own to represent a Free 
Response question, it also implements some methods from the interface

**Attributes:**
- answer - the answer to the question

**Methods not declared by interface:**
- IsValidAnswer - returns true if the answer is valid (not empty, only contains letters, numbers, spaces and grave accents)
  throws exception if not, static so it can be used without creating an object
- setAnswer - checks that an answer parameter is valid, if it is, the answer attribute is set to it
- Constructor - Used to create a new FreeResponseQuestion object, set to private so factory methods must be used which
enforce validation without creating an object
- getInstance - factory method used to validate inputs to constructor and only create object if inputs are valid, an 
IllegalArgumentException is thrown if one or more are not, static so it can be used without creating an object

### MultipleChoiceQuestion class - 

This subclass inherits the attributes and methods of the superclass and implements its own to represent a Multiple 
Choice question, it also implements some methods from the interface

**Attributes:**
- options - a string containing the options which the user can choose from to answer the question
- answers - the list of answers to the question (as there may be multiple))

**Methods not declared by interface:**
- isValidOptions - returns true if the options string is valid (not empty, between 2 and 26 options, no duplicate 
options, only contains letters, numbers, fullstops, new lines and grave accents)
  throws exception if not, static so it can be used without creating an object
- isValidAnswers - returns true if the answers list is valid(not empty, fewer answers than options, only contains lower 
case letters and each answer must be a single character), throws exception if not, static so it can be used without 
creating an object
- getAnswerList - returns the list of answers (getAnswer returns a string representation of the list)
- getOptions - returns the options attribute
- setAnswer - sets the Answer attribute to the inputted list if it is valid, if not an IllegalArgumentException is thrown 
- setOptions - sets the options attribute to the inputted string if it is valid, if not an IllegalArgumentException is thrown 
- Constructor - Used to create a new MultipleChoiceQuestion object, set to private so factory methods must be used which
  enforce validation without creating an object
- getInstance - factory method used to validate inputs to constructor and only create object if inputs are valid, an
  IllegalArgumentException is thrown if one or more are not, static so it can be used without creating an object

## quiz:

### Quiz interface -
This interface defines the methods which are implemented by the QuizImpl class, used to represent a quiz

**Methods:**
- getId - returns the id attribute of the quiz
- getQuestionList - returns the list of Question objects in the quiz
- getGivenList - returns the array of given responses by user
- getScore - returns the score that the user achieved in the quiz
- getTimeTaken - returns the time taken by the user to complete the quiz 
- getPassed - returns true of the user has achieved above 40% on the quiz, false if not
- setId - sets the id attribute to the inputted integer if it is valid (positive), throws IllegalArgumentException if not
- setQuestionList - sets the QuestionList attribute to the inputted list if it is valid (not empty, fewer than 20 questions)
- setGivenList - sets the givenList attribute to the inputted array
- setScore - sets the score attribute to the inputted integer
- setTimeTaken - sets the time taken attribute to the inputted float
- setPassed - sets the passed attribute to the inputted boolean
- toString - generates and returns a summary of the user's performance in the quiz (score out of n.o. questions, whether 
the user passed or not, the time taken to complete the quiz, each question answered incorrectly with the given and 
correct answer)
- incScore - increases the score attribute by 1
- getLength - returns the length of the quiz
- addGiven - adds an inputted user response to the givenList at inputted position
- takeQuiz - allows the user to take the quiz, iterating through the questionList, printing the question and prompting 
the user to enter a response, the response is then checked, if the response is correct, the score is incremented, if 
not, the response is added to the givenList in the same position as the question in the questionList, then a summary of 
the user's progress is given after the test is complete
- retakeQuiz - resets the score, timeTaken and givenList and calls the takeQuiz method to retake the same quiz again

### QuizImpl -
This class implements the methods defines in the Quiz interface

**Attributes:**
- id - the id of the quiz
- questionList - the list of questions in the quiz
- givenList - the array where the user's responses are stored if the user answers a question incorrectly
- score - the score of the user in the quiz
- timeTaken - the time taken by the user to complete the quiz
- passed - true if the user achieved greater than 40% on the quiz

**Methods not defined by interface:**
- IsValidId - returns true if the inputted integer is a valid id (positive integer) and throws exception if not
- IsValidQuestionList - returns true if the inputted list is a valid QuestionList (between 1 and 19 Question objects in it)
  throws exception if not
- Constructor - Used to create a new Quiz object, set to private so factory methods must be used which enforce validation 
without creating an object
- getInstance - factory method used to validate inputs to constructor and only create object if inputs are valid, an
  IllegalArgumentException is thrown if one or more are not, static so it can be used without creating an object

## QuizRecord:

### QuizRecord interface -

This interface defines the methods used in the QuizRecordManager class to manipulate the database

**Methods:**
- loadQuestions - loads all quiz questions from file into questions list in object
- writeQuestions - writes quiz questions in questions list into questions file
- loadUsers - loads all users from users file into users list in object
- writeUsers - writes users in users list into users file
- getQuestions - returns the question attribute (list of all question objects)
- getUsers - returns the users attribute (list of all user objects)
- addQuestion - Adds a new question to the question list if it is valid (not null)
- removeQuestion - removes the question that corresponds to the inputted id from the questionList
- addUser - adds a user to the users list if it is valid (not null)
- removeUser - removes the user which corresponds to the inputted username from the users list

### QuizRecordManager - 

this class implements methods in the QuizRecordManager class to manipulate the questions and users database

**Attributes:**
- users - list of all user objects
- questions - list of all question objects
- QUESTIONS_FILE - file path for serialised file where quiz objects will be stored
- USERS_FILE - file path for serialised file where quiz objects will be stored

**Methods not declared in interface:**
- Constructor - Used to create a new QuizRecord object, set to private so factory methods must be used which enforce 
validation without creating an object
- getInstance - Creates a new QuizRecordManager if one does not exist already, ensures that only a single QuizRecord 
object can exist
- LoadListFromFile - Generic method to load a list of serialised objects from a file, used in the loadQuestions and 
loadUsers methods
- saveListToFile - Generic method to store a list of objects in a serialised file, used in the loadQuestions and
  loadUsers methods

## user:

### User - 

This class implements methods to represent a user object, handles generating logs of user performance

**Attributes:**
- Username - The username of the user
- correct - A list containing questions the user has got correct
- incorrect - A list containing questions the user has got wrong
- notSeen - A list containing questions which have not yet been seen
- quizList - A list containing all quiz's the user has previously done

**Methods**
- addUser - accesses the constructor to create a new user object
- takeQuiz - simulates a quiz
- viewQuizLogs - prints out the previous logs of the user
- getQuiz - returns a specific quiz using the quizID
- getUsername - returns the username of the user
- generateQuiz - generates a quiz using all the questions
- combineRevisionList - returns the combined lists of incorrect and notSeen
- generateRevisionQuiz - generates a quiz using the combined revision list
- setCorrect - sets a question in notSeen as correct
- setIncorrect - sets a question in notSeen as incorrect
- updateCheck - updates the question lists with any changes from the full question file from the question database
- generateTable - generates a table containing information on all the quiz's the user has saved in the quizList
- generatePenPaperFiles - generates two pen/paper files of questions and answers for the questions
- toString - generates a detailed summary of the user which is printed out

### QuizLogEntry -

This class implements the users logs from previous access to the system

**Attributes**
- quizID - The id belonging to the quiz
- AverageTimeTaken - The average time taken for the quiz's
- numCompletedQuiz - The number of completed quiz's
- numPassOutcomes - The number of pass outcomes of the quiz's
- AverageMark - The average mark of the quiz's

**Methods**
- getQuizID - returns the quizID
- getAverageTimeTaken - returns the average time taken
- getNumCompletedQuiz - returns the number of completed quiz's
- getNumPassOutcomes - returns the number of pass outcomes
- getAverageMark - returns the average mark
- toString - prints the readable string representation of the object

## UI:

### QuizIO:
This class handles user input and allows the user to interact with the program and run commands

**Methods:**
- stringValidation - outputs the prompt for the user input, returns the user's input if the input is a string,
displays an error message and returns an empty string if the user input is not a string
- integerValidation - outputs the prompt for the user input, returns the user's input if the input is an integer,
displays an error message and returns -1 if the user input is not an integer
- login - allows the user to log into an existing account in the database
- createAccount - allows the user to create a new account in the database
- printMenu - prints CLI menu for user to input command to
- main - allows user to select a command and run the respective method from another class to run command
Tests
-----------------
![img.png](img/test.diagram.png)

tests for individual methods are contained within the methods of tests classes stored in the 'test' directory

The packages which the test classes are contained within correspond to the packages which the regular classes are 
contained within, as such to find all tests of the Question classes, simply view the question.test package

These methods can be run individually to perform individual tests, all the tests in a class, package or every test in the 
test directory can be run at once, tests can be run from the terminal by using the following:

      java -cp <classpath> org.junit.runner.JUnitCore <test.package.or.directory>
