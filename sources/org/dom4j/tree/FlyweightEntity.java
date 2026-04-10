package org.dom4j.tree;

import org.dom4j.Element;
import org.dom4j.Node;

/* JADX INFO: loaded from: classes7.dex */
public class FlyweightEntity extends AbstractEntity {
    protected String name;
    protected String text;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FlyweightEntity() {
    }

    @Override // org.dom4j.tree.AbstractNode
    public Node createXPathResult(Element element) {
        return new DefaultEntity(element, getName(), getText());
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public String getName() {
        return this.name;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public String getText() {
        return this.text;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setText(String str) {
        if (this.text == null) {
            throw new UnsupportedOperationException("This Entity is read-only. It cannot be modified");
        }
        this.text = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FlyweightEntity(String str) {
        this.name = str;
    }

    public FlyweightEntity(String str, String str2) {
        this.name = str;
        this.text = str2;
    }
}
