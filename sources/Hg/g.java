package Hg;

import A.B2;
import A.C0644w3;
import A.M2;
import A.W;
import A3.s2;
import Bf.Z;
import Eg.p0;
import Ig.k;
import P5.C0996g;
import P5.C0998h;
import V0.b;
import af.C1192i;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import com.google.gson.Gson;
import com.hannto.avocado.lib.RequestListener;
import com.hannto.avocado.lib.wlan.PrintJobEvent;
import com.xiaomi.onetrack.api.am;
import defpackage.C0510;
import f0.u0;
import f8.C2346a;
import f8.C2347b;
import io.reactivex.Completable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import me.AbstractC2977b;
import me.C2978c;
import me.C2979d;
import okhttp3.HttpUrl;
import org.apache.poi.ss.util.CellUtil;
import org.apache.xmlbeans.impl.common.NameUtil;
import rg.AbstractC3250C;
import rg.J;
import rg.a0;
import s0.C3290b;
import s0.C3294f;
import sg.InterfaceC3354b;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements Q3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f3582a;

    public static boolean A(int i10) {
        return i10 == 162 || i10 == 169 || i10 == 161 || i10 == 183 || i10 == 190 || i10 == 172 || i10 == 180 || i10 == 164 || i10 == 227 || i10 == 207 || i10 == 208 || i10 == 217 || i10 == 212;
    }

    public static void C(Matrix matrix, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        matrix.setScale(1.0f, 1.0f);
        matrix.postRotate(i10);
        if (i10 == 90 || i10 == 270) {
            float f10 = i12;
            float f11 = i11;
            float f12 = i15;
            float f13 = i16;
            if (f10 / f11 < f12 / f13) {
                float f14 = f11 / f13;
                matrix.postScale(f14, f14);
            } else {
                float f15 = f10 / f12;
                matrix.postScale(f15, f15);
            }
        } else {
            float f16 = i11;
            float f17 = i12;
            float f18 = i15;
            float f19 = i16;
            if (f16 / f17 < f18 / f19) {
                float f20 = f17 / f19;
                matrix.postScale(f20, f20);
            } else {
                float f21 = f16 / f18;
                matrix.postScale(f21, f21);
            }
        }
        matrix.postTranslate(i13, i14);
    }

    public static void D(V0.d dVar, C2347b c2347b, V0.h hVar) throws Throwable {
        int i10;
        Log.d("JpegProcessUtil", "processorJpegSync size : " + dVar.b.f8877g + " from: " + DumpTrace.getCallers(3), new Object[0]);
        byte[] bArrV = c2347b.v();
        if (bArrV != null) {
            Log.d("JpegProcessUtil", "processThumbFirst: start", new Object[0]);
            V0.d dVar2 = new V0.d();
            V0.e eVar = dVar.b;
            V0.f fVar = new V0.f();
            V0.f fVar2 = eVar.b;
            fVar.f8886a = fVar2.f8886a;
            fVar.b = fVar2.b;
            fVar.f8887c = fVar2.f8887c;
            fVar.d = fVar2.d;
            fVar.e = fVar2.e;
            fVar.f8888f = fVar2.f8888f;
            fVar.f8889g = fVar2.f8889g;
            fVar.f8890h = fVar2.f8890h;
            fVar.f8891i = fVar2.f8891i;
            fVar.f8892j = fVar2.f8892j;
            fVar.f8893k = fVar2.f8893k;
            fVar.f8894l = fVar2.f8894l;
            fVar.f8895m = fVar2.f8895m;
            fVar.f8896n = fVar2.f8896n;
            fVar.f8897o = fVar2.f8897o;
            fVar.f8898p = fVar2.f8898p;
            fVar.f8899q = fVar2.f8899q;
            fVar.f8900r = fVar2.f8900r;
            fVar.f8901s = fVar2.f8901s;
            fVar.f8902t = fVar2.f8902t;
            fVar.f8903u = fVar2.f8903u;
            b.a aVar = new b.a();
            V0.b bVar = eVar.f8874a;
            aVar.f8863a = bVar.f8855a;
            aVar.b = bVar.b;
            aVar.f8864c = bVar.f8856c;
            aVar.d = bVar.d;
            aVar.e = bVar.e;
            aVar.f8865f = bVar.f8857f;
            aVar.f8866g = bVar.f8858g;
            aVar.f8867h = bVar.f8859h;
            aVar.f8868i = bVar.f8860i;
            aVar.f8869j = bVar.f8861j;
            aVar.f8870k = bVar.f8862k;
            V0.e eVar2 = new V0.e(fVar, new V0.b(aVar), null, eVar.d, eVar.f8876f, eVar.f8877g, eVar.f8879i, eVar.f8880j, eVar.f8881k, eVar.f8882l, eVar.f8883m, eVar.f8884n, eVar.f8885o);
            V0.f fVar3 = eVar2.b;
            fVar3.f8893k = null;
            fVar3.f8894l = null;
            dVar2.b = eVar2;
            dVar2.f8873a = bArrV;
            fVar3.f8895m = false;
            dVar2.b(bArrV);
            V0.e eVar3 = dVar2.b;
            Size size = new Size(dVar2.b.f8875c.getWidth(), dVar2.b.f8875c.getHeight());
            eVar3.f8877g = size;
            if (eVar3.f8878h == null) {
                eVar3.f8878h = size;
            }
            hVar.b(dVar2.b);
            dVar2.a();
            if (dVar2.f8873a != null) {
                i10 = 0;
                Log.d("JpegProcessUtil", "processThumbFirst(347): thumbData len: " + dVar2.f8873a.length, new Object[0]);
                c2347b.V(dVar2.f8873a);
            } else {
                i10 = 0;
            }
            Log.d("JpegProcessUtil", "processThumbFirst end", new Object[i10]);
        }
        dVar.b(dVar.f8873a);
        hVar.b(dVar.b);
        dVar.a();
        Log.d("JpegProcessUtil", "processSync: done", new Object[0]);
        byte[] bArr = dVar.f8873a;
        if (bArr != null) {
            c2347b.f22096h.a(i8.e.class, null);
            byte[] bArrF = C2346a.f(c2347b, bArr);
            if (bArrF != null) {
                bArr = bArrF;
            } else {
                Log.e("JpegProcessUtil", "write exif error, exifJpegData is null", new Object[0]);
            }
            dVar.f8873a = bArr;
        }
        Log.d("JpegProcessUtil", "processSync: write exif done", new Object[0]);
    }

    public static void E(Matrix matrix, Rect rect, float f10) {
        matrix.postScale(f10, f10);
        matrix.preTranslate((-rect.width()) / 2.0f, (-rect.height()) / 2.0f);
    }

    public static boolean F(View view, boolean z4, boolean z7) {
        if (view == null) {
            return false;
        }
        if (!z7) {
            view.setVisibility(z4 ? 0 : 8);
            view.setAlpha(z4 ? 1.0f : 0.0f);
            return true;
        }
        if (z4) {
            Completable.create(new O.a(view)).subscribe();
            return true;
        }
        O.b.e(view);
        return true;
    }

    public static final void G(int i10, int i11, Rg.d descriptor) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i12 = (~i10) & i11;
        for (int i13 = 0; i13 < 32; i13++) {
            if ((i12 & 1) != 0) {
                arrayList.add(descriptor.f(i13));
            }
            i12 >>>= 1;
        }
        String serialName = descriptor.h();
        kotlin.jvm.internal.l.f(serialName, "serialName");
        throw new Pg.b(arrayList, arrayList.size() == 1 ? C0644w3.l(new StringBuilder("Field '"), (String) arrayList.get(0), "' is required for type with serial name '", serialName, "', but it was missing") : "Fields " + arrayList + " are required for type with serial name '" + serialName + "', but they were missing", null);
    }

    public static final String H(String str) {
        kotlin.jvm.internal.l.f(str, "<this>");
        StringBuilder sb2 = new StringBuilder(str.length());
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if ('A' <= cCharAt && cCharAt < '[') {
                cCharAt = Character.toLowerCase(cCharAt);
            }
            sb2.append(cCharAt);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "builder.toString()");
        return string;
    }

    public static final int a(Size size) {
        kotlin.jvm.internal.l.f(size, "<this>");
        if (s(size)) {
            return 0;
        }
        return size.getHeight() * size.getWidth();
    }

    public static void b(String str, RequestListener requestListener) {
        PrintJobEvent printJobEvent = new PrintJobEvent();
        printJobEvent.setMethod(str);
        printJobEvent.setId(Ag.a.d());
        printJobEvent.setParams(new Object());
        String json = new Gson().toJson(printJobEvent);
        N8.b.a(json);
        Ch.j.a(json.getBytes(), printJobEvent.getId(), requestListener);
    }

    public static final C0879b c(lf.p pVar) {
        return new C0879b(pVar, C1192i.f10857a, -2, Gg.a.f3157a);
    }

    public static final String d(String str) {
        char cCharAt;
        kotlin.jvm.internal.l.f(str, "<this>");
        if (str.length() == 0 || 'a' > (cCharAt = str.charAt(0)) || cCharAt >= '{') {
            return str;
        }
        char upperCase = Character.toUpperCase(cCharAt);
        String strSubstring = str.substring(1);
        kotlin.jvm.internal.l.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        return upperCase + strSubstring;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable e(InterfaceC0882e interfaceC0882e, InterfaceC0883f interfaceC0883f, AbstractC1446c abstractC1446c) throws Throwable {
        m mVar;
        Throwable th2;
        kotlin.jvm.internal.C c6;
        Throwable th3;
        p0 p0Var;
        if (abstractC1446c instanceof m) {
            mVar = (m) abstractC1446c;
            int i10 = mVar.f3599c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f3599c = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(abstractC1446c);
            }
        }
        Object obj = mVar.b;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = mVar.f3599c;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6 = mVar.f3598a;
            try {
                We.l.b(obj);
                return null;
            } catch (Throwable th4) {
                th2 = th4;
                th3 = (Throwable) c6.f23410a;
                if (th3 == null && th3.equals(th2)) {
                    throw th2;
                }
                p0Var = (p0) mVar.getContext().get(p0.a.f2475a);
                if (p0Var == null && p0Var.isCancelled() && p0Var.t().equals(th2)) {
                    throw th2;
                }
                if (th3 != null) {
                    return th2;
                }
                if (th2 instanceof CancellationException) {
                    M2.c(th3, th2);
                    throw th3;
                }
                M2.c(th2, th3);
                throw th2;
            }
        }
        We.l.b(obj);
        kotlin.jvm.internal.C c10 = new kotlin.jvm.internal.C();
        try {
            n nVar = new n(interfaceC0883f, c10);
            mVar.f3598a = c10;
            mVar.f3599c = 1;
            if (interfaceC0882e.collect(nVar, mVar) == enumC1371a) {
                return enumC1371a;
            }
            return null;
        } catch (Throwable th5) {
            th2 = th5;
            c6 = c10;
            th3 = (Throwable) c6.f23410a;
            if (th3 == null) {
            }
            p0Var = (p0) mVar.getContext().get(p0.a.f2475a);
            if (p0Var == null) {
            }
            if (th3 != null) {
            }
        }
    }

    public static final int f(Size size, Size size2) {
        kotlin.jvm.internal.l.f(size, "<this>");
        return (size.getHeight() * size.getWidth()) - (size2.getHeight() * size2.getWidth());
    }

    public static final ug.g g(ug.g receiver, HashSet hashSet) {
        ug.g gVarG;
        sg.o oVar = sg.o.f28369a;
        a0 a0VarZ = oVar.z(receiver);
        if (!hashSet.add(a0VarZ)) {
            return null;
        }
        Z zQ = InterfaceC3354b.a.q(a0VarZ);
        if (zQ != null) {
            if (!(zQ instanceof Z)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(zQ);
                sb2.append(", ");
                throw new IllegalArgumentException(B2.h(kotlin.jvm.internal.D.f23411a, zQ.getClass(), sb2).toString());
            }
            ug.g gVarJ = s2.j(zQ);
            gVarG = g(gVarJ, hashSet);
            if (gVarG == null) {
                return null;
            }
            boolean z4 = InterfaceC3354b.a.B(oVar.z(gVarJ)) || ((gVarJ instanceof ug.h) && InterfaceC3354b.a.H((ug.h) gVarJ));
            if ((gVarG instanceof ug.h) && InterfaceC3354b.a.H((ug.h) gVarG) && InterfaceC3354b.a.G(receiver) && z4) {
                return oVar.m0(gVarJ);
            }
            if (!InterfaceC3354b.a.G(gVarG) && (receiver instanceof ug.h) && InterfaceC3354b.a.E((ug.h) receiver)) {
                return oVar.m0(gVarG);
            }
        } else {
            if (!InterfaceC3354b.a.B(a0VarZ)) {
                return receiver;
            }
            kotlin.jvm.internal.l.f(receiver, "$receiver");
            if (!(receiver instanceof AbstractC3250C)) {
                StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb3.append(receiver);
                sb3.append(", ");
                throw new IllegalArgumentException(B2.h(kotlin.jvm.internal.D.f23411a, receiver.getClass(), sb3).toString());
            }
            J jF = dg.k.f((AbstractC3250C) receiver);
            if (jF == null || (gVarG = g(jF, hashSet)) == null) {
                return null;
            }
            if (InterfaceC3354b.a.G(receiver)) {
                return InterfaceC3354b.a.G(gVarG) ? receiver : ((gVarG instanceof ug.h) && InterfaceC3354b.a.H((ug.h) gVarG)) ? receiver : oVar.m0(gVarG);
            }
        }
        return gVarG;
    }

    public static String h(Integer num) {
        if (num == null) {
            return "null";
        }
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? iIntValue != 5 ? W.e("unknown: ", num) : "precapture" : "flash_required" : CellUtil.LOCKED : "converged" : "searching" : "inactive";
    }

    public static String i(Integer num) {
        if (num == null) {
            return "null";
        }
        switch (num.intValue()) {
            case 0:
                return "inactive";
            case 1:
                return "passive_scan";
            case 2:
                return "passive_focused";
            case 3:
                return "active_scan";
            case 4:
                return "focused_locked";
            case 5:
                return "not_focus_locked";
            case 6:
                return "passive_unfocused";
            default:
                return W.e("unknown=", num);
        }
    }

    public static String j(Integer num) {
        if (num == null) {
            return "null";
        }
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? "unknown" : CellUtil.LOCKED : "converged" : "searching" : "inactive";
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v0, types: [Ja.a, T] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object k(InterfaceC0882e interfaceC0882e, AbstractC1446c abstractC1446c) {
        t tVar;
        kotlin.jvm.internal.C c6;
        Ig.a e;
        s sVar;
        if (abstractC1446c instanceof t) {
            tVar = (t) abstractC1446c;
            int i10 = tVar.d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                tVar.d = i10 - Integer.MIN_VALUE;
            } else {
                tVar = new t(abstractC1446c);
            }
        }
        Object obj = tVar.f3616c;
        Object obj2 = EnumC1371a.f11494a;
        int i11 = tVar.d;
        ?? r32 = Ig.m.f3774a;
        if (i11 == 0) {
            We.l.b(obj);
            kotlin.jvm.internal.C c10 = new kotlin.jvm.internal.C();
            c10.f23410a = r32;
            s sVar2 = new s(c10);
            try {
                tVar.f3615a = c10;
                tVar.b = sVar2;
                tVar.d = 1;
            } catch (Ig.a e2) {
                c6 = c10;
                e = e2;
                sVar = sVar2;
                if (e.f3761a != sVar) {
                    throw e;
                }
            }
            if (interfaceC0882e.collect(sVar2, tVar) != obj2) {
                c6 = c10;
                obj2 = c6.f23410a;
                if (obj2 == r32) {
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sVar = tVar.b;
            c6 = tVar.f3615a;
            try {
                We.l.b(obj);
            } catch (Ig.a e4) {
                e = e4;
                if (e.f3761a != sVar) {
                }
            }
            obj2 = c6.f23410a;
            if (obj2 == r32) {
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        return obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object l(InterfaceC0882e interfaceC0882e, AbstractC1446c abstractC1446c) {
        v vVar;
        kotlin.jvm.internal.C c6;
        Ig.a e;
        u uVar;
        if (abstractC1446c instanceof v) {
            vVar = (v) abstractC1446c;
            int i10 = vVar.d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vVar.d = i10 - Integer.MIN_VALUE;
            } else {
                vVar = new v(abstractC1446c);
            }
        }
        Object obj = vVar.f3619c;
        Object obj2 = EnumC1371a.f11494a;
        int i11 = vVar.d;
        if (i11 == 0) {
            We.l.b(obj);
            kotlin.jvm.internal.C c10 = new kotlin.jvm.internal.C();
            u uVar2 = new u(c10);
            try {
                vVar.f3618a = c10;
                vVar.b = uVar2;
                vVar.d = 1;
                if (interfaceC0882e.collect(uVar2, vVar) == obj2) {
                    return obj2;
                }
                c6 = c10;
            } catch (Ig.a e2) {
                c6 = c10;
                e = e2;
                uVar = uVar2;
                if (e.f3761a != uVar) {
                    throw e;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uVar = vVar.b;
            c6 = vVar.f3618a;
            try {
                We.l.b(obj);
            } catch (Ig.a e4) {
                e = e4;
                if (e.f3761a != uVar) {
                }
            }
        }
        return c6.f23410a;
    }

    /* JADX DEBUG: Class process forced to load method for inline: Ig.k.a.a(Ig.k, Eg.C, int, Gg.a, int):Hg.e */
    public static final InterfaceC0882e m(InterfaceC0882e interfaceC0882e, Eg.C c6) {
        if (c6.get(p0.a.f2475a) == null) {
            return c6.equals(C1192i.f10857a) ? interfaceC0882e : interfaceC0882e instanceof Ig.k ? k.a.a((Ig.k) interfaceC0882e, c6, 0, null, 6) : new Ig.i(interfaceC0882e, c6, 0, null, 12);
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + c6).toString());
    }

    public static int n(int i10) {
        int[] iArr = C0510.f30828a;
        int i11 = iArr[1];
        if (i10 < (iArr[2] + i11) / 2) {
            return i11;
        }
        int i12 = 32;
        int i13 = 0;
        int i14 = 31;
        while (i13 <= i14) {
            int i15 = ((i14 - i13) >> 1) + i13;
            if (i10 <= iArr[i15]) {
                i14 = i15 - 1;
                i12 = i15;
            } else {
                i13 = i15 + 1;
            }
        }
        if (1 >= i12 || i12 >= 32) {
            return 1 == i12 ? iArr[0] : 32 == i12 ? iArr[31] : i10;
        }
        int i16 = iArr[i12 - 1];
        int i17 = iArr[i12];
        return i10 < androidx.appcompat.widget.a.b(i17, i16, 2, i16) ? i16 : i17;
    }

    public static final float o(Size size) {
        kotlin.jvm.internal.l.f(size, "<this>");
        return size.getWidth() / size.getHeight();
    }

    public static String p(String str) {
        if (str.endsWith(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
            return "[" + p(str.substring(0, str.length() - 2));
        }
        switch (str) {
            case "double":
                return "D";
            case "int":
                return "I";
            case "byte":
                return am.f19820a;
            case "char":
                return "C";
            case "long":
                return "J";
            case "void":
                return ExifInterface.GPS_MEASUREMENT_INTERRUPTED;
            case "boolean":
                return "Z";
            case "float":
                return "F";
            case "short":
                return ExifInterface.LATITUDE_SOUTH;
            default:
                return "L" + str.replace(NameUtil.PERIOD, '/') + ";";
        }
    }

    public static String q() {
        C0996g c0996gP = F3.f.T().P();
        return (C0998h.D3(c0996gP) && com.android.camera.data.data.h.v0()) ? "attr_video_hdr10" : (C0998h.F3(c0996gP) && com.android.camera.data.data.h.t0()) ? "attr_video_hdr10_plus" : (C0998h.G3(c0996gP) && com.android.camera.data.data.h.u0()) ? "attr_video_hlg" : (C3593b.C0436b.f29857a.e.h5() && com.android.camera.data.data.h.b1()) ? "attr_video_true_colour" : "attr_video_hdr10_all_close";
    }

    public static boolean r(View view) {
        if (view == null) {
            return false;
        }
        return (view.getVisibility() == 0) && ((view.getAlpha() > 1.0f ? 1 : (view.getAlpha() == 1.0f ? 0 : -1)) == 0);
    }

    public static final boolean s(Size size) {
        kotlin.jvm.internal.l.f(size, "<this>");
        return size.getHeight() * size.getWidth() <= 0;
    }

    public static boolean t(int i10, ArrayList arrayList) {
        return u(arrayList) || i10 < 0 || i10 >= arrayList.size();
    }

    public static boolean u(ArrayList arrayList) {
        return arrayList == null || arrayList.size() <= 0;
    }

    public static boolean v(HashMap map) {
        return map == null || map.size() <= 0;
    }

    public static final boolean w(int i10, String str) {
        char cCharAt = str.charAt(i10);
        return 'A' <= cCharAt && cCharAt < '[';
    }

    public static boolean x(int i10) {
        return i10 == 163 || i10 == 167 || L.m(i10) || i10 == 173 || i10 == 175 || i10 == 186 || i10 == 182 || i10 == 187 || i10 == 191 || i10 == 205 || i10 == 228 || i10 == 188;
    }

    public static boolean y(int i10) {
        return i10 == 167 || i10 == 187 || L.m(i10) || i10 == 191;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean z(int i10, int i11) {
        if (i10 != 180 && i10 != 164) {
            if (i10 == 169) {
                boolean z4 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.r0() || i11 != 0) {
                    if (i10 != 207) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public void B(HttpUrl httpUrl, C2979d eventModel, C2978c c2978c) {
        String str;
        kotlin.jvm.internal.l.f(httpUrl, "httpUrl");
        kotlin.jvm.internal.l.f(eventModel, "eventModel");
        StringBuilder sb2 = new StringBuilder("RequestFailed, url: ");
        sb2.append(httpUrl.url());
        sb2.append(", dnsDuration: ");
        sb2.append(eventModel.f24151h);
        sb2.append(", connectDuration: ");
        sb2.append(eventModel.f24152i);
        sb2.append(", connectDuration: ");
        sb2.append(eventModel.f24152i);
        sb2.append(", requestDuration: ");
        sb2.append(eventModel.f24154k);
        sb2.append(", responseDuration: ");
        sb2.append(eventModel.f24155l);
        sb2.append(", callDuration: ");
        sb2.append(eventModel.f24150g);
        sb2.append(", secureDuration: ");
        sb2.append(eventModel.f24153j);
        sb2.append(", reason: Type: ");
        AbstractC2977b.a aVar = AbstractC2977b.a.f24142a;
        AbstractC2977b abstractC2977b = c2978c.b;
        if (kotlin.jvm.internal.l.a(abstractC2977b, aVar)) {
            str = "CallFailed";
        } else if (kotlin.jvm.internal.l.a(abstractC2977b, AbstractC2977b.C0340b.f24143a)) {
            str = "ConnectFailed";
        } else if (kotlin.jvm.internal.l.a(abstractC2977b, AbstractC2977b.c.f24144a)) {
            str = "RequestFailed";
        } else {
            if (!kotlin.jvm.internal.l.a(abstractC2977b, AbstractC2977b.d.f24145a)) {
                throw new We.h();
            }
            str = "ResponseFailed";
        }
        sb2.append(str);
        sb2.append(", except: ");
        sb2.append(c2978c.f24146a);
        android.util.Log.e("AnalyticsEventListener", sb2.toString());
    }

    @Override // Q3.a
    public Rect overlayRect(int i10, Rect rect) {
        int iWidth;
        int iH;
        int i11;
        int iWidth2;
        int iWidth3 = 0;
        if (C3290b.S()) {
            if (i10 == 0) {
                Rect rectQ = C3290b.q(i10, false);
                int i12 = (C3294f.f28100f - C3290b.i()) - C3290b.A();
                int iG = C3290b.G();
                int i13 = i12 - iG;
                if (i13 < rectQ.height()) {
                    int i14 = (i13 * 3) / 4;
                    iWidth3 = (rectQ.width() - i14) >> 1;
                    iWidth2 = i14;
                } else {
                    iWidth2 = rectQ.width();
                }
                i11 = i13;
                iH = iG;
            } else if (i10 != 1) {
                if (i10 == 2) {
                    Rect rectQ2 = C3290b.q(i10, false);
                    int i15 = (C3294f.f28100f - C3290b.i()) - C3290b.A();
                    int iG2 = C3290b.G();
                    int i16 = i15 - iG2;
                    if (i16 < rectQ2.height()) {
                        iWidth2 = (2 * i16) / 3;
                        iWidth3 = (rectQ2.width() - iWidth2) >> 1;
                    } else {
                        iWidth2 = rectQ2.width();
                    }
                    iH = iG2;
                    i11 = i16;
                }
                iWidth = 0;
                iH = 0;
                i11 = 0;
            } else {
                Rect rectQ3 = C3290b.q(i10, false);
                iH = C3290b.H();
                int iW = C3290b.w() + (C3294f.f28100f - C3290b.i());
                if (((u0) Z.a.i().v(u0.class)).b() == 5) {
                    boolean z4 = C3593b.f29847h;
                    if (!C3593b.C0436b.f29857a.o0()) {
                        Rect rectP = C3290b.p(5);
                        int i17 = rectP.top;
                        iW = rectP.bottom;
                        iH = i17;
                    }
                }
                i11 = iW - iH;
                if (i11 < rectQ3.height()) {
                    iWidth3 = (i11 * 9) / 16;
                    iWidth = (rectQ3.width() - iWidth3) >> 1;
                } else {
                    iWidth2 = rectQ3.width();
                }
            }
            int i18 = iWidth3;
            iWidth3 = iWidth2;
            iWidth = i18;
        } else {
            iWidth = 0;
            iH = 0;
            i11 = 0;
        }
        return (iWidth3 == 0 || i11 == 0) ? rect : new Rect(iWidth, iH, iWidth3 + iWidth, i11 + iH);
    }
}
