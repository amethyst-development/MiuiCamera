package org.apache.xmlbeans.impl.jam.internal.elements;

import org.apache.xmlbeans.impl.jam.mutable.MComment;
import org.apache.xmlbeans.impl.jam.visitor.JVisitor;
import org.apache.xmlbeans.impl.jam.visitor.MVisitor;

/* JADX INFO: loaded from: classes7.dex */
public final class CommentImpl extends ElementImpl implements MComment {
    private String mText;

    public CommentImpl(ElementImpl elementImpl) {
        super(elementImpl);
        this.mText = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.xmlbeans.impl.jam.mutable.MElement
    public void accept(MVisitor mVisitor) {
        mVisitor.visit(this);
    }

    @Override // org.apache.xmlbeans.impl.jam.JElement
    public String getQualifiedName() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getParent().getQualifiedName());
        stringBuffer.append(".{comment}");
        return stringBuffer.toString();
    }

    @Override // org.apache.xmlbeans.impl.jam.JComment
    public String getText() {
        String str = this.mText;
        return str == null ? "" : str;
    }

    @Override // org.apache.xmlbeans.impl.jam.mutable.MComment
    public void setText(String str) {
        this.mText = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.xmlbeans.impl.jam.JElement
    public void accept(JVisitor jVisitor) {
        jVisitor.visit(this);
    }
}
