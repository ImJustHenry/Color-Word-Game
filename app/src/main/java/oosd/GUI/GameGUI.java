package oosd.GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import oosd.Controller.GameController;
import oosd.Model.GameModel;
import oosd.Model.Word;
import oosd.ObserverPattern.Observer;

public class GameGUI extends JFrame implements Observer {
    private GameModel model;
    private GameController controller;
    protected JFrame mainFrame;
    protected JPanel gamePanel;
    protected JPanel buttonPanel;
    protected JPanel timePanel;
    protected JPanel modePanel;
    protected JLabel timeLabel;
    protected JLabel scoreLabel;
    protected JButton modeButton;
    protected JLabel proptLabel;
    protected JButton colorChoices;
    protected JButton nameColorButton;
    private Runnable onGameEnd;

    public GameGUI(GameModel model, GameController controller, Word word, Runnable onGameEnd) {
        this.model = model;
        this.controller = controller;
        this.onGameEnd = onGameEnd;
        model.registerObserver(this);

        // Initialize the main frame
        mainFrame = new JFrame("Game GUI");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(800, 600);

        // Initialize the game panel
        gamePanel = new JPanel();
        mainFrame.add(gamePanel, BorderLayout.CENTER);

        timePanel = new JPanel();
        modePanel = new JPanel();
        modePanel.setLayout(new FlowLayout(FlowLayout.RIGHT));

        JPanel northPanel = new JPanel();
        northPanel.setLayout(new BorderLayout());
        northPanel.add(timePanel, BorderLayout.WEST);
        northPanel.add(modePanel, BorderLayout.EAST);
        mainFrame.add(northPanel, BorderLayout.NORTH);

        // Initialize labels
        timeLabel = new JLabel("Time: " + model.getTime());
        scoreLabel = new JLabel("Score: " + model.getScore());

        proptLabel = new JLabel("BLACK");
        proptLabel.setFont(new Font("Arial", Font.BOLD, 24)); // Set font for the prompt label
        proptLabel.setForeground(Color.RED); // Set initial color for the prompt label

        // Add labels to the panel
        timePanel.add(timeLabel);
        timePanel.add(scoreLabel); // Add score label to the time panel
        gamePanel.add(proptLabel);

        // Initialize color choices button
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 5));
        mainFrame.add(buttonPanel, BorderLayout.SOUTH);

        String colorNames[] = { "Red", "Green", "Blue", "Yellow", "Orange", "Purple", "Pink", "Brown", "Black",
                "White" };

        // Initialize buttons
        for (String colorName : colorNames) {
            JButton colorButton = new JButton(colorName); // renamed from colorChoices
            colorButton.setPreferredSize(new Dimension(100, 50));
            colorButton.setFont(new Font("Arial", Font.BOLD, 12));

            colorButton.addActionListener(e -> {
                controller.submitAnswer(colorName); // send the guessed color/word to model
            });

            buttonPanel.add(colorButton);
        }

        update();

        // Set the frame to be visible
        mainFrame.pack();
        mainFrame.setVisible(true);

        // Start the game
        controller.startGame();
    }

    public void endGame() {
        mainFrame.dispose();
        if (onGameEnd != null) {
            onGameEnd.run();
        }
    }

    @Override
    public void update() {
        scoreLabel.setText("Score: " + model.getScore());
        timeLabel.setText("Time: " + model.getTime());

        Word word = model.getCurrentWord();
        proptLabel.setText(word.getCurrentWord());
        proptLabel.setForeground(word.getColor(word.getCurrentColor()));

        // Check if game is over, but let the controller handle the actual game over
        if (model.getTime() <= 0) {
            mainFrame.dispose();
        }
    }
}