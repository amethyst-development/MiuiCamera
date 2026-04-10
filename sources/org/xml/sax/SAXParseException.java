package org.xml.sax;

/* JADX INFO: loaded from: classes8.dex */
public class SAXParseException extends SAXException {
    private int columnNumber;
    private int lineNumber;
    private String publicId;
    private String systemId;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SAXParseException(String str, String str2, String str3, int i10, int i11) {
        super(str);
        init(str2, str3, i10, i11);
    }

    private void init(String str, String str2, int i10, int i11) {
        this.publicId = str;
        this.systemId = str2;
        this.lineNumber = i10;
        this.columnNumber = i11;
    }

    public int getColumnNumber() {
        return this.columnNumber;
    }

    public int getLineNumber() {
        return this.lineNumber;
    }

    public String getPublicId() {
        return this.publicId;
    }

    public String getSystemId() {
        return this.systemId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public SAXParseException(String str, String str2, String str3, int i10, int i11, Exception exc) {
        super(str, exc);
        init(str2, str3, i10, i11);
    }

    public SAXParseException(String str, Locator locator) {
        super(str);
        if (locator != null) {
            init(locator.getPublicId(), locator.getSystemId(), locator.getLineNumber(), locator.getColumnNumber());
        } else {
            init(null, null, -1, -1);
        }
    }

    public SAXParseException(String str, Locator locator, Exception exc) {
        super(str, exc);
        if (locator != null) {
            init(locator.getPublicId(), locator.getSystemId(), locator.getLineNumber(), locator.getColumnNumber());
        } else {
            init(null, null, -1, -1);
        }
    }
}
