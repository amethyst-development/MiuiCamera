package org.apache.xmlbeans.xml.stream;

/* JADX INFO: loaded from: classes7.dex */
public interface ChangePrefixMapping extends XMLEvent {
    String getNewNamespaceUri();

    String getOldNamespaceUri();

    String getPrefix();
}
