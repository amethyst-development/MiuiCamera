package com.android.camera.data.data;

import A.C0597n0;
import A.C0644w3;
import A3.O;
import A3.s2;
import P5.C0996g;
import P5.C0998h;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import b0.C1283A;
import b0.C1290c;
import b0.C1292d;
import b0.C1293d0;
import b0.C1297f0;
import b0.C1298g;
import b0.C1300h;
import b0.C1302i;
import b0.C1303i0;
import b0.C1305j0;
import b0.C1309l0;
import b0.C1335z;
import b0.C1336z0;
import b0.D;
import b0.E0;
import b0.F;
import b0.G;
import b0.I;
import b0.M;
import b0.U;
import b0.V;
import b0.W0;
import b0.Y;
import b0.Z;
import b0.b1;
import c0.C1411c;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.module.L;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.onetrack.util.ab;
import f0.d0;
import java.util.Arrays;
import java.util.Objects;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
@JacocoForceIgnore
public final class j {
    public static boolean A() {
        if (!((d0) Z.a.i().v(d0.class)).f21794b0) {
            LogC.v("ConfigUtil", "getAIBeautyStatus Unsupport AI Beauty!", new Object[0]);
            return false;
        }
        if (!N()) {
            return Z.a.a().g(h.v1("pref_ai_beauty_key"), true);
        }
        LogC.v("ConfigUtil", "getAIBeautyStatus none beauty status.", new Object[0]);
        return false;
    }

