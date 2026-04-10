package c4;

import androidx.exifinterface.media.ExifInterface;
import b0.C1288b;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes2.dex */
public class l implements j {
    @Override // c4.j
    public int A(boolean z4) {
        return O9.e.anim_top_config_super_eis;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // c4.j
    public int B(String str, boolean z4) {
        int i10 = O9.c.ic_top_bar_quality_720;
        int iHashCode = str.hashCode();
        if (iHashCode == 1567006) {
            return !str.equals("3001") ? i10 : z4 ? O9.c.ic_top_bar_quality_8k : O9.c.ic_menu_quality_8k;
        }
        switch (iHashCode) {
            case 53:
                return (str.equals("5") && !z4) ? O9.c.ic_menu_quality_720 : i10;
            case 54:
                return !str.equals("6") ? i10 : z4 ? O9.c.ic_top_bar_quality_1080 : O9.c.ic_menu_quality_1080;
            case 55:
                return !str.equals("7") ? i10 : z4 ? O9.c.ic_top_config_quality_2_8k : O9.c.ic_top_config_quality_2_8k;
            case 56:
                return !str.equals("8") ? i10 : z4 ? O9.c.ic_top_bar_quality_4k : O9.c.ic_menu_quality_4k;
            default:
                return i10;
        }
    }

    @Override // c4.j
    public int C(boolean z4) {
        return z4 ? O9.e.anim_top_config_eis_on : O9.e.anim_top_config_eis_off;
    }

    @Override // c4.j
    public int D(String str) {
        int i10 = O9.c.ic_top_config_picture_format_jpg;
        int iHashCode = str.hashCode();
        if (iHashCode == -839267980) {
            return !str.equals("Ultra RAW") ? i10 : O9.c.ic_top_config_picture_format_uraw;
        }
        if (iHashCode == 80904) {
            return !str.equals("RAW") ? i10 : O9.c.ic_top_config_picture_format_raw;
        }
        if (iHashCode != 2283624) {
            return i10;
        }
        str.equals("JPEG");
        return i10;
    }

    @Override // c4.j
    public final int E() {
        return O9.c.ic_trigger_privacy_watermark_off_top_mm;
    }

    @Override // c4.j
    public int F(boolean z4) {
        return z4 ? O9.c.ic_config_beauty_on : O9.c.ic_config_beauty_off;
    }

    @Override // c4.j
    public int G() {
        return O9.c.ic_config_super_eis_on_top_mm;
    }

    @Override // c4.j
    public int H() {
        return O9.c.ic_top_config_custom_shutter;
    }

    @Override // c4.j
    public int I(String str) {
        return str.equals(com.android.camera.data.data.c.VALUE_OFF) ? O9.c.ic_car_panning_capture_icon_off : O9.c.ic_car_panning_capture_icon_on;
    }

    @Override // c4.j
    public final int J(boolean z4) {
        return z4 ? O9.e.anim_top_config_dolby_on : O9.e.anim_top_config_dolby_off;
    }

    @Override // c4.j
    public int K(boolean z4) {
        return 0;
    }

    @Override // c4.j
    public int L(boolean z4) {
        return z4 ? O9.c.ic_vector_motionphoto_extra_top_on_mm : O9.c.ic_vector_motionphoto_extra_top_off_mm;
    }

    @Override // c4.j
    public final int M(boolean z4) {
        return z4 ? O9.e.anim_top_config_motion_capture_on : O9.e.anim_top_config_motion_capture_off;
    }

    @Override // c4.j
    public int N(String str) {
        int i10 = O9.c.ic_top_bar_quality_720;
        return (!str.equals("5") && str.equals("6")) ? O9.c.ic_top_bar_quality_1080 : i10;
    }

    @Override // c4.j
    public int O() {
        return O9.c.ic_top_config_macro;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // c4.j
    public int P(String str, boolean z4) {
        int i10 = O9.c.ic_menu_picture_pixel_8;
        switch (str.hashCode()) {
            case -1881634979:
                return !str.equals("REARx1") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_64 : O9.c.ic_menu_picture_pixel_64;
            case -1881634978:
                return !str.equals("REARx2") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_48 : O9.c.ic_menu_picture_pixel_48;
            case -1881634977:
                return !str.equals("REARx3") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_108 : O9.c.ic_menu_picture_pixel_108;
            case -1881634975:
                return !str.equals("REARx5") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_50 : O9.c.ic_menu_picture_pixel_50;
            case -1881634973:
                return !str.equals("REARx7") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_200 : O9.c.ic_menu_picture_pixel_200;
            case -1881634972:
                return !str.equals("REARx8") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_32 : O9.c.ic_menu_picture_pixel_32;
            case -1646910312:
                return !str.equals("PIXEL_100") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_100 : O9.c.ic_menu_picture_pixel_100;
            case 159179935:
                return (str.equals("PIXEL_8") && z4) ? O9.c.ic_top_bar_picture_pixel_8 : i10;
            case 485391312:
                return !str.equals("PIXEL_12_5") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_12_5 : O9.c.ic_menu_picture_pixel_12_5;
            case 639610522:
                return !str.equals("PIXEL_12") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_12 : O9.c.ic_menu_picture_pixel_12;
            case 639610526:
                return !str.equals("PIXEL_16") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_16 : O9.c.ic_menu_picture_pixel_16;
            default:
                return i10;
        }
    }

    @Override // c4.j
    public final int Q() {
        return O9.c.ic_back_mm;
    }

    @Override // c4.j
    public int R() {
        return O9.c.ic_watermark_top_cloud_config;
    }

    @Override // c4.j
    public int S() {
        return O9.c.ic_portrait_deblur_on_top_mm;
    }

    @Override // c4.j
    public int T(String str) {
        int i10 = O9.c.ic_top_config_timer_menu;
        int iHashCode = str.hashCode();
        if (iHashCode == 48) {
            return !str.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? i10 : O9.c.ic_top_config_timer_off;
        }
        if (iHashCode == 51) {
            return !str.equals(ExifInterface.GPS_MEASUREMENT_3D) ? i10 : O9.c.ic_top_config_timer_3s;
        }
        if (iHashCode == 53) {
            return !str.equals("5") ? i10 : O9.c.ic_top_config_timer_5s;
        }
        if (iHashCode != 1444) {
            return (iHashCode == 1567 && str.equals("10")) ? O9.c.ic_top_config_timer_10s : i10;
        }
        str.equals("-1");
        return i10;
    }

    @Override // c4.j
    public int U(String str, boolean z4) {
        int i10 = O9.c.ic_top_config_fps_24;
        int iHashCode = str.hashCode();
        return iHashCode != 0 ? iHashCode != 1602 ? iHashCode != 1722 ? (iHashCode == 48687 && str.equals("120")) ? z4 ? O9.c.ic_top_config_fps_120 : O9.c.ic_config_120fps_top_mm : i10 : !str.equals("60") ? i10 : z4 ? O9.c.ic_top_config_fps_60 : O9.c.ic_config_60fps_top_mm : (str.equals("24") && !z4) ? O9.c.ic_config_24fps_top_mm : i10 : !str.equals("") ? i10 : z4 ? O9.c.ic_top_config_fps_30 : O9.c.ic_config_30fps_top_mm;
    }

    @Override // c4.j
    public int V(String str) {
        String str2;
        int i10 = O9.c.ic_top_config_hdr_auto;
        int iHashCode = str.hashCode();
        if (iHashCode == -1039745817) {
            return !str.equals("normal") ? i10 : O9.c.ic_new_config_hdr_normal_top_mm;
        }
        if (iHashCode == 3551) {
            str2 = "on";
        } else {
            if (iHashCode == 109935) {
                return !str.equals("off") ? i10 : O9.c.ic_top_config_hdr_off;
            }
            if (iHashCode != 3005871) {
                return i10;
            }
            str2 = TtmlNode.TEXT_EMPHASIS_AUTO;
        }
        str.equals(str2);
        return i10;
    }

    @Override // c4.j
    public int W() {
        return O9.c.ic_top_config_video_prompter;
    }

    @Override // c4.j
    public final int X() {
        return O9.c.ic_menu_cine_master;
    }

    @Override // c4.j
    public int Y(boolean z4) {
        return z4 ? O9.e.top_car_panning_capture_on : O9.e.top_car_panning_capture_off;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // c4.j
    public int Z(String str) {
        int i10 = O9.c.ic_top_config_aspect_ratio_3_4;
        if (Xe.k.E(C1288b.f11254a, str)) {
            return kotlin.jvm.internal.l.a(str, "2.39x1") ? O9.c.ic_top_config_cinematic_ratio : kotlin.jvm.internal.l.a(str, "2.39x1_new") ? O9.c.ic_top_config_aspect_ratio_2_39_1 : O9.c.ic_top_config_aspect_ratio_full;
        }
        if (str == null) {
            return i10;
        }
        switch (str.hashCode()) {
            case -1553461444:
                return !str.equals("2.39x1_new") ? i10 : O9.c.ic_top_config_aspect_ratio_2_39_1;
            case 50858:
                return !str.equals("1x1") ? i10 : O9.c.ic_top_config_aspect_ratio_1_1;
            case 52781:
                return !str.equals("3x2") ? i10 : O9.c.ic_top_config_aspect_ratio_2_3;
            case 53743:
                str.equals("4x3");
                return i10;
            case 1515430:
                return !str.equals("16x9") ? i10 : O9.c.ic_top_config_aspect_ratio_9_16;
            case 1475517403:
                return !str.equals("2.39x1") ? i10 : O9.c.ic_top_config_cinematic_ratio;
            default:
                return i10;
        }
    }

    @Override // c4.j
    public final int a() {
        return O9.c.ic_vector_cine_camera;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // c4.j
    public final int a0(String str) {
        int i10 = O9.c.ic_new_config_flash_off_mm;
        switch (str.hashCode()) {
            case 48:
                str.equals(SessionDescription.SUPPORTED_SDP_VERSION);
                return i10;
            case 49:
                return !str.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? i10 : O9.c.ic_new_config_flash_on_mm;
            case 50:
                return !str.equals(ExifInterface.GPS_MEASUREMENT_2D) ? i10 : O9.c.ic_new_config_flash_torch_mm;
            case 51:
                return !str.equals(ExifInterface.GPS_MEASUREMENT_3D) ? i10 : O9.c.ic_new_config_flash_auto_mm;
            default:
                return i10;
        }
    }

    @Override // c4.j
    public int b(boolean z4) {
        return O9.e.anim_top_config_night_video_on;
    }

    @Override // c4.j
    public final int b0(String str) {
        return str.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? O9.c.ic_cvtype_item_2_mm : O9.c.ic_cvtype_item_1_mm;
    }

    @Override // c4.j
    public int c(boolean z4) {
        return O9.e.anim_top_config_macro;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // c4.j
    public final int c0(String str) {
        int i10 = O9.c.ic_new_config_meter_frame_average;
        switch (str.hashCode()) {
            case 48:
                str.equals(SessionDescription.SUPPORTED_SDP_VERSION);
                return i10;
            case 49:
                return !str.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? i10 : O9.c.ic_new_config_meter_center_weighted;
            case 50:
                return !str.equals(ExifInterface.GPS_MEASUREMENT_2D) ? i10 : O9.c.ic_new_config_meter_spot_metering;
            default:
                return i10;
        }
    }

    @Override // c4.j
    public int d(boolean z4) {
        return 0;
    }

    @Override // c4.j
    public final int d0() {
        return O9.c.ic_config_ai_glens_outer_mm;
    }

    @Override // c4.j
    public final int e(String str) {
        return str.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? O9.c.ic_cvtype_item_2_top_mm : O9.c.ic_cvtype_item_1_top_mm;
    }

    @Override // c4.j
    public int e0(boolean z4) {
        return z4 ? O9.e.top_anim_portrait_repair_on_top_mm : O9.e.top_anim_portrait_repair_off;
    }

    @Override // c4.j
    public int f(boolean z4, boolean z7) {
        return z4 ? z7 ? O9.e.top_anim_liveshot_on_halo : O9.e.top_anim_liveshot_on : z7 ? O9.e.top_anim_liveshot_off_halo : O9.e.top_anim_liveshot_off;
    }

    @Override // c4.j
    public final int f0() {
        return O9.c.ic_vector_cine_monitor;
    }

    @Override // c4.j
    public final int g() {
        return O9.c.ic_trigger_privacy_watermark_off_mm;
    }

    @Override // c4.j
    public int g0(String str) {
        int i10 = O9.c.ic_top_config_lofic;
        if (!str.equals(TtmlNode.TEXT_EMPHASIS_AUTO)) {
            str.equals("on");
        }
        return i10;
    }

    @Override // c4.j
    public int h() {
        return O9.c.ic_top_config_log;
    }

    @Override // c4.j
    public int h0(String str) {
        return 0;
    }

    @Override // c4.j
    public int i() {
        return O9.c.ic_top_config_timer_burst;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // c4.j
    public final int j(String str) {
        int i10 = O9.c.ic_new_config_flash_off_top_mm;
        switch (str.hashCode()) {
            case 48:
                str.equals(SessionDescription.SUPPORTED_SDP_VERSION);
                return i10;
            case 49:
                return !str.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? i10 : O9.c.ic_new_config_flash_on_top_mm;
            case 50:
                return !str.equals(ExifInterface.GPS_MEASUREMENT_2D) ? i10 : O9.c.ic_new_config_flash_torch_top_mm;
            case 51:
                return !str.equals(ExifInterface.GPS_MEASUREMENT_3D) ? i10 : O9.c.ic_new_config_flash_auto_top_mm;
            default:
                return i10;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // c4.j
    public int k(String str) {
        int i10 = O9.c.ic_top_config_fps_120;
        switch (str.hashCode()) {
            case -1389749664:
                if (!str.equals("slow_motion_960_direct")) {
                    return i10;
                }
                return O9.c.ic_top_config_fps_960;
            case -1299788783:
                return !str.equals("slow_motion_1920") ? i10 : O9.c.ic_top_config_fps_1920;
            case -1299730100:
                return !str.equals("slow_motion_3840") ? i10 : O9.c.ic_top_config_fps_3840;
            case -1150307548:
                str.equals("slow_motion_120");
                return i10;
            case -1150306525:
                return !str.equals("slow_motion_240") ? i10 : O9.c.ic_top_config_fps_240;
            case -1150304479:
                if (!str.equals("slow_motion_480")) {
                    return i10;
                }
                break;
            case -1150299736:
                if (!str.equals("slow_motion_960")) {
                    return i10;
                }
                return O9.c.ic_top_config_fps_960;
            case 272876231:
                if (!str.equals("slow_motion_480_direct")) {
                    return i10;
                }
                break;
            default:
                return i10;
        }
        return O9.c.ic_top_config_fps_480;
    }

    @Override // c4.j
    public final int l() {
        return O9.c.ic_vector_pro_video_recording_simple_cv;
    }

    @Override // c4.j
    public int m(boolean z4) {
        return z4 ? O9.c.ic_motionphoto_on_mm : O9.c.ic_motionphoto_off_mm;
    }

    @Override // c4.j
    public int n(boolean z4) {
        return 0;
    }

    @Override // c4.j
    public int o(boolean z4) {
        return z4 ? O9.c.ic_config_beauty_on : O9.c.ic_config_beauty_off;
    }

    @Override // c4.j
    public final int p() {
        return O9.c.custom_shutter_remove;
    }

    @Override // c4.j
    public final int q() {
        return O9.c.ic_vector_config_equip_street;
    }

    @Override // c4.j
    public int r(boolean z4) {
        return 0;
    }

    @Override // c4.j
    public final int s(String str) {
        return str.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? O9.c.ic_cvtype_item_master : O9.c.ic_cvtype_item_other;
    }

    @Override // c4.j
    public int t() {
        return O9.c.ic_vector_config_extra_super_night_video;
    }

    @Override // c4.j
    public final int u(String str) {
        int i10 = O9.c.ic_new_config_flash_fill_light_off;
        int iHashCode = str.hashCode();
        return iHashCode != 48 ? iHashCode != 51 ? iHashCode != 48629 ? (iHashCode == 48632 && str.equals("107")) ? O9.c.ic_new_config_flash_fill_light_soft_light_top_mm : i10 : !str.equals("104") ? i10 : O9.c.ic_new_config_flash_fill_light_soft_halo_top_mm : !str.equals(ExifInterface.GPS_MEASUREMENT_3D) ? i10 : O9.c.ic_new_config_flash_fill_light_auto_top_mm : !str.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? i10 : O9.c.ic_new_config_flash_fill_light_off_top_mm;
    }

    @Override // c4.j
    public int v(boolean z4) {
        return 0;
    }

    @Override // c4.j
    public final int w(String str) {
        return str.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? O9.c.ic_cvtype_item_master_top_menu : O9.c.ic_cvtype_item_other_top_menu;
    }

    @Override // c4.j
    public final int x(String str) {
        int i10 = O9.c.ic_new_config_flash_fill_light_off;
        int iHashCode = str.hashCode();
        if (iHashCode != 48) {
            return iHashCode != 51 ? iHashCode != 48629 ? (iHashCode == 48632 && str.equals("107")) ? O9.c.ic_new_config_flash_fill_light_soft_light : i10 : !str.equals("104") ? i10 : O9.c.ic_new_config_flash_fill_light_soft_halo : !str.equals(ExifInterface.GPS_MEASUREMENT_3D) ? i10 : O9.c.ic_new_config_flash_fill_light_auto;
        }
        str.equals(SessionDescription.SUPPORTED_SDP_VERSION);
        return i10;
    }

    @Override // c4.j
    public int y(boolean z4, boolean z7) {
        return z4 ? z7 ? O9.e.top_anim_portraitrepair_on_halo : O9.e.top_anim_portraitrepair_on : z7 ? O9.e.top_anim_portraitrepair_off_halo : O9.e.top_anim_portraitrepair_off;
    }

    @Override // c4.j
    public int z(boolean z4) {
        return 0;
    }
}
