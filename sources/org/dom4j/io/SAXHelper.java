package org.dom4j.io;

import com.xiaomi.onetrack.util.a;
import java.io.PrintStream;
import org.xml.sax.SAXException;
import org.xml.sax.SAXNotRecognizedException;
import org.xml.sax.SAXNotSupportedException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.XMLReaderFactory;

/* JADX INFO: loaded from: classes7.dex */
class SAXHelper {
    private static boolean loggedWarning = true;

    public static XMLReader createXMLReader(boolean z4) throws SAXException {
        XMLReader xMLReaderCreateXMLReaderViaJAXP = createXMLReaderViaJAXP(z4, true);
        if (xMLReaderCreateXMLReaderViaJAXP == null) {
            try {
                xMLReaderCreateXMLReaderViaJAXP = XMLReaderFactory.createXMLReader();
            } catch (Exception e) {
                if (isVerboseErrorReporting()) {
                    PrintStream printStream = System.out;
                    printStream.println("Warning: Caught exception attempting to use SAX to load a SAX XMLReader ");
                    StringBuffer stringBuffer = new StringBuffer("Warning: Exception was: ");
                    stringBuffer.append(e);
                    printStream.println(stringBuffer.toString());
                    printStream.println("Warning: I will print the stack trace then carry on using the default SAX parser");
                    e.printStackTrace();
                }
                throw new SAXException(e);
            }
        }
        if (xMLReaderCreateXMLReaderViaJAXP != null) {
            return xMLReaderCreateXMLReaderViaJAXP;
        }
        throw new SAXException("Couldn't create SAX reader");
    }

    public static XMLReader createXMLReaderViaJAXP(boolean z4, boolean z7) {
        try {
            return JAXPHelper.createXMLReader(z4, z7);
        } catch (Throwable th2) {
            if (loggedWarning) {
                return null;
            }
            loggedWarning = true;
            if (!isVerboseErrorReporting()) {
                return null;
            }
            PrintStream printStream = System.out;
            printStream.println("Warning: Caught exception attempting to use JAXP to load a SAX XMLReader");
            StringBuffer stringBuffer = new StringBuffer("Warning: Exception was: ");
            stringBuffer.append(th2);
            printStream.println(stringBuffer.toString());
            th2.printStackTrace();
            return null;
        }
    }

    public static boolean isVerboseErrorReporting() {
        try {
            String property = System.getProperty("org.dom4j.verbose");
            if (property != null) {
                property.equalsIgnoreCase(a.f20365i);
            }
        } catch (Exception unused) {
        }
        return true;
    }

    public static boolean setParserFeature(XMLReader xMLReader, String str, boolean z4) {
        try {
            xMLReader.setFeature(str, z4);
            return true;
        } catch (SAXNotRecognizedException | SAXNotSupportedException unused) {
            return false;
        }
    }

    public static boolean setParserProperty(XMLReader xMLReader, String str, Object obj) {
        try {
            xMLReader.setProperty(str, obj);
            return true;
        } catch (SAXNotRecognizedException | SAXNotSupportedException unused) {
            return false;
        }
    }
}
