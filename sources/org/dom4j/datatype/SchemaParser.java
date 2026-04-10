package org.dom4j.datatype;

import A.X;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.sun.msv.datatype.xsd.DatatypeFactory;
import com.sun.msv.datatype.xsd.TypeIncubator;
import com.sun.msv.datatype.xsd.XSDatatype;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.dom4j.Attribute;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.Namespace;
import org.dom4j.QName;
import org.dom4j.io.SAXReader;
import org.dom4j.util.AttributeHelper;
import org.relaxng.datatype.DatatypeException;
import org.relaxng.datatype.ValidationContext;
import org.xml.sax.EntityResolver;
import org.xml.sax.InputSource;

/* JADX INFO: loaded from: classes7.dex */
public class SchemaParser {
    private static final QName XSD_ALL;
    private static final QName XSD_ATTRIBUTE;
    private static final QName XSD_CHOICE;
    private static final QName XSD_COMPLEXTYPE;
    private static final QName XSD_ELEMENT;
    private static final QName XSD_INCLUDE;
    private static final Namespace XSD_NAMESPACE;
    private static final QName XSD_RESTRICTION;
    private static final QName XSD_SEQUENCE;
    private static final QName XSD_SIMPLETYPE;
    private Map dataTypeCache;
    private DatatypeDocumentFactory documentFactory;
    private NamedTypeResolver namedTypeResolver;
    private Namespace targetNamespace;

