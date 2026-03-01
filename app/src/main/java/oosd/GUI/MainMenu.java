package oosd.GUI;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import oosd.Controller.GameController;
import oosd.Model.ColorMode;
import oosd.Model.GameModel;
import oosd.Model.Leaderboard;
import oosd.Model.TextMode;
import oosd.Model.Word;

public class MainMenu extends JFrame {
    public MainMenu() {
        // Set title, size, and default close operation
        setTitle("Main Menu");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set layout to BoxLayout for vertical alignment
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        showMainMenu();
    }

    // Changed from private to public so it can be called from GameOverDialog
    public void showModeButtons() {
        // Remove all existing components
        getContentPane().removeAll();

        // Create new buttons for modes
        JButton textModeButton = new JButton("Text Mode");
        textModeButton.addActionListener(e -> startGame(true));

        JButton colorModeButton = new JButton("Color Mode");
        colorModeButton.addActionListener(e -> startGame(false));

        JButton backButton = new JButton("Back");

        // Center align buttons
        textModeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        colorModeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add buttons to the frame
        add(Box.createVerticalGlue());
        add(textModeButton);
        add(Box.createVerticalStrut(20)); // Space between buttons
        add(colorModeButton);
        add(Box.createVerticalStrut(20)); // Space between buttons
        add(backButton);
        add(Box.createVerticalGlue());

        // Add action listener to the Back button
        backButton.addActionListener(e -> showMainMenu());

        // Refresh the frame
        revalidate();
        repaint();
    }

    private void startGame(boolean isTextMode) {
        GameModel model = new GameModel();
        GameController controller = new GameController(model);
        Word word = new Word();

        if (isTextMode) {
            model.setGameMode(new TextMode());
        } else {
            model.setGameMode(new ColorMode());
        }

        // Create and show game GUI
        new GameGUI(model, controller, word, null);

        dispose(); // Close the main menu window
    }

    private void showLeaderboard() {
        // Create and display the LeaderboardGUI
        new LeaderboardGUI(() -> {
            setVisible(true); // Make main menu visible again when back button pressed
        });
    }

    // This method is not needed anymore as high score checking is moved to GameOverDialog
    // but kept here for reference, it should not be called from elsewhere
    public void showNameEntryDialog(int score) {
        Leaderboard leaderboard = Leaderboard.getInstance();

        if (leaderboard.isHighScore(score)) {
            JFrame nameEntryFrame = new JFrame("High Score");
            nameEntryFrame.setSize(400, 300);
            nameEntryFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            nameEntryFrame.setLayout(new BoxLayout(nameEntryFrame.getContentPane(), BoxLayout.Y_AXIS));

            // Create title label
            JLabel titleLabel = new JLabel("CONGRATS! YOU MADE IT TO THE LEADERBOARD!");
            titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            titleLabel.setFont(new Font("Arial", Font.BOLD, 18));

            // Add score display
            JLabel scoreLabel = new JLabel("Your score: " + score);
            scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            scoreLabel.setFont(new Font("Arial", Font.PLAIN, 16));

            // Add input section for user to enter their name
            JLabel nameLabel = new JLabel("Enter your name:");
            nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            nameLabel.setFont(new Font("Arial", Font.PLAIN, 16));

            JTextField nameTextField = new JTextField();
            nameTextField.setMaximumSize(new Dimension(200, 30));
            nameTextField.setAlignmentX(Component.CENTER_ALIGNMENT);

            JButton submitButton = new JButton("Submit");
            submitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            submitButton.addActionListener(e -> {
                String name = nameTextField.getText().trim();
                if (name.isEmpty()) {
                    name = "Anonymous";
                }

                leaderboard.addEntry(name, score);
                leaderboard.save();
                nameEntryFrame.dispose();

                // Show leaderboard and then return to main menu
                new LeaderboardGUI(() -> new MainMenu());
            });

            nameEntryFrame.add(Box.createVerticalGlue());
            nameEntryFrame.add(titleLabel);
            nameEntryFrame.add(Box.createVerticalStrut(20));
            nameEntryFrame.add(scoreLabel);
            nameEntryFrame.add(Box.createVerticalStrut(20));
            nameEntryFrame.add(nameLabel);
            nameEntryFrame.add(Box.createVerticalStrut(10));
            nameEntryFrame.add(nameTextField);
            nameEntryFrame.add(Box.createVerticalStrut(20));
            nameEntryFrame.add(submitButton);
            nameEntryFrame.add(Box.createVerticalGlue());

            nameEntryFrame.setVisible(true);
        } else {
            // Just show the leaderboard
            new LeaderboardGUI(() -> new MainMenu());
        }
    }

    private void showMainMenu() {
        getContentPane().removeAll();

        JLabel titleLabel = new JLabel("Colored Word Game");
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));

        JButton playButton = new JButton("Play");
        JButton leaderboardButton = new JButton("Leaderboard");
        JButton quitButton = new JButton("Quit");

        playButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        leaderboardButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        quitButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(Box.createVerticalGlue());
        add(titleLabel);
        add(Box.createVerticalStrut(20));
        add(playButton);
        add(Box.createVerticalStrut(20)); 
        add(leaderboardButton);
        add(Box.createVerticalStrut(20)); 
        add(quitButton);
        add(Box.createVerticalGlue());

        playButton.addActionListener(e -> showModeButtons());

        leaderboardButton.addActionListener(e -> {
            setVisible(false); 
            showLeaderboard();
        });

        quitButton.addActionListener(e -> System.exit(0));

        revalidate();
        repaint();

        setVisible(true);
    }
}