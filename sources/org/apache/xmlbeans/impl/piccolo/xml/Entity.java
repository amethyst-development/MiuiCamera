package org.apache.xmlbeans.impl.piccolo.xml;

import java.io.IOException;
import java.io.Reader;
import org.apache.xmlbeans.impl.piccolo.util.RecursionException;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes7.dex */
public interface Entity {
    char[] charArrayValue();

    void close() throws IOException;

    String getDeclaredEncoding();

    String getPublicID();

    Reader getReader();

    String getSystemID();

    String getXMLVersion();

    boolean isInternal();

    boolean isOpen();

    boolean isParsed();

    boolean isStandalone();

    boolean isStandaloneDeclared();

    void open() throws RecursionException, SAXException, IOException;

    void setStandalone(boolean z4);

    String stringValue();
}
