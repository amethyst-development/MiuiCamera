package com.android.camera.fragment.beauty;

import com.android.camera.log.Log;
import com.google.common.base.Ascii;
import java.util.Locale;
import org.apache.poi.ss.formula.ptg.RefPtg;

/* JADX INFO: renamed from: com.android.camera.fragment.beauty.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1497p {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f13709A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f13710B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f13711C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f13712D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f13713E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f13714F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f13715G;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f13717I;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f13719K;
    public int L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13720a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13721c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13724h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13725i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13726j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13727k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f13728l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f13729m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f13730n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f13731o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13732p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13733q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f13734r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f13735s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f13736t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f13737u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f13738v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f13739w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f13740x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f13741y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f13742z;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f13716H = -1000;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f13718J = 2;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int a(String str) {
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1735290593:
                if (str.equals("pref_beauty_body_slim_ratio")) {
                    b = 0;
                }
                break;
            case -1712291241:
                if (str.equals("sub_filter")) {
                    b = 1;
                }
                break;
            case -1592598477:
                if (str.equals("pref_beautify_solid_ratio_key")) {
                    b = 2;
                }
                break;
            case -1584074159:
                if (str.equals("pref_beautify_jelly_lips_ratio_key")) {
                    b = 3;
                }
                break;
            case -1518569458:
                if (str.equals("pref_beauty_butt_slim_ratio")) {
                    b = 4;
                }
                break;
            case -1262324777:
                if (str.equals("pref_beauty_whole_body_slim_ratio")) {
                    b = 5;
                }
                break;
            case -1110975408:
                if (str.equals("pref_beautify_smile_ratio_key")) {
                    b = 6;
                }
                break;
            case -1006315935:
                if (str.equals("pref_beautify_down_head_narrow")) {
                    b = 7;
                }
                break;
            case -982729206:
                if (str.equals("pref_ambient_lighting_type")) {
                    b = 8;
                }
                break;
            case -971944186:
                if (str.equals("pref_beautify_nevus_wipe_switch")) {
                    b = 9;
                }
                break;
            case -897176419:
                if (str.equals("pref_beautify_slim_nose_ratio_key")) {
                    b = 10;
                }
                break;
            case -850350261:
                if (str.equals("pref_beautify_makeups_level_key")) {
                    b = 11;
                }
                break;
            case -536391340:
                if (str.equals("pref_beautify_makeup_male_switch")) {
                    b = 12;
                }
                break;
            case -335791057:
                if (str.equals("pref_beautify_neck_ratio_key")) {
                    b = 13;
                }
                break;
            case -310919472:
                if (str.equals("pref_beautify_lips_ratio_key")) {
                    b = 14;
                }
                break;
            case -297211226:
                if (str.equals("pref_beautify_cheekbone")) {
                    b = 15;
                }
                break;
            case -271212966:
                if (str.equals("pref_beautify_chin_ratio_key")) {
                    b = 16;
                }
                break;
            case -146567779:
                if (str.equals("key_beauty_leg_slim_ratio")) {
                    b = 17;
                }
                break;
            case -142704338:
                if (str.equals("pref_beautify_tooth_white_key")) {
                    b = 18;
                }
                break;
            case -50850767:
                if (str.equals("pref_beautify_temple")) {
                    b = 19;
                }
                break;
            case -39674120:
                if (str.equals("pref_beautify_risorius_ratio_key")) {
                    b = 20;
                }
                break;
            case 2372003:
                if (str.equals("MODE")) {
                    b = 21;
                }
                break;
            case 436976658:
                if (str.equals("pref_beautify_portrait_star")) {
                    b = 22;
                }
                break;
            case 731247797:
                if (str.equals("pref_beautify_whiten_ratio_key")) {
                    b = 23;
                }
                break;
            case 780524732:
                if (str.equals("pref_beautify_jaw")) {
                    b = 24;
                }
                break;
            case 856552187:
                if (str.equals("pref_beautify_hair_puffy_key")) {
                    b = 25;
                }
                break;
            case 874014419:
                if (str.equals("pref_beautify_makeups_type_key")) {
                    b = Ascii.SUB;
                }
                break;
            case 894643879:
                if (str.equals("pref_beautify_slim_face_ratio_key")) {
                    b = Ascii.ESC;
                }
                break;
            case 917154040:
                if (str.equals("pref_beautify_skin_smooth_ratio_key")) {
                    b = Ascii.FS;
                }
                break;
            case 987275939:
                if (str.equals("pref_beautify_nose_ratio_key")) {
                    b = 29;
                }
                break;
            case 1048736236:
                if (str.equals("pref_beautify_enlarge_eye_ratio_key")) {
                    b = 30;
                }
                break;
            case 1057690737:
                if (str.equals("pref_beautify_skin_color_ratio_key")) {
                    b = 31;
                }
                break;
            case 1251441939:
                if (str.equals("pref_beautify_nose_tip")) {
                    b = 32;
                }
                break;
            case 1427427765:
                if (str.equals("pref_beautify_blusher_ratio_key")) {
                    b = 33;
                }
                break;
            case 1440042841:
                if (str.equals("pref_beautify_makeup_ratio_key")) {
                    b = 34;
                }
                break;
            case 1644342645:
                if (str.equals("pref_beautify_pupil_line_ratio_key")) {
                    b = 35;
                }
                break;
            case 1659922406:
                if (str.equals("pref_beautify_hairline_ratio_key")) {
                    b = RefPtg.sid;
                }
                break;
            case 1668466885:
                if (str.equals("COMPARE")) {
                    b = 37;
                }
                break;
            case 1709402593:
                if (str.equals("pref_beauty_shoulder_slim_ratio")) {
                    b = 38;
                }
                break;
            case 1945143841:
                if (str.equals("pref_beauty_head_slim_ratio")) {
                    b = 39;
                }
                break;
        }
        switch (b) {
            case 0:
                return this.f13739w;
            case 1:
                return this.f13714F;
            case 2:
                return this.f13730n;
            case 3:
            case 33:
            case 34:
            case 35:
                return this.f13732p;
            case 4:
                return this.f13709A;
            case 5:
                return this.f13742z;
            case 6:
                return this.f13727k;
            case 7:
                return this.f13733q;
            case 8:
                return this.f13715G;
            case 9:
                return this.f13717I;
            case 10:
                return this.f13728l;
            case 11:
                return this.f13713E;
            case 12:
                return this.f13716H;
            case 13:
                return this.f13726j;
            case 14:
                return this.f13724h;
            case 15:
                return this.f13736t;
            case 16:
                return this.f13725i;
            case 17:
                return this.f13741y;
            case 18:
                return this.f13711C;
            case 19:
                return this.f13735s;
            case 20:
                return this.f13723g;
            case 21:
                return this.f13718J;
            case 22:
                return this.L;
            case 23:
                return this.f13731o;
            case 24:
                return this.f13737u;
            case 25:
                return this.f13710B;
            case 26:
                return this.f13712D;
            case 27:
                return this.f13721c;
            case 28:
                return this.d;
            case 29:
                return this.f13722f;
            case 30:
                return this.e;
            case 31:
                return this.b;
            case 32:
                return this.f13734r;
            case 36:
                return this.f13729m;
            case 37:
                return this.f13719K;
            case 38:
                return this.f13740x;
            case 39:
                return this.f13738v;
            default:
                Log.w("BeautyValues", "getValueByType invalid beautyType:".concat(str), new Object[0]);
                return 0;
        }
    }

    public final boolean b() {
        return this.f13738v > 0 || this.f13739w > 0 || this.f13740x > 0 || this.f13741y > 0 || this.f13742z > 0 || this.f13709A > 0;
    }

    public final boolean c() {
        int i10;
        int i11;
        int i12;
        return this.f13721c > 0 || this.e > 0 || this.f13722f > 0 || this.f13723g > 0 || !((i10 = this.f13724h) == 0 || i10 == 0) || (!((i11 = this.f13725i) == 0 || i11 == 0) || this.f13726j > 0 || this.f13727k > 0 || this.f13728l > 0 || this.f13710B > 0 || (!((i12 = this.f13729m) == 0 || i12 == 0) || this.f13730n > 0 || this.f13731o > 0 || this.f13732p > 0));
    }

    public final boolean d() {
        return !"i:0".equals(this.f13720a) || f() || c();
    }

    public final boolean e() {
        return !"i:0".equals(this.f13720a) || f() || c() || this.f13712D > 0 || this.L > 0 || b() || this.f13715G > 0;
    }

    public final boolean f() {
        return this.d > 0;
    }

    public final void g() {
        this.f13720a = "i:0";
        this.b = 0;
        this.d = 0;
        this.f13721c = 0;
        this.e = 0;
        this.f13722f = 0;
        this.f13723g = 0;
        this.f13724h = 0;
        this.f13725i = 0;
        this.f13726j = 0;
        this.f13727k = 0;
        this.f13728l = 0;
        this.f13729m = 0;
        this.f13730n = 0;
        this.f13731o = 0;
        this.f13732p = 0;
        this.f13710B = 0;
        this.f13712D = 0;
        this.f13713E = 0;
        this.f13733q = 0;
        this.f13736t = 0;
        this.f13737u = 0;
        this.f13735s = 0;
        this.f13734r = 0;
        this.f13711C = 0;
        this.f13715G = 0;
        this.L = 0;
        this.f13738v = 0;
        this.f13739w = 0;
        this.f13740x = 0;
        this.f13741y = 0;
        this.f13742z = 0;
        this.f13709A = 0;
        this.f13718J = 2;
        this.f13716H = 0;
        this.f13717I = 0;
    }

    public final String toString() {
        Locale locale = Locale.ENGLISH;
        String str = this.f13720a;
        int i10 = this.d;
        int i11 = this.f13721c;
        int i12 = this.e;
        int i13 = this.f13722f;
        int i14 = this.f13723g;
        int i15 = this.f13724h;
        int i16 = this.f13725i;
        int i17 = this.f13726j;
        int i18 = this.f13727k;
        int i19 = this.f13728l;
        int i20 = this.f13729m;
        int i21 = this.f13730n;
        int i22 = this.f13731o;
        int i23 = this.f13732p;
        int i24 = this.f13738v;
        int i25 = this.f13739w;
        int i26 = this.f13740x;
        int i27 = this.f13741y;
        int i28 = this.f13710B;
        int i29 = this.f13742z;
        int i30 = this.f13709A;
        int i31 = this.f13712D;
        int i32 = this.f13713E;
        int i33 = this.f13718J;
        int i34 = this.f13714F;
        int i35 = this.f13715G;
        int i36 = this.L;
        StringBuilder sbH = A.M.h("3d beauty level: ", str, " | ss: ", i10, " |sf: ");
        androidx.concurrent.futures.a.h(sbH, i11, " | ee: ", i12, " | ns: ");
        androidx.concurrent.futures.a.h(sbH, i13, " | rs: ", i14, " | lp: ");
        androidx.concurrent.futures.a.h(sbH, i15, " | cn: ", i16, " | nk: ");
        androidx.concurrent.futures.a.h(sbH, i17, " | se: ", i18, " | sn: ");
        androidx.concurrent.futures.a.h(sbH, i19, " | hl: ", i20, " | solid: ");
        androidx.concurrent.futures.a.h(sbH, i21, " | whiten: ", i22, " | makeup: ");
        androidx.concurrent.futures.a.h(sbH, i23, "| headSlim: ", i24, " | bodySlim: ");
        androidx.concurrent.futures.a.h(sbH, i25, " | shoulderSlim: ", i26, " | legSlim: ");
        androidx.concurrent.futures.a.h(sbH, i27, " | puffy: ", i28, "| wholeBodySlim: ");
        androidx.concurrent.futures.a.h(sbH, i29, " | buttSlim: ", i30, " | makeupType: ");
        androidx.concurrent.futures.a.h(sbH, i31, " | makeupLevel: ", i32, " | beautyMode: ");
        androidx.concurrent.futures.a.h(sbH, i33, " | makeupFilter: ", i34, " | ambientLight: ");
        return A.O.c(sbH, i35, i36, " | portraitStar: ");
    }
}
