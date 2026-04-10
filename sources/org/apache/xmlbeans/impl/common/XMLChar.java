package org.apache.xmlbeans.impl.common;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.android.camera.module.LongExposureModule;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.material.internal.ViewUtils;
import com.google.common.primitives.UnsignedBytes;
import com.xiaomi.mi_connect_sdk.api.AppDiscType;
import okio.Utf8;

/* JADX INFO: loaded from: classes7.dex */
public class XMLChar {
    private static final byte[] CHARS = new byte[65536];
    public static final int MASK_CONTENT = 32;
    public static final int MASK_NAME = 8;
    public static final int MASK_NAME_START = 4;
    public static final int MASK_NCNAME = 128;
    public static final int MASK_NCNAME_START = 64;
    public static final int MASK_PUBID = 16;
    public static final int MASK_SPACE = 2;
    public static final int MASK_VALID = 1;

    static {
        int[] iArr = {9, 10, 13, 13, 32, 55295, 57344, Utf8.REPLACEMENT_CODE_POINT};
        int[] iArr2 = {32, 9, 13, 10};
        int[] iArr3 = {45, 46};
        int[] iArr4 = {58, 95};
        int[] iArr5 = {10, 13, 32, 33, 35, 36, 37, 61, 95};
        int[] iArr6 = {39, 59, 63, 90, 97, 122};
        int[] iArr7 = {65, 90, 97, 122, 192, 214, 216, 246, 248, 305, 308, TypedValues.AttributesType.TYPE_PIVOT_TARGET, 321, 328, 330, 382, 384, AppDiscType.MC_DISC_TYPE_DEFAULT, 461, 496, LongExposureModule.NEXT_UPDATE_DELAY, 501, TypedValues.PositionType.TYPE_PERCENT_X, 535, 592, 680, 699, TypedValues.TransitionType.TYPE_INTERPOLATOR, TypedValues.Custom.TYPE_BOOLEAN, TypedValues.Custom.TYPE_REFERENCE, 910, 929, 931, 974, 976, 982, 994, 1011, 1025, 1036, 1038, 1103, 1105, 1116, 1118, 1153, 1168, 1220, 1223, 1224, 1227, 1228, 1232, 1259, 1262, 1269, 1272, 1273, 1329, 1366, 1377, 1414, 1488, 1514, 1520, 1522, 1569, 1594, 1601, 1610, 1649, 1719, 1722, 1726, 1728, 1742, 1744, 1747, 1765, 1766, 2309, 2361, 2392, 2401, 2437, 2444, 2447, 2448, 2451, 2472, 2474, 2480, 2486, 2489, 2524, 2525, 2527, 2529, 2544, 2545, 2565, 2570, 2575, 2576, 2579, 2600, 2602, 2608, 2610, 2611, 2613, 2614, 2616, 2617, 2649, 2652, 2674, 2676, 2693, 2699, 2703, 2705, 2707, 2728, 2730, 2736, 2738, 2739, 2741, 2745, 2821, 2828, 2831, 2832, 2835, 2856, 2858, 2864, 2866, 2867, 2870, 2873, 2908, 2909, 2911, 2913, 2949, 2954, 2958, 2960, 2962, 2965, 2969, 2970, 2974, 2975, 2979, 2980, 2984, 2986, 2990, 2997, 2999, PlaybackException.ERROR_CODE_PARSING_CONTAINER_MALFORMED, 3077, 3084, 3086, 3088, 3090, 3112, 3114, 3123, 3125, 3129, 3168, 3169, 3205, 3212, 3214, 3216, 3218, 3240, 3242, 3251, 3253, 3257, 3296, 3297, 3333, 3340, 3342, 3344, 3346, 3368, 3370, 3385, 3424, 3425, 3585, 3630, 3634, 3635, 3648, 3653, 3713, 3714, 3719, 3720, 3732, 3735, 3737, 3743, 3745, 3747, 3754, 3755, 3757, 3758, 3762, 3763, 3776, 3780, 3904, 3911, 3913, 3945, 4256, 4293, 4304, 4342, 4354, 4355, 4357, 4359, 4363, 4364, 4366, 4370, 4436, 4437, 4447, 4449, 4461, 4462, 4466, 4467, 4526, 4527, 4535, 4536, 4540, 4546, 7680, 7835, 7840, 7929, 7936, 7957, 7960, 7965, 7968, 8005, 8008, 8013, 8016, 8023, 8031, 8061, 8064, 8116, 8118, 8124, 8130, 8132, 8134, 8140, 8144, 8147, 8150, 8155, 8160, 8172, 8178, 8180, 8182, 8188, 8490, 8491, 8576, 8578, 12353, 12436, 12449, 12538, 12549, 12588, 44032, 55203, 12321, 12329, 19968, 40869};
        int[] iArr8 = {902, 908, 986, 988, 990, 992, 1369, 1749, 2365, 2482, 2654, 2701, 2749, 2784, 2877, 2972, 3294, 3632, 3716, 3722, 3725, 3749, 3751, 3760, 3773, 4352, 4361, 4412, 4414, 4416, 4428, 4430, 4432, 4441, 4451, 4453, 4455, 4457, 4469, 4510, 4520, 4523, 4538, 4587, 4592, 4601, 8025, 8027, 8029, 8126, 8486, 8494, 12295};
        int[] iArr9 = {ViewUtils.EDGE_TO_EDGE_FLAGS, 837, 864, 865, 1155, 1158, 1425, 1441, 1443, 1465, 1467, 1469, 1473, 1474, 1611, 1618, 1750, 1756, 1757, 1759, 1760, 1764, 1767, 1768, 1770, 1773, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_NEG_UYVY, 2307, 2366, 2380, 2385, 2388, 2402, 2403, 2433, 2435, 2496, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, 2503, 2504, 2507, 2509, 2530, 2531, 2624, 2626, 2631, 2632, 2635, 2637, 2672, 2673, 2689, 2691, 2750, 2757, 2759, 2761, 2763, 2765, 2817, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_P8_YUYV, 2878, 2883, 2887, 2888, 2891, 2893, 2902, 2903, 2946, 2947, 3006, 3010, 3014, 3016, 3018, 3021, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_SP16UNIT, 3075, 3134, 3140, 3142, 3144, 3146, 3149, 3157, 3158, 3202, 3203, 3262, 3268, 3270, 3272, 3274, 3277, 3285, 3286, 3330, 3331, 3390, 3395, 3398, 3400, 3402, 3405, 3636, 3642, 3655, 3662, 3764, 3769, 3771, 3772, 3784, 3789, 3864, 3865, 3953, 3972, 3974, 3979, 3984, 3989, 3993, 4013, 4017, 4023, 8400, 8412, 12330, 12335};
        int[] iArr10 = {1471, 1476, 1648, 2364, 2381, 2492, 2494, 2495, 2519, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_MONO_I420, 2620, 2622, 2623, 2748, 2876, 3031, 3415, 3633, 3761, 3893, 3895, 3897, 3902, 3903, 3991, 4025, 8417, 12441, 12442};
        int[] iArr11 = {48, 57, 1632, 1641, 1776, 1785, 2406, 2415, 2534, 2543, 2662, 2671, 2790, 2799, 2918, 2927, 3047, 3055, 3174, 3183, 3302, 3311, 3430, 3439, 3664, 3673, 3792, 3801, 3872, 3881};
        int[] iArr12 = {12337, 12341, 12445, 12446, 12540, 12542};
        int[] iArr13 = {183, 720, 721, TypedValues.Custom.TYPE_STRING, 1600, 3654, 3782, 12293};
        int[] iArr14 = {60, 38, 10, 13, 93};
        for (int i10 = 0; i10 < 8; i10 += 2) {
            for (int i11 = iArr[i10]; i11 <= iArr[i10 + 1]; i11++) {
                byte[] bArr = CHARS;
                bArr[i11] = (byte) (bArr[i11] | 33);
            }
        }
        for (int i12 = 0; i12 < 5; i12++) {
            byte[] bArr2 = CHARS;
            int i13 = iArr14[i12];
            bArr2[i13] = (byte) (bArr2[i13] & (-33));
        }
        for (int i14 = 0; i14 < 4; i14++) {
            byte[] bArr3 = CHARS;
            int i15 = iArr2[i14];
            bArr3[i15] = (byte) (bArr3[i15] | 2);
        }
        int i16 = 0;
        for (int i17 = 2; i16 < i17; i17 = 2) {
            byte[] bArr4 = CHARS;
            int i18 = iArr4[i16];
            bArr4[i18] = (byte) (bArr4[i18] | 204);
            i16++;
        }
        for (int i19 = 0; i19 < 302; i19 += 2) {
            for (int i20 = iArr7[i19]; i20 <= iArr7[i19 + 1]; i20++) {
                byte[] bArr5 = CHARS;
                bArr5[i20] = (byte) (bArr5[i20] | 204);
            }
        }
        for (int i21 = 0; i21 < 53; i21++) {
            byte[] bArr6 = CHARS;
            int i22 = iArr8[i21];
            bArr6[i22] = (byte) (bArr6[i22] | 204);
        }
        for (int i23 = 0; i23 < 2; i23++) {
            byte[] bArr7 = CHARS;
            int i24 = iArr3[i23];
            bArr7[i24] = (byte) (bArr7[i24] | 136);
        }
        for (int i25 = 0; i25 < 30; i25 += 2) {
            for (int i26 = iArr11[i25]; i26 <= iArr11[i25 + 1]; i26++) {
                byte[] bArr8 = CHARS;
                bArr8[i26] = (byte) (bArr8[i26] | 136);
            }
        }
        for (int i27 = 0; i27 < 132; i27 += 2) {
            for (int i28 = iArr9[i27]; i28 <= iArr9[i27 + 1]; i28++) {
                byte[] bArr9 = CHARS;
                bArr9[i28] = (byte) (bArr9[i28] | 136);
            }
        }
        for (int i29 = 0; i29 < 29; i29++) {
            byte[] bArr10 = CHARS;
            int i30 = iArr10[i29];
            bArr10[i30] = (byte) (bArr10[i30] | 136);
        }
        for (int i31 = 0; i31 < 6; i31 += 2) {
            for (int i32 = iArr12[i31]; i32 <= iArr12[i31 + 1]; i32++) {
                byte[] bArr11 = CHARS;
                bArr11[i32] = (byte) (bArr11[i32] | 136);
            }
        }
        for (int i33 = 0; i33 < 8; i33++) {
            byte[] bArr12 = CHARS;
            int i34 = iArr13[i33];
            bArr12[i34] = (byte) (bArr12[i34] | 136);
        }
        byte[] bArr13 = CHARS;
        bArr13[58] = (byte) (bArr13[58] & Utf8.REPLACEMENT_BYTE);
        for (int i35 = 0; i35 < 9; i35++) {
            byte[] bArr14 = CHARS;
            int i36 = iArr5[i35];
            bArr14[i36] = (byte) (bArr14[i36] | 16);
        }
        for (int i37 = 0; i37 < 6; i37 += 2) {
            for (int i38 = iArr6[i37]; i38 <= iArr6[i37 + 1]; i38++) {
                byte[] bArr15 = CHARS;
                bArr15[i38] = (byte) (bArr15[i38] | 16);
            }
        }
    }

