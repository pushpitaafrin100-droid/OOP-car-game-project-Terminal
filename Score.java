public class Score {

    private int score = 0;

    public void increase() {
        score++;
    }

    public int getScore() {
        return score;
    }

    public int getLevel() {
        return (score / 5) + 1;
    }

    public void reset() {
        score = 0;
    }

}