package org.apache.xmlbeans.impl.jam;

import org.apache.xmlbeans.impl.jam.visitor.JVisitor;

/* JADX INFO: loaded from: classes7.dex */
public interface JElement {
    void accept(JVisitor jVisitor);

    Object getArtifact();

    JElement getParent();

    String getQualifiedName();

    String getSimpleName();

    JSourcePosition getSourcePosition();

    String toString();
}
