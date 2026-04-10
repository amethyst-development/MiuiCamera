package X;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.Arrays;
import java.util.List;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f9946a = {SessionDescription.SUPPORTED_SDP_VERSION, "6", ExifInterface.GPS_MEASUREMENT_2D, "4", "5", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, "7", "8", "9", "11", "10"};
    public static final String[] b = {SessionDescription.SUPPORTED_SDP_VERSION, "6", ExifInterface.GPS_MEASUREMENT_2D, "4", "5", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, "9", "11", "10"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f9947c = {SessionDescription.SUPPORTED_SDP_VERSION, "12", "13", "14", "15", "16"};
    public static final List<String> d = Arrays.asList("HK", "MO", "TW", "KR", "JP");
    public static final List<String> e = Arrays.asList("VN", "LA", "KH", "TH", "MM", "MY", "SG", "ID", "BN", "PH", "TL");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List<String> f9948f = Arrays.asList("IN");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List<String> f9949g = Arrays.asList("RU", "BY");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f9950h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f9951i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f9952j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f9953k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f9954l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f9955m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String[] f9956n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String[] f9957o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String[] f9958p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String[] f9959q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String[] f9960r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String[] f9961s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String[] f9962t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String[] f9963u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String[] f9964v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String[] f9965w;

    static {
        f9950h = (C3594c.b() || C3594c.e()) ? 40 : 20;
        f9951i = C3594c.b() ? 50 : 0;
        f9952j = C3594c.b() ? 50 : 0;
        f9953k = new String[]{"pref_old_beautify_level_key_capture", "pref_beautify_skin_smooth_ratio_key"};
        f9954l = new String[]{"pref_beauty_whole_body_slim_ratio", "key_beauty_leg_slim_ratio", "pref_beauty_head_slim_ratio", "pref_beauty_body_slim_ratio", "pref_beauty_shoulder_slim_ratio"};
        f9955m = new String[]{"pref_beautify_slim_face_ratio_key", "pref_beautify_enlarge_eye_ratio_key", "pref_beautify_nose_ratio_key", "pref_beautify_chin_ratio_key", "pref_beautify_lips_ratio_key", "pref_beautify_risorius_ratio_key", "pref_beautify_neck_ratio_key", "pref_beautify_smile_ratio_key", "pref_beautify_slim_nose_ratio_key", "pref_beautify_hairline_ratio_key"};
        f9956n = new String[]{"pref_beautify_skin_smooth_ratio_key", "pref_beautify_whiten_ratio_key", "pref_beautify_solid_ratio_key", "pref_beautify_makeup_ratio_key", "pref_beautify_slim_face_ratio_key", "pref_beautify_down_head_narrow", "pref_beautify_hair_puffy_key", "pref_beautify_enlarge_eye_ratio_key", "pref_beautify_nose_ratio_key", "pref_beautify_nose_tip", "pref_beautify_temple", "pref_beautify_cheekbone", "pref_beautify_jaw", "pref_beautify_chin_ratio_key", "pref_beautify_lips_ratio_key", "pref_beautify_hairline_ratio_key"};
        f9957o = new String[]{"pref_beautify_skin_smooth_ratio_key", "pref_beautify_whiten_ratio_key", "pref_beautify_solid_ratio_key", "pref_beautify_slim_face_ratio_key", "pref_beautify_down_head_narrow", "pref_beautify_enlarge_eye_ratio_key", "pref_beautify_nose_ratio_key", "pref_beautify_nose_tip", "pref_beautify_temple", "pref_beautify_cheekbone", "pref_beautify_jaw", "pref_beautify_chin_ratio_key", "pref_beautify_lips_ratio_key", "pref_beautify_hairline_ratio_key", "pref_beautify_makeup_ratio_key"};
        f9958p = new String[]{"pref_beautify_makeups_none", "pref_beautify_solid_makeups_ratio_key", "pref_beautify_nude_makeups_ratio_key", "pref_beautify_female_pink_makeups_ratio_key", "pref_beautify_female_blue_makeups_ratio_key", "pref_beautify_gentleman_makeups_ratio_key", "pref_beautify_toughman_makeups_ratio_key"};
        f9959q = new String[]{"pref_beautify_makeups_none", "pref_beautify_danyan_makeups_ratio_key", "pref_beautify_xiazhi_makeups_ratio_key", "pref_beautify_yuanqi_makeups_ratio_key", "pref_beautify_ruanmei_makeups_ratio_key", "pref_beautify_qianjin_makeups_ratio_key", "pref_beautify_yanku_makeups_ratio_key"};
        f9960r = new String[]{"pref_beautify_makeups_none", "pref_beautify_danyan_makeups_ratio_key", "pref_beautify_xiazhi_makeups_ratio_key", "pref_beautify_yuanqi_makeups_ratio_key", "pref_beautify_ruanmei_makeups_ratio_key", "pref_beautify_qianjin_makeups_ratio_key", "pref_beautify_yanku_makeups_ratio_key", "pref_beautify_qcy_makeups_ratio_key", "pref_beautify_myq_makeups_ratio_key", "pref_beautify_xqc_makeups_ratio_key", "pref_beautify_mll_makeups_ratio_key", "pref_beautify_bms_makeups_ratio_key", "pref_beautify_lts_makeups_ratio_key", "pref_beautify_gz_makeups_ratio_key", "pref_beautify_hh_makeups_ratio_key", "pref_beautify_mhl_makeups_ratio_key", "pref_beautify_jp_makeups_ratio_key", "pref_beautify_rx_makeups_ratio_key", "pref_beautify_rf_makeups_ratio_key", "pref_beautify_ny_makeups_ratio_key", "pref_beautify_tk_makeups_ratio_key"};
        f9961s = new String[]{"pref_beautify_skin_smooth_ratio_key", "pref_beautify_slim_face_ratio_key", "pref_beautify_enlarge_eye_ratio_key", "pref_beautify_skin_color_ratio_key"};
        f9962t = new String[]{"pref_beautify_slim_face_ratio_key", "pref_beautify_enlarge_eye_ratio_key"};
        f9963u = new String[]{"pref_beautify_skin_smooth_ratio_key", "pref_beautify_slim_face_ratio_key", "pref_beautify_enlarge_eye_ratio_key"};
        f9964v = new String[]{"pref_ambient_lighting_none", "pref_ambient_lighting_purple", "pref_ambient_lighting_blue", "pref_ambient_lighting_nature", "pref_ambient_lighting_clod", "pref_ambient_lighting_warm"};
        f9965w = new String[]{"RU", "BY"};
    }
}
