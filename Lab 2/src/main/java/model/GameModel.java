package model;

import javafx.beans.property.*;
import java.util.Random;

public class GameModel {

    private final IntegerProperty score =
            new SimpleIntegerProperty(0);

    private final BooleanProperty gameActive =
            new SimpleBooleanProperty(true);

    private final IntegerProperty speed =
            new SimpleIntegerProperty(5);

    private final DoubleProperty ballX =
            new SimpleDoubleProperty(400);

    private final DoubleProperty ballY =
            new SimpleDoubleProperty(300);

    private double dx = 3;
    private double dy = 3;

    private final Random random = new Random();

    public IntegerProperty scoreProperty() {
        return score;
    }

    public BooleanProperty gameActiveProperty() {
        return gameActive;
    }

    public IntegerProperty speedProperty() {
        return speed;
    }

    public DoubleProperty ballXProperty() {
        return ballX;
    }

    public DoubleProperty ballYProperty() {
        return ballY;
    }

    public void addScore() {

        score.set(score.get() + 1);

        if (score.get() % 5 == 0) {

            dx *= 1.1;
            dy *= 1.1;

            speed.set(speed.get() + 1);
        }
    }

    public void toggleGame() {

        gameActive.set(
                !gameActive.get()
        );
    }

    public void moveBall(double width,
                         double height,
                         double radius) {

        if (!gameActive.get()) {
            return;
        }

        ballX.set(ballX.get() + dx);
        ballY.set(ballY.get() + dy);

        if (ballX.get() <= radius ||
                ballX.get() >= width - radius) {

            dx = -dx;
        }

        if (ballY.get() <= radius ||
                ballY.get() >= height - radius) {

            dy = -dy;
        }
    }

    public void moveToRandomPosition(double width,
                                     double height,
                                     double radius) {

        ballX.set(
                radius +
                        random.nextDouble() *
                                (width - 2 * radius)
        );

        ballY.set(
                radius +
                        random.nextDouble() *
                                (height - 2 * radius)
        );
    }

    public void escapeFromMouse(double mouseX,
                                double mouseY,
                                double radius,
                                double width,
                                double height) {

        double distanceX =
                ballX.get() - mouseX;

        double distanceY =
                ballY.get() - mouseY;

        double distance =
                Math.sqrt(
                        distanceX * distanceX +
                                distanceY * distanceY
                );

        if (distance < 100) {

            ballX.set(
                    Math.min(
                            width - radius,
                            Math.max(
                                    radius,
                                    ballX.get() + distanceX * 0.2
                            )
                    )
            );

            ballY.set(
                    Math.min(
                            height - radius,
                            Math.max(
                                    radius,
                                    ballY.get() + distanceY * 0.2
                            )
                    )
            );
        }
    }
}