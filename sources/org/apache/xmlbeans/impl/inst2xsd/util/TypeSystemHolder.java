package org.apache.xmlbeans.impl.inst2xsd.util;

import A.C0542c0;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.math.BigInteger;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlQName;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.impl.xb.xsdschema.Attribute;
import org.apache.xmlbeans.impl.xb.xsdschema.ComplexType;
import org.apache.xmlbeans.impl.xb.xsdschema.ExplicitGroup;
import org.apache.xmlbeans.impl.xb.xsdschema.FormChoice;
import org.apache.xmlbeans.impl.xb.xsdschema.LocalElement;
import org.apache.xmlbeans.impl.xb.xsdschema.NoFixedFacet;
import org.apache.xmlbeans.impl.xb.xsdschema.RestrictionDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.SchemaDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.SimpleContentDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.SimpleExtensionType;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelAttribute;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelComplexType;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelElement;

/* JADX INFO: loaded from: classes7.dex */
public class TypeSystemHolder {
    static final /* synthetic */ boolean $assertionsDisabled;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$inst2xsd$util$TypeSystemHolder;
    Map _globalElements = new HashMap();
    Map _globalAttributes = new HashMap();
    Map _globalTypes = new HashMap();

    static {
        if (class$org$apache$xmlbeans$impl$inst2xsd$util$TypeSystemHolder == null) {
            class$org$apache$xmlbeans$impl$inst2xsd$util$TypeSystemHolder = class$("org.apache.xmlbeans.impl.inst2xsd.util.TypeSystemHolder");
        }
        $assertionsDisabled = true;
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    private void fillUpAttributesInComplexTypesComplexContent(Type type, ComplexType complexType, String str) {
        for (int i10 = 0; i10 < type.getAttributes().size(); i10++) {
            fillUpLocalAttribute((Attribute) type.getAttributes().get(i10), complexType.addNewAttribute(), str);
        }
    }

    private void fillUpAttributesInComplexTypesSimpleContent(Type type, SimpleExtensionType simpleExtensionType, String str) {
        for (int i10 = 0; i10 < type.getAttributes().size(); i10++) {
            fillUpLocalAttribute((Attribute) type.getAttributes().get(i10), simpleExtensionType.addNewAttribute(), str);
        }
    }

    private static void fillUpElementDocumentation(org.apache.xmlbeans.impl.xb.xsdschema.Element element, String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        element.addNewAnnotation().addNewDocumentation().set(XmlString.Factory.newValue(str));
    }

    private void fillUpEnumeration(Type type, org.apache.xmlbeans.impl.xb.xsdschema.Element element) {
        if (!$assertionsDisabled && (!type.isEnumeration() || type.isComplexType())) {
            throw new AssertionError("Enumerations must be on simple types only.");
        }
        RestrictionDocument.Restriction restrictionAddNewRestriction = element.addNewSimpleType().addNewRestriction();
        restrictionAddNewRestriction.setBase(type.getName());
        int i10 = 0;
        if (!type.isQNameEnumeration()) {
            while (i10 < type.getEnumerationValues().size()) {
                restrictionAddNewRestriction.addNewEnumeration().setValue(XmlString.Factory.newValue((String) type.getEnumerationValues().get(i10)));
                i10++;
            }
            return;
        }
        while (i10 < type.getEnumerationQNames().size()) {
            QName qName = (QName) type.getEnumerationQNames().get(i10);
            XmlQName.Factory.newValue(qName);
            NoFixedFacet noFixedFacetAddNewEnumeration = restrictionAddNewRestriction.addNewEnumeration();
            XmlCursor xmlCursorNewCursor = noFixedFacetAddNewEnumeration.newCursor();
            String strPrefixForNamespace = xmlCursorNewCursor.prefixForNamespace(qName.getNamespaceURI());
            xmlCursorNewCursor.dispose();
            noFixedFacetAddNewEnumeration.setValue(XmlQName.Factory.newValue(new QName(qName.getNamespaceURI(), qName.getLocalPart(), strPrefixForNamespace)));
            i10++;
        }
    }

    private void fillUpGlobalAttribute(Attribute attribute, SchemaDocument schemaDocument, String str) {
        if (!$assertionsDisabled && !str.equals(attribute.getName().getNamespaceURI())) {
            throw new AssertionError();
        }
        TopLevelAttribute topLevelAttributeAddNewAttribute = getTopLevelSchemaElement(schemaDocument, str).addNewAttribute();
        topLevelAttributeAddNewAttribute.setName(attribute.getName().getLocalPart());
        Type type = attribute.getType();
        if (type.getContentType() != 1) {
            throw new IllegalStateException();
        }
        topLevelAttributeAddNewAttribute.setType(type.getName());
    }

    private void fillUpGlobalElement(Element element, SchemaDocument schemaDocument, String str) {
        if (!$assertionsDisabled && !str.equals(element.getName().getNamespaceURI())) {
            throw new AssertionError();
        }
        TopLevelElement topLevelElementAddNewElement = getTopLevelSchemaElement(schemaDocument, str).addNewElement();
        topLevelElementAddNewElement.setName(element.getName().getLocalPart());
        if (element.isNillable()) {
            topLevelElementAddNewElement.setNillable(element.isNillable());
        }
        fillUpElementDocumentation(topLevelElementAddNewElement, element.getComment());
        fillUpTypeOnElement(element.getType(), topLevelElementAddNewElement, str);
    }

    private void fillUpGlobalType(Type type, SchemaDocument schemaDocument, String str) {
        if (!$assertionsDisabled && !str.equals(type.getName().getNamespaceURI())) {
            throw new AssertionError();
        }
        TopLevelComplexType topLevelComplexTypeAddNewComplexType = getTopLevelSchemaElement(schemaDocument, str).addNewComplexType();
        topLevelComplexTypeAddNewComplexType.setName(type.getName().getLocalPart());
        fillUpContentForComplexType(type, topLevelComplexTypeAddNewComplexType, str);
    }

    private void fillUpTypeOnElement(Type type, org.apache.xmlbeans.impl.xb.xsdschema.Element element, String str) {
        if (type.isGlobal()) {
            if (!$assertionsDisabled && type.getName() == null) {
                throw new AssertionError("Global type must have a name.");
            }
            element.setType(type.getName());
            return;
        }
        if (type.getContentType() != 1) {
            fillUpContentForComplexType(type, element.addNewComplexType(), str);
        } else if (type.isEnumeration()) {
            fillUpEnumeration(type, element);
        } else {
            element.setType(type.getName());
        }
    }

    private static SchemaDocument getSchemaDocumentForTNS(Map map, String str) {
        SchemaDocument schemaDocument = (SchemaDocument) map.get(str);
        if (schemaDocument != null) {
            return schemaDocument;
        }
        SchemaDocument schemaDocumentNewInstance = SchemaDocument.Factory.newInstance();
        map.put(str, schemaDocumentNewInstance);
        return schemaDocumentNewInstance;
    }

    private static SchemaDocument.Schema getTopLevelSchemaElement(SchemaDocument schemaDocument, String str) {
        SchemaDocument.Schema schema = schemaDocument.getSchema();
        if (schema == null) {
            schema = schemaDocument.addNewSchema();
            schema.setAttributeFormDefault(FormChoice.Enum.forString("unqualified"));
            schema.setElementFormDefault(FormChoice.Enum.forString("qualified"));
            if (!str.equals("")) {
                schema.setTargetNamespace(str);
            }
        }
        return schema;
    }

    public void addGlobalAttribute(Attribute attribute) {
        if (!$assertionsDisabled && (!attribute.isGlobal() || attribute.isRef())) {
            throw new AssertionError();
        }
        this._globalAttributes.put(attribute.getName(), attribute);
    }

    public void addGlobalElement(Element element) {
        if (!$assertionsDisabled && (!element.isGlobal() || element.isRef())) {
            throw new AssertionError();
        }
        this._globalElements.put(element.getName(), element);
    }

    public void addGlobalType(Type type) {
        if (!$assertionsDisabled && (!type.isGlobal() || type.getName() == null)) {
            throw new AssertionError("type must be a global type before being added.");
        }
        this._globalTypes.put(type.getName(), type);
    }

    public void fillUpContentForComplexType(Type type, ComplexType complexType, String str) {
        ExplicitGroup explicitGroupAddNewChoice;
        if (type.getContentType() == 2) {
            SimpleContentDocument.SimpleContent simpleContentAddNewSimpleContent = complexType.addNewSimpleContent();
            if (!$assertionsDisabled && (type.getExtensionType() == null || type.getExtensionType().getName() == null)) {
                throw new AssertionError("Extension type must exist and be named for a COMPLEX_TYPE_SIMPLE_CONTENT");
            }
            SimpleExtensionType simpleExtensionTypeAddNewExtension = simpleContentAddNewSimpleContent.addNewExtension();
            simpleExtensionTypeAddNewExtension.setBase(type.getExtensionType().getName());
            fillUpAttributesInComplexTypesSimpleContent(type, simpleExtensionTypeAddNewExtension, str);
            return;
        }
        if (type.getContentType() == 4) {
            complexType.setMixed(true);
        }
        if (type.getContentType() == 5) {
            explicitGroupAddNewChoice = null;
        } else if (type.getTopParticleForComplexOrMixedContent() == 1) {
            explicitGroupAddNewChoice = complexType.addNewSequence();
        } else {
            if (type.getTopParticleForComplexOrMixedContent() != 2) {
                throw new IllegalStateException("Unknown particle type in complex and mixed content");
            }
            explicitGroupAddNewChoice = complexType.addNewChoice();
            explicitGroupAddNewChoice.setMaxOccurs("unbounded");
            explicitGroupAddNewChoice.setMinOccurs(new BigInteger(SessionDescription.SUPPORTED_SDP_VERSION));
        }
        for (int i10 = 0; i10 < type.getElements().size(); i10++) {
            Element element = (Element) type.getElements().get(i10);
            if (!$assertionsDisabled && element.isGlobal()) {
                throw new AssertionError();
            }
            fillUpLocalElement(element, explicitGroupAddNewChoice.addNewElement(), str);
        }
        fillUpAttributesInComplexTypesComplexContent(type, complexType, str);
    }

    public void fillUpLocalAttribute(Attribute attribute, org.apache.xmlbeans.impl.xb.xsdschema.Attribute attribute2, String str) {
        if (attribute.isRef()) {
            attribute2.setRef(attribute.getRef().getName());
            return;
        }
        if (!$assertionsDisabled && attribute.getName().getNamespaceURI() != str && !attribute.getName().getNamespaceURI().equals("")) {
            throw new AssertionError();
        }
        attribute2.setType(attribute.getType().getName());
        attribute2.setName(attribute.getName().getLocalPart());
        if (attribute.isOptional()) {
            attribute2.setUse(Attribute.Use.OPTIONAL);
        }
    }

    public void fillUpLocalElement(Element element, LocalElement localElement, String str) {
        fillUpElementDocumentation(localElement, element.getComment());
        if (element.isRef()) {
            localElement.setRef(element.getName());
            if (!$assertionsDisabled && element.isNillable()) {
                throw new AssertionError();
            }
        } else {
            if (!$assertionsDisabled && !element.getName().getNamespaceURI().equals(str) && element.getName().getNamespaceURI().length() != 0) {
                throw new AssertionError();
            }
            fillUpTypeOnElement(element.getType(), localElement, str);
            localElement.setName(element.getName().getLocalPart());
        }
        if (element.getMaxOccurs() == -1) {
            localElement.setMaxOccurs("unbounded");
        }
        if (element.getMinOccurs() != 1) {
            StringBuffer stringBuffer = new StringBuffer("");
            stringBuffer.append(element.getMinOccurs());
            localElement.setMinOccurs(new BigInteger(stringBuffer.toString()));
        }
        if (element.isNillable()) {
            localElement.setNillable(element.isNillable());
        }
    }

    public Attribute getGlobalAttribute(QName qName) {
        return (Attribute) this._globalAttributes.get(qName);
    }

    public Attribute[] getGlobalAttributes() {
        Collection collectionValues = this._globalAttributes.values();
        return (Attribute[]) collectionValues.toArray(new Attribute[collectionValues.size()]);
    }

    public Element getGlobalElement(QName qName) {
        return (Element) this._globalElements.get(qName);
    }

    public Element[] getGlobalElements() {
        Collection collectionValues = this._globalElements.values();
        return (Element[]) collectionValues.toArray(new Element[collectionValues.size()]);
    }

    public Type getGlobalType(QName qName) {
        return (Type) this._globalTypes.get(qName);
    }

    public Type[] getGlobalTypes() {
        Collection collectionValues = this._globalTypes.values();
        return (Type[]) collectionValues.toArray(new Type[collectionValues.size()]);
    }

    public SchemaDocument[] getSchemaDocuments() {
        HashMap map = new HashMap();
        for (QName qName : this._globalElements.keySet()) {
            String namespaceURI = qName.getNamespaceURI();
            fillUpGlobalElement((Element) this._globalElements.get(qName), getSchemaDocumentForTNS(map, namespaceURI), namespaceURI);
        }
        for (QName qName2 : this._globalAttributes.keySet()) {
            String namespaceURI2 = qName2.getNamespaceURI();
            fillUpGlobalAttribute((Attribute) this._globalAttributes.get(qName2), getSchemaDocumentForTNS(map, namespaceURI2), namespaceURI2);
        }
        for (QName qName3 : this._globalTypes.keySet()) {
            String namespaceURI3 = qName3.getNamespaceURI();
            fillUpGlobalType((Type) this._globalTypes.get(qName3), getSchemaDocumentForTNS(map, namespaceURI3), namespaceURI3);
        }
        Collection collectionValues = map.values();
        return (SchemaDocument[]) collectionValues.toArray(new SchemaDocument[collectionValues.size()]);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("TypeSystemHolder{\n\n_globalElements=");
        stringBuffer.append(this._globalElements);
        stringBuffer.append("\n\n_globalAttributes=");
        stringBuffer.append(this._globalAttributes);
        stringBuffer.append("\n\n_globalTypes=");
        stringBuffer.append(this._globalTypes);
        stringBuffer.append("\n}");
        return stringBuffer.toString();
    }
}
