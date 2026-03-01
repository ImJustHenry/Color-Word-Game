package oosd.GUI;

import javax.swing.*;
import java.awt.*;
import oosd.Model.Leaderboard;

public class GameOverDialog extends JDialog {

    public GameOverDialog(int finalScore) {
        setTitle("Game Over");
        setSize(400, 200);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null); // Center on screen
        setModal(true);

        // Create the final score label with larger font
        JLabel scoreLabel = new JLabel("Final Score: " + finalScore);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
        scoreLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(scoreLabel, BorderLayout.CENTER);

        // Panel for buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        // Create buttons
        JButton playAgainButton = new JButton("Play Again");
        JButton leaderboardButton = new JButton("Leaderboard");
        JButton mainMenuButton = new JButton("Main Menu");

        // Add action listeners
        playAgainButton.addActionListener(e -> {
            dispose(); // Close this dialog
            // Open the mode selection directly
            MainMenu mainMenu = new MainMenu();
            mainMenu.showModeButtons();
        });

        leaderboardButton.addActionListener(e -> {
            setVisible(false); // Hide this dialog temporarily
            new LeaderboardGUI(() -> setVisible(true)); // Show the dialog again when returning
        });

        mainMenuButton.addActionListener(e -> {
            dispose(); // Close this dialog
            new MainMenu(); // Go to main menu
        });

        // Add buttons to panel
        buttonPanel.add(playAgainButton);
        buttonPanel.add(leaderboardButton);
        buttonPanel.add(mainMenuButton);

        // Add panel to dialog
        add(buttonPanel, BorderLayout.SOUTH);

        // Check for high score
        Leaderboard leaderboard = Leaderboard.getInstance();
        if (leaderboard.isHighScore(finalScore)) {
            setVisible(false);
            showNameEntryDialog(finalScore);
        } else {
            setVisible(true);
        }
    }

    private void showNameEntryDialog(int score) {
        // Create a new dialog for name entry
        JDialog nameEntryDialog = new JDialog();
        nameEntryDialog.setTitle("High Score");
        nameEntryDialog.setSize(400, 300);
        nameEntryDialog.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        nameEntryDialog.setLayout(new BoxLayout(nameEntryDialog.getContentPane(), BoxLayout.Y_AXIS));
        nameEntryDialog.setLocationRelativeTo(null);
        nameEntryDialog.setModal(true);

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

            Leaderboard leaderboard = Leaderboard.getInstance();
            leaderboard.addEntry(name, score);
            leaderboard.save();
            nameEntryDialog.dispose();

            setVisible(true);
        });

        // Add components to the frame
        nameEntryDialog.add(Box.createVerticalGlue());
        nameEntryDialog.add(titleLabel);
        nameEntryDialog.add(Box.createVerticalStrut(20));
        nameEntryDialog.add(scoreLabel);
        nameEntryDialog.add(Box.createVerticalStrut(20));
        nameEntryDialog.add(nameLabel);
        nameEntryDialog.add(Box.createVerticalStrut(10));
        nameEntryDialog.add(nameTextField);
        nameEntryDialog.add(Box.createVerticalStrut(20));
        nameEntryDialog.add(submitButton);
        nameEntryDialog.add(Box.createVerticalGlue());

        nameEntryDialog.setVisible(true);
    }
}