package org.dom4j.tree;

import org.dom4j.Element;
import org.dom4j.Namespace;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultNamespace extends Namespace {
    private Element parent;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DefaultNamespace(String str, String str2) {
        super(str, str2);
    }

    @Override // org.dom4j.Namespace
    public int createHashCode() {
        int iCreateHashCode = super.createHashCode();
        Element element = this.parent;
        return element != null ? iCreateHashCode ^ element.hashCode() : iCreateHashCode;
    }

    @Override // org.dom4j.Namespace
    public boolean equals(Object obj) {
        if ((obj instanceof DefaultNamespace) && ((DefaultNamespace) obj).parent == this.parent) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public Element getParent() {
        return this.parent;
    }

    @Override // org.dom4j.Namespace
    public int hashCode() {
        return super.hashCode();
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public boolean isReadOnly() {
        return false;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setParent(Element element) {
        this.parent = element;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public boolean supportsParent() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public DefaultNamespace(Element element, String str, String str2) {
        super(str, str2);
        this.parent = element;
    }
}
