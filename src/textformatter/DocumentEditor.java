package textformatter;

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

}
