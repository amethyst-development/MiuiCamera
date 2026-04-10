package org.w3c.dom;

/* JADX INFO: loaded from: classes8.dex */
public interface NamedNodeMap {
    int getLength();

    Node getNamedItem(String str);

    Node getNamedItemNS(String str, String str2);

    Node item(int i10);

    Node removeNamedItem(String str) throws DOMException;

    Node removeNamedItemNS(String str, String str2) throws DOMException;

    Node setNamedItem(Node node) throws DOMException;

    Node setNamedItemNS(Node node) throws DOMException;
}
