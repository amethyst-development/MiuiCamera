package org.dom4j;

/* JADX INFO: loaded from: classes7.dex */
public class IllegalAddException extends IllegalArgumentException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public IllegalAddException(String str) {
        super(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public IllegalAddException(Element element, Node node, String str) {
        StringBuffer stringBuffer = new StringBuffer("The node \"");
        stringBuffer.append(node.toString());
        stringBuffer.append("\" could not be added to the element \"");
        stringBuffer.append(element.getQualifiedName());
        stringBuffer.append("\" because: ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
    }

    public IllegalAddException(Branch branch, Node node, String str) {
        StringBuffer stringBuffer = new StringBuffer("The node \"");
        stringBuffer.append(node.toString());
        stringBuffer.append("\" could not be added to the branch \"");
        stringBuffer.append(branch.getName());
        stringBuffer.append("\" because: ");
        stringBuffer.append(str);
        super(stringBuffer.toString());
    }
}
