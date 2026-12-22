package hexlet.code.games;

import hexlet.code.Game;
import hexlet.code.Round;

public class EvenOrNo implements Game {
    public Round getRound() {
        int num = (int) (Math.random() * 100);
        var answer = num % 2 == 0 ? "yes" : "no";
        return new Round(String.valueOf(num), answer);
    }
}
