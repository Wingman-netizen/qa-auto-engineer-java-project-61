package hexlet.code.games;

import hexlet.code.Cli;
import java.util.Scanner;

public class Progression {
    public static void prog() {
        var userName = Cli.greed();
        System.out.println("What number is missing in the progression?");
        var total = 0;
        var length = 10;
        Scanner scanner = new Scanner(System.in);
        while (total < 3) {
            var num = (int) (Math.random() * 10) + 1;
            var step = (int) (Math.random() * 10) + 1;
            var unown = (int) (Math.random() * length);
            int[] progresion = new int[10];
            for (var i = 0; i < length; i++) {
                progresion[i] = num + step * i;
            }
            var answer = 0;
            System.out.print("Question: ");
            for (var i = 0; i < 10; i++) {
                if (i == unown) {
                    System.out.print(".. ");
                    answer = progresion[i];
                } else {
                    System.out.print(progresion[i] + " ");
                }
            }
            System.out.println();
            System.out.print("Your answer: ");
            Integer answerU = scanner.nextInt();
            if (answer == answerU) {
                System.out.println("Correct!");
                total += 1;
            } else {
                System.out.println(
                        "'"
                                + answerU
                                + "'"
                                + "is the wrong answer ;(. The correct answer was "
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
