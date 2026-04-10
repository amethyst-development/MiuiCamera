package org.apache.xmlbeans.impl.schema;

import A.C0542c0;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.QNameSet;
import org.apache.xmlbeans.QNameSetBuilder;
import org.apache.xmlbeans.QNameSetSpecification;
import org.apache.xmlbeans.SchemaAttributeModel;
import org.apache.xmlbeans.SchemaField;
import org.apache.xmlbeans.SchemaLocalAttribute;
import org.apache.xmlbeans.SchemaLocalElement;
import org.apache.xmlbeans.SchemaParticle;
import org.apache.xmlbeans.SchemaProperty;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.XmlInteger;
import org.apache.xmlbeans.XmlNonNegativeInteger;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.xb.xsdschema.AllNNI;
import org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.Attribute;
import org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroupRef;
import org.apache.xmlbeans.impl.xb.xsdschema.ComplexContentDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.ComplexRestrictionType;
import org.apache.xmlbeans.impl.xb.xsdschema.ComplexType;
import org.apache.xmlbeans.impl.xb.xsdschema.ExtensionType;
import org.apache.xmlbeans.impl.xb.xsdschema.Group;
import org.apache.xmlbeans.impl.xb.xsdschema.LocalElement;
import org.apache.xmlbeans.impl.xb.xsdschema.NamespaceList;
import org.apache.xmlbeans.impl.xb.xsdschema.SchemaDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.SimpleContentDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.SimpleExtensionType;
import org.apache.xmlbeans.impl.xb.xsdschema.SimpleRestrictionType;
import org.apache.xmlbeans.impl.xb.xsdschema.Wildcard;

/* JADX INFO: loaded from: classes7.dex */
public class StscComplexTypeResolver {
    static final /* synthetic */ boolean $assertionsDisabled;
    private static final int ANY_ATTRIBUTE_CODE = 102;
    private static final int ATTRIBUTE_CODE = 100;
    private static final int ATTRIBUTE_GROUP_CODE = 101;
    private static final int MODEL_GROUP_CODE = 100;
    private static Map attributeCodeMap;
    private static CodeForNameEntry[] attributeCodes;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$schema$StscComplexTypeResolver;
    private static Map particleCodeMap;
    private static CodeForNameEntry[] particleCodes;

    public static class CodeForNameEntry {
        public int code;
        public QName name;

        public CodeForNameEntry(QName qName, int i10) {
            this.name = qName;
            this.code = i10;
        }
    }

    public static class RedefinitionForGroup {
        private SchemaModelGroupImpl group;
        private boolean seenRedefinition = false;

        public RedefinitionForGroup(SchemaModelGroupImpl schemaModelGroupImpl) {
            this.group = schemaModelGroupImpl;
        }

        public SchemaModelGroupImpl getGroup() {
            return this.group;
        }

        public boolean isSeenRedefinition() {
            return this.seenRedefinition;
        }

        public void setSeenRedefinition(boolean z4) {
            this.seenRedefinition = z4;
        }
    }

    public static class WildcardResult {
        boolean hasWildcards;
        QNameSet typedWildcards;

        public WildcardResult(QNameSet qNameSet, boolean z4) {
            this.typedWildcards = qNameSet;
            this.hasWildcards = z4;
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$schema$StscComplexTypeResolver == null) {
            class$org$apache$xmlbeans$impl$schema$StscComplexTypeResolver = class$("org.apache.xmlbeans.impl.schema.StscComplexTypeResolver");
        }
        $assertionsDisabled = true;
        particleCodes = new CodeForNameEntry[]{new CodeForNameEntry(QNameHelper.forLNS(TtmlNode.COMBINE_ALL, "http://www.w3.org/2001/XMLSchema"), 1), new CodeForNameEntry(QNameHelper.forLNS("sequence", "http://www.w3.org/2001/XMLSchema"), 3), new CodeForNameEntry(QNameHelper.forLNS("choice", "http://www.w3.org/2001/XMLSchema"), 2), new CodeForNameEntry(QNameHelper.forLNS("element", "http://www.w3.org/2001/XMLSchema"), 4), new CodeForNameEntry(QNameHelper.forLNS("any", "http://www.w3.org/2001/XMLSchema"), 5), new CodeForNameEntry(QNameHelper.forLNS("group", "http://www.w3.org/2001/XMLSchema"), 100)};
        particleCodeMap = buildParticleCodeMap();
        attributeCodes = new CodeForNameEntry[]{new CodeForNameEntry(QNameHelper.forLNS("attribute", "http://www.w3.org/2001/XMLSchema"), 100), new CodeForNameEntry(QNameHelper.forLNS("attributeGroup", "http://www.w3.org/2001/XMLSchema"), 101), new CodeForNameEntry(QNameHelper.forLNS("anyAttribute", "http://www.w3.org/2001/XMLSchema"), 102)};
        attributeCodeMap = buildAttributeCodeMap();
    }

    public static void addMinusPointlessParticles(List list, SchemaParticle schemaParticle, int i10) {
        if (schemaParticle == null) {
            return;
        }
        int particleType = schemaParticle.getParticleType();
        if (particleType != 2) {
            if (particleType == 3 && i10 == 3 && schemaParticle.isSingleton()) {
                list.addAll(Arrays.asList(schemaParticle.getParticleChildren()));
                return;
            }
        } else if (i10 == 2 && schemaParticle.isSingleton()) {
            list.addAll(Arrays.asList(schemaParticle.getParticleChildren()));
            return;
        }
        list.add(schemaParticle);
    }

    private static boolean afterMapSubsumedByStartMap(Map map, Map map2) {
        if (map2.size() > map.size()) {
            return false;
        }
        if (map2.isEmpty()) {
            return true;
        }
        for (SchemaParticle schemaParticle : map.keySet()) {
            if (schemaParticle.getParticleType() == 5 && map2.containsKey(schemaParticle) && !((QNameSet) map.get(schemaParticle)).containsAll((QNameSet) map2.get(schemaParticle))) {
                return false;
            }
            map2.remove(schemaParticle);
            if (map2.isEmpty()) {
                return true;
            }
        }
        return map2.isEmpty();
    }

    private static Map buildAttributeCodeMap() {
        HashMap map = new HashMap();
        int i10 = 0;
        while (true) {
            CodeForNameEntry[] codeForNameEntryArr = attributeCodes;
            if (i10 >= codeForNameEntryArr.length) {
                return map;
            }
            CodeForNameEntry codeForNameEntry = codeForNameEntryArr[i10];
            map.put(codeForNameEntry.name, new Integer(codeForNameEntry.code));
            i10++;
        }
    }

    public static Map buildAttributePropertyModelByQName(SchemaAttributeModel schemaAttributeModel, SchemaType schemaType) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SchemaLocalAttribute[] attributes = schemaAttributeModel.getAttributes();
        for (int i10 = 0; i10 < attributes.length; i10++) {
            linkedHashMap.put(attributes[i10].getName(), buildUseProperty(attributes[i10], schemaType));
        }
        return linkedHashMap;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x0039 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d3  */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.LinkedHashMap, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map buildContentPropertyModelByQName(SchemaParticle schemaParticle, SchemaType schemaType) {
        ?? linkedHashMap;
        Map mapBuildElementPropertyModel;
        if (schemaParticle == null) {
            return Collections.EMPTY_MAP;
        }
        int particleType = schemaParticle.getParticleType();
        boolean z4 = true;
        if (particleType == 1) {
            linkedHashMap = 0;
        } else {
            if (particleType != 2) {
                if (particleType != 3) {
                    if (particleType == 4) {
                        mapBuildElementPropertyModel = buildElementPropertyModel((SchemaLocalElement) schemaParticle, schemaType);
                    } else {
                        if (particleType != 5) {
                            if ($assertionsDisabled) {
                                throw new IllegalStateException();
                            }
                            throw new AssertionError();
                        }
                        mapBuildElementPropertyModel = Collections.EMPTY_MAP;
                    }
                }
                linkedHashMap = 0;
            } else {
                mapBuildElementPropertyModel = null;
            }
            z4 = false;
            linkedHashMap = mapBuildElementPropertyModel;
        }
        if (linkedHashMap == 0) {
            linkedHashMap = new LinkedHashMap();
            for (SchemaParticle schemaParticle2 : schemaParticle.getParticleChildren()) {
                for (SchemaProperty schemaProperty : buildContentPropertyModelByQName(schemaParticle2, schemaType).values()) {
                    SchemaPropertyImpl schemaPropertyImpl = (SchemaPropertyImpl) linkedHashMap.get(schemaProperty.getName());
                    if (schemaPropertyImpl == null) {
                        if (!z4) {
                            ((SchemaPropertyImpl) schemaProperty).setMinOccurs(BigInteger.ZERO);
                        }
                        linkedHashMap.put(schemaProperty.getName(), schemaProperty);
                    } else {
                        if (!$assertionsDisabled && !schemaPropertyImpl.getType().equals(schemaProperty.getType())) {
                            throw new AssertionError();
                        }
                        mergeProperties(schemaPropertyImpl, schemaProperty, z4);
                    }
                }
            }
            BigInteger minOccurs = schemaParticle.getMinOccurs();
            BigInteger maxOccurs = schemaParticle.getMaxOccurs();
            for (SchemaProperty schemaProperty2 : linkedHashMap.values()) {
                BigInteger minOccurs2 = schemaProperty2.getMinOccurs();
                BigInteger maxOccurs2 = schemaProperty2.getMaxOccurs();
                BigInteger bigIntegerMultiply = minOccurs2.multiply(minOccurs);
                if (maxOccurs != null) {
                    BigInteger bigInteger = BigInteger.ZERO;
                    if (maxOccurs.equals(bigInteger)) {
                        maxOccurs2 = bigInteger;
                    } else if (maxOccurs2 != null && !maxOccurs2.equals(BigInteger.ZERO)) {
                        maxOccurs2 = maxOccurs == null ? null : maxOccurs2.multiply(maxOccurs);
                    }
                }
                SchemaPropertyImpl schemaPropertyImpl2 = (SchemaPropertyImpl) schemaProperty2;
                schemaPropertyImpl2.setMinOccurs(bigIntegerMultiply);
                schemaPropertyImpl2.setMaxOccurs(maxOccurs2);
            }
        }
        return linkedHashMap;
    }

    public static Map buildElementPropertyModel(SchemaLocalElement schemaLocalElement, SchemaType schemaType) {
        HashMap map = new HashMap(1);
        SchemaProperty schemaPropertyBuildUseProperty = buildUseProperty(schemaLocalElement, schemaType);
        map.put(schemaPropertyBuildUseProperty.getName(), schemaPropertyBuildUseProperty);
        return map;
    }

    private static Map buildParticleCodeMap() {
        HashMap map = new HashMap();
        int i10 = 0;
        while (true) {
            CodeForNameEntry[] codeForNameEntryArr = particleCodes;
            if (i10 >= codeForNameEntryArr.length) {
                return map;
            }
            CodeForNameEntry codeForNameEntry = codeForNameEntryArr[i10];
            map.put(codeForNameEntry.name, new Integer(codeForNameEntry.code));
            i10++;
        }
    }

