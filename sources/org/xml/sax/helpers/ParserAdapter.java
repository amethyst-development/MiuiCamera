package org.xml.sax.helpers;

import A.W;
import A.X;
import com.xiaomi.onetrack.api.al;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;
import org.xml.sax.AttributeList;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.DTDHandler;
import org.xml.sax.DocumentHandler;
import org.xml.sax.EntityResolver;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.Locator;
import org.xml.sax.Parser;
import org.xml.sax.SAXException;
import org.xml.sax.SAXNotRecognizedException;
import org.xml.sax.SAXNotSupportedException;
import org.xml.sax.SAXParseException;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: classes8.dex */
public class ParserAdapter implements XMLReader, DocumentHandler {
    private static final String FEATURES = "http://xml.org/sax/features/";
    private static final String NAMESPACES = "http://xml.org/sax/features/namespaces";
    private static final String NAMESPACE_PREFIXES = "http://xml.org/sax/features/namespace-prefixes";
    private AttributeListAdapter attAdapter;
    private AttributesImpl atts;
    ContentHandler contentHandler;
    DTDHandler dtdHandler;
    EntityResolver entityResolver;
    ErrorHandler errorHandler;
    Locator locator;
    private String[] nameParts;
    private boolean namespaces;
    private NamespaceSupport nsSupport;
    private Parser parser;
    private boolean parsing;
    private boolean prefixes;

    public final class AttributeListAdapter implements Attributes {
        private AttributeList qAtts;

