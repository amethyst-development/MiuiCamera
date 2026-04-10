package org.apache.xmlbeans.impl.soap;

/* JADX INFO: loaded from: classes7.dex */
public interface Node extends org.w3c.dom.Node {
    void detachNode();

    SOAPElement getParentElement();

    String getValue();

    void recycleNode();

    void setParentElement(SOAPElement sOAPElement) throws SOAPException;

    void setValue(String str);
}
