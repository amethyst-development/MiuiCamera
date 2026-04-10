package org.apache.xmlbeans.impl.store;

import A.C0542c0;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.QNameSet;
import org.apache.xmlbeans.SchemaField;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.store.DomImpl;
import org.apache.xmlbeans.impl.store.Saver;
import org.apache.xmlbeans.impl.values.NamespaceManager;
import org.apache.xmlbeans.impl.values.TypeStore;
import org.apache.xmlbeans.impl.values.TypeStoreUser;
import org.apache.xmlbeans.impl.values.TypeStoreVisitor;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public final class Public2 {
    static final /* synthetic */ boolean $assertionsDisabled;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$store$Public2;

    public static class TestTypeStoreUser implements TypeStoreUser {
        private String _value;

        public TestTypeStoreUser(String str) {
            this._value = str;
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public void attach_store(TypeStore typeStore) {
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public boolean build_nil() {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public String build_text(NamespaceManager namespaceManager) {
            return this._value;
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public TypeStoreUser create_attribute_user(QName qName) {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public TypeStoreUser create_element_user(QName qName, QName qName2) {
            return new TestTypeStoreUser("ELEM");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public void disconnect_store() {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public SchemaField get_attribute_field(QName qName) {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public SchemaType get_attribute_type(QName qName) {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public int get_attributeflags(QName qName) {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public String get_default_attribute_text(QName qName) {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public String get_default_element_text(QName qName) {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public QNameSet get_element_ending_delimiters(QName qName) {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public SchemaType get_element_type(QName qName, QName qName2) {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public int get_elementflags(QName qName) {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public SchemaType get_schema_type() {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public TypeStore get_store() {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public void invalidate_element_order() {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public void invalidate_nilvalue() {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public void invalidate_value() {
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public boolean is_child_element_order_sensitive() {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public TypeStoreVisitor new_visitor() {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public boolean uses_invalidate_value() {
            throw new RuntimeException("Not impl");
        }

        @Override // org.apache.xmlbeans.impl.values.TypeStoreUser
        public void validate_now() {
            throw new RuntimeException("Not impl");
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$store$Public2 == null) {
            class$org$apache$xmlbeans$impl$store$Public2 = class$("org.apache.xmlbeans.impl.store.Public2");
        }
        $assertionsDisabled = true;
    }

    public static XmlCursor _newStore(Locale locale) {
        Cur curTempCur = locale.tempCur();
        curTempCur.createRoot();
        Cursor cursor = new Cursor(curTempCur);
        curTempCur.release();
        return cursor;
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static String compilePath(String str, XmlOptions xmlOptions) {
        return Path.compilePath(str, xmlOptions);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void dump(PrintStream printStream, DomImpl.Dom dom) {
        dom.dump(printStream);
    }

    public static XmlCursor getCursor(Node node) {
        XmlCursor xmlCursor;
        if (!$assertionsDisabled && !(node instanceof DomImpl.Dom)) {
            throw new AssertionError();
        }
        DomImpl.Dom dom = (DomImpl.Dom) node;
        Locale locale = dom.locale();
        if (locale.noSync()) {
            locale.enter();
            try {
                return DomImpl.getXmlCursor(dom);
            } finally {
            }
        }
        synchronized (locale) {
            try {
                locale.enter();
                try {
                    xmlCursor = DomImpl.getXmlCursor(dom);
                } finally {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xmlCursor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static DOMImplementation getDomImplementation() {
        return newLocale();
    }

    public static Node getNode(XMLStreamReader xMLStreamReader) {
        return Jsr173.nodeFromStream(xMLStreamReader);
    }

    public static XMLStreamReader getStream(Node node) {
        XMLStreamReader xmlStreamReader;
        if (!$assertionsDisabled && !(node instanceof DomImpl.Dom)) {
            throw new AssertionError();
        }
        DomImpl.Dom dom = (DomImpl.Dom) node;
        Locale locale = dom.locale();
        if (locale.noSync()) {
            locale.enter();
            try {
                return DomImpl.getXmlStreamReader(dom);
            } finally {
            }
        }
        synchronized (locale) {
            try {
                locale.enter();
                try {
                    xmlStreamReader = DomImpl.getXmlStreamReader(dom);
                } finally {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xmlStreamReader;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Locale newLocale(Saaj saaj) {
        XmlOptions xmlOptions;
        if (saaj != null) {
            xmlOptions = new XmlOptions();
            xmlOptions.put(Saaj.SAAJ_IMPL, saaj);
        } else {
            xmlOptions = null;
        }
        return Locale.getLocale(null, xmlOptions);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static XmlCursor newStore() {
        return newStore(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Document parse(String str) throws XmlException {
        DomImpl.Dom domLoad;
        Locale localeNewLocale = newLocale();
        if (localeNewLocale.noSync()) {
            localeNewLocale.enter();
            try {
                domLoad = localeNewLocale.load(str);
            } finally {
            }
        } else {
            synchronized (localeNewLocale) {
                localeNewLocale.enter();
                try {
                    domLoad = localeNewLocale.load(str);
                    localeNewLocale.exit();
                } finally {
                }
            }
        }
        return (Document) domLoad;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String save(Node node) {
        return save(node, (XmlOptions) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String saveImpl(DomImpl.Dom dom, XmlOptions xmlOptions) {
        Cur curTempCur = dom.tempCur();
        String strSaveToString = new Saver.TextSaver(curTempCur, xmlOptions, null).saveToString();
        curTempCur.release();
        return strSaveToString;
    }

    public static void setSync(Document document, boolean z4) {
        if (!$assertionsDisabled && !(document instanceof DomImpl.Dom)) {
            throw new AssertionError();
        }
        ((DomImpl.Dom) document).locale()._noSync = !z4;
    }

    public static void test() throws Exception {
        Xobj xobj = (Xobj) parse("<a>XY</a>");
        xobj._locale.enter();
        try {
            Cur curTempCur = xobj.tempCur();
            curTempCur.next();
            Cur curTempCur2 = curTempCur.tempCur();
            curTempCur2.next();
            Cur curTempCur3 = curTempCur2.tempCur();
            curTempCur3.nextChars(1);
            curTempCur3.tempCur().nextChars(1);
            curTempCur.dump();
            curTempCur.moveNodeContents(curTempCur, true);
            curTempCur.dump();
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void dump(PrintStream printStream, Node node) {
        dump(printStream, (DomImpl.Dom) node);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static DOMImplementation getDomImplementation(Saaj saaj) {
        return newLocale(saaj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static XmlCursor newStore(Saaj saaj) {
        XmlCursor xmlCursor_newStore;
        Locale localeNewLocale = newLocale(saaj);
        if (localeNewLocale.noSync()) {
            localeNewLocale.enter();
            try {
                return _newStore(localeNewLocale);
            } finally {
            }
        }
        synchronized (localeNewLocale) {
            try {
                localeNewLocale.enter();
                try {
                    xmlCursor_newStore = _newStore(localeNewLocale);
                } finally {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xmlCursor_newStore;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void save(Node node, OutputStream outputStream, XmlOptions xmlOptions) throws IOException {
        XmlCursor cursor = getCursor(node);
        cursor.save(outputStream, xmlOptions);
        cursor.dispose();
    }

    public static void dump(PrintStream printStream, XmlCursor xmlCursor) {
        ((Cursor) xmlCursor).dump(printStream);
    }

    public static void dump(PrintStream printStream, XmlObject xmlObject) {
        XmlCursor xmlCursorNewCursor = xmlObject.newCursor();
        DomImpl.Dom dom = (DomImpl.Dom) xmlCursorNewCursor.getDomNode();
        xmlCursorNewCursor.dispose();
        dump(printStream, dom);
    }

    private static Locale newLocale() {
        return Locale.getLocale(null, null);
    }

    private static String saveImpl(Cursor cursor, XmlOptions xmlOptions) {
        Cur curTempCur = cursor.tempCur();
        String strSaveToString = new Saver.TextSaver(curTempCur, xmlOptions, null).saveToString();
        curTempCur.release();
        return strSaveToString;
    }

    public static String save(Node node, XmlOptions xmlOptions) {
        String strSaveImpl;
        if (!$assertionsDisabled && !(node instanceof DomImpl.Dom)) {
            throw new AssertionError();
        }
        DomImpl.Dom dom = (DomImpl.Dom) node;
        Locale locale = dom.locale();
        if (locale.noSync()) {
            locale.enter();
            try {
                return saveImpl(dom, xmlOptions);
            } finally {
            }
        }
        synchronized (locale) {
            try {
                locale.enter();
                try {
                    strSaveImpl = saveImpl(dom, xmlOptions);
                } finally {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strSaveImpl;
    }

    public static Document parse(String str, XmlOptions xmlOptions) throws XmlException {
        DomImpl.Dom domLoad;
        Locale localeNewLocale = newLocale();
        if (localeNewLocale.noSync()) {
            localeNewLocale.enter();
            try {
                domLoad = localeNewLocale.load(str, xmlOptions);
            } finally {
            }
        } else {
            synchronized (localeNewLocale) {
                localeNewLocale.enter();
                try {
                    domLoad = localeNewLocale.load(str, xmlOptions);
                    localeNewLocale.exit();
                } finally {
                }
            }
        }
        return (Document) domLoad;
    }

    public static void dump(DomImpl.Dom dom) {
        dump(System.out, dom);
    }

    public static void dump(Node node) {
        dump(System.out, node);
    }

    public static String save(XmlCursor xmlCursor) {
        return save(xmlCursor, (XmlOptions) null);
    }

    public static void dump(XmlCursor xmlCursor) {
        dump(System.out, xmlCursor);
    }

    public static Document parse(String str, Saaj saaj) throws XmlException {
        DomImpl.Dom domLoad;
        Locale localeNewLocale = newLocale(saaj);
        if (localeNewLocale.noSync()) {
            localeNewLocale.enter();
            try {
                domLoad = localeNewLocale.load(str);
            } finally {
            }
        } else {
            synchronized (localeNewLocale) {
                localeNewLocale.enter();
                try {
                    domLoad = localeNewLocale.load(str);
                    localeNewLocale.exit();
                } finally {
                }
            }
        }
        return (Document) domLoad;
    }

    public static String save(XmlCursor xmlCursor, XmlOptions xmlOptions) {
        String strSaveImpl;
        Cursor cursor = (Cursor) xmlCursor;
        Locale locale = cursor.locale();
        if (locale.noSync()) {
            locale.enter();
            try {
                return saveImpl(cursor, xmlOptions);
            } finally {
            }
        }
        synchronized (locale) {
            try {
                locale.enter();
                try {
                    strSaveImpl = saveImpl(cursor, xmlOptions);
                } finally {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strSaveImpl;
    }

    public static void dump(XmlObject xmlObject) {
        dump(System.out, xmlObject);
    }

    public static Document parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
        DomImpl.Dom domLoad;
        Locale localeNewLocale = newLocale();
        if (localeNewLocale.noSync()) {
            localeNewLocale.enter();
            try {
                domLoad = localeNewLocale.load(inputStream, xmlOptions);
            } finally {
            }
        } else {
            synchronized (localeNewLocale) {
                localeNewLocale.enter();
                try {
                    domLoad = localeNewLocale.load(inputStream, xmlOptions);
                    localeNewLocale.exit();
                } finally {
                }
            }
        }
        return (Document) domLoad;
    }

    public static Document parse(InputStream inputStream, Saaj saaj) throws XmlException, IOException {
        DomImpl.Dom domLoad;
        Locale localeNewLocale = newLocale(saaj);
        if (localeNewLocale.noSync()) {
            localeNewLocale.enter();
            try {
                domLoad = localeNewLocale.load(inputStream);
            } finally {
            }
        } else {
            synchronized (localeNewLocale) {
                localeNewLocale.enter();
                try {
                    domLoad = localeNewLocale.load(inputStream);
                    localeNewLocale.exit();
                } finally {
                }
            }
        }
        return (Document) domLoad;
    }
}
