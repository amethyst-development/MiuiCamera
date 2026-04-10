package D4;

import A.C0542c0;
import Cg.p;
import Eg.V;
import android.text.TextUtils;
import android.view.InputDevice;
import androidx.exifinterface.media.ExifInterface;
import b0.C1287a0;
import b0.C1291c0;
import c5.C1426a;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.C2295H;
import f0.C2318u;
import f0.o0;
import f0.s0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import n9.I;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements Ib.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1861a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [u4.a.a():void] */
    public /* synthetic */ l(int i10) {
        this.f1861a = i10;
    }

    public static final String d(com.xiaomi.cam.watermark.b bVar) {
        String strM;
        if (bVar == null || !bVar.B() || (strM = bVar.f18248f.m()) == null) {
            return null;
        }
        int iHashCode = strM.hashCode();
        if (iHashCode == -198385424) {
            if (strM.equals("location_latlng")) {
                return "location_latitude_longitude";
            }
            return null;
        }
        if (iHashCode == -57959963) {
            if (strM.equals("location_off")) {
                return "location_off";
            }
            return null;
        }
        if (iHashCode == 1338662250 && strM.equals("location_address")) {
            return "location_poi";
        }
        return null;
    }

    public static final String e(com.xiaomi.cam.watermark.b bVar) {
        if (bVar == null || !bVar.F()) {
            return null;
        }
        return kotlin.jvm.internal.l.a(bVar.f18248f.q(), Boolean.TRUE) ? "time_on" : "time_off";
    }

    public static String f(float f10) {
        return f10 == 0.9f ? "content_size_small" : f10 == 1.0f ? "content_size_medium" : f10 == 1.1f ? "content_size_large" : "none";
    }

    @Override // Ib.f
    public final String a() {
        switch (this.f1861a) {
            case 0:
                return "key_camera_performance";
            case 1:
                return "key_slow_motion_mode";
            case 2:
                return "key_video";
            case 3:
                return "key_external";
            case 4:
                return "key_video_quick";
            default:
                return "key_watermark_capture";
        }
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: r11v2 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:105:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x04de  */
    @Override // Ib.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Object obj, Ib.g params) {
        String str;
        Object obj2;
        String str2;
        String str3;
        boolean z4 = false;
        switch (this.f1861a) {
            case 0:
                m mVar = (m) obj;
                kotlin.jvm.internal.l.f(params, "params");
                params.a("switch_camera_cost", "attr_switch_camera");
                String str4 = C1426a.f11683a;
                params.a(mVar.f1862a == 1 ? "front" : "back", "attr_switch_from_camera");
                params.a(mVar.b == 1 ? "front" : "back", "attr_switch_to_camera");
                params.a(C1426a.j(mVar.f1863c), "attr_switch_camera_in_mode");
                params.a(Long.valueOf(mVar.d), "attr_duration");
                params.a(Integer.valueOf(mVar.e), "attr_perf_cnt");
                params.a(Integer.valueOf(mVar.f1864f), "attr_provider_crash_cnt");
                break;
            case 1:
                L4.a aVar = (L4.a) obj;
                kotlin.jvm.internal.l.f(params, "params");
                params.a(aVar.f4756a, "attr_video_fps");
                String str5 = aVar.b;
                params.a(kotlin.jvm.internal.l.a(str5, "5") ? "720p" : kotlin.jvm.internal.l.a(str5, "6") ? "1080p" : "others", "attr_video_quality");
                break;
            case 2:
                Hb.a aVar2 = (Hb.a) obj;
                kotlin.jvm.internal.l.f(params, "params");
                params.a(aVar2.e, "attr_video_mode");
                int i10 = aVar2.f3412f;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i10);
                params.a(V.p(sb2.toString()), "attr_quality");
                boolean z7 = aVar2.f3419m;
                params.a(V.c(z7), "attr_video_prompter");
                if (z7) {
                    params.a(String.valueOf(((o0) Z.a.i().v(o0.class)).d), "attr_video_prompter_size");
                    params.a(String.valueOf(((o0) Z.a.i().v(o0.class)).e), "attr_video_prompter_speed");
                }
                int i11 = aVar2.f3413g;
                if (i11 == 107) {
                    com.android.camera.data.data.c cVar = (com.android.camera.data.data.c) Z.a.a().v(C1287a0.class);
                    kotlin.jvm.internal.l.c(cVar);
                    if (cVar.getItems() != null) {
                        List<com.android.camera.data.data.d> items = cVar.getItems();
                        kotlin.jvm.internal.l.e(items, "getItems(...)");
                        if (!items.isEmpty()) {
                            String componentValue = cVar.getComponentValue(FragmentTopAlert.FRAGMENT_INFO);
                            if (componentValue != null) {
                                switch (componentValue.hashCode()) {
                                    case 48:
                                        str = componentValue.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? "torch_warm" : null;
                                        break;
                                    case 49:
                                        if (componentValue.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                                            str = "torch_natural";
                                            break;
                                        }
                                        break;
                                    case 50:
                                        if (componentValue.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                                            str = "torch_cold";
                                            break;
                                        }
                                        break;
                                }
                                params.a(str, "attr_flash_mode");
                            }
                        }
                    }
                } else {
                    params.a(i11 == 2 ? "torch" : "off", "attr_flash_mode");
                }
                if (!TextUtils.isEmpty(aVar2.f3426t)) {
                    params.a(aVar2.f3426t, "attr_variable_aperture");
                }
                params.a(C1426a.m(aVar2.b, aVar2.f3411c), "attr_sat_device");
                params.a(String.valueOf(aVar2.f3414h), "attr_video_fps");
                int i12 = aVar2.f3411c;
                if (i12 == 162 && !aVar2.f3410a) {
                    params.a(V.c(v.P(i12)), "attr_super_eis_pro");
                }
                C1497p c1497p = aVar2.f3416j;
                if (c1497p != null) {
                    params.a(String.valueOf(c1497p.d), "attr_beauty_level");
                }
                params.a(String.valueOf(aVar2.f3417k), "attr_video_time");
                params.a(V.c(aVar2.f3418l), "attr_subtitle_recording");
                Object[] objArr = aVar2.f3420n;
                if (objArr != null && !aVar2.f3410a) {
                    params.a(objArr[0], "attr_ai_audio");
                }
                int i13 = aVar2.f3411c;
                if (i13 == 180 || i13 == 164 || i13 == 162) {
                    C1497p c1497p2 = aVar2.f3416j;
                    if (c1497p2 != null) {
                        params.a(V.c(c1497p2.e()), "attr_beauty_switch");
                    }
                    params.a(String.valueOf(v.W() ? com.android.camera.data.data.h.U() : com.android.camera.data.data.h.K()), "attr_filter");
                    params.a(C1426a.d(com.android.camera.data.data.h.w(v.W() ? com.android.camera.data.data.h.U() : com.android.camera.data.data.h.K(), true)), "attr_value_filter");
                    params.a(String.valueOf(v.p()), "attr_bokeh");
                }
                params.a(V.c(o.E()), "attr_center_mark");
                if (aVar2.f3421o) {
                    params.a("on", "attr_bluetooth_sco");
                }
                params.a(V.c(aVar2.f3422p), "attr_auto_hibernation");
                params.a(String.valueOf(aVar2.f3423q), "attr_auto_hibernation_count");
                int i14 = aVar2.f3411c;
                if (i14 == 162) {
                    if (v.r(i14)) {
                        params.a("on", "attr_video_ai");
                    }
                    if (aVar2.f3424r) {
                        params.a("on", "attr_video_hdr");
                    }
                    if (((C1291c0) C0542c0.g(C1291c0.class)).f11261a) {
                        params.a(V.c(o.m0(aVar2.f3411c)), "attr_track_focus");
                    }
                    Object objV = Z.a.i().v(C2318u.class);
                    kotlin.jvm.internal.l.c(objV);
                    if (((C2318u) objV).f21974a) {
                        params.a(V.c(v.C(aVar2.f3411c)), "attr_near_object_focus");
                    }
                    params.a(aVar2.f3428v, "attr_switch_sensor_count");
                }
                Object obj3 = aVar2.f3427u;
                if (obj3 != null) {
                    params.a(obj3, "attr_video_hdr10_types");
                }
                params.a(V.c(com.android.camera.data.data.h.h1()), "attr_video_tag");
                if (com.android.camera.data.data.h.C0() && !aVar2.d) {
                    z4 = true;
                }
                params.a(V.c(z4), "attr_movie_solid");
                params.a(V.c(com.android.camera.data.data.j.G(aVar2.f3411c)), "attr_cinelook");
                C3593b.C0436b.f29857a.getClass();
                params.a(V.c(com.android.camera.data.data.h.b0()), C3593b.d0() ? "attr_video_surround_sound" : "attr_video_3d_video");
                params.a(V.c(o.a()), D.a.b() ? "attr_video_intel_replace_wind_denoise_video" : "attr_pro_mode_ai_noise_reduction_video");
                if (aVar2.f3410a) {
                    params.a(V.c(v.q(aVar2.f3411c)), "attr_ai_audio_single_video");
                } else if (C3593b.d0()) {
                    params.a(V.c(o.A(aVar2.f3411c)), "attr_ai_audio_zoom_focus");
                } else {
                    params.a(V.c(com.android.camera.data.data.j.B(aVar2.f3411c)), "attr_ai_audio_new");
                }
                String str6 = Z.a.i().f21944k;
                if (!TextUtils.isEmpty(str6)) {
                    params.a(str6, "attr_action_id");
                }
                params.a(V.c(v.T()), "attr_super_night");
                if (!TextUtils.isEmpty(aVar2.f3425s)) {
                    params.a(aVar2.f3425s, "attr_ev");
                }
                boolean zA = kotlin.jvm.internal.l.a(o.n(), "off");
                Object objValueOf = String.valueOf(!zA);
                if (!zA) {
                    objValueOf = o.n();
                }
                params.a(objValueOf, "attr_reference_line");
                params.a(V.c(o.i()), "attr_pro_mode_headset");
                params.a(V.c(o.a()), "attr_pro_mode_ai_noise_reduction_video");
                params.a(V.c(o.a()), "attr_pro_mode_ai_noise_reduction");
                params.a(V.c(o.j()), "attr_pro_mode_karaoke_video");
                params.a(V.c(o.i()), "attr_pro_mode_bluetooth_earphone_video");
                params.a(V.c(o.j()), "attr_pro_mode_karaoke");
                HashMap<String, Object> map = aVar2.f3429w;
                kotlin.jvm.internal.l.e(map, "getExtraParams(...)");
                if (!map.isEmpty()) {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        params.a(entry.getValue(), entry.getKey());
                    }
                }
                params.a(V.c(o.K()), "attr_gradiente");
                params.f3742a.remove("attr_video_mode");
                params.f3742a.remove("attr_life_state");
                break;
            case 3:
                Mb.a aVar3 = (Mb.a) obj;
                kotlin.jvm.internal.l.f(params, "params");
                int i15 = aVar3.d;
                if (i15 == 170 || i15 == 20) {
                    String str7 = aVar3.e ? aVar3.f5246a ? "end_recording" : "start_recording" : (aVar3.f5247c && i15 == 170) ? "burst_shot" : "capture";
                    InputDevice device = aVar3.b.getDevice();
                    if (device != null && device.isExternal()) {
                        params.a(device.getName(), "attr_peer_device_name");
                        params.a(str7, "attr_operate_state");
                        break;
                    }
                }
                break;
            case 4:
                Hb.a aVar4 = (Hb.a) obj;
                kotlin.jvm.internal.l.f(params, "params");
                int i16 = aVar4.f3415i;
                params.a(i16 < 1000 ? String.format(Locale.ENGLISH, "%.2fs", Arrays.copyOf(new Object[]{Float.valueOf(i16 / 1000.0f)}, 1)) : String.format(Locale.ENGLISH, "%ds", Arrays.copyOf(new Object[]{Integer.valueOf(i16 / 1000)}, 1)), "attr_video_time_lapse_interval");
                boolean z10 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (c3593b.q0() || c3593b.r0()) {
                    s0 s0VarI = Z.a.i();
                    Object objV2 = Z.a.i().v(C2295H.class);
                    kotlin.jvm.internal.l.c(objV2);
                    params.a(s0VarI.l("pref_new_video_time_lapse_duration_key", SessionDescription.SUPPORTED_SDP_VERSION), "attr_video_time_lapse_duration");
                    params.a(String.valueOf(Ag.a.z(com.android.camera.data.data.h.J(aVar4.f3411c))), "attr_sat_ratio");
                    int iU = v.W() ? com.android.camera.data.data.h.U() : com.android.camera.data.data.h.K();
                    params.a(C1426a.c(iU), "attr_filter");
                    params.a(C1426a.d(com.android.camera.data.data.h.w(iU, true)), "attr_value_filter");
                }
                break;
            default:
                com.xiaomi.cam.watermark.b bVar = (com.xiaomi.cam.watermark.b) obj;
                kotlin.jvm.internal.l.f(params, "params");
                params.a(bVar.l().f28812c.a(), "attr_watermark");
                xc.e eVar = bVar.l().b;
                boolean zContainsKey = eVar.d.f30396a.isEmpty() ? false : eVar.d.f30396a.containsKey("orientation_horizontal");
                I i17 = bVar.f18248f;
                if (!zContainsKey) {
                    xc.e eVar2 = bVar.l().b;
                    if (eVar2.d.f30396a.isEmpty() ? false : eVar2.d.f30396a.containsKey("orientation_vertical")) {
                        params.a("layout_" + i17.i(), "attr_watermark_layout");
                    }
                }
                xc.e eVar3 = bVar.l().b;
                if (eVar3.d.f30396a.isEmpty() ? false : eVar3.d.f30396a.containsKey("orientation_border")) {
                    params.a(i17.i(), "attr_watermark_border_position");
                }
                boolean zM = bVar.m();
                if (!bVar.l().g().isEmpty()) {
                    String strA = i17.a();
                    if (!zM) {
                        params.a("image_off", "attr_watermark_image");
                    } else if (strA != null) {
                        if (p.Q(strA, "userData/current", false)) {
                            params.a("image_customize", "attr_watermark_image");
                        } else {
                            params.a("image_default", "attr_watermark_image");
                        }
                    }
                }
                if (!bVar.l().r().isEmpty() && !f(i17.g()).equals("none")) {
                    params.a(f(i17.g()), "attr_watermark_content_size");
                }
                if (!bVar.l().j().isEmpty()) {
                    String strC = i17.c();
                    if (kotlin.jvm.internal.l.a(strC != null ? Boolean.valueOf(strC.length() > 0) : null, Boolean.TRUE)) {
                        params.a("customize_true", "attr_watermark_customize");
                    } else {
                        params.a("customize_none", "attr_watermark_customize");
                    }
                }
                if (bVar.F()) {
                    params.a(kotlin.jvm.internal.l.a(i17.q(), Boolean.TRUE) ? "time_on" : "time_off", "attr_watermark_time");
                }
                if (bVar.D()) {
                    params.a(kotlin.jvm.internal.l.a(i17.p(), Boolean.TRUE) ? "device_on" : "device_off", "attr_watermark_device");
                }
                if (bVar.A()) {
                    params.a(kotlin.jvm.internal.l.a(i17.f(), Boolean.TRUE) ? "lens_parameters_on" : "lens_parameters_off", "attr_watermark_lens_parameters");
                }
                if (bVar.B() && bVar.o().equals("location_latlng_switch")) {
                    if ("location_off".equals(i17.m())) {
                        params.a("latitude_longitude_off", "attr_watermark_latitude_longitude");
                    } else {
                        params.a("latitude_longitude_on", "attr_watermark_latitude_longitude");
                    }
                }
                if (!bVar.l().q().isEmpty()) {
                    params.a(i17.h(), "attr_watermark_frame_color");
                }
                if (bVar.B()) {
                    String strM = i17.m();
                    if (strM == null) {
                        obj2 = "none";
                    } else {
                        int iHashCode = strM.hashCode();
                        if (iHashCode != -198385424) {
                            if (iHashCode != -57959963) {
                                if (iHashCode == 1338662250 && strM.equals("location_address")) {
                                    obj2 = "location_poi";
                                }
                            } else if (strM.equals("location_off")) {
                                obj2 = "location_off";
                            }
                        } else if (strM.equals("location_latlng")) {
                            obj2 = "location_latitude_longitude";
                        }
                    }
                    if (!obj2.equals("none")) {
                        params.a(obj2, "attr_watermark_location");
                    }
                    if (bVar.o().equals("location_address_list")) {
                        if ("location_off".equals(i17.m())) {
                            params.a("poi_off", "attr_watermark_poi");
                        } else {
                            params.a("poi_on", "attr_watermark_poi");
                        }
                    }
                    if (!bVar.l().i().isEmpty()) {
                        String strB = i17.b();
                        params.a(!bVar.n() ? "signature_off" : (strB == null || !p.Q(strB, "userData/current", false)) ? "signature_default" : "signature_customize", "attr_watermark_signature");
                    }
                    if (bVar.C(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                        String strP = bVar.p(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                        switch (strP.hashCode()) {
                            case -1777536709:
                                str3 = strP.equals("custom_text") ? "customization_options1_customize" : "none";
                                break;
                            case -198385424:
                                str3 = strP.equals("location_latlng") ? "customization_options1_latitude_longitude" : "none";
                                break;
                            case 109935:
                                str3 = strP.equals("off") ? "customization_options1_off" : "none";
                                break;
                            case 3127568:
                                str3 = strP.equals("exif") ? "customization_options1_lens_parameter" : "none";
                                break;
                            case 3560141:
                                str3 = strP.equals("time") ? "customization_options1_time" : "none";
                                break;
                            default:
                                str3 = "none";
                                break;
                        }
                        if (!str3.equals("none")) {
                            params.a(str3, "attr_watermark_customization_options_1");
                        }
                    }
                    if (bVar.C(ExifInterface.GPS_MEASUREMENT_2D)) {
                        String strP2 = bVar.p(ExifInterface.GPS_MEASUREMENT_2D);
                        switch (strP2.hashCode()) {
                            case -1777536709:
                                str2 = strP2.equals("custom_text") ? "customization_options2_customize" : "none";
                                break;
                            case -198385424:
                                str2 = strP2.equals("location_latlng") ? "customization_options2_latitude_longitude" : "none";
                                break;
                            case 109935:
                                str2 = strP2.equals("off") ? "customization_options2_off" : "none";
                                break;
                            case 3127568:
                                str2 = strP2.equals("exif") ? "customization_options2_lens_parameter" : "none";
                                break;
                            case 3560141:
                                str2 = strP2.equals("time") ? "customization_options2_time" : "none";
                                break;
                            default:
                                str2 = "none";
                                break;
                        }
                        if (!str2.equals("none")) {
                            params.a(str2, "attr_watermark_customization_options_2");
                        }
                    }
                    if (!bVar.l().d().isEmpty()) {
                        params.a(Float.valueOf(i17.r() * 100), "attr_watermark_transparency");
                    }
                }
                break;
        }
    }

    @Override // Ib.f
    public final Class c() {
        switch (this.f1861a) {
            case 0:
                return m.class;
            case 1:
                return L4.a.class;
            case 2:
                return Hb.a.class;
            case 3:
                return Mb.a.class;
            case 4:
                return Hb.a.class;
            default:
                return com.xiaomi.cam.watermark.b.class;
        }
    }
}
