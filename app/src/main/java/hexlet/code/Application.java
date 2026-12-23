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
            case "2" -> EvenOrNo.startEvenGame();
            case "3" -> Calc.startCalc();
            case "4" -> GCD.startGCD();
            case "5" -> Progression.startProg();
            case "6" -> Prime.startPrime();
            default -> {
                return;
            }
        }
        scanner.close();
    }
}
