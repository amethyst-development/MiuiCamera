package org.apache.xmlbeans.impl.xb.xsdschema;

import A.C0542c0;
import A.M;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlQName;
import org.apache.xmlbeans.impl.xb.xsdschema.PatternDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.TotalDigitsDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.WhiteSpaceDocument;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public interface RestrictionType extends Annotated {
    public static final SchemaType type;

    /* JADX INFO: renamed from: org.apache.xmlbeans.impl.xb.xsdschema.RestrictionType$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$RestrictionType;

        public static /* synthetic */ Class class$(String str) throws Throwable {
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException e) {
                throw C0542c0.l(e);
            }
        }
    }

    public static final class Factory {
        private Factory() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static RestrictionType newInstance() {
            return (RestrictionType) XmlBeans.getContextTypeLoader().newInstance(RestrictionType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, RestrictionType.type, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static RestrictionType parse(String str) throws XmlException {
            return (RestrictionType) XmlBeans.getContextTypeLoader().parse(str, RestrictionType.type, (XmlOptions) null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static RestrictionType newInstance(XmlOptions xmlOptions) {
            return (RestrictionType) XmlBeans.getContextTypeLoader().newInstance(RestrictionType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, RestrictionType.type, xmlOptions);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static RestrictionType parse(String str, XmlOptions xmlOptions) throws XmlException {
            return (RestrictionType) XmlBeans.getContextTypeLoader().parse(str, RestrictionType.type, xmlOptions);
        }

        public static RestrictionType parse(File file) throws XmlException, IOException {
            return (RestrictionType) XmlBeans.getContextTypeLoader().parse(file, RestrictionType.type, (XmlOptions) null);
        }

        public static RestrictionType parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (RestrictionType) XmlBeans.getContextTypeLoader().parse(file, RestrictionType.type, xmlOptions);
        }

        public static RestrictionType parse(URL url) throws XmlException, IOException {
            return (RestrictionType) XmlBeans.getContextTypeLoader().parse(url, RestrictionType.type, (XmlOptions) null);
        }

        public static RestrictionType parse(URL url, XmlOptions xmlOptions) throws XmlException, IOException {
            return (RestrictionType) XmlBeans.getContextTypeLoader().parse(url, RestrictionType.type, xmlOptions);
        }

        public static RestrictionType parse(InputStream inputStream) throws XmlException, IOException {
            return (RestrictionType) XmlBeans.getContextTypeLoader().parse(inputStream, RestrictionType.type, (XmlOptions) null);
        }

        public static RestrictionType parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (RestrictionType) XmlBeans.getContextTypeLoader().parse(inputStream, RestrictionType.type, xmlOptions);
        }

        public static RestrictionType parse(Reader reader) throws XmlException, IOException {
            return (RestrictionType) XmlBeans.getContextTypeLoader().parse(reader, RestrictionType.type, (XmlOptions) null);
        }

        public static RestrictionType parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (RestrictionType) XmlBeans.getContextTypeLoader().parse(reader, RestrictionType.type, xmlOptions);
        }

        public static RestrictionType parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (RestrictionType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, RestrictionType.type, (XmlOptions) null);
        }

        public static RestrictionType parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (RestrictionType) XmlBeans.getContextTypeLoader().parse(xMLStreamReader, RestrictionType.type, xmlOptions);
        }

        public static RestrictionType parse(Node node) throws XmlException {
            return (RestrictionType) XmlBeans.getContextTypeLoader().parse(node, RestrictionType.type, (XmlOptions) null);
        }

        public static RestrictionType parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (RestrictionType) XmlBeans.getContextTypeLoader().parse(node, RestrictionType.type, xmlOptions);
        }

        public static RestrictionType parse(XMLInputStream xMLInputStream) throws XMLStreamException, XmlException {
            return (RestrictionType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, RestrictionType.type, (XmlOptions) null);
        }

        public static RestrictionType parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XMLStreamException, XmlException {
            return (RestrictionType) XmlBeans.getContextTypeLoader().parse(xMLInputStream, RestrictionType.type, xmlOptions);
        }
    }

    static {
        Class clsClass$ = AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$RestrictionType;
        if (clsClass$ == null) {
            clsClass$ = AnonymousClass1.class$("org.apache.xmlbeans.impl.xb.xsdschema.RestrictionType");
            AnonymousClass1.class$org$apache$xmlbeans$impl$xb$xsdschema$RestrictionType = clsClass$;
        }
        type = (SchemaType) M.i(clsClass$, "schemaorg_apache_xmlbeans.system.sXMLSCHEMA", "restrictiontype939ftype");
    }

    All addNewAll();

    Wildcard addNewAnyAttribute();

    Attribute addNewAttribute();

    AttributeGroupRef addNewAttributeGroup();

    ExplicitGroup addNewChoice();

    NoFixedFacet addNewEnumeration();

    NumFacet addNewFractionDigits();

    GroupRef addNewGroup();

    NumFacet addNewLength();

    Facet addNewMaxExclusive();

    Facet addNewMaxInclusive();

    NumFacet addNewMaxLength();

    Facet addNewMinExclusive();

    Facet addNewMinInclusive();

    NumFacet addNewMinLength();

    PatternDocument.Pattern addNewPattern();

    ExplicitGroup addNewSequence();

    LocalSimpleType addNewSimpleType();

    TotalDigitsDocument.TotalDigits addNewTotalDigits();

    WhiteSpaceDocument.WhiteSpace addNewWhiteSpace();

    All getAll();

    Wildcard getAnyAttribute();

    Attribute getAttributeArray(int i10);

    Attribute[] getAttributeArray();

    AttributeGroupRef getAttributeGroupArray(int i10);

    AttributeGroupRef[] getAttributeGroupArray();

    QName getBase();

    ExplicitGroup getChoice();

    NoFixedFacet getEnumerationArray(int i10);

    NoFixedFacet[] getEnumerationArray();

    NumFacet getFractionDigitsArray(int i10);

    NumFacet[] getFractionDigitsArray();

    GroupRef getGroup();

    NumFacet getLengthArray(int i10);

    NumFacet[] getLengthArray();

    Facet getMaxExclusiveArray(int i10);

    Facet[] getMaxExclusiveArray();

    Facet getMaxInclusiveArray(int i10);

    Facet[] getMaxInclusiveArray();

    NumFacet getMaxLengthArray(int i10);

    NumFacet[] getMaxLengthArray();

    Facet getMinExclusiveArray(int i10);

    Facet[] getMinExclusiveArray();

    Facet getMinInclusiveArray(int i10);

    Facet[] getMinInclusiveArray();

    NumFacet getMinLengthArray(int i10);

    NumFacet[] getMinLengthArray();

    PatternDocument.Pattern getPatternArray(int i10);

    PatternDocument.Pattern[] getPatternArray();

    ExplicitGroup getSequence();

    LocalSimpleType getSimpleType();

    TotalDigitsDocument.TotalDigits getTotalDigitsArray(int i10);

    TotalDigitsDocument.TotalDigits[] getTotalDigitsArray();

    WhiteSpaceDocument.WhiteSpace getWhiteSpaceArray(int i10);

    WhiteSpaceDocument.WhiteSpace[] getWhiteSpaceArray();

    Attribute insertNewAttribute(int i10);

    AttributeGroupRef insertNewAttributeGroup(int i10);

    NoFixedFacet insertNewEnumeration(int i10);

    NumFacet insertNewFractionDigits(int i10);

    NumFacet insertNewLength(int i10);

    Facet insertNewMaxExclusive(int i10);

    Facet insertNewMaxInclusive(int i10);

    NumFacet insertNewMaxLength(int i10);

    Facet insertNewMinExclusive(int i10);

    Facet insertNewMinInclusive(int i10);

    NumFacet insertNewMinLength(int i10);

    PatternDocument.Pattern insertNewPattern(int i10);

    TotalDigitsDocument.TotalDigits insertNewTotalDigits(int i10);

    WhiteSpaceDocument.WhiteSpace insertNewWhiteSpace(int i10);

    boolean isSetAll();

    boolean isSetAnyAttribute();

    boolean isSetChoice();

    boolean isSetGroup();

    boolean isSetSequence();

    boolean isSetSimpleType();

    void removeAttribute(int i10);

    void removeAttributeGroup(int i10);

    void removeEnumeration(int i10);

    void removeFractionDigits(int i10);

    void removeLength(int i10);

    void removeMaxExclusive(int i10);

    void removeMaxInclusive(int i10);

    void removeMaxLength(int i10);

    void removeMinExclusive(int i10);

    void removeMinInclusive(int i10);

    void removeMinLength(int i10);

    void removePattern(int i10);

    void removeTotalDigits(int i10);

    void removeWhiteSpace(int i10);

    void setAll(All all);

    void setAnyAttribute(Wildcard wildcard);

    void setAttributeArray(int i10, Attribute attribute);

    void setAttributeArray(Attribute[] attributeArr);

    void setAttributeGroupArray(int i10, AttributeGroupRef attributeGroupRef);

    void setAttributeGroupArray(AttributeGroupRef[] attributeGroupRefArr);

    void setBase(QName qName);

    void setChoice(ExplicitGroup explicitGroup);

    void setEnumerationArray(int i10, NoFixedFacet noFixedFacet);

    void setEnumerationArray(NoFixedFacet[] noFixedFacetArr);

    void setFractionDigitsArray(int i10, NumFacet numFacet);

    void setFractionDigitsArray(NumFacet[] numFacetArr);

    void setGroup(GroupRef groupRef);

    void setLengthArray(int i10, NumFacet numFacet);

    void setLengthArray(NumFacet[] numFacetArr);

    void setMaxExclusiveArray(int i10, Facet facet);

    void setMaxExclusiveArray(Facet[] facetArr);

    void setMaxInclusiveArray(int i10, Facet facet);

    void setMaxInclusiveArray(Facet[] facetArr);

    void setMaxLengthArray(int i10, NumFacet numFacet);

    void setMaxLengthArray(NumFacet[] numFacetArr);

    void setMinExclusiveArray(int i10, Facet facet);

    void setMinExclusiveArray(Facet[] facetArr);

    void setMinInclusiveArray(int i10, Facet facet);

    void setMinInclusiveArray(Facet[] facetArr);

    void setMinLengthArray(int i10, NumFacet numFacet);

    void setMinLengthArray(NumFacet[] numFacetArr);

    void setPatternArray(int i10, PatternDocument.Pattern pattern);

    void setPatternArray(PatternDocument.Pattern[] patternArr);

    void setSequence(ExplicitGroup explicitGroup);

    void setSimpleType(LocalSimpleType localSimpleType);

    void setTotalDigitsArray(int i10, TotalDigitsDocument.TotalDigits totalDigits);

    void setTotalDigitsArray(TotalDigitsDocument.TotalDigits[] totalDigitsArr);

    void setWhiteSpaceArray(int i10, WhiteSpaceDocument.WhiteSpace whiteSpace);

    void setWhiteSpaceArray(WhiteSpaceDocument.WhiteSpace[] whiteSpaceArr);

    int sizeOfAttributeArray();

    int sizeOfAttributeGroupArray();

    int sizeOfEnumerationArray();

    int sizeOfFractionDigitsArray();

    int sizeOfLengthArray();

    int sizeOfMaxExclusiveArray();

    int sizeOfMaxInclusiveArray();

    int sizeOfMaxLengthArray();

    int sizeOfMinExclusiveArray();

    int sizeOfMinInclusiveArray();

    int sizeOfMinLengthArray();

    int sizeOfPatternArray();

    int sizeOfTotalDigitsArray();

    int sizeOfWhiteSpaceArray();

    void unsetAll();

    void unsetAnyAttribute();

    void unsetChoice();

    void unsetGroup();

    void unsetSequence();

    void unsetSimpleType();

    XmlQName xgetBase();

    void xsetBase(XmlQName xmlQName);
}
