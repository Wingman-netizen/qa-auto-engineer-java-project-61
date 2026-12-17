package hexlet.code.games;

import hexlet.code.Cli;
import java.util.Scanner;

public class Calc {
    public static void calculator() {
        Scanner scanner = new Scanner(System.in);
        var userName = Cli.greed();
        var total = 0;
        String[] operations = {"+", "-", "*"};
        var result = 0;
        System.out.println("What is the result of the expression?");
        while (total < 3) {
            int num = (int) (Math.random() * 100);
            int num2 = (int) (Math.random() * 100);
            int sign = (int) (Math.random() * operations.length);
            var op = operations[sign];
            System.out.println("Question: " + num + " " + op + " " + num2);
            switch (op) {
                case "+" -> result = num + num2;
                case "-" -> result = num - num2;
                case "*" -> result = num * num2;
            }
            System.out.print("Your answer: ");
            Integer answerU = scanner.nextInt();
            if (result == answerU) {
                System.out.println("Correct!");
                total += 1;
            } else {
                System.out.println(
                        "'"
                                + answerU
                                + "'"
                                + " is the wrong answer ;(. The correct answer was "
                                + "'"
                                + result
                                + "'.");
                System.out.println("Let's try again, " + userName + "!");
                return;
            }
        }
        System.out.println("Congratulations, " + userName + "!");
    }
}
