package oosd.Model;

public class TextMode implements GameMode {

    private Word word;

    public TextMode() {
        this.word = new Word();
        word.getRandomWord();   // sets currentWord
        word.getRandomColor();  // sets currentColor
    }

    // Player is guessing the **word**, not the display color
    @Override
    public boolean isCorrect(String answer) {
        return answer.equalsIgnoreCase(word.getCurrentWord());
    }

    public Word getWordObject() {
        return word;
    }
}