package org.dom4j.io;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.SAXParserFactory;
import org.w3c.dom.Document;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: classes7.dex */
class JAXPHelper {
    public static Document createDocument(boolean z4, boolean z7) throws Exception {
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        documentBuilderFactoryNewInstance.setValidating(z4);
        documentBuilderFactoryNewInstance.setNamespaceAware(z7);
        return documentBuilderFactoryNewInstance.newDocumentBuilder().newDocument();
    }

    public static XMLReader createXMLReader(boolean z4, boolean z7) throws Exception {
        SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
        sAXParserFactoryNewInstance.setValidating(z4);
        sAXParserFactoryNewInstance.setNamespaceAware(z7);
        return sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
    }
}
