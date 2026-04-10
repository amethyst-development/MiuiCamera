package c4;

import androidx.exifinterface.media.ExifInterface;
import b0.C1288b;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends m {
    @Override // c4.l, c4.j
    public final int A(boolean z4) {
        return z4 ? O9.e.anim_top_config_super_eis_on_lc : O9.e.anim_top_config_super_eis_off_lc;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // c4.m, c4.l, c4.j
    public final int B(String str, boolean z4) {
        int i10 = O9.c.ic_top_bar_quality_720_ox;
        int iHashCode = str.hashCode();
        if (iHashCode == 1567006) {
            return !str.equals("3001") ? i10 : z4 ? O9.c.ic_top_bar_quality_8k_ox : O9.c.ic_menu_quality_8k;
        }
        switch (iHashCode) {
            case 53:
                return (str.equals("5") && !z4) ? O9.c.ic_menu_quality_720 : i10;
            case 54:
                return !str.equals("6") ? i10 : z4 ? O9.c.ic_top_bar_quality_1080_ox : O9.c.ic_menu_quality_1080;
            case 55:
                return !str.equals("7") ? i10 : z4 ? O9.c.ic_top_bar_quality_2_8k_ox : O9.c.ic_top_bar_quality_2_8k_ox;
            case 56:
                return !str.equals("8") ? i10 : z4 ? O9.c.ic_top_bar_quality_4k_ox : O9.c.ic_menu_quality_4k;
            default:
                return i10;
        }
    }

    @Override // c4.l, c4.j
    public final int C(boolean z4) {
        return z4 ? O9.e.anim_top_config_eis_on_lc : O9.e.anim_top_config_eis_off_lc;
    }

    @Override // c4.m, c4.l, c4.j
    public final int D(String str) {
        int i10 = O9.c.ic_top_config_picture_format_jpg_ox;
        int iHashCode = str.hashCode();
        if (iHashCode == -839267980) {
            return !str.equals("Ultra RAW") ? i10 : O9.c.ic_top_config_picture_format_uraw_ox;
        }
        if (iHashCode == 80904) {
            return !str.equals("RAW") ? i10 : O9.c.ic_top_config_picture_format_raw_ox;
        }
        if (iHashCode != 2283624) {
            return i10;
        }
        str.equals("JPEG");
        return i10;
    }

    @Override // c4.l, c4.j
    public final int F(boolean z4) {
        return 0;
    }

    @Override // c4.l, c4.j
    public final int G() {
        return 0;
    }

    @Override // c4.l, c4.j
    public final int H() {
        return 0;
    }

    @Override // c4.l, c4.j
    public final int I(String str) {
        return 0;
    }

    @Override // c4.l, c4.j
    public final int K(boolean z4) {
        return z4 ? O9.e.anim_top_config_watermark_on_lc : O9.e.anim_top_config_watermark_off_lc;
    }

    @Override // c4.l, c4.j
    public final int L(boolean z4) {
        return 0;
    }

    @Override // c4.l, c4.j
    public final int O() {
        return 0;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // c4.m, c4.l, c4.j
    public final int P(String str, boolean z4) {
        int i10 = O9.c.ic_menu_picture_pixel_8_ox;
        switch (str.hashCode()) {
            case -1881634979:
                return !str.equals("REARx1") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_64_ox : O9.c.ic_menu_picture_pixel_64_ox;
            case -1881634978:
                return !str.equals("REARx2") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_48_ox : O9.c.ic_menu_picture_pixel_48_ox;
            case -1881634977:
                return !str.equals("REARx3") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_108_ox : O9.c.ic_menu_picture_pixel_108_ox;
            case -1881634975:
                return !str.equals("REARx5") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_50_ox : O9.c.ic_menu_picture_pixel_50_ox;
            case -1881634973:
                return !str.equals("REARx7") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_200_ox : O9.c.ic_menu_picture_pixel_200_ox;
            case -1881634972:
                return !str.equals("REARx8") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_32_ox : O9.c.ic_menu_picture_pixel_32_ox;
            case -1646910312:
                return !str.equals("PIXEL_100") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_100_ox : O9.c.ic_menu_picture_pixel_100_ox;
            case 159179935:
                return (str.equals("PIXEL_8") && z4) ? O9.c.ic_top_bar_picture_pixel_8_ox : i10;
            case 485391312:
                return !str.equals("PIXEL_12_5") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_12_5_ox : O9.c.ic_menu_picture_pixel_12_5_ox;
            case 639610522:
                return !str.equals("PIXEL_12") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_12_ox : O9.c.ic_menu_picture_pixel_12_ox;
            case 639610526:
                return !str.equals("PIXEL_16") ? i10 : z4 ? O9.c.ic_top_bar_picture_pixel_16_ox : O9.c.ic_menu_picture_pixel_16_ox;
            default:
                return i10;
        }
    }

    @Override // c4.l, c4.j
    public final int R() {
        return 0;
    }

    @Override // c4.l, c4.j
    public final int S() {
        return 0;
    }

    @Override // c4.m, c4.l, c4.j
    public final int T(String str) {
        int i10 = O9.c.ic_top_config_timer_menu;
        int iHashCode = str.hashCode();
        if (iHashCode == 48) {
            return !str.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? i10 : O9.c.ic_top_config_timer_off;
        }
        if (iHashCode == 51) {
            return !str.equals(ExifInterface.GPS_MEASUREMENT_3D) ? i10 : O9.c.ic_top_config_timer_3s_ox;
        }
        if (iHashCode == 53) {
            return !str.equals("5") ? i10 : O9.c.ic_top_config_timer_5s_ox;
        }
        if (iHashCode != 1444) {
            return (iHashCode == 1567 && str.equals("10")) ? O9.c.ic_top_config_timer_10s_ox : i10;
        }
        str.equals("-1");
        return i10;
    }

    @Override // c4.m, c4.l, c4.j
    public final int U(String str, boolean z4) {
        int i10 = O9.c.ic_top_bar_fps_24_ox;
        int iHashCode = str.hashCode();
        return iHashCode != 0 ? iHashCode != 1602 ? iHashCode != 1722 ? (iHashCode == 48687 && str.equals("120")) ? z4 ? O9.c.ic_top_bar_fps_120_ox : O9.c.ic_config_120fps_top_mm : i10 : !str.equals("60") ? i10 : z4 ? O9.c.ic_top_bar_fps_60_ox : O9.c.ic_config_60fps_top_mm : (str.equals("24") && !z4) ? O9.c.ic_config_24fps_top_mm : i10 : !str.equals("") ? i10 : z4 ? O9.c.ic_top_bar_fps_30_ox : O9.c.ic_config_30fps_top_mm;
    }

    @Override // c4.m, c4.l, c4.j
    public final int V(String str) {
        return 0;
    }

    @Override // c4.l, c4.j
    public final int W() {
        return 0;
    }

    @Override // c4.l, c4.j
    public final int Y(boolean z4) {
        return z4 ? O9.e.anim_top_config_carpanning_on_lc : O9.e.anim_top_config_carpanning_off_lc;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // c4.m, c4.l, c4.j
    public final int Z(String str) {
        int i10 = O9.c.ic_top_config_aspect_ratio_3_4;
        if (Xe.k.E(C1288b.f11254a, str)) {
            return kotlin.jvm.internal.l.a(str, "2.39x1") ? O9.c.ic_top_config_cinematic_ratio : kotlin.jvm.internal.l.a(str, "2.39x1_new") ? O9.c.ic_top_config_aspect_ratio_2_39_1_ox : O9.c.ic_top_config_aspect_ratio_full_ox;
        }
        if (str == null) {
            return i10;
        }
        switch (str.hashCode()) {
            case -1553461444:
                return !str.equals("2.39x1_new") ? i10 : O9.c.ic_top_config_aspect_ratio_2_39_1_ox;
            case 50858:
                return !str.equals("1x1") ? i10 : O9.c.ic_top_config_aspect_ratio_1_1_ox;
            case 52781:
                return !str.equals("3x2") ? i10 : O9.c.ic_top_config_aspect_ratio_2_3_ox;
            case 53743:
                return !str.equals("4x3") ? i10 : O9.c.ic_top_config_aspect_ratio_3_4_ox;
            case 1515430:
                return !str.equals("16x9") ? i10 : O9.c.ic_top_config_aspect_ratio_9_16_ox;
            case 1475517403:
                return !str.equals("2.39x1") ? i10 : O9.c.ic_top_config_cinematic_ratio;
            default:
                return i10;
        }
    }

    @Override // c4.l, c4.j
    public final int b(boolean z4) {
        return z4 ? O9.e.anim_top_config_night_video_on_lc : O9.e.anim_top_config_night_video_off_lc;
    }

    @Override // c4.l, c4.j
    public final int c(boolean z4) {
        return z4 ? O9.e.anim_top_config_macro_on_lc : O9.e.anim_top_config_macro_off_lc;
    }

    @Override // c4.l, c4.j
    public final int d(boolean z4) {
        return z4 ? O9.e.anim_top_config_timerburst_on_lc : O9.e.anim_top_config_timerburst_off_lc;
    }

    @Override // c4.l, c4.j
    public final int e0(boolean z4) {
        return z4 ? O9.e.anim_top_config_portrait_repair_on_lc : O9.e.anim_top_config_portrait_repair_off_lc;
    }

    @Override // c4.l, c4.j
    public final int f(boolean z4, boolean z7) {
        return z4 ? O9.e.anim_top_config_livephoto_on_lc : O9.e.anim_top_config_livephoto_off_lc;
    }

    @Override // c4.m, c4.l, c4.j
    public final int g0(String str) {
        return 0;
    }

    @Override // c4.m, c4.l, c4.j
    public final int h() {
        return 0;
    }

    @Override // c4.m, c4.l, c4.j
    public final int h0(String str) {
        return kotlin.jvm.internal.l.a(str, "off") ? O9.e.anim_top_config_hdr_off_lc : O9.e.anim_top_config_hdr_on_lc;
    }

    @Override // c4.l, c4.j
    public final int i() {
        return 0;
    }

    @Override // c4.l, c4.j
    public final int m(boolean z4) {
        return 0;
    }

    @Override // c4.l, c4.j
    public final int n(boolean z4) {
        return z4 ? O9.e.anim_top_config_portrait_style_on_lc : O9.e.anim_top_config_portrait_style_off_lc;
    }

    @Override // c4.l, c4.j
    public final int o(boolean z4) {
        return z4 ? O9.c.ic_config_beauty_on : O9.c.ic_config_beauty_off;
    }

    @Override // c4.l, c4.j
    public final int r(boolean z4) {
        return z4 ? O9.e.anim_top_config_custom_shutter_on_lc : O9.e.anim_top_config_custom_shutter_off_lc;
    }

    @Override // c4.l, c4.j
    public final int t() {
        return 0;
    }

    @Override // c4.l, c4.j
    public final int v(boolean z4) {
        return z4 ? O9.e.anim_top_config_video_prompter_on_lc : O9.e.anim_top_config_video_prompter_off_lc;
    }

    @Override // c4.l, c4.j
    public final int y(boolean z4, boolean z7) {
        return z4 ? O9.e.anim_top_config_portrait_repair_on_lc : O9.e.anim_top_config_portrait_repair_off_lc;
    }

    @Override // c4.m, c4.l, c4.j
    public final int z(boolean z4) {
        return z4 ? O9.e.anim_top_config_log_on_lc : O9.e.anim_top_config_log_off_lc;
    }
}
