package com.android.camera.data.data;

import A.B2;
import A.C0581k;
import A.C0598n1;
import A.C0636v0;
import A.C0644w3;
import A.K3;
import A.O;
import A.R2;
import A3.C0669c0;
import A3.s2;
import P5.C0996g;
import P5.C0998h;
import P9.B;
import S5.b;
import We.k;
import android.content.Context;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraCharacteristics;
import android.media.CamcorderProfile;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.A0;
import b0.C1284B;
import b0.C1285C;
import b0.C1289b0;
import b0.C1290c;
import b0.C1291c0;
import b0.C1292d;
import b0.C1293d0;
import b0.C1295e0;
import b0.C1297f0;
import b0.C1302i;
import b0.C1306k;
import b0.C1309l0;
import b0.C1311m0;
import b0.C1329w;
import b0.C1331x;
import b0.F;
import b0.F0;
import b0.J;
import b0.P;
import b0.U;
import b0.W0;
import b0.X;
import c0.C1409a;
import c0.C1410b;
import c0.C1411c;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.module.L;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.common.base.Ascii;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.cloudfilter.constant.CameraType;
import com.xiaomi.onetrack.util.ab;
import d6.C2215h;
import d6.K;
import defpackage.C0479;
import defpackage.C0491;
import f0.C2291D;
import f0.C2292E;
import f0.C2308j;
import f0.C2317t;
import f0.C2318u;
import f0.M;
import f0.N;
import f0.W;
import f0.Y;
import f0.b0;
import f0.d0;
import f0.e0;
import f0.j0;
import f0.k0;
import f0.q0;
import f0.s0;
import g0.C2619b;
import j0.C2784a;
import j4.C2792a;
import j6.C2796a;
import j6.C2797b;
import java.lang.reflect.GenericDeclaration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import mb.C2973a;
import n9.C3012E;
import org.apache.poi.ss.formula.ptg.RefPtg;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;
import z9.C3766a;

/* JADX INFO: loaded from: classes.dex */
@JacocoForceIgnore
public final class h {
    public static boolean A(int i10, boolean z4) {
        if ((!z4 && !Q1.e.c().d() && !C3290b.Y()) || C3294f.t() || i10 == 161 || i10 == 166 || i10 == 183 || i10 == 190 || i10 == 176 || i10 == 179 || i10 == 209 || i10 == 172 || i10 == 184 || i10 == 186 || i10 == 182 || i10 == 185 || i10 == 213 || i10 == 204 || i10 == 205 || i10 == 219 || i10 == 220) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder("filterByConfig: isSupportVideoFrontMirror = ");
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        sb2.append(c3593b.e.d5());
        Log.d("ComponentUtil", sb2.toString(), new Object[0]);
        return !(i10 == 162 || i10 == 169) || c3593b.e.d5();
    }

    @JacocoIgnore(ignore = false, key = "isSupportMacroMode", type = 0)
    public static boolean A0(int i10) {
        if (s2.t(i10, Z.a.f().K(), Z.a.f().O())) {
            return ((Y) Z.a.i().v(Y.class)).isSwitchOn(i10);
        }
        return false;
    }

