package oosd;

import oosd.Model.Word;
import org.junit.Test;
import java.awt.Color;
import static org.junit.Assert.*;

public class WordTest {
    @Test
    public void testGetRandomWordAndColorNotNull() {
        Word word = new Word();
        assertNotNull(word.getRandomWord());
        assertNotNull(word.getRandomColor());
    }

    @Test
    public void testGetColorMapping() {
        Word word = new Word();
        assertEquals(Color.RED, word.getColor("red"));
        assertEquals(Color.GREEN, word.getColor("green"));
        assertNull(word.getColor("nonexistent"));
    }

    @Test
    public void testGetColorWithMixedCaseInput() {
        Word word = new Word();
        assertEquals(Color.RED, word.getColor("ReD"));
    }

    @Test
    public void testGetColorWithInvalidInput() {
        Word word = new Word();
        assertNull(word.getColor("blu3"));
    }

    @Test
    public void testGetColorWithNullInput() {
        Word word = new Word();
        assertNull(word.getColor(null));
    }
}
