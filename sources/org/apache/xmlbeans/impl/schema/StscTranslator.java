package org.apache.xmlbeans.impl.schema;

import A.C0542c0;
import A.C0644w3;
import androidx.constraintlayout.core.a;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.xml.namespace.QName;
import org.apache.poi.openxml4j.opc.internal.PackagePropertiesPart;
import org.apache.xmlbeans.QNameSet;
import org.apache.xmlbeans.QNameSetBuilder;
import org.apache.xmlbeans.SchemaAttributeModel;
import org.apache.xmlbeans.SchemaBookmark;
import org.apache.xmlbeans.SchemaGlobalElement;
import org.apache.xmlbeans.SchemaIdentityConstraint;
import org.apache.xmlbeans.SchemaParticle;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.XmlNonNegativeInteger;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlPositiveInteger;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.common.XMLChar;
import org.apache.xmlbeans.impl.common.XPath;
import org.apache.xmlbeans.impl.regex.RegularExpression;
import org.apache.xmlbeans.impl.schema.StscImporter;
import org.apache.xmlbeans.impl.values.NamespaceContext;
import org.apache.xmlbeans.impl.values.XmlNonNegativeIntegerImpl;
import org.apache.xmlbeans.impl.values.XmlPositiveIntegerImpl;
import org.apache.xmlbeans.impl.values.XmlValueOutOfRangeException;
import org.apache.xmlbeans.impl.xb.xsdschema.Annotated;
import org.apache.xmlbeans.impl.xb.xsdschema.AnnotationDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.Attribute;
import org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroup;
import org.apache.xmlbeans.impl.xb.xsdschema.Element;
import org.apache.xmlbeans.impl.xb.xsdschema.FieldDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.FormChoice;
import org.apache.xmlbeans.impl.xb.xsdschema.Keybase;
import org.apache.xmlbeans.impl.xb.xsdschema.KeyrefDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.LocalElement;
import org.apache.xmlbeans.impl.xb.xsdschema.LocalSimpleType;
import org.apache.xmlbeans.impl.xb.xsdschema.NamedAttributeGroup;
import org.apache.xmlbeans.impl.xb.xsdschema.NamedGroup;
import org.apache.xmlbeans.impl.xb.xsdschema.RedefineDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.SchemaDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.SimpleType;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelAttribute;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelComplexType;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelElement;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelSimpleType;
import org.apache.xmlbeans.soap.SOAPArrayType;

/* JADX INFO: loaded from: classes7.dex */
public class StscTranslator {
    static final /* synthetic */ boolean $assertionsDisabled;
    private static final String FORM_QUALIFIED = "qualified";
    private static final QName WSDL_ARRAYTYPE_NAME;
    public static final RegularExpression XPATH_REGEXP;
    static /* synthetic */ Class class$org$apache$xmlbeans$SchemaBookmark;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$schema$StscTranslator;

    public static class RedefinitionHolder {
        private Map agRedefinitions;
        private Map ctRedefinitions;
        private Map mgRedefinitions;
        private String schemaLocation;
        private StscImporter.SchemaToProcess schemaRedefined;
        private Map stRedefinitions;

        public RedefinitionHolder(StscImporter.SchemaToProcess schemaToProcess, RedefineDocument.Redefine redefine) {
            Map map = Collections.EMPTY_MAP;
            this.stRedefinitions = map;
            this.ctRedefinitions = map;
            this.agRedefinitions = map;
            this.mgRedefinitions = map;
            this.schemaLocation = "";
            this.schemaRedefined = schemaToProcess;
            if (redefine != null) {
                StscState stscState = StscState.get();
                this.stRedefinitions = new HashMap();
                this.ctRedefinitions = new HashMap();
                this.agRedefinitions = new HashMap();
                this.mgRedefinitions = new HashMap();
                if (redefine.getSchemaLocation() != null) {
                    this.schemaLocation = redefine.getSchemaLocation();
                }
                TopLevelComplexType[] complexTypeArray = redefine.getComplexTypeArray();
                for (int i10 = 0; i10 < complexTypeArray.length; i10++) {
                    if (complexTypeArray[i10].getName() != null) {
                        if (this.ctRedefinitions.containsKey(complexTypeArray[i10].getName())) {
                            StringBuffer stringBuffer = new StringBuffer("Duplicate type redefinition: ");
                            stringBuffer.append(complexTypeArray[i10].getName());
                            stscState.error(stringBuffer.toString(), 49, (XmlObject) null);
                        } else {
                            this.ctRedefinitions.put(complexTypeArray[i10].getName(), complexTypeArray[i10]);
                        }
                    }
                }
                TopLevelSimpleType[] simpleTypeArray = redefine.getSimpleTypeArray();
                for (int i11 = 0; i11 < simpleTypeArray.length; i11++) {
                    if (simpleTypeArray[i11].getName() != null) {
                        if (this.stRedefinitions.containsKey(simpleTypeArray[i11].getName())) {
                            StringBuffer stringBuffer2 = new StringBuffer("Duplicate type redefinition: ");
                            stringBuffer2.append(simpleTypeArray[i11].getName());
                            stscState.error(stringBuffer2.toString(), 49, (XmlObject) null);
                        } else {
                            this.stRedefinitions.put(simpleTypeArray[i11].getName(), simpleTypeArray[i11]);
                        }
                    }
                }
                NamedGroup[] groupArray = redefine.getGroupArray();
                for (int i12 = 0; i12 < groupArray.length; i12++) {
                    if (groupArray[i12].getName() != null) {
                        if (this.mgRedefinitions.containsKey(groupArray[i12].getName())) {
                            StringBuffer stringBuffer3 = new StringBuffer("Duplicate type redefinition: ");
                            stringBuffer3.append(groupArray[i12].getName());
                            stscState.error(stringBuffer3.toString(), 49, (XmlObject) null);
                        } else {
                            this.mgRedefinitions.put(groupArray[i12].getName(), groupArray[i12]);
                        }
                    }
                }
                NamedAttributeGroup[] attributeGroupArray = redefine.getAttributeGroupArray();
                for (int i13 = 0; i13 < attributeGroupArray.length; i13++) {
                    if (attributeGroupArray[i13].getName() != null) {
                        if (this.agRedefinitions.containsKey(attributeGroupArray[i13].getName())) {
                            StringBuffer stringBuffer4 = new StringBuffer("Duplicate type redefinition: ");
                            stringBuffer4.append(attributeGroupArray[i13].getName());
                            stscState.error(stringBuffer4.toString(), 49, (XmlObject) null);
                        } else {
                            this.agRedefinitions.put(attributeGroupArray[i13].getName(), attributeGroupArray[i13]);
                        }
                    }
                }
            }
        }

        public void complainAboutMissingDefinitions() {
            if (this.stRedefinitions.isEmpty() && this.ctRedefinitions.isEmpty() && this.agRedefinitions.isEmpty() && this.mgRedefinitions.isEmpty()) {
                return;
            }
            StscState stscState = StscState.get();
            for (String str : this.stRedefinitions.keySet()) {
                StringBuffer stringBufferF = a.f("Redefined simple type ", str, " not found in ");
                stringBufferF.append(this.schemaLocation);
                stscState.error(stringBufferF.toString(), 60, (XmlObject) this.stRedefinitions.get(str));
            }
            for (String str2 : this.ctRedefinitions.keySet()) {
                StringBuffer stringBufferF2 = a.f("Redefined complex type ", str2, " not found in ");
                stringBufferF2.append(this.schemaLocation);
                stscState.error(stringBufferF2.toString(), 60, (XmlObject) this.ctRedefinitions.get(str2));
            }
            for (String str3 : this.agRedefinitions.keySet()) {
                StringBuffer stringBufferF3 = a.f("Redefined attribute group ", str3, " not found in ");
                stringBufferF3.append(this.schemaLocation);
                stscState.error(stringBufferF3.toString(), 60, (XmlObject) this.agRedefinitions.get(str3));
            }
            for (String str4 : this.mgRedefinitions.keySet()) {
                StringBuffer stringBufferF4 = a.f("Redefined model group ", str4, " not found in ");
                stringBufferF4.append(this.schemaLocation);
                stscState.error(stringBufferF4.toString(), 60, (XmlObject) this.mgRedefinitions.get(str4));
            }
        }

        public NamedAttributeGroup redefineAttributeGroup(String str) {
            if (str == null || !this.agRedefinitions.containsKey(str)) {
                return null;
            }
            return (NamedAttributeGroup) this.agRedefinitions.remove(str);
        }

        public TopLevelComplexType redefineComplexType(String str) {
            if (str == null || !this.ctRedefinitions.containsKey(str)) {
                return null;
            }
            return (TopLevelComplexType) this.ctRedefinitions.remove(str);
        }

        public NamedGroup redefineModelGroup(String str) {
            if (str == null || !this.mgRedefinitions.containsKey(str)) {
                return null;
            }
            return (NamedGroup) this.mgRedefinitions.remove(str);
        }

        public TopLevelSimpleType redefineSimpleType(String str) {
            if (str == null || !this.stRedefinitions.containsKey(str)) {
                return null;
            }
            return (TopLevelSimpleType) this.stRedefinitions.remove(str);
        }
    }

    public static class RedefinitionMaster {
        static final /* synthetic */ boolean $assertionsDisabled;
        private static final short ATTRIBUTE_GROUP = 4;
        private static final short COMPLEX_TYPE = 2;
        private static final RedefinitionHolder[] EMPTY_REDEFINTION_HOLDER_ARRAY;
        private static final short MODEL_GROUP = 3;
        private static final short SIMPLE_TYPE = 1;
        private Map agRedefinitions;
        private Map ctRedefinitions;
        private Map mgRedefinitions;
        private Map stRedefinitions;

