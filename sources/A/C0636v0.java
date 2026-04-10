package A;

import android.text.TextUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.common.base.Ascii;
import j6.C2797b;
import w7.C3594c;

/* JADX INFO: renamed from: A.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0636v0 {
    @JacocoForceIgnore
    public C0636v0() {
    }

    public static String a(int i10) {
        switch (i10) {
            case 1:
                return "pref_beautify_skin_smooth_ratio_key";
            case 2:
                return "pref_beautify_whiten_ratio_key";
            case 3:
                return "pref_beautify_solid_ratio_key";
            case 4:
                return "pref_beautify_makeup_ratio_key";
            case 5:
                return "pref_beautify_slim_face_ratio_key";
            case 6:
                return "pref_beautify_down_head_narrow";
            case 7:
                return "pref_beautify_hair_puffy_key";
            case 8:
                return "pref_beautify_enlarge_eye_ratio_key";
            case 9:
                return "pref_beautify_nose_ratio_key";
            case 10:
                return "pref_beautify_nose_tip";
            case 11:
                return "pref_beautify_temple";
            case 12:
                return "pref_beautify_cheekbone";
            case 13:
                return "pref_beautify_jaw";
            case 14:
                return "pref_beautify_chin_ratio_key";
            case 15:
                return "pref_beautify_lips_ratio_key";
            case 16:
                return "pref_beautify_hairline_ratio_key";
            case 17:
                return "pref_beautify_tooth_white_key";
            default:
                switch (i10) {
                    case 1001:
                        return "pref_beautify_danyan_makeups_ratio_key";
                    case 1002:
                        return "pref_beautify_xiazhi_makeups_ratio_key";
                    case 1003:
                        return "pref_beautify_yuanqi_makeups_ratio_key";
                    case 1004:
                        return "pref_beautify_ruanmei_makeups_ratio_key";
                    case 1005:
                        return "pref_beautify_qianjin_makeups_ratio_key";
                    case 1006:
                        return "pref_beautify_yanku_makeups_ratio_key";
                    case 1007:
                        return "pref_beautify_qcy_makeups_ratio_key";
                    case 1008:
                        return "pref_beautify_myq_makeups_ratio_key";
                    case 1009:
                        return "pref_beautify_xqc_makeups_ratio_key";
                    case 1010:
                        return "pref_beautify_mll_makeups_ratio_key";
                    case 1011:
                        return "pref_beautify_bms_makeups_ratio_key";
                    case 1012:
                        return "pref_beautify_lts_makeups_ratio_key";
                    default:
                        Log.w("BeautyUtils", C0644w3.i("itemKey mismatch: ", i10), new Object[0]);
                        return "NONE";
                }
        }
    }

    public static String b() {
        if (C3594c.b()) {
            return "CNRegion";
        }
        String str = C2797b.f22987c0;
        return X.b.d.contains(str) ? "EastAsiaRegion" : X.b.e.contains(str) ? "SoutheastAsiaRegion" : X.b.f9948f.contains(str) ? "INRegion" : X.b.f9949g.contains(str) ? "RURegion" : "GLRegion";
    }

    public static int c(String str, String[] strArr) {
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (strArr[i10].equals(str)) {
                return i10;
            }
        }
        return -1;
    }

    public static boolean d(String str) {
        return TextUtils.equals(str, "FrontTextureCapture") || TextUtils.equals(str, "FrontClassicalCapture");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static boolean e(String str) {
        if (str == null) {
            Log.e("BeautyUtils", "isNeedHalJsonScene: scene is invalid!", new Object[0]);
            return false;
        }
        byte b = -1;
        switch (str.hashCode()) {
            case -1979976508:
                if (str.equals("FrontPortrait")) {
                    b = 0;
                }
                break;
            case -1686384489:
                if (str.equals("FrontYouthDefault")) {
                    b = 1;
                }
                break;
            case -1613019907:
                if (str.equals("FrontCapture")) {
                    b = 2;
                }
                break;
            case -1477652905:
                if (str.equals("FrontFoldedYouthDefault")) {
                    b = 3;
                }
                break;
            case -793596099:
                if (str.equals("FrontFoldedCapture")) {
                    b = 4;
                }
                break;
            case -659186668:
                if (str.equals("FrontTextureCapture")) {
                    b = 5;
                }
                break;
            case -621031145:
                if (str.equals("FrontMetrosexualDefault")) {
                    b = 6;
                }
                break;
            case -277328976:
                if (str.equals("RearPolaroid")) {
                    b = 7;
                }
                break;
            case -131684238:
                if (str.equals("FrontClassicalCapture")) {
                    b = 8;
                }
                break;
            case -88020609:
                if (str.equals("RearPortrait")) {
                    b = 9;
                }
                break;
            case 110578914:
                if (str.equals("RearCapture")) {
                    b = 10;
                }
                break;
            case 145194711:
                if (str.equals("FrontFoldedMetrosexualDefault")) {
                    b = 11;
                }
                break;
            case 294836001:
                if (str.equals("FrontFoldedRecordVideo")) {
                    b = 12;
                }
                break;
            case 296308518:
                if (str.equals("FrontPortraitMakeups")) {
                    b = 13;
                }
                break;
            case 724410440:
                if (str.equals("FrontShortVideo")) {
                    b = 14;
                }
                break;
            case 811347286:
                if (str.equals("FrontProtogenicDefault")) {
                    b = 15;
                }
                break;
            case 826833415:
                if (str.equals("FrontMoisteningDefault")) {
                    b = 16;
                }
                break;
            case 1257934049:
                if (str.equals("FrontRecordVideo")) {
                    b = 17;
                }
                break;
            case 1509209541:
                if (str.equals("FrontMakeupsCapture")) {
                    b = 18;
                }
                break;
            case 1660295750:
                if (str.equals("RearRecordVideo")) {
                    b = 19;
                }
                break;
            case 1727859782:
                if (str.equals("FrontSuperNight")) {
                    b = 20;
                }
                break;
            case 1758016693:
                if (str.equals("FrontFoldedPolaroid")) {
                    b = 21;
                }
                break;
            case 1805895574:
                if (str.equals("FrontFoldedProtogenicDefault")) {
                    b = 22;
                }
                break;
            case 1821381703:
                if (str.equals("FrontFoldedMoisteningDefault")) {
                    b = 23;
                }
                break;
            case 1947325060:
                if (str.equals("FrontFoldedPortrait")) {
                    b = 24;
                }
                break;
            case 2068467571:
                if (str.equals("FrontAIWatermark")) {
                    b = 25;
                }
                break;
            case 2122863171:
                if (str.equals("RearShortVideo")) {
                    b = Ascii.SUB;
                }
                break;
            case 2125682421:
                if (str.equals("FrontPolaroid")) {
                    b = Ascii.ESC;
                }
                break;
            case 2131786935:
                if (str.equals("FrontVlog")) {
                    b = Ascii.FS;
                }
                break;
        }
        switch (b) {
        }
        return false;
    }

    public static String f(int i10, String str) {
        return androidx.concurrent.futures.a.e(i10, str);
    }

    @JacocoIgnore(ignore = false, key = "isSupportBeautyMode", type = 0)
    public static String g(String str, boolean z4) {
        return z4 ? androidx.concurrent.futures.a.g(str, "female") : str;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public static String h(int i10, String str, String str2) {
        return str + "_" + str2 + i10;
    }
}
