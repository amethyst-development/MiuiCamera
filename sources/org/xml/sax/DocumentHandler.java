package org.xml.sax;

/* JADX INFO: loaded from: classes8.dex */
public interface DocumentHandler {
    void characters(char[] cArr, int i10, int i11) throws SAXException;

    void endDocument() throws SAXException;

    void endElement(String str) throws SAXException;

    void ignorableWhitespace(char[] cArr, int i10, int i11) throws SAXException;

    void processingInstruction(String str, String str2) throws SAXException;

    void setDocumentLocator(Locator locator);

    void startDocument() throws SAXException;

    void startElement(String str, AttributeList attributeList) throws SAXException;
}
