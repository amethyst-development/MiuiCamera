package Ag;

import A.B2;
import A.C0542c0;
import A3.s2;
import Af.c;
import Bf.E;
import Bf.EnumC0753f;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.Z;
import Cg.m;
import Ef.J;
import Eg.C0856u;
import Eg.v0;
import Ge.i;
import Me.A;
import Me.B;
import Me.C0934a;
import Me.C0936c;
import Me.C0937d;
import Me.C0938e;
import Me.C0939f;
import Me.C0941h;
import Me.C0942i;
import Me.C0943j;
import Me.C0944k;
import Me.C0945l;
import Me.C0946m;
import Me.C0947n;
import Me.C0948o;
import Me.C0950q;
import Me.C0951s;
import Me.D;
import Me.F;
import Me.G;
import Me.H;
import Me.I;
import Me.L;
import Me.O;
import Me.P;
import Me.Q;
import Me.S;
import Me.t;
import Me.v;
import Tf.n;
import Tf.o;
import Tf.y;
import Tf.z;
import We.n;
import We.q;
import Xb.C1111a;
import Xb.C1116f;
import Xe.u;
import Xe.w;
import ag.C1195b;
import ag.C1196c;
import ag.C1197d;
import ag.C1199f;
import ag.C1201h;
import android.content.Intent;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import bf.EnumC1371a;
import cf.AbstractC1444a;
import com.android.camera.R;
import com.android.camera.description.DescriptionActivity;
import com.android.camera.description.FragmentAmbilightDescription;
import com.android.camera.description.FragmentBeautyLensDescription;
import com.android.camera.description.FragmentCinematicDescription;
import com.android.camera.description.FragmentDualVideoDescription;
import com.android.camera.description.FragmentFastMotionDescription;
import com.android.camera.description.FragmentFriendDescription;
import com.android.camera.description.FragmentParameterDescription;
import com.android.camera.description.FragmentStreetDescription;
import com.android.camera.log.Log;
import com.xiaomi.renderengine.log.LogRE;
import defpackage.C0491;
import fc.C2588a;
import g7.InterfaceC2635a;
import hg.C2718b;
import ig.C2776b;
import ig.EnumC2777c;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import lf.p;
import org.apache.xmlbeans.impl.common.NameUtil;
import rg.AbstractC3250C;
import rg.C3248A;
import rg.C3251D;
import rg.Y;
import rg.a0;
import rg.f0;
import sg.InterfaceC3354b;
import tg.C3393i;
import w7.C3592a;
import yf.j;
import yf.k;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public class a implements InterfaceC2635a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f969a = 1;
    public static Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C0491 f970c;
    public static String d;

    public a() {
        C2588a<?> c2588a = C2588a.b;
    }

    public static final void A(String msg, Throwable th2) {
        l.f(msg, "msg");
        Log.w("CCW_".concat("JsonLoader"), msg, th2);
    }

    public static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
            case 4:
                objArr[0] = "b";
                break;
            case 2:
            case 7:
                objArr[0] = "typeCheckingProcedure";
                break;
            case 3:
            default:
                objArr[0] = "a";
                break;
            case 5:
            case 10:
                objArr[0] = "subtype";
                break;
            case 6:
            case 11:
                objArr[0] = "supertype";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 9:
                objArr[0] = "typeProjection";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch (i10) {
            case 3:
            case 4:
                objArr[2] = "assertEqualTypeConstructors";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "assertSubtype";
                break;
            case 8:
            case 9:
                objArr[2] = "capture";
                break;
            case 10:
            case 11:
                objArr[2] = "noCorrespondingSupertype";
                break;
            default:
                objArr[2] = "assertEqualTypes";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static float b(float f10) {
        return f10 <= 0.04045f ? f10 / 12.92f : (float) Math.pow((f10 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float c(float f10) {
        return f10 <= 0.0031308f ? f10 * 12.92f : (float) ((Math.pow(f10, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int d() {
        int i10 = f969a;
        f969a = i10 + 1;
        return i10;
    }

    public static final void e(AbstractCollection abstractCollection, Object obj) {
        if (obj != null) {
            abstractCollection.add(obj);
        }
    }

    public static void f(StringBuilder sb2, Object obj, lf.l lVar) {
        l.f(sb2, "<this>");
        if (lVar != null) {
            sb2.append((CharSequence) lVar.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb2.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb2.append(((Character) obj).charValue());
        } else {
            sb2.append((CharSequence) obj.toString());
        }
    }

    public static String g(String str) {
        char[] charArray = str.toLowerCase(Locale.ENGLISH).toCharArray();
        char c6 = charArray[0];
        if (c6 >= 'a' && c6 <= 'z') {
            charArray[0] = (char) (c6 - ' ');
        }
        return new String(charArray);
    }

    public static final List h(ArrayList arrayList) {
        l.f(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            return w.f10168a;
        }
        if (size == 1) {
            return Bg.l.q(u.U(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String i(InterfaceC0752e classDescriptor, y typeMappingConfiguration) {
        l.f(classDescriptor, "klass");
        l.f(typeMappingConfiguration, "typeMappingConfiguration");
        typeMappingConfiguration.getClass();
        l.f(classDescriptor, "classDescriptor");
        InterfaceC0758k interfaceC0758kD = classDescriptor.d();
        l.e(interfaceC0758kD, "klass.containingDeclaration");
        C1199f name = classDescriptor.getName();
        if (name != null) {
            C1199f c1199f = C1201h.f10871a;
            if (name.b) {
                name = C1201h.f10872c;
            }
        }
        String strC = name.c();
        if (interfaceC0758kD instanceof E) {
            C1196c c1196cC = ((E) interfaceC0758kD).c();
            if (c1196cC.d()) {
                return strC;
            }
            return m.M(c1196cC.b(), NameUtil.PERIOD, '/') + '/' + strC;
        }
        InterfaceC0752e interfaceC0752e = interfaceC0758kD instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0758kD : null;
        if (interfaceC0752e == null) {
            throw new IllegalArgumentException("Unexpected container: " + interfaceC0758kD + " for " + classDescriptor);
        }
        return i(interfaceC0752e, typeMappingConfiguration) + '$' + strC;
    }

    public static t j(De.d dVar) {
        switch (dVar.ordinal()) {
            case 0:
            case 9:
                LogRE.w("RendererFactory", "getLocalRenderer the renderer not implemented type:" + dVar);
                return null;
            case 1:
                return new I();
            case 2:
                return new L();
            case 3:
                return new C0937d();
            case 4:
                return new C0942i();
            case 5:
                return new C0941h();
            case 6:
                return new Ne.b();
            case 7:
                return new Ne.a();
            case 8:
                return new Ne.c();
            case 10:
                return new D();
            case 11:
                return new Me.E();
            case 12:
                C0944k c0944k = new C0944k();
                c0944k.e = 0;
                return c0944k;
            case 13:
                return new C0938e();
            case 14:
                return new C0936c();
            case 15:
                return new C0947n();
            case 16:
                return new H();
            case 17:
                return new C0945l();
            case 18:
                return new C0939f();
            case 19:
            default:
                LogRE.e("RendererFactory", "getLocalRenderer unsupported renderer type:" + dVar);
                return null;
            case 20:
                return new C0948o();
            case 21:
                return new F();
            case 22:
                return new G();
            case 23:
                return new C0950q();
            case 24:
                return new C0951s();
            case 25:
                return new A();
            case 26:
                return new C0934a();
            case 27:
                LogRE.w("RendererFactory", "getGlobalRenderer the renderer not implemented type:" + dVar);
                return null;
            case 28:
                return new S();
            case 29:
                return new C0943j();
            case 30:
                Q q10 = new Q();
                q10.f5360f = 0;
                i.b(i.b);
                i.b(i.d);
                return q10;
            case 31:
                return new P();
            case 32:
                return new O();
            case 33:
                v vVar = new v();
                vVar.d = 0;
                return vVar;
            case 34:
                return new C0946m();
            case 35:
                return new B();
        }
    }

    public static U0.c k(int i10) {
        int i11;
        Serializable serializable = FragmentParameterDescription.class;
        if (i10 == 167) {
            i11 = R.string.ffi;
        } else if (i10 == 169) {
            i11 = R.string.fff;
            serializable = FragmentFastMotionDescription.class;
        } else if (i10 == 171) {
            i11 = R.string.ffd;
            serializable = FragmentBeautyLensDescription.class;
        } else if (i10 == 180) {
            i11 = R.string.ffj;
        } else if (i10 == 187 || i10 == 191) {
            i11 = R.string.ffc;
            serializable = FragmentAmbilightDescription.class;
        } else if (i10 != 204) {
            switch (i10) {
                case 225:
                    i11 = R.string.fyq;
                    serializable = FragmentStreetDescription.class;
                    break;
                case 226:
                    i11 = R.string.ffg;
                    serializable = FragmentFriendDescription.class;
                    break;
                case 227:
                    i11 = R.string.fya;
                    serializable = FragmentCinematicDescription.class;
                    break;
                default:
                    i11 = -1;
                    serializable = null;
                    break;
            }
        } else {
            i11 = R.string.ffe;
            serializable = FragmentDualVideoDescription.class;
        }
        U0.c cVar = new U0.c();
        cVar.f8730a = i11;
        cVar.b = serializable;
        return cVar;
    }

    public static void l(String tag, String msg) {
        l.f(tag, "tag");
        l.f(msg, "msg");
        Log.d("CCW_".concat(tag), msg, (Throwable) null);
    }

    public static final double m(double d10) {
        return new BigDecimal(String.valueOf(d10)).setScale(2, 4).doubleValue();
    }

    public static final void n(String str, String msg, Throwable th2) {
        l.f(msg, "msg");
        Log.e("CCW_".concat(str), msg, th2);
    }

    public static int o(float f10, int i10, int i11) {
        if (i10 == i11) {
            return i10;
        }
        float f11 = ((i10 >> 24) & 255) / 255.0f;
        float f12 = ((i11 >> 24) & 255) / 255.0f;
        float fB = b(((i10 >> 16) & 255) / 255.0f);
        float fB2 = b(((i10 >> 8) & 255) / 255.0f);
        float fB3 = b((i10 & 255) / 255.0f);
        float fB4 = b(((i11 >> 16) & 255) / 255.0f);
        float fB5 = b(((i11 >> 8) & 255) / 255.0f);
        float fB6 = b((i11 & 255) / 255.0f);
        float fD = C0542c0.d(f12, f11, f10, f11);
        float fD2 = C0542c0.d(fB4, fB, f10, fB);
        float fD3 = C0542c0.d(fB5, fB2, f10, fB2);
        float fD4 = C0542c0.d(fB6, fB3, f10, fB3);
        float fC = c(fD2) * 255.0f;
        float fC2 = c(fD3) * 255.0f;
        return Math.round(c(fD4) * 255.0f) | (Math.round(fC) << 16) | (Math.round(fD * 255.0f) << 24) | (Math.round(fC2) << 8);
    }

    public static final String p(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException("Size must larger than 0.");
        }
        double d10 = j10;
        double d11 = d10 / 1024.0d;
        double d12 = d11 / 1024.0d;
        double d13 = d12 / 1024.0d;
        double d14 = d13 / 1024.0d;
        if (d14 >= 1.0d) {
            return m(d14) + " TB";
        }
        if (d13 >= 1.0d) {
            return m(d13) + " GB";
        }
        if (d12 >= 1.0d) {
            return m(d12) + " MB";
        }
        if (d11 >= 1.0d) {
            return m(d11) + " KB";
        }
        return m(d10) + " B";
    }

    public static final C1195b q(Xf.c cVar, int i10) {
        l.f(cVar, "<this>");
        return C1195b.e(cVar.a(i10), cVar.b(i10));
    }

    public static C0491 r() {
        C0491 aVar;
        C0491 c0491 = f970c;
        if (c0491 != null) {
            return c0491;
        }
        d = (String) C3592a.f29846c.getValue();
        try {
            f970c = (C0491) H8.c.a(P9.B.g(-1898253120, "\uf4a3\uf4af\uf4ad\uf4ee\uf4ad\uf4a9\uf4ee\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4ee") + g(d)).newInstance();
            b = Boolean.FALSE;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
            if (Ec.a.o()) {
                f970c = new C0491();
                b = Boolean.TRUE;
            } else {
                try {
                    aVar = (C0491) H8.c.a(P9.B.g(-1898253120, "\uf4a3\uf4af\uf4ad\uf4ee\uf4ad\uf4a9\uf4ee\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4ee\uf4af\uf4b4\uf4a8\uf4a5\uf4b2\uf4b3\uf4ee") + g(Build.MANUFACTURER)).newInstance();
                } catch (Exception unused2) {
                    aVar = new A7.a();
                }
                f970c = aVar;
                b = Boolean.FALSE;
            }
        }
        return f970c;
    }

    public static final C1199f s(Xf.c cVar, int i10) {
        l.f(cVar, "<this>");
        return C1199f.e(cVar.getString(i10));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void t(FragmentActivity fragmentActivity, int i10) {
        String str;
        if (fragmentActivity == null) {
            return;
        }
        if (i10 == 164) {
            str = "cinemaster_user_guide";
        } else if (i10 == 167) {
            str = "parameter_user_guide";
        } else if (i10 == 169) {
            str = "fastmotion_user_guide";
        } else if (i10 == 171) {
            str = "beautyLens_user_guide";
        } else if (i10 != 180) {
            str = (i10 == 187 || i10 == 191) ? "ambilight_user_guide" : i10 != 204 ? i10 != 225 ? i10 != 227 ? null : "cinematic_user_guide" : "street_user_guide" : "dualvideo_user_guide";
        }
        if (str != null) {
            G4.a.f("attr_user_guide", str, "click", "none");
        }
        if (i10 != 226) {
            C1111a.b(fragmentActivity, DescriptionActivity.class);
            return;
        }
        Intent intent = new Intent(fragmentActivity, (Class<?>) DescriptionActivity.class);
        intent.putExtra("modeType", i10);
        if (C1116f.n(fragmentActivity.getIntent())) {
            C1116f.w(intent, true);
        }
        fragmentActivity.startActivity(intent);
    }

    public static final boolean u(double d10) {
        return Math.abs(d10) < 1.0E-8d;
    }

    public static We.f v(We.g gVar, InterfaceC2906a initializer) {
        l.f(initializer, "initializer");
        int iOrdinal = gVar.ordinal();
        if (iOrdinal == 0) {
            return new n(initializer);
        }
        q qVar = q.f9919a;
        if (iOrdinal == 1) {
            We.m mVar = new We.m();
            mVar.f9914a = initializer;
            mVar.b = qVar;
            return mVar;
        }
        if (iOrdinal != 2) {
            throw new We.h();
        }
        We.t tVar = new We.t();
        tVar.f9921a = initializer;
        tVar.b = qVar;
        return tVar;
    }

    public static n w(InterfaceC2906a initializer) {
        l.f(initializer, "initializer");
        return new n(initializer);
    }

    /* JADX DEBUG: Class process forced to load method for inline: ig.c.a(int):void */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:59:0x0195 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object x(AbstractC3250C kotlinType, z zVar, lf.q writeGenericType) {
        n.b bVarB;
        AbstractC3250C abstractC3250C;
        z zVar2;
        int iA;
        Object objX;
        n.c possiblyPrimitiveType;
        o oVar = o.f8672a;
        y yVar = y.f8678a;
        l.f(kotlinType, "kotlinType");
        l.f(writeGenericType, "writeGenericType");
        Object objB = null;
        objB = null;
        objB = null;
        objB = null;
        if (yf.f.i(kotlinType)) {
            J j10 = yf.n.f30507a;
            yf.f.i(kotlinType);
            j jVarI = s2.i(kotlinType);
            Cf.h annotations = kotlinType.getAnnotations();
            AbstractC3250C abstractC3250CF = yf.f.f(kotlinType);
            List<AbstractC3250C> listD = yf.f.d(kotlinType);
            List<f0> listG = yf.f.g(kotlinType);
            ArrayList arrayList = new ArrayList(Xe.m.y(listG, 10));
            Iterator<T> it = listG.iterator();
            while (it.hasNext()) {
                arrayList.add(((f0) it.next()).getType());
            }
            Y.b.getClass();
            Y y10 = Y.f27991c;
            a0 a0VarI = yf.n.f30507a.i();
            yf.f.h(kotlinType);
            AbstractC3250C type = ((f0) u.c0(kotlinType.B0())).getType();
            l.e(type, "arguments.last().type");
            ArrayList arrayListG0 = u.g0(C3251D.e(y10, a0VarI, Bg.l.q(s2.d(type)), false, null), arrayList);
            rg.J jO = s2.i(kotlinType).o();
            l.e(jO, "suspendFunType.builtIns.nullableAnyType");
            return x(yf.f.b(jVarI, annotations, abstractC3250CF, listD, arrayListG0, jO, false).H0(kotlinType.E0()), zVar, writeGenericType);
        }
        a0 receiver = sg.o.f28369a.z(kotlinType);
        if (InterfaceC3354b.a.x(receiver)) {
            l.f(receiver, "$receiver");
            if (!(receiver instanceof a0)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(receiver);
                sb2.append(", ");
                throw new IllegalArgumentException(B2.h(kotlin.jvm.internal.D.f23411a, receiver.getClass(), sb2).toString());
            }
            InterfaceC0755h interfaceC0755hC = receiver.c();
            l.d(interfaceC0755hC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            k kVarT = j.t((InterfaceC0752e) interfaceC0755hC);
            if (kVarT != null) {
                switch (kVarT.ordinal()) {
                    case 0:
                        possiblyPrimitiveType = Tf.n.f8664a;
                        break;
                    case 1:
                        possiblyPrimitiveType = Tf.n.b;
                        break;
                    case 2:
                        possiblyPrimitiveType = Tf.n.f8665c;
                        break;
                    case 3:
                        possiblyPrimitiveType = Tf.n.d;
                        break;
                    case 4:
                        possiblyPrimitiveType = Tf.n.e;
                        break;
                    case 5:
                        possiblyPrimitiveType = Tf.n.f8666f;
                        break;
                    case 6:
                        possiblyPrimitiveType = Tf.n.f8667g;
                        break;
                    case 7:
                        possiblyPrimitiveType = Tf.n.f8668h;
                        break;
                    default:
                        throw new We.h();
                }
                if (!InterfaceC3354b.a.G(kotlinType)) {
                    C1196c ENHANCED_NULLABILITY_ANNOTATION = Kf.B.f4402p;
                    l.e(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
                    boolean z4 = InterfaceC3354b.a.t(kotlinType, ENHANCED_NULLABILITY_ANNOTATION);
                    l.f(possiblyPrimitiveType, "possiblyPrimitiveType");
                    Object bVar = possiblyPrimitiveType;
                    if (z4) {
                        EnumC2777c enumC2777c = possiblyPrimitiveType.f8671i;
                        bVar = possiblyPrimitiveType;
                        if (enumC2777c != null) {
                            String strE = C2776b.c(enumC2777c.f()).e();
                            l.e(strE, "byFqNameWithoutInnerClas…apperFqName).internalName");
                            bVar = new n.b(strE);
                        }
                    }
                    objB = bVar;
                }
            } else {
                l.f(receiver, "$receiver");
                if (!(receiver instanceof a0)) {
                    StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb3.append(receiver);
                    sb3.append(", ");
                    throw new IllegalArgumentException(B2.h(kotlin.jvm.internal.D.f23411a, receiver.getClass(), sb3).toString());
                }
                InterfaceC0755h interfaceC0755hC2 = receiver.c();
                l.d(interfaceC0755hC2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                k kVarR = j.r((InterfaceC0752e) interfaceC0755hC2);
                if (kVarR != null) {
                    StringBuilder sb4 = new StringBuilder("[");
                    EnumC2777c enumC2777c2 = (EnumC2777c) EnumC2777c.f22790o.get(kVarR);
                    if (enumC2777c2 == null) {
                        EnumC2777c.a(4);
                        throw null;
                    }
                    sb4.append(enumC2777c2.c());
                    objB = o.a(sb4.toString());
                } else {
                    l.f(receiver, "$receiver");
                    if (!(receiver instanceof a0)) {
                        StringBuilder sb5 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb5.append(receiver);
                        sb5.append(", ");
                        throw new IllegalArgumentException(B2.h(kotlin.jvm.internal.D.f23411a, receiver.getClass(), sb5).toString());
                    }
                    InterfaceC0755h interfaceC0755hC3 = receiver.c();
                    if (interfaceC0755hC3 != null && j.I(interfaceC0755hC3)) {
                        l.f(receiver, "$receiver");
                        if (!(receiver instanceof a0)) {
                            StringBuilder sb6 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                            sb6.append(receiver);
                            sb6.append(", ");
                            throw new IllegalArgumentException(B2.h(kotlin.jvm.internal.D.f23411a, receiver.getClass(), sb6).toString());
                        }
                        InterfaceC0755h interfaceC0755hC4 = receiver.c();
                        l.d(interfaceC0755hC4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        C1197d c1197dH = C2718b.h((InterfaceC0752e) interfaceC0755hC4);
                        String str = Af.c.f923a;
                        C1195b c1195bF = Af.c.f(c1197dH);
                        if (c1195bF != null) {
                            if (!zVar.f8683g) {
                                List<c.a> list = Af.c.f933n;
                                if ((list instanceof Collection) && list.isEmpty()) {
                                    String strE2 = C2776b.b(c1195bF).e();
                                    l.e(strE2, "byClassId(classId).internalName");
                                    objB = oVar.b(strE2);
                                } else {
                                    Iterator<T> it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        if (((c.a) it2.next()).f934a.equals(c1195bF)) {
                                            break;
                                        }
                                    }
                                    String strE22 = C2776b.b(c1195bF).e();
                                    l.e(strE22, "byClassId(classId).internalName");
                                    objB = oVar.b(strE22);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (objB != null) {
            Object bVar2 = objB;
            if (zVar.f8680a) {
                boolean z7 = objB instanceof n.c;
                bVar2 = objB;
                if (z7) {
                    EnumC2777c enumC2777c3 = ((n.c) objB).f8671i;
                    bVar2 = objB;
                    if (enumC2777c3 != null) {
                        String strE3 = C2776b.c(enumC2777c3.f()).e();
                        l.e(strE3, "byFqNameWithoutInnerClas…apperFqName).internalName");
                        bVar2 = new n.b(strE3);
                    }
                }
            }
            writeGenericType.invoke(kotlinType, bVar2, zVar);
            return bVar2;
        }
        a0 a0VarD0 = kotlinType.D0();
        if (a0VarD0 instanceof C3248A) {
            C3248A c3248a = (C3248A) a0VarD0;
            AbstractC3250C abstractC3250C2 = c3248a.f27967a;
            if (abstractC3250C2 != null) {
                return x(s2.s(abstractC3250C2), zVar, writeGenericType);
            }
            LinkedHashSet<AbstractC3250C> types = c3248a.b;
            l.f(types, "types");
            throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + u.a0(types, null, null, null, null, 63));
        }
        InterfaceC0755h interfaceC0755hC5 = a0VarD0.c();
        if (interfaceC0755hC5 == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        if (C3393i.f(interfaceC0755hC5)) {
            return oVar.b("error/NonExistentClass");
        }
        boolean z10 = interfaceC0755hC5 instanceof InterfaceC0752e;
        boolean z11 = zVar.f8681c;
        if (z10 && j.y(kotlinType)) {
            if (kotlinType.B0().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            f0 f0Var = kotlinType.B0().get(0);
            AbstractC3250C type2 = f0Var.getType();
            l.e(type2, "memberProjection.type");
            if (f0Var.b() == 2) {
                objX = oVar.b("java/lang/Object");
            } else {
                int iB = f0Var.b();
                androidx.appcompat.widget.a.i(iB, "memberProjection.projectionKind");
                if (z11 || ((iA = t.i.a(iB)) == 0 ? (zVar2 = zVar.f8685i) == null : !(iA == 1 ? (zVar2 = zVar.f8684h) != null : (zVar2 = zVar.f8682f) != null))) {
                    zVar2 = zVar;
                }
                objX = x(type2, zVar2, writeGenericType);
            }
            return o.a("[" + o.c((Tf.n) objX));
        }
        if (!z10) {
            if (interfaceC0755hC5 instanceof Z) {
                AbstractC3250C abstractC3250CJ = s2.j((Z) interfaceC0755hC5);
                if (kotlinType.E0()) {
                    abstractC3250CJ = s2.q(abstractC3250CJ);
                }
                return x(abstractC3250CJ, zVar, e.b);
            }
            if ((interfaceC0755hC5 instanceof Bf.Y) && zVar.f8686j) {
                return x(((Bf.Y) interfaceC0755hC5).W(), zVar, writeGenericType);
            }
            throw new UnsupportedOperationException("Unknown type " + kotlinType);
        }
        if (dg.k.b(interfaceC0755hC5) && !zVar.b && (abstractC3250C = (AbstractC3250C) Hg.g.g(kotlinType, new HashSet())) != null) {
            return x(abstractC3250C, new z(zVar.f8680a, true, zVar.f8681c, zVar.d, zVar.e, zVar.f8682f, zVar.f8683g, zVar.f8684h, zVar.f8685i, false, 512), writeGenericType);
        }
        if (z11 && j.b((InterfaceC0752e) interfaceC0755hC5, m.a.f30470P)) {
            bVarB = new n.b("java/lang/Class");
        } else {
            InterfaceC0752e interfaceC0752e = (InterfaceC0752e) interfaceC0755hC5;
            l.e(interfaceC0752e.a(), "descriptor.original");
            if (interfaceC0752e.getKind() == EnumC0753f.d) {
                InterfaceC0758k interfaceC0758kD = interfaceC0752e.d();
                l.d(interfaceC0758kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                interfaceC0752e = (InterfaceC0752e) interfaceC0758kD;
            }
            InterfaceC0752e interfaceC0752eA = interfaceC0752e.a();
            l.e(interfaceC0752eA, "enumClassIfEnumEntry.original");
            bVarB = oVar.b(i(interfaceC0752eA, yVar));
        }
        writeGenericType.invoke(kotlinType, bVarB, zVar);
        return bVarB;
    }

    public static final Object y(Jg.t tVar, Jg.t tVar2, p pVar) throws Throwable {
        Object c0856u;
        Object objV;
        try {
            if (pVar instanceof AbstractC1444a) {
                kotlin.jvm.internal.H.d(2, pVar);
                c0856u = pVar.mo1invoke(tVar2, tVar);
            } else {
                c0856u = Ae.b.t(pVar, tVar2, tVar);
            }
        } catch (Throwable th2) {
            c0856u = new C0856u(th2, false);
        }
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        if (c0856u == enumC1371a || (objV = tVar.V(c0856u)) == v0.b) {
            return enumC1371a;
        }
        if (objV instanceof C0856u) {
            throw ((C0856u) objV).f2480a;
        }
        return v0.b(objV);
    }

    public static final float z(float f10) {
        return ((int) (f10 * 10)) / 10.0f;
    }
}
