package org.apache.poi.hwpf.extractor;

import java.io.IOException;
import java.io.InputStream;
import org.apache.poi.POIOLE2TextExtractor;
import org.apache.poi.hwpf.HWPFOldDocument;
import org.apache.poi.hwpf.converter.WordToTextConverter;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

/* JADX INFO: loaded from: classes7.dex */
public final class Word6Extractor extends POIOLE2TextExtractor {
    private HWPFOldDocument doc;
    private POIFSFileSystem fs;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Word6Extractor(InputStream inputStream) throws IOException {
        this(new POIFSFileSystem(inputStream));
    }

    @Deprecated
    public String[] getParagraphText() {
        try {
            return WordExtractor.getParagraphText(this.doc.getRange());
        } catch (Exception unused) {
            int size = this.doc.getTextTable().getTextPieces().size();
            String[] strArr = new String[size];
            for (int i10 = 0; i10 < size; i10++) {
                String string = this.doc.getTextTable().getTextPieces().get(i10).getStringBuilder().toString();
                strArr[i10] = string;
                string.replaceAll("\r", "\ufffe");
                strArr[i10].replaceAll("\ufffe", "\r\n");
            }
            return strArr;
        }
    }

    @Override // org.apache.poi.POITextExtractor
    public String getText() {
        try {
            WordToTextConverter wordToTextConverter = new WordToTextConverter();
            wordToTextConverter.processDocument(this.doc);
            return wordToTextConverter.getText();
        } catch (Exception unused) {
            StringBuffer stringBuffer = new StringBuffer();
            for (String str : this.getParagraphText()) {
                stringBuffer.append(str);
            }
            return stringBuffer.toString();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Word6Extractor(POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(pOIFSFileSystem.getRoot());
    }

    @Deprecated
    public Word6Extractor(DirectoryNode directoryNode, POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(directoryNode);
    }

    public Word6Extractor(DirectoryNode directoryNode) throws IOException {
        this(new HWPFOldDocument(directoryNode));
    }

    public Word6Extractor(HWPFOldDocument hWPFOldDocument) {
        super(hWPFOldDocument);
        this.doc = hWPFOldDocument;
    }
}
