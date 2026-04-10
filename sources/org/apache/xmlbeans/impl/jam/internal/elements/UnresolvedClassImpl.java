package org.apache.xmlbeans.impl.jam.internal.elements;

import org.apache.xmlbeans.impl.common.NameUtil;
import org.apache.xmlbeans.impl.jam.JClass;
import org.apache.xmlbeans.impl.jam.JPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class UnresolvedClassImpl extends BuiltinClassImpl {
    private String mPackageName;

    public UnresolvedClassImpl(String str, String str2, ElementContext elementContext) {
        super(elementContext);
        if (str == null) {
            throw new IllegalArgumentException("null pkg");
        }
        this.mPackageName = str;
        reallySetSimpleName(str2);
    }

    @Override // org.apache.xmlbeans.impl.jam.internal.elements.BuiltinClassImpl, org.apache.xmlbeans.impl.jam.JClass
    public JPackage getContainingPackage() {
        return null;
    }

    @Override // org.apache.xmlbeans.impl.jam.internal.elements.BuiltinClassImpl, org.apache.xmlbeans.impl.jam.JClass
    public String getFieldDescriptor() {
        return getQualifiedName();
    }

    @Override // org.apache.xmlbeans.impl.jam.internal.elements.BuiltinClassImpl, org.apache.xmlbeans.impl.jam.JElement
    public String getQualifiedName() {
        String string;
        StringBuffer stringBuffer = new StringBuffer();
        if (this.mPackageName.length() > 0) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(this.mPackageName);
            stringBuffer2.append(NameUtil.PERIOD);
            string = stringBuffer2.toString();
        } else {
            string = "";
        }
        stringBuffer.append(string);
        stringBuffer.append(this.mSimpleName);
        return stringBuffer.toString();
    }

    @Override // org.apache.xmlbeans.impl.jam.JClass
    public boolean isAssignableFrom(JClass jClass) {
        return false;
    }

    @Override // org.apache.xmlbeans.impl.jam.internal.elements.BuiltinClassImpl, org.apache.xmlbeans.impl.jam.JClass
    public boolean isUnresolvedType() {
        return true;
    }
}
