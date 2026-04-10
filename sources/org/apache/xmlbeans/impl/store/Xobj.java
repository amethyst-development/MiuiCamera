package org.apache.xmlbeans.impl.store;

import A.C0542c0;
import A.C0594m2;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.onetrack.util.a;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.xml.namespace.QName;
import javax.xml.transform.Source;
import org.apache.xmlbeans.QNameSet;
import org.apache.xmlbeans.SchemaField;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SchemaTypeLoader;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.common.ValidatorListener;
import org.apache.xmlbeans.impl.common.XmlLocale;
import org.apache.xmlbeans.impl.soap.Detail;
import org.apache.xmlbeans.impl.soap.DetailEntry;
import org.apache.xmlbeans.impl.soap.Name;
import org.apache.xmlbeans.impl.soap.SOAPBody;
import org.apache.xmlbeans.impl.soap.SOAPBodyElement;
import org.apache.xmlbeans.impl.soap.SOAPElement;
import org.apache.xmlbeans.impl.soap.SOAPEnvelope;
import org.apache.xmlbeans.impl.soap.SOAPException;
import org.apache.xmlbeans.impl.soap.SOAPFault;
import org.apache.xmlbeans.impl.soap.SOAPFaultElement;
import org.apache.xmlbeans.impl.soap.SOAPHeader;
import org.apache.xmlbeans.impl.soap.SOAPHeaderElement;
import org.apache.xmlbeans.impl.soap.SOAPPart;
import org.apache.xmlbeans.impl.store.DomImpl;
import org.apache.xmlbeans.impl.store.Locale;
import org.apache.xmlbeans.impl.values.TypeStore;
import org.apache.xmlbeans.impl.values.TypeStoreUser;
import org.apache.xmlbeans.impl.values.TypeStoreUserFactory;
import org.apache.xmlbeans.impl.values.TypeStoreVisitor;
import org.w3c.dom.Attr;
import org.w3c.dom.CDATASection;
import org.w3c.dom.Comment;
import org.w3c.dom.DOMConfiguration;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentFragment;
import org.w3c.dom.DocumentType;
import org.w3c.dom.Element;
import org.w3c.dom.EntityReference;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.Text;
import org.w3c.dom.TypeInfo;
import org.w3c.dom.UserDataHandler;

/* JADX INFO: loaded from: classes7.dex */
abstract class Xobj implements TypeStore {
    static final /* synthetic */ boolean $assertionsDisabled;
    static final int ATTR = 3;
    static final int COMMENT = 4;
    static final int ELEM = 2;
    static final int END_POS = -1;
    static final int INHIBIT_DISCONNECT = 1024;
    static final int NO_POS = -2;
    static final int PROCINST = 5;
    static final int ROOT = 1;
    static final int STABLE_USER = 512;
    static final int TEXT = 0;
    static final int VACANT = 256;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$store$Xobj;
    int _bits;
    Bookmark _bookmarks;
    int _cchAfter;
    int _cchValue;
    DomImpl.CharNode _charNodesAfter;
    DomImpl.CharNode _charNodesValue;
    Cur _embedded;
    Xobj _firstChild;
    Xobj _lastChild;
    Locale _locale;
    QName _name;
    Xobj _nextSibling;
    int _offAfter;
    int _offValue;
    Xobj _parent;
    Xobj _prevSibling;
    Object _srcAfter;
    Object _srcValue;
    TypeStoreUser _user;

    public static class AttrIdXobj extends AttrXobj {
        public AttrIdXobj(Locale locale, QName qName) {
            super(locale, qName);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.AttrXobj
        public boolean isId() {
            return true;
        }
    }

    public static class AttrXobj extends NamedNodeXobj implements Attr {
        public AttrXobj(Locale locale, QName qName) {
            super(locale, 3, 2);
            this._name = qName;
        }