    public static char highSurrogate(int i10) {
        return (char) (((i10 - 65536) >> 10) + 55296);
    }

    public static boolean isContent(int i10) {
        return (i10 < 65536 && (CHARS[i10] & 32) != 0) || (65536 <= i10 && i10 <= 1114111);
    }

    public static boolean isHighSurrogate(int i10) {
        return 55296 <= i10 && i10 <= 56319;
    }

    public static boolean isInvalid(int i10) {
        return !isValid(i10);
    }

    public static boolean isLowSurrogate(int i10) {
        return 56320 <= i10 && i10 <= 57343;
    }

    public static boolean isMarkup(int i10) {
        return i10 == 60 || i10 == 38 || i10 == 37;
    }

    public static boolean isNCName(int i10) {
        return i10 < 65536 && (CHARS[i10] & UnsignedBytes.MAX_POWER_OF_TWO) != 0;
    }

    public static boolean isNCNameStart(int i10) {
        return i10 < 65536 && (CHARS[i10] & 64) != 0;
    }

    public static boolean isName(int i10) {
        return i10 < 65536 && (CHARS[i10] & 8) != 0;
    }

    public static boolean isNameStart(int i10) {
        return i10 < 65536 && (CHARS[i10] & 4) != 0;
    }

    public static boolean isPubid(int i10) {
        return i10 < 65536 && (CHARS[i10] & 16) != 0;
    }

