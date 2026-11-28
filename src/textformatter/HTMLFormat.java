package textformatter;

public class HTMLFormat implements FormatStyle {

    @Override
    public String formatText(String text) {
        return "<html><body><p>" + text + "</p></body></html>";
    }

    @Override
    public String getSaveName() {
        return ".html";
    }
}
