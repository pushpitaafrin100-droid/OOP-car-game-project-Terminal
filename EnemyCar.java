import java.util.Random;

public class EnemyCar {

    private int lane;
    private int position = 0;

    Random random = new Random();

    public EnemyCar() {
        reset();
    }

    public void move() {
        position++;
    }

    public void reset() {

        lane = random.nextInt(3);
        position = 0;

    }

    public int getLane() {
        return lane;
    }

    public int getPosition() {
        return position;
    }

}