    static {
        Namespace namespace = Namespace.get("xsd", "http://www.w3.org/2001/XMLSchema");
        XSD_NAMESPACE = namespace;
        XSD_ELEMENT = QName.get("element", namespace);
        XSD_ATTRIBUTE = QName.get("attribute", namespace);
        XSD_SIMPLETYPE = QName.get("simpleType", namespace);
        XSD_COMPLEXTYPE = QName.get("complexType", namespace);
        XSD_RESTRICTION = QName.get("restriction", namespace);
        XSD_SEQUENCE = QName.get("sequence", namespace);
        XSD_CHOICE = QName.get("choice", namespace);
        XSD_ALL = QName.get(TtmlNode.COMBINE_ALL, namespace);
        XSD_INCLUDE = QName.get("include", namespace);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SchemaParser() {
        this(DatatypeDocumentFactory.singleton);
    }

    private XSDatatype dataTypeForXsdAttribute(Element element) {
        String strAttributeValue = element.attributeValue("type");
        if (strAttributeValue != null) {
            return getTypeByName(strAttributeValue);
        }
        Element element2 = element.element(XSD_SIMPLETYPE);
        if (element2 != null) {
            return loadXSDatatypeFromSimpleType(element2);
        }
        throw new InvalidSchemaException(X.i("The attribute: ", element.attributeValue("name"), " has no type attribute and does not contain a <simpleType/> element"));
    }

    private XSDatatype deriveSimpleType(XSDatatype xSDatatype, Element element) {
        TypeIncubator typeIncubator = new TypeIncubator(xSDatatype);
        try {
            Iterator itElementIterator = element.elementIterator();
            while (itElementIterator.hasNext()) {
                Element element2 = (Element) itElementIterator.next();
                typeIncubator.addFacet(element2.getName(), element2.attributeValue("value"), AttributeHelper.booleanValue(element2, "fixed"), (ValidationContext) null);
            }
            return typeIncubator.derive("", (String) null);
        } catch (DatatypeException e) {
            StringBuffer stringBuffer = new StringBuffer("Invalid restriction: ");
            stringBuffer.append(e.getMessage());
            stringBuffer.append(" when trying to build restriction: ");
            stringBuffer.append(element);
            this.onSchemaError(stringBuffer.toString());
            return null;
        }
    }

    private DatatypeElementFactory getDatatypeElementFactory(QName qName) {
        DatatypeElementFactory elementFactory = this.documentFactory.getElementFactory(qName);
        if (elementFactory != null) {
            return elementFactory;
        }
        DatatypeElementFactory datatypeElementFactory = new DatatypeElementFactory(qName);
        qName.setDocumentFactory(datatypeElementFactory);
        return datatypeElementFactory;
    }

    private QName getQName(String str) {
        Namespace namespace = this.targetNamespace;
        return namespace == null ? this.documentFactory.createQName(str) : this.documentFactory.createQName(str, namespace);
    }

    private XSDatatype getTypeByName(String str) {
        XSDatatype typeByName = (XSDatatype) this.dataTypeCache.get(str);
        if (typeByName == null) {
            int iIndexOf = str.indexOf(58);
            if (iIndexOf >= 0) {
                try {
                    typeByName = DatatypeFactory.getTypeByName(str.substring(iIndexOf + 1));
                } catch (DatatypeException unused) {
                }
            }
            if (typeByName == null) {
                try {
                    typeByName = DatatypeFactory.getTypeByName(str);
                } catch (DatatypeException unused2) {
                }
            }
            if (typeByName == null) {
                typeByName = (XSDatatype) this.namedTypeResolver.simpleTypeMap.get(getQName(str));
            }
            if (typeByName != null) {
                this.dataTypeCache.put(str, typeByName);
            }
        }
        return typeByName;
    }

    private synchronized void internalBuild(Document document) {
        try {
            Element rootElement = document.getRootElement();
            if (rootElement != null) {
                Iterator itElementIterator = rootElement.elementIterator(XSD_INCLUDE);
                while (itElementIterator.hasNext()) {
                    String strAttributeValue = ((Element) itElementIterator.next()).attributeValue("schemaLocation");
                    EntityResolver entityResolver = document.getEntityResolver();
                    if (entityResolver == null) {
                        throw new InvalidSchemaException("No EntityResolver available");
                    }
                    try {
                        InputSource inputSourceResolveEntity = entityResolver.resolveEntity(null, strAttributeValue);
                        if (inputSourceResolveEntity == null) {
                            StringBuffer stringBuffer = new StringBuffer();
                            stringBuffer.append("Could not resolve the schema URI: ");
                            stringBuffer.append(strAttributeValue);
                            throw new InvalidSchemaException(stringBuffer.toString());
                        }
                        build(new SAXReader().read(inputSourceResolveEntity));
                    } catch (Exception e) {
                        PrintStream printStream = System.out;
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append("Failed to load schema: ");
                        stringBuffer2.append(strAttributeValue);
                        printStream.println(stringBuffer2.toString());
                        StringBuffer stringBuffer3 = new StringBuffer();
                        stringBuffer3.append("Caught: ");
                        stringBuffer3.append(e);
                        printStream.println(stringBuffer3.toString());
                        e.printStackTrace();
                        StringBuffer stringBuffer4 = new StringBuffer();
                        stringBuffer4.append("Failed to load schema: ");
                        stringBuffer4.append(strAttributeValue);
                        throw new InvalidSchemaException(stringBuffer4.toString());
                    }
                }
                Iterator itElementIterator2 = rootElement.elementIterator(XSD_ELEMENT);
                while (itElementIterator2.hasNext()) {
                    onDatatypeElement((Element) itElementIterator2.next(), this.documentFactory);
                }
                Iterator itElementIterator3 = rootElement.elementIterator(XSD_SIMPLETYPE);
                while (itElementIterator3.hasNext()) {
                    onNamedSchemaSimpleType((Element) itElementIterator3.next());
                }
                Iterator itElementIterator4 = rootElement.elementIterator(XSD_COMPLEXTYPE);
                while (itElementIterator4.hasNext()) {
                    onNamedSchemaComplexType((Element) itElementIterator4.next());
                }
                this.namedTypeResolver.resolveNamedTypes();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private XSDatatype loadXSDatatypeFromSimpleType(Element element) {
        Element element2 = element.element(XSD_RESTRICTION);
        if (element2 == null) {
            StringBuffer stringBuffer = new StringBuffer("No <restriction>. Could not create XSDatatype for simpleType: ");
            stringBuffer.append(element);
            onSchemaError(stringBuffer.toString());
            return null;
        }
        String strAttributeValue = element2.attributeValue(TtmlNode.RUBY_BASE);
        if (strAttributeValue == null) {
            Element element3 = element.element(XSD_SIMPLETYPE);
            if (element3 != null) {
                return loadXSDatatypeFromSimpleType(element3);
            }
            StringBuffer stringBuffer2 = new StringBuffer("The simpleType element: ");
            stringBuffer2.append(element);
            stringBuffer2.append(" must contain a base attribute or simpleType element");
            onSchemaError(stringBuffer2.toString());
            return null;
        }
        XSDatatype typeByName = getTypeByName(strAttributeValue);
        if (typeByName != null) {
            return deriveSimpleType(typeByName, element2);
        }
        StringBuffer stringBuffer3 = new StringBuffer("Invalid base type: ");
        stringBuffer3.append(strAttributeValue);
        stringBuffer3.append(" when trying to build restriction: ");
        stringBuffer3.append(element2);
        onSchemaError(stringBuffer3.toString());
        return null;
    }

    private void onChildElements(Element element, DatatypeElementFactory datatypeElementFactory) {
        Iterator itElementIterator = element.elementIterator(XSD_ELEMENT);
        while (itElementIterator.hasNext()) {
            onDatatypeElement((Element) itElementIterator.next(), datatypeElementFactory);
        }
    }

    private void onDatatypeAttribute(Element element, DatatypeElementFactory datatypeElementFactory, Element element2) {
        String strAttributeValue = element2.attributeValue("name");
        QName qName = getQName(strAttributeValue);
        XSDatatype xSDatatypeDataTypeForXsdAttribute = dataTypeForXsdAttribute(element2);
        if (xSDatatypeDataTypeForXsdAttribute != null) {
            datatypeElementFactory.setAttributeXSDatatype(qName, xSDatatypeDataTypeForXsdAttribute);
            return;
        }
        String strAttributeValue2 = element2.attributeValue("type");
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer("Warning: Couldn't find XSDatatype for type: ");
        stringBuffer.append(strAttributeValue2);
        stringBuffer.append(" attribute: ");
        stringBuffer.append(strAttributeValue);
        printStream.println(stringBuffer.toString());
    }

    private void onDatatypeElement(Element element, DocumentFactory documentFactory) {
        XSDatatype xSDatatypeLoadXSDatatypeFromSimpleType;
        String strAttributeValue = element.attributeValue("name");
        String strAttributeValue2 = element.attributeValue("type");
        QName qName = getQName(strAttributeValue);
        DatatypeElementFactory datatypeElementFactory = getDatatypeElementFactory(qName);
        if (strAttributeValue2 != null) {
            XSDatatype typeByName = getTypeByName(strAttributeValue2);
            if (typeByName != null) {
                datatypeElementFactory.setChildElementXSDatatype(qName, typeByName);
                return;
            } else {
                this.namedTypeResolver.registerTypedElement(element, getQName(strAttributeValue2), documentFactory);
                return;
            }
        }
        Element element2 = element.element(XSD_SIMPLETYPE);
        if (element2 != null && (xSDatatypeLoadXSDatatypeFromSimpleType = loadXSDatatypeFromSimpleType(element2)) != null) {
            datatypeElementFactory.setChildElementXSDatatype(qName, xSDatatypeLoadXSDatatypeFromSimpleType);
        }
        Element element3 = element.element(XSD_COMPLEXTYPE);
        if (element3 != null) {
            onSchemaComplexType(element3, datatypeElementFactory);
        }
        Iterator itElementIterator = element.elementIterator(XSD_ATTRIBUTE);
        if (itElementIterator.hasNext()) {
            do {
                onDatatypeAttribute(element, datatypeElementFactory, (Element) itElementIterator.next());
            } while (itElementIterator.hasNext());
        }
    }

    private void onNamedSchemaComplexType(Element element) {
        Attribute attribute = element.attribute("name");
        if (attribute == null) {
            return;
        }
        QName qName = getQName(attribute.getText());
        DatatypeElementFactory datatypeElementFactory = getDatatypeElementFactory(qName);
        onSchemaComplexType(element, datatypeElementFactory);
        this.namedTypeResolver.registerComplexType(qName, datatypeElementFactory);
    }

    private void onNamedSchemaSimpleType(Element element) {
        Attribute attribute = element.attribute("name");
        if (attribute == null) {
            return;
        }
        this.namedTypeResolver.registerSimpleType(getQName(attribute.getText()), loadXSDatatypeFromSimpleType(element));
    }

    private void onSchemaComplexType(Element element, DatatypeElementFactory datatypeElementFactory) {
        Iterator itElementIterator = element.elementIterator(XSD_ATTRIBUTE);
        while (itElementIterator.hasNext()) {
            Element element2 = (Element) itElementIterator.next();
            QName qName = getQName(element2.attributeValue("name"));
            XSDatatype xSDatatypeDataTypeForXsdAttribute = dataTypeForXsdAttribute(element2);
            if (xSDatatypeDataTypeForXsdAttribute != null) {
                datatypeElementFactory.setAttributeXSDatatype(qName, xSDatatypeDataTypeForXsdAttribute);
            }
        }
        Element element3 = element.element(XSD_SEQUENCE);
        if (element3 != null) {
            onChildElements(element3, datatypeElementFactory);
        }
        Element element4 = element.element(XSD_CHOICE);
        if (element4 != null) {
            onChildElements(element4, datatypeElementFactory);
        }
        Element element5 = element.element(XSD_ALL);
        if (element5 != null) {
            onChildElements(element5, datatypeElementFactory);
        }
    }

    private void onSchemaError(String str) {
        throw new InvalidSchemaException(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void build(Document document) {
        this.targetNamespace = null;
        internalBuild(document);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public SchemaParser(DatatypeDocumentFactory datatypeDocumentFactory) {
        this.dataTypeCache = new HashMap();
        this.documentFactory = datatypeDocumentFactory;
        this.namedTypeResolver = new NamedTypeResolver(datatypeDocumentFactory);
    }

    public void build(Document document, Namespace namespace) {
        this.targetNamespace = namespace;
        internalBuild(document);
    }
}
