package org.apache.poi.hpbf.extractor;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import org.apache.poi.POIOLE2TextExtractor;
import org.apache.poi.hpbf.HPBFDocument;
import org.apache.poi.hpbf.model.qcbits.QCBit;
import org.apache.poi.hpbf.model.qcbits.QCPLCBit;
import org.apache.poi.hpbf.model.qcbits.QCTextBit;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.NPOIFSFileSystem;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

/* JADX INFO: loaded from: classes7.dex */
public final class PublisherTextExtractor extends POIOLE2TextExtractor {
    private HPBFDocument doc;
    private boolean hyperlinksByDefault;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PublisherTextExtractor(HPBFDocument hPBFDocument) {
        super(hPBFDocument);
        this.hyperlinksByDefault = false;
        this.doc = hPBFDocument;
    }

    public static void main(String[] strArr) throws Exception {
        if (strArr.length == 0) {
            PrintStream printStream = System.err;
            printStream.println("Use:");
            printStream.println("  PublisherTextExtractor <file.pub>");
        }
        for (String str : strArr) {
            System.out.println(new PublisherTextExtractor(new FileInputStream(str)).getText());
        }
    }

    @Override // org.apache.poi.POITextExtractor
    public String getText() {
        StringBuffer stringBuffer = new StringBuffer();
        QCBit[] bits = this.doc.getQuillContents().getBits();
        for (QCBit qCBit : bits) {
            if (qCBit != null && (qCBit instanceof QCTextBit)) {
                stringBuffer.append(((QCTextBit) qCBit).getText().replace('\r', '\n'));
            }
        }
        if (this.hyperlinksByDefault) {
            for (QCBit qCBit2 : bits) {
                if (qCBit2 != null && (qCBit2 instanceof QCPLCBit.Type12)) {
                    QCPLCBit.Type12 type12 = (QCPLCBit.Type12) qCBit2;
                    for (int i10 = 0; i10 < type12.getNumberOfHyperlinks(); i10++) {
                        stringBuffer.append("<");
                        stringBuffer.append(type12.getHyperlink(i10));
                        stringBuffer.append(">\n");
                    }
                }
            }
        }
        return stringBuffer.toString();
    }

    public void setHyperlinksByDefault(boolean z4) {
        this.hyperlinksByDefault = z4;
    }

    public PublisherTextExtractor(DirectoryNode directoryNode) throws IOException {
        this(new HPBFDocument(directoryNode));
    }

    public PublisherTextExtractor(POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(new HPBFDocument(pOIFSFileSystem));
    }

    public PublisherTextExtractor(NPOIFSFileSystem nPOIFSFileSystem) throws IOException {
        this(new HPBFDocument(nPOIFSFileSystem));
    }

    public PublisherTextExtractor(InputStream inputStream) throws IOException {
        this(new POIFSFileSystem(inputStream));
    }

    @Deprecated
    public PublisherTextExtractor(DirectoryNode directoryNode, POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(new HPBFDocument(directoryNode, pOIFSFileSystem));
    }
}
