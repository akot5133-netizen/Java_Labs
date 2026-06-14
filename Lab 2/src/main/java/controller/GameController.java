package controller;

import javafx.animation.AnimationTimer;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;

import model.GameModel;

public class GameController {

    @FXML
    private Pane gamePane;

    @FXML
    private Circle ball;

    @FXML
    private Label scoreLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private Label speedLabel;

    private final GameModel model = new GameModel();

    @FXML
    public void initialize() {

        scoreLabel.textProperty().bind(
                Bindings.concat(
                        "Счет: ",
                        model.scoreProperty()
                )
        );

        statusLabel.textProperty().bind(
                Bindings.when(
                                model.gameActiveProperty()
                        )
                        .then("Игра активна")
                        .otherwise("Пауза")
        );

        speedLabel.textProperty().bind(
                Bindings.concat(
                        "Скорость: ",
                        model.speedProperty()
                )
        );

        ball.centerXProperty().bind(
                model.ballXProperty()
        );

        ball.centerYProperty().bind(
                model.ballYProperty()
        );

        AnimationTimer timer = new AnimationTimer() {

            @Override
            public void handle(long now) {

                model.moveBall(
                        gamePane.getWidth(),
                        gamePane.getHeight(),
                        ball.getRadius()
                );
            }
        };

        timer.start();
    }

    @FXML
    private void handleBallClick(MouseEvent event) {

        model.addScore();

        model.moveToRandomPosition(
                gamePane.getWidth(),
                gamePane.getHeight(),
                ball.getRadius()
        );
    }

    @FXML
    private void handlePauseClick(MouseEvent event) {

        if (event.getClickCount() == 2) {

            model.toggleGame();
        }
    }

    @FXML
    private void handleMouseMove(MouseEvent event) {

        model.escapeFromMouse(
                event.getX(),
                event.getY(),
                ball.getRadius(),
                gamePane.getWidth(),
                gamePane.getHeight()
        );
    }
}