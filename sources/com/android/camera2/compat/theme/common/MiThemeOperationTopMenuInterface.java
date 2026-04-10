package com.android.camera2.compat.theme.common;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.ui.ColorCircleBackgroundView;
import com.android.camera.ui.ShapeBackGroundView;
import java.util.List;
import r2.C3211a;

/* JADX INFO: loaded from: classes2.dex */
public interface MiThemeOperationTopMenuInterface {
    void drawCircle(Canvas canvas, float f10, float f11, float f12, float f13, Paint paint);

    int getBackgroundColor();

    Paint getBackgroundPaint(Context context);

    float getChildMarginWidth(float f10);

    float getCircleRadius(float f10);

    void getClickAnimation(View view);

    void getColorCircleBackgroundView(ColorCircleBackgroundView colorCircleBackgroundView);

    void getConfigSelectColor(Context context, boolean z4, LottieAnimationView lottieAnimationView, float f10, C3211a c3211a, TextView textView, View view);

    void getCvTypeComponentDataItems(List<com.android.camera.data.data.d> list);

    int getDisableColor();

    int getDuration();

    void getExtraMenuAnimator(boolean z4, ViewGroup viewGroup, ShapeBackGroundView shapeBackGroundView, int i10, int i11, int i12, int i13, int i14, Animator.AnimatorListener animatorListener);

    int getIndicatorColor();

    TimeInterpolator getInterpolator();

    float getItemWidth(int i10, int i11, int i12, int i13, float f10);

    int getMulitItem();

    int getNormalColor();

    int getRectHeight();

    float getScaleValue();

    int getShapeBackGroundViewRadius();

    int getTextSelectColor();

    float getTimerBurstBackgroundCircleRadius(float f10);

    int getTimerBurstBackgroundColor();

    Paint getTimerBurstBackgroundPaint(Context context);

    float getTimerBurstCircleRadius(float f10);

    int getTimerBurstCurrentTextColor();

    int getTimerBurstPinCircleColor();

    int getTimerBurstPinCircleOverColor();

    boolean getTimerBurstSeekBarAnimator();

    default int getTimerBurstSeekBarInfinityColor() {
        return Y.d.f10231c.a(R.color.timer_burst_infinity_config, true);
    }

    default int getTimerBurstSeekBarInfinitySelectedColor() {
        return o.x();
    }

    int getTimerBurstTextColor();

    int getToggleItem();

    void getTopMenuOpenAnimation(List<View> list, int i10, int i11, int i12, List<Integer> list2);

    int getTopMenuRes(Context context, int i10);

    int getTopMenuResMM(Context context, int i10);

    List<com.android.camera.data.data.d> reInit(int i10, int i11);

    void scaleExtraSubMenu(View view, View view2, boolean z4);

    void setBackgroundAlphaAndRadius(ShapeBackGroundView shapeBackGroundView, float f10, int i10, int i11, int i12, int i13);

    List<com.android.camera.data.data.d> waterInit(int i10, int i11);
}
