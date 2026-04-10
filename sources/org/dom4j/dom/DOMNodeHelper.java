package org.dom4j.dom;

import androidx.appcompat.widget.a;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.io.PrintStream;
import java.util.List;
import org.dom4j.Branch;
import org.dom4j.CharacterData;
import org.dom4j.Element;
import org.w3c.dom.Attr;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;

/* JADX INFO: loaded from: classes7.dex */
public class DOMNodeHelper {
    public static final NodeList EMPTY_NODE_LIST = new EmptyNodeList();

    public static class EmptyNodeList implements NodeList {
        @Override // org.w3c.dom.NodeList
        public int getLength() {
            return 0;
        }

        @Override // org.w3c.dom.NodeList
        public Node item(int i10) {
            return null;
        }
    }

    public static Node appendChild(org.dom4j.Node node, Node node2) throws DOMException {
        if (!(node instanceof Branch)) {
            StringBuffer stringBuffer = new StringBuffer("Children not allowed for this node: ");
            stringBuffer.append(node);
            throw new DOMException((short) 3, stringBuffer.toString());
        }
        Branch branch = (Branch) node;
        Node parentNode = node2.getParentNode();
        if (parentNode != null) {
            parentNode.removeChild(node2);
        }
        branch.add((org.dom4j.Node) node2);
        return node2;
    }

