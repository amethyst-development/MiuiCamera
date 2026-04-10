package org.apache.xmlbeans.impl.validator;

import A.C0542c0;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.GDate;
import org.apache.xmlbeans.GDuration;
import org.apache.xmlbeans.SchemaAttributeModel;
import org.apache.xmlbeans.SchemaField;
import org.apache.xmlbeans.SchemaGlobalAttribute;
import org.apache.xmlbeans.SchemaGlobalElement;
import org.apache.xmlbeans.SchemaLocalAttribute;
import org.apache.xmlbeans.SchemaLocalElement;
import org.apache.xmlbeans.SchemaParticle;
import org.apache.xmlbeans.SchemaProperty;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SchemaTypeLoader;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlQName;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlValidationError;
import org.apache.xmlbeans.impl.common.IdentityConstraint;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.common.ValidationContext;
import org.apache.xmlbeans.impl.common.ValidatorListener;
import org.apache.xmlbeans.impl.common.XmlWhitespace;
import org.apache.xmlbeans.impl.schema.SchemaTypeImpl;
import org.apache.xmlbeans.impl.schema.SchemaTypeVisitorImpl;
import org.apache.xmlbeans.impl.values.JavaBase64Holder;
import org.apache.xmlbeans.impl.values.JavaBase64HolderEx;
import org.apache.xmlbeans.impl.values.JavaBooleanHolder;
import org.apache.xmlbeans.impl.values.JavaBooleanHolderEx;
import org.apache.xmlbeans.impl.values.JavaDecimalHolderEx;
import org.apache.xmlbeans.impl.values.JavaDoubleHolderEx;
import org.apache.xmlbeans.impl.values.JavaFloatHolderEx;
import org.apache.xmlbeans.impl.values.JavaGDateHolderEx;
import org.apache.xmlbeans.impl.values.JavaGDurationHolderEx;
import org.apache.xmlbeans.impl.values.JavaHexBinaryHolder;
import org.apache.xmlbeans.impl.values.JavaHexBinaryHolderEx;
import org.apache.xmlbeans.impl.values.JavaQNameHolder;
import org.apache.xmlbeans.impl.values.JavaQNameHolderEx;
import org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx;
import org.apache.xmlbeans.impl.values.JavaUriHolderEx;
import org.apache.xmlbeans.impl.values.NamespaceContext;
import org.apache.xmlbeans.impl.values.XmlListImpl;
import org.apache.xmlbeans.impl.values.XmlValueOutOfRangeException;

/* JADX INFO: loaded from: classes7.dex */
public final class Validator implements ValidatorListener {
    static final /* synthetic */ boolean $assertionsDisabled;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$validator$Validator;
    private boolean _booleanValue;
    private byte[] _byteArrayValue;
    private IdentityConstraint _constraintEngine;
    private BigDecimal _decimalValue;
    private double _doubleValue;
    private int _eatContent;
    private Collection _errorListener;
    private int _errorState;
    private float _floatValue;
    private GDate _gdateValue;
    private GDuration _gdurationValue;
    private SchemaTypeLoader _globalTypes;
    private boolean _invalid;
    private List _listTypes;
    private List _listValue;
    private SchemaLocalAttribute _localAttribute;
    private SchemaLocalElement _localElement;
    private QName _qnameValue;
    private SchemaField _rootField;
    private SchemaType _rootType;
    private State _stateStack;
    private String _stringValue;
    private int _suspendErrors;
    private boolean _treatLaxAsSkip;
    private SchemaType _unionType;
    private ValidatorVC _vc;
    private LinkedList _visitorPool = new LinkedList();
    private SchemaAttributeModel _wildcardAttribute;
    private SchemaParticle _wildcardElement;

    public final class State {
        static final /* synthetic */ boolean $assertionsDisabled;
        SchemaAttributeModel _attrModel;
        HashSet _attrs;
        boolean _canHaveAttrs;
        boolean _canHaveElements;
        boolean _canHaveMixedContent;
        SchemaField _field;
        boolean _hasSimpleContent;
        boolean _isEmpty;
        boolean _isNil;
        State _next;
        boolean _sawText;
        SchemaType _type;
        SchemaTypeVisitorImpl _visitor;

        static {
            if (Validator.class$org$apache$xmlbeans$impl$validator$Validator == null) {
                Validator.class$org$apache$xmlbeans$impl$validator$Validator = Validator.class$("org.apache.xmlbeans.impl.validator.Validator");
            }
            $assertionsDisabled = true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private State() {
        }

        public SchemaParticle currentParticle() {
            if ($assertionsDisabled || this._visitor != null) {
                return this._visitor.currentParticle();
            }
            throw new AssertionError();
        }

        public boolean end() {
            return !this._canHaveElements || this._visitor.visit(null);
        }

        public boolean test(QName qName) {
            return this._canHaveElements && this._visitor.testValid(qName);
        }

        public boolean visit(QName qName) {
            return this._canHaveElements && this._visitor.visit(qName);
        }
    }

