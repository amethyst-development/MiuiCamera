package yf;

import Bf.B;
import Bf.C0766t;
import Bf.E;
import Bf.F;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.M;
import Cf.h;
import Df.a;
import Df.c;
import Ef.I;
import Ef.O;
import ag.C1195b;
import ag.C1196c;
import ag.C1197d;
import ag.C1199f;
import hg.C2718b;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import org.apache.xmlbeans.impl.schema.SoapEncSchemaTypeSystem;
import qg.c;
import rg.AbstractC3250C;
import rg.C3251D;
import rg.J;
import rg.a0;
import rg.h0;
import rg.o0;
import rg.q0;
import yf.InterfaceC3725a;
import yf.m;
import zf.C3788a;
import zf.EnumC3790c;

/* JADX INFO: loaded from: classes6.dex */
public abstract class j {
    public static final C1199f e = C1199f.i("<built-ins module>");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I f30425a;
    public final qg.i<a> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qg.g<C1199f, InterfaceC0752e> f30426c;
    public final qg.c d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final EnumMap f30427a;
        public final HashMap b;

        public a() {
            throw null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a(EnumMap enumMap, HashMap map, HashMap map2) {
            this.f30427a = enumMap;
            this.b = map2;
        }
    }

    public j(qg.c cVar) {
        this.d = cVar;
        cVar.e(new g(this));
        this.b = cVar.e(new h(this));
        this.f30426c = cVar.c(new i(this));
    }

    public static boolean A(AbstractC3250C abstractC3250C, C1197d c1197d) {
        if (abstractC3250C == null) {
            a(97);
            throw null;
        }
        if (c1197d != null) {
            return H(abstractC3250C.D0(), c1197d);
        }
        a(98);
        throw null;
    }

    public static boolean B(AbstractC3250C abstractC3250C, C1197d c1197d) {
        if (c1197d != null) {
            return A(abstractC3250C, c1197d) && !abstractC3250C.E0();
        }
        a(135);
        throw null;
    }

    public static boolean C(InterfaceC0767u interfaceC0767u) {
        if (interfaceC0767u.a().getAnnotations().e(m.a.f30493m)) {
            return true;
        }
        if (!(interfaceC0767u instanceof M)) {
            return false;
        }
        M m4 = (M) interfaceC0767u;
        boolean zW = m4.w();
        O getter = m4.getGetter();
        Bf.O setter = m4.getSetter();
        if (getter != null && C(getter)) {
            if (!zW) {
                return true;
            }
            if (setter != null && C(setter)) {
                return true;
            }
        }
        return false;
    }

    public static boolean D(AbstractC3250C abstractC3250C, C1197d c1197d) {
        if (c1197d != null) {
            return !abstractC3250C.E0() && A(abstractC3250C, c1197d);
        }
        a(106);
        throw null;
    }

    public static boolean E(AbstractC3250C abstractC3250C) {
        if (abstractC3250C == null) {
            a(136);
            throw null;
        }
        if (abstractC3250C != null) {
            return A(abstractC3250C, m.a.b) && !o0.f(abstractC3250C);
        }
        a(138);
        throw null;
    }

    public static boolean F(AbstractC3250C abstractC3250C) {
        if (abstractC3250C != null) {
            InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
            return (interfaceC0755hC == null || r(interfaceC0755hC) == null) ? false : true;
        }
        a(91);
        throw null;
    }

