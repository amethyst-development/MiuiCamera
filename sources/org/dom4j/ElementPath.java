package org.dom4j;

/* JADX INFO: loaded from: classes7.dex */
public interface ElementPath {
    void addHandler(String str, ElementHandler elementHandler);

    Element getCurrent();

    Element getElement(int i10);

    String getPath();

    void removeHandler(String str);

    int size();
}
