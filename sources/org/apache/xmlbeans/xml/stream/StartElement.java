package org.apache.xmlbeans.xml.stream;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public interface StartElement extends XMLEvent {
    Attribute getAttributeByName(XMLName xMLName);

    AttributeIterator getAttributes();

    AttributeIterator getAttributesAndNamespaces();

    Map getNamespaceMap();

    String getNamespaceUri(String str);

    AttributeIterator getNamespaces();
}
