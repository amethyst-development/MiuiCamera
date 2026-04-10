package org.apache.xmlbeans.impl.schema;

import A.C0542c0;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.QNameSet;
import org.apache.xmlbeans.SchemaParticle;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.impl.xb.xsdschema.Attribute;
import org.apache.xmlbeans.impl.xb.xsdschema.Element;
import org.apache.xmlbeans.impl.xb.xsdschema.KeyrefDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelElement;

/* JADX INFO: loaded from: classes7.dex */
public class StscResolver {
    static final /* synthetic */ boolean $assertionsDisabled;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$schema$StscResolver;

    static {
        if (class$org$apache$xmlbeans$impl$schema$StscResolver == null) {
            class$org$apache$xmlbeans$impl$schema$StscResolver = class$("org.apache.xmlbeans.impl.schema.StscResolver");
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

    public static void resolveAll() {
        StscState stscState = StscState.get();
        for (SchemaType schemaType : stscState.documentTypes()) {
            resolveSubstitutionGroup((SchemaTypeImpl) schemaType);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(stscState.documentTypes()));
        arrayList.addAll(Arrays.asList(stscState.attributeTypes()));
        arrayList.addAll(Arrays.asList(stscState.redefinedGlobalTypes()));
        arrayList.addAll(Arrays.asList(stscState.globalTypes()));
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            SchemaType schemaType2 = (SchemaType) arrayList.get(i10);
            resolveType((SchemaTypeImpl) schemaType2);
            arrayList.addAll(Arrays.asList(schemaType2.getAnonymousTypes()));
        }
        resolveIdentityConstraints();
    }

    public static void resolveAttributeType(SchemaTypeImpl schemaTypeImpl) {
        boolean z4 = $assertionsDisabled;
        if (!z4 && !schemaTypeImpl.isResolving()) {
            throw new AssertionError();
        }
        if (!z4 && !schemaTypeImpl.isAttributeType()) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        SchemaGlobalAttributeImpl schemaGlobalAttributeImpl = (SchemaGlobalAttributeImpl) StscTranslator.translateAttribute((Attribute) schemaTypeImpl.getParseObject(), schemaTypeImpl.getTargetNamespace(), null, schemaTypeImpl.isChameleon(), arrayList, schemaTypeImpl, null, false);
        SchemaAttributeModelImpl schemaAttributeModelImpl = new SchemaAttributeModelImpl();
        if (schemaGlobalAttributeImpl != null) {
            StscState.get().addGlobalAttribute(schemaGlobalAttributeImpl);
            SchemaLocalAttributeImpl schemaLocalAttributeImpl = new SchemaLocalAttributeImpl();
            StscTranslator.copyGlobalAttributeToLocalAttribute(schemaGlobalAttributeImpl, schemaLocalAttributeImpl);
            schemaAttributeModelImpl.addAttribute(schemaLocalAttributeImpl);
        }
        schemaTypeImpl.setBaseTypeRef(BuiltinSchemaTypeSystem.ST_ANY_TYPE.getRef());
        schemaTypeImpl.setBaseDepth(schemaTypeImpl.getBaseDepth() + 1);
        schemaTypeImpl.setDerivationType(1);
        schemaTypeImpl.setComplexTypeVariety(1);
        schemaTypeImpl.setContentModel(null, schemaAttributeModelImpl, Collections.EMPTY_MAP, StscComplexTypeResolver.buildAttributePropertyModelByQName(schemaAttributeModelImpl, schemaTypeImpl), false);
        QNameSet qNameSet = QNameSet.EMPTY;
        schemaTypeImpl.setWildcardSummary(qNameSet, false, qNameSet, false);
        schemaTypeImpl.setAnonymousTypeRefs(makeRefArray(arrayList));
    }

    public static void resolveDocumentType(SchemaTypeImpl schemaTypeImpl) {
        SchemaParticle schemaParticle;
        SchemaTypeImpl schemaTypeImplFindDocumentType;
        boolean z4 = $assertionsDisabled;
        if (!z4 && !schemaTypeImpl.isResolving()) {
            throw new AssertionError();
        }
        if (!z4 && !schemaTypeImpl.isDocumentType()) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        SchemaGlobalElementImpl schemaGlobalElementImpl = (SchemaGlobalElementImpl) StscTranslator.translateElement((Element) schemaTypeImpl.getParseObject(), schemaTypeImpl.getTargetNamespace(), schemaTypeImpl.isChameleon(), null, null, arrayList, schemaTypeImpl);
        if (schemaGlobalElementImpl != null) {
            StscState.get().addGlobalElement(schemaGlobalElementImpl);
            SchemaLocalElementImpl schemaLocalElementImpl = new SchemaLocalElementImpl();
            schemaLocalElementImpl.setParticleType(4);
            StscTranslator.copyGlobalElementToLocalElement(schemaGlobalElementImpl, schemaLocalElementImpl);
            BigInteger bigInteger = BigInteger.ONE;
            schemaLocalElementImpl.setMinOccurs(bigInteger);
            schemaLocalElementImpl.setMaxOccurs(bigInteger);
            schemaLocalElementImpl.setTransitionNotes(QNameSet.EMPTY, true);
            schemaParticle = schemaLocalElementImpl;
        } else {
            schemaParticle = null;
        }
        Map mapBuildContentPropertyModelByQName = StscComplexTypeResolver.buildContentPropertyModelByQName(schemaParticle, schemaTypeImpl);
        if (schemaTypeImpl.getSubstitutionGroup() == null) {
            schemaTypeImplFindDocumentType = BuiltinSchemaTypeSystem.ST_ANY_TYPE;
        } else {
            schemaTypeImplFindDocumentType = StscState.get().findDocumentType(schemaTypeImpl.getSubstitutionGroup(), schemaTypeImpl.isChameleon() ? schemaTypeImpl.getTargetNamespace() : null, null);
        }
        schemaTypeImpl.setBaseTypeRef(schemaTypeImplFindDocumentType.getRef());
        schemaTypeImpl.setBaseDepth(schemaTypeImplFindDocumentType.getBaseDepth() + 1);
        schemaTypeImpl.setDerivationType(1);
        schemaTypeImpl.setComplexTypeVariety(3);
        schemaTypeImpl.setContentModel(schemaParticle, new SchemaAttributeModelImpl(), mapBuildContentPropertyModelByQName, Collections.EMPTY_MAP, false);
        QNameSet qNameSet = QNameSet.EMPTY;
        schemaTypeImpl.setWildcardSummary(qNameSet, false, qNameSet, false);
        schemaTypeImpl.setAnonymousTypeRefs(makeRefArray(arrayList));
    }

    public static void resolveIdentityConstraints() {
        StscState stscState = StscState.get();
        SchemaIdentityConstraintImpl[] schemaIdentityConstraintImplArrIdConstraints = stscState.idConstraints();
        for (int i10 = 0; i10 < schemaIdentityConstraintImplArrIdConstraints.length; i10++) {
            if (!schemaIdentityConstraintImplArrIdConstraints[i10].isResolved()) {
                KeyrefDocument.Keyref keyref = (KeyrefDocument.Keyref) schemaIdentityConstraintImplArrIdConstraints[i10].getParseObject();
                QName refer = keyref.getRefer();
                SchemaIdentityConstraintImpl schemaIdentityConstraintImplFindIdConstraint = stscState.findIdConstraint(refer, schemaIdentityConstraintImplArrIdConstraints[i10].getChameleonNamespace(), schemaIdentityConstraintImplArrIdConstraints[i10].getTargetNamespace());
                if (schemaIdentityConstraintImplFindIdConstraint == null) {
                    stscState.notFoundError(refer, 5, keyref, true);
                } else {
                    if (schemaIdentityConstraintImplFindIdConstraint.getConstraintCategory() == 2) {
                        stscState.error(XmlErrorCodes.IDENTITY_CONSTRAINT_PROPERTIES$KEYREF_REFERS_TO_KEYREF, (Object[]) null, schemaIdentityConstraintImplArrIdConstraints[i10].getParseObject());
                    }
                    if (schemaIdentityConstraintImplFindIdConstraint.getFields().length != schemaIdentityConstraintImplArrIdConstraints[i10].getFields().length) {
                        stscState.error(XmlErrorCodes.IDENTITY_CONSTRAINT_PROPERTIES$KEY_KEYREF_FIELD_COUNT_EQ, (Object[]) null, schemaIdentityConstraintImplArrIdConstraints[i10].getParseObject());
                    }
                    schemaIdentityConstraintImplArrIdConstraints[i10].setReferencedKey(schemaIdentityConstraintImplFindIdConstraint.getRef());
                }
            }
        }
    }

    /* JADX WARN: Path cross not found for [B:23:0x0079, B:18:0x004d], limit reached: 42 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0079 -> B:25:0x0082). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean resolveSubstitutionGroup(SchemaTypeImpl schemaTypeImpl) {
        SchemaTypeImpl schemaTypeImplFindDocumentType;
        if (!$assertionsDisabled && !schemaTypeImpl.isDocumentType()) {
            throw new AssertionError();
        }
        if (schemaTypeImpl.isSGResolved()) {
            return true;
        }
        if (schemaTypeImpl.isSGResolving()) {
            StscState.get().error("Cyclic dependency error", 13, schemaTypeImpl.getParseObject());
            return false;
        }
        schemaTypeImpl.startResolvingSGs();
        TopLevelElement topLevelElement = (TopLevelElement) schemaTypeImpl.getParseObject();
        QName qName = new QName(schemaTypeImpl.getTargetNamespace(), topLevelElement.getName());
        if (topLevelElement.isSetSubstitutionGroup()) {
            schemaTypeImplFindDocumentType = StscState.get().findDocumentType(topLevelElement.getSubstitutionGroup(), schemaTypeImpl.getChameleonNamespace(), schemaTypeImpl.getTargetNamespace());
            if (schemaTypeImplFindDocumentType == null) {
                StscState.get().notFoundError(topLevelElement.getSubstitutionGroup(), 1, topLevelElement.xgetSubstitutionGroup(), true);
            } else if (resolveSubstitutionGroup(schemaTypeImplFindDocumentType)) {
                schemaTypeImpl.setSubstitutionGroup(topLevelElement.getSubstitutionGroup());
            }
            while (schemaTypeImplFindDocumentType != null) {
                schemaTypeImplFindDocumentType.addSubstitutionGroupMember(qName);
                if (schemaTypeImplFindDocumentType.getSubstitutionGroup() == null) {
                    break;
                }
                schemaTypeImplFindDocumentType = StscState.get().findDocumentType(schemaTypeImplFindDocumentType.getSubstitutionGroup(), schemaTypeImplFindDocumentType.getChameleonNamespace(), null);
                if (!$assertionsDisabled && schemaTypeImplFindDocumentType == null) {
                    StringBuffer stringBuffer = new StringBuffer("Could not find document type for: ");
                    stringBuffer.append(schemaTypeImplFindDocumentType.getSubstitutionGroup());
                    throw new AssertionError(stringBuffer.toString());
                }
                if (!resolveSubstitutionGroup(schemaTypeImplFindDocumentType)) {
                }
            }
            schemaTypeImpl.finishResolvingSGs();
            return true;
        }
        schemaTypeImplFindDocumentType = null;
        while (schemaTypeImplFindDocumentType != null) {
        }
        schemaTypeImpl.finishResolvingSGs();
        return true;
    }

    public static boolean resolveType(SchemaTypeImpl schemaTypeImpl) {
        if (schemaTypeImpl.isResolved()) {
            return true;
        }
        if (schemaTypeImpl.isResolving()) {
            StscState.get().error("Cyclic dependency error", 13, schemaTypeImpl.getParseObject());
            return false;
        }
        schemaTypeImpl.startResolving();
        if (schemaTypeImpl.isDocumentType()) {
            resolveDocumentType(schemaTypeImpl);
        } else if (schemaTypeImpl.isAttributeType()) {
            resolveAttributeType(schemaTypeImpl);
        } else if (schemaTypeImpl.isSimpleType()) {
            StscSimpleTypeResolver.resolveSimpleType(schemaTypeImpl);
        } else {
            StscComplexTypeResolver.resolveComplexType(schemaTypeImpl);
        }
        schemaTypeImpl.finishResolving();
        return true;
    }
}
