package org.apache.xmlbeans.impl.store;

import A.C0542c0;
import A.W;
import A3.H2;
import androidx.constraintlayout.core.a;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SystemProperties;
import org.apache.xmlbeans.XmlDocumentProperties;
import org.apache.xmlbeans.XmlOptionCharEscapeMap;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.common.EncodingMap;
import org.apache.xmlbeans.impl.common.GenericXmlInputStream;
import org.apache.xmlbeans.impl.common.NameUtil;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.common.Sax2Dom;
import org.apache.xmlbeans.impl.common.XmlEventBase;
import org.apache.xmlbeans.impl.common.XmlNameImpl;
import org.apache.xmlbeans.xml.stream.Attribute;
import org.apache.xmlbeans.xml.stream.AttributeIterator;
import org.apache.xmlbeans.xml.stream.ChangePrefixMapping;
import org.apache.xmlbeans.xml.stream.CharacterData;
import org.apache.xmlbeans.xml.stream.Comment;
import org.apache.xmlbeans.xml.stream.EndDocument;
import org.apache.xmlbeans.xml.stream.EndElement;
import org.apache.xmlbeans.xml.stream.EndPrefixMapping;
import org.apache.xmlbeans.xml.stream.Location;
import org.apache.xmlbeans.xml.stream.ProcessingInstruction;
import org.apache.xmlbeans.xml.stream.StartDocument;
import org.apache.xmlbeans.xml.stream.StartElement;
import org.apache.xmlbeans.xml.stream.StartPrefixMapping;
import org.apache.xmlbeans.xml.stream.XMLEvent;
import org.apache.xmlbeans.xml.stream.XMLName;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.AttributesImpl;

/* JADX INFO: loaded from: classes7.dex */
abstract class Saver {
    static final /* synthetic */ boolean $assertionsDisabled;
    static final int ATTR = 3;
    static final int COMMENT = 4;
    static final int ELEM = 2;
    static final int PROCINST = 5;
    static final int ROOT = 1;
    static final int TEXT = 0;
    static final String _newLine;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$store$Saver;
    private List _ancestorNamespaces;
    private ArrayList _attrNames;
    private ArrayList _attrValues;
    private SaveCur _cur;
    private int _currentMapping;
    private String _initialDefaultUri;
    private final Locale _locale;
    private ArrayList _namespaceStack;
    private Map _preComputedNamespaces;
    private HashMap _prefixMap;
    protected XmlOptionCharEscapeMap _replaceChar;
    private boolean _saveNamespacesFirst;
    private Map _suggestedPrefixes;
    private HashMap _uriMap;
    private boolean _useDefaultNamespace;
    private final long _version;

    public static final class DocSaveCur extends SaveCur {
        static final /* synthetic */ boolean $assertionsDisabled;
        private Cur _cur;

        static {
            if (Saver.class$org$apache$xmlbeans$impl$store$Saver == null) {
                Saver.class$org$apache$xmlbeans$impl$store$Saver = Saver.class$("org.apache.xmlbeans.impl.store.Saver");
            }
            $assertionsDisabled = true;
        }

