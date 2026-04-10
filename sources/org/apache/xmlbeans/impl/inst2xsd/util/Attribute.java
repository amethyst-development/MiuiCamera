package org.apache.xmlbeans.impl.inst2xsd.util;

import A.C0542c0;
import javax.xml.namespace.QName;

/* JADX INFO: loaded from: classes7.dex */
public class Attribute {
    static final /* synthetic */ boolean $assertionsDisabled;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$inst2xsd$util$Attribute;
    private QName _name;
    private Type _type;
    private Attribute _ref = null;
    private boolean _isGlobal = false;
    private boolean _isOptional = false;

    static {
        if (class$org$apache$xmlbeans$impl$inst2xsd$util$Attribute == null) {
            class$org$apache$xmlbeans$impl$inst2xsd$util$Attribute = class$("org.apache.xmlbeans.impl.inst2xsd.util.Attribute");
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

    public QName getName() {
        return this._name;
    }

    public Attribute getRef() {
        return this._ref;
    }

    public Type getType() {
        return isRef() ? getRef().getType() : this._type;
    }

    public boolean isGlobal() {
        return this._isGlobal;
    }

    public boolean isOptional() {
        return this._isOptional;
    }

    public boolean isRef() {
        return this._ref != null;
    }

    public void setGlobal(boolean z4) {
        this._isGlobal = z4;
    }

    public void setName(QName qName) {
        this._name = qName;
    }

    public void setOptional(boolean z4) {
        if (!$assertionsDisabled && (!z4 || isGlobal())) {
            throw new AssertionError("Global attributes cannot be optional.");
        }
        this._isOptional = z4;
    }

    public void setRef(Attribute attribute) {
        if (!$assertionsDisabled && isGlobal()) {
            throw new AssertionError();
        }
        this._ref = attribute;
        this._type = null;
    }

    public void setType(Type type) {
        if (!$assertionsDisabled && isRef()) {
            throw new AssertionError();
        }
        this._type = type;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("\n    Attribute{_name=");
        stringBuffer.append(this._name);
        stringBuffer.append(", _type=");
        stringBuffer.append(this._type);
        stringBuffer.append(", _ref=");
        stringBuffer.append(this._ref != null);
        stringBuffer.append(", _isGlobal=");
        stringBuffer.append(this._isGlobal);
        stringBuffer.append(", _isOptional=");
        stringBuffer.append(this._isOptional);
        stringBuffer.append("}");
        return stringBuffer.toString();
    }
}