    public static boolean G(AbstractC3250C abstractC3250C) {
        if (abstractC3250C == null) {
            a(94);
            throw null;
        }
        if (!abstractC3250C.E0()) {
            InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
            if (interfaceC0755hC instanceof InterfaceC0752e) {
                InterfaceC0752e interfaceC0752e = (InterfaceC0752e) interfaceC0755hC;
                if (interfaceC0752e == null) {
                    a(96);
                    throw null;
                }
                if (t(interfaceC0752e) != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean H(a0 a0Var, C1197d c1197d) {
        if (a0Var == null) {
            a(101);
            throw null;
        }
        if (c1197d != null) {
            InterfaceC0755h interfaceC0755hC = a0Var.c();
            return (interfaceC0755hC instanceof InterfaceC0752e) && b((InterfaceC0752e) interfaceC0755hC, c1197d);
        }
        a(102);
        throw null;
    }

    public static boolean I(InterfaceC0755h interfaceC0755h) {
        if (interfaceC0755h == null) {
            a(10);
            throw null;
        }
        for (InterfaceC0758k interfaceC0758kD = interfaceC0755h; interfaceC0758kD != null; interfaceC0758kD = interfaceC0758kD.d()) {
            if (interfaceC0758kD instanceof E) {
                return ((E) interfaceC0758kD).c().h(m.f30449j);
            }
        }
        return false;
    }

    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 46:
            case 53:
            case 67:
            case 71:
            case 72:
            case 73:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
            case 85:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                i11 = 2;
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 46:
            case 53:
            case 67:
            case 71:
            case 72:
            case 73:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
            case 85:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 72:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case 76:
            case 77:
            case 89:
            case 96:
            case 103:
            case 107:
            case 108:
            case 143:
            case 146:
            case 147:
            case 149:
            case 157:
            case 158:
            case 159:
            case 160:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 98:
            case 100:
            case 102:
            case 104:
            case 106:
            case 135:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 53:
            case 88:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 97:
            case 99:
            case 105:
            case 109:
            case 110:
            case 111:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 136:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 144:
            case 145:
            case 148:
            case 150:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 162:
                objArr[0] = "type";
                break;
            case 46:
                objArr[0] = "classSimpleName";
                break;
            case 67:
                objArr[0] = SoapEncSchemaTypeSystem.ARRAY_TYPE;
                break;
            case 71:
                objArr[0] = "notNullArrayType";
                break;
            case 73:
                objArr[0] = "primitiveType";
                break;
            case 75:
                objArr[0] = "kotlinType";
                break;
            case 78:
            case 82:
                objArr[0] = "projectionType";
                break;
            case 79:
            case 83:
            case 85:
                objArr[0] = "argument";
                break;
            case 80:
                objArr[0] = "annotations";
                break;
            case 101:
                objArr[0] = "typeConstructor";
                break;
            case 112:
                objArr[0] = "classDescriptor";
                break;
            case 161:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i10) {
            case 3:
                objArr[1] = "getAdditionalClassPartsProvider";
                break;
            case 4:
                objArr[1] = "getPlatformDependentDeclarationFilter";
                break;
            case 5:
                objArr[1] = "getClassDescriptorFactories";
                break;
            case 6:
                objArr[1] = "getStorageManager";
                break;
            case 7:
                objArr[1] = "getBuiltInsModule";
                break;
            case 8:
                objArr[1] = "getBuiltInPackagesImportedByDefault";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 46:
            case 53:
            case 67:
            case 71:
            case 72:
            case 73:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
            case 85:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 11:
                objArr[1] = "getBuiltInsPackageScope";
                break;
            case 13:
                objArr[1] = "getBuiltInClassByFqName";
                break;
            case 15:
                objArr[1] = "getBuiltInClassByName";
                break;
            case 18:
                objArr[1] = "getSuspendFunction";
                break;
            case 19:
                objArr[1] = "getKFunction";
                break;
            case 20:
                objArr[1] = "getKSuspendFunction";
                break;
            case 21:
                objArr[1] = "getKClass";
                break;
            case 22:
                objArr[1] = "getKCallable";
                break;
            case 23:
                objArr[1] = "getKProperty";
                break;
            case 24:
                objArr[1] = "getKProperty0";
                break;
            case 25:
                objArr[1] = "getKProperty1";
                break;
            case 26:
                objArr[1] = "getKProperty2";
                break;
            case 27:
                objArr[1] = "getKMutableProperty0";
                break;
            case 28:
                objArr[1] = "getKMutableProperty1";
                break;
            case 29:
                objArr[1] = "getKMutableProperty2";
                break;
            case 30:
                objArr[1] = "getIterator";
                break;
            case 31:
                objArr[1] = "getIterable";
                break;
            case 32:
                objArr[1] = "getMutableIterable";
                break;
            case 33:
                objArr[1] = "getMutableIterator";
                break;
            case 34:
                objArr[1] = "getCollection";
                break;
            case 35:
                objArr[1] = "getMutableCollection";
                break;
            case 36:
                objArr[1] = "getList";
                break;
            case 37:
                objArr[1] = "getMutableList";
                break;
            case 38:
                objArr[1] = "getSet";
                break;
            case 39:
                objArr[1] = "getMutableSet";
                break;
            case 40:
                objArr[1] = "getMap";
                break;
            case 41:
                objArr[1] = "getMutableMap";
                break;
            case 42:
                objArr[1] = "getMapEntry";
                break;
            case 43:
                objArr[1] = "getMutableMapEntry";
                break;
            case 44:
                objArr[1] = "getListIterator";
                break;
            case 45:
                objArr[1] = "getMutableListIterator";
                break;
            case 47:
                objArr[1] = "getBuiltInTypeByClassName";
                break;
            case 48:
                objArr[1] = "getNothingType";
                break;
            case 49:
                objArr[1] = "getNullableNothingType";
                break;
            case 50:
                objArr[1] = "getAnyType";
                break;
            case 51:
                objArr[1] = "getNullableAnyType";
                break;
            case 52:
                objArr[1] = "getDefaultBound";
                break;
            case 54:
                objArr[1] = "getPrimitiveKotlinType";
                break;
            case 55:
                objArr[1] = "getNumberType";
                break;
            case 56:
                objArr[1] = "getByteType";
                break;
            case 57:
                objArr[1] = "getShortType";
                break;
            case 58:
                objArr[1] = "getIntType";
                break;
            case 59:
                objArr[1] = "getLongType";
                break;
            case 60:
                objArr[1] = "getFloatType";
                break;
            case 61:
                objArr[1] = "getDoubleType";
                break;
            case 62:
                objArr[1] = "getCharType";
                break;
            case 63:
                objArr[1] = "getBooleanType";
                break;
            case 64:
                objArr[1] = "getUnitType";
                break;
            case 65:
                objArr[1] = "getStringType";
                break;
            case 66:
                objArr[1] = "getIterableType";
                break;
            case 68:
            case 69:
            case 70:
                objArr[1] = "getArrayElementType";
                break;
            case 74:
                objArr[1] = "getPrimitiveArrayKotlinType";
                break;
            case 81:
            case 84:
                objArr[1] = "getArrayType";
                break;
            case 86:
                objArr[1] = "getEnumType";
                break;
            case 87:
                objArr[1] = "getAnnotationType";
                break;
        }
        switch (i10) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 46:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 53:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 67:
                objArr[2] = "getArrayElementType";
                break;
            case 71:
            case 72:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 73:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 75:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 76:
            case 93:
                objArr[2] = "getPrimitiveType";
                break;
            case 77:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
                objArr[2] = "getArrayType";
                break;
            case 85:
                objArr[2] = "getEnumType";
                break;
            case 88:
                objArr[2] = "isArray";
                break;
            case 89:
            case 90:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 91:
                objArr[2] = "isPrimitiveArray";
                break;
            case 92:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 94:
                objArr[2] = "isPrimitiveType";
                break;
            case 95:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveClass";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 101:
            case 102:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 103:
            case 104:
                objArr[2] = "classFqNameEquals";
                break;
            case 105:
            case 106:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 107:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 108:
            case 109:
                objArr[2] = "isAny";
                break;
            case 110:
            case 112:
                objArr[2] = "isBoolean";
                break;
            case 111:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 113:
                objArr[2] = "isNumber";
                break;
            case 114:
                objArr[2] = "isChar";
                break;
            case 115:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 116:
                objArr[2] = "isInt";
                break;
            case 117:
                objArr[2] = "isByte";
                break;
            case 118:
                objArr[2] = "isLong";
                break;
            case 119:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 120:
                objArr[2] = "isShort";
                break;
            case 121:
                objArr[2] = "isFloat";
                break;
            case 122:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 123:
                objArr[2] = "isDouble";
                break;
            case 124:
                objArr[2] = "isUByte";
                break;
            case 125:
                objArr[2] = "isUShort";
                break;
            case 126:
                objArr[2] = "isUInt";
                break;
            case 127:
                objArr[2] = "isULong";
                break;
            case 128:
                objArr[2] = "isUByteArray";
                break;
            case 129:
                objArr[2] = "isUShortArray";
                break;
            case 130:
                objArr[2] = "isUIntArray";
                break;
            case 131:
                objArr[2] = "isULongArray";
                break;
            case 132:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 133:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 134:
            case 135:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 136:
                objArr[2] = "isNothing";
                break;
            case 137:
                objArr[2] = "isNullableNothing";
                break;
            case 138:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 139:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 140:
                objArr[2] = "isNullableAny";
                break;
            case 141:
                objArr[2] = "isDefaultBound";
                break;
            case 142:
                objArr[2] = "isUnit";
                break;
            case 143:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 144:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 145:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 146:
                objArr[2] = "isMemberOfAny";
                break;
            case 147:
            case 148:
                objArr[2] = "isEnum";
                break;
            case 149:
            case 150:
                objArr[2] = "isComparable";
                break;
            case 151:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 152:
                objArr[2] = "isListOrNullableList";
                break;
            case 153:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 154:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 155:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 156:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 157:
                objArr[2] = "isThrowable";
                break;
            case 158:
                objArr[2] = "isKClass";
                break;
            case 159:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 160:
                objArr[2] = "isCloneable";
                break;
            case 161:
                objArr[2] = "isDeprecated";
                break;
            case 162:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                throw new IllegalStateException(str2);
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 46:
            case 53:
            case 67:
            case 71:
            case 72:
            case 73:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
            case 85:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static boolean b(InterfaceC0752e interfaceC0752e, C1197d c1197d) {
        if (interfaceC0752e == null) {
            a(103);
            throw null;
        }
        if (c1197d != null) {
            return interfaceC0752e.getName().equals(c1197d.f()) && c1197d.equals(dg.i.g(interfaceC0752e));
        }
        a(104);
        throw null;
    }

    public static k r(InterfaceC0755h interfaceC0755h) {
        if (interfaceC0755h == null) {
            a(77);
            throw null;
        }
        if (m.a.f30482a0.contains(interfaceC0755h.getName())) {
            return (k) m.a.f30485c0.get(dg.i.g(interfaceC0755h));
        }
        return null;
    }

    public static k t(InterfaceC0752e interfaceC0752e) {
        if (interfaceC0752e == null) {
            a(76);
            throw null;
        }
        if (m.a.f30480Z.contains(interfaceC0752e.getName())) {
            return (k) m.a.f30483b0.get(dg.i.g(interfaceC0752e));
        }
        return null;
    }

    public static boolean x(AbstractC3250C abstractC3250C) {
        if (abstractC3250C != null) {
            return A(abstractC3250C, m.a.f30481a);
        }
        a(139);
        throw null;
    }

    public static boolean y(AbstractC3250C abstractC3250C) {
        if (abstractC3250C != null) {
            return A(abstractC3250C, m.a.f30487g);
        }
        a(88);
        throw null;
    }

    public static boolean z(InterfaceC0758k interfaceC0758k) {
        if (interfaceC0758k != null) {
            return dg.i.i(interfaceC0758k, b.class, false) != null;
        }
        a(9);
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [We.f, java.lang.Object] */
    public final void c(boolean z4) {
        C1199f moduleName = e;
        kotlin.jvm.internal.l.f(moduleName, "moduleName");
        qg.c cVar = this.d;
        I i10 = new I(moduleName, cVar, this, 48);
        this.f30425a = i10;
        InterfaceC3725a.f30417a.getClass();
        F providerForModuleContent = ((InterfaceC3725a) InterfaceC3725a.C0455a.b.getValue()).a(cVar, this.f30425a, l(), p(), d(), z4);
        kotlin.jvm.internal.l.f(providerForModuleContent, "providerForModuleContent");
        i10.f2261h = providerForModuleContent;
        I i11 = this.f30425a;
        i11.getClass();
        i11.f2260g = new Ef.F(Xe.k.T(new I[]{i11}));
    }

    public Df.a d() {
        return a.C0024a.f1979a;
    }

    public final J e() {
        J jM = j("Any").m();
        if (jM != null) {
            return jM;
        }
        a(50);
        throw null;
    }

    public final AbstractC3250C f(AbstractC3250C abstractC3250C) {
        C1195b c1195bF;
        C1195b c1195b;
        InterfaceC0752e interfaceC0752eA;
        J jM = null;
        if (abstractC3250C == null) {
            a(67);
            throw null;
        }
        if (y(abstractC3250C)) {
            if (abstractC3250C.B0().size() != 1) {
                throw new IllegalStateException();
            }
            AbstractC3250C type = abstractC3250C.B0().get(0).getType();
            if (type != null) {
                return type;
            }
            a(68);
            throw null;
        }
        q0 q0VarH = o0.h(abstractC3250C, false);
        AbstractC3250C abstractC3250C2 = (AbstractC3250C) this.b.invoke().b.get(q0VarH);
        if (abstractC3250C2 != null) {
            return abstractC3250C2;
        }
        int i10 = dg.i.f21526a;
        InterfaceC0755h interfaceC0755hC = q0VarH.D0().c();
        B bE = interfaceC0755hC == null ? null : dg.i.e(interfaceC0755hC);
        if (bE != null) {
            InterfaceC0755h interfaceC0755hC2 = q0VarH.D0().c();
            if (interfaceC0755hC2 != null) {
                Set<C1199f> set = q.f30513a;
                C1199f name = interfaceC0755hC2.getName();
                kotlin.jvm.internal.l.f(name, "name");
                if (q.d.contains(name) && (c1195bF = C2718b.f(interfaceC0755hC2)) != null && (c1195b = q.b.get(c1195bF)) != null && (interfaceC0752eA = C0766t.a(bE, c1195b)) != null) {
                    jM = interfaceC0752eA.m();
                }
            }
            if (jM != null) {
                return jM;
            }
        }
        throw new IllegalStateException("not array: " + abstractC3250C);
    }

    public final J g(int i10, AbstractC3250C abstractC3250C, Cf.h hVar) {
        if (i10 == 0) {
            a(78);
            throw null;
        }
        if (abstractC3250C != null) {
            return C3251D.d(Bg.l.w(hVar), j(SoapEncSchemaTypeSystem.SOAP_ARRAY), Collections.singletonList(new h0(i10, abstractC3250C)));
        }
        a(79);
        throw null;
    }

    public final J h(q0 q0Var) {
        if (q0Var != null) {
            return g(1, q0Var, h.a.f1738a);
        }
        a(83);
        throw null;
    }

    public final InterfaceC0752e i(C1196c c1196c) {
        if (c1196c == null) {
            a(12);
            throw null;
        }
        InterfaceC0752e interfaceC0752eG = Eg.J.g(k(), c1196c);
        if (interfaceC0752eG != null) {
            return interfaceC0752eG;
        }
        a(13);
        throw null;
    }

    public final InterfaceC0752e j(String str) {
        if (str != null) {
            return (InterfaceC0752e) ((c.k) this.f30426c).invoke(C1199f.f(str));
        }
        a(14);
        throw null;
    }

    public final I k() {
        this.f30425a.getClass();
        I i10 = this.f30425a;
        if (i10 != null) {
            return i10;
        }
        a(7);
        throw null;
    }

    public Iterable<Df.b> l() {
        List listSingletonList = Collections.singletonList(new C3788a(this.d, k()));
        if (listSingletonList != null) {
            return listSingletonList;
        }
        a(5);
        throw null;
    }

    public final J m() {
        J jO = o();
        if (jO != null) {
            return jO;
        }
        a(52);
        throw null;
    }

    public final J n() {
        J jM = j("Nothing").m();
        if (jM != null) {
            return jM;
        }
        a(48);
        throw null;
    }

    public final J o() {
        J jH0 = e().H0(true);
        if (jH0 != null) {
            return jH0;
        }
        a(51);
        throw null;
    }

    public Df.c p() {
        return c.b.f1981a;
    }

    public final J q(k kVar) {
        if (kVar == null) {
            a(73);
            throw null;
        }
        J j10 = (J) this.b.invoke().f30427a.get(kVar);
        if (j10 != null) {
            return j10;
        }
        a(74);
        throw null;
    }

    public final J s(k kVar) {
        if (kVar == null) {
            a(53);
            throw null;
        }
        J jM = j(kVar.f30437a.b()).m();
        if (jM != null) {
            return jM;
        }
        a(54);
        throw null;
    }

    public final J u() {
        J jM = j("String").m();
        if (jM != null) {
            return jM;
        }
        a(65);
        throw null;
    }

    public final InterfaceC0752e v(int i10) {
        return i(m.e.c(C1199f.f(EnumC3790c.e.b + i10)));
    }

    public final J w() {
        J jM = j("Unit").m();
        if (jM != null) {
            return jM;
        }
        a(64);
        throw null;
    }
}
