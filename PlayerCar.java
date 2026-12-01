public class PlayerCar {

    private int lane;

    public PlayerCar() {
        lane = 1;
    }

    public void moveLeft() {
        if (lane > 0) {
            lane--;
        }
    }

    public void moveRight() {
        if (lane < 2) {
            lane++;
        }
    }

    public void stay() {
        // Car stays in current lane
    }

    public int getLane() {
        return lane;
    }

    public void reset() {
        lane = 1;
    }
}