package com.android.camera2.compat.theme.custom.mm.top.topbarview.bus;

import Ui.f;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.ExpandItemAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class MoveExpandItemAnimator extends ExpandItemAnimator {
    private ArrayList<ExpandItemAnimator.AnimatorInfo> mPendingMoves = new ArrayList<>();
    private ArrayList<View> mMoveAnimations = new ArrayList<>();

    private void animateImp(final ExpandItemAnimator.AnimatorInfo animatorInfo) {
        final View view = animatorInfo.view;
        final int i10 = animatorInfo.toX - animatorInfo.fromX;
        final int i11 = animatorInfo.toY - animatorInfo.fromY;
        final int i12 = -(view.getLeft() - animatorInfo.toX);
        if (i10 != 0) {
            view.animate().translationX(i12);
        }
        final int i13 = 0;
        if (i11 != 0) {
            view.animate().translationY(0);
        }
        view.animate().alpha(animatorInfo.toAlpha);
        this.mMoveAnimations.add(view);
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        viewPropertyAnimatorAnimate.setInterpolator(new f());
        viewPropertyAnimatorAnimate.setDuration(getMoveDuration()).setListener(new AnimatorListenerAdapter() { // from class: com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.MoveExpandItemAnimator.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (i10 != 0) {
                    view.setTranslationX(i12);
                }
                if (i11 != 0) {
                    view.setTranslationY(i13);
                }
                view.setAlpha(animatorInfo.toAlpha);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                MoveExpandItemAnimator.this.mMoveAnimations.remove(view);
                ExpandItemAnimator.ItemAnimatorListener itemAnimatorListener = MoveExpandItemAnimator.this.mAnimatorListener;
                if (itemAnimatorListener != null) {
                    itemAnimatorListener.onAnimationFinished(view);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ExpandItemAnimator.ItemAnimatorListener itemAnimatorListener = MoveExpandItemAnimator.this.mAnimatorListener;
                if (itemAnimatorListener != null) {
                    itemAnimatorListener.onAnimationStart(view);
                }
            }
        }).start();
    }

    private void resetAnimate(View view) {
        if (this.mPendingMoves.isEmpty()) {
            return;
        }
        view.animate().cancel();
        ArrayList arrayList = new ArrayList();
        for (ExpandItemAnimator.AnimatorInfo animatorInfo : this.mPendingMoves) {
            if (animatorInfo.view == view) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                view.setAlpha(animatorInfo.toAlpha);
                arrayList.add(animatorInfo);
            }
        }
        this.mPendingMoves.removeAll(arrayList);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.ExpandItemAnimator
    public boolean animate(View view, int i10, int i11, int i12, int i13, float f10, float f11) {
        resetAnimate(view);
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 == 0 && i15 == 0) {
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(view.getLeft() - i12 == 0 ? -i14 : 0.0f);
        }
        if (i15 != 0) {
            view.setTranslationY(view.getTop() - i13 == 0 ? -i15 : 0.0f);
        }
        ExpandItemAnimator.AnimatorInfo animatorInfo = new ExpandItemAnimator.AnimatorInfo(view, i10, i11, i12, i13, f10, f11);
        view.setAlpha(animatorInfo.fromAlpha);
        this.mPendingMoves.add(animatorInfo);
        return true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.ExpandItemAnimator
    public void cancelAnimate() {
        if (!this.mPendingMoves.isEmpty()) {
            this.mPendingMoves.clear();
        }
        if (this.mMoveAnimations.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.mMoveAnimations);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            View view = (View) arrayList.get(i10);
            view.animate().cancel();
            view.clearAnimation();
        }
        arrayList.clear();
        this.mMoveAnimations.clear();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.ExpandItemAnimator
    public boolean isRunning() {
        return (this.mPendingMoves.isEmpty() && this.mMoveAnimations.isEmpty()) ? false : true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.ExpandItemAnimator
    public void runPendingAnimations() {
        if (this.mPendingMoves.isEmpty()) {
            return;
        }
        Iterator<ExpandItemAnimator.AnimatorInfo> it = this.mPendingMoves.iterator();
        while (it.hasNext()) {
            animateImp(it.next());
        }
        this.mPendingMoves.clear();
    }
}
