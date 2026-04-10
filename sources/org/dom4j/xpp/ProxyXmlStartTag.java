package org.dom4j.xpp;

import java.util.ArrayList;
import java.util.Iterator;
import org.dom4j.Attribute;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.QName;
import org.dom4j.tree.AbstractElement;
import org.gjt.xpp.XmlPullParserException;
import org.gjt.xpp.XmlStartTag;

/* JADX INFO: loaded from: classes7.dex */
public class ProxyXmlStartTag implements XmlStartTag {
    private Element element;
    private DocumentFactory factory = DocumentFactory.getInstance();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ProxyXmlStartTag() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addAttribute(String str, String str2, String str3, String str4) throws XmlPullParserException {
        this.element.addAttribute(QName.get(str3, str), str4);
    }

    public void ensureAttributesCapacity(int i10) throws XmlPullParserException {
        Element element = this.element;
        if (element instanceof AbstractElement) {
            ((AbstractElement) element).ensureAttributesCapacity(i10);
        }
    }

    public int getAttributeCount() {
        Element element = this.element;
        if (element != null) {
            return element.attributeCount();
        }
        return 0;
    }

    public String getAttributeLocalName(int i10) {
        Attribute attribute;
        Element element = this.element;
        if (element == null || (attribute = element.attribute(i10)) == null) {
            return null;
        }
        return attribute.getName();
    }

    public String getAttributeNamespaceUri(int i10) {
        Attribute attribute;
        Element element = this.element;
        if (element == null || (attribute = element.attribute(i10)) == null) {
            return null;
        }
        return attribute.getNamespaceURI();
    }

    public String getAttributePrefix(int i10) {
        Attribute attribute;
        String namespacePrefix;
        Element element = this.element;
        if (element == null || (attribute = element.attribute(i10)) == null || (namespacePrefix = attribute.getNamespacePrefix()) == null || namespacePrefix.length() <= 0) {
            return null;
        }
        return namespacePrefix;
    }

    public String getAttributeRawName(int i10) {
        Attribute attribute;
        Element element = this.element;
        if (element == null || (attribute = element.attribute(i10)) == null) {
            return null;
        }
        return attribute.getQualifiedName();
    }

    public String getAttributeValue(int i10) {
        Attribute attribute;
        Element element = this.element;
        if (element == null || (attribute = element.attribute(i10)) == null) {
            return null;
        }
        return attribute.getValue();
    }

    public String getAttributeValueFromName(String str, String str2) {
        Element element = this.element;
        if (element == null) {
            return null;
        }
        Iterator itAttributeIterator = element.attributeIterator();
        while (itAttributeIterator.hasNext()) {
            Attribute attribute = (Attribute) itAttributeIterator.next();
            if (str.equals(attribute.getNamespaceURI()) && str2.equals(attribute.getName())) {
                return attribute.getValue();
            }
        }
        return null;
    }

    public String getAttributeValueFromRawName(String str) {
        Element element = this.element;
        if (element == null) {
            return null;
        }
        Iterator itAttributeIterator = element.attributeIterator();
        while (itAttributeIterator.hasNext()) {
            Attribute attribute = (Attribute) itAttributeIterator.next();
            if (str.equals(attribute.getQualifiedName())) {
                return attribute.getValue();
            }
        }
        return null;
    }

    public DocumentFactory getDocumentFactory() {
        return this.factory;
    }

    public Element getElement() {
        return this.element;
    }

    public String getLocalName() {
        return this.element.getName();
    }

    public String getNamespaceUri() {
        return this.element.getNamespaceURI();
    }

    public String getPrefix() {
        return this.element.getNamespacePrefix();
    }

    public String getRawName() {
        return this.element.getQualifiedName();
    }

    public boolean isAttributeNamespaceDeclaration(int i10) {
        Attribute attribute;
        Element element = this.element;
        if (element == null || (attribute = element.attribute(i10)) == null) {
            return false;
        }
        return "xmlns".equals(attribute.getNamespacePrefix());
    }

    public void modifyTag(String str, String str2, String str3) {
        this.element = this.factory.createElement(str3, str);
    }

    public boolean removeAttributeByName(String str, String str2) throws XmlPullParserException {
        if (this.element == null) {
            return false;
        }
        return this.element.remove(this.element.attribute(QName.get(str2, str)));
    }

    public boolean removeAttributeByRawName(String str) throws XmlPullParserException {
        Attribute attribute;
        Element element = this.element;
        if (element == null) {
            return false;
        }
        Iterator itAttributeIterator = element.attributeIterator();
        while (true) {
            if (!itAttributeIterator.hasNext()) {
                attribute = null;
                break;
            }
            attribute = (Attribute) itAttributeIterator.next();
            if (attribute.getQualifiedName().equals(str)) {
                break;
            }
        }
        return this.element.remove(attribute);
    }

    public void removeAttributes() throws XmlPullParserException {
        Element element = this.element;
        if (element != null) {
            element.setAttributes(new ArrayList());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.gjt.xpp.XmlPullParserException */
    public void removeAtttributes() throws XmlPullParserException {
        removeAttributes();
    }

    public void resetStartTag() {
        this.element = null;
    }

    public void resetTag() {
        this.element = null;
    }

    public void setDocumentFactory(DocumentFactory documentFactory) {
        this.factory = documentFactory;
    }

    public ProxyXmlStartTag(Element element) {
        this.element = element;
    }

    public void addAttribute(String str, String str2, String str3, String str4, boolean z4) throws XmlPullParserException {
        String strSubstring;
        if (z4) {
            int iIndexOf = str3.indexOf(58);
            if (iIndexOf > 0) {
                strSubstring = str3.substring(0, iIndexOf);
            } else {
                strSubstring = "";
            }
            this.element.addNamespace(strSubstring, str);
            return;
        }
        this.element.addAttribute(QName.get(str3, str), str4);
    }
}
