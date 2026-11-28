package textformatter;

public class MarkdownFormat implements FormatStyle{

    @Override
    public String formatText(String text) {
        return "***" + text + "***";
    }

    @Override
    public String getSaveName() {
        return ".md";
    }
}
