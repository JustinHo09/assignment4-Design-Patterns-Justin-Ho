package textformatter;

import java.io.FileWriter;
import java.io.IOException;

public class DocumentEditor {

    private String text;
    private FormatStyle style;

    /**
     * Creates a DocumentEditor with starting text and starting format inputted
     * @param text The text in the document
     * @param style The format style of the document
     */
    public DocumentEditor(String text, FormatStyle style) {
        this.style = style;
        this.text = text;
    }

    /**
     * Sets the format Style to be one of the FormatStyle children to alter the format
     * @param style The style of to change to.
     */
    public void setFormatStyle(FormatStyle style) {
        this.style = style;
    }

    /**
     * This retrieve the text in its style
     * @return The text in its style format
     */
    public String getTextPreview() {
        return style.formatText(text);
    }

    /**
     * Changes the text of the document
     * @param text The new text
     */
    public void setText(String text) {
        this.text = text;
    }

    /**
     * This saves the text in its appropriate file type based on the style
     * @param fileName The name of the file to save to
     * @return True if successful false if not
     * @throws IOException The exception if there was an issue with the file creation or writing.
     */
    public boolean saveDocument(String fileName) throws IOException {
        try(FileWriter write = new FileWriter(fileName+style.getSaveName())){
            write.write(getTextPreview());
            return true;
        } catch(IOException e) {
            System.out.println("Error saving file");
            return false;
        }
    }
}
