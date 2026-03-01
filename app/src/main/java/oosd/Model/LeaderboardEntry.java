package oosd.Model;

import java.io.Serializable;



public class LeaderboardEntry implements Serializable, Comparable<LeaderboardEntry> {
    private String name;
    private int score;
    private long timestamp;

    public LeaderboardEntry(String name, int score) {
        this.name = name;
        this.score = score;
        this.timestamp = System.currentTimeMillis();
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }
    
    public long getTimestamp() {
        return timestamp;
    }

    @Override
    public int compareTo(LeaderboardEntry other) {
        // First compare by score
        int scoreComparison = Integer.compare(this.score, other.score);
        if (scoreComparison != 0) {
            return scoreComparison;
        }
        // If scores are equal, more recent entries come first
        return Long.compare(other.timestamp, this.timestamp);
    }

    @Override
    public String toString() {
        return name + " - " + score;
    }
}