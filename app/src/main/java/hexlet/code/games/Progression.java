package hexlet.code.games;

import hexlet.code.Engine;
import hexlet.code.RandomNum;

public class Progression {
    private static int max_round = 3;

    public static void startProg() {
        var massage = "What number is missing in the progression?";
        var data = new String[max_round][2];
        var numbersOfPr = 10;

        for (var i = 0; i < max_round; i++) {
            var num = RandomNum.getNumbers(0, 100);
            var step = RandomNum.getNumbers(0, 10);
            var numberMiss = RandomNum.getNumbers(0, 10);
            for (var j = 0; j < numbersOfPr; j++) {
                if (j != numberMiss) {
                    data[i][0] = String.join(" ", String.valueOf(num + step * j));
                } else {
                    data[i][0] = String.join(" ", "..");
                    data[i][1] = String.valueOf(num + step * j);
                }
            }
        }
        Engine.game(massage, data);
    }
}
