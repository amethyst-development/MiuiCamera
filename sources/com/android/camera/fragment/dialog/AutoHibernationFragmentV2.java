package com.android.camera.fragment.dialog;

import A.C0542c0;
import A.C0589l2;
import A.RunnableC0616r0;
import We.j;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.dialog.AutoHibernationFragmentV2;
import com.android.camera.log.Log;
import com.android.camera.ui.AutoHibernationBatteryView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import oa.C3103b;
import oa.C3105d;
import oa.C3106e;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 82\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020'H\u0002J\u001c\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010*H\u0014J\u001c\u0010,\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016J\u0010\u0010-\u001a\u00020'2\u0006\u0010.\u001a\u00020\u0011H\u0016J(\u0010/\u001a\u00020'2\u0006\u0010.\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000202H\u0002J\u0010\u00104\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u0011H\u0002J$\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014062\u0006\u00107\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u0011H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/android/camera/fragment/dialog/AutoHibernationFragmentV2;", "Lcom/android/camera/fragment/dialog/AutoHibernationFragment;", "<init>", "()V", "mTimeAndBatteryContentLayout", "Landroid/widget/LinearLayout;", "mFirstTimeTextView", "Landroid/widget/TextView;", "mSecondTimeTextView", "mTimeDivider", "Landroid/widget/ImageView;", "mTipsContentLayout", "mRecordingExitTipsTextView", "mExitTipsTextView", "mRotationAnimator", "Landroid/animation/ValueAnimator;", "mDisplayRotation", "", "mWaypointTipsDegree", "mTargetTimeAndBatteryX", "", "mStartTipsX", "mTargetTipsX", "mCurrentTipsX", "mStartTipsY", "mTargetTipsY", "mCurrentTipsY", "mWaypointTipsX", "mWaypointTipsY", "mWaypointTipsProgress", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "reLayoutForFlipExternalScreen", "", "updateFirstVideoRecordingTime", "firstTimeStr", "", "secondTimeStr", "updateAutoHibernationRecordingTimeOrCaptureCount", "setOrientation", "orientation", "updateLayoutForOrientation", "displayRotation", "clockWise", "", "needAnimation", "getTimeAndBatteryContentTargetX", "getTipsContentTargetXY", "Lkotlin/Pair;", "degree", "Companion", "auto-hibernation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AutoHibernationFragmentV2 extends AutoHibernationFragment {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public LinearLayout f13979Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public TextView f13980a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public TextView f13981b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public LinearLayout f13982c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public TextView f13983d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public TextView f13984e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ValueAnimator f13985f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f13986g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f13987h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f13988i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f13989j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public float f13990k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float f13991l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public float f13992m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public float f13993n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public float f13994o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public float f13995p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float f13996q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public float f13997r0;

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j<Float, Float> Cb(int i10, int i11) {
        Resources resources;
        Float fValueOf;
        float fFloatValue;
        Resources resources2;
        float fFloatValue2;
        Resources resources3;
        Resources resources4;
        Float fValueOf2;
        Resources resources5;
        Resources resources6;
        Float fValueOf3;
        Resources resources7;
        Resources resources8;
        Float fValueOf4;
        Resources resources9;
        int i12 = C3294f.f28102h;
        int i13 = C3294f.f28103i;
        LinearLayout linearLayout = this.f13982c0;
        Float fValueOf5 = null;
        l.c(linearLayout != null ? Integer.valueOf(linearLayout.getWidth()) : null);
        float fIntValue = r2.intValue() / 2.0f;
        LinearLayout linearLayout2 = this.f13982c0;
        l.c(linearLayout2 != null ? Integer.valueOf(linearLayout2.getHeight()) : null);
        float fIntValue2 = r5.intValue() / 2.0f;
        if (i10 == 90) {
            if (C3294f.t()) {
                FragmentActivity activity = getActivity();
                fValueOf = (activity == null || (resources2 = activity.getResources()) == null) ? null : Float.valueOf(resources2.getDimension(C3103b.auto_hibernation_flip_layout_tips_landscape_left_margin));
                l.c(fValueOf);
                fFloatValue = (fValueOf.floatValue() + fIntValue2) - fIntValue;
            } else {
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && (resources = activity2.getResources()) != null) {
                    fValueOf = Float.valueOf(resources.getDimension(C3103b.auto_hibernation_tips_landscape_left_margin));
                }
                l.c(fValueOf);
                fFloatValue = (fValueOf.floatValue() + fIntValue2) - fIntValue;
            }
            if (C3294f.t()) {
            }
            return new j<>(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2));
        }
        if (i10 != 180) {
            if (i10 != 270) {
                if (C3294f.t()) {
                    FragmentActivity activity3 = getActivity();
                    fValueOf4 = (activity3 == null || (resources9 = activity3.getResources()) == null) ? null : Float.valueOf(resources9.getDimension(C3103b.auto_hibernation_flip_layout_tips_content_bottom_margin));
                    fFloatValue = (i13 / 2.0f) - fIntValue;
                    l.c(fValueOf4);
                    float fFloatValue3 = i12 - fValueOf4.floatValue();
                    LinearLayout linearLayout3 = this.f13982c0;
                    l.c(linearLayout3 == null ? Integer.valueOf(linearLayout3.getHeight()) : null);
                    fFloatValue2 = fFloatValue3 - r11.intValue();
                } else {
                    FragmentActivity activity4 = getActivity();
                    if (activity4 != null && (resources8 = activity4.getResources()) != null) {
                        fValueOf4 = Float.valueOf(resources8.getDimension(C3103b.auto_hibernation_tips_content_bottom_margin));
                    }
                    fFloatValue = (i13 / 2.0f) - fIntValue;
                    l.c(fValueOf4);
                    float fFloatValue32 = i12 - fValueOf4.floatValue();
                    LinearLayout linearLayout32 = this.f13982c0;
                    if (linearLayout32 == null) {
                    }
                    l.c(linearLayout32 == null ? Integer.valueOf(linearLayout32.getHeight()) : null);
                    fFloatValue2 = fFloatValue32 - r11.intValue();
                }
            } else if (C3294f.t()) {
                FragmentActivity activity5 = getActivity();
                fValueOf3 = (activity5 == null || (resources7 = activity5.getResources()) == null) ? null : Float.valueOf(resources7.getDimension(C3103b.auto_hibernation_flip_layout_tips_landscape_left_margin));
                l.c(fValueOf3);
                fFloatValue = ((i13 - fValueOf3.floatValue()) - fIntValue2) - fIntValue;
            } else {
                FragmentActivity activity6 = getActivity();
                if (activity6 != null && (resources6 = activity6.getResources()) != null) {
                    fValueOf3 = Float.valueOf(resources6.getDimension(C3103b.auto_hibernation_tips_landscape_left_margin));
                }
                l.c(fValueOf3);
                fFloatValue = ((i13 - fValueOf3.floatValue()) - fIntValue2) - fIntValue;
            }
        } else if (C3294f.t()) {
            FragmentActivity activity7 = getActivity();
            fValueOf2 = (activity7 == null || (resources5 = activity7.getResources()) == null) ? null : Float.valueOf(resources5.getDimension(C3103b.auto_hibernation_flip_layout_tips_content_bottom_margin));
            fFloatValue = (i13 / 2.0f) - fIntValue;
            l.c(fValueOf2);
            fFloatValue2 = fValueOf2.floatValue();
        } else {
            FragmentActivity activity8 = getActivity();
            if (activity8 != null && (resources4 = activity8.getResources()) != null) {
                fValueOf2 = Float.valueOf(resources4.getDimension(C3103b.auto_hibernation_tips_content_bottom_margin));
            }
            fFloatValue = (i13 / 2.0f) - fIntValue;
            l.c(fValueOf2);
            fFloatValue2 = fValueOf2.floatValue();
        }
        if (C3294f.t()) {
            FragmentActivity activity9 = getActivity();
            if (activity9 != null && (resources3 = activity9.getResources()) != null) {
                fValueOf5 = Float.valueOf(resources3.getDimension(C3103b.auto_hibernation_flip_layout_sensor_area_width));
            }
            l.c(fValueOf5);
            float fFloatValue4 = fValueOf5.floatValue() / 2.0f;
            if (i11 == 180) {
                int i14 = this.f13977y;
                if (i14 == 90) {
                    fFloatValue += fValueOf5.floatValue();
                } else if (i14 == 180 || i14 != 270) {
                    fFloatValue += fFloatValue4;
                }
            } else {
                int i15 = this.f13977y;
                if (i15 != 90) {
                    fFloatValue = (i15 == 180 || i15 != 270) ? fFloatValue - fFloatValue4 : fFloatValue - fValueOf5.floatValue();
                }
            }
        }
        return new j<>(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2));
        fFloatValue2 = (i12 / 2.0f) - fIntValue2;
        if (C3294f.t()) {
        }
        return new j<>(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2));
    }

    public final void Db(int i10, int i11, boolean z4, boolean z7) {
        final int i12;
        LinearLayout linearLayout;
        float fIntValue;
        Resources resources;
        Resources resources2;
        boolean zT = C3294f.t();
        final int i13 = CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        if (zT && i11 == 180) {
            i10 = (i10 + 180) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        }
        int i14 = (360 - i10) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        this.f13977y = i14;
        StringBuilder sbB = C0589l2.b(i10, i14, "updateLayoutForOrientation, degree: ", ", targetDegree: ", ", displayRotation: ");
        sbB.append(i11);
        Log.d("AutoHibernationFragmentV2", sbB.toString(), new Object[0]);
        if (C3294f.t()) {
            LinearLayout linearLayout2 = this.f13979Z;
            Float fValueOf = linearLayout2 != null ? Float.valueOf(linearLayout2.getX()) : null;
            boolean z10 = fValueOf != null && fValueOf.floatValue() == 0.0f;
            FragmentActivity activity = getActivity();
            Float fValueOf2 = (activity == null || (resources2 = activity.getResources()) == null) ? null : Float.valueOf(resources2.getDimension(C3103b.auto_hibernation_flip_layout_sensor_area_width));
            l.c(fValueOf2);
            float fFloatValue = fValueOf2.floatValue() / 2.0f;
            if (!z10) {
                if (C3294f.t()) {
                    int i15 = C3294f.f28103i;
                    FragmentActivity activity2 = getActivity();
                    Float fValueOf3 = (activity2 == null || (resources = activity2.getResources()) == null) ? null : Float.valueOf(resources.getDimension(C3103b.auto_hibernation_flip_layout_sensor_area_width));
                    l.c(fValueOf3);
                    float fFloatValue2 = fValueOf3.floatValue() / 2.0f;
                    LinearLayout linearLayout3 = this.f13979Z;
                    l.c(linearLayout3 != null ? Integer.valueOf(linearLayout3.getWidth()) : null);
                    fIntValue = (i11 == 180 ? (i15 / 2.0f) + fFloatValue2 : (i15 / 2.0f) - fFloatValue2) - (r7.intValue() / 2.0f);
                } else {
                    fIntValue = 0.0f;
                }
                this.f13988i0 = fIntValue;
                j<Float, Float> jVarCb = Cb(this.f13977y, i11);
                this.f13990k0 = jVarCb.f9910a.floatValue();
                this.f13993n0 = jVarCb.b.floatValue();
            } else if (i11 == 180) {
                this.f13988i0 = fFloatValue;
                this.f13990k0 = fFloatValue;
                this.f13993n0 = 0.0f;
            } else {
                float f10 = -fFloatValue;
                this.f13988i0 = f10;
                this.f13990k0 = f10;
                this.f13993n0 = 0.0f;
            }
        } else {
            j<Float, Float> jVarCb2 = Cb(this.f13977y, i11);
            this.f13990k0 = jVarCb2.f9910a.floatValue();
            this.f13993n0 = jVarCb2.b.floatValue();
        }
        if (!z7) {
            int i16 = this.f13977y;
            this.f13976x = i16;
            LinearLayout linearLayout4 = this.f13979Z;
            if (linearLayout4 != null) {
                linearLayout4.setRotation(i16);
            }
            if (C3294f.t() && (linearLayout = this.f13979Z) != null) {
                linearLayout.setX(this.f13988i0);
            }
            LinearLayout linearLayout5 = this.f13982c0;
            if (linearLayout5 != null) {
                linearLayout5.setRotation(this.f13977y);
            }
            LinearLayout linearLayout6 = this.f13982c0;
            if (linearLayout6 != null) {
                linearLayout6.setX(this.f13990k0);
            }
            LinearLayout linearLayout7 = this.f13982c0;
            if (linearLayout7 != null) {
                linearLayout7.setY(this.f13993n0);
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.f13985f0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i17 = this.f13976x;
        if (z4) {
            i12 = i17 != 360 ? i17 : 0;
            int i18 = this.f13977y;
            if (i18 != 0) {
                i13 = i18;
            }
        } else {
            if (i17 == 0) {
                i17 = 360;
            }
            int i19 = this.f13977y;
            i13 = i19 != 360 ? i19 : 0;
            i12 = i17;
        }
        LinearLayout linearLayout8 = this.f13982c0;
        Float fValueOf4 = linearLayout8 != null ? Float.valueOf(linearLayout8.getX()) : null;
        l.c(fValueOf4);
        this.f13991l0 = fValueOf4.floatValue();
        LinearLayout linearLayout9 = this.f13982c0;
        Float fValueOf5 = linearLayout9 != null ? Float.valueOf(linearLayout9.getY()) : null;
        l.c(fValueOf5);
        float fFloatValue3 = fValueOf5.floatValue();
        this.f13994o0 = fFloatValue3;
        this.f13989j0 = this.f13991l0;
        this.f13992m0 = fFloatValue3;
        int i20 = i13 - i12;
        if (Math.abs(i20) > 90) {
            int i21 = i13 > i12 ? i13 - 90 : i13 + 90;
            this.f13987h0 = i21;
            float f11 = i12;
            this.f13997r0 = Math.abs(i21 - f11) / Math.abs(i13 - f11);
            j<Float, Float> jVarCb3 = Cb(this.f13987h0, i11);
            this.f13995p0 = jVarCb3.f9910a.floatValue();
            this.f13996q0 = jVarCb3.b.floatValue();
        } else {
            this.f13987h0 = i13;
            this.f13997r0 = 1.0f;
            this.f13995p0 = 0.0f;
            this.f13996q0 = 0.0f;
        }
        int iAbs = Math.abs(i20) != 90 ? (int) ((Math.abs(i20) / 90) * 300) : 300;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i12, i13);
        this.f13985f0 = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        }
        ValueAnimator valueAnimator2 = this.f13985f0;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(iAbs);
        }
        ValueAnimator valueAnimator3 = this.f13985f0;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator4 = this.f13985f0;
        if (valueAnimator4 != null) {
            valueAnimator4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X1.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animation) {
                    l.f(animation, "animation");
                    Object animatedValue = animation.getAnimatedValue();
                    l.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((Integer) animatedValue).intValue();
                    AutoHibernationFragmentV2 autoHibernationFragmentV2 = this.f10017a;
                    autoHibernationFragmentV2.f13976x = iIntValue;
                    LinearLayout linearLayout10 = autoHibernationFragmentV2.f13979Z;
                    if (linearLayout10 != null) {
                        linearLayout10.setRotation(iIntValue);
                    }
                    LinearLayout linearLayout11 = autoHibernationFragmentV2.f13982c0;
                    if (linearLayout11 != null) {
                        linearLayout11.setRotation(autoHibernationFragmentV2.f13976x);
                    }
                    float f12 = autoHibernationFragmentV2.f13976x;
                    float f13 = i12;
                    float f14 = (f12 - f13) / (i13 - f13);
                    float f15 = autoHibernationFragmentV2.f13997r0;
                    if (f15 == 1.0f) {
                        float f16 = autoHibernationFragmentV2.f13989j0;
                        autoHibernationFragmentV2.f13991l0 = C0542c0.d(autoHibernationFragmentV2.f13990k0, f16, f14, f16);
                        float f17 = autoHibernationFragmentV2.f13992m0;
                        autoHibernationFragmentV2.f13994o0 = C0542c0.d(autoHibernationFragmentV2.f13993n0, f17, f14, f17);
                    } else if (f14 < f15) {
                        float f18 = f14 / f15;
                        float f19 = autoHibernationFragmentV2.f13989j0;
                        autoHibernationFragmentV2.f13991l0 = C0542c0.d(autoHibernationFragmentV2.f13995p0, f19, f18, f19);
                        float f20 = autoHibernationFragmentV2.f13992m0;
                        autoHibernationFragmentV2.f13994o0 = C0542c0.d(autoHibernationFragmentV2.f13996q0, f20, f18, f20);
                    } else {
                        float f21 = (f14 - f15) / (1 - f15);
                        float f22 = autoHibernationFragmentV2.f13995p0;
                        autoHibernationFragmentV2.f13991l0 = C0542c0.d(autoHibernationFragmentV2.f13990k0, f22, f21, f22);
                        float f23 = autoHibernationFragmentV2.f13996q0;
                        autoHibernationFragmentV2.f13994o0 = C0542c0.d(autoHibernationFragmentV2.f13993n0, f23, f21, f23);
                    }
                    LinearLayout linearLayout12 = autoHibernationFragmentV2.f13982c0;
                    if (linearLayout12 != null) {
                        linearLayout12.setX(autoHibernationFragmentV2.f13991l0);
                    }
                    LinearLayout linearLayout13 = autoHibernationFragmentV2.f13982c0;
                    if (linearLayout13 != null) {
                        linearLayout13.setY(autoHibernationFragmentV2.f13994o0);
                    }
                }
            });
        }
        ValueAnimator valueAnimator5 = this.f13985f0;
        if (valueAnimator5 != null) {
            valueAnimator5.start();
        }
    }

    @Override // com.android.camera.fragment.dialog.AutoHibernationFragment, V3.InterfaceC1070g
    public final void E5(String str, String str2) {
        hb(str, str2);
    }

    @Override // com.android.camera.fragment.dialog.AutoHibernationFragment
    public final void hb(String str, String str2) {
        TextView textView;
        int i10 = this.f13956Y;
        if (i10 != 162 && i10 != 164) {
            if (i10 == 169) {
                TextView textView2 = this.f13980a0;
                if (textView2 != null) {
                    textView2.setText(str);
                }
                TextView textView3 = this.f13981b0;
                if (textView3 == null || textView3.getVisibility() != 0 || (textView = this.f13981b0) == null) {
                    return;
                }
                textView.setText(str2);
                return;
            }
            if (i10 != 172 && i10 != 180 && i10 != 187 && i10 != 191 && i10 != 214 && i10 != 227) {
                return;
            }
        }
        TextView textView4 = this.f13980a0;
        if (textView4 != null) {
            textView4.setText(str);
        }
    }

    @Override // com.android.camera.fragment.dialog.AutoHibernationFragment, V3.InterfaceC1070g
    public final void hc(int i10) {
        if (isResumed()) {
            int i11 = i10 >= 0 ? i10 % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : (i10 % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            int i12 = this.f13975w;
            if (i12 == i11) {
                return;
            }
            boolean z4 = i12 != -1;
            int i13 = i11 - i12;
            if (i13 < 0) {
                i13 += CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            }
            if (i13 > 180) {
                i13 -= 360;
            }
            boolean z7 = i13 <= 0;
            this.f13975w = i11;
            int i14 = this.f13986g0;
            this.f13986g0 = C3294f.f(getActivity());
            Db(this.f13975w, this.f13986g0, z7, (!C3294f.t() || this.f13986g0 == i14) ? z4 : false);
        }
    }

    @Override // com.android.camera.fragment.dialog.AutoHibernationFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Resources resources;
        Resources resources2;
        Resources resources3;
        TextView textView;
        Resources resources4;
        Resources resources5;
        l.f(inflater, "inflater");
        Log.v("AutoHibernationFragmentV2", "onCreateView");
        View viewInflate = inflater.inflate(C3106e.fragment_dialog_auto_hibernation_v2, container, false);
        l.e(viewInflate, "inflate(...)");
        viewInflate.findViewById(C3105d.auto_hibernation_cover).setOnClickListener(this);
        this.f13979Z = (LinearLayout) viewInflate.findViewById(C3105d.auto_hibernation_time_and_battery_content);
        TextView textView2 = (TextView) viewInflate.findViewById(C3105d.auto_hibernation_first_time_text);
        this.f13980a0 = textView2;
        if (textView2 != null) {
            textView2.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        }
        TextView textView3 = this.f13980a0;
        if (textView3 != null) {
            textView3.setMarqueeRepeatLimit(-1);
        }
        if (this.f13956Y == 169) {
            FragmentActivity activity = getActivity();
            Float fValueOf = (activity == null || (resources5 = activity.getResources()) == null) ? null : Float.valueOf(resources5.getDimension(C3103b.auto_hibernation_first_time_text_size_for_fast_motion));
            if (fValueOf != null) {
                float fFloatValue = fValueOf.floatValue();
                TextView textView4 = this.f13980a0;
                if (textView4 != null) {
                    textView4.setTextSize(0, fFloatValue);
                }
            }
            this.f13981b0 = (TextView) viewInflate.findViewById(C3105d.auto_hibernation_second_time_text);
            if (fValueOf != null) {
                float fFloatValue2 = fValueOf.floatValue();
                TextView textView5 = this.f13981b0;
                if (textView5 != null) {
                    textView5.setTextSize(0, fFloatValue2);
                }
            }
            TextView textView6 = this.f13981b0;
            if (textView6 != null) {
                textView6.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            }
            TextView textView7 = this.f13981b0;
            if (textView7 != null) {
                textView7.setMarqueeRepeatLimit(-1);
            }
            TextView textView8 = this.f13981b0;
            if (textView8 != null) {
                textView8.setVisibility(0);
            }
            ImageView imageView = (ImageView) viewInflate.findViewById(C3105d.auto_hibernation_text_divider);
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        }
        this.f13974u = (AutoHibernationBatteryView) viewInflate.findViewById(C3105d.auto_hibernation_battery_view);
        this.f13982c0 = (LinearLayout) viewInflate.findViewById(C3105d.auto_hibernation_tips_content);
        this.f13983d0 = (TextView) viewInflate.findViewById(C3105d.auto_hibernation_recording_tips_text_view);
        this.f13984e0 = (TextView) viewInflate.findViewById(C3105d.auto_hibernation_exit_tips_text_view);
        if (C3294f.t()) {
            FragmentActivity activity2 = getActivity();
            Float fValueOf2 = (activity2 == null || (resources4 = activity2.getResources()) == null) ? null : Float.valueOf(resources4.getDimension(C3103b.auto_hibernation_flip_layout_first_time_text_size));
            TextView textView9 = this.f13980a0;
            if (textView9 != null) {
                l.c(fValueOf2);
                textView9.setTextSize(0, fValueOf2.floatValue());
            }
            if (this.f13956Y == 169 && (textView = this.f13981b0) != null) {
                l.c(fValueOf2);
                textView.setTextSize(0, fValueOf2.floatValue());
            }
            FragmentActivity activity3 = getActivity();
            Float fValueOf3 = (activity3 == null || (resources3 = activity3.getResources()) == null) ? null : Float.valueOf(resources3.getDimension(C3103b.auto_hibernation_flip_layout_recording_tips_text_size));
            TextView textView10 = this.f13983d0;
            if (textView10 != null) {
                l.c(fValueOf3);
                textView10.setTextSize(0, fValueOf3.floatValue());
            }
            TextView textView11 = this.f13984e0;
            if (textView11 != null) {
                l.c(fValueOf3);
                textView11.setTextSize(0, fValueOf3.floatValue());
            }
            FragmentActivity activity4 = getActivity();
            Float fValueOf4 = (activity4 == null || (resources2 = activity4.getResources()) == null) ? null : Float.valueOf(resources2.getDimension(C3103b.auto_hibernation_flip_layout_tips_content_bottom_margin));
            LinearLayout linearLayout = this.f13982c0;
            ViewGroup.LayoutParams layoutParams = linearLayout != null ? linearLayout.getLayoutParams() : null;
            l.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Integer numValueOf = fValueOf4 != null ? Integer.valueOf((int) fValueOf4.floatValue()) : null;
            l.c(numValueOf);
            marginLayoutParams.bottomMargin = numValueOf.intValue();
            TextView textView12 = this.f13984e0;
            ViewGroup.LayoutParams layoutParams2 = textView12 != null ? textView12.getLayoutParams() : null;
            l.d(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            FragmentActivity activity5 = getActivity();
            Float fValueOf5 = (activity5 == null || (resources = activity5.getResources()) == null) ? null : Float.valueOf(resources.getDimension(C3103b.auto_hibernation_flip_layout_tips_margin_slot));
            Integer numValueOf2 = fValueOf5 != null ? Integer.valueOf((int) fValueOf5.floatValue()) : null;
            l.c(numValueOf2);
            marginLayoutParams2.topMargin = numValueOf2.intValue();
        }
        if (!C3290b.U()) {
            viewInflate.post(new RunnableC0616r0(this, 10));
        }
        return viewInflate;
    }
}
