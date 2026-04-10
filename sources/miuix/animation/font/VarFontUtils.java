package miuix.animation.font;

import Lh.a;
import android.annotation.TargetApi;
import android.content.Context;
import android.provider.Settings;
import android.util.Log;
import android.widget.TextView;
import androidx.recyclerview.widget.ItemTouchHelper;
import java.io.File;
import miuix.animation.utils.CommonUtils;

/* JADX INFO: loaded from: classes6.dex */
@TargetApi(26)
public class VarFontUtils {
    private static final int DEFAULT_WGHT = 50;
    private static final String FORMAT_WGHT = "'wght' ";
    private static final boolean IS_USING_VAR_FONT;
    private static final String KEY_FONT_WEIGHT = "key_miui_font_weight_scale";
    public static final int MIN_WGHT;
    private static final int[] MITYPE_WGHT;
    private static final int[] MIUI_WGHT;
    private static final int[][][] RULES;
    private static final String THEME_FONT_DIR = "/data/system/theme/fonts/";

    static {
        boolean z4 = !isFontAnimDisabled() && !isUsingThemeFont() && a.g() > 6 && a.b() > 0;
        IS_USING_VAR_FONT = z4;
        Log.w(CommonUtils.TAG, "IS_USING_VAR_FONT " + z4);
        if (z4) {
            MIUI_WGHT = new int[]{150, 200, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 305, 340, 400, 480, 540, 630, 700};
            MITYPE_WGHT = new int[]{10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
            MIN_WGHT = 10;
            RULES = new int[][][]{new int[][]{new int[]{0, 5}, new int[]{0, 5}, new int[]{1, 6}, new int[]{2, 6}, new int[]{2, 7}, new int[]{3, 8}, new int[]{4, 8}, new int[]{5, 9}, new int[]{6, 9}, new int[]{7, 9}}, new int[][]{new int[]{0, 2}, new int[]{0, 3}, new int[]{1, 4}, new int[]{1, 5}, new int[]{2, 6}, new int[]{2, 7}, new int[]{3, 8}, new int[]{4, 9}, new int[]{5, 9}, new int[]{6, 9}}, new int[][]{new int[]{0, 5}, new int[]{1, 5}, new int[]{2, 5}, new int[]{3, 6}, new int[]{3, 6}, new int[]{4, 7}, new int[]{5, 8}, new int[]{6, 8}, new int[]{7, 8}, new int[]{8, 9}}};
            return;
        }
        MIN_WGHT = 0;
        int[] iArr = new int[0];
        MITYPE_WGHT = iArr;
        MIUI_WGHT = iArr;
        RULES = new int[0][][];
    }

    private VarFontUtils() {
    }

    public static int getScaleWeight(int i10, float f10, int i11, int i12) {
        if (!IS_USING_VAR_FONT) {
            return i10;
        }
        int[] weightRange = getWeightRange(i10, f10);
        int weightByType = getWeightByType(weightRange[0], i11);
        int weightByType2 = getWeightByType(i10, i11);
        int weightByType3 = getWeightByType(weightRange[1], i11);
        if (i12 < 50) {
            float f11 = i12 / 50.0f;
            return (int) ((f11 * weightByType2) + ((1.0f - f11) * weightByType));
        }
        if (i12 <= 50) {
            return weightByType2;
        }
        float f12 = (i12 - 50) / 50.0f;
        return (int) ((f12 * weightByType3) + ((1.0f - f12) * weightByType2));
    }

    public static int getSysFontScale(Context context) {
        return Settings.System.getInt(context.getContentResolver(), KEY_FONT_WEIGHT, 50);
    }

    private static int[] getWeightArray(int i10) {
        return (i10 == 1 || i10 == 2) ? MITYPE_WGHT : MIUI_WGHT;
    }

    private static int getWeightByType(int i10, int i11) {
        return getWeightArray(i11)[i10];
    }

    private static int[] getWeightRange(int i10, float f10) {
        return RULES[f10 > 20.0f ? (char) 1 : (f10 <= 0.0f || f10 >= 12.0f) ? (char) 0 : (char) 2][i10];
    }

    private static boolean isFontAnimDisabled() throws Throwable {
        try {
            String prop = CommonUtils.readProp("ro.miui.ui.font.animation");
            if (prop != null) {
                return prop.equals("disable");
            }
            return false;
        } catch (Exception e) {
            Log.w(CommonUtils.TAG, "isFontAnimationEnabled failed", e);
            return false;
        }
    }

    private static boolean isUsingThemeFont() {
        String[] list;
        File file = new File(THEME_FONT_DIR);
        try {
            if (!file.exists() || (list = file.list()) == null) {
                return false;
            }
            return list.length > 0;
        } catch (Exception e) {
            Log.w(CommonUtils.TAG, "isUsingThemeFont, failed to check theme font directory", e);
        }
        return false;
    }

    public static void setVariationFont(TextView textView, int i10) {
        if (IS_USING_VAR_FONT) {
            textView.setFontVariationSettings(FORMAT_WGHT + i10);
        }
    }
}
