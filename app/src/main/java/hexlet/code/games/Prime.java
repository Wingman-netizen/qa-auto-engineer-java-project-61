package hexlet.code.games;

import hexlet.code.Cli;
import java.util.Scanner;

public class Prime {
    public static void isPrime() {
        var userName = Cli.greed();
        System.out.println("Answer 'yes' if given number is prime. Otherwise answer 'no'.");
        var total = 0;
        Scanner scanner = new Scanner(System.in);
        while (total < 3) {
            var num = (int) (Math.random() * 100);
            System.out.println("Question: " + num);
            var answer = pri(num);
            System.out.print("Your answer:");
            String answerU = scanner.next();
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
            System.out.println("Congratulations, " + userName + "!");
        }
    }

    public static String pri(int num) {
        if (num < 2) {
            return "no";
        }
        if (num == 2) {
            return "yes";
        }
        if (num % 2 == 0) {
            return "no";
        }
        for (int i = 3; (long) i * i <= num; i += 2) {
            if (num % i == 0) {
                return "no";
            }
        }
        return "yes";
    }
}
