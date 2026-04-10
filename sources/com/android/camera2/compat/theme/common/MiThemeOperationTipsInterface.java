package com.android.camera2.compat.theme.common;

import android.animation.AnimatorListenerAdapter;
import android.animation.LayoutTransition;
import android.content.Context;
import android.widget.TextView;
import androidx.annotation.ColorInt;

/* JADX INFO: loaded from: classes2.dex */
public interface MiThemeOperationTipsInterface {
    LayoutTransition customStubViewTransition();

    LayoutTransition customToastLayoutTransition(AnimatorListenerAdapter animatorListenerAdapter);

    int getAiAudioZoomIndicatorColor();

    int getBottomTipsBg();

    int getEnterPopupTipIcon();

    int getLiveMusicBackgroundDrawable();

    int getOCRTipIcon();

    int getRecommendTopTipLayout();

    @ColorInt
    default int getTintColor(@ColorInt int i10) {
        return i10;
    }

    float getZoomTipsAnimationEndValue(Context context);

    float getZoomTipsAnimationStartValue(Context context);

    float getZoomTipsValue(Context context);

    boolean isNormalThemeWhenYellowTintColor();

    void setGuideToastBgColor(TextView textView, boolean z4);

    void setGuideToastTextSize(TextView textView);

    void setPanoramaTipBackground(Context context, TextView textView);

    void setShadowLayer(TextView textView);
}
