package textformatter;

public class JsonFormat implements FormatStyle {

    /**
     * The formatting done on the text
     * @param text The text to format
     * @return The formated text.
     */
    @Override
    public String formatText(String text) {
        return "{\"body\": \"" + text + "\"}";
    }

    /**
     * Gets the . file type of the format
     * @return The . filetype like txt or json of the style
     */
    @Override
    public String getSaveName() {
        return ".json";
    }

}
