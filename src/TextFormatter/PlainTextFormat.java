package textformatter;

import org.junit.jupiter.api.Test;

public class PlainTextFormat implements FormatStyle {

    @Override
    public String formatText(String text) {
        return text;
    }

    @Override
    public String getSaveName() {
        return ".txt";
    }
}
