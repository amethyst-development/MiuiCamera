package b0;

import A.N2;
import com.google.mlkit.common.MlKitException;
import org.apache.poi.hssf.record.UnknownRecord;

/* JADX INFO: loaded from: classes.dex */
public final class Z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f11251a = {228, 206, 209};
    public static final int[] b = {206, 170, 210};

    public static final String a(int i10) {
        if (i10 == 173) {
            return "VIDEO_SUB_QUALITY";
        }
        if (i10 == 174) {
            return "VIDEO_SUB_FPS";
        }
        if (i10 == 193) {
            return "FLASH";
        }
        if (i10 == 194) {
            return "HDR";
        }
        if (i10 == 2850) {
            return "DOLBY_VISION";
        }
        if (i10 == 2851) {
            return "LOFIC";
        }
        switch (i10) {
            case 149:
                return "MOTION_CAPTURE";
            case 160:
                return "EIS";
            case 163:
                return "PRIVACY_WATERMARK";
            case 165:
                return "SUPER_EIS_PRO";
            case 170:
                return "TIMER_BURST";
            case 176:
                return "INVALID";
            case 190:
                return "CV_TYPE";
            case 197:
                return "MORE";
            case 220:
                return "SUBTITLE";
            case 223:
                return "WATER_MARK";
            case 226:
                return "TIMER";
            case 237:
                return "RAW";
            case UnknownRecord.PHONETICPR_00EF /* 239 */:
                return "BEAUTY";
            case 242:
                return "AI_DETECT";
            case 255:
                return "MACRO_MODE";
            case 521:
                return "NEW_MACRO_MODE";
            case 3393:
                return "SUPER_NIGHT_VIDEO";
            default:
                switch (i10) {
                    case 204:
                        return "SLOW_MOTION_FPS";
                    case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                        return "PORTRAIT_REPAIR";
                    case 206:
                        return "LIVE_SHOT";
                    default:
                        switch (i10) {
                            case 208:
                                return "VIDEO_QUALITY";
                            case 209:
                                return "ULTRA_PIXEL";
                            case 210:
                                return "RATIO";
                            case 211:
                                return "VIDEO_PROMPTER";
                            default:
                                switch (i10) {
                                    case 213:
                                        return "SLOW_MOTION_QUALITY";
                                    case 214:
                                        return "METER";
                                    case 215:
                                        return "CCLOCK";
                                    case 216:
                                        return "BLANK";
                                    case 217:
                                        return "BACK";
                                    case 218:
                                        return "SUPER_EIS";
                                    default:
                                        return String.valueOf(i10);
                                }
                        }
                }
        }
    }

    public static final String b(int i10) {
        if (i10 == 201) {
            return "pref_camera_ai_scene_mode_key";
        }
        if (i10 == 206) {
            return "pref_camera_live_shot_enabled";
        }
        if (i10 == 209) {
            return "pref_camera_ultra_pixel";
        }
        if (i10 == 221) {
            return "pref_document_mode_key";
        }
        if (i10 == 237) {
            return "pref_camera_raw_key";
        }
        if (i10 == 252) {
            return "pref_hand_gesture";
        }
        if (i10 == 262) {
            return "pref_speech_shutter";
        }
        if (i10 == 227) {
            return "pref_color_enhance";
        }
        if (i10 == 228) {
            return "pref_camera_tilt_shift_mode";
        }
        throw new RuntimeException(N2.g("unknown config item: ", Integer.toHexString(i10)));
    }
}
