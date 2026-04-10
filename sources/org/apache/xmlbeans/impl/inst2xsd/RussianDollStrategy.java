package org.apache.xmlbeans.impl.inst2xsd;

import A.C0542c0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.XmlByte;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlDate;
import org.apache.xmlbeans.XmlDateTime;
import org.apache.xmlbeans.XmlDuration;
import org.apache.xmlbeans.XmlFloat;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlInteger;
import org.apache.xmlbeans.XmlLong;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlQName;
import org.apache.xmlbeans.XmlShort;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlTime;
import org.apache.xmlbeans.impl.common.PrefixResolver;
import org.apache.xmlbeans.impl.common.ValidationContext;
import org.apache.xmlbeans.impl.common.XmlWhitespace;
import org.apache.xmlbeans.impl.inst2xsd.util.Attribute;
import org.apache.xmlbeans.impl.inst2xsd.util.Element;
import org.apache.xmlbeans.impl.inst2xsd.util.Type;
import org.apache.xmlbeans.impl.inst2xsd.util.TypeSystemHolder;
import org.apache.xmlbeans.impl.util.XsTypeConverter;
import org.apache.xmlbeans.impl.values.JavaGDateHolderEx;
import org.apache.xmlbeans.impl.values.JavaGDurationHolderEx;
import org.apache.xmlbeans.impl.values.JavaQNameHolder;
import org.apache.xmlbeans.impl.values.JavaUriHolder;

/* JADX INFO: loaded from: classes7.dex */
public class RussianDollStrategy implements XsdGenStrategy {
    static final /* synthetic */ boolean $assertionsDisabled;
    static final String _xsi = "http://www.w3.org/2001/XMLSchema-instance";
    static final QName _xsiNil;
    static final QName _xsiType;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$inst2xsd$RussianDollStrategy;
    private SCTValidationContext _validationContext = new SCTValidationContext();

    public class SCTValidationContext implements ValidationContext {
        protected boolean valid = true;

        public SCTValidationContext() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.common.ValidationContext
        public void invalid(String str) {
            this.valid = false;
        }

        public boolean isValid() {
            return this.valid;
        }

