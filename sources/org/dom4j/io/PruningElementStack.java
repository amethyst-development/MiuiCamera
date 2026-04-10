package org.dom4j.io;

import A.W;
import org.dom4j.Element;
import org.dom4j.ElementHandler;

/* JADX INFO: loaded from: classes7.dex */
class PruningElementStack extends ElementStack {
    private ElementHandler elementHandler;
    private int matchingElementIndex;
    private String[] path;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PruningElementStack(String[] strArr, ElementHandler elementHandler) {
        this.path = strArr;
        this.elementHandler = elementHandler;
        checkPath();
    }

    private void checkPath() {
        String[] strArr = this.path;
        if (strArr.length < 2) {
            throw new RuntimeException(W.g(new StringBuffer("Invalid path of length: "), " it must be greater than 2", this.path.length));
        }
        this.matchingElementIndex = strArr.length - 2;
    }

    public void pathMatches(Element element, Element element2) {
        this.elementHandler.onEnd(this);
        element.remove(element2);
    }

    @Override // org.dom4j.io.ElementStack
    public Element popElement() {
        Element elementPopElement = super.popElement();
        int i10 = this.lastElementIndex;
        if (i10 == this.matchingElementIndex && i10 >= 0 && validElement(elementPopElement, i10 + 1)) {
            Element element = null;
            int i11 = 0;
            Element element2 = null;
            while (true) {
                if (i11 > this.lastElementIndex) {
                    element = element2;
                    break;
                }
                element2 = this.stack[i11];
                if (!validElement(element2, i11)) {
                    break;
                }
                i11++;
            }
            if (element != null) {
                pathMatches(element, elementPopElement);
            }
        }
        return elementPopElement;
    }

    public boolean validElement(Element element, int i10) {
        String str = this.path[i10];
        String name = element.getName();
        if (str == name) {
            return true;
        }
        if (str == null || name == null) {
            return false;
        }
        return str.equals(name);
    }

    public PruningElementStack(String[] strArr, ElementHandler elementHandler, int i10) {
        super(i10);
        this.path = strArr;
        this.elementHandler = elementHandler;
        checkPath();
    }
}
