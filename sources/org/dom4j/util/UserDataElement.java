package org.dom4j.util;

import org.dom4j.Element;
import org.dom4j.QName;
import org.dom4j.tree.DefaultElement;

/* JADX INFO: loaded from: classes7.dex */
public class UserDataElement extends DefaultElement {
    private Object data;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public UserDataElement(String str) {
        super(str);
    }

    @Override // org.dom4j.tree.DefaultElement, org.dom4j.tree.AbstractNode, org.dom4j.Node
    public Object clone() {
        UserDataElement userDataElement = (UserDataElement) super.clone();
        if (userDataElement != this) {
            userDataElement.data = getCopyOfUserData();
        }
        return userDataElement;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.dom4j.tree.AbstractElement
    public Element createElement(String str) {
        Element elementCreateElement = getDocumentFactory().createElement(str);
        elementCreateElement.setData(getCopyOfUserData());
        return elementCreateElement;
    }

    public Object getCopyOfUserData() {
        return this.data;
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.Element
    public Object getData() {
        return this.data;
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.Element
    public void setData(Object obj) {
        this.data = obj;
    }

    @Override // org.dom4j.tree.AbstractElement
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.toString());
        stringBuffer.append(" userData: ");
        stringBuffer.append(this.data);
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public UserDataElement(QName qName) {
        super(qName);
    }

    @Override // org.dom4j.tree.AbstractElement
    public Element createElement(QName qName) {
        Element elementCreateElement = getDocumentFactory().createElement(qName);
        elementCreateElement.setData(getCopyOfUserData());
        return elementCreateElement;
    }
}
