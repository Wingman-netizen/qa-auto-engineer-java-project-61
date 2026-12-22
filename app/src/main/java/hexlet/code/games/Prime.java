package hexlet.code.games;

import hexlet.code.Game;
import hexlet.code.Round;

public class Prime implements Game {
    public Round getRound() {
        int num = (int) (Math.random() * 100);
        var answer = pri(num);
        return new Round(String.valueOf(num), answer);
    }

    public static String pri(int num) {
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
