package com.android.camera.fragment.top;

import A.B2;
import A.C0542c0;
import A.C0586l;
import A.C0594m2;
import A.C0597n0;
import A.C0612q0;
import A.C0628t2;
import A.N1;
import A.RunnableC0571i;
import A.RunnableC0578j1;
import A.RunnableC0615q3;
import A.RunnableC0633u2;
import A.RunnableC0650y;
import A.b4;
import A3.C0690h1;
import A3.C0700k;
import A3.C0725s0;
import A3.C0732u1;
import A3.C0746z0;
import A3.H2;
import A3.L1;
import A3.O0;
import A3.o2;
import P5.C0998h;
import S3.g;
import V3.D0;
import V3.E0;
import V3.InterfaceC1083m0;
import V3.InterfaceC1086o;
import V3.InterfaceC1108z0;
import V3.R0;
import V3.S0;
import V3.c1;
import V3.e1;
import V3.f1;
import V3.l1;
import Xb.C1120j;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import b0.C1293d0;
import b0.C1297f0;
import b0.W0;
import b0.a1;
import c5.C1426a;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.data.observeable.RxData;
import com.android.camera.data.observeable.VMFeature;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogD;
import com.android.camera.log.LogU;
import com.android.camera.ui.ColorImageView;
import com.android.camera.ui.ShapeBackGroundView;
import com.android.camera.ui.SlideSwitchButton;
import com.android.camera.ui.seekbar.TimerBurstSeekBar;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.android.camera2.compat.theme.custom.mm.top.editor.TopEditorHelperKt;
import com.faceunity.core.camera.FUCameraConstants;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.base.viewmodels.CameraMainViewModel;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.util.ab;
import f0.C2291D;
import f0.C2303e;
import f0.h0;
import f0.l0;
import f0.m0;
import f0.u0;
import f0.v0;
import g6.C2634a;
import h1.InterfaceC2673a;
import io.reactivex.Completable;
import j0.C2784a;
import j6.C2797b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import miuix.animation.Folme;
import miuix.animation.IStateStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import p5.C3136b;
import p5.InterfaceC3137c;
import r.C3203e;
import r2.g;
import s0.C3290b;
import s0.C3294f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class FragmentTopConfig extends BaseFragment implements View.OnClickListener, View.OnLongClickListener, V3.Y, SlideSwitchButton.b, e1 {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f14702V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f14703W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public ValueAnimator f14704Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public TextView f14705Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public TextView f14707a0;
    public boolean b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public TextView f14708b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RecyclerView f14709c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public TextView f14710c0;
    public View d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public TextView f14711d0;
    public N e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public TimerBurstSeekBar f14712e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f14713f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public TimerBurstSeekBar f14714f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f14715g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public View f14716g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FragmentTopAlert f14717h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public View f14718h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SparseBooleanArray f14719i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f14720i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ObjectAnimator f14721j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f14722j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f14723k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public VMFeature f14724k0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public LinearLayout f14729o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ImageView f14730p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public LinearLayout f14731q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ImageView f14732r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f14733s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public TopExpendView f14734t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ViewGroup f14735u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ShapeBackGroundView f14736w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f14737x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f14738y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1120j f14706a = new C1120j();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f14725l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f14727m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f14728n = false;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final HashMap f14726l0 = new HashMap();

    public class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ColorImageView f14739a;
        public final /* synthetic */ int b;

        public a(int i10, ColorImageView colorImageView) {
            this.f14739a = colorImageView;
            this.b = i10;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ColorImageView colorImageView = this.f14739a;
            colorImageView.setTag(R.id.top_image_animating, null);
            colorImageView.clearAnimation();
            colorImageView.removeAllAnimatorListeners();
            colorImageView.setImageResource(this.b);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ColorImageView colorImageView = this.f14739a;
            colorImageView.setTag(R.id.top_image_animating, null);
            colorImageView.clearAnimation();
            colorImageView.removeAllAnimatorListeners();
            colorImageView.setImageResource(this.b);
        }

        @Override // android.animation.Animator.AnimatorListener
        @JacocoForceIgnore
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.f14739a.setBackgroundResource(0);
        }
    }

    public class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f14740a;
        public final /* synthetic */ int b;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public b(boolean z4, int i10) {
            this.f14740a = z4;
            this.b = i10;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            boolean z4 = this.f14740a;
            FragmentTopConfig fragmentTopConfig = FragmentTopConfig.this;
            if (z4) {
                ViewCompat.setTranslationY(fragmentTopConfig.f14735u, 0.0f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fragmentTopConfig.f14736w.getLayoutParams();
                marginLayoutParams.height = this.b;
                fragmentTopConfig.f14736w.setLayoutParams(marginLayoutParams);
            } else {
                fragmentTopConfig.ie();
            }
            fragmentTopConfig.f14704Y = null;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            boolean z4 = this.f14740a;
            FragmentTopConfig fragmentTopConfig = FragmentTopConfig.this;
            if (z4) {
                ViewCompat.setTranslationY(fragmentTopConfig.f14735u, 0.0f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fragmentTopConfig.f14736w.getLayoutParams();
                marginLayoutParams.height = this.b;
                fragmentTopConfig.f14736w.setLayoutParams(marginLayoutParams);
            } else {
                fragmentTopConfig.ie();
            }
            fragmentTopConfig.f14704Y = null;
        }

        @Override // android.animation.Animator.AnimatorListener
        @JacocoForceIgnore
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f14742a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public c(int i10) {
            this.f14742a = i10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            FragmentTopConfig fragmentTopConfig = FragmentTopConfig.this;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fragmentTopConfig.f14735u.getLayoutParams();
            marginLayoutParams.height = (int) (((0 - r2) * fFloatValue) + fragmentTopConfig.f14737x);
            fragmentTopConfig.f14735u.setLayoutParams(marginLayoutParams);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) fragmentTopConfig.f14736w.getLayoutParams();
            marginLayoutParams2.height = (int) (((0 - r2) * fFloatValue) + fragmentTopConfig.f14702V);
            fragmentTopConfig.f14736w.setLayoutParams(marginLayoutParams2);
            int i10 = this.f14742a;
            int i11 = (int) (((0 - i10) * fFloatValue) + i10);
            int i12 = i10 == 0 ? 0 : i11;
            ShapeBackGroundView shapeBackGroundView = fragmentTopConfig.f14736w;
            shapeBackGroundView.e.setAlpha(0);
            shapeBackGroundView.b = (int) (fFloatValue * 34.0f);
            shapeBackGroundView.d = i11;
            shapeBackGroundView.f16576l = i12;
            shapeBackGroundView.invalidate();
        }
    }

    public static void Ac(FragmentTopConfig fragmentTopConfig, RxData.c cVar) {
        fragmentTopConfig.getClass();
        HashMap map = (HashMap) cVar.f12835a;
        if (fragmentTopConfig.isAdded()) {
            for (Map.Entry entry : map.entrySet()) {
                if (((String) entry.getKey()).equals(VMFeature.getFeatureNameByLocalMode(fragmentTopConfig.mCurrentMode))) {
                    int iIntValue = ((Integer) entry.getValue()).intValue();
                    if (VMFeature.getScope(iIntValue) == 16 && iIntValue == 22) {
                        fragmentTopConfig.animateViews(1, false, fragmentTopConfig.d);
                    }
                }
            }
        }
    }

    public static int ke(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((r2.g) H2.f(1, arrayList)).b + 1;
    }

    public static void wc(FragmentTopConfig fragmentTopConfig, c1 c1Var) {
        fragmentTopConfig.getClass();
        c1Var.alertTopBarOperationTip("flash", 0, ((b0.D) Z.a.a().v(b0.D.class)).u(fragmentTopConfig.mCurrentMode));
    }

    public final void Af(boolean z4) {
        int i10;
        if (this.f14723k || (i10 = this.mCurrentMode) == 254 || i10 == 182) {
            return;
        }
        b0.D d = (b0.D) Z.a.a().v(b0.D.class);
        FragmentTopAlert fragmentTopAlertMf = mf();
        if (d.isEmpty()) {
            return;
        }
        String componentValue = d.getComponentValue(this.mCurrentMode);
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C2797b.f23001q && d.e) {
            ud(8, SessionDescription.SUPPORTED_SDP_VERSION, z4);
        } else if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(componentValue) || "101".equals(componentValue)) {
            ud(0, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, z4);
        } else if (ExifInterface.GPS_MEASUREMENT_2D.equals(componentValue) || "104".equals(componentValue)) {
            ud(0, ExifInterface.GPS_MEASUREMENT_2D, z4);
        } else if ("107".equals(componentValue)) {
            ud(0, "107", z4);
        } else if (fragmentTopAlertMf != null && !fragmentTopAlertMf.isFlashShowing() && !d.z(this.mCurrentMode)) {
            ud(8, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, z4);
        }
        recheckFlashFrontAdjust(componentValue);
    }

    @SuppressLint({"ResourceType"})
    public final void Cf(r2.g gVar, ImageView imageView, int i10, boolean z4) {
        int i11;
        b0.D d = (b0.D) Z.a.a().v(b0.D.class);
        int i12 = gVar.f27820c;
        if (i12 != 175) {
            if (i12 == 193) {
                if (!d.isEmpty() && !z4) {
                    Af(true);
                }
                gVar.d = !d.y(i10);
            } else if (i12 == 220 && !z4) {
                if (((h0) Z.a.i().v(h0.class)).isSwitchOn(this.mCurrentMode)) {
                    c1.impl().ifPresent(new com.android.camera.features.mode.capture.f(5));
                } else {
                    c1.impl().ifPresent(new com.android.camera.fragment.s(4, (byte) 0));
                }
            }
        } else if (!z4) {
            if (((C2303e) Z.a.i().v(C2303e.class)).isSwitchOn(this.mCurrentMode)) {
                c1.impl().ifPresent(new com.android.camera.features.mode.capture.i(6));
            } else {
                c1.impl().ifPresent(new C1528o(0));
            }
        }
        g.c cVar = gVar.f27822g;
        r2.h hVarUpdateResource = cVar == null ? null : cVar.updateResource(i10);
        if (hVarUpdateResource == null || hVarUpdateResource.f27833a <= 0) {
            imageView.setImageDrawable(null);
            imageView.setBackground(null);
            return;
        }
        Drawable drawable = getResources().getDrawable(hVarUpdateResource.f27833a);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        ArrayList arrayList = this.f14715g;
        int iKe = arrayList == null ? 0 : ke(arrayList);
        if (iKe <= 0) {
            i11 = 0;
        } else {
            int i13 = gVar.b;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.gravity = 0;
            int i14 = GravityCompat.END;
            if (iKe == 1) {
                layoutParams.leftMargin = 0;
                int i15 = gVar.f27819a;
                if (i15 != 0) {
                    i14 = i15;
                }
                layoutParams.gravity = i14;
                imageView.setLayoutParams(layoutParams);
            } else if (iKe == 2) {
                if (i13 == 0) {
                    layoutParams.leftMargin = 0;
                    int i16 = gVar.f27819a;
                    if (i16 == 0) {
                        i16 = 8388611;
                    }
                    layoutParams.gravity = i16;
                } else if (i13 == 1) {
                    layoutParams.leftMargin = 0;
                    int i17 = gVar.f27819a;
                    if (i17 != 0) {
                        i14 = i17;
                    }
                    layoutParams.gravity = i14;
                }
                this.f14703W = (C3290b.F(getContext()) - (ke(this.f14715g) * intrinsicWidth)) / (iKe - 1);
                imageView.setLayoutParams(layoutParams);
            } else if (i13 == 0) {
                layoutParams.leftMargin = 0;
                layoutParams.gravity = GravityCompat.START;
                imageView.setLayoutParams(layoutParams);
            } else {
                int i18 = iKe - 1;
                if (i13 == i18) {
                    layoutParams.leftMargin = 0;
                    layoutParams.gravity = GravityCompat.END;
                    imageView.setLayoutParams(layoutParams);
                } else {
                    int iF = (C3290b.F(getContext()) - (ke(this.f14715g) * intrinsicWidth)) / i18;
                    this.f14703W = iF;
                    i11 = (i13 * intrinsicWidth) + (iF * i13);
                }
            }
            i11 = 0;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        if (i11 > 0) {
            layoutParams2.gravity |= GravityCompat.START;
            if (this.b) {
                layoutParams2.rightMargin = i11;
            } else {
                layoutParams2.leftMargin = i11;
            }
        } else {
            layoutParams2.setMarginStart(0);
        }
        layoutParams2.gravity |= 16;
        imageView.setLayoutParams(layoutParams2);
        if (((m0) Z.a.i().v(m0.class)).i(gVar.f27820c, hVarUpdateResource.e) && imageView.isShown()) {
            if (!this.f14723k) {
                TopExpendView topExpendView = this.e.e;
                if (topExpendView == null || topExpendView.getVisibility() != 0) {
                    Yf(imageView, gVar.f27820c, hVarUpdateResource);
                } else {
                    imageView.postDelayed(new o2(this, imageView, gVar, hVarUpdateResource, 1), 100L);
                }
            }
        } else if (((ColorImageView) imageView).getTag(R.id.top_image_animating) == null) {
            imageView.setImageDrawable(drawable);
            Y.d dVar = Y.d.f10231c;
            int i19 = hVarUpdateResource.d;
            if (!TextUtils.isEmpty(dVar.b)) {
                i19 = -1;
            }
            if (i19 > 0) {
                imageView.setBackgroundResource(i19);
            } else {
                imageView.setBackground(null);
            }
        }
        if (hVarUpdateResource.f27838i || !hVarUpdateResource.f27837h) {
            imageView.setColorFilter(Y.a.c(hVarUpdateResource.f27837h ? com.android.camera.data.data.o.x() : Y.d.f10231c.a(R.color.top_config_color_mm, true), true));
        } else {
            imageView.setColorFilter(0);
        }
        if (gVar.f27820c == 193) {
            if (d.y(i10)) {
                imageView.setAlpha(0.4f);
                this.e.f14853a = false;
            } else if (imageView.getAlpha() == 0.4f || !this.e.f14853a) {
                imageView.setAlpha(1.0f);
                this.e.f14853a = true;
            }
            if (d.e) {
                imageView.setColorFilter(0);
            }
        }
        boolean z7 = C3294f.z();
        if (!isBothLandscapeMode() || z7) {
            if (isLeftLandscapeMode() && !z7) {
                imageView.setRotation(90.0f);
            } else if (gVar.f27820c == 169) {
                imageView.setRotation(0.0f);
            } else {
                imageView.setRotation(getDegree());
            }
        } else if (gVar.f27820c == 217) {
            imageView.setRotation(90.0f);
        } else {
            imageView.setRotation(getDegree() >= 180 ? 270.0f : 90.0f);
        }
        int i20 = hVarUpdateResource.f27835f;
        if (i20 > 0) {
            imageView.setContentDescription(getString(i20));
        } else {
            if (TextUtils.isEmpty(hVarUpdateResource.f27836g)) {
                return;
            }
            imageView.setContentDescription(hVarUpdateResource.f27836g);
        }
    }

    public final void Eg() {
        boolean z4 = this.f14727m;
        this.f14727m = !z4;
        if (z4) {
            this.f14709c.setVisibility(0);
            this.f14731q.setVisibility(8);
            Gd(We(this.f14709c), false, true);
        } else {
            this.f14709c.setVisibility(8);
            this.f14731q.setVisibility(0);
            Gd(We(this.f14731q), false, true);
        }
        if (this.f14727m) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setInterpolator(new Ui.j());
            this.f14731q.startAnimation(alphaAnimation);
        } else {
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation2.setDuration(300L);
            alphaAnimation2.setInterpolator(new Ui.j());
            this.f14709c.startAnimation(alphaAnimation2);
        }
        throw null;
    }

    @Override // com.android.camera.ui.SlideSwitchButton.b
    public final void G(int i10, String str, String str2) {
        if (isEnableClick()) {
            V3.B.impl().ifPresent(new C1529p(i10, str, 0));
            if (Z.a.i().g("pref_speech_shutter", false)) {
                getCameraMainViewModel().e(str2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0063 A[PHI: r8
      0x0063: PHI (r8v1 int) = (r8v0 int), (r8v10 int) binds: [B:19:0x0053, B:25:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Gd(int i10, boolean z4, boolean z7) {
        int i11;
        if (this.f14709c.getVisibility() == 0 || z7 || this.f14725l || this.f14727m) {
            if (z7) {
                ViewCompat.animate(this.d).cancel();
                ValueAnimator valueAnimator = this.f14704Y;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f14704Y.cancel();
                }
            } else {
                ViewCompat.animate(this.f14735u).cancel();
                ViewCompat.setTranslationY(this.f14735u, 0.0f);
                this.f14736w.a();
            }
            int blackOriginHeight = this.f14736w.getBlackOriginHeight();
            if (blackOriginHeight != 0) {
                i11 = i;
            } else {
                i = Y.a.f10219f.b ? 255 : 153;
                if (z4 || !z7) {
                    i11 = i;
                    i = 0;
                }
            }
            b bVar = new b(z7, i10);
            if (!z7) {
                this.f14736w.setTag(Integer.valueOf(blackOriginHeight));
                this.f14709c.setVisibility(8);
                this.d.setVisibility(0);
                this.d.setTag(1);
                if (C3290b.b()) {
                    boolean z10 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.getClass();
                    if (C3593b.T()) {
                        ie();
                        IStateStyle iStateStyleState = Folme.useAt(this.d).state();
                        AnimState animState = new AnimState("shrink_start_alpha");
                        ViewProperty viewProperty = ViewProperty.ALPHA;
                        iStateStyleState.setTo(animState.add(viewProperty, 0.0d)).to(K2.j.k("shrink_end_alpha", viewProperty, 1.0d), new AnimConfig().setEase(6, 200.0f));
                        IStateStyle iStateStyleState2 = Folme.useAt(this.d).state();
                        AnimState animState2 = new AnimState("shrink_start");
                        ViewProperty viewProperty2 = ViewProperty.TRANSLATION_Y;
                        iStateStyleState2.setTo(animState2.add(viewProperty2, 100.0d)).to(K2.j.k("shrink_end", viewProperty2, 0.0d), new AnimConfig().setEase(-2, 0.9f, 0.3f));
                        return;
                    }
                }
                ViewCompat.setAlpha(this.d, 0.0f);
                ViewCompat.animate(this.d).alpha(1.0f).setInterpolator(new Ui.g()).setDuration(200L).setStartDelay(100L).start();
                if (this.f14704Y == null) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    this.f14704Y = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.addUpdateListener(new c(blackOriginHeight));
                    this.f14704Y.addListener(bVar);
                    C0542c0.p(this.f14704Y);
                    this.f14704Y.setDuration(200L);
                }
                this.f14704Y.start();
                return;
            }
            animateViews(-1, false, this.d);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14735u.getLayoutParams();
            int i12 = marginLayoutParams.height;
            marginLayoutParams.height = i10;
            this.f14735u.setLayoutParams(marginLayoutParams);
            this.f14736w.setTag(Integer.valueOf(blackOriginHeight == 0 ? 0 : i10));
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f14736w.getLayoutParams();
            marginLayoutParams2.height = Math.max(i12, i10);
            this.f14736w.setLayoutParams(marginLayoutParams2);
            if (C3290b.b()) {
                boolean z11 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.T() && !this.f14723k) {
                    ShapeBackGroundView shapeBackGroundView = this.f14736w;
                    shapeBackGroundView.e.setAlpha(i11);
                    shapeBackGroundView.b = 20;
                    shapeBackGroundView.d = i10;
                    shapeBackGroundView.invalidate();
                    AnimState animState3 = new AnimState("expand_start");
                    ViewProperty viewProperty3 = ViewProperty.TRANSLATION_Y;
                    AnimState animStateAdd = animState3.add(viewProperty3, -200.0d);
                    ViewProperty viewProperty4 = ViewProperty.SCALE_X;
                    double d = 0.8f;
                    AnimState animStateAdd2 = animStateAdd.add(viewProperty4, d);
                    ViewProperty viewProperty5 = ViewProperty.SCALE_Y;
                    AnimState animStateAdd3 = animStateAdd2.add(viewProperty5, d);
                    double d10 = 1.0f;
                    Folme.useAt(this.f14736w, this.f14735u).state().setTo(animStateAdd3).to(K2.j.k("expand_end", viewProperty3, 0.0d).add(viewProperty4, d10).add(viewProperty5, d10), new AnimConfig().setEase(-2, 0.9f, 0.3f));
                    IStateStyle iStateStyleState3 = Folme.useAt(this.f14736w, this.f14735u).state();
                    AnimState animState4 = new AnimState("expand_start_alpha");
                    ViewProperty viewProperty6 = ViewProperty.ALPHA;
                    iStateStyleState3.setTo(animState4.add(viewProperty6, 0.0d)).to(K2.j.k("expand_end_alpha", viewProperty6, 1.0d), new AnimConfig().setEase(6, 200.0f));
                    return;
                }
            }
            if (this.f14723k || getDegree() != 0) {
                ViewCompat.setTranslationY(this.f14735u, i12 - i10);
            } else {
                ViewCompat.setTranslationY(this.f14735u, 0.0f);
            }
            ViewCompat.animate(this.f14735u).setInterpolator(new Ui.j()).translationY(0.0f).setDuration(300L).start();
            ShapeBackGroundView shapeBackGroundView2 = this.f14736w;
            shapeBackGroundView2.h(i, i11, i12, i10, shapeBackGroundView2.getCurrentRadius(), 34, 300, bVar);
        }
    }

    public final void Td(v0 v0Var, List<Completable> list, int i10, int i11) {
        int i12;
        int i13;
        int i14 = C3290b.b() ? 0 : v0Var.d().top;
        this.f14736w.setBlackOriginHeight(i14);
        if (this.f14723k) {
            this.f14736w.setVisibility(0);
            if (i14 != 0) {
                isLandScape();
            }
            i13 = Y.a.f10219f.b ? 255 : 153;
            this.f14736w.setVisibility(0);
            i12 = 0;
        } else {
            this.f14736w.setCurrentRadius(0);
            this.f14736w.setVisibility(4);
            i12 = i14;
            i13 = 0;
        }
        this.f14736w.setBackgroundAlpha(i13);
        this.f14736w.i(i13, i11);
        Integer num = (Integer) this.f14736w.getTag();
        if (num == null || num.intValue() != i12) {
            this.f14736w.setTag(Integer.valueOf(i12));
            if (i12 > this.f14736w.getCurrentMaskHeight() || i10 == 254) {
                this.f14736w.f(i12, list, list != null);
            } else if (list == null) {
                this.f14736w.f(i12, list, list != null);
            }
        }
    }

    public final int We(View view) {
        int iIntValue = view.getTag(R.id.menu_vertical_height) != null ? ((Integer) view.getTag(R.id.menu_vertical_height)).intValue() : 0;
        int iIntValue2 = view.getTag(R.id.menu_land_height) != null ? ((Integer) view.getTag(R.id.menu_land_height)).intValue() : 0;
        if (iIntValue2 == 0) {
            ViewCompat.setTranslationX(view, 0.0f);
            ViewCompat.setTranslationY(view, 0.0f);
            view.setPivotX(C3294f.f28101g / 2);
            view.setPivotY((getDegree() == 0 || getDegree() == 180) ? iIntValue / 2 : 0);
            ViewCompat.setRotation(view, getDegree());
            if (getDegree() == 0 || getDegree() == 180) {
                return iIntValue;
            }
            return 0;
        }
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        int paddingLeft = this.f14709c.getPaddingLeft();
        int paddingTop = this.f14709c.getPaddingTop();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dnq);
        ViewCompat.setRotation(view, getDegree());
        int degree = getDegree();
        if (degree == 0) {
            if (this.b) {
                ViewCompat.setTranslationX(view, C3294f.f28101g - iIntValue2);
            } else {
                ViewCompat.setTranslationX(view, 0.0f);
            }
            ViewCompat.setTranslationY(view, 0.0f);
        } else if (degree == 90) {
            ViewCompat.setTranslationX(view, (C3294f.f28101g + paddingTop) - paddingLeft);
            ViewCompat.setTranslationY(view, paddingTop - paddingLeft);
        } else if (degree == 180) {
            if (this.b) {
                ViewCompat.setTranslationX(view, iIntValue2);
            } else {
                ViewCompat.setTranslationX(view, C3294f.f28101g);
            }
            ViewCompat.setTranslationY(view, (iIntValue + paddingTop) - dimensionPixelSize);
        } else if (degree == 270) {
            ViewCompat.setTranslationX(view, paddingLeft - paddingTop);
            ViewCompat.setTranslationY(view, (iIntValue2 + paddingTop) - paddingLeft);
        }
        return (getDegree() == 0 || getDegree() == 180) ? iIntValue : (iIntValue2 + paddingTop) - paddingLeft;
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvType", type = 0)
    public final void Yf(View view, int i10, r2.h hVar) {
        ColorImageView colorImageView = (ColorImageView) view;
        if (colorImageView.getTag(R.id.top_image_animating) != null) {
            colorImageView.cancelAnimation();
        }
        colorImageView.setAnimation(hVar.e);
        colorImageView.setProgress(1.0f);
        colorImageView.addAnimatorListener(new a(hVar.f27833a, colorImageView));
        colorImageView.setTag(R.id.top_image_animating, 1);
        colorImageView.addValueCallback(new C3203e("**"), m.p.f23986y, new A.X(9));
        LogD.d(this.TAG, "JSON Animation Color Filter for: " + i10);
        colorImageView.playAnimation();
    }

    @JacocoIgnore(ignore = false, key = "supportTimerBurst", type = 0)
    public final void ah() {
        boolean z4 = this.f14725l;
        this.f14725l = !z4;
        if (z4) {
            this.f14709c.setVisibility(0);
            this.f14729o.setVisibility(8);
            Gd(We(this.f14709c), false, true);
        } else {
            G4.a.f("goto_timer_burst_menu", null, null, "none");
            this.f14709c.setVisibility(8);
            this.f14729o.setVisibility(0);
            Gd(We(this.f14729o), false, true);
        }
        if (this.f14725l) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setInterpolator(new Ui.j());
            this.f14729o.startAnimation(alphaAnimation);
            return;
        }
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation2.setDuration(300L);
        alphaAnimation2.setInterpolator(new Ui.j());
        this.f14709c.startAnimation(alphaAnimation2);
    }

    @Override // V3.e1
    public final void animTopBlackCover() {
        if (((Integer) this.f14736w.getTag()).intValue() != this.f14736w.getCurrentMaskHeight()) {
            ShapeBackGroundView shapeBackGroundView = this.f14736w;
            shapeBackGroundView.f(((Integer) shapeBackGroundView.getTag()).intValue(), null, true);
        }
    }

    @Override // V3.InterfaceC1062c
    public final void changeViewAccessibility(boolean z4) {
        if (isAdded()) {
            ViewGroup viewGroup = this.f14735u;
            if (viewGroup != null) {
                viewGroup.setImportantForAccessibility(z4 ? 1 : 4);
            }
            FragmentTopAlert fragmentTopAlert = this.f14717h;
            if (fragmentTopAlert != null) {
                fragmentTopAlert.changeViewAccessibility(z4);
            }
        }
    }

    @Override // V3.e1
    public final void clearAllTipsState() {
        this.f14726l0.clear();
    }

    @Override // V3.e1
    public final void collapseMenuIndicator() {
    }

    @Override // V3.e1
    public final void disableTopBarItem(boolean z4, int... iArr) {
        ImageView imageViewRf;
        if (iArr == null || this.f14719i == null) {
            return;
        }
        for (int i10 : iArr) {
            this.f14719i.put(i10, z4);
            if (z4 && (imageViewRf = rf(i10)) != null) {
                O.b.e(imageViewRf);
            }
        }
    }

    @Override // V3.e1
    public final void enableTopBarItem(boolean z4, int... iArr) {
        ImageView imageViewRf;
        SparseBooleanArray sparseBooleanArray = this.f14719i;
        if (sparseBooleanArray == null || sparseBooleanArray.size() == 0) {
            return;
        }
        for (int i10 : iArr) {
            this.f14719i.delete(i10);
            if (z4 && (imageViewRf = rf(i10)) != null) {
                O.a.d(imageViewRf);
            }
        }
    }

    @Override // V3.e1
    public final void expandExtraView(com.android.camera.data.data.c cVar, View view, int i10, int i11) {
        FragmentTopAlert fragmentTopAlertMf = mf();
        if (fragmentTopAlertMf != null) {
            fragmentTopAlertMf.hideRecordingTime();
        }
        if (reverseExpandTopBar(true)) {
            return;
        }
        TopExpandAdapter topExpandAdapter = new TopExpandAdapter();
        topExpandAdapter.f14868g = -1;
        topExpandAdapter.f14865a = cVar;
        topExpandAdapter.e = new ArrayList(cVar.getItems());
        topExpandAdapter.b = this;
        e0.q qVar = ((C2784a.C0314a) Z.a.h()).b;
        int iB = qVar.B(qVar.f21573r);
        topExpandAdapter.d = iB;
        topExpandAdapter.f14866c = cVar.getComponentValue(iB);
        topExpandAdapter.f14867f = this.b ? view.getRight() : view.getLeft();
        if (isBothLandscapeMode()) {
            this.f14734t.setRotation(getDegree() >= 180 ? FUCameraConstants.FRONT_CAMERA_ORIENTATION : 90);
        } else if (!isLeftLandscapeMode() || C3294f.z()) {
            this.f14734t.setRotation(getDegree());
        } else {
            this.f14734t.setRotation(90);
        }
        this.f14734t.setAdapter(topExpandAdapter);
        this.f14734t.setOnClickListener(new X1.k(this, 1));
        this.e.e = this.f14734t;
        view.getLeft();
        N n5 = this.e;
        ArrayList<View> arrayList = this.f14713f;
        if (!n5.f14855f) {
            n5.f14855f = true;
            ArrayList arrayList2 = n5.f14854c;
            if (arrayList2 == null) {
                n5.f14854c = new ArrayList();
            } else {
                arrayList2.clear();
            }
            for (View view2 : arrayList) {
                if (view2.getVisibility() == 0 && view2.getAlpha() != 0.0f) {
                    n5.f14854c.add(view2);
                    boolean z4 = view == view2;
                    view2.clearAnimation();
                    view2.setAlpha(0.0f);
                    if (!z4) {
                        view2.setVisibility(4);
                    }
                    view2.setEnabled(false);
                }
            }
        }
        N n10 = this.e;
        n10.d = view;
        n10.f14856g = this.f14703W;
        if (n10.e != null) {
            C1439d.f().p();
            n10.e.setVisibility(0);
        }
        if (cVar.getComponentValue(this.mCurrentMode).equals("107")) {
            ImageView imageViewRf = rf(193);
            c1.impl().ifPresent(new C0700k((imageViewRf != null ? this.f14715g.indexOf((r2.g) imageViewRf.getTag()) : -1) > 6, 3));
        }
    }

    @Override // V3.e1
    public final void expandMenuIndicator() {
    }

    @Override // V3.e1
    public final void forceShowConfigMenu() {
    }

    @Override // V3.e1
    public final void forceShowMenuIndicator() {
    }

    @Override // V3.e1
    public final int getCurrentAiResId() {
        return 0;
    }

    @Override // V3.e1
    public final int getCurrentAiSceneLevel() {
        return this.f14733s;
    }

    @Override // V3.e1
    public final int getDeviceDegree() {
        return 0;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.edn;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentTopConfig";
    }

    @Override // V3.e1
    public final boolean getTipsState(String str) {
        Boolean bool;
        return (this.f14723k || (bool = (Boolean) this.f14726l0.get(str)) == null || !bool.booleanValue()) ? false : true;
    }

    @Override // V3.e1
    public final void hideExtraMenu() {
        if (this.f14723k) {
            onBackEvent(6);
        }
    }

    @Override // V3.e1
    public final void hideTopBar(boolean z4, int... iArr) {
        if (isAdded()) {
            animateViews(-1, z4, this.d);
            V3.K k10 = (V3.K) g.a.f8386a.c(V3.K.class);
            if (k10 != null) {
                k10.hideExtraTopConfig(z4);
            }
        }
    }

    public final void ie() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14735u.getLayoutParams();
        int i10 = marginLayoutParams.height;
        int i11 = this.f14737x;
        if (i10 == i11) {
            return;
        }
        marginLayoutParams.height = i11;
        this.f14735u.setLayoutParams(marginLayoutParams);
        int blackOriginHeight = this.f14736w.getBlackOriginHeight();
        this.f14736w.setTag(Integer.valueOf(blackOriginHeight));
        this.f14736w.setCurrentHeight(blackOriginHeight);
        this.f14736w.f(blackOriginHeight, null, false);
        this.f14736w.setCurrentRadius(0);
        this.f14736w.setBackgroundAlpha(0);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f14736w.getLayoutParams();
        marginLayoutParams2.height = this.f14702V;
        this.f14736w.setLayoutParams(marginLayoutParams2);
        animateViews(1, false, this.d);
        RecyclerView recyclerView = this.f14709c;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        LinearLayout linearLayout = this.f14729o;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.f14731q;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        this.f14723k = false;
        FragmentTopAlert fragmentTopAlert = this.f14717h;
        if (fragmentTopAlert != null) {
            fragmentTopAlert.changeTopAlertForAccessibility(true);
        }
        Y.a aVar = Y.a.f10219f;
        int i12 = this.mCurrentMode;
        aVar.getClass();
        Y.a.n(i12, false, false, false, false);
        this.f14725l = false;
        this.f14727m = false;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.b = Xb.I.b(getContext());
        N n5 = new N();
        n5.f14853a = true;
        n5.b = new Ui.j();
        this.e = n5;
        this.f14705Z = (TextView) view.findViewById(R.id.v6_multi_snap_number);
        this.f14719i = new SparseBooleanArray(1);
        this.f14736w = (ShapeBackGroundView) view.findViewById(R.id.top_config_background);
        this.f14735u = (ViewGroup) view.findViewById(R.id.top_config);
        this.f14709c = (RecyclerView) view.findViewById(R.id.top_config_extra_recyclerview);
        this.d = view.findViewById(R.id.top_config_menu);
        this.f14731q = (LinearLayout) view.findViewById(R.id.layout_reference_line);
        ImageView imageView = (ImageView) view.findViewById(R.id.rl_reference_line_back);
        this.f14732r = imageView;
        M.i.n(imageView);
        this.f14732r.setOnClickListener(this);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.a7()) {
            this.f14729o = (LinearLayout) view.findViewById(R.id.layout_burst_menu);
            ImageView imageView2 = (ImageView) view.findViewById(R.id.iv_timer_burst_back);
            this.f14730p = imageView2;
            M.i.n(imageView2);
            this.f14730p.setOnClickListener(this);
            this.f14707a0 = (TextView) view.findViewById(R.id.tv_shot_interval);
            this.f14708b0 = (TextView) view.findViewById(R.id.tv_shot_count);
            this.f14710c0 = (TextView) view.findViewById(R.id.tv_shot_count_dot);
            this.f14711d0 = (TextView) view.findViewById(R.id.tv_shot_count_infinity);
            this.f14712e0 = (TimerBurstSeekBar) view.findViewById(R.id.csb_interval);
            TimerBurstSeekBar timerBurstSeekBar = (TimerBurstSeekBar) view.findViewById(R.id.csb_count);
            this.f14714f0 = timerBurstSeekBar;
            timerBurstSeekBar.setVisibility(0);
            this.f14716g0 = view.findViewById(R.id.ll_shot_count);
            this.f14718h0 = view.findViewById(R.id.ll_shot_interval);
            Xb.I.e(this.f14708b0);
            Xb.I.e(this.f14707a0);
        }
        this.f14734t = (TopExpendView) view.findViewById(R.id.top_config_expand_view);
        int[] iArr = {R.id.top_config_00, R.id.top_config_01, R.id.top_config_02, R.id.top_config_03, R.id.top_config_04, R.id.top_config_05, R.id.top_config_06, R.id.top_config_07, R.id.top_config_08, R.id.top_config_09, R.id.top_config_10, R.id.top_config_11, R.id.top_config_12};
        this.f14713f = new ArrayList();
        for (int i10 = 0; i10 < 13; i10++) {
            ColorImageView colorImageView = (ColorImageView) this.d.findViewById(iArr[i10]);
            colorImageView.setOnClickListener(this);
            M.i.l(855638016, 1.0f, colorImageView);
            this.f14713f.add(colorImageView);
        }
        provideAnimateElement(this.mCurrentMode, null, 2);
        this.f14720i0 = Z.a.f().T();
        this.f14728n = true;
    }

    @Override // V3.e1
    public final boolean isExtraMenuShowing() {
        return this.f14723k;
    }

    @Override // V3.e1
    public final boolean isMenuIndicatorExpanding() {
        return false;
    }

    public final FragmentTopAlert mf() {
        FragmentTopAlert fragmentTopAlert = this.f14717h;
        if (fragmentTopAlert == null) {
            Log.d(this.TAG, "getTopAlert(): fragment is null" + getDegree(), new Object[0]);
            return null;
        }
        if (fragmentTopAlert.isAdded()) {
            return this.f14717h;
        }
        Log.d(this.TAG, "getTopAlert(): fragment is not added yet" + getDegree(), new Object[0]);
        return null;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public final boolean needViewClear() {
        return true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        ((m0) Z.a.i().v(m0.class)).j();
        FragmentTopAlert fragmentTopAlertMf = mf();
        if (fragmentTopAlertMf != null && fragmentTopAlertMf.isShow() && !this.f14723k) {
            fragmentTopAlertMf.notifyAfterFrameAvailable(i10);
        }
        int i11 = this.mCurrentMode;
        if (i11 != 254 && i11 != 209 && i11 != 210 && mf() != null) {
            c1.impl().ifPresent(new Uc.b(13));
            Af(false);
            c1.impl().ifPresent(new Y1.d(10));
            c1.impl().ifPresent(new com.android.camera.features.mode.capture.j(6));
        }
        if (this.mCurrentMode != 204) {
            animTopBlackCover();
        }
        if (this.f14723k) {
            RecyclerView recyclerView = this.f14709c;
            if (recyclerView != null) {
                recyclerView.getAdapter();
                return;
            }
            return;
        }
        V3.B bA = V3.B.a();
        if (this.mCurrentMode != 254 && bA != null) {
            showTips(bA, false);
        }
        l1 l1VarA = l1.a();
        V3.F fA = V3.F.a();
        Gc.d dVarA = Gc.d.a();
        if (!this.f14723k && ((Boolean) R0.impl().map(new C0597n0(13)).orElse(Boolean.FALSE)).booleanValue() && this.mCurrentMode != 224) {
            if (!this.f14720i0 || l1VarA == null) {
                if ((fA == null || !fA.jd()) && (dVarA == null || !dVarA.isShowing())) {
                    animateViews(1, false, this.d);
                }
            } else if (!l1VarA.li() && !l1VarA.w3()) {
                animateViews(1, false, this.d);
            }
        }
        String featureNameByLocalMode = VMFeature.getFeatureNameByLocalMode(this.mCurrentMode);
        if (TextUtils.isEmpty(featureNameByLocalMode) || E0.a().e1(featureNameByLocalMode)) {
            return;
        }
        animateViews(-1, false, this.d);
        if (this.f14724k0 == null) {
            VMFeature vMFeature = (VMFeature) Z.a.d().a(VMFeature.class);
            this.f14724k0 = vMFeature;
            vMFeature.startObservable(this, new E2.e(this, 4));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        this.f14722j0 = true;
        int i12 = this.mCurrentMode;
        int i13 = this.mResetType;
        if (i13 != 64 && (i13 & 256) != 256 && i13 != 16) {
            i13 = 2;
        }
        provideAnimateElement(i12, null, i13);
        if (this.f14717h == null) {
            FragmentTopAlert fragmentTopAlert = new FragmentTopAlert();
            this.f14717h = fragmentTopAlert;
            fragmentTopAlert.setContainerType(getContainerType());
            this.f14717h.setRegisterAuto(true);
        }
        if (this.f14717h.isAdded()) {
            return;
        }
        this.f14717h.setShow(true ^ this.f14723k);
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        FragmentTopAlert fragmentTopAlert2 = this.f14717h;
        Xb.u.b(supportFragmentManager, R.id.top_alert, fragmentTopAlert2, fragmentTopAlert2.getFragmentTag());
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        for (int i12 = 0; i12 < this.f14715g.size(); i12++) {
            ImageView imageView = (ImageView) this.f14713f.get(i12);
            imageView.setEnabled(true);
            Cf((r2.g) this.f14715g.get(i12), imageView, i10, true);
        }
        v0 v0Var = ((u0) Z.a.i().v(u0.class)).b;
        if (v0Var != null) {
            Td(v0Var, null, i10, 1);
        }
        TopExpendView topExpendView = this.f14734t;
        if (topExpendView != null) {
            for (int i13 = 0; i13 < topExpendView.getChildCount(); i13++) {
                View childAt = topExpendView.getChildAt(i13);
                if (topExpendView.f14871a.getSelectPosition() == i13) {
                    LabelItemView labelItemView = (LabelItemView) childAt;
                    labelItemView.setColorAndRefresh(com.android.camera.data.data.o.x());
                    labelItemView.setColorFilter(Y.a.c(com.android.camera.data.data.o.x(), true));
                } else {
                    LabelItemView labelItemView2 = (LabelItemView) childAt;
                    labelItemView2.setColorAndRefresh(Y.d.f10231c.a(R.color.top_config_color_mm, true));
                    labelItemView2.setColorFilter(Y.a.c(R.color.top_config_color_mm, true));
                }
                ((LabelItemView) childAt).b(topExpendView.f14871a.f14865a.getDisplayTitleString() == R.string.fep, (com.android.camera.data.data.d) topExpendView.f14871a.e.get(i13));
            }
        }
        FragmentTopAlert fragmentTopAlertMf = mf();
        if (fragmentTopAlertMf != null) {
            fragmentTopAlertMf.notifyThemeChanged(i10, i11);
        }
        if (i10 == 162) {
            ((C1297f0) Z.a.a().v(C1297f0.class)).w(i10, Z.a.f().z(), Z.a.f().f21573r, F3.f.T().P());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x011c  */
    @Override // V3.Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onBackEvent(int i10) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        FragmentTopAlert fragmentTopAlert;
        if (this.mCurrentMode == 188 && i10 == 3) {
            c1.impl().ifPresent(new com.android.camera.features.mode.capture.j(5));
        }
        FragmentTopAlert fragmentTopAlertMf = mf();
        if (this.mCurrentMode == 180 && com.android.camera.data.data.o.T() && fragmentTopAlertMf != null && fragmentTopAlertMf.getAudioMapVisibilityState() == 8) {
            fragmentTopAlertMf.removeHandlerCallBack();
            fragmentTopAlertMf.setAudioMapVisibility(0);
            fragmentTopAlertMf.setVolumeControlAnimationViewVisibility(8);
            fragmentTopAlertMf.setVolumeControlPanelVisibility(8);
        }
        if (i10 != 7) {
            if (reverseExpandTopBar(i10 != 4) && fragmentTopAlertMf != null) {
                c1.impl().ifPresent(new com.android.camera.features.mode.capture.f(4));
                fragmentTopAlertMf.showRecordingTime();
                return true;
            }
        }
        boolean z4 = this.f14723k || this.f14725l;
        RecyclerView recyclerView = this.f14709c;
        if ((recyclerView == null || recyclerView.getVisibility() != 0) && (((linearLayout = this.f14729o) == null || linearLayout.getVisibility() != 0) && ((linearLayout2 = this.f14731q) == null || linearLayout2.getVisibility() != 0))) {
            return false;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 4 && i10 != 6) {
                    if (i10 != 7) {
                        ie();
                    }
                    if (i10 != 4 && i10 != 7) {
                        c1.impl().ifPresent(new a2.d(9));
                    }
                    this.f14723k = z4;
                    Y.a aVar = Y.a.f10219f;
                    int i11 = this.mCurrentMode;
                    aVar.getClass();
                    Y.a.n(i11, false, false, false, false);
                    Log.d(this.TAG, A.O.b("onBackEvent ShowExtraMenuTemp:", z4), new Object[0]);
                    if (!this.f14723k && i10 != 3) {
                        fragmentTopAlert = this.f14717h;
                        if (fragmentTopAlert != null) {
                            fragmentTopAlert.changeTopAlertForAccessibility(true);
                        }
                        f1.impl().ifPresent(new com.android.camera.features.mode.capture.j(7));
                        a4.b.impl().ifPresent(new Qc.c(18));
                        this.f14725l = false;
                        this.f14727m = false;
                        this.f14709c.setVisibility(8);
                        this.f14731q.setVisibility(8);
                        this.f14729o.setVisibility(8);
                    }
                    return true;
                }
                Gd(-1, true, false);
            } else {
                if (!this.f14723k) {
                    return false;
                }
                Gd(-1, true, false);
                if (com.android.camera.data.data.v.h0(this.mCurrentMode)) {
                    S3.j.impl().ifPresent(new Qc.c(17));
                }
            }
        } else {
            if (!this.f14723k) {
                return false;
            }
            if (this.f14727m) {
                Eg();
                throw null;
            }
            if (this.f14725l) {
                ah();
                throw null;
            }
            Gd(-1, true, false);
            if (com.android.camera.data.data.v.h0(this.mCurrentMode)) {
                S3.j.impl().ifPresent(new Qc.c(17));
            }
        }
        z4 = false;
        if (i10 != 4) {
            c1.impl().ifPresent(new a2.d(9));
        }
        this.f14723k = z4;
        Y.a aVar2 = Y.a.f10219f;
        int i112 = this.mCurrentMode;
        aVar2.getClass();
        Y.a.n(i112, false, false, false, false);
        Log.d(this.TAG, A.O.b("onBackEvent ShowExtraMenuTemp:", z4), new Object[0]);
        if (!this.f14723k) {
            fragmentTopAlert = this.f14717h;
            if (fragmentTopAlert != null) {
            }
            f1.impl().ifPresent(new com.android.camera.features.mode.capture.j(7));
            a4.b.impl().ifPresent(new Qc.c(18));
            this.f14725l = false;
            this.f14727m = false;
            this.f14709c.setVisibility(8);
            this.f14731q.setVisibility(8);
            this.f14729o.setVisibility(8);
        }
        return true;
    }

    @Override // V3.e1
    @JacocoIgnore(ignore = false, key = "isSupportBeautyMode", type = 0)
    @JacocoForceIgnore
    public final void onBeautyModeClick(View view) {
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: com.android.camera.fragment.top.FragmentTopAlert */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10;
        ?? r32;
        boolean z4;
        int iG;
        boolean zX;
        LogU.i(this.TAG, "top config onclick");
        if (isEnableClick()) {
            if (this.f14706a.a()) {
                Log.d(this.TAG, "onClick: two clicks time interval too short, return", new Object[0]);
                return;
            }
            int id2 = view.getId();
            if (id2 == R.id.iv_timer_burst_back) {
                LogU.i(this.TAG, "onClick timer burst back");
                ah();
                throw null;
            }
            if (id2 == R.id.rl_reference_line_back) {
                LogU.i(this.TAG, "onClick reference line back");
                Eg();
                throw null;
            }
            D0 d0A = D0.a();
            if (d0A != null && d0A.isExpanded()) {
                d0A.Sf(true);
                return;
            }
            InterfaceC1108z0 interfaceC1108z0A = InterfaceC1108z0.a();
            if (d0A != null && interfaceC1108z0A.S2()) {
                Log.d(this.TAG, "onClick: mode changing", new Object[0]);
                return;
            }
            if (Z3.a.b()) {
                return;
            }
            if (!this.f14723k) {
                Object tag = this.d.getTag();
                if (tag != null && (tag instanceof Integer) && ((Integer) tag).intValue() == -1) {
                    return;
                }
                Object tag2 = view.getTag();
                Log.d(this.TAG, C0594m2.e(tag2, "top config item:"), new Object[0]);
                if (!(tag2 instanceof r2.g)) {
                    String str = this.TAG;
                    StringBuilder sb2 = new StringBuilder("main menu click exception:");
                    sb2.append(new RuntimeException("invalid tag: " + getResources().getResourceEntryName(view.getId())));
                    Log.e(str, sb2.toString(), new Object[0]);
                    return;
                }
                r2.g gVar = (r2.g) tag2;
                String str2 = this.TAG;
                Locale locale = Locale.ENGLISH;
                LogU.i(str2, String.format(locale, "top config onclick, ConfigItem=0x%x", Integer.valueOf(gVar.f27820c)));
                if (this.f14719i.size() > 0 && this.f14719i.indexOfKey(gVar.f27820c) >= 0) {
                    Log.w(this.TAG, String.format(locale, "top config onclick is disabled, ConfigItem=0x%x", Integer.valueOf(gVar.f27820c)), new Object[0]);
                    return;
                }
                if (C0628t2.f402f.d && (i10 = gVar.f27820c) != 164 && i10 != 166 && i10 != 179) {
                    view.postDelayed(new Be.d(6, this, view), 100L);
                }
                View.OnClickListener onClickListener = gVar.f27824i;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            }
            Object tag3 = view.getTag();
            if (!(tag3 instanceof r2.g)) {
                String str3 = this.TAG;
                StringBuilder sb3 = new StringBuilder("extra menu click exception:");
                sb3.append(new RuntimeException("invalid tag: " + getResources().getResourceEntryName(view.getId())));
                Log.e(str3, sb3.toString(), new Object[0]);
                return;
            }
            int i11 = ((r2.g) tag3).f27820c;
            C0628t2 c0628t2 = C0628t2.f402f;
            if (c0628t2.d) {
                boolean zG = Z.a.i().g("pref_speech_shutter", false);
                if (i11 != 209) {
                    if (i11 == 237) {
                        zX = ((b0.V) Z.a.a().v(b0.V.class)).isSwitchOn(this.mCurrentMode);
                        iG = R.string.ga1;
                    } else if (i11 == 251) {
                        zX = com.android.camera.data.data.v.x(this.mCurrentMode);
                        iG = R.string.fz0;
                    } else if (i11 == 255) {
                        f0.T t10 = (f0.T) Z.a.i().v(f0.Y.class);
                        iG = t10.g();
                        zX = t10.isSwitchOn(this.mCurrentMode);
                    } else if (i11 != 262) {
                        zX = false;
                        z4 = false;
                        iG = -1;
                    } else {
                        z4 = true;
                        iG = R.string.gni;
                        zX = zG;
                    }
                    z4 = true;
                } else {
                    z4 = true;
                    iG = ((C1293d0) Z.a.a().v(C1293d0.class)).d;
                    zX = com.android.camera.data.data.j.X();
                }
                boolean z7 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.N0() || (i11 != 262 && (!zG || !z4))) {
                    view.postDelayed(new J0.b(4, this, view), 500L);
                } else if (iG != -1) {
                    CameraMainViewModel cameraMainViewModel = getCameraMainViewModel();
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(getString(iG));
                    sb4.append(ab.b);
                    sb4.append(getString(zX ? R.string.eqs : R.string.et8));
                    cameraMainViewModel.e(sb4.toString());
                }
            }
            LogU.i(this.TAG, String.format(Locale.ENGLISH, "top config onClickByExtraMenu, ConfigItem=0x%x", Integer.valueOf(i11)));
            if (i11 != 170 || view.getId() != R.id.rl_item_top_config_description) {
                V3.B.impl().ifPresent(new C0612q0(i11, 2));
                return;
            }
            LogU.i(this.TAG, "showExtraTimerBurstMenu");
            if (this.f14711d0 != null && this.f14710c0 != null) {
                if (((s4.e) Z.a.g().v(s4.e.class)).c()) {
                    this.f14710c0.setTextColor(Y.d.f10231c.a(R.color.timer_burst_tv_shot_count_dot_infinity, true));
                    this.f14711d0.setTextColor(Y.d.f10231c.a(R.color.timer_burst_tv_shot_count_dot_infinity, true));
                    this.f14710c0.setVisibility(0);
                    this.f14711d0.setVisibility(0);
                } else {
                    this.f14710c0.setVisibility(8);
                    this.f14711d0.setVisibility(8);
                }
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14729o.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f14709c.getLayoutParams();
            this.f14738y = (getResources().getDimensionPixelSize(R.dimen.dnu) * 2) + (getResources().getDimensionPixelSize(R.dimen.dnk) * 2) + this.f14709c.getPaddingTop() + getResources().getDimensionPixelSize(R.dimen.dnq);
            marginLayoutParams.width = C3290b.b() ? marginLayoutParams2.width : -1;
            marginLayoutParams.height = this.f14738y;
            LinearLayout linearLayout = this.f14729o;
            linearLayout.setPadding(linearLayout.getPaddingLeft(), this.f14709c.getPaddingTop(), this.f14729o.getPaddingRight(), this.f14729o.getPaddingBottom());
            int iD = com.android.camera.data.data.s.d();
            int iC = com.android.camera.data.data.s.c();
            if (this.mCurrentMode == 167) {
                this.f14707a0.setText(getString(R.string.gpy));
            } else {
                this.f14707a0.setText(getString(R.string.gpz));
            }
            this.f14707a0.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, true));
            this.f14708b0.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, true));
            this.f14730p.getDrawable().setTint(Y.d.f10231c.a(R.color.top_config_vector_back, true));
            if (c0628t2.d) {
                this.f14730p.postDelayed(new RunnableC0571i(this, 13), 100L);
            }
            int i12 = iD / 10;
            TimerBurstSeekBar timerBurstSeekBar = this.f14712e0;
            Context context = Global.getContext();
            int i13 = Sb.b.white_alpha_12;
            context.getColor(i13);
            int[] iArr = X.i.b;
            float fO = com.android.camera.data.data.v.o("pref_camera_timer_burst_interval");
            N1 n12 = new N1(this);
            Y.a aVar = Y.a.f10219f;
            int i14 = aVar.m() ? R.style.h4g : R.style.h4f;
            Typeface typefaceB = C2634a.b();
            int iX = com.android.camera.data.data.o.x();
            r rVar = new r();
            InterfaceC3137c seekBarValueListener = (InterfaceC3137c) Z.a.g().v(s4.e.class);
            kotlin.jvm.internal.l.f(seekBarValueListener, "seekBarValueListener");
            timerBurstSeekBar.setSeekBarConfig(new C3136b(iArr, iC, 0, fO, 1, n12, false, i14, typefaceB, iX, true, false, rVar, seekBarValueListener));
            TimerBurstSeekBar timerBurstSeekBar2 = this.f14714f0;
            Global.getContext().getColor(i13);
            int[] iArr2 = X.i.f9982a;
            float fO2 = com.android.camera.data.data.v.o("pref_camera_timer_burst_total_count");
            int i15 = aVar.m() ? R.style.h4g : R.style.h4f;
            Typeface typefaceB2 = C2634a.b();
            int iX2 = com.android.camera.data.data.o.x();
            C1531s c1531s = new C1531s();
            InterfaceC3137c seekBarValueListener2 = (InterfaceC3137c) Z.a.g().v(s4.e.class);
            kotlin.jvm.internal.l.f(seekBarValueListener2, "seekBarValueListener");
            timerBurstSeekBar2.setSeekBarConfig(new C3136b(iArr2, i12, 0, fO2, 10, null, true, i15, typefaceB2, iX2, true, false, c1531s, seekBarValueListener2));
            if (i12 == 214748364) {
                this.f14716g0.setContentDescription(getResources().getString(R.string.gq0) + getResources().getString(R.string.gq2));
            } else {
                this.f14716g0.setContentDescription(getResources().getQuantityString(R.plurals.eol, iD, Integer.valueOf(iD)));
            }
            this.f14718h0.setContentDescription(getResources().getQuantityString(R.plurals.eom, iC, Integer.valueOf(iC)));
            this.f14716g0.getLayoutParams().height = getResources().getDimensionPixelSize(R.dimen.dlu);
            this.f14718h0.getLayoutParams().height = getResources().getDimensionPixelSize(R.dimen.dly);
            this.f14716g0.setPadding(0, getResources().getDimensionPixelSize(R.dimen.dlv), 0, 0);
            this.f14718h0.setPadding(0, getResources().getDimensionPixelSize(R.dimen.dlz), 0, 0);
            this.f14729o.setTag(R.id.menu_land_height, 0);
            this.f14729o.setTag(R.id.menu_vertical_height, Integer.valueOf(this.f14738y));
            this.f14729o.setTag(R.id.menu_square, Boolean.TRUE);
            TextView textView = (TextView) getView().findViewById(R.id.iv_timer_burst_title);
            textView.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, true));
            if (textView.getPaint().measureText(getContext().getString(R.string.gpx)) + 125.0f > ((((C3294f.f28101g - C3290b.v()) - C3290b.u()) - (getResources().getDimension(R.dimen.dm2) * 2.0f)) - (getResources().getDimension(R.dimen.dls) * 2.0f)) * 2.0f) {
                r32 = 0;
                textView.post(new RunnableC1530q(textView, 0));
            } else {
                r32 = 0;
                textView.setMaxLines(2);
                textView.setSingleLine(false);
                textView.setSelected(false);
            }
            ah();
            this.f14723k = true;
            FragmentTopAlert fragmentTopAlert = this.f14717h;
            if (fragmentTopAlert != 0) {
                fragmentTopAlert.changeTopAlertForAccessibility(r32);
            }
            V3.B.impl().ifPresent(new C1527n(r32));
        }
    }

    @Override // V3.e1
    public final void onCloseFocusClick(View view) {
    }

    @Override // V3.e1
    public final void onConfigItemsUpdate() {
    }

    @Override // V3.e1
    public final void onCvClick(View view) {
    }

    @Override // V3.e1
    public final void onEisClick(View view) {
    }

    @Override // V3.e1
    public final void onEisProClick(View view) {
    }

    @Override // V3.e1
    public final void onFlashClick(View view) {
        b0.D d = (b0.D) ((C2784a.C0314a) Z.a.h()).a().v(b0.D.class);
        if (d.y(this.mCurrentMode) || d.isEmpty() || d.getItems().size() < 2) {
            return;
        }
        if (d.getComponentValue(this.mCurrentMode).equals("108")) {
            b4.e(getActivity(), getResources().getString(R.string.f0d), false);
            return;
        }
        ColorImageView colorImageView = (ColorImageView) view;
        if (colorImageView.getTag(R.id.top_image_animating) != null) {
            colorImageView.cancelAnimation();
        }
        G4.a.f("attr_feature_name", "flash_out_button", null, "none");
        if (d.disableUpdate()) {
            int disableReasonString = d.getDisableReasonString();
            if (disableReasonString != 0) {
                b4.c(getActivity(), disableReasonString, false);
            }
            Log.w(this.TAG, "ignore click flash for disable update", new Object[0]);
            return;
        }
        if (d.f()) {
            expandExtraView(d, view, 193, 0);
        } else {
            String componentValue = d.getComponentValue(this.mCurrentMode);
            String str = SessionDescription.SUPPORTED_SDP_VERSION;
            if (componentValue == SessionDescription.SUPPORTED_SDP_VERSION) {
                str = d.getItems().get(1).f12804p;
            }
            d.setComponentValue(this.mCurrentMode, str);
            sf(d, componentValue, str);
        }
        c1 c1VarA = c1.a();
        if (c1VarA != null) {
            c1VarA.alertTopBarOperationTip("flash", 0, d.u(this.mCurrentMode));
        }
    }

    @Override // V3.e1
    public final void onHdrClick(View view) {
        b0.F f10 = (b0.F) Z.a.a().v(b0.F.class);
        if (f10.isEmpty() || f10.getItems().size() < 2) {
            return;
        }
        ColorImageView colorImageView = (ColorImageView) view;
        if (colorImageView.getTag(R.id.top_image_animating) != null) {
            colorImageView.cancelAnimation();
        }
        G4.a.f("attr_feature_name", "hdr_out_button", null, "none");
        if (f10.f()) {
            expandExtraView(f10, view, 194, 0);
            return;
        }
        String componentValue = f10.getComponentValue(this.mCurrentMode);
        String str = componentValue.equals("off") ? f10.getItems().get(1).f12804p : "off";
        f10.setComponentValue(this.mCurrentMode, str);
        sf(f10, componentValue, str);
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (!Z.a.f().O()) {
            return true;
        }
        TopEditorHelperKt.loadTopEditor();
        return true;
    }

    @Override // V3.e1
    public final void onMacroClick(View view) {
    }

    @Override // V3.e1
    public final void onMeterClick(View view) {
    }

    @Override // V3.e1
    public final void onMiLiveVideoQualityClick(View view) {
        d0.g gVar = (d0.g) Z.a.g().v(d0.g.class);
        if (gVar.isEmpty() || gVar.getItems().size() < 2) {
            return;
        }
        ColorImageView colorImageView = (ColorImageView) view;
        if (colorImageView.getTag(R.id.top_image_animating) != null) {
            colorImageView.cancelAnimation();
        }
        G4.a.f("attr_feature_name", "hdr_out_button", null, "none");
        expandExtraView(gVar, view, 194, 0);
    }

    @Override // V3.e1
    public final void onRatioClick(View view) {
    }

    @Override // V3.e1
    public final void onRawClick(View view) {
    }

    @Override // V3.e1
    public final void onSlowMotionVideoFpsClick(View view) {
    }

    @Override // V3.e1
    public final void onSlowMotionVideoQualityClick(View view) {
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        ValueAnimator valueAnimator = this.f14704Y;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f14704Y = null;
        }
        super.onStop();
        ie();
    }

    @Override // V3.e1
    public final void onTimerClick(View view) {
        l0 l0Var = (l0) Z.a.i().v(l0.class);
        if (!l0Var.f21898a) {
            V3.B.impl().ifPresent(new V1.x(14));
            updateConfigItem(226);
            c1.impl().ifPresent(new Wc.a(10));
        } else {
            String strG = l0Var.g(this.mCurrentMode);
            if (strG.equals(l0Var.getComponentValue(this.mCurrentMode))) {
                return;
            }
            l0Var.setComponentValue(this.mCurrentMode, strG);
            V3.B.impl().ifPresent(new L1(strG, 3));
            updateConfigItem(226);
        }
    }

    @Override // V3.e1
    public final void onUltraPixelClick(View view) {
    }

    @Override // V3.e1
    public final void onVideoFpsClick(View view) {
        ((C1297f0) Z.a.a().v(C1297f0.class)).f11284f.setComponentValue(this.mCurrentMode, "60");
        updateConfigItem(208);
    }

    @Override // V3.e1
    public final void onVideoQualityClick(View view) {
        ((C1297f0) Z.a.a().v(C1297f0.class)).e.setComponentValue(this.mCurrentMode, "3840");
        updateConfigItem(208);
    }

    @Override // V3.e1
    @JacocoIgnore(ignore = false, key = "isSupportedCclock", type = 2)
    public final void onclickCclock(View view) {
        V3.B.impl().ifPresent(new Vc.a(11));
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        boolean z4;
        SparseBooleanArray sparseBooleanArray;
        TopExpendView topExpendView;
        N n5 = this.e;
        if (n5 != null && (topExpendView = n5.e) != null && topExpendView.e) {
            topExpendView.f14875h.end();
        }
        boolean z7 = i11 == 4;
        if (i10 != this.mCurrentMode) {
            boolean z10 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.k4()) {
                this.f14728n = true;
            }
        }
        super.provideAnimateElement(i10, list, i11);
        getIsInModeChanging();
        onBackEvent((i11 == 64 || i11 == 16) ? 7 : 4);
        v0 v0Var = ((u0) Z.a.i().v(u0.class)).b;
        Td(v0Var, list, i10, i11);
        boolean z11 = this.f14722j0 || list != null;
        this.f14722j0 = false;
        int i12 = v0Var.d().top;
        int currentTopVerticalOffset = this.f14736w.getCurrentTopVerticalOffset();
        boolean z12 = C3290b.b() && this.f14723k;
        int i13 = v0Var.d().top;
        int currentTopVerticalOffset2 = this.f14736w.getCurrentTopVerticalOffset();
        if (i13 == currentTopVerticalOffset2) {
            z12 = false;
        }
        if (i13 < currentTopVerticalOffset2 && z11) {
            z12 = false;
        }
        if (z12) {
            int i14 = i12 - currentTopVerticalOffset;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14736w.getLayoutParams();
            if (i12 > currentTopVerticalOffset) {
                marginLayoutParams.height += i14;
            }
            ((ViewGroup.MarginLayoutParams) this.f14735u.getLayoutParams()).height += i14;
            this.f14736w.getCurrentHeight();
            this.f14709c.getPaddingTop();
            throw null;
        }
        if (z7 && (sparseBooleanArray = this.f14719i) != null && sparseBooleanArray.size() != 0) {
            int size = this.f14719i.size();
            for (int i15 = 0; i15 < size; i15++) {
                ImageView imageViewRf = rf(this.f14719i.keyAt(i15));
                if (imageViewRf != null) {
                    O.a.d(imageViewRf);
                }
            }
            this.f14719i.clear();
        }
        FragmentTopAlert fragmentTopAlertMf = mf();
        if (fragmentTopAlertMf != null) {
            fragmentTopAlertMf.provideAnimateElement(i10, list, i11);
        }
        if (this.d.getVisibility() != 0 && !((s4.e) Z.a.g().v(s4.e.class)).b() && z7) {
            animateViews(1, false, this.d);
        }
        l1 l1VarA = l1.a();
        if (this.f14720i0 && l1VarA != null && (l1VarA.w3() || l1VarA.li())) {
            animateViews(-1, false, this.d);
        }
        Optional<c1.l> optionalB = getCameraMainViewModel().b();
        if (optionalB.isPresent()) {
            ArrayList arrayListA = optionalB.get().a();
            ArrayList arrayList = new ArrayList(13);
            if (arrayListA != null && !arrayListA.isEmpty()) {
                g.a invalidItemBuilder = TopConfigItemUtil.INSTANCE.getInvalidItemBuilder();
                r2.g gVarI = B2.i(invalidItemBuilder, invalidItemBuilder);
                for (int i16 = 0; i16 < 13; i16++) {
                    arrayList.add(gVarI);
                }
                boolean z13 = arrayListA.size() <= 2;
                int size2 = arrayListA.size();
                int[] iArr = a1.f11253a[size2 - 1];
                for (int i17 = 0; i17 < size2; i17++) {
                    r2.g gVar = (r2.g) arrayListA.get(i17);
                    gVar.b = i17;
                    arrayList.set((z13 && gVar.f27819a == 17) ? 6 : iArr[i17], gVar);
                }
            }
            this.f14715g = arrayList;
            for (int i18 = 0; i18 < this.f14715g.size(); i18++) {
                ImageView imageView = (ImageView) this.f14713f.get(i18);
                imageView.setEnabled(true);
                r2.g gVar2 = (r2.g) this.f14715g.get(i18);
                r2.g gVar3 = (r2.g) imageView.getTag();
                if (gVar2.f27820c == 176) {
                    z4 = false;
                } else {
                    Cf(gVar2, imageView, i10, list != null);
                    z4 = true;
                }
                int i19 = gVar2.f27820c;
                if (gVar3 == null || gVar3.f27820c != i19) {
                    imageView.setTag(gVar2);
                    if (!z4 || this.f14719i.indexOfKey(i19) < 0 || !this.f14719i.get(i19)) {
                        S0.impl().ifPresent(new A.E0(this, 11));
                        if (list == null) {
                            if (z4) {
                                O.a.d(imageView);
                            } else {
                                O.b.e(imageView);
                            }
                        } else if (z4) {
                            O.a aVar = new O.a(imageView);
                            if (this.mCurrentMode == 167 && 193 == i19) {
                                aVar.f5912h = ((b0.D) Z.a.a().v(b0.D.class)).y(i10) ? 0.4f : 1.0f;
                            }
                            aVar.b = 150;
                            aVar.f5916c = 150;
                            list.add(Completable.create(aVar));
                        } else {
                            O.b bVar = new O.b(imageView);
                            bVar.f5916c = 150;
                            list.add(Completable.create(bVar));
                        }
                    }
                } else {
                    imageView.setTag(gVar2);
                }
            }
            if (this.mCurrentMode == 224) {
                animateViews(C3294f.t() ? -1 : 1, false, this.d);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b3  */
    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void provideRotateItem(List<View> list, int i10) {
        View view;
        FragmentTopAlert fragmentTopAlertMf;
        super.provideRotateItem(list, i10);
        if (!this.f14727m) {
            if (!this.f14725l || (view = this.f14729o) == null) {
                if (this.f14723k) {
                    view = this.f14709c;
                }
            }
            if (com.android.camera.module.L.f15593a != 166) {
                this.f14713f.forEach(new A3.B(list, 13));
            } else if (isBothLandscapeMode()) {
                this.f14713f.forEach(new O0(i10, list, 3));
            } else if (!isLeftLandscapeMode()) {
                list.addAll(this.f14713f);
            }
            list.add(this.f14705Z);
            fragmentTopAlertMf = mf();
            if (fragmentTopAlertMf != null) {
                fragmentTopAlertMf.provideRotateItem(list, i10);
            }
            if (this.f14734t != null || isLeftLandscapeMode()) {
            }
            TopExpendView topExpendView = this.f14734t;
            for (int i11 = 0; i11 < topExpendView.getChildCount(); i11++) {
                list.add(topExpendView.getChildAt(i11));
            }
            topExpendView.f14874g = i10;
            return;
        }
        view = this.f14731q;
        Gd(We(view), false, true);
        Boolean bool = (Boolean) view.getTag(R.id.menu_square);
        if (bool == null || !bool.booleanValue()) {
            ViewCompat.setAlpha(view, 0.0f);
            ViewCompat.animate(view).setInterpolator(new Ui.g()).alpha(1.0f).setDuration(200L).start();
        } else {
            ViewCompat.setScaleX(view, 1.0f);
            ViewCompat.setScaleY(view, 1.0f);
            ViewCompat.animate(view).setInterpolator(new Ui.g()).scaleY(1.0f).scaleX(1.0f).setDuration(400L).start();
        }
        if (com.android.camera.module.L.f15593a != 166) {
        }
        list.add(this.f14705Z);
        fragmentTopAlertMf = mf();
        if (fragmentTopAlertMf != null) {
        }
        if (this.f14734t != null) {
        }
    }

    @Override // V3.e1
    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    public final void recheckFlashFrontAdjust(String str) {
        ImageView imageViewRf = rf(193);
        int iIndexOf = imageViewRf == null ? -1 : this.f14715g.indexOf((r2.g) imageViewRf.getTag());
        if (str != "107") {
            c1.impl().ifPresent(new a2.e(11));
        } else {
            boolean z4 = iIndexOf <= 6;
            if (!this.f14734t.isShown()) {
                return;
            } else {
                c1.impl().ifPresent(new C0725s0(z4, 2));
            }
        }
        if (C0998h.T1()) {
            InterfaceC1086o.impl().ifPresent(new com.android.camera.features.mode.capture.h(str, 1));
        }
    }

    @Override // V3.e1
    public final void refreshExtraMenu() {
        RecyclerView recyclerView;
        if (!this.f14723k || (recyclerView = this.f14709c) == null || recyclerView.getAdapter() == null) {
            return;
        }
        this.f14709c.getAdapter().notifyDataSetChanged();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        registerBackStack(this);
    }

    @Override // V3.e1
    public final void removeExtraMenu(int i10) {
        onBackEvent(4);
    }

    @Override // V3.e1
    public final boolean reverseExpandTopBar(boolean z4) {
        TopExpendView topExpendView;
        int startViewLeft;
        int width;
        r2.g gVar;
        N n5 = this.e;
        if (n5 == null || (((topExpendView = n5.e) != null && topExpendView.e) || ((topExpendView != null && topExpendView.f14873f) || !n5.f14855f))) {
            return false;
        }
        if (topExpendView != null) {
            C1439d.f().p();
        }
        n5.f14855f = false;
        if (n5.f14854c != null) {
            r2.g gVar2 = (r2.g) n5.d.getTag();
            int i10 = gVar2 == null ? 0 : gVar2.b;
            int i11 = n5.f14856g;
            if (i10 <= 0 || i10 > n5.f14854c.size()) {
                startViewLeft = 0;
            } else {
                View view = (View) n5.f14854c.get(i10 - 1);
                startViewLeft = ((n5.e.getStartViewLeft() - i11) - view.getWidth()) - view.getLeft();
            }
            if (i10 < n5.f14854c.size() - 1) {
                View view2 = (View) n5.f14854c.get(i10 + 1);
                width = (view2.getWidth() + (n5.e.getEndViewRight() + i11)) - view2.getRight();
            } else {
                width = 0;
            }
            int i12 = 0;
            for (View view3 : n5.f14854c) {
                if (z4) {
                    r2.g gVar3 = (r2.g) view3.getTag();
                    int i13 = gVar3.b;
                    if (gVar2.f27820c != gVar3.f27820c) {
                        if (i10 > i13) {
                            i12 = startViewLeft;
                        } else if (i10 < i13) {
                            i12 = width;
                        }
                        view3.animate().cancel();
                        view3.clearAnimation();
                        view3.setVisibility(0);
                        long j10 = C2797b.f22998n * 200;
                        gVar = gVar2;
                        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view3, PropertyValuesHolder.ofFloat("alpha", 0.0f, gVar3.d ? 1.0f : 0.4f), PropertyValuesHolder.ofFloat("translationX", i12, 0.0f));
                        objectAnimatorOfPropertyValuesHolder.setDuration(j10);
                        objectAnimatorOfPropertyValuesHolder.setInterpolator(n5.b);
                        objectAnimatorOfPropertyValuesHolder.addListener(new M());
                        objectAnimatorOfPropertyValuesHolder.start();
                    }
                } else {
                    gVar = gVar2;
                    O.a.d(view3);
                }
                gVar2 = gVar;
            }
        }
        TopExpendView topExpendView2 = n5.e;
        RunnableC0650y runnableC0650y = new RunnableC0650y(n5, 16);
        if (!z4) {
            topExpendView2.getClass();
            runnableC0650y.run();
            topExpendView2.setOnClickListener(null);
        }
        for (int i14 = 0; i14 < topExpendView2.getChildCount(); i14++) {
            View childAt = topExpendView2.getChildAt(i14);
            if (((LabelItemView) childAt).d) {
                if (z4 && topExpendView2.f14871a.getSelectPosition() == i14) {
                    runnableC0650y.run();
                }
                childAt.setVisibility(4);
            } else if (!z4) {
                childAt.setVisibility(4);
            } else if (topExpendView2.f14871a.getSelectPosition() == i14) {
                topExpendView2.a(childAt, i14, runnableC0650y);
            } else {
                topExpendView2.a(childAt, i14, null);
            }
        }
        return true;
    }

    public final ImageView rf(int i10) {
        for (ImageView imageView : this.f14713f) {
            r2.g gVar = (r2.g) imageView.getTag();
            if (gVar != null && gVar.f27820c == i10) {
                return imageView;
            }
        }
        return null;
    }

    @Override // com.android.camera.ui.SlideSwitchButton.b
    public final boolean s() {
        isEnableClick();
        return false;
    }

    @Override // V3.e1
    public final void setAiSceneImageLevel(int i10) {
        this.f14733s = i10;
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(R.array.cm);
        Drawable drawable = (i10 < 0 || i10 >= typedArrayObtainTypedArray.length()) ? null : typedArrayObtainTypedArray.getDrawable(i10);
        typedArrayObtainTypedArray.recycle();
        TypedArray typedArrayObtainTypedArray2 = getResources().obtainTypedArray(R.array.cn);
        Drawable drawable2 = (i10 < 0 || i10 >= typedArrayObtainTypedArray2.length()) ? null : typedArrayObtainTypedArray2.getDrawable(i10);
        typedArrayObtainTypedArray2.recycle();
        if (drawable == null || drawable2 == null) {
            Drawable drawable3 = getResources().getDrawable(R.drawable.ic_new_ai_scene_off_mm);
            drawable2 = getResources().getDrawable(R.drawable.ic_new_ai_scene_off_mm);
            drawable = drawable3;
        }
        ImageView imageViewRf = rf(201);
        if (drawable == null || imageViewRf == null || drawable2 == null) {
            return;
        }
        imageViewRf.setImageDrawable(drawable);
        imageViewRf.setBackground(Y.a.f10219f.b ? null : drawable2);
        imageViewRf.setContentDescription(getString(com.android.camera.data.data.h.g(this.mCurrentMode) ? R.string.eq3 : R.string.eq2));
        if (C0628t2.f402f.d) {
            String[] stringArray = imageViewRf.getContext().getResources().getStringArray(R.array.cp);
            if (!isAdded() || i10 <= 0 || i10 >= stringArray.length) {
                return;
            }
            imageViewRf.announceForAccessibility(getString(R.string.eq1) + stringArray[i10]);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void setClickEnable(boolean z4) {
        super.setClickEnable(z4);
        FragmentTopAlert fragmentTopAlertMf = mf();
        if (fragmentTopAlertMf != null) {
            fragmentTopAlertMf.setClickEnable(z4);
        }
    }

    @Override // V3.e1
    public final void setConfigMenuResetWhenRestartmode() {
        this.d.setTag(-1);
    }

    @Override // V3.e1
    public final void setMenuIndicatorState(int i10) {
    }

    @Override // V3.e1
    public final void setMenuIndicatorVisibility(int i10) {
    }

    @Override // V3.e1
    public final void setTipsState(String str, boolean z4) {
        this.f14726l0.put(str, Boolean.valueOf(z4));
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x020c A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void sf(com.android.camera.data.data.c cVar, final String str, final String str2) {
        boolean z4;
        final boolean zR;
        ImageView imageViewRf;
        if (isEnableClick()) {
            W0 w0A = Z.a.a();
            FragmentTopAlert fragmentTopAlertMf = mf();
            if (fragmentTopAlertMf != null) {
                fragmentTopAlertMf.showRecordingTime();
            }
            if (str != null && str2 != null && str.equals(str2)) {
                if (str2 != "107" || C0998h.T1()) {
                    reverseExpandTopBar(true);
                    return;
                } else if (fragmentTopAlertMf != null && fragmentTopAlertMf.isSoftlightCapsuleShown()) {
                    return;
                }
            }
            if (Z3.a.b()) {
                return;
            }
            boolean z7 = false;
            switch (cVar.getDisplayTitleString()) {
                case R.string.fep /* 2132018525 */:
                    G4.a.d(cVar.getKey(this.mCurrentMode), "attr_color_type", str2.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? "vivid" : "classic");
                    updateConfigItem(190);
                    ImageView imageViewRf2 = rf(190);
                    if (C0628t2.f402f.d && imageViewRf2 != null) {
                        imageViewRf2.postDelayed(new RunnableC0615q3(5, this, imageViewRf2), 400L);
                    }
                    break;
                case R.string.g67 /* 2132020101 */:
                    G4.a.d(cVar.getKey(this.mCurrentMode), "auto_exposure", str2);
                    updateConfigItem(214);
                    V3.B.impl().ifPresent(new C0732u1(str2, 2));
                    ImageView imageViewRf3 = rf(214);
                    if (C0628t2.f402f.d && imageViewRf3 != null) {
                        imageViewRf3.postDelayed(new RunnableC0633u2(5, this, imageViewRf3), 400L);
                    }
                    break;
                case R.string.g6y /* 2132020170 */:
                    ((C2291D) Z.a.i().v(C2291D.class)).f21751a = str;
                    updateConfigItem(165);
                    ImageView imageViewRf4 = rf(165);
                    if (C0628t2.f402f.d && imageViewRf4 != null) {
                        imageViewRf4.postDelayed(new G2.d(2, this, imageViewRf4), 400L);
                    }
                    break;
                case R.string.g94 /* 2132020259 */:
                    if (cVar.getDisplayTitleString() == R.string.g94) {
                        if (!str.equals(str2)) {
                            Y.a aVar = Y.a.f10219f;
                            int i10 = this.mCurrentMode;
                            aVar.getClass();
                            Y.a.n(i10, false, false, false, false);
                        }
                        if (str2 != "107") {
                            InterfaceC2673a.impl().ifPresent(new a2.i(6));
                        } else if (!C0998h.T1()) {
                            TopExpendView topExpendView = this.f14734t;
                            TopExpandAdapter topExpandAdapter = topExpendView.f14871a;
                            if (topExpandAdapter != null) {
                                LabelItemView labelItemView = (LabelItemView) topExpendView.getChildAt(topExpandAdapter.f14869h);
                                labelItemView.setColorAndRefresh(Y.d.f10231c.a(R.color.top_config_color_mm, true));
                                labelItemView.setColorFilter(Y.a.c(R.color.top_config_color_mm, true));
                                LabelItemView labelItemView2 = (LabelItemView) topExpendView.getChildAt(topExpendView.f14871a.getSelectPosition());
                                labelItemView2.setColorAndRefresh(com.android.camera.data.data.o.x());
                                labelItemView2.setColorFilter(Y.a.c(com.android.camera.data.data.o.x(), true));
                            }
                            z4 = true;
                            G4.a.f("attr_flash_mode", C1426a.e(str2), null, "top_bar");
                            updateConfigItem(193);
                            zR = ((b0.F) w0A.v(b0.F.class)).r(this.mCurrentMode, str, str2);
                            if (zR) {
                            }
                            Log.d(this.TAG, "flash change", new Object[0]);
                            V3.B.impl().ifPresent(new Consumer() { // from class: com.android.camera.fragment.top.l
                                @Override // java.util.function.Consumer
                                public final void accept(Object obj) {
                                    ((V3.B) obj).Nh(str, str2, zR);
                                }
                            });
                            imageViewRf = rf(193);
                            if (C0628t2.f402f.d) {
                                imageViewRf.postDelayed(new C3.r(5, this, imageViewRf), 400L);
                            }
                            c1.impl().ifPresent(new C0690h1(this, 10));
                            z7 = z4;
                        } else if (this.mCurrentMode == 224) {
                            InterfaceC2673a.impl().ifPresent(new V1.p(10));
                        }
                        z4 = false;
                        G4.a.f("attr_flash_mode", C1426a.e(str2), null, "top_bar");
                        updateConfigItem(193);
                        zR = ((b0.F) w0A.v(b0.F.class)).r(this.mCurrentMode, str, str2);
                        if (zR) {
                        }
                        Log.d(this.TAG, "flash change", new Object[0]);
                        V3.B.impl().ifPresent(new Consumer() { // from class: com.android.camera.fragment.top.l
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                ((V3.B) obj).Nh(str, str2, zR);
                            }
                        });
                        imageViewRf = rf(193);
                        if (C0628t2.f402f.d) {
                        }
                        c1.impl().ifPresent(new C0690h1(this, 10));
                        z7 = z4;
                    } else {
                        z4 = false;
                        G4.a.f("attr_flash_mode", C1426a.e(str2), null, "top_bar");
                        updateConfigItem(193);
                        zR = ((b0.F) w0A.v(b0.F.class)).r(this.mCurrentMode, str, str2);
                        if (zR) {
                            updateConfigItem(194);
                        }
                        Log.d(this.TAG, "flash change", new Object[0]);
                        V3.B.impl().ifPresent(new Consumer() { // from class: com.android.camera.fragment.top.l
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                ((V3.B) obj).Nh(str, str2, zR);
                            }
                        });
                        imageViewRf = rf(193);
                        if (C0628t2.f402f.d && imageViewRf != null) {
                            imageViewRf.postDelayed(new C3.r(5, this, imageViewRf), 400L);
                        }
                        c1.impl().ifPresent(new C0690h1(this, 10));
                        z7 = z4;
                    }
                    break;
                case R.string.g9j /* 2132020290 */:
                    G4.a.f("attr_hdr", str2, null, "top_bar");
                    updateConfigItem(194);
                    V3.B.impl().ifPresent(new V1.p(9));
                    if (((b0.D) w0A.v(b0.D.class)).C(this.mCurrentMode, str2)) {
                        updateConfigItem(193);
                    }
                    V3.B.impl().ifPresent(new C0746z0(str2, 1));
                    final ImageView imageViewRf5 = rf(194);
                    if (C0628t2.f402f.d && imageViewRf5 != null) {
                        final int i11 = 0;
                        imageViewRf5.postDelayed(new Runnable(this) { // from class: com.android.camera.fragment.top.m
                            public final /* synthetic */ FragmentTopConfig b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i11) {
                                    case 0:
                                        if (this.b.isAdded()) {
                                            imageViewRf5.sendAccessibilityEvent(128);
                                        }
                                        break;
                                    default:
                                        if (this.b.isAdded()) {
                                            imageViewRf5.sendAccessibilityEvent(128);
                                        }
                                        break;
                                }
                            }
                        }, 400L);
                    }
                    Log.d(this.TAG, "hdr change", new Object[0]);
                    break;
                case R.string.ga4 /* 2132020394 */:
                    updateConfigItem(237);
                    V3.B.impl().ifPresent(new C0746z0(str, str2));
                    final ImageView imageViewRf6 = rf(237);
                    if (C0628t2.f402f.d && imageViewRf6 != null) {
                        final int i12 = 1;
                        imageViewRf6.postDelayed(new Runnable(this) { // from class: com.android.camera.fragment.top.m
                            public final /* synthetic */ FragmentTopConfig b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i12) {
                                    case 0:
                                        if (this.b.isAdded()) {
                                            imageViewRf6.sendAccessibilityEvent(128);
                                        }
                                        break;
                                    default:
                                        if (this.b.isAdded()) {
                                            imageViewRf6.sendAccessibilityEvent(128);
                                        }
                                        break;
                                }
                            }
                        }, 400L);
                    }
                    break;
                case R.string.gea /* 2132020730 */:
                    cVar.setComponentValue(this.mCurrentMode, str2);
                    updateConfigItem(198);
                    InterfaceC1083m0 interfaceC1083m0 = (InterfaceC1083m0) g.a.f8386a.c(InterfaceC1083m0.class);
                    if (interfaceC1083m0 != null) {
                        interfaceC1083m0.setMaxDuration(Integer.parseInt(str2));
                    }
                    V3.B.impl().ifPresent(new V1.v(15));
                    ImageView imageViewRf7 = rf(198);
                    if (C0628t2.f402f.d && imageViewRf7 != null) {
                        imageViewRf7.postDelayed(new RunnableC0578j1(5, this, imageViewRf7), 400L);
                    }
                    break;
                case R.string.ghb /* 2132020924 */:
                    String componentValue = ((d0.g) Z.a.g().v(d0.g.class)).getComponentValue(this.mCurrentMode);
                    V3.B bA = V3.B.a();
                    if (bA != null) {
                        bA.B1(187, componentValue);
                    }
                    break;
            }
            if (z7) {
                return;
            }
            reverseExpandTopBar(true);
        }
    }

    @Override // V3.e1
    public final void showTips(V3.B b4, boolean z4) {
        FragmentTopAlert fragmentTopAlertMf;
        if (getTipsState("ultra_pixel")) {
            setTipsState("ultra_pixel", false);
            c1.impl().ifPresent(new A3.B((C1293d0) Z.a.a().v(C1293d0.class), 14));
        }
        b4.q5();
        if (getTipsState("video_beautify")) {
            setTipsState("video_beautify", false);
            b4.a7();
        }
        if (getTipsState("ai_watermark")) {
            setTipsState("ai_watermark", false);
            b4.D5(true);
        }
        if (getTipsState("hdr")) {
            setTipsState("hdr", false);
            b4.I8();
        }
        if (getTipsState("super_eis")) {
            setTipsState("super_eis", false);
            b4.n8();
        }
        if (getTipsState("super_eis_pro")) {
            setTipsState("super_eis_pro", false);
            b4.Qg();
        }
        if (getTipsState("cvtype")) {
            setTipsState("cvtype", false);
            b4.R2();
        }
        if (getTipsState("live_shot")) {
            setTipsState("live_shot", false);
            b4.t2();
        }
        if (!this.f14723k) {
            b4.r6();
        }
        if (getTipsState("ultra_wide_bokeh")) {
            setTipsState("ultra_wide_bokeh", false);
            b4.b1();
        }
        if (getTipsState("portrait_repair")) {
            setTipsState("portrait_repair", false);
            b4.S7();
        }
        if (getTipsState("ai_audio")) {
            setTipsState("ai_audio", false);
            b4.K7();
        }
        if (getTipsState("close_focus")) {
            setTipsState("close_focus", false);
        }
        if (getTipsState("live_duration")) {
            setTipsState("live_duration", false);
            b4.K7();
        }
        if (this.f14728n && Z.a.f().K() && !C3294f.f28108n) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.k4()) {
                this.f14728n = false;
                b4.Pb();
            }
        }
        int i10 = this.mCurrentMode;
        boolean z10 = (i10 == 162 || i10 == 169) && Z3.a.h();
        if (!this.f14723k && !z10) {
            setTipsState("macro", false);
            b4.S1();
        }
        if (!this.f14723k) {
            setTipsState("timer_burst", false);
            b4.W6();
        }
        if (!this.f14723k) {
            b4.qb();
        }
        if (!this.f14723k) {
            b4.K7();
        }
        if (!this.f14723k) {
            b4.Ad();
        }
        l1 l1VarA = l1.a();
        if (this.f14720i0 && l1VarA != null) {
            if (l1VarA.li()) {
                b4.ce();
            }
            if (!this.f14723k && (fragmentTopAlertMf = mf()) != null) {
                fragmentTopAlertMf.hideRecordingTime();
            }
        }
        if (!this.f14723k) {
            b4.X8();
        }
        if (!this.f14723k && !((Boolean) R0.impl().map(new C0586l(11)).orElse(Boolean.FALSE)).booleanValue()) {
            b4.q3();
        }
        FragmentTopAlert fragmentTopAlertMf2 = mf();
        s4.e eVar = (s4.e) Z.a.g().v(s4.e.class);
        if (!this.f14723k && (((com.android.camera.data.data.h.I0(this.mCurrentMode) && !com.android.camera.data.data.v.K()) || (com.android.camera.data.data.h.I0(this.mCurrentMode) && !eVar.b())) && fragmentTopAlertMf2 != null && !Z.a.i().f21957x)) {
            fragmentTopAlertMf2.alertHistogram(0);
        }
        if (!this.f14723k && com.android.camera.data.data.h.J0(this.mCurrentMode) && !com.android.camera.data.data.v.K() && fragmentTopAlertMf2 != null) {
            fragmentTopAlertMf2.alertAudioMap(0);
            fragmentTopAlertMf2.getVolumeControlPanel().a(com.android.camera.data.data.j.l(this.mCurrentMode));
            fragmentTopAlertMf2.setAudioMapVisibility(0);
        }
        if (this.f14723k) {
            return;
        }
        b4.k8(false);
    }

    @Override // V3.e1
    public final void showTopBar(boolean z4, @Nullable int... iArr) {
        if (isAdded()) {
            animateViews(1, z4, this.d);
            V3.K k10 = (V3.K) g.a.f8386a.c(V3.K.class);
            if (k10 != null) {
                k10.showExtraTopConfig();
            }
        }
    }

    @Override // V3.e1
    @JacocoForceIgnore
    public final void startLiveShotAnimation() {
        ImageView imageViewRf = rf(206);
        if (imageViewRf != null) {
            Drawable drawable = imageViewRf.getDrawable();
            if (drawable instanceof LayerDrawable) {
                RotateDrawable rotateDrawable = (RotateDrawable) ((LayerDrawable) drawable).getDrawable(0);
                ObjectAnimator objectAnimator = this.f14721j;
                if (objectAnimator == null || objectAnimator.getTarget() != rotateDrawable) {
                    ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(rotateDrawable, com.xiaomi.onetrack.b.a.d, 0, 10000);
                    this.f14721j = objectAnimatorOfInt;
                    objectAnimatorOfInt.setDuration(1000L);
                    this.f14721j.setInterpolator(new Ui.f());
                }
                if (this.f14721j.isRunning()) {
                    this.f14721j.cancel();
                }
                this.f14721j.start();
            }
        }
    }

    public final void ud(int i10, String str, boolean z4) {
        FragmentTopAlert fragmentTopAlertMf = mf();
        if (fragmentTopAlertMf == null || !fragmentTopAlertMf.isShow() || this.f14723k) {
            return;
        }
        fragmentTopAlertMf.alertFlash(i10, str);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        unRegisterBackStack(this);
    }

    @Override // V3.e1
    public final void updateConfigItem(int... iArr) {
        for (int i10 : iArr) {
            ImageView imageViewRf = rf(i10);
            if (imageViewRf != null) {
                Cf((r2.g) imageViewRf.getTag(), imageViewRf, this.mCurrentMode, false);
            }
        }
        V3.K k10 = (V3.K) g.a.f8386a.c(V3.K.class);
        if (k10 != null) {
            k10.updateExtraConfigItem(iArr);
        }
    }

    @Override // V3.e1
    public final void updateVideoFlash() {
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams.width = C3290b.F(getContext());
        layoutParams.height = C3290b.E();
        layoutParams.topMargin = C3290b.H();
        this.d.setLayoutParams(layoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14735u.getLayoutParams();
        marginLayoutParams.height = layoutParams.topMargin + layoutParams.height;
        this.f14735u.setLayoutParams(marginLayoutParams);
        this.f14737x = marginLayoutParams.height;
        int iB = C3290b.n().b.B();
        this.f14702V = iB;
        this.f14736w.e(C3294f.f28101g, iB);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f14736w.getLayoutParams();
        boolean z4 = C3593b.f29847h;
        marginLayoutParams2.height = C3593b.C0436b.f29857a.K() ? (int) (((double) this.f14702V) * 1.2d) : this.f14702V;
        if (C3290b.b()) {
            ShapeBackGroundView shapeBackGroundView = this.f14736w;
            int iA = C3290b.n().b.A();
            shapeBackGroundView.f16583s = true;
            shapeBackGroundView.f16585u = iA;
        }
    }
}