    public static boolean isSpace(int i10) {
        return i10 < 65536 && (CHARS[i10] & 2) != 0;
    }

    public static boolean isSupplemental(int i10) {
        return i10 >= 65536 && i10 <= 1114111;
    }

    public static boolean isValid(int i10) {
        if (i10 >= 65536 || (CHARS[i10] & 1) == 0) {
            return 65536 <= i10 && i10 <= 1114111;
        }
        return true;
    }

    public static boolean isValidIANAEncoding(String str) {
        int length;
        char cCharAt;
        if (str == null || (length = str.length()) <= 0 || (((cCharAt = str.charAt(0)) < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z'))) {
            return false;
        }
        for (int i10 = 1; i10 < length; i10++) {
            char cCharAt2 = str.charAt(i10);
            if ((cCharAt2 < 'A' || cCharAt2 > 'Z') && ((cCharAt2 < 'a' || cCharAt2 > 'z') && !((cCharAt2 >= '0' && cCharAt2 <= '9') || cCharAt2 == '.' || cCharAt2 == '_' || cCharAt2 == '-'))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidJavaEncoding(String str) {
        int length;
        if (str == null || (length = str.length()) <= 0) {
            return false;
        }
        for (int i10 = 1; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if ((cCharAt < 'A' || cCharAt > 'Z') && ((cCharAt < 'a' || cCharAt > 'z') && !((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '.' || cCharAt == '_' || cCharAt == '-'))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidNCName(String str) {
        if (str.length() == 0 || !isNCNameStart(str.charAt(0))) {
            return false;
        }
        for (int i10 = 1; i10 < str.length(); i10++) {
            if (!isNCName(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidName(String str) {
        if (str.length() == 0 || !isNameStart(str.charAt(0))) {
            return false;
        }
        for (int i10 = 1; i10 < str.length(); i10++) {
            if (!isName(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidNmtoken(String str) {
        if (str.length() == 0) {
            return false;
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (!isName(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isXML11Space(int i10) {
        return (i10 < 65536 && (CHARS[i10] & 2) != 0) || i10 == 133 || i10 == 8232;
    }

    public static char lowSurrogate(int i10) {
        return (char) (((i10 - 65536) & 1023) + Utf8.LOG_SURROGATE_HEADER);
    }

    public static int supplemental(char c6, char c10) {
        return (c10 - Utf8.LOG_SURROGATE_HEADER) + ((c6 - 55296) * 1024) + 65536;
    }
}