        public void resetToValid() {
            this.valid = true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // org.apache.xmlbeans.impl.common.ValidationContext
        public void invalid(String str, Object[] objArr) {
            this.valid = false;
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$inst2xsd$RussianDollStrategy == null) {
            class$org$apache$xmlbeans$impl$inst2xsd$RussianDollStrategy = class$("org.apache.xmlbeans.impl.inst2xsd.RussianDollStrategy");
        }
        $assertionsDisabled = true;
        _xsiNil = new QName("http://www.w3.org/2001/XMLSchema-instance", "nil", "xsi");
        _xsiType = new QName("http://www.w3.org/2001/XMLSchema-instance", "type", "xsi");
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public Element addGlobalElement(Element element, TypeSystemHolder typeSystemHolder, Inst2XsdOptions inst2XsdOptions) {
        if (!$assertionsDisabled && !element.isGlobal()) {
            throw new AssertionError();
        }
        Element globalElement = typeSystemHolder.getGlobalElement(element.getName());
        if (globalElement == null) {
            typeSystemHolder.addGlobalElement(element);
            return element;
        }
        combineTypes(globalElement.getType(), element.getType(), inst2XsdOptions);
        combineElementComments(globalElement, element);
        return globalElement;
    }

    public void checkIfAttributeReferenceIsNeeded(Attribute attribute, String str, TypeSystemHolder typeSystemHolder) {
        if (attribute.getName().getNamespaceURI().equals("") || attribute.getName().getNamespaceURI().equals(str)) {
            return;
        }
        Attribute attribute2 = new Attribute();
        attribute2.setGlobal(true);
        attribute2.setName(attribute.getName());
        attribute2.setType(attribute.getType());
        typeSystemHolder.addGlobalAttribute(attribute2);
        attribute.setRef(attribute2);
    }

    public void checkIfElementReferenceIsNeeded(Element element, String str, TypeSystemHolder typeSystemHolder, Inst2XsdOptions inst2XsdOptions) {
        if (element.getName().getNamespaceURI().equals(str)) {
            return;
        }
        Element element2 = new Element();
        element2.setGlobal(true);
        element2.setName(element.getName());
        element2.setType(element.getType());
        if (element.isNillable()) {
            element2.setNillable(true);
            element.setNillable(false);
        }
        element.setRef(addGlobalElement(element2, typeSystemHolder, inst2XsdOptions));
    }

    public void checkIfReferenceToGlobalTypeIsNeeded(Element element, TypeSystemHolder typeSystemHolder, Inst2XsdOptions inst2XsdOptions) {
    }

    public void combineAttributesOfTypes(Type type, Type type2) {
        for (int i10 = 0; i10 < type2.getAttributes().size(); i10++) {
            Attribute attribute = (Attribute) type2.getAttributes().get(i10);
            int i11 = 0;
            while (true) {
                if (i11 >= type.getAttributes().size()) {
                    type.addAttribute(attribute);
                    break;
                }
                Attribute attribute2 = (Attribute) type.getAttributes().get(i11);
                if (attribute2.getName().equals(attribute.getName())) {
                    attribute2.getType().setName(combineToMoreGeneralSimpleType(attribute2.getType().getName(), attribute.getType().getName()));
                    break;
                }
                i11++;
            }
        }
        for (int i12 = 0; i12 < type.getAttributes().size(); i12++) {
            Attribute attribute3 = (Attribute) type.getAttributes().get(i12);
            for (int i13 = 0; i13 < type2.getAttributes().size(); i13++) {
                ((Attribute) type2.getAttributes().get(i13)).getName().equals(attribute3.getName());
            }
            attribute3.setOptional(true);
        }
    }

    public void combineElementComments(Element element, Element element2) {
        if (element2.getComment() == null || element2.getComment().length() <= 0) {
            return;
        }
        if (element.getComment() == null) {
            element.setComment(element2.getComment());
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(element.getComment());
        stringBuffer.append(element2.getComment());
        element.setComment(stringBuffer.toString());
    }

    public void combineElementsOfTypes(Type type, Type type2, boolean z4, Inst2XsdOptions inst2XsdOptions) {
        boolean z7 = (type.getTopParticleForComplexOrMixedContent() == 1 && type2.getTopParticleForComplexOrMixedContent() == 1) ? false : true;
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; !z7 && i13 < type.getElements().size(); i13++) {
            Element element = (Element) type.getElements().get(i13);
            int i14 = i10;
            while (true) {
                if (i14 >= type2.getElements().size()) {
                    break;
                }
                if (element.getName().equals(((Element) type2.getElements().get(i14)).getName())) {
                    i11 = i14;
                    break;
                }
                i14++;
            }
            if (i11 < i10) {
                arrayList.add(element);
                element.setMinOccurs(0);
            } else {
                int i15 = i10;
                while (true) {
                    if (i15 >= i11) {
                        break;
                    }
                    Element element2 = (Element) type2.getElements().get(i15);
                    for (int i16 = i13 + 1; i16 < type.getElements().size(); i16++) {
                        if (element2.getName().equals(((Element) type.getElements().get(i16)).getName())) {
                            i12 = i16;
                            break;
                        }
                    }
                    i15++;
                }
                if (i12 < i13) {
                    while (i10 < i11) {
                        Element element3 = (Element) type2.getElements().get(i10);
                        arrayList.add(element3);
                        element3.setMinOccurs(0);
                        i10++;
                    }
                    arrayList.add(element);
                    Element element4 = (Element) type2.getElements().get(i11);
                    if (element4.getMinOccurs() <= 0) {
                        element.setMinOccurs(0);
                    }
                    if (element4.getMaxOccurs() == -1) {
                        element.setMaxOccurs(-1);
                    }
                    combineTypes(element.getType(), element4.getType(), inst2XsdOptions);
                    combineElementComments(element, element4);
                    i10 = i11 + 1;
                } else {
                    z7 = true;
                }
            }
        }
        while (i10 < type2.getElements().size()) {
            Element element5 = (Element) type2.getElements().get(i10);
            arrayList.add(element5);
            element5.setMinOccurs(0);
            i10++;
        }
        if (!z7) {
            type.setElements(arrayList);
            return;
        }
        type.setTopParticleForComplexOrMixedContent(2);
        for (int i17 = 0; i17 < type2.getElements().size(); i17++) {
            Element element6 = (Element) type2.getElements().get(i17);
            for (int i18 = 0; i18 < type.getElements().size(); i18++) {
                Element element7 = (Element) type.getElements().get(i18);
                element7.setMinOccurs(1);
                element7.setMaxOccurs(1);
                if (element7 != element6) {
                    if (element7.getName().equals(element6.getName())) {
                        combineTypes(element7.getType(), element6.getType(), inst2XsdOptions);
                        combineElementComments(element7, element6);
                    }
                }
            }
            type.addElement(element6);
            element6.setMinOccurs(1);
            element6.setMaxOccurs(1);
        }
    }

    public void combineSimpleTypes(Type type, Type type2, Inst2XsdOptions inst2XsdOptions) {
        if (!$assertionsDisabled && (type.getContentType() != 1 || type2.getContentType() != 1)) {
            throw new AssertionError("Invalid arguments");
        }
        type.setName(combineToMoreGeneralSimpleType(type.getName(), type2.getName()));
        if (inst2XsdOptions.isUseEnumerations()) {
            type.addAllEnumerationsFrom(type2);
            if (type.getEnumerationValues().size() > inst2XsdOptions.getUseEnumerations()) {
                type.closeEnumeration();
            }
        }
    }

    public QName combineToMoreGeneralSimpleType(QName qName, QName qName2) {
        if (qName.equals(qName2)) {
            return qName;
        }
        SchemaType schemaType = XmlShort.type;
        if (qName2.equals(schemaType.getName()) && qName.equals(XmlByte.type.getName())) {
            return qName2;
        }
        if (qName.equals(schemaType.getName()) && qName2.equals(XmlByte.type.getName())) {
            return qName;
        }
        SchemaType schemaType2 = XmlInt.type;
        if (qName2.equals(schemaType2.getName()) && (qName.equals(schemaType.getName()) || qName.equals(XmlByte.type.getName()))) {
            return qName2;
        }
        if (qName.equals(schemaType2.getName()) && (qName2.equals(schemaType.getName()) || qName2.equals(XmlByte.type.getName()))) {
            return qName;
        }
        SchemaType schemaType3 = XmlLong.type;
        if (qName2.equals(schemaType3.getName()) && (qName.equals(schemaType2.getName()) || qName.equals(schemaType.getName()) || qName.equals(XmlByte.type.getName()))) {
            return qName2;
        }
        if (qName.equals(schemaType3.getName()) && (qName2.equals(schemaType2.getName()) || qName2.equals(schemaType.getName()) || qName2.equals(XmlByte.type.getName()))) {
            return qName;
        }
        SchemaType schemaType4 = XmlInteger.type;
        if (qName2.equals(schemaType4.getName()) && (qName.equals(schemaType3.getName()) || qName.equals(schemaType2.getName()) || qName.equals(schemaType.getName()) || qName.equals(XmlByte.type.getName()))) {
            return qName2;
        }
        if (qName.equals(schemaType4.getName()) && (qName2.equals(schemaType3.getName()) || qName2.equals(schemaType2.getName()) || qName2.equals(schemaType.getName()) || qName2.equals(XmlByte.type.getName()))) {
            return qName;
        }
        SchemaType schemaType5 = XmlFloat.type;
        return (qName2.equals(schemaType5.getName()) && (qName.equals(schemaType4.getName()) || qName.equals(schemaType3.getName()) || qName.equals(schemaType2.getName()) || qName.equals(schemaType.getName()) || qName.equals(XmlByte.type.getName()))) ? qName2 : (qName.equals(schemaType5.getName()) && (qName2.equals(schemaType4.getName()) || qName2.equals(schemaType3.getName()) || qName2.equals(schemaType2.getName()) || qName2.equals(schemaType.getName()) || qName2.equals(XmlByte.type.getName()))) ? qName : XmlString.type.getName();
    }

    public void combineTypes(Type type, Type type2, Inst2XsdOptions inst2XsdOptions) {
        if (type == type2) {
            return;
        }
        if (type.isGlobal() && type2.isGlobal() && type.getName().equals(type2.getName())) {
            return;
        }
        if (type.getContentType() == 1 && type2.getContentType() == 1) {
            combineSimpleTypes(type, type2, inst2XsdOptions);
            return;
        }
        if ((type.getContentType() == 1 || type.getContentType() == 2) && (type2.getContentType() == 1 || type2.getContentType() == 2)) {
            QName name = type.isComplexType() ? type.getExtensionType().getName() : type.getName();
            QName name2 = type2.isComplexType() ? type2.getExtensionType().getName() : type2.getName();
            type.setContentType(2);
            QName qNameCombineToMoreGeneralSimpleType = combineToMoreGeneralSimpleType(name, name2);
            if (type.isComplexType()) {
                type.setExtensionType(Type.createNamedType(qNameCombineToMoreGeneralSimpleType, 1));
            } else {
                type.setName(qNameCombineToMoreGeneralSimpleType);
            }
            combineAttributesOfTypes(type, type2);
            return;
        }
        if (type.getContentType() == 3 && type2.getContentType() == 3) {
            combineAttributesOfTypes(type, type2);
            combineElementsOfTypes(type, type2, false, inst2XsdOptions);
            return;
        }
        if (type.getContentType() == 1 || type.getContentType() == 2 || type2.getContentType() == 1 || type2.getContentType() == 2) {
            type.setContentType(4);
            combineAttributesOfTypes(type, type2);
            combineElementsOfTypes(type, type2, true, inst2XsdOptions);
        } else {
            if ((type.getContentType() != 1 && type.getContentType() != 2 && type.getContentType() != 3 && type.getContentType() != 4) || (type2.getContentType() != 1 && type2.getContentType() != 2 && type2.getContentType() != 3 && type2.getContentType() != 4)) {
                throw new IllegalArgumentException("Unknown content type.");
            }
            type.setContentType(4);
            combineAttributesOfTypes(type, type2);
            combineElementsOfTypes(type, type2, false, inst2XsdOptions);
        }
    }

    public Attribute processAttribute(XmlCursor xmlCursor, Inst2XsdOptions inst2XsdOptions, String str, TypeSystemHolder typeSystemHolder) {
        if (!$assertionsDisabled && !xmlCursor.isAttr()) {
            throw new AssertionError("xc not on attribute");
        }
        Attribute attribute = new Attribute();
        attribute.setName(xmlCursor.getName());
        XmlCursor xmlCursorNewCursor = xmlCursor.newCursor();
        xmlCursorNewCursor.toParent();
        Type typeCreateNamedType = Type.createNamedType(processSimpleContentType(xmlCursor.getTextValue(), inst2XsdOptions, xmlCursorNewCursor), 1);
        xmlCursorNewCursor.dispose();
        attribute.setType(typeCreateNamedType);
        checkIfAttributeReferenceIsNeeded(attribute, str, typeSystemHolder);
        return attribute;
    }

    public void processAttributesInComplexType(Type type, List list) {
        if (!$assertionsDisabled && !type.isComplexType()) {
            throw new AssertionError();
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            type.addAttribute((Attribute) it.next());
        }
    }

    @Override // org.apache.xmlbeans.impl.inst2xsd.XsdGenStrategy
    public void processDoc(XmlObject[] xmlObjectArr, Inst2XsdOptions inst2XsdOptions, TypeSystemHolder typeSystemHolder) {
        for (XmlObject xmlObject : xmlObjectArr) {
            XmlCursor xmlCursorNewCursor = xmlObject.newCursor();
            StringBuffer stringBuffer = new StringBuffer();
            while (!xmlCursorNewCursor.isStart()) {
                xmlCursorNewCursor.toNextToken();
                if (xmlCursorNewCursor.isComment()) {
                    stringBuffer.append(xmlCursorNewCursor.getTextValue());
                } else if (xmlCursorNewCursor.isEnddoc()) {
                    return;
                }
            }
            Element elementProcessElement = processElement(xmlCursorNewCursor, stringBuffer.toString(), inst2XsdOptions, typeSystemHolder);
            elementProcessElement.setGlobal(true);
            addGlobalElement(elementProcessElement, typeSystemHolder, inst2XsdOptions);
        }
    }

    public Element processElement(XmlCursor xmlCursor, String str, Inst2XsdOptions inst2XsdOptions, TypeSystemHolder typeSystemHolder) {
        String string = str;
        if (!$assertionsDisabled && !xmlCursor.isStart()) {
            throw new AssertionError();
        }
        Element element = new Element();
        element.setName(xmlCursor.getName());
        element.setGlobal(false);
        Type typeCreateUnnamedType = Type.createUnnamedType(1);
        element.setType(typeCreateUnnamedType);
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            switch (xmlCursor.toNextToken().intValue()) {
                case 0:
                case 2:
                case 4:
                    String strCollapse = XmlWhitespace.collapse(stringBuffer.toString(), 3);
                    if (string == null) {
                        string = stringBuffer2.length() == 0 ? null : stringBuffer2.toString();
                    } else if (stringBuffer2.length() != 0) {
                        string = stringBuffer2.insert(0, string).toString();
                    }
                    element.setComment(string);
                    if (arrayList.size() > 0) {
                        if (strCollapse.length() > 0) {
                            typeCreateUnnamedType.setContentType(4);
                        } else {
                            typeCreateUnnamedType.setContentType(3);
                        }
                        processElementsInComplexType(typeCreateUnnamedType, arrayList, element.getName().getNamespaceURI(), typeSystemHolder, inst2XsdOptions);
                        processAttributesInComplexType(typeCreateUnnamedType, arrayList2);
                    } else {
                        XmlCursor xmlCursorNewCursor = xmlCursor.newCursor();
                        xmlCursorNewCursor.toParent();
                        if (arrayList2.size() > 0) {
                            typeCreateUnnamedType.setContentType(2);
                            typeCreateUnnamedType.setExtensionType(Type.createNamedType(processSimpleContentType(stringBuffer.toString(), inst2XsdOptions, xmlCursorNewCursor), 1));
                            processAttributesInComplexType(typeCreateUnnamedType, arrayList2);
                        } else {
                            typeCreateUnnamedType.setContentType(1);
                            typeCreateUnnamedType.setName(processSimpleContentType(stringBuffer.toString(), inst2XsdOptions, xmlCursorNewCursor));
                            if (XmlString.type.getName().equals(typeCreateUnnamedType.getName())) {
                                strCollapse = stringBuffer.toString();
                            }
                            typeCreateUnnamedType.addEnumerationValue(strCollapse, xmlCursorNewCursor);
                        }
                        xmlCursorNewCursor.dispose();
                    }
                    checkIfReferenceToGlobalTypeIsNeeded(element, typeSystemHolder, inst2XsdOptions);
                    return element;
                case 1:
                    throw new IllegalStateException();
                case 3:
                    arrayList.add(processElement(xmlCursor, stringBuffer2.toString(), inst2XsdOptions, typeSystemHolder));
                    stringBuffer2.delete(0, stringBuffer2.length());
                    break;
                case 5:
                    stringBuffer.append(xmlCursor.getChars());
                    break;
                case 6:
                    QName name = xmlCursor.getName();
                    QName qName = _xsiNil;
                    if (!qName.getNamespaceURI().equals(name.getNamespaceURI())) {
                        arrayList2.add(processAttribute(xmlCursor, inst2XsdOptions, element.getName().getNamespaceURI(), typeSystemHolder));
                    } else if (qName.equals(name)) {
                        element.setNillable(true);
                    }
                    break;
                case 7:
                case 9:
                    break;
                case 8:
                    stringBuffer2.append(xmlCursor.getTextValue());
                    break;
                default:
                    throw new IllegalStateException("Unknown TokenType.");
            }
        }
    }

