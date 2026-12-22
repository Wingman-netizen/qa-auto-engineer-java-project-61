package hexlet.code.games;

import hexlet.code.Game;
import hexlet.code.Round;

public class Calc implements Game {
    public Round getRound() {
        String[] operations = {"+", "-", "*"};
        int num = (int) (Math.random() * 100);
        int num2 = (int) (Math.random() * 100);
        int sign = (int) (Math.random() * operations.length);
        var op = operations[sign];
        var answer = 0;
        if (op.equals("+")) {
            answer = num + num2;
        } else if (op.equals("-")) {
            answer = num - num2;
        } else {
            answer = num * num2;
        }
        var question = num + " " + op + " " + num2;

        return new Round(question, String.valueOf(answer));
    }
}
