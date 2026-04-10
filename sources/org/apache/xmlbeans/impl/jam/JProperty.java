package org.apache.xmlbeans.impl.jam;

/* JADX INFO: loaded from: classes7.dex */
public interface JProperty extends JAnnotatedElement {
    JMethod getGetter();

    JMethod getSetter();

    JClass getType();
}
