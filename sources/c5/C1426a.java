package c5;

import A.C0542c0;
import A.N2;
import Cg.p;
import Eg.V;
import F3.f;
import P0.d;
import P5.C0998h;
import S3.g;
import W0.y;
import We.j;
import Xe.F;
import Xe.G;
import android.util.SparseArray;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.ItemTouchHelper;
import b0.C1287a0;
import b0.C1293d0;
import b0.C1311m0;
import b0.U0;
import com.android.camera.data.data.c;
import com.android.camera.data.data.h;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.LongExposureModule;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.util.GmsVersion;
import com.google.mlkit.common.MlKitException;
import f0.C2308j;
import f0.f0;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.l;
import miuix.animation.internal.AnimTask;
import org.apache.poi.hpsf.Constants;
import w7.C3593b;

/* JADX INFO: renamed from: c5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1426a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f11683a;
    public static final SparseArray<String> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap<String, String> f11684c;
    public static final String[] d;
    public static final String[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SparseArray<String> f11685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final SparseArray<String> f11686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final SparseArray<String> f11687h;

    static {
        SparseArray<String> sparseArray = new SparseArray<>();
        sparseArray.put(10, "shutter_button");
        sparseArray.put(20, "volume");
        sparseArray.put(40, "keycode_camera");
        sparseArray.put(50, "keycode_dpad");
        sparseArray.put(60, "object_track");
        sparseArray.put(70, "audio_capture");
        sparseArray.put(80, "attr_tap_shoot");
        sparseArray.put(90, "exposure_view");
        sparseArray.put(100, "attr_palm_shutter");
        sparseArray.put(110, "attr_speech_shutter");
        sparseArray.put(140, "shutter_button");
        sparseArray.put(120, "attr_timer_burst");
        sparseArray.put(150, "suspend_shutter");
        sparseArray.put(170, "grip");
        sparseArray.put(180, "remote_control");
        b = sparseArray;
        j[] jVarArr = {new j(SessionDescription.SUPPORTED_SDP_VERSION, "torch_warm"), new j(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, "torch_natural"), new j(ExifInterface.GPS_MEASUREMENT_2D, "torch_cold")};
        HashMap<String, String> map = new HashMap<>(F.H(3));
        G.O(map, jVarArr);
        f11684c = map;
        d = new String[]{"torch_candle", "torch_warm", "torch_warm_natural", "torch_natural", "torch_cool"};
        e = new String[]{"candle", "temp", "bright"};
        SparseArray<String> sparseArray2 = new SparseArray<>();
        y yVar = y.d;
        sparseArray2.put(76, "n_blackgold");
        sparseArray2.put(70, "n_delicacy");
        sparseArray2.put(71, "n_film");
        sparseArray2.put(62, "n_original");
        sparseArray2.put(63, "n_holiday");
        sparseArray2.put(64, "n_oxygen");
        sparseArray2.put(65, "n_mint");
        sparseArray2.put(68, "n_pink_orange");
        sparseArray2.put(104, "m_nude_makeup");
        sparseArray2.put(105, "m_sweet_makeup");
        sparseArray2.put(106, "m_cool_makeup");
        sparseArray2.put(107, "m_neutral_makeup");
        sparseArray2.put(108, "m_hardline_makeup");
        sparseArray2.put(109, "m_soft_makeup");
        sparseArray2.put(73, "n_nature");
        sparseArray2.put(72, "n_japanese");
        sparseArray2.put(74, "n_pink");
        sparseArray2.put(69, "n_lively");
        sparseArray2.put(78, "n_classic");
        sparseArray2.put(77, "n_whiteAndBlack");
        sparseArray2.put(0, "A1_DOC");
        sparseArray2.put(1, "A2_FLOWER");
        sparseArray2.put(2, "A3_FOOD");
        sparseArray2.put(3, "A4_PPT");
        sparseArray2.put(4, "A5_SKY");
        sparseArray2.put(5, "A6_SUNRISE_SUNSET");
        sparseArray2.put(6, "A7_CAT");
        sparseArray2.put(7, "A8_DOG");
        sparseArray2.put(8, "A9_GREEN_PLANTS");
        sparseArray2.put(9, "A10_NIGHT");
        sparseArray2.put(10, "A11_SNOW");
        sparseArray2.put(11, "A12_SEA");
        sparseArray2.put(12, "A13_AUTUMN");
        sparseArray2.put(13, "A14_CANDLELIGHT");
        sparseArray2.put(14, "A15_CAR");
        sparseArray2.put(15, "A16_GRASS");
        sparseArray2.put(16, "A17_MAPLE_LEAVES");
        sparseArray2.put(17, "A18_SUCCULENT");
        sparseArray2.put(18, "A19_BUILDING");
        sparseArray2.put(19, "A20_CITY");
        sparseArray2.put(20, "A21_CLOUD");
        sparseArray2.put(21, "A22_OVERCAST");
        sparseArray2.put(22, "A23_BACKLIGHT");
        sparseArray2.put(23, "A24_SILHOUETTE");
        sparseArray2.put(24, "A25_HUMAN");
        sparseArray2.put(25, "A26_JEWELRY");
        sparseArray2.put(26, "A27_BUDDHA");
        sparseArray2.put(27, "A28_COW");
        sparseArray2.put(28, "A29_CURRY");
        sparseArray2.put(29, "A30_MOTORBIKE");
        sparseArray2.put(30, "A31_TEMPLE");
        sparseArray2.put(31, "A32_BEACH");
        sparseArray2.put(32, "A33_DRIVING");
        sparseArray2.put(140, "bi_sunny");
        sparseArray2.put(141, "bi_pink");
        sparseArray2.put(142, "bi_strong");
        sparseArray2.put(133, "n_kc64");
        sparseArray2.put(134, "n_v_250");
        sparseArray2.put(135, "n_h_400");
        sparseArray2.put(136, "n_kp_160");
        sparseArray2.put(137, "n_fc_400");
        sparseArray2.put(138, "n_c_50d");
        sparseArray2.put(139, "n_kg_200");
        sparseArray2.put(143, "bi_m_dusk");
        sparseArray2.put(144, "bi_m_tea");
        sparseArray2.put(124, "r600");
        sparseArray2.put(125, "p100f");
        sparseArray2.put(126, "f50");
        sparseArray2.put(110, "v_summer_day");
        sparseArray2.put(111, "v_fantasy");
        sparseArray2.put(112, "v_meet");
        sparseArray2.put(113, "v_wind_sing");
        sparseArray2.put(114, "v_lost");
        sparseArray2.put(115, "v_central");
        sparseArray2.put(116, "v_northern_europe");
        sparseArray2.put(117, "v_rome");
        sparseArray2.put(118, "v_blackgold");
        sparseArray2.put(119, "v_orange");
        sparseArray2.put(120, "v_cyberpink");
        sparseArray2.put(121, "v_blackice");
        sparseArray2.put(66, "male_cold");
        sparseArray2.put(67, "male_young");
        sparseArray2.put(52, "cv_nat");
        sparseArray2.put(51, "cv_viv");
        sparseArray2.put(53, "cv_bwnat");
        sparseArray2.put(54, "cv_bwHC");
        sparseArray2.put(55, "cv_sepia");
        sparseArray2.put(56, "cv_blue");
        sparseArray2.put(84, "n_kc64");
        sparseArray2.put(85, "n_v_250");
        sparseArray2.put(86, "n_h_400");
        sparseArray2.put(87, "n_kp_160");
        sparseArray2.put(88, "n_fc_400");
        sparseArray2.put(89, "n_c_50d");
        sparseArray2.put(90, "n_kg_200");
        sparseArray2.put(81, "r600");
        sparseArray2.put(82, "p100f");
        sparseArray2.put(83, "f50");
        sparseArray2.put(57, "n_flowers");
        sparseArray2.put(91, "neuter");
        sparseArray2.put(92, "cream");
        sparseArray2.put(93, "pure_white");
        sparseArray2.put(94, "bright");
        sparseArray2.put(95, "fresh");
        sparseArray2.put(96, "clearness");
        sparseArray2.put(61, "clear_cut");
        sparseArray2.put(60, "negative_film");
        sparseArray2.put(79, "600f");
        sparseArray2.put(80, "bf70");
        sparseArray2.put(230, "n_cc");
        sparseArray2.put(231, "n_nc");
        sparseArray2.put(58, "warm_blue");
        sparseArray2.put(59, "forest_green");
        sparseArray2.put(223, "effect_rh");
        sparseArray2.put(225, "effect_tc");
        f11685f = sparseArray2;
        SparseArray<String> sparseArray3 = new SparseArray<>();
        sparseArray3.put(161, "M_funTinyVideo_");
        sparseArray3.put(183, "M_miLive_");
        sparseArray3.put(190, "M_miLive_");
        sparseArray3.put(184, "M_funArMimoji2_");
        sparseArray3.put(203, "M_funArMimoji2_");
        sparseArray3.put(163, "M_capture_");
        sparseArray3.put(167, "M_manual_");
        sparseArray3.put(171, "M_portrait_");
        sparseArray3.put(166, "M_panorama_");
        sparseArray3.put(176, "M_panorama_");
        sparseArray3.put(172, "M_newSlowMotion_");
        sparseArray3.put(162, "M_recordVideo_");
        sparseArray3.put(169, "M_fastMotion_");
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.n0();
        sparseArray3.put(204, "M_dual_video_");
        sparseArray3.put(173, "M_superNight_");
        sparseArray3.put(214, "M_superNightVideo_");
        sparseArray3.put(175, "M_48mPixel_");
        sparseArray3.put(180, "M_proVideo_");
        sparseArray3.put(164, "M_cinemaster_");
        sparseArray3.put(185, "M_clone_");
        sparseArray3.put(186, "M_Doc_");
        sparseArray3.put(211, "M_film_");
        sparseArray3.put(208, "M_film_exposuredelay_");
        sparseArray3.put(212, "M_film_paralleldream_");
        sparseArray3.put(MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, "M_film_slow_shutter_");
        sparseArray3.put(217, "M_film_time_backflow_");
        sparseArray3.put(213, "M_film_time_freeze_");
        sparseArray3.put(189, "M_film_dolly_zoom_");
        sparseArray3.put(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, "M_ai_watermark_");
        sparseArray3.put(224, "M_cosmetic_mirror_");
        sparseArray3.put(225, "M_street_");
        sparseArray3.put(229, "M_street_new");
        sparseArray3.put(187, "M_ambilight_");
        sparseArray3.put(191, "M_ambilight_");
        sparseArray3.put(188, "M_superMoon_");
        sparseArray3.put(179, "M_liveVlog_");
        sparseArray3.put(209, "M_liveVlog_");
        sparseArray3.put(219, "M_vlog2.0_");
        sparseArray3.put(220, "M_Short_film_");
        sparseArray3.put(182, "M_idCard_");
        sparseArray3.put(210, "M_clone_");
        sparseArray3.put(227, "M_movie_");
        sparseArray3.put(228, "M_instant");
        f11686g = sparseArray3;
        SparseArray<String> sparseArray4 = new SparseArray<>();
        sparseArray4.put(0, TtmlNode.TEXT_EMPHASIS_AUTO);
        sparseArray4.put(125, "1/8000s");
        sparseArray4.put(156, "1/6400s");
        sparseArray4.put(200, "1/5000s");
        sparseArray4.put(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, "1/4000s");
        sparseArray4.put(312, "1/3200s");
        sparseArray4.put(400, "1/2500s");
        sparseArray4.put(LongExposureModule.NEXT_UPDATE_DELAY, "1/2000s");
        sparseArray4.put(625, "1/1600s");
        sparseArray4.put(800, "1/1250s");
        sparseArray4.put(1000, "1/1000s");
        sparseArray4.put(Constants.CP_WINDOWS_1250, "1/800s");
        sparseArray4.put(1562, "1/640s");
        sparseArray4.put(2000, "1/500s");
        sparseArray4.put(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, "1/400s");
        sparseArray4.put(3125, "1/320s");
        sparseArray4.put(AnimTask.MAX_MAIN_THREAD_TASK_SIZE, "1/250s");
        sparseArray4.put(5000, "1/200s");
        sparseArray4.put(6250, "1/160s");
        sparseArray4.put(8000, "1/125s");
        sparseArray4.put(10000, "1/100s");
        sparseArray4.put(12500, "1/80s");
        sparseArray4.put(16670, "1/60s");
        sparseArray4.put(AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH, "1/50s");
        sparseArray4.put(25000, "1/40s");
        sparseArray4.put(33300, "1/30s");
        sparseArray4.put(MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND, "1/25s");
        sparseArray4.put(50000, "1/20s");
        sparseArray4.put(66700, "1/15s");
        sparseArray4.put(76900, "1/13s");
        sparseArray4.put(AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND, "1/10s");
        sparseArray4.put(125000, "1/8s");
        sparseArray4.put(166700, "1/6s");
        sparseArray4.put(200000, "1/5s");
        sparseArray4.put(250000, "1/4s");
        sparseArray4.put(333000, "0.3s");
        sparseArray4.put(400000, "0.4s");
        sparseArray4.put(500000, "0.5s");
        sparseArray4.put(667000, "0.6s");
        sparseArray4.put(769000, "0.8s");
        sparseArray4.put(1000000, "1s");
        sparseArray4.put(2000000, "2s");
        sparseArray4.put(4000000, "4s");
        sparseArray4.put(GmsVersion.VERSION_SAGA, "8s");
        sparseArray4.put(16000000, "16s");
        sparseArray4.put(32000000, "32s");
        f11687h = sparseArray4;
    }

    public static final String a(String str) {
        if (str != null) {
            if (U0.i(str)) {
                return str;
            }
            int i10 = Ch.j.i(-1, str);
            if (i10 == 1) {
                return TtmlNode.TEXT_EMPHASIS_AUTO;
            }
            if (i10 == 2) {
                return "incandescent";
            }
            if (i10 == 3) {
                return "fluorescent";
            }
            if (i10 == 5) {
                return "daylight";
            }
            if (i10 == 6) {
                return "cloudy-daylight";
            }
        }
        return "others";
    }

    @JacocoForceIgnore
    public static final String b(String str) {
        if (str != null) {
            try {
                int i10 = (int) (Long.parseLong(str) / ((long) 1000));
                if (i10 >= 1000000) {
                    return (i10 / 1000000) + "s";
                }
                String str2 = f11687h.get(i10);
                if (str2 != null) {
                    return str2;
                }
            } catch (NumberFormatException unused) {
                Log.e("BizTrackUtil", "invalid exposure time ".concat(str), new Object[0]);
            }
        }
        Log.e("BizTrackUtil", N2.g("unexpected exposure time ", str), new Object[0]);
        return TtmlNode.TEXT_EMPHASIS_AUTO;
    }

    public static final String c(int i10) {
        String strValueOf;
        int i11 = i10 & 255;
        boolean z4 = i11 == 0;
        if (d.f6479w == i10 || z4) {
            return "reset";
        }
        int i12 = i10 >> 16;
        if (i12 == 1 || i12 == 2 || i12 == 3 || i12 == 10 || i12 == 15 || i12 == 19 || i12 == 20) {
            strValueOf = f11685f.get(i10 & 65535);
        } else {
            int i13 = i10 >> 8;
            if (i13 == 7 || i13 == 18) {
                i10 = i11;
            }
            strValueOf = String.valueOf(i10);
        }
        return strValueOf == null ? "none" : strValueOf;
    }

    public static final String d(int i10) {
        return i10 == 0 ? SessionDescription.SUPPORTED_SDP_VERSION : V.d(i10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        if (r7.i() != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0078, code lost:
    
        if (r7.i() != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b0, code lost:
    
        if (r7.equals("106") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b9, code lost:
    
        if (r7.equals("105") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ce, code lost:
    
        if (r7.equals("103") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d5, code lost:
    
        if (r7.equals(androidx.exifinterface.media.ExifInterface.GPS_MEASUREMENT_3D) == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d8, code lost:
    
        return com.google.android.exoplayer2.text.ttml.TtmlNode.TEXT_EMPHASIS_AUTO;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:?, code lost:
    
        return "torch_bright_manual";
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String e(String str) {
        if (str == null) {
            return "others";
        }
        int iHashCode = str.hashCode();
        String str2 = "halo_flash";
        switch (iHashCode) {
            case 48:
                if (str.equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
                    return "off";
                }
                Log.e("BizTrackUtil", "unexpected flash mode ".concat(str), new Object[0]);
                return "others";
            case 49:
                if (str.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                    return "on";
                }
                Log.e("BizTrackUtil", "unexpected flash mode ".concat(str), new Object[0]);
                return "others";
            case 50:
                if (str.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                    if (Z.a.f().I()) {
                        return "torch";
                    }
                    return str2;
                }
                Log.e("BizTrackUtil", "unexpected flash mode ".concat(str), new Object[0]);
                return "others";
            case 51:
                break;
            default:
                switch (iHashCode) {
                    case 48628:
                        break;
                    case 48629:
                        if (str.equals("104")) {
                            return "halo";
                        }
                        Log.e("BizTrackUtil", "unexpected flash mode ".concat(str), new Object[0]);
                        return "others";
                    case 48630:
                        break;
                    case 48631:
                        break;
                    case 48632:
                        if (str.equals("107")) {
                            if (!C0998h.T1()) {
                                c cVar = (c) Z.a.a().v(C1287a0.class);
                                l.c(cVar);
                                return (cVar.getItems() == null || cVar.getItems().size() == 0) ? "others" : String.valueOf(f11684c.get(cVar.getComponentValue(FragmentTopAlert.FRAGMENT_INFO)));
                            }
                            f0 f0Var = (f0) Z.a.i().v(f0.class);
                            l.c(f0Var);
                            String componentValue = f0Var.getComponentValue(FragmentTopAlert.FRAGMENT_INFO);
                            str2 = "torch_bright_auto";
                            if (componentValue != null) {
                                switch (componentValue.hashCode()) {
                                    case 49:
                                        if (componentValue.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                                        }
                                        break;
                                    case 50:
                                        if (componentValue.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                                            return "torch_temp";
                                        }
                                        break;
                                    case 51:
                                        if (componentValue.equals(ExifInterface.GPS_MEASUREMENT_3D)) {
                                            return "torch_loop";
                                        }
                                        break;
                                }
                            }
                            break;
                        }
                        Log.e("BizTrackUtil", "unexpected flash mode ".concat(str), new Object[0]);
                        return "others";
                    default:
                        Log.e("BizTrackUtil", "unexpected flash mode ".concat(str), new Object[0]);
                        return "others";
                }
                break;
        }
    }

    public static final String f(int i10) {
        float fV;
        C2308j c2308j = (C2308j) Z.a.i().v(C2308j.class);
        l.c(c2308j);
        if (!c2308j.f21860f0) {
            if (!c2308j.f21862g0) {
                return "";
            }
            String strR = C2308j.r(Float.valueOf(c2308j.getComponentValue(i10)).floatValue());
            l.e(strR, "getApertureTipName(...)");
            return strR;
        }
        try {
            Object objV = Z.a.a().v(C1311m0.class);
            l.c(objV);
            String componentValue = ((C1311m0) objV).getComponentValue(i10);
            l.e(componentValue, "getComponentValue(...)");
            fV = Float.parseFloat(componentValue);
        } catch (Exception unused) {
            fV = c2308j.v();
        }
        String strR2 = C2308j.r(fV);
        l.e(strR2, "getApertureTipName(...)");
        return strR2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String g(String str) {
        f0 f0Var;
        if (!"107".equals(str) || !C0998h.T1() || (f0Var = (f0) Z.a.i().v(f0.class)) == null) {
            return null;
        }
        String componentValue = f0Var.getComponentValue(FragmentTopAlert.FRAGMENT_INFO);
        if (componentValue != null) {
            switch (componentValue.hashCode()) {
                case 49:
                    if (componentValue.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                        if (f0Var.i()) {
                            return null;
                        }
                        return String.valueOf(f0Var.f21838g);
                    }
                    break;
                case 50:
                    if (componentValue.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                        double dMax = (int) Math.max(0.0d, f0Var.f21839h);
                        return d[(int) Math.min(dMax, r5.length - 1)];
                    }
                    break;
                case 51:
                    if (componentValue.equals(ExifInterface.GPS_MEASUREMENT_3D)) {
                        double dMax2 = (int) Math.max(0.0d, f0Var.f21837f);
                        return e[(int) Math.min(dMax2, r5.length - 1)];
                    }
                    break;
            }
        }
        if (f0Var.i()) {
            return null;
        }
        return String.valueOf(f0Var.f21838g);
    }

    public static final String h() {
        int iR = C0998h.R(f.T().P());
        if (((C1293d0) C0542c0.g(C1293d0.class)).y()) {
            iR = 6;
        }
        String str = iR != 1 ? iR != 2 ? iR != 3 ? iR != 4 ? iR != 6 ? null : "200MP" : "50MP" : "108MP" : "64MP" : "48MP";
        if (str == null) {
            return null;
        }
        return com.android.camera.data.data.j.X() ? str : "off";
    }

    @JacocoForceIgnore
    public static final String i(String str) {
        if (str == null) {
            return str;
        }
        if (TtmlNode.TEXT_EMPHASIS_AUTO.equalsIgnoreCase(str)) {
            return TtmlNode.TEXT_EMPHASIS_AUTO;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        l.e(upperCase, "toUpperCase(...)");
        if (p.W(upperCase, ExifInterface.TAG_RW2_ISO, 0, false, 6) <= -1) {
            return str;
        }
        String strSubstring = str.substring(3);
        l.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String j(int i10) {
        String str = f11686g.get(i10);
        if (str == null) {
            str = "M_unspecified_";
        }
        return ("M_capture_".equals(str) && ((T3.a) g.a.f8386a.c(T3.a.class)).Ya()) ? "M_square_" : str;
    }

    public static final String k(int i10) {
        return i10 != 3 ? i10 != 4 ? i10 != 5 ? i10 != 6 ? "unknown" : "T2B" : "B2T" : "R2L" : "L2R";
    }

    public static final String l(int i10) {
        if (d.f6466Y == i10) {
            return "none";
        }
        String str = null;
        if ((i10 >> 16) == 17) {
            int i11 = i10 & 65535;
            y yVar = y.d;
            if (i11 == 163) {
                str = "high_contrast";
            } else {
                y yVar2 = y.d;
                if (i11 == 164) {
                    str = "high_texture";
                } else {
                    y yVar3 = y.d;
                    if (i11 == 165) {
                        str = "black_white";
                    }
                }
            }
        }
        return str == null ? "none" : str;
    }

    public static final String m(int i10, int i11) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3593b.u()) {
            if (i11 == 166 || i11 == 167) {
                String strF = com.android.camera.data.data.j.f(i11);
                if ("ultra".equals(strF)) {
                    return Wb.g.n(Wb.g.f9889a);
                }
                if ("tele".equals(strF)) {
                    return Wb.g.n(Wb.g.d());
                }
                if ("Standalone".equals(strF)) {
                    return Wb.g.n(Wb.g.e());
                }
                if ("wide".equals(strF)) {
                    return Wb.g.n(1.0f);
                }
            }
            return Wb.g.n(h.J(i11));
        }
        if (i10 == f.T().A()) {
            return androidx.concurrent.futures.a.e(i10, "_RearUltra");
        }
        if (i10 == f.T().h() && c3593b.e.R6()) {
            return androidx.concurrent.futures.a.e(i10, "_RearMacro");
        }
        if (i10 == f.T().j()) {
            return androidx.concurrent.futures.a.e(i10, "_RearTele2x");
        }
        if (i10 == f.T().s()) {
            return androidx.concurrent.futures.a.e(i10, "_RearTele4x");
        }
        if (i10 == f.T().x()) {
            return androidx.concurrent.futures.a.e(i10, "_RearWide");
        }
        return null;
    }
}
