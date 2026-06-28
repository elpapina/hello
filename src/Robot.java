public class Robot {
    int x = 0;
    int y = 0;

    public enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }

    Direction direction = Direction.UP;

    public void turnLeft() {
        direction = switch (direction) {
            case UP -> Direction.LEFT;
            case LEFT -> Direction.DOWN;
            case DOWN -> Direction.RIGHT;
            case RIGHT -> Direction.UP;
        };
    }

    public void turnRight() {
        direction = switch (direction) {
            case UP -> Direction.RIGHT;
            case RIGHT -> Direction.DOWN;
            case DOWN -> Direction.LEFT;
            case LEFT -> Direction.UP;
        };
    }

    public Direction getDirection(){
        return direction;
    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }

    public stepForward() {
        getX();
        getY();
    }

    public static void moveRobot(Robot robot, int toX, int toY) {
        int currentX = robot.getX();
        int currentY = robot.getY();
    }
}
