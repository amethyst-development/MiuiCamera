package com.android.camera2.compat.theme.common;

import Ui.v;
import android.animation.AnimatorListenerAdapter;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.widget.TextView;
import com.android.camera.R;
import com.android.camera.data.data.o;

/* JADX INFO: loaded from: classes2.dex */
public class MiThemeOperationTips implements MiThemeOperationTipsInterface {
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTipsInterface
    public LayoutTransition customStubViewTransition() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(new v());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat((Object) null, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setInterpolator(new v());
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setStartDelay(2, 0L);
        layoutTransition.setDuration(2, 300L);
        layoutTransition.setAnimator(2, objectAnimatorOfFloat);
        layoutTransition.setStartDelay(3, 0L);
        layoutTransition.setDuration(3, 200L);
        layoutTransition.setAnimator(3, objectAnimatorOfFloat2);
        return layoutTransition;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTipsInterface
    public LayoutTransition customToastLayoutTransition(AnimatorListenerAdapter animatorListenerAdapter) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(new v());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat((Object) null, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setInterpolator(new v());
        objectAnimatorOfFloat2.addListener(animatorListenerAdapter);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setStartDelay(2, 0L);
        layoutTransition.setDuration(2, 300L);
        layoutTransition.setAnimator(2, objectAnimatorOfFloat);
        layoutTransition.setStartDelay(3, 0L);
        layoutTransition.setDuration(3, 200L);
        layoutTransition.setAnimator(3, objectAnimatorOfFloat2);
        return layoutTransition;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTipsInterface
    public int getAiAudioZoomIndicatorColor() {
        return o.x();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTipsInterface
    public int getBottomTipsBg() {
        return R.drawable.btn_bottom_capsule_tip_bg;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTipsInterface
    public int getEnterPopupTipIcon() {
        return R.drawable.ic_enter_popup_tip;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTipsInterface
    public int getLiveMusicBackgroundDrawable() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTipsInterface
    public int getOCRTipIcon() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTipsInterface
    public int getRecommendTopTipLayout() {
        return R.layout.elw;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTipsInterface
    public float getZoomTipsAnimationEndValue(Context context) {
        return 0.0f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTipsInterface
    public float getZoomTipsAnimationStartValue(Context context) {
        return 0.0f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTipsInterface
    public float getZoomTipsValue(Context context) {
        return 0.0f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTipsInterface
    public boolean isNormalThemeWhenYellowTintColor() {
        return true;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTipsInterface
    public void setGuideToastBgColor(TextView textView, boolean z4) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTipsInterface
    public void setGuideToastTextSize(TextView textView) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTipsInterface
    public void setPanoramaTipBackground(Context context, TextView textView) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTipsInterface
    public void setShadowLayer(TextView textView) {
    }
}
