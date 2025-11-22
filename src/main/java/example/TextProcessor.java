package example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Processes text using created classes (Letter, Word, Sentence, Text).
 * Implements logic from Lab #2: sort words by number of vowels.
 */
public class TextProcessor {

    public StringBuffer process(Text text) {

        List<Word> allWords = new ArrayList<>();

        for (Sentence s : text.getSentences()) {
            for (Object part : s.getParts()) {
                if (part instanceof Word) {
                    allWords.add((Word) part);
                }
            }
        }

        allWords.sort(Comparator.comparingInt(Word::countVowels));

        StringBuffer result = new StringBuffer();
        for (Word w : allWords) {
            result.append(w.toString()).append(" ");
        }

        return result;
    }
}