    public static void buildStateMachine(SchemaParticle schemaParticle) {
        boolean zAfterMapSubsumedByStartMap;
        boolean z4;
        if (schemaParticle == null) {
            return;
        }
        SchemaParticleImpl schemaParticleImpl = (SchemaParticleImpl) schemaParticle;
        if (schemaParticleImpl.hasTransitionNotes()) {
            return;
        }
        QNameSetBuilder qNameSetBuilder = new QNameSetBuilder();
        QNameSetBuilder qNameSetBuilder2 = new QNameSetBuilder();
        boolean z7 = schemaParticleImpl.getMinOccurs().signum() == 0;
        int particleType = schemaParticleImpl.getParticleType();
        if (particleType != 1) {
            if (particleType == 2) {
                SchemaParticle[] schemaParticleArrEnsureStateMachine = ensureStateMachine(schemaParticleImpl.getParticleChildren());
                z4 = false;
                for (int i10 = 0; !z4 && i10 < schemaParticleArrEnsureStateMachine.length; i10++) {
                    if (schemaParticleArrEnsureStateMachine[i10].isSkippable()) {
                        z4 = true;
                    }
                }
                zAfterMapSubsumedByStartMap = true;
                for (int i11 = 0; zAfterMapSubsumedByStartMap && i11 < schemaParticleArrEnsureStateMachine.length; i11++) {
                    if (!((SchemaParticleImpl) schemaParticleArrEnsureStateMachine[i11]).isDeterministic()) {
                        zAfterMapSubsumedByStartMap = false;
                    }
                }
                for (int i12 = 0; i12 < schemaParticleArrEnsureStateMachine.length; i12++) {
                    if (zAfterMapSubsumedByStartMap && !qNameSetBuilder.isDisjoint(schemaParticleArrEnsureStateMachine[i12].acceptedStartNames())) {
                        zAfterMapSubsumedByStartMap = false;
                    }
                    qNameSetBuilder.addAll(schemaParticleArrEnsureStateMachine[i12].acceptedStartNames());
                    qNameSetBuilder2.addAll(((SchemaParticleImpl) schemaParticleArrEnsureStateMachine[i12]).getExcludeNextSet());
                }
            } else if (particleType != 3) {
                if (particleType != 4) {
                    if (particleType != 5) {
                        throw new IllegalStateException("Unrecognized schema particle");
                    }
                    qNameSetBuilder.addAll(schemaParticleImpl.getWildcardSet());
                } else if (schemaParticleImpl.hasTransitionRules()) {
                    qNameSetBuilder.addAll(schemaParticleImpl.acceptedStartNames());
                } else {
                    qNameSetBuilder.add(schemaParticleImpl.getName());
                }
                zAfterMapSubsumedByStartMap = true;
            } else {
                SchemaParticle[] schemaParticleArrEnsureStateMachine2 = ensureStateMachine(schemaParticleImpl.getParticleChildren());
                z4 = true;
                for (int i13 = 0; z4 && i13 < schemaParticleArrEnsureStateMachine2.length; i13++) {
                    if (!schemaParticleArrEnsureStateMachine2[i13].isSkippable()) {
                        z4 = false;
                    }
                }
                zAfterMapSubsumedByStartMap = true;
                for (int i14 = 0; zAfterMapSubsumedByStartMap && i14 < schemaParticleArrEnsureStateMachine2.length; i14++) {
                    if (!((SchemaParticleImpl) schemaParticleArrEnsureStateMachine2[i14]).isDeterministic()) {
                        zAfterMapSubsumedByStartMap = false;
                    }
                }
                for (int i15 = 1; i15 < schemaParticleArrEnsureStateMachine2.length; i15++) {
                    qNameSetBuilder2.addAll(((SchemaParticleImpl) schemaParticleArrEnsureStateMachine2[i15 - 1]).getExcludeNextSet());
                    if (zAfterMapSubsumedByStartMap && !qNameSetBuilder2.isDisjoint(schemaParticleArrEnsureStateMachine2[i15].acceptedStartNames())) {
                        zAfterMapSubsumedByStartMap = false;
                    }
                    if (schemaParticleArrEnsureStateMachine2[i15].isSkippable()) {
                        qNameSetBuilder2.addAll(schemaParticleArrEnsureStateMachine2[i15].acceptedStartNames());
                    } else {
                        qNameSetBuilder2.clear();
                    }
                }
                for (int i16 = 0; i16 < schemaParticleArrEnsureStateMachine2.length; i16++) {
                    qNameSetBuilder.addAll(schemaParticleArrEnsureStateMachine2[i16].acceptedStartNames());
                    if (!schemaParticleArrEnsureStateMachine2[i16].isSkippable()) {
                        break;
                    }
                }
            }
            z7 = z4;
        } else {
            SchemaParticle[] schemaParticleArrEnsureStateMachine3 = ensureStateMachine(schemaParticleImpl.getParticleChildren());
            boolean z10 = true;
            for (int i17 = 0; z10 && i17 < schemaParticleArrEnsureStateMachine3.length; i17++) {
                if (!((SchemaParticleImpl) schemaParticleArrEnsureStateMachine3[i17]).isDeterministic()) {
                    z10 = false;
                }
            }
            zAfterMapSubsumedByStartMap = z10;
            for (int i18 = 0; i18 < schemaParticleArrEnsureStateMachine3.length; i18++) {
                if (zAfterMapSubsumedByStartMap && !qNameSetBuilder.isDisjoint(schemaParticleArrEnsureStateMachine3[i18].acceptedStartNames())) {
                    zAfterMapSubsumedByStartMap = false;
                }
                qNameSetBuilder.addAll(schemaParticleArrEnsureStateMachine3[i18].acceptedStartNames());
                qNameSetBuilder2.addAll(((SchemaParticleImpl) schemaParticleArrEnsureStateMachine3[i18]).getExcludeNextSet());
            }
            qNameSetBuilder2.addAll(qNameSetBuilder);
            z7 = true;
        }
        BigInteger minOccurs = schemaParticleImpl.getMinOccurs();
        BigInteger maxOccurs = schemaParticleImpl.getMaxOccurs();
        boolean z11 = maxOccurs == null || maxOccurs.compareTo(BigInteger.ONE) > 0;
        boolean z12 = maxOccurs == null || minOccurs.compareTo(maxOccurs) < 0;
        if (z11 && zAfterMapSubsumedByStartMap && !qNameSetBuilder2.isDisjoint(qNameSetBuilder)) {
            QNameSet qNameSetIntersect = qNameSetBuilder2.intersect(qNameSetBuilder);
            HashMap map = new HashMap();
            particlesMatchingStart(schemaParticleImpl, qNameSetIntersect, map, new QNameSetBuilder());
            HashMap map2 = new HashMap();
            particlesMatchingAfter(schemaParticleImpl, qNameSetIntersect, map2, new QNameSetBuilder(), true);
            zAfterMapSubsumedByStartMap = afterMapSubsumedByStartMap(map, map2);
        }
        if (z12) {
            qNameSetBuilder2.addAll(qNameSetBuilder);
        }
        schemaParticleImpl.setTransitionRules(qNameSetBuilder.toQNameSet(), z7 || minOccurs.signum() == 0);
        schemaParticleImpl.setTransitionNotes(qNameSetBuilder2.toQNameSet(), zAfterMapSubsumedByStartMap);
    }

