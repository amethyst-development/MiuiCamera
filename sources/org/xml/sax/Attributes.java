package org.xml.sax;

/* JADX INFO: loaded from: classes8.dex */
public interface Attributes {
    int getIndex(String str);

    int getIndex(String str, String str2);

    int getLength();

    String getLocalName(int i10);

    String getQName(int i10);

    String getType(int i10);

    String getType(String str);

    String getType(String str, String str2);

    String getURI(int i10);

    String getValue(int i10);

    String getValue(String str);

    String getValue(String str, String str2);
}
