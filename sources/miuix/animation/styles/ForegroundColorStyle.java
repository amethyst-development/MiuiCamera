package miuix.animation.styles;

import Lh.a;
import android.graphics.Color;
import android.view.View;
import miuix.animation.IAnimTarget;
import miuix.animation.R;
import miuix.animation.ViewTarget;
import miuix.animation.internal.AnimData;
import miuix.animation.internal.ThreadPoolUtil;
import miuix.animation.listener.UpdateInfo;

/* JADX INFO: loaded from: classes6.dex */
public class ForegroundColorStyle {
    public static final int MIUIX_TOUCH_RECT_LOCATION_MODE_ABSOLUTE = 2;
    public static final int MIUIX_TOUCH_RECT_LOCATION_MODE_CLEAR = 0;
    public static final int MIUIX_TOUCH_RECT_LOCATION_MODE_DEFAULT = 1;
    public static final int MIUIX_TOUCH_RECT_LOCATION_MODE_PADDING = 4;
    public static final int MIUIX_TOUCH_RECT_LOCATION_MODE_RELATIVE = 4104;

    public static void end(final IAnimTarget iAnimTarget, final UpdateInfo updateInfo) {
        iAnimTarget.post(new Runnable() { // from class: miuix.animation.styles.ForegroundColorStyle.2
            @Override // java.lang.Runnable
            public void run() {
                View view = ForegroundColorStyle.getView(iAnimTarget);
                if (ForegroundColorStyle.isInvalid(view)) {
                    return;
                }
                TintDrawable tintDrawable = TintDrawable.get(view);
                int i10 = (int) updateInfo.animInfo.value;
                if (tintDrawable == null || Color.alpha(i10) != 0) {
                    return;
                }
                tintDrawable.restoreOriginalDrawable();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static View getView(IAnimTarget iAnimTarget) {
        if (iAnimTarget instanceof ViewTarget) {
            return ((ViewTarget) iAnimTarget).getTargetObject();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isInvalid(View view) {
        return view == null;
    }

    public static boolean isValid(IAnimTarget iAnimTarget, AnimData animData) {
        View view;
        int i10 = (int) animData.targetValue;
        if (((i10 >> 24) & 255) != 0 || (view = getView(iAnimTarget)) == null || TintDrawable.get(view) != null) {
            return true;
        }
        int i11 = R.id.miuix_animation_tag_foreground_color;
        if (view.getTag(i11) == null) {
            return false;
        }
        view.setTag(i11, Integer.valueOf(i10));
        return false;
    }

    public static void start(final IAnimTarget iAnimTarget, final int i10) {
        ThreadPoolUtil.post(new Runnable() { // from class: miuix.animation.styles.ForegroundColorStyle.1
            @Override // java.lang.Runnable
            public void run() {
                View view = ForegroundColorStyle.getView(iAnimTarget);
                if (ForegroundColorStyle.isInvalid(view)) {
                    return;
                }
                int i11 = i10;
                TintDrawable andGet = TintDrawable.setAndGet(view);
                Object tag = view.getTag(R.id.miuix_animation_tag_view_hover_corners);
                if (tag instanceof Float) {
                    andGet.setHoverCorner(((Float) tag).floatValue());
                } else if (tag instanceof Integer) {
                    andGet.setHoverCorner(((Integer) tag).floatValue());
                }
                if (a.b() == 0 && i11 == -1) {
                    i11 = 1;
                } else if (i11 == -1) {
                    i11 = 0;
                }
                andGet.initTintBuffer(i11 & 3);
            }
        });
    }
}
