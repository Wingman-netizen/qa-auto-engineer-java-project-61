package hexlet.code.games;

import hexlet.code.Game;
import hexlet.code.Round;

public class GCD implements Game {
    public Round getRound() {
        int a = (int) (Math.random() * 10);
        int b = (int) (Math.random() * 10);
        var question = a + " " + b;
        var answer = 1;
        if (b == 0) {
            answer = a;
        }
        while (b != 0) {
            var peremen = a;
            a = b;
            b = peremen % b;
        }
        answer = a;
        return new Round(question, String.valueOf(answer));
    }
}
