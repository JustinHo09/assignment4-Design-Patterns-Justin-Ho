package textformatter;

import java.io.FileWriter;
import java.io.IOException;

public class DocumentEditor {

    private String text;
    private FormatStyle style;

    public DocumentEditor(String text, FormatStyle style) {
        this.style = style;
        this.text = text;
    }

    public void setFormatStyle(FormatStyle style) {
        this.style = style;
    }

    public String getTextPreview() {
        return style.formatText(text);
    }

    public void setText(String text) {
        this.text = text;
    }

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
