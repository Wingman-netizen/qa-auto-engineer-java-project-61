package hexlet.code;

import java.util.Scanner;

public class Engine {
    private static final int max_rounds = 3;

    public static void game(String wellcomeMessage, String[][] answers) {
        try (Scanner scanner = new Scanner(System.in)) {

            System.out.println("Welcome to the Brain Games!");
            System.out.print("May I have your name? ");
            String userName = scanner.next();
            System.out.println("Hello, " + userName + "!");

            System.out.println(wellcomeMessage);
            var correct = 0;

            for (var i = 0; i < max_rounds; i++) {

                String question = answers[i][0];
                String answer = answers[i][1];

                System.out.println("Question: " + question);
                System.out.print("Your answer: ");
                String answerU = scanner.next();

                if (answerU.equals(answer)) {
                    correct += 1;
                    System.out.println("Correct!");
                } else {
                    System.out.println(
                            "'"
                                    + answerU
                                    + "'"
                                    + " is the wrong answer ;(. The correct answer was "
                                    + "'"
                                    + answer
                                    + "'.");
                    System.out.println("Let's try again, " + userName + "!");
                    return;
                }
            }
            System.out.println("Congratulations, " + userName + "!");
        }
    }
}
