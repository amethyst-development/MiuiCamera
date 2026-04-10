package org.apache.xmlbeans.xml.stream;

/* JADX INFO: loaded from: classes7.dex */
public interface BufferedXMLInputStream extends XMLInputStream {
    void mark() throws XMLStreamException;

    void reset() throws XMLStreamException;
}
