package org.apache.xmlbeans.impl.jam.visitor;

import org.apache.xmlbeans.impl.jam.mutable.MAnnotation;
import org.apache.xmlbeans.impl.jam.mutable.MClass;
import org.apache.xmlbeans.impl.jam.mutable.MComment;
import org.apache.xmlbeans.impl.jam.mutable.MConstructor;
import org.apache.xmlbeans.impl.jam.mutable.MField;
import org.apache.xmlbeans.impl.jam.mutable.MMethod;
import org.apache.xmlbeans.impl.jam.mutable.MPackage;
import org.apache.xmlbeans.impl.jam.mutable.MParameter;

/* JADX INFO: loaded from: classes7.dex */
public class CompositeMVisitor extends MVisitor {
    private MVisitor[] mVisitors;

    public CompositeMVisitor(MVisitor[] mVisitorArr) {
        if (mVisitorArr == null) {
            throw new IllegalArgumentException("null visitors");
        }
        this.mVisitors = mVisitorArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.xmlbeans.impl.jam.visitor.MVisitor
    public void visit(MPackage mPackage) {
        int i10 = 0;
        while (true) {
            MVisitor[] mVisitorArr = this.mVisitors;
            if (i10 >= mVisitorArr.length) {
                return;
            }
            mVisitorArr[i10].visit(mPackage);
            i10++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.xmlbeans.impl.jam.visitor.MVisitor
    public void visit(MClass mClass) {
        int i10 = 0;
        while (true) {
            MVisitor[] mVisitorArr = this.mVisitors;
            if (i10 >= mVisitorArr.length) {
                return;
            }
            mVisitorArr[i10].visit(mClass);
            i10++;
        }
    }

    @Override // org.apache.xmlbeans.impl.jam.visitor.MVisitor
    public void visit(MConstructor mConstructor) {
        int i10 = 0;
        while (true) {
            MVisitor[] mVisitorArr = this.mVisitors;
            if (i10 >= mVisitorArr.length) {
                return;
            }
            mVisitorArr[i10].visit(mConstructor);
            i10++;
        }
    }

    @Override // org.apache.xmlbeans.impl.jam.visitor.MVisitor
    public void visit(MField mField) {
        int i10 = 0;
        while (true) {
            MVisitor[] mVisitorArr = this.mVisitors;
            if (i10 >= mVisitorArr.length) {
                return;
            }
            mVisitorArr[i10].visit(mField);
            i10++;
        }
    }

    @Override // org.apache.xmlbeans.impl.jam.visitor.MVisitor
    public void visit(MMethod mMethod) {
        int i10 = 0;
        while (true) {
            MVisitor[] mVisitorArr = this.mVisitors;
            if (i10 >= mVisitorArr.length) {
                return;
            }
            mVisitorArr[i10].visit(mMethod);
            i10++;
        }
    }

    @Override // org.apache.xmlbeans.impl.jam.visitor.MVisitor
    public void visit(MParameter mParameter) {
        int i10 = 0;
        while (true) {
            MVisitor[] mVisitorArr = this.mVisitors;
            if (i10 >= mVisitorArr.length) {
                return;
            }
            mVisitorArr[i10].visit(mParameter);
            i10++;
        }
    }

    @Override // org.apache.xmlbeans.impl.jam.visitor.MVisitor
    public void visit(MAnnotation mAnnotation) {
        int i10 = 0;
        while (true) {
            MVisitor[] mVisitorArr = this.mVisitors;
            if (i10 >= mVisitorArr.length) {
                return;
            }
            mVisitorArr[i10].visit(mAnnotation);
            i10++;
        }
    }

    @Override // org.apache.xmlbeans.impl.jam.visitor.MVisitor
    public void visit(MComment mComment) {
        int i10 = 0;
        while (true) {
            MVisitor[] mVisitorArr = this.mVisitors;
            if (i10 >= mVisitorArr.length) {
                return;
            }
            mVisitorArr[i10].visit(mComment);
            i10++;
        }
    }
}