    public static SchemaProperty buildUseProperty(SchemaField schemaField, SchemaType schemaType) {
        SchemaPropertyImpl schemaPropertyImpl = new SchemaPropertyImpl();
        schemaPropertyImpl.setName(schemaField.getName());
        schemaPropertyImpl.setContainerTypeRef(schemaType.getRef());
        schemaPropertyImpl.setTypeRef(schemaField.getType().getRef());
        schemaPropertyImpl.setAttribute(schemaField.isAttribute());
        schemaPropertyImpl.setDefault(schemaField.isDefault() ? 2 : 0);
        schemaPropertyImpl.setFixed(schemaField.isFixed() ? 2 : 0);
        schemaPropertyImpl.setNillable(schemaField.isNillable() ? 2 : 0);
        schemaPropertyImpl.setDefaultText(schemaField.getDefaultText());
        schemaPropertyImpl.setMinOccurs(schemaField.getMinOccurs());
        schemaPropertyImpl.setMaxOccurs(schemaField.getMaxOccurs());
        if (schemaField instanceof SchemaLocalElementImpl) {
            schemaPropertyImpl.setAcceptedNames(((SchemaLocalElementImpl) schemaField).acceptedStartNames());
        }
        return schemaPropertyImpl;
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static SchemaParticle[] ensureStateMachine(SchemaParticle[] schemaParticleArr) {
        for (SchemaParticle schemaParticle : schemaParticleArr) {
            buildStateMachine(schemaParticle);
        }
        return schemaParticleArr;
    }

    public static SchemaParticle extendContentModel(SchemaParticle schemaParticle, SchemaParticle schemaParticle2, XmlObject xmlObject) {
        if (schemaParticle2 == null) {
            return schemaParticle;
        }
        if (schemaParticle == null) {
            return schemaParticle2;
        }
        SchemaParticleImpl schemaParticleImpl = new SchemaParticleImpl();
        schemaParticleImpl.setParticleType(3);
        ArrayList arrayList = new ArrayList();
        addMinusPointlessParticles(arrayList, schemaParticle, 3);
        addMinusPointlessParticles(arrayList, schemaParticle2, 3);
        BigInteger bigInteger = BigInteger.ONE;
        schemaParticleImpl.setMinOccurs(bigInteger);
        schemaParticleImpl.setMaxOccurs(bigInteger);
        schemaParticleImpl.setParticleChildren((SchemaParticle[]) arrayList.toArray(new SchemaParticle[arrayList.size()]));
        return filterPointlessParticlesAndVerifyAllParticles(schemaParticleImpl, xmlObject);
    }

    public static Map extractElementModel(SchemaType schemaType) {
        HashMap map = new HashMap();
        if (schemaType != null) {
            SchemaProperty[] properties = schemaType.getProperties();
            for (int i10 = 0; i10 < properties.length; i10++) {
                if (!properties[i10].isAttribute()) {
                    map.put(properties[i10].getName(), properties[i10].getType());
                }
            }
        }
        return map;
    }

    public static BigInteger extractMaxOccurs(AllNNI allNNI) {
        if (allNNI == null) {
            return BigInteger.ONE;
        }
        if (allNNI.instanceType().getPrimitiveType().getBuiltinTypeCode() == 11) {
            return ((XmlInteger) allNNI).getBigIntegerValue();
        }
        return null;
    }

    public static BigInteger extractMinOccurs(XmlNonNegativeInteger xmlNonNegativeInteger) {
        BigInteger bigIntegerValue;
        return (xmlNonNegativeInteger == null || (bigIntegerValue = xmlNonNegativeInteger.getBigIntegerValue()) == null) ? BigInteger.ONE : bigIntegerValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SchemaParticle filterPointlessParticlesAndVerifyAllParticles(SchemaParticle schemaParticle, XmlObject xmlObject) {
        if (schemaParticle.getMaxOccurs() != null && schemaParticle.getMaxOccurs().signum() == 0) {
            return null;
        }
        int particleType = schemaParticle.getParticleType();
        if (particleType == 1) {
            if (schemaParticle.getParticleChildren().length != 0) {
                return null;
            }
            if (schemaParticle.isSingleton() && schemaParticle.countOfParticleChild() == 1) {
                return schemaParticle.getParticleChild(0);
            }
        } else if (particleType != 2) {
            if (particleType != 3) {
                if (particleType == 4 || particleType == 5) {
                    return schemaParticle;
                }
                if ($assertionsDisabled) {
                    throw new IllegalStateException();
                }
                throw new AssertionError();
            }
            if (schemaParticle.getParticleChildren().length != 0) {
            }
        } else {
            if (schemaParticle.getParticleChildren().length == 0 && schemaParticle.getMinOccurs().compareTo(BigInteger.ZERO) == 0) {
                return null;
            }
            if (schemaParticle.isSingleton() && schemaParticle.countOfParticleChild() == 1) {
                return schemaParticle.getParticleChild(0);
            }
        }
        boolean z4 = schemaParticle.getParticleType() == 1;
        if (z4 && (schemaParticle.getMaxOccurs() == null || schemaParticle.getMaxOccurs().compareTo(BigInteger.ONE) > 0)) {
            StscState.get().error(XmlErrorCodes.ALL_GROUP_LIMITED$IN_MIN_MAX_1_PARTICLE, (Object[]) null, xmlObject);
        }
        for (int i10 = 0; i10 < schemaParticle.countOfParticleChild(); i10++) {
            SchemaParticle particleChild = schemaParticle.getParticleChild(i10);
            if (particleChild.getParticleType() == 1) {
                StscState.get().error(XmlErrorCodes.ALL_GROUP_LIMITED$IN_COMPLEX_TYPE_DEF_PARTICLE, (Object[]) null, xmlObject);
            } else if (z4 && (particleChild.getParticleType() != 4 || particleChild.getMaxOccurs() == null || particleChild.getMaxOccurs().compareTo(BigInteger.ONE) > 0)) {
                StscState.get().error(XmlErrorCodes.ALL_GROUP_LIMITED$CHILD_PARTICLES_MAX_LTE_1, (Object[]) null, xmlObject);
            }
        }
        return schemaParticle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Group getContentModel(ComplexType complexType) {
        if (complexType.getAll() != null) {
            return complexType.getAll();
        }
        if (complexType.getSequence() != null) {
            return complexType.getSequence();
        }
        if (complexType.getChoice() != null) {
            return complexType.getChoice();
        }
        if (complexType.getGroup() != null) {
            return complexType.getGroup();
        }
        return null;
    }

    public static SchemaDocument.Schema getSchema(XmlObject xmlObject) {
        XmlCursor xmlCursorNewCursor = xmlObject.newCursor();
        while (xmlCursorNewCursor.toParent()) {
            try {
                XmlObject object = xmlCursorNewCursor.getObject();
                if (object.schemaType().equals(SchemaDocument.Schema.type)) {
                    return (SchemaDocument.Schema) object;
                }
            } finally {
                xmlCursorNewCursor.dispose();
            }
        }
        xmlCursorNewCursor.dispose();
        return null;
    }

    private static SchemaType.Ref[] makeRefArray(Collection collection) {
        SchemaType.Ref[] refArr = new SchemaType.Ref[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            refArr[i10] = ((SchemaType) it.next()).getRef();
            i10++;
        }
        return refArr;
    }

    public static void mergeProperties(SchemaPropertyImpl schemaPropertyImpl, SchemaProperty schemaProperty, boolean z4) {
        BigInteger bigIntegerMin;
        BigInteger bigIntegerMax;
        BigInteger minOccurs = schemaPropertyImpl.getMinOccurs();
        BigInteger maxOccurs = schemaPropertyImpl.getMaxOccurs();
        if (z4) {
            bigIntegerMin = minOccurs.add(schemaProperty.getMinOccurs());
            if (maxOccurs != null) {
                if (schemaProperty.getMaxOccurs() != null) {
                    bigIntegerMax = maxOccurs.add(schemaProperty.getMaxOccurs());
                    maxOccurs = bigIntegerMax;
                }
                maxOccurs = null;
            }
        } else {
            bigIntegerMin = minOccurs.min(schemaProperty.getMinOccurs());
            if (maxOccurs != null) {
                if (schemaProperty.getMaxOccurs() != null) {
                    bigIntegerMax = maxOccurs.max(schemaProperty.getMaxOccurs());
                    maxOccurs = bigIntegerMax;
                }
                maxOccurs = null;
            }
        }
        schemaPropertyImpl.setMinOccurs(bigIntegerMin);
        schemaPropertyImpl.setMaxOccurs(maxOccurs);
        if (schemaProperty.hasNillable() != schemaPropertyImpl.hasNillable()) {
            schemaPropertyImpl.setNillable(1);
        }
        if (schemaProperty.hasDefault() != schemaPropertyImpl.hasDefault()) {
            schemaPropertyImpl.setDefault(1);
        }
        if (schemaProperty.hasFixed() != schemaPropertyImpl.hasFixed()) {
            schemaPropertyImpl.setFixed(1);
        }
        if (schemaPropertyImpl.getDefaultText() != null) {
            if (schemaProperty.getDefaultText() == null || !schemaPropertyImpl.getDefaultText().equals(schemaProperty.getDefaultText())) {
                schemaPropertyImpl.setDefaultText(null);
            }
        }
    }

    private static void particlesMatchingAfter(SchemaParticle schemaParticle, QNameSetSpecification qNameSetSpecification, Map map, QNameSetBuilder qNameSetBuilder, boolean z4) {
        int particleType = schemaParticle.getParticleType();
        if (particleType == 1 || particleType == 2) {
            for (SchemaParticle schemaParticle2 : schemaParticle.getParticleChildren()) {
                particlesMatchingAfter(schemaParticle2, qNameSetSpecification, map, qNameSetBuilder, false);
            }
        } else if (particleType == 3) {
            SchemaParticle[] particleChildren = schemaParticle.getParticleChildren();
            if (particleChildren.length != 0) {
                if (particleChildren[particleChildren.length - 1].isSkippable()) {
                    QNameSetBuilder qNameSetBuilder2 = new QNameSetBuilder(qNameSetSpecification);
                    QNameSetBuilder qNameSetBuilder3 = new QNameSetBuilder();
                    for (int length = particleChildren.length - 1; length >= 0; length--) {
                        particlesMatchingAfter(particleChildren[length], qNameSetBuilder2, map, qNameSetBuilder3, false);
                        qNameSetBuilder.addAll(qNameSetBuilder3);
                        if (!particleChildren[length].isSkippable()) {
                            break;
                        }
                        qNameSetBuilder2.removeAll(qNameSetBuilder3);
                        if (qNameSetBuilder2.isEmpty()) {
                            break;
                        }
                        qNameSetBuilder3.clear();
                    }
                } else {
                    particlesMatchingAfter(particleChildren[0], qNameSetSpecification, map, qNameSetBuilder, false);
                }
            }
        }
        if (z4) {
            return;
        }
        BigInteger minOccurs = schemaParticle.getMinOccurs();
        BigInteger maxOccurs = schemaParticle.getMaxOccurs();
        if (maxOccurs == null || minOccurs.compareTo(maxOccurs) < 0) {
            particlesMatchingStart(schemaParticle, qNameSetSpecification, map, qNameSetBuilder);
        }
    }

    private static void particlesMatchingStart(SchemaParticle schemaParticle, QNameSetSpecification qNameSetSpecification, Map map, QNameSetBuilder qNameSetBuilder) {
        int particleType = schemaParticle.getParticleType();
        int i10 = 0;
        if (particleType == 1 || particleType == 2) {
            SchemaParticle[] particleChildren = schemaParticle.getParticleChildren();
            while (i10 < particleChildren.length) {
                particlesMatchingStart(particleChildren[i10], qNameSetSpecification, map, qNameSetBuilder);
                i10++;
            }
            return;
        }
        if (particleType != 3) {
            if (particleType == 4) {
                if (qNameSetSpecification.contains(schemaParticle.getName())) {
                    map.put(schemaParticle, null);
                    qNameSetBuilder.add(schemaParticle.getName());
                    return;
                }
                return;
            }
            if (particleType == 5 && !qNameSetSpecification.isDisjoint(schemaParticle.getWildcardSet())) {
                map.put(schemaParticle, schemaParticle.getWildcardSet().intersect(qNameSetSpecification));
                qNameSetBuilder.addAll(schemaParticle.getWildcardSet());
                return;
            }
            return;
        }
        SchemaParticle[] particleChildren2 = schemaParticle.getParticleChildren();
        if (particleChildren2.length == 0) {
            return;
        }
        if (!particleChildren2[0].isSkippable()) {
            particlesMatchingStart(particleChildren2[0], qNameSetSpecification, map, qNameSetBuilder);
            return;
        }
        QNameSetBuilder qNameSetBuilder2 = new QNameSetBuilder(qNameSetSpecification);
        QNameSetBuilder qNameSetBuilder3 = new QNameSetBuilder();
        while (i10 < particleChildren2.length) {
            particlesMatchingStart(particleChildren2[i10], qNameSetBuilder2, map, qNameSetBuilder3);
            qNameSetBuilder.addAll(qNameSetBuilder3);
            if (!particleChildren2[i10].isSkippable()) {
                return;
            }
            qNameSetBuilder2.removeAll(qNameSetBuilder3);
            if (qNameSetBuilder2.isEmpty()) {
                return;
            }
            qNameSetBuilder3.clear();
            i10++;
        }
    }

    public static void resolveBasicComplexType(SchemaTypeImpl schemaTypeImpl) {
        ArrayList arrayList = new ArrayList();
        ComplexType complexType = (ComplexType) schemaTypeImpl.getParseObject();
        String targetNamespace = schemaTypeImpl.getTargetNamespace();
        boolean z4 = schemaTypeImpl.getChameleonNamespace() != null;
        Group contentModel = getContentModel(complexType);
        if (schemaTypeImpl.isRedefinition()) {
            StscState.get().error(XmlErrorCodes.SCHEMA_REDEFINE$EXTEND_OR_RESTRICT, new Object[]{"<complexType>"}, complexType);
        }
        SchemaParticle schemaParticleTranslateContentModel = translateContentModel(schemaTypeImpl, contentModel, targetNamespace, z4, schemaTypeImpl.getElemFormDefault(), schemaTypeImpl.getAttFormDefault(), translateParticleCode(contentModel), arrayList, new LinkedHashMap(), false, null);
        boolean z7 = schemaParticleTranslateContentModel != null && schemaParticleTranslateContentModel.getParticleType() == 1;
        SchemaAttributeModelImpl schemaAttributeModelImpl = new SchemaAttributeModelImpl();
        translateAttributeModel(complexType, targetNamespace, z4, schemaTypeImpl.getAttFormDefault(), arrayList, schemaTypeImpl, null, schemaAttributeModelImpl, null, true, null);
        WildcardResult wildcardResultSummarizeEltWildcards = summarizeEltWildcards(schemaParticleTranslateContentModel);
        WildcardResult wildcardResultSummarizeAttrWildcards = summarizeAttrWildcards(schemaAttributeModelImpl);
        if (schemaParticleTranslateContentModel != null) {
            buildStateMachine(schemaParticleTranslateContentModel);
            if (!StscState.get().noUpa() && !((SchemaParticleImpl) schemaParticleTranslateContentModel).isDeterministic()) {
                StscState.get().error(XmlErrorCodes.UNIQUE_PARTICLE_ATTRIBUTION, (Object[]) null, contentModel);
            }
        }
        Map mapBuildContentPropertyModelByQName = buildContentPropertyModelByQName(schemaParticleTranslateContentModel, schemaTypeImpl);
        Map mapBuildAttributePropertyModelByQName = buildAttributePropertyModelByQName(schemaAttributeModelImpl, schemaTypeImpl);
        int i10 = complexType.getMixed() ? 4 : schemaParticleTranslateContentModel == null ? 1 : 3;
        SchemaTypeImpl schemaTypeImpl2 = BuiltinSchemaTypeSystem.ST_ANY_TYPE;
        schemaTypeImpl.setBaseTypeRef(schemaTypeImpl2.getRef());
        schemaTypeImpl.setBaseDepth(schemaTypeImpl2.getBaseDepth() + 1);
        schemaTypeImpl.setDerivationType(2);
        schemaTypeImpl.setComplexTypeVariety(i10);
        schemaTypeImpl.setContentModel(schemaParticleTranslateContentModel, schemaAttributeModelImpl, mapBuildContentPropertyModelByQName, mapBuildAttributePropertyModelByQName, z7);
        schemaTypeImpl.setAnonymousTypeRefs(makeRefArray(arrayList));
        schemaTypeImpl.setWildcardSummary(wildcardResultSummarizeEltWildcards.typedWildcards, wildcardResultSummarizeEltWildcards.hasWildcards, wildcardResultSummarizeAttrWildcards.typedWildcards, wildcardResultSummarizeAttrWildcards.hasWildcards);
    }

    public static void resolveCcExtension(SchemaTypeImpl schemaTypeImpl, ExtensionType extensionType, boolean z4) {
        SchemaTypeImpl schemaTypeImplFindGlobalType;
        SchemaType schemaType;
        boolean z7;
        SchemaParticle schemaParticle;
        int i10;
        StscState stscState = StscState.get();
        String targetNamespace = schemaTypeImpl.getTargetNamespace();
        boolean z10 = schemaTypeImpl.getChameleonNamespace() != null;
        if (extensionType.getBase() == null) {
            stscState.error("A complexContent must define a base type", 28, extensionType);
            schemaTypeImplFindGlobalType = null;
        } else {
            if (schemaTypeImpl.isRedefinition()) {
                schemaTypeImplFindGlobalType = stscState.findRedefinedGlobalType(extensionType.getBase(), schemaTypeImpl.getChameleonNamespace(), schemaTypeImpl);
                if (schemaTypeImplFindGlobalType != null && !schemaTypeImplFindGlobalType.getName().equals(schemaTypeImpl.getName())) {
                    stscState.error(XmlErrorCodes.SCHEMA_REDEFINE$SAME_TYPE, new Object[]{"<complexType>", QNameHelper.pretty(schemaTypeImplFindGlobalType.getName()), QNameHelper.pretty(schemaTypeImpl.getName())}, extensionType);
                }
            } else {
                schemaTypeImplFindGlobalType = stscState.findGlobalType(extensionType.getBase(), schemaTypeImpl.getChameleonNamespace(), targetNamespace);
            }
            if (schemaTypeImplFindGlobalType == null) {
                stscState.notFoundError(extensionType.getBase(), 0, extensionType.xgetBase(), true);
            }
        }
        if (schemaTypeImplFindGlobalType != null && !StscResolver.resolveType(schemaTypeImplFindGlobalType)) {
            schemaTypeImplFindGlobalType = null;
        }
        if (schemaTypeImplFindGlobalType != null && schemaTypeImplFindGlobalType.isSimpleType()) {
            stscState.recover(XmlErrorCodes.SCHEMA_COMPLEX_TYPE$COMPLEX_CONTENT, new Object[]{QNameHelper.pretty(schemaTypeImplFindGlobalType.getName())}, extensionType.xgetBase());
            schemaTypeImplFindGlobalType = null;
        }
        if (schemaTypeImplFindGlobalType != null && schemaTypeImplFindGlobalType.finalExtension()) {
            stscState.error(XmlErrorCodes.COMPLEX_TYPE_EXTENSION$FINAL, new Object[]{QNameHelper.pretty(schemaTypeImplFindGlobalType.getName()), QNameHelper.pretty(schemaTypeImpl.getName())}, extensionType.xgetBase());
        }
        SchemaParticle contentModel = schemaTypeImplFindGlobalType == null ? null : schemaTypeImplFindGlobalType.getContentModel();
        ArrayList arrayList = new ArrayList();
        Map mapExtractElementModel = extractElementModel(schemaTypeImplFindGlobalType);
        Group contentModel2 = getContentModel(extensionType);
        if (schemaTypeImplFindGlobalType == null || schemaTypeImplFindGlobalType.getContentType() != 2 || contentModel2 == null) {
            schemaType = schemaTypeImplFindGlobalType;
        } else {
            stscState.recover(XmlErrorCodes.COMPLEX_TYPE_EXTENSION$EXTENDING_SIMPLE_CONTENT, new Object[]{QNameHelper.pretty(schemaTypeImplFindGlobalType.getName())}, extensionType.xgetBase());
            schemaType = null;
        }
        SchemaParticle schemaParticle2 = contentModel;
        SchemaParticle schemaParticleTranslateContentModel = translateContentModel(schemaTypeImpl, contentModel2, targetNamespace, z10, schemaTypeImpl.getElemFormDefault(), schemaTypeImpl.getAttFormDefault(), translateParticleCode(contentModel2), arrayList, mapExtractElementModel, false, null);
        if (schemaParticleTranslateContentModel != null || z4) {
            z7 = z4;
        } else {
            z7 = schemaType != null && schemaType.getContentType() == 4;
        }
        if (schemaType != null && schemaType.getContentType() != 1) {
            if ((schemaType.getContentType() == 4) != z7) {
                stscState.error(XmlErrorCodes.COMPLEX_TYPE_EXTENSION$BOTH_ELEMEMENT_OR_MIXED, (Object[]) null, extensionType.xgetBase());
            }
        }
        if (schemaType == null || !schemaType.hasAllContent() || schemaParticleTranslateContentModel == null) {
            schemaParticle = schemaParticle2;
        } else {
            stscState.error("Cannot extend a type with 'all' content model", 42, extensionType.xgetBase());
            schemaParticle = schemaParticle2;
            schemaParticleTranslateContentModel = null;
        }
        SchemaParticle schemaParticleExtendContentModel = extendContentModel(schemaParticle, schemaParticleTranslateContentModel, extensionType);
        boolean z11 = schemaParticleExtendContentModel != null && schemaParticleExtendContentModel.getParticleType() == 1;
        SchemaAttributeModelImpl schemaAttributeModelImpl = schemaType == null ? new SchemaAttributeModelImpl() : new SchemaAttributeModelImpl(schemaType.getAttributeModel());
        boolean z12 = z7;
        translateAttributeModel(extensionType, targetNamespace, z10, schemaTypeImpl.getAttFormDefault(), arrayList, schemaTypeImpl, null, schemaAttributeModelImpl, schemaType, true, null);
        WildcardResult wildcardResultSummarizeEltWildcards = summarizeEltWildcards(schemaParticleExtendContentModel);
        WildcardResult wildcardResultSummarizeAttrWildcards = summarizeAttrWildcards(schemaAttributeModelImpl);
        if (schemaParticleExtendContentModel != null) {
            buildStateMachine(schemaParticleExtendContentModel);
            if (!StscState.get().noUpa() && !((SchemaParticleImpl) schemaParticleExtendContentModel).isDeterministic()) {
                StscState.get().error(XmlErrorCodes.UNIQUE_PARTICLE_ATTRIBUTION, (Object[]) null, contentModel2);
            }
        }
        Map mapBuildContentPropertyModelByQName = buildContentPropertyModelByQName(schemaParticleExtendContentModel, schemaTypeImpl);
        Map mapBuildAttributePropertyModelByQName = buildAttributePropertyModelByQName(schemaAttributeModelImpl, schemaTypeImpl);
        if (schemaParticleExtendContentModel == null && schemaType != null && schemaType.getContentType() == 2) {
            schemaTypeImpl.setContentBasedOnTypeRef(schemaType.getContentBasedOnType().getRef());
            i10 = 2;
        } else {
            i10 = z12 ? 4 : schemaParticleExtendContentModel == null ? 1 : 3;
        }
        if (schemaType == null) {
            schemaType = XmlObject.type;
        }
        schemaTypeImpl.setBaseTypeRef(schemaType.getRef());
        schemaTypeImpl.setBaseDepth(((SchemaTypeImpl) schemaType).getBaseDepth() + 1);
        schemaTypeImpl.setDerivationType(2);
        schemaTypeImpl.setComplexTypeVariety(i10);
        schemaTypeImpl.setContentModel(schemaParticleExtendContentModel, schemaAttributeModelImpl, mapBuildContentPropertyModelByQName, mapBuildAttributePropertyModelByQName, z11);
        schemaTypeImpl.setAnonymousTypeRefs(makeRefArray(arrayList));
        schemaTypeImpl.setWildcardSummary(wildcardResultSummarizeEltWildcards.typedWildcards, wildcardResultSummarizeEltWildcards.hasWildcards, wildcardResultSummarizeAttrWildcards.typedWildcards, wildcardResultSummarizeAttrWildcards.hasWildcards);
    }

    public static void resolveCcRestriction(SchemaTypeImpl schemaTypeImpl, ComplexRestrictionType complexRestrictionType, boolean z4) {
        SchemaTypeImpl schemaTypeImplFindGlobalType;
        StscState stscState = StscState.get();
        String targetNamespace = schemaTypeImpl.getTargetNamespace();
        boolean z7 = schemaTypeImpl.getChameleonNamespace() != null;
        if (complexRestrictionType.getBase() == null) {
            stscState.error("A complexContent must define a base type", 28, complexRestrictionType);
            schemaTypeImplFindGlobalType = null;
        } else {
            if (schemaTypeImpl.isRedefinition()) {
                schemaTypeImplFindGlobalType = stscState.findRedefinedGlobalType(complexRestrictionType.getBase(), schemaTypeImpl.getChameleonNamespace(), schemaTypeImpl);
                if (schemaTypeImplFindGlobalType != null && !schemaTypeImplFindGlobalType.getName().equals(schemaTypeImpl.getName())) {
                    stscState.error(XmlErrorCodes.SCHEMA_REDEFINE$SAME_TYPE, new Object[]{"<complexType>", QNameHelper.pretty(schemaTypeImplFindGlobalType.getName()), QNameHelper.pretty(schemaTypeImpl.getName())}, complexRestrictionType);
                }
            } else {
                schemaTypeImplFindGlobalType = stscState.findGlobalType(complexRestrictionType.getBase(), schemaTypeImpl.getChameleonNamespace(), targetNamespace);
            }
            if (schemaTypeImplFindGlobalType == null) {
                stscState.notFoundError(complexRestrictionType.getBase(), 0, complexRestrictionType.xgetBase(), true);
            }
        }
        if (schemaTypeImplFindGlobalType == null) {
            schemaTypeImplFindGlobalType = BuiltinSchemaTypeSystem.ST_ANY_TYPE;
        }
        if (schemaTypeImplFindGlobalType != null && schemaTypeImplFindGlobalType.finalRestriction()) {
            stscState.error(XmlErrorCodes.COMPLEX_TYPE_RESTRICTION$FINAL, new Object[]{QNameHelper.pretty(schemaTypeImplFindGlobalType.getName()), QNameHelper.pretty(schemaTypeImpl.getName())}, complexRestrictionType.xgetBase());
        }
        SchemaTypeImpl schemaTypeImpl2 = (schemaTypeImplFindGlobalType == null || StscResolver.resolveType(schemaTypeImplFindGlobalType)) ? schemaTypeImplFindGlobalType : null;
        ArrayList arrayList = new ArrayList();
        Group contentModel = getContentModel(complexRestrictionType);
        SchemaParticle schemaParticleTranslateContentModel = translateContentModel(schemaTypeImpl, contentModel, targetNamespace, z7, schemaTypeImpl.getElemFormDefault(), schemaTypeImpl.getAttFormDefault(), translateParticleCode(contentModel), arrayList, new LinkedHashMap(), false, null);
        boolean z10 = schemaParticleTranslateContentModel != null && schemaParticleTranslateContentModel.getParticleType() == 1;
        SchemaAttributeModelImpl schemaAttributeModelImpl = schemaTypeImpl2 == null ? new SchemaAttributeModelImpl() : new SchemaAttributeModelImpl(schemaTypeImpl2.getAttributeModel());
        translateAttributeModel(complexRestrictionType, targetNamespace, z7, schemaTypeImpl.getAttFormDefault(), arrayList, schemaTypeImpl, null, schemaAttributeModelImpl, schemaTypeImpl2, false, null);
        WildcardResult wildcardResultSummarizeEltWildcards = summarizeEltWildcards(schemaParticleTranslateContentModel);
        WildcardResult wildcardResultSummarizeAttrWildcards = summarizeAttrWildcards(schemaAttributeModelImpl);
        if (schemaParticleTranslateContentModel != null) {
            buildStateMachine(schemaParticleTranslateContentModel);
            if (!StscState.get().noUpa() && !((SchemaParticleImpl) schemaParticleTranslateContentModel).isDeterministic()) {
                StscState.get().error(XmlErrorCodes.UNIQUE_PARTICLE_ATTRIBUTION, (Object[]) null, contentModel);
            }
        }
        Map mapBuildContentPropertyModelByQName = buildContentPropertyModelByQName(schemaParticleTranslateContentModel, schemaTypeImpl);
        Map mapBuildAttributePropertyModelByQName = buildAttributePropertyModelByQName(schemaAttributeModelImpl, schemaTypeImpl);
        int i10 = schemaParticleTranslateContentModel == null ? 1 : z4 ? 4 : 3;
        schemaTypeImpl.setBaseTypeRef(schemaTypeImpl2.getRef());
        schemaTypeImpl.setBaseDepth(schemaTypeImpl2.getBaseDepth() + 1);
        schemaTypeImpl.setDerivationType(1);
        schemaTypeImpl.setComplexTypeVariety(i10);
        schemaTypeImpl.setContentModel(schemaParticleTranslateContentModel, schemaAttributeModelImpl, mapBuildContentPropertyModelByQName, mapBuildAttributePropertyModelByQName, z10);
        schemaTypeImpl.setAnonymousTypeRefs(makeRefArray(arrayList));
        schemaTypeImpl.setWildcardSummary(wildcardResultSummarizeEltWildcards.typedWildcards, wildcardResultSummarizeEltWildcards.hasWildcards, wildcardResultSummarizeAttrWildcards.typedWildcards, wildcardResultSummarizeAttrWildcards.hasWildcards);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void resolveComplexType(SchemaTypeImpl schemaTypeImpl) {
        boolean zContains;
        boolean z4;
        boolean z7;
        boolean z10;
        boolean z11;
        boolean zContains2;
        SimpleContentDocument.SimpleContent simpleContent;
        ComplexType complexType = (ComplexType) schemaTypeImpl.getParseObject();
        StscState stscState = StscState.get();
        SchemaDocument.Schema schema = getSchema(complexType);
        boolean z12 = complexType.isSetAbstract() ? complexType.getAbstract() : false;
        Object obj = complexType.isSetFinal() ? complexType.getFinal() : (schema == null || !schema.isSetFinalDefault()) ? null : schema.getFinalDefault();
        if (obj == null) {
            zContains = false;
            z10 = zContains;
            z7 = z10;
            z4 = z7;
        } else if ((obj instanceof String) && obj.equals("#all")) {
            zContains = true;
            z10 = zContains;
            z7 = z10;
            z4 = z7;
        } else {
            if (obj instanceof List) {
                List list = (List) obj;
                zContains = list.contains("extension");
                if (list.contains("restriction")) {
                    z7 = false;
                    z4 = false;
                    z10 = true;
                } else {
                    z10 = false;
                    z7 = z10;
                    z4 = z7;
                }
            }
            zContains = false;
            z10 = zContains;
            z7 = z10;
            z4 = z7;
        }
        schemaTypeImpl.setAbstractFinal(z12, zContains, z10, z7, z4);
        Object block = complexType.isSetBlock() ? complexType.getBlock() : (schema == null || !schema.isSetBlockDefault()) ? null : schema.getBlockDefault();
        if (block == null) {
            z11 = false;
            zContains2 = z11;
        } else if ((block instanceof String) && block.equals("#all")) {
            z11 = true;
            zContains2 = z11;
        } else {
            if (block instanceof List) {
                List list2 = (List) block;
                zContains2 = list2.contains("extension");
                z11 = list2.contains("restriction");
            }
            z11 = false;
            zContains2 = z11;
        }
        schemaTypeImpl.setBlock(zContains2, z11);
        ComplexContentDocument.ComplexContent complexContent = complexType.getComplexContent();
        SimpleContentDocument.SimpleContent simpleContent2 = complexType.getSimpleContent();
        if ((complexContent != null ? 1 : 0) + (simpleContent2 != null ? 1 : 0) + (getContentModel(complexType) != null ? 1 : 0) > 1) {
            stscState.error("A complex type must define either a content model, or a simpleContent or complexContent derivation: more than one found.", 26, complexType);
            simpleContent = (complexContent == null || simpleContent2 == null) ? simpleContent2 : null;
        }
        if (complexContent != null) {
            if (complexContent.getExtension() != null && complexContent.getRestriction() != null) {
                stscState.error("Restriction conflicts with extension", 26, complexContent.getRestriction());
            }
            boolean mixed = complexContent.isSetMixed() ? complexContent.getMixed() : complexType.getMixed();
            if (complexContent.getExtension() != null) {
                resolveCcExtension(schemaTypeImpl, complexContent.getExtension(), mixed);
                return;
            } else if (complexContent.getRestriction() != null) {
                resolveCcRestriction(schemaTypeImpl, complexContent.getRestriction(), mixed);
                return;
            } else {
                stscState.error("Missing restriction or extension", 27, complexContent);
                resolveErrorType(schemaTypeImpl);
                return;
            }
        }
        if (simpleContent == null) {
            resolveBasicComplexType(schemaTypeImpl);
            return;
        }
        if (simpleContent.getExtension() != null && simpleContent.getRestriction() != null) {
            stscState.error("Restriction conflicts with extension", 26, simpleContent.getRestriction());
        }
        if (simpleContent.getExtension() != null) {
            resolveScExtension(schemaTypeImpl, simpleContent.getExtension());
        } else if (simpleContent.getRestriction() != null) {
            resolveScRestriction(schemaTypeImpl, simpleContent.getRestriction());
        } else {
            stscState.error("Missing restriction or extension", 27, simpleContent);
            resolveErrorType(schemaTypeImpl);
        }
    }

    public static void resolveErrorType(SchemaTypeImpl schemaTypeImpl) {
        throw new RuntimeException("This type of error recovery not yet implemented.");
    }

    public static void resolveScExtension(SchemaTypeImpl schemaTypeImpl, SimpleExtensionType simpleExtensionType) {
        SchemaTypeImpl schemaTypeImplFindGlobalType;
        StscState stscState = StscState.get();
        String targetNamespace = schemaTypeImpl.getTargetNamespace();
        boolean z4 = schemaTypeImpl.getChameleonNamespace() != null;
        if (simpleExtensionType.getBase() == null) {
            stscState.error("A simpleContent extension must define a base type", 28, simpleExtensionType);
            schemaTypeImplFindGlobalType = BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
        } else {
            if (schemaTypeImpl.isRedefinition()) {
                schemaTypeImplFindGlobalType = stscState.findRedefinedGlobalType(simpleExtensionType.getBase(), schemaTypeImpl.getChameleonNamespace(), schemaTypeImpl);
                if (schemaTypeImplFindGlobalType != null && !schemaTypeImplFindGlobalType.getName().equals(schemaTypeImpl.getName())) {
                    stscState.error(XmlErrorCodes.SCHEMA_REDEFINE$SAME_TYPE, new Object[]{"<simpleType>", QNameHelper.pretty(schemaTypeImplFindGlobalType.getName()), QNameHelper.pretty(schemaTypeImpl.getName())}, simpleExtensionType);
                }
            } else {
                schemaTypeImplFindGlobalType = stscState.findGlobalType(simpleExtensionType.getBase(), schemaTypeImpl.getChameleonNamespace(), targetNamespace);
            }
            if (schemaTypeImplFindGlobalType == null) {
                stscState.notFoundError(simpleExtensionType.getBase(), 0, simpleExtensionType.xgetBase(), true);
                schemaTypeImplFindGlobalType = BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
            }
        }
        StscResolver.resolveType(schemaTypeImplFindGlobalType);
        if (!schemaTypeImplFindGlobalType.isSimpleType() && schemaTypeImplFindGlobalType.getContentType() != 2) {
            stscState.error(XmlErrorCodes.SCHEMA_COMPLEX_TYPE$SIMPLE_CONTENT, new Object[]{QNameHelper.pretty(schemaTypeImplFindGlobalType.getName())}, simpleExtensionType);
            schemaTypeImplFindGlobalType = BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
        }
        SchemaTypeImpl schemaTypeImpl2 = schemaTypeImplFindGlobalType;
        if (schemaTypeImpl2 != null && schemaTypeImpl2.finalExtension()) {
            stscState.error(XmlErrorCodes.COMPLEX_TYPE_EXTENSION$FINAL, new Object[]{QNameHelper.pretty(schemaTypeImpl2.getName()), QNameHelper.pretty(schemaTypeImpl.getName())}, simpleExtensionType.xgetBase());
        }
        ArrayList arrayList = new ArrayList();
        SchemaAttributeModelImpl schemaAttributeModelImpl = new SchemaAttributeModelImpl(schemaTypeImpl2.getAttributeModel());
        translateAttributeModel(simpleExtensionType, targetNamespace, z4, schemaTypeImpl.getAttFormDefault(), arrayList, schemaTypeImpl, null, schemaAttributeModelImpl, schemaTypeImpl2, true, null);
        WildcardResult wildcardResultSummarizeAttrWildcards = summarizeAttrWildcards(schemaAttributeModelImpl);
        Map mapBuildAttributePropertyModelByQName = buildAttributePropertyModelByQName(schemaAttributeModelImpl, schemaTypeImpl);
        schemaTypeImpl.setBaseTypeRef(schemaTypeImpl2.getRef());
        schemaTypeImpl.setBaseDepth(schemaTypeImpl2.getBaseDepth() + 1);
        schemaTypeImpl.setContentBasedOnTypeRef(schemaTypeImpl2.getRef());
        schemaTypeImpl.setDerivationType(2);
        schemaTypeImpl.setAnonymousTypeRefs(makeRefArray(arrayList));
        schemaTypeImpl.setWildcardSummary(QNameSet.EMPTY, false, wildcardResultSummarizeAttrWildcards.typedWildcards, wildcardResultSummarizeAttrWildcards.hasWildcards);
        schemaTypeImpl.setComplexTypeVariety(2);
        schemaTypeImpl.setContentModel(null, schemaAttributeModelImpl, null, mapBuildAttributePropertyModelByQName, false);
        schemaTypeImpl.setSimpleTypeVariety(schemaTypeImpl2.getSimpleVariety());
        schemaTypeImpl.setPrimitiveTypeRef(schemaTypeImpl2.getPrimitiveType() == null ? null : schemaTypeImpl2.getPrimitiveType().getRef());
        int simpleVariety = schemaTypeImpl.getSimpleVariety();
        if (simpleVariety == 2) {
            schemaTypeImpl.setUnionMemberTypeRefs(makeRefArray(Arrays.asList(schemaTypeImpl2.getUnionMemberTypes())));
        } else if (simpleVariety == 3) {
            schemaTypeImpl.setListItemTypeRef(schemaTypeImpl2.getListItemType().getRef());
        }
        StscSimpleTypeResolver.resolveFacets(schemaTypeImpl, null, schemaTypeImpl2);
        StscSimpleTypeResolver.resolveFundamentalFacets(schemaTypeImpl);
    }

    public static void resolveScRestriction(SchemaTypeImpl schemaTypeImpl, SimpleRestrictionType simpleRestrictionType) {
        SchemaTypeImpl schemaTypeImplFindGlobalType;
        SchemaTypeImpl schemaTypeImpl2;
        StscState stscState = StscState.get();
        String targetNamespace = schemaTypeImpl.getTargetNamespace();
        boolean z4 = schemaTypeImpl.getChameleonNamespace() != null;
        ArrayList arrayList = new ArrayList();
        SchemaTypeImpl schemaTypeImplTranslateAnonymousSimpleType = simpleRestrictionType.getSimpleType() != null ? StscTranslator.translateAnonymousSimpleType(simpleRestrictionType.getSimpleType(), targetNamespace, z4, schemaTypeImpl.getElemFormDefault(), schemaTypeImpl.getAttFormDefault(), arrayList, schemaTypeImpl) : null;
        if (simpleRestrictionType.getBase() == null) {
            stscState.error("A simpleContent restriction must define a base type", 28, simpleRestrictionType);
            schemaTypeImplFindGlobalType = BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
        } else {
            if (schemaTypeImpl.isRedefinition()) {
                schemaTypeImplFindGlobalType = stscState.findRedefinedGlobalType(simpleRestrictionType.getBase(), schemaTypeImpl.getChameleonNamespace(), schemaTypeImpl);
                if (schemaTypeImplFindGlobalType != null && !schemaTypeImplFindGlobalType.getName().equals(schemaTypeImpl.getName())) {
                    stscState.error(XmlErrorCodes.SCHEMA_REDEFINE$SAME_TYPE, new Object[]{"<simpleType>", QNameHelper.pretty(schemaTypeImplFindGlobalType.getName()), QNameHelper.pretty(schemaTypeImpl.getName())}, simpleRestrictionType);
                }
            } else {
                schemaTypeImplFindGlobalType = stscState.findGlobalType(simpleRestrictionType.getBase(), schemaTypeImpl.getChameleonNamespace(), targetNamespace);
            }
            if (schemaTypeImplFindGlobalType == null) {
                stscState.notFoundError(simpleRestrictionType.getBase(), 0, simpleRestrictionType.xgetBase(), true);
                schemaTypeImplFindGlobalType = BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
            }
        }
        StscResolver.resolveType(schemaTypeImplFindGlobalType);
        if (schemaTypeImplTranslateAnonymousSimpleType != null) {
            StscResolver.resolveType(schemaTypeImplTranslateAnonymousSimpleType);
            schemaTypeImpl2 = schemaTypeImplTranslateAnonymousSimpleType;
        } else {
            schemaTypeImpl2 = schemaTypeImplFindGlobalType;
        }
        if (schemaTypeImplFindGlobalType.isSimpleType()) {
            stscState.recover(XmlErrorCodes.COMPLEX_TYPE_PROPERTIES$SIMPLE_TYPE_EXTENSION, new Object[]{QNameHelper.pretty(schemaTypeImplFindGlobalType.getName())}, simpleRestrictionType);
            schemaTypeImplFindGlobalType = BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
        } else if (schemaTypeImplFindGlobalType.getContentType() != 2 && schemaTypeImpl2 == null) {
            schemaTypeImplFindGlobalType = BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
        }
        SchemaTypeImpl schemaTypeImpl3 = schemaTypeImplFindGlobalType;
        if (schemaTypeImpl3 != null && schemaTypeImpl3.finalRestriction()) {
            stscState.error(XmlErrorCodes.COMPLEX_TYPE_RESTRICTION$FINAL, new Object[]{QNameHelper.pretty(schemaTypeImpl3.getName()), QNameHelper.pretty(schemaTypeImpl.getName())}, simpleRestrictionType.xgetBase());
        }
        SchemaAttributeModelImpl schemaAttributeModelImpl = schemaTypeImpl3 == null ? new SchemaAttributeModelImpl() : new SchemaAttributeModelImpl(schemaTypeImpl3.getAttributeModel());
        SchemaTypeImpl schemaTypeImpl4 = schemaTypeImpl2;
        translateAttributeModel(simpleRestrictionType, targetNamespace, z4, schemaTypeImpl.getAttFormDefault(), arrayList, schemaTypeImpl, null, schemaAttributeModelImpl, schemaTypeImpl3, false, null);
        WildcardResult wildcardResultSummarizeAttrWildcards = summarizeAttrWildcards(schemaAttributeModelImpl);
        Map mapBuildAttributePropertyModelByQName = buildAttributePropertyModelByQName(schemaAttributeModelImpl, schemaTypeImpl);
        schemaTypeImpl.setBaseTypeRef(schemaTypeImpl3.getRef());
        schemaTypeImpl.setBaseDepth(schemaTypeImpl3.getBaseDepth() + 1);
        schemaTypeImpl.setContentBasedOnTypeRef(schemaTypeImpl4.getRef());
        schemaTypeImpl.setDerivationType(1);
        schemaTypeImpl.setAnonymousTypeRefs(makeRefArray(arrayList));
        schemaTypeImpl.setWildcardSummary(QNameSet.EMPTY, false, wildcardResultSummarizeAttrWildcards.typedWildcards, wildcardResultSummarizeAttrWildcards.hasWildcards);
        schemaTypeImpl.setComplexTypeVariety(2);
        schemaTypeImpl.setContentModel(null, schemaAttributeModelImpl, null, mapBuildAttributePropertyModelByQName, false);
        schemaTypeImpl.setSimpleTypeVariety(schemaTypeImpl4.getSimpleVariety());
        schemaTypeImpl.setPrimitiveTypeRef(schemaTypeImpl4.getPrimitiveType() != null ? schemaTypeImpl4.getPrimitiveType().getRef() : null);
        int simpleVariety = schemaTypeImpl.getSimpleVariety();
        if (simpleVariety == 2) {
            schemaTypeImpl.setUnionMemberTypeRefs(makeRefArray(Arrays.asList(schemaTypeImpl4.getUnionMemberTypes())));
        } else if (simpleVariety == 3) {
            schemaTypeImpl.setListItemTypeRef(schemaTypeImpl4.getListItemType().getRef());
        }
        StscSimpleTypeResolver.resolveFacets(schemaTypeImpl, simpleRestrictionType, schemaTypeImpl4);
        StscSimpleTypeResolver.resolveFundamentalFacets(schemaTypeImpl);
    }

    public static WildcardResult summarizeAttrWildcards(SchemaAttributeModel schemaAttributeModel) {
        return schemaAttributeModel.getWildcardProcess() == 0 ? new WildcardResult(QNameSet.EMPTY, false) : schemaAttributeModel.getWildcardProcess() == 3 ? new WildcardResult(QNameSet.EMPTY, true) : new WildcardResult(schemaAttributeModel.getWildcardSet(), true);
    }

    public static WildcardResult summarizeEltWildcards(SchemaParticle schemaParticle) {
        if (schemaParticle == null) {
            return new WildcardResult(QNameSet.EMPTY, false);
        }
        int particleType = schemaParticle.getParticleType();
        if (particleType != 1 && particleType != 2 && particleType != 3) {
            if (particleType != 5) {
                return new WildcardResult(QNameSet.EMPTY, false);
            }
            return new WildcardResult(schemaParticle.getWildcardProcess() == 3 ? QNameSet.EMPTY : schemaParticle.getWildcardSet(), true);
        }
        QNameSetBuilder qNameSetBuilder = new QNameSetBuilder();
        boolean z4 = false;
        for (int i10 = 0; i10 < schemaParticle.countOfParticleChild(); i10++) {
            WildcardResult wildcardResultSummarizeEltWildcards = summarizeEltWildcards(schemaParticle.getParticleChild(i10));
            qNameSetBuilder.addAll(wildcardResultSummarizeEltWildcards.typedWildcards);
            z4 |= wildcardResultSummarizeEltWildcards.hasWildcards;
        }
        return new WildcardResult(qNameSetBuilder.toQNameSet(), z4);
    }

    public static int translateAttributeCode(QName qName) {
        Integer num = (Integer) attributeCodeMap.get(qName);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:130:0x02a4 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x003a. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0123  */
    /* JADX WARN: Type inference failed for: r11v1, types: [org.apache.xmlbeans.impl.schema.StscState] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.apache.xmlbeans.impl.schema.StscState] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void translateAttributeModel(XmlObject xmlObject, String str, boolean z4, String str2, List list, SchemaType schemaType, Set set, SchemaAttributeModelImpl schemaAttributeModelImpl, SchemaType schemaType2, boolean z7, SchemaAttributeGroupImpl schemaAttributeGroupImpl) {
        SchemaAttributeModel schemaAttributeModel;
        Set set2;
        SchemaAttributeModelImpl schemaAttributeModelImpl2;
        boolean z10;
        List list2;
        int i10;
        SchemaAttributeGroupImpl schemaAttributeGroupImplFindAttributeGroup;
        boolean z11;
        SchemaAttributeGroupImpl schemaAttributeGroupImpl2;
        String str3;
        boolean z12;
        ?? r11;
        String str4 = str;
        List list3 = list;
        SchemaAttributeModelImpl schemaAttributeModelImpl3 = schemaAttributeModelImpl;
        SchemaAttributeGroupImpl schemaAttributeGroupImpl3 = schemaAttributeGroupImpl;
        StscState stscState = StscState.get();
        Set hashSet = set == null ? new HashSet() : set;
        Object[] objArr = null;
        SchemaAttributeModel attributeModel = schemaType2 != null ? schemaType2.getAttributeModel() : null;
        XmlCursor xmlCursorNewCursor = xmlObject.newCursor();
        boolean firstChild = xmlCursorNewCursor.toFirstChild();
        boolean z13 = false;
        boolean z14 = z4;
        boolean z15 = false;
        boolean z16 = false;
        ?? r42 = stscState;
        while (firstChild) {
            switch (translateAttributeCode(xmlCursorNewCursor.getName())) {
                case 100:
                    Attribute attribute = (Attribute) xmlCursorNewCursor.getObject();
                    schemaAttributeModel = attributeModel;
                    set2 = hashSet;
                    boolean z17 = z14;
                    ?? r112 = r42;
                    schemaAttributeModelImpl2 = schemaAttributeModelImpl3;
                    z10 = z14;
                    list2 = list3;
                    SchemaLocalAttributeImpl schemaLocalAttributeImplTranslateAttribute = StscTranslator.translateAttribute(attribute, str, str2, z17, list, schemaType, schemaAttributeModel, true);
                    r11 = r112;
                    if (schemaLocalAttributeImplTranslateAttribute != null) {
                        if (set2.contains(schemaLocalAttributeImplTranslateAttribute.getName())) {
                            r112.error(XmlErrorCodes.COMPLEX_TYPE_PROPERTIES$DUPLICATE_ATTRIBUTE, new Object[]{QNameHelper.pretty(schemaLocalAttributeImplTranslateAttribute.getName()), QNameHelper.pretty(schemaType.getName())}, attribute.xgetName());
                            r11 = r112;
                        } else {
                            set2.add(schemaLocalAttributeImplTranslateAttribute.getName());
                            if (schemaAttributeModel == null) {
                                i10 = 1;
                                if (schemaLocalAttributeImplTranslateAttribute.getUse() == i10) {
                                    schemaAttributeModelImpl2.addAttribute(schemaLocalAttributeImplTranslateAttribute);
                                } else {
                                    SchemaType type = schemaLocalAttributeImplTranslateAttribute.getType();
                                    if (list2 != null && list2.contains(type)) {
                                        list2.remove(type);
                                    }
                                }
                                r11 = r112;
                                if (schemaLocalAttributeImplTranslateAttribute.getDefaultText() != null) {
                                    r11 = r112;
                                    if (!schemaLocalAttributeImplTranslateAttribute.isFixed()) {
                                        r11 = r112;
                                        if (schemaLocalAttributeImplTranslateAttribute.getUse() != 2) {
                                            r112.error(XmlErrorCodes.SCHEMA_ATTR$DEFAULT_AND_USE_OPTIONAL, new Object[]{QNameHelper.pretty(schemaLocalAttributeImplTranslateAttribute.getName())}, attribute);
                                            r11 = r112;
                                        }
                                    }
                                }
                            } else {
                                SchemaLocalAttribute attribute2 = schemaAttributeModel.getAttribute(schemaLocalAttributeImplTranslateAttribute.getName());
                                if (attribute2 == null) {
                                    if (!z7 && !schemaAttributeModel.getWildcardSet().contains(schemaLocalAttributeImplTranslateAttribute.getName())) {
                                        r112.error(XmlErrorCodes.COMPLEX_TYPE_RESTRICTION$ATTR_IN_BASE_WILDCARD_SET, new Object[]{QNameHelper.pretty(schemaLocalAttributeImplTranslateAttribute.getName()), QNameHelper.pretty(schemaType.getName())}, attribute);
                                    }
                                } else if (z7) {
                                    i10 = 1;
                                    if (schemaLocalAttributeImplTranslateAttribute.getUse() == 1) {
                                        r112.error("An extension cannot prohibit an attribute from the base type; use restriction instead.", 37, attribute.xgetUse());
                                    }
                                    if (schemaLocalAttributeImplTranslateAttribute.getUse() == i10) {
                                    }
                                    r11 = r112;
                                    if (schemaLocalAttributeImplTranslateAttribute.getDefaultText() != null) {
                                    }
                                } else {
                                    if (schemaLocalAttributeImplTranslateAttribute.getUse() != 3) {
                                        if (attribute2.getUse() == 3) {
                                            r112.error(XmlErrorCodes.COMPLEX_TYPE_RESTRICTION$ATTR_REQUIRED, new Object[]{QNameHelper.pretty(schemaLocalAttributeImplTranslateAttribute.getName()), QNameHelper.pretty(schemaType.getName())}, attribute);
                                        }
                                        i10 = 1;
                                        if (schemaLocalAttributeImplTranslateAttribute.getUse() == 1) {
                                            schemaAttributeModelImpl2.removeProhibitedAttribute(schemaLocalAttributeImplTranslateAttribute.getName());
                                        }
                                    }
                                    if (schemaLocalAttributeImplTranslateAttribute.getUse() == i10) {
                                    }
                                    r11 = r112;
                                    if (schemaLocalAttributeImplTranslateAttribute.getDefaultText() != null) {
                                    }
                                }
                                i10 = 1;
                                if (schemaLocalAttributeImplTranslateAttribute.getUse() == i10) {
                                }
                                r11 = r112;
                                if (schemaLocalAttributeImplTranslateAttribute.getDefaultText() != null) {
                                }
                            }
                        }
                    }
                    z12 = z10;
                    break;
                case 101:
                    AttributeGroupRef attributeGroupRef = (AttributeGroupRef) xmlCursorNewCursor.getObject();
                    QName ref = attributeGroupRef.getRef();
                    if (ref != null) {
                        if (schemaAttributeGroupImpl3 != null) {
                            schemaAttributeGroupImplFindAttributeGroup = r42.findRedefinedAttributeGroup(ref, z14 ? str4 : objArr, schemaAttributeGroupImpl3);
                            if (schemaAttributeGroupImplFindAttributeGroup != null && schemaAttributeGroupImpl.getName().equals(schemaAttributeGroupImplFindAttributeGroup.getName())) {
                                if (z15) {
                                    r42.error(XmlErrorCodes.SCHEMA_REDEFINE$ATTR_GROUP_SELF_REF, new Object[]{QNameHelper.pretty(schemaAttributeGroupImpl.getName())}, attributeGroupRef);
                                }
                                z11 = true;
                            }
                            schemaAttributeGroupImpl2 = schemaAttributeGroupImplFindAttributeGroup;
                            if (schemaAttributeGroupImpl2 != null) {
                                r42.notFoundError(ref, 4, attributeGroupRef.xgetRef(), true);
                            } else if (!r42.isProcessing(schemaAttributeGroupImpl2)) {
                                if (schemaAttributeGroupImpl2.getTargetNamespace() != null) {
                                    String targetNamespace = schemaAttributeGroupImpl2.getTargetNamespace();
                                    z14 = schemaAttributeGroupImpl2.getChameleonNamespace() != null ? true : z13;
                                    str3 = targetNamespace;
                                } else {
                                    str3 = str4;
                                }
                                boolean z18 = z14;
                                r42.startProcessing(schemaAttributeGroupImpl2);
                                set2 = hashSet;
                                translateAttributeModel(schemaAttributeGroupImpl2.getParseObject(), str3, z18, schemaAttributeGroupImpl2.getFormDefault(), list, schemaType, set2, schemaAttributeModelImpl, schemaType2, z7, schemaAttributeGroupImpl2.isRedefinition() ? schemaAttributeGroupImpl2 : null);
                                r42.finishProcessing(schemaAttributeGroupImpl2);
                                z12 = z18;
                                schemaAttributeModel = attributeModel;
                                z15 = z11;
                                r11 = r42;
                                schemaAttributeModelImpl2 = schemaAttributeModelImpl3;
                                list2 = list3;
                            } else {
                                r42.error(XmlErrorCodes.SCHEMA_ATTR_GROUP$SELF_REF, new Object[]{QNameHelper.pretty(schemaAttributeGroupImpl2.getName())}, schemaAttributeGroupImpl2.getParseObject());
                            }
                            schemaAttributeModel = attributeModel;
                            z15 = z11;
                            set2 = hashSet;
                            r11 = r42;
                            schemaAttributeModelImpl2 = schemaAttributeModelImpl3;
                            z12 = z14;
                            list2 = list3;
                        } else {
                            schemaAttributeGroupImplFindAttributeGroup = r42.findAttributeGroup(ref, z14 ? str4 : null, str4);
                        }
                        z11 = z15;
                        schemaAttributeGroupImpl2 = schemaAttributeGroupImplFindAttributeGroup;
                        if (schemaAttributeGroupImpl2 != null) {
                        }
                        schemaAttributeModel = attributeModel;
                        z15 = z11;
                        set2 = hashSet;
                        r11 = r42;
                        schemaAttributeModelImpl2 = schemaAttributeModelImpl3;
                        z12 = z14;
                        list2 = list3;
                    } else {
                        r42.error("Attribute group reference must have a ref attribute", 39, attributeGroupRef);
                        schemaAttributeModel = attributeModel;
                        set2 = hashSet;
                        r11 = r42;
                        schemaAttributeModelImpl2 = schemaAttributeModelImpl3;
                        z10 = z14;
                        list2 = list3;
                        z12 = z10;
                    }
                    break;
                case 102:
                    Wildcard wildcard = (Wildcard) xmlCursorNewCursor.getObject();
                    if (!z16) {
                        NamespaceList namespaceListXgetNamespace = wildcard.xgetNamespace();
                        String stringValue = namespaceListXgetNamespace == null ? "##any" : namespaceListXgetNamespace.getStringValue();
                        QNameSet qNameSetForWildcardNamespaceString = QNameSet.forWildcardNamespaceString(stringValue, str4);
                        if (attributeModel == null || z7) {
                            int iTranslateWildcardProcess = translateWildcardProcess(wildcard.xgetProcessContents());
                            if (schemaAttributeModelImpl.getWildcardProcess() == 0) {
                                schemaAttributeModelImpl3.setWildcardSet(qNameSetForWildcardNamespaceString);
                                schemaAttributeModelImpl3.setWildcardProcess(iTranslateWildcardProcess);
                            } else if (z7) {
                                schemaAttributeModelImpl3.setWildcardSet(qNameSetForWildcardNamespaceString.union(schemaAttributeModelImpl.getWildcardSet()));
                                schemaAttributeModelImpl3.setWildcardProcess(iTranslateWildcardProcess);
                            } else {
                                schemaAttributeModelImpl3.setWildcardSet(qNameSetForWildcardNamespaceString.intersect(schemaAttributeModelImpl.getWildcardSet()));
                            }
                            schemaAttributeModel = attributeModel;
                            set2 = hashSet;
                            schemaAttributeModelImpl2 = schemaAttributeModelImpl3;
                            z12 = z14;
                            z16 = true;
                            r11 = r42;
                            list2 = list3;
                        } else {
                            if (attributeModel.getWildcardSet() == null) {
                                r42.error(XmlErrorCodes.COMPLEX_TYPE_RESTRICTION$BASE_HAS_ATTR_WILDCARD, objArr, wildcard);
                            } else if (!attributeModel.getWildcardSet().containsAll(qNameSetForWildcardNamespaceString)) {
                                r42.error(XmlErrorCodes.COMPLEX_TYPE_RESTRICTION$ATTR_WILDCARD_SUBSET, new Object[]{stringValue}, wildcard);
                            }
                            schemaAttributeModel = attributeModel;
                            set2 = hashSet;
                            schemaAttributeModelImpl2 = schemaAttributeModelImpl3;
                            z12 = z14;
                            z16 = true;
                            r11 = r42;
                            list2 = list3;
                        }
                    } else {
                        r42.error("Only one attribute wildcard allowed", 38, wildcard);
                        schemaAttributeModel = attributeModel;
                        set2 = hashSet;
                        r11 = r42;
                        schemaAttributeModelImpl2 = schemaAttributeModelImpl3;
                        z10 = z14;
                        list2 = list3;
                        z12 = z10;
                    }
                    break;
                default:
                    schemaAttributeModel = attributeModel;
                    set2 = hashSet;
                    r11 = r42;
                    schemaAttributeModelImpl2 = schemaAttributeModelImpl3;
                    z10 = z14;
                    list2 = list3;
                    z12 = z10;
                    break;
            }
            schemaAttributeGroupImpl3 = schemaAttributeGroupImpl;
            schemaAttributeModelImpl3 = schemaAttributeModelImpl2;
            list3 = list2;
            r42 = r11;
            hashSet = set2;
            objArr = null;
            z13 = false;
            str4 = str;
            z14 = z12;
            firstChild = xmlCursorNewCursor.toNextSibling();
            attributeModel = schemaAttributeModel;
        }
        SchemaAttributeModelImpl schemaAttributeModelImpl4 = schemaAttributeModelImpl3;
        if (z7 || z16) {
            return;
        }
        schemaAttributeModelImpl4.setWildcardSet(null);
        schemaAttributeModelImpl4.setWildcardProcess(0);
    }

    public static SchemaParticle translateContentModel(SchemaType schemaType, XmlObject xmlObject, String str, boolean z4, String str2, String str3, int i10, List list, Map map, boolean z7, RedefinitionForGroup redefinitionForGroup) {
        boolean z10;
        String elemFormDefault;
        String attFormDefault;
        SchemaModelGroupImpl schemaModelGroupImplFindModelGroup;
        String str4;
        String str5;
        BigInteger bigIntegerExtractMinOccurs;
        SchemaModelGroupImpl schemaModelGroupImpl;
        String str6;
        SchemaParticleImpl schemaParticleImpl;
        BigInteger bigIntegerExtractMaxOccurs;
        XmlObject xmlObject2;
        boolean z11;
        RedefinitionForGroup redefinitionForGroup2;
        SchemaModelGroupImpl schemaModelGroupImpl2;
        SchemaParticleImpl schemaParticleImpl2;
        SchemaParticleImpl schemaParticleImpl3;
        SchemaModelGroupImpl schemaModelGroupImpl3;
        String str7;
        ArrayList arrayList;
        XmlObject xmlObject3 = xmlObject;
        String str8 = str;
        int iTranslateParticleCode = i10;
        if (xmlObject3 == null || iTranslateParticleCode == 0) {
            return null;
        }
        StscState stscState = StscState.get();
        if (!$assertionsDisabled && iTranslateParticleCode == 0) {
            throw new AssertionError();
        }
        if (iTranslateParticleCode == 4) {
            if (!z7) {
                stscState.error("Must be a sequence, choice or all here", 32, xmlObject3);
            }
            LocalElement localElement = (LocalElement) xmlObject3;
            SchemaLocalElementImpl schemaLocalElementImplTranslateElement = StscTranslator.translateElement(localElement, str, z4, str2, str3, list, schemaType);
            if (schemaLocalElementImplTranslateElement == null) {
                return null;
            }
            bigIntegerExtractMinOccurs = extractMinOccurs(localElement.xgetMinOccurs());
            bigIntegerExtractMaxOccurs = extractMaxOccurs(localElement.xgetMaxOccurs());
            SchemaType schemaType2 = (SchemaType) map.get(schemaLocalElementImplTranslateElement.getName());
            if (schemaType2 == null) {
                map.put(schemaLocalElementImplTranslateElement.getName(), schemaLocalElementImplTranslateElement.getType());
            } else if (!schemaLocalElementImplTranslateElement.getType().equals(schemaType2)) {
                stscState.error(XmlErrorCodes.ELEM_CONSISTANT, new Object[]{QNameHelper.pretty(schemaLocalElementImplTranslateElement.getName())}, xmlObject3);
                return null;
            }
            z10 = z4;
            str4 = str2;
            str5 = str3;
            xmlObject2 = xmlObject3;
            str6 = str8;
            schemaModelGroupImpl = null;
            z11 = false;
            schemaParticleImpl = schemaLocalElementImplTranslateElement;
        } else if (iTranslateParticleCode == 5) {
            if (!z7) {
                stscState.error("Must be a sequence, choice or all here", 32, xmlObject3);
            }
            AnyDocument.Any any = (AnyDocument.Any) xmlObject3;
            SchemaParticleImpl schemaParticleImpl4 = new SchemaParticleImpl();
            schemaParticleImpl4.setParticleType(5);
            NamespaceList namespaceListXgetNamespace = any.xgetNamespace();
            schemaParticleImpl4.setWildcardSet(namespaceListXgetNamespace == null ? QNameSet.ALL : QNameSet.forWildcardNamespaceString(namespaceListXgetNamespace.getStringValue(), str8));
            schemaParticleImpl4.setWildcardProcess(translateWildcardProcess(any.xgetProcessContents()));
            bigIntegerExtractMinOccurs = extractMinOccurs(any.xgetMinOccurs());
            z10 = z4;
            str4 = str2;
            str5 = str3;
            xmlObject2 = xmlObject3;
            str6 = str8;
            schemaModelGroupImpl = null;
            z11 = false;
            schemaParticleImpl = schemaParticleImpl4;
            bigIntegerExtractMaxOccurs = extractMaxOccurs(any.xgetMaxOccurs());
        } else {
            Group group = (Group) xmlObject3;
            SchemaParticleImpl schemaParticleImpl5 = new SchemaParticleImpl();
            BigInteger bigIntegerExtractMinOccurs2 = extractMinOccurs(group.xgetMinOccurs());
            BigInteger bigIntegerExtractMaxOccurs2 = extractMaxOccurs(group.xgetMaxOccurs());
            if (iTranslateParticleCode == 100) {
                QName ref = group.getRef();
                if (ref == null) {
                    stscState.error("Group reference must have a ref attribute", 33, xmlObject3);
                    return null;
                }
                if (redefinitionForGroup != null) {
                    schemaModelGroupImplFindModelGroup = stscState.findRedefinedModelGroup(ref, z4 ? str8 : null, redefinitionForGroup.getGroup());
                    if (schemaModelGroupImplFindModelGroup != null && schemaModelGroupImplFindModelGroup.getName().equals(redefinitionForGroup.getGroup().getName())) {
                        if (redefinitionForGroup.isSeenRedefinition()) {
                            stscState.error(XmlErrorCodes.SCHEMA_REDEFINE$GROUP_SELF_REF, new Object[]{QNameHelper.pretty(schemaModelGroupImplFindModelGroup.getName())}, xmlObject3);
                        }
                        BigInteger bigInteger = BigInteger.ONE;
                        if (!bigInteger.equals(bigIntegerExtractMaxOccurs2) || !bigInteger.equals(bigIntegerExtractMinOccurs2)) {
                            stscState.error(XmlErrorCodes.SCHEMA_REDEFINE$GROUP_SELF_REF_MIN_MAX_1, new Object[]{QNameHelper.pretty(schemaModelGroupImplFindModelGroup.getName())}, xmlObject3);
                        }
                        redefinitionForGroup.setSeenRedefinition(true);
                    }
                } else {
                    schemaModelGroupImplFindModelGroup = stscState.findModelGroup(ref, z4 ? str8 : null, str8);
                }
                if (schemaModelGroupImplFindModelGroup == null) {
                    stscState.notFoundError(ref, 6, group.xgetRef(), true);
                    return null;
                }
                if (stscState.isProcessing(schemaModelGroupImplFindModelGroup)) {
                    stscState.error(XmlErrorCodes.MODEL_GROUP_PROPERTIES$CIRCULAR, new Object[]{QNameHelper.pretty(schemaModelGroupImplFindModelGroup.getName())}, schemaModelGroupImplFindModelGroup.getParseObject());
                    return null;
                }
                XmlCursor xmlCursorNewCursor = schemaModelGroupImplFindModelGroup.getParseObject().newCursor();
                boolean firstChild = xmlCursorNewCursor.toFirstChild();
                while (true) {
                    if (!firstChild) {
                        break;
                    }
                    iTranslateParticleCode = translateParticleCode(xmlCursorNewCursor.getName());
                    if (iTranslateParticleCode != 0) {
                        xmlObject3 = (Group) xmlCursorNewCursor.getObject();
                        break;
                    }
                    firstChild = xmlCursorNewCursor.toNextSibling();
                }
                if (iTranslateParticleCode == 0) {
                    StringBuffer stringBuffer = new StringBuffer("Model group ");
                    stringBuffer.append(QNameHelper.pretty(schemaModelGroupImplFindModelGroup.getName()));
                    stringBuffer.append(" is empty");
                    stscState.error(stringBuffer.toString(), 32, schemaModelGroupImplFindModelGroup.getParseObject());
                    return null;
                }
                if (iTranslateParticleCode != 1 && iTranslateParticleCode != 3 && iTranslateParticleCode != 2) {
                    StringBuffer stringBuffer2 = new StringBuffer("Model group ");
                    stringBuffer2.append(QNameHelper.pretty(schemaModelGroupImplFindModelGroup.getName()));
                    stringBuffer2.append(" is not a sequence, all, or choice");
                    stscState.error(stringBuffer2.toString(), 32, schemaModelGroupImplFindModelGroup.getParseObject());
                }
                String targetNamespace = schemaModelGroupImplFindModelGroup.getTargetNamespace();
                if (targetNamespace != null) {
                    str8 = targetNamespace;
                }
                elemFormDefault = schemaModelGroupImplFindModelGroup.getElemFormDefault();
                attFormDefault = schemaModelGroupImplFindModelGroup.getAttFormDefault();
                z10 = schemaModelGroupImplFindModelGroup.getChameleonNamespace() != null;
            } else {
                z10 = z4;
                elemFormDefault = str2;
                attFormDefault = str3;
                schemaModelGroupImplFindModelGroup = null;
            }
            if (iTranslateParticleCode != 1 && iTranslateParticleCode != 2 && iTranslateParticleCode != 3) {
                if ($assertionsDisabled) {
                    throw new IllegalStateException();
                }
                throw new AssertionError();
            }
            schemaParticleImpl5.setParticleType(iTranslateParticleCode);
            str4 = elemFormDefault;
            str5 = attFormDefault;
            bigIntegerExtractMinOccurs = bigIntegerExtractMinOccurs2;
            schemaModelGroupImpl = schemaModelGroupImplFindModelGroup;
            str6 = str8;
            schemaParticleImpl = schemaParticleImpl5;
            bigIntegerExtractMaxOccurs = bigIntegerExtractMaxOccurs2;
            xmlObject2 = xmlObject3;
            z11 = true;
        }
        if (bigIntegerExtractMaxOccurs != null && bigIntegerExtractMinOccurs.compareTo(bigIntegerExtractMaxOccurs) > 0) {
            stscState.error(XmlErrorCodes.PARTICLE_PROPERTIES$MIN_LTE_MAX, (Object[]) null, xmlObject2);
            bigIntegerExtractMaxOccurs = bigIntegerExtractMinOccurs;
        }
        if (bigIntegerExtractMaxOccurs != null && bigIntegerExtractMaxOccurs.compareTo(BigInteger.ONE) < 0) {
            stscState.warning(XmlErrorCodes.PARTICLE_PROPERTIES$MAX_GTE_1, (Object[]) null, xmlObject2);
            list.remove(schemaParticleImpl.getType());
            return null;
        }
        schemaParticleImpl.setMinOccurs(bigIntegerExtractMinOccurs);
        schemaParticleImpl.setMaxOccurs(bigIntegerExtractMaxOccurs);
        if (schemaModelGroupImpl != null) {
            stscState.startProcessing(schemaModelGroupImpl);
            redefinitionForGroup2 = schemaModelGroupImpl.isRedefinition() ? new RedefinitionForGroup(schemaModelGroupImpl) : null;
        } else {
            redefinitionForGroup2 = redefinitionForGroup;
        }
        if (z11) {
            XmlCursor xmlCursorNewCursor2 = xmlObject2.newCursor();
            ArrayList arrayList2 = new ArrayList();
            boolean firstChild2 = xmlCursorNewCursor2.toFirstChild();
            while (firstChild2) {
                int iTranslateParticleCode2 = translateParticleCode(xmlCursorNewCursor2.getName());
                if (iTranslateParticleCode2 == 0) {
                    schemaModelGroupImpl3 = schemaModelGroupImpl;
                    schemaParticleImpl3 = schemaParticleImpl;
                    str7 = str6;
                    arrayList = arrayList2;
                } else {
                    schemaParticleImpl3 = schemaParticleImpl;
                    schemaModelGroupImpl3 = schemaModelGroupImpl;
                    str7 = str6;
                    arrayList = arrayList2;
                    addMinusPointlessParticles(arrayList, translateContentModel(schemaType, xmlCursorNewCursor2.getObject(), str6, z10, str4, str5, iTranslateParticleCode2, list, map, true, redefinitionForGroup2), schemaParticleImpl3.getParticleType());
                }
                firstChild2 = xmlCursorNewCursor2.toNextSibling();
                schemaParticleImpl = schemaParticleImpl3;
                schemaModelGroupImpl = schemaModelGroupImpl3;
                arrayList2 = arrayList;
                str6 = str7;
            }
            schemaModelGroupImpl2 = schemaModelGroupImpl;
            ArrayList arrayList3 = arrayList2;
            schemaParticleImpl2 = schemaParticleImpl;
            schemaParticleImpl2.setParticleChildren((SchemaParticle[]) arrayList3.toArray(new SchemaParticle[arrayList3.size()]));
            xmlCursorNewCursor2.dispose();
        } else {
            schemaModelGroupImpl2 = schemaModelGroupImpl;
            schemaParticleImpl2 = schemaParticleImpl;
        }
        SchemaParticle schemaParticleFilterPointlessParticlesAndVerifyAllParticles = filterPointlessParticlesAndVerifyAllParticles(schemaParticleImpl2, xmlObject2);
        if (schemaModelGroupImpl2 != null) {
            stscState.finishProcessing(schemaModelGroupImpl2);
        }
        return schemaParticleFilterPointlessParticlesAndVerifyAllParticles;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int translateParticleCode(Group group) {
        if (group == null) {
            return 0;
        }
        return translateParticleCode(group.newCursor().getName());
    }

    public static int translateWildcardProcess(Wildcard.ProcessContents processContents) {
        if (processContents == null) {
            return 1;
        }
        String stringValue = processContents.getStringValue();
        if ("lax".equals(stringValue)) {
            return 2;
        }
        return "skip".equals(stringValue) ? 3 : 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private static int translateParticleCode(QName qName) {
        Integer num = (Integer) particleCodeMap.get(qName);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static Group getContentModel(ComplexRestrictionType complexRestrictionType) {
        if (complexRestrictionType.getAll() != null) {
            return complexRestrictionType.getAll();
        }
        if (complexRestrictionType.getSequence() != null) {
            return complexRestrictionType.getSequence();
        }
        if (complexRestrictionType.getChoice() != null) {
            return complexRestrictionType.getChoice();
        }
        if (complexRestrictionType.getGroup() != null) {
            return complexRestrictionType.getGroup();
        }
        return null;
    }

    public static Group getContentModel(ExtensionType extensionType) {
        if (extensionType.getAll() != null) {
            return extensionType.getAll();
        }
        if (extensionType.getSequence() != null) {
            return extensionType.getSequence();
        }
        if (extensionType.getChoice() != null) {
            return extensionType.getChoice();
        }
        if (extensionType.getGroup() != null) {
            return extensionType.getGroup();
        }
        return null;
    }
}
