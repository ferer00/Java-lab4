package example;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a sentence as a sequence of words and punctuation marks.
 */
public class Sentence {

    private final List<Object> parts = new ArrayList<>();

    public Sentence(String sentenceString) {
        sentenceString = sentenceString.trim();

        String[] tokens = sentenceString.split("\\s+");

        for (String token : tokens) {
            char last = token.charAt(token.length() - 1);

            if (".,!?;:".indexOf(last) >= 0) {
                parts.add(new Word(token.substring(0, token.length() - 1)));
                parts.add(new PunctuationMark(last));
            } else {
                parts.add(new Word(token));
            }
        }
    }

    public List<Object> getParts() {
        return parts;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Object obj : parts) {
            sb.append(obj.toString());
            if (obj instanceof Word) {
                sb.append(" ");
            }
        }
        return sb.toString().trim();
    }
}
