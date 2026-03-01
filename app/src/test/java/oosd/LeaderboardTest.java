package oosd;

import oosd.Model.Leaderboard;
import org.junit.Test;
import static org.junit.Assert.*;

public class LeaderboardTest {
    @Test
    public void testAddEntryAndIsHighScore() {
        Leaderboard board = Leaderboard.getInstance();
        board.addEntry("TestUser", 100);
        assertTrue(board.isHighScore(150));
        assertFalse(board.isHighScore(10));
    }

    @Test
    public void testLeaderboardEntryLimit() {
        Leaderboard board = Leaderboard.getInstance();
        board.addEntry("A", 100);
        board.addEntry("B", 90);
        board.addEntry("C", 80);
        board.addEntry("D", 70);
        assertEquals(3, board.getEntries().size());
    }
}
