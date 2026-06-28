public class Robot {
    int x = 0;
    int y = 0;

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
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

    public Direction getDirection() {
        return direction;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void stepForward() {
        if (direction == Direction.LEFT || direction == Direction.RIGHT) {
            x = switch (direction) {
                case LEFT -> x - 1;
                case RIGHT -> x + 1;
                default -> x;
            };
        } else if (direction == Direction.DOWN || direction == Direction.UP) {
            y = switch (direction) {
                case DOWN -> y - 1;
                case UP -> y + 1;
                default -> y;
            };
        }
    }

    public static void moveRobot(Robot robot, int toX, int toY) {
        int currentX = robot.getX();
        int currentY = robot.getY();
        int diffX = Math.abs(currentX - toX);
        int diffY = Math.abs(currentY - toY);
        if (toX > currentX) {
            switch (robot.getDirection()) {
                case UP -> robot.turnRight();
                case LEFT -> {
                    robot.turnRight();
                    robot.turnRight();
                }
                case DOWN -> robot.turnLeft();
                default -> {
                }
            }
        } else if (toX < currentX) {
            switch (robot.getDirection()) {
                case UP -> robot.turnLeft();
                case RIGHT -> {
                    robot.turnRight();
                    robot.turnRight();
                }
                case DOWN -> robot.turnRight();
                default -> {
                }
            }
        } else {
        }
        for (int i = 0; i < diffX; i++) {
            robot.stepForward();
        }
        if (toY > currentY) {
            switch (robot.getDirection()) {
                case RIGHT -> robot.turnLeft();
                case DOWN -> {
                    robot.turnRight();
                    robot.turnRight();
                }
                case LEFT -> robot.turnRight();
                default -> {
                }
            }
        } else if (toY < currentY) {
            switch (robot.getDirection()) {
                case RIGHT -> robot.turnRight();
                case UP -> {
                    robot.turnRight();
                    robot.turnRight();
                }
                case LEFT -> robot.turnLeft();
                default -> {
                }
            }
        }

        for (
                int i = 0; i < diffY; i++) {
            robot.stepForward();
        }
    }
}