        public AttributeListAdapter() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.xml.sax.Attributes
        public int getIndex(String str) {
            int length = ParserAdapter.this.atts.getLength();
            for (int i10 = 0; i10 < length; i10++) {
                if (this.qAtts.getName(i10).equals(str)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // org.xml.sax.Attributes, org.xml.sax.AttributeList
        public int getLength() {
            return this.qAtts.getLength();
        }

        @Override // org.xml.sax.Attributes
        public String getLocalName(int i10) {
            return "";
        }

        @Override // org.xml.sax.Attributes
        public String getQName(int i10) {
            return this.qAtts.getName(i10).intern();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.xml.sax.Attributes, org.xml.sax.AttributeList
        public String getType(int i10) {
            return this.qAtts.getType(i10).intern();
        }

        @Override // org.xml.sax.Attributes
        public String getURI(int i10) {
            return "";
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.xml.sax.Attributes, org.xml.sax.AttributeList
        public String getValue(int i10) {
            return this.qAtts.getValue(i10);
        }

        public void setAttributeList(AttributeList attributeList) {
            this.qAtts = attributeList;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // org.xml.sax.Attributes
        public int getIndex(String str, String str2) {
            return -1;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // org.xml.sax.Attributes, org.xml.sax.AttributeList
        public String getType(String str) {
            return this.qAtts.getType(str).intern();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // org.xml.sax.Attributes, org.xml.sax.AttributeList
        public String getValue(String str) {
            return this.qAtts.getValue(str);
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str, String str2) {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ParserAdapter() throws SAXException {
        this.parsing = false;
        this.nameParts = new String[3];
        this.parser = null;
        this.atts = null;
        this.namespaces = true;
        this.prefixes = false;
        this.entityResolver = null;
        this.dtdHandler = null;
        this.contentHandler = null;
        this.errorHandler = null;
        String property = System.getProperty("org.xml.sax.parser");
        try {
            setup(ParserFactory.makeParser());
        } catch (ClassCastException unused) {
            throw new SAXException(X.i("SAX1 driver class ", property, " does not implement org.xml.sax.Parser"));
        } catch (ClassNotFoundException e) {
            throw new SAXException(W.f("Cannot find SAX1 driver class ", property), e);
        } catch (IllegalAccessException e2) {
            throw new SAXException(X.i("SAX1 driver class ", property, " found but cannot be loaded"), e2);
        } catch (InstantiationException e4) {
            throw new SAXException(X.i("SAX1 driver class ", property, " loaded but cannot be instantiated"), e4);
        } catch (NullPointerException unused2) {
            throw new SAXException("System property org.xml.sax.parser not specified");
        }
    }

    private void checkNotParsing(String str, String str2) throws SAXNotSupportedException {
        if (this.parsing) {
            StringBuffer stringBuffer = new StringBuffer("Cannot change ");
            stringBuffer.append(str);
            stringBuffer.append(' ');
            stringBuffer.append(str2);
            stringBuffer.append(" while parsing");
            throw new SAXNotSupportedException(stringBuffer.toString());
        }
    }

    private SAXParseException makeException(String str) {
        return this.locator != null ? new SAXParseException(str, this.locator) : new SAXParseException(str, null, null, -1, -1);
    }

    private String[] processName(String str, boolean z4, boolean z7) throws SAXException {
        String[] strArrProcessName = this.nsSupport.processName(str, this.nameParts, z4);
        if (strArrProcessName != null) {
            return strArrProcessName;
        }
        if (z7) {
            throw makeException(W.f("Undeclared prefix: ", str));
        }
        StringBuffer stringBuffer = new StringBuffer("Undeclared prefix: ");
        stringBuffer.append(str);
        reportError(stringBuffer.toString());
        return new String[]{"", "", str.intern()};
    }

    private void setup(Parser parser) {
        if (parser == null) {
            throw new NullPointerException("Parser argument must not be null");
        }
        this.parser = parser;
        this.atts = new AttributesImpl();
        this.nsSupport = new NamespaceSupport();
        this.attAdapter = new AttributeListAdapter();
    }

    private void setupParser() {
        this.nsSupport.reset();
        EntityResolver entityResolver = this.entityResolver;
        if (entityResolver != null) {
            this.parser.setEntityResolver(entityResolver);
        }
        DTDHandler dTDHandler = this.dtdHandler;
        if (dTDHandler != null) {
            this.parser.setDTDHandler(dTDHandler);
        }
        ErrorHandler errorHandler = this.errorHandler;
        if (errorHandler != null) {
            this.parser.setErrorHandler(errorHandler);
        }
        this.parser.setDocumentHandler(this);
        this.locator = null;
    }

    @Override // org.xml.sax.DocumentHandler
    public void characters(char[] cArr, int i10, int i11) throws SAXException {
        ContentHandler contentHandler = this.contentHandler;
        if (contentHandler != null) {
            contentHandler.characters(cArr, i10, i11);
        }
    }

    @Override // org.xml.sax.DocumentHandler
    public void endDocument() throws SAXException {
        ContentHandler contentHandler = this.contentHandler;
        if (contentHandler != null) {
            contentHandler.endDocument();
        }
    }

    @Override // org.xml.sax.DocumentHandler
    public void endElement(String str) throws SAXException {
        if (!this.namespaces) {
            ContentHandler contentHandler = this.contentHandler;
            if (contentHandler != null) {
                contentHandler.endElement("", "", str.intern());
                return;
            }
            return;
        }
        String[] strArrProcessName = processName(str, false, false);
        ContentHandler contentHandler2 = this.contentHandler;
        if (contentHandler2 != null) {
            contentHandler2.endElement(strArrProcessName[0], strArrProcessName[1], strArrProcessName[2]);
            Enumeration declaredPrefixes = this.nsSupport.getDeclaredPrefixes();
            while (declaredPrefixes.hasMoreElements()) {
                this.contentHandler.endPrefixMapping((String) declaredPrefixes.nextElement());
            }
        }
        this.nsSupport.popContext();
    }

    @Override // org.xml.sax.XMLReader
    public ContentHandler getContentHandler() {
        return this.contentHandler;
    }

    @Override // org.xml.sax.XMLReader
    public DTDHandler getDTDHandler() {
        return this.dtdHandler;
    }

    @Override // org.xml.sax.XMLReader
    public EntityResolver getEntityResolver() {
        return this.entityResolver;
    }

    @Override // org.xml.sax.XMLReader
    public ErrorHandler getErrorHandler() {
        return this.errorHandler;
    }

    @Override // org.xml.sax.XMLReader
    public boolean getFeature(String str) throws SAXNotRecognizedException, SAXNotSupportedException {
        if (str.equals(NAMESPACES)) {
            return this.namespaces;
        }
        if (str.equals(NAMESPACE_PREFIXES)) {
            return this.prefixes;
        }
        throw new SAXNotRecognizedException("Feature: ".concat(str));
    }

    @Override // org.xml.sax.XMLReader
    public Object getProperty(String str) throws SAXNotRecognizedException, SAXNotSupportedException {
        throw new SAXNotRecognizedException(W.f("Property: ", str));
    }

    @Override // org.xml.sax.DocumentHandler
    public void ignorableWhitespace(char[] cArr, int i10, int i11) throws SAXException {
        ContentHandler contentHandler = this.contentHandler;
        if (contentHandler != null) {
            contentHandler.ignorableWhitespace(cArr, i10, i11);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.xml.sax.XMLReader
    public void parse(String str) throws SAXException, IOException {
        parse(new InputSource(str));
    }

    @Override // org.xml.sax.DocumentHandler
    public void processingInstruction(String str, String str2) throws SAXException {
        ContentHandler contentHandler = this.contentHandler;
        if (contentHandler != null) {
            contentHandler.processingInstruction(str, str2);
        }
    }

    public void reportError(String str) throws SAXException {
        ErrorHandler errorHandler = this.errorHandler;
        if (errorHandler != null) {
            errorHandler.error(makeException(str));
        }
    }

    @Override // org.xml.sax.XMLReader
    public void setContentHandler(ContentHandler contentHandler) {
        this.contentHandler = contentHandler;
    }

    @Override // org.xml.sax.XMLReader
    public void setDTDHandler(DTDHandler dTDHandler) {
        this.dtdHandler = dTDHandler;
    }

    @Override // org.xml.sax.DocumentHandler
    public void setDocumentLocator(Locator locator) {
        this.locator = locator;
        ContentHandler contentHandler = this.contentHandler;
        if (contentHandler != null) {
            contentHandler.setDocumentLocator(locator);
        }
    }

    @Override // org.xml.sax.XMLReader
    public void setEntityResolver(EntityResolver entityResolver) {
        this.entityResolver = entityResolver;
    }

    @Override // org.xml.sax.XMLReader
    public void setErrorHandler(ErrorHandler errorHandler) {
        this.errorHandler = errorHandler;
    }

    @Override // org.xml.sax.XMLReader
    public void setFeature(String str, boolean z4) throws SAXNotRecognizedException, SAXNotSupportedException {
        if (str.equals(NAMESPACES)) {
            checkNotParsing(al.f19809p, str);
            this.namespaces = z4;
            if (z4 || this.prefixes) {
                return;
            }
            this.prefixes = true;
            return;
        }
        if (!str.equals(NAMESPACE_PREFIXES)) {
            throw new SAXNotRecognizedException("Feature: ".concat(str));
        }
        checkNotParsing(al.f19809p, str);
        this.prefixes = z4;
        if (z4 || this.namespaces) {
            return;
        }
        this.namespaces = true;
    }

    @Override // org.xml.sax.XMLReader
    public void setProperty(String str, Object obj) throws SAXNotRecognizedException, SAXNotSupportedException {
        throw new SAXNotRecognizedException(W.f("Property: ", str));
    }

    @Override // org.xml.sax.DocumentHandler
    public void startDocument() throws SAXException {
        ContentHandler contentHandler = this.contentHandler;
        if (contentHandler != null) {
            contentHandler.startDocument();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // org.xml.sax.DocumentHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void startElement(String str, AttributeList attributeList) throws SAXException {
        int i10;
        String strSubstring;
        if (!this.namespaces) {
            if (this.contentHandler != null) {
                this.attAdapter.setAttributeList(attributeList);
                this.contentHandler.startElement("", "", str.intern(), this.attAdapter);
                return;
            }
            return;
        }
        this.nsSupport.pushContext();
        int length = attributeList.getLength();
        int i11 = 0;
        while (true) {
            i10 = -1;
            if (i11 >= length) {
                break;
            }
            String name = attributeList.getName(i11);
            if (name.startsWith("xmlns")) {
                int iIndexOf = name.indexOf(58);
                if (iIndexOf == -1 && name.length() == 5) {
                    strSubstring = "";
                } else if (iIndexOf == 5) {
                    strSubstring = name.substring(iIndexOf + 1);
                }
                String value = attributeList.getValue(i11);
                if (this.nsSupport.declarePrefix(strSubstring, value)) {
                    ContentHandler contentHandler = this.contentHandler;
                    if (contentHandler != null) {
                        contentHandler.startPrefixMapping(strSubstring, value);
                    }
                } else {
                    StringBuffer stringBuffer = new StringBuffer("Illegal Namespace prefix: ");
                    stringBuffer.append(strSubstring);
                    reportError(stringBuffer.toString());
                }
            }
            i11++;
        }
        this.atts.clear();
        int i12 = 0;
        Vector vector = null;
        while (i12 < length) {
            String name2 = attributeList.getName(i12);
            String type = attributeList.getType(i12);
            String value2 = attributeList.getValue(i12);
            if (name2.startsWith("xmlns")) {
                int iIndexOf2 = name2.indexOf(58);
                if (((iIndexOf2 == i10 && name2.length() == 5) ? "" : iIndexOf2 != 5 ? null : name2.substring(iIndexOf2 + 1)) != null) {
                    if (this.prefixes) {
                        this.atts.addAttribute("", "", name2.intern(), type, value2);
                    }
                }
            } else {
                try {
                    String[] strArrProcessName = processName(name2, true, true);
                    this.atts.addAttribute(strArrProcessName[0], strArrProcessName[1], strArrProcessName[2], type, value2);
                } catch (SAXException e) {
                    if (vector == null) {
                        vector = new Vector();
                    }
                    vector.addElement(e);
                    this.atts.addAttribute("", name2, name2, type, value2);
                }
            }
            i12++;
            i10 = -1;
        }
        if (vector != null && this.errorHandler != null) {
            for (int i13 = 0; i13 < vector.size(); i13++) {
                this.errorHandler.error((SAXParseException) vector.elementAt(i13));
            }
        }
        if (this.contentHandler != null) {
            String[] strArrProcessName2 = processName(str, false, false);
            this.contentHandler.startElement(strArrProcessName2[0], strArrProcessName2[1], strArrProcessName2[2], this.atts);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.xml.sax.XMLReader
    public void parse(InputSource inputSource) throws SAXException, IOException {
        if (this.parsing) {
            throw new SAXException("Parser is already in use");
        }
        setupParser();
        this.parsing = true;
        try {
            this.parser.parse(inputSource);
        } finally {
            this.parsing = false;
        }
    }

    public ParserAdapter(Parser parser) {
        this.parsing = false;
        this.nameParts = new String[3];
        this.parser = null;
        this.atts = null;
        this.namespaces = true;
        this.prefixes = false;
        this.entityResolver = null;
        this.dtdHandler = null;
        this.contentHandler = null;
        this.errorHandler = null;
        setup(parser);
    }
}
