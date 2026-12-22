package hexlet.code;

import java.util.Scanner;

public class Engine {
    public static void game(String wellcomeMessage, Game game) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Welcome to the Brain Games!");
            System.out.print("May I have your name? ");
            String userName = scanner.next();
            System.out.println("Hello, " + userName + "!");

            System.out.println(wellcomeMessage);
            var correct = 0;

            while (correct < 3) {
                Round round = game.getRound();
                System.out.println("Question: " + round.question());
                System.out.print("Your answer: ");
                String answerU = scanner.next();

                if (answerU.equals(round.answer())) {
                    correct += 1;
                    System.out.println("Correct!");
                } else {
                    System.out.println(
                            "'"
                                    + answerU
                                    + "'"
                                    + " is the wrong answer ;(. The correct answer was "
                                    + "'"
                                    + round.answer()
                                    + "'.");
                    System.out.println("Let's try again, " + userName + "!");
                    return;
                }
            }
            System.out.println("Congratulations, " + userName + "!");
        }
    }
}
