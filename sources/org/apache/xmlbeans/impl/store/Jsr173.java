package org.apache.xmlbeans.impl.store;

import A.C0542c0;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import javax.xml.namespace.NamespaceContext;
import javax.xml.namespace.QName;
import javax.xml.stream.Location;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.XmlDocumentProperties;
import org.apache.xmlbeans.XmlLineNumber;
import org.apache.xmlbeans.XmlOptions;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public class Jsr173 {
    static final /* synthetic */ boolean $assertionsDisabled;
    static /* synthetic */ Class class$org$apache$xmlbeans$XmlLineNumber;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$store$Jsr173;

    public static abstract class Jsr173GateWay {
        Locale _l;
        XMLStreamReaderBase _xs;

        public Jsr173GateWay(Locale locale, XMLStreamReaderBase xMLStreamReaderBase) {
            this._l = locale;
            this._xs = xMLStreamReaderBase;
        }
    }

    public static final class SyncedJsr173 extends Jsr173GateWay implements XMLStreamReader, Location, NamespaceContext {
        public SyncedJsr173(Locale locale, XMLStreamReaderBase xMLStreamReaderBase) {
            super(locale, xMLStreamReaderBase);
        }

        @Override // javax.xml.stream.XMLStreamReader
        public void close() throws XMLStreamException {
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        this._xs.close();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getAttributeCount() {
            int attributeCount;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        attributeCount = this._xs.getAttributeCount();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return attributeCount;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeLocalName(int i10) {
            String attributeLocalName;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        attributeLocalName = this._xs.getAttributeLocalName(i10);
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return attributeLocalName;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public QName getAttributeName(int i10) {
            QName attributeName;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        attributeName = this._xs.getAttributeName(i10);
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return attributeName;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeNamespace(int i10) {
            String attributeNamespace;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        attributeNamespace = this._xs.getAttributeNamespace(i10);
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return attributeNamespace;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributePrefix(int i10) {
            String attributePrefix;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        attributePrefix = this._xs.getAttributePrefix(i10);
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return attributePrefix;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeType(int i10) {
            String attributeType;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        attributeType = this._xs.getAttributeType(i10);
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return attributeType;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeValue(String str, String str2) {
            String attributeValue;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        attributeValue = this._xs.getAttributeValue(str, str2);
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return attributeValue;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getCharacterEncodingScheme() {
            String characterEncodingScheme;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        characterEncodingScheme = this._xs.getCharacterEncodingScheme();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return characterEncodingScheme;
        }

        @Override // javax.xml.stream.Location
        public int getCharacterOffset() {
            int characterOffset;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        characterOffset = this._xs.getCharacterOffset();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return characterOffset;
        }

        @Override // javax.xml.stream.Location
        public int getColumnNumber() {
            int columnNumber;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        columnNumber = this._xs.getColumnNumber();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return columnNumber;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getElementText() throws XMLStreamException {
            String elementText;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        elementText = this._xs.getElementText();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return elementText;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getEncoding() {
            String encoding;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        encoding = this._xs.getEncoding();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return encoding;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getEventType() {
            int eventType;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        eventType = this._xs.getEventType();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return eventType;
        }

        @Override // javax.xml.stream.Location
        public int getLineNumber() {
            int lineNumber;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        lineNumber = this._xs.getLineNumber();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return lineNumber;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getLocalName() {
            String localName;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        localName = this._xs.getLocalName();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return localName;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public Location getLocation() {
            Location location;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        location = this._xs.getLocation();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return location;
        }

        public String getLocationURI() {
            String locationURI;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        locationURI = this._xs.getLocationURI();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return locationURI;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public QName getName() {
            QName name;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        name = this._xs.getName();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return name;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public NamespaceContext getNamespaceContext() {
            return this;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getNamespaceCount() {
            int namespaceCount;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        namespaceCount = this._xs.getNamespaceCount();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return namespaceCount;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getNamespacePrefix(int i10) {
            String namespacePrefix;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        namespacePrefix = this._xs.getNamespacePrefix(i10);
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return namespacePrefix;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // javax.xml.stream.XMLStreamReader
        public String getNamespaceURI(String str) {
            String namespaceURI;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        namespaceURI = this._xs.getNamespaceURI(str);
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return namespaceURI;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getPIData() {
            String pIData;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        pIData = this._xs.getPIData();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return pIData;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getPITarget() {
            String pITarget;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        pITarget = this._xs.getPITarget();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return pITarget;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // javax.xml.stream.XMLStreamReader
        public String getPrefix() {
            String prefix;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        prefix = this._xs.getPrefix();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return prefix;
        }

        @Override // javax.xml.namespace.NamespaceContext
        public Iterator getPrefixes(String str) {
            Iterator prefixes;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        prefixes = this._xs.getPrefixes(str);
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return prefixes;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public Object getProperty(String str) {
            Object property;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        property = this._xs.getProperty(str);
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return property;
        }

        @Override // javax.xml.stream.Location
        public String getPublicId() {
            String publicId;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        publicId = this._xs.getPublicId();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return publicId;
        }

        @Override // javax.xml.stream.Location
        public String getSystemId() {
            String systemId;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        systemId = this._xs.getSystemId();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return systemId;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getText() {
            String text;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        text = this._xs.getText();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return text;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // javax.xml.stream.XMLStreamReader
        public char[] getTextCharacters() {
            char[] textCharacters;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        textCharacters = this._xs.getTextCharacters();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return textCharacters;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getTextLength() {
            int textLength;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        textLength = this._xs.getTextLength();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return textLength;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getTextStart() {
            int textStart;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        textStart = this._xs.getTextStart();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return textStart;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getVersion() {
            String version;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        version = this._xs.getVersion();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return version;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean hasName() {
            boolean zHasName;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        zHasName = this._xs.hasName();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return zHasName;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean hasNext() throws XMLStreamException {
            boolean zHasNext;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        zHasNext = this._xs.hasNext();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return zHasNext;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean hasText() {
            boolean zHasText;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        zHasText = this._xs.hasText();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return zHasText;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isAttributeSpecified(int i10) {
            boolean zIsAttributeSpecified;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        zIsAttributeSpecified = this._xs.isAttributeSpecified(i10);
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return zIsAttributeSpecified;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isCharacters() {
            boolean zIsCharacters;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        zIsCharacters = this._xs.isCharacters();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return zIsCharacters;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isEndElement() {
            boolean zIsEndElement;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        zIsEndElement = this._xs.isEndElement();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return zIsEndElement;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isStandalone() {
            boolean zIsStandalone;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        zIsStandalone = this._xs.isStandalone();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return zIsStandalone;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isStartElement() {
            boolean zIsStartElement;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        zIsStartElement = this._xs.isStartElement();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return zIsStartElement;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isWhiteSpace() {
            boolean zIsWhiteSpace;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        zIsWhiteSpace = this._xs.isWhiteSpace();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return zIsWhiteSpace;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int next() throws XMLStreamException {
            int next;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        next = this._xs.next();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return next;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int nextTag() throws XMLStreamException {
            int iNextTag;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        iNextTag = this._xs.nextTag();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return iNextTag;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public void require(int i10, String str, String str2) throws XMLStreamException {
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        this._xs.require(i10, str, str2);
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean standaloneSet() {
            boolean zStandaloneSet;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        zStandaloneSet = this._xs.standaloneSet();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return zStandaloneSet;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeValue(int i10) {
            String attributeValue;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        attributeValue = this._xs.getAttributeValue(i10);
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return attributeValue;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // javax.xml.stream.XMLStreamReader
        public String getNamespaceURI(int i10) {
            String namespaceURI;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        namespaceURI = this._xs.getNamespaceURI(i10);
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return namespaceURI;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // javax.xml.namespace.NamespaceContext
        public String getPrefix(String str) {
            String prefix;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        prefix = this._xs.getPrefix(str);
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return prefix;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // javax.xml.stream.XMLStreamReader
        public int getTextCharacters(int i10, char[] cArr, int i11, int i12) throws XMLStreamException {
            int textCharacters;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        textCharacters = this._xs.getTextCharacters(i10, cArr, i11, i12);
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return textCharacters;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getNamespaceURI() {
            String namespaceURI;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        namespaceURI = this._xs.getNamespaceURI();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return namespaceURI;
        }
    }

    public static final class UnsyncedJsr173 extends Jsr173GateWay implements XMLStreamReader, Location, NamespaceContext {
        public UnsyncedJsr173(Locale locale, XMLStreamReaderBase xMLStreamReaderBase) {
            super(locale, xMLStreamReaderBase);
        }

        @Override // javax.xml.stream.XMLStreamReader
        public void close() throws XMLStreamException {
            try {
                this._l.enter();
                this._xs.close();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getAttributeCount() {
            try {
                this._l.enter();
                return this._xs.getAttributeCount();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeLocalName(int i10) {
            try {
                this._l.enter();
                return this._xs.getAttributeLocalName(i10);
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public QName getAttributeName(int i10) {
            try {
                this._l.enter();
                return this._xs.getAttributeName(i10);
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeNamespace(int i10) {
            try {
                this._l.enter();
                return this._xs.getAttributeNamespace(i10);
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributePrefix(int i10) {
            try {
                this._l.enter();
                return this._xs.getAttributePrefix(i10);
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeType(int i10) {
            try {
                this._l.enter();
                return this._xs.getAttributeType(i10);
            } finally {
                this._l.exit();
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeValue(String str, String str2) {
            try {
                this._l.enter();
                return this._xs.getAttributeValue(str, str2);
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getCharacterEncodingScheme() {
            try {
                this._l.enter();
                return this._xs.getCharacterEncodingScheme();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.Location
        public int getCharacterOffset() {
            try {
                this._l.enter();
                return this._xs.getCharacterOffset();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.Location
        public int getColumnNumber() {
            try {
                this._l.enter();
                return this._xs.getColumnNumber();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getElementText() throws XMLStreamException {
            try {
                this._l.enter();
                return this._xs.getElementText();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getEncoding() {
            try {
                this._l.enter();
                return this._xs.getEncoding();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getEventType() {
            try {
                this._l.enter();
                return this._xs.getEventType();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.Location
        public int getLineNumber() {
            int lineNumber;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        lineNumber = this._xs.getLineNumber();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return lineNumber;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getLocalName() {
            try {
                this._l.enter();
                return this._xs.getLocalName();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public Location getLocation() {
            try {
                this._l.enter();
                return this._xs.getLocation();
            } finally {
                this._l.exit();
            }
        }

        public String getLocationURI() {
            String locationURI;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        locationURI = this._xs.getLocationURI();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return locationURI;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public QName getName() {
            try {
                this._l.enter();
                return this._xs.getName();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public NamespaceContext getNamespaceContext() {
            return this;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getNamespaceCount() {
            try {
                this._l.enter();
                return this._xs.getNamespaceCount();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getNamespacePrefix(int i10) {
            try {
                this._l.enter();
                return this._xs.getNamespacePrefix(i10);
            } finally {
                this._l.exit();
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // javax.xml.stream.XMLStreamReader
        public String getNamespaceURI(String str) {
            try {
                this._l.enter();
                return this._xs.getNamespaceURI(str);
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getPIData() {
            try {
                this._l.enter();
                return this._xs.getPIData();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getPITarget() {
            try {
                this._l.enter();
                return this._xs.getPITarget();
            } finally {
                this._l.exit();
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // javax.xml.stream.XMLStreamReader
        public String getPrefix() {
            try {
                this._l.enter();
                return this._xs.getPrefix();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.namespace.NamespaceContext
        public Iterator getPrefixes(String str) {
            try {
                this._l.enter();
                return this._xs.getPrefixes(str);
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public Object getProperty(String str) {
            try {
                this._l.enter();
                return this._xs.getProperty(str);
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.Location
        public String getPublicId() {
            String publicId;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        publicId = this._xs.getPublicId();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return publicId;
        }

        @Override // javax.xml.stream.Location
        public String getSystemId() {
            String systemId;
            synchronized (this._l) {
                try {
                    this._l.enter();
                    try {
                        systemId = this._xs.getSystemId();
                    } finally {
                        this._l.exit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return systemId;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getText() {
            try {
                this._l.enter();
                return this._xs.getText();
            } finally {
                this._l.exit();
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // javax.xml.stream.XMLStreamReader
        public char[] getTextCharacters() {
            try {
                this._l.enter();
                return this._xs.getTextCharacters();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getTextLength() {
            try {
                this._l.enter();
                return this._xs.getTextLength();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getTextStart() {
            try {
                this._l.enter();
                return this._xs.getTextStart();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getVersion() {
            try {
                this._l.enter();
                return this._xs.getVersion();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean hasName() {
            try {
                this._l.enter();
                return this._xs.hasName();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean hasNext() throws XMLStreamException {
            try {
                this._l.enter();
                return this._xs.hasNext();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean hasText() {
            try {
                this._l.enter();
                return this._xs.hasText();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isAttributeSpecified(int i10) {
            try {
                this._l.enter();
                return this._xs.isAttributeSpecified(i10);
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isCharacters() {
            try {
                this._l.enter();
                return this._xs.isCharacters();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isEndElement() {
            try {
                this._l.enter();
                return this._xs.isEndElement();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isStandalone() {
            try {
                this._l.enter();
                return this._xs.isStandalone();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isStartElement() {
            try {
                this._l.enter();
                return this._xs.isStartElement();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isWhiteSpace() {
            try {
                this._l.enter();
                return this._xs.isWhiteSpace();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int next() throws XMLStreamException {
            try {
                this._l.enter();
                return this._xs.next();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int nextTag() throws XMLStreamException {
            try {
                this._l.enter();
                return this._xs.nextTag();
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public void require(int i10, String str, String str2) throws XMLStreamException {
            try {
                this._l.enter();
                this._xs.require(i10, str, str2);
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean standaloneSet() {
            try {
                this._l.enter();
                return this._xs.standaloneSet();
            } finally {
                this._l.exit();
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeValue(int i10) {
            try {
                this._l.enter();
                return this._xs.getAttributeValue(i10);
            } finally {
                this._l.exit();
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // javax.xml.stream.XMLStreamReader
        public String getNamespaceURI(int i10) {
            try {
                this._l.enter();
                return this._xs.getNamespaceURI(i10);
            } finally {
                this._l.exit();
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // javax.xml.namespace.NamespaceContext
        public String getPrefix(String str) {
            try {
                this._l.enter();
                return this._xs.getPrefix(str);
            } finally {
                this._l.exit();
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // javax.xml.stream.XMLStreamReader
        public int getTextCharacters(int i10, char[] cArr, int i11, int i12) throws XMLStreamException {
            try {
                this._l.enter();
                return this._xs.getTextCharacters(i10, cArr, i11, i12);
            } finally {
                this._l.exit();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getNamespaceURI() {
            try {
                this._l.enter();
                return this._xs.getNamespaceURI();
            } finally {
                this._l.exit();
            }
        }
    }

    public static abstract class XMLStreamReaderBase implements XMLStreamReader, NamespaceContext, Location {
        private Locale _locale;
        String _uri;
        private long _version;
        int _line = -1;
        int _column = -1;
        int _offset = -1;

        public XMLStreamReaderBase(Cur cur) {
            Locale locale = cur._locale;
            this._locale = locale;
            this._version = locale.version();
        }

        public final void checkChanged() {
            if (this._version != this._locale.version()) {
                throw new ConcurrentModificationException("Document changed while streaming");
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public void close() throws XMLStreamException {
            checkChanged();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getCharacterEncodingScheme() throws Throwable {
            checkChanged();
            XmlDocumentProperties docProps = Locale.getDocProps(getStreamCur(), false);
            if (docProps == null) {
                return null;
            }
            return docProps.getEncoding();
        }

        @Override // javax.xml.stream.Location
        public int getCharacterOffset() {
            return this._offset;
        }

        @Override // javax.xml.stream.Location
        public int getColumnNumber() {
            return this._column;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getEncoding() {
            return null;
        }

        @Override // javax.xml.stream.Location
        public int getLineNumber() {
            return this._line;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public Location getLocation() throws Throwable {
            checkChanged();
            Cur streamCur = getStreamCur();
            Class clsClass$ = Jsr173.class$org$apache$xmlbeans$XmlLineNumber;
            if (clsClass$ == null) {
                clsClass$ = Jsr173.class$("org.apache.xmlbeans.XmlLineNumber");
                Jsr173.class$org$apache$xmlbeans$XmlLineNumber = clsClass$;
            }
            XmlLineNumber xmlLineNumber = (XmlLineNumber) streamCur.getBookmark(clsClass$);
            this._uri = null;
            if (xmlLineNumber != null) {
                this._line = xmlLineNumber.getLine();
                this._column = xmlLineNumber.getColumn();
                this._offset = xmlLineNumber.getOffset();
            } else {
                this._line = -1;
                this._column = -1;
                this._offset = -1;
            }
            return this;
        }

        public String getLocationURI() {
            return this._uri;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public NamespaceContext getNamespaceContext() {
            throw new RuntimeException("This version of getNamespaceContext should not be called");
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getNamespaceURI(String str) {
            checkChanged();
            Cur streamCur = getStreamCur();
            streamCur.push();
            if (!streamCur.isContainer()) {
                streamCur.toParent();
            }
            String strNamespaceForPrefix = streamCur.namespaceForPrefix(str, true);
            streamCur.pop();
            return strNamespaceForPrefix;
        }

        @Override // javax.xml.namespace.NamespaceContext
        public String getPrefix(String str) {
            checkChanged();
            Cur streamCur = getStreamCur();
            streamCur.push();
            if (!streamCur.isContainer()) {
                streamCur.toParent();
            }
            String strPrefixForNamespace = streamCur.prefixForNamespace(str, null, false);
            streamCur.pop();
            return strPrefixForNamespace;
        }

        @Override // javax.xml.namespace.NamespaceContext
        public Iterator getPrefixes(String str) {
            checkChanged();
            HashMap map = new HashMap();
            map.put(str, getPrefix(str));
            return map.values().iterator();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public Object getProperty(String str) {
            checkChanged();
            if (str != null) {
                return null;
            }
            throw new IllegalArgumentException("Property name is null");
        }

        @Override // javax.xml.stream.Location
        public String getPublicId() {
            return null;
        }

        public abstract Cur getStreamCur();

        @Override // javax.xml.stream.Location
        public String getSystemId() {
            return null;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getVersion() throws Throwable {
            checkChanged();
            XmlDocumentProperties docProps = Locale.getDocProps(getStreamCur(), false);
            if (docProps == null) {
                return null;
            }
            return docProps.getVersion();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isStandalone() throws Throwable {
            checkChanged();
            XmlDocumentProperties docProps = Locale.getDocProps(getStreamCur(), false);
            if (docProps == null) {
                return false;
            }
            return docProps.getStandalone();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isWhiteSpace() {
            checkChanged();
            String text = getText();
            return this._locale.getCharUtil().isWhiteSpace(text, 0, text.length());
        }

        @Override // javax.xml.stream.XMLStreamReader
        public void require(int i10, String str, String str2) throws XMLStreamException {
            checkChanged();
            if (i10 != getEventType()) {
                throw new XMLStreamException();
            }
            if (str != null && !getNamespaceURI().equals(str)) {
                throw new XMLStreamException();
            }
            if (str2 != null && !getLocalName().equals(str2)) {
                throw new XMLStreamException();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean standaloneSet() {
            checkChanged();
            return false;
        }
    }

    public static final class XMLStreamReaderForString extends XMLStreamReaderBase {
        private int _cch;
        private Cur _cur;
        private int _off;
        private Object _src;

        public XMLStreamReaderForString(Cur cur, Object obj, int i10, int i11) {
            super(cur);
            this._src = obj;
            this._off = i10;
            this._cch = i11;
            this._cur = cur;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getAttributeCount() {
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeLocalName(int i10) {
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public QName getAttributeName(int i10) {
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeNamespace(int i10) {
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributePrefix(int i10) {
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeType(int i10) {
            throw new IllegalStateException();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeValue(int i10) {
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getElementText() {
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getEventType() {
            checkChanged();
            return 4;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getLocalName() {
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public QName getName() {
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getNamespaceCount() {
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getNamespacePrefix(int i10) {
            throw new IllegalStateException();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // javax.xml.stream.XMLStreamReader
        public String getNamespaceURI(int i10) {
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getPIData() {
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getPITarget() {
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getPrefix() {
            throw new IllegalStateException();
        }

        @Override // org.apache.xmlbeans.impl.store.Jsr173.XMLStreamReaderBase, javax.xml.stream.Location
        public String getPublicId() {
            throw new IllegalStateException();
        }

        @Override // org.apache.xmlbeans.impl.store.Jsr173.XMLStreamReaderBase
        public Cur getStreamCur() {
            return this._cur;
        }

        @Override // org.apache.xmlbeans.impl.store.Jsr173.XMLStreamReaderBase, javax.xml.stream.Location
        public String getSystemId() {
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getText() {
            checkChanged();
            return CharUtil.getString(this._src, this._off, this._cch);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // javax.xml.stream.XMLStreamReader
        public char[] getTextCharacters() {
            checkChanged();
            int i10 = this._cch;
            char[] cArr = new char[i10];
            CharUtil.getChars(cArr, 0, this._src, this._off, i10);
            return cArr;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getTextLength() {
            checkChanged();
            return this._cch;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getTextStart() {
            checkChanged();
            return this._off;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean hasName() {
            checkChanged();
            return false;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean hasNext() {
            checkChanged();
            return false;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean hasText() {
            checkChanged();
            return true;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isAttributeSpecified(int i10) {
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isCharacters() {
            checkChanged();
            return true;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isEndElement() {
            checkChanged();
            return false;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isStartElement() {
            checkChanged();
            return false;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int next() {
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int nextTag() {
            throw new IllegalStateException();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeValue(String str, String str2) {
            throw new IllegalStateException();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // javax.xml.stream.XMLStreamReader
        public String getNamespaceURI() {
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getTextCharacters(int i10, char[] cArr, int i11, int i12) {
            checkChanged();
            if (i12 >= 0) {
                int i13 = this._cch;
                if (i10 <= i13) {
                    if (i10 + i12 > i13) {
                        i12 = i13 - i10;
                    }
                    CharUtil.getChars(cArr, i11, this._src, this._off + i10, i12);
                    return i12;
                }
                throw new IndexOutOfBoundsException();
            }
            throw new IndexOutOfBoundsException();
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$store$Jsr173 == null) {
            class$org$apache$xmlbeans$impl$store$Jsr173 = class$("org.apache.xmlbeans.impl.store.Jsr173");
        }
        $assertionsDisabled = true;
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static XMLStreamReader newXmlStreamReader(Cur cur, Object obj, int i10, int i11) {
        XMLStreamReaderForString xMLStreamReaderForString = new XMLStreamReaderForString(cur, obj, i10, i11);
        return cur._locale.noSync() ? new UnsyncedJsr173(cur._locale, xMLStreamReaderForString) : new SyncedJsr173(cur._locale, xMLStreamReaderForString);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: javax.xml.stream.XMLStreamReader */
    /* JADX WARN: Multi-variable type inference failed */
    public static Node nodeFromStream(XMLStreamReader xMLStreamReader) {
        Node nodeNodeFromStreamImpl;
        if (!(xMLStreamReader instanceof Jsr173GateWay)) {
            return null;
        }
        Jsr173GateWay jsr173GateWay = (Jsr173GateWay) xMLStreamReader;
        Locale locale = jsr173GateWay._l;
        if (locale.noSync()) {
            locale.enter();
            try {
                return nodeFromStreamImpl(jsr173GateWay);
            } finally {
            }
        }
        synchronized (locale) {
            try {
                locale.enter();
                try {
                    nodeNodeFromStreamImpl = nodeFromStreamImpl(jsr173GateWay);
                } finally {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return nodeNodeFromStreamImpl;
    }

    public static Node nodeFromStreamImpl(Jsr173GateWay jsr173GateWay) {
        Cur streamCur = jsr173GateWay._xs.getStreamCur();
        if (streamCur.isNode()) {
            return (Node) streamCur.getDom();
        }
        return null;
    }

    public static final class XMLStreamReaderForNode extends XMLStreamReaderBase {
        static final /* synthetic */ boolean $assertionsDisabled;
        private int _cchChars;
        private int _cchSrc;
        private char[] _chars;
        private Cur _cur;
        private boolean _done;
        private Cur _end;
        private int _offChars;
        private int _offSrc;
        private Object _src;
        private boolean _srcFetched;
        private boolean _textFetched;
        private boolean _wholeDoc;

        static {
            if (Jsr173.class$org$apache$xmlbeans$impl$store$Jsr173 == null) {
                Jsr173.class$org$apache$xmlbeans$impl$store$Jsr173 = Jsr173.class$("org.apache.xmlbeans.impl.store.Jsr173");
            }
            $assertionsDisabled = true;
        }

        public XMLStreamReaderForNode(Cur cur, boolean z4) {
            super(cur);
            boolean z7 = $assertionsDisabled;
            if (!z7 && !cur.isContainer() && !cur.isComment() && !cur.isProcinst() && !cur.isAttr()) {
                throw new AssertionError();
            }
            if (!z4) {
                this._cur = cur.weakCur(this);
                if (cur.isRoot()) {
                    this._wholeDoc = true;
                } else {
                    this._end = cur.weakCur(this);
                    if (!cur.isAttr()) {
                        this._end.skip();
                    } else if (!this._end.toNextAttr()) {
                        this._end.toParent();
                        this._end.next();
                    }
                }
            } else {
                if (!z7 && !cur.isContainer()) {
                    throw new AssertionError();
                }
                Cur curWeakCur = cur.weakCur(this);
                this._cur = curWeakCur;
                if (!curWeakCur.toFirstAttr()) {
                    this._cur.next();
                }
                Cur curWeakCur2 = cur.weakCur(this);
                this._end = curWeakCur2;
                curWeakCur2.toEnd();
            }
            if (!this._wholeDoc) {
                this._cur.push();
                try {
                    next();
                    this._cur.pop();
                } catch (XMLStreamException e) {
                    throw new RuntimeException(e.getMessage(), e);
                }
            }
            if (!z7 && !this._wholeDoc && this._cur.isSamePos(this._end)) {
                throw new AssertionError();
            }
        }

        private void ensureCharBufLen(int i10) {
            char[] cArr = this._chars;
            if (cArr == null || cArr.length < i10) {
                int i11 = 256;
                while (i11 < i10) {
                    i11 *= 2;
                }
                this._chars = new char[i11];
            }
        }

        private void fetchChars() {
            Cur curTempCur;
            if (this._textFetched) {
                return;
            }
            int iKind = this._cur.kind();
            if (iKind == 4) {
                curTempCur = this._cur.tempCur();
                curTempCur.next();
            } else {
                if (iKind != 0) {
                    throw new IllegalStateException();
                }
                curTempCur = this._cur;
            }
            Object chars = curTempCur.getChars(-1);
            ensureCharBufLen(curTempCur._cchSrc);
            char[] cArr = this._chars;
            this._offChars = 0;
            int i10 = curTempCur._offSrc;
            int i11 = curTempCur._cchSrc;
            this._cchChars = i11;
            CharUtil.getChars(cArr, 0, chars, i10, i11);
            if (curTempCur != this._cur) {
                curTempCur.release();
            }
            this._textFetched = true;
        }

        private static boolean matchAttr(Cur cur, String str, String str2) {
            if (!$assertionsDisabled && !cur.isNormalAttr()) {
                throw new AssertionError();
            }
            QName name = cur.getName();
            return name.getLocalPart().equals(str2) && (str == null || name.getNamespaceURI().equals(str));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private static Cur toAttr(Cur cur, String str, String str2) {
            boolean zMatchAttr;
            if (str == null || str2 == null || str2.length() == 0) {
                throw new IllegalArgumentException();
            }
            Cur curTempCur = cur.tempCur();
            if (cur.isElem()) {
                if (curTempCur.toFirstAttr()) {
                    do {
                        if (curTempCur.isNormalAttr() && matchAttr(curTempCur, str, str2)) {
                            zMatchAttr = true;
                            break;
                        }
                    } while (curTempCur.toNextSibling());
                    zMatchAttr = false;
                } else {
                    zMatchAttr = false;
                }
            } else {
                if (!cur.isNormalAttr()) {
                    throw new IllegalStateException();
                }
                zMatchAttr = matchAttr(cur, str, str2);
            }
            if (zMatchAttr) {
                return curTempCur;
            }
            curTempCur.release();
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
        
            if (r4 == 0) goto L23;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static Cur toXmlns(Cur cur, int i10) {
            if (i10 < 0) {
                throw new IndexOutOfBoundsException("Namespace index is negative");
            }
            Cur curTempCur = cur.tempCur();
            if (cur.isElem() || cur.kind() == -2) {
                if (cur.kind() == -2) {
                    curTempCur.toParent();
                }
                if (curTempCur.toFirstAttr()) {
                    do {
                        if (curTempCur.isXmlns()) {
                            int i11 = i10 - 1;
                            if (i10 == 0) {
                                return curTempCur;
                            }
                            i10 = i11;
                        }
                    } while (curTempCur.toNextSibling());
                }
                curTempCur.release();
                throw new IndexOutOfBoundsException("Namespace index is too large");
            }
            if (!cur.isXmlns()) {
                throw new IllegalStateException();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getAttributeCount() {
            if (!this._cur.isElem()) {
                if (this._cur.isNormalAttr()) {
                    return 1;
                }
                throw new IllegalStateException();
            }
            Cur curTempCur = this._cur.tempCur();
            int i10 = 0;
            if (curTempCur.toFirstAttr()) {
                do {
                    if (curTempCur.isNormalAttr()) {
                        i10++;
                    }
                } while (curTempCur.toNextSibling());
            }
            curTempCur.release();
            return i10;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeLocalName(int i10) {
            return getAttributeName(i10).getLocalPart();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public QName getAttributeName(int i10) {
            Cur attr = toAttr(this._cur, i10);
            QName name = attr.getName();
            attr.release();
            return name;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeNamespace(int i10) {
            return getAttributeName(i10).getNamespaceURI();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributePrefix(int i10) {
            return getAttributeName(i10).getPrefix();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeType(int i10) {
            toAttr(this._cur, i10).release();
            return "CDATA";
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeValue(String str, String str2) {
            Cur attr = toAttr(this._cur, str, str2);
            if (attr == null) {
                return null;
            }
            String valueAsString = attr.getValueAsString();
            attr.release();
            return valueAsString;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getElementText() throws XMLStreamException {
            checkChanged();
            if (!isStartElement()) {
                throw new IllegalStateException();
            }
            StringBuffer stringBuffer = new StringBuffer();
            while (hasNext()) {
                int next = next();
                if (next == 2) {
                    return stringBuffer.toString();
                }
                if (next == 1) {
                    throw new XMLStreamException();
                }
                if (next != 5 && next != 3) {
                    stringBuffer.append(getText());
                }
            }
            throw new XMLStreamException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getEventType() {
            switch (this._cur.kind()) {
                case -2:
                    return 2;
                case -1:
                    return 8;
                case 0:
                    return 4;
                case 1:
                    return 7;
                case 2:
                    return 1;
                case 3:
                    return this._cur.isXmlns() ? 13 : 10;
                case 4:
                    return 5;
                case 5:
                    return 3;
                default:
                    throw new IllegalStateException();
            }
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getLocalName() {
            return getName().getLocalPart();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public QName getName() {
            if (hasName()) {
                return this._cur.getName();
            }
            throw new IllegalStateException();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getNamespaceCount() {
            if (!this._cur.isElem() && this._cur.kind() != -2) {
                if (this._cur.isXmlns()) {
                    return 1;
                }
                throw new IllegalStateException();
            }
            Cur curTempCur = this._cur.tempCur();
            if (this._cur.kind() == -2) {
                curTempCur.toParent();
            }
            int i10 = 0;
            if (curTempCur.toFirstAttr()) {
                do {
                    if (curTempCur.isXmlns()) {
                        i10++;
                    }
                } while (curTempCur.toNextSibling());
            }
            int i11 = i10;
            curTempCur.release();
            return i11;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getNamespacePrefix(int i10) {
            Cur xmlns = toXmlns(this._cur, i10);
            String xmlnsPrefix = xmlns.getXmlnsPrefix();
            xmlns.release();
            return xmlnsPrefix;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // javax.xml.stream.XMLStreamReader
        public String getNamespaceURI(int i10) {
            Cur xmlns = toXmlns(this._cur, i10);
            String xmlnsUri = xmlns.getXmlnsUri();
            xmlns.release();
            return xmlnsUri;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getPIData() {
            if (this._cur.kind() == 5) {
                return this._cur.getValueAsString();
            }
            return null;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getPITarget() {
            if (this._cur.kind() == 5) {
                return this._cur.getName().getLocalPart();
            }
            return null;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getPrefix() {
            return getName().getPrefix();
        }

        @Override // org.apache.xmlbeans.impl.store.Jsr173.XMLStreamReaderBase
        public Cur getStreamCur() {
            return this._cur;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getText() {
            checkChanged();
            int iKind = this._cur.kind();
            if (iKind == 4) {
                return this._cur.getValueAsString();
            }
            if (iKind == 0) {
                return this._cur.getCharsAsString(-1);
            }
            throw new IllegalStateException();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // javax.xml.stream.XMLStreamReader
        public char[] getTextCharacters() {
            checkChanged();
            fetchChars();
            return this._chars;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getTextLength() {
            checkChanged();
            fetchChars();
            return this._cchChars;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getTextStart() {
            checkChanged();
            fetchChars();
            return this._offChars;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean hasName() {
            int iKind = this._cur.kind();
            return iKind == 2 || iKind == -2;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean hasNext() throws XMLStreamException {
            checkChanged();
            return !this._done;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean hasText() {
            int iKind = this._cur.kind();
            return iKind == 4 || iKind == 0;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isAttributeSpecified(int i10) {
            toAttr(this._cur, i10).release();
            return false;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isCharacters() {
            return getEventType() == 4;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isEndElement() {
            return getEventType() == 2;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public boolean isStartElement() {
            return getEventType() == 1;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int next() throws XMLStreamException {
            checkChanged();
            if (!hasNext()) {
                throw new IllegalStateException("No next event in stream");
            }
            int iKind = this._cur.kind();
            boolean zIsSamePos = true;
            if (iKind != -1) {
                if (iKind == 3) {
                    if (!this._cur.toNextAttr()) {
                        this._cur.toParent();
                        this._cur.next();
                    }
                } else if (iKind == 4 || iKind == 5) {
                    this._cur.skip();
                } else if (iKind != 1 || !this._cur.toFirstAttr()) {
                    this._cur.next();
                }
                if (!$assertionsDisabled && !this._wholeDoc && this._end == null) {
                    throw new AssertionError();
                }
                if (!this._wholeDoc) {
                    zIsSamePos = this._cur.isSamePos(this._end);
                } else if (this._cur.kind() != -1) {
                    zIsSamePos = false;
                }
                this._done = zIsSamePos;
            } else {
                if (!$assertionsDisabled && !this._wholeDoc) {
                    throw new AssertionError();
                }
                this._done = true;
            }
            this._textFetched = false;
            this._srcFetched = false;
            return getEventType();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int nextTag() throws XMLStreamException {
            checkChanged();
            while (!isStartElement() && !isEndElement()) {
                if (!isWhiteSpace()) {
                    throw new XMLStreamException();
                }
                if (!hasNext()) {
                    throw new XMLStreamException();
                }
                next();
            }
            return getEventType();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getAttributeValue(int i10) {
            Cur attr = toAttr(this._cur, i10);
            if (attr == null) {
                return null;
            }
            String valueAsString = attr.getValueAsString();
            attr.release();
            return valueAsString;
        }

        @Override // javax.xml.stream.XMLStreamReader
        public String getNamespaceURI() {
            return getName().getNamespaceURI();
        }

        @Override // javax.xml.stream.XMLStreamReader
        public int getTextCharacters(int i10, char[] cArr, int i11, int i12) throws XMLStreamException {
            Cur curTempCur;
            if (i12 >= 0) {
                if (i11 >= 0 && i11 < cArr.length) {
                    if (i11 + i12 <= cArr.length) {
                        if (!this._srcFetched) {
                            int iKind = this._cur.kind();
                            if (iKind == 4) {
                                curTempCur = this._cur.tempCur();
                                curTempCur.next();
                            } else if (iKind == 0) {
                                curTempCur = this._cur;
                            } else {
                                throw new IllegalStateException();
                            }
                            this._src = curTempCur.getChars(-1);
                            this._offSrc = curTempCur._offSrc;
                            this._cchSrc = curTempCur._cchSrc;
                            if (curTempCur != this._cur) {
                                curTempCur.release();
                            }
                            this._srcFetched = true;
                        }
                        int i13 = this._cchSrc;
                        if (i10 <= i13) {
                            if (i10 + i12 > i13) {
                                i12 = i13 - i10;
                            }
                            CharUtil.getChars(cArr, i11, this._src, this._offSrc, i12);
                            return i12;
                        }
                        throw new IndexOutOfBoundsException();
                    }
                    throw new IndexOutOfBoundsException();
                }
                throw new IndexOutOfBoundsException();
            }
            throw new IndexOutOfBoundsException();
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x002b, code lost:
        
            if (r3 == 0) goto L19;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static Cur toAttr(Cur cur, int i10) {
            if (i10 >= 0) {
                Cur curTempCur = cur.tempCur();
                if (cur.isElem()) {
                    if (curTempCur.toFirstAttr()) {
                        do {
                            if (curTempCur.isNormalAttr()) {
                                int i11 = i10 - 1;
                                if (i10 == 0) {
                                    return curTempCur;
                                }
                                i10 = i11;
                            }
                        } while (curTempCur.toNextSibling());
                    }
                    curTempCur.release();
                    throw new IndexOutOfBoundsException("Attribute index is too large");
                }
                if (!cur.isNormalAttr()) {
                    throw new IllegalStateException();
                }
            } else {
                throw new IndexOutOfBoundsException("Attribute index is negative");
            }
        }
    }

    public static XMLStreamReader newXmlStreamReader(Cur cur, XmlOptions xmlOptions) {
        XMLStreamReaderBase xMLStreamReaderForString;
        XmlOptions xmlOptionsMaskNull = XmlOptions.maskNull(xmlOptions);
        boolean z4 = xmlOptionsMaskNull.hasOption(XmlOptions.SAVE_INNER) && !xmlOptionsMaskNull.hasOption(XmlOptions.SAVE_OUTER);
        int iKind = cur.kind();
        if (iKind == 0 || iKind < 0) {
            xMLStreamReaderForString = new XMLStreamReaderForString(cur, cur.getChars(-1), cur._offSrc, cur._cchSrc);
        } else if (z4) {
            if (!cur.hasAttrs() && !cur.hasChildren()) {
                xMLStreamReaderForString = new XMLStreamReaderForString(cur, cur.getFirstChars(), cur._offSrc, cur._cchSrc);
            } else {
                if (!$assertionsDisabled && !cur.isContainer()) {
                    throw new AssertionError();
                }
                xMLStreamReaderForString = new XMLStreamReaderForNode(cur, true);
            }
        } else {
            xMLStreamReaderForString = new XMLStreamReaderForNode(cur, false);
        }
        if (cur._locale.noSync()) {
            return new UnsyncedJsr173(cur._locale, xMLStreamReaderForString);
        }
        return new SyncedJsr173(cur._locale, xMLStreamReaderForString);
    }
}
