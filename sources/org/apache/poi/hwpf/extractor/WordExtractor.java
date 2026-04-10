package org.apache.poi.hwpf.extractor;

import A.W;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import org.apache.poi.POIOLE2TextExtractor;
import org.apache.poi.hwpf.HWPFDocument;
import org.apache.poi.hwpf.HWPFDocumentCore;
import org.apache.poi.hwpf.converter.WordToTextConverter;
import org.apache.poi.hwpf.usermodel.HeaderStories;
import org.apache.poi.hwpf.usermodel.Range;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

/* JADX INFO: loaded from: classes7.dex */
public final class WordExtractor extends POIOLE2TextExtractor {
    private HWPFDocument doc;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public WordExtractor(InputStream inputStream) throws IOException {
        this(HWPFDocumentCore.verifyAndBuildPOIFS(inputStream));
    }

    private void appendHeaderFooter(String str, StringBuffer stringBuffer) {
        if (str == null || str.length() == 0) {
            return;
        }
        String strReplace = str.replace('\r', '\n');
        if (!strReplace.endsWith("\n")) {
            stringBuffer.append(strReplace);
            stringBuffer.append('\n');
        } else if (strReplace.endsWith("\n\n")) {
            stringBuffer.append(strReplace.substring(0, strReplace.length() - 1));
        } else {
            stringBuffer.append(strReplace);
        }
    }

    public static void main(String[] strArr) throws IOException {
        if (strArr.length == 0) {
            PrintStream printStream = System.err;
            printStream.println("Use:");
            printStream.println("   java org.apache.poi.hwpf.extractor.WordExtractor <filename>");
            System.exit(1);
        }
        System.out.println(new WordExtractor(new FileInputStream(strArr[0])).getText());
    }

    public static String stripFields(String str) {
        return Range.stripFields(str);
    }

    public String[] getCommentsText() {
        return getParagraphText(this.doc.getCommentsRange());
    }

    public String[] getEndnoteText() {
        return getParagraphText(this.doc.getEndnoteRange());
    }

    @Deprecated
    public String getFooterText() {
        HeaderStories headerStories = new HeaderStories(this.doc);
        StringBuffer stringBuffer = new StringBuffer();
        if (headerStories.getFirstFooter() != null) {
            appendHeaderFooter(headerStories.getFirstFooter(), stringBuffer);
        }
        if (headerStories.getEvenFooter() != null) {
            appendHeaderFooter(headerStories.getEvenFooter(), stringBuffer);
        }
        if (headerStories.getOddFooter() != null) {
            appendHeaderFooter(headerStories.getOddFooter(), stringBuffer);
        }
        return stringBuffer.toString();
    }

    public String[] getFootnoteText() {
        return getParagraphText(this.doc.getFootnoteRange());
    }

    @Deprecated
    public String getHeaderText() {
        HeaderStories headerStories = new HeaderStories(this.doc);
        StringBuffer stringBuffer = new StringBuffer();
        if (headerStories.getFirstHeader() != null) {
            appendHeaderFooter(headerStories.getFirstHeader(), stringBuffer);
        }
        if (headerStories.getEvenHeader() != null) {
            appendHeaderFooter(headerStories.getEvenHeader(), stringBuffer);
        }
        if (headerStories.getOddHeader() != null) {
            appendHeaderFooter(headerStories.getOddHeader(), stringBuffer);
        }
        return stringBuffer.toString();
    }

    public String[] getMainTextboxText() {
        return getParagraphText(this.doc.getMainTextboxRange());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String[] getParagraphText() {
        try {
            return getParagraphText(this.doc.getRange());
        } catch (Exception unused) {
            return new String[]{this.getTextFromPieces()};
        }
    }

    @Override // org.apache.poi.POITextExtractor
    public String getText() {
        try {
            WordToTextConverter wordToTextConverter = new WordToTextConverter();
            HeaderStories headerStories = new HeaderStories(this.doc);
            if (headerStories.getFirstHeaderSubrange() != null) {
                wordToTextConverter.processDocumentPart(this.doc, headerStories.getFirstHeaderSubrange());
            }
            if (headerStories.getEvenHeaderSubrange() != null) {
                wordToTextConverter.processDocumentPart(this.doc, headerStories.getEvenHeaderSubrange());
            }
            if (headerStories.getOddHeaderSubrange() != null) {
                wordToTextConverter.processDocumentPart(this.doc, headerStories.getOddHeaderSubrange());
            }
            wordToTextConverter.processDocument(this.doc);
            HWPFDocument hWPFDocument = this.doc;
            wordToTextConverter.processDocumentPart(hWPFDocument, hWPFDocument.getMainTextboxRange());
            if (headerStories.getFirstFooterSubrange() != null) {
                wordToTextConverter.processDocumentPart(this.doc, headerStories.getFirstFooterSubrange());
            }
            if (headerStories.getEvenFooterSubrange() != null) {
                wordToTextConverter.processDocumentPart(this.doc, headerStories.getEvenFooterSubrange());
            }
            if (headerStories.getOddFooterSubrange() != null) {
                wordToTextConverter.processDocumentPart(this.doc, headerStories.getOddFooterSubrange());
            }
            return wordToTextConverter.getText();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String getTextFromPieces() {
        String strReplaceAll = this.doc.getDocumentText().replaceAll("\r\r\r", "\r\n\r\n\r\n").replaceAll("\r\r", "\r\n\r\n");
        return strReplaceAll.endsWith("\r") ? strReplaceAll.concat("\n") : strReplaceAll;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public WordExtractor(POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(new HWPFDocument(pOIFSFileSystem));
    }

    @Deprecated
    public WordExtractor(DirectoryNode directoryNode, POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(directoryNode);
    }

    public WordExtractor(DirectoryNode directoryNode) throws IOException {
        this(new HWPFDocument(directoryNode));
    }

    public WordExtractor(HWPFDocument hWPFDocument) {
        super(hWPFDocument);
        this.doc = hWPFDocument;
    }

    public static String[] getParagraphText(Range range) {
        int iNumParagraphs = range.numParagraphs();
        String[] strArr = new String[iNumParagraphs];
        for (int i10 = 0; i10 < iNumParagraphs; i10++) {
            String strText = range.getParagraph(i10).text();
            strArr[i10] = strText;
            if (strText.endsWith("\r")) {
                strArr[i10] = W.h(new StringBuilder(), strArr[i10], "\n");
            }
        }
        return strArr;
    }
}
