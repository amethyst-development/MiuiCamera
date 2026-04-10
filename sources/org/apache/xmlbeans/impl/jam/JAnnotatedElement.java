package org.apache.xmlbeans.impl.jam;

/* JADX INFO: loaded from: classes7.dex */
public interface JAnnotatedElement extends JElement {
    JAnnotation[] getAllJavadocTags();

    JAnnotation getAnnotation(Class cls);

    JAnnotation getAnnotation(String str);

    Object getAnnotationProxy(Class cls);

    JAnnotationValue getAnnotationValue(String str);

    JAnnotation[] getAnnotations();

    JComment getComment();
}
