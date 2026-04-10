package org.apache.xmlbeans.xml.stream;

/* JADX INFO: loaded from: classes7.dex */
public interface ReferenceResolver {
    String getId(String str);

    XMLInputStream resolve(String str) throws XMLStreamException;
}
