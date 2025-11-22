package example;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a text composed of multiple sentences.
 */
public class Text {

    private final List<Sentence> sentences = new ArrayList<>();

    public Text(String rawText) {
        rawText = rawText.replaceAll("\\s+", " ");

        String[] parts = rawText.split("(?<=[.!?]) ");

        for (String s : parts) {
            sentences.add(new Sentence(s));
        }
    }

    public List<Sentence> getSentences() {
        return sentences;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Sentence s : sentences) {
            sb.append(s.toString()).append(" ");
        }
        return sb.toString().trim();
    }
}
