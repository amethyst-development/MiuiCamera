package X;

import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes.dex */
@JacocoForceIgnore
public interface e {
    static String a(int i10) {
        if (i10 == 0) {
            return "ROOT";
        }
        if (i10 == 1) {
            return "CONTROL_BAR";
        }
        if (i10 == 2) {
            return "MODE_SELECTOR";
        }
        switch (i10) {
            case 4:
                return "DUAL_CAMERA";
            case 5:
                return "MAIN_CONTENT";
            case 6:
                return "POPUP_TIPS";
            case 7:
                return "BEAUTY_PANEL";
            case 8:
                return "POST_VIEW";
            case 9:
                return "GALLERY";
            case 10:
                return "PREVIEW_ROOT";
            case 11:
                return "TOP_ALERT";
            case 12:
                return "EXTRA_TOP_BAR";
            case 13:
                return "MENU_ROOT";
            default:
                switch (i10) {
                    case 20:
                        return "LOWER_LAYER";
                    case 21:
                        return "MID_LAYER";
                    case 22:
                        return "HIGHER_LAYER";
                    default:
                        switch (i10) {
                            case 30:
                                return "EXTRA_GL_ROOT_COVER";
                            case 31:
                                return "EXTRA_DEBUG_INFO_STUB";
                            case 32:
                                return "EXTRA_SCREEN_HINT_STUB";
                            case 33:
                                return "EXTRA_SMART_CTRL_STUB";
                            default:
                                return "unknown";
                        }
                }
        }
    }
}
