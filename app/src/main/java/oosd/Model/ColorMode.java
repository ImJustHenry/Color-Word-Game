package oosd.Model;

public class ColorMode implements GameMode {

    private Word word;

    public ColorMode() {
        this.word = new Word();
        word.getRandomWord();   // sets currentWord
        word.getRandomColor();  // sets currentColor
    }

    // Player is guessing the **color**, not the word
    @Override
    public boolean isCorrect(String answer) {
        return answer.equalsIgnoreCase(word.getCurrentColor());
    }

    public Word getWordObject() {
        return word;
    }
}