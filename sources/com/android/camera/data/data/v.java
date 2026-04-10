package com.android.camera.data.data;

import A.B2;
import A.C0561g;
import P5.C0996g;
import P5.C0998h;
import Xb.I;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import b0.J;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import e0.C2250a;
import f0.C2289B;
import f0.C2291D;
import f0.C2292E;
import f0.C2299a;
import f0.C2300b;
import f0.C2302d;
import f0.C2303e;
import f0.C2304f;
import f0.C2310l;
import f0.C2311m;
import f0.C2312n;
import f0.C2318u;
import f0.C2321x;
import f0.O;
import f0.S;
import f0.W;
import f0.Y;
import f0.e0;
import f0.g0;
import f0.h0;
import f0.i0;
import f0.l0;
import f0.o0;
import f0.q0;
import f0.u0;
import java.util.function.Function;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
@JacocoForceIgnore
public final class v {
    public static boolean A() {
        e0.q qVarF = Z.a.f();
        return ((O) Z.a.i().v(O.class)).isSwitchOn(qVarF.B(qVarF.f21573r));
    }

    public static void B() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.A();
    }

    @JacocoIgnore(ignore = false, key = "isCloseFocusSupport", type = 2)
    public static boolean C(int i10) {
        return ((C2318u) Z.a.i().v(C2318u.class)).isSwitchOn(i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public static boolean D() {
        if (!d0()) {
            return false;
        }
        C2321x c2321x = (C2321x) Z.a.i().v(C2321x.class);
        return (c2321x.getComponentValue(171).equals(SessionDescription.SUPPORTED_SDP_VERSION) || c2321x.getComponentValue(171).equals("1000")) ? false : true;
    }

    public static boolean E() {
        return ((C2292E) Z.a.i().v(C2292E.class)).f21760i;
    }

    @JacocoIgnore(ignore = false, key = "isSupportLofic", type = 2)
    public static boolean F(int i10) {
        return ((S) Z.a.i().v(S.class)).isSwitchOn(i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMacroMode", type = 0)
    public static boolean G(int i10) {
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.M3() || !Z.a.f().I() || 163 != i10) {
            return false;
        }
        Y y10 = (Y) Z.a.i().v(Y.class);
        return "AUTO".equals(y10.getComponentValue(i10)) && y10.f21775a == 1;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMacroMode", type = 0)
    public static boolean H(int i10) {
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.M3() || !Z.a.f().I() || 163 != i10) {
            return false;
        }
        Y y10 = (Y) Z.a.i().v(Y.class);
        return "AUTO".equals(y10.getComponentValue(i10)) && y10.b;
    }

    public static boolean I(int i10) {
        return J.j(i10) ? ((J) Z.a.a().v(J.class)).isSwitchOn(i10) : ((W) Z.a.i().v(W.class)).isSwitchOn(i10);
    }

    public static boolean J(@NonNull Context context) {
        int iL = l(context);
        return iL == 5 || iL == 6;
    }

    @JacocoIgnore(ignore = false, key = "supportProVideo", type = 0)
    public static boolean K() {
        return Z.a.i().g("pref_pro_video_recording_simple", false);
    }

    public static boolean L(int i10) {
        return ((e0) Z.a.i().v(e0.class)).isSwitchOn(i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSmartCompositon", type = 2)
    public static boolean M(int i10) {
        return ((C2299a) Z.a.i().v(C2299a.class)).isSwitchOn(i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSpeechShutter", type = 0)
    @Deprecated
    public static boolean N() {
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        g0 g0Var = (g0) Z.a.i().v(g0.class);
        return "on".equals(g0Var.getComponentValue(iB)) && g0Var.f21842a;
    }

    public static boolean O(int i10) {
        return ((h0) Z.a.i().v(h0.class)).isSwitchOn(i10);
    }

    public static boolean P(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.Q0()) {
            return !n(i10).equals("off");
        }
        i0 i0Var = (i0) Z.a.i().v(i0.class);
        i0Var.getClass();
        if (!c3593b.e.z4()) {
            return false;
        }
        o.R(i10);
        if (i0Var.f21846a) {
            return c.VALUE_ON.equals(i0Var.getComponentValue(i10));
        }
        return false;
    }

    public static boolean Q(int i10) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.Q0()) {
            return "normal".equals(n(i10));
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperMoonMode", type = 0)
    public static boolean R() {
        C2300b c2300b = (C2300b) Z.a.i().v(C2300b.class);
        if (c2300b.f21783h == 188) {
            H.m mVar = c2300b.f21781f;
            if (mVar != null && mVar.b == 12 && !TextUtils.equals(mVar.f3225a, "super_moon_reset")) {
                return true;
            }
            H.m mVar2 = c2300b.f21782g;
            if (mVar2 != null && mVar2.b == 12 && !TextUtils.equals(mVar2.f3225a, "super_moon_reset")) {
                return true;
            }
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportedSuperNightScene", type = 0)
    public static boolean S() {
        return Z.a.i().g("pref_camera_super_night_mode", false);
    }

    public static boolean T() {
        if (C3290b.Y()) {
            return false;
        }
        return Z.a.i().g("pref_super_night_video", false);
    }

    public static boolean U() {
        return ((C2310l) Z.a.i().v(C2310l.class)).b == 3;
    }

    public static boolean V() {
        e0 e0Var = (e0) Z.a.i().v(e0.class);
        return e0Var.b && (e0Var.f21827a & 1) != 0;
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoMasterFilter", type = 2)
    public static boolean W() {
        e0.q qVarF = Z.a.f();
        return J.j(qVarF.B(qVarF.f21573r)) ? !((J) Z.a.a().v(J.class)).isEmpty() : !((W) Z.a.i().v(W.class)).isEmpty();
    }

    @JacocoIgnore(ignore = false, key = "isSupportSmartCompositon", type = 2)
    public static boolean X(int i10, C0996g c0996g) {
        return !Z.a.f().K() && i10 == 163 && c0996g != null && C0998h.M2(c0996g);
    }

    public static boolean Y() {
        e0 e0Var = (e0) Z.a.i().v(e0.class);
        return e0Var.k() && e0Var.f21827a == 3;
    }

    public static boolean Z() {
        e0 e0Var = (e0) Z.a.i().v(e0.class);
        e0Var.getClass();
        return C3290b.Z() && (e0Var.f21827a & 1) != 0;
    }

    public static void a(int i10) {
        Log.d("RunningUtil", A.S.g(15, new StringBuilder("clearRetainZoom = ")), new Object[0]);
        h.l(i10).g(i10);
    }

    public static boolean a0() {
        return (((e0) Z.a.i().v(e0.class)).f21827a & 1) != 0;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAmbientLighting", type = 2)
    public static String b(int i10) {
        return ((C2304f) Z.a.i().v(C2304f.class)).getComponentValue(i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
    public static boolean b0() {
        return !((C2310l) Z.a.i().v(C2310l.class)).isEmpty();
    }

    @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
    public static String c() {
        return ((C2310l) Z.a.i().v(C2310l.class)).getComponentValue(171);
    }

    public static boolean c0() {
        return ((C2310l) Z.a.i().v(C2310l.class)).b >= 2;
    }

    public static int d() {
        return ((l0) Z.a.i().v(l0.class)).h();
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public static boolean d0() {
        return !C3290b.Z() && ((C2321x) Z.a.i().v(C2321x.class)).f21984c;
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public static String e() {
        if (d0()) {
            return ((C2321x) Z.a.i().v(C2321x.class)).getComponentValue(171);
        }
        ((C2321x) Z.a.i().v(C2321x.class)).getClass();
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    public static boolean e0() {
        return Z.a.i().g("pref_camera_tilt_shift_mode", false) && !C3290b.Z();
    }

    public static Rect f() {
        return C3290b.p(((Integer) Z.a.i().t(u0.class).map(new C0561g(12)).orElse(0)).intValue());
    }

    public static boolean f0() {
        return Z.a.i().g("pref_camera_timer_burst", false);
    }

    public static C2289B g() {
        return (C2289B) Z.a.i().v(C2289B.class);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehAdjust", type = 2)
    public static boolean g0() {
        return (p() == 0.0f || Z.a.i().i("pref_video_bokeh_color_retention_mode_key", 0) == 0) ? false : true;
    }

    public static Rect h() {
        boolean z4 = C3593b.f29847h;
        return C3290b.p(((Integer) Z.a.i().t(u0.class).map(new a2.h(C3593b.C0436b.f29857a.o0(), 1)).orElse(0)).intValue());
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static boolean h0(int i10) {
        return ((o0) Z.a.i().v(o0.class)).isSwitchOn(i10);
    }

    public static Rect i() {
        boolean z4 = C3593b.f29847h;
        final boolean zO0 = C3593b.C0436b.f29857a.o0();
        return C3290b.t(((Integer) Z.a.i().t(u0.class).map(new Function() { // from class: com.android.camera.data.data.u
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((u0) obj).a(zO0));
            }
        }).orElse(0)).intValue());
    }

    public static String i0() {
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        C2292E c2292e = (C2292E) Z.a.i().v(C2292E.class);
        return c2292e.f21760i ? c2292e.f21759h : c2292e.getComponentValue(iB);
    }

    public static float j(float f10) {
        int length;
        e0 e0Var = (e0) Z.a.i().v(e0.class);
        float[] fArr = e0Var.d;
        if (fArr == null || (length = fArr.length) < 6) {
            return f10;
        }
        for (int i10 = 3; i10 <= length - 3; i10 += 2) {
            float[] fArr2 = e0Var.d;
            if (f10 < fArr2[i10]) {
                int i11 = i10 - 2;
                return f10 == fArr2[i11] ? fArr2[i10 - 1] : e0Var.i(f10, i11);
            }
        }
        return e0Var.f21831h ? e0Var.i(f10, length - 5) : f10;
    }

    public static void j0() {
        Log.d("RunningUtil", A.S.g(15, new StringBuilder("resetRetainZoom = ")), new Object[0]);
        Z.a.i().r("pref_camera_zoom_running_key");
        if (C3294f.t() || C3294f.w()) {
            Z.a.i().r(c.getKey4ExternalScreen("pref_camera_zoom_running_key"));
        }
    }

    public static float[] k() {
        return ((e0) Z.a.i().v(e0.class)).e;
    }

    @JacocoIgnore(ignore = false, key = "supportAiEnhancedVideo", type = 2)
    public static void k0(int i10, boolean z4) {
        C2303e c2303e = (C2303e) Z.a.i().v(C2303e.class);
        c2303e.getClass();
        c2303e.setComponentValue(i10, z4 ? c.VALUE_ON : c.VALUE_OFF);
    }

    public static int l(@NonNull Context context) {
        int i10 = I.b(context) ? 4 : 3;
        int i11 = Z.a.i().i("pref_panorana_move_direction_key", i10);
        boolean z4 = C3593b.f29847h;
        return (C3593b.C0436b.f29857a.e.b4() || i11 == 4 || i11 == 3) ? i11 : i10;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAmbientLighting", type = 2)
    public static void l0(boolean z4) {
        if (Z.a.i().g("pref_ambient_light_desc_tip_enable", false) != z4) {
            Z.a.i().m("pref_ambient_light_desc_tip_enable", z4);
        }
    }

    public static String m() {
        C2300b c2300b = (C2300b) Z.a.i().v(C2300b.class);
        return c2300b != null ? c2300b.f21785j : "";
    }

    public static void m0(int i10, boolean z4) {
        ((C2312n) Z.a.i().v(C2312n.class)).g(i10, z4);
    }

    public static String n(int i10) {
        return ((C2291D) Z.a.i().v(C2291D.class)).getComponentValue(i10);
    }

    public static void n0(int i10) {
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        O o10 = (O) Z.a.i().v(O.class);
        if (o10.isEmpty()) {
            return;
        }
        Log.d("RunningUtil", B2.e(iB, i10, "setCinematicFlare: mode = ", ", value = "), new Object[0]);
        o10.setComponentValue(iB, String.valueOf(i10));
        ((O) Z.a.i().v(O.class)).g(iB, o10.isSwitchOn(iB));
        o.B0(iB, !o10.isSwitchOn(iB));
    }

    public static float o(String str) {
        return Z.a.i().h("pref_camera_timer_burst_type_".concat(str), 0.0f);
    }

    @JacocoIgnore(ignore = false, key = "isCloseFocusSupport", type = 2)
    public static void o0(int i10, boolean z4) {
        ((C2318u) Z.a.i().v(C2318u.class)).toSwitch(i10, z4);
    }

    public static float p() {
        return Z.a.i().h("pref_video_bokeh_adjust_key", -1.0f);
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public static void p0(String str) {
        ((C2321x) Z.a.i().v(C2321x.class)).setComponentValue(171, str);
        if (SessionDescription.SUPPORTED_SDP_VERSION.equals(str) || "1000".equals(str)) {
            ((q0) Z.a.i().v(q0.class)).reset(171);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean q(int i10) {
        return ((C2302d) Z.a.i().v(C2302d.class)).isSwitchOn(i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportLofic", type = 2)
    public static void q0(int i10) {
        ((S) Z.a.i().v(S.class)).setComponentValue(i10, TtmlNode.TEXT_EMPHASIS_AUTO);
    }

    @JacocoIgnore(ignore = false, key = "supportAiEnhancedVideo", type = 2)
    public static boolean r(int i10) {
        return ((C2303e) Z.a.i().v(C2303e.class)).isSwitchOn(i10);
    }

    public static void r0(boolean z4) {
        Z.a.i().m("pref_video_record_state", z4);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSmartCompositon", type = 2)
    public static boolean s(int i10) {
        return "ai".equals(((C2299a) Z.a.i().v(C2299a.class)).getComponentValue(i10));
    }

    public static void s0(float f10, int i10) {
        StringBuilder sb2 = new StringBuilder("setRetainZoom value = ");
        sb2.append(f10);
        Log.d("RunningUtil", A.S.g(15, sb2), new Object[0]);
        h.l(i10).setComponentValue(i10, Float.toString(f10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
    public static boolean t() {
        if (b0()) {
            return ((C2310l) Z.a.i().v(C2310l.class)).g();
        }
        return false;
    }

    public static void t0(int i10, boolean z4) {
        ((e0) Z.a.i().v(e0.class)).toSwitch(i10, z4);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
    public static boolean u() {
        if (((C2310l) Z.a.i().v(C2310l.class)).b == 1) {
            return ((C2310l) Z.a.i().v(C2310l.class)).g();
        }
        return false;
    }

    public static void u0(int i10, boolean z4) {
        h0 h0Var = (h0) Z.a.i().v(h0.class);
        h0Var.getClass();
        if (i10 == 162 || i10 == 204 || i10 == 214 || i10 == 227) {
            h0Var.setComponentValue(i10, z4 ? c.VALUE_ON : c.VALUE_OFF);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportCarPanningCapture", type = 2)
    public static boolean v(int i10) {
        if (((C2311m) Z.a.i().v(C2311m.class)).f21899a) {
            return ((C2311m) Z.a.i().v(C2311m.class)).isSwitchOn(i10);
        }
        return false;
    }

    public static void v0(int i10, boolean z4) {
        if (!z4) {
            ((C2291D) Z.a.i().v(C2291D.class)).setComponentValue(i10, "off");
        }
        i0 i0Var = (i0) Z.a.i().v(i0.class);
        i0Var.getClass();
        i0Var.setComponentValue(i10, z4 ? c.VALUE_ON : c.VALUE_OFF);
    }

    public static boolean w() {
        return Z.a.i().g("pref_cinemaster_online_state", false);
    }

    public static void w0(boolean z4) {
        Z.a.i().m("pref_super_night_video", z4);
    }

    public static boolean x(int i10) {
        return ((C2312n) Z.a.i().v(C2312n.class)).isSwitchOn(i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static void x0(int i10, boolean z4) {
        o0 o0Var = (o0) Z.a.i().v(o0.class);
        o0Var.getClass();
        if (i10 == 162) {
            o0Var.setComponentValue(i10, z4 ? c.VALUE_ON : c.VALUE_OFF);
        } else {
            o.O(i10);
            o.R(i10);
        }
    }

    public static void y() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.A();
    }

    public static void y0(String str) {
        e0.q qVarF = Z.a.f();
        ((C2292E) Z.a.i().v(C2292E.class)).setComponentValue(qVarF.B(qVarF.f21573r), str);
    }

    public static void z(int i10) {
        if (!((e0.j) Z.a.f().v(e0.j.class)).i(i10)) {
            ((C2250a) Z.a.f().v(C2250a.class)).g(i10);
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
    }
}
