package com.android.camera.data.data;

import A.N2;
import A.O;
import A.P;
import A3.C0734v0;
import A3.D1;
import P5.C0996g;
import P5.C0998h;
import V1.A;
import Xb.C1113c;
import Xb.I;
import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.text.TextUtils;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import b0.C1291c0;
import b0.C1292d;
import b0.C1298g;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.util.ab;
import d6.C2215h;
import d6.J;
import d6.K;
import defpackage.C0491;
import e0.C2250a;
import ec.e;
import j4.C2792a;
import j6.C2801f;
import java.util.Arrays;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
@JacocoForceIgnore
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f12820a = {0, 2, 4, 6};

    public static boolean A(int i10) {
        return ((C2250a) Z.a.f().v(C2250a.class)).g(i10);
    }

    public static void A0(String str) {
        if (n().equals(str)) {
            return;
        }
        ((e0.e) Z.a.f().v(e0.e.class)).i(str);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean B(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (D.a.b()) {
            c3593b.a0();
            if (j.E(i10)) {
                return false;
            }
        }
        if (C2792a.g()) {
            return false;
        }
        return a();
    }

    public static void B0(int i10, boolean z4) {
        if (m0(i10)) {
            ((e0.j) Z.a.f().v(e0.j.class)).j(i10, z4);
        }
    }

    public static boolean C() {
        if (Z.a.f().M()) {
            return false;
        }
        return Z.a.f().g("pref_camera_asd_night_key", true);
    }

    @JacocoIgnore(ignore = false, key = "isSupportHandGesture", type = 0)
    public static boolean C0() {
        return ((e0.d) Z.a.f().v(e0.d.class)).f21545a;
    }

    @JacocoIgnore(ignore = false, key = "supportLyingDirectHint", type = 0)
    public static boolean D() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.u6() && Z.a.f().g("pref_camera_lying_tip_switch_key", false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportBluetoothHeadsetMic", type = 0)
    public static void D0(boolean z4) {
        P.i("pref_earphone_key", z4);
    }

    public static boolean E() {
        e0.q qVarF = Z.a.f();
        return ((e0.b) Z.a.f().v(e0.b.class)).g(qVarF.B(qVarF.f21573r));
    }

    public static long E0() {
        e0.q qVarF = Z.a.f();
        qVarF.f();
        long j10 = Z.a.f().j("open_camera_fail_key", 0L) + 1;
        qVarF.p(j10, "open_camera_fail_key");
        qVarF.b();
        return j10;
    }

    @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
    public static boolean F(int i10) {
        C0996g c0996gP = F3.f.T().P();
        if ((Z.a.f().O() || !(C3594c.f29863i || C0998h.b2(c0996gP))) && !h.A0(i10)) {
            return (c0996gP != null && (c0996gP.h() & 1) != 0 && i10 == 163) || (c0996gP != null && (c0996gP.h() & 256) != 0 && i10 == 171) || (C0998h.q1(c0996gP) && L.m(i10));
        }
        return false;
    }

    public static void F0(boolean z4) {
        e0.q qVarF = Z.a.f();
        qVarF.f();
        qVarF.m("pref_camera_recordlocation_key", z4);
        qVarF.b();
        q3.b.j().f(z4);
    }

    public static boolean G() {
        return Z.a.f().g("pref_cv_watermark_time", true);
    }

    @JacocoIgnore(ignore = false, key = "isSupportDepthExpand", type = 2)
    public static boolean H() {
        if (Z.a.f().M() || Z.a.f().K()) {
            return false;
        }
        return Z.a.f().g("pref_camera_depth_expand_key", true);
    }

    public static boolean I() {
        return Z.a.f().g("pref_camera_dual_enable_key", true);
    }

    public static boolean J() {
        return Z.a.f().g("pref_front_mirror_boolean_key", true);
    }

    @JacocoIgnore(ignore = false, key = "isSupportGradienter", type = 0)
    public static boolean K() {
        e0.q qVarF = Z.a.f();
        return ((e0.c) Z.a.f().v(e0.c.class)).g(qVarF.B(qVarF.f21573r));
    }

    @JacocoIgnore(ignore = false, key = "isSupportHandGesture", type = 0)
    public static boolean L() {
        return ((e0.d) Z.a.f().v(e0.d.class)).g();
    }

    public static boolean M() {
        return Z.a.f().l("pref_camera_image_format_key", Global.getApplication().getResources().getString(O9.f.pref_image_format_jpg)).equals(Global.getApplication().getResources().getString(O9.f.pref_image_format_heif));
    }

    public static boolean N() {
        if (C0998h.W1(F3.f.T().P())) {
            return Z.a.f().g("pref_camera_high_quality_preferred_key", true);
        }
        return true;
    }

    @JacocoIgnore(ignore = false, key = "isVideoModeSupportFastMotion", type = 0)
    public static boolean O(int i10) {
        if (i10 != 169) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.h1();
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean P(int i10, boolean z4) {
        if (!k0(i10) || l0(i10)) {
            return false;
        }
        C1298g c1298g = (C1298g) Z.a.a().v(C1298g.class);
        C1292d c1292d = (C1292d) Z.a.a().v(C1292d.class);
        if (C2792a.g()) {
            return true;
        }
        c1292d.h();
        if (z4 || !c1298g.isSwitchOn(i10)) {
            return z4 && !c1292d.j(i10);
        }
        return true;
    }

    public static boolean Q() {
        return true;
    }

    public static boolean R(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.b1(Z.a.f().z());
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportOCR", type = 0)
    public static boolean S() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.G0() && L.f15593a == 163 && Z.a.f().I() && Z.a.f().O() && !Q1.e.c().d() && !C3290b.Y() && Z.a.f().g("pref_camera_ocr_enabled", true);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public static boolean T() {
        return Z.a.f().g("pref_audio_map_key", true);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedPeakingMF", type = 0)
    public static boolean U(int i10) {
        boolean zG = Z.a.f().g("pref_camera_exposure_feedback", false);
        if (i10 != 164) {
            if (i10 == 167) {
                return Z.a.f().g("pref_camera_exposure_feedback_photo_key", zG);
            }
            if (i10 != 180) {
                return false;
            }
        }
        return Z.a.f().g("pref_camera_exposure_feedback_video_key", zG);
    }

    @JacocoIgnore(ignore = false, key = "isSupportHistogram", type = 2)
    public static boolean V(int i10) {
        boolean zG = Z.a.f().g("pref_camera_pro_video_histogram", true);
        if (i10 != 164) {
            if (i10 == 167) {
                return Z.a.f().g("pref_camera_pro_video_histogram_photo_key", zG);
            }
            if (i10 != 180) {
                return false;
            }
        }
        return Z.a.f().g("pref_camera_pro_video_histogram_video_key", zG);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedPeakingMF", type = 0)
    public static boolean W(int i10) {
        boolean zG = Z.a.f().g("pref_camera_peak_key", false);
        if (i10 != 164) {
            if (i10 == 167) {
                return Z.a.f().g("pref_camera_peak_photo_key", zG);
            }
            if (i10 != 180) {
                return false;
            }
        }
        return Z.a.f().g("pref_camera_peak_video_key", zG);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedVideoLogFormat", type = 2)
    public static boolean X(int i10) {
        if (i10 == 164) {
            return Z.a.f().g("pref_camera_pro_video_log_format_cinemaster", false);
        }
        if (i10 != 180) {
            return false;
        }
        return Z.a.f().g("pref_camera_pro_video_log_format", false);
    }

    public static boolean Y() {
        return Z.a.f().g("pref_camera_recordlocation_key", false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSdsrCapture", type = 2)
    public static boolean Z() {
        if (Z.a.f().M() || D9.a.b()) {
            return false;
        }
        return Z.a.f().g("pref_camera_sdsr_key", C2801f.a());
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean a() {
        return Z.a.f().O() && Z.a.f().g("pref_intelligent_noise_reduction_key", false);
    }

    public static boolean a0() {
        return Z.a.f().g("pref_camera_near_range_fallback_key", true) && !C3290b.Z();
    }

    public static String b() {
        return Z.a.f().l("pref_camera_antibanding_key", h.o());
    }

    public static boolean b0(int i10) {
        return Z.a.f().g(!L.e(i10) ? "pref_camera_tele_fallback_for_video_key" : "pref_camera_tele_fallback_for_capture_key", Z.a.f().g("pref_camera_tele_fallback_key", true));
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public static String c() {
        return Z.a.f().l("pref_camera_handle_button", Global.getApplication().getResources().getStringArray(O9.a.pref_camera_handle_function_customize_button_entryvalues)[0]);
    }

    public static boolean c0(boolean z4) {
        Log.d("GlobalUtil", O.b("isFromThirdParty  ", z4), new Object[0]);
        return Z.a.f().g("pref_camera_confirm_location_shown_key", !z4);
    }

    @NonNull
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public static String d() {
        return Z.a.f().l("pref_camera_handle_ring", Global.getApplication().getResources().getString(O9.f.camera_handle_customize_zoom_value_common));
    }

    @JacocoIgnore(ignore = false, key = "isSupportSpeechShutter", type = 0)
    public static boolean d0(int i10) {
        return ((Boolean) Z.a.f().t(e0.f.class).map(new D1(i10, 2)).orElse(Boolean.FALSE)).booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public static String e() {
        return Z.a.f().l("pref_camera_handle_snap", Global.getContext().getResources().getStringArray(O9.a.pref_camera_handle_function_customize_snap_entryvalues)[0]);
    }

    public static boolean e0() {
        if (Z.a.f().M() || Z.a.f().K()) {
            return false;
        }
        return Z.a.f().g("pref_camera_super_moon_key", true);
    }

    public static String f(String str) {
        str.getClass();
        switch (str) {
            case "custom_shutter_custom1":
                return Z.a.f().l("pref_shutter_shutter_style_1", "");
            case "custom_shutter_custom2":
                return Z.a.f().l("pref_shutter_shutter_style_2", "");
            case "custom_shutter_custom3":
                return Z.a.f().l("pref_shutter_shutter_style_3", "");
            case "custom_shutter_custom4":
                return Z.a.f().l("pref_shutter_shutter_style_4", "");
            default:
                return "";
        }
    }

    public static boolean f0() {
        return Z.a.f().g("pref_super_night_force_disabled", false);
    }

    public static String g() {
        String strL = Z.a.f().l("pref_custom_watermark_time", "");
        return (TextUtils.isEmpty(strL) || strL.length() <= 14) ? strL : strL.substring(0, 14);
    }

    public static boolean g0(int i10) {
        if (i10 == 173) {
            return false;
        }
        return f0();
    }

    public static ec.e h(boolean z4) {
        boolean zB = I.b(Global.getApplication());
        return z4 ? ec.e.f21671c.equals(p()) ? zB ? ec.e.f21673g : ec.e.e : zB ? ec.e.f21674h : ec.e.f21672f : o();
    }

    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    public static boolean h0() {
        return !((C1291c0) Z.a.a().v(C1291c0.class)).g() || Z.a.f().f21564i.f21549a;
    }

    public static boolean i() {
        return Z.a.f().O() && Z.a.f().g("pref_earphone_key", false);
    }

    @JacocoIgnore(ignore = false, key = "supportSuspendShutter", type = 0)
    public static boolean i0(int i10) {
        return Z.a.f().f21565j.j(i10);
    }

    public static boolean j() {
        return Z.a.f().O() && Z.a.f().g("pref_karaoke_key", false);
    }

    public static boolean j0() {
        return ((e0.h) Z.a.f().v(e0.h.class)).g();
    }

    @JacocoIgnore(ignore = false, key = "isSupportedSwitchZoomButton", type = 0)
    public static String k() {
        return Z.a.f().l("pref_camera_main_back_default_focal", "");
    }

    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    public static boolean k0(int i10) {
        if (m0(i10)) {
            boolean zM0 = m0(i10);
            if (((e0.j) Z.a.f().v(e0.j.class)).h(i10) && zM0) {
                return true;
            }
        }
        return false;
    }

    public static int[] l() {
        String strL = Z.a.f().l("pref_camera_sort_modes_key", "");
        return !strL.isEmpty() ? Arrays.stream(strL.substring(1, strL.length() - 1).split(ab.b)).mapToInt(new n()).toArray() : new int[0];
    }

    public static boolean l0(int i10) {
        return ((e0.j) Z.a.f().v(e0.j.class)).i(i10);
    }

    public static ec.e m() {
        String strL = Z.a.f().l("pref_watermark_punch_in_position_key", String.valueOf(I.b(Global.getApplication()) ? ec.e.f21673g : ec.e.e));
        ec.e.b.getClass();
        return e.a.a(strL);
    }

    public static boolean m0(int i10) {
        return l0(i10) || ((C2250a) Z.a.f().v(C2250a.class)).isSwitchOn(i10);
    }

    public static String n() {
        e0.q qVarF = Z.a.f();
        qVarF.B(qVarF.f21573r);
        return ((e0.e) Z.a.f().v(e0.e.class)).g();
    }

    public static boolean n0() {
        return Z.a.f().g("pref_camera_ultra_wide_ldc_key", true);
    }

    public static ec.e o() {
        String strL = Z.a.f().l("pref_watermark_device_position_key", I.b(Global.getApplication()) ? String.valueOf(ec.e.f21674h) : String.valueOf(ec.e.f21672f));
        ec.e.b.getClass();
        return e.a.a(strL);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean o0(int i10, int i11) {
        boolean z4;
        boolean z7;
        boolean zK = Z.a.f().K();
        if (Z.a.f().O()) {
            if (zK) {
                boolean z10 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.e.K1()) {
                    z4 = false;
                    z7 = z4;
                } else if (i10 == 162) {
                    if (i11 == -1) {
                        i11 = F3.f.T().f2680a.f2662a;
                    }
                    C0996g c0996gO = F3.f.T().O(i11);
                    if (C0998h.q0(c0996gO) || C0998h.s0(c0996gO)) {
                        if (c0996gO == null) {
                            if (i11 == F3.f.T().d() || i11 == F3.f.T().x() || i11 == F3.f.T().m()) {
                                boolean z11 = j.m() == 0;
                                boolean z12 = j.m() == 60;
                                z4 = (!C0998h.q0(c0996gO) || C0998h.s0(c0996gO)) ? (!C0998h.s0(c0996gO) || C0998h.q0(c0996gO)) ? C0998h.q0(c0996gO) && C0998h.s0(c0996gO) && !z11 && !z12 : !z12 : !z11;
                                z7 = true;
                            }
                            z4 = true;
                        } else {
                            if (c0996gO.f7097F1 == null) {
                                J<CameraCharacteristics.Key<Integer[]>> j10 = C2215h.f21029f0;
                                if (c0996gO.B0(j10.b())) {
                                    Integer[] numArr = (Integer[]) K.g(c0996gO.d, j10, 57005);
                                    c0996gO.f7097F1 = Boolean.valueOf(numArr != null && numArr.length % 2 == 0);
                                } else {
                                    c0996gO.f7097F1 = Boolean.FALSE;
                                }
                            }
                            if (c0996gO.f7097F1.booleanValue()) {
                                if (c0996gO.j0(i11)) {
                                    boolean z13 = j.m() == 0;
                                    boolean z14 = j.m() == 60;
                                    if (!v.P(i10)) {
                                        if (C0998h.K3(i11, 30, c0996gO) && !C0998h.K3(i11, 60, c0996gO)) {
                                            z4 = !z13;
                                        } else if (C0998h.K3(i11, 60, c0996gO) && !C0998h.K3(i11, 30, c0996gO)) {
                                            z4 = !z14;
                                        } else if (!C0998h.K3(i11, 30, c0996gO) || !C0998h.K3(i11, 60, c0996gO) || z13 || z14) {
                                        }
                                        z7 = true;
                                    }
                                }
                                z4 = true;
                            }
                        }
                    }
                    z7 = z4;
                }
            }
        }
        return Z.a.f().g("pref_camera_dynamic_frame_rate_key", true) && z7 && !z4;
    }

    public static ec.e p() {
        String strL = Z.a.f().l("pref_watermark_regular_device_time_position_key", String.valueOf(ec.e.d));
        ec.e.b.getClass();
        return e.a.a(strL);
    }

    public static boolean p0() {
        String string = Global.getApplication().getString(O9.f.pref_camera_watermark_cv_background_color_white_values);
        return string.equals(Z.a.f().l("pref_watermark_cv_background_color_key", string));
    }

    public static ec.e q() {
        String strL = Z.a.f().l("pref_watermark_time_position_key", I.b(Global.getApplication()) ? String.valueOf(ec.e.f21672f) : String.valueOf(ec.e.f21674h));
        ec.e.b.getClass();
        return e.a.a(strL);
    }

    public static boolean q0() {
        return Z.a.f().l("pref_camera_watermark_type_key", "").equals("watermark_leica_100th");
    }

    @JacocoForceIgnore
    public static float r(Context context, int i10, float f10) {
        TypedValue typedValue = new TypedValue();
        try {
            context.getResources().getValue(i10, typedValue, true);
            return typedValue.getFloat();
        } catch (Exception unused) {
            Log.e("GlobalUtil", A.b(i10, new StringBuilder("Missing resource ")), new Object[0]);
            return f10;
        }
    }

    public static boolean r0() {
        String string = Global.getApplication().getString(O9.f.pref_camera_watermark_cv_background_color_white_values);
        return string.equals(Z.a.f().l("pref_watermark_leica_limited_background_color_key", string));
    }

    public static int s() {
        if (!N()) {
            return 6;
        }
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        long j10 = C2801f.f23014a;
        C0491 c0491 = c3593b.e;
        return j10 < 6 ? c0491.C0() : c0491.B0();
    }

    public static boolean s0() {
        String strL = Z.a.f().l("pref_camera_watermark_type_key", "watermark_off");
        return strL.equals("watermark_westcoast") || strL.equals("watermark_westcoast3_evil_queen") || strL.equals("watermark_westcoast3_snow_white");
    }

    @JacocoForceIgnore
    public static String t() {
        String strValueOf = String.valueOf(1);
        String strL = Z.a.f().l("pref_qc_camera_sharpness_key", strValueOf);
        String[] stringArray = Global.getApplication().getResources().getStringArray(O9.a.pref_camera_sharpness_entryvalues);
        if (strValueOf.equals(strL) || C1113c.c(strL, stringArray)) {
            return strL;
        }
        Log.e("GlobalUtil", N2.g("reset invalid sharpness ", strL), new Object[0]);
        e0.q qVarF = Z.a.f();
        qVarF.f();
        qVarF.r("pref_qc_camera_sharpness_key");
        qVarF.b();
        return strValueOf;
    }

    public static void t0(boolean z4) {
        P.i("pref_first_guide_location_shown_key", z4);
    }

    public static String u() {
        return Z.a.f().l("pref_shutter_button_type_key", "custom_shutter_default");
    }

    public static void u0(boolean z4) {
        P.i("pref_camera_confirm_location_shown_key", z4);
    }

    public static int v(int i10, C0996g c0996g) {
        int i11;
        if (i10 == 163 || i10 == 228 || i10 == 167) {
            if (Z.a.f().K() && !C0998h.Z0(c0996g)) {
                return 0;
            }
            i11 = 1;
        } else if (i10 != 173) {
            i11 = i10 == 171 ? 2 : -1;
        } else {
            if (Z.a.f().K() && !C0998h.Z0(c0996g)) {
                return 0;
            }
            i11 = 0;
        }
        if (c0996g == null) {
            return 0;
        }
        if (c0996g.f7101F5 == null) {
            J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f20974T2;
            if (c0996g.B0(j10.b())) {
                c0996g.f7101F5 = (int[]) K.g(c0996g.d, j10, 47806);
            }
        }
        int[] iArr = c0996g.f7101F5;
        if (iArr == null || i11 < 0 || iArr.length <= i11) {
            return 0;
        }
        return iArr[i11];
    }

    public static void v0(String str, String str2) {
        str.getClass();
        switch (str) {
            case "custom_shutter_custom1":
                e0.q qVarF = Z.a.f();
                qVarF.f();
                qVarF.q("pref_shutter_shutter_style_1", str2);
                qVarF.b();
                break;
            case "custom_shutter_custom2":
                e0.q qVarF2 = Z.a.f();
                qVarF2.f();
                qVarF2.q("pref_shutter_shutter_style_2", str2);
                qVarF2.b();
                break;
            case "custom_shutter_custom3":
                e0.q qVarF3 = Z.a.f();
                qVarF3.f();
                qVarF3.q("pref_shutter_shutter_style_3", str2);
                qVarF3.b();
                break;
            case "custom_shutter_custom4":
                e0.q qVarF4 = Z.a.f();
                qVarF4.f();
                qVarF4.q("pref_shutter_shutter_style_4", str2);
                qVarF4.b();
                break;
        }
    }

    public static ec.e w(boolean z4) {
        boolean zB = I.b(Global.getApplication());
        return z4 ? ec.e.f21671c.equals(p()) ? zB ? ec.e.e : ec.e.f21673g : zB ? ec.e.f21672f : ec.e.f21674h : q();
    }

    public static void w0(boolean z4) {
        if (Z.a.f().K()) {
            return;
        }
        e0.q qVarF = Z.a.f();
        ((e0.b) Z.a.f().v(e0.b.class)).h(qVarF.B(qVarF.f21573r), z4);
    }

    public static int x() {
        e0.q qVarF = Z.a.f();
        if (qVarF.f21578w) {
            return Global.getApplication().getColor(Z9.a.tint_color_lc_red);
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        return qVarF.i("pref_tint_color", c3593b.v1() ? Global.getApplication().getColor(Z9.a.tint_color_red_depth2) : Global.getApplication().getColor(Z9.a.tint_color_yellow_depth2));
    }

    @JacocoIgnore(ignore = false, key = "isSupportGradienter", type = 0)
    public static void x0(boolean z4) {
        if (Z.a.f().K()) {
            return;
        }
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.A3()) {
            e0.q qVarF = Z.a.f();
            ((e0.c) Z.a.f().v(e0.c.class)).h(qVarF.B(qVarF.f21573r), z4);
        }
    }

    public static String y(boolean z4) {
        return z4 ? Global.getContext().getString(O9.f.pref_camera_volumekey_function_entryvalue_shutter) : Z.a.f().l("pref_camera_volume_function_shutter_category_key", "mutex").equals("mutex") ? Z.a.f().l("pref_camera_volume_function_not_shutter_category_key", Global.getContext().getString(O9.f.pref_camera_volumekey_function_entryvalue_timer)) : Z.a.f().l("pref_camera_volume_function_shutter_category_key", Global.getContext().getString(O9.f.pref_camera_volumekey_function_entryvalue_shutter));
    }

    public static void y0(boolean z4) {
        Z.a.f().t(e0.e.class).ifPresent(new C0734v0(z4, 2));
    }

    public static String z() {
        return Z.a.f().l("pref_camera_watermark_type_key", "watermark_off");
    }

    @JacocoIgnore(ignore = false, key = "isSupportedVideoLogFormat", type = 2)
    public static void z0(int i10, boolean z4) {
        if (i10 == 164) {
            Z.a.f().m("pref_camera_pro_video_log_format_cinemaster", z4);
        } else {
            if (i10 != 180) {
                return;
            }
            Z.a.f().m("pref_camera_pro_video_log_format", z4);
        }
    }
}
