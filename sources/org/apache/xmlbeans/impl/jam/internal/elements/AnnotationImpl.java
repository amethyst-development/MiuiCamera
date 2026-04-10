package org.apache.xmlbeans.impl.jam.internal.elements;

import androidx.appcompat.widget.a;
import org.apache.xmlbeans.impl.jam.JAnnotationValue;
import org.apache.xmlbeans.impl.jam.JClass;
import org.apache.xmlbeans.impl.jam.JamClassLoader;
import org.apache.xmlbeans.impl.jam.annotation.AnnotationProxy;
import org.apache.xmlbeans.impl.jam.mutable.MAnnotation;
import org.apache.xmlbeans.impl.jam.visitor.JVisitor;
import org.apache.xmlbeans.impl.jam.visitor.MVisitor;

/* JADX INFO: loaded from: classes7.dex */
public final class AnnotationImpl extends ElementImpl implements MAnnotation {
    private Object mAnnotationInstance;
    private AnnotationProxy mProxy;
    private String mQualifiedName;

    public AnnotationImpl(ElementContext elementContext, AnnotationProxy annotationProxy, String str) {
        super(elementContext);
        this.mAnnotationInstance = null;
        this.mQualifiedName = null;
        if (annotationProxy == null) {
            throw new IllegalArgumentException("null proxy");
        }
        if (str == null) {
            throw new IllegalArgumentException("null qn");
        }
        this.mProxy = annotationProxy;
        setSimpleName(str.substring(str.lastIndexOf(46) + 1));
        this.mQualifiedName = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.xmlbeans.impl.jam.mutable.MElement
    public void accept(MVisitor mVisitor) {
        mVisitor.visit(this);
    }

    @Override // org.apache.xmlbeans.impl.jam.mutable.MAnnotation
    public MAnnotation createNestedValue(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("null name");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("null typename");
        }
        AnnotationImpl annotationImpl = new AnnotationImpl(getContext(), getContext().createAnnotationProxy(str2), str2);
        this.mProxy.setValue(str, annotationImpl, getContext().getClassLoader().loadClass(str2));
        return annotationImpl;
    }

    @Override // org.apache.xmlbeans.impl.jam.mutable.MAnnotation
    public MAnnotation[] createNestedValueArray(String str, String str2, int i10) {
        if (str == null) {
            throw new IllegalArgumentException("null name");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("null typename");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(a.f("dimensions = ", i10));
        }
        MAnnotation[] mAnnotationArr = new MAnnotation[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            mAnnotationArr[i11] = new AnnotationImpl(getContext(), getContext().createAnnotationProxy(str2), str2);
        }
        JamClassLoader classLoader = getContext().getClassLoader();
        StringBuffer stringBuffer = new StringBuffer("[L");
        stringBuffer.append(str2);
        stringBuffer.append(";");
        this.mProxy.setValue(str, mAnnotationArr, classLoader.loadClass(stringBuffer.toString()));
        return mAnnotationArr;
    }

    @Override // org.apache.xmlbeans.impl.jam.JAnnotation
    public Object getAnnotationInstance() {
        return this.mAnnotationInstance;
    }

    @Override // org.apache.xmlbeans.impl.jam.JAnnotation
    public Object getProxy() {
        return this.mProxy;
    }

    @Override // org.apache.xmlbeans.impl.jam.JElement
    public String getQualifiedName() {
        return this.mQualifiedName;
    }

    @Override // org.apache.xmlbeans.impl.jam.JAnnotation
    public JAnnotationValue getValue(String str) {
        return this.mProxy.getValue(str);
    }

    @Override // org.apache.xmlbeans.impl.jam.JAnnotation
    public JAnnotationValue[] getValues() {
        return this.mProxy.getValues();
    }

    @Override // org.apache.xmlbeans.impl.jam.mutable.MAnnotation
    public void setAnnotationInstance(Object obj) {
        this.mAnnotationInstance = obj;
    }

    @Override // org.apache.xmlbeans.impl.jam.mutable.MAnnotation
    public void setSimpleValue(String str, Object obj, JClass jClass) {
        if (str == null) {
            throw new IllegalArgumentException("null name");
        }
        if (jClass == null) {
            throw new IllegalArgumentException("null type");
        }
        if (obj == null) {
            throw new IllegalArgumentException("null value");
        }
        this.mProxy.setValue(str, obj, jClass);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.xmlbeans.impl.jam.JElement
    public void accept(JVisitor jVisitor) {
        jVisitor.visit(this);
    }
}
