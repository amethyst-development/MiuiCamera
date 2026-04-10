package org.apache.xmlbeans.impl.piccolo.xml;

import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes7.dex */
public abstract class XMLInputReader extends Reader {
    private String xmlVersion = null;
    private boolean xmlStandaloneDeclared = false;
    private boolean xmlStandalone = false;
    private String xmlDeclaredEncoding = null;
    private XMLDeclParser parser = new XMLDeclParser();

    public String getXMLDeclaredEncoding() {
        return this.xmlDeclaredEncoding;
    }

    public String getXMLVersion() {
        return this.xmlVersion;
    }

    public boolean isXMLStandalone() {
        return this.xmlStandalone;
    }

    public boolean isXMLStandaloneDeclared() {
        return this.xmlStandaloneDeclared;
    }

    public int parseXMLDeclaration(char[] cArr, int i10, int i11) throws IOException {
        this.parser.reset(cArr, i10, i11);
        int i12 = this.parser.parse();
        XMLDeclParser xMLDeclParser = this.parser;
        if (i12 != 1) {
            return 0;
        }
        this.xmlVersion = xMLDeclParser.getXMLVersion();
        this.xmlStandalone = this.parser.isXMLStandalone();
        this.xmlStandaloneDeclared = this.parser.isXMLStandaloneDeclared();
        this.xmlDeclaredEncoding = this.parser.getXMLEncoding();
        return this.parser.getCharsRead();
    }

    public void resetInput() {
        this.xmlDeclaredEncoding = null;
        this.xmlVersion = null;
        this.xmlStandalone = false;
        this.xmlStandaloneDeclared = false;
    }
}
