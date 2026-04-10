package com.android.camera2.compat.theme.common;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.camera.R;
import com.android.camera.ui.ColorImageView;
import com.android.camera.ui.TopAlertSlideSwitchButton;

/* JADX INFO: loaded from: classes2.dex */
public interface MiThemeOperationTopAlertInterface {

    public static class TopAlertUiData {
        public int childBackgroundColor;
        public int childHeight;
        public int childSelectColor;
        public int childWidth;
        public boolean isSemicircleRectStyle;
        public int parentBackgroundColor;
        public int parentHeight;
        public Paint.Style parentPaintStyle;
    }

    void drawChildRoundRect(Canvas canvas, RectF rectF, float f10, float f11, Paint paint, Context context);

    void drawMainRoundRect(Canvas canvas, RectF rectF, float f10, float f11, Paint paint, Context context);

    long getAnimatorDuration();

    float getChildBgCorner(Context context, boolean z4, float f10);

    int getFastMotionTopAlertOtherSpace(int i10);

    int getFastMotionTopAlertSpace(Context context);

    float getFastmotionTopAlert(Context context, int i10);

    int getIndicatorColor(View view);

    int getPaintColor();

    float getParentBgCorner(Context context, boolean z4, float f10);

    int getRecordingTimeDenominatorColor();

    int getTopAlertBgRes(int i10);

    int getTopAlertBgRes(Context context, int i10);

    TimeInterpolator getTopAlertInterpolator();

    default int getTopAlertRecordingInfinityDenominatorColor() {
        return Y.d.f10231c.a(R.color.top_alert_recording_infinity_denominator, true);
    }

    int getTopAlertRes(int i10);

    int getTopAlertRes(Context context, int i10);

    TopAlertUiData getTopAlertUiData(Context context, int i10);

    int getTopSlideButtonIconRes(Context context, String str);

    boolean isSetShadowNeedDelay();

    void setChildMargin(LinearLayout.LayoutParams layoutParams, int i10, int i11, int i12);

    void setColorAndRefresh(ColorImageView colorImageView, int i10);

    default void setNormalColor(TopAlertSlideSwitchButton topAlertSlideSwitchButton) {
    }

    void setPaintAlpha(Paint paint);

    void setPaintStyle(Paint paint);

    default void setSelectColor(TopAlertSlideSwitchButton topAlertSlideSwitchButton) {
    }

    default void setSwitchColor(TopAlertSlideSwitchButton topAlertSlideSwitchButton, boolean z4) {
    }

    void setTextShadow(TextView textView, int i10);

    void setTopAlertTextSize(TextView textView);
}
