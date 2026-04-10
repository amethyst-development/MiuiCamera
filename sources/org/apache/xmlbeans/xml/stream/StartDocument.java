package org.apache.xmlbeans.xml.stream;

/* JADX INFO: loaded from: classes7.dex */
public interface StartDocument extends XMLEvent {
    String getCharacterEncodingScheme();

    String getSystemId();

    String getVersion();

    boolean isStandalone();
}
