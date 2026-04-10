package org.apache.xmlbeans.impl.validator;

import A.C0542c0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.xml.namespace.QName;
import javax.xml.stream.Location;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import javax.xml.stream.util.StreamReaderDelegate;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SchemaTypeLoader;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlError;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.common.ValidatorListener;
import org.apache.xmlbeans.impl.common.XmlWhitespace;

/* JADX INFO: loaded from: classes7.dex */
public class ValidatingXMLStreamReader extends StreamReaderDelegate implements XMLStreamReader {
    static final /* synthetic */ boolean $assertionsDisabled;
    private static final String URI_XSI = "http://www.w3.org/2001/XMLSchema-instance";
    private static final QName XSI_NIL;
    private static final QName XSI_NSL;
    private static final QName XSI_SL;
    private static final QName XSI_TYPE;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$validator$ValidatingXMLStreamReader;
    private final AttributeEventImpl _attEvent;
    private List _attNamesList;
    private List _attValuesList;
    private SchemaType _contentType;
    private int _depth;
    private final ElementEventImpl _elemEvent;
    private Collection _errorListener;
    private XmlOptions _options;
    private PackTextXmlStreamReader _packTextXmlStreamReader;
    private final SimpleEventImpl _simpleEvent;
    private int _state;
    private SchemaTypeLoader _stl;
    protected Validator _validator;
    private SchemaType _xsiType;
    private final int STATE_FIRSTEVENT = 0;
    private final int STATE_VALIDATING = 1;
    private final int STATE_ATTBUFFERING = 2;
    private final int STATE_ERROR = 3;

