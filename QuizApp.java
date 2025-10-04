import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Class to represent a question
class Question {
    String question;
    String[] options;
    int correctAnswer;

    public Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

public class QuizApp {
    public static void main(String[] args) {
        // Create a list of questions
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("What is the capital of India?", new String[] {"Mumbai", "Delhi", "Kolkata", "Chennai"}, 1));
        questions.add(new Question("What is the largest planet in our solar system?", new String[] {"Earth", "Saturn", "Jupiter", "Uranus"}, 2));
        questions.add(new Question("Who is the author of 'To Kill a Mockingbird'?", new String[] {"F. Scott Fitzgerald", "Harper Lee", "Jane Austen", "J.K. Rowling"}, 1));

        // Initialize score
        int score = 0;

        // Create a scanner to get user input
        Scanner scanner = new Scanner(System.in);

        // Iterate over questions
        for (int i = 0; i < questions.size(); i++) {
            Question question = questions.get(i);
            System.out.println("Question " + (i + 1) + ": " + question.question);
            for (int j = 0; j < question.options.length; j++) {
                System.out.println((j + 1) + ". " + question.options[j]);
            }

            // Get user's answer
            System.out.print("Enter your answer (1/" + question.options.length + "): ");
            int userAnswer = scanner.nextInt() - 1; // subtract 1 to match array index

            // Check if answer is correct
            if (userAnswer == question.correctAnswer) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Incorrect. The correct answer was " + (question.correctAnswer + 1) + ".\n");
            }
        }

        // Display final score
        System.out.println("Quiz completed! Your final score is " + score + "/" + questions.size());
    }
}