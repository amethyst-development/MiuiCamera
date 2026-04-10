package org.apache.xmlbeans.impl.store;

import A.C0542c0;
import javax.xml.namespace.QName;
import javax.xml.stream.Location;
import org.apache.poi.openxml4j.opc.internal.PackagePropertiesPart;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.impl.common.ValidatorListener;

/* JADX INFO: loaded from: classes7.dex */
final class Validate implements ValidatorListener.Event {
    static final /* synthetic */ boolean $assertionsDisabled;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$store$Validate;
    private Cur _cur;
    private boolean _hasText;
    private boolean _oneChunk;
    private ValidatorListener _sink;
    private Cur _textCur;
    private StringBuffer _textSb;

    static {
        if (class$org$apache$xmlbeans$impl$store$Validate == null) {
            class$org$apache$xmlbeans$impl$store$Validate = class$("org.apache.xmlbeans.impl.store.Validate");
        }
        $assertionsDisabled = true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public Validate(Cur cur, ValidatorListener validatorListener) {
        if (!cur.isUserNode()) {
            throw new IllegalStateException("Inappropriate location to validate");
        }
        this._sink = validatorListener;
        this._cur = cur;
        this._textCur = cur.tempCur();
        this._hasText = false;
        this._cur.push();
        try {
            process();
        } finally {
            this._cur.pop();
            this._cur = null;
            this._sink = null;
            this._textCur.release();
        }
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    private void doAttrs() {
        if (!$assertionsDisabled && this._hasText) {
            throw new AssertionError();
        }
        if (this._cur.toFirstAttr()) {
            do {
                if (this._cur.isNormalAttr() && !this._cur.getUri().equals(PackagePropertiesPart.NAMESPACE_XSI_URI)) {
                    this._sink.nextEvent(4, this);
                }
            } while (this._cur.toNextAttr());
            this._cur.toParent();
        }
        this._sink.nextEvent(5, this);
    }

    private void emitEvent(int i10) {
        boolean z4 = $assertionsDisabled;
        if (!z4 && i10 == 3) {
            throw new AssertionError();
        }
        if (!z4 && i10 == 4 && this._hasText) {
            throw new AssertionError();
        }
        if (!z4 && i10 == 5 && this._hasText) {
            throw new AssertionError();
        }
        if (this._hasText) {
            this._sink.nextEvent(3, this);
            this._hasText = false;
        }
        this._sink.nextEvent(i10, this);
    }

    private void emitText() {
        StringBuffer stringBuffer;
        boolean z4 = $assertionsDisabled;
        if (!z4 && !this._cur.isText()) {
            throw new AssertionError();
        }
        if (!this._hasText) {
            this._hasText = true;
            this._oneChunk = true;
            this._textCur.moveToCur(this._cur);
            return;
        }
        if (this._oneChunk) {
            StringBuffer stringBuffer2 = this._textSb;
            if (stringBuffer2 == null) {
                this._textSb = new StringBuffer();
            } else {
                stringBuffer2.delete(0, stringBuffer2.length());
            }
            if (!z4 && !this._textCur.isText()) {
                throw new AssertionError();
            }
            StringBuffer stringBuffer3 = this._textSb;
            Object chars = this._textCur.getChars(-1);
            Cur cur = this._textCur;
            CharUtil.getString(stringBuffer3, chars, cur._offSrc, cur._cchSrc);
            this._oneChunk = false;
        }
        if (!z4 && ((stringBuffer = this._textSb) == null || stringBuffer.length() <= 0)) {
            throw new AssertionError();
        }
        StringBuffer stringBuffer4 = this._textSb;
        Object chars2 = this._cur.getChars(-1);
        Cur cur2 = this._cur;
        CharUtil.getString(stringBuffer4, chars2, cur2._offSrc, cur2._cchSrc);
    }

    private void process() {
        emitEvent(1);
        if (this._cur.isAttr()) {
            this._cur.next();
            if (this._cur.isText()) {
                emitText();
            }
        } else {
            if (!$assertionsDisabled && !this._cur.isContainer()) {
                throw new AssertionError();
            }
            doAttrs();
            while (true) {
                this._cur.next();
                if (this._cur.isAtEndOfLastPush()) {
                    break;
                }
                int iKind = this._cur.kind();
                if (iKind == -2) {
                    emitEvent(2);
                } else if (iKind == 0) {
                    emitText();
                } else if (iKind == 2) {
                    emitEvent(1);
                    doAttrs();
                } else {
                    if (iKind != 4 && iKind != 5) {
                        StringBuffer stringBuffer = new StringBuffer("Unexpected kind: ");
                        stringBuffer.append(this._cur.kind());
                        throw new RuntimeException(stringBuffer.toString());
                    }
                    this._cur.toEnd();
                }
            }
        }
        emitEvent(2);
    }

    @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
    public Location getLocation() {
        return null;
    }

    @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
    public XmlCursor getLocationAsCursor() {
        return new Cursor(this._cur);
    }

    @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
    public QName getName() {
        if (this._cur.isAtLastPush()) {
            return null;
        }
        return this._cur.getName();
    }

    @Override // org.apache.xmlbeans.impl.common.PrefixResolver
    public String getNamespaceForPrefix(String str) {
        return this._cur.namespaceForPrefix(str, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
    public String getText() {
        StringBuffer stringBuffer;
        if (this._cur.isAttr()) {
            return this._cur.getValueAsString();
        }
        boolean z4 = $assertionsDisabled;
        if (!z4 && !this._hasText) {
            throw new AssertionError();
        }
        if (!z4 && !this._oneChunk && ((stringBuffer = this._textSb) == null || stringBuffer.length() <= 0)) {
            throw new AssertionError();
        }
        if (z4 || !this._oneChunk || this._textCur.isText()) {
            return this._oneChunk ? this._textCur.getCharsAsString(-1) : this._textSb.toString();
        }
        throw new AssertionError();
    }

    @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
    public String getXsiLoc() {
        return this._cur.getAttrValue(Locale._xsiLoc);
    }

    @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
    public String getXsiNil() {
        return this._cur.getAttrValue(Locale._xsiNil);
    }

    @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
    public String getXsiNoLoc() {
        return this._cur.getAttrValue(Locale._xsiNoLoc);
    }

    @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
    public String getXsiType() {
        return this._cur.getAttrValue(Locale._xsiType);
    }

    @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
    public boolean textIsWhitespace() {
        if (this._cur.isAttr()) {
            CharUtil charUtil = this._cur._locale.getCharUtil();
            Object firstChars = this._cur.getFirstChars();
            Cur cur = this._cur;
            return charUtil.isWhiteSpace(firstChars, cur._offSrc, cur._cchSrc);
        }
        if (!$assertionsDisabled && !this._hasText) {
            throw new AssertionError();
        }
        if (!this._oneChunk) {
            String string = this._textSb.toString();
            return this._cur._locale.getCharUtil().isWhiteSpace(string, 0, string.length());
        }
        CharUtil charUtil2 = this._cur._locale.getCharUtil();
        Object chars = this._textCur.getChars(-1);
        Cur cur2 = this._textCur;
        return charUtil2.isWhiteSpace(chars, cur2._offSrc, cur2._cchSrc);
    }

    @Override // org.apache.xmlbeans.impl.common.ValidatorListener.Event
    public String getText(int i10) {
        StringBuffer stringBuffer;
        if (this._cur.isAttr()) {
            return this._cur.getValueAsString(i10);
        }
        boolean z4 = $assertionsDisabled;
        if (!z4 && !this._hasText) {
            throw new AssertionError();
        }
        if (!z4 && !this._oneChunk && ((stringBuffer = this._textSb) == null || stringBuffer.length() <= 0)) {
            throw new AssertionError();
        }
        if (!z4 && this._oneChunk && !this._textCur.isText()) {
            throw new AssertionError();
        }
        if (this._oneChunk) {
            return this._textCur.getCharsAsString(-1, i10);
        }
        return Locale.applyWhiteSpaceRule(this._textSb.toString(), i10);
    }
}
