package textformatter;

import org.junit.jupiter.api.Test;

public class PlainTextFormat implements FormatStyle {

    /**
     * The formatting done on the text
     * @param text The text to format
     * @return The formated text.
     */
    @Override
    public String formatText(String text) {
        return text;
    }

    /**
     * Gets the . file type of the format
     * @return The . filetype like txt or html of the style
     */
    @Override
    public String getSaveName() {
        return ".txt";
    }
}
