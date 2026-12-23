package hexlet.code.games;

import hexlet.code.Engine;
import hexlet.code.RandomNum;

public class GCD {
    private static int max_rounds = 3;

    public static void startGCD() {
        var wellcomMessage = "Find the greatest common divisor of given numbers.";
        var data = new String[max_rounds][2];
        for (var i = 0; i < max_rounds; i++) {
            var a = RandomNum.getNumbers(1, 20);
            var b = RandomNum.getNumbers(1, 20);
            data[i][0] = a + " " + b;
            if (b == 0) {
                data[i][1] = String.valueOf(a);
            }
            while (b != 0) {
                var peremen = a;
                a = b;
                b = peremen % b;
            }
            data[i][1] = String.valueOf(a);
        }
        Engine.game(wellcomMessage, data);
    }
}
