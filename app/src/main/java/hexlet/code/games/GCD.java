package hexlet.code.games;

import hexlet.code.Cli;
import java.util.Scanner;

public class GCD {
    public static void GD() {
        Scanner scanner = new Scanner(System.in);
        var userName = Cli.greed();
        System.out.println("Find the greatest common divisor of given numbers.");
        var total = 0;
        while (total < 3) {
            int a = (int) (Math.random() * 10);
            int b = (int) (Math.random() * 10);
            System.out.println("Question:" + " " + a + " " + b);
            var answer = 1;
            if (b == 0) {
                answer = a;
            }
            while (b != 0) {
                var peremen = b;
                a = b;
                b = a % peremen;
            }
            answer = a;
            System.out.print("Your answer:");
            Integer answerU = scanner.nextInt();
            if (a == answerU) {
                System.out.println("Correct!");
                total += 1;
            } else {
                System.out.println(
                        "'"
                                + answerU
                                + "'"
                                + "is the wrong answer ;(. The correct answer was "
                                + "'"
                                + a
                                + "'.");
                System.out.println("Let's try again, " + userName + "!");
                return;
            }
            System.out.println("Congratulations, " + userName + "!");
        }
    }
}
