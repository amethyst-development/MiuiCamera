package org.xml.sax.helpers;

import A.X;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: classes8.dex */
public final class XMLReaderFactory {
    private static final String property = "org.xml.sax.driver";

    private XMLReaderFactory() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static XMLReader createXMLReader() throws SAXException {
        String line;
        ClassLoader classLoader = NewInstance.getClassLoader();
        try {
            line = System.getProperty(property);
        } catch (Exception unused) {
            line = null;
        }
        if (line == null) {
            try {
                InputStream systemResourceAsStream = classLoader == null ? ClassLoader.getSystemResourceAsStream("META-INF/services/org.xml.sax.driver") : classLoader.getResourceAsStream("META-INF/services/org.xml.sax.driver");
                if (systemResourceAsStream != null) {
                    line = new BufferedReader(new InputStreamReader(systemResourceAsStream, "UTF8")).readLine();
                    systemResourceAsStream.close();
                }
            } catch (Exception unused2) {
            }
        }
        if (line != null) {
            return loadClass(classLoader, line);
        }
        try {
            return new ParserAdapter(ParserFactory.makeParser());
        } catch (Exception unused3) {
            throw new SAXException("Can't create default XMLReader; is system property org.xml.sax.driver set?");
        }
    }

    private static XMLReader loadClass(ClassLoader classLoader, String str) throws SAXException {
        try {
            return (XMLReader) NewInstance.newInstance(classLoader, str);
        } catch (ClassCastException e) {
            throw new SAXException(X.i("SAX2 driver class ", str, " does not implement XMLReader"), e);
        } catch (ClassNotFoundException e2) {
            throw new SAXException(X.i("SAX2 driver class ", str, " not found"), e2);
        } catch (IllegalAccessException e4) {
            throw new SAXException(X.i("SAX2 driver class ", str, " found but cannot be loaded"), e4);
        } catch (InstantiationException e7) {
            throw new SAXException(X.i("SAX2 driver class ", str, " loaded but cannot be instantiated (no empty public constructor?)"), e7);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static XMLReader createXMLReader(String str) throws SAXException {
        return loadClass(NewInstance.getClassLoader(), str);
    }
}
