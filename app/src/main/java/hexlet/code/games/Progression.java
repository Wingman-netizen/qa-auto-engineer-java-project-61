package hexlet.code.games;

import hexlet.code.Game;
import hexlet.code.Round;
import java.util.ArrayList;
import java.util.List;

public class Progression implements Game {
    public Round getRound() {
        var length = 10;
        int num = (int) (Math.random() * 100);
        var step = (int) (Math.random() * 10) + 1;
        var unown = (int) (Math.random() * length);
        int[] progresion = new int[10];
        for (var i = 0; i < length; i++) {
            progresion[i] = num + step * i;
        }
        int answer = progresion[unown];

        List<String> questionStr = new ArrayList<>();
        for (int i = 0; i < progresion.length; i++) {
            questionStr.add(i == unown ? ".." : String.valueOf(progresion[i]));
        }
        var question = String.join(" ", questionStr);

        return new Round(question, String.valueOf(answer));
    }
}
