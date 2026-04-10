package org.dom4j.io;

import java.io.BufferedReader;
import java.io.CharArrayReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.ElementHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes7.dex */
public class XPP3Reader {
    private DispatchHandler dispatchHandler;
    private DocumentFactory factory;
    private XmlPullParserFactory xppFactory;
    private XmlPullParser xppParser;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XPP3Reader() {
    }

    public void addHandler(String str, ElementHandler elementHandler) {
        getDispatchHandler().addHandler(str, elementHandler);
    }

    public Reader createReader(InputStream inputStream) throws IOException {
        return new BufferedReader(new InputStreamReader(inputStream));
    }

    public DispatchHandler getDispatchHandler() {
        if (this.dispatchHandler == null) {
            this.dispatchHandler = new DispatchHandler();
        }
        return this.dispatchHandler;
    }

    public DocumentFactory getDocumentFactory() {
        if (this.factory == null) {
            this.factory = DocumentFactory.getInstance();
        }
        return this.factory;
    }

    public XmlPullParserFactory getXPPFactory() throws XmlPullParserException {
        if (this.xppFactory == null) {
            this.xppFactory = XmlPullParserFactory.newInstance();
        }
        this.xppFactory.setNamespaceAware(true);
        return this.xppFactory;
    }

    public XmlPullParser getXPPParser() throws XmlPullParserException {
        if (this.xppParser == null) {
            this.xppParser = getXPPFactory().newPullParser();
        }
        return this.xppParser;
    }

    public Document parseDocument() throws XmlPullParserException, DocumentException, IOException {
        DocumentFactory documentFactory = getDocumentFactory();
        Document documentCreateDocument = documentFactory.createDocument();
        XmlPullParser xPPParser = getXPPParser();
        xPPParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        Element parent = null;
        while (true) {
            int iNextToken = xPPParser.nextToken();
            if (iNextToken == 1) {
                return documentCreateDocument;
            }
            if (iNextToken == 2) {
                Element elementCreateElement = documentFactory.createElement(xPPParser.getPrefix() == null ? documentFactory.createQName(xPPParser.getName(), xPPParser.getNamespace()) : documentFactory.createQName(xPPParser.getName(), xPPParser.getPrefix(), xPPParser.getNamespace()));
                int namespaceCount = xPPParser.getNamespaceCount(xPPParser.getDepth());
                for (int namespaceCount2 = xPPParser.getNamespaceCount(xPPParser.getDepth() - 1); namespaceCount2 < namespaceCount; namespaceCount2++) {
                    if (xPPParser.getNamespacePrefix(namespaceCount2) != null) {
                        elementCreateElement.addNamespace(xPPParser.getNamespacePrefix(namespaceCount2), xPPParser.getNamespaceUri(namespaceCount2));
                    }
                }
                for (int i10 = 0; i10 < xPPParser.getAttributeCount(); i10++) {
                    elementCreateElement.addAttribute(xPPParser.getAttributePrefix(i10) == null ? documentFactory.createQName(xPPParser.getAttributeName(i10)) : documentFactory.createQName(xPPParser.getAttributeName(i10), xPPParser.getAttributePrefix(i10), xPPParser.getAttributeNamespace(i10)), xPPParser.getAttributeValue(i10));
                }
                if (parent != null) {
                    parent.add(elementCreateElement);
                } else {
                    documentCreateDocument.add(elementCreateElement);
                }
                parent = elementCreateElement;
            } else if (iNextToken != 3) {
                if (iNextToken == 4) {
                    String text = xPPParser.getText();
                    if (parent == null) {
                        throw new DocumentException("Cannot have text content outside of the root document");
                    }
                    parent.addText(text);
                } else if (iNextToken == 5) {
                    if (parent == null) {
                        throw new DocumentException("Cannot have text content outside of the root document");
                    }
                    parent.addCDATA(xPPParser.getText());
                } else if (iNextToken == 8) {
                    String text2 = xPPParser.getText();
                    int iIndexOf = text2.indexOf(" ");
                    if (iIndexOf >= 0) {
                        documentCreateDocument.addProcessingInstruction(text2.substring(0, iIndexOf), text2.substring(iIndexOf + 1));
                    } else {
                        documentCreateDocument.addProcessingInstruction(text2, "");
                    }
                } else if (iNextToken == 9) {
                    if (parent != null) {
                        parent.addComment(xPPParser.getText());
                    } else {
                        documentCreateDocument.addComment(xPPParser.getText());
                    }
                }
            } else if (parent != null) {
                parent = parent.getParent();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Document read(File file) throws XmlPullParserException, DocumentException, IOException {
        return read(new BufferedReader(new FileReader(file)), file.getAbsolutePath());
    }

    public void removeHandler(String str) {
        getDispatchHandler().removeHandler(str);
    }

    public void setDefaultHandler(ElementHandler elementHandler) {
        getDispatchHandler().setDefaultHandler(elementHandler);
    }

    public void setDispatchHandler(DispatchHandler dispatchHandler) {
        this.dispatchHandler = dispatchHandler;
    }

    public void setDocumentFactory(DocumentFactory documentFactory) {
        this.factory = documentFactory;
    }

    public void setXPPFactory(XmlPullParserFactory xmlPullParserFactory) {
        this.xppFactory = xmlPullParserFactory;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XPP3Reader(DocumentFactory documentFactory) {
        this.factory = documentFactory;
    }

    public Document read(URL url) throws XmlPullParserException, DocumentException, IOException {
        return read(createReader(url.openStream()), url.toExternalForm());
    }

    public Document read(String str) throws XmlPullParserException, DocumentException, IOException {
        if (str.indexOf(58) >= 0) {
            return read(new URL(str));
        }
        return read(new File(str));
    }

    public Document read(InputStream inputStream) throws XmlPullParserException, DocumentException, IOException {
        return read(createReader(inputStream));
    }

    public Document read(Reader reader) throws XmlPullParserException, DocumentException, IOException {
        getXPPParser().setInput(reader);
        return parseDocument();
    }

    public Document read(char[] cArr) throws XmlPullParserException, DocumentException, IOException {
        getXPPParser().setInput(new CharArrayReader(cArr));
        return parseDocument();
    }

    public Document read(InputStream inputStream, String str) throws XmlPullParserException, DocumentException, IOException {
        return read(createReader(inputStream), str);
    }

    public Document read(Reader reader, String str) throws XmlPullParserException, DocumentException, IOException {
        Document document = read(reader);
        document.setName(str);
        return document;
    }
}
