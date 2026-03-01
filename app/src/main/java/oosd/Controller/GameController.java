package oosd.Controller;

import javax.swing.Timer;
import java.awt.event.ActionEvent;
import oosd.Model.GameModel;
import oosd.GUI.GameOverDialog;

public class GameController {
    private final GameModel model;
    private Timer timer;

    public GameController(GameModel model) {
        this.model = model;
    }

    public void submitAnswer(String answer) {
        model.submitAnswer(answer);
    }

    public void startGame() {
        timer = new Timer(1000, (ActionEvent e) -> {
            model.decrementTime();
            if (model.getTime() <= 0) {
                stopTimer();
                gameOver();
            }
        });
        timer.start();
    }

    public void stopTimer() {
        if (timer != null) {
            timer.stop();
        }
    }

    private void gameOver() {
        System.out.println("Game Over! Final score: " + model.getScore());
        
        new GameOverDialog(model.getScore());
    }
}