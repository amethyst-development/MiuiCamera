package com.android.camera2.compat.theme.custom.mm.top.topbarview.bus;

import Wb.f;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ExpandItemAnimator {
    protected ItemAnimatorListener mAnimatorListener;
    private long mMoveDuration = f.f("top_ani_debug_time", 300);

    public interface ItemAnimatorListener {
        void onAnimationFinished(@NonNull View view);

        void onAnimationStart(@NonNull View view);
    }

    public abstract boolean animate(View view, int i10, int i11, int i12, int i13, float f10, float f11);

    public abstract void cancelAnimate();

    public long getMoveDuration() {
        return this.mMoveDuration;
    }

    public abstract boolean isRunning();

    public abstract void runPendingAnimations();

    public void setAnimatorListener(ItemAnimatorListener itemAnimatorListener) {
        this.mAnimatorListener = itemAnimatorListener;
    }

    public static class AnimatorInfo {
        public float fromAlpha;
        public int fromX;
        public int fromY;
        public float toAlpha;
        public int toX;
        public int toY;
        View view;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public AnimatorInfo(View view, int i10, int i11, int i12, int i13) {
            this.view = view;
            this.fromX = i10;
            this.fromY = i11;
            this.toX = i12;
            this.toY = i13;
        }

        public AnimatorInfo(View view, int i10, int i11, int i12, int i13, float f10, float f11) {
            this.view = view;
            this.fromX = i10;
            this.fromY = i11;
            this.toX = i12;
            this.toY = i13;
            this.fromAlpha = f10;
            this.toAlpha = f11;
        }
    }
}
