package org.apache.xmlbeans.impl.jam.internal.elements;

import java.util.ArrayList;
import java.util.List;
import org.apache.xmlbeans.impl.jam.JClass;
import org.apache.xmlbeans.impl.jam.mutable.MClass;
import org.apache.xmlbeans.impl.jam.mutable.MPackage;
import org.apache.xmlbeans.impl.jam.visitor.JVisitor;
import org.apache.xmlbeans.impl.jam.visitor.MVisitor;

/* JADX INFO: loaded from: classes7.dex */
public class PackageImpl extends AnnotatedElementImpl implements MPackage {
    private String mName;
    private List mRootClasses;

    public PackageImpl(ElementContext elementContext, String str) {
        super(elementContext);
        this.mRootClasses = new ArrayList();
        this.mName = str;
        int iLastIndexOf = str.lastIndexOf(46);
        setSimpleName(iLastIndexOf == -1 ? this.mName : this.mName.substring(iLastIndexOf + 1));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.xmlbeans.impl.jam.mutable.MElement
    public void accept(MVisitor mVisitor) {
        mVisitor.visit(this);
    }

    @Override // org.apache.xmlbeans.impl.jam.JPackage
    public JClass[] getClasses() {
        JClass[] jClassArr = new JClass[this.mRootClasses.size()];
        this.mRootClasses.toArray(jClassArr);
        return jClassArr;
    }

    @Override // org.apache.xmlbeans.impl.jam.mutable.MPackage
    public MClass[] getMutableClasses() {
        MClass[] mClassArr = new MClass[this.mRootClasses.size()];
        this.mRootClasses.toArray(mClassArr);
        return mClassArr;
    }

    @Override // org.apache.xmlbeans.impl.jam.JElement
    public String getQualifiedName() {
        return this.mName;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.xmlbeans.impl.jam.JElement
    public void accept(JVisitor jVisitor) {
        jVisitor.visit(this);
    }
}
