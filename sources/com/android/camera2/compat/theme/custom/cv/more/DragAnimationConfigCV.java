package com.android.camera2.compat.theme.custom.cv.more;

import O.a;
import O.b;
import android.content.Context;
import android.util.Range;
import android.view.View;
import com.android.camera.R;
import com.android.camera.ui.DragLayout;
import io.reactivex.Completable;

/* JADX INFO: loaded from: classes2.dex */
public class DragAnimationConfigCV extends DragLayout.b {
    public static final int ANIM_HIDE = 2;
    public static final int ANIM_IDLE = 0;
    public static final int ANIM_SHOW = 1;
    public static final int KEY_ANIM_STATE = 2131427958;
    public static final int KEY_DIRECTION = 2131427960;

    public DragAnimationConfigCV(Context context) {
        super(context);
        this.mDisappearRange = new Range<>(Float.valueOf(0.0f), Float.valueOf(context.getResources().getDimension(R.dimen.bl0)));
    }

    private static void hide(View view) {
        if (((Integer) view.getTag(R.id.drag_anim_state_key)).intValue() == 1) {
            b.d(view);
            view.setTag(R.id.drag_anim_state_key, 2);
        }
    }

    public static void onDragProgress(View view, int i10, boolean z4, boolean z7) {
        Object tag = view.getTag(R.id.drag_direction_key);
        if (tag == null) {
            return;
        }
        boolean zBooleanValue = ((Boolean) tag).booleanValue();
        if (zBooleanValue == z4) {
            if (zBooleanValue) {
                if (i10 < (-DragLayout.getAnimationConfig().getDisappearDistance())) {
                    if (z7) {
                        show(view);
                        return;
                    } else {
                        hide(view);
                        return;
                    }
                }
                return;
            }
            if (i10 > (-DragLayout.getAnimationConfig().getDisappearDistance())) {
                if (z7) {
                    hide(view);
                    return;
                } else {
                    show(view);
                    return;
                }
            }
            return;
        }
        if (zBooleanValue) {
            if (i10 > (-DragLayout.getAnimationConfig().getDisappearDistance())) {
                if (z7) {
                    hide(view);
                    return;
                } else {
                    show(view);
                    return;
                }
            }
            return;
        }
        if (i10 < (-DragLayout.getAnimationConfig().getDisappearDistance())) {
            if (z7) {
                show(view);
            } else {
                hide(view);
            }
        }
    }

    public static void onDragStart(View view, boolean z4, boolean z7) {
        view.setTag(R.id.drag_direction_key, Boolean.valueOf(z4));
        view.setTag(R.id.drag_anim_state_key, Integer.valueOf(z4 ^ z7 ? 1 : 2));
    }

    private static void show(View view) {
        if (((Integer) view.getTag(R.id.drag_anim_state_key)).intValue() == 2) {
            Completable.create(new a(view)).subscribe();
            view.setTag(R.id.drag_anim_state_key, 1);
        }
    }

    @Override // com.android.camera.ui.DragLayout.b
    public int getPopupTopMargin(Context context) {
        return context.getResources().getDimensionPixelOffset(R.dimen.bl2);
    }
}
