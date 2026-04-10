package org.xml.sax;

/* JADX INFO: loaded from: classes8.dex */
public interface XMLFilter extends XMLReader {
    XMLReader getParent();

    void setParent(XMLReader xMLReader);
}
