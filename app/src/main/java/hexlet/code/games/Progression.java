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
            var step = RandomNum.getNumbers(1, 10);
            var numberMiss = RandomNum.getNumbers(0, 9);
            var temp = "";
            for (var j = 0; j < numbersOfPr; j++) {
                if (j != numberMiss) {
                    temp = temp + (num + step * j) + " ";
                } else {
                    temp = temp + ".." + " ";
                    data[i][1] = String.valueOf(num + step * j);
                }
            }
            data[i][0] = temp;

        }
        Engine.game(massage, data);
    }
}