        @Override // org.w3c.dom.Attr
        public String getName() {
            return DomImpl._node_getNodeName(this);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.NodeXobj, org.w3c.dom.Node
        public Node getNextSibling() {
            return null;
        }

        @Override // org.w3c.dom.Attr
        public Element getOwnerElement() {
            return DomImpl._attr_getOwnerElement(this);
        }

        public TypeInfo getSchemaTypeInfo() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        @Override // org.w3c.dom.Attr
        public boolean getSpecified() {
            return DomImpl._attr_getSpecified(this);
        }

        @Override // org.w3c.dom.Attr
        public String getValue() {
            return DomImpl._node_getNodeValue(this);
        }

        public boolean isId() {
            return false;
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj
        public Xobj newNode(Locale locale) {
            return new AttrXobj(locale, this._name);
        }

        @Override // org.w3c.dom.Attr
        public void setValue(String str) {
            DomImpl._node_setNodeValue(this, str);
        }
    }

    public static class Bookmark implements XmlCursor.XmlMark {
        static final /* synthetic */ boolean $assertionsDisabled;
        Object _key;
        Bookmark _next;
        int _pos;
        Bookmark _prev;
        Object _value;
        Xobj _xobj;

        static {
            if (Xobj.class$org$apache$xmlbeans$impl$store$Xobj == null) {
                Xobj.class$org$apache$xmlbeans$impl$store$Xobj = Xobj.class$("org.apache.xmlbeans.impl.store.Xobj");
            }
            $assertionsDisabled = true;
        }

        @Override // org.apache.xmlbeans.XmlCursor.XmlMark
        public XmlCursor createCursor() {
            Xobj xobj = this._xobj;
            if (xobj != null) {
                return Cursor.newCursor(xobj, this._pos);
            }
            throw new IllegalStateException("Attempting to create a cursor on a bookmark that has been cleared or replaced.");
        }

        public boolean isOnList(Bookmark bookmark) {
            while (bookmark != null) {
                if (bookmark == this) {
                    return true;
                }
                bookmark = bookmark._next;
            }
            return false;
        }

        public Bookmark listInsert(Bookmark bookmark) {
            if (!$assertionsDisabled && (this._next != null || this._prev != null)) {
                throw new AssertionError();
            }
            if (bookmark == null) {
                this._prev = this;
                return this;
            }
            this._prev = bookmark._prev;
            bookmark._prev._next = this;
            bookmark._prev = this;
            return bookmark;
        }

        public Bookmark listRemove(Bookmark bookmark) {
            boolean z4 = $assertionsDisabled;
            if (!z4 && (this._prev == null || !isOnList(bookmark))) {
                throw new AssertionError();
            }
            Bookmark bookmark2 = this._prev;
            if (bookmark2 == this) {
                bookmark = null;
            } else {
                if (bookmark == this) {
                    bookmark = this._next;
                } else {
                    bookmark2._next = this._next;
                }
                Bookmark bookmark3 = this._next;
                if (bookmark3 == null) {
                    bookmark._prev = bookmark2;
                } else {
                    bookmark3._prev = bookmark2;
                    this._next = null;
                }
            }
            this._prev = null;
            if (z4 || this._next == null) {
                return bookmark;
            }
            throw new AssertionError();
        }

        public void moveTo(Xobj xobj, int i10) {
            if (!$assertionsDisabled && !isOnList(this._xobj._bookmarks)) {
                throw new AssertionError();
            }
            Xobj xobj2 = this._xobj;
            if (xobj2 != xobj) {
                xobj2._bookmarks = listRemove(xobj2._bookmarks);
                xobj._bookmarks = listInsert(xobj._bookmarks);
                this._xobj = xobj;
            }
            this._pos = i10;
        }
    }

    public static class CommentXobj extends NodeXobj implements Comment {
        public CommentXobj(Locale locale) {
            super(locale, 4, 8);
        }

        @Override // org.w3c.dom.CharacterData
        public void appendData(String str) {
            DomImpl._characterData_appendData(this, str);
        }

        @Override // org.w3c.dom.CharacterData
        public void deleteData(int i10, int i11) {
            DomImpl._characterData_deleteData(this, i10, i11);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.NodeXobj, org.w3c.dom.Node
        public NodeList getChildNodes() {
            return DomImpl._emptyNodeList;
        }

        @Override // org.w3c.dom.CharacterData
        public String getData() {
            return DomImpl._characterData_getData(this);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.NodeXobj, org.w3c.dom.Node
        public Node getFirstChild() {
            return null;
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.NodeXobj, org.w3c.dom.NodeList
        public int getLength() {
            return DomImpl._characterData_getLength(this);
        }

        @Override // org.w3c.dom.CharacterData
        public void insertData(int i10, String str) {
            DomImpl._characterData_insertData(this, i10, str);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj
        public Xobj newNode(Locale locale) {
            return new CommentXobj(locale);
        }

        @Override // org.w3c.dom.CharacterData
        public void replaceData(int i10, int i11, String str) {
            DomImpl._characterData_replaceData(this, i10, i11, str);
        }

        @Override // org.w3c.dom.CharacterData
        public void setData(String str) {
            DomImpl._characterData_setData(this, str);
        }

        @Override // org.w3c.dom.CharacterData
        public String substringData(int i10, int i11) {
            return DomImpl._characterData_substringData(this, i10, i11);
        }
    }

    public static class DetailEntryXobj extends SoapElementXobj implements DetailEntry {
        public DetailEntryXobj(Locale locale, QName qName) {
            super(locale, qName);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.SoapElementXobj, org.apache.xmlbeans.impl.store.Xobj.ElementXobj, org.apache.xmlbeans.impl.store.Xobj
        public Xobj newNode(Locale locale) {
            return new DetailEntryXobj(locale, this._name);
        }
    }

    public static class DetailXobj extends SoapFaultElementXobj implements Detail {
        public DetailXobj(Locale locale, QName qName) {
            super(locale, qName);
        }

        @Override // org.apache.xmlbeans.impl.soap.Detail
        public DetailEntry addDetailEntry(Name name) {
            return DomImpl.detail_addDetailEntry(this, name);
        }

        @Override // org.apache.xmlbeans.impl.soap.Detail
        public Iterator getDetailEntries() {
            return DomImpl.detail_getDetailEntries(this);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.SoapFaultElementXobj, org.apache.xmlbeans.impl.store.Xobj.SoapElementXobj, org.apache.xmlbeans.impl.store.Xobj.ElementXobj, org.apache.xmlbeans.impl.store.Xobj
        public Xobj newNode(Locale locale) {
            return new DetailXobj(locale, this._name);
        }
    }

    public static class DocumentFragXobj extends NodeXobj implements DocumentFragment {
        public DocumentFragXobj(Locale locale) {
            super(locale, 1, 11);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj
        public Xobj newNode(Locale locale) {
            return new DocumentFragXobj(locale);
        }
    }

    public static class DocumentXobj extends NodeXobj implements Document {
        private Hashtable _idToElement;

        public DocumentXobj(Locale locale) {
            super(locale, 1, 9);
        }

        public void addIdElement(String str, DomImpl.Dom dom) {
            if (this._idToElement == null) {
                this._idToElement = new Hashtable();
            }
            this._idToElement.put(str, dom);
        }

        public Node adoptNode(Node node) {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        @Override // org.w3c.dom.Document
        public Attr createAttribute(String str) {
            return DomImpl._document_createAttribute(this, str);
        }

        @Override // org.w3c.dom.Document
        public Attr createAttributeNS(String str, String str2) {
            return DomImpl._document_createAttributeNS(this, str, str2);
        }

        @Override // org.w3c.dom.Document
        public CDATASection createCDATASection(String str) {
            return DomImpl._document_createCDATASection(this, str);
        }

        @Override // org.w3c.dom.Document
        public Comment createComment(String str) {
            return DomImpl._document_createComment(this, str);
        }

        @Override // org.w3c.dom.Document
        public DocumentFragment createDocumentFragment() {
            return DomImpl._document_createDocumentFragment(this);
        }

        @Override // org.w3c.dom.Document
        public Element createElement(String str) {
            return DomImpl._document_createElement(this, str);
        }

        @Override // org.w3c.dom.Document
        public Element createElementNS(String str, String str2) {
            return DomImpl._document_createElementNS(this, str, str2);
        }

        @Override // org.w3c.dom.Document
        public EntityReference createEntityReference(String str) {
            return DomImpl._document_createEntityReference(this, str);
        }

        @Override // org.w3c.dom.Document
        public ProcessingInstruction createProcessingInstruction(String str, String str2) {
            return DomImpl._document_createProcessingInstruction(this, str, str2);
        }

        @Override // org.w3c.dom.Document
        public Text createTextNode(String str) {
            return DomImpl._document_createTextNode(this, str);
        }

        @Override // org.w3c.dom.Document
        public DocumentType getDoctype() {
            return DomImpl._document_getDoctype(this);
        }

        @Override // org.w3c.dom.Document
        public Element getDocumentElement() {
            return DomImpl._document_getDocumentElement(this);
        }

        public String getDocumentURI() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public DOMConfiguration getDomConfig() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: org.apache.xmlbeans.impl.store.Xobj */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.w3c.dom.Document
        public Element getElementById(String str) {
            Xobj xobj;
            Hashtable hashtable = this._idToElement;
            if (hashtable == null || (xobj = (Xobj) hashtable.get(str)) == 0) {
                return null;
            }
            if (!isInSameTree(xobj)) {
                this._idToElement.remove(str);
            }
            return (Element) xobj;
        }

        @Override // org.w3c.dom.Document
        public NodeList getElementsByTagName(String str) {
            return DomImpl._document_getElementsByTagName(this, str);
        }

        @Override // org.w3c.dom.Document
        public NodeList getElementsByTagNameNS(String str, String str2) {
            return DomImpl._document_getElementsByTagNameNS(this, str, str2);
        }

        @Override // org.w3c.dom.Document
        public DOMImplementation getImplementation() {
            return DomImpl._document_getImplementation(this);
        }

        public String getInputEncoding() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public boolean getStrictErrorChecking() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public String getXmlEncoding() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public boolean getXmlStandalone() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public String getXmlVersion() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        @Override // org.w3c.dom.Document
        public Node importNode(Node node, boolean z4) {
            return DomImpl._document_importNode(this, node, z4);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj
        public Xobj newNode(Locale locale) {
            return new DocumentXobj(locale);
        }

        public void normalizeDocument() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public void removeIdElement(String str) {
            Hashtable hashtable = this._idToElement;
            if (hashtable != null) {
                hashtable.remove(str);
            }
        }

        public Node renameNode(Node node, String str, String str2) {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public void setDocumentURI(String str) {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public void setStrictErrorChecking(boolean z4) {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public void setXmlStandalone(boolean z4) {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public void setXmlVersion(String str) {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }
    }

    public static final class ElementAttributes implements NamedNodeMap {
        private ElementXobj _elementXobj;

        public ElementAttributes(ElementXobj elementXobj) {
            this._elementXobj = elementXobj;
        }

        @Override // org.w3c.dom.NamedNodeMap
        public int getLength() {
            return DomImpl._attributes_getLength(this._elementXobj);
        }

        @Override // org.w3c.dom.NamedNodeMap
        public Node getNamedItem(String str) {
            return DomImpl._attributes_getNamedItem(this._elementXobj, str);
        }

        @Override // org.w3c.dom.NamedNodeMap
        public Node getNamedItemNS(String str, String str2) {
            return DomImpl._attributes_getNamedItemNS(this._elementXobj, str, str2);
        }

        @Override // org.w3c.dom.NamedNodeMap
        public Node item(int i10) {
            return DomImpl._attributes_item(this._elementXobj, i10);
        }

        @Override // org.w3c.dom.NamedNodeMap
        public Node removeNamedItem(String str) {
            return DomImpl._attributes_removeNamedItem(this._elementXobj, str);
        }

        @Override // org.w3c.dom.NamedNodeMap
        public Node removeNamedItemNS(String str, String str2) {
            return DomImpl._attributes_removeNamedItemNS(this._elementXobj, str, str2);
        }

        @Override // org.w3c.dom.NamedNodeMap
        public Node setNamedItem(Node node) {
            return DomImpl._attributes_setNamedItem(this._elementXobj, node);
        }

        @Override // org.w3c.dom.NamedNodeMap
        public Node setNamedItemNS(Node node) {
            return DomImpl._attributes_setNamedItemNS(this._elementXobj, node);
        }
    }

    public static class ElementXobj extends NamedNodeXobj implements Element {
        private ElementAttributes _attributes;

        public ElementXobj(Locale locale, QName qName) {
            super(locale, 2, 1);
            this._name = qName;
        }

        @Override // org.w3c.dom.Element
        public String getAttribute(String str) {
            return DomImpl._element_getAttribute(this, str);
        }

        @Override // org.w3c.dom.Element
        public String getAttributeNS(String str, String str2) {
            return DomImpl._element_getAttributeNS(this, str, str2);
        }

        @Override // org.w3c.dom.Element
        public Attr getAttributeNode(String str) {
            return DomImpl._element_getAttributeNode(this, str);
        }

        @Override // org.w3c.dom.Element
        public Attr getAttributeNodeNS(String str, String str2) {
            return DomImpl._element_getAttributeNodeNS(this, str, str2);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.NodeXobj, org.w3c.dom.Node
        public NamedNodeMap getAttributes() {
            if (this._attributes == null) {
                this._attributes = new ElementAttributes(this);
            }
            return this._attributes;
        }

        @Override // org.w3c.dom.Element
        public NodeList getElementsByTagName(String str) {
            return DomImpl._element_getElementsByTagName(this, str);
        }

        @Override // org.w3c.dom.Element
        public NodeList getElementsByTagNameNS(String str, String str2) {
            return DomImpl._element_getElementsByTagNameNS(this, str, str2);
        }

        public TypeInfo getSchemaTypeInfo() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        @Override // org.w3c.dom.Element
        public String getTagName() {
            return DomImpl._element_getTagName(this);
        }

        @Override // org.w3c.dom.Element
        public boolean hasAttribute(String str) {
            return DomImpl._element_hasAttribute(this, str);
        }

        @Override // org.w3c.dom.Element
        public boolean hasAttributeNS(String str, String str2) {
            return DomImpl._element_hasAttributeNS(this, str, str2);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj
        public Xobj newNode(Locale locale) {
            return new ElementXobj(locale, this._name);
        }

        @Override // org.w3c.dom.Element
        public void removeAttribute(String str) {
            DomImpl._element_removeAttribute(this, str);
        }

        @Override // org.w3c.dom.Element
        public void removeAttributeNS(String str, String str2) {
            DomImpl._element_removeAttributeNS(this, str, str2);
        }

        @Override // org.w3c.dom.Element
        public Attr removeAttributeNode(Attr attr) {
            return DomImpl._element_removeAttributeNode(this, attr);
        }

        @Override // org.w3c.dom.Element
        public void setAttribute(String str, String str2) {
            DomImpl._element_setAttribute(this, str, str2);
        }

        @Override // org.w3c.dom.Element
        public void setAttributeNS(String str, String str2, String str3) {
            DomImpl._element_setAttributeNS(this, str, str2, str3);
        }

        @Override // org.w3c.dom.Element
        public Attr setAttributeNode(Attr attr) {
            return DomImpl._element_setAttributeNode(this, attr);
        }

        @Override // org.w3c.dom.Element
        public Attr setAttributeNodeNS(Attr attr) {
            return DomImpl._element_setAttributeNodeNS(this, attr);
        }

        public void setIdAttribute(String str, boolean z4) {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public void setIdAttributeNS(String str, String str2, boolean z4) {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public void setIdAttributeNode(Attr attr, boolean z4) {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }
    }

    public static abstract class NamedNodeXobj extends NodeXobj {
        boolean _canHavePrefixUri;

        public NamedNodeXobj(Locale locale, int i10, int i11) {
            super(locale, i10, i11);
            this._canHavePrefixUri = true;
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.NodeXobj, org.apache.xmlbeans.impl.store.DomImpl.Dom
        public boolean nodeCanHavePrefixUri() {
            return this._canHavePrefixUri;
        }
    }

    public static abstract class NodeXobj extends Xobj implements DomImpl.Dom, Node, NodeList {
        public NodeXobj(Locale locale, int i10, int i11) {
            super(locale, i10, i11);
        }

        @Override // org.w3c.dom.Node
        public Node appendChild(Node node) {
            return DomImpl._node_appendChild(this, node);
        }

        @Override // org.w3c.dom.Node
        public Node cloneNode(boolean z4) {
            return DomImpl._node_cloneNode(this, z4);
        }

        public short compareDocumentPosition(Node node) {
            return DomImpl._node_compareDocumentPosition(this, node);
        }

        public NamedNodeMap getAttributes() {
            return null;
        }

        public String getBaseURI() {
            return DomImpl._node_getBaseURI(this);
        }

        public NodeList getChildNodes() {
            return this;
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj
        public DomImpl.Dom getDom() {
            return this;
        }

        public Object getFeature(String str, String str2) {
            return DomImpl._node_getFeature(this, str, str2);
        }

        public Node getFirstChild() {
            return DomImpl._node_getFirstChild(this);
        }

        @Override // org.w3c.dom.Node
        public Node getLastChild() {
            return DomImpl._node_getLastChild(this);
        }

        public int getLength() {
            return DomImpl._childNodes_getLength(this);
        }

        @Override // org.w3c.dom.Node
        public String getLocalName() {
            return DomImpl._node_getLocalName(this);
        }

        @Override // org.w3c.dom.Node
        public String getNamespaceURI() {
            return DomImpl._node_getNamespaceURI(this);
        }

        public Node getNextSibling() {
            return DomImpl._node_getNextSibling(this);
        }

        @Override // org.w3c.dom.Node
        public String getNodeName() {
            return DomImpl._node_getNodeName(this);
        }

        @Override // org.w3c.dom.Node
        public short getNodeType() {
            return DomImpl._node_getNodeType(this);
        }

        @Override // org.w3c.dom.Node
        public String getNodeValue() {
            return DomImpl._node_getNodeValue(this);
        }

        @Override // org.w3c.dom.Node
        public Document getOwnerDocument() {
            return DomImpl._node_getOwnerDocument(this);
        }

        @Override // org.w3c.dom.Node
        public Node getParentNode() {
            return DomImpl._node_getParentNode(this);
        }

        @Override // org.w3c.dom.Node
        public String getPrefix() {
            return DomImpl._node_getPrefix(this);
        }

        @Override // org.w3c.dom.Node
        public Node getPreviousSibling() {
            return DomImpl._node_getPreviousSibling(this);
        }

        public String getTextContent() {
            return DomImpl._node_getTextContent(this);
        }

        public Object getUserData(String str) {
            return DomImpl._node_getUserData(this, str);
        }

        @Override // org.w3c.dom.Node
        public boolean hasAttributes() {
            return DomImpl._node_hasAttributes(this);
        }

        @Override // org.w3c.dom.Node
        public boolean hasChildNodes() {
            return DomImpl._node_hasChildNodes(this);
        }

        @Override // org.w3c.dom.Node
        public Node insertBefore(Node node, Node node2) {
            return DomImpl._node_insertBefore(this, node, node2);
        }

        public boolean isDefaultNamespace(String str) {
            return DomImpl._node_isDefaultNamespace(this, str);
        }

        public boolean isEqualNode(Node node) {
            return DomImpl._node_isEqualNode(this, node);
        }

        public boolean isSameNode(Node node) {
            return DomImpl._node_isSameNode(this, node);
        }

        @Override // org.w3c.dom.Node
        public boolean isSupported(String str, String str2) {
            return DomImpl._node_isSupported(this, str, str2);
        }

        @Override // org.w3c.dom.NodeList
        public Node item(int i10) {
            return DomImpl._childNodes_item(this, i10);
        }

        public String lookupNamespaceURI(String str) {
            return DomImpl._node_lookupNamespaceURI(this, str);
        }

        public String lookupPrefix(String str) {
            return DomImpl._node_lookupPrefix(this, str);
        }

        public boolean nodeCanHavePrefixUri() {
            return false;
        }

        @Override // org.w3c.dom.Node
        public void normalize() {
            DomImpl._node_normalize(this);
        }

        @Override // org.w3c.dom.Node
        public Node removeChild(Node node) {
            return DomImpl._node_removeChild(this, node);
        }

        @Override // org.w3c.dom.Node
        public Node replaceChild(Node node, Node node2) {
            return DomImpl._node_replaceChild(this, node, node2);
        }

        @Override // org.w3c.dom.Node
        public void setNodeValue(String str) {
            DomImpl._node_setNodeValue(this, str);
        }

        @Override // org.w3c.dom.Node
        public void setPrefix(String str) {
            DomImpl._node_setPrefix(this, str);
        }

        public void setTextContent(String str) {
            DomImpl._node_setTextContent(this, str);
        }

        public Object setUserData(String str, Object obj, UserDataHandler userDataHandler) {
            return DomImpl._node_setUserData(this, str, obj, userDataHandler);
        }
    }

    public static class ProcInstXobj extends NodeXobj implements ProcessingInstruction {
        public ProcInstXobj(Locale locale, String str) {
            super(locale, 5, 7);
            this._name = this._locale.makeQName(null, str);
        }

        @Override // org.w3c.dom.ProcessingInstruction
        public String getData() {
            return DomImpl._processingInstruction_getData(this);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.NodeXobj, org.w3c.dom.Node
        public Node getFirstChild() {
            return null;
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.NodeXobj, org.w3c.dom.NodeList
        public int getLength() {
            return 0;
        }

        @Override // org.w3c.dom.ProcessingInstruction
        public String getTarget() {
            return DomImpl._processingInstruction_getTarget(this);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj
        public Xobj newNode(Locale locale) {
            return new ProcInstXobj(locale, this._name.getLocalPart());
        }

        @Override // org.w3c.dom.ProcessingInstruction
        public void setData(String str) {
            DomImpl._processingInstruction_setData(this, str);
        }
    }

    public static class SoapBodyElementXobj extends SoapElementXobj implements SOAPBodyElement {
        public SoapBodyElementXobj(Locale locale, QName qName) {
            super(locale, qName);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.SoapElementXobj, org.apache.xmlbeans.impl.store.Xobj.ElementXobj, org.apache.xmlbeans.impl.store.Xobj
        public Xobj newNode(Locale locale) {
            return new SoapBodyElementXobj(locale, this._name);
        }
    }

    public static class SoapBodyXobj extends SoapElementXobj implements SOAPBody {
        public SoapBodyXobj(Locale locale, QName qName) {
            super(locale, qName);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPBody
        public SOAPBodyElement addBodyElement(Name name) {
            return DomImpl.soapBody_addBodyElement(this, name);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPBody
        public SOAPBodyElement addDocument(Document document) {
            return DomImpl.soapBody_addDocument(this, document);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.soap.SOAPBody
        public SOAPFault addFault() throws SOAPException {
            return DomImpl.soapBody_addFault(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPBody
        public SOAPFault getFault() {
            return DomImpl.soapBody_getFault(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPBody
        public boolean hasFault() {
            return DomImpl.soapBody_hasFault(this);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.SoapElementXobj, org.apache.xmlbeans.impl.store.Xobj.ElementXobj, org.apache.xmlbeans.impl.store.Xobj
        public Xobj newNode(Locale locale) {
            return new SoapBodyXobj(locale, this._name);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // org.apache.xmlbeans.impl.soap.SOAPBody
        public SOAPFault addFault(Name name, String str) throws SOAPException {
            return DomImpl.soapBody_addFault(this, name, str);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPBody
        public SOAPFault addFault(Name name, String str, java.util.Locale locale) throws SOAPException {
            return DomImpl.soapBody_addFault(this, name, str, locale);
        }
    }

    public static class SoapElementXobj extends ElementXobj implements SOAPElement, org.apache.xmlbeans.impl.soap.Node {
        public SoapElementXobj(Locale locale, QName qName) {
            super(locale, qName);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public SOAPElement addAttribute(Name name, String str) throws SOAPException {
            return DomImpl._soapElement_addAttribute(this, name, str);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public SOAPElement addChildElement(SOAPElement sOAPElement) throws SOAPException {
            return DomImpl._soapElement_addChildElement(this, sOAPElement);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public SOAPElement addNamespaceDeclaration(String str, String str2) {
            return DomImpl._soapElement_addNamespaceDeclaration(this, str, str2);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public SOAPElement addTextNode(String str) {
            return DomImpl._soapElement_addTextNode(this, str);
        }

        @Override // org.apache.xmlbeans.impl.soap.Node
        public void detachNode() {
            DomImpl._soapNode_detachNode(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public Iterator getAllAttributes() {
            return DomImpl._soapElement_getAllAttributes(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public String getAttributeValue(Name name) {
            return DomImpl._soapElement_getAttributeValue(this, name);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public Iterator getChildElements() {
            return DomImpl._soapElement_getChildElements(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public Name getElementName() {
            return DomImpl._soapElement_getElementName(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public String getEncodingStyle() {
            return DomImpl._soapElement_getEncodingStyle(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public Iterator getNamespacePrefixes() {
            return DomImpl._soapElement_getNamespacePrefixes(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public String getNamespaceURI(String str) {
            return DomImpl._soapElement_getNamespaceURI(this, str);
        }

        @Override // org.apache.xmlbeans.impl.soap.Node
        public SOAPElement getParentElement() {
            return DomImpl._soapNode_getParentElement(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.Node
        public String getValue() {
            return DomImpl._soapNode_getValue(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public Iterator getVisibleNamespacePrefixes() {
            return DomImpl._soapElement_getVisibleNamespacePrefixes(this);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.ElementXobj, org.apache.xmlbeans.impl.store.Xobj
        public Xobj newNode(Locale locale) {
            return new SoapElementXobj(locale, this._name);
        }

        @Override // org.apache.xmlbeans.impl.soap.Node
        public void recycleNode() {
            DomImpl._soapNode_recycleNode(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public boolean removeAttribute(Name name) {
            return DomImpl._soapElement_removeAttribute(this, name);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public void removeContents() {
            DomImpl._soapElement_removeContents(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public boolean removeNamespaceDeclaration(String str) {
            return DomImpl._soapElement_removeNamespaceDeclaration(this, str);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public void setEncodingStyle(String str) {
            DomImpl._soapElement_setEncodingStyle(this, str);
        }

        @Override // org.apache.xmlbeans.impl.soap.Node
        public void setParentElement(SOAPElement sOAPElement) {
            DomImpl._soapNode_setParentElement(this, sOAPElement);
        }

        @Override // org.apache.xmlbeans.impl.soap.Node
        public void setValue(String str) {
            DomImpl._soapNode_setValue(this, str);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public SOAPElement addChildElement(Name name) throws SOAPException {
            return DomImpl._soapElement_addChildElement(this, name);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public Iterator getChildElements(Name name) {
            return DomImpl._soapElement_getChildElements(this, name);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public SOAPElement addChildElement(String str) throws SOAPException {
            return DomImpl._soapElement_addChildElement(this, str);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public SOAPElement addChildElement(String str, String str2) throws SOAPException {
            return DomImpl._soapElement_addChildElement(this, str, str2);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPElement
        public SOAPElement addChildElement(String str, String str2, String str3) throws SOAPException {
            return DomImpl._soapElement_addChildElement(this, str, str2, str3);
        }
    }

    public static class SoapEnvelopeXobj extends SoapElementXobj implements SOAPEnvelope {
        public SoapEnvelopeXobj(Locale locale, QName qName) {
            super(locale, qName);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPEnvelope
        public SOAPBody addBody() throws SOAPException {
            return DomImpl._soapEnvelope_addBody(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPEnvelope
        public SOAPHeader addHeader() throws SOAPException {
            return DomImpl._soapEnvelope_addHeader(this);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.soap.SOAPEnvelope
        public Name createName(String str) {
            return DomImpl._soapEnvelope_createName(this, str);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPEnvelope
        public SOAPBody getBody() throws SOAPException {
            return DomImpl._soapEnvelope_getBody(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPEnvelope
        public SOAPHeader getHeader() throws SOAPException {
            return DomImpl._soapEnvelope_getHeader(this);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.SoapElementXobj, org.apache.xmlbeans.impl.store.Xobj.ElementXobj, org.apache.xmlbeans.impl.store.Xobj
        public Xobj newNode(Locale locale) {
            return new SoapEnvelopeXobj(locale, this._name);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // org.apache.xmlbeans.impl.soap.SOAPEnvelope
        public Name createName(String str, String str2, String str3) {
            return DomImpl._soapEnvelope_createName(this, str, str2, str3);
        }
    }

    public static class SoapFaultElementXobj extends SoapElementXobj implements SOAPFaultElement {
        public SoapFaultElementXobj(Locale locale, QName qName) {
            super(locale, qName);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.SoapElementXobj, org.apache.xmlbeans.impl.store.Xobj.ElementXobj, org.apache.xmlbeans.impl.store.Xobj
        public Xobj newNode(Locale locale) {
            return new SoapFaultElementXobj(locale, this._name);
        }
    }

    public static class SoapFaultXobj extends SoapBodyElementXobj implements SOAPFault {
        public SoapFaultXobj(Locale locale, QName qName) {
            super(locale, qName);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPFault
        public Detail addDetail() throws SOAPException {
            return DomImpl.soapFault_addDetail(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPFault
        public Detail getDetail() {
            return DomImpl.soapFault_getDetail(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPFault
        public String getFaultActor() {
            return DomImpl.soapFault_getFaultActor(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPFault
        public String getFaultCode() {
            return DomImpl.soapFault_getFaultCode(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPFault
        public Name getFaultCodeAsName() {
            return DomImpl.soapFault_getFaultCodeAsName(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPFault
        public String getFaultString() {
            return DomImpl.soapFault_getFaultString(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPFault
        public java.util.Locale getFaultStringLocale() {
            return DomImpl.soapFault_getFaultStringLocale(this);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.SoapBodyElementXobj, org.apache.xmlbeans.impl.store.Xobj.SoapElementXobj, org.apache.xmlbeans.impl.store.Xobj.ElementXobj, org.apache.xmlbeans.impl.store.Xobj
        public Xobj newNode(Locale locale) {
            return new SoapFaultXobj(locale, this._name);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPFault
        public void setFaultActor(String str) {
            DomImpl.soapFault_setFaultActor(this, str);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.soap.SOAPFault
        public void setFaultCode(Name name) throws SOAPException {
            DomImpl.soapFault_setFaultCode(this, name);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.soap.SOAPFault
        public void setFaultString(String str) {
            DomImpl.soapFault_setFaultString(this, str);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // org.apache.xmlbeans.impl.soap.SOAPFault
        public void setFaultCode(String str) throws SOAPException {
            DomImpl.soapFault_setFaultCode(this, str);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // org.apache.xmlbeans.impl.soap.SOAPFault
        public void setFaultString(String str, java.util.Locale locale) {
            DomImpl.soapFault_setFaultString(this, str, locale);
        }
    }

    public static class SoapHeaderElementXobj extends SoapElementXobj implements SOAPHeaderElement {
        public SoapHeaderElementXobj(Locale locale, QName qName) {
            super(locale, qName);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPHeaderElement
        public String getActor() {
            return DomImpl.soapHeaderElement_getActor(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPHeaderElement
        public boolean getMustUnderstand() {
            return DomImpl.soapHeaderElement_getMustUnderstand(this);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.SoapElementXobj, org.apache.xmlbeans.impl.store.Xobj.ElementXobj, org.apache.xmlbeans.impl.store.Xobj
        public Xobj newNode(Locale locale) {
            return new SoapHeaderElementXobj(locale, this._name);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPHeaderElement
        public void setActor(String str) {
            DomImpl.soapHeaderElement_setActor(this, str);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPHeaderElement
        public void setMustUnderstand(boolean z4) {
            DomImpl.soapHeaderElement_setMustUnderstand(this, z4);
        }
    }

    public static class SoapHeaderXobj extends SoapElementXobj implements SOAPHeader {
        public SoapHeaderXobj(Locale locale, QName qName) {
            super(locale, qName);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPHeader
        public SOAPHeaderElement addHeaderElement(Name name) {
            return DomImpl.soapHeader_addHeaderElement(this, name);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPHeader
        public Iterator examineAllHeaderElements() {
            return DomImpl.soapHeader_examineAllHeaderElements(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPHeader
        public Iterator examineHeaderElements(String str) {
            return DomImpl.soapHeader_examineHeaderElements(this, str);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPHeader
        public Iterator examineMustUnderstandHeaderElements(String str) {
            return DomImpl.soapHeader_examineMustUnderstandHeaderElements(this, str);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPHeader
        public Iterator extractAllHeaderElements() {
            return DomImpl.soapHeader_extractAllHeaderElements(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPHeader
        public Iterator extractHeaderElements(String str) {
            return DomImpl.soapHeader_extractHeaderElements(this, str);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.SoapElementXobj, org.apache.xmlbeans.impl.store.Xobj.ElementXobj, org.apache.xmlbeans.impl.store.Xobj
        public Xobj newNode(Locale locale) {
            return new SoapHeaderXobj(locale, this._name);
        }
    }

    public static class SoapPartDocXobj extends DocumentXobj {
        SoapPartDom _soapPartDom;

        public SoapPartDocXobj(Locale locale) {
            super(locale);
            this._soapPartDom = new SoapPartDom(this);
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.NodeXobj, org.apache.xmlbeans.impl.store.Xobj
        public DomImpl.Dom getDom() {
            return this._soapPartDom;
        }

        @Override // org.apache.xmlbeans.impl.store.Xobj.DocumentXobj, org.apache.xmlbeans.impl.store.Xobj
        public Xobj newNode(Locale locale) {
            return new SoapPartDocXobj(locale);
        }
    }

    public static class SoapPartDom extends SOAPPart implements DomImpl.Dom, Document, NodeList {
        SoapPartDocXobj _docXobj;

        public SoapPartDom(SoapPartDocXobj soapPartDocXobj) {
            this._docXobj = soapPartDocXobj;
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPPart
        public void addMimeHeader(String str, String str2) {
            DomImpl._soapPart_addMimeHeader(this, str, str2);
        }

        public Node adoptNode(Node node) {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        @Override // org.w3c.dom.Node
        public Node appendChild(Node node) {
            return DomImpl._node_appendChild(this, node);
        }

        @Override // org.w3c.dom.Node
        public Node cloneNode(boolean z4) {
            return DomImpl._node_cloneNode(this, z4);
        }

        public short compareDocumentPosition(Node node) {
            return DomImpl._node_compareDocumentPosition(this, node);
        }

        @Override // org.w3c.dom.Document
        public Attr createAttribute(String str) {
            return DomImpl._document_createAttribute(this, str);
        }

        @Override // org.w3c.dom.Document
        public Attr createAttributeNS(String str, String str2) {
            return DomImpl._document_createAttributeNS(this, str, str2);
        }

        @Override // org.w3c.dom.Document
        public CDATASection createCDATASection(String str) {
            return DomImpl._document_createCDATASection(this, str);
        }

        @Override // org.w3c.dom.Document
        public Comment createComment(String str) {
            return DomImpl._document_createComment(this, str);
        }

        @Override // org.w3c.dom.Document
        public DocumentFragment createDocumentFragment() {
            return DomImpl._document_createDocumentFragment(this);
        }

        @Override // org.w3c.dom.Document
        public Element createElement(String str) {
            return DomImpl._document_createElement(this, str);
        }

        @Override // org.w3c.dom.Document
        public Element createElementNS(String str, String str2) {
            return DomImpl._document_createElementNS(this, str, str2);
        }

        @Override // org.w3c.dom.Document
        public EntityReference createEntityReference(String str) {
            return DomImpl._document_createEntityReference(this, str);
        }

        @Override // org.w3c.dom.Document
        public ProcessingInstruction createProcessingInstruction(String str, String str2) {
            return DomImpl._document_createProcessingInstruction(this, str, str2);
        }

        @Override // org.w3c.dom.Document
        public Text createTextNode(String str) {
            return DomImpl._document_createTextNode(this, str);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.store.DomImpl.Dom
        public void dump() {
            dump(System.out);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPPart
        public Iterator getAllMimeHeaders() {
            return DomImpl._soapPart_getAllMimeHeaders(this);
        }

        @Override // org.w3c.dom.Node
        public NamedNodeMap getAttributes() {
            return null;
        }

        public String getBaseURI() {
            return DomImpl._node_getBaseURI(this);
        }

        @Override // org.w3c.dom.Node
        public NodeList getChildNodes() {
            return this;
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPPart
        public Source getContent() {
            return DomImpl._soapPart_getContent(this);
        }

        @Override // org.w3c.dom.Document
        public DocumentType getDoctype() {
            return DomImpl._document_getDoctype(this);
        }

        @Override // org.w3c.dom.Document
        public Element getDocumentElement() {
            return DomImpl._document_getDocumentElement(this);
        }

        public String getDocumentURI() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public DOMConfiguration getDomConfig() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        @Override // org.w3c.dom.Document
        public Element getElementById(String str) {
            return DomImpl._document_getElementById(this, str);
        }

        @Override // org.w3c.dom.Document
        public NodeList getElementsByTagName(String str) {
            return DomImpl._document_getElementsByTagName(this, str);
        }

        @Override // org.w3c.dom.Document
        public NodeList getElementsByTagNameNS(String str, String str2) {
            return DomImpl._document_getElementsByTagNameNS(this, str, str2);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPPart
        public SOAPEnvelope getEnvelope() {
            return DomImpl._soapPart_getEnvelope(this);
        }

        public Object getFeature(String str, String str2) {
            return DomImpl._node_getFeature(this, str, str2);
        }

        @Override // org.w3c.dom.Node
        public Node getFirstChild() {
            return DomImpl._node_getFirstChild(this);
        }

        @Override // org.w3c.dom.Document
        public DOMImplementation getImplementation() {
            return DomImpl._document_getImplementation(this);
        }

        public String getInputEncoding() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        @Override // org.w3c.dom.Node
        public Node getLastChild() {
            return DomImpl._node_getLastChild(this);
        }

        @Override // org.w3c.dom.NodeList
        public int getLength() {
            return DomImpl._childNodes_getLength(this);
        }

        @Override // org.w3c.dom.Node
        public String getLocalName() {
            return DomImpl._node_getLocalName(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPPart
        public Iterator getMatchingMimeHeaders(String[] strArr) {
            return DomImpl._soapPart_getMatchingMimeHeaders(this, strArr);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPPart
        public String[] getMimeHeader(String str) {
            return DomImpl._soapPart_getMimeHeader(this, str);
        }

        @Override // org.w3c.dom.Node
        public String getNamespaceURI() {
            return DomImpl._node_getNamespaceURI(this);
        }

        @Override // org.w3c.dom.Node
        public Node getNextSibling() {
            return DomImpl._node_getNextSibling(this);
        }

        @Override // org.w3c.dom.Node
        public String getNodeName() {
            return DomImpl._node_getNodeName(this);
        }

        @Override // org.w3c.dom.Node
        public short getNodeType() {
            return DomImpl._node_getNodeType(this);
        }

        @Override // org.w3c.dom.Node
        public String getNodeValue() {
            return DomImpl._node_getNodeValue(this);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPPart
        public Iterator getNonMatchingMimeHeaders(String[] strArr) {
            return DomImpl._soapPart_getNonMatchingMimeHeaders(this, strArr);
        }

        @Override // org.w3c.dom.Node
        public Document getOwnerDocument() {
            return DomImpl._node_getOwnerDocument(this);
        }

        @Override // org.w3c.dom.Node
        public Node getParentNode() {
            return DomImpl._node_getParentNode(this);
        }

        @Override // org.w3c.dom.Node
        public String getPrefix() {
            return DomImpl._node_getPrefix(this);
        }

        @Override // org.w3c.dom.Node
        public Node getPreviousSibling() {
            return DomImpl._node_getPreviousSibling(this);
        }

        @Override // org.apache.xmlbeans.impl.store.DomImpl.Dom
        public QName getQName() {
            return this._docXobj._name;
        }

        public boolean getStrictErrorChecking() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public String getTextContent() {
            return DomImpl._node_getTextContent(this);
        }

        public Object getUserData(String str) {
            return DomImpl._node_getUserData(this, str);
        }

        public String getXmlEncoding() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public boolean getXmlStandalone() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public String getXmlVersion() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        @Override // org.w3c.dom.Node
        public boolean hasAttributes() {
            return DomImpl._node_hasAttributes(this);
        }

        @Override // org.w3c.dom.Node
        public boolean hasChildNodes() {
            return DomImpl._node_hasChildNodes(this);
        }

        @Override // org.w3c.dom.Document
        public Node importNode(Node node, boolean z4) {
            return DomImpl._document_importNode(this, node, z4);
        }

        @Override // org.w3c.dom.Node
        public Node insertBefore(Node node, Node node2) {
            return DomImpl._node_insertBefore(this, node, node2);
        }

        public boolean isDefaultNamespace(String str) {
            return DomImpl._node_isDefaultNamespace(this, str);
        }

        public boolean isEqualNode(Node node) {
            return DomImpl._node_isEqualNode(this, node);
        }

        public boolean isSameNode(Node node) {
            return DomImpl._node_isSameNode(this, node);
        }

        @Override // org.w3c.dom.Node
        public boolean isSupported(String str, String str2) {
            return DomImpl._node_isSupported(this, str, str2);
        }

        @Override // org.w3c.dom.NodeList
        public Node item(int i10) {
            return DomImpl._childNodes_item(this, i10);
        }

        @Override // org.apache.xmlbeans.impl.store.DomImpl.Dom
        public Locale locale() {
            return this._docXobj._locale;
        }

        public String lookupNamespaceURI(String str) {
            return DomImpl._node_lookupNamespaceURI(this, str);
        }

        public String lookupPrefix(String str) {
            return DomImpl._node_lookupPrefix(this, str);
        }

        public String name() {
            return "#document";
        }

        @Override // org.apache.xmlbeans.impl.store.DomImpl.Dom
        public boolean nodeCanHavePrefixUri() {
            return true;
        }

        @Override // org.apache.xmlbeans.impl.store.DomImpl.Dom
        public int nodeType() {
            return 9;
        }

        @Override // org.w3c.dom.Node
        public void normalize() {
            DomImpl._node_normalize(this);
        }

        public void normalizeDocument() {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPPart
        public void removeAllMimeHeaders() {
            DomImpl._soapPart_removeAllMimeHeaders(this);
        }

        @Override // org.w3c.dom.Node
        public Node removeChild(Node node) {
            return DomImpl._node_removeChild(this, node);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPPart
        public void removeMimeHeader(String str) {
            DomImpl._soapPart_removeMimeHeader(this, str);
        }

        public Node renameNode(Node node, String str, String str2) {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        @Override // org.w3c.dom.Node
        public Node replaceChild(Node node, Node node2) {
            return DomImpl._node_replaceChild(this, node, node2);
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPPart
        public void setContent(Source source) {
            DomImpl._soapPart_setContent(this, source);
        }

        public void setDocumentURI(String str) {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        @Override // org.apache.xmlbeans.impl.soap.SOAPPart
        public void setMimeHeader(String str, String str2) {
            DomImpl._soapPart_setMimeHeader(this, str, str2);
        }

        @Override // org.w3c.dom.Node
        public void setNodeValue(String str) {
            DomImpl._node_setNodeValue(this, str);
        }

        @Override // org.w3c.dom.Node
        public void setPrefix(String str) {
            DomImpl._node_setPrefix(this, str);
        }

        public void setStrictErrorChecking(boolean z4) {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public void setTextContent(String str) {
            DomImpl._node_setTextContent(this, str);
        }

        public Object setUserData(String str, Object obj, UserDataHandler userDataHandler) {
            return DomImpl._node_setUserData(this, str, obj, userDataHandler);
        }

        public void setXmlStandalone(boolean z4) {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        public void setXmlVersion(String str) {
            throw new RuntimeException("DOM Level 3 Not implemented");
        }

        @Override // org.apache.xmlbeans.impl.store.DomImpl.Dom
        public Cur tempCur() {
            return this._docXobj.tempCur();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // org.apache.xmlbeans.impl.store.DomImpl.Dom
        public void dump(PrintStream printStream) {
            this._docXobj.dump(printStream);
        }

        @Override // org.apache.xmlbeans.impl.store.DomImpl.Dom
        public void dump(PrintStream printStream, Object obj) {
            this._docXobj.dump(printStream, obj);
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$store$Xobj == null) {
            class$org$apache$xmlbeans$impl$store$Xobj = class$("org.apache.xmlbeans.impl.store.Xobj");
        }
        $assertionsDisabled = true;
    }

    public Xobj(Locale locale, int i10, int i11) {
        if (!$assertionsDisabled && i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5) {
            throw new AssertionError();
        }
        this._locale = locale;
        this._bits = (i11 << 4) + i10;
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static final void disbandXobjs(Xobj xobj, Xobj xobj2) {
        boolean z4 = $assertionsDisabled;
        if (!z4 && xobj2._locale != xobj._locale) {
            throw new AssertionError();
        }
        if (!z4 && (xobj._parent != null || xobj2._parent != null)) {
            throw new AssertionError();
        }
        if (!z4 && xobj._prevSibling != null) {
            throw new AssertionError();
        }
        if (!z4 && xobj2._nextSibling != null) {
            throw new AssertionError();
        }
        if (!z4 && xobj.isRoot()) {
            throw new AssertionError();
        }
        while (xobj != null) {
            Xobj xobj3 = xobj._nextSibling;
            xobj._prevSibling = null;
            xobj._nextSibling = null;
            xobj = xobj3;
        }
    }

    private static TypeStoreUser insertElement(QName qName, Xobj xobj, int i10) {
        xobj._locale.enter();
        try {
            Cur curTempCur = xobj._locale.tempCur();
            curTempCur.moveTo(xobj, i10);
            curTempCur.createElement(qName);
            TypeStoreUser user = curTempCur.getUser();
            curTempCur.release();
            return user;
        } finally {
            xobj._locale.exit();
        }
    }

    private static void removeElement(Xobj xobj) {
        if (xobj == null) {
            throw new IndexOutOfBoundsException();
        }
        xobj._locale.enter();
        try {
            Cur curTempCur = xobj.tempCur();
            curTempCur.moveNode(null);
            curTempCur.release();
        } finally {
            xobj._locale.exit();
        }
    }

    private void setValue(String str) {
        Xobj xobj;
        int iPosAfter;
        if (!$assertionsDisabled && !CharUtil.isValid(str, 0, str.length())) {
            throw new AssertionError();
        }
        if (str.length() <= 0) {
            return;
        }
        this._locale.notifyChange();
        Xobj xobjLastAttr = lastAttr();
        if (xobjLastAttr != null) {
            iPosAfter = xobjLastAttr.posAfter();
            xobj = xobjLastAttr;
        } else {
            xobj = this;
            iPosAfter = 1;
        }
        xobj.insertCharsHelper(iPosAfter, str, 0, str.length(), true);
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public TypeStoreUser add_attribute_user(QName qName) {
        if (getAttr(qName) != null) {
            throw new IndexOutOfBoundsException();
        }
        this._locale.enter();
        try {
            return setAttr(qName, "").getUser();
        } finally {
            this._locale.exit();
        }
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public TypeStoreUser add_element_user(QName qName) {
        if (!isContainer()) {
            throw new IllegalStateException();
        }
        Xobj xobj = null;
        boolean z4 = false;
        QNameSet qNameSet = null;
        for (Xobj xobj2 = this._lastChild; xobj2 != null; xobj2 = xobj2._prevSibling) {
            if (xobj2.isContainer()) {
                if (xobj2._name.equals(qName)) {
                    break;
                }
                if (!z4) {
                    qNameSet = this._user.get_element_ending_delimiters(qName);
                    z4 = true;
                }
                if (qNameSet == null || qNameSet.contains(xobj2._name)) {
                    xobj = xobj2;
                }
            }
        }
        return xobj == null ? insertElement(qName, this, -1) : insertElement(qName, xobj, 0);
    }

    public final Xobj appendXobj(Xobj xobj) {
        boolean z4 = $assertionsDisabled;
        if (!z4 && this._locale != xobj._locale) {
            throw new AssertionError();
        }
        if (!z4 && xobj.isRoot()) {
            throw new AssertionError();
        }
        if (!z4 && xobj._parent != null) {
            throw new AssertionError();
        }
        if (!z4 && xobj._prevSibling != null) {
            throw new AssertionError();
        }
        if (!z4 && xobj._nextSibling != null) {
            throw new AssertionError();
        }
        if (!z4 && this._lastChild != null && this._firstChild == null) {
            throw new AssertionError();
        }
        xobj._parent = this;
        Xobj xobj2 = this._lastChild;
        xobj._prevSibling = xobj2;
        if (xobj2 == null) {
            this._firstChild = xobj;
        } else {
            xobj2._nextSibling = xobj;
        }
        this._lastChild = xobj;
        return this;
    }

    public final void appendXobjs(Xobj xobj, Xobj xobj2) {
        boolean z4 = $assertionsDisabled;
        if (!z4 && this._locale != xobj._locale) {
            throw new AssertionError();
        }
        if (!z4 && xobj2._locale != xobj._locale) {
            throw new AssertionError();
        }
        if (!z4 && (xobj._parent != null || xobj2._parent != null)) {
            throw new AssertionError();
        }
        if (!z4 && xobj._prevSibling != null) {
            throw new AssertionError();
        }
        if (!z4 && xobj2._nextSibling != null) {
            throw new AssertionError();
        }
        if (!z4 && xobj.isRoot()) {
            throw new AssertionError();
        }
        Xobj xobj3 = this._lastChild;
        xobj._prevSibling = xobj3;
        if (xobj3 == null) {
            this._firstChild = xobj;
        } else {
            xobj3._nextSibling = xobj;
        }
        this._lastChild = xobj2;
        while (xobj != null) {
            xobj._parent = this;
            xobj = xobj._nextSibling;
        }
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public void array_setter(XmlObject[] xmlObjectArr, QName qName) {
        this._locale.enter();
        try {
            int length = xmlObjectArr.length;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i10 = 0; i10 < length; i10++) {
                XmlObject xmlObject = xmlObjectArr[i10];
                if (xmlObject == null) {
                    throw new IllegalArgumentException("Array element null");
                }
                if (xmlObject.isImmutable()) {
                    arrayList.add(null);
                    arrayList2.add(null);
                } else {
                    Xobj xobj = (Xobj) ((TypeStoreUser) xmlObjectArr[i10]).get_store();
                    Locale locale = xobj._locale;
                    Locale locale2 = this._locale;
                    if (locale == locale2) {
                        arrayList.add(xobj.copyNode(locale2));
                    } else {
                        locale.enter();
                        try {
                            arrayList.add(xobj.copyNode(this._locale));
                        } finally {
                            xobj._locale.exit();
                        }
                    }
                    arrayList2.add(xmlObjectArr[i10].schemaType());
                }
            }
            int iCount_elements = count_elements(qName);
            while (iCount_elements > length) {
                remove_element(qName, length);
                iCount_elements--;
            }
            while (length > iCount_elements) {
                add_element_user(qName);
                iCount_elements++;
            }
            if (!$assertionsDisabled && length != iCount_elements) {
                throw new AssertionError();
            }
            ArrayList arrayList3 = new ArrayList();
            find_all_element_users(qName, arrayList3);
            for (int i11 = 0; i11 < arrayList3.size(); i11++) {
                arrayList3.set(i11, (Xobj) ((TypeStoreUser) arrayList3.get(i11)).get_store());
            }
            if (!$assertionsDisabled && arrayList3.size() != iCount_elements) {
                throw new AssertionError();
            }
            Cur curTempCur = tempCur();
            for (int i12 = 0; i12 < iCount_elements; i12++) {
                Xobj xobj2 = (Xobj) arrayList3.get(i12);
                if (xmlObjectArr[i12].isImmutable()) {
                    xobj2.getObject().set(xmlObjectArr[i12]);
                } else {
                    Cur.moveNodeContents(xobj2, null, true);
                    curTempCur.moveTo(xobj2);
                    curTempCur.next();
                    Cur.moveNodeContents((Xobj) arrayList.get(i12), curTempCur, true);
                    xobj2.change_type((SchemaType) arrayList2.get(i12));
                }
            }
            curTempCur.release();
            this._locale.exit();
        } catch (Throwable th2) {
            this._locale.exit();
            throw th2;
        }
    }

    public final boolean bitIsClear(int i10) {
        return (this._bits & i10) == 0;
    }

    public final boolean bitIsSet(int i10) {
        return (this._bits & i10) != 0;
    }

    public final int cchAfter() {
        return this._cchAfter;
    }

    public final int cchLeft(int i10) {
        if (isRoot() && i10 == 0) {
            return 0;
        }
        Xobj denormal = getDenormal(i10);
        int iPosTemp = posTemp();
        int iPosAfter = denormal.posAfter();
        if (iPosTemp < iPosAfter) {
            iPosAfter = 1;
        }
        return iPosTemp - iPosAfter;
    }

    public final int cchRight(int i10) {
        if (!$assertionsDisabled && i10 >= posMax()) {
            throw new AssertionError();
        }
        if (i10 <= 0) {
            return 0;
        }
        return i10 < posAfter() ? (r0 - i10) - 1 : posMax() - i10;
    }

    public final int cchValue() {
        return this._cchValue;
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public TypeStoreUser change_type(SchemaType schemaType) {
        this._locale.enter();
        try {
            Cur curTempCur = tempCur();
            curTempCur.setType(schemaType, false);
            curTempCur.release();
            this._locale.exit();
            return getUser();
        } catch (Throwable th2) {
            this._locale.exit();
            throw th2;
        }
    }

    public final void clearBit(int i10) {
        this._bits = (~i10) & this._bits;
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public String compute_default_text() {
        if (isRoot()) {
            return null;
        }
        TypeStoreUser user = ensureParent().getUser();
        if (isAttr()) {
            return user.get_default_attribute_text(this._name);
        }
        String str = user.get_default_element_text(this._name);
        if (str != null) {
            return str;
        }
        TypeStoreVisitor typeStoreVisitorNew_visitor = user.new_visitor();
        if (typeStoreVisitorNew_visitor == null) {
            return null;
        }
        Xobj xobj = this._parent._firstChild;
        while (true) {
            if (xobj.isElem()) {
                typeStoreVisitorNew_visitor.visit(xobj._name);
                if (xobj == this) {
                    return typeStoreVisitorNew_visitor.get_default_text();
                }
            }
            xobj = xobj._nextSibling;
        }
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public int compute_flags() {
        if (isRoot()) {
            return 0;
        }
        TypeStoreUser user = ensureParent().getUser();
        if (isAttr()) {
            return user.get_attributeflags(this._name);
        }
        int i10 = user.get_elementflags(this._name);
        if (i10 != -1) {
            return i10;
        }
        TypeStoreVisitor typeStoreVisitorNew_visitor = user.new_visitor();
        if (typeStoreVisitorNew_visitor == null) {
            return 0;
        }
        Xobj xobj = this._parent._firstChild;
        while (true) {
            if (xobj.isElem()) {
                typeStoreVisitorNew_visitor.visit(xobj._name);
                if (xobj == this) {
                    return typeStoreVisitorNew_visitor.get_elementflags();
                }
            }
            xobj = xobj._nextSibling;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean contains(Cur cur) {
        if ($assertionsDisabled || cur.isNormal()) {
            return contains(cur._xobj, cur._pos);
        }
        throw new AssertionError();
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public TypeStoreUser copy(SchemaTypeLoader schemaTypeLoader, SchemaType schemaType, XmlOptions xmlOptions) {
        SchemaType schemaType2 = (SchemaType) XmlOptions.maskNull(xmlOptions).get(XmlOptions.DOCUMENT_TYPE);
        if (schemaType2 == null) {
            schemaType2 = schemaType == null ? XmlObject.type : schemaType;
        }
        Xobj xobjCreateDomDocumentRootXobj = (schemaType2.isDocumentType() || (schemaType2.isNoType() && (this instanceof DocumentXobj))) ? Cur.createDomDocumentRootXobj(locale(), false) : Cur.createDomDocumentRootXobj(locale(), true);
        this._locale.enter();
        try {
            Cur curTempCur = xobjCreateDomDocumentRootXobj.tempCur();
            curTempCur.setType(schemaType);
            curTempCur.release();
            this._locale.exit();
            return xobjCreateDomDocumentRootXobj.copy_contents_from(this);
        } catch (Throwable th2) {
            this._locale.exit();
            throw th2;
        }
    }

    public Xobj copyNode(Locale locale) {
        Xobj xobj = this;
        Xobj xobj2 = null;
        Xobj xobj3 = null;
        while (true) {
            xobj.ensureOccupancy();
            Xobj xobjNewNode = xobj.newNode(locale);
            xobjNewNode._srcValue = xobj._srcValue;
            xobjNewNode._offValue = xobj._offValue;
            xobjNewNode._cchValue = xobj._cchValue;
            xobjNewNode._srcAfter = xobj._srcAfter;
            xobjNewNode._offAfter = xobj._offAfter;
            xobjNewNode._cchAfter = xobj._cchAfter;
            if (xobj2 == null) {
                xobj3 = xobjNewNode;
            } else {
                xobj2.appendXobj(xobjNewNode);
            }
            Xobj xobjWalk = xobj.walk(this, true);
            if (xobjWalk == null) {
                xobj3._srcAfter = null;
                xobj3._offAfter = 0;
                xobj3._cchAfter = 0;
                return xobj3;
            }
            if (xobj == xobjWalk._parent) {
                xobj2 = xobjNewNode;
            } else {
                while (true) {
                    xobj = xobj._parent;
                    if (xobj != xobjWalk._parent) {
                        xobj2 = xobj2._parent;
                    }
                }
            }
            xobj = xobjWalk;
        }
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public TypeStoreUser copy_contents_from(TypeStore typeStore) {
        Xobj xobj = (Xobj) typeStore;
        if (xobj == this) {
            return getUser();
        }
        this._locale.enter();
        try {
            xobj._locale.enter();
            Cur curTempCur = tempCur();
            try {
                Cur curTempCur2 = xobj.tempCur();
                Map allNamespaces = Locale.getAllNamespaces(curTempCur2, null);
                curTempCur2.release();
                if (isAttr()) {
                    Cur curTempCur3 = xobj.tempCur();
                    String textValue = Locale.getTextValue(curTempCur3);
                    curTempCur3.release();
                    curTempCur.setValue(textValue);
                } else {
                    disconnectChildrenUsers();
                    boolean z4 = $assertionsDisabled;
                    if (!z4 && inhibitDisconnect()) {
                        throw new AssertionError();
                    }
                    setBit(1024);
                    QName xsiTypeName = isContainer() ? getXsiTypeName() : null;
                    Xobj xobjCopyNode = xobj.copyNode(this._locale);
                    Cur.moveNodeContents(this, null, true);
                    curTempCur.next();
                    Cur.moveNodeContents(xobjCopyNode, curTempCur, true);
                    curTempCur.moveTo(this);
                    if (xsiTypeName != null) {
                        curTempCur.setXsiType(xsiTypeName);
                    }
                    if (!z4 && !inhibitDisconnect()) {
                        throw new AssertionError();
                    }
                    clearBit(1024);
                }
                if (allNamespaces != null) {
                    if (!curTempCur.isContainer()) {
                        curTempCur.toParent();
                    }
                    Locale.applyNamespaces(curTempCur, allNamespaces);
                }
                curTempCur.release();
                xobj._locale.exit();
                this._locale.exit();
                return getUser();
            } catch (Throwable th2) {
                curTempCur.release();
                xobj._locale.exit();
                throw th2;
            }
        } catch (Throwable th3) {
            this._locale.exit();
            throw th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public int count_elements(QName qName) {
        return this._locale.count(this, qName, null);
    }

    public void disconnectChildrenUsers() {
        Xobj xobjWalk = walk(this, this._user == null);
        while (xobjWalk != null) {
            Xobj xobjWalk2 = xobjWalk.walk(this, xobjWalk._user != null);
            xobjWalk.disconnectUser();
            xobjWalk = xobjWalk2;
        }
    }

    public void disconnectNonRootUsers() {
        Xobj xobj = this;
        while (xobj != null) {
            Xobj xobjWalk = xobj.walk(this, xobj._user != null);
            if (!xobj.isRoot()) {
                xobj.disconnectUser();
            }
            xobj = xobjWalk;
        }
    }

    public void disconnectUser() {
        if (this._user == null || inhibitDisconnect()) {
            return;
        }
        ensureOccupancy();
        this._user.disconnect_store();
        this._user = null;
    }

    public final int domType() {
        return (this._bits & PsExtractor.VIDEO_STREAM_MASK) >> 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void dump(PrintStream printStream, Object obj) {
        Cur.dump(printStream, this, obj);
    }

    public final void ensureOccupancy() {
        boolean z4 = $assertionsDisabled;
        if (!z4 && !isValid()) {
            throw new AssertionError();
        }
        if (isVacant()) {
            if (!z4 && !isUserNode()) {
                throw new AssertionError();
            }
            clearBit(256);
            TypeStoreUser typeStoreUser = this._user;
            this._user = null;
            String strBuild_text = typeStoreUser.build_text(this);
            Locale locale = this._locale;
            long j10 = locale._versionAll;
            long j11 = locale._versionSansText;
            setValue(strBuild_text);
            if (!z4 && j11 != this._locale._versionSansText) {
                throw new AssertionError();
            }
            this._locale._versionAll = j10;
            if (!z4 && this._user != null) {
                throw new AssertionError();
            }
            this._user = typeStoreUser;
        }
    }

    public final Xobj ensureParent() {
        if (!$assertionsDisabled && this._parent == null && (isRoot() || cchAfter() != 0)) {
            throw new AssertionError();
        }
        Xobj xobj = this._parent;
        return xobj == null ? new DocumentFragXobj(this._locale).appendXobj(this) : xobj;
    }

    public final boolean entered() {
        return this._locale.entered();
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public XmlObject[] exec_query(String str, XmlOptions xmlOptions) throws XmlException {
        this._locale.enter();
        try {
            Cur curTempCur = tempCur();
            XmlObject[] xmlObjectArrObjectExecQuery = Query.objectExecQuery(curTempCur, str, xmlOptions);
            curTempCur.release();
            return xmlObjectArrObjectExecQuery;
        } finally {
            this._locale.exit();
        }
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public String fetch_text(int i10) {
        this._locale.enter();
        try {
            if (!$assertionsDisabled && (!isValid() || !isOccupied())) {
                throw new AssertionError();
            }
            String valueAsString = getValueAsString(i10);
            this._locale.exit();
            return valueAsString;
        } catch (Throwable th2) {
            this._locale.exit();
            throw th2;
        }
    }

    public final Xobj findXmlnsForPrefix(String str) {
        if (!$assertionsDisabled && (!isContainer() || str == null)) {
            throw new AssertionError();
        }
        while (this != null) {
            for (Xobj xobjFirstAttr = this.firstAttr(); xobjFirstAttr != null; xobjFirstAttr = xobjFirstAttr.nextAttr()) {
                if (xobjFirstAttr.isXmlns() && xobjFirstAttr.getXmlnsPrefix().equals(str)) {
                    return xobjFirstAttr;
                }
            }
            this = this._parent;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public void find_all_element_users(QName qName, List list) {
        for (Xobj xobj = this._firstChild; xobj != null; xobj = xobj._nextSibling) {
            if (xobj.isElem() && xobj._name.equals(qName)) {
                list.add(xobj.getUser());
            }
        }
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public TypeStoreUser find_attribute_user(QName qName) {
        Xobj attr = getAttr(qName);
        if (attr == null) {
            return null;
        }
        return attr.getUser();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public TypeStoreUser find_element_user(QName qName, int i10) {
        for (Xobj xobj = this._firstChild; xobj != null; xobj = xobj._nextSibling) {
            if (xobj.isElem() && xobj._name.equals(qName) && i10 - 1 < 0) {
                return xobj.getUser();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    @Override // org.apache.xmlbeans.impl.values.TypeStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean find_nil() {
        boolean z4 = false;
        if (isAttr()) {
            return false;
        }
        this._locale.enter();
        try {
            Xobj attr = getAttr(Locale._xsiNil);
            if (attr != null) {
                String valueAsString = attr.getValueAsString(3);
                if (!valueAsString.equals(a.f20365i)) {
                    if (valueAsString.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                        z4 = true;
                    }
                }
            }
            return z4;
        } finally {
            this._locale.exit();
        }
    }

    @Override // org.apache.xmlbeans.impl.values.NamespaceManager
    public String find_prefix_for_nsuri(String str, String str2) {
        this._locale.enter();
        try {
            return prefixForNamespace(str, str2, true);
        } finally {
            this._locale.exit();
        }
    }

    public final Xobj firstAttr() {
        Xobj xobj = this._firstChild;
        if (xobj == null || !xobj.isAttr()) {
            return null;
        }
        return this._firstChild;
    }

    public final Xobj getAttr(QName qName) {
        for (Xobj xobj = this._firstChild; xobj != null && xobj.isAttr(); xobj = xobj._nextSibling) {
            if (xobj._name.equals(qName)) {
                return xobj;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Object getChars(int i10, int i11, Cur cur) {
        Object chars = getChars(i10, i11);
        Locale locale = this._locale;
        cur._offSrc = locale._offSrc;
        cur._cchSrc = locale._cchSrc;
        return chars;
    }

    public String getCharsAfterAsString(int i10, int i11) {
        int i12 = i10 + this._cchValue + 2;
        if (i12 == posMax()) {
            i12 = -1;
        }
        return getCharsAsString(i12, i11, 1);
    }

    public String getCharsAsString(int i10, int i11, int i12) {
        if (cchRight(i10) == 0) {
            return "";
        }
        Object chars = getChars(i10, i11);
        if (i12 == 1) {
            Locale locale = this._locale;
            return CharUtil.getString(chars, locale._offSrc, locale._cchSrc);
        }
        Locale.ScrubBuffer scrubBuffer = Locale.getScrubBuffer(i12);
        Locale locale2 = this._locale;
        scrubBuffer.scrub(chars, locale2._offSrc, locale2._cchSrc);
        return scrubBuffer.getResultAsString();
    }

    public Object getCharsHelper(int i10, int i11) {
        Object obj;
        if (!$assertionsDisabled && (i11 <= 0 || cchRight(i10) < i11)) {
            throw new AssertionError();
        }
        int iPosAfter = posAfter();
        if (i10 >= iPosAfter) {
            obj = this._srcAfter;
            this._locale._offSrc = (this._offAfter + i10) - iPosAfter;
        } else {
            obj = this._srcValue;
            this._locale._offSrc = (this._offValue + i10) - 1;
        }
        this._locale._cchSrc = i11;
        return obj;
    }

    public String getCharsValueAsString(int i10, int i11) {
        return getCharsAsString(i10 + 1, i11, 1);
    }

    public final Xobj getDenormal(int i10) {
        Xobj xobj;
        Xobj xobjEnsureParent;
        int iPosMax;
        if (!$assertionsDisabled && isRoot() && i10 != -1 && i10 <= 0) {
            throw new AssertionError();
        }
        if (i10 != 0) {
            if (i10 == -1) {
                xobjEnsureParent = this._lastChild;
                if (xobjEnsureParent == null) {
                    i10 = posAfter() - 1;
                } else {
                    iPosMax = xobjEnsureParent.posMax();
                }
            }
            xobj = this;
            this._locale._posTemp = i10;
            return xobj;
        }
        xobjEnsureParent = this._prevSibling;
        if (xobjEnsureParent == null) {
            xobjEnsureParent = ensureParent();
            iPosMax = xobjEnsureParent.posAfter() - 1;
        } else {
            iPosMax = xobjEnsureParent.posMax();
        }
        int i11 = iPosMax;
        xobj = xobjEnsureParent;
        i10 = i11;
        this._locale._posTemp = i10;
        return xobj;
    }

    public abstract DomImpl.Dom getDom();

    public final int getDomZeroOneChildren() {
        DomImpl.CharNode charNode;
        if (this._firstChild == null && this._srcValue == null && this._charNodesValue == null) {
            return 0;
        }
        Xobj xobj = this._lastChild;
        if (xobj != null && xobj.isAttr()) {
            Xobj xobj2 = this._lastChild;
            if (xobj2._charNodesAfter == null && xobj2._srcAfter == null && this._srcValue == null && this._charNodesValue == null) {
                return 0;
            }
        }
        Xobj xobj3 = this._firstChild;
        if (xobj3 == this._lastChild && xobj3 != null && !xobj3.isAttr() && this._srcValue == null && this._charNodesValue == null && this._firstChild._srcAfter == null) {
            return 1;
        }
        if (this._firstChild == null && this._srcValue != null && ((charNode = this._charNodesValue) == null || (charNode._next == null && charNode._cch == this._cchValue))) {
            return 1;
        }
        Xobj xobjLastAttr = lastAttr();
        Xobj xobj4 = xobjLastAttr == null ? null : xobjLastAttr._nextSibling;
        return (xobjLastAttr != null && xobjLastAttr._srcAfter == null && xobj4 != null && xobj4._srcAfter == null && xobj4._nextSibling == null) ? 1 : 2;
    }

    public final Cur getEmbedded() {
        this._locale.embedCurs();
        return this._embedded;
    }

    public Object getFirstChars() {
        ensureOccupancy();
        if (this._cchValue > 0) {
            return getChars(1, -1);
        }
        Xobj xobjLastAttr = lastAttr();
        if (xobjLastAttr != null && xobjLastAttr._cchAfter > 0) {
            return xobjLastAttr.getChars(xobjLastAttr.posAfter(), -1);
        }
        Locale locale = this._locale;
        locale._offSrc = 0;
        locale._cchSrc = 0;
        return null;
    }

    @Override // org.apache.xmlbeans.impl.common.PrefixResolver
    public String getNamespaceForPrefix(String str) {
        return namespaceForPrefix(str, true);
    }

    public final Xobj getNormal(int i10) {
        Xobj xobjEnsureParent;
        if (!$assertionsDisabled && i10 != -1 && (i10 < 0 || i10 > posMax())) {
            throw new AssertionError();
        }
        if (i10 == posMax()) {
            Xobj xobj = this._nextSibling;
            if (xobj != null) {
                xobjEnsureParent = xobj;
                i10 = 0;
            } else {
                xobjEnsureParent = ensureParent();
                i10 = -1;
            }
        } else if (i10 == posAfter() - 1) {
            xobjEnsureParent = this;
            i10 = -1;
        } else {
            xobjEnsureParent = this;
        }
        this._locale._posTemp = i10;
        return xobjEnsureParent;
    }

    public final XmlObject getObject() {
        if (isUserNode()) {
            return (XmlObject) getUser();
        }
        return null;
    }

    public final QName getQName() {
        return this._name;
    }

    public String getString(int i10, int i11) {
        String string;
        int iCchRight = cchRight(i10);
        if (iCchRight == 0) {
            return "";
        }
        if (i11 < 0 || i11 > iCchRight) {
            i11 = iCchRight;
        }
        int iPosAfter = posAfter();
        if (!$assertionsDisabled && i10 <= 0) {
            throw new AssertionError();
        }
        if (i10 >= iPosAfter) {
            string = CharUtil.getString(this._srcAfter, (this._offAfter + i10) - iPosAfter, i11);
            if (i10 == iPosAfter && i11 == this._cchAfter) {
                this._srcAfter = string;
                this._offAfter = 0;
            }
        } else {
            string = CharUtil.getString(this._srcValue, (this._offValue + i10) - 1, i11);
            if (i10 == 1 && i11 == this._cchValue) {
                this._srcValue = string;
                this._offValue = 0;
            }
        }
        return string;
    }

    public final TypeStoreUser getUser() {
        boolean z4 = $assertionsDisabled;
        if (!z4 && !isUserNode()) {
            throw new AssertionError();
        }
        if (!z4 && this._user == null && (isRoot() || isStableUser())) {
            throw new AssertionError();
        }
        if (this._user == null) {
            Xobj xobj = this._parent;
            TypeStoreUser typeStoreUserCreateTypeStoreUser = xobj == null ? ((TypeStoreUserFactory) XmlBeans.NO_TYPE).createTypeStoreUser() : xobj.getUser();
            TypeStoreUser typeStoreUserCreate_element_user = isElem() ? typeStoreUserCreateTypeStoreUser.create_element_user(this._name, getXsiTypeName()) : typeStoreUserCreateTypeStoreUser.create_attribute_user(this._name);
            this._user = typeStoreUserCreate_element_user;
            typeStoreUserCreate_element_user.attach_store(this);
        }
        return this._user;
    }

    public final QName getValueAsQName() {
        String strSubstring;
        if (!$assertionsDisabled && hasChildren()) {
            throw new AssertionError();
        }
        String valueAsString = getValueAsString(3);
        int iIndexOf = valueAsString.indexOf(58);
        if (iIndexOf >= 0) {
            strSubstring = valueAsString.substring(0, iIndexOf);
            valueAsString = valueAsString.substring(iIndexOf + 1);
        } else {
            strSubstring = "";
        }
        String strNamespaceForPrefix = namespaceForPrefix(strSubstring, true);
        if (strNamespaceForPrefix == null) {
            return null;
        }
        return new QName(strNamespaceForPrefix, valueAsString);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getValueAsString(int i10) {
        if (hasChildren()) {
            Locale.ScrubBuffer scrubBuffer = Locale.getScrubBuffer(i10);
            Cur curTempCur = tempCur();
            curTempCur.push();
            curTempCur.next();
            while (!curTempCur.isAtEndOfLastPush()) {
                if (curTempCur.isText()) {
                    scrubBuffer.scrub(curTempCur.getChars(-1), curTempCur._offSrc, curTempCur._cchSrc);
                }
                if (curTempCur.isComment() || curTempCur.isProcinst()) {
                    curTempCur.skip();
                } else {
                    curTempCur.next();
                }
            }
            String resultAsString = scrubBuffer.getResultAsString();
            curTempCur.release();
            return resultAsString;
        }
        Object firstChars = getFirstChars();
        if (i10 != 1) {
            Locale.ScrubBuffer scrubBuffer2 = Locale.getScrubBuffer(i10);
            Locale locale = this._locale;
            scrubBuffer2.scrub(firstChars, locale._offSrc, locale._cchSrc);
            return scrubBuffer2.getResultAsString();
        }
        Locale locale2 = this._locale;
        String string = CharUtil.getString(firstChars, locale2._offSrc, locale2._cchSrc);
        int length = string.length();
        if (length > 0) {
            Xobj xobjLastAttr = lastAttr();
            if (!$assertionsDisabled) {
                if ((xobjLastAttr == null ? this._cchValue : xobjLastAttr._cchAfter) != length) {
                    throw new AssertionError();
                }
            }
            if (xobjLastAttr != null) {
                xobjLastAttr._srcAfter = string;
                xobjLastAttr._offAfter = 0;
            } else {
                this._srcValue = string;
                this._offValue = 0;
            }
        }
        return string;
    }

    public final String getXmlnsPrefix() {
        return Locale.xmlnsPrefix(this._name);
    }

    public final String getXmlnsUri() {
        return getValueAsString();
    }

    public final QName getXsiTypeName() {
        if (!$assertionsDisabled && !isContainer()) {
            throw new AssertionError();
        }
        Xobj attr = getAttr(Locale._xsiType);
        if (attr == null) {
            return null;
        }
        return attr.getValueAsQName();
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public XmlLocale get_locale() {
        return this._locale;
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public Object get_root_object() {
        return this._locale;
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public SchemaField get_schema_field() {
        boolean z4 = $assertionsDisabled;
        if (!z4 && !isValid()) {
            throw new AssertionError();
        }
        if (isRoot()) {
            return null;
        }
        TypeStoreUser user = ensureParent().getUser();
        if (isAttr()) {
            return user.get_attribute_field(this._name);
        }
        if (!z4 && !isElem()) {
            throw new AssertionError();
        }
        TypeStoreVisitor typeStoreVisitorNew_visitor = user.new_visitor();
        if (typeStoreVisitorNew_visitor == null) {
            return null;
        }
        Xobj xobj = this._parent._firstChild;
        while (true) {
            if (xobj.isElem()) {
                typeStoreVisitorNew_visitor.visit(xobj._name);
                if (xobj == this) {
                    return typeStoreVisitorNew_visitor.get_schema_field();
                }
            }
            xobj = xobj._nextSibling;
        }
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public SchemaTypeLoader get_schematypeloader() {
        return this._locale._schemaTypeLoader;
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public QName get_xsi_type() {
        return getXsiTypeName();
    }

    public final boolean hasAttrs() {
        Xobj xobj = this._firstChild;
        return xobj != null && xobj.isAttr();
    }

    public final boolean hasChildren() {
        Xobj xobj = this._lastChild;
        return (xobj == null || xobj.isAttr()) ? false : true;
    }

    public final boolean hasTextEnsureOccupancy() {
        ensureOccupancy();
        return hasTextNoEnsureOccupancy();
    }

    public final boolean hasTextNoEnsureOccupancy() {
        if (this._cchValue > 0) {
            return true;
        }
        Xobj xobjLastAttr = lastAttr();
        return xobjLastAttr != null && xobjLastAttr._cchAfter > 0;
    }

    public final boolean inChars(int i10, Xobj xobj, int i11, int i12, boolean z4) {
        int i13;
        boolean z7 = $assertionsDisabled;
        if (!z7 && (i10 <= 0 || i10 >= posMax() || i10 == posAfter() - 1 || i12 <= 0)) {
            throw new AssertionError();
        }
        if (!z7 && !xobj.isNormal(i11)) {
            throw new AssertionError();
        }
        if (!z4) {
            i13 = 0;
        } else {
            if (xobj.isRoot() && i11 == 0) {
                return false;
            }
            xobj = xobj.getDenormal(i11);
            i11 = xobj.posTemp();
            i13 = 1;
        }
        if (xobj == this && i11 >= i10) {
            if (i12 < 0) {
                i12 = cchRight(i10);
            }
            if (i11 < i10 + i12 + i13) {
                return true;
            }
        }
        return false;
    }

    public final boolean inhibitDisconnect() {
        return bitIsSet(1024);
    }

    public final void insertCharsHelper(int i10, Object obj, int i11, int i12, boolean z4) {
        Xobj xobj;
        boolean z7 = $assertionsDisabled;
        if (!z7 && i10 <= 0) {
            throw new AssertionError();
        }
        if (!z7 && i10 < posAfter() && !isOccupied()) {
            throw new AssertionError();
        }
        int iPosAfter = posAfter();
        if (i10 - (i10 < iPosAfter ? 1 : 2) < this._cchValue + this._cchAfter) {
            for (Cur embedded = getEmbedded(); embedded != null; embedded = embedded._next) {
                int i13 = embedded._pos;
                if (i13 >= i10) {
                    embedded._pos = i13 + i12;
                }
            }
            for (Bookmark bookmark = this._bookmarks; bookmark != null; bookmark = bookmark._next) {
                int i14 = bookmark._pos;
                if (i14 >= i10) {
                    bookmark._pos = i14 + i12;
                }
            }
        }
        CharUtil charUtil = this._locale.getCharUtil();
        if (i10 < iPosAfter) {
            this._srcValue = charUtil.insertChars(i10 - 1, this._srcValue, this._offValue, this._cchValue, obj, i11, i12);
            this._offValue = charUtil._offSrc;
            this._cchValue = charUtil._cchSrc;
            if (z4) {
                invalidateUser();
                invalidateSpecialAttr(null);
                return;
            }
            return;
        }
        this._srcAfter = charUtil.insertChars(i10 - iPosAfter, this._srcAfter, this._offAfter, this._cchAfter, obj, i11, i12);
        this._offAfter = charUtil._offSrc;
        this._cchAfter = charUtil._cchSrc;
        if (!z4 || (xobj = this._parent) == null) {
            return;
        }
        xobj.invalidateUser();
    }

    public final Xobj insertXobj(Xobj xobj) {
        boolean z4 = $assertionsDisabled;
        if (!z4 && this._locale != xobj._locale) {
            throw new AssertionError();
        }
        if (!z4 && (xobj.isRoot() || isRoot())) {
            throw new AssertionError();
        }
        if (!z4 && xobj._parent != null) {
            throw new AssertionError();
        }
        if (!z4 && xobj._prevSibling != null) {
            throw new AssertionError();
        }
        if (!z4 && xobj._nextSibling != null) {
            throw new AssertionError();
        }
        ensureParent();
        xobj._parent = this._parent;
        xobj._prevSibling = this._prevSibling;
        xobj._nextSibling = this;
        Xobj xobj2 = this._prevSibling;
        if (xobj2 != null) {
            xobj2._nextSibling = xobj;
        } else {
            this._parent._firstChild = xobj;
        }
        this._prevSibling = xobj;
        return this;
    }

    public final void insertXobjs(Xobj xobj, Xobj xobj2) {
        boolean z4 = $assertionsDisabled;
        if (!z4 && this._locale != xobj._locale) {
            throw new AssertionError();
        }
        if (!z4 && xobj2._locale != xobj._locale) {
            throw new AssertionError();
        }
        if (!z4 && (xobj._parent != null || xobj2._parent != null)) {
            throw new AssertionError();
        }
        if (!z4 && xobj._prevSibling != null) {
            throw new AssertionError();
        }
        if (!z4 && xobj2._nextSibling != null) {
            throw new AssertionError();
        }
        xobj._prevSibling = this._prevSibling;
        xobj2._nextSibling = this;
        Xobj xobj3 = this._prevSibling;
        if (xobj3 != null) {
            xobj3._nextSibling = xobj;
        } else {
            this._parent._firstChild = xobj;
        }
        this._prevSibling = xobj2;
        while (xobj != this) {
            xobj._parent = this._parent;
            xobj = xobj._nextSibling;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public TypeStoreUser insert_element_user(QName qName, int i10) {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (!isContainer()) {
            throw new IllegalStateException();
        }
        Xobj xobjFindNthChildElem = this._locale.findNthChildElem(this, qName, null, i10);
        if (xobjFindNthChildElem != null) {
            return insertElement(qName, xobjFindNthChildElem, 0);
        }
        if (i10 <= this._locale.count(this, qName, null) + 1) {
            return add_element_user(qName);
        }
        throw new IndexOutOfBoundsException();
    }

    public void invalidateNil() {
        TypeStoreUser typeStoreUser = this._user;
        if (typeStoreUser != null) {
            typeStoreUser.invalidate_nilvalue();
        }
    }

    public final void invalidateSpecialAttr(Xobj xobj) {
        if (isAttr()) {
            if (this._name.equals(Locale._xsiType)) {
                Xobj xobj2 = this._parent;
                if (xobj2 != null) {
                    xobj2.disconnectNonRootUsers();
                }
                if (xobj != null) {
                    xobj.disconnectNonRootUsers();
                }
            }
            if (this._name.equals(Locale._xsiNil)) {
                Xobj xobj3 = this._parent;
                if (xobj3 != null) {
                    xobj3.invalidateNil();
                }
                if (xobj != null) {
                    xobj.invalidateNil();
                }
            }
        }
    }

    public final void invalidateUser() {
        boolean z4 = $assertionsDisabled;
        if (!z4 && !isValid()) {
            throw new AssertionError();
        }
        if (!z4 && this._user != null && !isUserNode()) {
            throw new AssertionError();
        }
        TypeStoreUser typeStoreUser = this._user;
        if (typeStoreUser != null) {
            typeStoreUser.invalidate_value();
        }
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public void invalidate_nil() {
        if (isAttr()) {
            return;
        }
        this._locale.enter();
        try {
            if (this._user.build_nil()) {
                setAttr(Locale._xsiNil, a.f20365i);
            } else {
                removeAttr(Locale._xsiNil);
            }
            this._locale.exit();
        } catch (Throwable th2) {
            this._locale.exit();
            throw th2;
        }
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public void invalidate_text() {
        this._locale.enter();
        try {
            boolean z4 = $assertionsDisabled;
            if (!z4 && !isValid()) {
                throw new AssertionError();
            }
            if (isOccupied()) {
                if (hasTextNoEnsureOccupancy() || hasChildren()) {
                    TypeStoreUser typeStoreUser = this._user;
                    this._user = null;
                    Cur curTempCur = tempCur();
                    curTempCur.moveNodeContents(null, false);
                    curTempCur.release();
                    if (!z4 && this._user != null) {
                        throw new AssertionError();
                    }
                    this._user = typeStoreUser;
                }
                setBit(256);
            }
            if (!z4 && !isValid()) {
                throw new AssertionError();
            }
        } finally {
            this._locale.exit();
        }
    }

    public final boolean isAttr() {
        return kind() == 3;
    }

    public final boolean isCharNodesAfterUsable() {
        if (this._srcAfter == null) {
            return false;
        }
        DomImpl.CharNode charNode = this._charNodesAfter;
        if (charNode != null && charNode._next == null && charNode._cch == this._cchAfter) {
            return true;
        }
        DomImpl.CharNode charNodeUpdateCharNodes = Cur.updateCharNodes(this._locale, this, charNode, this._cchAfter);
        this._charNodesAfter = charNodeUpdateCharNodes;
        return charNodeUpdateCharNodes != null;
    }

    public final boolean isCharNodesValueUsable() {
        if (!isExistingCharNodesValueUsable()) {
            DomImpl.CharNode charNodeUpdateCharNodes = Cur.updateCharNodes(this._locale, this, this._charNodesValue, this._cchValue);
            this._charNodesValue = charNodeUpdateCharNodes;
            if (charNodeUpdateCharNodes == null) {
                return false;
            }
        }
        return true;
    }

    public final boolean isComment() {
        return kind() == 4;
    }

    public final boolean isContainer() {
        return Cur.kindIsContainer(kind());
    }

    public final boolean isElem() {
        return kind() == 2;
    }

    public final boolean isExistingCharNodesValueUsable() {
        DomImpl.CharNode charNode;
        return this._srcValue != null && (charNode = this._charNodesValue) != null && charNode._next == null && charNode._cch == this._cchValue;
    }

    public final boolean isFirstChildPtrDomUsable() {
        Xobj xobj = this._firstChild;
        if (xobj == null && this._srcValue == null && this._charNodesValue == null) {
            return true;
        }
        if (xobj == null || xobj.isAttr() || this._srcValue != null || this._charNodesValue != null) {
            return false;
        }
        if ($assertionsDisabled || (this._firstChild instanceof NodeXobj)) {
            return true;
        }
        throw new AssertionError("wrong node type");
    }

    public final boolean isInSameTree(Xobj xobj) {
        if (this._locale != xobj._locale) {
            return false;
        }
        Xobj xobj2 = this;
        while (xobj2 != xobj) {
            Xobj xobj3 = xobj2._parent;
            if (xobj3 == null) {
                while (xobj != this) {
                    Xobj xobj4 = xobj._parent;
                    if (xobj4 == null) {
                        return xobj == xobj2;
                    }
                    xobj = xobj4;
                }
                return true;
            }
            xobj2 = xobj3;
        }
        return true;
    }

    public final boolean isJustAfterEnd(Xobj xobj, int i10) {
        if (!$assertionsDisabled && !xobj.isNormal(i10)) {
            throw new AssertionError();
        }
        if (xobj.isRoot() && i10 == 0) {
            return false;
        }
        if (xobj == this) {
            if (i10 != posAfter()) {
                return false;
            }
        } else if (xobj.getDenormal(i10) != this || xobj.posTemp() != posAfter()) {
            return false;
        }
        return true;
    }

    public final boolean isNextSiblingPtrDomUsable() {
        Xobj xobj;
        if (this._charNodesAfter != null || this._srcAfter != null) {
            return false;
        }
        if ($assertionsDisabled || (xobj = this._nextSibling) == null || (xobj instanceof NodeXobj)) {
            return true;
        }
        throw new AssertionError("wrong node type");
    }

    public final boolean isNormal(int i10) {
        Xobj xobj;
        if (!isValid()) {
            return false;
        }
        if (i10 == -1 || i10 == 0) {
            return true;
        }
        if (i10 < 0 || i10 >= posMax()) {
            return false;
        }
        if (i10 >= posAfter()) {
            if (isRoot()) {
                return false;
            }
            Xobj xobj2 = this._nextSibling;
            if ((xobj2 != null && xobj2.isAttr()) || (xobj = this._parent) == null || !xobj.isContainer()) {
                return false;
            }
        }
        return i10 != posAfter() - 1;
    }

    public final boolean isNormalAttr() {
        return isAttr() && !Locale.isXmlns(this._name);
    }

    public final boolean isOccupied() {
        return bitIsClear(256);
    }

    public final boolean isProcinst() {
        return kind() == 5;
    }

    public final boolean isRoot() {
        return kind() == 1;
    }

    public final boolean isStableUser() {
        return bitIsSet(512);
    }

    public final boolean isUserNode() {
        int iKind = kind();
        if (iKind == 2 || iKind == 1) {
            return true;
        }
        return iKind == 3 && !isXmlns();
    }

    public final boolean isVacant() {
        return bitIsSet(256);
    }

    public final boolean isValid() {
        if (isVacant()) {
            return this._cchValue == 0 && this._user != null;
        }
        return true;
    }

    public final boolean isXmlns() {
        return isAttr() && Locale.isXmlns(this._name);
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public boolean is_attribute() {
        if ($assertionsDisabled || isValid()) {
            return isAttr();
        }
        throw new AssertionError();
    }

    public final int kind() {
        return this._bits & 15;
    }

    public final Xobj lastAttr() {
        Xobj xobj = this._firstChild;
        if (xobj == null || !xobj.isAttr()) {
            return null;
        }
        Xobj xobj2 = this._firstChild;
        while (true) {
            Xobj xobj3 = xobj2._nextSibling;
            if (xobj3 == null || !xobj3.isAttr()) {
                break;
            }
            xobj2 = xobj2._nextSibling;
        }
        return xobj2;
    }

    public final Locale locale() {
        return this._locale;
    }

    public final String namespaceForPrefix(String str, boolean z4) {
        if (str == null) {
            str = "";
        }
        if (str.equals("xml")) {
            return "http://www.w3.org/XML/1998/namespace";
        }
        if (str.equals("xmlns")) {
            return "http://www.w3.org/2000/xmlns/";
        }
        while (this != null) {
            for (Xobj xobj = this._firstChild; xobj != null && xobj.isAttr(); xobj = xobj._nextSibling) {
                if (xobj.isXmlns() && xobj.getXmlnsPrefix().equals(str)) {
                    return xobj.getXmlnsUri();
                }
            }
            this = this._parent;
        }
        if (z4 && str.length() == 0) {
            return "";
        }
        return null;
    }

    public abstract Xobj newNode(Locale locale);

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public XmlCursor new_cursor() {
        this._locale.enter();
        try {
            Cur curTempCur = tempCur();
            Cursor cursor = new Cursor(curTempCur);
            curTempCur.release();
            return cursor;
        } finally {
            this._locale.exit();
        }
    }

    public final Xobj nextAttr() {
        Xobj xobj = this._firstChild;
        if (xobj != null && xobj.isAttr()) {
            return this._firstChild;
        }
        Xobj xobj2 = this._nextSibling;
        if (xobj2 == null || !xobj2.isAttr()) {
            return null;
        }
        return this._nextSibling;
    }

    public final int nodeType() {
        return domType();
    }

    public final int posAfter() {
        return this._cchValue + 2;
    }

    public final int posMax() {
        return this._cchValue + 2 + this._cchAfter;
    }

    public final int posTemp() {
        return this._locale._posTemp;
    }

    public final String prefixForNamespace(String str, String str2, boolean z4) {
        if (str == null) {
            str = "";
        }
        if (str.equals("http://www.w3.org/XML/1998/namespace")) {
            return "xml";
        }
        if (str.equals("http://www.w3.org/2000/xmlns/")) {
            return "xmlns";
        }
        Xobj xobjEnsureParent = this;
        while (!xobjEnsureParent.isContainer()) {
            xobjEnsureParent = xobjEnsureParent.ensureParent();
        }
        if (str.length() == 0) {
            Xobj xobjFindXmlnsForPrefix = xobjEnsureParent.findXmlnsForPrefix("");
            if (xobjFindXmlnsForPrefix != null && xobjFindXmlnsForPrefix.getXmlnsUri().length() != 0) {
                if (!z4) {
                    return null;
                }
                xobjEnsureParent.setAttr(this._locale.createXmlns(null), "");
            }
            return "";
        }
        for (Xobj xobj = xobjEnsureParent; xobj != null; xobj = xobj._parent) {
            for (Xobj xobjFirstAttr = xobj.firstAttr(); xobjFirstAttr != null; xobjFirstAttr = xobjFirstAttr.nextAttr()) {
                if (xobjFirstAttr.isXmlns() && xobjFirstAttr.getXmlnsUri().equals(str) && xobjEnsureParent.findXmlnsForPrefix(xobjFirstAttr.getXmlnsPrefix()) == xobjFirstAttr) {
                    return xobjFirstAttr.getXmlnsPrefix();
                }
            }
        }
        if (!z4) {
            return null;
        }
        if (str2 != null && (str2.length() == 0 || str2.toLowerCase().startsWith("xml") || xobjEnsureParent.findXmlnsForPrefix(str2) != null)) {
            str2 = null;
        }
        if (str2 == null) {
            String strSuggestPrefix = QNameHelper.suggestPrefix(str);
            int i10 = 1;
            str2 = strSuggestPrefix;
            while (xobjEnsureParent.findXmlnsForPrefix(str2) != null) {
                StringBuffer stringBufferJ = C0594m2.j(strSuggestPrefix);
                stringBufferJ.append(i10);
                str2 = stringBufferJ.toString();
                i10++;
            }
        }
        for (Xobj xobj2 = xobjEnsureParent; !xobj2.isRoot() && !xobj2.ensureParent().isRoot(); xobj2 = xobj2._parent) {
        }
        xobjEnsureParent.setAttr(this._locale.createXmlns(str2), str);
        return str2;
    }

    public final boolean removeAttr(QName qName) {
        if (!$assertionsDisabled && !isContainer()) {
            throw new AssertionError();
        }
        Xobj attr = getAttr(qName);
        if (attr == null) {
            return false;
        }
        Cur curTempCur = attr.tempCur();
        while (true) {
            curTempCur.moveNode(null);
            Xobj attr2 = getAttr(qName);
            if (attr2 == null) {
                curTempCur.release();
                return true;
            }
            curTempCur.moveTo(attr2);
        }
    }

    public final void removeCharsHelper(int i10, int i11, Xobj xobj, int i12, boolean z4, boolean z7) {
        Xobj xobj2;
        int i13;
        int i14;
        boolean z10 = $assertionsDisabled;
        if (!z10 && (i10 <= 0 || i10 >= posMax() || i10 == posAfter() - 1)) {
            throw new AssertionError();
        }
        if (!z10 && i11 <= 0) {
            throw new AssertionError();
        }
        if (!z10 && cchRight(i10) < i11) {
            throw new AssertionError();
        }
        if (!z10 && z4 && xobj == null) {
            throw new AssertionError();
        }
        Cur embedded = getEmbedded();
        while (embedded != null) {
            Cur cur = embedded._next;
            if (!$assertionsDisabled && embedded._xobj != this) {
                throw new AssertionError();
            }
            int i15 = embedded._pos;
            if (i15 >= i10 && i15 < i10 + i11) {
                if (z4) {
                    embedded.moveToNoCheck(xobj, (i15 + i12) - i10);
                } else {
                    embedded.nextChars((i11 - i15) + i10);
                }
            }
            if (embedded._xobj == this && (i14 = embedded._pos) >= i10 + i11) {
                embedded._pos = i14 - i11;
            }
            embedded = cur;
        }
        for (Bookmark bookmark = this._bookmarks; bookmark != null; bookmark = bookmark._next) {
            boolean z11 = $assertionsDisabled;
            if (!z11 && bookmark._xobj != this) {
                throw new AssertionError();
            }
            int i16 = bookmark._pos;
            if (i16 >= i10 && i16 < i10 + i11) {
                if (!z11 && xobj == null) {
                    throw new AssertionError();
                }
                bookmark.moveTo(xobj, (i16 + i12) - i10);
            }
            if (bookmark._xobj == this && (i13 = bookmark._pos) >= i10 + i11) {
                bookmark._pos = i13 - i11;
            }
        }
        int iPosAfter = posAfter();
        CharUtil charUtil = this._locale.getCharUtil();
        if (i10 < iPosAfter) {
            this._srcValue = charUtil.removeChars(i10 - 1, i11, this._srcValue, this._offValue, this._cchValue);
            this._offValue = charUtil._offSrc;
            this._cchValue = charUtil._cchSrc;
            if (z7) {
                invalidateUser();
                invalidateSpecialAttr(null);
                return;
            }
            return;
        }
        this._srcAfter = charUtil.removeChars(i10 - iPosAfter, i11, this._srcAfter, this._offAfter, this._cchAfter);
        this._offAfter = charUtil._offSrc;
        this._cchAfter = charUtil._cchSrc;
        if (!z7 || (xobj2 = this._parent) == null) {
            return;
        }
        xobj2.invalidateUser();
    }

    public final Xobj removeXobj() {
        Xobj xobj = this._parent;
        if (xobj != null) {
            if (xobj._firstChild == this) {
                xobj._firstChild = this._nextSibling;
            }
            if (xobj._lastChild == this) {
                xobj._lastChild = this._prevSibling;
            }
            Xobj xobj2 = this._prevSibling;
            if (xobj2 != null) {
                xobj2._nextSibling = this._nextSibling;
            }
            Xobj xobj3 = this._nextSibling;
            if (xobj3 != null) {
                xobj3._prevSibling = xobj2;
            }
            this._parent = null;
            this._prevSibling = null;
            this._nextSibling = null;
        }
        return this;
    }

    public final void removeXobjs(Xobj xobj, Xobj xobj2) {
        boolean z4 = $assertionsDisabled;
        if (!z4 && xobj2._locale != xobj._locale) {
            throw new AssertionError();
        }
        if (!z4 && xobj._parent != this) {
            throw new AssertionError();
        }
        if (!z4 && xobj2._parent != this) {
            throw new AssertionError();
        }
        if (this._firstChild == xobj) {
            this._firstChild = xobj2._nextSibling;
        }
        if (this._lastChild == xobj2) {
            this._lastChild = xobj._prevSibling;
        }
        Xobj xobj3 = xobj._prevSibling;
        if (xobj3 != null) {
            xobj3._nextSibling = xobj2._nextSibling;
        }
        Xobj xobj4 = xobj2._nextSibling;
        if (xobj4 != null) {
            xobj4._prevSibling = xobj3;
        }
        xobj._prevSibling = null;
        xobj2._nextSibling = null;
        while (xobj != null) {
            xobj._parent = null;
            xobj = xobj._nextSibling;
        }
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public void remove_attribute(QName qName) {
        this._locale.enter();
        try {
            if (removeAttr(qName)) {
            } else {
                throw new IndexOutOfBoundsException();
            }
        } finally {
            this._locale.exit();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public void remove_element(QName qName, int i10) {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (!isContainer()) {
            throw new IllegalStateException();
        }
        Xobj xobj = this._firstChild;
        while (xobj != null && (!xobj.isElem() || !xobj._name.equals(qName) || i10 - 1 >= 0)) {
            xobj = xobj._nextSibling;
        }
        removeElement(xobj);
    }

    public final Xobj setAttr(QName qName, String str) {
        if (!$assertionsDisabled && !isContainer()) {
            throw new AssertionError();
        }
        Cur curTempCur = tempCur();
        if (curTempCur.toAttr(qName)) {
            curTempCur.removeFollowingAttrs();
        } else {
            curTempCur.next();
            curTempCur.createAttr(qName);
        }
        curTempCur.setValue(str);
        Xobj xobj = curTempCur._xobj;
        curTempCur.release();
        return xobj;
    }

    public final void setBit(int i10) {
        this._bits = i10 | this._bits;
    }

    public final Bookmark setBookmark(int i10, Object obj, Object obj2) {
        if (!$assertionsDisabled && !isNormal(i10)) {
            throw new AssertionError();
        }
        for (Bookmark bookmark = this._bookmarks; bookmark != null; bookmark = bookmark._next) {
            if (i10 == bookmark._pos && obj == bookmark._key) {
                if (obj2 == null) {
                    this._bookmarks = bookmark.listRemove(this._bookmarks);
                    return null;
                }
                bookmark._value = obj2;
                return bookmark;
            }
        }
        if (obj2 == null) {
            return null;
        }
        Bookmark bookmark2 = new Bookmark();
        bookmark2._xobj = this;
        bookmark2._pos = i10;
        bookmark2._key = obj;
        bookmark2._value = obj2;
        this._bookmarks = bookmark2.listInsert(this._bookmarks);
        return bookmark2;
    }

    public final void setName(QName qName) {
        Xobj xobj;
        boolean z4 = $assertionsDisabled;
        if (!z4 && !isAttr() && !isElem() && !isProcinst()) {
            throw new AssertionError();
        }
        if (!z4 && qName == null) {
            throw new AssertionError();
        }
        if (this._name.equals(qName) && this._name.getPrefix().equals(qName.getPrefix())) {
            return;
        }
        this._locale.notifyChange();
        QName qName2 = this._name;
        this._name = qName;
        if (this instanceof NamedNodeXobj) {
            ((NamedNodeXobj) this)._canHavePrefixUri = true;
        }
        if (!isProcinst()) {
            if (!isAttr() || this._parent == null) {
                xobj = this;
            } else {
                QName qName3 = Locale._xsiType;
                xobj = (qName2.equals(qName3) || qName.equals(qName3)) ? this._parent : this;
                QName qName4 = Locale._xsiNil;
                if (qName2.equals(qName4) || qName.equals(qName4)) {
                    this._parent.invalidateNil();
                }
            }
            xobj.disconnectNonRootUsers();
        }
        Locale locale = this._locale;
        locale._versionAll++;
        locale._versionSansText++;
    }

    public void setStableType(SchemaType schemaType) {
        setStableUser(((TypeStoreUserFactory) schemaType).createTypeStoreUser());
    }

    public void setStableUser(TypeStoreUser typeStoreUser) {
        disconnectNonRootUsers();
        disconnectUser();
        if (!$assertionsDisabled && this._user != null) {
            throw new AssertionError();
        }
        this._user = typeStoreUser;
        typeStoreUser.attach_store(this);
        setBit(512);
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public void store_text(String str) {
        this._locale.enter();
        TypeStoreUser typeStoreUser = this._user;
        this._user = null;
        try {
            Cur curTempCur = tempCur();
            curTempCur.moveNodeContents(null, false);
            if (str != null && str.length() > 0) {
                curTempCur.next();
                curTempCur.insertString(str);
            }
            curTempCur.release();
            if (!$assertionsDisabled && this._user != null) {
                throw new AssertionError();
            }
            this._user = typeStoreUser;
            this._locale.exit();
        } catch (Throwable th2) {
            if (!$assertionsDisabled && this._user != null) {
                throw new AssertionError();
            }
            this._user = typeStoreUser;
            this._locale.exit();
            throw th2;
        }
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public TypeStoreUser substitute(QName qName, SchemaType schemaType) {
        this._locale.enter();
        try {
            Cur curTempCur = tempCur();
            curTempCur.setSubstitution(qName, schemaType, false);
            curTempCur.release();
            this._locale.exit();
            return getUser();
        } catch (Throwable th2) {
            this._locale.exit();
            throw th2;
        }
    }

    public final Cur tempCur() {
        Cur curTempCur = this._locale.tempCur();
        curTempCur.moveTo(this);
        return curTempCur;
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public void validate(ValidatorListener validatorListener) {
        this._locale.enter();
        try {
            Cur curTempCur = tempCur();
            new Validate(curTempCur, validatorListener);
            curTempCur.release();
        } finally {
            this._locale.exit();
        }
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public boolean validate_on_set() {
        if ($assertionsDisabled || isValid()) {
            return this._locale._validateOnSet;
        }
        throw new AssertionError();
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public void visit_elements(TypeStoreVisitor typeStoreVisitor) {
        throw new RuntimeException("Not implemeneted");
    }

    public final Xobj walk(Xobj xobj, boolean z4) {
        Xobj xobj2 = this._firstChild;
        if (xobj2 != null && z4) {
            return xobj2;
        }
        while (this != xobj) {
            Xobj xobj3 = this._nextSibling;
            if (xobj3 != null) {
                return xobj3;
            }
            this = this._parent;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public int count_elements(QNameSet qNameSet) {
        return this._locale.count(this, null, qNameSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void dump(PrintStream printStream) {
        Cur.dump(printStream, this, this);
    }

    public final boolean contains(Xobj xobj, int i10) {
        if (!$assertionsDisabled && !xobj.isNormal(i10)) {
            throw new AssertionError();
        }
        if (this == xobj) {
            if (i10 != -1) {
                return i10 > 0 && i10 < posAfter();
            }
            return true;
        }
        if (this._firstChild == null) {
            return false;
        }
        while (xobj != null) {
            if (xobj == this) {
                return true;
            }
            xobj = xobj._parent;
        }
        return false;
    }

    public void dump() {
        dump(System.out);
    }

    public Object getChars(int i10, int i11) {
        if (!$assertionsDisabled && !isNormal(i10)) {
            throw new AssertionError();
        }
        int iCchRight = cchRight(i10);
        if (i11 < 0 || i11 > iCchRight) {
            i11 = iCchRight;
        }
        if (i11 == 0) {
            Locale locale = this._locale;
            locale._offSrc = 0;
            locale._cchSrc = 0;
            return null;
        }
        return getCharsHelper(i10, i11);
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public void find_all_element_users(QNameSet qNameSet, List list) {
        for (Xobj xobj = this._firstChild; xobj != null; xobj = xobj._nextSibling) {
            if (xobj.isElem() && qNameSet.contains(xobj._name)) {
                list.add(xobj.getUser());
            }
        }
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public TypeStoreUser find_element_user(QNameSet qNameSet, int i10) {
        for (Xobj xobj = this._firstChild; xobj != null; xobj = xobj._nextSibling) {
            if (xobj.isElem() && qNameSet.contains(xobj._name) && i10 - 1 < 0) {
                return xobj.getUser();
            }
        }
        return null;
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public void remove_element(QNameSet qNameSet, int i10) {
        if (i10 >= 0) {
            if (isContainer()) {
                Xobj xobj = this._firstChild;
                while (xobj != null && (!xobj.isElem() || !qNameSet.contains(xobj._name) || i10 - 1 >= 0)) {
                    xobj = xobj._nextSibling;
                }
                removeElement(xobj);
                return;
            }
            throw new IllegalStateException();
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // org.apache.xmlbeans.impl.values.TypeStore
    public TypeStoreUser insert_element_user(QNameSet qNameSet, QName qName, int i10) {
        if (i10 >= 0) {
            if (isContainer()) {
                Xobj xobjFindNthChildElem = this._locale.findNthChildElem(this, null, qNameSet, i10);
                if (xobjFindNthChildElem == null) {
                    if (i10 <= this._locale.count(this, null, qNameSet) + 1) {
                        return add_element_user(qName);
                    }
                    throw new IndexOutOfBoundsException();
                }
                return insertElement(qName, xobjFindNthChildElem, 0);
            }
            throw new IllegalStateException();
        }
        throw new IndexOutOfBoundsException();
    }

    public String getValueAsString() {
        return getValueAsString(1);
    }
}
