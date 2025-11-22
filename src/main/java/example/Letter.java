package example;

/**
 * Represents a single letter in a word.
 */
public class Letter {

    private final char value;

    public Letter(char value) {
        this.value = value;
    }

    public char getValue() {
        return value;
    }

    public boolean isVowel() {
        return "aeiouAEIOU".indexOf(value) >= 0;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}

