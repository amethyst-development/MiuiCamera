package org.apache.xmlbeans;

import javax.xml.namespace.QName;

/* JADX INFO: loaded from: classes7.dex */
public interface SchemaAnnotation extends SchemaComponent {

    public interface Attribute {
        QName getName();

        String getValue();

        String getValueUri();
    }

    XmlObject[] getApplicationInformation();

    Attribute[] getAttributes();

    XmlObject[] getUserInformation();
}
