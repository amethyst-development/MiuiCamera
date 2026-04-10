package v4;

import We.j;
import Xe.G;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.jacoco.JacocoIgnore;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;
import w7.C3593b;

/* JADX INFO: renamed from: v4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3484b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f29088a;
    public static final LinkedHashMap b;

    static {
        j jVar = new j("pref_old_beautify_level_key_capture", "attr_beauty_level");
        j jVar2 = new j("pref_beautify_skin_smooth_ratio_key", "attr_skin_smooth");
        j jVar3 = new j("pref_beautify_skin_color_ratio_key", "attr_skin_color");
        j jVar4 = new j("pref_beautify_enlarge_eye_ratio_key", "attr_enlarge_eye");
        j jVar5 = new j("pref_beautify_slim_face_ratio_key", "attr_slim_face");
        j jVar6 = new j("pref_beautify_color_skin_ratio_key", "attr_select_skincolor");
        j jVar7 = new j("pref_beautify_solid_ratio_key", "attr_solid");
        j jVar8 = new j("pref_beautify_whiten_ratio_key", "attr_whiten");
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        f29088a = G.N(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, new j("pref_beautify_makeup_ratio_key", c3593b.e.X5() == 1 ? "attr_trimming" : "attr_makeup_effect"), new j("pref_beautify_nose_ratio_key", "attr_nose"), new j("pref_beautify_risorius_ratio_key", "attr_risorius"), new j("pref_beautify_lips_ratio_key", "attr_lips"), new j("pref_beautify_chin_ratio_key", "attr_chin"), new j("pref_beautify_neck_ratio_key", "attr_neck"), new j("pref_beautify_smile_ratio_key", "attr_smile"), new j("pref_beautify_slim_nose_ratio_key", "attr_slim_nose"), new j("pref_beautify_hairline_ratio_key", "attr_hairline"), new j("pref_beautify_down_head_narrow", "attr_headsize"), new j("pref_beautify_nose_tip", "attr_nasaltip"), new j("pref_beautify_temple", "attr_temples"), new j("pref_beautify_cheekbone", "attr_cheekbones"), new j("pref_beautify_jaw", "attr_lowerjaw"), new j("pref_beautify_hair_puffy_key", "attr_hair"), new j("pref_beautify_tooth_white_key", "attr_tooth"), new j("pref_beauty_head_slim_ratio", "attr_head_slim"), new j("pref_beauty_body_slim_ratio", "attr_body_slim"), new j("pref_beauty_shoulder_slim_ratio", "attr_shoulder_slim"), new j("key_beauty_leg_slim_ratio", "attr_leg_slim"), new j("pref_beauty_whole_body_slim_ratio", "attr_whole_body_slim"), new j("pref_beauty_butt_slim_ratio", "attr_butt_slim"), new j("RESET", "reset"), new j("pref_beautify_makeups_none", "attr_makeup_none"), new j("pref_beautify_nude_makeups_ratio_key", "attr_makeup_nude"), new j("pref_beautify_toughman_makeups_ratio_key", "attr_makeup_toughman"), new j("pref_beautify_gentleman_makeups_ratio_key", "attr_makeup_gentleman"), new j("pref_beautify_female_pink_makeups_ratio_key", "attr_female_pink"), new j("pref_beautify_female_blue_makeups_ratio_key", "attr_female_blue"), new j("pref_beautify_solid_makeups_ratio_key", "attr_makeup_solid"), new j("-1", "attr_skincolor_back"), new j(SessionDescription.SUPPORTED_SDP_VERSION, "attr_skincolor_off"), new j(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, "attr_skincolor_caramel"), new j(ExifInterface.GPS_MEASUREMENT_2D, "attr_skincolor_wheat"), new j(ExifInterface.GPS_MEASUREMENT_3D, "attr_skincolor_milktea"), new j("4", "attr_skincolor_white"), new j("5", "attr_skincolor_pink"), new j("6", "attr_skincolor_peach"), new j("7", "attr_skincolor_lotus"), new j("8", "attr_skincolor_matte"), new j("pref_ambient_lighting_none", "attr_click_none"), new j("pref_ambient_lighting_purple", "attr_click_mauve"), new j("pref_ambient_lighting_blue", "attr_click_sapphire"), new j("pref_ambient_lighting_nature", "attr_click_gust"), new j("pref_ambient_lighting_clod", "attr_click_beam"), new j("pref_ambient_lighting_warm", "attr_click_flare"));
        b = G.N(new j("pref_old_beautify_level_key_capture", "attr_beauty_level"), new j("pref_beautify_skin_smooth_ratio_key", "attr_click_skin_smooth"), new j("pref_beauty_whole_body_slim_ratio", "attr_click_whole_body_slim_ratio"), new j("key_beauty_leg_slim_ratio", "attr_click_leg_slim_ratio"), new j("pref_beauty_head_slim_ratio", "attr_click_head_slim_ratio"), new j("pref_beauty_body_slim_ratio", "attr_click_body_slim_ratio"), new j("pref_beauty_shoulder_slim_ratio", "attr_click_shoulder_slim_ratio"), new j("pref_beautify_skin_color_ratio_key", "attr_click_skin_color"), new j("pref_beautify_enlarge_eye_ratio_key", "attr_click_enlarge_eye"), new j("pref_beautify_slim_face_ratio_key", "attr_click_slim_face"), new j("pref_beautify_color_skin_ratio_key", "attr_click_select_skincolor"), new j("pref_beautify_solid_ratio_key", "attr_click_solid"), new j("pref_beautify_whiten_ratio_key", "attr_click_whiten"), new j("pref_beautify_makeup_ratio_key", c3593b.e.X5() == 1 ? "attr_trimming" : "attr_makeup_effect"), new j("pref_beautify_nose_ratio_key", "attr_click_nose"), new j("pref_beautify_risorius_ratio_key", "attr_click_risorius"), new j("pref_beautify_lips_ratio_key", "attr_click_lips"), new j("pref_beautify_chin_ratio_key", "attr_click_chin"), new j("pref_beautify_neck_ratio_key", "attr_click_neck"), new j("pref_beautify_smile_ratio_key", "attr_click_smile"), new j("pref_beautify_slim_nose_ratio_key", "attr_click_slim_nose"), new j("pref_beautify_hairline_ratio_key", "attr_click_hairline"), new j("pref_beautify_down_head_narrow", "attr_click_headsize"), new j("pref_beautify_nose_tip", "attr_click_nasaltip"), new j("pref_beautify_temple", "attr_click_temples"), new j("pref_beautify_cheekbone", "attr_click_cheekbones"), new j("pref_beautify_jaw", "attr_click_lowerjaw"), new j("pref_beautify_hair_puffy_key", "attr_click_hair"), new j("pref_beautify_tooth_white_key", "attr_click_tooth"), new j("pref_beautify_makeups_none", "attr_click_makeup_none"), new j("pref_beautify_nude_makeups_ratio_key", "attr_click_makeup_nude"), new j("pref_beautify_toughman_makeups_ratio_key", "attr_click_makeup_toughman"), new j("pref_beautify_gentleman_makeups_ratio_key", "attr_click_makeup_gentleman"), new j("pref_beautify_female_pink_makeups_ratio_key", "attr_click_female_pink"), new j("pref_beautify_female_blue_makeups_ratio_key", "attr_click_female_blue"), new j("pref_beautify_solid_makeups_ratio_key", "attr_click_makeup_solid"), new j("pref_beautify_danyan_makeups_ratio_key", "attr_click_nude"), new j("pref_beautify_xiazhi_makeups_ratio_key", "attr_click_eyeshade"), new j("pref_beautify_yuanqi_makeups_ratio_key", "attr_click_fresh"), new j("pref_beautify_ruanmei_makeups_ratio_key", "attr_click_teen"), new j("pref_beautify_qianjin_makeups_ratio_key", "attr_click_auburn"), new j("pref_beautify_yanku_makeups_ratio_key", "attr_click_icequeen"), new j("pref_beautify_qcy_makeups_ratio_key", "attr_click_qcy"), new j("pref_beautify_myq_makeups_ratio_key", "attr_click_myq"), new j("pref_beautify_xqc_makeups_ratio_key", "attr_click_xqc"), new j("pref_beautify_mll_makeups_ratio_key", "attr_click_mll"), new j("pref_beautify_bms_makeups_ratio_key", "attr_click_bms"), new j("pref_beautify_lts_makeups_ratio_key", "attr_click_lts"), new j("-1", "attr_click_skincolor_back"), new j(SessionDescription.SUPPORTED_SDP_VERSION, "attr_click_skincolor_off"), new j(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, "attr_click_skincolor_caramel"), new j(ExifInterface.GPS_MEASUREMENT_2D, "attr_click_skincolor_wheat"), new j(ExifInterface.GPS_MEASUREMENT_3D, "attr_click_skincolor_milktea"), new j("4", "attr_click_skincolor_white"), new j("5", "attr_click_skincolor_pink"), new j("6", "attr_click_skincolor_peach"), new j("7", "attr_click_skincolor_lotus"), new j("8", "attr_click_skincolor_matte"), new j("pref_ambient_lighting_none", "attr_click_none"), new j("pref_ambient_lighting_purple", "attr_click_mauve"), new j("pref_ambient_lighting_blue", "attr_click_sapphire"), new j("pref_ambient_lighting_nature", "attr_click_gust"), new j("pref_ambient_lighting_clod", "attr_click_beam"), new j("pref_ambient_lighting_warm", "attr_click_flare"));
    }

    public static final String a(String beautyType) {
        l.f(beautyType, "beautyType");
        return (String) b.get(beautyType);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public static final String b(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1870923997:
                    if (str.equals("pref_beautify_yanku_makeups_ratio_key")) {
                        return "ice_queen";
                    }
                    break;
                case -1733775525:
                    if (str.equals("pref_beautify_bms_makeups_ratio_key")) {
                        return "value_bms";
                    }
                    break;
                case -1678722752:
                    if (str.equals("pref_beautify_mll_makeups_ratio_key")) {
                        return "value_mll";
                    }
                    break;
                case -1460101178:
                    if (str.equals("pref_beautify_xiazhi_makeups_ratio_key")) {
                        return "lower_lid_eyeshade";
                    }
                    break;
                case -1395497732:
                    if (str.equals("pref_beautify_yuanqi_makeups_ratio_key")) {
                        return "fresh";
                    }
                    break;
                case 457899194:
                    if (str.equals("pref_beautify_qcy_makeups_ratio_key")) {
                        return "value_qcy";
                    }
                    break;
                case 509951248:
                    if (str.equals("pref_beautify_danyan_makeups_ratio_key")) {
                        return "nude";
                    }
                    break;
                case 783507892:
                    if (str.equals("pref_beautify_ruanmei_makeups_ratio_key")) {
                        return "teen";
                    }
                    break;
                case 1468056573:
                    if (str.equals("pref_beautify_qianjin_makeups_ratio_key")) {
                        return "auburn";
                    }
                    break;
                case 1669104856:
                    if (str.equals("pref_beautify_myq_makeups_ratio_key")) {
                        return "value_myq";
                    }
                    break;
                case 1812931326:
                    if (str.equals("pref_beautify_lts_makeups_ratio_key")) {
                        return "value_lts";
                    }
                    break;
                case 1907295709:
                    if (str.equals("pref_beautify_xqc_makeups_ratio_key")) {
                        return "value_xqc";
                    }
                    break;
            }
        }
        return null;
    }
}
