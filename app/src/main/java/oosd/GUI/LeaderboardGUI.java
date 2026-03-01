package oosd.GUI;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

import oosd.Model.Leaderboard;
import oosd.Model.LeaderboardEntry;

public class LeaderboardGUI extends JFrame {
    private Leaderboard leaderboard;
    private JPanel leaderboardPanel;
    private final Runnable onBackCallback;

    public LeaderboardGUI(Runnable onBackCallback) {
        this.onBackCallback = onBackCallback;
        // Set title, size, and default close operation
        setTitle("Leaderboard");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Set layout to BorderLayout for better structure
        setLayout(new BorderLayout());

        // Create title label
        JLabel titleLabel = new JLabel("Leaderboard");
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        // Create leaderboard panel with a ScrollPane for longer lists
        leaderboardPanel = new JPanel();
        leaderboardPanel.setLayout(new BoxLayout(leaderboardPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(leaderboardPanel);
        add(scrollPane, BorderLayout.CENTER);

        // Load the leaderboard data
        leaderboard = Leaderboard.getInstance();
        displayLeaderboard();

        // Create buttons panel at the bottom
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        // Add Back button
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            dispose();
            if (this.onBackCallback != null) {
                this.onBackCallback.run();
            }
        });

        // Add Main Menu button
        JButton mainMenuButton = new JButton("Main Menu");
        mainMenuButton.addActionListener(e -> {
            dispose();
            new MainMenu();
        });

        buttonPanel.add(backButton);
        buttonPanel.add(mainMenuButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void displayLeaderboard() {
        leaderboardPanel.removeAll();

        List<LeaderboardEntry> entries = leaderboard.getEntries();

        if (entries.isEmpty()) {
            JLabel emptyLabel = new JLabel("No high scores yet!");
            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            emptyLabel.setFont(new Font("Arial", Font.ITALIC, 18));
            leaderboardPanel.add(emptyLabel);
        } else {
            // Add a header
            JPanel headerPanel = new JPanel(new GridLayout(1, 2));
            headerPanel.add(new JLabel("Player"));
            headerPanel.add(new JLabel("Score"));
            headerPanel.setMaximumSize(new Dimension(300, 30));
            headerPanel.setBorder(BorderFactory.createEmptyBorder(5, 40, 5, 40));
            leaderboardPanel.add(headerPanel);
            leaderboardPanel.add(Box.createVerticalStrut(10));

            // Add each entry
            int rank = 1;
            for (LeaderboardEntry entry : entries) {
                JPanel entryPanel = new JPanel(new GridLayout(1, 2));
                JLabel nameLabel = new JLabel(rank + ". " + entry.getName());
                JLabel scoreLabel = new JLabel(String.valueOf(entry.getScore()));
                entryPanel.add(nameLabel);
                entryPanel.add(scoreLabel);
                entryPanel.setMaximumSize(new Dimension(300, 25));
                entryPanel.setBorder(BorderFactory.createEmptyBorder(3, 40, 3, 40));
                leaderboardPanel.add(entryPanel);
                leaderboardPanel.add(Box.createVerticalStrut(5));
                rank++;
            }
        }

        leaderboardPanel.revalidate();
        leaderboardPanel.repaint();
    }
}