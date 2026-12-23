package hexlet.code.games;

import hexlet.code.Engine;
import hexlet.code.RandomNum;

public class Prime {
    private static int max_round = 3;

    public static void startPrime() {
        var message = "Answer 'yes' if given number is prime. Otherwise answer 'no'.";
        var data = new String[max_round][2];

        for (var i = 0; i < max_round; i++) {
            var num = RandomNum.getNumbers(0, 100);
            data[i][0] = String.valueOf(num);
            data[i][1] = isPrime(num);
        }
        Engine.game(message, data);
    }

    public static String isPrime(int num) {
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
