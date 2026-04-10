package E4;

import A.R2;
import Eg.V;
import Ib.f;
import Ib.g;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import b0.C1290c;
import b0.C1329w;
import b0.D;
import b0.F;
import b0.U;
import b0.W0;
import c5.C1426a;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.fragment.beauty.C1497p;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import defpackage.C0491;
import e0.q;
import ec.e;
import f0.C2292E;
import f0.j0;
import f0.l0;
import f0.s0;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.l;
import n9.C3012E;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements f<a> {
    @Override // Ib.f
    public final String a() {
        return "key_capture";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:161:0x037b. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:106:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x017f  */
    @Override // Ib.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Object obj, g params) {
        Object componentValue;
        Object obj2;
        String componentValue2;
        Object obj3;
        Object obj4;
        R2 r22;
        R2 r23;
        Object obj5;
        C3593b c3593b;
        String str;
        a aVar;
        int i10;
        s0 s0Var;
        Object obj6;
        Object obj7;
        C0491 c0491;
        String strF;
        String str2;
        Boolean bool;
        Object obj8;
        String str3;
        boolean zG;
        boolean zC;
        boolean zP0;
        Object obj9;
        boolean z4;
        boolean z7;
        String strL;
        Object obj10;
        Object obj11;
        Boolean bool2;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        a aVar2 = (a) obj;
        l.f(params, "params");
        params.a(aVar2.f2146m, "attr_ev");
        int i11 = aVar2.f2138c;
        boolean zG2 = h.g(i11);
        Integer num = aVar2.f2149p;
        if (zG2 || num == null || num.intValue() != 0) {
            params.a(num, "attr_ai_scene");
        } else {
            C1290c c1290c = (C1290c) Z.a.a().v(C1290c.class);
            if (c1290c == null || !c1290c.isEmpty()) {
                params.a("off", "attr_ai_scene");
            }
        }
        boolean z10 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.O0() && (obj15 = aVar2.f2147n) != null) {
            params.a(obj15, "attr_watch_shoot");
            if (C3594c.c()) {
                params.a(aVar2.f2148o, "attr_fold_status");
            }
        }
        params.a(V.c(Z.a.f().g("pref_camera_edge_wide_ldc_key", false)), "attr_wide_ldc");
        if (l.a(aVar2.f2150q, Boolean.TRUE)) {
            Integer num2 = aVar2.f2144k;
            params.a((num2 != null && num2.intValue() == 0) ? "face_priority" : "environment_priority", "attr_metering_weight");
        }
        s0 s0VarI = Z.a.i();
        W0 w0A = Z.a.a();
        Object obj16 = (String) C1426a.b.get(aVar2.d);
        Object obj17 = "none";
        if (obj16 == null) {
            obj16 = "none";
        }
        params.a(obj16, "attr_trigger_mode");
        boolean z11 = aVar2.f2137a;
        if (!z11) {
            l.c(s0VarI);
            l0 l0Var = (l0) s0VarI.v(l0.class);
            if (l0Var != null) {
                componentValue = l0Var.getComponentValue(i11);
                l.e(componentValue, "getComponentValue(...)");
            } else {
                componentValue = SessionDescription.SUPPORTED_SDP_VERSION;
            }
        }
        boolean zA = l.a(o.n(), "off");
        Object objValueOf = String.valueOf(!zA);
        if (!zA) {
            objValueOf = o.n();
            l.e(objValueOf, "getReferenceLineType(...)");
        }
        params.a(objValueOf, "attr_reference_line");
        params.a(componentValue, "attr_timer");
        boolean z12 = aVar2.b;
        params.a(z12 ? "not_null" : o.Y() ? "null" : "close", "attr_save_location");
        if (i11 == 163 && !Z.a.f().K() && aVar2.f2156w) {
            j0 j0Var = (j0) s0VarI.v(j0.class);
            l.c(j0Var);
            obj2 = "off";
            params.a(V.c(j0Var.f21890a && h.M0()), "attr_auto_super_moon");
        } else {
            obj2 = "off";
        }
        if (((C2292E) Z.a.i().v(C2292E.class)).f21758g) {
            params.a(V.c(aVar2.f2155v), "attr_intelligent_bokeh");
        }
        D d = (D) w0A.v(D.class);
        if (d != null) {
            componentValue2 = d.getComponentValue(i11);
            l.e(componentValue2, "getComponentValue(...)");
            if (z11 && !ExifInterface.GPS_MEASUREMENT_2D.equals(componentValue2)) {
                componentValue2 = SessionDescription.SUPPORTED_SDP_VERSION;
            }
        }
        Object obj18 = aVar2.f2142i;
        if (obj18 != null) {
            params.a(obj18, "attr_flash_mode");
            obj3 = "close";
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            obj3 = "close";
            params.a(C1426a.e(componentValue2), "attr_flash_mode");
            params.a(C1426a.g(componentValue2), "attr_torch_value");
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                params.a(entry.getValue(), (String) entry.getKey());
            }
        }
        int i12 = aVar2.f2143j;
        params.a(z11 ? "none" : C1426a.c(i12), "attr_filter");
        params.a(C1426a.d(h.w(i12, false)), "attr_value_filter");
        C1497p c1497p = aVar2.f2140g;
        if (c1497p != null) {
            if (C3593b.C0436b.f29857a.e1()) {
                if (h.d1("male")) {
                    obj4 = "on";
                    obj12 = "texture";
                } else {
                    obj4 = "on";
                    obj12 = "classic";
                }
                params.a(obj12, "attr_color_type");
            } else {
                if (h.d1("female")) {
                    obj14 = "on_female";
                } else if (h.d1("male")) {
                    obj14 = "on_male";
                } else {
                    obj4 = "on";
                }
                Object obj19 = obj14;
                obj4 = "on";
                obj13 = obj19;
                if (z11) {
                    Object obj20 = c1497p.e() ? obj13 : obj2;
                    params.a(obj20, "attr_beauty_switch");
                }
            }
            obj13 = obj4;
            if (z11) {
            }
        } else {
            obj4 = "on";
        }
        U u10 = (U) Z.a.a().v(U.class);
        l.c(u10);
        params.a(u10.getComponentValue(i11), "attr_picture_ration");
        R2 r2R = h.r();
        R2 r24 = R2.NORMAL;
        if (z11) {
            r22 = r2R;
            if (r2R.ordinal() > 1) {
                r23 = r24;
            }
            Object lowerCase = r23.name().toLowerCase(Locale.ROOT);
            l.e(lowerCase, "toLowerCase(...)");
            params.a(lowerCase, "attr_quality");
            params.a(C1426a.m(aVar2.f2139f, i11), "attr_sat_device");
            params.a(Wb.g.n(h.J(i11)), "attr_zoom_ratio");
            if (!z11 || (bool2 = aVar2.f2141h) == null) {
                obj5 = obj2;
            } else {
                F f10 = (F) w0A.v(F.class);
                if (f10 != null && TtmlNode.TEXT_EMPHASIS_AUTO.equals(f10.getComponentValue(i11))) {
                    obj5 = bool2.equals(Boolean.TRUE) ? "auto-on" : "auto-off";
                } else if (bool2.equals(Boolean.TRUE)) {
                    obj5 = obj4;
                }
            }
            params.a(obj5, "attr_hdr");
            params.a(z12 ? "not_null" : o.Y() ? "null" : obj3, "attr_save_location");
            params.a(V.c(z11 && o.K()), "attr_gradiente");
            params.a(V.c(z11 && o.E()), "attr_center_mark");
            params.a(V.c(h.A0(i11)), "attr_switch_macro");
            c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.f4()) {
                params.a(V.c(j.I()), "attr_espdisplay");
            }
            C3012E c3012e = C3012E.f26691a;
            if (C3012E.f()) {
                str = "attr_color_type";
                aVar = aVar2;
                i10 = i11;
                s0Var = s0VarI;
                obj6 = "classic";
                obj7 = "null";
                params.a("none", "attr_watermark");
            } else {
                String strZ = o.z();
                l.c(strZ);
                D5.b.a().getClass();
                boolean zC2 = D5.b.c();
                boolean zY0 = h.Y0();
                boolean zM0 = h.m0();
                boolean z13 = zC2;
                obj6 = "classic";
                aVar = aVar2;
                obj7 = "null";
                Object obj21 = "lower_left";
                switch (strZ.hashCode()) {
                    case -1580965257:
                        s0Var = s0VarI;
                        if (strZ.equals("watermark_westcoast3_evil_queen")) {
                            obj17 = "evil_queen";
                        }
                        z4 = zM0;
                        strL = "lower_left";
                        zP0 = true;
                        z7 = zY0;
                        i10 = i11;
                        obj10 = obj17;
                        zC = z13;
                        break;
                    case -1224641772:
                        s0Var = s0VarI;
                        strZ.equals("watermark_off");
                        z4 = zM0;
                        strL = "lower_left";
                        zP0 = true;
                        z7 = zY0;
                        i10 = i11;
                        obj10 = obj17;
                        zC = z13;
                        break;
                    case -62498093:
                        s0Var = s0VarI;
                        if (strZ.equals("watermark_leica")) {
                            zG = o.G();
                            D5.b.a().getClass();
                            zC = D5.b.c();
                            zP0 = o.p0();
                            obj9 = "lecia";
                            z4 = zM0;
                            z7 = zG;
                            strL = "lower_left";
                            Object obj22 = obj9;
                            i10 = i11;
                            obj10 = obj22;
                        }
                        z4 = zM0;
                        strL = "lower_left";
                        zP0 = true;
                        z7 = zY0;
                        i10 = i11;
                        obj10 = obj17;
                        zC = z13;
                        break;
                    case 287270949:
                        s0Var = s0VarI;
                        if (strZ.equals("watermark_westcoast3_snow_white")) {
                            obj17 = "snow_white";
                        }
                        z4 = zM0;
                        strL = "lower_left";
                        zP0 = true;
                        z7 = zY0;
                        i10 = i11;
                        obj10 = obj17;
                        zC = z13;
                        break;
                    case 690545791:
                        s0Var = s0VarI;
                        if (strZ.equals("watermark_film")) {
                            zG = o.G();
                            D5.b.a().getClass();
                            zC = D5.b.c();
                            zP0 = o.p0();
                            obj9 = "film";
                            z4 = zM0;
                            z7 = zG;
                            strL = "lower_left";
                            Object obj222 = obj9;
                            i10 = i11;
                            obj10 = obj222;
                        }
                        z4 = zM0;
                        strL = "lower_left";
                        zP0 = true;
                        z7 = zY0;
                        i10 = i11;
                        obj10 = obj17;
                        zC = z13;
                        break;
                    case 1097632449:
                        s0Var = s0VarI;
                        if (strZ.equals("watermark_regular")) {
                            boolean zM02 = h.m0();
                            boolean zY02 = h.Y0();
                            obj9 = "regular";
                            z4 = zM02;
                            z7 = zY02;
                            strL = (zM02 && zY02) ? o.p().f21676a : o.o().f21676a;
                            zP0 = true;
                            zC = z13;
                            Object obj2222 = obj9;
                            i10 = i11;
                            obj10 = obj2222;
                        }
                        z4 = zM0;
                        strL = "lower_left";
                        zP0 = true;
                        z7 = zY0;
                        i10 = i11;
                        obj10 = obj17;
                        zC = z13;
                        break;
                    case 1598236601:
                        s0Var = s0VarI;
                        if (strZ.equals("watermark_leica_100th")) {
                            zG = o.G();
                            D5.b.a().getClass();
                            zC = D5.b.c();
                            zP0 = o.p0();
                            obj9 = "lecia_100th";
                            z4 = zM0;
                            z7 = zG;
                            strL = "lower_left";
                            Object obj22222 = obj9;
                            i10 = i11;
                            obj10 = obj22222;
                        }
                        z4 = zM0;
                        strL = "lower_left";
                        zP0 = true;
                        z7 = zY0;
                        i10 = i11;
                        obj10 = obj17;
                        zC = z13;
                        break;
                    case 1975030609:
                        if (strZ.equals("watermark_punch_in")) {
                            boolean z14 = !l.a(v.m(), "");
                            q qVarF = Z.a.f();
                            e.a aVar3 = e.b;
                            z13 = z14;
                            s0Var = s0VarI;
                            strL = qVarF.l("pref_watermark_punch_in_position_key", "LEFT_TOP");
                            l.e(strL, "getString(...)");
                            obj17 = "punch_in";
                            z4 = zM0;
                            zP0 = true;
                            z7 = zY0;
                            i10 = i11;
                            obj10 = obj17;
                            zC = z13;
                            break;
                        }
                    default:
                        s0Var = s0VarI;
                        z4 = zM0;
                        strL = "lower_left";
                        zP0 = true;
                        z7 = zY0;
                        i10 = i11;
                        obj10 = obj17;
                        zC = z13;
                        break;
                }
                e.b.getClass();
                switch (e.a.a(strL).ordinal()) {
                    case 0:
                    case 6:
                        obj11 = "top_middle";
                        break;
                    case 1:
                    case 8:
                        obj11 = "lower_middle";
                        break;
                    case 2:
                        obj21 = "top_left";
                        obj11 = obj21;
                        break;
                    case 3:
                    default:
                        obj11 = obj21;
                        break;
                    case 4:
                        obj21 = "top_right";
                        obj11 = obj21;
                        break;
                    case 5:
                        obj21 = "lower_right";
                        obj11 = obj21;
                        break;
                    case 7:
                        obj21 = TtmlNode.CENTER;
                        obj11 = obj21;
                        break;
                }
                if (strZ.equals("watermark_punch_in") || strZ.equals("watermark_regular")) {
                    str = "attr_color_type";
                    params.a(obj11, "attr_watermark_position");
                } else {
                    str = "attr_color_type";
                }
                int iHashCode = strZ.hashCode();
                if (iHashCode == -62498093 ? strZ.equals("watermark_leica") : iHashCode == 690545791 ? strZ.equals("watermark_film") : iHashCode == 1598236601 && strZ.equals("watermark_leica_100th")) {
                    params.a(zP0 ? "color_white" : "color_black", "attr_watermark_color");
                }
                switch (strZ.hashCode()) {
                    case -62498093:
                        if (strZ.equals("watermark_leica")) {
                            params.a(zC ? "location_on" : "location_off", "attr_watermark_location");
                        }
                        break;
                    case 690545791:
                        if (strZ.equals("watermark_film")) {
                        }
                        break;
                    case 1598236601:
                        if (strZ.equals("watermark_leica_100th")) {
                        }
                        break;
                    case 1975030609:
                        if (strZ.equals("watermark_punch_in")) {
                        }
                        break;
                }
                switch (strZ.hashCode()) {
                    case -62498093:
                        if (strZ.equals("watermark_leica")) {
                            params.a(z7 ? "time_on" : "time_off", "attr_watermark_time");
                        }
                        break;
                    case 690545791:
                        if (strZ.equals("watermark_film")) {
                        }
                        break;
                    case 1097632449:
                        if (strZ.equals("watermark_regular")) {
                        }
                        break;
                    case 1598236601:
                        if (strZ.equals("watermark_leica_100th")) {
                        }
                        break;
                }
                if (strZ.equals("watermark_regular")) {
                    params.a(z4 ? "device_on" : "device_off", "attr_watermark_device");
                    params.a(!Z.a.f().l("pref_custom_watermark_time", "").isEmpty() ? "customize_true" : "customize_none", "attr_watermark_customize");
                }
                params.a(obj10, "attr_watermark");
            }
            c0491 = c3593b.e;
            if (c0491.c3()) {
                C1329w c1329w = (C1329w) Z.a.a().v(C1329w.class);
                q qVarF2 = Z.a.f();
                int iB = qVarF2.B(qVarF2.f21573r);
                l.c(c1329w);
                String componentValue3 = c1329w.getComponentValue(iB);
                if (iB == 171 && c1329w.f11324c) {
                    if (l.a(componentValue3, SessionDescription.SUPPORTED_SDP_VERSION)) {
                        obj8 = "master";
                        str3 = str;
                    }
                    str3 = str;
                    obj8 = obj6;
                } else {
                    if (l.a(componentValue3, SessionDescription.SUPPORTED_SDP_VERSION)) {
                        obj8 = "vivid";
                        str3 = str;
                    }
                    str3 = str;
                    obj8 = obj6;
                }
                params.a(obj8, str3);
            }
            strF = C1426a.f(i10);
            if (!TextUtils.isEmpty(strF)) {
                params.a(strF, "attr_variable_aperture");
            }
            l.c(s0Var);
            params.a(Integer.valueOf(s0Var.f21959z), "attr_touch_cnt");
            str2 = Z.a.i().f21944k;
            if (!TextUtils.isEmpty(str2)) {
                params.a(str2, "attr_action_id");
            }
            if (!TextUtils.isEmpty(Z.a.i().f21946m)) {
                params.a(com.xiaomi.onetrack.util.a.f20365i, "attr_agent_function_usage");
            }
            c0491.getClass();
            if (!c3593b.x()) {
                params.a(obj7, "attr_google_lens");
            }
            params.a(C1426a.h(), "attr_ultra_pixel");
            a aVar4 = aVar;
            params.a(aVar4.f2145l, "attr_3a_locked");
            params.a(aVar4.f2151r, "attr_stop_capture_mode");
            params.a(aVar4.f2153t, "attr_time_stamp");
            params.a(aVar4.f2154u, "attr_picture_number_of_face");
            if (c0491.q3() || (bool = aVar4.f2152s) == null) {
            }
            params.a(V.c(bool.booleanValue()), "attr_remote_control");
            return;
        }
        r22 = r2R;
        r23 = r22;
        Object lowerCase2 = r23.name().toLowerCase(Locale.ROOT);
        l.e(lowerCase2, "toLowerCase(...)");
        params.a(lowerCase2, "attr_quality");
        params.a(C1426a.m(aVar2.f2139f, i11), "attr_sat_device");
        params.a(Wb.g.n(h.J(i11)), "attr_zoom_ratio");
        if (z11) {
            obj5 = obj2;
        }
        params.a(obj5, "attr_hdr");
        params.a(z12 ? "not_null" : o.Y() ? "null" : obj3, "attr_save_location");
        params.a(V.c(z11 && o.K()), "attr_gradiente");
        params.a(V.c(z11 && o.E()), "attr_center_mark");
        params.a(V.c(h.A0(i11)), "attr_switch_macro");
        c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.f4()) {
        }
        C3012E c3012e2 = C3012E.f26691a;
        if (C3012E.f()) {
        }
        c0491 = c3593b.e;
        if (c0491.c3()) {
        }
        strF = C1426a.f(i10);
        if (!TextUtils.isEmpty(strF)) {
        }
        l.c(s0Var);
        params.a(Integer.valueOf(s0Var.f21959z), "attr_touch_cnt");
        str2 = Z.a.i().f21944k;
        if (!TextUtils.isEmpty(str2)) {
        }
        if (!TextUtils.isEmpty(Z.a.i().f21946m)) {
        }
        c0491.getClass();
        if (!c3593b.x()) {
        }
        params.a(C1426a.h(), "attr_ultra_pixel");
        a aVar42 = aVar;
        params.a(aVar42.f2145l, "attr_3a_locked");
        params.a(aVar42.f2151r, "attr_stop_capture_mode");
        params.a(aVar42.f2153t, "attr_time_stamp");
        params.a(aVar42.f2154u, "attr_picture_number_of_face");
        if (c0491.q3()) {
        }
    }

    @Override // Ib.f
    public final Class<a> c() {
        return a.class;
    }
}