    public static void appendData(CharacterData characterData, String str) throws DOMException {
        if (characterData.isReadOnly()) {
            StringBuffer stringBuffer = new StringBuffer("CharacterData node is read only: ");
            stringBuffer.append(characterData);
            throw new DOMException((short) 7, stringBuffer.toString());
        }
        String text = characterData.getText();
        if (text == null) {
            characterData.setText(text);
            return;
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(text);
        stringBuffer2.append(str);
        characterData.setText(stringBuffer2.toString());
    }

    public static void appendElementsByTagName(List list, Branch branch, String str) {
        boolean zEquals = CloudFilterItem.FILTER_TYPE_ALL.equals(str);
        int iNodeCount = branch.nodeCount();
        for (int i10 = 0; i10 < iNodeCount; i10++) {
            org.dom4j.Node node = branch.node(i10);
            if (node instanceof Element) {
                Element element = (Element) node;
                if (zEquals || str.equals(element.getName())) {
                    list.add(element);
                }
                appendElementsByTagName(list, element, str);
            }
        }
    }

    public static void appendElementsByTagNameNS(List list, Branch branch, String str, String str2) {
        boolean zEquals = CloudFilterItem.FILTER_TYPE_ALL.equals(str);
        boolean zEquals2 = CloudFilterItem.FILTER_TYPE_ALL.equals(str2);
        int iNodeCount = branch.nodeCount();
        for (int i10 = 0; i10 < iNodeCount; i10++) {
            org.dom4j.Node node = branch.node(i10);
            if (node instanceof Element) {
                Element element = (Element) node;
                if ((zEquals || (((str == null || str.length() == 0) && (element.getNamespaceURI() == null || element.getNamespaceURI().length() == 0)) || (str != null && str.equals(element.getNamespaceURI())))) && (zEquals2 || str2.equals(element.getName()))) {
                    list.add(element);
                }
                appendElementsByTagNameNS(list, element, str, str2);
            }
        }
    }

    public static Attr asDOMAttr(org.dom4j.Node node) {
        if (node == null) {
            return null;
        }
        if (node instanceof Attr) {
            return (Attr) node;
        }
        notSupported();
        return null;
    }

    public static Document asDOMDocument(org.dom4j.Document document) {
        if (document == null) {
            return null;
        }
        if (document instanceof Document) {
            return (Document) document;
        }
        notSupported();
        return null;
    }

    public static DocumentType asDOMDocumentType(org.dom4j.DocumentType documentType) {
        if (documentType == null) {
            return null;
        }
        if (documentType instanceof DocumentType) {
            return (DocumentType) documentType;
        }
        notSupported();
        return null;
    }

    public static org.w3c.dom.Element asDOMElement(org.dom4j.Node node) {
        if (node == null) {
            return null;
        }
        if (node instanceof org.w3c.dom.Element) {
            return (org.w3c.dom.Element) node;
        }
        notSupported();
        return null;
    }

    public static Node asDOMNode(org.dom4j.Node node) {
        if (node == null) {
            return null;
        }
        if (node instanceof Node) {
            return (Node) node;
        }
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer("Cannot convert: ");
        stringBuffer.append(node);
        stringBuffer.append(" into a W3C DOM Node");
        printStream.println(stringBuffer.toString());
        notSupported();
        return null;
    }

    public static Text asDOMText(CharacterData characterData) {
        if (characterData == null) {
            return null;
        }
        if (characterData instanceof Text) {
            return (Text) characterData;
        }
        notSupported();
        return null;
    }

    public static Node cloneNode(org.dom4j.Node node, boolean z4) {
        return asDOMNode((org.dom4j.Node) node.clone());
    }

    public static NodeList createNodeList(final List list) {
        return new NodeList() { // from class: org.dom4j.dom.DOMNodeHelper.1
            @Override // org.w3c.dom.NodeList
            public int getLength() {
                return list.size();
            }

            @Override // org.w3c.dom.NodeList
            public Node item(int i10) {
                if (i10 >= getLength()) {
                    return null;
                }
                return DOMNodeHelper.asDOMNode((org.dom4j.Node) list.get(i10));
            }
        };
    }

    public static void deleteData(CharacterData characterData, int i10, int i11) throws DOMException {
        if (characterData.isReadOnly()) {
            StringBuffer stringBuffer = new StringBuffer("CharacterData node is read only: ");
            stringBuffer.append(characterData);
            throw new DOMException((short) 7, stringBuffer.toString());
        }
        if (i11 < 0) {
            throw new DOMException((short) 1, a.f("Illegal value for count: ", i11));
        }
        String text = characterData.getText();
        if (text != null) {
            int length = text.length();
            if (i10 < 0 || i10 >= length) {
                throw new DOMException((short) 1, a.f("No text at offset: ", i10));
            }
            StringBuffer stringBuffer2 = new StringBuffer(text);
            stringBuffer2.delete(i10, i11 + i10);
            characterData.setText(stringBuffer2.toString());
        }
    }

    public static NamedNodeMap getAttributes(org.dom4j.Node node) {
        return null;
    }

    public static NodeList getChildNodes(org.dom4j.Node node) {
        return EMPTY_NODE_LIST;
    }

    public static String getData(CharacterData characterData) throws DOMException {
        return characterData.getText();
    }

    public static Node getFirstChild(org.dom4j.Node node) {
        return null;
    }

    public static Node getLastChild(org.dom4j.Node node) {
        return null;
    }

    public static int getLength(CharacterData characterData) {
        String text = characterData.getText();
        if (text != null) {
            return text.length();
        }
        return 0;
    }

    public static String getLocalName(org.dom4j.Node node) {
        return null;
    }

    public static String getNamespaceURI(org.dom4j.Node node) {
        return null;
    }

    public static Node getNextSibling(org.dom4j.Node node) {
        int iIndexOf;
        int i10;
        Element parent = node.getParent();
        if (parent == null || (iIndexOf = parent.indexOf(node)) < 0 || (i10 = iIndexOf + 1) >= parent.nodeCount()) {
            return null;
        }
        return asDOMNode(parent.node(i10));
    }

    public static String getNodeValue(org.dom4j.Node node) throws DOMException {
        return node.getText();
    }

    public static Document getOwnerDocument(org.dom4j.Node node) {
        return asDOMDocument(node.getDocument());
    }

    public static Node getParentNode(org.dom4j.Node node) {
        return asDOMNode(node.getParent());
    }

    public static String getPrefix(org.dom4j.Node node) {
        return null;
    }

    public static Node getPreviousSibling(org.dom4j.Node node) {
        int iIndexOf;
        Element parent = node.getParent();
        if (parent == null || (iIndexOf = parent.indexOf(node)) <= 0) {
            return null;
        }
        return asDOMNode(parent.node(iIndexOf - 1));
    }

    public static boolean hasAttributes(org.dom4j.Node node) {
        return node != null && (node instanceof Element) && ((Element) node).attributeCount() > 0;
    }

    public static boolean hasChildNodes(org.dom4j.Node node) {
        return false;
    }

    public static Node insertBefore(org.dom4j.Node node, Node node2, Node node3) throws DOMException {
        if (!(node instanceof Branch)) {
            StringBuffer stringBuffer = new StringBuffer("Children not allowed for this node: ");
            stringBuffer.append(node);
            throw new DOMException((short) 3, stringBuffer.toString());
        }
        Branch branch = (Branch) node;
        List listContent = branch.content();
        int iIndexOf = listContent.indexOf(node3);
        if (iIndexOf < 0) {
            branch.add((org.dom4j.Node) node2);
        } else {
            listContent.add(iIndexOf, node2);
        }
        return node2;
    }

    public static void insertData(CharacterData characterData, int i10, String str) throws DOMException {
        if (characterData.isReadOnly()) {
            StringBuffer stringBuffer = new StringBuffer("CharacterData node is read only: ");
            stringBuffer.append(characterData);
            throw new DOMException((short) 7, stringBuffer.toString());
        }
        String text = characterData.getText();
        if (text == null) {
            characterData.setText(str);
            return;
        }
        int length = text.length();
        if (i10 < 0 || i10 > length) {
            throw new DOMException((short) 1, a.f("No text at offset: ", i10));
        }
        StringBuffer stringBuffer2 = new StringBuffer(text);
        stringBuffer2.insert(i10, str);
        characterData.setText(stringBuffer2.toString());
    }

    public static boolean isSupported(org.dom4j.Node node, String str, String str2) {
        return false;
    }

    public static void normalize(org.dom4j.Node node) {
        notSupported();
    }

    public static void notSupported() {
        throw new DOMException((short) 9, "Not supported yet");
    }

    public static Node removeChild(org.dom4j.Node node, Node node2) throws DOMException {
        if (node instanceof Branch) {
            ((Branch) node).remove((org.dom4j.Node) node2);
            return node2;
        }
        StringBuffer stringBuffer = new StringBuffer("Children not allowed for this node: ");
        stringBuffer.append(node);
        throw new DOMException((short) 3, stringBuffer.toString());
    }

    public static Node replaceChild(org.dom4j.Node node, Node node2, Node node3) throws DOMException {
        if (!(node instanceof Branch)) {
            StringBuffer stringBuffer = new StringBuffer("Children not allowed for this node: ");
            stringBuffer.append(node);
            throw new DOMException((short) 3, stringBuffer.toString());
        }
        List listContent = ((Branch) node).content();
        int iIndexOf = listContent.indexOf(node3);
        if (iIndexOf >= 0) {
            listContent.set(iIndexOf, node2);
            return node3;
        }
        StringBuffer stringBuffer2 = new StringBuffer("Tried to replace a non existing child for node: ");
        stringBuffer2.append(node);
        throw new DOMException((short) 8, stringBuffer2.toString());
    }

    public static void replaceData(CharacterData characterData, int i10, int i11, String str) throws DOMException {
        if (characterData.isReadOnly()) {
            StringBuffer stringBuffer = new StringBuffer("CharacterData node is read only: ");
            stringBuffer.append(characterData);
            throw new DOMException((short) 7, stringBuffer.toString());
        }
        if (i11 < 0) {
            throw new DOMException((short) 1, a.f("Illegal value for count: ", i11));
        }
        String text = characterData.getText();
        if (text != null) {
            int length = text.length();
            if (i10 < 0 || i10 >= length) {
                throw new DOMException((short) 1, a.f("No text at offset: ", i10));
            }
            StringBuffer stringBuffer2 = new StringBuffer(text);
            stringBuffer2.replace(i10, i11 + i10, str);
            characterData.setText(stringBuffer2.toString());
        }
    }

    public static void setData(CharacterData characterData, String str) throws DOMException {
        characterData.setText(str);
    }

    public static void setNodeValue(org.dom4j.Node node, String str) throws DOMException {
        node.setText(str);
    }

    public static void setPrefix(org.dom4j.Node node, String str) throws DOMException {
        notSupported();
    }

    public static String substringData(CharacterData characterData, int i10, int i11) throws DOMException {
        if (i11 < 0) {
            throw new DOMException((short) 1, a.f("Illegal value for count: ", i11));
        }
        String text = characterData.getText();
        int length = text != null ? text.length() : 0;
        if (i10 < 0 || i10 >= length) {
            throw new DOMException((short) 1, a.f("No text at offset: ", i10));
        }
        int i12 = i11 + i10;
        return i12 > length ? text.substring(i10) : text.substring(i10, i12);
    }

    public static boolean supports(org.dom4j.Node node, String str, String str2) {
        return false;
    }
}