        static {
            if (StscTranslator.class$org$apache$xmlbeans$impl$schema$StscTranslator == null) {
                StscTranslator.class$org$apache$xmlbeans$impl$schema$StscTranslator = StscTranslator.class$("org.apache.xmlbeans.impl.schema.StscTranslator");
            }
            $assertionsDisabled = true;
            EMPTY_REDEFINTION_HOLDER_ARRAY = new RedefinitionHolder[0];
        }

        public RedefinitionMaster(RedefinitionHolder[] redefinitionHolderArr) {
            Map map = Collections.EMPTY_MAP;
            this.stRedefinitions = map;
            this.ctRedefinitions = map;
            this.agRedefinitions = map;
            this.mgRedefinitions = map;
            if (redefinitionHolderArr.length > 0) {
                this.stRedefinitions = new HashMap();
                this.ctRedefinitions = new HashMap();
                this.agRedefinitions = new HashMap();
                this.mgRedefinitions = new HashMap();
                for (int i10 = 0; i10 < redefinitionHolderArr.length; i10++) {
                    RedefinitionHolder redefinitionHolder = redefinitionHolderArr[i10];
                    for (Object obj : redefinitionHolder.stRedefinitions.keySet()) {
                        List arrayList = (List) this.stRedefinitions.get(obj);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            this.stRedefinitions.put(obj, arrayList);
                        }
                        arrayList.add(redefinitionHolderArr[i10]);
                    }
                    for (Object obj2 : redefinitionHolder.ctRedefinitions.keySet()) {
                        List arrayList2 = (List) this.ctRedefinitions.get(obj2);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            this.ctRedefinitions.put(obj2, arrayList2);
                        }
                        arrayList2.add(redefinitionHolderArr[i10]);
                    }
                    for (Object obj3 : redefinitionHolder.agRedefinitions.keySet()) {
                        List arrayList3 = (List) this.agRedefinitions.get(obj3);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            this.agRedefinitions.put(obj3, arrayList3);
                        }
                        arrayList3.add(redefinitionHolderArr[i10]);
                    }
                    for (Object obj4 : redefinitionHolder.mgRedefinitions.keySet()) {
                        List arrayList4 = (List) this.mgRedefinitions.get(obj4);
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            this.mgRedefinitions.put(obj4, arrayList4);
                        }
                        arrayList4.add(redefinitionHolderArr[i10]);
                    }
                }
            }
        }

        private String componentNameFromCode(short s9) {
            return s9 != 1 ? s9 != 2 ? s9 != 3 ? s9 != 4 ? "" : "attribute group" : "model group" : "complex type" : "simple type";
        }

        private RedefinitionHolder[] doTopologicalSort(List list, StscImporter.SchemaToProcess schemaToProcess, String str, short s9) {
            RedefinitionHolder[] redefinitionHolderArr = new RedefinitionHolder[list.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                RedefinitionHolder redefinitionHolder = (RedefinitionHolder) list.get(i11);
                if (redefinitionHolder.schemaRedefined == schemaToProcess || redefinitionHolder.schemaRedefined.indirectIncludes(schemaToProcess)) {
                    redefinitionHolderArr[i10] = redefinitionHolder;
                    i10++;
                }
            }
            RedefinitionHolder[] redefinitionHolderArr2 = new RedefinitionHolder[i10];
            int[] iArr = new int[i10];
            int i12 = 0;
            while (i12 < i10 - 1) {
                RedefinitionHolder redefinitionHolder2 = redefinitionHolderArr[i12];
                int i13 = i12 + 1;
                for (int i14 = i13; i14 < i10; i14++) {
                    if (redefinitionHolder2.schemaRedefined.indirectIncludes(redefinitionHolderArr[i14].schemaRedefined)) {
                        iArr[i12] = iArr[i12] + 1;
                    }
                    if (redefinitionHolderArr[i14].schemaRedefined.indirectIncludes(redefinitionHolder2.schemaRedefined)) {
                        iArr[i14] = iArr[i14] + 1;
                    }
                }
                i12 = i13;
            }
            int i15 = 0;
            boolean z4 = false;
            while (true) {
                XmlObject xmlObjectLocationFromRedefinitionAndCode = null;
                if (i15 >= i10) {
                    for (int i16 = 1; i16 < i10; i16++) {
                        int i17 = i16 - 1;
                        while (i17 >= 0 && redefinitionHolderArr2[i17] == null) {
                            i17--;
                        }
                        if (!redefinitionHolderArr2[i16].schemaRedefined.indirectIncludes(redefinitionHolderArr2[i17].schemaRedefined)) {
                            StscState stscState = StscState.get();
                            StringBuffer stringBuffer = new StringBuffer("Detected multiple redefinitions of ");
                            C0644w3.m(stringBuffer, componentNameFromCode(s9), " \"", str, "\"; Files involved: ");
                            stringBuffer.append(redefinitionHolderArr2[i17].schemaRedefined.getSourceName());
                            stringBuffer.append(", ");
                            stringBuffer.append(redefinitionHolderArr2[i16].schemaRedefined.getSourceName());
                            stscState.error(stringBuffer.toString(), 49, locationFromRedefinitionAndCode(redefinitionHolderArr2[i16], str, s9));
                            if (s9 == 1) {
                                redefinitionHolderArr2[i16].redefineSimpleType(str);
                            } else if (s9 == 2) {
                                redefinitionHolderArr2[i16].redefineComplexType(str);
                            } else if (s9 == 3) {
                                redefinitionHolderArr2[i16].redefineModelGroup(str);
                            } else if (s9 == 4) {
                                redefinitionHolderArr2[i16].redefineAttributeGroup(str);
                            }
                            redefinitionHolderArr2[i16] = null;
                        }
                    }
                    return redefinitionHolderArr2;
                }
                int i18 = -1;
                for (int i19 = 0; i19 < i10; i19++) {
                    if (iArr[i19] == 0 && i18 < 0) {
                        i18 = i19;
                    }
                }
                if (i18 < 0) {
                    if (!z4) {
                        StringBuffer stringBuffer2 = new StringBuffer();
                        for (int i20 = 0; i20 < i10; i20++) {
                            RedefinitionHolder redefinitionHolder3 = redefinitionHolderArr[i20];
                            if (redefinitionHolder3 != null) {
                                stringBuffer2.append(redefinitionHolder3.schemaLocation);
                                stringBuffer2.append(", ");
                                if (xmlObjectLocationFromRedefinitionAndCode == null) {
                                    xmlObjectLocationFromRedefinitionAndCode = locationFromRedefinitionAndCode(redefinitionHolderArr[i20], str, s9);
                                }
                            }
                        }
                        StscState stscState2 = StscState.get();
                        StringBuffer stringBuffer3 = new StringBuffer("Detected circular redefinition of ");
                        C0644w3.m(stringBuffer3, componentNameFromCode(s9), " \"", str, "\"; Files involved: ");
                        stringBuffer3.append(stringBuffer2.toString());
                        stscState2.error(stringBuffer3.toString(), 60, xmlObjectLocationFromRedefinitionAndCode);
                        z4 = true;
                    }
                    int i21 = i10;
                    for (int i22 = 0; i22 < i10; i22++) {
                        int i23 = iArr[i22];
                        if (i23 > 0 && i23 < i21) {
                            i18 = i22;
                            i21 = i23;
                        }
                    }
                    iArr[i18] = iArr[i18] - 1;
                } else {
                    if (!$assertionsDisabled && redefinitionHolderArr[i18] == null) {
                        throw new AssertionError();
                    }
                    int i24 = i15 + 1;
                    redefinitionHolderArr2[i15] = redefinitionHolderArr[i18];
                    for (int i25 = 0; i25 < i10; i25++) {
                        RedefinitionHolder redefinitionHolder4 = redefinitionHolderArr[i25];
                        if (redefinitionHolder4 != null && redefinitionHolder4.schemaRedefined.indirectIncludes(redefinitionHolderArr[i18].schemaRedefined)) {
                            iArr[i25] = iArr[i25] - 1;
                        }
                    }
                    redefinitionHolderArr[i18] = null;
                    iArr[i18] = iArr[i18] - 1;
                    i15 = i24;
                }
            }
        }

        private XmlObject locationFromRedefinitionAndCode(RedefinitionHolder redefinitionHolder, String str, short s9) {
            if (s9 == 1) {
                return (XmlObject) redefinitionHolder.stRedefinitions.get(str);
            }
            if (s9 == 2) {
                return (XmlObject) redefinitionHolder.ctRedefinitions.get(str);
            }
            if (s9 == 3) {
                return (XmlObject) redefinitionHolder.mgRedefinitions.get(str);
            }
            if (s9 != 4) {
                return null;
            }
            return (XmlObject) redefinitionHolder.agRedefinitions.get(str);
        }

        public RedefinitionHolder[] getAttributeGroupRedefinitions(String str, StscImporter.SchemaToProcess schemaToProcess) {
            List list = (List) this.agRedefinitions.get(str);
            return list == null ? EMPTY_REDEFINTION_HOLDER_ARRAY : doTopologicalSort(list, schemaToProcess, str, (short) 4);
        }

        public RedefinitionHolder[] getComplexTypeRedefinitions(String str, StscImporter.SchemaToProcess schemaToProcess) {
            List list = (List) this.ctRedefinitions.get(str);
            return list == null ? EMPTY_REDEFINTION_HOLDER_ARRAY : doTopologicalSort(list, schemaToProcess, str, (short) 2);
        }

        public RedefinitionHolder[] getModelGroupRedefinitions(String str, StscImporter.SchemaToProcess schemaToProcess) {
            List list = (List) this.mgRedefinitions.get(str);
            return list == null ? EMPTY_REDEFINTION_HOLDER_ARRAY : doTopologicalSort(list, schemaToProcess, str, (short) 3);
        }

        public RedefinitionHolder[] getSimpleTypeRedefinitions(String str, StscImporter.SchemaToProcess schemaToProcess) {
            List list = (List) this.stRedefinitions.get(str);
            return list == null ? EMPTY_REDEFINTION_HOLDER_ARRAY : doTopologicalSort(list, schemaToProcess, str, (short) 1);
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$schema$StscTranslator == null) {
            class$org$apache$xmlbeans$impl$schema$StscTranslator = class$("org.apache.xmlbeans.impl.schema.StscTranslator");
        }
        $assertionsDisabled = true;
        WSDL_ARRAYTYPE_NAME = QNameHelper.forLNS(SoapEncSchemaTypeSystem.ARRAY_TYPE, "http://schemas.xmlsoap.org/wsdl/");
        XPATH_REGEXP = new RegularExpression("(\\.//)?((((child::)?((\\i\\c*:)?(\\i\\c*|\\*)))|\\.)/)*((((child::)?((\\i\\c*:)?(\\i\\c*|\\*)))|\\.)|((attribute::|@)((\\i\\c*:)?(\\i\\c*|\\*))))(\\|(\\.//)?((((child::)?((\\i\\c*:)?(\\i\\c*|\\*)))|\\.)/)*((((child::)?((\\i\\c*:)?(\\i\\c*|\\*)))|\\.)|((attribute::|@)((\\i\\c*:)?(\\i\\c*|\\*)))))*", "X");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r8v3, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r8v7, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    public static void addAllDefinitions(StscImporter.SchemaToProcess[] schemaToProcessArr) {
        boolean z4;
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (int i11 = 0; i11 < schemaToProcessArr.length; i11++) {
            List redefines = schemaToProcessArr[i11].getRedefines();
            if (redefines != null) {
                List redefineObjects = schemaToProcessArr[i11].getRedefineObjects();
                Iterator it = redefines.iterator();
                Iterator it2 = redefineObjects.iterator();
                while (it.hasNext()) {
                    if (!$assertionsDisabled && !it2.hasNext()) {
                        throw new AssertionError("The array of redefines and redefine objects have to have the same length");
                    }
                    arrayList.add(new RedefinitionHolder((StscImporter.SchemaToProcess) it.next(), (RedefineDocument.Redefine) it2.next()));
                }
            }
        }
        RedefinitionMaster redefinitionMaster = new RedefinitionMaster((RedefinitionHolder[]) arrayList.toArray(new RedefinitionHolder[arrayList.size()]));
        StscState stscState = StscState.get();
        int i12 = 0;
        while (i12 < schemaToProcessArr.length) {
            SchemaDocument.Schema schema = schemaToProcessArr[i12].getSchema();
            String chameleonNamespace = schemaToProcessArr[i12].getChameleonNamespace();
            if (schema.sizeOfNotationArray() > 0) {
                stscState.warning("Schema <notation> is not yet supported for this release.", 51, schema.getNotationArray(i10));
            }
            String targetNamespace = schema.getTargetNamespace();
            if (chameleonNamespace == null || targetNamespace != null) {
                chameleonNamespace = targetNamespace;
                z4 = i10;
            } else {
                z4 = 1;
            }
            if (chameleonNamespace == null) {
                chameleonNamespace = "";
            }
            if (chameleonNamespace.length() > 0 || !isEmptySchema(schema)) {
                stscState.registerContribution(chameleonNamespace, schema.documentProperties().getSourceName());
                stscState.addNewContainer(chameleonNamespace);
            }
            ArrayList arrayList2 = new ArrayList();
            TopLevelComplexType[] complexTypeArray = schema.getComplexTypeArray();
            for (int i13 = i10; i13 < complexTypeArray.length; i13++) {
                TopLevelComplexType topLevelComplexType = complexTypeArray[i13];
                for (RedefinitionHolder redefinitionHolder : redefinitionMaster.getComplexTypeRedefinitions(topLevelComplexType.getName(), schemaToProcessArr[i12])) {
                    if (redefinitionHolder != null) {
                        TopLevelComplexType topLevelComplexTypeRedefineComplexType = redefinitionHolder.redefineComplexType(topLevelComplexType.getName());
                        if (!$assertionsDisabled && topLevelComplexTypeRedefineComplexType == null) {
                            throw new AssertionError();
                        }
                        arrayList2.add(topLevelComplexType);
                        topLevelComplexType = topLevelComplexTypeRedefineComplexType;
                    }
                }
                SchemaTypeImpl schemaTypeImplTranslateGlobalComplexType = translateGlobalComplexType(topLevelComplexType, chameleonNamespace, z4, arrayList2.size() > 0);
                stscState.addGlobalType(schemaTypeImplTranslateGlobalComplexType, null);
                int size = arrayList2.size() - 1;
                while (size >= 0) {
                    SchemaTypeImpl schemaTypeImplTranslateGlobalComplexType2 = translateGlobalComplexType((TopLevelComplexType) arrayList2.remove(size), chameleonNamespace, z4, size > 0);
                    stscState.addGlobalType(schemaTypeImplTranslateGlobalComplexType2, schemaTypeImplTranslateGlobalComplexType);
                    size--;
                    schemaTypeImplTranslateGlobalComplexType = schemaTypeImplTranslateGlobalComplexType2;
                }
            }
            TopLevelSimpleType[] simpleTypeArray = schema.getSimpleTypeArray();
            for (int i14 = 0; i14 < simpleTypeArray.length; i14++) {
                TopLevelSimpleType topLevelSimpleType = simpleTypeArray[i14];
                for (RedefinitionHolder redefinitionHolder2 : redefinitionMaster.getSimpleTypeRedefinitions(topLevelSimpleType.getName(), schemaToProcessArr[i12])) {
                    if (redefinitionHolder2 != null) {
                        TopLevelSimpleType topLevelSimpleTypeRedefineSimpleType = redefinitionHolder2.redefineSimpleType(topLevelSimpleType.getName());
                        if (!$assertionsDisabled && topLevelSimpleTypeRedefineSimpleType == null) {
                            throw new AssertionError();
                        }
                        arrayList2.add(topLevelSimpleType);
                        topLevelSimpleType = topLevelSimpleTypeRedefineSimpleType;
                    }
                }
                SchemaTypeImpl schemaTypeImplTranslateGlobalSimpleType = translateGlobalSimpleType(topLevelSimpleType, chameleonNamespace, z4, arrayList2.size() > 0);
                stscState.addGlobalType(schemaTypeImplTranslateGlobalSimpleType, null);
                int size2 = arrayList2.size() - 1;
                while (size2 >= 0) {
                    SchemaTypeImpl schemaTypeImplTranslateGlobalSimpleType2 = translateGlobalSimpleType((TopLevelSimpleType) arrayList2.remove(size2), chameleonNamespace, z4, size2 > 0);
                    stscState.addGlobalType(schemaTypeImplTranslateGlobalSimpleType2, schemaTypeImplTranslateGlobalSimpleType);
                    size2--;
                    schemaTypeImplTranslateGlobalSimpleType = schemaTypeImplTranslateGlobalSimpleType2;
                }
            }
            for (TopLevelElement topLevelElement : schema.getElementArray()) {
                stscState.addDocumentType(translateDocumentType(topLevelElement, chameleonNamespace, z4), QNameHelper.forLNS(topLevelElement.getName(), chameleonNamespace));
            }
            for (TopLevelAttribute topLevelAttribute : schema.getAttributeArray()) {
                stscState.addAttributeType(translateAttributeType(topLevelAttribute, chameleonNamespace, z4), QNameHelper.forLNS(topLevelAttribute.getName(), chameleonNamespace));
            }
            NamedGroup[] groupArray = schema.getGroupArray();
            for (int i15 = 0; i15 < groupArray.length; i15++) {
                NamedGroup namedGroup = groupArray[i15];
                for (RedefinitionHolder redefinitionHolder3 : redefinitionMaster.getModelGroupRedefinitions(namedGroup.getName(), schemaToProcessArr[i12])) {
                    if (redefinitionHolder3 != null) {
                        NamedGroup namedGroupRedefineModelGroup = redefinitionHolder3.redefineModelGroup(namedGroup.getName());
                        if (!$assertionsDisabled && namedGroupRedefineModelGroup == null) {
                            throw new AssertionError();
                        }
                        arrayList2.add(namedGroup);
                        namedGroup = namedGroupRedefineModelGroup;
                    }
                }
                SchemaModelGroupImpl schemaModelGroupImplTranslateModelGroup = translateModelGroup(namedGroup, chameleonNamespace, z4, arrayList2.size() > 0);
                stscState.addModelGroup(schemaModelGroupImplTranslateModelGroup, null);
                int size3 = arrayList2.size() - 1;
                while (size3 >= 0) {
                    SchemaModelGroupImpl schemaModelGroupImplTranslateModelGroup2 = translateModelGroup((NamedGroup) arrayList2.remove(size3), chameleonNamespace, z4, size3 > 0);
                    stscState.addModelGroup(schemaModelGroupImplTranslateModelGroup2, schemaModelGroupImplTranslateModelGroup);
                    size3--;
                    schemaModelGroupImplTranslateModelGroup = schemaModelGroupImplTranslateModelGroup2;
                }
            }
            NamedAttributeGroup[] attributeGroupArray = schema.getAttributeGroupArray();
            for (int i16 = 0; i16 < attributeGroupArray.length; i16++) {
                NamedAttributeGroup namedAttributeGroup = attributeGroupArray[i16];
                for (RedefinitionHolder redefinitionHolder4 : redefinitionMaster.getAttributeGroupRedefinitions(namedAttributeGroup.getName(), schemaToProcessArr[i12])) {
                    if (redefinitionHolder4 != null) {
                        NamedAttributeGroup namedAttributeGroupRedefineAttributeGroup = redefinitionHolder4.redefineAttributeGroup(namedAttributeGroup.getName());
                        if (!$assertionsDisabled && namedAttributeGroupRedefineAttributeGroup == null) {
                            throw new AssertionError();
                        }
                        arrayList2.add(namedAttributeGroup);
                        namedAttributeGroup = namedAttributeGroupRedefineAttributeGroup;
                    }
                }
                SchemaAttributeGroupImpl schemaAttributeGroupImplTranslateAttributeGroup = translateAttributeGroup(namedAttributeGroup, chameleonNamespace, z4, arrayList2.size() > 0);
                stscState.addAttributeGroup(schemaAttributeGroupImplTranslateAttributeGroup, null);
                int size4 = arrayList2.size() - 1;
                while (size4 >= 0) {
                    SchemaAttributeGroupImpl schemaAttributeGroupImplTranslateAttributeGroup2 = translateAttributeGroup((NamedAttributeGroup) arrayList2.remove(size4), chameleonNamespace, z4, size4 > 0);
                    stscState.addAttributeGroup(schemaAttributeGroupImplTranslateAttributeGroup2, schemaAttributeGroupImplTranslateAttributeGroup);
                    size4--;
                    schemaAttributeGroupImplTranslateAttributeGroup = schemaAttributeGroupImplTranslateAttributeGroup2;
                }
            }
            for (AnnotationDocument.Annotation annotation : schema.getAnnotationArray()) {
                stscState.addAnnotation(SchemaAnnotationImpl.getAnnotation(stscState.getContainer(chameleonNamespace), schema, annotation), chameleonNamespace);
            }
            i12++;
            i10 = 0;
        }
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            ((RedefinitionHolder) arrayList.get(i17)).complainAboutMissingDefinitions();
        }
    }

    public static BigInteger buildBigInt(XmlAnySimpleType xmlAnySimpleType) {
        if (xmlAnySimpleType == null) {
            return null;
        }
        String stringValue = xmlAnySimpleType.getStringValue();
        try {
            BigInteger bigInteger = new BigInteger(stringValue);
            if (bigInteger.signum() >= 0) {
                return bigInteger;
            }
            StscState.get().error(XmlErrorCodes.INVALID_VALUE, new Object[]{stringValue, "nonNegativeInteger"}, xmlAnySimpleType);
            return null;
        } catch (NumberFormatException e) {
            StscState.get().error(XmlErrorCodes.INVALID_VALUE_DETAIL, new Object[]{stringValue, "nonNegativeInteger", e.getMessage()}, xmlAnySimpleType);
            return null;
        }
    }

    public static XmlNonNegativeInteger buildNnInteger(XmlAnySimpleType xmlAnySimpleType) {
        BigInteger bigIntegerBuildBigInt = buildBigInt(xmlAnySimpleType);
        try {
            XmlNonNegativeIntegerImpl xmlNonNegativeIntegerImpl = new XmlNonNegativeIntegerImpl();
            xmlNonNegativeIntegerImpl.set(bigIntegerBuildBigInt);
            xmlNonNegativeIntegerImpl.setImmutable();
            return xmlNonNegativeIntegerImpl;
        } catch (XmlValueOutOfRangeException unused) {
            StscState.get().error("Internal error processing number", 21, xmlAnySimpleType);
            return null;
        }
    }

    public static XmlPositiveInteger buildPosInteger(XmlAnySimpleType xmlAnySimpleType) {
        BigInteger bigIntegerBuildBigInt = buildBigInt(xmlAnySimpleType);
        try {
            XmlPositiveIntegerImpl xmlPositiveIntegerImpl = new XmlPositiveIntegerImpl();
            xmlPositiveIntegerImpl.set(bigIntegerBuildBigInt);
            xmlPositiveIntegerImpl.setImmutable();
            return xmlPositiveIntegerImpl;
        } catch (XmlValueOutOfRangeException unused) {
            StscState.get().error("Internal error processing number", 21, xmlAnySimpleType);
            return null;
        }
    }

    private static SchemaType checkRecursiveGroupReference(QName[] qNameArr, QName qName, SchemaTypeImpl schemaTypeImpl) {
        QName[] groupReferenceContext;
        if (qNameArr.length < 1) {
            return null;
        }
        while (schemaTypeImpl != null && schemaTypeImpl.getName() == null && !schemaTypeImpl.isDocumentType()) {
            if (qName.equals(schemaTypeImpl.getContainerField().getName()) && (groupReferenceContext = schemaTypeImpl.getGroupReferenceContext()) != null && groupReferenceContext.length == qNameArr.length) {
                for (int i10 = 0; i10 < qNameArr.length; i10++) {
                    QName qName2 = qNameArr[i10];
                    if (!(qName2 == null && groupReferenceContext[i10] == null) && (qName2 == null || !qName2.equals(groupReferenceContext[i10]))) {
                        break;
                    }
                }
                return schemaTypeImpl;
            }
            schemaTypeImpl = (SchemaTypeImpl) schemaTypeImpl.getOuterType();
        }
        return null;
    }

    private static boolean checkXPathSyntax(String str) {
        boolean zMatches;
        if (str == null) {
            return false;
        }
        String strRemoveWhitespace = removeWhitespace(str);
        RegularExpression regularExpression = XPATH_REGEXP;
        synchronized (regularExpression) {
            zMatches = regularExpression.matches(strRemoveWhitespace);
        }
        return zMatches;
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static void copyGlobalAttributeToLocalAttribute(SchemaGlobalAttributeImpl schemaGlobalAttributeImpl, SchemaLocalAttributeImpl schemaLocalAttributeImpl) {
        schemaLocalAttributeImpl.init(schemaGlobalAttributeImpl.getName(), schemaGlobalAttributeImpl.getTypeRef(), schemaGlobalAttributeImpl.getUse(), schemaGlobalAttributeImpl.getDefaultText(), schemaGlobalAttributeImpl.getParseObject(), schemaGlobalAttributeImpl._defaultValue, schemaGlobalAttributeImpl.isFixed(), schemaGlobalAttributeImpl.getWSDLArrayType(), schemaGlobalAttributeImpl.getAnnotation(), null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: org.apache.xmlbeans.SchemaGlobalElement */
    /* JADX WARN: Multi-variable type inference failed */
    public static void copyGlobalElementToLocalElement(SchemaGlobalElement schemaGlobalElement, SchemaLocalElementImpl schemaLocalElementImpl) {
        schemaLocalElementImpl.setNameAndTypeRef(schemaGlobalElement.getName(), schemaGlobalElement.getType().getRef());
        schemaLocalElementImpl.setNillable(schemaGlobalElement.isNillable());
        schemaLocalElementImpl.setDefault(schemaGlobalElement.getDefaultText(), schemaGlobalElement.isFixed(), ((SchemaGlobalElementImpl) schemaGlobalElement).getParseObject());
        schemaLocalElementImpl.setIdentityConstraints(((SchemaLocalElementImpl) schemaGlobalElement).getIdentityConstraintRefs());
        schemaLocalElementImpl.setBlock(schemaGlobalElement.blockExtension(), schemaGlobalElement.blockRestriction(), schemaGlobalElement.blockSubstitution());
        schemaLocalElementImpl.setAbstract(schemaGlobalElement.isAbstract());
        SchemaParticle schemaParticle = (SchemaParticle) schemaGlobalElement;
        schemaLocalElementImpl.setTransitionRules(schemaParticle.acceptedStartNames(), schemaParticle.isSkippable());
        schemaLocalElementImpl.setAnnotation(schemaGlobalElement.getAnnotation());
    }

    public static FormChoice findAttributeFormDefault(XmlObject xmlObject) {
        XmlCursor xmlCursorNewCursor = xmlObject.newCursor();
        while (xmlCursorNewCursor.getObject().schemaType() != SchemaDocument.Schema.type) {
            if (!xmlCursorNewCursor.toParent()) {
                return null;
            }
        }
        return ((SchemaDocument.Schema) xmlCursorNewCursor.getObject()).xgetAttributeFormDefault();
    }

    public static FormChoice findElementFormDefault(XmlObject xmlObject) {
        XmlCursor xmlCursorNewCursor = xmlObject.newCursor();
        while (xmlCursorNewCursor.getObject().schemaType() != SchemaDocument.Schema.type) {
            if (!xmlCursorNewCursor.toParent()) {
                return null;
            }
        }
        return ((SchemaDocument.Schema) xmlCursorNewCursor.getObject()).xgetElementFormDefault();
    }

    private static String findFilename(XmlObject xmlObject) {
        return StscState.get().sourceNameForUri(xmlObject.documentProperties().getSourceName());
    }

    private static Object getUserData(XmlObject xmlObject) throws Throwable {
        XmlCursor xmlCursorNewCursor = xmlObject.newCursor();
        Class clsClass$ = class$org$apache$xmlbeans$SchemaBookmark;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.xmlbeans.SchemaBookmark");
            class$org$apache$xmlbeans$SchemaBookmark = clsClass$;
        }
        XmlCursor.XmlBookmark bookmark = xmlCursorNewCursor.getBookmark(clsClass$);
        if (bookmark == null || !(bookmark instanceof SchemaBookmark)) {
            return null;
        }
        return ((SchemaBookmark) bookmark).getValue();
    }

    private static boolean isEmptySchema(SchemaDocument.Schema schema) {
        XmlCursor xmlCursorNewCursor = schema.newCursor();
        boolean z4 = !xmlCursorNewCursor.toFirstChild();
        xmlCursorNewCursor.dispose();
        return z4;
    }

    private static boolean isReservedTypeName(QName qName) {
        return BuiltinSchemaTypeSystem.get().findType(qName) != null;
    }

    private static String removeWhitespace(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (!XMLChar.isSpace(cCharAt)) {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    public static SchemaTypeImpl translateAnonymousSimpleType(SimpleType simpleType, String str, boolean z4, String str2, String str3, List list, SchemaType schemaType) {
        StscState stscState = StscState.get();
        SchemaTypeImpl schemaTypeImpl = new SchemaTypeImpl(stscState.getContainer(str));
        schemaTypeImpl.setSimpleType(true);
        schemaTypeImpl.setParseContext(simpleType, str, z4, str2, str3, false);
        schemaTypeImpl.setOuterSchemaTypeRef(schemaType.getRef());
        schemaTypeImpl.setAnnotation(SchemaAnnotationImpl.getAnnotation(stscState.getContainer(str), simpleType));
        schemaTypeImpl.setUserData(getUserData(simpleType));
        list.add(schemaTypeImpl);
        return schemaTypeImpl;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:103:0x0209 */
    public static SchemaLocalAttributeImpl translateAttribute(Attribute attribute, String str, String str2, boolean z4, List list, SchemaType schemaType, SchemaAttributeModel schemaAttributeModel, boolean z7) {
        SchemaLocalAttributeImpl schemaLocalAttributeImpl;
        QName qNameForLNS;
        SchemaTypeImpl schemaTypeImplFindGlobalType;
        LocalSimpleType localSimpleType;
        boolean z10;
        SchemaTypeImpl schemaTypeImpl;
        int iTranslateUseCode;
        boolean z11;
        String defaultText;
        String str3;
        boolean zEquals;
        SchemaType schemaType2;
        int i10;
        String str4;
        SOAPArrayType sOAPArrayType;
        boolean z12;
        boolean zIsFixed;
        StscState stscState = StscState.get();
        String name = attribute.getName();
        QName ref = attribute.getRef();
        if (ref != null && name != null) {
            if (name.equals(ref.getLocalPart()) && uriMatch(str, ref.getNamespaceURI())) {
                stscState.warning(XmlErrorCodes.SCHEMA_ATTR$REF_OR_NAME_HAS_BOTH, new Object[]{name}, attribute.xgetRef());
            } else {
                stscState.error(XmlErrorCodes.SCHEMA_ATTR$REF_OR_NAME_HAS_BOTH, new Object[]{name}, attribute.xgetRef());
            }
            name = null;
        }
        if (ref == null && name == null) {
            stscState.error(XmlErrorCodes.SCHEMA_ATTR$REF_OR_NAME_HAS_NEITHER, (Object[]) null, attribute);
            return null;
        }
        if (name != null && !XMLChar.isValidNCName(name)) {
            stscState.error(XmlErrorCodes.INVALID_VALUE, new Object[]{name, "name"}, attribute.xgetName());
        }
        if (z7) {
            schemaLocalAttributeImpl = new SchemaLocalAttributeImpl();
        } else {
            SchemaGlobalAttributeImpl schemaGlobalAttributeImpl = new SchemaGlobalAttributeImpl(StscState.get().getContainer(str));
            schemaGlobalAttributeImpl.setParseContext(attribute, str, z4);
            schemaLocalAttributeImpl = schemaGlobalAttributeImpl;
        }
        SchemaLocalAttributeImpl schemaLocalAttributeImpl2 = schemaLocalAttributeImpl;
        if (ref != null) {
            if (attribute.getType() != null) {
                stscState.error(XmlErrorCodes.SCHEMA_ATTR$REF_FEATURES, new Object[]{"type"}, attribute.xgetType());
            }
            if (attribute.getSimpleType() != null) {
                stscState.error(XmlErrorCodes.SCHEMA_ATTR$REF_FEATURES, new Object[]{"<simpleType>"}, attribute.getSimpleType());
            }
            if (attribute.getForm() != null) {
                stscState.error(XmlErrorCodes.SCHEMA_ATTR$REF_FEATURES, new Object[]{"form"}, attribute.xgetForm());
            }
            SchemaGlobalAttributeImpl schemaGlobalAttributeImplFindGlobalAttribute = stscState.findGlobalAttribute(ref, z4 ? str : null, str);
            if (schemaGlobalAttributeImplFindGlobalAttribute == null) {
                stscState.notFoundError(ref, 3, attribute.xgetRef(), true);
                return null;
            }
            iTranslateUseCode = schemaGlobalAttributeImplFindGlobalAttribute.getUse();
            SchemaType type = schemaGlobalAttributeImplFindGlobalAttribute.getType();
            defaultText = schemaGlobalAttributeImplFindGlobalAttribute.getDefaultText();
            if (defaultText != null) {
                zIsFixed = schemaGlobalAttributeImplFindGlobalAttribute.isFixed();
                if (zIsFixed) {
                    str3 = defaultText;
                }
                z10 = false;
                z11 = zIsFixed;
                qNameForLNS = ref;
                schemaType2 = type;
            } else {
                zIsFixed = false;
            }
            str3 = null;
            z10 = false;
            z11 = zIsFixed;
            qNameForLNS = ref;
            schemaType2 = type;
        } else {
            if (z7) {
                FormChoice formChoiceXgetForm = attribute.xgetForm();
                if (formChoiceXgetForm != null) {
                    zEquals = formChoiceXgetForm.getStringValue().equals(FORM_QUALIFIED);
                } else if (str2 != null) {
                    zEquals = str2.equals(FORM_QUALIFIED);
                } else {
                    FormChoice formChoiceFindAttributeFormDefault = findAttributeFormDefault(attribute);
                    zEquals = formChoiceFindAttributeFormDefault != null && formChoiceFindAttributeFormDefault.getStringValue().equals(FORM_QUALIFIED);
                }
                qNameForLNS = zEquals ? QNameHelper.forLNS(name, str) : QNameHelper.forLN(name);
            } else {
                qNameForLNS = QNameHelper.forLNS(name, str);
            }
            if (attribute.getType() != null) {
                schemaTypeImplFindGlobalType = stscState.findGlobalType(attribute.getType(), z4 ? str : null, str);
                if (schemaTypeImplFindGlobalType == null) {
                    stscState.notFoundError(attribute.getType(), 0, attribute.xgetType(), true);
                }
            } else {
                schemaTypeImplFindGlobalType = null;
            }
            if (qNameForLNS.getNamespaceURI().equals(PackagePropertiesPart.NAMESPACE_XSI_URI)) {
                stscState.error(XmlErrorCodes.NO_XSI, new Object[]{PackagePropertiesPart.NAMESPACE_XSI_URI}, attribute.xgetName());
            }
            if (qNameForLNS.getNamespaceURI().length() == 0 && qNameForLNS.getLocalPart().equals("xmlns")) {
                stscState.error(XmlErrorCodes.NO_XMLNS, (Object[]) null, attribute.xgetName());
            }
            LocalSimpleType simpleType = attribute.getSimpleType();
            if (schemaTypeImplFindGlobalType == null || simpleType == null) {
                localSimpleType = simpleType;
            } else {
                stscState.error(XmlErrorCodes.SCHEMA_ATTR$TYPE_ATTR_OR_NESTED_TYPE, (Object[]) null, simpleType);
                localSimpleType = null;
            }
            if (localSimpleType != null) {
                SchemaTypeImpl schemaTypeImpl2 = new SchemaTypeImpl(stscState.getContainer(str));
                schemaTypeImpl2.setContainerField(schemaLocalAttributeImpl2);
                schemaTypeImpl2.setOuterSchemaTypeRef(schemaType == null ? null : schemaType.getRef());
                list.add(schemaTypeImpl2);
                schemaTypeImpl2.setSimpleType(true);
                SchemaTypeImpl schemaTypeImpl3 = schemaTypeImpl2;
                LocalSimpleType localSimpleType2 = localSimpleType;
                z10 = false;
                schemaTypeImpl2.setParseContext(localSimpleType, str, z4, null, null, false);
                schemaTypeImpl3.setAnnotation(SchemaAnnotationImpl.getAnnotation(stscState.getContainer(str), localSimpleType2));
                schemaTypeImpl3.setUserData(getUserData(localSimpleType2));
                schemaTypeImpl = schemaTypeImpl3;
            } else {
                z10 = false;
                schemaTypeImpl = schemaTypeImplFindGlobalType;
            }
            SchemaType type2 = (schemaTypeImpl != null || schemaAttributeModel == null || schemaAttributeModel.getAttribute(qNameForLNS) == null) ? schemaTypeImpl : schemaAttributeModel.getAttribute(qNameForLNS).getType();
            iTranslateUseCode = 2;
            z11 = z10;
            defaultText = null;
            str3 = null;
            schemaType2 = type2;
        }
        if (schemaType2 == null) {
            schemaType2 = BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
        }
        boolean zIsSimpleType = schemaType2.isSimpleType();
        SchemaType schemaType3 = schemaType2;
        if (!zIsSimpleType) {
            stscState.error("Attributes must have a simple type (not complex).", 46, attribute);
            schemaType3 = BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
        }
        if (!attribute.isSetUse() || (iTranslateUseCode = translateUseCode(attribute.xgetUse())) == 2 || z11) {
            String str5 = defaultText;
            i10 = iTranslateUseCode;
            str4 = str5;
        } else {
            i10 = iTranslateUseCode;
            str4 = null;
        }
        if (attribute.isSetDefault() || attribute.isSetFixed()) {
            if (z11 && !attribute.isSetFixed()) {
                stscState.error("A use of a fixed attribute definition must also be fixed", 9, attribute.xgetFixed());
            }
            boolean zIsSetFixed = attribute.isSetFixed();
            if (attribute.isSetDefault() && zIsSetFixed) {
                stscState.error(XmlErrorCodes.SCHEMA_ATTR$DEFAULT_OR_FIXED, (Object[]) null, attribute.xgetFixed());
                zIsSetFixed = z10;
            }
            Object fixed = zIsSetFixed ? attribute.getFixed() : attribute.getDefault();
            if (str3 == null || str3.equals(fixed)) {
                sOAPArrayType = null;
                str3 = fixed;
            } else {
                sOAPArrayType = null;
                stscState.error(XmlErrorCodes.SCHEMA_ATTR$FIXED_NOT_MATCH, (Object[]) null, attribute.xgetFixed());
            }
            z12 = zIsSetFixed;
        } else {
            str3 = str4;
            z12 = z11;
            sOAPArrayType = null;
        }
        if (!z7) {
            ((SchemaGlobalAttributeImpl) schemaLocalAttributeImpl2).setFilename(findFilename(attribute));
        }
        XmlCursor xmlCursorNewCursor = attribute.newCursor();
        String attributeText = xmlCursorNewCursor.getAttributeText(WSDL_ARRAYTYPE_NAME);
        xmlCursorNewCursor.dispose();
        if (attributeText != null) {
            try {
                sOAPArrayType = new SOAPArrayType(attributeText, new NamespaceContext(attribute));
            } catch (XmlValueOutOfRangeException unused) {
                stscState.error(XmlErrorCodes.SOAPARRAY, new Object[]{attributeText}, attribute);
            }
        }
        schemaLocalAttributeImpl2.init(qNameForLNS, schemaType3.getRef(), i10, str3, attribute, null, z12, sOAPArrayType, SchemaAnnotationImpl.getAnnotation(stscState.getContainer(str), attribute), getUserData(attribute));
        return schemaLocalAttributeImpl2;
    }

    public static SchemaAttributeGroupImpl translateAttributeGroup(AttributeGroup attributeGroup, String str, boolean z4, boolean z7) {
        String name = attributeGroup.getName();
        if (name == null) {
            StscState.get().error(XmlErrorCodes.MISSING_NAME, new Object[]{"attribute group"}, attributeGroup);
            return null;
        }
        SchemaContainer container = StscState.get().getContainer(str);
        SchemaAttributeGroupImpl schemaAttributeGroupImpl = new SchemaAttributeGroupImpl(container);
        SchemaAnnotationImpl annotation = SchemaAnnotationImpl.getAnnotation(container, attributeGroup);
        FormChoice formChoiceFindAttributeFormDefault = findAttributeFormDefault(attributeGroup);
        schemaAttributeGroupImpl.init(QNameHelper.forLNS(name, str), str, z4, formChoiceFindAttributeFormDefault == null ? null : formChoiceFindAttributeFormDefault.getStringValue(), z7, attributeGroup, annotation, getUserData(attributeGroup));
        schemaAttributeGroupImpl.setFilename(findFilename(attributeGroup));
        return schemaAttributeGroupImpl;
    }

    private static SchemaTypeImpl translateAttributeType(TopLevelAttribute topLevelAttribute, String str, boolean z4) {
        SchemaTypeImpl schemaTypeImpl = new SchemaTypeImpl(StscState.get().getContainer(str));
        schemaTypeImpl.setAttributeType(true);
        schemaTypeImpl.setParseContext(topLevelAttribute, str, z4, null, null, false);
        schemaTypeImpl.setFilename(findFilename(topLevelAttribute));
        return schemaTypeImpl;
    }

    private static SchemaTypeImpl translateDocumentType(TopLevelElement topLevelElement, String str, boolean z4) {
        SchemaTypeImpl schemaTypeImpl = new SchemaTypeImpl(StscState.get().getContainer(str));
        schemaTypeImpl.setDocumentType(true);
        schemaTypeImpl.setParseContext(topLevelElement, str, z4, null, null, false);
        schemaTypeImpl.setFilename(findFilename(topLevelElement));
        return schemaTypeImpl;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:135:0x0291 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:150:0x0319 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:159:0x0330 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:225:0x03f9 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:228:0x0418 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:231:0x0436 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02c0 A[PHI: r1
      0x02c0: PHI (r1v11 org.apache.xmlbeans.SchemaType) = (r1v10 org.apache.xmlbeans.SchemaType), (r1v37 org.apache.xmlbeans.SchemaType) binds: [B:135:0x0291, B:143:0x02be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03c6  */
    /* JADX WARN: Type inference failed for: r4v10, types: [int] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [int] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v8, types: [int] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SchemaLocalElementImpl translateElement(Element element, String str, boolean z4, String str2, String str3, List list, SchemaType schemaType) {
        SchemaTypeImpl schemaTypeImpl;
        QName qNameForLNS;
        boolean z7;
        boolean zContains;
        SchemaLocalElementImpl schemaLocalElementImpl;
        SchemaType schemaTypeCheckRecursiveGroupReference;
        boolean z10;
        Annotated annotated;
        Object obj;
        Object obj2;
        boolean z11;
        Object obj3;
        SchemaType type;
        SOAPArrayType sOAPArrayType;
        boolean z12;
        boolean zContains2;
        boolean zContains3;
        boolean zEquals;
        StscState stscState = StscState.get();
        if (element.isSetSubstitutionGroup()) {
            SchemaTypeImpl schemaTypeImplFindDocumentType = stscState.findDocumentType(element.getSubstitutionGroup(), ((SchemaTypeImpl) schemaType).getChameleonNamespace(), str);
            if (schemaTypeImplFindDocumentType != null) {
                StscResolver.resolveType(schemaTypeImplFindDocumentType);
            }
            schemaTypeImpl = schemaTypeImplFindDocumentType;
        } else {
            schemaTypeImpl = null;
        }
        String name = element.getName();
        QName ref = element.getRef();
        if (ref != null && name != null) {
            stscState.error(XmlErrorCodes.SCHEMA_ELEM$REF_OR_NAME_HAS_BOTH, new Object[]{name}, element.xgetRef());
            name = null;
        }
        if (ref == null && name == null) {
            stscState.error(XmlErrorCodes.SCHEMA_ELEM$REF_OR_NAME_HAS_NEITHER, (Object[]) null, element);
            return null;
        }
        if (name != null && !XMLChar.isValidNCName(name)) {
            stscState.error(XmlErrorCodes.INVALID_VALUE, new Object[]{name, "name"}, element.xgetName());
        }
        if (ref != null) {
            if (element.getType() != null) {
                stscState.error(XmlErrorCodes.SCHEMA_ELEM$REF_FEATURES, new Object[]{"type"}, element.xgetType());
            }
            if (element.getSimpleType() != null) {
                stscState.error(XmlErrorCodes.SCHEMA_ELEM$REF_FEATURES, new Object[]{"<simpleType>"}, element.getSimpleType());
            }
            if (element.getComplexType() != null) {
                stscState.error(XmlErrorCodes.SCHEMA_ELEM$REF_FEATURES, new Object[]{"<complexType>"}, element.getComplexType());
            }
            if (element.getForm() != null) {
                stscState.error(XmlErrorCodes.SCHEMA_ELEM$REF_FEATURES, new Object[]{"form"}, element.xgetForm());
            }
            if (element.sizeOfKeyArray() > 0) {
                stscState.warning(XmlErrorCodes.SCHEMA_ELEM$REF_FEATURES, new Object[]{"<key>"}, element);
            }
            if (element.sizeOfKeyrefArray() > 0) {
                stscState.warning(XmlErrorCodes.SCHEMA_ELEM$REF_FEATURES, new Object[]{"<keyref>"}, element);
            }
            if (element.sizeOfUniqueArray() > 0) {
                stscState.warning(XmlErrorCodes.SCHEMA_ELEM$REF_FEATURES, new Object[]{"<unique>"}, element);
            }
            if (element.isSetDefault()) {
                stscState.warning(XmlErrorCodes.SCHEMA_ELEM$REF_FEATURES, new Object[]{"default"}, element.xgetDefault());
            }
            if (element.isSetFixed()) {
                stscState.warning(XmlErrorCodes.SCHEMA_ELEM$REF_FEATURES, new Object[]{"fixed"}, element.xgetFixed());
            }
            if (element.isSetBlock()) {
                stscState.warning(XmlErrorCodes.SCHEMA_ELEM$REF_FEATURES, new Object[]{"block"}, element.xgetBlock());
            }
            if (element.isSetNillable()) {
                stscState.warning(XmlErrorCodes.SCHEMA_ELEM$REF_FEATURES, new Object[]{"nillable"}, element.xgetNillable());
            }
            if (!$assertionsDisabled && !(element instanceof LocalElement)) {
                throw new AssertionError();
            }
            SchemaGlobalElementImpl schemaGlobalElementImplFindGlobalElement = stscState.findGlobalElement(ref, z4 ? str : null, str);
            if (schemaGlobalElementImplFindGlobalElement == null) {
                stscState.notFoundError(ref, 1, element.xgetRef(), true);
                return null;
            }
            SchemaLocalElementImpl schemaLocalElementImpl2 = new SchemaLocalElementImpl();
            schemaLocalElementImpl2.setParticleType(4);
            schemaLocalElementImpl2.setUserData(getUserData(element));
            copyGlobalElementToLocalElement(schemaGlobalElementImplFindGlobalElement, schemaLocalElementImpl2);
            return schemaLocalElementImpl2;
        }
        if (element instanceof LocalElement) {
            SchemaLocalElementImpl schemaLocalElementImpl3 = new SchemaLocalElementImpl();
            FormChoice formChoiceXgetForm = element.xgetForm();
            if (formChoiceXgetForm != null) {
                zEquals = formChoiceXgetForm.getStringValue().equals(FORM_QUALIFIED);
            } else if (str2 != null) {
                zEquals = str2.equals(FORM_QUALIFIED);
            } else {
                FormChoice formChoiceFindElementFormDefault = findElementFormDefault(element);
                zEquals = formChoiceFindElementFormDefault != null && formChoiceFindElementFormDefault.getStringValue().equals(FORM_QUALIFIED);
            }
            if (zEquals) {
                qNameForLNS = QNameHelper.forLNS(name, str);
                schemaLocalElementImpl = schemaLocalElementImpl3;
            } else {
                qNameForLNS = QNameHelper.forLN(name);
                schemaLocalElementImpl = schemaLocalElementImpl3;
            }
        } else {
            SchemaGlobalElementImpl schemaGlobalElementImpl = new SchemaGlobalElementImpl(stscState.getContainer(str));
            if (schemaTypeImpl != null) {
                SchemaGlobalElementImpl schemaGlobalElementImplFindGlobalElement2 = stscState.findGlobalElement(element.getSubstitutionGroup(), z4 ? str : null, str);
                if (schemaGlobalElementImplFindGlobalElement2 != null) {
                    schemaGlobalElementImpl.setSubstitutionGroup(schemaGlobalElementImplFindGlobalElement2.getRef());
                }
            }
            qNameForLNS = QNameHelper.forLNS(name, str);
            QName[] substitutionGroupMembers = ((SchemaTypeImpl) schemaType).getSubstitutionGroupMembers();
            QNameSetBuilder qNameSetBuilder = new QNameSetBuilder();
            qNameSetBuilder.add(qNameForLNS);
            for (int i10 = 0; i10 < substitutionGroupMembers.length; i10++) {
                schemaGlobalElementImpl.addSubstitutionGroupMember(substitutionGroupMembers[i10]);
                qNameSetBuilder.add(substitutionGroupMembers[i10]);
            }
            schemaGlobalElementImpl.setTransitionRules(QNameSet.forSpecification(qNameSetBuilder), false);
            schemaGlobalElementImpl.setTransitionNotes(QNameSet.EMPTY, true);
            Object obj4 = element.getFinal();
            if (obj4 == null) {
                z7 = false;
                zContains = false;
                schemaGlobalElementImpl.setFinal(zContains, z7);
                schemaGlobalElementImpl.setAbstract(element.getAbstract());
                schemaGlobalElementImpl.setFilename(findFilename(element));
                schemaGlobalElementImpl.setParseContext(element, str, z4);
                schemaLocalElementImpl = schemaGlobalElementImpl;
            } else {
                if ((obj4 instanceof String) && obj4.equals("#all")) {
                    z7 = true;
                    zContains = true;
                } else if (obj4 instanceof List) {
                    List list2 = (List) obj4;
                    zContains = list2.contains("extension");
                    z7 = list2.contains("restriction");
                }
                schemaGlobalElementImpl.setFinal(zContains, z7);
                schemaGlobalElementImpl.setAbstract(element.getAbstract());
                schemaGlobalElementImpl.setFilename(findFilename(element));
                schemaGlobalElementImpl.setParseContext(element, str, z4);
                schemaLocalElementImpl = schemaGlobalElementImpl;
            }
        }
        QName qName = qNameForLNS;
        SchemaLocalElementImpl schemaLocalElementImpl4 = schemaLocalElementImpl;
        schemaLocalElementImpl4.setAnnotation(SchemaAnnotationImpl.getAnnotation(stscState.getContainer(str), element));
        schemaLocalElementImpl4.setUserData(getUserData(element));
        if (element.getType() != null) {
            SchemaTypeImpl schemaTypeImplFindGlobalType = stscState.findGlobalType(element.getType(), z4 ? str : null, str);
            schemaTypeCheckRecursiveGroupReference = schemaTypeImplFindGlobalType;
            if (schemaTypeImplFindGlobalType == null) {
                stscState.notFoundError(element.getType(), 0, element.xgetType(), true);
                schemaTypeCheckRecursiveGroupReference = schemaTypeImplFindGlobalType;
            }
        } else {
            schemaTypeCheckRecursiveGroupReference = null;
        }
        Annotated complexType = element.getComplexType();
        if (complexType == null) {
            complexType = element.getSimpleType();
            z10 = true;
        } else {
            z10 = false;
        }
        if (schemaTypeCheckRecursiveGroupReference == null || complexType == null) {
            annotated = complexType;
        } else {
            stscState.error(XmlErrorCodes.SCHEMA_ELEM$TYPE_ATTR_OR_NESTED_TYPE, (Object[]) null, complexType);
            annotated = null;
        }
        if (annotated != null) {
            Object[] currentProcessing = stscState.getCurrentProcessing();
            int length = currentProcessing.length;
            QName[] qNameArr = new QName[length];
            int i11 = 0;
            while (i11 < length) {
                int i12 = length;
                Object obj5 = currentProcessing[i11];
                Object[] objArr = currentProcessing;
                if (obj5 instanceof SchemaModelGroupImpl) {
                    qNameArr[i11] = ((SchemaModelGroupImpl) obj5).getName();
                }
                i11++;
                length = i12;
                currentProcessing = objArr;
            }
            schemaTypeCheckRecursiveGroupReference = checkRecursiveGroupReference(qNameArr, qName, (SchemaTypeImpl) schemaType);
            if (schemaTypeCheckRecursiveGroupReference != null) {
                obj = "extension";
                obj2 = "restriction";
                z11 = false;
                obj3 = "#all";
                type = schemaTypeCheckRecursiveGroupReference;
            } else {
                SchemaTypeImpl schemaTypeImpl2 = new SchemaTypeImpl(stscState.getContainer(str));
                schemaTypeImpl2.setContainerField(schemaLocalElementImpl4);
                schemaTypeImpl2.setOuterSchemaTypeRef(schemaType == null ? null : schemaType.getRef());
                schemaTypeImpl2.setGroupReferenceContext(qNameArr);
                list.add(schemaTypeImpl2);
                schemaTypeImpl2.setSimpleType(z10);
                z11 = false;
                obj2 = "restriction";
                obj3 = "#all";
                obj = "extension";
                schemaTypeImpl2.setParseContext(annotated, str, z4, str2, str3, false);
                schemaTypeImpl2.setAnnotation(SchemaAnnotationImpl.getAnnotation(stscState.getContainer(str), annotated));
                schemaTypeImpl2.setUserData(getUserData(annotated));
                type = schemaTypeImpl2;
            }
        }
        if (type == null && schemaTypeImpl != null) {
            SchemaGlobalElementImpl schemaGlobalElementImplFindGlobalElement3 = stscState.findGlobalElement(element.getSubstitutionGroup(), z4 ? str : null, str);
            if (schemaGlobalElementImplFindGlobalElement3 != null) {
                type = schemaGlobalElementImplFindGlobalElement3.getType();
            }
        }
        if (type == null) {
            type = BuiltinSchemaTypeSystem.ST_ANY_TYPE;
        }
        XmlCursor xmlCursorNewCursor = element.newCursor();
        String attributeText = xmlCursorNewCursor.getAttributeText(WSDL_ARRAYTYPE_NAME);
        xmlCursorNewCursor.dispose();
        if (attributeText != null) {
            try {
                sOAPArrayType = new SOAPArrayType(attributeText, new NamespaceContext(element));
            } catch (XmlValueOutOfRangeException unused) {
                stscState.error(XmlErrorCodes.SOAPARRAY, new Object[]{attributeText}, element);
                sOAPArrayType = null;
            }
        } else {
            sOAPArrayType = null;
        }
        schemaLocalElementImpl4.setWsdlArrayType(sOAPArrayType);
        boolean zIsSetFixed = element.isSetFixed();
        if (element.isSetDefault() && zIsSetFixed) {
            stscState.error(XmlErrorCodes.SCHEMA_ELEM$DEFAULT_OR_FIXED, (Object[]) null, element.xgetFixed());
            zIsSetFixed = z11;
        }
        schemaLocalElementImpl4.setParticleType(4);
        schemaLocalElementImpl4.setNameAndTypeRef(qName, type.getRef());
        schemaLocalElementImpl4.setNillable(element.getNillable());
        schemaLocalElementImpl4.setDefault(zIsSetFixed ? element.getFixed() : element.getDefault(), zIsSetFixed, element);
        Object block = element.getBlock();
        if (block == null) {
            z12 = z11;
            zContains2 = z12;
            zContains3 = zContains2;
        } else if ((block instanceof String) && block.equals(obj3)) {
            z12 = true;
            zContains2 = true;
            zContains3 = true;
        } else if (block instanceof List) {
            List list3 = (List) block;
            zContains3 = list3.contains(obj);
            zContains2 = list3.contains(obj2);
            z12 = list3.contains("substitution") ? true : z11;
        }
        schemaLocalElementImpl4.setBlock(zContains3, zContains2, z12);
        int iSizeOfUniqueArray = element.sizeOfUniqueArray() + element.sizeOfKeyrefArray() + element.sizeOfKeyArray();
        SchemaIdentityConstraintImpl[] schemaIdentityConstraintImplArr = new SchemaIdentityConstraintImpl[iSizeOfUniqueArray];
        Keybase[] keyArray = element.getKeyArray();
        boolean z13 = z11;
        boolean z14 = z13;
        boolean z15 = z14;
        ?? r42 = z13;
        ?? r52 = z14;
        while (r42 < keyArray.length) {
            SchemaIdentityConstraintImpl schemaIdentityConstraintImplTranslateIdentityConstraint = translateIdentityConstraint(keyArray[r42], str, z4);
            schemaIdentityConstraintImplArr[r52] = schemaIdentityConstraintImplTranslateIdentityConstraint;
            if (schemaIdentityConstraintImplTranslateIdentityConstraint != null) {
                schemaIdentityConstraintImplTranslateIdentityConstraint.setConstraintCategory(1);
            } else {
                z15 = true;
            }
            r42++;
            r52++;
            z15 = z15;
        }
        Keybase[] uniqueArray = element.getUniqueArray();
        ?? r43 = z11;
        ?? r53 = r52;
        boolean z16 = z15;
        while (r43 < uniqueArray.length) {
            SchemaIdentityConstraintImpl schemaIdentityConstraintImplTranslateIdentityConstraint2 = translateIdentityConstraint(uniqueArray[r43], str, z4);
            schemaIdentityConstraintImplArr[r53] = schemaIdentityConstraintImplTranslateIdentityConstraint2;
            if (schemaIdentityConstraintImplTranslateIdentityConstraint2 != null) {
                schemaIdentityConstraintImplTranslateIdentityConstraint2.setConstraintCategory(3);
            } else {
                z16 = true;
            }
            r43++;
            r53++;
            z16 = z16;
        }
        KeyrefDocument.Keyref[] keyrefArray = element.getKeyrefArray();
        ?? r44 = z11;
        ?? r54 = r53;
        boolean z17 = z16;
        while (r44 < keyrefArray.length) {
            SchemaIdentityConstraintImpl schemaIdentityConstraintImplTranslateIdentityConstraint3 = translateIdentityConstraint(keyrefArray[r44], str, z4);
            schemaIdentityConstraintImplArr[r54] = schemaIdentityConstraintImplTranslateIdentityConstraint3;
            if (schemaIdentityConstraintImplTranslateIdentityConstraint3 != null) {
                schemaIdentityConstraintImplTranslateIdentityConstraint3.setConstraintCategory(2);
            } else {
                z17 = true;
            }
            r44++;
            r54++;
            z17 = z17;
        }
        if (!z17) {
            SchemaIdentityConstraint.Ref[] refArr = new SchemaIdentityConstraint.Ref[iSizeOfUniqueArray];
            for (int i13 = z11; i13 < iSizeOfUniqueArray; i13++) {
                refArr[i13] = schemaIdentityConstraintImplArr[i13].getRef();
            }
            schemaLocalElementImpl4.setIdentityConstraints(refArr);
        }
        return schemaLocalElementImpl4;
    }

    private static SchemaTypeImpl translateGlobalComplexType(TopLevelComplexType topLevelComplexType, String str, boolean z4, boolean z7) {
        StscState stscState = StscState.get();
        String name = topLevelComplexType.getName();
        if (name == null) {
            stscState.error(XmlErrorCodes.MISSING_NAME, new Object[]{"global type"}, topLevelComplexType);
            return null;
        }
        if (!XMLChar.isValidNCName(name)) {
            stscState.error(XmlErrorCodes.INVALID_VALUE, new Object[]{name, "name"}, topLevelComplexType.xgetName());
        }
        QName qNameForLNS = QNameHelper.forLNS(name, str);
        if (isReservedTypeName(qNameForLNS)) {
            stscState.warning(XmlErrorCodes.RESERVED_TYPE_NAME, new Object[]{QNameHelper.pretty(qNameForLNS)}, topLevelComplexType);
            return null;
        }
        SchemaTypeImpl schemaTypeImpl = new SchemaTypeImpl(stscState.getContainer(str));
        schemaTypeImpl.setParseContext(topLevelComplexType, str, z4, null, null, z7);
        schemaTypeImpl.setFilename(findFilename(topLevelComplexType));
        schemaTypeImpl.setName(QNameHelper.forLNS(name, str));
        schemaTypeImpl.setAnnotation(SchemaAnnotationImpl.getAnnotation(stscState.getContainer(str), topLevelComplexType));
        schemaTypeImpl.setUserData(getUserData(topLevelComplexType));
        return schemaTypeImpl;
    }

    private static SchemaTypeImpl translateGlobalSimpleType(TopLevelSimpleType topLevelSimpleType, String str, boolean z4, boolean z7) {
        StscState stscState = StscState.get();
        String name = topLevelSimpleType.getName();
        if (name == null) {
            stscState.error(XmlErrorCodes.MISSING_NAME, new Object[]{"global type"}, topLevelSimpleType);
            return null;
        }
        if (!XMLChar.isValidNCName(name)) {
            stscState.error(XmlErrorCodes.INVALID_VALUE, new Object[]{name, "name"}, topLevelSimpleType.xgetName());
        }
        QName qNameForLNS = QNameHelper.forLNS(name, str);
        if (isReservedTypeName(qNameForLNS)) {
            stscState.warning(XmlErrorCodes.RESERVED_TYPE_NAME, new Object[]{QNameHelper.pretty(qNameForLNS)}, topLevelSimpleType);
            return null;
        }
        SchemaTypeImpl schemaTypeImpl = new SchemaTypeImpl(stscState.getContainer(str));
        schemaTypeImpl.setSimpleType(true);
        schemaTypeImpl.setParseContext(topLevelSimpleType, str, z4, null, null, z7);
        schemaTypeImpl.setFilename(findFilename(topLevelSimpleType));
        schemaTypeImpl.setName(qNameForLNS);
        schemaTypeImpl.setAnnotation(SchemaAnnotationImpl.getAnnotation(stscState.getContainer(str), topLevelSimpleType));
        schemaTypeImpl.setUserData(getUserData(topLevelSimpleType));
        return schemaTypeImpl;
    }

    private static SchemaIdentityConstraintImpl translateIdentityConstraint(Keybase keybase, String str, boolean z4) {
        StscState stscState = StscState.get();
        String xpath = keybase.getSelector() == null ? null : keybase.getSelector().getXpath();
        if (!checkXPathSyntax(xpath)) {
            stscState.error(XmlErrorCodes.SELECTOR_XPATH, new Object[]{xpath}, keybase.getSelector().xgetXpath());
            return null;
        }
        FieldDocument.Field[] fieldArray = keybase.getFieldArray();
        for (int i10 = 0; i10 < fieldArray.length; i10++) {
            if (!checkXPathSyntax(fieldArray[i10].getXpath())) {
                stscState.error(XmlErrorCodes.FIELDS_XPATH, new Object[]{fieldArray[i10].getXpath()}, fieldArray[i10].xgetXpath());
                return null;
            }
        }
        SchemaIdentityConstraintImpl schemaIdentityConstraintImpl = new SchemaIdentityConstraintImpl(stscState.getContainer(str));
        schemaIdentityConstraintImpl.setName(QNameHelper.forLNS(keybase.getName(), str));
        schemaIdentityConstraintImpl.setSelector(keybase.getSelector().getXpath());
        schemaIdentityConstraintImpl.setParseContext(keybase, str, z4);
        schemaIdentityConstraintImpl.setAnnotation(SchemaAnnotationImpl.getAnnotation(stscState.getContainer(str), keybase));
        schemaIdentityConstraintImpl.setUserData(getUserData(keybase));
        XmlCursor xmlCursorNewCursor = keybase.newCursor();
        HashMap map = new HashMap();
        xmlCursorNewCursor.getAllNamespaces(map);
        map.remove("");
        schemaIdentityConstraintImpl.setNSMap(map);
        xmlCursorNewCursor.dispose();
        int length = fieldArray.length;
        String[] strArr = new String[length];
        for (int i11 = 0; i11 < length; i11++) {
            strArr[i11] = fieldArray[i11].getXpath();
        }
        schemaIdentityConstraintImpl.setFields(strArr);
        try {
            schemaIdentityConstraintImpl.buildPaths();
            stscState.addIdConstraint(schemaIdentityConstraintImpl);
            schemaIdentityConstraintImpl.setFilename(findFilename(keybase));
            return stscState.findIdConstraint(schemaIdentityConstraintImpl.getName(), str, null);
        } catch (XPath.XPathCompileException e) {
            stscState.error(XmlErrorCodes.INVALID_XPATH, new Object[]{e.getMessage()}, keybase);
            return null;
        }
    }

    public static SchemaModelGroupImpl translateModelGroup(NamedGroup namedGroup, String str, boolean z4, boolean z7) {
        String name = namedGroup.getName();
        if (name == null) {
            StscState.get().error(XmlErrorCodes.MISSING_NAME, new Object[]{"model group"}, namedGroup);
            return null;
        }
        SchemaContainer container = StscState.get().getContainer(str);
        SchemaModelGroupImpl schemaModelGroupImpl = new SchemaModelGroupImpl(container);
        SchemaAnnotationImpl annotation = SchemaAnnotationImpl.getAnnotation(container, namedGroup);
        FormChoice formChoiceFindElementFormDefault = findElementFormDefault(namedGroup);
        FormChoice formChoiceFindAttributeFormDefault = findAttributeFormDefault(namedGroup);
        schemaModelGroupImpl.init(QNameHelper.forLNS(name, str), str, z4, formChoiceFindElementFormDefault == null ? null : formChoiceFindElementFormDefault.getStringValue(), formChoiceFindAttributeFormDefault == null ? null : formChoiceFindAttributeFormDefault.getStringValue(), z7, namedGroup, annotation, getUserData(namedGroup));
        schemaModelGroupImpl.setFilename(findFilename(namedGroup));
        return schemaModelGroupImpl;
    }

    public static int translateUseCode(Attribute.Use use) {
        if (use == null) {
            return 2;
        }
        String stringValue = use.getStringValue();
        if (stringValue.equals("optional")) {
            return 2;
        }
        if (stringValue.equals("required")) {
            return 3;
        }
        return stringValue.equals("prohibited") ? 1 : 2;
    }

    public static boolean uriMatch(String str, String str2) {
        return str == null ? str2 == null || str2.equals("") : str2 == null ? str.equals("") : str.equals(str2);
    }
}