    public static final class SimpleEventImpl implements ValidatorListener.Event {
        private QName _qname;
        private String _text;
        private XMLStreamReader _xmlStream;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private SimpleEventImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setXMLStreamReader(XMLStreamReader xMLStreamReader) {
            this._xmlStream = xMLStreamReader;
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public Location getLocation() {
            return this._xmlStream.getLocation();
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public XmlCursor getLocationAsCursor() {
            return null;
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public QName getName() {
            return this._qname;
        }

        @Override // org.apache.xmlbeans.impl.common.PrefixResolver
        public String getNamespaceForPrefix(String str) {
            return this._xmlStream.getNamespaceURI(str);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getText() {
            return this._text;
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getXsiLoc() {
            return null;
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getXsiNil() {
            return null;
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getXsiNoLoc() {
            return null;
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getXsiType() {
            return null;
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public boolean textIsWhitespace() {
            return false;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getText(int i10) {
            return XmlWhitespace.collapse(this._text, i10);
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$validator$ValidatingXMLStreamReader == null) {
            class$org$apache$xmlbeans$impl$validator$ValidatingXMLStreamReader = class$("org.apache.xmlbeans.impl.validator.ValidatingXMLStreamReader");
        }
        $assertionsDisabled = true;
        XSI_TYPE = new QName("http://www.w3.org/2001/XMLSchema-instance", "type");
        XSI_NIL = new QName("http://www.w3.org/2001/XMLSchema-instance", "nil");
        XSI_SL = new QName("http://www.w3.org/2001/XMLSchema-instance", "schemaLocation");
        XSI_NSL = new QName("http://www.w3.org/2001/XMLSchema-instance", "noNamespaceSchemaLocation");
    }

    public ValidatingXMLStreamReader() {
        this._elemEvent = new ElementEventImpl();
        this._attEvent = new AttributeEventImpl();
        this._simpleEvent = new SimpleEventImpl();
        this._packTextXmlStreamReader = new PackTextXmlStreamReader();
    }

    private void addError(String str) {
        Location location = getLocation();
        if (location == null) {
            this._errorListener.add(XmlError.forMessage(str));
            return;
        }
        String publicId = location.getPublicId();
        if (publicId == null) {
            publicId = location.getSystemId();
        }
        this._errorListener.add(XmlError.forLocation(str, publicId, location));
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    private void initValidator(SchemaType schemaType) {
        if (!$assertionsDisabled && schemaType == null) {
            throw new AssertionError();
        }
        this._validator = new Validator(schemaType, null, this._stl, this._options, this._errorListener);
    }

    private boolean isSpecialAttribute(QName qName) {
        if (qName.getNamespaceURI().equals("http://www.w3.org/2001/XMLSchema-instance")) {
            return qName.getLocalPart().equals(XSI_TYPE.getLocalPart()) || qName.getLocalPart().equals(XSI_NIL.getLocalPart()) || qName.getLocalPart().equals(XSI_SL.getLocalPart()) || qName.getLocalPart().equals(XSI_NSL.getLocalPart());
        }
        return false;
    }

    private void pushBufferedAttributes() {
        SchemaType schemaTypeFindAttributeType = this._xsiType;
        if (schemaTypeFindAttributeType != null) {
            SchemaType schemaType = this._contentType;
            if (schemaType != null) {
                if (!schemaType.isAssignableFrom(schemaTypeFindAttributeType)) {
                    StringBuffer stringBuffer = new StringBuffer("Specified type '");
                    stringBuffer.append(this._contentType);
                    stringBuffer.append("' not compatible with found xsi:type '");
                    stringBuffer.append(this._xsiType);
                    stringBuffer.append("'.");
                    addError(stringBuffer.toString());
                    this._state = 3;
                    return;
                }
                schemaTypeFindAttributeType = this._xsiType;
            }
        } else {
            schemaTypeFindAttributeType = this._contentType;
            if (schemaTypeFindAttributeType == null) {
                List list = this._attNamesList;
                if (list == null) {
                    addError("No content type provided for validation of a content model.");
                    this._state = 3;
                    return;
                }
                schemaTypeFindAttributeType = this._stl.findAttributeType((QName) list.get(0));
                if (schemaTypeFindAttributeType == null) {
                    StringBuffer stringBuffer2 = new StringBuffer("A schema global attribute with name '");
                    stringBuffer2.append(this._attNamesList.get(0));
                    stringBuffer2.append("' could not be found in the current schema type loader.");
                    addError(stringBuffer2.toString());
                    this._state = 3;
                    return;
                }
            }
        }
        initValidator(schemaTypeFindAttributeType);
        this._validator.nextEvent(1, this._simpleEvent);
        validate_attributes(this._attNamesList.size());
        this._attNamesList = null;
        this._attValuesList = null;
        this._state = 1;
    }

    private SchemaType typeForGlobalElement(QName qName) {
        if (!$assertionsDisabled && qName == null) {
            throw new AssertionError();
        }
        SchemaType schemaTypeFindDocumentType = this._stl.findDocumentType(qName);
        if (schemaTypeFindDocumentType == null) {
            StringBuffer stringBuffer = new StringBuffer("Schema document type not found for element '");
            stringBuffer.append(qName);
            stringBuffer.append("'.");
            addError(stringBuffer.toString());
            this._state = 3;
        }
        return schemaTypeFindDocumentType;
    }

    private void validate_event(int i10) {
        int i11 = this._state;
        if (i11 == 3) {
            return;
        }
        int i12 = this._depth;
        if (i12 < 0) {
            throw new IllegalArgumentException("ValidatingXMLStreamReader cannot go further than the subtree is was initialized on.");
        }
        switch (i10) {
            case 1:
                this._depth = i12 + 1;
                if (i11 == 2) {
                    pushBufferedAttributes();
                }
                if (this._validator == null) {
                    QName qName = new QName(getNamespaceURI(), getLocalName());
                    if (this._contentType == null) {
                        this._contentType = typeForGlobalElement(qName);
                    }
                    if (this._state == 3) {
                        return;
                    }
                    initValidator(this._contentType);
                    this._validator.nextEvent(1, this._elemEvent);
                }
                this._validator.nextEvent(1, this._elemEvent);
                validate_attributes(getAttributeCount());
                return;
            case 2:
            case 8:
                this._depth = i12 - 1;
                if (i11 == 2) {
                    pushBufferedAttributes();
                }
                this._validator.nextEvent(2, this._elemEvent);
                return;
            case 3:
            case 5:
            case 6:
            case 9:
            case 11:
            case 13:
            case 14:
            case 15:
                return;
            case 4:
            case 12:
                if (i11 == 2) {
                    pushBufferedAttributes();
                }
                if (this._validator == null) {
                    SchemaType schemaType = this._contentType;
                    if (schemaType == null) {
                        if (isWhiteSpace()) {
                            return;
                        }
                        addError("No content type provided for validation of a content model.");
                        this._state = 3;
                        return;
                    }
                    initValidator(schemaType);
                    this._validator.nextEvent(1, this._simpleEvent);
                }
                this._validator.nextEvent(3, this._elemEvent);
                return;
            case 7:
                this._depth = i12 + 1;
                return;
            case 10:
                if (getAttributeCount() == 0) {
                    return;
                }
                int i13 = this._state;
                if (i13 != 0 && i13 != 2) {
                    throw new IllegalStateException("ATT event must be only at the beggining of the stream.");
                }
                for (int i14 = 0; i14 < getAttributeCount(); i14++) {
                    QName qName2 = new QName(getAttributeNamespace(i14), getAttributeLocalName(i14));
                    if (qName2.equals(XSI_TYPE)) {
                        String attributeValue = getAttributeValue(i14);
                        this._xsiType = this._stl.findType(new QName(super.getNamespaceURI(QNameHelper.getPrefixPart(attributeValue)), QNameHelper.getLocalPart(attributeValue)));
                    }
                    if (this._attNamesList == null) {
                        this._attNamesList = new ArrayList();
                        this._attValuesList = new ArrayList();
                    }
                    if (!isSpecialAttribute(qName2)) {
                        this._attNamesList.add(qName2);
                        this._attValuesList.add(getAttributeValue(i14));
                    }
                }
                this._state = 2;
                return;
            default:
                throw new IllegalStateException("Unknown event type.");
        }
    }

    @Override // javax.xml.stream.util.StreamReaderDelegate, javax.xml.stream.XMLStreamReader
    public Object getProperty(String str) throws IllegalArgumentException {
        return super.getProperty(str);
    }

    public void init(XMLStreamReader xMLStreamReader, boolean z4, SchemaType schemaType, SchemaTypeLoader schemaTypeLoader, XmlOptions xmlOptions, Collection collection) {
        this._packTextXmlStreamReader.init(xMLStreamReader);
        setParent(this._packTextXmlStreamReader);
        this._contentType = schemaType;
        this._stl = schemaTypeLoader;
        this._options = xmlOptions;
        this._errorListener = collection;
        this._elemEvent.setXMLStreamReader(this._packTextXmlStreamReader);
        this._attEvent.setXMLStreamReader(this._packTextXmlStreamReader);
        this._simpleEvent.setXMLStreamReader(this._packTextXmlStreamReader);
        this._validator = null;
        this._state = 0;
        List list = this._attNamesList;
        if (list != null) {
            list.clear();
            this._attValuesList.clear();
        }
        this._xsiType = null;
        this._depth = 0;
        if (z4) {
            validate_event(getEventType());
        }
    }

    public boolean isValid() {
        Validator validator;
        if (this._state == 3 || (validator = this._validator) == null) {
            return false;
        }
        return validator.isValid();
    }

    @Override // javax.xml.stream.util.StreamReaderDelegate, javax.xml.stream.XMLStreamReader
    public int next() throws XMLStreamException {
        int next = super.next();
        validate_event(next);
        return next;
    }

    public void validate_attribute(int i10) {
        ValidatorListener.Event event;
        List list = this._attNamesList;
        if (list == null) {
            this._attEvent.setAttributeIndex(i10);
            if (isSpecialAttribute(this._attEvent.getName())) {
                return;
            } else {
                event = this._attEvent;
            }
        } else {
            this._simpleEvent._qname = (QName) list.get(i10);
            this._simpleEvent._text = (String) this._attValuesList.get(i10);
            event = this._simpleEvent;
        }
        this._validator.nextEvent(4, event);
    }

    public void validate_attributes(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            validate_attribute(i11);
        }
    }

    public static final class AttributeEventImpl implements ValidatorListener.Event {
        static final /* synthetic */ boolean $assertionsDisabled;
        private int _attIndex;
        private XMLStreamReader _xmlStream;

        static {
            if (ValidatingXMLStreamReader.class$org$apache$xmlbeans$impl$validator$ValidatingXMLStreamReader == null) {
                ValidatingXMLStreamReader.class$org$apache$xmlbeans$impl$validator$ValidatingXMLStreamReader = ValidatingXMLStreamReader.class$("org.apache.xmlbeans.impl.validator.ValidatingXMLStreamReader");
            }
            $assertionsDisabled = true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private AttributeEventImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAttributeIndex(int i10) {
            this._attIndex = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setXMLStreamReader(XMLStreamReader xMLStreamReader) {
            this._xmlStream = xMLStreamReader;
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public Location getLocation() {
            return this._xmlStream.getLocation();
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public XmlCursor getLocationAsCursor() {
            return null;
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public QName getName() {
            if (!$assertionsDisabled && !this._xmlStream.isStartElement()) {
                throw new AssertionError("Not on Start Element.");
            }
            String attributeNamespace = this._xmlStream.getAttributeNamespace(this._attIndex);
            if (attributeNamespace == null) {
                attributeNamespace = "";
            }
            return new QName(attributeNamespace, this._xmlStream.getAttributeLocalName(this._attIndex));
        }

        @Override // org.apache.xmlbeans.impl.common.PrefixResolver
        public String getNamespaceForPrefix(String str) {
            if ($assertionsDisabled || this._xmlStream.isStartElement()) {
                return this._xmlStream.getNamespaceURI(str);
            }
            throw new AssertionError("Not on Start Element.");
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getText() {
            if ($assertionsDisabled || this._xmlStream.isStartElement()) {
                return this._xmlStream.getAttributeValue(this._attIndex);
            }
            throw new AssertionError("Not on Start Element.");
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getXsiLoc() {
            throw new IllegalStateException();
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getXsiNil() {
            throw new IllegalStateException();
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getXsiNoLoc() {
            throw new IllegalStateException();
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getXsiType() {
            throw new IllegalStateException();
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public boolean textIsWhitespace() {
            throw new IllegalStateException();
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getText(int i10) {
            if ($assertionsDisabled || this._xmlStream.isStartElement()) {
                return XmlWhitespace.collapse(this._xmlStream.getAttributeValue(this._attIndex), i10);
            }
            throw new AssertionError("Not on Start Element.");
        }
    }

    public static class PackTextXmlStreamReader extends StreamReaderDelegate implements XMLStreamReader {
        static final /* synthetic */ boolean $assertionsDisabled;
        private StringBuffer _buffer;
        private boolean _hasBufferedText;
        private int _textEventType;

        static {
            if (ValidatingXMLStreamReader.class$org$apache$xmlbeans$impl$validator$ValidatingXMLStreamReader == null) {
                ValidatingXMLStreamReader.class$org$apache$xmlbeans$impl$validator$ValidatingXMLStreamReader = ValidatingXMLStreamReader.class$("org.apache.xmlbeans.impl.validator.ValidatingXMLStreamReader");
            }
            $assertionsDisabled = true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private PackTextXmlStreamReader() {
            this._buffer = new StringBuffer();
        }

        private void bufferText() throws XMLStreamException {
            if (super.hasText()) {
                this._buffer.append(super.getText());
            }
            this._hasBufferedText = true;
            while (hasNext()) {
                int next = super.next();
                if (next != 4) {
                    if (next == 5) {
                        continue;
                    } else if (next != 6 && next != 12) {
                        return;
                    }
                }
                if (super.hasText()) {
                    this._buffer.append(super.getText());
                }
            }
        }

        private void clearBuffer() {
            StringBuffer stringBuffer = this._buffer;
            stringBuffer.delete(0, stringBuffer.length());
            this._hasBufferedText = false;
        }

        @Override // javax.xml.stream.util.StreamReaderDelegate, javax.xml.stream.XMLStreamReader
        public int getEventType() {
            return this._hasBufferedText ? this._textEventType : super.getEventType();
        }

        @Override // javax.xml.stream.util.StreamReaderDelegate, javax.xml.stream.XMLStreamReader
        public String getText() {
            if ($assertionsDisabled || this._hasBufferedText) {
                return this._buffer.toString();
            }
            throw new AssertionError();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // javax.xml.stream.util.StreamReaderDelegate, javax.xml.stream.XMLStreamReader
        public char[] getTextCharacters() {
            if ($assertionsDisabled || this._hasBufferedText) {
                return this._buffer.toString().toCharArray();
            }
            throw new AssertionError();
        }

        @Override // javax.xml.stream.util.StreamReaderDelegate, javax.xml.stream.XMLStreamReader
        public int getTextLength() {
            if ($assertionsDisabled || this._hasBufferedText) {
                return this._buffer.length();
            }
            throw new AssertionError();
        }

        @Override // javax.xml.stream.util.StreamReaderDelegate, javax.xml.stream.XMLStreamReader
        public int getTextStart() {
            if ($assertionsDisabled || this._hasBufferedText) {
                return 0;
            }
            throw new AssertionError();
        }

        @Override // javax.xml.stream.util.StreamReaderDelegate, javax.xml.stream.XMLStreamReader
        public boolean hasText() {
            if (this._hasBufferedText) {
                return true;
            }
            return super.hasText();
        }

        public void init(XMLStreamReader xMLStreamReader) {
            setParent(xMLStreamReader);
            this._hasBufferedText = false;
            StringBuffer stringBuffer = this._buffer;
            stringBuffer.delete(0, stringBuffer.length());
        }

        @Override // javax.xml.stream.util.StreamReaderDelegate, javax.xml.stream.XMLStreamReader
        public boolean isWhiteSpace() {
            if ($assertionsDisabled || this._hasBufferedText) {
                return XmlWhitespace.isAllSpace(this._buffer);
            }
            throw new AssertionError();
        }

        @Override // javax.xml.stream.util.StreamReaderDelegate, javax.xml.stream.XMLStreamReader
        public int next() throws XMLStreamException {
            if (this._hasBufferedText) {
                clearBuffer();
                return super.getEventType();
            }
            int next = super.next();
            if (next == 4 || next == 12 || next == 6) {
                this._textEventType = next;
                bufferText();
            }
            return next;
        }

        @Override // javax.xml.stream.util.StreamReaderDelegate, javax.xml.stream.XMLStreamReader
        public int getTextCharacters(int i10, char[] cArr, int i11, int i12) {
            if (!$assertionsDisabled && !this._hasBufferedText) {
                throw new AssertionError();
            }
            this._buffer.getChars(i10, i10 + i12, cArr, i11);
            return i12;
        }
    }

    public static class ElementEventImpl implements ValidatorListener.Event {
        private static final int BUF_LENGTH = 1024;
        private char[] _buf;
        private int _length;
        private boolean _supportForGetTextCharacters;
        private XMLStreamReader _xmlStream;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private ElementEventImpl() {
            this._buf = new char[1024];
            this._supportForGetTextCharacters = true;
        }

        private void addTextToBuffer() {
            int textLength = this._xmlStream.getTextLength();
            ensureBufferLength(textLength);
            if (this._supportForGetTextCharacters) {
                try {
                    this._length = this._xmlStream.getTextCharacters(0, this._buf, this._length, textLength);
                } catch (Exception unused) {
                    this._supportForGetTextCharacters = false;
                }
            }
            if (this._supportForGetTextCharacters) {
                return;
            }
            System.arraycopy(this._xmlStream.getTextCharacters(), this._xmlStream.getTextStart(), this._buf, this._length, textLength);
            this._length += textLength;
        }

        private void ensureBufferLength(int i10) {
            int i11 = this._length;
            int i12 = i11 + i10;
            char[] cArr = this._buf;
            if (i12 > cArr.length) {
                char[] cArr2 = new char[i10 + i11];
                if (i11 > 0) {
                    System.arraycopy(cArr, 0, cArr2, 0, i11);
                }
                this._buf = cArr2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setXMLStreamReader(XMLStreamReader xMLStreamReader) {
            this._xmlStream = xMLStreamReader;
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public Location getLocation() {
            return this._xmlStream.getLocation();
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public XmlCursor getLocationAsCursor() {
            return null;
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public QName getName() {
            if (this._xmlStream.hasName()) {
                return new QName(this._xmlStream.getNamespaceURI(), this._xmlStream.getLocalName());
            }
            return null;
        }

        @Override // org.apache.xmlbeans.impl.common.PrefixResolver
        public String getNamespaceForPrefix(String str) {
            return this._xmlStream.getNamespaceURI(str);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getText() {
            this._length = 0;
            addTextToBuffer();
            return new String(this._buf, 0, this._length);
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getXsiLoc() {
            return this._xmlStream.getAttributeValue("http://www.w3.org/2001/XMLSchema-instance", "schemaLocation");
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getXsiNil() {
            return this._xmlStream.getAttributeValue("http://www.w3.org/2001/XMLSchema-instance", "nil");
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getXsiNoLoc() {
            return this._xmlStream.getAttributeValue("http://www.w3.org/2001/XMLSchema-instance", "noNamespaceSchemaLocation");
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getXsiType() {
            return this._xmlStream.getAttributeValue("http://www.w3.org/2001/XMLSchema-instance", "type");
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public boolean textIsWhitespace() {
            return this._xmlStream.isWhiteSpace();
        }

        @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
        public String getText(int i10) {
            return XmlWhitespace.collapse(this._xmlStream.getText(), i10);
        }
    }
}