    public class ValidatorVC implements ValidationContext {
        ValidatorListener.Event _event;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private ValidatorVC() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.common.ValidationContext
        public void invalid(String str) {
            Validator.this.emitError(this._event, str, null, null, null, 1001, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // org.apache.xmlbeans.impl.common.ValidationContext
        public void invalid(String str, Object[] objArr) {
            Validator.this.emitError(this._event, str, objArr, null, null, null, 1001, null);
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$validator$Validator == null) {
            class$org$apache$xmlbeans$impl$validator$Validator = class$("org.apache.xmlbeans.impl.validator.Validator");
        }
        $assertionsDisabled = true;
    }

    public Validator(SchemaType schemaType, SchemaField schemaField, SchemaTypeLoader schemaTypeLoader, XmlOptions xmlOptions, Collection collection) {
        XmlOptions xmlOptionsMaskNull = XmlOptions.maskNull(xmlOptions);
        this._errorListener = (Collection) xmlOptionsMaskNull.get(XmlOptions.ERROR_LISTENER);
        this._treatLaxAsSkip = xmlOptionsMaskNull.hasOption(XmlOptions.VALIDATE_TREAT_LAX_AS_SKIP);
        if (this._errorListener == null) {
            this._errorListener = collection;
        }
        this._constraintEngine = new IdentityConstraint(this._errorListener, schemaType.isDocumentType());
        this._globalTypes = schemaTypeLoader;
        this._rootType = schemaType;
        this._rootField = schemaField;
        this._vc = new ValidatorVC();
    }

    private void addToList(SchemaType schemaType) {
        if (schemaType.getSimpleVariety() == 1 || schemaType.getSimpleVariety() == 2) {
            if (schemaType.getUnionMemberTypes().length > 0 && getUnionType() != null) {
                schemaType = getUnionType();
                this._unionType = null;
            }
            this._listTypes.add(schemaType);
            if (schemaType.getPrimitiveType() == null) {
                this._listValue.add(null);
                return;
            }
            switch (schemaType.getPrimitiveType().getBuiltinTypeCode()) {
                case 2:
                    this._listValue.add(this._stringValue);
                    return;
                case 3:
                    this._listValue.add(this._booleanValue ? Boolean.TRUE : Boolean.FALSE);
                    this._booleanValue = false;
                    return;
                case 4:
                    this._listValue.add(this._byteArrayValue);
                    this._byteArrayValue = null;
                    return;
                case 5:
                    this._listValue.add(this._byteArrayValue);
                    this._byteArrayValue = null;
                    return;
                case 6:
                    this._listTypes.add(this._stringValue);
                    return;
                case 7:
                    this._listValue.add(this._qnameValue);
                    this._qnameValue = null;
                    return;
                case 8:
                    this._listValue.add(this._stringValue);
                    this._stringValue = null;
                    return;
                case 9:
                    this._listValue.add(new Float(this._floatValue));
                    this._floatValue = 0.0f;
                    return;
                case 10:
                    this._listValue.add(new Double(this._doubleValue));
                    this._doubleValue = 0.0d;
                    return;
                case 11:
                    this._listValue.add(this._decimalValue);
                    this._decimalValue = null;
                    return;
                case 12:
                    this._listValue.add(this._stringValue);
                    this._stringValue = null;
                    return;
                case 13:
                    this._listValue.add(this._gdurationValue);
                    this._gdurationValue = null;
                    return;
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                    this._listValue.add(this._gdateValue);
                    this._gdateValue = null;
                    return;
                default:
                    throw new RuntimeException("Unexpected primitive type code");
            }
        }
    }

    private void attrEvent(ValidatorListener.Event event) {
        QName name = event.getName();
        State state = topState();
        if (state._attrs == null) {
            state._attrs = new HashSet();
        }
        if (state._attrs.contains(name)) {
            emitFieldError(event, XmlErrorCodes.XML_DUPLICATE_ATTRIBUTE, new Object[]{QNameHelper.pretty(name)}, name, null, null, 1000, state._type);
            return;
        }
        state._attrs.add(name);
        if (!state._canHaveAttrs) {
            emitFieldError(event, XmlErrorCodes.ELEM_COMPLEX_TYPE_LOCALLY_VALID$NO_WILDCARD, new Object[]{QNameHelper.pretty(name)}, name, null, null, 1000, state._type);
            return;
        }
        SchemaAttributeModel schemaAttributeModel = state._attrModel;
        SchemaLocalAttribute attribute = schemaAttributeModel == null ? null : schemaAttributeModel.getAttribute(name);
        if (attribute != null) {
            this._localAttribute = attribute;
            if (attribute.getUse() == 1) {
                emitFieldError(event, XmlErrorCodes.ELEM_COMPLEX_TYPE_LOCALLY_VALID$PROHIBITED_ATTRIBUTE, new Object[]{QNameHelper.pretty(name)}, name, null, null, 1000, state._type);
                return;
            } else {
                this._constraintEngine.attr(event, name, attribute.getType(), validateSimpleType(attribute.getType(), attribute, event, false, false));
                return;
            }
        }
        int wildcardProcess = state._attrModel.getWildcardProcess();
        SchemaAttributeModel schemaAttributeModel2 = state._attrModel;
        this._wildcardAttribute = schemaAttributeModel2;
        if (wildcardProcess == 0) {
            emitFieldError(event, XmlErrorCodes.ELEM_COMPLEX_TYPE_LOCALLY_VALID$NO_WILDCARD, new Object[]{QNameHelper.pretty(name)}, name, null, null, 1000, state._type);
            return;
        }
        if (!schemaAttributeModel2.getWildcardSet().contains(name)) {
            emitFieldError(event, XmlErrorCodes.ELEM_COMPLEX_TYPE_LOCALLY_VALID$NOT_WILDCARD_VALID, new Object[]{QNameHelper.pretty(name)}, name, null, null, 1000, state._type);
            return;
        }
        if (wildcardProcess != 3) {
            if (wildcardProcess == 2 && this._treatLaxAsSkip) {
                return;
            }
            SchemaGlobalAttribute schemaGlobalAttributeFindAttribute = this._globalTypes.findAttribute(name);
            this._localAttribute = schemaGlobalAttributeFindAttribute;
            if (schemaGlobalAttributeFindAttribute != null) {
                this._constraintEngine.attr(event, name, schemaGlobalAttributeFindAttribute.getType(), validateSimpleType(schemaGlobalAttributeFindAttribute.getType(), schemaGlobalAttributeFindAttribute, event, false, false));
            } else {
                if (wildcardProcess == 2) {
                    return;
                }
                if (!$assertionsDisabled && wildcardProcess != 1) {
                    throw new AssertionError();
                }
                emitFieldError(event, XmlErrorCodes.ASSESS_ATTR_SCHEMA_VALID$NOT_RESOLVED, new Object[]{QNameHelper.pretty(name)}, name, null, null, 1000, state._type);
            }
        }
    }

    private void beginEvent(ValidatorListener.Event event) {
        QName qName;
        SchemaField schemaField;
        SchemaField schemaField2;
        SchemaType type;
        SchemaField schemaField3;
        SchemaField schemaField4;
        SchemaType schemaType;
        SchemaType schemaType2;
        boolean zValidateLexical;
        boolean z4;
        boolean z7;
        boolean z10;
        this._localElement = null;
        this._wildcardElement = null;
        State state = topState();
        if (state == null) {
            type = this._rootType;
            schemaField4 = this._rootField;
        } else {
            QName name = event.getName();
            boolean z11 = $assertionsDisabled;
            if (!z11 && name == null) {
                throw new AssertionError();
            }
            state._isEmpty = false;
            boolean z12 = state._isNil;
            if (z12) {
                QName name2 = state._field.getName();
                SchemaType schemaType3 = state._type;
                emitFieldError(event, XmlErrorCodes.ELEM_LOCALLY_VALID$NIL_WITH_CONTENT, null, name2, schemaType3, null, 4, schemaType3);
                this._eatContent = 1;
                return;
            }
            if (z12 || (schemaField3 = state._field) == null || !schemaField3.isFixed()) {
                qName = name;
            } else {
                Object[] objArr = {QNameHelper.pretty(state._field.getName())};
                QName name3 = state._field.getName();
                SchemaType schemaType4 = state._type;
                qName = name;
                emitFieldError(event, XmlErrorCodes.ELEM_LOCALLY_VALID$FIXED_WITH_CONTENT, objArr, name3, schemaType4, null, 2, schemaType4);
            }
            if (!state.visit(qName)) {
                findDetailedErrorBegin(event, state, qName);
                this._eatContent = 1;
                return;
            }
            SchemaParticle schemaParticleCurrentParticle = state.currentParticle();
            this._wildcardElement = schemaParticleCurrentParticle;
            if (schemaParticleCurrentParticle.getParticleType() == 5) {
                if (!schemaParticleCurrentParticle.getWildcardSet().contains(qName)) {
                    emitFieldError(event, XmlErrorCodes.PARTICLE_VALID$NOT_WILDCARD_VALID, new Object[]{QNameHelper.pretty(qName)}, qName, null, null, 2, state._type);
                    this._eatContent = 1;
                    return;
                }
                int wildcardProcess = schemaParticleCurrentParticle.getWildcardProcess();
                if (wildcardProcess == 3 || (wildcardProcess == 2 && this._treatLaxAsSkip)) {
                    this._eatContent = 1;
                    return;
                }
                SchemaGlobalElement schemaGlobalElementFindElement = this._globalTypes.findElement(qName);
                this._localElement = schemaGlobalElementFindElement;
                schemaField2 = schemaGlobalElementFindElement;
                if (schemaGlobalElementFindElement == null) {
                    if (wildcardProcess == 1) {
                        Object[] objArr2 = {QNameHelper.pretty(qName)};
                        SchemaType schemaType5 = state._type;
                        emitFieldError(event, XmlErrorCodes.ASSESS_ELEM_SCHEMA_VALID$NOT_RESOLVED, objArr2, qName, schemaType5, null, 2, schemaType5);
                    }
                    this._eatContent = 1;
                    return;
                }
            } else {
                if (!z11 && schemaParticleCurrentParticle.getParticleType() != 4) {
                    throw new AssertionError();
                }
                if (schemaParticleCurrentParticle.getName().equals(qName)) {
                    schemaField = (SchemaField) schemaParticleCurrentParticle;
                } else {
                    if (((SchemaLocalElement) schemaParticleCurrentParticle).blockSubstitution()) {
                        Object[] objArr3 = {QNameHelper.pretty(qName)};
                        SchemaType schemaType6 = state._type;
                        emitFieldError(event, XmlErrorCodes.PARTICLE_VALID$BLOCK_SUBSTITUTION, objArr3, qName, schemaType6, null, 2, schemaType6);
                        this._eatContent = 1;
                        return;
                    }
                    SchemaGlobalElement schemaGlobalElementFindElement2 = this._globalTypes.findElement(qName);
                    if (!z11 && schemaGlobalElementFindElement2 == null) {
                        throw new AssertionError();
                    }
                    if (schemaGlobalElementFindElement2 != null) {
                        this._localElement = schemaGlobalElementFindElement2;
                        schemaField = schemaGlobalElementFindElement2;
                    } else {
                        schemaField = null;
                    }
                }
                schemaField2 = schemaField;
            }
            type = schemaField2.getType();
            schemaField4 = schemaField2;
        }
        SchemaType schemaType7 = type;
        SchemaField schemaField5 = schemaField4;
        if (!$assertionsDisabled && schemaType7 == null) {
            throw new AssertionError();
        }
        if (schemaType7.isNoType()) {
            schemaType = schemaType7;
            emitFieldError(event, XmlErrorCodes.ELEM_LOCALLY_VALID$NO_TYPE, null, event.getName(), null, null, 3, null);
            this._eatContent = 1;
        } else {
            schemaType = schemaType7;
        }
        String xsiType = event.getXsiType();
        if (xsiType != null) {
            int i10 = this._errorState;
            this._suspendErrors++;
            try {
                try {
                    ValidatorVC validatorVC = this._vc;
                    validatorVC._event = null;
                    SchemaType schemaTypeFindType = this._globalTypes.findType(JavaQNameHolder.validateLexical(xsiType, validatorVC, event));
                    this._suspendErrors--;
                    schemaType2 = schemaTypeFindType;
                } catch (Throwable unused) {
                    this._errorState++;
                    this._suspendErrors--;
                    schemaType2 = null;
                }
                if (i10 != this._errorState) {
                    emitFieldError(event, XmlErrorCodes.ELEM_LOCALLY_VALID$XSI_TYPE_INVALID_QNAME, new Object[]{xsiType}, event.getName(), schemaType2, null, 3, state._type);
                    this._eatContent = 1;
                    return;
                } else if (schemaType2 == null) {
                    emitFieldError(event, XmlErrorCodes.ELEM_LOCALLY_VALID$XSI_TYPE_NOT_FOUND, new Object[]{xsiType}, event.getName(), null, null, 3, null);
                    this._eatContent = 1;
                    return;
                }
            } catch (Throwable th2) {
                this._suspendErrors--;
                throw th2;
            }
        } else {
            schemaType2 = null;
        }
        if (schemaType2 != null && !schemaType2.equals(schemaType)) {
            if (!schemaType.isAssignableFrom(schemaType2)) {
                emitFieldError(event, XmlErrorCodes.ELEM_LOCALLY_VALID$XSI_TYPE_NOT_DERIVED, new Object[]{schemaType2, schemaType}, event.getName(), schemaType, null, 3, state == null ? null : state._type);
                this._eatContent = 1;
                return;
            }
            if (schemaType.blockExtension()) {
                for (SchemaType baseType = schemaType2; !baseType.equals(schemaType); baseType = baseType.getBaseType()) {
                    if (baseType.getDerivationType() == 2) {
                        emitFieldError(event, XmlErrorCodes.ELEM_LOCALLY_VALID$XSI_TYPE_BLOCK_EXTENSION, new Object[]{schemaType2, schemaType}, event.getName(), schemaType, null, 3, state == null ? null : state._type);
                        this._eatContent = 1;
                        return;
                    }
                }
            }
            if (schemaType.blockRestriction()) {
                for (SchemaType baseType2 = schemaType2; !baseType2.equals(schemaType); baseType2 = baseType2.getBaseType()) {
                    if (baseType2.getDerivationType() == 1) {
                        emitFieldError(event, XmlErrorCodes.ELEM_LOCALLY_VALID$XSI_TYPE_BLOCK_RESTRICTION, new Object[]{schemaType2, schemaType}, event.getName(), schemaType, null, 3, state == null ? null : state._type);
                        this._eatContent = 1;
                        return;
                    }
                }
            }
            if (schemaField5 instanceof SchemaLocalElement) {
                SchemaLocalElement schemaLocalElement = (SchemaLocalElement) schemaField5;
                this._localElement = schemaLocalElement;
                if (schemaLocalElement.blockExtension() || schemaLocalElement.blockRestriction()) {
                    for (SchemaType baseType3 = schemaType2; !baseType3.equals(schemaType); baseType3 = baseType3.getBaseType()) {
                        if ((baseType3.getDerivationType() == 1 && schemaLocalElement.blockRestriction()) || (baseType3.getDerivationType() == 2 && schemaLocalElement.blockExtension())) {
                            emitFieldError(event, XmlErrorCodes.ELEM_LOCALLY_VALID$XSI_TYPE_PROHIBITED_SUBST, new Object[]{schemaType2, QNameHelper.pretty(schemaLocalElement.getName())}, schemaLocalElement.getName(), null, null, 3, null);
                            this._eatContent = 1;
                            return;
                        }
                    }
                }
            }
            schemaType = schemaType2;
        }
        boolean z13 = schemaField5 instanceof SchemaLocalElement;
        if (z13) {
            SchemaLocalElement schemaLocalElement2 = (SchemaLocalElement) schemaField5;
            this._localElement = schemaLocalElement2;
            if (schemaLocalElement2.isAbstract()) {
                emitError(event, XmlErrorCodes.ELEM_LOCALLY_VALID$ABSTRACT, new Object[]{QNameHelper.pretty(schemaLocalElement2.getName())}, schemaLocalElement2.getName(), null, null, 3, null);
                this._eatContent = 1;
                return;
            }
        }
        if (schemaType.isAbstract()) {
            emitError(event, XmlErrorCodes.ELEM_LOCALLY_VALID$ABSTRACT, new Object[]{schemaType}, event.getName(), schemaType, null, 3, state == null ? null : state._type);
            this._eatContent = 1;
            return;
        }
        String xsiNil = event.getXsiNil();
        if (xsiNil != null) {
            ValidatorVC validatorVC2 = this._vc;
            validatorVC2._event = event;
            zValidateLexical = JavaBooleanHolder.validateLexical(xsiNil, validatorVC2);
            z4 = true;
        } else {
            zValidateLexical = false;
            z4 = false;
        }
        if (z4 && (schemaField5 == null || !schemaField5.isNillable())) {
            emitFieldError(event, XmlErrorCodes.ELEM_LOCALLY_VALID$NOT_NILLABLE, null, schemaField5 == null ? null : schemaField5.getName(), schemaType, null, 3, state == null ? null : state._type);
            this._eatContent = 1;
            return;
        }
        if (zValidateLexical && schemaField5 != null && schemaField5.isFixed()) {
            z7 = zValidateLexical;
            z10 = z13;
            emitFieldError(event, XmlErrorCodes.ELEM_LOCALLY_VALID$NIL_WITH_FIXED, null, schemaField5.getName(), schemaType, null, 3, state == null ? null : state._type);
        } else {
            z7 = zValidateLexical;
            z10 = z13;
        }
        newState(schemaType, schemaField5, z7);
        this._constraintEngine.element(event, schemaType, z10 ? ((SchemaLocalElement) schemaField5).getIdentityConstraints() : null);
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public void emitError(ValidatorListener.Event event, String str, QName qName, SchemaType schemaType, List list, int i10, SchemaType schemaType2) {
        emitError(event, str, null, null, 0, null, qName, schemaType, list, i10, schemaType2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void emitFieldError(ValidatorListener.Event event, String str, QName qName, SchemaType schemaType, List list, int i10, SchemaType schemaType2) {
        emitFieldError(event, str, null, null, 0, qName, schemaType, list, i10, schemaType2);
    }

    private void endAttrsEvent(ValidatorListener.Event event) {
        State state = topState();
        SchemaAttributeModel schemaAttributeModel = state._attrModel;
        if (schemaAttributeModel != null) {
            for (SchemaLocalAttribute schemaLocalAttribute : schemaAttributeModel.getAttributes()) {
                HashSet hashSet = state._attrs;
                if (hashSet == null || !hashSet.contains(schemaLocalAttribute.getName())) {
                    if (schemaLocalAttribute.getUse() == 3) {
                        emitFieldError(event, XmlErrorCodes.ELEM_COMPLEX_TYPE_LOCALLY_VALID$MISSING_REQUIRED_ATTRIBUTE, new Object[]{QNameHelper.pretty(schemaLocalAttribute.getName())}, schemaLocalAttribute.getName(), null, null, 1000, state._type);
                    } else if (schemaLocalAttribute.isDefault() || schemaLocalAttribute.isFixed()) {
                        this._constraintEngine.attr(event, schemaLocalAttribute.getName(), schemaLocalAttribute.getType(), schemaLocalAttribute.getDefaultText());
                    }
                }
            }
        }
    }

    private void endEvent(ValidatorListener.Event event) {
        this._localElement = null;
        this._wildcardElement = null;
        State state = topState();
        if (!state._isNil) {
            if (!state.end()) {
                findDetailedErrorEnd(event, state);
            }
            if (state._isEmpty) {
                handleText(event, true, state._field);
            }
        }
        popState(event);
        this._constraintEngine.endElement(event);
    }

    private void findDetailedErrorBegin(ValidatorListener.Event event, State state, QName qName) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (SchemaProperty schemaProperty : state._type.getElementProperties()) {
            if (state.test(schemaProperty.getName())) {
                if (BigInteger.ZERO.compareTo(schemaProperty.getMinOccurs()) == 0) {
                    arrayList2.add(schemaProperty.getName());
                } else {
                    arrayList.add(schemaProperty.getName());
                }
            }
        }
        List list = arrayList.size() > 0 ? arrayList : arrayList2;
        if (list.size() <= 0) {
            emitFieldError(event, XmlErrorCodes.ELEM_COMPLEX_TYPE_LOCALLY_VALID$ELEMENT_NOT_ALLOWED, new Object[]{QNameHelper.pretty(qName)}, qName, null, null, 1, state._type);
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            stringBuffer.append(QNameHelper.pretty((QName) it.next()));
            if (it.hasNext()) {
                stringBuffer.append(" ");
            }
        }
        emitFieldError(event, XmlErrorCodes.ELEM_COMPLEX_TYPE_LOCALLY_VALID$EXPECTED_DIFFERENT_ELEMENT, new Object[]{new Integer(list.size()), stringBuffer.toString(), QNameHelper.pretty(qName)}, qName, null, list, 1, state._type);
    }

    private void findDetailedErrorEnd(ValidatorListener.Event event, State state) {
        SchemaProperty[] elementProperties = state._type.getElementProperties();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (SchemaProperty schemaProperty : elementProperties) {
            if (state.test(schemaProperty.getName())) {
                if (BigInteger.ZERO.compareTo(schemaProperty.getMinOccurs()) == 0) {
                    arrayList2.add(schemaProperty.getName());
                } else {
                    arrayList.add(schemaProperty.getName());
                }
            }
        }
        List list = arrayList.size() > 0 ? arrayList : arrayList2;
        if (list.size() <= 0) {
            emitFieldError(event, XmlErrorCodes.ELEM_COMPLEX_TYPE_LOCALLY_VALID$EXPECTED_ELEMENT, null, null, null, null, 2, state._type);
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            stringBuffer.append(QNameHelper.pretty((QName) it.next()));
            if (it.hasNext()) {
                stringBuffer.append(" ");
            }
        }
        emitFieldError(event, XmlErrorCodes.ELEM_COMPLEX_TYPE_LOCALLY_VALID$MISSING_ELEMENT, new Object[]{new Integer(list.size()), stringBuffer.toString()}, null, null, list, 1, state._type);
    }

    private void handleText(ValidatorListener.Event event, boolean z4, SchemaField schemaField) {
        State state = topState();
        if (!state._sawText) {
            if (state._hasSimpleContent) {
                this._constraintEngine.text(event, state._type, validateSimpleType(state._type, schemaField, event, z4, true), false);
            } else if (state._canHaveMixedContent) {
                SchemaType schemaType = XmlString.type;
                this._constraintEngine.text(event, schemaType, validateSimpleType(schemaType, schemaField, event, z4, true), false);
            } else if (z4) {
                this._constraintEngine.text(event, state._type, null, true);
            } else {
                this._constraintEngine.text(event, state._type, "", false);
            }
        }
        if (!z4 && !state._canHaveMixedContent && !event.textIsWhitespace() && !state._hasSimpleContent) {
            if (schemaField instanceof SchemaLocalElement) {
                SchemaLocalElement schemaLocalElement = (SchemaLocalElement) schemaField;
                if (!$assertionsDisabled && state._type.getContentType() != 1 && state._type.getContentType() != 3) {
                    throw new AssertionError();
                }
                emitError(event, state._type.getContentType() == 1 ? XmlErrorCodes.ELEM_COMPLEX_TYPE_LOCALLY_VALID$EMPTY_WITH_CONTENT : XmlErrorCodes.ELEM_COMPLEX_TYPE_LOCALLY_VALID$ELEMENT_ONLY_WITH_TEXT, new Object[]{QNameHelper.pretty(schemaLocalElement.getName())}, schemaLocalElement.getName(), schemaField.getType(), null, 3, null);
            } else {
                emitError(event, "Can't have mixed content", event.getName(), state._type, null, 3, null);
            }
        }
        if (z4) {
            return;
        }
        state._sawText = true;
    }

    private SchemaTypeVisitorImpl initVisitor(SchemaParticle schemaParticle) {
        if (this._visitorPool.isEmpty()) {
            return new SchemaTypeVisitorImpl(schemaParticle);
        }
        SchemaTypeVisitorImpl schemaTypeVisitorImpl = (SchemaTypeVisitorImpl) this._visitorPool.removeLast();
        schemaTypeVisitorImpl.init(schemaParticle);
        return schemaTypeVisitorImpl;
    }

    private void newState(SchemaType schemaType, SchemaField schemaField, boolean z4) {
        State state = new State();
        state._type = schemaType;
        state._field = schemaField;
        state._isEmpty = true;
        state._isNil = z4;
        if (schemaType.isSimpleType()) {
            state._hasSimpleContent = true;
        } else {
            state._canHaveAttrs = true;
            state._attrModel = schemaType.getAttributeModel();
            int contentType = schemaType.getContentType();
            if (contentType != 1) {
                if (contentType != 2) {
                    if (contentType != 3) {
                        if (contentType != 4) {
                            throw new RuntimeException("Unexpected content type");
                        }
                        state._canHaveMixedContent = true;
                    }
                    SchemaParticle contentModel = schemaType.getContentModel();
                    boolean z7 = contentModel != null;
                    state._canHaveElements = z7;
                    if (z7) {
                        state._visitor = initVisitor(contentModel);
                    }
                } else {
                    state._hasSimpleContent = true;
                }
            }
        }
        pushState(state);
    }

    private void poolVisitor(SchemaTypeVisitorImpl schemaTypeVisitorImpl) {
        this._visitorPool.add(schemaTypeVisitorImpl);
    }

    private void popState(ValidatorListener.Event event) {
        SchemaTypeVisitorImpl schemaTypeVisitorImpl = this._stateStack._visitor;
        if (schemaTypeVisitorImpl != null) {
            poolVisitor(schemaTypeVisitorImpl);
            this._stateStack._visitor = null;
        }
        this._stateStack = this._stateStack._next;
    }

    private void pushState(State state) {
        state._next = this._stateStack;
        this._stateStack = state;
    }

    private void resetValues() {
        this._wildcardAttribute = null;
        this._stringValue = null;
        this._decimalValue = null;
        this._booleanValue = false;
        this._floatValue = 0.0f;
        this._doubleValue = 0.0d;
        this._qnameValue = null;
        this._gdateValue = null;
        this._gdurationValue = null;
        this._byteArrayValue = null;
        this._listValue = null;
        this._listTypes = null;
        this._unionType = null;
        this._localAttribute = null;
    }

    private void textEvent(ValidatorListener.Event event) {
        State state = topState();
        if (state._isNil) {
            QName name = state._field.getName();
            SchemaType schemaType = state._type;
            emitFieldError(event, XmlErrorCodes.ELEM_LOCALLY_VALID$NIL_WITH_CONTENT, null, name, schemaType, null, 4, schemaType);
        } else {
            handleText(event, false, state._field);
        }
        state._isEmpty = false;
    }

    private State topState() {
        return this._stateStack;
    }

    private void validateAtomicType(SchemaType schemaType, String str, ValidatorListener.Event event) {
        if (!$assertionsDisabled && schemaType.getSimpleVariety() != 1) {
            throw new AssertionError();
        }
        int i10 = this._errorState;
        this._vc._event = event;
        switch (schemaType.getPrimitiveType().getBuiltinTypeCode()) {
            case 2:
                this._stringValue = str;
                return;
            case 3:
                this._booleanValue = JavaBooleanHolderEx.validateLexical(str, schemaType, this._vc);
                return;
            case 4:
                byte[] bArrValidateLexical = JavaBase64Holder.validateLexical(str, schemaType, this._vc);
                if (bArrValidateLexical != null) {
                    JavaBase64HolderEx.validateValue(bArrValidateLexical, schemaType, this._vc);
                }
                this._byteArrayValue = bArrValidateLexical;
                return;
            case 5:
                byte[] bArrValidateLexical2 = JavaHexBinaryHolder.validateLexical(str, schemaType, this._vc);
                if (bArrValidateLexical2 != null) {
                    JavaHexBinaryHolderEx.validateValue(bArrValidateLexical2, schemaType, this._vc);
                }
                this._byteArrayValue = bArrValidateLexical2;
                return;
            case 6:
                JavaUriHolderEx.validateLexical(str, schemaType, this._vc);
                this._stringValue = str;
                return;
            case 7:
                QName qNameValidateLexical = JavaQNameHolderEx.validateLexical(str, schemaType, this._vc, event);
                if (i10 == this._errorState) {
                    JavaQNameHolderEx.validateValue(qNameValidateLexical, schemaType, this._vc);
                }
                this._qnameValue = qNameValidateLexical;
                return;
            case 8:
                this._stringValue = str;
                return;
            case 9:
                float fValidateLexical = JavaFloatHolderEx.validateLexical(str, schemaType, this._vc);
                if (i10 == this._errorState) {
                    JavaFloatHolderEx.validateValue(fValidateLexical, schemaType, this._vc);
                }
                this._floatValue = fValidateLexical;
                return;
            case 10:
                double dValidateLexical = JavaDoubleHolderEx.validateLexical(str, schemaType, this._vc);
                if (i10 == this._errorState) {
                    JavaDoubleHolderEx.validateValue(dValidateLexical, schemaType, this._vc);
                }
                this._doubleValue = dValidateLexical;
                return;
            case 11:
                JavaDecimalHolderEx.validateLexical(str, schemaType, this._vc);
                if (i10 == this._errorState) {
                    BigDecimal bigDecimal = new BigDecimal(str);
                    this._decimalValue = bigDecimal;
                    JavaDecimalHolderEx.validateValue(bigDecimal, schemaType, this._vc);
                    return;
                }
                return;
            case 12:
                JavaStringEnumerationHolderEx.validateLexical(str, schemaType, this._vc);
                this._stringValue = str;
                return;
            case 13:
                GDuration gDurationValidateLexical = JavaGDurationHolderEx.validateLexical(str, schemaType, this._vc);
                if (gDurationValidateLexical != null) {
                    JavaGDurationHolderEx.validateValue(gDurationValidateLexical, schemaType, this._vc);
                }
                this._gdurationValue = gDurationValidateLexical;
                return;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                GDate gDateValidateLexical = JavaGDateHolderEx.validateLexical(str, schemaType, this._vc);
                if (gDateValidateLexical != null) {
                    JavaGDateHolderEx.validateValue(gDateValidateLexical, schemaType, this._vc);
                }
                this._gdateValue = gDateValidateLexical;
                return;
            default:
                throw new RuntimeException("Unexpected primitive type code");
        }
    }

    private void validateListType(SchemaType schemaType, String str, ValidatorListener.Event event) {
        int i10;
        int intValue;
        int intValue2;
        int intValue3;
        int i11 = this._errorState;
        if (!schemaType.matchPatternFacet(str)) {
            emitError(event, XmlErrorCodes.DATATYPE_VALID$PATTERN_VALID, new Object[]{XmlErrorCodes.LIST, str, QNameHelper.readable(schemaType)}, null, schemaType, null, 2000, null);
        }
        String[] strArrSplit_list = XmlListImpl.split_list(str);
        XmlAnySimpleType facet = schemaType.getFacet(0);
        if (facet == null || (intValue3 = ((SimpleValue) facet).getIntValue()) == strArrSplit_list.length) {
            i10 = 0;
        } else {
            i10 = 0;
            emitError(event, XmlErrorCodes.DATATYPE_LENGTH_VALID$LIST_LENGTH, new Object[]{str, new Integer(strArrSplit_list.length), new Integer(intValue3), QNameHelper.readable(schemaType)}, null, schemaType, null, 2000, null);
        }
        XmlAnySimpleType facet2 = schemaType.getFacet(1);
        if (facet2 != null && (intValue2 = ((SimpleValue) facet2).getIntValue()) > strArrSplit_list.length) {
            emitError(event, XmlErrorCodes.DATATYPE_LENGTH_VALID$LIST_LENGTH, new Object[]{str, new Integer(strArrSplit_list.length), new Integer(intValue2), QNameHelper.readable(schemaType)}, null, schemaType, null, 2000, null);
        }
        XmlAnySimpleType facet3 = schemaType.getFacet(2);
        if (facet3 != null && (intValue = ((SimpleValue) facet3).getIntValue()) < strArrSplit_list.length) {
            emitError(event, XmlErrorCodes.DATATYPE_LENGTH_VALID$LIST_LENGTH, new Object[]{str, new Integer(strArrSplit_list.length), new Integer(intValue), QNameHelper.readable(schemaType)}, null, schemaType, null, 2000, null);
        }
        SchemaType listItemType = schemaType.getListItemType();
        this._listValue = new ArrayList();
        this._listTypes = new ArrayList();
        for (int i12 = i10; i12 < strArrSplit_list.length; i12++) {
            validateSimpleType(listItemType, strArrSplit_list[i12], event);
            addToList(listItemType);
        }
        if (i11 != this._errorState || schemaType.getEnumerationValues() == null) {
            return;
        }
        NamespaceContext.push(new NamespaceContext(event));
        try {
            try {
                ((SchemaTypeImpl) schemaType).newValidatingValue(str);
            } catch (XmlValueOutOfRangeException unused) {
                emitError(event, XmlErrorCodes.DATATYPE_ENUM_VALID, new Object[]{XmlErrorCodes.LIST, str, QNameHelper.readable(schemaType)}, null, schemaType, null, 2000, null);
            }
        } finally {
            NamespaceContext.pop();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private String validateSimpleType(SchemaType schemaType, SchemaField schemaField, ValidatorListener.Event event, boolean z4, boolean z7) {
        String text;
        String str;
        if (!schemaType.isSimpleType() && schemaType.getContentType() != 2) {
            if ($assertionsDisabled) {
                return null;
            }
            throw new AssertionError();
        }
        if (schemaType.isNoType()) {
            emitError(event, schemaField.isAttribute() ? XmlErrorCodes.ATTR_LOCALLY_VALID$NO_TYPE : XmlErrorCodes.ELEM_LOCALLY_VALID$NO_TYPE, null, schemaField.getName(), schemaType, null, 3, null);
            return null;
        }
        if (z4) {
            text = "";
        } else {
            int whiteSpaceRule = schemaType.getWhiteSpaceRule();
            text = whiteSpaceRule == 1 ? event.getText() : event.getText(whiteSpaceRule);
        }
        if (text.length() == 0 && z7 && schemaField != null && (schemaField.isDefault() || schemaField.isFixed())) {
            if (!XmlQName.type.isAssignableFrom(schemaType)) {
                String strCollapse = XmlWhitespace.collapse(schemaField.getDefaultText(), schemaType.getWhiteSpaceRule());
                if (validateSimpleType(schemaType, strCollapse, event)) {
                    return strCollapse;
                }
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer("Default QName values are unsupported for ");
            stringBuffer.append(QNameHelper.readable(schemaType));
            stringBuffer.append(" - ignoring.");
            emitError(event, stringBuffer.toString(), null, null, 2, schemaField.getName(), null, schemaType, null, 3, null);
            return null;
        }
        if (!validateSimpleType(schemaType, text, event)) {
            return null;
        }
        if (schemaField != null && schemaField.isFixed()) {
            String strCollapse2 = XmlWhitespace.collapse(schemaField.getDefaultText(), schemaType.getWhiteSpaceRule());
            if (!validateSimpleType(schemaType, strCollapse2, event)) {
                return null;
            }
            if (!schemaType.newValue(text).valueEquals(schemaType.newValue(strCollapse2))) {
                if (schemaField.isAttribute()) {
                    emitError(event, XmlErrorCodes.ATTR_LOCALLY_VALID$FIXED, new Object[]{text, strCollapse2, QNameHelper.pretty(event.getName())}, null, schemaField.getType(), null, 3, null);
                } else {
                    if (schemaField.getType().getContentType() == 4) {
                        str = XmlErrorCodes.ELEM_LOCALLY_VALID$FIXED_VALID_MIXED_CONTENT;
                    } else if (schemaType.isSimpleType()) {
                        str = XmlErrorCodes.ELEM_LOCALLY_VALID$FIXED_VALID_SIMPLE_TYPE;
                    } else {
                        if (!$assertionsDisabled) {
                            throw new AssertionError("Element with fixed may not be EMPTY or ELEMENT_ONLY");
                        }
                        str = null;
                    }
                    emitError(event, str, new Object[]{text, strCollapse2}, schemaField.getName(), schemaField.getType(), null, 3, null);
                }
                return null;
            }
        }
        return text;
    }

    private void validateUnionType(SchemaType schemaType, String str, ValidatorListener.Event event) {
        if (!schemaType.matchPatternFacet(str)) {
            emitError(event, XmlErrorCodes.DATATYPE_VALID$PATTERN_VALID, new Object[]{XmlErrorCodes.UNION, str, QNameHelper.readable(schemaType)}, null, schemaType, null, 3000, null);
        }
        SchemaType[] unionMemberTypes = schemaType.getUnionMemberTypes();
        int i10 = this._errorState;
        int i11 = 0;
        String strCollapse = str;
        int i12 = 0;
        int i13 = 1;
        while (true) {
            if (i12 >= unionMemberTypes.length) {
                break;
            }
            int whiteSpaceRule = unionMemberTypes[i12].getWhiteSpaceRule();
            if (whiteSpaceRule == 0) {
                whiteSpaceRule = 1;
            }
            if (whiteSpaceRule != i13) {
                strCollapse = XmlWhitespace.collapse(str, whiteSpaceRule);
                i13 = whiteSpaceRule;
            }
            int i14 = this._errorState;
            this._suspendErrors++;
            try {
                validateSimpleType(unionMemberTypes[i12], strCollapse, event);
                this._suspendErrors--;
                if (i14 == this._errorState) {
                    this._unionType = unionMemberTypes[i12];
                    break;
                }
                i12++;
            } catch (Throwable th2) {
                this._suspendErrors--;
                throw th2;
            }
        }
        this._errorState = i10;
        if (i12 >= unionMemberTypes.length) {
            emitError(event, XmlErrorCodes.DATATYPE_VALID$UNION, new Object[]{str, QNameHelper.readable(schemaType)}, null, schemaType, null, 3000, null);
            return;
        }
        XmlAnySimpleType[] enumerationValues = schemaType.getEnumerationValues();
        if (enumerationValues != null) {
            NamespaceContext.push(new NamespaceContext(event));
            try {
                try {
                    XmlAnySimpleType xmlAnySimpleTypeNewValue = schemaType.newValue(str);
                    while (i11 < enumerationValues.length && !xmlAnySimpleTypeNewValue.valueEquals(enumerationValues[i11])) {
                        i11++;
                    }
                    if (i11 >= enumerationValues.length) {
                        emitError(event, XmlErrorCodes.DATATYPE_ENUM_VALID, new Object[]{XmlErrorCodes.UNION, str, QNameHelper.readable(schemaType)}, null, schemaType, null, 3000, null);
                    }
                } catch (XmlValueOutOfRangeException unused) {
                    emitError(event, XmlErrorCodes.DATATYPE_ENUM_VALID, new Object[]{XmlErrorCodes.UNION, str, QNameHelper.readable(schemaType)}, null, schemaType, null, 3000, null);
                }
                NamespaceContext.pop();
            } catch (Throwable th3) {
                NamespaceContext.pop();
                throw th3;
            }
        }
    }

    public boolean getBooleanValue() {
        return this._booleanValue;
    }

    public byte[] getByteArrayValue() {
        return this._byteArrayValue;
    }

    public SchemaLocalAttribute getCurrentAttribute() {
        return this._localAttribute;
    }

    public SchemaLocalElement getCurrentElement() {
        State state;
        SchemaLocalElement schemaLocalElement = this._localElement;
        if (schemaLocalElement != null) {
            return schemaLocalElement;
        }
        if (this._eatContent <= 0 && (state = this._stateStack) != null) {
            SchemaField schemaField = state._field;
            if (schemaField instanceof SchemaLocalElement) {
                return (SchemaLocalElement) schemaField;
            }
        }
        return null;
    }

    public SchemaType getCurrentElementSchemaType() {
        State state = topState();
        if (state != null) {
            return state._type;
        }
        return null;
    }

    public SchemaAttributeModel getCurrentWildcardAttribute() {
        return this._wildcardAttribute;
    }

    public SchemaParticle getCurrentWildcardElement() {
        return this._wildcardElement;
    }

    public BigDecimal getDecimalValue() {
        return this._decimalValue;
    }

    public double getDoubleValue() {
        return this._doubleValue;
    }

    public float getFloatValue() {
        return this._floatValue;
    }

    public GDate getGDateValue() {
        return this._gdateValue;
    }

    public GDuration getGDurationValue() {
        return this._gdurationValue;
    }

    public List getListTypes() {
        return this._listTypes;
    }

    public List getListValue() {
        return this._listValue;
    }

    public QName getQNameValue() {
        return this._qnameValue;
    }

    public String getStringValue() {
        return this._stringValue;
    }

    public SchemaType getUnionType() {
        return this._unionType;
    }

    public boolean isValid() {
        return !this._invalid && this._constraintEngine.isValid();
    }

    @Override // org.apache.xmlbeans.impl.common.ValidatorListener
    public void nextEvent(int i10, ValidatorListener.Event event) {
        resetValues();
        int i11 = this._eatContent;
        if (i11 > 0) {
            if (i10 == 1) {
                this._eatContent = i11 + 1;
                return;
            } else {
                if (i10 != 2) {
                    return;
                }
                this._eatContent = i11 - 1;
                return;
            }
        }
        if (!$assertionsDisabled && i10 != 1 && i10 != 4 && i10 != 2 && i10 != 3 && i10 != 5) {
            throw new AssertionError();
        }
        if (i10 == 1) {
            beginEvent(event);
            return;
        }
        if (i10 == 2) {
            endEvent(event);
            return;
        }
        if (i10 == 3) {
            textEvent(event);
        } else if (i10 == 4) {
            attrEvent(event);
        } else {
            if (i10 != 5) {
                return;
            }
            endAttrsEvent(event);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX INFO: Access modifiers changed from: private */
    public void emitError(ValidatorListener.Event event, String str, Object[] objArr, QName qName, SchemaType schemaType, List list, int i10, SchemaType schemaType2) {
        emitError(event, null, str, objArr, 0, null, qName, schemaType, list, i10, schemaType2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private void emitFieldError(ValidatorListener.Event event, String str, Object[] objArr, QName qName, SchemaType schemaType, List list, int i10, SchemaType schemaType2) {
        emitFieldError(event, null, str, objArr, 0, qName, schemaType, list, i10, schemaType2);
    }

    private void emitError(ValidatorListener.Event event, String str, String str2, Object[] objArr, int i10, QName qName, QName qName2, SchemaType schemaType, List list, int i11, SchemaType schemaType2) {
        XmlValidationError xmlValidationErrorForLocationWithDetails;
        this._errorState++;
        if (this._suspendErrors == 0) {
            if (i10 == 0) {
                this._invalid = true;
            }
            if (this._errorListener != null) {
                if (!$assertionsDisabled && event == null) {
                    throw new AssertionError();
                }
                XmlCursor locationAsCursor = event.getLocationAsCursor();
                if (locationAsCursor != null) {
                    xmlValidationErrorForLocationWithDetails = XmlValidationError.forCursorWithDetails(str, str2, objArr, i10, locationAsCursor, qName, qName2, schemaType, list, i11, schemaType2);
                } else {
                    xmlValidationErrorForLocationWithDetails = XmlValidationError.forLocationWithDetails(str, str2, objArr, i10, event.getLocation(), qName, qName2, schemaType, list, i11, schemaType2);
                }
                this._errorListener.add(xmlValidationErrorForLocationWithDetails);
            }
        }
    }

    private void emitFieldError(ValidatorListener.Event event, String str, String str2, Object[] objArr, int i10, QName qName, SchemaType schemaType, List list, int i11, SchemaType schemaType2) {
        SchemaField schemaField;
        State state = this._stateStack;
        emitError(event, str, str2, objArr, i10, (state == null || (schemaField = state._field) == null) ? null : schemaField.getName(), qName, schemaType, list, i11, schemaType2);
    }

    private boolean validateSimpleType(SchemaType schemaType, String str, ValidatorListener.Event event) {
        if (!schemaType.isSimpleType() && schemaType.getContentType() != 2) {
            if ($assertionsDisabled) {
                throw new RuntimeException("Not a simple type");
            }
            throw new AssertionError();
        }
        int i10 = this._errorState;
        int simpleVariety = schemaType.getSimpleVariety();
        if (simpleVariety == 1) {
            validateAtomicType(schemaType, str, event);
        } else if (simpleVariety == 2) {
            validateUnionType(schemaType, str, event);
        } else if (simpleVariety == 3) {
            validateListType(schemaType, str, event);
        } else {
            throw new RuntimeException("Unexpected simple variety");
        }
        return i10 == this._errorState;
    }
}
