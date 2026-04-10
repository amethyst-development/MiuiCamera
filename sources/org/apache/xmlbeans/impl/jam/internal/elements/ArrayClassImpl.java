package org.apache.xmlbeans.impl.jam.internal.elements;

import A.S;
import A.X;
import androidx.appcompat.widget.a;
import java.io.StringWriter;
import okhttp3.HttpUrl;
import org.apache.xmlbeans.impl.jam.JClass;
import org.apache.xmlbeans.impl.jam.JamClassLoader;

/* JADX INFO: loaded from: classes7.dex */
public final class ArrayClassImpl extends BuiltinClassImpl {
    private JClass mComponentType;
    private int mDimensions;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: org.apache.xmlbeans.impl.jam.JClass */
    /* JADX WARN: Multi-variable type inference failed */
    private ArrayClassImpl(JClass jClass, int i10) {
        super(((ElementImpl) jClass).getContext());
        if (i10 < 1) {
            throw new IllegalArgumentException(a.f("dimensions=", i10));
        }
        if (jClass == 0) {
            throw new IllegalArgumentException("null componentType");
        }
        this.mComponentType = jClass;
        this.mDimensions = i10;
    }

    public static JClass createClassForFD(String str, JamClassLoader jamClassLoader) {
        if (!str.startsWith("[")) {
            throw new IllegalArgumentException("must be an array type fd: ".concat(str));
        }
        if (str.endsWith(";")) {
            int iIndexOf = str.indexOf("L");
            if (iIndexOf == -1 || iIndexOf >= str.length() - 2) {
                throw new IllegalArgumentException(X.i("array type field descriptor '", str, "' is malformed"));
            }
            return new ArrayClassImpl(jamClassLoader.loadClass(S.i(str, 1, iIndexOf + 1)), iIndexOf);
        }
        int iLastIndexOf = str.lastIndexOf("[");
        int i10 = iLastIndexOf + 1;
        JClass jClassLoadClass = jamClassLoader.loadClass(str.substring(i10, iLastIndexOf + 2));
        if (jClassLoadClass != null) {
            return new ArrayClassImpl(jClassLoadClass, i10);
        }
        throw new IllegalArgumentException(X.i("array type field descriptor '", str, "' is malformed"));
    }

    public static String normalizeArrayName(String str) {
        int iIndexOf;
        if (str.startsWith("[")) {
            return str;
        }
        if (!str.endsWith("]") || (iIndexOf = str.indexOf(91)) == -1) {
            throw new IllegalArgumentException(X.i("'", str, "' does not name an array"));
        }
        String strSubstring = str.substring(0, iIndexOf);
        String primitiveClassForName = PrimitiveClassImpl.getPrimitiveClassForName(strSubstring);
        if (primitiveClassForName == null) {
            StringBuffer stringBuffer = new StringBuffer("L");
            stringBuffer.append(strSubstring);
            stringBuffer.append(';');
            primitiveClassForName = stringBuffer.toString();
        }
        StringWriter stringWriter = new StringWriter();
        do {
            stringWriter.write(91);
            iIndexOf = str.indexOf(91, iIndexOf + 1);
        } while (iIndexOf != -1);
        stringWriter.write(primitiveClassForName);
        return stringWriter.toString();
    }

    @Override // org.apache.xmlbeans.impl.jam.internal.elements.BuiltinClassImpl, org.apache.xmlbeans.impl.jam.JClass
    public JClass getArrayComponentType() {
        return this.mComponentType;
    }

    @Override // org.apache.xmlbeans.impl.jam.internal.elements.BuiltinClassImpl, org.apache.xmlbeans.impl.jam.JClass
    public int getArrayDimensions() {
        return this.mDimensions;
    }

    @Override // org.apache.xmlbeans.impl.jam.internal.elements.BuiltinClassImpl, org.apache.xmlbeans.impl.jam.JClass
    public String getFieldDescriptor() {
        StringWriter stringWriter = new StringWriter();
        for (int i10 = 0; i10 < this.mDimensions; i10++) {
            stringWriter.write("[");
        }
        if (this.mComponentType.isPrimitiveType()) {
            stringWriter.write(this.mComponentType.getFieldDescriptor());
        } else {
            stringWriter.write("L");
            stringWriter.write(this.mComponentType.getQualifiedName());
            stringWriter.write(";");
        }
        return stringWriter.toString();
    }

    @Override // org.apache.xmlbeans.impl.jam.internal.elements.BuiltinClassImpl, org.apache.xmlbeans.impl.jam.JElement
    public String getQualifiedName() {
        StringWriter stringWriter = new StringWriter();
        stringWriter.write(this.mComponentType.getQualifiedName());
        for (int i10 = 0; i10 < this.mDimensions; i10++) {
            stringWriter.write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        }
        return stringWriter.toString();
    }

    @Override // org.apache.xmlbeans.impl.jam.internal.elements.ElementImpl, org.apache.xmlbeans.impl.jam.JElement
    public String getSimpleName() {
        String qualifiedName = getQualifiedName();
        int iLastIndexOf = qualifiedName.lastIndexOf(46);
        return iLastIndexOf == -1 ? qualifiedName : qualifiedName.substring(iLastIndexOf + 1);
    }

    @Override // org.apache.xmlbeans.impl.jam.internal.elements.BuiltinClassImpl, org.apache.xmlbeans.impl.jam.JClass
    public JClass getSuperclass() {
        return getClassLoader().loadClass("java.lang.Object");
    }

    @Override // org.apache.xmlbeans.impl.jam.internal.elements.BuiltinClassImpl, org.apache.xmlbeans.impl.jam.JClass
    public boolean isArrayType() {
        return true;
    }

    @Override // org.apache.xmlbeans.impl.jam.JClass
    public boolean isAssignableFrom(JClass jClass) {
        return jClass.isArrayType() && jClass.getArrayDimensions() == this.mDimensions && this.mComponentType.isAssignableFrom(jClass.getArrayComponentType());
    }
}
