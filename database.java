
public class QuizDatabase implements Serializable {

    public static void saveQuiz(Quiz quiz) {
        // Saving
        fileName =  quiz.name;

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(quiz);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



}