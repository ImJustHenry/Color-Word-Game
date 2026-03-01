package oosd.Model;

import java.util.ArrayList;
import java.awt.Color;
import java.util.Random;

public class Word {

    private ArrayList<String> words;
    private ArrayList<String> colors;
    private String currentWord;
    private String currentColor;

    public Word() {
        words = new ArrayList<>();
        colors = new ArrayList<>();
        initializeWords();
        initializeColors();
    }

    private void initializeWords() {
        words.add("Red");
        words.add("Green");
        words.add("Blue");
        words.add("Yellow");
        words.add("Orange");
        words.add("Purple");
        words.add("Pink");
        words.add("Brown");
        words.add("Black");
        words.add("White");
    }

    private void initializeColors() {
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Yellow");
        colors.add("Orange");
        colors.add("Purple");
        colors.add("Pink");
        colors.add("Brown");
        colors.add("Black");
        colors.add("White");
    }

    public String getRandomWord() {
        Random random = new Random();
        int index = random.nextInt(words.size());
        currentWord = words.get(index);
        return currentWord;
    }

    public String getRandomColor() {
        Random random = new Random();
        int index = random.nextInt(colors.size());
        currentColor = colors.get(index);
        return currentColor;
    }

    public String getCurrentWord() {
        return currentWord;
    }

    public String getCurrentColor() {
        return currentColor;
    }

    public Color getColor(String colorName) {
        if (colorName == null) {
            return null;
        }

        switch (colorName.toLowerCase()) {
            case "red":
                return Color.RED;
            case "green":
                return Color.GREEN;
            case "blue":
                return Color.BLUE;
            case "yellow":
                return Color.YELLOW;
            case "orange":
                return Color.ORANGE;
            case "purple":
                return new Color(128, 0, 128);
            case "pink":
                return Color.PINK;
            case "brown":
                return new Color(150, 75, 0);
            case "black":
                return Color.BLACK;
            case "white":
                return Color.WHITE;
            default:
                return null; // or throw an exception
        }
    }

}
