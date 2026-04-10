package com.android.camera2.compat.theme.common;

import M.i;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.ui.ColorCircleBackgroundView;
import com.android.camera.ui.ShapeBackGroundView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import r2.C3211a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class MiThemeOperationTopMenu implements MiThemeOperationTopMenuInterface {
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public void drawCircle(Canvas canvas, float f10, float f11, float f12, float f13, Paint paint) {
        canvas.save();
        canvas.drawCircle(f10, f11 - f12, f13, paint);
        canvas.restore();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getBackgroundColor() {
        return Y.d.f10231c.a(R.color.text_normal, true);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public Paint getBackgroundPaint(Context context) {
        Paint paint = new Paint(1);
        paint.setColor(Y.d.f10231c.a(R.color.background_normal, true));
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public float getChildMarginWidth(float f10) {
        return f10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public float getCircleRadius(float f10) {
        return f10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public void getClickAnimation(View view) {
        i.i(view);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public void getColorCircleBackgroundView(ColorCircleBackgroundView colorCircleBackgroundView) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public void getConfigSelectColor(Context context, boolean z4, LottieAnimationView lottieAnimationView, float f10, C3211a c3211a, TextView textView, View view) {
        textView.setTextColor(Y.d.f10231c.a(R.color.text_normal, true));
        if (!c3211a.f27805g) {
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setImageResource(c3211a.f27802a);
            lottieAnimationView.setColorFilter(Y.d.f10231c.a(R.color.icon_foreground_normal, true));
        } else if (!z4) {
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setImageResource(c3211a.f27802a);
            lottieAnimationView.setColorFilter(Y.d.f10231c.a(R.color.icon_foreground_normal_selected, true));
        }
        if (z4) {
            lottieAnimationView.setImageDrawable(null);
            lottieAnimationView.setScale(f10);
            lottieAnimationView.setAnimation(c3211a.b);
            lottieAnimationView.setProgress(1.0f);
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.K()) {
                return;
            }
            lottieAnimationView.playAnimation();
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public void getCvTypeComponentDataItems(List<com.android.camera.data.data.d> list) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getDisableColor() {
        return Y.d.f10231c.a(R.color.slide_switch_button_disable, true);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getDuration() {
        return 300;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public void getExtraMenuAnimator(boolean z4, ViewGroup viewGroup, ShapeBackGroundView shapeBackGroundView, int i10, int i11, int i12, int i13, int i14, Animator.AnimatorListener animatorListener) {
        if (z4) {
            ViewCompat.setTranslationY(viewGroup, 0.0f);
        } else {
            ViewCompat.setTranslationY(viewGroup, i10 - i11);
        }
        ViewCompat.animate(viewGroup).setInterpolator(new Ui.g()).translationY(0.0f).setDuration(200L).start();
        shapeBackGroundView.h(i12, i13, i10, i11, shapeBackGroundView.getCurrentRadius(), getShapeBackGroundViewRadius(), 200, animatorListener);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getIndicatorColor() {
        return o.x();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public TimeInterpolator getInterpolator() {
        return new Ui.g();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public float getItemWidth(int i10, int i11, int i12, int i13, float f10) {
        float f11 = (i10 - i11) - i12;
        float f12 = i13;
        return (f11 - ((f10 * 2.0f) * f12)) / f12;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getMulitItem() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getNormalColor() {
        return Y.d.f10231c.a(R.color.menu_text_normal, true);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getRectHeight() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public float getScaleValue() {
        return 0.9f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getShapeBackGroundViewRadius() {
        return 66;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getTextSelectColor() {
        return Y.d.f10231c.a(R.color.icon_foreground_normal_selected, true);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public float getTimerBurstBackgroundCircleRadius(float f10) {
        return f10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getTimerBurstBackgroundColor() {
        return Y.d.f10231c.a(R.color.time_burst_seekbar_bg, true);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public Paint getTimerBurstBackgroundPaint(Context context) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Y.d.f10231c.a(R.color.time_burst_seekbar_bg, true));
        return paint;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public float getTimerBurstCircleRadius(float f10) {
        return f10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getTimerBurstCurrentTextColor() {
        return o.x();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getTimerBurstPinCircleColor() {
        return Y.d.f10231c.a(R.color.timer_burst_pin_circle, true);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getTimerBurstPinCircleOverColor() {
        return Y.d.f10231c.a(R.color.timer_burst_pin_circle_over, true);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public boolean getTimerBurstSeekBarAnimator() {
        return true;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getTimerBurstSeekBarInfinityColor() {
        return Y.d.f10231c.a(R.color.timer_burst_infinity_config, true);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getTimerBurstSeekBarInfinitySelectedColor() {
        return o.x();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getTimerBurstTextColor() {
        return Y.d.f10231c.a(R.color.text_normal, true);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getToggleItem() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public void getTopMenuOpenAnimation(List<View> list, int i10, int i11, int i12, List<Integer> list2) {
        int i13 = 2;
        char c6 = 1;
        ArrayList arrayList = new ArrayList();
        for (View view : list) {
            int i14 = i11 - 1;
            float f10 = i14 - i10;
            float f11 = 0.18f - (0.01f * f10);
            float f12 = 1.36f - (f10 * 0.02f);
            Property property = View.TRANSLATION_Y;
            float[] fArr = new float[i13];
            fArr[0] = -i12;
            fArr[c6] = 0.0f;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
            objectAnimatorOfFloat.setInterpolator(new PathInterpolator(f11, f12, 0.3f, 1.0f));
            long j10 = i14;
            long j11 = i10;
            long j12 = (j10 * 20) - (20 * j11);
            objectAnimatorOfFloat.setDuration(520 - j12);
            objectAnimatorOfFloat.setStartDelay(j12);
            objectAnimatorOfFloat.start();
            arrayList.add(objectAnimatorOfFloat);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat2.setInterpolator(new Ui.g());
            objectAnimatorOfFloat2.setDuration(400L);
            objectAnimatorOfFloat2.setStartDelay((j10 * 50) - (j11 * 50));
            objectAnimatorOfFloat2.start();
            arrayList.add(objectAnimatorOfFloat2);
            i13 = 2;
            c6 = 1;
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getTopMenuRes(Context context, int i10) {
        return i10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public int getTopMenuResMM(Context context, int i10) {
        return i10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public List<com.android.camera.data.data.d> reInit(int i10, int i11) {
        return Collections.unmodifiableList(new ArrayList());
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public void scaleExtraSubMenu(View view, View view2, boolean z4) {
        if (z4) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(0.9f, 1.0f, 0.9f, 1.0f, 1, 0.5f, 1, 1.0f);
            scaleAnimation.setDuration(300L);
            scaleAnimation.setInterpolator(new Ui.g());
            view.startAnimation(scaleAnimation);
            return;
        }
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.065f, 1.0f, 1.065f, 1.0f, 1, 0.5f, 1, 1.0f);
        scaleAnimation2.setDuration(300L);
        scaleAnimation2.setInterpolator(new Ui.g());
        view2.startAnimation(scaleAnimation2);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public void setBackgroundAlphaAndRadius(ShapeBackGroundView shapeBackGroundView, float f10, int i10, int i11, int i12, int i13) {
        int i14 = (int) (((i11 - i10) * f10) + i10);
        int shapeBackGroundViewRadius = (int) (getShapeBackGroundViewRadius() * f10);
        if (i14 != 255) {
            shapeBackGroundView.e.setAlpha(i14);
        }
        shapeBackGroundView.b = shapeBackGroundViewRadius;
        shapeBackGroundView.d = i12;
        shapeBackGroundView.f16576l = i13;
        shapeBackGroundView.invalidate();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopMenuInterface
    public List<com.android.camera.data.data.d> waterInit(int i10, int i11) {
        return null;
    }
}
