# CSC1035_Team59_23-24 


Overview
===============
This program is a Quiz Generator, It generates quizzes between 1 and 20 questions (as to not generate a quiz that is too big, 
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
![img.png](img/diagram.png)
