package oosd;

import oosd.Model.ColorMode;
import oosd.Model.Word;
import org.junit.Test;
import static org.junit.Assert.*;

public class ColorModeTest {
    @Test
    public void testIsCorrectWithCorrectColor() {
        ColorMode mode = new ColorMode();
        Word word = mode.getWordObject();
        String color = word.getCurrentColor();
        assertTrue(mode.isCorrect(color));
    }

    @Test
    public void testIsCorrectWithIncorrectColor() {
        ColorMode mode = new ColorMode();
        assertFalse(mode.isCorrect("invalidColor"));
    }
}
