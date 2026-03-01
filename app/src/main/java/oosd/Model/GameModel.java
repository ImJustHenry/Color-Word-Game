package oosd.Model;

import oosd.ObserverPattern.Observer;
import oosd.ObserverPattern.Subject;

import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class GameModel implements Subject {
    private GameMode gameMode;
    private int score;
    private int time;
    private List<Observer> observers;
    private Timer timer;

    public GameModel() {
        observers = new ArrayList<>();
        score = 0;
        time = 10; // or TextMode, switchable later
        gameMode = new ColorMode(); // or TextMode, switchable later
    }

    public void submitAnswer(String answer) {
        if (time <= 0) return;

        if (gameMode.isCorrect(answer)) {
            score+= 10; // Correct answer
        } else {
            score-= 5; //Wrong answer
        }

        // Load a new word/color for the next round
        if (gameMode instanceof ColorMode) {
            ((ColorMode) gameMode).getWordObject().getRandomWord();
            ((ColorMode) gameMode).getWordObject().getRandomColor();
        } else if (gameMode instanceof TextMode) {
            ((TextMode) gameMode).getWordObject().getRandomWord();
            ((TextMode) gameMode).getWordObject().getRandomColor();
        }

        notifyObservers();
    }

    public int getScore() {
        return score;
    }

    public int getTime() {
        return time;
    }

    public Word getCurrentWord() {
        if (gameMode instanceof ColorMode) {
            return ((ColorMode) gameMode).getWordObject();
        } else {
            return ((TextMode) gameMode).getWordObject();
        }
    }

    public void registerObserver(Observer o) {
        observers.add(o);
    }

    public void notifyObservers() {
        for (Observer o : observers) {
            o.update();
        }
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void setTime(int time) {
        this.time = time;
        notifyObservers();
    }

    public void decrementTime() {
        this.time--;
        notifyObservers();
    }


    public void setGameMode(GameMode gameMode) {
        this.gameMode = gameMode;
    }
}