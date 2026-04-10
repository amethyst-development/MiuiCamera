package Jg;

import A.C0644w3;
import A.P;
import A.W;
import A.X;
import Bf.EnumC0753f;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0767u;
import Bf.U;
import Bf.d0;
import Ef.Z;
import Xb.C1113c;
import ag.C1199f;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import df.C2244b;
import hg.C2718b;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import rf.C3245c;
import rf.C3246d;
import rg.AbstractC3250C;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f4109a;
    public static String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static byte[] f4110c;

    public static String A(String str) {
        if (TextUtils.isEmpty(str)) {
            Cc.b.b(4, "FUPathManager", "splicingSourcePath relativeSourcePath isEmpty");
            return "";
        }
        String strH = W.h(new StringBuilder(), b, str);
        Cc.b.b(1, "FUPathManager", "splicingSourcePath splicingPath:" + strH);
        return strH;
    }

    public static final Vg.h a(CharSequence input, int i10, String message) {
        kotlin.jvm.internal.l.f(message, "message");
        kotlin.jvm.internal.l.f(input, "input");
        String message2 = message + "\nJSON input: " + ((Object) x(input, i10));
        kotlin.jvm.internal.l.f(message2, "message");
        if (i10 >= 0) {
            message2 = P.e(i10, "Unexpected JSON token at offset ", ": ", message2);
        }
        kotlin.jvm.internal.l.f(message2, "message");
        return new Vg.h(message2);
    }

    public static List b(Object[] objArr) {
        kotlin.jvm.internal.l.f(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        kotlin.jvm.internal.l.e(listAsList, "asList(...)");
        return listAsList;
    }

    public static Ye.g c(Ye.g gVar) {
        Ye.c<E, ?> cVar = gVar.f10329a;
        cVar.d();
        return cVar.f10317i > 0 ? gVar : Ye.g.b;
    }

    public static final void d(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException(C0644w3.i("Expected positive parallelism level, but got ", i10).toString());
        }
    }

    public static void e(byte[] bArr, byte[] destination, int i10, int i11, int i12) {
        kotlin.jvm.internal.l.f(bArr, "<this>");
        kotlin.jvm.internal.l.f(destination, "destination");
        System.arraycopy(bArr, i11, destination, i10, i12 - i11);
    }

    public static void f(Object[] objArr, int i10, Object[] destination, int i11, int i12) {
        kotlin.jvm.internal.l.f(objArr, "<this>");
        kotlin.jvm.internal.l.f(destination, "destination");
        System.arraycopy(objArr, i11, destination, i10, i12 - i11);
    }

    public static byte[] g(byte[] bArr, int i10, int i11) {
        kotlin.jvm.internal.l.f(bArr, "<this>");
        i(i11, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i10, i11);
        kotlin.jvm.internal.l.e(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    public static Object[] h(int i10, int i11, Object[] objArr) {
        kotlin.jvm.internal.l.f(objArr, "<this>");
        i(i11, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i10, i11);
        kotlin.jvm.internal.l.e(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    public static final void i(int i10, int i11) {
        if (i10 > i11) {
            throw new IndexOutOfBoundsException(X.g(i10, i11, "toIndex (", ") is greater than size (", ")."));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: A */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ArrayList j(List list, Collection oldValueParameters, InterfaceC0767u interfaceC0767u) {
        kotlin.jvm.internal.l.f(oldValueParameters, "oldValueParameters");
        list.size();
        oldValueParameters.size();
        ArrayList<We.j> arrayListY0 = Xe.u.y0(list, oldValueParameters);
        ArrayList arrayList = new ArrayList(Xe.m.y(arrayListY0, 10));
        for (We.j jVar : arrayListY0) {
            AbstractC3250C abstractC3250C = (AbstractC3250C) jVar.f9910a;
            d0 d0Var = (d0) jVar.b;
            int index = d0Var.getIndex();
            Cf.h annotations = d0Var.getAnnotations();
            C1199f name = d0Var.getName();
            kotlin.jvm.internal.l.e(name, "oldParameter.name");
            boolean zM = d0Var.M();
            boolean zS0 = d0Var.s0();
            boolean zR0 = d0Var.r0();
            AbstractC3250C abstractC3250CF = d0Var.v0() != null ? C2718b.j(interfaceC0767u).j().f(abstractC3250C) : null;
            U source = d0Var.getSource();
            kotlin.jvm.internal.l.e(source, "oldParameter.source");
            arrayList.add(new Z(interfaceC0767u, null, index, annotations, name, abstractC3250C, zM, zS0, zR0, abstractC3250CF, source));
        }
        return arrayList;
    }

    public static byte[] k() {
        if (f4110c == null) {
            Log.d("IccProfile", "loadIccFromAssets s", new Object[0]);
            f4110c = C1113c.j(Global.getApplication(), "icc/wcg.icc");
            Log.d("IccProfile", "loadIccFromAssets e", new Object[0]);
        }
        return f4110c;
    }

    public static final C2244b l(Enum[] entries) {
        kotlin.jvm.internal.l.f(entries, "entries");
        return new C2244b(entries);
    }

    public static void m(int i10, int i11, Object[] objArr) {
        kotlin.jvm.internal.l.f(objArr, "<this>");
        Arrays.fill(objArr, i10, i11, (Object) null);
    }

    public static String n() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return C3593b.i1() ? "config/config_coast.json" : "config/config.json";
    }

    public static final Of.x o(InterfaceC0752e interfaceC0752e) {
        InterfaceC0752e interfaceC0752e2;
        InterfaceC0755h interfaceC0755hC;
        kotlin.jvm.internal.l.f(interfaceC0752e, "<this>");
        int i10 = C2718b.f22506a;
        Iterator<AbstractC3250C> it = interfaceC0752e.m().D0().g().iterator();
        while (true) {
            if (!it.hasNext()) {
                interfaceC0752e2 = null;
                break;
            }
            AbstractC3250C next = it.next();
            if (!yf.j.x(next)) {
                interfaceC0755hC = next.D0().c();
                if (dg.i.n(interfaceC0755hC, EnumC0753f.f1212a) || dg.i.n(interfaceC0755hC, EnumC0753f.f1213c)) {
                    break;
                }
            }
        }
        kotlin.jvm.internal.l.d(interfaceC0755hC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        interfaceC0752e2 = (InterfaceC0752e) interfaceC0755hC;
        if (interfaceC0752e2 == null) {
            return null;
        }
        kg.i iVarO0 = interfaceC0752e2.o0();
        Of.x xVar = iVarO0 instanceof Of.x ? (Of.x) iVarO0 : null;
        return xVar == null ? o(interfaceC0752e2) : xVar;
    }

    public static void p(String str, String str2) {
        f4109a = str;
        if (TextUtils.isEmpty(str2)) {
            b = Id.a.b;
        } else {
            String str3 = File.separator;
            if (str2.endsWith(str3)) {
                b = str2;
            } else {
                b = androidx.concurrent.futures.a.g(str2, str3);
            }
        }
        Cc.b.b(1, "FUPathManager", "initPresetDir mAvatarSaveDir:" + f4109a + " mSourceDir:" + b);
    }

    public static final void q(Vg.r rVar, String entity) {
        kotlin.jvm.internal.l.f(entity, "entity");
        rVar.l(rVar.f9449a - 1, "Trailing comma before the end of JSON ".concat(entity), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static /* synthetic */ void r(Vg.r rVar) {
        q(rVar, "object");
        throw null;
    }

    public static final boolean s() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return C3593b.F() && ((Boolean) Y9.d.b().a(Boolean.TRUE, "pref_camera_quick_shot_enable_key")).booleanValue();
    }

    public static final boolean t(long j10, long j11, long j12) {
        return j10 < j11 || j10 - j11 > j12;
    }

    public static String u(String str) {
        if (TextUtils.isEmpty(str)) {
            Cc.b.b(4, "FUPathManager", "mappingToAbsolutePath relativePath isEmpty");
            return "";
        }
        if (str.startsWith("fu_asset://")) {
            str = str.replace("\\", "").replace("fu_asset://", b);
        } else if (str.startsWith("fu_avatar://")) {
            str = str.replace("\\", "").replace("fu_avatar://", f4109a);
        }
        Cc.b.b(1, "FUPathManager", "mappingToRelativePath mAbsolutePath:" + str);
        return str;
    }

    public static String v(String str) {
        if (TextUtils.isEmpty(str)) {
            Cc.b.b(4, "FUPathManager", "mappingToAbsolutePath relativePath isEmpty");
            return "";
        }
        String strReplace = str.replace("\\", "").replace("fu_asset://", b);
        Cc.b.b(0, "FUPathManager", "mappingToRelativePath mAbsolutePath:" + strReplace);
        return strReplace;
    }

    public static String w(String str) {
        if (TextUtils.isEmpty(str)) {
            Cc.b.b(1, "FUPathManager", "mappingToRelativePath absolutePath isEmpty");
            return "";
        }
        if (str.startsWith(f4109a)) {
            str = str.replace("\\", "").replace(f4109a, "fu_avatar://");
        } else if (str.startsWith(b)) {
            str = str.replace("\\", "").replace(b, "fu_asset://");
        }
        Cc.b.b(1, "FUPathManager", "mappingToRelativePath mRelativePath:" + str);
        return str;
    }

    public static final CharSequence x(CharSequence charSequence, int i10) {
        kotlin.jvm.internal.l.f(charSequence, "<this>");
        if (charSequence.length() < 200) {
            return charSequence;
        }
        if (i10 == -1) {
            int length = charSequence.length() - 60;
            if (length <= 0) {
                return charSequence;
            }
            return "....." + charSequence.subSequence(length, charSequence.length()).toString();
        }
        int i11 = i10 - 30;
        int i12 = i10 + 30;
        String str = i11 <= 0 ? "" : ".....";
        String str2 = i12 >= charSequence.length() ? "" : ".....";
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
        if (i11 < 0) {
            i11 = 0;
        }
        int length2 = charSequence.length();
        if (i12 > length2) {
            i12 = length2;
        }
        sbG.append(charSequence.subSequence(i11, i12).toString());
        sbG.append(str2);
        return sbG.toString();
    }

    public static C1199f y(C1199f c1199f, String str, String str2, int i10) {
        char cCharAt;
        char cCharAt2;
        Integer next;
        boolean z4 = (i10 & 4) != 0;
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        if (!c1199f.b) {
            String strC = c1199f.c();
            if (Cg.m.P(strC, str, false) && strC.length() != str.length() && ('a' > (cCharAt = strC.charAt(str.length())) || cCharAt >= '{')) {
                if (str2 != null) {
                    return C1199f.f(str2.concat(Cg.p.d0(strC, str)));
                }
                if (!z4) {
                    return c1199f;
                }
                String strD0 = Cg.p.d0(strC, str);
                if (strD0.length() != 0 && Hg.g.w(0, strD0)) {
                    if (strD0.length() != 1 && Hg.g.w(1, strD0)) {
                        Iterator<Integer> it = new C3246d(0, strD0.length() - 1, 1).iterator();
                        while (true) {
                            if (!((C3245c) it).f27966c) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            if (!Hg.g.w(next.intValue(), strD0)) {
                                break;
                            }
                        }
                        Integer num = next;
                        if (num != null) {
                            int iIntValue = num.intValue() - 1;
                            String strSubstring = strD0.substring(0, iIntValue);
                            kotlin.jvm.internal.l.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                            String strH = Hg.g.H(strSubstring);
                            String strSubstring2 = strD0.substring(iIntValue);
                            kotlin.jvm.internal.l.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                            strD0 = strH.concat(strSubstring2);
                        } else {
                            strD0 = Hg.g.H(strD0);
                        }
                    } else if (strD0.length() != 0 && 'A' <= (cCharAt2 = strD0.charAt(0)) && cCharAt2 < '[') {
                        char lowerCase = Character.toLowerCase(cCharAt2);
                        String strSubstring3 = strD0.substring(1);
                        kotlin.jvm.internal.l.e(strSubstring3, "this as java.lang.String).substring(startIndex)");
                        strD0 = lowerCase + strSubstring3;
                    }
                }
                if (C1199f.h(strD0)) {
                    return C1199f.f(strD0);
                }
            }
        }
        return null;
    }

    public static Set z(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        kotlin.jvm.internal.l.e(setSingleton, "singleton(...)");
        return setSingleton;
    }
}
