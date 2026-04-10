package org.apache.xmlbeans.impl.schema;

import A.C0542c0;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaAttributeModel;
import org.apache.xmlbeans.SchemaGlobalElement;
import org.apache.xmlbeans.SchemaIdentityConstraint;
import org.apache.xmlbeans.SchemaLocalAttribute;
import org.apache.xmlbeans.SchemaLocalElement;
import org.apache.xmlbeans.SchemaParticle;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlError;
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.common.XBeanDebug;

/* JADX INFO: loaded from: classes7.dex */
public class StscChecker {
    static final /* synthetic */ boolean $assertionsDisabled;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$schema$StscChecker;

    static {
        if (class$org$apache$xmlbeans$impl$schema$StscChecker == null) {
            class$org$apache$xmlbeans$impl$schema$StscChecker = class$("org.apache.xmlbeans.impl.schema.StscChecker");
        }
        $assertionsDisabled = true;
    }

    private static boolean blockSetOK(SchemaLocalElement schemaLocalElement, SchemaLocalElement schemaLocalElement2, Collection collection, XmlObject xmlObject) {
        if (schemaLocalElement.blockRestriction() && !schemaLocalElement2.blockRestriction()) {
            collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_RESTRICTION_NAME_AND_TYPE$DISALLOWED_SUBSTITUTIONS, new Object[]{printParticle((SchemaParticle) schemaLocalElement2), "restriction", printParticle((SchemaParticle) schemaLocalElement)}, xmlObject));
            return false;
        }
        if (schemaLocalElement.blockExtension() && !schemaLocalElement2.blockExtension()) {
            collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_RESTRICTION_NAME_AND_TYPE$DISALLOWED_SUBSTITUTIONS, new Object[]{printParticle((SchemaParticle) schemaLocalElement2), "extension", printParticle((SchemaParticle) schemaLocalElement)}, xmlObject));
            return false;
        }
        if (!schemaLocalElement.blockSubstitution() || schemaLocalElement2.blockSubstitution()) {
            return true;
        }
        collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_RESTRICTION_NAME_AND_TYPE$DISALLOWED_SUBSTITUTIONS, new Object[]{printParticle((SchemaParticle) schemaLocalElement2), "substitution", printParticle((SchemaParticle) schemaLocalElement)}, xmlObject));
        return false;
    }

    public static void checkAll() {
        StscState stscState = StscState.get();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(stscState.documentTypes()));
        arrayList.addAll(Arrays.asList(stscState.attributeTypes()));
        arrayList.addAll(Arrays.asList(stscState.redefinedGlobalTypes()));
        arrayList.addAll(Arrays.asList(stscState.globalTypes()));
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            SchemaType schemaType = (SchemaType) arrayList.get(i10);
            if (!stscState.noPvr() && !schemaType.isDocumentType()) {
                checkRestriction((SchemaTypeImpl) schemaType);
            }
            checkFields((SchemaTypeImpl) schemaType);
            arrayList.addAll(Arrays.asList(schemaType.getAnonymousTypes()));
        }
        checkSubstitutionGroups(stscState.globalElements());
    }

    private static boolean checkAllDerivationsForRestriction(SchemaType schemaType, SchemaType schemaType2, Collection collection, XmlObject xmlObject) {
        HashSet hashSet = schemaType.getSimpleVariety() == 2 ? new HashSet(Arrays.asList(schemaType.getUnionConstituentTypes())) : null;
        for (SchemaType baseType = schemaType2; !schemaType.equals(baseType) && hashSet != null && !hashSet.contains(baseType); baseType = baseType.getBaseType()) {
            if (baseType.getDerivationType() != 1) {
                collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_RESTRICTION_NAME_AND_TYPE$TYPE_RESTRICTED, new Object[]{printType(schemaType2), printType(schemaType), printType(baseType)}, xmlObject));
                return false;
            }
        }
        return true;
    }

    private static void checkElementDefaults(SchemaParticle schemaParticle, XmlObject xmlObject, SchemaType schemaType) {
        String defaultText;
        String str;
        if (schemaParticle == null) {
            return;
        }
        int particleType = schemaParticle.getParticleType();
        if (particleType == 1 || particleType == 2 || particleType == 3) {
            for (SchemaParticle schemaParticle2 : schemaParticle.getParticleChildren()) {
                checkElementDefaults(schemaParticle2, xmlObject, schemaType);
            }
            return;
        }
        if (particleType == 4 && (defaultText = schemaParticle.getDefaultText()) != null) {
            if (schemaParticle.getType().isSimpleType() || schemaParticle.getType().getContentType() == 2) {
                try {
                    XmlAnySimpleType defaultValue = schemaParticle.getDefaultValue();
                    XmlOptions xmlOptions = new XmlOptions();
                    xmlOptions.put(XmlOptions.VALIDATE_TEXT_ONLY);
                    if (!defaultValue.validate(xmlOptions)) {
                        throw new Exception();
                    }
                    SchemaPropertyImpl schemaPropertyImpl = (SchemaPropertyImpl) schemaType.getElementProperty(schemaParticle.getName());
                    if (schemaPropertyImpl == null || schemaPropertyImpl.getDefaultText() == null) {
                        return;
                    }
                    schemaPropertyImpl.setDefaultValue(new XmlValueRef(defaultValue));
                    return;
                } catch (Exception unused) {
                    str = schemaParticle.isFixed() ? "fixed" : "default";
                    XmlObject xmlObjectSelectAttribute = xmlObject.selectAttribute("", str);
                    StscState stscState = StscState.get();
                    Object[] objArr = {QNameHelper.pretty(schemaParticle.getName()), str, defaultText, QNameHelper.pretty(schemaParticle.getType().getName())};
                    if (xmlObjectSelectAttribute != null) {
                        xmlObject = xmlObjectSelectAttribute;
                    }
                    stscState.error(XmlErrorCodes.ELEM_PROPERTIES$CONSTRAINT_VALID, objArr, xmlObject);
                    return;
                }
            }
            if (schemaParticle.getType().getContentType() == 4) {
                if (schemaParticle.getType().getContentModel().isSkippable()) {
                    SchemaPropertyImpl schemaPropertyImpl2 = (SchemaPropertyImpl) schemaType.getElementProperty(schemaParticle.getName());
                    if (schemaPropertyImpl2 == null || schemaPropertyImpl2.getDefaultText() == null) {
                        return;
                    }
                    schemaPropertyImpl2.setDefaultValue(new XmlValueRef(XmlString.type.newValue(defaultText)));
                    return;
                }
                str = schemaParticle.isFixed() ? "fixed" : "default";
                XmlObject xmlObjectSelectAttribute2 = xmlObject.selectAttribute("", str);
                StscState stscState2 = StscState.get();
                Object[] objArr2 = {QNameHelper.pretty(schemaParticle.getName()), str, defaultText};
                if (xmlObjectSelectAttribute2 != null) {
                    xmlObject = xmlObjectSelectAttribute2;
                }
                stscState2.error(XmlErrorCodes.ELEM_DEFAULT_VALID$MIXED_AND_EMPTIABLE, objArr2, xmlObject);
                return;
            }
            if (schemaParticle.getType().getContentType() == 3) {
                XmlObject xmlObjectSelectAttribute3 = xmlObject.selectAttribute("", "default");
                StscState stscState3 = StscState.get();
                Object[] objArr3 = {QNameHelper.pretty(schemaParticle.getName()), defaultText, "element"};
                if (xmlObjectSelectAttribute3 != null) {
                    xmlObject = xmlObjectSelectAttribute3;
                }
                stscState3.error(XmlErrorCodes.ELEM_DEFAULT_VALID$SIMPLE_TYPE_OR_MIXED, objArr3, xmlObject);
                return;
            }
            if (schemaParticle.getType().getContentType() == 1) {
                XmlObject xmlObjectSelectAttribute4 = xmlObject.selectAttribute("", "default");
                StscState stscState4 = StscState.get();
                Object[] objArr4 = {QNameHelper.pretty(schemaParticle.getName()), defaultText, "empty"};
                if (xmlObjectSelectAttribute4 != null) {
                    xmlObject = xmlObjectSelectAttribute4;
                }
                stscState4.error(XmlErrorCodes.ELEM_DEFAULT_VALID$SIMPLE_TYPE_OR_MIXED, objArr4, xmlObject);
            }
        }
    }

    public static void checkFields(SchemaTypeImpl schemaTypeImpl) {
        if (schemaTypeImpl.isSimpleType()) {
            return;
        }
        XmlObject parseObject = schemaTypeImpl.getParseObject();
        SchemaAttributeModel attributeModel = schemaTypeImpl.getAttributeModel();
        if (attributeModel != null) {
            SchemaLocalAttribute[] attributes = attributeModel.getAttributes();
            QName name = null;
            for (int i10 = 0; i10 < attributes.length; i10++) {
                SchemaLocalAttribute schemaLocalAttribute = attributes[i10];
                XmlObject xmlObject = ((SchemaLocalAttributeImpl) schemaLocalAttribute)._parseObject;
                if (XmlID.type.isAssignableFrom(schemaLocalAttribute.getType())) {
                    if (name == null) {
                        name = attributes[i10].getName();
                    } else {
                        StscState.get().error(XmlErrorCodes.ATTR_GROUP_PROPERTIES$TWO_IDS, new Object[]{QNameHelper.pretty(name), attributes[i10].getName()}, xmlObject != null ? xmlObject : parseObject);
                    }
                    if (attributes[i10].getDefaultText() != null) {
                        StscState stscState = StscState.get();
                        if (xmlObject == null) {
                            xmlObject = parseObject;
                        }
                        stscState.error(XmlErrorCodes.ATTR_PROPERTIES$ID_FIXED_OR_DEFAULT, (Object[]) null, xmlObject);
                    }
                } else {
                    String defaultText = attributes[i10].getDefaultText();
                    if (defaultText != null) {
                        try {
                            XmlAnySimpleType defaultValue = attributes[i10].getDefaultValue();
                            if (!defaultValue.validate()) {
                                throw new Exception();
                            }
                            SchemaPropertyImpl schemaPropertyImpl = (SchemaPropertyImpl) schemaTypeImpl.getAttributeProperty(attributes[i10].getName());
                            if (schemaPropertyImpl != null && schemaPropertyImpl.getDefaultText() != null) {
                                schemaPropertyImpl.setDefaultValue(new XmlValueRef(defaultValue));
                            }
                        } catch (Exception unused) {
                            String str = attributes[i10].isFixed() ? "fixed" : "default";
                            if (xmlObject != null) {
                                XmlObject xmlObjectSelectAttribute = xmlObject.selectAttribute("", str);
                                if (xmlObjectSelectAttribute != null) {
                                    xmlObject = xmlObjectSelectAttribute;
                                }
                            } else {
                                xmlObject = parseObject;
                            }
                            StscState.get().error(XmlErrorCodes.ATTR_PROPERTIES$CONSTRAINT_VALID, new Object[]{QNameHelper.pretty(attributes[i10].getName()), str, defaultText, QNameHelper.pretty(attributes[i10].getType().getName())}, xmlObject);
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        checkElementDefaults(schemaTypeImpl.getContentModel(), parseObject, schemaTypeImpl);
    }

    private static boolean checkFixed(SchemaLocalElement schemaLocalElement, SchemaLocalElement schemaLocalElement2, Collection collection, XmlObject xmlObject) {
        if (!schemaLocalElement.isFixed() || schemaLocalElement.getDefaultText().equals(schemaLocalElement2.getDefaultText())) {
            return true;
        }
        collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_RESTRICTION_NAME_AND_TYPE$FIXED, new Object[]{printParticle((SchemaParticle) schemaLocalElement2), schemaLocalElement2.getDefaultText(), printParticle((SchemaParticle) schemaLocalElement), schemaLocalElement.getDefaultText()}, xmlObject));
        return false;
    }

    private static boolean checkForIdentityConstraintExistence(SchemaIdentityConstraint[] schemaIdentityConstraintArr, SchemaIdentityConstraint schemaIdentityConstraint) {
        for (SchemaIdentityConstraint schemaIdentityConstraint2 : schemaIdentityConstraintArr) {
            if (schemaIdentityConstraint2.getName().equals(schemaIdentityConstraint.getName())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean checkGroupOccurrenceOK(SchemaParticle schemaParticle, SchemaParticle schemaParticle2, Collection collection, XmlObject xmlObject) {
        BigInteger effectiveMaxRangeAllSeq;
        BigInteger effectiveMinRangeAllSeq = BigInteger.ZERO;
        int particleType = schemaParticle2.getParticleType();
        boolean z4 = true;
        if (particleType == 1) {
            effectiveMinRangeAllSeq = getEffectiveMinRangeAllSeq(schemaParticle2);
            effectiveMaxRangeAllSeq = getEffectiveMaxRangeAllSeq(schemaParticle2);
        } else if (particleType == 2) {
            effectiveMinRangeAllSeq = getEffectiveMinRangeChoice(schemaParticle2);
            effectiveMaxRangeAllSeq = getEffectiveMaxRangeChoice(schemaParticle2);
        } else if (particleType != 3) {
            effectiveMaxRangeAllSeq = effectiveMinRangeAllSeq;
        }
        if (effectiveMinRangeAllSeq.compareTo(schemaParticle.getMinOccurs()) < 0) {
            collection.add(XmlError.forObject(XmlErrorCodes.OCCURRENCE_RANGE$MIN_GTE_MIN, new Object[]{printParticle(schemaParticle2), printParticle(schemaParticle)}, xmlObject));
            z4 = false;
        }
        if (schemaParticle.getMaxOccurs() != null) {
            if (effectiveMaxRangeAllSeq == null) {
                collection.add(XmlError.forObject(XmlErrorCodes.OCCURRENCE_RANGE$MAX_LTE_MAX, new Object[]{printParticle(schemaParticle2), printParticle(schemaParticle)}, xmlObject));
                return false;
            }
            if (effectiveMaxRangeAllSeq.compareTo(schemaParticle.getMaxOccurs()) > 0) {
                collection.add(XmlError.forObject(XmlErrorCodes.OCCURRENCE_RANGE$MAX_LTE_MAX, new Object[]{printParticle(schemaParticle2), printParticle(schemaParticle)}, xmlObject));
                return false;
            }
        }
        return z4;
    }

    private static boolean checkIdentityConstraints(SchemaLocalElement schemaLocalElement, SchemaLocalElement schemaLocalElement2, Collection collection, XmlObject xmlObject) {
        SchemaIdentityConstraint[] identityConstraints = schemaLocalElement.getIdentityConstraints();
        for (SchemaIdentityConstraint schemaIdentityConstraint : schemaLocalElement2.getIdentityConstraints()) {
            if (checkForIdentityConstraintExistence(identityConstraints, schemaIdentityConstraint)) {
                collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_RESTRICTION_NAME_AND_TYPE$IDENTITY_CONSTRAINTS, new Object[]{printParticle((SchemaParticle) schemaLocalElement2), printParticle((SchemaParticle) schemaLocalElement)}, xmlObject));
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean checkRestriction(SchemaTypeImpl schemaTypeImpl) {
        if (schemaTypeImpl.getDerivationType() == 1 && !schemaTypeImpl.isSimpleType()) {
            StscState stscState = StscState.get();
            XmlObject parseObject = schemaTypeImpl.getParseObject();
            SchemaType baseType = schemaTypeImpl.getBaseType();
            if (baseType.isSimpleType()) {
                stscState.error(XmlErrorCodes.SCHEMA_COMPLEX_TYPE$COMPLEX_CONTENT, new Object[]{QNameHelper.pretty(baseType.getName())}, parseObject);
                return false;
            }
            int contentType = schemaTypeImpl.getContentType();
            if (contentType == 1) {
                int contentType2 = baseType.getContentType();
                if (contentType2 != 1) {
                    if (contentType2 != 3 && contentType2 != 4) {
                        stscState.error(XmlErrorCodes.COMPLEX_TYPE_RESTRICTION$EMPTY_AND_NOT_SIMPLE, (Object[]) null, parseObject);
                        return false;
                    }
                    if (baseType.getContentModel() != null && !baseType.getContentModel().isSkippable()) {
                        stscState.error(XmlErrorCodes.COMPLEX_TYPE_RESTRICTION$EMPTY_AND_ELEMENT_OR_MIXED_EMPTIABLE, (Object[]) null, parseObject);
                        return false;
                    }
                }
            } else if (contentType == 2) {
                int contentType3 = baseType.getContentType();
                if (contentType3 == 2) {
                    SchemaType contentBasedOnType = schemaTypeImpl.getContentBasedOnType();
                    if (contentBasedOnType != baseType) {
                        while (baseType != null && !baseType.isSimpleType()) {
                            baseType = baseType.getContentBasedOnType();
                        }
                        if (baseType != null && !baseType.isAssignableFrom(contentBasedOnType)) {
                            stscState.error(XmlErrorCodes.COMPLEX_TYPE_RESTRICTION$SC_NOT_DERIVED, (Object[]) null, parseObject);
                            return false;
                        }
                    }
                } else {
                    if (contentType3 != 4) {
                        stscState.error(XmlErrorCodes.COMPLEX_TYPE_RESTRICTION$SC_AND_SIMPLE_TYPE_OR_MIXED, (Object[]) null, parseObject);
                        return false;
                    }
                    if (baseType.getContentModel() != null && !baseType.getContentModel().isSkippable()) {
                        stscState.error(XmlErrorCodes.COMPLEX_TYPE_RESTRICTION$SC_AND_MIXED_EMPTIABLE, (Object[]) null, parseObject);
                        return false;
                    }
                }
            } else if (contentType == 3) {
                if (baseType.getContentType() != 1) {
                    stscState.error(XmlErrorCodes.COMPLEX_TYPE_RESTRICTION$ELEMENT_OR_MIXED_AND_EMPTY, (Object[]) null, parseObject);
                    return false;
                }
                if (baseType.getContentType() == 2) {
                    stscState.error(XmlErrorCodes.COMPLEX_TYPE_RESTRICTION$ELEMENT_OR_MIXED_AND_SIMPLE, (Object[]) null, parseObject);
                    return false;
                }
                SchemaParticle contentModel = baseType.getContentModel();
                SchemaParticle contentModel2 = schemaTypeImpl.getContentModel();
                if (!$assertionsDisabled && (contentModel == null || contentModel2 == null)) {
                    throw new AssertionError();
                }
                if (contentModel == null || contentModel2 == null) {
                    StringBuffer stringBuffer = new StringBuffer("Null models that weren't caught by EMPTY_CONTENT: ");
                    stringBuffer.append(baseType);
                    stringBuffer.append(" (");
                    stringBuffer.append(contentModel);
                    stringBuffer.append("), ");
                    stringBuffer.append(schemaTypeImpl);
                    stringBuffer.append(" (");
                    stringBuffer.append(contentModel2);
                    stringBuffer.append(")");
                    XBeanDebug.logStackTrace(stringBuffer.toString());
                    stscState.error(XmlErrorCodes.COMPLEX_TYPE_RESTRICTION$ELEMENT_OR_MIXED_AND_VALID, (Object[]) null, parseObject);
                    return false;
                }
                ArrayList arrayList = new ArrayList();
                if (!isParticleValidRestriction(contentModel, contentModel2, arrayList, parseObject)) {
                    if (arrayList.size() == 0) {
                        stscState.error(XmlErrorCodes.COMPLEX_TYPE_RESTRICTION$ELEMENT_OR_MIXED_AND_VALID, (Object[]) null, parseObject);
                    } else {
                        stscState.getErrorListener().add(arrayList.get(arrayList.size() - 1));
                    }
                    return false;
                }
            } else if (contentType == 4) {
                if (baseType.getContentType() != 4) {
                    stscState.error(XmlErrorCodes.COMPLEX_TYPE_RESTRICTION$ELEMENT_OR_MIXED_AND_MIXED, (Object[]) null, parseObject);
                    return false;
                }
                if (baseType.getContentType() != 1) {
                }
            }
        }
        return true;
    }

    private static void checkSubstitutionGroups(SchemaGlobalElement[] schemaGlobalElementArr) {
        StscState stscState = StscState.get();
        for (SchemaGlobalElement schemaGlobalElement : schemaGlobalElementArr) {
            SchemaGlobalElement schemaGlobalElementSubstitutionGroup = schemaGlobalElement.substitutionGroup();
            if (schemaGlobalElementSubstitutionGroup != null) {
                SchemaType type = schemaGlobalElementSubstitutionGroup.getType();
                SchemaType type2 = schemaGlobalElement.getType();
                XmlObject xmlObject = ((SchemaGlobalElementImpl) schemaGlobalElement)._parseObject;
                if (!type.isAssignableFrom(type2)) {
                    stscState.error(XmlErrorCodes.ELEM_PROPERTIES$SUBSTITUTION_VALID, new Object[]{QNameHelper.pretty(schemaGlobalElement.getName()), QNameHelper.pretty(schemaGlobalElementSubstitutionGroup.getName())}, xmlObject);
                } else if (schemaGlobalElementSubstitutionGroup.finalExtension() && schemaGlobalElementSubstitutionGroup.finalRestriction()) {
                    stscState.error(XmlErrorCodes.ELEM_PROPERTIES$SUBSTITUTION_FINAL, new Object[]{QNameHelper.pretty(schemaGlobalElement.getName()), QNameHelper.pretty(schemaGlobalElementSubstitutionGroup.getName()), "#all"}, xmlObject);
                } else if (!type.equals(type2)) {
                    if (schemaGlobalElementSubstitutionGroup.finalExtension() && type2.getDerivationType() == 2) {
                        stscState.error(XmlErrorCodes.ELEM_PROPERTIES$SUBSTITUTION_FINAL, new Object[]{QNameHelper.pretty(schemaGlobalElement.getName()), QNameHelper.pretty(schemaGlobalElementSubstitutionGroup.getName()), "extension"}, xmlObject);
                    } else if (schemaGlobalElementSubstitutionGroup.finalRestriction() && type2.getDerivationType() == 1) {
                        stscState.error(XmlErrorCodes.ELEM_PROPERTIES$SUBSTITUTION_FINAL, new Object[]{QNameHelper.pretty(schemaGlobalElement.getName()), QNameHelper.pretty(schemaGlobalElementSubstitutionGroup.getName()), "restriction"}, xmlObject);
                    }
                }
            }
        }
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049 A[PHI: r0
      0x0049: PHI (r0v6 java.math.BigInteger) = (r0v5 java.math.BigInteger), (r0v8 java.math.BigInteger) binds: [B:30:0x0055, B:25:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b A[LOOP:0: B:3:0x000b->B:34:0x005b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x005e A[EDGE_INSN: B:44:0x005e->B:35:0x005e BREAK  A[LOOP:0: B:3:0x000b->B:34:0x005b], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static BigInteger getEffectiveMaxRangeAllSeq(SchemaParticle schemaParticle) {
        BigInteger effectiveMaxRangeAllSeq = BigInteger.ZERO;
        BigInteger bigIntegerAdd = effectiveMaxRangeAllSeq;
        boolean z4 = false;
        BigInteger bigInteger = bigIntegerAdd;
        for (SchemaParticle schemaParticle2 : schemaParticle.getParticleChildren()) {
            int particleType = schemaParticle2.getParticleType();
            if (particleType == 1) {
                effectiveMaxRangeAllSeq = getEffectiveMaxRangeAllSeq(schemaParticle2);
                if (effectiveMaxRangeAllSeq != null && effectiveMaxRangeAllSeq.compareTo(bigInteger) > 0) {
                    bigInteger = effectiveMaxRangeAllSeq;
                }
                if (effectiveMaxRangeAllSeq != null) {
                    break;
                }
            } else {
                if (particleType == 2) {
                    effectiveMaxRangeAllSeq = getEffectiveMaxRangeChoice(schemaParticle2);
                    if (effectiveMaxRangeAllSeq != null && effectiveMaxRangeAllSeq.compareTo(bigInteger) > 0) {
                    }
                } else if (particleType != 3) {
                    if (particleType == 4 || particleType == 5) {
                        if (schemaParticle2.getMaxOccurs() == null) {
                            effectiveMaxRangeAllSeq = null;
                        } else if (schemaParticle2.getIntMaxOccurs() > 0) {
                            bigIntegerAdd = bigIntegerAdd.add(schemaParticle2.getMaxOccurs());
                            z4 = true;
                        }
                    }
                }
                if (effectiveMaxRangeAllSeq != null) {
                }
            }
        }
        if (effectiveMaxRangeAllSeq == null) {
            return effectiveMaxRangeAllSeq;
        }
        if (z4 && schemaParticle.getMaxOccurs() == null) {
            return null;
        }
        return schemaParticle.getMaxOccurs().multiply(bigIntegerAdd.add(bigInteger));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004f A[PHI: r0
      0x004f: PHI (r0v6 java.math.BigInteger) = (r0v5 java.math.BigInteger), (r0v8 java.math.BigInteger) binds: [B:33:0x005b, B:28:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061 A[LOOP:0: B:3:0x000b->B:37:0x0061, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0064 A[EDGE_INSN: B:47:0x0064->B:38:0x0064 BREAK  A[LOOP:0: B:3:0x000b->B:37:0x0061], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static BigInteger getEffectiveMaxRangeChoice(SchemaParticle schemaParticle) {
        BigInteger effectiveMaxRangeAllSeq = BigInteger.ZERO;
        BigInteger maxOccurs = effectiveMaxRangeAllSeq;
        boolean z4 = false;
        BigInteger bigInteger = maxOccurs;
        for (SchemaParticle schemaParticle2 : schemaParticle.getParticleChildren()) {
            int particleType = schemaParticle2.getParticleType();
            if (particleType == 1) {
                effectiveMaxRangeAllSeq = getEffectiveMaxRangeAllSeq(schemaParticle2);
                if (effectiveMaxRangeAllSeq != null && effectiveMaxRangeAllSeq.compareTo(bigInteger) > 0) {
                    bigInteger = effectiveMaxRangeAllSeq;
                }
                if (effectiveMaxRangeAllSeq != null) {
                    break;
                }
            } else {
                if (particleType == 2) {
                    effectiveMaxRangeAllSeq = getEffectiveMaxRangeChoice(schemaParticle2);
                    if (effectiveMaxRangeAllSeq != null && effectiveMaxRangeAllSeq.compareTo(bigInteger) > 0) {
                    }
                } else if (particleType != 3) {
                    if (particleType == 4 || particleType == 5) {
                        if (schemaParticle2.getMaxOccurs() == null) {
                            effectiveMaxRangeAllSeq = null;
                        } else if (schemaParticle2.getIntMaxOccurs() > 0) {
                            if (schemaParticle2.getMaxOccurs().compareTo(maxOccurs) > 0) {
                                maxOccurs = schemaParticle2.getMaxOccurs();
                            }
                            z4 = true;
                        }
                    }
                }
                if (effectiveMaxRangeAllSeq != null) {
                }
            }
        }
        if (effectiveMaxRangeAllSeq == null) {
            return effectiveMaxRangeAllSeq;
        }
        if (z4 && schemaParticle.getMaxOccurs() == null) {
            return null;
        }
        return schemaParticle.getMaxOccurs().multiply(maxOccurs.add(bigInteger));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static BigInteger getEffectiveMinRangeAllSeq(SchemaParticle schemaParticle) {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (SchemaParticle schemaParticle2 : schemaParticle.getParticleChildren()) {
            int particleType = schemaParticle2.getParticleType();
            if (particleType == 1) {
                bigIntegerAdd = bigIntegerAdd.add(getEffectiveMinRangeAllSeq(schemaParticle2));
            } else if (particleType == 2) {
                bigIntegerAdd = bigIntegerAdd.add(getEffectiveMinRangeChoice(schemaParticle2));
            } else if (particleType != 3) {
                if (particleType == 4 || particleType == 5) {
                    bigIntegerAdd = bigIntegerAdd.add(schemaParticle2.getMinOccurs());
                }
            }
        }
        return schemaParticle.getMinOccurs().multiply(bigIntegerAdd);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0042 A[PHI: r3
      0x0042: PHI (r3v3 java.math.BigInteger) = (r3v2 java.math.BigInteger), (r3v2 java.math.BigInteger), (r3v4 java.math.BigInteger), (r3v4 java.math.BigInteger) binds: [B:30:0x0048, B:32:0x004e, B:25:0x003a, B:27:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static BigInteger getEffectiveMinRangeChoice(SchemaParticle schemaParticle) {
        BigInteger effectiveMinRangeAllSeq;
        SchemaParticle[] particleChildren = schemaParticle.getParticleChildren();
        if (particleChildren.length == 0) {
            return BigInteger.ZERO;
        }
        BigInteger minOccurs = null;
        for (SchemaParticle schemaParticle2 : particleChildren) {
            int particleType = schemaParticle2.getParticleType();
            if (particleType == 1) {
                effectiveMinRangeAllSeq = getEffectiveMinRangeAllSeq(schemaParticle2);
                if (minOccurs == null || minOccurs.compareTo(effectiveMinRangeAllSeq) > 0) {
                    minOccurs = effectiveMinRangeAllSeq;
                }
            } else if (particleType == 2) {
                effectiveMinRangeAllSeq = getEffectiveMinRangeChoice(schemaParticle2);
                if (minOccurs == null || minOccurs.compareTo(effectiveMinRangeAllSeq) > 0) {
                }
            } else if (particleType != 3) {
                if ((particleType == 4 || particleType == 5) && (minOccurs == null || minOccurs.compareTo(schemaParticle2.getMinOccurs()) > 0)) {
                    minOccurs = schemaParticle2.getMinOccurs();
                }
            }
        }
        if (minOccurs == null) {
            minOccurs = BigInteger.ZERO;
        }
        return schemaParticle.getMinOccurs().multiply(minOccurs);
    }

    public static boolean isParticleValidRestriction(SchemaParticle schemaParticle, SchemaParticle schemaParticle2, Collection collection, XmlObject xmlObject) {
        if (schemaParticle.equals(schemaParticle2)) {
            return true;
        }
        int particleType = schemaParticle.getParticleType();
        if (particleType == 1) {
            int particleType2 = schemaParticle2.getParticleType();
            if (particleType2 == 1) {
                return recurse(schemaParticle, schemaParticle2, collection, xmlObject);
            }
            if (particleType2 == 2) {
                collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_RESTRICTION$INVALID_RESTRICTION, new Object[]{printParticle(schemaParticle), printParticle(schemaParticle2)}, xmlObject));
            } else {
                if (particleType2 == 3) {
                    return recurseUnordered(schemaParticle, schemaParticle2, collection, xmlObject);
                }
                if (particleType2 == 4) {
                    return recurseAsIfGroup(schemaParticle, schemaParticle2, collection, xmlObject);
                }
                if (particleType2 == 5) {
                    collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_RESTRICTION$INVALID_RESTRICTION, new Object[]{printParticle(schemaParticle), printParticle(schemaParticle2)}, xmlObject));
                } else if (!$assertionsDisabled) {
                    throw new AssertionError(XBeanDebug.logStackTrace("Unknown schema type for Derived Type"));
                }
            }
        } else if (particleType == 2) {
            int particleType3 = schemaParticle2.getParticleType();
            if (particleType3 == 1) {
                collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_RESTRICTION$INVALID_RESTRICTION, new Object[]{printParticle(schemaParticle), printParticle(schemaParticle2)}, xmlObject));
            } else {
                if (particleType3 == 2) {
                    return recurseLax(schemaParticle, schemaParticle2, collection, xmlObject);
                }
                if (particleType3 == 3) {
                    return mapAndSum(schemaParticle, schemaParticle2, collection, xmlObject);
                }
                if (particleType3 == 4) {
                    return recurseAsIfGroup(schemaParticle, schemaParticle2, collection, xmlObject);
                }
                if (particleType3 == 5) {
                    collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_RESTRICTION$INVALID_RESTRICTION, new Object[]{printParticle(schemaParticle), printParticle(schemaParticle2)}, xmlObject));
                } else if (!$assertionsDisabled) {
                    throw new AssertionError(XBeanDebug.logStackTrace("Unknown schema type for Derived Type"));
                }
            }
        } else if (particleType == 3) {
            int particleType4 = schemaParticle2.getParticleType();
            if (particleType4 == 1 || particleType4 == 2) {
                collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_RESTRICTION$INVALID_RESTRICTION, new Object[]{printParticle(schemaParticle), printParticle(schemaParticle2)}, xmlObject));
            } else {
                if (particleType4 == 3) {
                    return recurse(schemaParticle, schemaParticle2, collection, xmlObject);
                }
                if (particleType4 == 4) {
                    return recurseAsIfGroup(schemaParticle, schemaParticle2, collection, xmlObject);
                }
                if (particleType4 == 5) {
                    collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_RESTRICTION$INVALID_RESTRICTION, new Object[]{printParticle(schemaParticle), printParticle(schemaParticle2)}, xmlObject));
                } else if (!$assertionsDisabled) {
                    throw new AssertionError(XBeanDebug.logStackTrace("Unknown schema type for Derived Type"));
                }
            }
        } else if (particleType == 4) {
            int particleType5 = schemaParticle2.getParticleType();
            if (particleType5 == 1 || particleType5 == 2 || particleType5 == 3) {
                collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_RESTRICTION$INVALID_RESTRICTION, new Object[]{printParticle(schemaParticle), printParticle(schemaParticle2)}, xmlObject));
            } else {
                if (particleType5 == 4) {
                    return nameAndTypeOK((SchemaLocalElement) schemaParticle, (SchemaLocalElement) schemaParticle2, collection, xmlObject);
                }
                if (particleType5 == 5) {
                    collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_RESTRICTION$INVALID_RESTRICTION, new Object[]{printParticle(schemaParticle), printParticle(schemaParticle2)}, xmlObject));
                } else if (!$assertionsDisabled) {
                    throw new AssertionError(XBeanDebug.logStackTrace("Unknown schema type for Derived Type"));
                }
            }
        } else {
            if (particleType == 5) {
                int particleType6 = schemaParticle2.getParticleType();
                if (particleType6 != 1 && particleType6 != 2 && particleType6 != 3) {
                    if (particleType6 == 4) {
                        return nsCompat(schemaParticle, (SchemaLocalElement) schemaParticle2, collection, xmlObject);
                    }
                    if (particleType6 == 5) {
                        return nsSubset(schemaParticle, schemaParticle2, collection, xmlObject);
                    }
                    if (!$assertionsDisabled) {
                        throw new AssertionError(XBeanDebug.logStackTrace("Unknown schema type for Derived Type"));
                    }
                }
                return nsRecurseCheckCardinality(schemaParticle, schemaParticle2, collection, xmlObject);
            }
            if (!$assertionsDisabled) {
                throw new AssertionError(XBeanDebug.logStackTrace("Unknown schema type for Base Type"));
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003d, code lost:
    
        r3 = r3 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean mapAndSum(SchemaParticle schemaParticle, SchemaParticle schemaParticle2, Collection collection, XmlObject xmlObject) {
        boolean z4 = $assertionsDisabled;
        if (!z4 && schemaParticle.getParticleType() != 2) {
            throw new AssertionError();
        }
        if (!z4 && schemaParticle2.getParticleType() != 3) {
            throw new AssertionError();
        }
        SchemaParticle[] particleChildren = schemaParticle2.getParticleChildren();
        SchemaParticle[] particleChildren2 = schemaParticle.getParticleChildren();
        int i10 = 0;
        while (i10 < particleChildren.length) {
            SchemaParticle schemaParticle3 = particleChildren[i10];
            for (SchemaParticle schemaParticle4 : particleChildren2) {
                if (isParticleValidRestriction(schemaParticle4, schemaParticle3, collection, xmlObject)) {
                    break;
                }
            }
            collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_DERIVATION_MAP_AND_SUM$MAP, new Object[]{printParticle(schemaParticle3)}, xmlObject));
            return false;
        }
        BigInteger bigIntegerMultiply = schemaParticle2.getMinOccurs().multiply(BigInteger.valueOf(schemaParticle2.getParticleChildren().length));
        BigInteger bigIntegerMultiply2 = schemaParticle2.getMaxOccurs() == null ? null : schemaParticle2.getMaxOccurs().multiply(BigInteger.valueOf(schemaParticle2.getParticleChildren().length));
        if (bigIntegerMultiply.compareTo(schemaParticle.getMinOccurs()) < 0) {
            collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_DERIVATION_MAP_AND_SUM$SUM_MIN_OCCURS_GTE_MIN_OCCURS, new Object[]{bigIntegerMultiply.toString(), schemaParticle.getMinOccurs().toString()}, xmlObject));
            return false;
        }
        if (schemaParticle.getMaxOccurs() == null || (bigIntegerMultiply2 != null && bigIntegerMultiply2.compareTo(schemaParticle.getMaxOccurs()) <= 0)) {
            return true;
        }
        collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_DERIVATION_MAP_AND_SUM$SUM_MAX_OCCURS_LTE_MAX_OCCURS, new Object[]{bigIntegerMultiply2 == null ? "unbounded" : bigIntegerMultiply2.toString(), schemaParticle.getMaxOccurs().toString()}, xmlObject));
        return false;
    }

    private static boolean nameAndTypeOK(SchemaLocalElement schemaLocalElement, SchemaLocalElement schemaLocalElement2, Collection collection, XmlObject xmlObject) {
        SchemaParticle schemaParticle = (SchemaParticle) schemaLocalElement;
        if (!schemaParticle.canStartWithElement(schemaLocalElement2.getName())) {
            collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_RESTRICTION_NAME_AND_TYPE$NAME, new Object[]{printParticle((SchemaParticle) schemaLocalElement2), printParticle(schemaParticle)}, xmlObject));
            return false;
        }
        if (schemaLocalElement.isNillable() || !schemaLocalElement2.isNillable()) {
            return occurrenceRangeOK((SchemaParticle) schemaLocalElement, (SchemaParticle) schemaLocalElement2, collection, xmlObject) && checkFixed(schemaLocalElement, schemaLocalElement2, collection, xmlObject) && checkIdentityConstraints(schemaLocalElement, schemaLocalElement2, collection, xmlObject) && typeDerivationOK(schemaLocalElement.getType(), schemaLocalElement2.getType(), collection, xmlObject) && blockSetOK(schemaLocalElement, schemaLocalElement2, collection, xmlObject);
        }
        collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_RESTRICTION_NAME_AND_TYPE$NILLABLE, new Object[]{printParticle((SchemaParticle) schemaLocalElement2), printParticle((SchemaParticle) schemaLocalElement)}, xmlObject));
        return false;
    }

    private static boolean nsCompat(SchemaParticle schemaParticle, SchemaLocalElement schemaLocalElement, Collection collection, XmlObject xmlObject) {
        if (!$assertionsDisabled && schemaParticle.getParticleType() != 5) {
            throw new AssertionError();
        }
        if (schemaParticle.getWildcardSet().contains(schemaLocalElement.getName())) {
            return occurrenceRangeOK(schemaParticle, (SchemaParticle) schemaLocalElement, collection, xmlObject);
        }
        collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_DERIVATION_NS_COMPAT$WILDCARD_VALID, new Object[]{printParticle((SchemaParticle) schemaLocalElement), printParticle(schemaParticle)}, xmlObject));
        return false;
    }

    private static boolean nsRecurseCheckCardinality(SchemaParticle schemaParticle, SchemaParticle schemaParticle2, Collection collection, XmlObject xmlObject) {
        boolean z4 = $assertionsDisabled;
        if (!z4 && schemaParticle.getParticleType() != 5) {
            throw new AssertionError();
        }
        if (!z4 && schemaParticle2.getParticleType() != 1 && schemaParticle2.getParticleType() != 2 && schemaParticle2.getParticleType() != 3) {
            throw new AssertionError();
        }
        SchemaParticleImpl schemaParticleImpl = new SchemaParticleImpl();
        schemaParticleImpl.setParticleType(schemaParticle.getParticleType());
        schemaParticleImpl.setWildcardProcess(schemaParticle.getWildcardProcess());
        schemaParticleImpl.setWildcardSet(schemaParticle.getWildcardSet());
        schemaParticleImpl.setMinOccurs(BigInteger.ZERO);
        schemaParticleImpl.setMaxOccurs(null);
        schemaParticleImpl.setTransitionRules(schemaParticle.getWildcardSet(), true);
        schemaParticleImpl.setTransitionNotes(schemaParticle.getWildcardSet(), true);
        boolean zNsRecurseCheckCardinality = true;
        for (SchemaParticle schemaParticle3 : schemaParticle2.getParticleChildren()) {
            int particleType = schemaParticle3.getParticleType();
            if (particleType == 1 || particleType == 2 || particleType == 3) {
                zNsRecurseCheckCardinality = nsRecurseCheckCardinality(schemaParticleImpl, schemaParticle3, collection, xmlObject);
            } else if (particleType == 4) {
                zNsRecurseCheckCardinality = nsCompat(schemaParticleImpl, (SchemaLocalElement) schemaParticle3, collection, xmlObject);
            } else if (particleType == 5) {
                zNsRecurseCheckCardinality = nsSubset(schemaParticleImpl, schemaParticle3, collection, xmlObject);
            }
            if (!zNsRecurseCheckCardinality) {
                break;
            }
        }
        return zNsRecurseCheckCardinality ? checkGroupOccurrenceOK(schemaParticle, schemaParticle2, collection, xmlObject) : zNsRecurseCheckCardinality;
    }

    private static boolean nsSubset(SchemaParticle schemaParticle, SchemaParticle schemaParticle2, Collection collection, XmlObject xmlObject) {
        boolean z4 = $assertionsDisabled;
        if (!z4 && schemaParticle.getParticleType() != 5) {
            throw new AssertionError();
        }
        if (!z4 && schemaParticle2.getParticleType() != 5) {
            throw new AssertionError();
        }
        if (!occurrenceRangeOK(schemaParticle, schemaParticle2, collection, xmlObject)) {
            return false;
        }
        if (schemaParticle.getWildcardSet().inverse().isDisjoint(schemaParticle2.getWildcardSet())) {
            return true;
        }
        collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_DERIVATION_NS_SUBST$WILDCARD_SUBSET, new Object[]{printParticle(schemaParticle2), printParticle(schemaParticle)}, xmlObject));
        return false;
    }

    private static boolean occurrenceRangeOK(SchemaParticle schemaParticle, SchemaParticle schemaParticle2, Collection collection, XmlObject xmlObject) {
        if (schemaParticle2.getMinOccurs().compareTo(schemaParticle.getMinOccurs()) < 0) {
            collection.add(XmlError.forObject(XmlErrorCodes.OCCURRENCE_RANGE$MIN_GTE_MIN, new Object[]{printParticle(schemaParticle2), schemaParticle2.getMinOccurs().toString(), printParticle(schemaParticle), schemaParticle.getMinOccurs().toString()}, xmlObject));
            return false;
        }
        if (schemaParticle.getMaxOccurs() == null || (schemaParticle2.getMaxOccurs() != null && schemaParticle.getMaxOccurs() != null && schemaParticle2.getMaxOccurs().compareTo(schemaParticle.getMaxOccurs()) <= 0)) {
            return true;
        }
        collection.add(XmlError.forObject(XmlErrorCodes.OCCURRENCE_RANGE$MAX_LTE_MAX, new Object[]{printParticle(schemaParticle2), printMaxOccurs(schemaParticle2.getMaxOccurs()), printParticle(schemaParticle), printMaxOccurs(schemaParticle.getMaxOccurs())}, xmlObject));
        return false;
    }

    private static String printMaxOccurs(BigInteger bigInteger) {
        return bigInteger == null ? "unbounded" : bigInteger.toString();
    }

    private static String printParticle(SchemaParticle schemaParticle) {
        int particleType = schemaParticle.getParticleType();
        if (particleType == 1) {
            return "<all>";
        }
        if (particleType == 2) {
            return "<choice>";
        }
        if (particleType == 3) {
            return "<sequence>";
        }
        if (particleType != 4) {
            return particleType != 5 ? "??" : "<any>";
        }
        StringBuffer stringBuffer = new StringBuffer("<element name=\"");
        stringBuffer.append(QNameHelper.pretty(schemaParticle.getName()));
        stringBuffer.append("\">");
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String printParticles(List list) {
        return printParticles((SchemaParticle[]) list.toArray(new SchemaParticle[list.size()]));
    }

    private static String printType(SchemaType schemaType) {
        return schemaType.getName() != null ? QNameHelper.pretty(schemaType.getName()) : schemaType.toString();
    }

    private static boolean recurse(SchemaParticle schemaParticle, SchemaParticle schemaParticle2, Collection collection, XmlObject xmlObject) {
        boolean z4;
        if (!occurrenceRangeOK(schemaParticle, schemaParticle2, collection, xmlObject)) {
            return false;
        }
        SchemaParticle[] particleChildren = schemaParticle2.getParticleChildren();
        SchemaParticle[] particleChildren2 = schemaParticle.getParticleChildren();
        int i10 = 0;
        int i11 = 0;
        while (i10 < particleChildren.length && i11 < particleChildren2.length) {
            SchemaParticle schemaParticle3 = particleChildren[i10];
            SchemaParticle schemaParticle4 = particleChildren2[i11];
            if (!isParticleValidRestriction(schemaParticle4, schemaParticle3, collection, xmlObject)) {
                if (!schemaParticle4.isSkippable()) {
                    collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_DERIVATION_RECURSE$MAP_VALID, new Object[]{printParticle(schemaParticle3), printParticle(schemaParticle2), printParticle(schemaParticle4), printParticle(schemaParticle)}, xmlObject));
                    z4 = false;
                    break;
                }
            } else {
                i10++;
            }
            i11++;
        }
        z4 = true;
        if (i10 < particleChildren.length) {
            collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_DERIVATION_RECURSE$MAP, new Object[]{printParticle(schemaParticle2), printParticle(schemaParticle), printParticles(particleChildren, i10)}, xmlObject));
            return false;
        }
        if (i11 < particleChildren2.length) {
            ArrayList arrayList = new ArrayList(particleChildren2.length);
            while (i11 < particleChildren2.length) {
                if (!particleChildren2[i11].isSkippable()) {
                    arrayList.add(particleChildren2[i11]);
                }
                i11++;
            }
            if (arrayList.size() > 0) {
                collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_DERIVATION_RECURSE$UNMAPPED_ARE_EMPTIABLE, new Object[]{printParticle(schemaParticle), printParticle(schemaParticle2), printParticles(arrayList)}, xmlObject));
                return false;
            }
        }
        return z4;
    }

    private static boolean recurseAsIfGroup(SchemaParticle schemaParticle, SchemaParticle schemaParticle2, Collection collection, XmlObject xmlObject) {
        if (!$assertionsDisabled && ((schemaParticle.getParticleType() != 1 || schemaParticle2.getParticleType() != 4) && ((schemaParticle.getParticleType() != 2 || schemaParticle2.getParticleType() != 4) && (schemaParticle.getParticleType() != 3 || schemaParticle2.getParticleType() != 4)))) {
            throw new AssertionError();
        }
        SchemaParticleImpl schemaParticleImpl = new SchemaParticleImpl();
        schemaParticleImpl.setParticleType(schemaParticle.getParticleType());
        BigInteger bigInteger = BigInteger.ONE;
        schemaParticleImpl.setMinOccurs(bigInteger);
        schemaParticleImpl.setMaxOccurs(bigInteger);
        schemaParticleImpl.setParticleChildren(new SchemaParticle[]{schemaParticle2});
        return isParticleValidRestriction(schemaParticle, schemaParticleImpl, collection, xmlObject);
    }

    private static boolean recurseLax(SchemaParticle schemaParticle, SchemaParticle schemaParticle2, Collection collection, XmlObject xmlObject) {
        if (!$assertionsDisabled && (schemaParticle.getParticleType() != 2 || schemaParticle2.getParticleType() != 2)) {
            throw new AssertionError();
        }
        if (!occurrenceRangeOK(schemaParticle, schemaParticle2, collection, xmlObject)) {
            return false;
        }
        SchemaParticle[] particleChildren = schemaParticle2.getParticleChildren();
        SchemaParticle[] particleChildren2 = schemaParticle.getParticleChildren();
        int i10 = 0;
        for (int i11 = 0; i10 < particleChildren.length && i11 < particleChildren2.length; i11++) {
            if (isParticleValidRestriction(particleChildren2[i11], particleChildren[i10], collection, xmlObject)) {
                i10++;
            }
        }
        if (i10 >= particleChildren.length) {
            return true;
        }
        collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_DERIVATION_RECURSE_LAX$MAP, new Object[]{printParticles(particleChildren2, i10)}, xmlObject));
        return false;
    }

    private static boolean recurseUnordered(SchemaParticle schemaParticle, SchemaParticle schemaParticle2, Collection collection, XmlObject xmlObject) {
        boolean z4 = true;
        if (!$assertionsDisabled && (schemaParticle.getParticleType() != 1 || schemaParticle2.getParticleType() != 3)) {
            throw new AssertionError();
        }
        if (!occurrenceRangeOK(schemaParticle, schemaParticle2, collection, xmlObject)) {
            return false;
        }
        SchemaParticle[] particleChildren = schemaParticle.getParticleChildren();
        HashMap map = new HashMap(10);
        Object obj = new Object();
        for (int i10 = 0; i10 < particleChildren.length; i10++) {
            map.put(particleChildren[i10].getName(), particleChildren[i10]);
        }
        SchemaParticle[] particleChildren2 = schemaParticle2.getParticleChildren();
        for (int i11 = 0; i11 < particleChildren2.length; i11++) {
            Object obj2 = map.get(particleChildren2[i11].getName());
            if (obj2 == null) {
                collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_DERIVATION_RECURSE_UNORDERED$MAP, new Object[]{printParticle(particleChildren2[i11])}, xmlObject));
            } else if (obj2 == obj) {
                collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_DERIVATION_RECURSE_UNORDERED$MAP_UNIQUE, new Object[]{printParticle(particleChildren2[i11])}, xmlObject));
            } else {
                SchemaParticle schemaParticle3 = (SchemaParticle) obj2;
                if (particleChildren2[i11].getMaxOccurs() == null || particleChildren2[i11].getMaxOccurs().compareTo(BigInteger.ONE) > 0) {
                    collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_DERIVATION_RECURSE_UNORDERED$MAP_MAX_OCCURS_1, new Object[]{printParticle(particleChildren2[i11]), printMaxOccurs(particleChildren2[i11].getMinOccurs())}, xmlObject));
                } else if (isParticleValidRestriction(schemaParticle3, particleChildren2[i11], collection, xmlObject)) {
                    map.put(particleChildren2[i11].getName(), obj);
                }
            }
            z4 = false;
        }
        if (z4) {
            for (QName qName : map.keySet()) {
                if (map.get(qName) != obj && !((SchemaParticle) map.get(qName)).isSkippable()) {
                    collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_DERIVATION_RECURSE_UNORDERED$UNMAPPED_ARE_EMPTIABLE, new Object[]{printParticle((SchemaParticle) map.get(qName))}, xmlObject));
                    z4 = false;
                }
            }
        }
        return z4;
    }

    private static boolean typeDerivationOK(SchemaType schemaType, SchemaType schemaType2, Collection collection, XmlObject xmlObject) {
        if (schemaType.isAssignableFrom(schemaType2)) {
            return checkAllDerivationsForRestriction(schemaType, schemaType2, collection, xmlObject);
        }
        collection.add(XmlError.forObject(XmlErrorCodes.PARTICLE_RESTRICTION_NAME_AND_TYPE$TYPE_VALID, new Object[]{printType(schemaType2), printType(schemaType)}, xmlObject));
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private static String printParticles(SchemaParticle[] schemaParticleArr) {
        return printParticles(schemaParticleArr, 0, schemaParticleArr.length);
    }

    private static String printParticles(SchemaParticle[] schemaParticleArr, int i10) {
        return printParticles(schemaParticleArr, i10, schemaParticleArr.length);
    }

    private static String printParticles(SchemaParticle[] schemaParticleArr, int i10, int i11) {
        StringBuffer stringBuffer = new StringBuffer(schemaParticleArr.length * 30);
        while (i10 < i11) {
            stringBuffer.append(printParticle(schemaParticleArr[i10]));
            i10++;
            if (i10 != i11) {
                stringBuffer.append(", ");
            }
        }
        return stringBuffer.toString();
    }
}
