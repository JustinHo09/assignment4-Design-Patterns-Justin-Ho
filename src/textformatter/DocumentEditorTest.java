package textformatter;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DocumentEditorTest {

    private DocumentEditor documentEditor;

    @BeforeEach
    void setUp() {
        documentEditor = new DocumentEditor("Hey Bro SUI", new PlainTextFormat());
    }

    @Test
    void getPlainText() {
        assertEquals("Hey Bro SUI", documentEditor.getTextPreview());
    }

    @Test
    void getHTML() {
        documentEditor.setFormatStyle(new HTMLFormat());
        assertEquals("<html><body><p>Hey Bro SUI</p></body></html>", documentEditor.getTextPreview());
    }

    @Test
    void getMarkdown() {
        documentEditor.setFormatStyle(new MarkdownFormat());
        assertEquals("***Hey Bro SUI***", documentEditor.getTextPreview());
    }

    @Test
    void doAll(){
        documentEditor.setFormatStyle(new MarkdownFormat());
        assertEquals("***Hey Bro SUI***", documentEditor.getTextPreview());
        documentEditor.setFormatStyle(new HTMLFormat());
        assertEquals("<html><body><p>Hey Bro SUI</p></body></html>", documentEditor.getTextPreview());
        documentEditor.setFormatStyle(new PlainTextFormat());
        assertEquals("Hey Bro SUI", documentEditor.getTextPreview());
    }


}