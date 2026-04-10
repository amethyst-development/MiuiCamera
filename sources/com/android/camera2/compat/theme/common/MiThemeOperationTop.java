package com.android.camera2.compat.theme.common;

import M.i;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.fragment.top.LabelItemView;
import com.android.camera.jacoco.JacocoIgnore;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;

/* JADX INFO: loaded from: classes2.dex */
public class MiThemeOperationTop implements MiThemeOperationTopInterface {
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public String getAdditionalTagValue() {
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getAiArrays() {
        return R.array.cm;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getAiDetectAnim() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public long getAlphaDuaration() {
        return 100L;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getCinematicAnim() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public long getDuration() {
        return 300L;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getHdrHaloOffAnim() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getHdrHaloOnAnim() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getHdrOffAnim() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getHdrOnAnim() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getHdrVideoOnAnim() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getMacroAnim() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getModeTintColor() {
        return o.x();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getMotionPhotoAnim() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getPanoramaTintColor() {
        return o.x();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getPortraitAnim() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getPortraitRepairOffAnim() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getPortraitRepairOnAnim() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getShineAnim() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public TimeInterpolator getTagExpandInterpolator() {
        return new LinearInterpolator();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public TimeInterpolator getTagHideInterpolator() {
        return new Ui.g();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getTopConfigColor() {
        return Y.d.f10231c.a(R.color.menu_text_normal, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getTopConfigRes(int i10) {
        return i10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public void getTopConfigTint(View view) {
        i.n(view);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public TimeInterpolator getTopInterpolator() {
        return new Ui.g();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getTopMargin(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.bpb);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getTopTintColor() {
        return o.x();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getUseGuideBackMarginEnd(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.bih);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public void getVibrator(Context context) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public long getVideoTagExpandDuration() {
        return 600L;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public float getVideoTagPointFValue(PointF pointF) {
        return pointF.y;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getVideoTagSize(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.dsq);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    @JacocoIgnore(ignore = false, key = "isSupportZoomMapEis", type = 2)
    public int getZoomMapEisResource() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public void setTopColorAnimator(final View view, long j10, int i10, int i11) {
        ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(i10, i11);
        valueAnimatorOfArgb.setDuration(j10);
        valueAnimatorOfArgb.setInterpolator(new Ui.g());
        valueAnimatorOfArgb.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.camera2.compat.theme.common.MiThemeOperationTop.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ((LabelItemView) view).setColorAndRefresh(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        valueAnimatorOfArgb.start();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public void setVideoTagCountLayout(Context context, ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        marginLayoutParams.setMarginEnd(i10 - context.getResources().getDimensionPixelSize(R.dimen.dsz));
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public void setVideoTagLayout(Context context, View view, ImageView imageView, TextView textView) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationTopInterface
    public int getTopConfigRes(Context context, int i10) {
        return i10;
    }
}
