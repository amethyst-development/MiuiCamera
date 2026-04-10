package Eg;

import A.C0542c0;
import A.C0589l2;
import A.M2;
import V3.InterfaceC1059a0;
import Xb.C1116f;
import a1.C1156a;
import af.InterfaceC1188e;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import com.android.camera.ActivityBase;
import com.android.camera.log.Log;
import com.google.android.gms.tasks.Task;
import com.xiaomi.onetrack.util.ae;
import f0.C2292E;
import h.InterfaceC2659a;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.HashMap;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.CancellationException;
import org.apache.xmlbeans.impl.common.NameUtil;
import org.json.JSONArray;
import org.json.JSONObject;
import s0.C3293e;
import s0.C3294f;
import s0.C3296h;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes6.dex */
public class E0 implements Q3.a {
    public static D0 a() {
        return new D0(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Hg.F f10, lf.q qVar, Throwable th2, AbstractC1446c abstractC1446c) {
        Hg.i iVar;
        if (abstractC1446c instanceof Hg.i) {
            iVar = (Hg.i) abstractC1446c;
            int i10 = iVar.f3587c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f3587c = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new Hg.i(abstractC1446c);
            }
        }
        Object obj = iVar.b;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = iVar.f3587c;
        try {
            if (i11 == 0) {
                We.l.b(obj);
                iVar.f3586a = th2;
                iVar.f3587c = 1;
                if (qVar.invoke(f10, th2, iVar) == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th2 = iVar.f3586a;
                We.l.b(obj);
            }
            return We.s.f9920a;
        } catch (Throwable th3) {
            if (th2 != null && th2 != th3) {
                M2.c(th3, th2);
            }
            throw th3;
        }
    }

    public static final Object c(Task task, InterfaceC1188e interfaceC1188e) throws Exception {
        if (!task.isComplete()) {
            C0843k c0843k = new C0843k(1, Ae.b.m(interfaceC1188e));
            c0843k.s();
            task.addOnCompleteListener(Og.a.f6384a, new Ad.b(c0843k));
            Object objQ = c0843k.q();
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            return objQ;
        }
        Exception exception = task.getException();
        if (exception != null) {
            throw exception;
        }
        if (!task.isCanceled()) {
            return task.getResult();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }

    public static k3.a d(k3.i iVar) {
        switch (iVar.f23197c.ordinal()) {
            case 1:
                return new k3.m(iVar);
            case 2:
                return new k3.n(iVar);
            case 3:
                return new k3.b(iVar);
            case 4:
                return new k3.f(iVar);
            case 5:
                k3.q qVar = new k3.q(iVar);
                Rect rect = new Rect(qVar.f23185m);
                Rect rect2 = new Rect(qVar.f23186n);
                qVar.f23186n = rect;
                qVar.f23185m = rect2;
                return qVar;
            case 6:
                return new k3.e(iVar);
            case 7:
                k3.d dVar = new k3.d(iVar);
                dVar.f23178p = iVar.b.width() / 2;
                dVar.f23179q = iVar.b.width() / 3;
                dVar.e = new int[]{21, 1, 13, 2, 7, 6, 4, 22, 32};
                dVar.d = new int[]{31, 20, 5, 8, 11};
                return dVar;
            case 8:
                k3.c cVar = new k3.c(iVar);
                Rect rect3 = cVar.f23163a;
                int i10 = rect3.left;
                int i11 = rect3.top;
                cVar.f23172m = new Rect(i10, i11, rect3.width() + i10, (rect3.height() >> 1) + i11);
                int i12 = rect3.left;
                int iCenterY = rect3.centerY();
                cVar.f23174o = new Rect(i12, iCenterY, rect3.width() + i12, (rect3.height() >> 1) + iCenterY);
                cVar.e = new int[]{21, 1, 2, 13, 7, 6, 4, 22, 32};
                return cVar;
            case 9:
                return new k3.p(iVar);
            case 10:
                return new k3.t(iVar);
            case 11:
                return new k3.r(iVar);
            case 12:
                k3.u uVar = new k3.u(iVar);
                uVar.e = new int[]{21, 1, 13, 2, 7, 6, 4, 22, 32};
                uVar.d = new int[]{31, 20, 5, 8, 11};
                return uVar;
            case 13:
                return new k3.s(iVar);
            default:
                throw new IllegalArgumentException("invalid layout builder " + iVar);
        }
    }

    public static P9.t e() {
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        Boolean boolValueOf = ((C2292E) Z.a.i().v(C2292E.class)).f21758g ? Boolean.valueOf(com.android.camera.data.data.v.E()) : null;
        Object objV = Z.a.i().v(f0.d0.class);
        kotlin.jvm.internal.l.c(objV);
        boolean z4 = ((f0.d0) objV).f21794b0;
        int iD = com.android.camera.data.data.j.d();
        String str = com.android.camera.data.data.j.A() ? "on" : "off";
        boolean z7 = false;
        boolean zG = Z.a.f().g("pref_camera_edge_wide_ldc_key", false);
        if ((iB == 163 || iB == 171 || iB == 173) && Z.a.f().K() && com.android.camera.data.data.h.J(iB) <= 1.0f) {
            z7 = true;
        }
        return new P9.t(boolValueOf, z4, iD, str, zG, z7, com.android.camera.data.data.h.e0(iB), ((b0.L) C0542c0.g(b0.L.class)).isSupportMode(iB), C3593b.C0436b.f29857a.e.W0(), ((b0.L) C0542c0.g(b0.L.class)).isSwitchOn(iB), com.android.camera.data.data.h.H0(), iB);
    }

    public static k3.i f(ActivityBase activityBase, c1.l lVar, int i10, InterfaceC1059a0 interfaceC1059a0, int i11) {
        Rect rect;
        if (lVar == null) {
            com.android.camera.module.entry.a aVarC = C1156a.c(i10);
            if (aVarC == null) {
                Log.d("LayoutHelper", "get module entry by default mode.", new Object[0]);
                aVarC = C1156a.c(e0.q.D(Z.a.f().f21573r));
            }
            if (aVarC == null) {
                throw new IllegalStateException("can't get camera module entry.");
            }
            lVar = aVarC.getModeUI();
        }
        k3.k kVarM = m(activityBase, lVar, i11);
        if (kVarM == k3.k.f23212m || kVarM == k3.k.f23213n) {
            rect = new Rect(0, 0, C3294f.f28101g, C3294f.f28100f);
        } else {
            boolean z4 = C3294f.f28108n;
            rect = new Rect(0, 0, z4 ? C3294f.f28102h : C3294f.f28103i, z4 ? C3294f.f28103i : C3294f.f28102h);
        }
        k3.i iVar = new k3.i();
        iVar.f23196a = activityBase;
        iVar.f23197c = kVarM;
        iVar.d = C3294f.f(activityBase);
        iVar.f23199g = lVar.getModuleId();
        iVar.e = Z.a.f().K();
        iVar.b = rect;
        iVar.f23198f = ((f0.u0) Z.a.i().v(f0.u0.class)).b();
        iVar.f23200h = interfaceC1059a0;
        HashMap map = C3296h.f28117a;
        iVar.f23201i = C3296h.a.f28118a;
        iVar.f23202j = lVar.f().f(activityBase);
        return iVar;
    }

    public static int[] h(String str, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        int length = jSONArrayOptJSONArray.length();
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = jSONArrayOptJSONArray.optInt(i10);
        }
        return iArr;
    }

    public static int i(File file, int i10) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[4];
                fileInputStream.skip(i10);
                fileInputStream.read(bArr);
                android.util.Log.d("FileUtil", "getHeader2Int: skip = %d, bs = %d, rd = %d");
                int i11 = (bArr[3] & 255) | (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
                fileInputStream.close();
                return i11;
            } finally {
            }
        } catch (IOException e) {
            android.util.Log.w("FileUtil", e);
            return 0;
        }
    }

    public static k3.k k() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        boolean zC = C3594c.c();
        k3.k kVar = k3.k.b;
        if (zC) {
            return C3294f.t() ? Z.a.g().f20614q ? k3.k.f23211l : k3.k.f23210k : kVar;
        }
        c3593b.getClass();
        boolean zD = C3594c.d();
        k3.k kVar2 = k3.k.f23204c;
        if (zD) {
            return (C3294f.f28109o || C3294f.u()) ? kVar : kVar2;
        }
        c3593b.getClass();
        return C3594c.f29859c ? kVar2 : C3294f.w() ? k3.k.f23213n : kVar;
    }

    public static String l(int i10, int[] iArr, String[] strArr, int[] iArr2) {
        StringBuilder sb2 = new StringBuilder("$");
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = iArr[i11];
            if (i12 == 1 || i12 == 2) {
                sb2.append('[');
                sb2.append(iArr2[i11]);
                sb2.append(']');
            } else if (i12 == 3 || i12 == 4 || i12 == 5) {
                sb2.append(NameUtil.PERIOD);
                String str = strArr[i11];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static k3.k m(FragmentActivity fragmentActivity, c1.l lVar, int i10) {
        k3.k kVar;
        k3.k kVar2;
        k3.k kVar3;
        k3.k kVarK;
        boolean zBooleanValue = ((Boolean) Optional.ofNullable(fragmentActivity.getDisplay()).map(new e0.n(3)).map(new C3293e(0)).orElse(Boolean.FALSE)).booleanValue();
        k3.k kVarK2 = k3.k.f23212m;
        if (zBooleanValue) {
            return kVarK2;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!C3593b.G()) {
            return k();
        }
        boolean z7 = C3594c.d;
        k3.k kVar4 = k3.k.f23203a;
        k3.k kVar5 = k3.k.f23206g;
        k3.k kVar6 = k3.k.f23207h;
        k3.k kVar7 = k3.k.e;
        k3.k kVar8 = k3.k.f23205f;
        k3.k kVar9 = k3.k.d;
        k3.k kVar10 = k3.k.f23208i;
        k3.k kVar11 = k3.k.f23209j;
        if (!z7) {
            switch (Wb.f.e("camera.debug.layout_mode", -1)) {
                case 0:
                    kVarK2 = k();
                    break;
                case 1:
                    kVarK2 = !C3294f.f28108n ? kVar5 : kVar6;
                    break;
                case 2:
                    if (!C3294f.f28108n) {
                        kVarK2 = kVar9;
                    } else {
                        kVar = Z.a.g().f20611n ? kVar8 : kVar7;
                        kVarK2 = kVar;
                    }
                    break;
                case 3:
                    kVarK2 = !Z.a.g().f20613p ? kVar10 : kVar11;
                    break;
                case 4:
                    kVar = Z.a.g().f20614q ? k3.k.f23211l : k3.k.f23210k;
                    kVarK2 = kVar;
                    break;
                case 6:
                    kVarK2 = k3.k.f23213n;
                    break;
            }
        } else {
            kVarK2 = kVar4;
        }
        if (kVarK2 != kVar4) {
            Log.d("LayoutHelper", "getTargetLayoutMode, debug " + kVarK2, new Object[0]);
            return kVarK2;
        }
        int iB = Q1.a.b();
        boolean z10 = i10 < 0 ? iB == 2 : i10 == 2 || i10 == 1;
        Intent intent = fragmentActivity.getIntent();
        boolean z11 = ((C1116f.j(intent) || C1116f.t(intent)) && !C3294f.t()) || C3294f.u() || C3294f.f28109o;
        if (C3294f.t()) {
            Z.a.g().f20614q = C3294f.y();
        }
        boolean z12 = lVar != null && lVar.f().a() && z10;
        boolean z13 = lVar != null && lVar.f().d() && z10;
        if (lVar != null && lVar.f().e()) {
            kVar2 = kVar5;
            boolean z14 = Z.a.g().f20610m;
            if (lVar == null && lVar.f().d()) {
                kVar3 = kVar6;
                boolean z15 = Z.a.g().f20612o;
                Locale locale = Locale.ENGLISH;
                StringBuilder sbB = C0589l2.b(iB, i10, "getTargetLayoutMode devicePosture:", " overlayDevicePosture:", " halfOpen:");
                sbB.append(z10);
                sbB.append(" unSupportCase:");
                sbB.append(z11);
                sbB.append(" supportFoldHover:");
                sbB.append(z12);
                sbB.append(" supportGalleryMode:");
                sbB.append(z14);
                sbB.append(" supportFlipHover:");
                sbB.append(z13);
                sbB.append(" supportFlipMode:");
                sbB.append(z15);
                Log.d("LayoutHelper", sbB.toString(), new Object[0]);
                if (z11) {
                    kVarK = k();
                } else if (z13 || z15) {
                    if (Z.a.g().f20613p) {
                        kVar10 = kVar11;
                    }
                    kVarK = kVar10;
                } else if (z12) {
                    kVarK = C3294f.f28108n ? Z.a.g().f20611n ? kVar8 : kVar7 : kVar9;
                } else if (z14) {
                    kVarK = C3294f.f28108n ? kVar3 : kVar2;
                } else {
                    kVarK = k();
                }
                Log.d("LayoutHelper", "getTargetLayoutMode, debug " + kVarK2 + ", target " + kVarK, new Object[0]);
                return kVarK;
            }
            kVar3 = kVar6;
            Locale locale2 = Locale.ENGLISH;
            StringBuilder sbB2 = C0589l2.b(iB, i10, "getTargetLayoutMode devicePosture:", " overlayDevicePosture:", " halfOpen:");
            sbB2.append(z10);
            sbB2.append(" unSupportCase:");
            sbB2.append(z11);
            sbB2.append(" supportFoldHover:");
            sbB2.append(z12);
            sbB2.append(" supportGalleryMode:");
            sbB2.append(z14);
            sbB2.append(" supportFlipHover:");
            sbB2.append(z13);
            sbB2.append(" supportFlipMode:");
            sbB2.append(z15);
            Log.d("LayoutHelper", sbB2.toString(), new Object[0]);
            if (z11) {
            }
            Log.d("LayoutHelper", "getTargetLayoutMode, debug " + kVarK2 + ", target " + kVarK, new Object[0]);
            return kVarK;
        }
        kVar2 = kVar5;
        if (lVar == null) {
            kVar3 = kVar6;
        }
        Locale locale22 = Locale.ENGLISH;
        StringBuilder sbB22 = C0589l2.b(iB, i10, "getTargetLayoutMode devicePosture:", " overlayDevicePosture:", " halfOpen:");
        sbB22.append(z10);
        sbB22.append(" unSupportCase:");
        sbB22.append(z11);
        sbB22.append(" supportFoldHover:");
        sbB22.append(z12);
        sbB22.append(" supportGalleryMode:");
        sbB22.append(z14);
        sbB22.append(" supportFlipHover:");
        sbB22.append(z13);
        sbB22.append(" supportFlipMode:");
        sbB22.append(z15);
        Log.d("LayoutHelper", sbB22.toString(), new Object[0]);
        if (z11) {
        }
        Log.d("LayoutHelper", "getTargetLayoutMode, debug " + kVarK2 + ", target " + kVarK, new Object[0]);
        return kVarK;
    }

    public static String o(InterfaceC2659a interfaceC2659a) {
        StringBuffer stringBuffer = new StringBuffer();
        if (interfaceC2659a.hasDate()) {
            DecimalFormat decimalFormat = new DecimalFormat("0000", new DecimalFormatSymbols(Locale.ENGLISH));
            stringBuffer.append(decimalFormat.format(interfaceC2659a.getYear()));
            if (interfaceC2659a.getMonth() == 0) {
                return stringBuffer.toString();
            }
            decimalFormat.applyPattern("'-'00");
            stringBuffer.append(decimalFormat.format(interfaceC2659a.getMonth()));
            if (interfaceC2659a.getDay() == 0) {
                return stringBuffer.toString();
            }
            stringBuffer.append(decimalFormat.format(interfaceC2659a.getDay()));
            if (interfaceC2659a.hasTime()) {
                stringBuffer.append('T');
                decimalFormat.applyPattern("00");
                stringBuffer.append(decimalFormat.format(interfaceC2659a.getHour()));
                stringBuffer.append(NameUtil.COLON);
                stringBuffer.append(decimalFormat.format(interfaceC2659a.getMinute()));
                if (interfaceC2659a.getSecond() != 0 || interfaceC2659a.d() != 0) {
                    double d = (((double) interfaceC2659a.d()) / 1.0E9d) + ((double) interfaceC2659a.getSecond());
                    decimalFormat.applyPattern(":00.#########");
                    stringBuffer.append(decimalFormat.format(d));
                }
                if (interfaceC2659a.hasTimeZone()) {
                    int offset = interfaceC2659a.getTimeZone().getOffset(interfaceC2659a.getCalendar().getTimeInMillis());
                    if (offset == 0) {
                        stringBuffer.append('Z');
                    } else {
                        int i10 = offset / ae.d;
                        int iAbs = Math.abs((offset % ae.d) / 60000);
                        decimalFormat.applyPattern("+00;-00");
                        stringBuffer.append(decimalFormat.format(i10));
                        decimalFormat.applyPattern(":00");
                        stringBuffer.append(decimalFormat.format(iAbs));
                    }
                }
            }
        }
        return stringBuffer.toString();
    }

    public void g() {
    }

    public String j() {
        String name = getClass().getName();
        return name.substring(name.lastIndexOf(36) + 1);
    }

    public boolean n(Message message) {
        return false;
    }

    @Override // Q3.a
    public Rect overlayRect(int i10, Rect rect) {
        return rect;
    }
}
