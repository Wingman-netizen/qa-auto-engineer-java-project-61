package hexlet.code.games;

import hexlet.code.Engine;
import hexlet.code.RandomNum;

public class Calc {
    private static int max_rounds = 3;

    public static void startCalc() {
        String[] operations = {"+", "-", "*"};
        var wellcomeMessage = "What is the result of the expression?";

        var data = new String[max_rounds][2];

        for (var i = 0; i < max_rounds; i++) {
            var num = RandomNum.getNumbers(1, 20);
            var num2 = RandomNum.getNumbers(1, 20);
            var op = operations[RandomNum.getNumbers(0, 2)];

            data[i][0] = num + " " + op + " " + num2;
            if (op.equals("+")) {
                data[i][1] = String.valueOf(num + num2);
            } else if (op.equals("-")) {
                data[i][1] = String.valueOf(num - num2);
            } else {
                data[i][1] = String.valueOf(num * num2);
            }
        }
        Engine.game(wellcomeMessage, data);
    }
}