    public static int B() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        int[] iArrK = c3593b.k();
        c3593b.k();
        return iArrK[0];
    }

    public static boolean B0() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.n2()) {
            return (C3290b.S() || C3290b.L()) && C() == 1;
        }
        return false;
    }

    public static int C() {
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.n2()) {
            return 0;
        }
        if (!C3290b.S() && !C3290b.L()) {
            return 0;
        }
        e0.q qVarF = Z.a.f();
        qVarF.getClass();
        return qVarF.i("pref_open_more_mode_type", e0.q.E());
    }

    @JacocoIgnore(ignore = false, key = "isSupportedMovieSolid", type = 0)
    public static boolean C0() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.W4()) {
            return false;
        }
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        boolean z7 = true;
        if (iB == 162 || iB == 183 || iB == 190 || iB == 204 || iB == 227) {
            return true;
        }
        String strD = D(iB);
        if ("pref_cinemaster_mode_movie_solid_key".equals(strD)) {
            C0491 c0491 = c3593b.e;
            c0491.getClass();
            z7 = true ^ (c0491 instanceof C0479);
        }
        return Z.a.f().g(strD, z7);
    }

    public static String D(int i10) {
        return i10 == 180 ? "pref_camera_pro_mode_movie_solid_key" : i10 == 164 ? "pref_cinemaster_mode_movie_solid_key" : "pref_camera_movie_solid_key";
    }

    @JacocoIgnore(ignore = false, key = "isMtkAiShutterVersionOne", type = 2)
    public static boolean D0(C0996g c0996g) {
        if (!C3594c.f29863i || Z.a.f().O()) {
            return (c0996g == null || (c0996g.h() & 65536) == 0) ? false : true;
        }
        Log.d("ComponentUtil", "getAiShutterSupport not normal intent", new Object[0]);
        return false;
    }

    public static float E(int i10, int i11, boolean z4, boolean z7) {
        float[] fArrP = P(i10, z7);
        Objects.requireNonNull(fArrP, "Illegal zoom ratio: " + i11);
        int length = fArrP.length;
        if (i11 < 0) {
            Log.e("ComponentUtil", B2.e(length, i11, "The given index must be in range [0, ", ")   curIndex error : "), new Object[0]);
            i11 = 0;
        } else if (i11 >= length) {
            Log.e("ComponentUtil", B2.e(length, i11, "The given index must be in range [0, ", ")   curIndex error : "), new Object[0]);
            i11 = length - 1;
        }
        return z4 ? fArrP[(length - 1) - i11] : fArrP[i11];
    }

    @JacocoIgnore(ignore = false, key = "isMtkAiShutterVersionTwo", type = 2)
    public static boolean E0(C0996g c0996g) {
        if (!C3594c.f29863i || Z.a.f().O()) {
            return (c0996g == null || (c0996g.h() & 131072) == 0) ? false : true;
        }
        Log.d("ComponentUtil", "getAiShutterSupport not normal intent", new Object[0]);
        return false;
    }

    public static int F(int i10, float f10, boolean z4, boolean z7) {
        int iJ;
        float[] fArrP = P(i10, z7);
        if (fArrP == null) {
            return -1;
        }
        if (fArrP.length > 0 && f10 < fArrP[0]) {
            StringBuilder sb2 = new StringBuilder("zoom ratio less than zoom button: ");
            sb2.append(f10);
            sb2.append(", zoomRatios = ");
            Log.d("ComponentUtil", O.d(sb2, fArrP), new Object[0]);
            return 0;
        }
        k0 k0Var = (k0) Z.a.i().v(k0.class);
        if (k0Var.isSupportMode(i10) && Z.a.f().I() && (iJ = k0Var.j(f10, fArrP.length, z4)) != -1) {
            Log.d("ComponentUtil", C0644w3.i("getOpticalZoomRatioIndex(): switchButtonIndex = ", iJ), new Object[0]);
            return iJ;
        }
        for (int length = fArrP.length - 1; length >= 0; length--) {
            if (f10 >= fArrP[length]) {
                return z4 ? (fArrP.length - 1) - length : length;
            }
        }
        if (!C3594c.d) {
            StringBuilder sb3 = new StringBuilder("Illegal zoom ratio: ");
            sb3.append(f10);
            sb3.append(", zoomRatios = ");
            throw new IllegalArgumentException(O.d(sb3, fArrP));
        }
        StringBuilder sb4 = new StringBuilder("Illegal zoom ratio: ");
        sb4.append(f10);
        sb4.append(", zoomRatios = ");
        Log.d("ComponentUtil", O.d(sb4, fArrP), new Object[0]);
        return 0;
    }

    @JacocoIgnore(ignore = false, key = "supportNearRangeMode", type = 2)
    public static boolean F0(int i10) {
        if (i10 == 163) {
            return Z.a.f().g("pref_camera_near_range_key", true);
        }
        if (L.m(i10)) {
            return ((C1289b0) Z.a.a().v(C1289b0.class)).h();
        }
        return true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiLiveModule", type = 0)
    public static int G(int i10, int i11) {
        return j.a(i10, i11, ((d0.g) Z.a.g().v(d0.g.class)).getComponentValue(i11));
    }

    public static boolean G0(int i10) {
        return i10 == 183 || i10 == 190 || i10 == 180 || i10 == 164 || i10 == 227 || i10 == 162 || i10 == 203;
    }

    @JacocoForceIgnore
    public static float H(float f10, C0996g c0996g) {
        if (j.W(c0996g) && f10 == 1.0f) {
            return 1.0f;
        }
        return C2973a.a(f10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportPortraitRepair", type = 2)
    public static boolean H0() {
        e0.q qVarF = Z.a.f();
        return ((b0.O) Z.a.a().v(b0.O.class)).isSwitchOn(qVarF.B(qVarF.f21573r));
    }

    public static float I(int i10, int i11, C0996g c0996g) {
        return H(i10 / i11, c0996g);
    }

    @JacocoForceIgnore
    public static boolean I0(int i10) {
        if (i10 == 167) {
            return C0998h.X1(F3.f.T().P()) && C3593b.C0436b.f29857a.e.h4() && o.V(i10);
        }
        if (i10 != 180) {
            return false;
        }
        return C0998h.X1(F3.f.T().P()) && (o.V(i10) || Z.a.f().g("pref_camera_pro_video_waveform_graph", true));
    }

    public static float J(int i10) {
        String componentValue = l(i10).getComponentValue(i10);
        float f10 = Wb.g.f9889a;
        return Ch.j.h(1.0f, componentValue);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public static boolean J0(int i10) {
        if (i10 == 180 || i10 == 164) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.O2() && (o.T() || i10 == 164)) {
                return true;
            }
        }
        return false;
    }

    public static int K() {
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        Z.a.i();
        W0 w0A = Z.a.a();
        List<Integer> list = C1284B.e;
        return Ch.j.i(((d0) Z.a.i().v(d0.class)).f21809k ? 0 : P0.d.f6479w, ((c) w0A.v(C1284B.class)).getComponentValue(iB));
    }

    public static boolean K0() {
        e0.q qVarF = Z.a.f();
        return ((X) Z.a.a().v(X.class)).isSwitchOn(qVarF.B(qVarF.f21573r));
    }

    @Deprecated
    public static String L(String str, String str2) {
        return i0(str) ? Z.a.a().l(str, str2) : a1(str) ? Z.a.i().l(str, str2) : Z.a.f().l(str, str2);
    }

    public static boolean L0() {
        if (186 != L.f15593a) {
            C3012E c3012e = C3012E.f26691a;
            if (C3012E.f() && (Y0() || n0() || r0())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float[] M(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        Float[] fArr = c3593b.a1() ? new Float[]{Float.valueOf(1.0f), Float.valueOf(2.0f)} : new Float[]{Float.valueOf(1.0f)};
        Float[] fArrL = new Float[0];
        int i11 = 163;
        if (i10 == 167) {
            ArrayList arrayList = new ArrayList();
            if (c3593b.e.F4()) {
                arrayList.add(Float.valueOf(Wb.g.f()));
            }
            arrayList.add(Float.valueOf(1.0f));
            if (c3593b.a1() && F3.f.T().j() >= 0) {
                arrayList.add(Float.valueOf(Wb.g.d()));
            }
            c3593b.U0();
            fArrL = Wb.g.l(true, i10, true, (Float[]) arrayList.toArray(new Float[0]));
        } else if (i10 != 169) {
            if (i10 == 175) {
                fArr = new Float[]{Float.valueOf(1.0f), Float.valueOf(2.0f)};
            } else if (i10 != 180) {
                if (i10 != 183) {
                    if (i10 != 186) {
                        int i12 = 188;
                        if (i10 == 188) {
                            fArr = new Float[]{Float.valueOf(5.0f), Float.valueOf(60.0f)};
                        } else if (i10 != 190 && i10 != 204) {
                            i12 = 228;
                            if (i10 != 228) {
                                switch (i10) {
                                    case 161:
                                    case 162:
                                        break;
                                    case 163:
                                        if (j.X()) {
                                            fArr = new Float[]{Float.valueOf(1.0f), Float.valueOf(2.0f)};
                                            i11 = 175;
                                        }
                                        break;
                                    case 164:
                                        break;
                                    default:
                                        switch (i10) {
                                            case 171:
                                                i11 = 171;
                                                break;
                                            case 172:
                                                i11 = 172;
                                                break;
                                            case 173:
                                                fArr = new Float[]{Float.valueOf(0.6f), Float.valueOf(1.0f), Float.valueOf(2.0f)};
                                                break;
                                        }
                                        break;
                                }
                            }
                        }
                        i11 = i12;
                    }
                }
            }
            i11 = i10;
        } else {
            if (v.C(i10)) {
                return ((C2318u) Z.a.i().v(C2318u.class)).e;
            }
            fArrL = Wb.g.l(true, 162, true, new Float[0]);
        }
        if (fArrL.length == 0) {
            fArrL = Wb.g.l(true, i11, true, fArr);
        }
        if (v.Z()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (F3.f.T().f2680a.K()) {
                linkedHashSet.add(Float.valueOf(Wb.g.f9889a));
            }
            linkedHashSet.add(Float.valueOf(1.0f));
            if (C3290b.Y() && i10 == 171) {
                linkedHashSet.add(Float.valueOf(1.2f));
                linkedHashSet.add(Float.valueOf(1.5f));
            }
            if (!j.X()) {
                linkedHashSet.add(Float.valueOf(2.0f));
            }
            if (C3290b.Y() && i10 != 171) {
                if (F3.f.T().f2680a.y()) {
                    linkedHashSet.add(Float.valueOf(Wb.g.d()));
                }
                if (F3.f.T().f2680a.G()) {
                    linkedHashSet.add(Float.valueOf(Wb.g.e()));
                }
            }
            Object[] array = linkedHashSet.toArray();
            fArrL = new Float[linkedHashSet.size()];
            for (int i13 = 0; i13 < array.length; i13++) {
                fArrL[i13] = (Float) array[i13];
            }
        }
        float[] fArr2 = new float[fArrL.length];
        for (int i14 = 0; i14 < fArrL.length; i14++) {
            fArr2[i14] = fArrL[i14].floatValue();
        }
        return fArr2;
    }

    public static boolean M0() {
        if (Z.a.f().M() || !o.e0()) {
            return false;
        }
        return ((j0) Z.a.i().v(j0.class)).isSwitchOn(160);
    }

    public static float[] N(int i10, boolean z4) {
        float[] fArrM = M(i10);
        k0 k0Var = (k0) Z.a.i().v(k0.class);
        if (k0Var.n(i10) && Z.a.f().I()) {
            float fK = k0Var.k(o.k());
            int i11 = 0;
            while (true) {
                if (i11 >= fArrM.length) {
                    i11 = 0;
                    break;
                }
                if (fArrM[i11] == 1.0f) {
                    break;
                }
                i11++;
            }
            fArrM[i11] = fK;
        }
        if ((i10 == 162 || i10 == 180) && j.z(i10)) {
            List<Float> listC = Wb.g.c();
            if (listC.size() > 1) {
                List<Float> listI = i(listC);
                kotlin.jvm.internal.l.f(listI, "<this>");
                fArrM = Xe.u.q0(listI);
            }
        }
        if (i10 == 175 || j.X()) {
            C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
            if (c1293d0 != null && j.y()) {
                ArrayList arrayList = new ArrayList();
                if (c1293d0.t()) {
                    arrayList.add(Float.valueOf(Wb.g.e()));
                    List<Float> listI2 = i(arrayList);
                    kotlin.jvm.internal.l.f(listI2, "<this>");
                    fArrM = Xe.u.q0(listI2);
                } else if (c1293d0.s()) {
                    arrayList.add(Float.valueOf(Wb.g.d()));
                    List<Float> listI3 = i(arrayList);
                    kotlin.jvm.internal.l.f(listI3, "<this>");
                    fArrM = Xe.u.q0(listI3);
                }
            }
        } else {
            C3593b.C0436b.f29857a.z();
        }
        if ((!d(i10, false) && !c(i10, false)) || !z4) {
            Log.d("ComponentUtil", O.d(new StringBuilder("getSupportedBackZoomOuterValues(): supportedZoomRatios = "), fArrM), new Object[0]);
            return fArrM;
        }
        int length = fArrM.length - 1;
        float[] fArr = new float[length];
        System.arraycopy(fArrM, 1, fArr, 0, length);
        return fArr;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAFSaliencyCheck", type = 0)
    public static boolean N0(int i10) {
        boolean z4 = ((i10 == 167 || i10 == 180 || i10 == 164) && "wide".equals(j.f(i10))) || ((i10 == 163 || i10 == 162) && Z.a.f().I());
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return C3593b.f29848i && !v.x(i10) && z4;
    }

    public static float[] O(int i10) {
        if (i10 == 171 && P5.O.d(true, false)) {
            return ((b0) Z.a.i().v(b0.class)).m(true);
        }
        if (v.C(i10)) {
            return ((C2318u) Z.a.i().v(C2318u.class)).e;
        }
        if (!((e0) Z.a.i().v(e0.class)).g()) {
            return new float[]{1.0f};
        }
        float[] fArrK = v.k();
        return (fArrK == null || fArrK.length == 0) ? new float[]{1.0f, 2.0f} : fArrK;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiShutter", type = 2)
    public static boolean O0(C0996g c0996g) {
        if (!C3594c.f29863i || Z.a.f().O()) {
            return C0998h.q1(c0996g);
        }
        Log.d("ComponentUtil", "getAiShutterSupport not normal intent", new Object[0]);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        if (w7.C3593b.C0436b.f29857a.e.G4() != false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float[] P(int i10, boolean z4) {
        boolean z7 = true;
        boolean zK = Z.a.f().K();
        if (i10 == 171) {
            if (!P5.O.d(zK, o0())) {
                if (!v.d0()) {
                    boolean z10 = C3593b.f29847h;
                } else if (zK) {
                    boolean z11 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.e.getClass();
                }
            }
            if (!v.d0()) {
                boolean z12 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.G4()) {
                    boolean z13 = C3593b.f29847h;
                    SparseArray<Float[]> sparseArrayX0 = C3593b.C0436b.f29857a.e.X0();
                    if (sparseArrayX0 != null && sparseArrayX0.get(171) != null) {
                        Float[] fArr = sparseArrayX0.get(171);
                        float[] fArr2 = new float[fArr.length];
                        for (int i11 = 0; i11 < fArr.length; i11++) {
                            fArr2[i11] = fArr[i11].floatValue();
                        }
                        return fArr2;
                    }
                }
            }
            return ((b0) Z.a.i().v(b0.class)).m(zK);
        }
        if (zK) {
            return O(i10);
        }
        if (!z4 && k1()) {
            z7 = false;
        }
        return N(i10, z7);
    }

    @JacocoForceIgnore
    public static boolean P0(int i10, boolean z4) {
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (!C2792a.c() || !D.a.b() || (i10 != 180 && i10 != 164)) {
            return false;
        }
        c3593b.a0();
        boolean zB = j.B(i10);
        boolean zA = c3593b.e0() ? !C2792a.g() && !j.E(i10) && Z.a.f().O() && Z.a.f().g("pref_ai_audio_new", false) : o.A(i10);
        c3593b.a0();
        boolean z10 = c0(i10) || o.B(i10);
        if (z4) {
            C1292d c1292d = (C1292d) Z.a.a().v(C1292d.class);
            zA = c1292d.j(i10);
            c3593b.a0();
            z10 = (c1292d.f11263a == 3) || c1292d.d;
        }
        return (zA || zB || z10) ? false : true;
    }

    public static ArrayList Q(int i10, String str) {
        int i11;
        i11 = 3;
        str.getClass();
        switch (str) {
            case "tele":
                i11 = 4;
                break;
            case "wide":
                break;
            case "ultra":
                i11 = 2;
                break;
            case "Standalone":
                i11 = 5;
                break;
            default:
                i11 = 0;
                break;
        }
        float f10 = Wb.g.f9889a;
        boolean z4 = C3593b.f29847h;
        SparseArray<SparseArray<Float[]>> sparseArrayC1 = C3593b.C0436b.f29857a.e.c1();
        Float[] fArr = (sparseArrayC1 == null || !sparseArrayC1.contains(i10)) ? null : sparseArrayC1.get(i10).get(i11);
        if (fArr == null) {
            return null;
        }
        return new ArrayList(Arrays.asList(fArr));
    }

    @JacocoForceIgnore
    public static boolean Q0(int i10) {
        boolean zK = Z.a.f().K();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean z7 = c3593b.f(zK).length >= 2;
        SparseArray<Float[]> sparseArrayX0 = c3593b.e.X0();
        return !z7 && (sparseArrayX0 != null && sparseArrayX0.get(171) != null) && i10 == 171 && !zK;
    }

    public static ArrayList R(boolean z4, boolean z7, Float[] fArr) {
        Float[] fArrL = Wb.g.l(false, 163, true, fArr);
        if (z7) {
            fArrL = Wb.g.l(false, 162, true, fArrL);
        }
        if (z4) {
            fArrL = C3593b.C0436b.f29857a.e.O0();
        }
        return new ArrayList(Arrays.asList(fArrL));
    }

    public static boolean R0(int i10) {
        if (i10 != 171) {
            return false;
        }
        return !((b0) Z.a.i().v(b0.class)).n().isEmpty();
    }

    public static int S() {
        e0.q qVarF = Z.a.f();
        boolean z4 = C3593b.f29847h;
        String strL = qVarF.l("pref_video_encoder_key", C3593b.C0436b.f29857a.e.i7());
        e0.q qVarF2 = Z.a.f();
        int iB = qVarF2.B(qVarF2.f21573r);
        return ("h265".equals(strL) || j.f0(iB) || ((o.X(iB) || j.H()) && C0998h.i0(F3.f.T().P()) == 10)) ? 5 : 2;
    }

    public static boolean S0(int i10) {
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.a1() || !F3.f.T().M()) {
            return false;
        }
        if (i10 != 163 && i10 != 162 && i10 != 186 && i10 != 167 && i10 != 180 && i10 != 164 && i10 != 171) {
            return false;
        }
        if (i10 == 167 || i10 == 180 || i10 == 164) {
            return !(j.f(i10).equals("tele") || j.f(i10).equals("Standalone"));
        }
        if (i10 == 171) {
            q0 q0Var = (q0) Z.a.i().v(q0.class);
            return (q0Var != null ? q0Var.f21923o : false) || (Q0(i10) && R0(i10));
        }
        if (!b(i10)) {
            return true;
        }
        int i11 = F3.f.T().f2680a.f2662a;
        return (F3.f.Z(i11) || F3.f.e0(i11)) ? false : true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoFilterIntensity", type = 2)
    public static int T(int i10, int i11) {
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        if (v.W()) {
            i10 = Ch.j.i(0, String.valueOf(B.d(Integer.parseInt((J.j(iB) ? (C2317t) Z.a.a().v(C1306k.class) : (C2317t) Z.a.i().v(C2317t.class)).getComponentValue(iB)) >> 8, i10)));
        }
        return Integer.parseInt((C1285C.e.contains(Integer.valueOf(iB)) ? (N) ((C2784a.C0314a) Z.a.h()).b(i11).v(C1285C.class) : (N) Z.a.i().v(N.class)).g(iB, i10));
    }

    public static boolean T0(int i10) {
        if (i10 != 161) {
            if (i10 == 162) {
                if (Z.a.f().K()) {
                    if (Z.a.f().T()) {
                        return true;
                    }
                    boolean z4 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    c3593b.I();
                    if (Z.a.f().K()) {
                        c3593b.e.getClass();
                    }
                    return false;
                }
                C2291D c2291d = (C2291D) Z.a.i().v(C2291D.class);
                if (v.P(162) && c2291d.k(i10)) {
                    return Z.a.f().I() && j.V();
                }
                if (v.P(162)) {
                    return false;
                }
                C3593b.C0436b.f29857a.e.getClass();
                return true;
            }
            if (i10 != 164) {
                if (i10 == 169 || i10 == 172) {
                    return Z.a.f().I() && j.V();
                }
                if (i10 != 180 && i10 != 183 && i10 != 190 && i10 != 214) {
                    return false;
                }
            }
        }
        return Z.a.f().I();
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoMasterFilter", type = 2)
    public static int U() {
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        int i10 = Integer.parseInt((J.j(iB) ? (C2317t) Z.a.a().v(C1306k.class) : (C2317t) Z.a.i().v(C2317t.class)).getComponentValue(iB));
        if ((i10 >> 8) == 18) {
            return Ch.j.i(0, String.valueOf(i10 & 255));
        }
        return Ch.j.i(0, String.valueOf(Integer.parseInt((J.j(iB) ? (W) Z.a.a().v(J.class) : (W) Z.a.i().v(W.class)).getComponentValue(iB)) & 255));
    }

    public static boolean U0() {
        return 163 == L.f15593a && Z.a.f().O() && !C3290b.Z();
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoTag", type = 0)
    public static K3 V(int i10, boolean z4) {
        int i11 = 1;
        K3 k32 = new K3();
        Log.i("SettingUiState", "FucName videoTag  mode: " + i10 + " isFront:" + z4, new Object[0]);
        if (Z.a.f().M()) {
            k32.f92a = false;
            return k32;
        }
        if (x0(i10)) {
            k32.f92a = false;
            return k32;
        }
        if (i10 != 180 && i10 != 164 && i10 != 162 && i10 != 214 && i10 != 227) {
            k32.f92a = false;
            return k32;
        }
        boolean z7 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.M4()) {
            k32.f92a = false;
            return k32;
        }
        if (v0() || t0() || u0() || b1() || j.H()) {
            k32.b = true;
            return k32;
        }
        if (v.O(i10)) {
            k32.b = true;
            return k32;
        }
        String str = (String) Z.a.a().t(C1297f0.class).map(new C0669c0(i10, i11)).orElse("");
        boolean zEquals = "3001".equals(str);
        boolean zEquals2 = "3001,24".equals(str);
        boolean z10 = j.z(i10);
        if (zEquals || zEquals2 || z10) {
            k32.b = true;
        }
        return k32;
    }

    public static boolean V0() {
        return Z.a.f().O() && !C3290b.Z();
    }

    public static boolean W(int i10) {
        C0996g c0996gP;
        if (i10 == 163) {
            return ((C3594c.f29863i && !Z.a.f().O()) || (c0996gP = F3.f.T().P()) == null || (c0996gP.h() & 8) == 0) ? false : true;
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportZoomRing", type = 2)
    public static boolean W0(int i10) {
        if (L.m(i10)) {
            return C0998h.L2(F3.f.T().P());
        }
        if (i10 != 171) {
            return false;
        }
        boolean zP3 = C0998h.p3(((C2292E) Z.a.i().v(C2292E.class)).g());
        if (zP3) {
            return zP3;
        }
        boolean zK = Z.a.f().K();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        return c3593b.f(zK).length >= 2 || c3593b.e.G4();
    }

    /* JADX WARN: Removed duplicated region for block: B:425:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x08a7  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x08c7  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x099a  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x09b0  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x09b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void X(C1497p c1497p, C0996g c0996g, int i10) {
        String str;
        boolean z4;
        List<b.a> list;
        S5.b bVar;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        byte b;
        byte b4;
        String str12 = "key_beauty_leg_slim_ratio";
        String str13 = "pref_beauty_butt_slim_ratio";
        String str14 = "pref_beautify_solid_ratio_key";
        String str15 = "pref_beauty_body_slim_ratio";
        String str16 = "pref_beautify_makeup_male_switch";
        String str17 = "pref_beauty_whole_body_slim_ratio";
        String str18 = "pref_beautify_smile_ratio_key";
        if (c1497p == null || c0996g == null) {
            return;
        }
        String str19 = "pref_beautify_down_head_narrow";
        b0.N n5 = (b0.N) Z.a.a().v(b0.N.class);
        String str20 = "pref_beautify_nevus_wipe_switch";
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        c1497p.g();
        if (n5.g(i10) || d0Var.f21810k0) {
            Log.d("ComponentRunningShine", "mutexBeauty", new Object[0]);
            return;
        }
        S5.b bVar2 = d0Var.f21803h;
        String str21 = "pref_beautify_slim_nose_ratio_key";
        if (d0Var.f21824x) {
            str = "pref_beautify_neck_ratio_key";
            c1497p.f13712D = C0636v0.c(j.p(i10), X.b.f9958p);
            c1497p.f13713E = v("pref_beautify_makeups_level_key", bVar2);
        } else {
            str = "pref_beautify_neck_ratio_key";
        }
        if (d0Var.f21825y) {
            c1497p.f13712D = C0636v0.c(j.o(i10), X.b.f9960r);
            int iJ = j(i10, "sub_makeup", j.o(i10), bVar2);
            c1497p.f13713E = iJ;
            c1497p.f13714F = iJ;
        }
        if (d0Var.f21790Y) {
            c1497p.f13715G = C0636v0.c(v.b(i10), X.b.f9964v);
        }
        if (d0Var.f21788V) {
            String componentValue = ((P) Z.a.a().v(P.class)).getComponentValue(i10);
            c1497p.L = Integer.parseInt(componentValue);
            c1497p.f13714F = 0;
            if (d0Var.f21789W && TextUtils.equals(componentValue, SessionDescription.SUPPORTED_SDP_VERSION)) {
                c1497p.f13712D = 0;
                c1497p.f13713E = 0;
            }
        }
        Object obj = "pref_beautify_makeups_level_key";
        if (((i10 == 163 || i10 == 190 || i10 == 171 || i10 == 173) && Z.a.f().K()) ? C0998h.i2(F3.f.T().P()) : false) {
            c1497p.f13716H = Z.a.f().g("pref_beautify_makeup_male_switch", true) ? 1 : 0;
        } else {
            c1497p.f13716H = -1000;
        }
        if (d0Var.f21817p && !g1()) {
            Log.d("ComponentRunningShine", "video beauty off", new Object[0]);
            return;
        }
        if (!j.F(i10, !d0Var.f21806i0)) {
            S5.b bVar3 = d0Var.f21803h;
            if (bVar3 != null && bVar3.c()) {
                Log.d("ComponentRunningShine", "single smoothSlider beauty off", new Object[0]);
                return;
            }
        }
        if (!C0998h.R3(c0996g) || bVar2 == null) {
            int currentMode = d0Var.getCurrentMode();
            switch (c0996g.m()) {
                case 5:
                    if (d1("female")) {
                        c1497p.f13718J = 0;
                    }
                    if (d1("male")) {
                        c1497p.f13718J = 1;
                    }
                    break;
                case 6:
                    if (Z.a.f().K() && (currentMode == 163 || currentMode == 190)) {
                        c1497p.f13718J = 0;
                    }
                    break;
                case 7:
                    if (currentMode == 171 && Z.a.f().K()) {
                        c1497p.f13718J = 1;
                    }
                    if (Z.a.f().K() && (currentMode == 163 || currentMode == 190)) {
                        c1497p.f13718J = 1;
                    }
                    break;
                case 8:
                    if (d1("female") || (currentMode == 171 && Z.a.f().K())) {
                        c1497p.f13718J = 0;
                    }
                    if (d1("male")) {
                        c1497p.f13718J = 1;
                    }
                    break;
                case 9:
                    if (!d1("female")) {
                        c1497p.f13718J = Z.a.f().K() ? 1 : 2;
                    } else {
                        c1497p.f13718J = 0;
                    }
                    break;
            }
        } else {
            c1497p.f13718J = bVar2.b;
        }
        if (d0Var.f21818q && !j.O()) {
            Log.d("ComponentRunningShine", "photo beauty off", new Object[0]);
            return;
        }
        if (d0Var.f21812l0) {
            Log.d("ComponentRunningShine", "compareBeauty", new Object[0]);
            c1497p.f13719K = 1;
            return;
        }
        if (j.N()) {
            Log.d("ComponentRunningShine", "select none beauty", new Object[0]);
            return;
        }
        if (!C0998h.R3(c0996g) || bVar2 == null) {
            String str22 = str;
            Log.v("ComponentRunningShine", "initBeautyValues");
            int currentMode2 = d0Var.getCurrentMode();
            S5.b bVar4 = d0Var.f21803h;
            switch (c0996g.m()) {
                case 1:
                    if (d0Var.f21813m) {
                        c1497p.f13720a = t();
                    }
                    if (!"i:0".equals(c1497p.f13720a)) {
                        if (c0996g.m() == 1) {
                            if (d0Var.f21815n) {
                                c1497p.f13721c = v("pref_beautify_slim_face_ratio_key", bVar4);
                                c1497p.e = v("pref_beautify_enlarge_eye_ratio_key", bVar4);
                                c1497p.f13722f = v("pref_beautify_nose_ratio_key", bVar4);
                                c1497p.f13723g = v("pref_beautify_risorius_ratio_key", bVar4);
                                c1497p.f13724h = v("pref_beautify_lips_ratio_key", bVar4);
                                c1497p.f13725i = v("pref_beautify_chin_ratio_key", bVar4);
                                c1497p.f13726j = v(str22, bVar4);
                                c1497p.f13727k = v(str18, bVar4);
                                c1497p.f13728l = v(str21, bVar4);
                                c1497p.f13729m = v("pref_beautify_hairline_ratio_key", bVar4);
                            }
                            if (d0Var.f21821t) {
                                c1497p.f13738v = u("pref_beauty_head_slim_ratio");
                                c1497p.f13739w = u(str15);
                                c1497p.f13740x = u("pref_beauty_shoulder_slim_ratio");
                                c1497p.f13741y = u("key_beauty_leg_slim_ratio");
                                c1497p.f13742z = u(str17);
                                c1497p.f13709A = u(str13);
                            }
                            if (d0Var.f21822u) {
                                c1497p.f13721c = v("pref_beautify_slim_face_ratio_key", bVar4);
                                c1497p.e = v("pref_beautify_enlarge_eye_ratio_key", bVar4);
                            }
                            if (d0Var.f21823w) {
                                c1497p.f13721c = v("pref_beautify_slim_face_ratio_key", bVar4);
                                c1497p.e = v("pref_beautify_enlarge_eye_ratio_key", bVar4);
                                c1497p.d = v("pref_beautify_skin_smooth_ratio_key", bVar4);
                            }
                        } else if (d0Var.f21815n) {
                            c1497p.f13721c = u("pref_beautify_slim_face_ratio_key");
                            c1497p.e = u("pref_beautify_enlarge_eye_ratio_key");
                            c1497p.b = u("pref_beautify_skin_color_ratio_key");
                            c1497p.d = u("pref_beautify_skin_smooth_ratio_key");
                        }
                    }
                    break;
                case 2:
                    if (d0Var.f21813m) {
                        c1497p.f13720a = t();
                    }
                    if (!"i:0".equals(c1497p.f13720a)) {
                    }
                    break;
                case 3:
                default:
                    if (C0998h.m1(c0996g)) {
                        if (d0Var.f21811l) {
                            c1497p.d = v("pref_beautify_skin_smooth_ratio_key", bVar4);
                        }
                        if (d0Var.f21820s) {
                            c1497p.f13732p = u("pref_beautify_makeup_ratio_key");
                        }
                    }
                    if (c0996g.m() == 1) {
                    }
                    break;
                case 4:
                    if (d0Var.f21811l) {
                        c1497p.d = u("pref_beautify_skin_smooth_ratio_key");
                    }
                    if (d0Var.f21820s) {
                        c1497p.f13732p = u("pref_beautify_makeup_ratio_key");
                    }
                    if (c0996g.m() == 1) {
                    }
                    break;
                case 5:
                    if (d0Var.f21811l) {
                        c1497p.d = u("pref_beautify_skin_smooth_ratio_key");
                    }
                    if (d1("female")) {
                        c1497p.f13731o = u("pref_beautify_whiten_ratio_key");
                        c1497p.f13732p = u("pref_beautify_makeup_ratio_key");
                        c1497p.f13730n = u(str14);
                    }
                    if (d1("male")) {
                        c1497p.f13730n = u(str14);
                    }
                    if (c0996g.m() == 1) {
                    }
                    break;
                case 6:
                    if (d0Var.f21811l) {
                        c1497p.d = u("pref_beautify_skin_smooth_ratio_key");
                    }
                    if (Z.a.f().K() && (currentMode2 == 163 || currentMode2 == 190)) {
                        c1497p.f13731o = u("pref_beautify_whiten_ratio_key");
                        c1497p.f13732p = u("pref_beautify_makeup_ratio_key");
                        c1497p.f13730n = u(str14);
                    }
                    if (c0996g.m() == 1) {
                    }
                    break;
                case 7:
                    if (d0Var.f21811l) {
                        c1497p.d = v("pref_beautify_skin_smooth_ratio_key", bVar4);
                    }
                    if ((currentMode2 == 163 || currentMode2 == 190) && Z.a.f().K()) {
                        c1497p.f13731o = u("pref_beautify_whiten_ratio_key");
                        c1497p.f13732p = u("pref_beautify_makeup_ratio_key");
                        c1497p.f13730n = u(str14);
                        c1497p.f13737u = u("pref_beautify_jaw");
                        c1497p.f13735s = u("pref_beautify_temple");
                        c1497p.f13733q = u(str19);
                        c1497p.f13736t = u("pref_beautify_cheekbone");
                        c1497p.f13734r = u("pref_beautify_nose_tip");
                    }
                    Y(bVar4, c1497p, d0Var);
                    Z(bVar4, c1497p, d0Var);
                    if (c0996g.m() == 1) {
                    }
                    break;
                case 8:
                    if (d0Var.f21811l) {
                        c1497p.d = v("pref_beautify_skin_smooth_ratio_key", bVar4);
                    }
                    if ((currentMode2 == 163 || currentMode2 == 190) && Z.a.f().K()) {
                        c1497p.f13731o = v("pref_beautify_whiten_ratio_key", bVar4);
                        c1497p.f13732p = v("pref_beautify_makeup_ratio_key", bVar4);
                        c1497p.f13730n = v(str14, bVar4);
                        c1497p.f13737u = v("pref_beautify_jaw", bVar4);
                        c1497p.f13735s = v("pref_beautify_temple", bVar4);
                        c1497p.f13733q = v(str19, bVar4);
                        c1497p.f13736t = v("pref_beautify_cheekbone", bVar4);
                        c1497p.f13734r = v("pref_beautify_nose_tip", bVar4);
                        c1497p.f13710B = v("pref_beautify_hair_puffy_key", bVar4);
                    }
                    Y(bVar4, c1497p, d0Var);
                    Z(bVar4, c1497p, d0Var);
                    if (c0996g.m() == 1) {
                    }
                    break;
                case 9:
                    if (d0Var.f21811l) {
                        c1497p.d = u("pref_beautify_skin_smooth_ratio_key");
                    }
                    if (d0Var.f21820s) {
                        c1497p.f13732p = u("pref_beautify_makeup_ratio_key");
                    }
                    if (c0996g.m() == 1) {
                    }
                    break;
            }
        } else {
            Log.v("ComponentRunningShine", "initBeautyValuesByJson ");
            List<b.a> list2 = bVar2.f8391c;
            if (list2 != null) {
                int i11 = 0;
                while (i11 < list2.size()) {
                    String strA = C0636v0.a(list2.get(i11).f8392a);
                    if (!TextUtils.equals(strA, "NONE")) {
                        int iV = v(strA, bVar2);
                        byte b10 = -1;
                        switch (strA.hashCode()) {
                            case -1735290593:
                                list = list2;
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                if (strA.equals(str9)) {
                                    b10 = 0;
                                }
                                break;
                            case -1712291241:
                                list = list2;
                                bVar = bVar2;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                if (!strA.equals("sub_filter")) {
                                    str9 = str15;
                                } else {
                                    str9 = str15;
                                    b10 = 1;
                                }
                                break;
                            case -1592598477:
                                list = list2;
                                bVar = bVar2;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                if (strA.equals(str8)) {
                                    b10 = 2;
                                }
                                str9 = str15;
                                break;
                            case -1584074159:
                                list = list2;
                                bVar = bVar2;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                if (strA.equals("pref_beautify_jelly_lips_ratio_key")) {
                                    str8 = str14;
                                    str9 = str15;
                                    b10 = 3;
                                }
                                str8 = str14;
                                str9 = str15;
                                break;
                            case -1518569458:
                                list = list2;
                                bVar = bVar2;
                                str2 = str18;
                                str10 = str21;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                String str23 = str13;
                                if (!strA.equals(str23)) {
                                    str13 = str23;
                                    str21 = str10;
                                    str8 = str14;
                                    str9 = str15;
                                } else {
                                    str21 = str10;
                                    b10 = 4;
                                    str9 = str15;
                                    str13 = str23;
                                    str8 = str14;
                                }
                                break;
                            case -1262324777:
                                list = list2;
                                bVar = bVar2;
                                str2 = str18;
                                str10 = str21;
                                str3 = str;
                                str4 = str16;
                                str6 = str19;
                                str7 = str12;
                                String str24 = str17;
                                if (!strA.equals(str24)) {
                                    str5 = str24;
                                    str21 = str10;
                                    str8 = str14;
                                    str9 = str15;
                                } else {
                                    str5 = str24;
                                    str21 = str10;
                                    str8 = str14;
                                    str9 = str15;
                                    b10 = 5;
                                }
                                break;
                            case -1110975408:
                                list = list2;
                                bVar = bVar2;
                                str2 = str18;
                                str11 = str21;
                                str3 = str;
                                str4 = str16;
                                str6 = str19;
                                if (strA.equals(str2)) {
                                    str7 = str12;
                                    str21 = str11;
                                    str8 = str14;
                                    str9 = str15;
                                    b10 = 6;
                                } else {
                                    str7 = str12;
                                    str21 = str11;
                                    str8 = str14;
                                    str9 = str15;
                                }
                                str5 = str17;
                                break;
                            case -1006315935:
                                list = list2;
                                bVar = bVar2;
                                String str25 = str21;
                                str3 = str;
                                str4 = str16;
                                str6 = str19;
                                if (!strA.equals(str6)) {
                                    str7 = str12;
                                    str21 = str25;
                                    str8 = str14;
                                    str9 = str15;
                                    str2 = str18;
                                    str5 = str17;
                                } else {
                                    str21 = str25;
                                    str9 = str15;
                                    str2 = str18;
                                    b10 = 7;
                                    str7 = str12;
                                    str8 = str14;
                                    str5 = str17;
                                }
                                break;
                            case -982729206:
                                list = list2;
                                bVar = bVar2;
                                String str26 = str21;
                                str3 = str;
                                str4 = str16;
                                if (strA.equals("pref_ambient_lighting_type")) {
                                    str21 = str26;
                                    b10 = 8;
                                } else {
                                    str21 = str26;
                                }
                                str9 = str15;
                                str2 = str18;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                str5 = str17;
                                break;
                            case -971944186:
                                list = list2;
                                bVar = bVar2;
                                String str27 = str21;
                                str3 = str;
                                str4 = str16;
                                String str28 = str20;
                                if (!strA.equals(str28)) {
                                    str21 = str27;
                                    str20 = str28;
                                    str9 = str15;
                                    str2 = str18;
                                    str6 = str19;
                                    str7 = str12;
                                    str8 = str14;
                                    str5 = str17;
                                } else {
                                    str21 = str27;
                                    str9 = str15;
                                    str2 = str18;
                                    b10 = 9;
                                    str20 = str28;
                                    str5 = str17;
                                    str6 = str19;
                                    str7 = str12;
                                    str8 = str14;
                                }
                                break;
                            case -897176419:
                                list = list2;
                                bVar = bVar2;
                                str11 = str21;
                                str3 = str;
                                if (!strA.equals(str11)) {
                                    str21 = str11;
                                    str4 = str16;
                                    str9 = str15;
                                    str2 = str18;
                                    str6 = str19;
                                    str7 = str12;
                                    str8 = str14;
                                    str5 = str17;
                                } else {
                                    str4 = str16;
                                    str2 = str18;
                                    str6 = str19;
                                    b10 = 10;
                                    str7 = str12;
                                    str21 = str11;
                                    str8 = str14;
                                    str9 = str15;
                                    str5 = str17;
                                }
                                break;
                            case -850350261:
                                list = list2;
                                bVar = bVar2;
                                str3 = str;
                                Object obj2 = obj;
                                if (!strA.equals(obj2)) {
                                    obj = obj2;
                                    str4 = str16;
                                    str9 = str15;
                                    str2 = str18;
                                    str6 = str19;
                                    str7 = str12;
                                    str8 = str14;
                                    str5 = str17;
                                } else {
                                    b = 11;
                                    obj = obj2;
                                    str9 = str15;
                                    str2 = str18;
                                    b10 = b;
                                    str4 = str16;
                                    str5 = str17;
                                    str6 = str19;
                                    str7 = str12;
                                    str8 = str14;
                                }
                                break;
                            case -536391340:
                                list = list2;
                                str3 = str;
                                if (strA.equals(str16)) {
                                    b = 12;
                                    bVar = bVar2;
                                    str9 = str15;
                                    str2 = str18;
                                    b10 = b;
                                    str4 = str16;
                                    str5 = str17;
                                    str6 = str19;
                                    str7 = str12;
                                    str8 = str14;
                                }
                                bVar = bVar2;
                                str4 = str16;
                                str9 = str15;
                                str2 = str18;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                str5 = str17;
                                break;
                            case -335791057:
                                list = list2;
                                str3 = str;
                                if (strA.equals(str3)) {
                                    b = 13;
                                    bVar = bVar2;
                                    str9 = str15;
                                    str2 = str18;
                                    b10 = b;
                                    str4 = str16;
                                    str5 = str17;
                                    str6 = str19;
                                    str7 = str12;
                                    str8 = str14;
                                }
                                bVar = bVar2;
                                str4 = str16;
                                str9 = str15;
                                str2 = str18;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                str5 = str17;
                                break;
                            case -310919472:
                                list = list2;
                                if (strA.equals("pref_beautify_lips_ratio_key")) {
                                    b4 = 14;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case -297211226:
                                list = list2;
                                if (strA.equals("pref_beautify_cheekbone")) {
                                    b4 = 15;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case -271212966:
                                list = list2;
                                if (strA.equals("pref_beautify_chin_ratio_key")) {
                                    b4 = 16;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case -146567779:
                                list = list2;
                                if (strA.equals(str12)) {
                                    b4 = 17;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case -142704338:
                                list = list2;
                                if (strA.equals("pref_beautify_tooth_white_key")) {
                                    b4 = 18;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case -50850767:
                                list = list2;
                                if (strA.equals("pref_beautify_temple")) {
                                    b4 = 19;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case -39674120:
                                list = list2;
                                if (strA.equals("pref_beautify_risorius_ratio_key")) {
                                    b4 = 20;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 2372003:
                                list = list2;
                                if (strA.equals("MODE")) {
                                    b4 = 21;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 436976658:
                                list = list2;
                                if (strA.equals("pref_beautify_portrait_star")) {
                                    b4 = 22;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 731247797:
                                list = list2;
                                if (strA.equals("pref_beautify_whiten_ratio_key")) {
                                    b4 = 23;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 780524732:
                                list = list2;
                                if (strA.equals("pref_beautify_jaw")) {
                                    b4 = 24;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 856552187:
                                list = list2;
                                if (strA.equals("pref_beautify_hair_puffy_key")) {
                                    b4 = 25;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 874014419:
                                list = list2;
                                if (strA.equals("pref_beautify_makeups_type_key")) {
                                    b4 = Ascii.SUB;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 894643879:
                                list = list2;
                                if (strA.equals("pref_beautify_slim_face_ratio_key")) {
                                    b4 = Ascii.ESC;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 917154040:
                                list = list2;
                                if (strA.equals("pref_beautify_skin_smooth_ratio_key")) {
                                    b4 = Ascii.FS;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 987275939:
                                list = list2;
                                if (strA.equals("pref_beautify_nose_ratio_key")) {
                                    b4 = 29;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 1048736236:
                                list = list2;
                                if (strA.equals("pref_beautify_enlarge_eye_ratio_key")) {
                                    b4 = 30;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 1057690737:
                                list = list2;
                                if (strA.equals("pref_beautify_skin_color_ratio_key")) {
                                    b4 = 31;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 1251441939:
                                list = list2;
                                if (strA.equals("pref_beautify_nose_tip")) {
                                    b4 = 32;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 1427427765:
                                list = list2;
                                if (strA.equals("pref_beautify_blusher_ratio_key")) {
                                    b4 = 33;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 1440042841:
                                list = list2;
                                if (strA.equals("pref_beautify_makeup_ratio_key")) {
                                    b4 = 34;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 1644342645:
                                list = list2;
                                if (strA.equals("pref_beautify_pupil_line_ratio_key")) {
                                    b4 = 35;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 1659922406:
                                list = list2;
                                if (strA.equals("pref_beautify_hairline_ratio_key")) {
                                    b4 = RefPtg.sid;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 1668466885:
                                list = list2;
                                if (strA.equals("COMPARE")) {
                                    b4 = 37;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 1709402593:
                                list = list2;
                                if (strA.equals("pref_beauty_shoulder_slim_ratio")) {
                                    b4 = 38;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            case 1945143841:
                                list = list2;
                                if (strA.equals("pref_beauty_head_slim_ratio")) {
                                    b4 = 39;
                                    b10 = b4;
                                }
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                            default:
                                list = list2;
                                bVar = bVar2;
                                str9 = str15;
                                str2 = str18;
                                str3 = str;
                                str4 = str16;
                                str5 = str17;
                                str6 = str19;
                                str7 = str12;
                                str8 = str14;
                                break;
                        }
                        switch (b10) {
                            case 0:
                                str15 = str9;
                                c1497p.f13739w = iV;
                                break;
                            case 1:
                                str15 = str9;
                                c1497p.f13714F = iV;
                                break;
                            case 2:
                                str15 = str9;
                                c1497p.f13730n = iV;
                                break;
                            case 3:
                            case 33:
                            case 34:
                            case 35:
                                str15 = str9;
                                c1497p.f13732p = iV;
                                break;
                            case 4:
                                str15 = str9;
                                c1497p.f13709A = iV;
                                break;
                            case 5:
                                str15 = str9;
                                c1497p.f13742z = iV;
                                break;
                            case 6:
                                str15 = str9;
                                c1497p.f13727k = iV;
                                break;
                            case 7:
                                str15 = str9;
                                c1497p.f13733q = iV;
                                break;
                            case 8:
                                str15 = str9;
                                c1497p.f13715G = iV;
                                break;
                            case 9:
                                str15 = str9;
                                c1497p.f13717I = iV;
                                break;
                            case 10:
                                str15 = str9;
                                c1497p.f13728l = iV;
                                break;
                            case 11:
                                str15 = str9;
                                c1497p.f13713E = iV;
                                break;
                            case 12:
                                str15 = str9;
                                c1497p.f13716H = iV;
                                break;
                            case 13:
                                str15 = str9;
                                c1497p.f13726j = iV;
                                break;
                            case 14:
                                str15 = str9;
                                c1497p.f13724h = iV;
                                break;
                            case 15:
                                str15 = str9;
                                c1497p.f13736t = iV;
                                break;
                            case 16:
                                str15 = str9;
                                c1497p.f13725i = iV;
                                break;
                            case 17:
                                str15 = str9;
                                c1497p.f13741y = iV;
                                break;
                            case 18:
                                str15 = str9;
                                c1497p.f13711C = iV;
                                break;
                            case 19:
                                str15 = str9;
                                c1497p.f13735s = iV;
                                break;
                            case 20:
                                str15 = str9;
                                c1497p.f13723g = iV;
                                break;
                            case 21:
                                str15 = str9;
                                c1497p.f13718J = iV;
                                break;
                            case 22:
                                str15 = str9;
                                c1497p.L = iV;
                                break;
                            case 23:
                                str15 = str9;
                                c1497p.f13731o = iV;
                                break;
                            case 24:
                                str15 = str9;
                                c1497p.f13737u = iV;
                                break;
                            case 25:
                                str15 = str9;
                                c1497p.f13710B = iV;
                                break;
                            case 26:
                                str15 = str9;
                                c1497p.f13712D = iV;
                                break;
                            case 27:
                                str15 = str9;
                                c1497p.f13721c = iV;
                                break;
                            case 28:
                                str15 = str9;
                                c1497p.d = iV;
                                break;
                            case 29:
                                str15 = str9;
                                c1497p.f13722f = iV;
                                break;
                            case 30:
                                str15 = str9;
                                c1497p.e = iV;
                                break;
                            case 31:
                                str15 = str9;
                                c1497p.b = iV;
                                break;
                            case 32:
                                str15 = str9;
                                c1497p.f13734r = iV;
                                break;
                            case 36:
                                str15 = str9;
                                c1497p.f13729m = iV;
                                break;
                            case 37:
                                str15 = str9;
                                c1497p.f13719K = iV;
                                break;
                            case 38:
                                str15 = str9;
                                c1497p.f13740x = iV;
                                break;
                            case 39:
                                str15 = str9;
                                c1497p.f13738v = iV;
                                break;
                            default:
                                str15 = str9;
                                Log.w("BeautyValues", "setValueByType invalid beautyType:".concat(strA), new Object[0]);
                                break;
                        }
                    } else {
                        list = list2;
                        bVar = bVar2;
                        str2 = str18;
                        str3 = str;
                        str4 = str16;
                        str5 = str17;
                        str6 = str19;
                        str7 = str12;
                        str8 = str14;
                    }
                    i11++;
                    str14 = str8;
                    str17 = str5;
                    str12 = str7;
                    bVar2 = bVar;
                    str18 = str2;
                    str19 = str6;
                    str16 = str4;
                    str = str3;
                    list2 = list;
                }
            }
        }
        boolean zK = Z.a.f().K();
        C0996g c0996gP = F3.f.T().P();
        if (C0998h.n2(c0996gP)) {
            if (i10 == 163 || i10 == 171) {
                if (zK) {
                    zK = true;
                } else if (c0996gP == null) {
                    z4 = false;
                    zK = !z4;
                } else {
                    if (c0996gP.k() == 3) {
                        z4 = true;
                    }
                    zK = !z4;
                }
            } else if (i10 != 173) {
                if (i10 != 190) {
                    if (i10 != 205) {
                    }
                }
            }
            if (zK) {
                c1497p.f13717I = Z.a.f().g(str20, false) ? 1 : 0;
            }
            if (d0Var.f21825y || "pref_beautify_makeups_none".equals(j.o(i10))) {
            }
            c1497p.f13731o = 0;
            c1497p.f13730n = 0;
            c1497p.f13732p = 0;
            return;
        }
        zK = false;
        if (zK) {
        }
        if (d0Var.f21825y) {
        }
    }

    public static boolean X0(int i10, C0996g c0996g) {
        int i11 = F3.f.T().f2680a.f2662a;
        j0 j0Var = (j0) Z.a.i().v(j0.class);
        boolean z4 = j0Var != null && j0Var.f21890a && M0();
        if ((i10 == 163 && ((U) Z.a.a().v(U.class)).k() && !C0998h.v3(c0996g)) || Z.a.f().K()) {
            return false;
        }
        if ((F3.f.f0(i11) && !C0998h.C0(c0996g)) || F3.f.d0(i11) || A0(i10) || v.x(i10) || j.X() || z4) {
            return false;
        }
        return (C3594c.f29863i && w0() && !C3593b.C0436b.f29857a.e.b()) ? false : true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportPortraitBeautyItem", type = 2)
    public static void Y(S5.b bVar, C1497p c1497p, d0 d0Var) {
        if (d0Var.f21816o) {
            c1497p.f13731o = v("pref_beautify_whiten_ratio_key", bVar);
            c1497p.f13730n = v("pref_beautify_solid_ratio_key", bVar);
            c1497p.f13737u = v("pref_beautify_jaw", bVar);
            c1497p.f13735s = v("pref_beautify_temple", bVar);
            c1497p.f13733q = v("pref_beautify_down_head_narrow", bVar);
            c1497p.f13736t = v("pref_beautify_cheekbone", bVar);
            c1497p.f13734r = v("pref_beautify_nose_tip", bVar);
        }
        if (C0998h.R3(d0Var.f21801g)) {
            c1497p.f13710B = v("pref_beautify_hair_puffy_key", bVar);
        }
    }

    public static boolean Y0() {
        if (m.p() || !Z.a.f().l("pref_camera_watermark_type_key", "").equals("watermark_regular")) {
            return false;
        }
        C3012E c3012e = C3012E.f26691a;
        if (C3012E.f()) {
            return Z.a.f().g("pref_time_watermark_key", true);
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBeautyItem", type = 0)
    public static void Z(S5.b bVar, C1497p c1497p, d0 d0Var) {
        if (d0Var.f21817p) {
            if (!g1()) {
                c1497p.d = 0;
                return;
            }
            c1497p.f13730n = X.b.f9951i;
            c1497p.f13732p = X.b.f9952j;
            c1497p.f13716H = 1;
            c1497p.f13721c = v("pref_beautify_slim_face_ratio_key", bVar);
            c1497p.f13733q = v("pref_beautify_down_head_narrow", bVar);
            c1497p.e = v("pref_beautify_enlarge_eye_ratio_key", bVar);
            c1497p.f13722f = v("pref_beautify_nose_ratio_key", bVar);
            c1497p.f13729m = v("pref_beautify_hairline_ratio_key", bVar);
        }
    }

    public static boolean Z0() {
        return (!Z.a.f().f21564i.g() || v.e0() || v0() || t0() || u0() || b1()) ? false : true;
    }

    public static List<String> a(String str) {
        return Arrays.asList(C0636v0.f(184, str), C0636v0.f(203, str), str.concat("female"), C0636v0.f(163, str), C0636v0.f(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, str), C0636v0.f(171, str), C0636v0.f(161, str), C0636v0.f(183, str), C0636v0.f(162, str), C0636v0.f(173, str), C0636v0.f(219, str), str);
    }

    public static void a0(@NonNull List<Float> list, int i10, float f10, float f11, @NonNull List<Float> list2) {
        String strF = j.f(i10);
        ArrayList arrayListQ = Q(i10, strF);
        if (arrayListQ != null && !arrayListQ.isEmpty()) {
            list.addAll(arrayListQ);
            return;
        }
        if (L.m(i10)) {
            list.add(Float.valueOf(f10));
            list.add(Float.valueOf(1.5f));
            list.add(Float.valueOf(f11));
            return;
        }
        if ("ultra".equals(strF)) {
            list.add(Float.valueOf(f10));
            list.add(Float.valueOf(1.0f));
            if (f11 > 1.0f) {
                list.add(Float.valueOf(f11));
            }
        } else if ("wide".equals(strF)) {
            if (i10 != 167) {
                list.add(Float.valueOf(f10));
                list.add(Float.valueOf(2.0f));
                list.add(Float.valueOf(3.0f));
                if (!list.contains(Float.valueOf(f11))) {
                    list.add(Float.valueOf(f11));
                }
            } else if (j.X()) {
                list.add(Float.valueOf(f10));
                if (f11 > 2.0f && f11 <= 3.0f) {
                    list.add(Float.valueOf(2.0f));
                } else if (f11 > 3.0f && f11 <= 5.0f) {
                    list.add(Float.valueOf(2.0f));
                    list.add(Float.valueOf(3.0f));
                } else if (f11 > 5.0f) {
                    list.add(Float.valueOf(2.0f));
                    list.add(Float.valueOf(3.0f));
                    list.add(Float.valueOf(5.0f));
                }
                list.add(Float.valueOf(f11));
            } else {
                list.add(Float.valueOf(f10));
                list.add(Float.valueOf(2.0f));
                list.add(Float.valueOf(3.0f));
                list.add(Float.valueOf(5.0f));
                list.add(Float.valueOf(f11));
            }
        } else if ("tele".equals(strF)) {
            if (i10 == 167) {
                list.add(Float.valueOf(f10));
                if (f10 < 3.0f) {
                    list.add(Float.valueOf(3.0f));
                }
                list.add(Float.valueOf(5.0f));
                list.add(Float.valueOf(10.0f));
                if (f11 > 10.0f) {
                    list.add(Float.valueOf(f11));
                }
            } else {
                list.add(Float.valueOf(f10));
                if (f11 > 6.0f) {
                    list.add(Float.valueOf(6.0f));
                }
                list.add(Float.valueOf(f11));
            }
        } else if (!"Standalone".equals(strF)) {
            if (!"macro".equals(strF)) {
                throw new IllegalStateException("initZoomIndex(): Unknown camera lens type: ".concat(strF));
            }
            list.add(Float.valueOf(f10));
            list.add(Float.valueOf(f11));
        } else if (i10 == 167) {
            list.add(Float.valueOf(f10));
            list.add(Float.valueOf(10.0f));
            list.add(Float.valueOf(30.0f));
            if (f11 > 30.0f) {
                list.add(Float.valueOf(f11));
            }
        } else {
            list.add(Float.valueOf(f10));
            list.add(Float.valueOf(10.0f));
            if (f11 > 10.0f) {
                list.add(Float.valueOf(f11));
            }
        }
        for (Float f12 : list2) {
            int i11 = 0;
            while (true) {
                if (i11 >= list.size()) {
                    break;
                }
                if (!list.contains(f12) && f12.floatValue() < list.get(i11).floatValue()) {
                    list.add(i11, f12);
                    break;
                }
                i11++;
            }
        }
    }

    public static boolean a1(String str) {
        return str.equals("pref_delay_capture_mode") || str.equals("pref_camera_shader_coloreffect_key") || str.equals("pref_camera_tilt_shift_key") || str.equals("pref_camera_tilt_shift_mode") || str.equals("pref_video_speed_fast_key") || str.equals("pref_camera_portrait_mode_key") || str.equals("pref_camera_manual_mode_key") || str.equals("pref_camera_square_mode_key") || str.equals("pref_new_video_time_lapse_frame_interval_key");
    }

    public static boolean b(int i10) {
        if (j.V()) {
            C0996g c0996gP = F3.f.T().P();
            if (!u1(i10, ((C1297f0) Z.a.a().v(C1297f0.class)).getPreferComponentValue(i10)) || A0(i10) || v.F(i10)) {
                return true;
            }
            if (i10 == 162) {
                if ((c0996gP == null ? false : j.f0(i10)) && P5.O.b() == 0) {
                    return true;
                }
            }
            if (i10 == 214 || (i10 == 162 && v.T())) {
                return true;
            }
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean b0() {
        if (Z.a.f().O()) {
            e0.q qVarF = Z.a.f();
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (qVarF.g("pref_ai_audio_3d", C3593b.d0())) {
                return true;
            }
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isTrueColourVideoSupported", type = 0)
    public static boolean b1() {
        if (Z.a.f().M()) {
            return false;
        }
        return ((C1411c) Z.a.a().v(C1411c.class)).j();
    }

    @JacocoIgnore(ignore = false, key = "supportVideoSAT", type = 0)
    public static boolean c(int i10, boolean z4) {
        if (i10 != 162 || !Z.a.f().O()) {
            return false;
        }
        boolean z7 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.M1() || F3.f.T().d() == -1 || F3.f.T().o() == -1 || ((Boolean) P5.O.f6814i.d()).booleanValue()) {
            return false;
        }
        return j.w(i10) || z4;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean c0(int i10) {
        if ((C0998h.h0(F3.f.T().P()) & 64) != 0 && TextUtils.equals(((C1297f0) Z.a.a().v(C1297f0.class)).getComponentValue(i10), "8,60")) {
            return false;
        }
        C3593b.C0436b.f29857a.a0();
        if (j.E(i10) || C2792a.g() || i10 == 227 || v.A()) {
            return false;
        }
        return b0();
    }

    public static boolean c1(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.u()) {
            return false;
        }
        C1295e0 c1295e0 = (C1295e0) Z.a.a().v(C1295e0.class);
        if (c1295e0.isEmpty()) {
            return false;
        }
        return c.VALUE_ON.equals(c1295e0.getComponentValue(i10));
    }

    @JacocoIgnore(ignore = false, key = "supportVideoSAT", type = 0)
    public static boolean d(int i10, boolean z4) {
        if (i10 != 162 || !Z.a.f().O()) {
            return false;
        }
        boolean z7 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.M1() || F3.f.T().d() == -1 || F3.f.T().o() == -1 || ((Boolean) P5.O.f6813h.d()).booleanValue()) {
            return false;
        }
        return j.e0(i10) || z4;
    }

    public static boolean d0() {
        return !L.n() && Z.a.f().g("pref_camera_ae_af_lock_support_key", true);
    }

    @JacocoIgnore(ignore = false, key = "isSupportBeautyMode", type = 0)
    public static boolean d1(String str) {
        return j.e().equals(str) && ((d0) Z.a.i().v(d0.class)).f21791Z;
    }

    public static CamcorderProfile e(int i10, int i11) {
        if (((U) Z.a.a().v(U.class)).l()) {
            return CamcorderProfile.get(9, i11);
        }
        if (i11 == 3001 && C2796a.b()) {
            i11 = 13;
        }
        if (i11 == 7) {
            i11 = 1010;
        }
        return CamcorderProfile.get(i10, i11);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiShutter", type = 2)
    public static boolean e0(int i10) {
        if (!o.F(i10)) {
            return false;
        }
        F f10 = (F) Z.a.a().v(F.class);
        if (!f10.isEmpty() && (("on".equals(f10.getComponentValue(i10)) || "normal".equals(f10.getComponentValue(i10))) && !k0(i10))) {
            return false;
        }
        if (f(false) == 0) {
            C0996g c0996gP = F3.f.T().P();
            if (D0(c0996gP) || E0(c0996gP)) {
                float fJ = J(i10);
                Log.d("ComponentUtil", "zoom: " + fJ + "; run mtk aishutter 1.0", new Object[0]);
                if (fJ != 1.0f) {
                    return false;
                }
            }
        }
        return Z.a.f().g("pref_camera_ai_shutter_key", false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehAdjustPro", type = 2)
    public static boolean e1() {
        return Z.a.i().g("pref_video_bokeh_pro_switch".concat(Z.a.f().K() ? "front" : "back"), false);
    }

    public static byte f(boolean z4) {
        Object objA;
        C0996g c0996gP = F3.f.T().P();
        byte bH = 0;
        if (c0996gP != null) {
            bH = (byte) ((((!C3594c.f29863i || Z.a.f().O()) ? c0996gP.h() : 0) & 6144) >> 11);
        }
        if (bH == 0) {
            if (z4) {
                return (byte) 1;
            }
            return bH;
        }
        if (!z4) {
            return !D9.a.a() ? (byte) 1 : (byte) 0;
        }
        Object obj = Boolean.FALSE;
        D9.c.a(Boolean.class);
        try {
            Object obj2 = D9.c.b.get("motionCaptureNightClose");
            boolean z7 = obj2 instanceof Long;
            objA = (Boolean) obj2;
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        Throwable thA = We.k.a(objA);
        if (thA != null) {
            C3766a.f30664a.getClass();
            if (!C3766a.b()) {
                thA = null;
            }
            Object obj3 = D9.c.b.get("motionCaptureNightClose");
            Log.w("CameraDynamicRepository", "failed cast " + (obj3 != null ? obj3.getClass() : null) + " to " + Boolean.class, thA);
        }
        if (objA instanceof k.a) {
            objA = null;
        }
        if (objA != null) {
            obj = objA;
        }
        return (C0998h.a1(c0996gP) && ((Boolean) obj).booleanValue()) ? (byte) 3 : (byte) 2;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public static boolean f0(int i10) {
        if (v.w() && Z.a.i().g("pref_cinemaster_connect_state", false)) {
            return Z.a.i().g("pref_cinemaster_hibernation_state", true);
        }
        K3 k3H = h(i10, Z.a.f().K());
        return k3H.f92a && !k3H.b && Z.a.f().g("pref_camera_auto_hibernation_key", false);
    }

    public static boolean f1(int i10) {
        C0996g c0996gP = F3.f.T().P();
        if (c0996gP != null) {
            if (c0996gP.U2 == null) {
                d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21047i1;
                if (c0996gP.B0(j10.b())) {
                    Boolean bool = (Boolean) K.g(c0996gP.d, j10, 57005);
                    c0996gP.U2 = Boolean.valueOf(bool != null && bool.booleanValue());
                } else {
                    c0996gP.U2 = Boolean.FALSE;
                }
            }
            if (c0996gP.U2.booleanValue() && i10 != 204 && i10 != 183 && i10 != 190) {
                if (v.I(i10) || e1()) {
                    return true;
                }
                return ((d0) Z.a.i().v(d0.class)).i(i10);
            }
        }
        return false;
    }

    public static boolean g(int i10) {
        if (v.u()) {
            return false;
        }
        return ((C1290c) Z.a.a().v(C1290c.class)).g(i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public static boolean g0(int i10) {
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.u1()) {
            return true;
        }
        K3 k3H = h(i10, Z.a.f().K());
        return k3H.f92a && !k3H.b && Z.a.f().g("pref_camera_auto_hibernation_key_v2", true);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBeautyItem", type = 0)
    public static boolean g1() {
        int i10;
        W0 w0A = Z.a.a();
        String strV1 = v1("pref_video_item_beauty_switch");
        S5.b bVar = ((d0) Z.a.i().v(d0.class)).f21803h;
        boolean z4 = false;
        if (bVar != null && (i10 = bVar.f8390a) != -1 && i10 == 1) {
            z4 = true;
        }
        return w0A.g(strV1, z4);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public static K3 h(int i10, boolean z4) {
        K3 k32 = new K3();
        if (!Z.a.f().M() && !Z.a.f().U()) {
            boolean z7 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.u1() || !z4) {
                if (i10 != 162 && i10 != 180 && i10 != 169 && i10 != 164 && i10 != 227 && i10 != 172 && i10 != 187 && i10 != 191) {
                    k32.f92a = false;
                    return k32;
                }
                C0491 c0491 = c3593b.e;
                if (!c0491.P2()) {
                    k32.f92a = false;
                    return k32;
                }
                if (i10 == 163 || i10 == 167) {
                    if (!c0491.a7()) {
                        k32.f92a = false;
                        return k32;
                    }
                    k32.b = !v.f0();
                }
                return k32;
            }
        }
        k32.f92a = false;
        return k32;
    }

    public static boolean h0() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.P5() && Z.a.f().g("pref_camera_parallel_process_enable_key", true);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoTag", type = 0)
    public static boolean h1() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.M4() && Z.a.f().g("pref_camera_video_tag_key", true) && !C3294f.t() && !C3294f.w();
    }

    public static List<Float> i(List<Float> list) {
        if (!C0998h.p2()) {
            return list;
        }
        for (float f10 : C0998h.B(F3.f.T().P())) {
            if (!list.contains(Float.valueOf(f10))) {
                list.add(Float.valueOf(f10));
            }
        }
        return (List) list.stream().distinct().collect(Collectors.toList());
    }

    public static boolean i0(String str) {
        return str.equals("pref_camera_jpegquality_key") || str.equals("pref_video_quality_key") || str.equals("pref_sticker_path_key") || str.equals("pref_camera_flashmode_key") || str.equals("pref_camera_video_flashmode_key") || str.equals("pref_camera_hdr_key") || str.equals("pref_video_hdr_key") || str.equals("pref_camera_whitebalance_key_new") || str.equals("pref_qc_manual_whitebalance_k_value_key") || str.equals("pref_focus_position_key") || str.equals("pref_qc_camera_exposuretime_key") || str.equals("pref_qc_camera_exposuretime_key_shutter_priority") || str.equals("pref_qc_camera_iso_key") || str.equals("pref_camera_zoom_mode_key") || str.equals("pref_camera_manually_lens") || str.equals("pref_old_beautify_level_key_capture") || str.equals("pref_camera_old_face_beauty_switch_key") || str.equals("pref_beautify_slim_face_ratio_key") || str.equals("pref_beautify_skin_smooth_ratio_key") || str.equals("pref_beautify_skin_color_ratio_key") || str.equals("pref_beautify_enlarge_eye_ratio_key") || str.equals("pref_qc_camera_manual_exposure_value_key") || str.equals("pref_qc_camera_street_exposure_value_key") || str.equals("pref_camera_video_whitebalance_key_new") || str.equals("pref_pro_video_focus_position_key") || str.equals("pref_camera_pro_video_aperture_key") || str.equals("pref_camera_pro_video_aperture_priority_aperture_key") || str.equals("pref_street_focus_position_key") || str.equals("pref_qc_camera_pro_video_exposuretime_key") || str.equals("pref_qc_camera_pro_video_exposuretime_key_shutter_priority") || str.equals("pref_qc_camera_pro_video_exposure_value_key") || str.equals("pref_qc_pro_video_camera_iso_key") || str.equals("pref_qc_fastmotion_pro_camera_iso_key") || str.equals("pref_qc_camera_fastmotion_pro_exposure_value_key") || str.equals("pref_qc_camera_fastmotion_pro_exposuretime_key") || str.equals("pref_fastmotion_pro_focus_position_key") || str.equals("pref_camera_fastmotion_pro_whitebalance_key_new") || str.equals("pref_fastmotion_camera_pro_video_aperture_key") || str.equals("pref_qc_cinemaster_pro_camera_iso_key") || str.equals("pref_qc_camera_cinemaster_pro_exposure_value_key") || str.equals("pref_qc_camera_cinemaster_pro_exposuretime_key") || str.equals("pref_qc_camera_cinemaster_pro_shutter_priority_exposuretime_key") || str.equals("pref_cinemaster_pro_focus_position_key") || str.equals("pref_camera_cinemaster_pro_whitebalance_key_new") || str.equals("pref_cinemaster_camera_pro_video_aperture_key") || str.equals("pref_cinemaster_camera_pro_video_aperture_priority_aperture_key") || str.equals("pref_metering_weight") || str.equals("pref_qc_camera_cinematic_exposure_value_key");
    }

    public static boolean i1(int i10) {
        C0996g c0996gP = F3.f.T().P();
        if (!(c0996gP != null && c0996gP.y() > 1.0f)) {
            return false;
        }
        if (Z.a.f().K()) {
            return ((e0) Z.a.i().v(e0.class)).g();
        }
        if (i10 == 171) {
            return C0998h.A1(F3.f.T().P()) || R0(i10);
        }
        return true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public static int j(int i10, String str, String str2, S5.b bVar) {
        int iQ = q(str2, bVar);
        return Z.a.a().i(C0636v0.h(i10, str2, str), iQ);
    }

    @JacocoIgnore(ignore = false, key = "isSupportCrop", type = 0)
    public static boolean j0() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.a3() && Z.a.f().g("pref_camera_crop_preferred_key", true);
    }

    public static boolean j1() {
        String str = Z.a.f().f21570o;
        if (str == null) {
            return false;
        }
        if (str.split(ab.b).length == 2) {
            return !r0[1].equals("");
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isLevelBeautyVersion", type = 2)
    public static int k() {
        try {
            return Integer.valueOf(t().split(":")[1]).intValue();
        } catch (Exception e) {
            Log.w("BeautyUtils", e);
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    @JacocoIgnore(ignore = false, key = "isSupportAiShutter", type = 2)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean k0(int i10) {
        boolean z4;
        boolean z7;
        if (C3594c.f29863i && !Z.a.f().O()) {
            return false;
        }
        C0996g c0996gP = F3.f.T().P();
        if (c0996gP != null) {
            int iH = c0996gP.h();
            z4 = ((iH & 4) == 0 || (iH & 1) == 0 || i10 != 163) ? false : true;
        }
        if (c0996gP != null) {
            int iH2 = c0996gP.h();
            z7 = ((iH2 & 1024) == 0 || (iH2 & 256) == 0 || i10 != 171) ? false : true;
        }
        return z4 || z7;
    }

    public static boolean k1() {
        int i10 = Z.a.f().i("pref_video_recorder_switch_state", 0);
        return i10 == 0 || (i10 & 1) == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
    
        if (r3 != 229) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003f, code lost:
    
        if (r2 == false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static q0 l(int i10) {
        if (i10 != 164 && i10 != 167) {
            if (i10 == 171) {
                boolean z4 = W0(i10) || ((q0) Z.a.i().v(q0.class)).f21923o;
                boolean zG = m.g();
                boolean zD = v.D();
                if (z4) {
                    if (!zG) {
                    }
                }
                return (q0) Z.a.i().v(q0.class);
            }
            if (i10 != 180) {
                if (i10 != 225) {
                }
            }
        }
        return (q0) Z.a.a().v(C1309l0.class);
    }

    @JacocoIgnore(ignore = false, key = "isSupportDepthExpand", type = 2)
    public static boolean l0() {
        if (Z.a.f().M() || !o.H()) {
            return false;
        }
        return ((C1331x) Z.a.a().v(C1331x.class)).isSwitchOn(160);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public static void l1(int i10, int i11, String str, String str2) {
        String strH = C0636v0.h(i10, str2, str);
        W0 w0A = Z.a.a();
        w0A.f();
        w0A.o(i11, strH);
        w0A.b();
    }

    public static float m(int i10, int i11) {
        C0996g c0996gO;
        float[] fArrK;
        if (i10 == 171) {
            C0996g c0996gS = F3.f.T().S();
            if (C0998h.v2(c0996gS)) {
                return C0998h.l(c0996gS);
            }
        }
        if (i10 != 205 && ((i10 != 173 && i10 != 175 && i10 != 171) || v.Y())) {
            if (i11 % 180 != 0) {
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.L0() == 1 && (fArrK = v.k()) != null && fArrK.length > 1) {
                    for (int i12 = 1; i12 < fArrK.length; i12++) {
                        if (Math.abs(1.0f - fArrK[i12]) < 1.0E-4f) {
                            return fArrK[i12 - 1];
                        }
                    }
                }
            }
            return 1.0f;
        }
        e0 e0Var = (e0) Z.a.i().v(e0.class);
        if (!e0Var.k()) {
            return 1.0f;
        }
        if (e0Var.f21832i == null) {
            F3.f fVarT = F3.f.T();
            synchronized (fVarT) {
                c0996gO = fVarT.O(fVarT.J());
            }
            if (c0996gO == null) {
                c0996gO = F3.f.T().S();
            }
            float[] fArrN0 = C0998h.n0(c0996gO);
            for (int i13 = 1; i13 < fArrN0.length - 1; i13 += 2) {
                if (1.0f == fArrN0[i13]) {
                    e0Var.f21832i = Float.valueOf(fArrN0[i13 + 1]);
                }
            }
        }
        return e0Var.f21832i.floatValue();
    }

    public static boolean m0() {
        return n0() || r0();
    }

    public static void m1(float f10) {
        C2308j c2308j = (C2308j) Z.a.i().v(C2308j.class);
        if (c2308j.f21862g0) {
            c2308j.f21861g = f10;
        } else if (c2308j.f21860f0) {
            ((C1311m0) Z.a.a().v(C1311m0.class)).f21861g = f10;
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvType", type = 0)
    public static int n() {
        boolean z4 = C3593b.f29847h;
        return Integer.parseInt(!C3593b.C0436b.f29857a.e.c3() ? SessionDescription.SUPPORTED_SDP_VERSION : ((C1329w) Z.a.a().v(C1329w.class)).getComponentValue(160));
    }

    public static boolean n0() {
        if (o.s0()) {
            return true;
        }
        if (m.p() || !Z.a.f().l("pref_camera_watermark_type_key", "").equals("watermark_regular")) {
            return false;
        }
        C3012E c3012e = C3012E.f26691a;
        if (C3012E.f()) {
            return Z.a.f().g("pref_dualcamera_watermark_key", true);
        }
        return false;
    }

    public static void n1(int i10, String str) {
        W0 w0A = Z.a.a();
        w0A.f();
        w0A.o(i10, v1(str));
        w0A.b();
    }

    @NonNull
    public static String o() {
        if (C2797b.f22984a0.contains(C2797b.f22988d0)) {
            return Global.getApplication().getString(O9.f.pref_camera_antibanding_entryvalue_60hz);
        }
        if (s2.f812a == null) {
            s2.f812a = Boolean.valueOf(((SensorManager) Global.getContext().getSystemService(SensorManager.class)).getDefaultSensor(33171056) != null);
        }
        Boolean bool = s2.f812a;
        if (bool != null ? bool.booleanValue() : false) {
            return Global.getApplication().getString(O9.f.pref_camera_antibanding_entryvalue_auto);
        }
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.e();
    }

    public static boolean o0() {
        return C3294f.t() || C3294f.w();
    }

    public static void o1(boolean z4) {
        e0.q qVarF = Z.a.f();
        ((X) Z.a.a().v(X.class)).setComponentValue(qVarF.B(qVarF.f21573r), z4 ? "on" : "off");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int p(String str) {
        boolean z4;
        int i10;
        boolean zD1;
        boolean zD12;
        char c6;
        byte b;
        String[] strArr = X.b.f9965w;
        int length = strArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                z4 = false;
                break;
            }
            if (strArr[i11].equals(C2797b.f22987c0)) {
                z4 = true;
                break;
            }
            i11++;
        }
        if (z4) {
            return 0;
        }
        if (L.f15593a == 162) {
            return X.b.f9950h;
        }
        if (!Z.a.f().K() || (i10 = L.f15593a) == 162 || i10 == 219 || i10 == 220) {
            return 0;
        }
        if (L.i()) {
            if (str.equals("pref_beautify_skin_smooth_ratio_key")) {
                return X.b.f9950h;
            }
            return 0;
        }
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        int iK = d0Var.f21801g.k();
        if (iK != 1) {
            if (iK != 2) {
                c6 = 3;
                if (iK != 3) {
                    return 0;
                }
            } else {
                c6 = 3;
            }
            if (C3594c.b()) {
                boolean zD13 = d1("male");
                boolean zD14 = d1("female");
                boolean zH = d0Var.H();
                str.getClass();
                switch (str.hashCode()) {
                    case -1870923997:
                        b = !str.equals("pref_beautify_yanku_makeups_ratio_key") ? (byte) -1 : (byte) 0;
                        break;
                    case -1592598477:
                        b = !str.equals("pref_beautify_solid_ratio_key") ? (byte) -1 : (byte) 1;
                        break;
                    case -1460101178:
                        b = !str.equals("pref_beautify_xiazhi_makeups_ratio_key") ? (byte) -1 : (byte) 2;
                        break;
                    case -1395497732:
                        b = !str.equals("pref_beautify_yuanqi_makeups_ratio_key") ? (byte) -1 : c6;
                        break;
                    case -1006315935:
                        b = !str.equals("pref_beautify_down_head_narrow") ? (byte) -1 : (byte) 4;
                        break;
                    case 509951248:
                        b = !str.equals("pref_beautify_danyan_makeups_ratio_key") ? (byte) -1 : (byte) 5;
                        break;
                    case 731247797:
                        b = !str.equals("pref_beautify_whiten_ratio_key") ? (byte) -1 : (byte) 6;
                        break;
                    case 783507892:
                        b = !str.equals("pref_beautify_ruanmei_makeups_ratio_key") ? (byte) -1 : (byte) 7;
                        break;
                    case 894643879:
                        b = !str.equals("pref_beautify_slim_face_ratio_key") ? (byte) -1 : (byte) 8;
                        break;
                    case 917154040:
                        b = !str.equals("pref_beautify_skin_smooth_ratio_key") ? (byte) -1 : (byte) 9;
                        break;
                    case 1048736236:
                        b = !str.equals("pref_beautify_enlarge_eye_ratio_key") ? (byte) -1 : (byte) 10;
                        break;
                    case 1440042841:
                        b = !str.equals("pref_beautify_makeup_ratio_key") ? (byte) -1 : (byte) 11;
                        break;
                    case 1468056573:
                        b = !str.equals("pref_beautify_qianjin_makeups_ratio_key") ? (byte) -1 : (byte) 12;
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                    case 2:
                    case 3:
                    case 5:
                    case 7:
                    case 12:
                        return 80;
                    case 1:
                        return 50;
                    case 4:
                    case 10:
                        break;
                    case 6:
                        if (!zD14) {
                            return 0;
                        }
                        break;
                    case 8:
                        return (zD13 || zH) ? 40 : 50;
                    case 9:
                        return 40;
                    case 11:
                        if (zD14 || zH || c3593b.O()) {
                            return 50;
                        }
                        if (!zD13) {
                            return 0;
                        }
                        break;
                    default:
                        return 0;
                }
                return 30;
            }
            if (!str.equals("pref_beautify_skin_smooth_ratio_key")) {
                return 0;
            }
            return 20;
        }
        zD1 = d1("male");
        zD12 = d1("female");
        str.getClass();
        switch (str) {
            case "pref_old_beautify_level_key_capture":
                return 3;
            case "pref_beautify_slim_face_ratio_key":
                if (!zD12) {
                    if (!c3593b.O()) {
                        c3593b.H();
                    }
                    return 30;
                }
                return 40;
            case "pref_beautify_skin_smooth_ratio_key":
                if (!zD12) {
                    return X.b.f9950h;
                }
                return 40;
            case "pref_beautify_nose_ratio_key":
            case "pref_beautify_makeup_ratio_key":
                if (!zD12) {
                    if (!zD1) {
                        return 0;
                    }
                    return 30;
                }
                return 40;
            case "pref_beautify_enlarge_eye_ratio_key":
                return c3593b.O() ? 20 : 0;
            default:
                if (TextUtils.isEmpty(str)) {
                    return 0;
                }
                switch (str) {
                    case "pref_beautify_yanku_makeups_ratio_key":
                    case "pref_beautify_bms_makeups_ratio_key":
                    case "pref_beautify_mll_makeups_ratio_key":
                    case "pref_beautify_solid_makeups_ratio_key":
                    case "pref_beautify_xiazhi_makeups_ratio_key":
                    case "pref_beautify_yuanqi_makeups_ratio_key":
                    case "pref_beautify_female_blue_makeups_ratio_key":
                    case "pref_beautify_makeups_level_key":
                    case "pref_beautify_gentleman_makeups_ratio_key":
                    case "pref_beautify_nude_makeups_ratio_key":
                    case "pref_beautify_qcy_makeups_ratio_key":
                    case "pref_beautify_danyan_makeups_ratio_key":
                    case "pref_beautify_ruanmei_makeups_ratio_key":
                    case "pref_beautify_qianjin_makeups_ratio_key":
                    case "pref_beautify_female_pink_makeups_ratio_key":
                    case "pref_beautify_myq_makeups_ratio_key":
                    case "pref_beautify_lts_makeups_ratio_key":
                    case "pref_beautify_xqc_makeups_ratio_key":
                    case "pref_beautify_toughman_makeups_ratio_key":
                        return 70;
                    default:
                        return 0;
                }
        }
    }

    public static boolean p0(int i10, @Nullable C1497p c1497p) {
        if (c1497p == null) {
            c1497p = new C1497p();
        }
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        if (d0Var == null) {
            return false;
        }
        X(c1497p, d0Var.f21801g, i10);
        return d0Var.f21817p ? g1() || c1497p.f13712D > 0 : (i10 == 162 || i10 == 180 || i10 == 164 || i10 == 169 || i10 == 219 || (i10 == 183 && C0998h.R3(d0Var.f21801g)) || i10 == 190) ? j.F(i10, false) : c1497p.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void p1(int i10) {
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        s0 s0VarI = Z.a.i();
        c cVar = (c) Z.a.a().v(C1284B.class);
        cVar.setComponentValue(iB, String.valueOf(i10));
        ((M) s0VarI.v(M.class)).setComponentValue(iB, "100");
        if (iB == 180 || iB == 164) {
            j.A0(iB, (i10 == 0 || i10 == P0.d.f6479w) ? false : true);
        } else if (iB == 169) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.q0() || c3593b.r0()) {
            }
        }
        Log.d("ComponentUtil", "setShaderEffect: getValue = " + cVar.getComponentValue(iB), new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0127  */
    @JacocoIgnore(ignore = false, key = "supportHalJsonBeautyItem", type = 2)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int q(String str, S5.b bVar) {
        boolean z4;
        List<b.a> list;
        String[] strArr = X.b.f9965w;
        int length = strArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                z4 = false;
                break;
            }
            if (strArr[i10].equals(C2797b.f22987c0)) {
                z4 = true;
                break;
            }
            i10++;
        }
        if (z4) {
            return 0;
        }
        if (bVar == null) {
            return p(str);
        }
        if (!TextUtils.isEmpty(str)) {
            str.getClass();
            switch (str) {
                case "pref_beautify_yanku_makeups_ratio_key":
                case "pref_beautify_bms_makeups_ratio_key":
                case "pref_beautify_mll_makeups_ratio_key":
                case "pref_beautify_solid_makeups_ratio_key":
                case "pref_beautify_xiazhi_makeups_ratio_key":
                case "pref_beautify_yuanqi_makeups_ratio_key":
                case "pref_beautify_female_blue_makeups_ratio_key":
                case "pref_beautify_makeups_level_key":
                case "pref_beautify_gentleman_makeups_ratio_key":
                case "pref_beautify_nude_makeups_ratio_key":
                case "pref_beautify_qcy_makeups_ratio_key":
                case "pref_beautify_danyan_makeups_ratio_key":
                case "pref_beautify_ruanmei_makeups_ratio_key":
                case "pref_beautify_qianjin_makeups_ratio_key":
                case "pref_beautify_female_pink_makeups_ratio_key":
                case "pref_beautify_myq_makeups_ratio_key":
                case "pref_beautify_lts_makeups_ratio_key":
                case "pref_beautify_xqc_makeups_ratio_key":
                case "pref_beautify_toughman_makeups_ratio_key":
                    list = bVar.d;
                    break;
            }
        } else {
            list = bVar.f8391c;
        }
        if (list == null || list.isEmpty()) {
            return 0;
        }
        for (b.a aVar : list) {
            if (str.equals(C0636v0.a(aVar.f8392a))) {
                return aVar.b;
            }
        }
        return 0;
    }

    public static boolean q0() {
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        String componentValue = ((A0) Z.a.a().v(A0.class)).getComponentValue(iB);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.D1()) {
            return componentValue.equals(SessionDescription.SUPPORTED_SDP_VERSION) && ((F0) Z.a.a().v(F0.class)).getComponentValue(iB).equals(SessionDescription.SUPPORTED_SDP_VERSION);
        }
        return true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    public static void q1(int i10, boolean z4) {
        ((e0.j) Z.a.f().v(e0.j.class)).j(i10, z4);
        C1291c0 c1291c0 = (C1291c0) Z.a.a().v(C1291c0.class);
        c1291c0.getClass();
        c1291c0.setComponentValue(i10, z4 ? c.VALUE_ON : c.VALUE_OFF);
        ((f0.O) Z.a.i().v(f0.O.class)).g(i10, !z4);
        o.B0(i10, z4);
    }

    public static R2 r() {
        String strL = Z.a.a().l("pref_camera_jpegquality_key", Global.getApplication().getResources().getString(O9.f.pref_camera_jpegquality_default));
        R2 r22 = null;
        for (R2 r23 : R2.values()) {
            if (r23.name().equalsIgnoreCase(strL)) {
                r22 = r23;
            }
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return (r22 == null || r22.ordinal() > 2) ? R2.HIGH : r22;
    }

    @JacocoIgnore(ignore = false, key = "supportFrontCameraWaterMark", type = 0)
    public static boolean r0() {
        if (o.s0()) {
            return true;
        }
        if (!Z.a.f().l("pref_camera_watermark_type_key", "").equals("watermark_regular") || m.p()) {
            return false;
        }
        C3012E c3012e = C3012E.f26691a;
        if (!C3012E.f()) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return Z.a.f().g("pref_dualcamera_watermark_key", true);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoMasterFilter", type = 2)
    public static void r1(int i10) {
        T9.b bVarI;
        GenericDeclaration genericDeclaration;
        T9.b bVarI2;
        GenericDeclaration genericDeclaration2;
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        Integer numValueOf = Integer.valueOf(iB);
        List<Integer> list = C1306k.b;
        boolean zContains = list.contains(numValueOf);
        if (i10 == 0) {
            W0 w0A = Z.a.a();
            s0 s0VarI = Z.a.i();
            String strA = ((d0) Z.a.i().v(d0.class)).A();
            int iD = B.d(18, i10);
            i10 = B.d(7, i10);
            if (Objects.equals(strA, "18")) {
                if (zContains) {
                    w0A.q(C2619b.z(iB), String.valueOf(i10));
                } else {
                    s0VarI.q(C2619b.z(iB), String.valueOf(i10));
                }
                i10 = iD;
            } else if (zContains) {
                w0A.q(C2619b.z(iB), String.valueOf(iD));
            } else {
                s0VarI.q(C2619b.z(iB), String.valueOf(iD));
            }
        }
        if ((i10 >> 8) == 18) {
            if (list.contains(Integer.valueOf(iB))) {
                bVarI2 = Z.a.a();
                genericDeclaration2 = C1306k.class;
            } else {
                bVarI2 = Z.a.i();
                genericDeclaration2 = C2317t.class;
            }
            C2317t c2317t = (C2317t) bVarI2.v(genericDeclaration2);
            Log.d("ComponentUtil", B2.e(iB, i10, "setVideoMasterFilter: mode = ", ",cinematic value = "), new Object[0]);
            c2317t.setComponentValue(iB, String.valueOf(i10));
            return;
        }
        if (J.j(iB)) {
            bVarI = Z.a.a();
            genericDeclaration = J.class;
        } else {
            bVarI = Z.a.i();
            genericDeclaration = W.class;
        }
        W w5 = (W) bVarI.v(genericDeclaration);
        if (w5.isEmpty()) {
            return;
        }
        Log.d("ComponentUtil", B2.e(iB, i10, "setVideoMasterFilter: mode = ", ",master value = "), new Object[0]);
        w5.setComponentValue(iB, String.valueOf(i10));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float[] s(int i10, C0996g c0996g) {
        float[][] fArr;
        if (c0996g == null) {
            fArr = new float[0][];
        } else if (c0996g.f7070B6 == null) {
            c0996g.f7070B6 = new float[0][];
            if (c0996g.f7147L6 == null) {
                d6.J<CameraCharacteristics.Key<Float[]>> j10 = C2215h.f20898D3;
                Float[] fArr2 = c0996g.B0(j10.b()) ? (Float[]) K.g(c0996g.d, j10, K.f20871a) : null;
                if (fArr2 == null) {
                    fArr2 = new Float[0];
                }
                c0996g.f7147L6 = fArr2;
            }
            Float[] fArr3 = c0996g.f7147L6;
            if (fArr3 == null || fArr3.length <= 0) {
                fArr = c0996g.f7070B6;
            } else {
                int iIntValue = fArr3[0].intValue();
                if ((iIntValue * 2) + 1 == fArr3.length) {
                    fArr = new float[iIntValue][];
                    for (int i11 = 0; i11 < iIntValue; i11++) {
                        int i12 = i11 * 2;
                        fArr[i11] = new float[]{fArr3[i12 + 1].floatValue(), fArr3[i12 + 2].floatValue()};
                    }
                    c0996g.f7070B6 = fArr;
                }
            }
        }
        if (fArr.length != 0) {
            if (j.H()) {
                return fArr[3];
            }
            if (!o.X(i10)) {
                return fArr[0];
            }
            int iI0 = C0998h.i0(c0996g);
            if (iI0 == 8) {
                return fArr[1];
            }
            if (iI0 == 10) {
                return fArr[2];
            }
        }
        return new float[0];
    }

    public static boolean s0(int i10) {
        C1497p c1497p = new C1497p();
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        if (d0Var == null) {
            return false;
        }
        X(c1497p, d0Var.f21801g, i10);
        return c1497p.f13712D > 0;
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehAdjustPro", type = 2)
    public static void s1(boolean z4) {
        Z.a.i().m("pref_video_bokeh_pro_switch".concat(Z.a.f().K() ? "front" : "back"), z4);
    }

    public static String t() {
        Log.e("ComponentUtil", "INVALID BEAUTY! Please adapter!", new Object[0]);
        return C0644w3.i("i:", u("pref_old_beautify_level_key_capture"));
    }

    @JacocoIgnore(ignore = false, key = "isVideoHdr10PlusModeSupported", type = 2)
    public static boolean t0() {
        if (Z.a.f().M()) {
            return false;
        }
        return ((C1409a) Z.a.a().v(C1409a.class)).k(2);
    }

    public static boolean t1(int i10) {
        if (i10 != 2) {
            return i10 == 4 ? !x0(L.f15593a) : i10 == 5 || i10 == 1;
        }
        if (Z.a.f().K()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.s0();
        }
        return false;
    }

    public static int u(String str) {
        return Z.a.a().i(v1(str), p(str));
    }

    @JacocoIgnore(ignore = false, key = "isVideoHdr10ProModeSupported", type = 2)
    public static boolean u0() {
        if (Z.a.f().M()) {
            return false;
        }
        return ((C1410b) Z.a.a().v(C1410b.class)).i();
    }

    @JacocoIgnore(ignore = false, key = "supportVideoSAT", type = 0)
    public static boolean u1(int i10, String str) {
        boolean zD0;
        int i11;
        if (i10 != 162 || !Z.a.f().O()) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.M1()) {
            return false;
        }
        if (((C1411c) Z.a.a().v(C1411c.class)).i() ? !C1411c.h(2, str) : false) {
            return false;
        }
        C1302i c1302i = (C1302i) Z.a.a().v(C1302i.class);
        if (!j.c0(i10)) {
            if (c1302i.b && c1302i.isSupportMode(c1302i.f11291f) && c1302i.getComponentValue(c1302i.f11291f).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) && !c1302i.d) {
                return false;
            }
        }
        int iD = F3.f.T().d();
        if (iD == -1 || !Z.a.f().g("pref_camera_video_sat_enable_key", true) || v.r(i10)) {
            return false;
        }
        if (v.P(i10) && C0998h.I3(F3.f.T().P())) {
            return false;
        }
        C0996g c0996gO = F3.f.T().O(iD);
        if (!(c0996gO != null && c0996gO.B0(C2215h.f21108s4.b())) && (((C1409a) Z.a.a().v(C1409a.class)).i() || ((C1410b) Z.a.a().v(C1410b.class)).h())) {
            return false;
        }
        C0996g c0996gO2 = F3.f.T().O(iD);
        if (!(c0996gO2 != null && c0996gO2.B0(C2215h.f20973T1.b()))) {
            return "5".equals(str) || "6".equals(str);
        }
        if (c0996gO2.f7313j3 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20973T1;
            if (c0996gO2.B0(j10.b())) {
                Integer num = (Integer) K.g(c0996gO2.d, j10, 47806);
                LogC.v("CameraCapabilities", A.W.e("getVideoSatSupportedQualities  = ", num), new Object[0]);
                c0996gO2.f7313j3 = Integer.valueOf(num == null ? 0 : num.intValue());
            } else {
                c0996gO2.f7313j3 = 0;
            }
        }
        int iIntValue = c0996gO2.f7313j3.intValue();
        zD0 = j.d0(i10, c0996gO2);
        str.getClass();
        switch (str) {
            case "3001,24":
                if (!zD0) {
                    i11 = 32;
                    break;
                } else {
                    i11 = 8192;
                    break;
                }
                break;
            case "5":
                if (!zD0) {
                    i11 = 1;
                    break;
                } else {
                    i11 = 256;
                    break;
                }
                break;
            case "6":
                i11 = zD0 ? 512 : 2;
                break;
            case "8":
                if (!zD0) {
                    i11 = 8;
                    break;
                } else {
                    i11 = 2048;
                    break;
                }
                break;
            case "3001":
                if (!zD0) {
                    i11 = 64;
                    break;
                } else {
                    i11 = 16384;
                    break;
                }
                break;
            case "6,60":
                i11 = zD0 ? 1024 : 4;
                break;
            case "8,24":
                if (!zD0) {
                    i11 = 128;
                    break;
                } else {
                    i11 = 32768;
                    break;
                }
                break;
            case "8,60":
                if (!zD0) {
                    i11 = 16;
                    break;
                } else {
                    i11 = 4096;
                    break;
                }
                break;
            default:
                i11 = 0;
                break;
        }
        return (i11 & iIntValue) != 0;
    }

    public static int v(String str, S5.b bVar) {
        return Z.a.a().i(v1(str), q(str, bVar));
    }

    @JacocoIgnore(ignore = false, key = "isVideoHdr10ModeSupported", type = 2)
    public static boolean v0() {
        if (Z.a.f().M()) {
            return false;
        }
        return ((C1409a) Z.a.a().v(C1409a.class)).k(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String v1(String str) {
        int i10 = L.f15593a;
        if (i10 == 167) {
            str = C0636v0.f(163, str);
        } else if (i10 == 171) {
            str = C0636v0.f(171, str);
        } else if (i10 == 173) {
            str = C0636v0.f(173, str);
        } else if (i10 != 175) {
            if (i10 == 190) {
                str = C0636v0.f(183, str);
            } else if (i10 == 203) {
                str = C0636v0.f(203, str);
            } else if (i10 == 205) {
                str = C0636v0.f(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, str);
            } else if (i10 != 183) {
                if (i10 == 184) {
                    str = C0636v0.f(184, str);
                } else if (i10 != 219 && i10 != 220) {
                    switch (i10) {
                        case 161:
                            str = C0636v0.f(161, str);
                            break;
                        case 162:
                            str = C0636v0.f(162, str);
                            break;
                        case 163:
                            boolean z4 = C3593b.f29847h;
                            str = !C3593b.C0436b.f29857a.g0() ? C0636v0.f(163, str) : C0636v0.g(str, d1("female"));
                            break;
                    }
                } else {
                    str = C0636v0.f(219, str);
                }
            }
        }
        return o0() ? androidx.concurrent.futures.a.g(str, "_ext_screen") : str;
    }

    public static int w(int i10, boolean z4) {
        int value = o0() ? CameraType.CAMERA_FRONT_ID.getValue() : Z.a.f().z();
        if (z4) {
            return T(i10, value);
        }
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        return Integer.parseInt((C1285C.e.contains(Integer.valueOf(iB)) ? (N) ((C2784a.C0314a) Z.a.h()).b(value).v(C1285C.class) : (N) Z.a.i().v(N.class)).g(iB, i10));
    }

    @JacocoIgnore(ignore = false, key = "allowCapturingHeicImage", type = 0)
    public static boolean w0() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.b();
        return o.M();
    }

    public static String x(Context context, int i10) {
        if (i10 == 1000) {
            return context.getString(O9.f.pref_camera_focusmode_entry_auto_abbr);
        }
        double d = i10;
        return d >= 600.0d ? context.getString(O9.f.pref_camera_focusmode_entry_macro) : d >= 200.0d ? context.getString(O9.f.pref_camera_focusmode_entry_normal) : context.getString(O9.f.pref_camera_focusmode_entry_infinity);
    }

    public static boolean x0(int i10) {
        if (i10 == 163 || i10 == 166 || i10 == 176 || i10 == 167 || i10 == 173 || i10 == 175 || i10 == 171 || i10 == 186 || i10 == 182 || i10 == 187 || i10 == 205 || i10 == 224 || L.m(i10) || i10 == 228 || i10 == 184 || i10 == 226) {
            return true;
        }
        if (i10 == 185) {
            return ((Boolean) T3.a.impl().map(new C0581k(12)).orElse(Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    public static float y(int i10) {
        float[] fArrP = P(i10, false);
        return (fArrP == null || fArrP.length == 0) ? C0998h.x(F3.f.T().P()) : fArrP[fArrP.length - 1];
    }

    public static boolean y0(int i10) {
        if (i10 == 161 || i10 == 183 || i10 == 190 || i10 == 179 || i10 == 209 || i10 == 210 || i10 == 211 || i10 == 162 || i10 == 204 || i10 == 169 || i10 == 172 || i10 == 180 || i10 == 164 || i10 == 214 || i10 == 189 || i10 == 208 || i10 == 212 || i10 == 207 || i10 == 213 || i10 == 217 || i10 == 219 || i10 == 203 || i10 == 220 || i10 == 227) {
            return true;
        }
        if (i10 == 185) {
            return ((Boolean) T3.a.impl().map(new C0598n1(12)).orElse(Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    public static float z(int i10) {
        float[] fArrP = P(i10, false);
        float f10 = (fArrP == null || fArrP.length == 0) ? 1.0f : fArrP[0];
        if (!((k0) Z.a.i().v(k0.class)).n(i10) || fArrP == null || fArrP[0] <= 1.0f) {
            return f10;
        }
        return 1.0f;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean z0(int i10) {
        return A0(i10) || TextUtils.equals(j.f(i10), "macro");
    }
}