        public DocSaveCur(Cur cur) {
            if (!$assertionsDisabled && !cur.isRoot()) {
                throw new AssertionError();
            }
            this._cur = cur.weakCur(this);
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public List getAncestorNamespaces() {
            return null;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public String getAttrValue() {
            if ($assertionsDisabled || this._cur.isAttr()) {
                return this._cur.getValueAsString();
            }
            throw new AssertionError();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public Object getChars() {
            Object chars = this._cur.getChars(-1);
            Cur cur = this._cur;
            this._offSrc = cur._offSrc;
            this._cchSrc = cur._cchSrc;
            return chars;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public XmlDocumentProperties getDocProps() {
            return Locale.getDocProps(this._cur, false);
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public QName getName() {
            return this._cur.getName();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public String getXmlnsPrefix() {
            return this._cur.getXmlnsPrefix();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public String getXmlnsUri() {
            return this._cur.getXmlnsUri();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean hasChildren() {
            return this._cur.hasChildren();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean hasText() {
            return this._cur.hasText();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean isXmlns() {
            return this._cur.isXmlns();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public int kind() {
            return this._cur.kind();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean next() {
            return this._cur.next();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public void pop() {
            this._cur.pop();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public void push() {
            this._cur.push();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public void release() {
            this._cur.release();
            this._cur = null;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public void toEnd() {
            this._cur.toEnd();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean toFirstAttr() {
            return this._cur.toFirstAttr();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean toNextAttr() {
            return this._cur.toNextAttr();
        }
    }

    public static final class FilterPiSaveCur extends FilterSaveCur {
        private String _piTarget;

        public FilterPiSaveCur(SaveCur saveCur, String str) {
            super(saveCur);
            this._piTarget = str;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.FilterSaveCur
        public boolean filter() {
            return kind() == 5 && getName().getLocalPart().equals(this._piTarget);
        }
    }

    public static abstract class FilterSaveCur extends SaveCur {
        static final /* synthetic */ boolean $assertionsDisabled;
        private SaveCur _cur;

        static {
            if (Saver.class$org$apache$xmlbeans$impl$store$Saver == null) {
                Saver.class$org$apache$xmlbeans$impl$store$Saver = Saver.class$("org.apache.xmlbeans.impl.store.Saver");
            }
            $assertionsDisabled = true;
        }

        public FilterSaveCur(SaveCur saveCur) {
            if (!$assertionsDisabled && !saveCur.isRoot()) {
                throw new AssertionError();
            }
            this._cur = saveCur;
        }

        public abstract boolean filter();

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public List getAncestorNamespaces() {
            return this._cur.getAncestorNamespaces();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public String getAttrValue() {
            return this._cur.getAttrValue();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public Object getChars() {
            Object chars = this._cur.getChars();
            SaveCur saveCur = this._cur;
            this._offSrc = saveCur._offSrc;
            this._cchSrc = saveCur._cchSrc;
            return chars;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public XmlDocumentProperties getDocProps() {
            return this._cur.getDocProps();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public QName getName() {
            return this._cur.getName();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public String getXmlnsPrefix() {
            return this._cur.getXmlnsPrefix();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public String getXmlnsUri() {
            return this._cur.getXmlnsUri();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean hasChildren() {
            return this._cur.hasChildren();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean hasText() {
            return this._cur.hasText();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean isXmlns() {
            return this._cur.isXmlns();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public int kind() {
            return this._cur.kind();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean next() {
            if (!this._cur.next()) {
                return false;
            }
            if (!filter()) {
                return true;
            }
            if (!$assertionsDisabled && (isRoot() || isText() || isAttr())) {
                throw new AssertionError();
            }
            toEnd();
            return next();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public void pop() {
            this._cur.pop();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public void push() {
            this._cur.push();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public void release() {
            this._cur.release();
            this._cur = null;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public void toEnd() {
            this._cur.toEnd();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean toFirstAttr() {
            return this._cur.toFirstAttr();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean toNextAttr() {
            return this._cur.toNextAttr();
        }
    }

    public static final class FragSaveCur extends SaveCur {
        static final /* synthetic */ boolean $assertionsDisabled;
        private static final int CUR = 5;
        private static final int ELEM_END = 4;
        private static final int ELEM_START = 2;
        private static final int ROOT_END = 3;
        private static final int ROOT_START = 1;
        private ArrayList _ancestorNamespaces;
        private Cur _cur;
        private QName _elem;
        private Cur _end;
        private boolean _saveAttr;
        private int _state;
        private int[] _stateStack;
        private int _stateStackSize;

        static {
            if (Saver.class$org$apache$xmlbeans$impl$store$Saver == null) {
                Saver.class$org$apache$xmlbeans$impl$store$Saver = Saver.class$("org.apache.xmlbeans.impl.store.Saver");
            }
            $assertionsDisabled = true;
        }

        public FragSaveCur(Cur cur, Cur cur2, QName qName) {
            this._saveAttr = cur.isAttr() && cur.isSamePos(cur2);
            this._cur = cur.weakCur(this);
            this._end = cur2.weakCur(this);
            this._elem = qName;
            this._state = 1;
            this._stateStack = new int[8];
            cur.push();
            computeAncestorNamespaces(cur);
            cur.pop();
        }

        private void computeAncestorNamespaces(Cur cur) {
            this._ancestorNamespaces = new ArrayList();
            while (cur.toParentRaw()) {
                if (cur.toFirstAttr()) {
                    do {
                        if (cur.isXmlns()) {
                            String xmlnsPrefix = cur.getXmlnsPrefix();
                            if (cur.getXmlnsUri().length() > 0 || xmlnsPrefix.length() == 0) {
                                this._ancestorNamespaces.add(cur.getXmlnsPrefix());
                                this._ancestorNamespaces.add(cur.getXmlnsUri());
                            }
                        }
                    } while (cur.toNextAttr());
                    cur.toParent();
                }
            }
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public List getAncestorNamespaces() {
            return this._ancestorNamespaces;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public String getAttrValue() {
            if ($assertionsDisabled || (this._state == 5 && this._cur.isAttr())) {
                return this._cur.getValueAsString();
            }
            throw new AssertionError();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public Object getChars() {
            if (!$assertionsDisabled && (this._state != 5 || !this._cur.isText())) {
                throw new AssertionError();
            }
            Object chars = this._cur.getChars(-1);
            Cur cur = this._cur;
            this._offSrc = cur._offSrc;
            this._cchSrc = cur._cchSrc;
            return chars;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public XmlDocumentProperties getDocProps() {
            return Locale.getDocProps(this._cur, false);
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public QName getName() {
            int i10 = this._state;
            if (i10 == 1) {
                return null;
            }
            if (i10 != 2) {
                if (i10 == 3) {
                    return null;
                }
                if (i10 != 4) {
                    if ($assertionsDisabled || i10 == 5) {
                        return this._cur.getName();
                    }
                    throw new AssertionError();
                }
            }
            return this._elem;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public String getXmlnsPrefix() {
            if ($assertionsDisabled || (this._state == 5 && this._cur.isAttr())) {
                return this._cur.getXmlnsPrefix();
            }
            throw new AssertionError();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public String getXmlnsUri() {
            if ($assertionsDisabled || (this._state == 5 && this._cur.isAttr())) {
                return this._cur.getXmlnsUri();
            }
            throw new AssertionError();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean hasChildren() {
            boolean z4 = false;
            if (isContainer()) {
                push();
                next();
                if (!isText() && !isFinish()) {
                    z4 = true;
                }
                pop();
            }
            return z4;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean hasText() {
            if (!isContainer()) {
                return false;
            }
            push();
            next();
            boolean zIsText = isText();
            pop();
            return zIsText;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean isXmlns() {
            if ($assertionsDisabled || (this._state == 5 && this._cur.isAttr())) {
                return this._cur.isXmlns();
            }
            throw new AssertionError();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public int kind() {
            int i10 = this._state;
            int i11 = 1;
            if (i10 != 1) {
                i11 = 2;
                if (i10 != 2) {
                    if (i10 == 3) {
                        return -1;
                    }
                    if (i10 == 4) {
                        return -2;
                    }
                    if ($assertionsDisabled || i10 == 5) {
                        return this._cur.kind();
                    }
                    throw new AssertionError();
                }
            }
            return i11;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean next() {
            int i10 = this._state;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        return false;
                    }
                    if (i10 == 4) {
                        this._state = 3;
                    } else if (i10 == 5) {
                        if (!$assertionsDisabled && this._cur.isAttr()) {
                            throw new AssertionError();
                        }
                        this._cur.next();
                        if (this._cur.isSamePos(this._end)) {
                            this._state = this._elem == null ? 3 : 4;
                        }
                    }
                } else if (this._saveAttr) {
                    this._state = 4;
                } else {
                    if (this._cur.isAttr()) {
                        this._cur.toParent();
                        this._cur.next();
                    }
                    if (this._cur.isSamePos(this._end)) {
                        this._state = 4;
                    } else {
                        this._state = 5;
                    }
                }
            } else {
                this._state = this._elem == null ? 5 : 2;
            }
            return true;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public void pop() {
            this._cur.pop();
            int[] iArr = this._stateStack;
            int i10 = this._stateStackSize - 1;
            this._stateStackSize = i10;
            this._state = iArr[i10];
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public void push() {
            int i10 = this._stateStackSize;
            int[] iArr = this._stateStack;
            if (i10 == iArr.length) {
                int[] iArr2 = new int[i10 * 2];
                System.arraycopy(iArr, 0, iArr2, 0, i10);
                this._stateStack = iArr2;
            }
            int[] iArr3 = this._stateStack;
            int i11 = this._stateStackSize;
            this._stateStackSize = i11 + 1;
            iArr3[i11] = this._state;
            this._cur.push();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public void release() {
            this._cur.release();
            this._cur = null;
            this._end.release();
            this._end = null;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public void toEnd() {
            int i10 = this._state;
            if (i10 == 1) {
                this._state = 3;
                return;
            }
            if (i10 == 2) {
                this._state = 4;
                return;
            }
            if (i10 == 3 || i10 == 4) {
                return;
            }
            if (!$assertionsDisabled && (i10 != 5 || this._cur.isAttr() || this._cur.isText())) {
                throw new AssertionError();
            }
            this._cur.toEnd();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean toFirstAttr() {
            int i10 = this._state;
            if (i10 == 1 || i10 == 3 || i10 == 4) {
                return false;
            }
            if (i10 == 5) {
                return this._cur.toFirstAttr();
            }
            if (!$assertionsDisabled && i10 != 2) {
                throw new AssertionError();
            }
            if (!this._cur.isAttr()) {
                return false;
            }
            this._state = 5;
            return true;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean toNextAttr() {
            if ($assertionsDisabled || this._state == 5) {
                return !this._saveAttr && this._cur.toNextAttr();
            }
            throw new AssertionError();
        }
    }

    public static final class PrettySaveCur extends SaveCur {
        static final /* synthetic */ boolean $assertionsDisabled;
        private SaveCur _cur;
        private int _depth;
        private int _prettyIndent;
        private int _prettyOffset;
        private StringBuffer _sb = new StringBuffer();
        private ArrayList _stack = new ArrayList();
        private String _txt;

        static {
            if (Saver.class$org$apache$xmlbeans$impl$store$Saver == null) {
                Saver.class$org$apache$xmlbeans$impl$store$Saver = Saver.class$("org.apache.xmlbeans.impl.store.Saver");
            }
            $assertionsDisabled = true;
        }

        public PrettySaveCur(SaveCur saveCur, XmlOptions xmlOptions) {
            this._cur = saveCur;
            if (!$assertionsDisabled && xmlOptions == null) {
                throw new AssertionError();
            }
            this._prettyIndent = 2;
            if (xmlOptions.hasOption(XmlOptions.SAVE_PRETTY_PRINT_INDENT)) {
                this._prettyIndent = ((Integer) xmlOptions.get(XmlOptions.SAVE_PRETTY_PRINT_INDENT)).intValue();
            }
            if (xmlOptions.hasOption(XmlOptions.SAVE_PRETTY_PRINT_OFFSET)) {
                this._prettyOffset = ((Integer) xmlOptions.get(XmlOptions.SAVE_PRETTY_PRINT_OFFSET)).intValue();
            }
        }

        public static final void spaces(StringBuffer stringBuffer, int i10, int i11) {
            while (true) {
                int i12 = i11 - 1;
                if (i11 <= 0) {
                    return;
                }
                stringBuffer.insert(i10, ' ');
                i11 = i12;
            }
        }

        public static final void trim(StringBuffer stringBuffer) {
            int i10 = 0;
            while (i10 < stringBuffer.length() && CharUtil.isWhiteSpace(stringBuffer.charAt(i10))) {
                i10++;
            }
            stringBuffer.delete(0, i10);
            int length = stringBuffer.length();
            while (length > 0 && CharUtil.isWhiteSpace(stringBuffer.charAt(length - 1))) {
                length--;
            }
            stringBuffer.delete(length, stringBuffer.length());
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public List getAncestorNamespaces() {
            return this._cur.getAncestorNamespaces();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public String getAttrValue() {
            if ($assertionsDisabled || this._txt == null) {
                return this._cur.getAttrValue();
            }
            throw new AssertionError();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public Object getChars() {
            String str = this._txt;
            if (str != null) {
                this._offSrc = 0;
                this._cchSrc = str.length();
                return this._txt;
            }
            Object chars = this._cur.getChars();
            SaveCur saveCur = this._cur;
            this._offSrc = saveCur._offSrc;
            this._cchSrc = saveCur._cchSrc;
            return chars;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public XmlDocumentProperties getDocProps() {
            return this._cur.getDocProps();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public QName getName() {
            if ($assertionsDisabled || this._txt == null) {
                return this._cur.getName();
            }
            throw new AssertionError();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public String getXmlnsPrefix() {
            if ($assertionsDisabled || this._txt == null) {
                return this._cur.getXmlnsPrefix();
            }
            throw new AssertionError();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public String getXmlnsUri() {
            if ($assertionsDisabled || this._txt == null) {
                return this._cur.getXmlnsUri();
            }
            throw new AssertionError();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean hasChildren() {
            if (this._txt == null) {
                return this._cur.hasChildren();
            }
            return false;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean hasText() {
            if (this._txt == null) {
                return this._cur.hasText();
            }
            return false;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean isXmlns() {
            if (this._txt == null) {
                return this._cur.isXmlns();
            }
            return false;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public int kind() {
            if (this._txt == null) {
                return this._cur.kind();
            }
            return 0;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean next() {
            int iKind;
            String str = this._txt;
            if (str != null) {
                boolean z4 = $assertionsDisabled;
                if (!z4 && str.length() <= 0) {
                    throw new AssertionError();
                }
                if (!z4 && this._cur.isText()) {
                    throw new AssertionError();
                }
                this._txt = null;
                iKind = this._cur.kind();
            } else {
                int iKind2 = this._cur.kind();
                if (!this._cur.next()) {
                    return false;
                }
                StringBuffer stringBuffer = this._sb;
                stringBuffer.delete(0, stringBuffer.length());
                if (!$assertionsDisabled && this._txt != null) {
                    throw new AssertionError();
                }
                if (this._cur.isText()) {
                    StringBuffer stringBuffer2 = this._sb;
                    Object chars = this._cur.getChars();
                    SaveCur saveCur = this._cur;
                    CharUtil.getString(stringBuffer2, chars, saveCur._offSrc, saveCur._cchSrc);
                    this._cur.next();
                    trim(this._sb);
                }
                int iKind3 = this._cur.kind();
                if (this._prettyIndent >= 0 && iKind2 != 4 && iKind2 != 5 && (iKind2 != 2 || iKind3 != -2)) {
                    if (this._sb.length() > 0) {
                        StringBuffer stringBuffer3 = this._sb;
                        String str2 = Saver._newLine;
                        stringBuffer3.insert(0, str2);
                        spaces(this._sb, str2.length(), (this._prettyIndent * this._depth) + this._prettyOffset);
                    }
                    if (iKind3 != -1) {
                        if (iKind2 != 1) {
                            this._sb.append(Saver._newLine);
                        }
                        int i10 = this._depth;
                        if (iKind3 < 0) {
                            i10--;
                        }
                        StringBuffer stringBuffer4 = this._sb;
                        spaces(stringBuffer4, stringBuffer4.length(), (this._prettyIndent * i10) + this._prettyOffset);
                    }
                }
                if (this._sb.length() > 0) {
                    this._txt = this._sb.toString();
                    iKind = 0;
                } else {
                    iKind = iKind3;
                }
            }
            if (iKind == 2) {
                this._depth++;
            } else if (iKind == -2) {
                this._depth--;
            }
            return true;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public void pop() {
            this._cur.pop();
            this._depth = ((Integer) this._stack.remove(r0.size() - 1)).intValue();
            this._txt = (String) this._stack.remove(r0.size() - 1);
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public void push() {
            this._cur.push();
            this._stack.add(this._txt);
            this._stack.add(new Integer(this._depth));
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public void release() {
            this._cur.release();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public void toEnd() {
            if (!$assertionsDisabled && this._txt != null) {
                throw new AssertionError();
            }
            this._cur.toEnd();
            if (this._cur.kind() == -2) {
                this._depth--;
            }
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean toFirstAttr() {
            if ($assertionsDisabled || this._txt == null) {
                return this._cur.toFirstAttr();
            }
            throw new AssertionError();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver.SaveCur
        public boolean toNextAttr() {
            if ($assertionsDisabled || this._txt == null) {
                return this._cur.toNextAttr();
            }
            throw new AssertionError();
        }
    }

    public static abstract class SaveCur {
        int _cchSrc;
        int _offSrc;

        public abstract List getAncestorNamespaces();

        public abstract String getAttrValue();

        public abstract Object getChars();

        public abstract XmlDocumentProperties getDocProps();

        public abstract QName getName();

        public abstract String getXmlnsPrefix();

        public abstract String getXmlnsUri();

        public abstract boolean hasChildren();

        public abstract boolean hasText();

        public final boolean isAttr() {
            return kind() == 3;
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

        public final boolean isFinish() {
            return Cur.kindIsFinish(kind());
        }

        public final boolean isNormalAttr() {
            return kind() == 3 && !isXmlns();
        }

        public final boolean isProcinst() {
            return kind() == 5;
        }

        public final boolean isRoot() {
            return kind() == 1;
        }

        public final boolean isText() {
            return kind() == 0;
        }

        public abstract boolean isXmlns();

        public abstract int kind();

        public abstract boolean next();

        public abstract void pop();

        public abstract void push();

        public abstract void release();

        public final boolean skip() {
            toEnd();
            return next();
        }

        public abstract void toEnd();

        public abstract boolean toFirstAttr();

        public abstract boolean toNextAttr();
    }

    public static final class SaxSaver extends Saver {
        static final /* synthetic */ boolean $assertionsDisabled;
        private AttributesImpl _attributes;
        private char[] _buf;
        private ContentHandler _contentHandler;
        private LexicalHandler _lexicalHandler;

        public class SaverSAXException extends RuntimeException {
            SAXException _saxException;

            public SaverSAXException(SAXException sAXException) {
                this._saxException = sAXException;
            }
        }

        static {
            if (Saver.class$org$apache$xmlbeans$impl$store$Saver == null) {
                Saver.class$org$apache$xmlbeans$impl$store$Saver = Saver.class$("org.apache.xmlbeans.impl.store.Saver");
            }
            $assertionsDisabled = true;
        }

        public SaxSaver(Cur cur, XmlOptions xmlOptions, ContentHandler contentHandler, LexicalHandler lexicalHandler) throws SAXException {
            super(cur, xmlOptions);
            this._contentHandler = contentHandler;
            this._lexicalHandler = lexicalHandler;
            this._attributes = new AttributesImpl();
            this._contentHandler.startDocument();
            do {
                try {
                } catch (SaverSAXException e) {
                    throw e._saxException;
                }
            } while (process());
            this._contentHandler.endDocument();
        }

        private void emitNamespacesHelper() {
            iterateMappings();
            while (hasMapping()) {
                String strMappingPrefix = mappingPrefix();
                String strMappingUri = mappingUri();
                try {
                    this._contentHandler.startPrefixMapping(strMappingPrefix, strMappingUri);
                    if (strMappingPrefix == null || strMappingPrefix.length() == 0) {
                        this._attributes.addAttribute("http://www.w3.org/2000/xmlns/", "", "xmlns", "CDATA", strMappingUri);
                    } else {
                        this._attributes.addAttribute("http://www.w3.org/2000/xmlns/", "", Sax2Dom.XMLNS_STRING.concat(strMappingPrefix), "CDATA", strMappingUri);
                    }
                    nextMapping();
                } catch (SAXException e) {
                    throw new SaverSAXException(e);
                }
            }
        }

        private String getPrefixedName(QName qName) {
            String namespaceURI = qName.getNamespaceURI();
            String localPart = qName.getLocalPart();
            if (namespaceURI.length() == 0) {
                return localPart;
            }
            String uriMapping = getUriMapping(namespaceURI);
            if (uriMapping.length() == 0) {
                return localPart;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(uriMapping);
            stringBuffer.append(":");
            stringBuffer.append(localPart);
            return stringBuffer.toString();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitComment(SaveCur saveCur) {
            if (this._lexicalHandler != null) {
                saveCur.push();
                saveCur.next();
                try {
                    if (saveCur.isText()) {
                        Object chars = saveCur.getChars();
                        if (chars instanceof char[]) {
                            this._lexicalHandler.comment((char[]) chars, saveCur._offSrc, saveCur._cchSrc);
                        } else {
                            char[] cArr = this._buf;
                            if (cArr == null || cArr.length < saveCur._cchSrc) {
                                this._buf = new char[Math.min(1024, saveCur._cchSrc)];
                            }
                            CharUtil.getChars(this._buf, 0, chars, saveCur._offSrc, saveCur._cchSrc);
                            this._lexicalHandler.comment(this._buf, 0, saveCur._cchSrc);
                        }
                    } else {
                        this._lexicalHandler.comment(null, 0, 0);
                    }
                    saveCur.pop();
                } catch (SAXException e) {
                    throw new SaverSAXException(e);
                }
            }
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitDocType(String str, String str2, String str3) {
            LexicalHandler lexicalHandler = this._lexicalHandler;
            if (lexicalHandler != null) {
                try {
                    lexicalHandler.startDTD(str, str2, str3);
                    this._lexicalHandler.endDTD();
                } catch (SAXException e) {
                    throw new SaverSAXException(e);
                }
            }
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public boolean emitElement(SaveCur saveCur, ArrayList arrayList, ArrayList arrayList2) {
            this._attributes.clear();
            if (saveNamespacesFirst()) {
                emitNamespacesHelper();
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                QName qName = (QName) arrayList.get(i10);
                this._attributes.addAttribute(qName.getNamespaceURI(), qName.getLocalPart(), getPrefixedName(qName), "CDATA", (String) arrayList2.get(i10));
            }
            if (!saveNamespacesFirst()) {
                emitNamespacesHelper();
            }
            QName name = saveCur.getName();
            try {
                this._contentHandler.startElement(name.getNamespaceURI(), name.getLocalPart(), getPrefixedName(name), this._attributes);
                return false;
            } catch (SAXException e) {
                throw new SaverSAXException(e);
            }
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitEndDoc(SaveCur saveCur) {
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitFinish(SaveCur saveCur) {
            QName name = saveCur.getName();
            try {
                this._contentHandler.endElement(name.getNamespaceURI(), name.getLocalPart(), getPrefixedName(name));
                iterateMappings();
                while (hasMapping()) {
                    this._contentHandler.endPrefixMapping(mappingPrefix());
                    nextMapping();
                }
            } catch (SAXException e) {
                throw new SaverSAXException(e);
            }
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitProcinst(SaveCur saveCur) {
            saveCur.getName().getLocalPart();
            saveCur.push();
            saveCur.next();
            String string = CharUtil.getString(saveCur.getChars(), saveCur._offSrc, saveCur._cchSrc);
            saveCur.pop();
            try {
                this._contentHandler.processingInstruction(saveCur.getName().getLocalPart(), string);
            } catch (SAXException e) {
                throw new SaverSAXException(e);
            }
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitStartDoc(SaveCur saveCur) {
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitText(SaveCur saveCur) {
            if (!$assertionsDisabled && !saveCur.isText()) {
                throw new AssertionError();
            }
            Object chars = saveCur.getChars();
            try {
                if (chars instanceof char[]) {
                    this._contentHandler.characters((char[]) chars, saveCur._offSrc, saveCur._cchSrc);
                    return;
                }
                if (this._buf == null) {
                    this._buf = new char[1024];
                }
                while (true) {
                    int i10 = saveCur._cchSrc;
                    if (i10 <= 0) {
                        return;
                    }
                    int iMin = Math.min(this._buf.length, i10);
                    CharUtil.getChars(this._buf, 0, chars, saveCur._offSrc, iMin);
                    this._contentHandler.characters(this._buf, 0, iMin);
                    saveCur._offSrc += iMin;
                    saveCur._cchSrc -= iMin;
                }
            } catch (SAXException e) {
                throw new SaverSAXException(e);
            }
        }
    }

    public static final class SynthNamespaceSaver extends Saver {
        LinkedHashMap _synthNamespaces;

        public SynthNamespaceSaver(Cur cur, XmlOptions xmlOptions) {
            super(cur, xmlOptions);
            this._synthNamespaces = new LinkedHashMap();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitComment(SaveCur saveCur) {
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitDocType(String str, String str2, String str3) {
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public boolean emitElement(SaveCur saveCur, ArrayList arrayList, ArrayList arrayList2) {
            return false;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitEndDoc(SaveCur saveCur) {
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitFinish(SaveCur saveCur) {
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitProcinst(SaveCur saveCur) {
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitStartDoc(SaveCur saveCur) {
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitText(SaveCur saveCur) {
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void syntheticNamespace(String str, String str2, boolean z4) {
            LinkedHashMap linkedHashMap = this._synthNamespaces;
            if (z4) {
                str = "";
            }
            linkedHashMap.put(str2, str);
        }
    }

    public static final class XmlInputStreamImpl extends GenericXmlInputStream {
        private XmlInputStreamSaver _xmlInputStreamSaver;

        public XmlInputStreamImpl(Cur cur, XmlOptions xmlOptions) {
            XmlInputStreamSaver xmlInputStreamSaver = new XmlInputStreamSaver(cur, xmlOptions);
            this._xmlInputStreamSaver = xmlInputStreamSaver;
            xmlInputStreamSaver.process();
        }

        @Override // org.apache.xmlbeans.impl.common.GenericXmlInputStream
        public XMLEvent nextEvent() throws XMLStreamException {
            return this._xmlInputStreamSaver.dequeue();
        }
    }

    public static final class XmlInputStreamSaver extends Saver {
        static final /* synthetic */ boolean $assertionsDisabled;
        private XmlEventImpl _in;
        private XmlEventImpl _out;

        public static class ChangePrefixMappingImpl extends XmlEventImpl implements ChangePrefixMapping {
            private String _newUri;
            private String _oldUri;
            private String _prefix;

            public ChangePrefixMappingImpl(String str, String str2, String str3) {
                super(4096);
                this._oldUri = str2;
                this._newUri = str3;
                this._prefix = str;
            }

            @Override // org.apache.xmlbeans.xml.stream.ChangePrefixMapping
            public String getNewNamespaceUri() {
                return this._newUri;
            }

            @Override // org.apache.xmlbeans.xml.stream.ChangePrefixMapping
            public String getOldNamespaceUri() {
                return this._oldUri;
            }

            @Override // org.apache.xmlbeans.xml.stream.ChangePrefixMapping
            public String getPrefix() {
                return this._prefix;
            }
        }

        public static class CharacterDataImpl extends TripletEventImpl implements CharacterData {
            public CharacterDataImpl(Object obj, int i10, int i11) {
                super(16, obj, i10, i11);
            }
        }

        public static class CommentImpl extends TripletEventImpl implements Comment {
            public CommentImpl(Object obj, int i10, int i11) {
                super(32, obj, i10, i11);
            }
        }

        public static class EndDocumentImpl extends XmlEventImpl implements EndDocument {
            public EndDocumentImpl() {
                super(512);
            }
        }

        public static class EndElementImpl extends XmlEventImpl implements EndElement {
            private XMLName _name;

            public EndElementImpl(XMLName xMLName) {
                super(4);
                this._name = xMLName;
            }

            @Override // org.apache.xmlbeans.impl.store.Saver.XmlInputStreamSaver.XmlEventImpl, org.apache.xmlbeans.xml.stream.XMLEvent
            public XMLName getName() {
                return this._name;
            }

            @Override // org.apache.xmlbeans.impl.store.Saver.XmlInputStreamSaver.XmlEventImpl, org.apache.xmlbeans.xml.stream.XMLEvent
            public boolean hasName() {
                return true;
            }
        }

        public static class EndPrefixMappingImpl extends XmlEventImpl implements EndPrefixMapping {
            private String _prefix;

            public EndPrefixMappingImpl(String str) {
                super(2048);
                this._prefix = str;
            }

            @Override // org.apache.xmlbeans.xml.stream.EndPrefixMapping
            public String getPrefix() {
                return this._prefix;
            }
        }

        public static class ProcessingInstructionImpl extends TripletEventImpl implements ProcessingInstruction {
            private String _target;

            public ProcessingInstructionImpl(String str, Object obj, int i10, int i11) {
                super(8, obj, i10, i11);
                this._target = str;
            }

            @Override // org.apache.xmlbeans.xml.stream.ProcessingInstruction
            public String getData() {
                return getContent();
            }

            @Override // org.apache.xmlbeans.xml.stream.ProcessingInstruction
            public String getTarget() {
                return this._target;
            }
        }

        public static class StartDocumentImpl extends XmlEventImpl implements StartDocument {
            String _encoding;
            boolean _standAlone;
            String _systemID;
            String _version;

            public StartDocumentImpl(String str, String str2, boolean z4, String str3) {
                super(256);
                this._systemID = str;
                this._encoding = str2;
                this._standAlone = z4;
                this._version = str3;
            }

            @Override // org.apache.xmlbeans.xml.stream.StartDocument
            public String getCharacterEncodingScheme() {
                return this._encoding;
            }

            @Override // org.apache.xmlbeans.xml.stream.StartDocument
            public String getSystemId() {
                return this._systemID;
            }

            @Override // org.apache.xmlbeans.xml.stream.StartDocument
            public String getVersion() {
                return this._version;
            }

            @Override // org.apache.xmlbeans.xml.stream.StartDocument
            public boolean isStandalone() {
                return this._standAlone;
            }
        }

        public static class StartElementImpl extends XmlEventImpl implements StartElement {
            private AttributeImpl _attributes;
            private XMLName _name;
            private AttributeImpl _namespaces;
            private Map _prefixMap;

            public static abstract class AttributeImpl implements Attribute {
                protected XMLName _name;
                AttributeImpl _next;

                @Override // org.apache.xmlbeans.xml.stream.Attribute
                public XMLName getName() {
                    return this._name;
                }

                @Override // org.apache.xmlbeans.xml.stream.Attribute
                public XMLName getSchemaType() {
                    return null;
                }

                @Override // org.apache.xmlbeans.xml.stream.Attribute
                public String getType() {
                    return "CDATA";
                }
            }

            public static class AttributeIteratorImpl implements AttributeIterator {
                private AttributeImpl _attributes;
                private AttributeImpl _namespaces;

                public AttributeIteratorImpl(AttributeImpl attributeImpl, AttributeImpl attributeImpl2) {
                    this._attributes = attributeImpl;
                    this._namespaces = attributeImpl2;
                }

                private final void checkVersion() {
                }

                @Override // org.apache.xmlbeans.xml.stream.AttributeIterator
                public boolean hasNext() {
                    boolean z4;
                    synchronized (monitor()) {
                        try {
                            checkVersion();
                            z4 = (this._attributes == null && this._namespaces == null) ? false : true;
                        } finally {
                        }
                    }
                    return z4;
                }

                public Object monitor() {
                    return this;
                }

                @Override // org.apache.xmlbeans.xml.stream.AttributeIterator
                public Attribute next() {
                    AttributeImpl attributeImpl;
                    synchronized (monitor()) {
                        try {
                            checkVersion();
                            attributeImpl = this._attributes;
                            if (attributeImpl != null) {
                                this._attributes = attributeImpl._next;
                            } else {
                                attributeImpl = this._namespaces;
                                if (attributeImpl != null) {
                                    this._namespaces = attributeImpl._next;
                                } else {
                                    attributeImpl = null;
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return attributeImpl;
                }

                @Override // org.apache.xmlbeans.xml.stream.AttributeIterator
                public Attribute peek() {
                    synchronized (monitor()) {
                        try {
                            checkVersion();
                            AttributeImpl attributeImpl = this._attributes;
                            if (attributeImpl != null) {
                                return attributeImpl;
                            }
                            AttributeImpl attributeImpl2 = this._namespaces;
                            if (attributeImpl2 != null) {
                                return attributeImpl2;
                            }
                            return null;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }

                @Override // org.apache.xmlbeans.xml.stream.AttributeIterator
                public void skip() {
                    synchronized (monitor()) {
                        try {
                            checkVersion();
                            AttributeImpl attributeImpl = this._attributes;
                            if (attributeImpl != null) {
                                this._attributes = attributeImpl._next;
                            } else {
                                AttributeImpl attributeImpl2 = this._namespaces;
                                if (attributeImpl2 != null) {
                                    this._namespaces = attributeImpl2._next;
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }

            public static class NormalAttributeImpl extends AttributeImpl {
                private String _value;

                public NormalAttributeImpl(XMLName xMLName, String str) {
                    this._name = xMLName;
                    this._value = str;
                }

                @Override // org.apache.xmlbeans.xml.stream.Attribute
                public String getValue() {
                    return this._value;
                }
            }

            public static class XmlnsAttributeImpl extends AttributeImpl {
                private String _uri;

                public XmlnsAttributeImpl(String str, String str2) {
                    this._uri = str2;
                    String str3 = "xmlns";
                    if (str.length() == 0) {
                        str = "xmlns";
                        str3 = null;
                    }
                    this._name = new XmlNameImpl(null, str, str3);
                }

                @Override // org.apache.xmlbeans.xml.stream.Attribute
                public String getValue() {
                    return this._uri;
                }
            }

            public StartElementImpl(XMLName xMLName, AttributeImpl attributeImpl, AttributeImpl attributeImpl2, Map map) {
                super(2);
                this._name = xMLName;
                this._attributes = attributeImpl;
                this._namespaces = attributeImpl2;
                this._prefixMap = map;
            }

            @Override // org.apache.xmlbeans.xml.stream.StartElement
            public Attribute getAttributeByName(XMLName xMLName) {
                for (AttributeImpl attributeImpl = this._attributes; attributeImpl != null; attributeImpl = attributeImpl._next) {
                    if (xMLName.equals(attributeImpl.getName())) {
                        return attributeImpl;
                    }
                }
                return null;
            }

            @Override // org.apache.xmlbeans.xml.stream.StartElement
            public AttributeIterator getAttributes() {
                return new AttributeIteratorImpl(this._attributes, null);
            }

            @Override // org.apache.xmlbeans.xml.stream.StartElement
            public AttributeIterator getAttributesAndNamespaces() {
                return new AttributeIteratorImpl(this._attributes, this._namespaces);
            }

            @Override // org.apache.xmlbeans.impl.store.Saver.XmlInputStreamSaver.XmlEventImpl, org.apache.xmlbeans.xml.stream.XMLEvent
            public XMLName getName() {
                return this._name;
            }

            @Override // org.apache.xmlbeans.xml.stream.StartElement
            public Map getNamespaceMap() {
                return this._prefixMap;
            }

            @Override // org.apache.xmlbeans.xml.stream.StartElement
            public String getNamespaceUri(String str) {
                Map map = this._prefixMap;
                if (str == null) {
                    str = "";
                }
                return (String) map.get(str);
            }

            @Override // org.apache.xmlbeans.xml.stream.StartElement
            public AttributeIterator getNamespaces() {
                return new AttributeIteratorImpl(null, this._namespaces);
            }

            @Override // org.apache.xmlbeans.impl.store.Saver.XmlInputStreamSaver.XmlEventImpl, org.apache.xmlbeans.xml.stream.XMLEvent
            public boolean hasName() {
                return true;
            }
        }

        public static class StartPrefixMappingImpl extends XmlEventImpl implements StartPrefixMapping {
            private String _prefix;
            private String _uri;

            public StartPrefixMappingImpl(String str, String str2) {
                super(1024);
                this._prefix = str;
                this._uri = str2;
            }

            @Override // org.apache.xmlbeans.xml.stream.StartPrefixMapping
            public String getNamespaceUri() {
                return this._uri;
            }

            @Override // org.apache.xmlbeans.xml.stream.StartPrefixMapping
            public String getPrefix() {
                return this._prefix;
            }
        }

        public static class TripletEventImpl extends XmlEventImpl implements CharacterData {
            private int _cch;
            private Object _obj;
            private int _off;

            public TripletEventImpl(int i10, Object obj, int i11, int i12) {
                super(i10);
                this._obj = obj;
                this._cch = i11;
                this._off = i12;
            }

            @Override // org.apache.xmlbeans.xml.stream.CharacterData
            public String getContent() {
                return CharUtil.getString(this._obj, this._off, this._cch);
            }

            @Override // org.apache.xmlbeans.xml.stream.CharacterData
            public boolean hasContent() {
                return this._cch > 0;
            }
        }

        public static abstract class XmlEventImpl extends XmlEventBase {
            XmlEventImpl _next;

            public XmlEventImpl(int i10) {
                super(i10);
            }

            @Override // org.apache.xmlbeans.xml.stream.XMLEvent
            public final Location getLocation() {
                return null;
            }

            @Override // org.apache.xmlbeans.xml.stream.XMLEvent
            public XMLName getName() {
                return null;
            }

            @Override // org.apache.xmlbeans.xml.stream.XMLEvent
            public XMLName getSchemaType() {
                throw new RuntimeException("NYI");
            }

            @Override // org.apache.xmlbeans.xml.stream.XMLEvent
            public boolean hasName() {
                return false;
            }
        }

        static {
            if (Saver.class$org$apache$xmlbeans$impl$store$Saver == null) {
                Saver.class$org$apache$xmlbeans$impl$store$Saver = Saver.class$("org.apache.xmlbeans.impl.store.Saver");
            }
            $assertionsDisabled = true;
        }

        public XmlInputStreamSaver(Cur cur, XmlOptions xmlOptions) {
            super(cur, xmlOptions);
        }

        private static XMLName computeName(QName qName, Saver saver, boolean z4) {
            String prefix;
            String namespaceURI = qName.getNamespaceURI();
            String localPart = qName.getLocalPart();
            boolean z7 = $assertionsDisabled;
            if (!z7 && namespaceURI == null) {
                throw new AssertionError();
            }
            if (!z7 && localPart.length() <= 0) {
                throw new AssertionError();
            }
            if (namespaceURI == null || namespaceURI.length() == 0) {
                prefix = null;
            } else {
                prefix = qName.getPrefix();
                String namespaceForPrefix = saver.getNamespaceForPrefix(prefix);
                if (namespaceForPrefix == null || !namespaceForPrefix.equals(namespaceURI)) {
                    prefix = saver.getUriMapping(namespaceURI);
                }
                if (z4 && prefix.length() == 0) {
                    prefix = saver.getNonDefaultUriMapping(namespaceURI);
                }
            }
            return new XmlNameImpl(namespaceURI, localPart, prefix);
        }

        private void enqueue(XmlEventImpl xmlEventImpl) {
            boolean z4 = $assertionsDisabled;
            if (!z4 && xmlEventImpl._next != null) {
                throw new AssertionError();
            }
            XmlEventImpl xmlEventImpl2 = this._in;
            if (xmlEventImpl2 != null) {
                xmlEventImpl2._next = xmlEventImpl;
                this._in = xmlEventImpl;
            } else {
                if (!z4 && this._out != null) {
                    throw new AssertionError();
                }
                this._in = xmlEventImpl;
                this._out = xmlEventImpl;
            }
        }

        public XMLEvent dequeue() {
            if (this._out == null) {
                enterLocale();
                try {
                    if (!process()) {
                        return null;
                    }
                } finally {
                    exitLocale();
                }
            }
            XmlEventImpl xmlEventImpl = this._out;
            if (xmlEventImpl == null) {
                return null;
            }
            XmlEventImpl xmlEventImpl2 = xmlEventImpl._next;
            this._out = xmlEventImpl2;
            if (xmlEventImpl2 == null) {
                this._in = null;
            }
            return xmlEventImpl;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitComment(SaveCur saveCur) {
            enqueue(new CommentImpl(saveCur.getChars(), saveCur._cchSrc, saveCur._offSrc));
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitDocType(String str, String str2, String str3) {
            enqueue(new StartDocumentImpl(str3, null, true, null));
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public boolean emitElement(SaveCur saveCur, ArrayList arrayList, ArrayList arrayList2) {
            if (!$assertionsDisabled && !saveCur.isElem()) {
                throw new AssertionError();
            }
            iterateMappings();
            while (hasMapping()) {
                enqueue(new StartPrefixMappingImpl(mappingPrefix(), mappingUri()));
                nextMapping();
            }
            StartElementImpl.XmlnsAttributeImpl xmlnsAttributeImpl = null;
            int i10 = 0;
            StartElementImpl.NormalAttributeImpl normalAttributeImpl = null;
            StartElementImpl.NormalAttributeImpl normalAttributeImpl2 = null;
            while (i10 < arrayList.size()) {
                StartElementImpl.NormalAttributeImpl normalAttributeImpl3 = new StartElementImpl.NormalAttributeImpl(computeName((QName) arrayList.get(i10), this, true), (String) arrayList2.get(i10));
                if (normalAttributeImpl == null) {
                    normalAttributeImpl = normalAttributeImpl3;
                } else {
                    normalAttributeImpl2._next = normalAttributeImpl3;
                }
                i10++;
                normalAttributeImpl2 = normalAttributeImpl3;
            }
            iterateMappings();
            StartElementImpl.XmlnsAttributeImpl xmlnsAttributeImpl2 = null;
            while (hasMapping()) {
                StartElementImpl.XmlnsAttributeImpl xmlnsAttributeImpl3 = new StartElementImpl.XmlnsAttributeImpl(mappingPrefix(), mappingUri());
                if (xmlnsAttributeImpl == null) {
                    xmlnsAttributeImpl = xmlnsAttributeImpl3;
                } else {
                    xmlnsAttributeImpl2._next = xmlnsAttributeImpl3;
                }
                nextMapping();
                xmlnsAttributeImpl2 = xmlnsAttributeImpl3;
            }
            enqueue(new StartElementImpl(computeName(saveCur.getName(), this, false), normalAttributeImpl, xmlnsAttributeImpl, getPrefixMap()));
            return false;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitEndDoc(SaveCur saveCur) {
            enqueue(new EndDocumentImpl());
        }

        public void emitEndPrefixMappings() {
            iterateMappings();
            while (hasMapping()) {
                String strMappingPrefix = mappingPrefix();
                mappingUri();
                enqueue(new EndPrefixMappingImpl(strMappingPrefix));
                nextMapping();
            }
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitFinish(SaveCur saveCur) {
            if (saveCur.isRoot()) {
                enqueue(new EndDocumentImpl());
            } else {
                enqueue(new EndElementImpl(computeName(saveCur.getName(), this, false)));
            }
            emitEndPrefixMappings();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitProcinst(SaveCur saveCur) {
            QName name = saveCur.getName();
            enqueue(new ProcessingInstructionImpl(name != null ? name.getLocalPart() : null, saveCur.getChars(), saveCur._cchSrc, saveCur._offSrc));
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitStartDoc(SaveCur saveCur) {
            emitDocType(null, null, null);
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitText(SaveCur saveCur) {
            if (!$assertionsDisabled && !saveCur.isText()) {
                throw new AssertionError();
            }
            enqueue(new CharacterDataImpl(saveCur.getChars(), saveCur._cchSrc, saveCur._offSrc));
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$store$Saver == null) {
            class$org$apache$xmlbeans$impl$store$Saver = class$("org.apache.xmlbeans.impl.store.Saver");
        }
        $assertionsDisabled = true;
        _newLine = SystemProperties.getProperty("line.separator") == null ? "\n" : SystemProperties.getProperty("line.separator");
    }

    public Saver(Cur cur, XmlOptions xmlOptions) {
        if (!$assertionsDisabled && !cur._locale.entered()) {
            throw new AssertionError();
        }
        XmlOptions xmlOptionsMaskNull = XmlOptions.maskNull(xmlOptions);
        this._cur = createSaveCur(cur, xmlOptionsMaskNull);
        Locale locale = cur._locale;
        this._locale = locale;
        this._version = locale.version();
        this._namespaceStack = new ArrayList();
        this._uriMap = new HashMap();
        this._prefixMap = new HashMap();
        this._attrNames = new ArrayList();
        this._attrValues = new ArrayList();
        addMapping("xml", "http://www.w3.org/XML/1998/namespace");
        if (xmlOptionsMaskNull.hasOption(XmlOptions.SAVE_IMPLICIT_NAMESPACES)) {
            Map map = (Map) xmlOptionsMaskNull.get(XmlOptions.SAVE_IMPLICIT_NAMESPACES);
            for (String str : map.keySet()) {
                addMapping(str, (String) map.get(str));
            }
        }
        if (xmlOptionsMaskNull.hasOption(XmlOptions.SAVE_SUBSTITUTE_CHARACTERS)) {
            this._replaceChar = (XmlOptionCharEscapeMap) xmlOptionsMaskNull.get(XmlOptions.SAVE_SUBSTITUTE_CHARACTERS);
        }
        if (getNamespaceForPrefix("") == null) {
            String str2 = new String("");
            this._initialDefaultUri = str2;
            addMapping("", str2);
        }
        if (xmlOptionsMaskNull.hasOption(XmlOptions.SAVE_AGGRESSIVE_NAMESPACES) && !(this instanceof SynthNamespaceSaver)) {
            SynthNamespaceSaver synthNamespaceSaver = new SynthNamespaceSaver(cur, xmlOptionsMaskNull);
            while (synthNamespaceSaver.process()) {
            }
            if (!synthNamespaceSaver._synthNamespaces.isEmpty()) {
                this._preComputedNamespaces = synthNamespaceSaver._synthNamespaces;
            }
        }
        this._useDefaultNamespace = xmlOptionsMaskNull.hasOption(XmlOptions.SAVE_USE_DEFAULT_NAMESPACE);
        this._saveNamespacesFirst = xmlOptionsMaskNull.hasOption(XmlOptions.SAVE_NAMESPACES_FIRST);
        if (xmlOptionsMaskNull.hasOption(XmlOptions.SAVE_SUGGESTED_PREFIXES)) {
            this._suggestedPrefixes = (Map) xmlOptionsMaskNull.get(XmlOptions.SAVE_SUGGESTED_PREFIXES);
        }
        this._ancestorNamespaces = this._cur.getAncestorNamespaces();
    }

    private final void addMapping(String str, String str2) {
        String str3;
        boolean z4 = $assertionsDisabled;
        if (!z4 && str2 == null) {
            throw new AssertionError();
        }
        if (!z4 && str == null) {
            throw new AssertionError();
        }
        String str4 = (String) this._prefixMap.get(str);
        if (str4 == null) {
            str3 = null;
        } else if (str4.equals(str2)) {
            str4 = null;
            str3 = null;
        } else {
            int size = this._namespaceStack.size();
            str3 = null;
            while (size > 0) {
                if (this._namespaceStack.get(size - 1) != null) {
                    if (this._namespaceStack.get(size - 7).equals(str4) && ((str3 = (String) this._namespaceStack.get(size - 8)) == null || !str3.equals(str))) {
                        break;
                    } else {
                        size -= 8;
                    }
                } else {
                    size--;
                }
            }
            if (!$assertionsDisabled && size <= 0) {
                throw new AssertionError();
            }
        }
        this._namespaceStack.add(this._uriMap.get(str2));
        this._namespaceStack.add(str2);
        if (str4 != null) {
            this._namespaceStack.add(this._uriMap.get(str4));
            this._namespaceStack.add(str4);
        } else {
            this._namespaceStack.add(null);
            this._namespaceStack.add(null);
        }
        this._namespaceStack.add(str);
        this._namespaceStack.add(this._prefixMap.get(str));
        this._namespaceStack.add(str);
        this._namespaceStack.add(str2);
        this._uriMap.put(str2, str);
        this._prefixMap.put(str, str2);
        if (str4 != null) {
            this._uriMap.put(str4, str3);
        }
    }

    private final void addNewFrameMapping(String str, String str2, boolean z4) {
        if (str.length() == 0 || str2.length() > 0) {
            if (!z4 || str.length() > 0 || str2.length() == 0) {
                iterateMappings();
                while (hasMapping()) {
                    if (mappingPrefix().equals(str)) {
                        return;
                    } else {
                        nextMapping();
                    }
                }
                if (str2.equals(getNamespaceForPrefix(str))) {
                    return;
                }
                addMapping(str, str2);
            }
        }
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    private static SaveCur createSaveCur(Cur cur, XmlOptions xmlOptions) {
        SaveCur fragSaveCur;
        QName qName = (QName) xmlOptions.get(XmlOptions.SAVE_SYNTHETIC_DOCUMENT_ELEMENT);
        QName qName2 = qName == null ? xmlOptions.hasOption(XmlOptions.SAVE_USE_OPEN_FRAGMENT) ? Locale._openuriFragment : Locale._xmlFragment : qName;
        boolean z4 = xmlOptions.hasOption(XmlOptions.SAVE_INNER) && !xmlOptions.hasOption(XmlOptions.SAVE_OUTER);
        Cur curTempCur = cur.tempCur();
        Cur curTempCur2 = cur.tempCur();
        int iKind = cur.kind();
        if (iKind != 1) {
            fragSaveCur = null;
            if (iKind == 2) {
                if (z4) {
                    positionToInner(cur, curTempCur, curTempCur2);
                    if (Locale.isFragment(curTempCur, curTempCur2)) {
                        qName = qName2;
                    }
                    fragSaveCur = new FragSaveCur(curTempCur, curTempCur2, qName);
                } else if (qName != null) {
                    positionToInner(cur, curTempCur, curTempCur2);
                    fragSaveCur = new FragSaveCur(curTempCur, curTempCur2, qName);
                } else {
                    curTempCur.moveToCur(cur);
                    curTempCur2.moveToCur(cur);
                    curTempCur2.skip();
                    fragSaveCur = new FragSaveCur(curTempCur, curTempCur2, null);
                }
            }
        } else {
            positionToInner(cur, curTempCur, curTempCur2);
            fragSaveCur = Locale.isFragment(curTempCur, curTempCur2) ? new FragSaveCur(curTempCur, curTempCur2, qName2) : qName != null ? new FragSaveCur(curTempCur, curTempCur2, qName) : new DocSaveCur(cur);
        }
        if (fragSaveCur == null) {
            boolean z7 = $assertionsDisabled;
            if (!z7 && iKind >= 0 && iKind != 3 && iKind != 4 && iKind != 5 && iKind != 0) {
                throw new AssertionError();
            }
            if (iKind < 0) {
                curTempCur.moveToCur(cur);
                curTempCur2.moveToCur(cur);
            } else if (iKind == 0) {
                curTempCur.moveToCur(cur);
                curTempCur2.moveToCur(cur);
                curTempCur2.next();
            } else if (z4) {
                curTempCur.moveToCur(cur);
                curTempCur.next();
                curTempCur2.moveToCur(cur);
                curTempCur2.toEnd();
            } else if (iKind == 3) {
                curTempCur.moveToCur(cur);
                curTempCur2.moveToCur(cur);
            } else {
                if (!z7 && iKind != 4 && iKind != 5) {
                    throw new AssertionError();
                }
                curTempCur.moveToCur(cur);
                curTempCur2.moveToCur(cur);
                curTempCur2.skip();
            }
            fragSaveCur = new FragSaveCur(curTempCur, curTempCur2, qName2);
        }
        String str = (String) xmlOptions.get(XmlOptions.SAVE_FILTER_PROCINST);
        if (str != null) {
            fragSaveCur = new FilterPiSaveCur(fragSaveCur, str);
        }
        if (xmlOptions.hasOption(XmlOptions.SAVE_PRETTY_PRINT)) {
            fragSaveCur = new PrettySaveCur(fragSaveCur, xmlOptions);
        }
        curTempCur.release();
        curTempCur2.release();
        return fragSaveCur;
    }

    private final void dumpMappings() {
        int size = this._namespaceStack.size();
        while (size > 0) {
            int i10 = size - 1;
            if (this._namespaceStack.get(i10) == null) {
                System.out.println("----------------");
                size--;
            } else {
                PrintStream printStream = System.out;
                printStream.print("Mapping: ");
                printStream.print(this._namespaceStack.get(size - 2));
                printStream.print(" -> ");
                printStream.print(this._namespaceStack.get(i10));
                printStream.println();
                printStream.print("Prefix Undo: ");
                printStream.print(this._namespaceStack.get(size - 4));
                printStream.print(" -> ");
                printStream.print(this._namespaceStack.get(size - 3));
                printStream.println();
                printStream.print("Uri Rename: ");
                printStream.print(this._namespaceStack.get(size - 5));
                printStream.print(" -> ");
                printStream.print(this._namespaceStack.get(size - 6));
                printStream.println();
                printStream.print("UriUndo: ");
                printStream.print(this._namespaceStack.get(size - 7));
                printStream.print(" -> ");
                printStream.print(this._namespaceStack.get(size - 8));
                printStream.println();
                printStream.println();
                size -= 8;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String ensureMapping(String str, String str2, boolean z4, boolean z7) {
        if (!$assertionsDisabled && str == null) {
            throw new AssertionError();
        }
        if (str.length() == 0) {
            return null;
        }
        String str3 = (String) this._uriMap.get(str);
        if (str3 != null && (str3.length() > 0 || !z7)) {
            return str3;
        }
        if (str2 != null && str2.length() == 0) {
            str2 = null;
        }
        if (str2 == null || !tryPrefix(str2)) {
            Map map = this._suggestedPrefixes;
            if (map != null && map.containsKey(str) && tryPrefix((String) this._suggestedPrefixes.get(str))) {
                str2 = (String) this._suggestedPrefixes.get(str);
            } else if (z4 && this._useDefaultNamespace) {
                str2 = "";
                if (!tryPrefix("")) {
                }
            } else {
                String strSuggestPrefix = QNameHelper.suggestPrefix(str);
                String string = strSuggestPrefix;
                int i10 = 1;
                while (!tryPrefix(string)) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(strSuggestPrefix);
                    stringBuffer.append(i10);
                    string = stringBuffer.toString();
                    i10++;
                }
                str2 = string;
            }
        }
        if (!$assertionsDisabled && str2 == null) {
            throw new AssertionError();
        }
        syntheticNamespace(str2, str, z4);
        addMapping(str2, str);
        return str2;
    }

    private final void popMappings() {
        while (true) {
            int size = this._namespaceStack.size();
            if (size == 0) {
                return;
            }
            int i10 = size - 1;
            if (this._namespaceStack.get(i10) == null) {
                this._namespaceStack.remove(i10);
                return;
            }
            int i11 = size - 7;
            Object obj = this._namespaceStack.get(i11);
            int i12 = size - 8;
            Object obj2 = this._namespaceStack.get(i12);
            if (obj2 == null) {
                this._uriMap.remove(obj);
            } else {
                this._uriMap.put(obj, obj2);
            }
            int i13 = size - 4;
            Object obj3 = this._namespaceStack.get(i13);
            int i14 = size - 3;
            Object obj4 = this._namespaceStack.get(i14);
            if (obj4 == null) {
                this._prefixMap.remove(obj3);
            } else {
                this._prefixMap.put(obj3, obj4);
            }
            int i15 = size - 5;
            String str = (String) this._namespaceStack.get(i15);
            if (str != null) {
                this._uriMap.put(str, this._namespaceStack.get(size - 6));
            }
            this._namespaceStack.remove(i10);
            this._namespaceStack.remove(size - 2);
            this._namespaceStack.remove(i14);
            this._namespaceStack.remove(i13);
            this._namespaceStack.remove(i15);
            this._namespaceStack.remove(size - 6);
            this._namespaceStack.remove(i11);
            this._namespaceStack.remove(i12);
        }
    }

    private static void positionToInner(Cur cur, Cur cur2, Cur cur3) {
        if (!$assertionsDisabled && !cur.isContainer()) {
            throw new AssertionError();
        }
        cur2.moveToCur(cur);
        if (!cur2.toFirstAttr()) {
            cur2.next();
        }
        cur3.moveToCur(cur);
        cur3.toEnd();
    }

    private final void processElement() {
        if (!$assertionsDisabled && (!this._cur.isElem() || this._cur.getName() == null)) {
            throw new AssertionError();
        }
        QName name = this._cur.getName();
        boolean z4 = name.getNamespaceURI().length() == 0;
        pushMappings(this._cur, z4);
        ensureMapping(name.getNamespaceURI(), name.getPrefix(), !z4, false);
        this._attrNames.clear();
        this._attrValues.clear();
        this._cur.push();
        boolean firstAttr = this._cur.toFirstAttr();
        while (firstAttr) {
            if (this._cur.isNormalAttr()) {
                QName name2 = this._cur.getName();
                this._attrNames.add(name2);
                int size = this._attrNames.size() - 2;
                while (true) {
                    if (size < 0) {
                        this._attrValues.add(this._cur.getAttrValue());
                        ensureMapping(name2.getNamespaceURI(), name2.getPrefix(), false, true);
                        break;
                    } else {
                        if (this._attrNames.get(size).equals(name2)) {
                            ArrayList arrayList = this._attrNames;
                            arrayList.remove(arrayList.size() - 1);
                            break;
                        }
                        size--;
                    }
                }
            }
            firstAttr = this._cur.toNextAttr();
        }
        this._cur.pop();
        Map map = this._preComputedNamespaces;
        if (map != null) {
            for (String str : map.keySet()) {
                String str2 = (String) this._preComputedNamespaces.get(str);
                ensureMapping(str, str2, str2.length() == 0 && !z4, false);
            }
            this._preComputedNamespaces = null;
        }
        if (emitElement(this._cur, this._attrNames, this._attrValues)) {
            popMappings();
            this._cur.toEnd();
        }
    }

    private final void processFinish() {
        emitFinish(this._cur);
        popMappings();
    }

    private final void processRoot() {
        String doctypeSystemId;
        String localPart;
        if (!$assertionsDisabled && !this._cur.isRoot()) {
            throw new AssertionError();
        }
        XmlDocumentProperties docProps = this._cur.getDocProps();
        if (docProps != null) {
            doctypeSystemId = docProps.getDoctypeSystemId();
            localPart = docProps.getDoctypeName();
        } else {
            doctypeSystemId = null;
            localPart = null;
        }
        if (doctypeSystemId != null || localPart != null) {
            if (localPart == null) {
                this._cur.push();
                while (!this._cur.isElem() && this._cur.next()) {
                }
                if (this._cur.isElem()) {
                    localPart = this._cur.getName().getLocalPart();
                }
                this._cur.pop();
            }
            String doctypePublicId = docProps.getDoctypePublicId();
            if (localPart != null) {
                emitDocType(localPart, doctypePublicId, doctypeSystemId);
                return;
            }
        }
        emitStartDoc(this._cur);
    }

    private final void pushMappings(SaveCur saveCur, boolean z4) {
        if (!$assertionsDisabled && !saveCur.isContainer()) {
            throw new AssertionError();
        }
        this._namespaceStack.add(null);
        saveCur.push();
        boolean firstAttr = saveCur.toFirstAttr();
        while (firstAttr) {
            if (saveCur.isXmlns()) {
                addNewFrameMapping(saveCur.getXmlnsPrefix(), saveCur.getXmlnsUri(), z4);
            }
            firstAttr = saveCur.toNextAttr();
        }
        saveCur.pop();
        if (this._ancestorNamespaces != null) {
            for (int i10 = 0; i10 < this._ancestorNamespaces.size(); i10 += 2) {
                addNewFrameMapping((String) this._ancestorNamespaces.get(i10), (String) this._ancestorNamespaces.get(i10 + 1), z4);
            }
            this._ancestorNamespaces = null;
        }
        if (z4) {
            String str = (String) this._prefixMap.get("");
            if (!$assertionsDisabled && str == null) {
                throw new AssertionError();
            }
            if (str.length() > 0) {
                addMapping("", "");
            }
        }
    }

    private final boolean tryPrefix(String str) {
        if (str == null || Locale.beginsWithXml(str)) {
            return false;
        }
        String str2 = (String) this._prefixMap.get(str);
        if (str2 != null) {
            return str.length() <= 0 && str2 == this._initialDefaultUri;
        }
        return true;
    }

    public abstract void emitComment(SaveCur saveCur);

    public abstract void emitDocType(String str, String str2, String str3);

    public abstract boolean emitElement(SaveCur saveCur, ArrayList arrayList, ArrayList arrayList2);

    public abstract void emitEndDoc(SaveCur saveCur);

    public abstract void emitFinish(SaveCur saveCur);

    public abstract void emitProcinst(SaveCur saveCur);

    public abstract void emitStartDoc(SaveCur saveCur);

    public abstract void emitText(SaveCur saveCur);

    public void enterLocale() {
        this._locale.enter();
    }

    public void exitLocale() {
        this._locale.exit();
    }

    public final String getNamespaceForPrefix(String str) {
        if ($assertionsDisabled || !str.equals("xml") || this._prefixMap.get(str).equals("http://www.w3.org/XML/1998/namespace")) {
            return (String) this._prefixMap.get(str);
        }
        throw new AssertionError();
    }

    public String getNonDefaultUriMapping(String str) {
        String str2 = (String) this._uriMap.get(str);
        if (str2 != null && str2.length() > 0) {
            return str2;
        }
        for (String str3 : this._prefixMap.keySet()) {
            if (str3.length() > 0 && this._prefixMap.get(str3).equals(str)) {
                return str3;
            }
        }
        if ($assertionsDisabled) {
            return null;
        }
        throw new AssertionError("Could not find non-default mapping");
    }

    public Map getPrefixMap() {
        return this._prefixMap;
    }

    public final String getUriMapping(String str) {
        if ($assertionsDisabled || this._uriMap.get(str) != null) {
            return (String) this._uriMap.get(str);
        }
        throw new AssertionError();
    }

    public boolean hasMapping() {
        return this._currentMapping < this._namespaceStack.size();
    }

    public boolean hasMappings() {
        int size = this._namespaceStack.size();
        return size > 0 && this._namespaceStack.get(size - 1) != null;
    }

    public void iterateMappings() {
        this._currentMapping = this._namespaceStack.size();
        while (true) {
            int i10 = this._currentMapping;
            if (i10 <= 0 || this._namespaceStack.get(i10 - 1) == null) {
                return;
            } else {
                this._currentMapping -= 8;
            }
        }
    }

    public String mappingPrefix() {
        if ($assertionsDisabled || hasMapping()) {
            return (String) this._namespaceStack.get(this._currentMapping + 6);
        }
        throw new AssertionError();
    }

    public String mappingUri() {
        if ($assertionsDisabled || hasMapping()) {
            return (String) this._namespaceStack.get(this._currentMapping + 7);
        }
        throw new AssertionError();
    }

    public void nextMapping() {
        this._currentMapping += 8;
    }

    public final boolean process() {
        if (!$assertionsDisabled && !this._locale.entered()) {
            throw new AssertionError();
        }
        if (this._cur == null) {
            return false;
        }
        if (this._version != this._locale.version()) {
            throw new ConcurrentModificationException("Document changed during save");
        }
        int iKind = this._cur.kind();
        if (iKind == -2) {
            processFinish();
        } else {
            if (iKind == -1) {
                emitEndDoc(this._cur);
                this._cur.release();
                this._cur = null;
                return true;
            }
            if (iKind == 0) {
                emitText(this._cur);
            } else if (iKind == 1) {
                processRoot();
            } else if (iKind == 2) {
                processElement();
            } else if (iKind == 4) {
                emitComment(this._cur);
                this._cur.toEnd();
            } else {
                if (iKind != 5) {
                    throw new RuntimeException("Unexpected kind");
                }
                emitProcinst(this._cur);
                this._cur.toEnd();
            }
        }
        this._cur.next();
        return true;
    }

    public boolean saveNamespacesFirst() {
        return this._saveNamespacesFirst;
    }

    public void syntheticNamespace(String str, String str2, boolean z4) {
    }

    public static final class OptimizedForSpeedSaver extends Saver {
        static final /* synthetic */ boolean $assertionsDisabled;
        private char[] _buf;
        Writer _w;

        public static class SaverIOException extends RuntimeException {
            public SaverIOException(IOException iOException) {
                super(iOException);
            }
        }

        static {
            if (Saver.class$org$apache$xmlbeans$impl$store$Saver == null) {
                Saver.class$org$apache$xmlbeans$impl$store$Saver = Saver.class$("org.apache.xmlbeans.impl.store.Saver");
            }
            $assertionsDisabled = true;
        }

        public OptimizedForSpeedSaver(Cur cur, Writer writer) {
            super(cur, XmlOptions.maskNull(null));
            this._buf = new char[1024];
            this._w = writer;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private void emit(String str) {
            try {
                this._w.write(str);
            } catch (IOException e) {
                throw new SaverIOException(e);
            }
        }

        private void emitAttrHelper(QName qName, String str) {
            emit(' ');
            emitName(qName, true);
            emit('=', '\"');
            emitAttrValue(str);
            emit('\"');
        }

        private void emitAttrValue(CharSequence charSequence) {
            int length = charSequence.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = charSequence.charAt(i10);
                if (cCharAt == '<') {
                    emit("&lt;");
                } else if (cCharAt == '&') {
                    emit("&amp;");
                } else if (cCharAt == '\"') {
                    emit("&quot;");
                } else {
                    emit(cCharAt);
                }
            }
        }

        private void emitLiteral(String str) {
            if (str.indexOf("\"") < 0) {
                emit('\"');
                emit(str);
                emit('\"');
            } else {
                emit('\'');
                emit(str);
                emit('\'');
            }
        }

        private void emitName(QName qName, boolean z4) {
            boolean z7 = $assertionsDisabled;
            if (!z7 && qName == null) {
                throw new AssertionError();
            }
            String namespaceURI = qName.getNamespaceURI();
            if (!z7 && namespaceURI == null) {
                throw new AssertionError();
            }
            if (namespaceURI.length() != 0) {
                String prefix = qName.getPrefix();
                String namespaceForPrefix = getNamespaceForPrefix(prefix);
                if (namespaceForPrefix == null || !namespaceForPrefix.equals(namespaceURI)) {
                    prefix = getUriMapping(namespaceURI);
                }
                if (z4 && prefix.length() == 0) {
                    prefix = getNonDefaultUriMapping(namespaceURI);
                }
                if (prefix.length() > 0) {
                    emit(prefix);
                    emit(NameUtil.COLON);
                }
            }
            if (!z7 && qName.getLocalPart().length() <= 0) {
                throw new AssertionError();
            }
            emit(qName.getLocalPart());
        }

        private void emitNamespacesHelper() {
            iterateMappings();
            while (hasMapping()) {
                emit(' ');
                emitXmlns(mappingPrefix(), mappingUri());
                nextMapping();
            }
        }

        private void entitizeAndWriteCommentText(int i10) {
            int i11 = 0;
            boolean z4 = false;
            while (i11 < i10) {
                char c6 = this._buf[i11];
                if (isBadChar(c6)) {
                    this._buf[i11] = '?';
                } else if (c6 != '-') {
                    z4 = false;
                } else if (z4) {
                    this._buf[i11] = ' ';
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (i11 == this._buf.length) {
                    i11 = 0;
                }
                i11++;
            }
            char[] cArr = this._buf;
            int i12 = i10 - 1;
            if (cArr[i12] == '-') {
                cArr[i12] = ' ';
            }
            emit(cArr, 0, i10);
        }

        private void entitizeAndWritePIText(int i10) {
            boolean z4 = false;
            for (int i11 = 0; i11 < i10; i11++) {
                char c6 = this._buf[i11];
                if (isBadChar(c6)) {
                    this._buf[i11] = '?';
                    c6 = '?';
                }
                if (c6 != '>') {
                    z4 = c6 == '?';
                } else if (z4) {
                    this._buf[i11] = ' ';
                }
            }
            emit(this._buf, 0, i10);
        }

        private void entitizeAndWriteText(int i10) {
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                char[] cArr = this._buf;
                char c6 = cArr[i12];
                if (c6 == '&') {
                    emit(cArr, i11, i12 - i11);
                    emit("&amp;");
                } else if (c6 == '<') {
                    emit(cArr, i11, i12 - i11);
                    emit("&lt;");
                }
                i11 = i12 + 1;
            }
            emit(this._buf, i11, i10 - i11);
        }

        private boolean isBadChar(char c6) {
            return (c6 < ' ' || c6 > 55295) && (c6 < 57344 || c6 > 65533) && !((c6 >= 0 && c6 <= 65535) || c6 == '\t' || c6 == '\n' || c6 == '\r');
        }

        public static void save(Cur cur, Writer writer) throws IOException {
            try {
                do {
                } while (new OptimizedForSpeedSaver(cur, writer).process());
            } catch (SaverIOException e) {
                throw ((IOException) e.getCause());
            }
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitComment(SaveCur saveCur) {
            if (!$assertionsDisabled && !saveCur.isComment()) {
                throw new AssertionError();
            }
            emit("<!--");
            saveCur.push();
            saveCur.next();
            emitCommentText(saveCur);
            saveCur.pop();
            emit("-->");
        }

        public void emitCommentText(SaveCur saveCur) {
            if (!$assertionsDisabled && !saveCur.isText()) {
                throw new AssertionError();
            }
            Object chars = saveCur.getChars();
            int i10 = saveCur._cchSrc;
            int i11 = saveCur._offSrc;
            int i12 = 0;
            while (i12 < i10) {
                int i13 = i12 + 512 > i10 ? i10 : 512;
                CharUtil.getChars(this._buf, 0, chars, i11 + i12, i13);
                entitizeAndWriteCommentText(i13 - i12);
                i12 = i13;
            }
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitDocType(String str, String str2, String str3) {
            if (!$assertionsDisabled && str == null) {
                throw new AssertionError();
            }
            emit("<!DOCTYPE ");
            emit(str);
            if (str2 == null && str3 != null) {
                emit(" SYSTEM ");
                emitLiteral(str3);
            } else if (str2 != null) {
                emit(" PUBLIC ");
                emitLiteral(str2);
                emit(' ');
                emitLiteral(str3);
            }
            emit('>');
            emit(Saver._newLine);
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public boolean emitElement(SaveCur saveCur, ArrayList arrayList, ArrayList arrayList2) {
            if (!$assertionsDisabled && !saveCur.isElem()) {
                throw new AssertionError();
            }
            emit('<');
            emitName(saveCur.getName(), false);
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                emitAttrHelper((QName) arrayList.get(i10), (String) arrayList2.get(i10));
            }
            if (!saveNamespacesFirst()) {
                emitNamespacesHelper();
            }
            if (saveCur.hasChildren() || saveCur.hasText()) {
                emit('>');
                return false;
            }
            emit('/', '>');
            return true;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitEndDoc(SaveCur saveCur) {
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitFinish(SaveCur saveCur) {
            emit('<', '/');
            emitName(saveCur.getName(), false);
            emit('>');
        }

        public void emitPiText(SaveCur saveCur) {
            if (!$assertionsDisabled && !saveCur.isText()) {
                throw new AssertionError();
            }
            Object chars = saveCur.getChars();
            int i10 = saveCur._cchSrc;
            int i11 = saveCur._offSrc;
            int i12 = 0;
            while (i12 < i10) {
                int i13 = i12 + 512 > i10 ? i10 : 512;
                CharUtil.getChars(this._buf, 0, chars, i11 + i12, i13);
                entitizeAndWritePIText(i13 - i12);
                i12 = i13;
            }
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitProcinst(SaveCur saveCur) {
            if (!$assertionsDisabled && !saveCur.isProcinst()) {
                throw new AssertionError();
            }
            emit("<?");
            emit(saveCur.getName().getLocalPart());
            saveCur.push();
            saveCur.next();
            if (saveCur.isText()) {
                emit(' ');
                emitPiText(saveCur);
            }
            saveCur.pop();
            emit("?>");
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitStartDoc(SaveCur saveCur) {
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitText(SaveCur saveCur) {
            if (!$assertionsDisabled && !saveCur.isText()) {
                throw new AssertionError();
            }
            Object chars = saveCur.getChars();
            int i10 = saveCur._cchSrc;
            int i11 = saveCur._offSrc;
            int i12 = 0;
            while (i12 < i10) {
                int i13 = i12 + 512 > i10 ? i10 : 512;
                CharUtil.getChars(this._buf, 0, chars, i11 + i12, i13);
                entitizeAndWriteText(i13 - i12);
                i12 = i13;
            }
        }

        public void emitXmlns(String str, String str2) {
            boolean z4 = $assertionsDisabled;
            if (!z4 && str == null) {
                throw new AssertionError();
            }
            if (!z4 && str2 == null) {
                throw new AssertionError();
            }
            emit("xmlns");
            if (str.length() > 0) {
                emit(NameUtil.COLON);
                emit(str);
            }
            emit('=', '\"');
            emitAttrValue(str2);
            emit('\"');
        }

        private void emit(char c6) {
            try {
                char[] cArr = this._buf;
                cArr[0] = c6;
                this._w.write(cArr, 0, 1);
            } catch (IOException e) {
                throw new SaverIOException(e);
            }
        }

        private void emit(char c6, char c10) {
            try {
                char[] cArr = this._buf;
                cArr[0] = c6;
                cArr[1] = c10;
                this._w.write(cArr, 0, 2);
            } catch (IOException e) {
                throw new SaverIOException(e);
            }
        }

        private void emit(char[] cArr, int i10, int i11) {
            try {
                this._w.write(cArr, i10, i11);
            } catch (IOException e) {
                throw new SaverIOException(e);
            }
        }
    }

    public static final class InputStreamSaver extends InputStream {
        static final /* synthetic */ boolean $assertionsDisabled;
        private boolean _closed;
        private OutputStreamWriter _converter;
        private Locale _locale;
        private OutputStreamImpl _outStreamImpl;
        private TextSaver _textSaver;

        static {
            if (Saver.class$org$apache$xmlbeans$impl$store$Saver == null) {
                Saver.class$org$apache$xmlbeans$impl$store$Saver = Saver.class$("org.apache.xmlbeans.impl.store.Saver");
            }
            $assertionsDisabled = true;
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:0x004a */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x0053 */
        /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: org.apache.xmlbeans.impl.store.Saver$1 */
        /* JADX DEBUG: Multi-variable search result rejected for r2v11, resolved type: org.apache.xmlbeans.impl.store.Saver$1 */
        /* JADX DEBUG: Multi-variable search result rejected for r2v12, resolved type: org.apache.xmlbeans.impl.store.Saver$1 */
        /* JADX DEBUG: Multi-variable search result rejected for r2v13, resolved type: java.lang.String */
        /* JADX DEBUG: Multi-variable search result rejected for r2v14, resolved type: java.lang.String */
        /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: java.lang.String */
        /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: java.lang.String */
        /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: java.lang.String */
        /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: java.lang.String */
        /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: java.lang.String */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v2 */
        public InputStreamSaver(Cur cur, XmlOptions xmlOptions) throws Throwable {
            String java2IANAMapping;
            Locale locale = cur._locale;
            this._locale = locale;
            this._closed = false;
            if (!$assertionsDisabled && !locale.entered()) {
                throw new AssertionError();
            }
            XmlOptions xmlOptionsMaskNull = XmlOptions.maskNull(xmlOptions);
            String iANA2JavaMapping = 0;
            iANA2JavaMapping = 0;
            this._outStreamImpl = new OutputStreamImpl();
            XmlDocumentProperties docProps = Locale.getDocProps(cur, false);
            if (docProps != null && docProps.getEncoding() != null) {
                iANA2JavaMapping = EncodingMap.getIANA2JavaMapping(docProps.getEncoding());
            }
            String java2IANAMapping2 = xmlOptionsMaskNull.hasOption(XmlOptions.CHARACTER_ENCODING) ? (String) xmlOptionsMaskNull.get(XmlOptions.CHARACTER_ENCODING) : iANA2JavaMapping;
            if (java2IANAMapping2 != 0 && (java2IANAMapping = EncodingMap.getJava2IANAMapping(java2IANAMapping2)) != null) {
                java2IANAMapping2 = java2IANAMapping;
            }
            java2IANAMapping2 = java2IANAMapping2 == 0 ? EncodingMap.getJava2IANAMapping("UTF8") : java2IANAMapping2;
            String iANA2JavaMapping2 = EncodingMap.getIANA2JavaMapping(java2IANAMapping2);
            if (iANA2JavaMapping2 == null) {
                throw new IllegalStateException(W.f("Unknown encoding: ", java2IANAMapping2));
            }
            try {
                this._converter = new OutputStreamWriter(this._outStreamImpl, iANA2JavaMapping2);
                this._textSaver = new TextSaver(cur, xmlOptionsMaskNull, java2IANAMapping2);
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException(e);
            }
        }

        private void checkClosed() throws IOException {
            if (this._closed) {
                throw new IOException("Stream closed");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int ensure(int i10) {
            if (i10 <= 0) {
                i10 = 1;
            }
            int available = this._outStreamImpl.getAvailable();
            while (available < i10 && this._textSaver.write(this._converter, 2048) >= 2048) {
                available = this._outStreamImpl.getAvailable();
            }
            int available2 = this._outStreamImpl.getAvailable();
            if (available2 == 0) {
                return 0;
            }
            return available2;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this._closed = true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.io.InputStream
        public int read() throws IOException {
            int i10;
            checkClosed();
            if (this._locale.noSync()) {
                this._locale.enter();
                try {
                    return this._outStreamImpl.read();
                } finally {
                }
            }
            synchronized (this._locale) {
                try {
                    this._locale.enter();
                    try {
                        i10 = this._outStreamImpl.read();
                    } finally {
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return i10;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12;
            checkClosed();
            if (bArr != null) {
                if (i10 >= 0 && i10 <= bArr.length) {
                    if (this._locale.noSync()) {
                        this._locale.enter();
                        try {
                            return this._outStreamImpl.read(bArr, i10, i11);
                        } finally {
                        }
                    }
                    synchronized (this._locale) {
                        try {
                            this._locale.enter();
                            try {
                                i12 = this._outStreamImpl.read(bArr, i10, i11);
                            } finally {
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return i12;
                }
                throw new IndexOutOfBoundsException("Offset is not within buf");
            }
            throw new NullPointerException("buf to read into is null");
        }

        public final class OutputStreamImpl extends OutputStream {
            static final /* synthetic */ boolean $assertionsDisabled;
            private static final int _initialBufSize = 4096;
            byte[] _buf;
            int _free;
            int _in;
            int _out;

            static {
                if (Saver.class$org$apache$xmlbeans$impl$store$Saver == null) {
                    Saver.class$org$apache$xmlbeans$impl$store$Saver = Saver.class$("org.apache.xmlbeans.impl.store.Saver");
                }
                $assertionsDisabled = true;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            private OutputStreamImpl() {
            }

            public int getAvailable() {
                byte[] bArr = this._buf;
                if (bArr == null) {
                    return 0;
                }
                return bArr.length - this._free;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public int read() {
                if (InputStreamSaver.this.ensure(1) == 0) {
                    return -1;
                }
                if (!$assertionsDisabled && getAvailable() <= 0) {
                    throw new AssertionError();
                }
                byte[] bArr = this._buf;
                int i10 = this._out;
                byte b = bArr[i10];
                this._out = (i10 + 1) % bArr.length;
                this._free++;
                return b;
            }

            public void resize(int i10) {
                if (!$assertionsDisabled && i10 <= this._free) {
                    throw new AssertionError();
                }
                byte[] bArr = this._buf;
                int length = bArr == null ? 4096 : bArr.length * 2;
                int available = getAvailable();
                while (length - available < i10) {
                    length *= 2;
                }
                byte[] bArr2 = new byte[length];
                if (available > 0) {
                    int i11 = this._out;
                    int i12 = this._in;
                    if (i11 == i12) {
                        System.arraycopy(this._buf, 0, bArr2, 0, available);
                    } else if (i12 > i11) {
                        System.arraycopy(this._buf, i11, bArr2, 0, available);
                    } else {
                        System.arraycopy(this._buf, i11, bArr2, 0, available - i12);
                        byte[] bArr3 = this._buf;
                        int i13 = this._in;
                        System.arraycopy(bArr3, 0, bArr2, available - i13, i13);
                    }
                    this._out = 0;
                    this._in = available;
                    this._free = (length - this._buf.length) + this._free;
                } else {
                    this._free += length;
                    if (!$assertionsDisabled && (this._in != 0 || this._out != 0)) {
                        throw new AssertionError();
                    }
                }
                this._buf = bArr2;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.io.OutputStream
            public void write(int i10) {
                if (this._free == 0) {
                    resize(1);
                }
                if (!$assertionsDisabled && this._free <= 0) {
                    throw new AssertionError();
                }
                byte[] bArr = this._buf;
                int i11 = this._in;
                bArr[i11] = (byte) i10;
                this._in = (i11 + 1) % bArr.length;
                this._free--;
            }

            public int read(byte[] bArr, int i10, int i11) {
                int iEnsure = InputStreamSaver.this.ensure(i11);
                if (iEnsure == 0) {
                    return -1;
                }
                if (bArr == null || i11 <= 0) {
                    return 0;
                }
                if (iEnsure < i11) {
                    i11 = iEnsure;
                }
                int i12 = this._out;
                if (i12 < this._in) {
                    System.arraycopy(this._buf, i12, bArr, i10, i11);
                } else {
                    byte[] bArr2 = this._buf;
                    int length = bArr2.length - i12;
                    if (length >= i11) {
                        System.arraycopy(bArr2, i12, bArr, i10, i11);
                    } else {
                        System.arraycopy(bArr2, i12, bArr, i10, length);
                        System.arraycopy(this._buf, 0, bArr, i10 + length, i11 - length);
                    }
                }
                this._out = (this._out + i11) % this._buf.length;
                this._free += i11;
                return i11;
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
            @Override // java.io.OutputStream
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void write(byte[] bArr, int i10, int i11) {
                boolean z4 = $assertionsDisabled;
                if (!z4 && i11 < 0) {
                    throw new AssertionError();
                }
                if (i11 == 0) {
                    return;
                }
                if (this._free < i11) {
                    resize(i11);
                }
                if (this._in == this._out) {
                    if (!z4 && getAvailable() != 0) {
                        throw new AssertionError();
                    }
                    if (!z4 && this._free != this._buf.length - getAvailable()) {
                        throw new AssertionError();
                    }
                    this._out = 0;
                    this._in = 0;
                }
                int i12 = this._in;
                if (i12 > this._out) {
                    byte[] bArr2 = this._buf;
                    int length = bArr2.length - i12;
                    if (i11 >= length) {
                        System.arraycopy(bArr, i10, bArr2, i12, length);
                        System.arraycopy(bArr, i10 + length, this._buf, 0, i11 - length);
                        this._in = (this._in + i11) % this._buf.length;
                    } else {
                        System.arraycopy(bArr, i10, this._buf, i12, i11);
                        this._in += i11;
                    }
                }
                this._free -= i11;
            }
        }
    }

    public static final class TextReader extends Reader {
        private boolean _closed = false;
        private Locale _locale;
        private TextSaver _textSaver;

        public TextReader(Cur cur, XmlOptions xmlOptions) {
            this._textSaver = new TextSaver(cur, xmlOptions, null);
            this._locale = cur._locale;
        }

        private void checkClosed() throws IOException {
            if (this._closed) {
                throw new IOException("Reader has been closed");
            }
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this._closed = true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.io.Reader
        public int read() throws IOException {
            int i10;
            checkClosed();
            if (this._locale.noSync()) {
                this._locale.enter();
                try {
                    return this._textSaver.read();
                } finally {
                }
            }
            synchronized (this._locale) {
                try {
                    this._locale.enter();
                    try {
                        i10 = this._textSaver.read();
                    } finally {
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return i10;
        }

        @Override // java.io.Reader
        public boolean ready() throws IOException {
            return !this._closed;
        }

        @Override // java.io.Reader
        public int read(char[] cArr) throws IOException {
            int i10;
            checkClosed();
            if (this._locale.noSync()) {
                this._locale.enter();
                try {
                    return this._textSaver.read(cArr, 0, cArr == null ? 0 : cArr.length);
                } finally {
                }
            }
            synchronized (this._locale) {
                try {
                    this._locale.enter();
                    try {
                        i10 = this._textSaver.read(cArr, 0, cArr == null ? 0 : cArr.length);
                    } finally {
                    }
                } finally {
                }
            }
            return i10;
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i10, int i11) throws IOException {
            int i12;
            checkClosed();
            if (this._locale.noSync()) {
                this._locale.enter();
                try {
                    return this._textSaver.read(cArr, i10, i11);
                } finally {
                }
            }
            synchronized (this._locale) {
                try {
                    this._locale.enter();
                    try {
                        i12 = this._textSaver.read(cArr, i10, i11);
                    } finally {
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return i12;
        }
    }

    public static final class TextSaver extends Saver {
        static final /* synthetic */ boolean $assertionsDisabled;
        private static final int _initialBufSize = 4096;
        private char[] _buf;
        private int _cdataEntityCountThreshold;
        private int _cdataLengthThreshold;
        private int _free;
        private int _in;
        private int _lastEmitCch;
        private int _lastEmitIn;
        private int _out;

        static {
            if (Saver.class$org$apache$xmlbeans$impl$store$Saver == null) {
                Saver.class$org$apache$xmlbeans$impl$store$Saver = Saver.class$("org.apache.xmlbeans.impl.store.Saver");
            }
            $assertionsDisabled = true;
        }

        public TextSaver(Cur cur, XmlOptions xmlOptions, String str) throws Throwable {
            super(cur, xmlOptions);
            this._cdataLengthThreshold = 32;
            this._cdataEntityCountThreshold = 5;
            boolean z4 = xmlOptions != null && xmlOptions.hasOption(XmlOptions.SAVE_NO_XML_DECL);
            if (xmlOptions != null && xmlOptions.hasOption(XmlOptions.SAVE_CDATA_LENGTH_THRESHOLD)) {
                this._cdataLengthThreshold = ((Integer) xmlOptions.get(XmlOptions.SAVE_CDATA_LENGTH_THRESHOLD)).intValue();
            }
            if (xmlOptions != null && xmlOptions.hasOption(XmlOptions.SAVE_CDATA_ENTITY_COUNT_THRESHOLD)) {
                this._cdataEntityCountThreshold = ((Integer) xmlOptions.get(XmlOptions.SAVE_CDATA_ENTITY_COUNT_THRESHOLD)).intValue();
            }
            if (str == null || z4) {
                return;
            }
            XmlDocumentProperties docProps = Locale.getDocProps(cur, false);
            String version = docProps == null ? null : docProps.getVersion();
            version = version == null ? "1.0" : version;
            emit("<?xml version=\"");
            emit(version);
            StringBuffer stringBufferF = a.f("\" encoding=\"", str, "\"?>");
            stringBufferF.append(Saver._newLine);
            emit(stringBufferF.toString());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private void emit(char c6) {
            preEmit(1);
            char[] cArr = this._buf;
            int i10 = this._in;
            cArr[i10] = c6;
            this._in = (i10 + 1) % cArr.length;
        }

        private void emitAttrHelper(QName qName, String str) {
            emit(' ');
            emitName(qName, true);
            emit('=', '\"');
            emit(str);
            entitizeAttrValue();
            emit('\"');
        }

        private void emitLiteral(String str) {
            if (str.indexOf("\"") < 0) {
                emit('\"');
                emit(str);
                emit('\"');
            } else {
                emit('\'');
                emit(str);
                emit('\'');
            }
        }

        private void emitName(QName qName, boolean z4) {
            boolean z7 = $assertionsDisabled;
            if (!z7 && qName == null) {
                throw new AssertionError();
            }
            String namespaceURI = qName.getNamespaceURI();
            if (!z7 && namespaceURI == null) {
                throw new AssertionError();
            }
            if (namespaceURI.length() != 0) {
                String prefix = qName.getPrefix();
                String namespaceForPrefix = getNamespaceForPrefix(prefix);
                if (namespaceForPrefix == null || !namespaceForPrefix.equals(namespaceURI)) {
                    prefix = getUriMapping(namespaceURI);
                }
                if (z4 && prefix.length() == 0) {
                    prefix = getNonDefaultUriMapping(namespaceURI);
                }
                if (prefix.length() > 0) {
                    emit(prefix);
                    emit(NameUtil.COLON);
                }
            }
            if (!z7 && qName.getLocalPart().length() <= 0) {
                throw new AssertionError();
            }
            emit(qName.getLocalPart());
        }

        private void emitNamespacesHelper() {
            iterateMappings();
            while (hasMapping()) {
                emit(' ');
                emitXmlns(mappingPrefix(), mappingUri());
                nextMapping();
            }
        }

        private int ensure(int i10) {
            if (i10 <= 0) {
                i10 = 1;
            }
            int available = getAvailable();
            while (available < i10 && process()) {
                available = getAvailable();
            }
            if ($assertionsDisabled || available == getAvailable()) {
                return available;
            }
            throw new AssertionError();
        }

        private void entitizeAttrValue() {
            int i10 = this._lastEmitCch;
            if (i10 == 0) {
                return;
            }
            int iReplace = this._lastEmitIn;
            while (i10 > 0) {
                char c6 = this._buf[iReplace];
                iReplace = c6 == '<' ? replace(iReplace, "&lt;") : c6 == '&' ? replace(iReplace, "&amp;") : c6 == '\"' ? replace(iReplace, "&quot;") : iReplace + 1;
                if (iReplace == this._buf.length) {
                    iReplace = 0;
                }
                i10--;
            }
        }

        private void entitizeComment() {
            int i10 = this._lastEmitCch;
            if (i10 == 0) {
                return;
            }
            int iReplace = this._lastEmitIn;
            boolean z4 = false;
            while (i10 > 0) {
                char c6 = this._buf[iReplace];
                if (isBadChar(c6)) {
                    iReplace = replace(iReplace, "?");
                } else {
                    if (c6 != '-') {
                        iReplace++;
                    } else if (z4) {
                        iReplace = replace(iReplace, " ");
                    } else {
                        iReplace++;
                        z4 = true;
                    }
                    z4 = false;
                }
                if (iReplace == this._buf.length) {
                    iReplace = 0;
                }
                i10--;
            }
            int i11 = (this._lastEmitIn + this._lastEmitCch) - 1;
            char[] cArr = this._buf;
            int length = i11 % cArr.length;
            if (cArr[length] == '-') {
                replace(length, " ");
            }
        }

        private void entitizeContent() {
            int i10 = this._lastEmitCch;
            if (i10 == 0) {
                return;
            }
            int i11 = this._lastEmitIn;
            int length = this._buf.length;
            int i12 = 0;
            boolean z4 = false;
            char c6 = 0;
            char c10 = 0;
            while (i10 > 0) {
                char c11 = this._buf[i11];
                if (c11 == '<' || c11 == '&') {
                    i12++;
                } else if ((c6 == ']' && c10 == ']' && c11 == '>') || isBadChar(c11) || isEscapedChar(c11)) {
                    z4 = true;
                }
                i11++;
                if (i11 == length) {
                    i11 = 0;
                }
                i10--;
                c6 = c10;
                c10 = c11;
            }
            if (i12 != 0 || z4 || i12 >= this._cdataEntityCountThreshold) {
                int iReplace = this._lastEmitIn;
                int i13 = this._lastEmitCch;
                if (i13 <= this._cdataLengthThreshold || i12 <= this._cdataEntityCountThreshold) {
                    char c12 = 0;
                    char c13 = 0;
                    while (i13 > 0) {
                        char c14 = this._buf[iReplace];
                        iReplace = c14 == '<' ? replace(iReplace, "&lt;") : c14 == '&' ? replace(iReplace, "&amp;") : (c14 == '>' && c13 == ']' && c12 == ']') ? replace(iReplace, "&gt;") : isBadChar(c14) ? replace(iReplace, "?") : isEscapedChar(c14) ? replace(iReplace, this._replaceChar.getEscapedString(c14)) : iReplace + 1;
                        if (iReplace == this._buf.length) {
                            iReplace = 0;
                        }
                        i13--;
                        c12 = c13;
                        c13 = c14;
                    }
                    return;
                }
                boolean z7 = this._buf[iReplace] == ']';
                StringBuffer stringBuffer = new StringBuffer("<![CDATA[");
                stringBuffer.append(this._buf[iReplace]);
                int iReplace2 = replace(iReplace, stringBuffer.toString());
                char[] cArr = this._buf;
                boolean z10 = cArr[iReplace2] == ']';
                int iReplace3 = iReplace2 + 1;
                if (iReplace3 == cArr.length) {
                    iReplace3 = 0;
                }
                int i14 = this._lastEmitCch;
                while (i14 > 0) {
                    char c15 = this._buf[iReplace3];
                    iReplace3 = (c15 == '>' && z7 && z10) ? replace(iReplace3, "]]>><![CDATA[") : isBadChar(c15) ? replace(iReplace3, "?") : iReplace3 + 1;
                    boolean z11 = c15 == ']';
                    if (iReplace3 == this._buf.length) {
                        iReplace3 = 0;
                    }
                    i14--;
                    boolean z12 = z10;
                    z10 = z11;
                    z7 = z12;
                }
                emit("]]>");
            }
        }

        private void entitizeProcinst() {
            int i10 = this._lastEmitCch;
            if (i10 == 0) {
                return;
            }
            int iReplace = this._lastEmitIn;
            boolean z4 = false;
            while (i10 > 0) {
                char c6 = this._buf[iReplace];
                if (isBadChar(c6)) {
                    iReplace = replace(iReplace, "?");
                }
                if (c6 == '>') {
                    iReplace = z4 ? replace(iReplace, " ") : iReplace + 1;
                    z4 = false;
                } else {
                    z4 = c6 == '?';
                    iReplace++;
                }
                if (iReplace == this._buf.length) {
                    iReplace = 0;
                }
                i10--;
            }
        }

        private boolean isBadChar(char c6) {
            return (c6 < ' ' || c6 > 55295) && (c6 < 57344 || c6 > 65533) && !((c6 >= 0 && c6 <= 65535) || c6 == '\t' || c6 == '\n' || c6 == '\r');
        }

        private boolean isEscapedChar(char c6) {
            XmlOptionCharEscapeMap xmlOptionCharEscapeMap = this._replaceChar;
            return xmlOptionCharEscapeMap != null && xmlOptionCharEscapeMap.containsChar(c6);
        }

        private boolean preEmit(int i10) {
            boolean z4 = $assertionsDisabled;
            if (!z4 && i10 < 0) {
                throw new AssertionError();
            }
            this._lastEmitCch = i10;
            if (i10 == 0) {
                return true;
            }
            if (this._free < i10) {
                resize(i10, -1);
            }
            if (!z4 && i10 > this._free) {
                throw new AssertionError();
            }
            if (getAvailable() == 0) {
                if (!z4 && this._in != this._out) {
                    throw new AssertionError();
                }
                if (!z4 && this._free != this._buf.length) {
                    throw new AssertionError();
                }
                this._out = 0;
                this._in = 0;
            }
            this._lastEmitIn = this._in;
            int i11 = this._free - i10;
            this._free = i11;
            if (z4 || i11 >= 0) {
                return false;
            }
            throw new AssertionError();
        }

        private int replace(int i10, String str) {
            boolean z4 = $assertionsDisabled;
            if (!z4 && str.length() <= 0) {
                throw new AssertionError();
            }
            int length = str.length();
            int i11 = length - 1;
            if (i11 == 0) {
                this._buf[i10] = str.charAt(0);
                return i10 + 1;
            }
            if (!z4 && this._free < 0) {
                throw new AssertionError();
            }
            if (i11 > this._free) {
                i10 = resize(i11, i10);
            }
            if (!z4 && this._free < 0) {
                throw new AssertionError();
            }
            if (!z4 && this._free < i11) {
                throw new AssertionError();
            }
            if (!z4 && getAvailable() <= 0) {
                throw new AssertionError();
            }
            int i12 = this._out;
            int i13 = this._in;
            if (i12 > i13 && i10 >= i12) {
                char[] cArr = this._buf;
                System.arraycopy(cArr, i12, cArr, i12 - i11, i10 - i12);
                this._out -= i11;
                i10 -= i11;
            } else {
                if (!z4 && i10 >= i13) {
                    throw new AssertionError();
                }
                char[] cArr2 = this._buf;
                int length2 = cArr2.length - i13;
                if (i11 <= length2) {
                    System.arraycopy(cArr2, i10, cArr2, i10 + i11, i13 - i10);
                    this._in = (this._in + i11) % this._buf.length;
                } else if (i11 <= ((length2 + i13) - i10) - 1) {
                    int i14 = i11 - length2;
                    System.arraycopy(cArr2, i13 - i14, cArr2, 0, i14);
                    char[] cArr3 = this._buf;
                    int i15 = i10 + 1;
                    System.arraycopy(cArr3, i15, cArr3, i15 + i11, H2.a(this._in, i10, 1, i14));
                    this._in = i14;
                } else {
                    int i16 = (i13 - i10) - 1;
                    int i17 = (length2 + i13) - i10;
                    System.arraycopy(cArr2, i13 - i16, cArr2, (i11 - i17) + 1, i16);
                    str.getChars(i17, length, this._buf, 0);
                    this._in = ((i16 + i11) - i17) + 1;
                    length = i17;
                }
            }
            str.getChars(0, length, this._buf, i10);
            int i18 = this._free - i11;
            this._free = i18;
            if (z4 || i18 >= 0) {
                return ((i10 + i11) + 1) % this._buf.length;
            }
            throw new AssertionError();
        }

        private int resize(int i10, int i11) {
            int i12;
            boolean z4 = $assertionsDisabled;
            if (!z4 && this._free < 0) {
                throw new AssertionError();
            }
            if (!z4 && i10 <= 0) {
                throw new AssertionError();
            }
            if (!z4 && i10 <= this._free) {
                throw new AssertionError();
            }
            char[] cArr = this._buf;
            int length = cArr == null ? 4096 : cArr.length * 2;
            int available = getAvailable();
            while (length - available < i10) {
                length *= 2;
            }
            char[] cArr2 = new char[length];
            if (available > 0) {
                int i13 = this._in;
                int i14 = this._out;
                if (i13 > i14) {
                    if (!$assertionsDisabled && i11 != -1 && (i11 < i14 || i11 >= i13)) {
                        throw new AssertionError();
                    }
                    System.arraycopy(this._buf, i14, cArr2, 0, available);
                    i12 = this._out;
                } else {
                    if (!$assertionsDisabled && i11 != -1 && i11 < i14 && i11 >= i13) {
                        throw new AssertionError();
                    }
                    System.arraycopy(this._buf, i14, cArr2, 0, available - i13);
                    char[] cArr3 = this._buf;
                    int i15 = this._in;
                    System.arraycopy(cArr3, 0, cArr2, available - i15, i15);
                    i12 = this._out;
                    if (i11 < i12) {
                        i11 += i12;
                    }
                    this._out = 0;
                    this._in = available;
                    this._free = (length - this._buf.length) + this._free;
                }
                i11 -= i12;
                this._out = 0;
                this._in = available;
                this._free = (length - this._buf.length) + this._free;
            } else {
                this._free += length;
                boolean z7 = $assertionsDisabled;
                if (!z7 && (this._in != 0 || this._out != 0)) {
                    throw new AssertionError();
                }
                if (!z7 && i11 != -1) {
                    throw new AssertionError();
                }
            }
            this._buf = cArr2;
            if ($assertionsDisabled || this._free >= 0) {
                return i11;
            }
            throw new AssertionError();
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitComment(SaveCur saveCur) {
            if (!$assertionsDisabled && !saveCur.isComment()) {
                throw new AssertionError();
            }
            emit("<!--");
            saveCur.push();
            saveCur.next();
            emit(saveCur);
            saveCur.pop();
            entitizeComment();
            emit("-->");
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitDocType(String str, String str2, String str3) {
            if (!$assertionsDisabled && str == null) {
                throw new AssertionError();
            }
            emit("<!DOCTYPE ");
            emit(str);
            if (str2 == null && str3 != null) {
                emit(" SYSTEM ");
                emitLiteral(str3);
            } else if (str2 != null) {
                emit(" PUBLIC ");
                emitLiteral(str2);
                emit(" ");
                emitLiteral(str3);
            }
            emit(">");
            emit(Saver._newLine);
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public boolean emitElement(SaveCur saveCur, ArrayList arrayList, ArrayList arrayList2) {
            if (!$assertionsDisabled && !saveCur.isElem()) {
                throw new AssertionError();
            }
            emit('<');
            emitName(saveCur.getName(), false);
            if (saveNamespacesFirst()) {
                emitNamespacesHelper();
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                emitAttrHelper((QName) arrayList.get(i10), (String) arrayList2.get(i10));
            }
            if (!saveNamespacesFirst()) {
                emitNamespacesHelper();
            }
            if (saveCur.hasChildren() || saveCur.hasText()) {
                emit('>');
                return false;
            }
            emit('/', '>');
            return true;
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitEndDoc(SaveCur saveCur) {
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitFinish(SaveCur saveCur) {
            emit('<', '/');
            emitName(saveCur.getName(), false);
            emit('>');
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitProcinst(SaveCur saveCur) {
            if (!$assertionsDisabled && !saveCur.isProcinst()) {
                throw new AssertionError();
            }
            emit("<?");
            emit(saveCur.getName().getLocalPart());
            saveCur.push();
            saveCur.next();
            if (saveCur.isText()) {
                emit(" ");
                emit(saveCur);
                entitizeProcinst();
            }
            saveCur.pop();
            emit("?>");
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitStartDoc(SaveCur saveCur) {
        }

        @Override // org.apache.xmlbeans.impl.store.Saver
        public void emitText(SaveCur saveCur) {
            if (!$assertionsDisabled && !saveCur.isText()) {
                throw new AssertionError();
            }
            emit(saveCur);
            entitizeContent();
        }

        public void emitXmlns(String str, String str2) {
            boolean z4 = $assertionsDisabled;
            if (!z4 && str == null) {
                throw new AssertionError();
            }
            if (!z4 && str2 == null) {
                throw new AssertionError();
            }
            emit("xmlns");
            if (str.length() > 0) {
                emit(NameUtil.COLON);
                emit(str);
            }
            emit('=', '\"');
            emit(str2);
            entitizeAttrValue();
            emit('\"');
        }

        public int getAvailable() {
            char[] cArr = this._buf;
            if (cArr == null) {
                return 0;
            }
            return cArr.length - this._free;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public int read() {
            if (ensure(1) == 0) {
                return -1;
            }
            if (!$assertionsDisabled && getAvailable() <= 0) {
                throw new AssertionError();
            }
            char[] cArr = this._buf;
            int i10 = this._out;
            char c6 = cArr[i10];
            this._out = (i10 + 1) % cArr.length;
            this._free++;
            return c6;
        }

        public String saveToString() {
            while (process()) {
            }
            if (!$assertionsDisabled && this._out != 0) {
                throw new AssertionError();
            }
            int available = getAvailable();
            return available == 0 ? "" : new String(this._buf, this._out, available);
        }

        public int write(Writer writer, int i10) {
            while (getAvailable() < i10 && process()) {
            }
            int available = getAvailable();
            if (available > 0) {
                boolean z4 = $assertionsDisabled;
                if (!z4 && this._out != 0) {
                    throw new AssertionError();
                }
                try {
                    writer.write(this._buf, 0, available);
                    writer.flush();
                    int i11 = this._free + available;
                    this._free = i11;
                    if (!z4 && i11 < 0) {
                        throw new AssertionError();
                    }
                    this._in = 0;
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return available;
        }

        private void emit(char c6, char c10) {
            if (preEmit(2)) {
                return;
            }
            char[] cArr = this._buf;
            int i10 = this._in;
            cArr[i10] = c6;
            int length = (i10 + 1) % cArr.length;
            this._in = length;
            cArr[length] = c10;
            this._in = (length + 1) % cArr.length;
        }

        public int read(char[] cArr, int i10, int i11) {
            int iEnsure = ensure(i11);
            if (iEnsure == 0) {
                return -1;
            }
            if (cArr == null || i11 <= 0) {
                return 0;
            }
            if (iEnsure < i11) {
                i11 = iEnsure;
            }
            int i12 = this._out;
            if (i12 < this._in) {
                System.arraycopy(this._buf, i12, cArr, i10, i11);
            } else {
                char[] cArr2 = this._buf;
                int length = cArr2.length - i12;
                if (length >= i11) {
                    System.arraycopy(cArr2, i12, cArr, i10, i11);
                } else {
                    System.arraycopy(cArr2, i12, cArr, i10, length);
                    System.arraycopy(this._buf, 0, cArr, i10 + length, i11 - length);
                }
            }
            this._out = (this._out + i11) % this._buf.length;
            int i13 = this._free + i11;
            this._free = i13;
            if ($assertionsDisabled || i13 >= 0) {
                return i11;
            }
            throw new AssertionError();
        }

        private void emit(String str) {
            int length = str == null ? 0 : str.length();
            if (preEmit(length)) {
                return;
            }
            int i10 = this._in;
            if (i10 > this._out) {
                char[] cArr = this._buf;
                int length2 = cArr.length - i10;
                if (length >= length2) {
                    str.getChars(0, length2, cArr, i10);
                    str.getChars(length2, length, this._buf, 0);
                    this._in = (this._in + length) % this._buf.length;
                    return;
                }
            }
            str.getChars(0, length, this._buf, i10);
            this._in += length;
        }

        private void emit(SaveCur saveCur) {
            if (saveCur.isText()) {
                Object chars = saveCur.getChars();
                int i10 = saveCur._cchSrc;
                if (preEmit(i10)) {
                    return;
                }
                int i11 = this._in;
                if (i11 > this._out) {
                    char[] cArr = this._buf;
                    int length = cArr.length - i11;
                    if (i10 >= length) {
                        CharUtil.getChars(cArr, i11, chars, saveCur._offSrc, length);
                        CharUtil.getChars(this._buf, 0, chars, saveCur._offSrc + length, i10 - length);
                        this._in = (this._in + i10) % this._buf.length;
                        return;
                    }
                }
                CharUtil.getChars(this._buf, i11, chars, saveCur._offSrc, i10);
                this._in += i10;
                return;
            }
            preEmit(0);
        }
    }
}
