package org.apache.xmlbeans.impl.jam;

/* JADX INFO: loaded from: classes7.dex */
public interface JMember extends JAnnotatedElement {
    JClass getContainingClass();

    int getModifiers();

    boolean isPackagePrivate();

    boolean isPrivate();

    boolean isProtected();

    boolean isPublic();
}
