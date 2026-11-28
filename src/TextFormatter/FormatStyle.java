package textformatter;

public interface FormatStyle {

    /**
     * Formats the text
     * @param text The text to format
     * @return The formatted Text
     */
    public String formatText(String text);

    /**
     * Gets the save like the . file type of the style
     * @return The file type like .txt or .html of the style
     */
    public String getSaveName();
}
