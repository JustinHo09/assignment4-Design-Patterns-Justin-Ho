package textformatter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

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

    @Test
    void savePlainText() throws IOException {
        assertEquals("Hey Bro SUI", documentEditor.getTextPreview());
        assertTrue(documentEditor.saveDocument("Plain"));
    }

    @Test
    void saveHTML() throws IOException {
        documentEditor.setFormatStyle(new HTMLFormat());
        assertEquals("<html><body><p>Hey Bro SUI</p></body></html>", documentEditor.getTextPreview());
        assertTrue(documentEditor.saveDocument("HTML"));
    }

    @Test
    void saveMarkdown() throws IOException {
        documentEditor.setFormatStyle(new MarkdownFormat());
        assertEquals("***Hey Bro SUI***", documentEditor.getTextPreview());
        assertTrue(documentEditor.saveDocument("Markdown"));
    }

    @Test
    void saveJson() throws IOException {
        documentEditor.setFormatStyle(new JsonFormat());
        assertEquals("{\"body\": \"Hey Bro SUI\"}", documentEditor.getTextPreview());
        assertTrue(documentEditor.saveDocument("Json"));
    }


}