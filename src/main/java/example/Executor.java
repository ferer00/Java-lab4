package example;

/**
 * Contains the main execution logic of Lab 2 using classes created in Lab 4.
 */
public class Executor {

    public StringBuffer run(StringBuffer sb) {

        if (sb == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }

        Text text = new Text(sb.toString());

        TextProcessor processor = new TextProcessor();

        return processor.process(text);
    }
}

