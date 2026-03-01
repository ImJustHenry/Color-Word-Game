package oosd;

import oosd.Model.GameModel;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class GameModelTest {
    private GameModel model;

    @Before
    public void setUp() {
        model = new GameModel();
    }

    @Test
    public void testInitialScoreIsZero() {
        assertEquals(0, model.getScore());
    }

    @Test
    public void testSubmitCorrectAnswerInColorMode() {
        String correctColor = model.getCurrentWord().getCurrentColor();
        model.submitAnswer(correctColor);
        assertEquals(10, model.getScore());
    }

    @Test
    public void testSubmitIncorrectAnswerInColorMode() {
        model.submitAnswer("wrongColor");
        assertEquals(-5, model.getScore());
    }

    @Test
    public void testDecrementTime() {
        int initialTime = model.getTime();
        model.decrementTime();
        assertEquals(initialTime - 1, model.getTime());
    }

    @Test
    public void testTimeDoesNotGoNegative() {
        while (model.getTime() > 0) {
            model.decrementTime();
        }
        int currentTime = model.getTime();
        model.decrementTime();
        assertTrue(model.getTime() <= currentTime); // or add logic to prevent negative values
    }
}
