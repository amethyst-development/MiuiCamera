package org.apache.xmlbeans.impl.inst2xsd.util;

import A.C0542c0;
import Mf.f;
import javax.xml.namespace.QName;

/* JADX INFO: loaded from: classes7.dex */
public class Element {
    static final /* synthetic */ boolean $assertionsDisabled;
    public static final int UNBOUNDED = -1;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$inst2xsd$util$Element;
    private QName _name = null;
    private Element _ref = null;
    private boolean _isGlobal = false;
    private int _minOccurs = 1;
    private int _maxOccurs = 1;
    private boolean _isNillable = false;
    private Type _type = null;
    private String _comment = null;

    static {
        if (class$org$apache$xmlbeans$impl$inst2xsd$util$Element == null) {
            class$org$apache$xmlbeans$impl$inst2xsd$util$Element = class$("org.apache.xmlbeans.impl.inst2xsd.util.Element");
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

    public String getComment() {
        return this._comment;
    }

    public int getMaxOccurs() {
        return this._maxOccurs;
    }

    public int getMinOccurs() {
        return this._minOccurs;
    }

    public QName getName() {
        return this._name;
    }

    public Element getRef() {
        return this._ref;
    }

    public Type getType() {
        return isRef() ? getRef().getType() : this._type;
    }

    public boolean isGlobal() {
        return this._isGlobal;
    }

    public boolean isNillable() {
        return this._isNillable;
    }

    public boolean isRef() {
        return this._ref != null;
    }

    public void setComment(String str) {
        this._comment = str;
    }

    public void setGlobal(boolean z4) {
        this._isGlobal = z4;
        this._minOccurs = 1;
        this._maxOccurs = 1;
    }

    public void setMaxOccurs(int i10) {
        this._maxOccurs = i10;
    }

    public void setMinOccurs(int i10) {
        this._minOccurs = i10;
    }

    public void setName(QName qName) {
        this._name = qName;
    }

    public void setNillable(boolean z4) {
        this._isNillable = z4;
    }

    public void setRef(Element element) {
        if (!$assertionsDisabled && this._isGlobal) {
            throw new AssertionError();
        }
        this._ref = element;
        this._type = null;
    }

    public void setType(Type type) {
        if (!$assertionsDisabled && isRef()) {
            throw new AssertionError();
        }
        this._type = type;
    }

    public String toString() {
        String string;
        StringBuffer stringBuffer = new StringBuffer("\n  Element{ _name = ");
        stringBuffer.append(this._name);
        stringBuffer.append(", _ref = ");
        stringBuffer.append(this._ref != null);
        stringBuffer.append(", _isGlobal = ");
        stringBuffer.append(this._isGlobal);
        stringBuffer.append(", _minOccurs = ");
        stringBuffer.append(this._minOccurs);
        stringBuffer.append(", _maxOccurs = ");
        stringBuffer.append(this._maxOccurs);
        stringBuffer.append(", _isNillable = ");
        stringBuffer.append(this._isNillable);
        stringBuffer.append(", _comment = ");
        stringBuffer.append(this._comment);
        stringBuffer.append(",\n    _type = ");
        Type type = this._type;
        if (type == null) {
            string = "null";
        } else {
            boolean zIsGlobal = type.isGlobal();
            Type type2 = this._type;
            string = zIsGlobal ? type2.getName().toString() : type2.toString();
        }
        return f.f(stringBuffer, string, "\n  }");
    }
}
