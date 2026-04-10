package com.android.camera2.compat.theme.common;

import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.camera.R;
import com.android.camera.ui.ColorImageView;
import com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface;

/* JADX INFO: loaded from: classes2.dex */
public class MiThemeOperationTopAlert implements MiThemeOperationTopAlertInterface {
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public void drawChildRoundRect(Canvas canvas, RectF rectF, float f10, float f11, Paint paint, Context context) {
        canvas.drawRoundRect(rectF, f10 / 2.0f, f11 / 2.0f, paint);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public void drawMainRoundRect(Canvas canvas, RectF rectF, float f10, float f11, Paint paint, Context context) {
        canvas.drawRoundRect(rectF, f10 / 2.0f, f11 / 2.0f, paint);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public long getAnimatorDuration() {
        return 300L;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public float getChildBgCorner(Context context, boolean z4, float f10) {
        return f10 / (z4 ? 2.0f : 6.0f);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public int getFastMotionTopAlertOtherSpace(int i10) {
        return i10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public int getFastMotionTopAlertSpace(Context context) {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public float getFastmotionTopAlert(Context context, int i10) {
        return i10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public int getIndicatorColor(View view) {
        return view.getResources().getColor(R.color.white);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public int getPaintColor() {
        return 855638016;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public float getParentBgCorner(Context context, boolean z4, float f10) {
        return f10 / (z4 ? 2.0f : 5.0f);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public int getRecordingTimeDenominatorColor() {
        return Y.d.f10231c.a(R.color.recording_time_denominator, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public int getTopAlertBgRes(int i10) {
        return i10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public TimeInterpolator getTopAlertInterpolator() {
        return new Ui.g();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public int getTopAlertRecordingInfinityDenominatorColor() {
        return Y.d.f10231c.a(R.color.top_alert_recording_infinity_denominator, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public int getTopAlertRes(int i10) {
        return i10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public MiThemeOperationTopAlertInterface.TopAlertUiData getTopAlertUiData(Context context, int i10) {
        MiThemeOperationTopAlertInterface.TopAlertUiData topAlertUiData = new MiThemeOperationTopAlertInterface.TopAlertUiData();
        if (i10 != 186) {
            topAlertUiData.parentPaintStyle = Paint.Style.FILL;
            topAlertUiData.parentBackgroundColor = context.getResources().getColor(R.color.alpha24_black);
            topAlertUiData.parentHeight = context.getResources().getDimensionPixelOffset(R.dimen.dkv);
            topAlertUiData.childBackgroundColor = context.getResources().getColor(R.color.vector_picker_cv);
            topAlertUiData.childSelectColor = context.getResources().getColor(R.color.top_alert_slide_switch_select_color);
        } else {
            topAlertUiData.isSemicircleRectStyle = true;
            topAlertUiData.childHeight = context.getResources().getDimensionPixelOffset(R.dimen.dkr);
            topAlertUiData.childWidth = context.getResources().getDimensionPixelOffset(R.dimen.dj8);
            topAlertUiData.parentPaintStyle = Paint.Style.FILL;
            topAlertUiData.parentBackgroundColor = context.getResources().getColor(R.color.alpha24_black);
            topAlertUiData.parentHeight = context.getResources().getDimensionPixelOffset(R.dimen.dkv);
            topAlertUiData.childBackgroundColor = context.getResources().getColor(R.color.vector_picker_cv);
            topAlertUiData.childSelectColor = context.getResources().getColor(R.color.top_alert_slide_switch_select_color);
        }
        return topAlertUiData;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public int getTopSlideButtonIconRes(Context context, String str) {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public boolean isSetShadowNeedDelay() {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public void setChildMargin(LinearLayout.LayoutParams layoutParams, int i10, int i11, int i12) {
        layoutParams.setMargins(i10, i10, i10, i10);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public void setColorAndRefresh(ColorImageView colorImageView, int i10) {
        colorImageView.setColorAndRefresh(i10);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public void setPaintAlpha(Paint paint) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public void setPaintStyle(Paint paint) {
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public void setTextShadow(TextView textView, int i10) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public void setTopAlertTextSize(TextView textView) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public int getTopAlertBgRes(Context context, int i10) {
        return i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface
    public int getTopAlertRes(Context context, int i10) {
        return i10;
    }
}