    public static void A0(int i10, boolean z4) {
        String strI = C0644w3.i("pref_beauty_switch_", i10);
        W0 w0A = Z.a.a();
        w0A.f();
        if (C3290b.Y()) {
            strI = androidx.concurrent.futures.a.g(strI, "_ext_screen");
        }
        w0A.m(strI, z4);
        w0A.b();
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean B(int i10) {
        return ((C1292d) Z.a.a().v(C1292d.class)).isSwitchOn(i10);
    }

    public static void B0() {
        ((C1293d0) Z.a.a().v(C1293d0.class)).C();
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public static boolean C(int i10) {
        return i10 == 172 && M(i10) && ((Y) Z.a.a().v(Y.class)).k();
    }

    public static void C0(boolean z4) {
        W0 w0A = Z.a.a();
        w0A.m(h.v1("pref_photo_item_beauty_switch"), z4);
        w0A.b();
    }

    @JacocoIgnore(ignore = false, key = "useSlowMotionTab", type = 0)
    public static boolean D(int i10) {
        if (i10 != 172) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.u0() < 480) {
            return false;
        }
        Y y10 = (Y) Z.a.a().v(Y.class);
        return "slow_motion_480".equals(y10.getComponentValue(172)) || "slow_motion_960".equals(y10.getComponentValue(172)) || "slow_motion_1920".equals(y10.getComponentValue(172)) || y10.k();
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBeautyItem", type = 0)
    public static void D0(boolean z4) {
        W0 w0A = Z.a.a();
        w0A.f();
        w0A.m(h.v1("pref_video_item_beauty_switch"), z4);
        w0A.b();
    }

    @JacocoIgnore(ignore = false, key = "isSupportGain", type = 0)
    public static boolean E(int i10) {
        return ((Boolean) Z.a.a().t(C1298g.class).map(new C1303i0(i10, 1)).orElse(Boolean.FALSE)).booleanValue();
    }

    public static void E0(float f10) {
        W0 w0A = Z.a.a();
        w0A.f();
        w0A.n(f10, "pref_camera_target_zoom_key");
        w0A.b();
    }

    public static boolean F(int i10, boolean z4) {
        String strI = C0644w3.i("pref_beauty_switch_", i10);
        W0 w0A = Z.a.a();
        if (C3290b.Y()) {
            strI = androidx.concurrent.futures.a.g(strI, "_ext_screen");
        }
        return w0A.g(strI, z4);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedCclock", type = 2)
    public static boolean G(int i10) {
        return ((C1302i) Z.a.a().v(C1302i.class)).isSwitchOn(i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedCclock", type = 2)
    public static boolean H() {
        C1302i c1302i = (C1302i) Z.a.a().v(C1302i.class);
        return c1302i != null && c1302i.b && c1302i.isSupportMode(c1302i.f11291f) && c1302i.getComponentValue(c1302i.f11291f).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) && !c1302i.d && c1302i.e && c1302i.k() && !c1302i.f11290c;
    }

    @JacocoIgnore(ignore = false, key = "isSupportPresentationDisplay", type = 0)
    public static boolean I() {
        C1335z c1335z = (C1335z) Z.a.a().v(C1335z.class);
        if (c1335z.f11328a != 0) {
            return c.VALUE_ON.equals(c1335z.getComponentValue(160));
        }
        return false;
    }

    public static boolean J() {
        return ((C1335z) Z.a.a().v(C1335z.class)).f11328a == 2;
    }

    @JacocoIgnore(ignore = false, key = "isVideoModeSupportFastMotion", type = 0)
    public static boolean K() {
        return ((Boolean) Z.a.a().t(C1283A.class).map(new C0597n0(14)).orElse(Boolean.FALSE)).booleanValue();
    }

    public static boolean L() {
        G g2 = (G) Z.a.a().v(G.class);
        return g2.isSwitchOn(160) && !g2.f11210a;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public static boolean M(int i10) {
        return ((M) Z.a.a().v(M.class)).isSwitchOn(i10);
    }

    public static boolean N() {
        return Z.a.a().g(h.v1("pref_none_beauty_key"), false);
    }

    public static boolean O() {
        int i10;
        W0 w0A = Z.a.a();
        String strV1 = h.v1("pref_photo_item_beauty_switch");
        S5.b bVar = ((d0) Z.a.i().v(d0.class)).f21803h;
        boolean z4 = true;
        if (bVar != null && (i10 = bVar.f8390a) != -1 && i10 != 1) {
            z4 = false;
        }
        return w0A.g(strV1, z4);
    }

    public static boolean P() {
        if (L.f15593a == 167) {
            U u10 = (U) Z.a.a().v(U.class);
            String componentValue = u10.b;
            if (componentValue == null) {
                componentValue = u10.getComponentValue(167);
            }
            if ("1x1".equals(componentValue)) {
                return true;
            }
        }
        return false;
    }

    public static boolean Q(int i10) {
        return ((V) Z.a.a().v(V.class)).isSwitchOn(i10);
    }

    public static boolean R(int i10) {
        StringBuilder sb2;
        String str;
        if (i10 == 172) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.s4()) {
                Y y10 = (Y) Z.a.a().v(Y.class);
                if (y10 == null) {
                    return false;
                }
                String componentValue = ((Z) Z.a.a().v(Z.class)).getComponentValue(i10);
                sb2 = new StringBuilder();
                componentValue.getClass();
                str = !componentValue.equals("6") ? !componentValue.equals("8") ? "1280x720:" : "3840x2160:" : "1920x1080:";
                String componentValue2 = y10.getComponentValue(i10);
                Objects.requireNonNull(componentValue2);
                switch (componentValue2) {
                    case "slow_motion_960_direct":
                    case "slow_motion_3840":
                        sb2.append(str);
                        sb2.append(960);
                        if (!y10.b.contains(sb2.toString()) && !y10.f11248c.contains(sb2.toString()) && !y10.d.contains(sb2.toString())) {
                            break;
                        }
                        break;
                    case "slow_motion_1920":
                    case "slow_motion_480_direct":
                        sb2.append(str);
                        sb2.append(480);
                        if (!y10.b.contains(sb2.toString()) && !y10.f11248c.contains(sb2.toString()) && !y10.d.contains(sb2.toString())) {
                            break;
                        }
                        break;
                    case "slow_motion_120":
                    case "slow_motion_480":
                        sb2.append(str);
                        sb2.append(120);
                        if (!y10.b.contains(sb2.toString()) && !y10.f11248c.contains(sb2.toString()) && !y10.d.contains(sb2.toString())) {
                            break;
                        }
                        break;
                    case "slow_motion_240":
                    case "slow_motion_960":
                        sb2.append(str);
                        sb2.append(PsExtractor.VIDEO_STREAM_MASK);
                        if (!y10.b.contains(sb2.toString()) && !y10.f11248c.contains(sb2.toString()) && !y10.d.contains(sb2.toString())) {
                            break;
                        }
                        break;
                }
                return false;
            }
        }
        if (i10 == 172) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.t4()) {
                Y y11 = (Y) Z.a.a().v(Y.class);
                return "slow_motion_120".equals(y11.getComponentValue(172)) || "slow_motion_240".equals(y11.getComponentValue(172)) || "slow_motion_960".equals(y11.getComponentValue(172));
            }
        }
        return false;
    }

    public static boolean S() {
        return Z.a.a().g("pref_slow_motion_menu", false);
    }

    @Deprecated
    public static boolean T() {
        return L.f15593a == 163 && ((U) Z.a.a().v(U.class)).k();
    }

    @JacocoIgnore(ignore = false, key = "enableLongExposureMode", type = 0)
    public static boolean U(int i10) {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.a0() == 0 && (i10 == 0 || i10 == 5);
    }

    public static boolean V() {
        return !C3290b.Z();
    }

    public static boolean W(C0996g c0996g) {
        if ((T() || L.k() || L.m(L.f15593a)) && C0998h.v3(c0996g)) {
            return true;
        }
        return L.i() && C0998h.y2(c0996g);
    }

    public static boolean X() {
        C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
        if (c1293d0.isEmpty()) {
            return false;
        }
        return c1293d0.A();
    }

    public static boolean Y(int i10) {
        C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
        if (c1293d0.isSupportMode(i10)) {
            return c1293d0.isSwitchOn(i10);
        }
        return false;
    }

    public static boolean Z() {
        return X() && ((V) Z.a.a().v(V.class)).k(L.f15593a);
    }

    public static int a(int i10, int i11, String str) {
        String strSubstring;
        if (str == null || TextUtils.isEmpty(str)) {
            return Integer.parseInt("5");
        }
        boolean z4 = h.c1(i11) || i10 == F3.f.T().A();
        int iIndexOf = str.indexOf(ab.b);
        if (iIndexOf > 0) {
            String strSubstring2 = str.substring(0, iIndexOf);
            strSubstring = str.substring(iIndexOf + 1);
            str = strSubstring2;
        } else {
            strSubstring = null;
        }
        String str2 = z4 ? "pref_camera_hsr_value_key_u" : "pref_camera_hsr_value_key";
        if (!Objects.equals(Z.a.a().l(str2, null), strSubstring)) {
            W0 w0A = Z.a.a();
            w0A.f();
            w0A.q(str2, strSubstring);
            w0A.b();
        }
        return Integer.parseInt(str);
    }

    public static boolean a0() {
        C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
        if (c1293d0.isEmpty()) {
            return false;
        }
        return c1293d0.x();
    }

    @JacocoIgnore(ignore = false, key = "isTrueColourVideoSupported", type = 0)
    public static boolean b(int i10) {
        String preferComponentValue = ((C1297f0) Z.a.a().v(C1297f0.class)).getPreferComponentValue(i10);
        if (((C1411c) Z.a.a().v(C1411c.class)).i()) {
            return C1411c.h(4, preferComponentValue);
        }
        return false;
    }

    public static boolean b0(int i10, C0996g c0996g) {
        return C0998h.W2(c0996g) && ((V) Z.a.a().v(V.class)).l(i10);
    }

    @JacocoIgnore(ignore = false, key = "isTrueColourVideoSupported", type = 0)
    public static boolean c(int i10) {
        String preferComponentValue = ((C1297f0) Z.a.a().v(C1297f0.class)).getPreferComponentValue(i10);
        if (((C1411c) Z.a.a().v(C1411c.class)).i()) {
            return C1411c.h(8, preferComponentValue);
        }
        return false;
    }

    public static boolean c0(int i10) {
        if (i10 != 162 && i10 != 169) {
            return false;
        }
        F f10 = (F) Z.a.a().v(F.class);
        if (f10 != null && !f10.isEmpty()) {
            return "normal".equals(f10.getComponentValue(i10));
        }
        Log.d("ConfigUtil", "isVhdrOn: hdr component not init or empty", new Object[0]);
        return false;
    }

    public static int d() {
        return Z.a.a().i(h.v1("pref_ai_beauty_mode_key"), -1);
    }

    public static boolean d0(int i10, C0996g c0996g) {
        if (C0998h.g3(c0996g)) {
            return c0(i10);
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportBeautyMode", type = 0)
    public static String e() {
        return ((C1300h) Z.a.a().v(C1300h.class)).getComponentValue(163);
    }

    public static boolean e0(int i10) {
        String componentValue = ((C1297f0) Z.a.a().v(C1297f0.class)).getComponentValue(i10);
        return !TextUtils.isEmpty(componentValue) && componentValue.startsWith("8");
    }

    public static String f(int i10) {
        return ((C1336z0) Z.a.a().v(C1336z0.class)).getComponentValue(i10);
    }

    public static boolean f0(int i10) {
        if (i10 != 180 && i10 != 162) {
            return false;
        }
        String componentValue = ((C1297f0) Z.a.a().v(C1297f0.class)).getComponentValue(i10);
        return TextUtils.equals(componentValue, "3001") || TextUtils.equals(componentValue, "3001,24");
    }

    public static int g(int i10) {
        return b1.e(((C1297f0) Z.a.a().v(C1297f0.class)).getComponentValue(i10));
    }

    public static void g0() {
        W0 w0A = Z.a.a();
        w0A.f();
        w0A.r("pref_camera_exposure_key");
        w0A.b();
    }

    public static String h(int i10) {
        return ((D) Z.a.a().v(D.class)).getComponentValue(i10);
    }

    public static void h0(int i10) {
        if (z(i10)) {
            ((C1297f0) Z.a.a().v(C1297f0.class)).reset(i10);
        }
    }

    public static int i(float f10, int i10) {
        int i11 = 1;
        boolean zK = Z.a.f().K();
        if (i10 != 171) {
            if (i10 != 225 && i10 != 229) {
                return 0;
            }
            float fFloatValue = ((Float) Z.a.a().t(C1309l0.class).map(new Za.a(i10, i11)).orElse(Float.valueOf(1.0f))).floatValue();
            float f11 = Wb.g.f9889a;
            if (C0998h.K2()) {
                C3593b.C0436b.f29857a.b();
                throw null;
            }
            if (f10 > 2.0f) {
                f10 = fFloatValue;
            }
            float fZ = Ag.a.z(f10);
            return Math.round((Float.parseFloat(((fZ * 10.0f) % 10.0f == 0.0f || fZ >= 100.0f) ? String.valueOf((int) fZ) : String.valueOf(fZ)) / 1.0f) * 23.0f);
        }
        float[] fArrP = h.P(i10, false);
        float f12 = Wb.g.f9889a;
        boolean z4 = C3593b.f29847h;
        int[] iArrF = C3593b.C0436b.f29857a.f(zK);
        if (fArrP.length != iArrF.length) {
            Log.e("ZoomUtil", "getZoomRatioSparseArray: invalid data! opticalZoomRatios = " + Arrays.toString(fArrP) + ", focalLengthArray = " + Arrays.toString(iArrF), new Object[0]);
        }
        int iMin = Math.min(fArrP.length, iArrF.length);
        for (int i12 = 0; i12 < iMin; i12++) {
            if (Math.abs(f10 - fArrP[i12]) < 0.05d) {
                return iArrF[i12];
            }
        }
        return iMin;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static void i0(int i10, boolean z4) {
        C1292d c1292d = (C1292d) Z.a.a().v(C1292d.class);
        if (c1292d.isSupportMode(i10)) {
            if (i10 != 180) {
            }
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.c0();
            c1292d.setComponentValue(i10, z4 ? ExifInterface.GPS_MEASUREMENT_2D : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        }
    }

    public static int j(int i10) {
        return i(h.J(i10), i10);
    }

    public static void j0(int i10, boolean z4) {
        ((C1290c) Z.a.a().v(C1290c.class)).i(i10, z4);
    }

    public static int k() {
        return Integer.parseInt(((E0) Z.a.a().v(E0.class)).getComponentValue(L.f15593a));
    }

    public static void k0(int i10) {
        W0 w0A = Z.a.a();
        w0A.f();
        w0A.o(i10, h.v1("pref_ai_beauty_mode_key"));
        w0A.b();
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public static float l(int i10) {
        return Float.parseFloat(((C1298g) Z.a.a().v(C1298g.class)).getComponentValue(i10)) + 50.0f;
    }

    public static void l0(boolean z4) {
        W0 w0A = Z.a.a();
        w0A.f();
        w0A.m(h.v1("pref_ai_beauty_key"), z4);
        w0A.b();
    }

    public static int m() {
        String strL = Z.a.a().l(F3.f.T().f2680a.f2662a == F3.f.T().A() ? "pref_camera_hsr_value_key_u" : "pref_camera_hsr_value_key", null);
        if (strL == null || strL.isEmpty() || "off".equals(strL)) {
            return 0;
        }
        return Integer.parseInt(strL);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public static void m0(int i10, String str) {
        ((I) Z.a.a().v(I.class)).setComponentValue(i10, str);
    }

    public static String n() {
        boolean z4 = C3593b.f29847h;
        return !C3593b.C0436b.f29857a.g0() ? "FrontCapture" : e().equals("female") ? "FrontClassicalCapture" : "FrontTextureCapture";
    }

    public static void n0(boolean z4) {
        W0 w0A = Z.a.a();
        w0A.f();
        w0A.m(h.v1("pref_none_beauty_key"), z4);
        w0A.b();
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public static String o(int i10) {
        return ((I) Z.a.a().v(I.class)).getComponentValue(i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportPresentationDisplay", type = 0)
    public static void o0(boolean z4) {
        C1335z c1335z = (C1335z) Z.a.a().v(C1335z.class);
        c1335z.getClass();
        c1335z.setComponentValue(160, z4 ? c.VALUE_ON : c.VALUE_OFF);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups", type = 2)
    public static String p(int i10) {
        return ((I) Z.a.a().v(I.class)).getComponentValue(i10);
    }

    @JacocoIgnore(ignore = false, key = "isVideoModeSupportFastMotion", type = 0)
    public static void p0(boolean z4) {
        Z.a.a().t(C1283A.class).ifPresent(new O(z4, 1));
    }

    public static boolean q() {
        return Z.a.a().g("pref_mic_state", true);
    }

    public static void q0(int i10, String str) {
        ((D) Z.a.a().v(D.class)).setComponentValue(i10, str);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public static boolean r() {
        return Z.a.a().g("pref_motion_detection_state", false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportLiveShot", type = 0)
    public static void r0(boolean z4) {
        if (s2.p()) {
            ((G) Z.a.a().v(G.class)).h(z4);
        }
    }

    public static String s(int i10) {
        U u10 = (U) Z.a.a().v(U.class);
        String str = u10.b;
        return str != null ? str : u10.getComponentValue(i10);
    }

    public static void s0(boolean z4) {
        W0 w0A = Z.a.a();
        w0A.m("pref_mic_state", z4);
        w0A.b();
    }

    @JacocoForceIgnore
    public static int t(int i10, int i11) {
        return a(i10, i11, ((C1297f0) Z.a.a().v(C1297f0.class)).getComponentValue(i11));
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public static void t0(boolean z4) {
        W0 w0A = Z.a.a();
        w0A.m("pref_motion_detection_animator", z4);
        w0A.b();
    }

    @JacocoIgnore(ignore = false, key = "isSupportSkinColor", type = 2)
    public static String u() {
        C0996g c0996gP = F3.f.T().P();
        return c0996gP != null && c0996gP.B0(d6.s.f21251K0.b()) ? Z.a.a().l("pref_skin_color_type_key", SessionDescription.SUPPORTED_SDP_VERSION) : SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public static void u0(boolean z4) {
        W0 w0A = Z.a.a();
        w0A.f();
        w0A.m("pref_motion_detection_state", z4);
        w0A.b();
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperViewfinderForStreet", type = 2)
    public static boolean v() {
        return !"-1.0".equals((L.m(L.f15593a) && C0998h.Q2()) ? ((C1305j0) Z.a.a().v(C1305j0.class)).getComponentValue(225) : "-1.0");
    }

    public static void v0(boolean z4) {
        W0 w0A = Z.a.a();
        w0A.f();
        w0A.m("pref_play_tone_on_capture_start_key", z4);
        w0A.b();
    }

    public static boolean w(int i10) {
        return TextUtils.equals(((C1297f0) Z.a.a().v(C1297f0.class)).getComponentValue(i10), "6,60");
    }

    @JacocoIgnore(ignore = false, key = "isSupportSkinColor", type = 2)
    public static void w0(String str) {
        C0996g c0996gP = F3.f.T().P();
        if (c0996gP == null || !c0996gP.B0(d6.s.f21251K0.b())) {
            return;
        }
        W0 w0A = Z.a.a();
        w0A.f();
        w0A.q("pref_skin_color_type_key", str);
        w0A.b();
    }

    public static boolean x() {
        C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
        if (c1293d0.isEmpty()) {
            return false;
        }
        return c1293d0.v();
    }

    public static void x0(boolean z4) {
        W0 w0A = Z.a.a();
        w0A.m("pref_slow_motion_menu", z4);
        w0A.b();
    }

    public static boolean y() {
        C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
        if (c1293d0.isEmpty()) {
            return false;
        }
        return c1293d0.r();
    }

    public static void y0(int i10) {
        if (f0(i10)) {
            ((C1297f0) Z.a.a().v(C1297f0.class)).reset(i10);
        }
    }

    public static boolean z(int i10) {
        return TextUtils.equals(((C1297f0) Z.a.a().v(C1297f0.class)).getComponentValue(i10), "8,120");
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperViewfinderForStreet", type = 2)
    public static void z0(String str) {
        if (L.m(L.f15593a)) {
            ((C1305j0) Z.a.a().v(C1305j0.class)).setComponentValue(225, str);
        }
    }
}
