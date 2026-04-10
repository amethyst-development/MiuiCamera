package org.dom4j.io;

import androidx.appcompat.widget.a;
import java.io.BufferedReader;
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
import org.dom4j.xpp.ProxyXmlStartTag;
import org.gjt.xpp.XmlEndTag;
import org.gjt.xpp.XmlPullParser;
import org.gjt.xpp.XmlPullParserException;
import org.gjt.xpp.XmlPullParserFactory;

/* JADX INFO: loaded from: classes7.dex */
public class XPPReader {
    private DispatchHandler dispatchHandler;
    private DocumentFactory factory;
    private XmlPullParserFactory xppFactory;
    private XmlPullParser xppParser;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XPPReader() {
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
        return this.xppFactory;
    }

    public XmlPullParser getXPPParser() throws XmlPullParserException {
        if (this.xppParser == null) {
            this.xppParser = getXPPFactory().newPullParser();
        }
        return this.xppParser;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.gjt.xpp.XmlPullParserException */
    public Document parseDocument() throws XmlPullParserException, DocumentException, IOException {
        Document documentCreateDocument = getDocumentFactory().createDocument();
        XmlPullParser xPPParser = getXPPParser();
        xPPParser.setNamespaceAware(true);
        ProxyXmlStartTag proxyXmlStartTag = new ProxyXmlStartTag();
        XmlEndTag xmlEndTagNewEndTag = this.xppFactory.newEndTag();
        Element parent = null;
        while (true) {
            byte next = xPPParser.next();
            if (next == 1) {
                return documentCreateDocument;
            }
            if (next == 2) {
                xPPParser.readStartTag(proxyXmlStartTag);
                Element element = proxyXmlStartTag.getElement();
                if (parent != null) {
                    parent.add(element);
                } else {
                    documentCreateDocument.add(element);
                }
                parent = element;
            } else if (next == 3) {
                xPPParser.readEndTag(xmlEndTagNewEndTag);
                if (parent != null) {
                    parent = parent.getParent();
                }
            } else {
                if (next != 4) {
                    throw new DocumentException(a.f("Error: unknown type: ", next));
                }
                String content = xPPParser.readContent();
                if (parent == null) {
                    throw new DocumentException("Cannot have text content outside of the root document");
                }
                parent.addText(content);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Document read(File file) throws DocumentException, XmlPullParserException, IOException {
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
    public XPPReader(DocumentFactory documentFactory) {
        this.factory = documentFactory;
    }

    public Document read(URL url) throws DocumentException, XmlPullParserException, IOException {
        return read(createReader(url.openStream()), url.toExternalForm());
    }

    public Document read(String str) throws DocumentException, XmlPullParserException, IOException {
        if (str.indexOf(58) >= 0) {
            return read(new URL(str));
        }
        return read(new File(str));
    }

    public Document read(InputStream inputStream) throws DocumentException, XmlPullParserException, IOException {
        return read(createReader(inputStream));
    }

    public Document read(Reader reader) throws DocumentException, XmlPullParserException, IOException {
        getXPPParser().setInput(reader);
        return parseDocument();
    }

    public Document read(char[] cArr) throws DocumentException, XmlPullParserException, IOException {
        getXPPParser().setInput(cArr);
        return parseDocument();
    }

    public Document read(InputStream inputStream, String str) throws DocumentException, XmlPullParserException, IOException {
        return read(createReader(inputStream), str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.gjt.xpp.XmlPullParserException */
    public Document read(Reader reader, String str) throws DocumentException, XmlPullParserException, IOException {
        Document document = read(reader);
        document.setName(str);
        return document;
    }
}
