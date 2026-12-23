package hexlet.code.games;

import hexlet.code.Engine;
import hexlet.code.RandomNum;

public class EvenOrNo {
    private static int max_round = 3;

    public static void startEvenGame() {
        String wellcomeMessage = "Answer 'yes' if the number is even, otherwise answer 'no'.";
        String[][] data = new String[max_round][2];

        for (int i = 0; i < max_round; i++) {
            int number = RandomNum.getNumbers(0, 100);
            data[i][0] = Integer.toString(number);
            data[i][1] = isEven(number) ? "yes" : "no";
        }

        Engine.game(wellcomeMessage, data);
    }

    public static boolean isEven(int num) {
        if (num % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }
}
