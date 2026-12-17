package hexlet.code.games;

import hexlet.code.Cli;
import java.util.Scanner;

public class EvenOrNo {
    public static void Even() {
        var userName = Cli.greed();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Answer 'yes' if the number is even, otherwise answer 'no'.");
        var total = 0;
        while (total < 3) {
            int num = (int) (Math.random() * 100);
            System.out.println("Question: " + num);
            System.out.print("Your answer: ");
            String answerU = scanner.next();
            var answer = "";
            if (num % 2 == 1) {
                answer = "no";
            } else {
                answer = "yes";
            }
            if (answerU.equals(answer)) {
                System.out.println("Correct!");
                total += 1;
            } else {
                System.out.println(
                        "'"
                                + answerU
                                + "' is the wrong answer ;(. The correct answer was '"
                                + answer
                                + "'.");
                System.out.println("Let's try again, " + userName + "!");
                return;
            }
        }
        System.out.println("Congratulations, " + userName + "!");
    }
}
