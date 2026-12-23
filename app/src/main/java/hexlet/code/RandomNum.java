package hexlet.code;

public class RandomNum {
    public static int getNumbers(int min, int max) {
        return min + (int) (Math.random() * (max - min + 1));
    }
}