    public void processElementsInComplexType(Type type, List list, String str, TypeSystemHolder typeSystemHolder, Inst2XsdOptions inst2XsdOptions) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        Element element = null;
        while (it.hasNext()) {
            Element element2 = (Element) it.next();
            if (element == null) {
                checkIfElementReferenceIsNeeded(element2, str, typeSystemHolder, inst2XsdOptions);
                type.addElement(element2);
                map.put(element2.getName(), element2);
            } else if (element.getName() == element2.getName()) {
                combineTypes(element.getType(), element2.getType(), inst2XsdOptions);
                combineElementComments(element, element2);
                element.setMinOccurs(0);
                element.setMaxOccurs(-1);
            } else if (((Element) map.get(element2.getName())) == null) {
                checkIfElementReferenceIsNeeded(element2, str, typeSystemHolder, inst2XsdOptions);
                type.addElement(element2);
                map.put(element2.getName(), element2);
            } else {
                combineTypes(element.getType(), element2.getType(), inst2XsdOptions);
                combineElementComments(element, element2);
                type.setTopParticleForComplexOrMixedContent(2);
            }
            element = element2;
        }
    }

    public QName processSimpleContentType(String str, Inst2XsdOptions inst2XsdOptions, final XmlCursor xmlCursor) {
        if (inst2XsdOptions.getSimpleContentTypes() == 2) {
            return XmlString.type.getName();
        }
        if (inst2XsdOptions.getSimpleContentTypes() != 1) {
            StringBuffer stringBuffer = new StringBuffer("Unknown value for Inst2XsdOptions.getSimpleContentTypes() :");
            stringBuffer.append(inst2XsdOptions.getSimpleContentTypes());
            throw new IllegalArgumentException(stringBuffer.toString());
        }
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                XsTypeConverter.lexByte(str);
                                return XmlByte.type.getName();
                            } catch (Exception unused) {
                                XsTypeConverter.lexShort(str);
                                return XmlShort.type.getName();
                            }
                        } catch (Exception unused2) {
                            XsTypeConverter.lexInteger(str);
                            return XmlInteger.type.getName();
                        }
                    } catch (Exception unused3) {
                        XsTypeConverter.lexInt(str);
                        return XmlInt.type.getName();
                    }
                } catch (Exception unused4) {
                    XsTypeConverter.lexFloat(str);
                    return XmlFloat.type.getName();
                }
            } catch (Exception unused5) {
                XsTypeConverter.lexLong(str);
                return XmlLong.type.getName();
            }
        } catch (Exception unused6) {
            SchemaType schemaType = XmlDate.type;
            JavaGDateHolderEx.validateLexical(str, schemaType, this._validationContext);
            if (this._validationContext.isValid()) {
                return schemaType.getName();
            }
            this._validationContext.resetToValid();
            SchemaType schemaType2 = XmlDateTime.type;
            JavaGDateHolderEx.validateLexical(str, schemaType2, this._validationContext);
            if (this._validationContext.isValid()) {
                return schemaType2.getName();
            }
            this._validationContext.resetToValid();
            SchemaType schemaType3 = XmlTime.type;
            JavaGDateHolderEx.validateLexical(str, schemaType3, this._validationContext);
            if (this._validationContext.isValid()) {
                return schemaType3.getName();
            }
            this._validationContext.resetToValid();
            SchemaType schemaType4 = XmlDuration.type;
            JavaGDurationHolderEx.validateLexical(str, schemaType4, this._validationContext);
            if (this._validationContext.isValid()) {
                return schemaType4.getName();
            }
            this._validationContext.resetToValid();
            if (str.startsWith("http://") || str.startsWith("www.")) {
                JavaUriHolder.validateLexical(str, this._validationContext);
                if (this._validationContext.isValid()) {
                    return XmlAnyURI.type.getName();
                }
                this._validationContext.resetToValid();
            }
            int iIndexOf = str.indexOf(58);
            if (iIndexOf >= 0 && iIndexOf == str.lastIndexOf(58) && iIndexOf + 1 < str.length()) {
                JavaQNameHolder.validateLexical(str, this._validationContext, new PrefixResolver() { // from class: org.apache.xmlbeans.impl.inst2xsd.RussianDollStrategy.1
                    @Override // org.apache.xmlbeans.impl.common.PrefixResolver
                    public String getNamespaceForPrefix(String str2) {
                        return xmlCursor.namespaceForPrefix(str2);
                    }
                });
                if (this._validationContext.isValid()) {
                    return XmlQName.type.getName();
                }
                this._validationContext.resetToValid();
            }
            return XmlString.type.getName();
        }
    }
}
