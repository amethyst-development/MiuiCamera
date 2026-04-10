package org.apache.xmlbeans.xml.stream;

/* JADX INFO: loaded from: classes7.dex */
public interface AttributeIterator {
    boolean hasNext();

    Attribute next();

    Attribute peek();

    void skip();
}
