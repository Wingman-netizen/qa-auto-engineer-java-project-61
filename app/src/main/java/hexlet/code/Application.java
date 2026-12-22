package hexlet.code;

import hexlet.code.games.*;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        System.out.println("Welcome to the Brain Games!");
        System.out.println("Please enter the game number and press Enter.");
        System.out.println("1 - Greet");
        System.out.println("2 - Even");
        System.out.println("3 - Calc");
        System.out.println("4 - GCD");
        System.out.println("5 - Progression");
        System.out.println("6 - Prime");
        System.out.println("0 - Exit");
        System.out.print("Your choice:");
        Scanner scanner = new Scanner(System.in);
        String input = scanner.next();

        switch (input) {
            case "1" -> Cli.greed();
            case "2" ->
                    Engine.game(
                            "Answer 'yes' if the number is even, otherwise answer 'no'.",
                            new EvenOrNo());
            case "3" -> Engine.game("What is the result of the expression?", new Calc());
            case "4" ->
                    Engine.game("Find the greatest common divisor of given numbers.", new GCD());
            case "5" ->
                    Engine.game("What number is missing in the progression?", new Progression());
            case "6" ->
                    Engine.game(
                            "Answer 'yes' if given number is prime. Otherwise answer 'no'.",
                            new Prime());
            default -> {
                return;
            }
        }
    }
}
