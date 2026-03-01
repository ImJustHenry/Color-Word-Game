package oosd.Model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Leaderboard implements Serializable {
    private static final String LEADERBOARD_FILE = "leaderboard.dat";
    private static final int MAX_ENTRIES = 3;
    private static transient Leaderboard instance;

    private List<LeaderboardEntry> entries = new ArrayList<>();

    private Leaderboard() {}

    public static Leaderboard getInstance() {
        if (instance == null) instance = load();
        return instance;
    }

    public void addEntry(String name, int score) {
        entries.add(new LeaderboardEntry(name, score));
        entries.sort(Collections.reverseOrder());
        if (entries.size() > MAX_ENTRIES) {
            entries = entries.subList(0, MAX_ENTRIES);
        }
    }

    public boolean isHighScore(int score) {
        if (entries.size() < MAX_ENTRIES) {
            return true;
        }
        for (LeaderboardEntry entry : entries) {
            if (score > entry.getScore()) {
                return true;
            }
        }
        return false;
    }


    public List<LeaderboardEntry> getEntries() {
        return Collections.unmodifiableList(entries);
    }

    public void save() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(LEADERBOARD_FILE))) {
            out.writeObject(this);
            System.out.println("Leaderboard saved to: " + new File(LEADERBOARD_FILE).getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Failed to save leaderboard: " + e.getMessage());
        }
    }

    private static Leaderboard load() {
        File file = new File(LEADERBOARD_FILE);
        if (!file.exists() || file.length() == 0) return new Leaderboard();

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (Leaderboard) in.readObject();
        } catch (Exception e) {
            System.err.println("Failed to load leaderboard: " + e.getMessage());
            file.renameTo(new File(LEADERBOARD_FILE + ".corrupted"));
            return new Leaderboard();
        }
    }
}
