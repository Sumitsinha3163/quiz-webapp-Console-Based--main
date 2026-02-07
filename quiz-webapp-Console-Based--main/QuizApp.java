import java.util.*;

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Question> questions;

        try {
            questions = QuestionLoader.loadQuestions("quiz_questions.txt");
        } catch (Exception e) {
            System.out.println("Error loading quiz file: " + e.getMessage());
            sc.close();
            return;
        }

        int score = 0;
        System.out.println("Welcome to the Quiz!\n");

        for (Question q : questions) {
            System.out.println(q.getQuestion());

            char optionChar = 'A';
            for (String opt : q.getOptions()) {
                System.out.println(optionChar + ") " + opt);
                optionChar++;
            }

            char ans = ' ';
            while (true) {
                System.out.print("Your answer (A/B/C/D): ");
                String input = sc.next().toUpperCase().trim();
                if (input.matches("[ABCD]")) {
                    ans = input.charAt(0);
                    break;
                } else {
                    System.out.println("Invalid input! Please enter A, B, C, or D.");
                }
            }

            if (ans == q.getCorrectAnswer()) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! Correct: " + q.getCorrectAnswer() + "\n");
            }
        }

        System.out.println("Quiz finished! Your score: " + score + "/" + questions.size());
        sc.close();
    }
}
