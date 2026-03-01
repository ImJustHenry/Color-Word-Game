package oosd;

import oosd.Model.TextMode;
import oosd.Model.Word;
import org.junit.Test;
import static org.junit.Assert.*;

public class TextModeTest {
    @Test
    public void testIsCorrectWithCorrectWord() {
        TextMode mode = new TextMode();
        Word word = mode.getWordObject();
        String wordText = word.getCurrentWord();
        assertTrue(mode.isCorrect(wordText));
    }

    @Test
    public void testIsCorrectWithIncorrectWord() {
        TextMode mode = new TextMode();
        assertFalse(mode.isCorrect("invalidWord"));
    }
}
