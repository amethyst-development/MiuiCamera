package com.android.camera.fragment.top;

import A.A1;
import A.B2;
import A.C0542c0;
import A.C0558f1;
import A.C0612q0;
import A.C0628t2;
import A.C0635v;
import A.C0644w3;
import A.C0655z;
import A.H1;
import A.J0;
import A.N2;
import A.O1;
import A.P1;
import A.RunnableC0615q3;
import A.RunnableC0640w;
import A.RunnableC0648x2;
import A.b4;
import A3.B0;
import A3.C0665b0;
import A3.C0716p;
import A3.C0722r0;
import A3.C0725s0;
import A3.C0736w;
import A3.C0745z;
import A3.V1;
import H2.g;
import S3.g;
import V3.D0;
import V3.InterfaceC1065d0;
import V3.InterfaceC1083m0;
import V3.InterfaceC1086o;
import V3.InterfaceC1097u;
import V3.InterfaceC1108z0;
import V3.N0;
import V3.a1;
import V3.c1;
import V3.e1;
import V3.f1;
import V3.h1;
import V3.i1;
import V3.j1;
import V9.a;
import aa.C1170a;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import b0.C1283A;
import b0.C1293d0;
import b0.C1307k0;
import b0.C1327v;
import b0.W0;
import b3.C1343c;
import b3.C1344d;
import b3.C1345e;
import c5.C1426a;
import cc.C1439d;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.top.X;
import com.android.camera.fragment.watermark.wmSettingV1.WatermarkTopAdapter;
import com.android.camera.fragment.watermark.wmSettingV1.WatermarkTopSimpleAdapter;
import com.android.camera.imagecrop.ImageCropActivity;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.shutterstyle.CustomShutterAdapter;
import com.android.camera.ui.BlurBackgroundView;
import com.android.camera.ui.ShapeBackGroundView;
import com.android.camera.ui.SlideSwitchButton;
import com.android.camera.ui.g0;
import com.android.camera.ui.seekbar.TimerBurstSeekBar;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.MenuExpandAdapterMM;
import com.android.camera2.compat.theme.custom.mm.top.MenuExpendAnimationComponentMM;
import com.android.camera2.compat.theme.custom.mm.top.MenuExpendViewMM;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.android.camera2.compat.theme.custom.mm.top.editor.TopEditorHelperKt;
import com.faceunity.core.camera.FUCameraConstants;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.base.viewmodels.CameraMainViewModel;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.util.ab;
import defpackage.C0471;
import defpackage.C0491;
import f0.C2291D;
import f0.C2295H;
import f0.C2297J;
import f0.C2308j;
import f0.u0;
import f3.C2329b;
import g6.C2634a;
import io.reactivex.Completable;
import j0.C2784a;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import ma.C2972a;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.property.ViewProperty;
import miuix.appcompat.app.AlertDialog;
import n9.C3009B;
import n9.C3012E;
import o3.k;
import p5.C3136b;
import p5.InterfaceC3137c;
import r2.C3215e;
import r2.g;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentTopMenu extends BaseFragment implements View.OnClickListener, View.OnLongClickListener, j1, V3.Y, SlideSwitchButton.b, MenuExpandAdapterMM.ExpandListener, View.OnTouchListener {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f14743A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public int f14744B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public int f14745C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public int f14746D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public int f14747E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f14748F0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public TextView f14750H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public TextView f14751I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public TextView f14752J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public TextView f14753K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public TimerBurstSeekBar f14754L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public TimerBurstSeekBar f14755M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public View f14756N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public View f14757O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public GestureDetector f14758P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public boolean f14759Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public MenuItemDecoration f14760R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public boolean f14761S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public MenuGridSnapHelper f14762T0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f14764V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public int f14765V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public int f14767W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public X.h f14768X0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public MenuExpendViewMM f14769Y;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public View f14770Y0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public FrameLayout f14771Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f14773a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ViewGroup f14774a0;
    public boolean b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public BlurBackgroundView f14776b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RecyclerView f14777c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ShapeBackGroundView f14778c0;
    public RecyclerView d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public ExtraAdapter f14779d0;
    public MenuExpendAnimationComponentMM e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ExtraAdapter f14780e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<r2.g> f14781f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ExtraAdapter f14782f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14783g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public ExtraAdapter f14784g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public X f14785h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public ValueAnimator f14786h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14787i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public LinearLayout f14788i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f14789j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public ImageView f14790j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f14791k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public TextView f14792k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f14793l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Y f14794l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LinearLayout f14795m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f14796m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ImageView f14797n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f14798n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public LinearLayout f14799o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f14800o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ImageView f14801p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f14802p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public RecyclerView f14803q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public RecyclerView f14804q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TextView f14805r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public RecyclerView f14806r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TextView f14807s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public RecyclerView f14808s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public TimerBurstSeekBar f14809t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public CustomShutterAdapter f14810t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TimerBurstSeekBar f14811u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public CustomShutterAdapter.SpacesItemDecoration f14812u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public LinearLayout f14813v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public View f14814w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public ImageView f14815w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public View f14816x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public TextView f14817x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ExtraAdapter f14818y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f14819y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f14820z0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public AlertDialog f14766W = null;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public float f14749G0 = 1.0f;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public int f14763U0 = 176;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public final d f14772Z0 = new d();

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public final c f14775a1 = new c();

    public class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f14821a;

        public a(boolean z4) {
            this.f14821a = z4;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return !this.f14821a || C3290b.Z();
        }
    }

    public class b extends GridLayoutManager.SpanSizeLookup {
        public b() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public final int getSpanSize(int i10) {
            FragmentTopMenu fragmentTopMenu = FragmentTopMenu.this;
            if (fragmentTopMenu.f14784g0.getItemViewType(i10) == 1) {
                return fragmentTopMenu.f14765V0;
            }
            return 1;
        }
    }

    public class c extends RecyclerView.OnScrollListener {
        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
            View view;
            super.onScrollStateChanged(recyclerView, i10);
            if (i10 == 0) {
                FragmentTopMenu fragmentTopMenu = FragmentTopMenu.this;
                if (!fragmentTopMenu.b || (view = fragmentTopMenu.f14770Y0) == null) {
                    return;
                }
                fragmentTopMenu.b = false;
                fragmentTopMenu.zh(view);
            }
        }
    }

    public class d extends GestureDetector.SimpleOnGestureListener {
        public d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            if (C3290b.Y()) {
                return false;
            }
            int iB = C3294f.b(18.181818f);
            if (motionEvent != null && motionEvent2 != null) {
                FragmentTopMenu fragmentTopMenu = FragmentTopMenu.this;
                if (fragmentTopMenu.f14787i && !fragmentTopMenu.f14791k) {
                    if (Math.abs(f11) > iB && f11 > 0.0f) {
                        if (!fragmentTopMenu.f14793l) {
                            fragmentTopMenu.f14793l = true;
                            return false;
                        }
                        fragmentTopMenu.onBackEvent(6);
                        fragmentTopMenu.f14793l = false;
                        return true;
                    }
                    fragmentTopMenu.f14793l = false;
                }
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(@NonNull MotionEvent motionEvent) {
            if (!C3290b.Y()) {
                return super.onSingleTapUp(motionEvent);
            }
            FragmentTopMenu.this.onBackEvent(6);
            return true;
        }
    }

    public class e extends GridLayoutManager.SpanSizeLookup {
        public e() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public final int getSpanSize(int i10) {
            FragmentTopMenu fragmentTopMenu = FragmentTopMenu.this;
            if (fragmentTopMenu.f14779d0.getItemViewType(i10) == 1) {
                return fragmentTopMenu.f14767W0;
            }
            return 1;
        }
    }

    public class f implements C2329b.a {
        public f() {
        }

        @Override // f3.C2329b.a
        public final void a(Uri uri) {
            CustomShutterAdapter customShutterAdapter = FragmentTopMenu.this.f14810t0;
            if (customShutterAdapter != null) {
                customShutterAdapter.g(uri);
            }
        }
    }

    public class g implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f14827a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public g(boolean z4) {
            this.f14827a = z4;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            boolean z4 = this.f14827a;
            FragmentTopMenu fragmentTopMenu = FragmentTopMenu.this;
            if (z4) {
                ViewCompat.setTranslationY(fragmentTopMenu.f14771Z, 0.0f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fragmentTopMenu.f14778c0.getLayoutParams();
                marginLayoutParams.height = fragmentTopMenu.f14819y0;
                fragmentTopMenu.f14778c0.setLayoutParams(marginLayoutParams);
            } else {
                fragmentTopMenu.Cf(5, true);
            }
            fragmentTopMenu.f14791k = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            boolean z4 = this.f14827a;
            FragmentTopMenu fragmentTopMenu = FragmentTopMenu.this;
            if (z4) {
                ViewCompat.setTranslationY(fragmentTopMenu.f14771Z, 0.0f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fragmentTopMenu.f14778c0.getLayoutParams();
                marginLayoutParams.height = fragmentTopMenu.f14819y0;
                fragmentTopMenu.f14778c0.setLayoutParams(marginLayoutParams);
            } else {
                fragmentTopMenu.Cf(5, true);
            }
            fragmentTopMenu.f14791k = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        @JacocoForceIgnore
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            FragmentTopMenu.this.f14791k = true;
        }
    }

    public class h extends TransitionListener {
        public h() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onCancel(Object obj) {
            super.onCancel(obj);
            FragmentTopMenu fragmentTopMenu = FragmentTopMenu.this;
            fragmentTopMenu.f14771Z.setVisibility(8);
            fragmentTopMenu.f14778c0.setVisibility(8);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            FragmentTopMenu fragmentTopMenu = FragmentTopMenu.this;
            fragmentTopMenu.f14771Z.setVisibility(8);
            fragmentTopMenu.f14778c0.setVisibility(8);
        }
    }

    public class i extends bc.f {
        @Override // p5.InterfaceC3135a
        public final void c() {
            C1439d.f().a();
        }
    }

    public class j extends bc.f {
        @Override // p5.InterfaceC3135a
        public final void c() {
            C1439d.f().a();
        }
    }

    public static void Di() {
        G4.a.f("attr_timer_burst", B2.g(Eg.V.c(com.android.camera.data.data.v.f0()), ab.b, com.android.camera.data.data.s.c() + "s/" + com.android.camera.data.data.s.d()), null, "none");
    }

    public static /* synthetic */ void Gd(FragmentTopMenu fragmentTopMenu) {
        LogU.i(fragmentTopMenu.TAG, "onClick startActivity Settings.ACTION_APPLICATION_DETAILS_SETTINGS negative");
        fragmentTopMenu.f14802p0 = false;
        AlertDialog alertDialog = fragmentTopMenu.f14766W;
        if (alertDialog != null) {
            alertDialog.dismiss();
            fragmentTopMenu.f14766W = null;
        }
    }

    public static /* synthetic */ void We(FragmentTopMenu fragmentTopMenu, FrameLayout.LayoutParams layoutParams, int i10, int i11, ValueAnimator valueAnimator) {
        fragmentTopMenu.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (fragmentTopMenu.mCurrentMode == 229) {
            layoutParams.height = fragmentTopMenu.f14743A0;
            if (i10 > i11) {
                layoutParams.width = (int) (((fragmentTopMenu.f14748F0 - r5) * fFloatValue) + fragmentTopMenu.f14820z0);
                layoutParams.topMargin = i10;
            } else {
                layoutParams.width = (int) (((fragmentTopMenu.f14820z0 - r4) * fFloatValue) + fragmentTopMenu.f14748F0);
                layoutParams.topMargin = i11;
            }
        } else {
            int i12 = (int) (((i11 - i10) * fFloatValue) + i10);
            layoutParams.topMargin = i12;
            layoutParams.height = fragmentTopMenu.f14819y0 - i12;
        }
        fragmentTopMenu.f14776b0.setLayoutParams(layoutParams);
    }

    public static void Zc(FragmentTopMenu fragmentTopMenu, Camera camera) {
        LogU.i(fragmentTopMenu.TAG, "onClick startActivity Settings.ACTION_APPLICATION_DETAILS_SETTINGS positive");
        fragmentTopMenu.f14802p0 = false;
        X3.g gVar = (X3.g) g.a.f8386a.c(X3.g.class);
        if (gVar != null) {
            gVar.o1();
        }
        camera.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + camera.getPackageName())));
        AlertDialog alertDialog = fragmentTopMenu.f14766W;
        if (alertDialog != null) {
            alertDialog.dismiss();
            fragmentTopMenu.f14766W = null;
        }
    }

    public static /* synthetic */ void ie(FragmentTopMenu fragmentTopMenu, AtomicInteger atomicInteger, AtomicBoolean atomicBoolean, int i10, ValueAnimator valueAnimator) {
        fragmentTopMenu.getClass();
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        boolean z4 = false;
        Log.d(fragmentTopMenu.TAG, C0644w3.i("showFirstMenuAnimation: ", iIntValue), new Object[0]);
        int i11 = iIntValue - atomicInteger.get();
        if (iIntValue >= atomicInteger.get() || atomicBoolean.get()) {
            atomicInteger.set(iIntValue);
        } else {
            atomicBoolean.set(true);
            atomicInteger.set(0);
            i11 = 0;
        }
        RecyclerView recyclerView = fragmentTopMenu.f14777c;
        if (atomicBoolean.get()) {
            i11 = -i11;
        }
        recyclerView.scrollBy(i11, 0);
        if (iIntValue != i10 && atomicBoolean.get()) {
            z4 = true;
        }
        fragmentTopMenu.f14761S0 = z4;
    }

    public static void ud(FragmentTopMenu fragmentTopMenu, C2295H c2295h, TimerBurstSeekBar timerBurstSeekBar, int i10) {
        ViewGroup viewGroup;
        c2295h.setComponentValue(fragmentTopMenu.mCurrentMode, c2295h.i(i10).f12804p);
        LogU.i(fragmentTopMenu.TAG, "setFastmotionDuration: " + c2295h.i(i10));
        if (!C0628t2.f402f.d || (viewGroup = (ViewGroup) timerBurstSeekBar.getParent()) == null) {
            return;
        }
        if (c2295h.i(i10).f12804p.equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
            viewGroup.setContentDescription(viewGroup.getContext().getResources().getString(R.string.ewu));
        } else {
            int i11 = Integer.parseInt(c2295h.i(i10).f12804p);
            viewGroup.setContentDescription(viewGroup.getContext().getResources().getQuantityString(R.plurals.eon, i11, Integer.valueOf(i11)));
        }
        timerBurstSeekBar.postDelayed(new A1(6, fragmentTopMenu, viewGroup), 500L);
    }

    public static void wc(FragmentTopMenu fragmentTopMenu, C2297J c2297j, TimerBurstSeekBar timerBurstSeekBar, int i10) {
        ViewGroup viewGroup;
        c2297j.setComponentValue(fragmentTopMenu.mCurrentMode, c2297j.i(i10).f12804p);
        LogU.i(fragmentTopMenu.TAG, "setFastmotionSpeed: " + c2297j.i(i10));
        ((Camera) fragmentTopMenu.getActivity()).Si().f18266i.getUserEventMgr().updatePreferenceInWorkThread(103);
        if (!C0628t2.f402f.d || (viewGroup = (ViewGroup) timerBurstSeekBar.getParent()) == null) {
            return;
        }
        String str = c2297j.i(c2297j.g()).f12802n;
        if (str.contains("X")) {
            str = str.split("X")[0];
        }
        int i11 = Integer.parseInt(str);
        viewGroup.setContentDescription(viewGroup.getContext().getResources().getQuantityString(R.plurals.eoo, i11, Integer.valueOf(i11)));
        timerBurstSeekBar.postDelayed(new RunnableC0615q3(6, fragmentTopMenu, viewGroup), 500L);
    }

    public static boolean yh() {
        return C3290b.T() || C3290b.X();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @SuppressLint({"NotifyDataSetChanged"})
    public final void Af(com.android.camera.data.data.c cVar, r2.g gVar, int i10, int i11) {
        int i12;
        int i13;
        int dimensionPixelOffset;
        int i14;
        int i15;
        if (this.f14789j || this.f14798n0 || this.f14796m0 || this.f14800o0 || this.f14764V) {
            return;
        }
        if (ti()) {
            LogU.i(this.TAG, "reverseExpandView ，return");
            return;
        }
        if (cVar == null) {
            LogU.i(this.TAG, "componentData == null ，return");
            return;
        }
        int i16 = this.f14759Q0 ? i11 % this.f14767W0 : i11 / this.f14765V0;
        int i17 = i11 % this.f14765V0;
        MenuExpandAdapterMM menuExpandAdapterMM = new MenuExpandAdapterMM(cVar, this);
        this.f14769Y.initWidthHeight(this.f14819y0, this.f14743A0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14769Y.getLayoutParams();
        if (C3290b.T() || C3290b.X()) {
            this.f14769Y.setOrientation(1);
            menuExpandAdapterMM.setAnchorViewY(this.f14746D0 * i16);
            layoutParams.height = this.f14820z0;
            layoutParams.width = this.f14743A0;
            this.f14769Y.setPadding(0, 0, 0, 0);
            this.f14769Y.setTouchColumn(i17);
            this.f14769Y.setTopExpendViewSize(0, this.f14747E0, this.f14746D0);
            layoutParams.topMargin = this.f14745C0;
        } else {
            this.f14769Y.setOrientation(0);
            if (C3290b.Y()) {
                if (this.f14773a) {
                    dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.dg3);
                    i14 = this.f14765V0 - (i11 % this.f14767W0);
                    i15 = this.f14747E0;
                } else {
                    dimensionPixelOffset = C3290b.y() == null ? getResources().getDimensionPixelOffset(R.dimen.dfb) : C3290b.y().right;
                    i14 = i11 % this.f14767W0;
                    i15 = this.f14747E0;
                }
                menuExpandAdapterMM.setAnchorViewX((i14 * i15) + dimensionPixelOffset);
                this.f14769Y.setPadding(C3290b.y() == null ? getResources().getDimensionPixelOffset(R.dimen.dfb) : C3290b.y().right, getResources().getDimensionPixelOffset(R.dimen.dg4) + this.f14777c.getLayoutManager().findViewByPosition(i11).getTop(), getResources().getDimensionPixelOffset(R.dimen.dg3), getResources().getDimensionPixelOffset(R.dimen.dg2));
            } else {
                if (this.f14773a) {
                    i12 = this.f14765V0 - (i11 % this.f14767W0);
                    i13 = this.f14747E0;
                } else {
                    i12 = i11 % this.f14767W0;
                    i13 = this.f14747E0;
                }
                menuExpandAdapterMM.setAnchorViewX(i12 * i13);
                this.f14769Y.setPadding(0, 0, 0, ((this.f14783g - i16) - 1) * this.f14746D0);
            }
            this.f14769Y.setTopExpendViewSize(this.f14745C0, 0, this.f14746D0);
            this.f14769Y.setTouchRow(i16);
        }
        this.f14769Y.setVerticalExpandView(yh());
        menuExpandAdapterMM.setConfigItem(gVar.f27820c);
        this.f14769Y.setRotation(this.mCurrentMode == 229 ? 0 : getDegree());
        this.f14769Y.setAdapter(menuExpandAdapterMM);
        this.f14769Y.setOnClickListener(new Nc.g(this, 2));
        MenuExpendAnimationComponentMM menuExpendAnimationComponentMM = this.e;
        if (menuExpendAnimationComponentMM != null) {
            menuExpendAnimationComponentMM.mTopExpendView = this.f14769Y;
            menuExpendAnimationComponentMM.mTopMenuRV = this.f14777c;
            menuExpendAnimationComponentMM.spacesItemWidth = this.f14747E0;
            menuExpendAnimationComponentMM.spacesItemHeight = this.f14746D0;
            menuExpendAnimationComponentMM.mIndex = i11;
            menuExpendAnimationComponentMM.mTopConfigItem = gVar;
            if (yh()) {
                MenuExpendAnimationComponentMM menuExpendAnimationComponentMM2 = this.e;
                boolean z4 = this.f14773a;
                ArrayList arrayList = new ArrayList();
                int i18 = i17;
                while (i18 < this.f14777c.getChildCount()) {
                    arrayList.add(this.f14777c.getChildAt(i18));
                    i18 += this.f14765V0;
                }
                menuExpendAnimationComponentMM2.hideVerticalOtherViews(z4, i10, arrayList);
            } else {
                int size = this.f14769Y.getColumnCount() == 0 ? cVar.getItems().size() : ((this.f14769Y.getColumnCount() + cVar.getItems().size()) - 1) / this.f14769Y.getColumnCount();
                MenuExpendAnimationComponentMM menuExpendAnimationComponentMM3 = this.e;
                boolean z7 = this.f14773a;
                ArrayList arrayList2 = new ArrayList();
                for (int i19 = 0; i19 < size; i19++) {
                    int i20 = i16 + i19;
                    if (this.f14759Q0) {
                        while (i20 < this.f14777c.getChildCount()) {
                            arrayList2.add(this.f14777c.getChildAt(i20));
                            i20 += this.f14767W0;
                        }
                    } else {
                        for (int i21 = this.f14765V0 * i20; i21 < this.f14777c.getChildCount() && i21 < (i20 + 1) * this.f14765V0; i21++) {
                            arrayList2.add(this.f14777c.getChildAt(i21));
                        }
                    }
                }
                menuExpendAnimationComponentMM3.hideHorizontalOtherViews(z7, i10, arrayList2);
            }
            this.e.showExpendView();
        }
        this.f14763U0 = i10;
        LogU.i(this.TAG, "showExpendView");
        if (this.f14759Q0) {
            MenuItemDecoration menuItemDecoration = this.f14760R0;
            menuItemDecoration.f14852h = i16;
            menuItemDecoration.f14848a = this.f14767W0;
            this.f14779d0.notifyDataSetChanged();
            return;
        }
        ShapeBackGroundView shapeBackGroundView = this.f14778c0;
        boolean zYh = yh();
        shapeBackGroundView.f16586w = true;
        shapeBackGroundView.f16588y = i16;
        shapeBackGroundView.f16563a0 = i17;
        shapeBackGroundView.f16567d0 = zYh;
        shapeBackGroundView.invalidate();
    }

    public final void Ai() {
        if (this.f14798n0) {
            this.f14798n0 = false;
            ui(this.f14788i0, this.f14777c, false, 223);
            Bi();
        } else if (this.f14796m0) {
            this.f14796m0 = false;
            Bi();
            ui(this.f14788i0, this.f14777c, this.f14796m0, 225);
        }
        this.f14779d0.f14686h = getDegree();
        this.f14779d0.notifyDataSetChanged();
        this.f14778c0.e(this.f14743A0, this.f14819y0);
        Ki();
    }

    public final void Bi() {
        LogU.i(this.TAG, "mIsShowTopWatermarkMenu: " + this.f14798n0 + " mIsShowTopShootStyleMenu: " + this.f14796m0);
        if (this.f14798n0 || this.f14796m0) {
            this.f14777c.setVisibility(8);
            this.f14788i0.setVisibility(0);
            wi();
            this.f14790j0.setColorFilter(Y.a.f10219f.b ? ViewCompat.MEASURED_STATE_MASK : -1);
            return;
        }
        Eg(false);
        Fi(C3290b.P());
        this.f14777c.setVisibility(0);
        rf();
        this.f14745C0 = this.f14819y0 - this.f14820z0;
        ri();
        mf(this.f14745C0, false, true);
    }

    @Override // V3.j1
    public final void C6() {
        if (this.f14798n0) {
            this.f14798n0 = false;
            Fi(C3290b.P());
            this.f14777c.setVisibility(0);
            rf();
            this.f14745C0 = this.f14819y0 - this.f14820z0;
            ui(this.f14788i0, this.f14777c, this.f14798n0, 223);
            ri();
            mf(this.f14745C0, false, true);
            this.f14779d0.f14686h = getDegree();
        }
    }

    public final void Cf(int i10, boolean z4) {
        int i11 = 11;
        if (!this.f14787i || this.f14802p0) {
            return;
        }
        LogU.i(this.TAG, "config hideTopMenu");
        this.f14785h.b();
        int i12 = this.mCurrentMode;
        if (i12 != 167 && i12 != 180) {
            switch (i12) {
                case 162:
                    S3.j.impl().ifPresent(new P.a(15));
                    break;
                case 163:
                    boolean z7 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.G0() && com.android.camera.data.data.o.S()) {
                        a.c.f9010g.b(false);
                    }
                    break;
                case 164:
                    c1 c1VarA = c1.a();
                    if (c1VarA != null) {
                        c1VarA.setMishotTopRightVisibility(true);
                        if (N0.impl().isPresent()) {
                            c1VarA.setMishotLeftTipsVisibility(false);
                        }
                    }
                    break;
            }
        } else {
            c1.impl().ifPresent(new Wc.a(12));
        }
        if (i10 != 4 && ((C2308j) Z.a.i().v(C2308j.class)).f21858e0) {
            W3.a.impl().ifPresent(new V1.p(i11));
        }
        MenuExpendAnimationComponentMM menuExpendAnimationComponentMM = this.e;
        if (menuExpendAnimationComponentMM != null) {
            menuExpendAnimationComponentMM.reverse(false, false, yh());
        }
        if (!z4) {
            mf(-1, true, false);
            this.f14787i = false;
            return;
        }
        LogU.i(this.TAG, "TopMenu directHidden");
        ShapeBackGroundView shapeBackGroundView = this.f14778c0;
        if (shapeBackGroundView != null) {
            shapeBackGroundView.setVisibility(8);
        }
        RecyclerView recyclerView = this.f14777c;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        LinearLayout linearLayout = this.f14795m;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.f14799o;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        LinearLayout linearLayout3 = this.f14813v0;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(8);
        }
        rf();
        MenuExpendViewMM menuExpendViewMM = this.f14769Y;
        if (menuExpendViewMM != null) {
            menuExpendViewMM.setVisibility(8);
        }
        BlurBackgroundView blurBackgroundView = this.f14776b0;
        if (blurBackgroundView != null) {
            blurBackgroundView.setVisibility(8);
        }
        e1 e1VarA = e1.a();
        if (e1VarA != null) {
            e1VarA.setMenuIndicatorState(2);
        }
        this.f14787i = false;
        Y.a aVar = Y.a.f10219f;
        int i13 = this.mCurrentMode;
        aVar.getClass();
        Y.a.n(i13, false, false, false, false);
        if (this.f14789j) {
            Di();
        }
        this.f14798n0 = false;
        this.f14789j = false;
        this.f14796m0 = false;
        this.f14800o0 = false;
        if (this.f14764V) {
            this.f14764V = false;
            V3.B.impl().ifPresent(new a2.d(i11));
        }
    }

    public final void Ci() {
        boolean z4 = this.f14800o0;
        this.f14800o0 = !z4;
        if (z4) {
            this.f14777c.setVisibility(0);
            this.f14813v0.setVisibility(8);
            CustomShutterAdapter customShutterAdapter = this.f14810t0;
            if (customShutterAdapter != null) {
                customShutterAdapter.e = null;
            }
            Fi(C3290b.P());
            int i10 = this.f14819y0 - this.f14820z0;
            this.f14745C0 = i10;
            mf(i10, false, true);
        } else {
            this.f14777c.setVisibility(8);
            this.f14813v0.setVisibility(0);
            wi();
        }
        ui(this.f14813v0, this.f14777c, this.f14800o0, 266);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0309  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Eg(boolean z4) {
        boolean z7;
        List<r2.g> list;
        int i10;
        GridLayoutManager gridLayoutManager;
        boolean z10 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.T0();
        ((Boolean) Z.a.a().t(C1327v.class).map(new C1537y(this, 0)).orElse(Boolean.FALSE)).getClass();
        c3593b.T0();
        this.f14781f = (List) getCameraMainViewModel().b().map(new A3.V(9)).orElse(null);
        Log.d(this.TAG, "initTopMenu: mSupportedExtraConfigs = " + this.f14781f, new Object[0]);
        if (this.f14781f == null) {
            return false;
        }
        this.f14779d0 = new ExtraAdapter(getContext(), this.f14781f, this, this, this, getDegree());
        boolean zM = Y.a.f10219f.m();
        ExtraAdapter extraAdapter = this.f14779d0;
        extraAdapter.f14689k = zM;
        int i11 = 0;
        for (int i12 = 0; i12 < extraAdapter.b.size(); i12++) {
            if (2 == extraAdapter.getItemViewType(i12)) {
                i11++;
            }
        }
        if (i11 == 0) {
            return false;
        }
        this.f14774a0.setScaleY(this.f14749G0);
        this.f14774a0.setScaleX(this.f14749G0);
        if (C3290b.P()) {
            this.f14767W0 = getResources().getInteger(R.integer.e3u);
        } else if (C3290b.Y()) {
            this.f14767W0 = getResources().getInteger(R.integer.e2v);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14777c.getLayoutParams();
            layoutParams.leftMargin = C3290b.y() == null ? getResources().getDimensionPixelOffset(R.dimen.dfb) : C3290b.y().right;
            layoutParams.rightMargin = getResources().getDimensionPixelOffset(R.dimen.dg3);
            layoutParams.topMargin = getResources().getDimensionPixelOffset(R.dimen.dg4);
            this.f14777c.setLayoutParams(layoutParams);
            this.f14777c.setPadding(0, 0, 0, 0);
        } else {
            if (C3290b.Z()) {
                z7 = this.f14779d0.b.size() < 5;
                if (!z7 || z4) {
                    this.f14767W0 = getResources().getInteger(R.integer.e2x);
                    this.f14765V0 = getResources().getInteger(R.integer.e2w);
                } else {
                    int integer = getResources().getInteger(R.integer.e2y);
                    this.f14767W0 = integer;
                    this.f14765V0 = 1;
                    ShapeBackGroundView shapeBackGroundView = this.f14778c0;
                    shapeBackGroundView.f16588y = integer;
                    shapeBackGroundView.f16561W = 1;
                    shapeBackGroundView.invalidate();
                }
                this.f14777c.setPadding(0, 0, 0, 0);
                this.f14743A0 = this.f14765V0 * this.f14747E0;
                ExtraAdapter extraAdapter2 = this.f14779d0;
                list = extraAdapter2.b;
                int i13 = 0;
                int i14 = -1;
                for (i10 = 0; i10 < list.size(); i10++) {
                    if (extraAdapter2.getItemViewType(i10) == 1) {
                        i13++;
                        if (i14 == -1 && i10 == list.size() - 1) {
                            i14 = i13;
                        }
                    } else {
                        if (i14 == -1) {
                            i14 = i13;
                        }
                        if ((i10 - i14) % extraAdapter2.f14682a == 0) {
                            i13++;
                        }
                    }
                }
                this.f14783g = i13 - i14;
                this.f14759Q0 = this.f14779d0.b.size() <= this.f14767W0 * 4;
                if (this.f14760R0 == null) {
                    this.f14760R0 = new MenuItemDecoration(getContext());
                }
                if (!this.f14759Q0 || z7) {
                    this.f14783g = this.f14767W0;
                    gridLayoutManager = new GridLayoutManager(getContext(), this.f14767W0);
                    gridLayoutManager.setOrientation(0);
                    if (!z7) {
                        this.f14777c.addItemDecoration(this.f14760R0);
                    }
                } else {
                    gridLayoutManager = new GridLayoutManager(getContext(), this.f14765V0);
                    this.f14777c.removeItemDecoration(this.f14760R0);
                }
                this.f14778c0.setIsNeedDividingLine(!this.f14759Q0);
                this.f14820z0 = !C3290b.Y() ? (C3294f.f28100f - getResources().getDimensionPixelOffset(R.dimen.dg4)) - getResources().getDimensionPixelOffset(R.dimen.dg2) : this.f14783g * this.f14746D0;
                sf();
                Ki();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14777c.getLayoutParams();
                layoutParams2.topMargin = !C3290b.Y() ? getResources().getDimensionPixelOffset(R.dimen.dg4) : this.f14745C0;
                layoutParams2.height = this.f14820z0;
                this.f14778c0.e(!C3290b.Y() ? C3294f.f28101g : this.f14743A0, this.f14819y0);
                this.f14778c0.setItemRowHeight(this.f14746D0);
                this.f14778c0.setItemWidth(this.f14747E0);
                this.f14778c0.setGravity(17);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14778c0.getLayoutParams();
                marginLayoutParams.height = this.f14819y0;
                this.f14778c0.setLayoutParams(marginLayoutParams);
                this.f14778c0.setTopVerticalOffset(this.f14745C0);
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f14776b0.getLayoutParams();
                layoutParams3.height = !C3290b.Y() ? C3294f.f28100f : this.f14820z0;
                layoutParams3.topMargin = this.f14745C0;
                this.f14776b0.setLayoutParams(layoutParams3);
                this.f14777c.getRecycledViewPool().setMaxRecycledViews(2, i11);
                this.f14777c.setItemAnimator(null);
                this.f14777c.setAdapter(this.f14779d0);
                gridLayoutManager.setSpanSizeLookup(new e());
                this.f14777c.setLayoutManager(gridLayoutManager);
                this.f14777c.setFocusable(false);
                if (this.f14762T0 == null) {
                    MenuGridSnapHelper menuGridSnapHelper = new MenuGridSnapHelper();
                    this.f14762T0 = menuGridSnapHelper;
                    menuGridSnapHelper.attachToRecyclerView(this.f14777c);
                }
                if (this.f14759Q0 && Z.a.f().g("pref_select_zoom_ratio_by_user_key", true)) {
                    A.P.i("pref_select_zoom_ratio_by_user_key", false);
                    this.f14761S0 = true;
                    final int size = (((this.f14779d0.b.size() - 1) / this.f14767W0) - 3) * this.f14747E0;
                    final AtomicInteger atomicInteger = new AtomicInteger();
                    final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, size);
                    valueAnimatorOfInt.setRepeatCount(1);
                    valueAnimatorOfInt.setRepeatMode(1);
                    valueAnimatorOfInt.setStartDelay(500L);
                    valueAnimatorOfInt.setInterpolator(new Ui.g());
                    valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.camera.fragment.top.z
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            AtomicBoolean atomicBoolean2 = atomicBoolean;
                            FragmentTopMenu.ie(this.f14951a, atomicInteger, atomicBoolean2, size, valueAnimator);
                        }
                    });
                    valueAnimatorOfInt.setDuration(1300L).start();
                }
                return true;
            }
            if (C3290b.V()) {
                this.f14767W0 = getResources().getInteger(R.integer.e2t);
                this.f14777c.setPadding(0, 0, 0, 0);
            } else if (C3290b.Q()) {
                this.f14777c.setPadding(0, 0, 0, 0);
                this.f14767W0 = getResources().getInteger(R.integer.e2t);
            } else {
                this.f14767W0 = getResources().getInteger(R.integer.e2t);
            }
        }
        z7 = false;
        ExtraAdapter extraAdapter22 = this.f14779d0;
        list = extraAdapter22.b;
        int i132 = 0;
        int i142 = -1;
        while (i10 < list.size()) {
        }
        this.f14783g = i132 - i142;
        this.f14759Q0 = this.f14779d0.b.size() <= this.f14767W0 * 4;
        if (this.f14760R0 == null) {
        }
        if (this.f14759Q0) {
            this.f14783g = this.f14767W0;
            gridLayoutManager = new GridLayoutManager(getContext(), this.f14767W0);
            gridLayoutManager.setOrientation(0);
            if (!z7) {
            }
        }
        this.f14778c0.setIsNeedDividingLine(!this.f14759Q0);
        this.f14820z0 = !C3290b.Y() ? (C3294f.f28100f - getResources().getDimensionPixelOffset(R.dimen.dg4)) - getResources().getDimensionPixelOffset(R.dimen.dg2) : this.f14783g * this.f14746D0;
        sf();
        Ki();
        FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) this.f14777c.getLayoutParams();
        layoutParams22.topMargin = !C3290b.Y() ? getResources().getDimensionPixelOffset(R.dimen.dg4) : this.f14745C0;
        layoutParams22.height = this.f14820z0;
        this.f14778c0.e(!C3290b.Y() ? C3294f.f28101g : this.f14743A0, this.f14819y0);
        this.f14778c0.setItemRowHeight(this.f14746D0);
        this.f14778c0.setItemWidth(this.f14747E0);
        this.f14778c0.setGravity(17);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f14778c0.getLayoutParams();
        marginLayoutParams2.height = this.f14819y0;
        this.f14778c0.setLayoutParams(marginLayoutParams2);
        this.f14778c0.setTopVerticalOffset(this.f14745C0);
        FrameLayout.LayoutParams layoutParams32 = (FrameLayout.LayoutParams) this.f14776b0.getLayoutParams();
        layoutParams32.height = !C3290b.Y() ? C3294f.f28100f : this.f14820z0;
        layoutParams32.topMargin = this.f14745C0;
        this.f14776b0.setLayoutParams(layoutParams32);
        this.f14777c.getRecycledViewPool().setMaxRecycledViews(2, i11);
        this.f14777c.setItemAnimator(null);
        this.f14777c.setAdapter(this.f14779d0);
        gridLayoutManager.setSpanSizeLookup(new e());
        this.f14777c.setLayoutManager(gridLayoutManager);
        this.f14777c.setFocusable(false);
        if (this.f14762T0 == null) {
        }
        if (this.f14759Q0) {
            A.P.i("pref_select_zoom_ratio_by_user_key", false);
            this.f14761S0 = true;
            final int size2 = (((this.f14779d0.b.size() - 1) / this.f14767W0) - 3) * this.f14747E0;
            final AtomicInteger atomicInteger2 = new AtomicInteger();
            final AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, size2);
            valueAnimatorOfInt2.setRepeatCount(1);
            valueAnimatorOfInt2.setRepeatMode(1);
            valueAnimatorOfInt2.setStartDelay(500L);
            valueAnimatorOfInt2.setInterpolator(new Ui.g());
            valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.camera.fragment.top.z
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    AtomicBoolean atomicBoolean22 = atomicBoolean2;
                    FragmentTopMenu.ie(this.f14951a, atomicInteger2, atomicBoolean22, size2, valueAnimator);
                }
            });
            valueAnimatorOfInt2.setDuration(1300L).start();
        }
        return true;
    }

    public final void Ei(boolean z4) {
        if (Ih.d.f3794a.booleanValue() && Ih.i.c(getContext())) {
            this.f14778c0.setBackGroundTransparent(z4);
            this.f14776b0.setEnableBlur(z4);
            this.f14776b0.setBlurRadius(z4 ? 66 : 0);
        }
    }

    public final void Fh() {
        boolean zEquals = com.android.camera.data.data.c.VALUE_ON.equals(((d0.d) Z.a.g().v(d0.d.class)).getComponentValue(this.mCurrentMode));
        this.f14754L0.g(zEquals ? com.android.camera.data.data.o.x() : getResources().getColor(R.color.white_alpha_12, null), zEquals);
        this.f14755M0.g(zEquals ? com.android.camera.data.data.o.x() : getResources().getColor(R.color.white_alpha_12, null), zEquals);
    }

    @JacocoIgnore(ignore = false, key = "isSupportLaptopMode", type = 0)
    public final void Fi(boolean z4) {
        if (z4) {
            sf();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14778c0.getLayoutParams();
            marginLayoutParams.height = this.f14819y0;
            this.f14778c0.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // com.android.camera.ui.SlideSwitchButton.b
    @SuppressLint({"NotifyDataSetChanged"})
    public final void G(int i10, String str, String str2) {
        if (isEnableClick()) {
            V3.B.impl().ifPresent(new C1534v(i10, str, 1));
            RecyclerView recyclerView = null;
            if (i10 == 184 && this.f14785h != null) {
                boolean zEquals = str.equals(com.xiaomi.onetrack.util.a.f20365i);
                WatermarkTopAdapter watermarkTopAdapter = this.f14785h.b;
                if (watermarkTopAdapter != null) {
                    if (zEquals && !L9.r.c()) {
                        int i11 = 0;
                        while (true) {
                            ArrayList arrayList = watermarkTopAdapter.b;
                            if (i11 >= arrayList.size()) {
                                break;
                            }
                            F2.g gVar = (F2.g) arrayList.get(i11);
                            watermarkTopAdapter.f(i11);
                            com.xiaomi.cam.watermark.b bVar = gVar.f2659f;
                            if (bVar != null) {
                                bVar.z();
                                if (L9.r.d(bVar)) {
                                    C3012E c3012e = C3012E.f26691a;
                                    C3012E.q(((F2.g) arrayList.get(i11)).f2661h);
                                    watermarkTopAdapter.f(i11);
                                    watermarkTopAdapter.notifyDataSetChanged();
                                    if (arrayList.size() != i11) {
                                        RecyclerView recyclerView2 = watermarkTopAdapter.d;
                                        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView2.getLayoutManager();
                                        if (linearLayoutManager != null) {
                                            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView2.getContext());
                                            linearSmoothScroller.setTargetPosition(i11);
                                            linearLayoutManager.startSmoothScroll(linearSmoothScroller);
                                        }
                                    }
                                }
                            }
                            i11++;
                        }
                    }
                    S3.b.impl().ifPresent(new i1(8));
                    boolean zM = Y.a.f10219f.m();
                    watermarkTopAdapter.notifyDataSetChanged();
                    watermarkTopAdapter.b.forEach(new F2.c(watermarkTopAdapter, recyclerView, zM));
                }
                vi(zEquals);
            } else if (i10 == 248) {
                boolean zEquals2 = com.android.camera.data.data.c.VALUE_ON.equals(str);
                this.f14754L0.g(zEquals2 ? com.android.camera.data.data.o.x() : getResources().getColor(R.color.white_alpha_12, null), zEquals2);
                this.f14754L0.invalidate();
                this.f14755M0.g(zEquals2 ? com.android.camera.data.data.o.x() : getResources().getColor(R.color.white_alpha_12, null), zEquals2);
                this.f14755M0.invalidate();
            } else if (i10 == 270) {
                boolean zEquals3 = com.android.camera.data.data.c.VALUE_ON.equals(str);
                this.f14811u.g(zEquals3 ? com.android.camera.data.data.o.x() : getResources().getColor(R.color.white_alpha_12, null), zEquals3);
                this.f14811u.invalidate();
                this.f14809t.g(zEquals3 ? com.android.camera.data.data.o.x() : getResources().getColor(R.color.white_alpha_12, null), zEquals3);
                this.f14809t.invalidate();
                this.f14816x.setAlpha(com.android.camera.data.data.c.VALUE_ON.equals(str) ? 1.0f : 0.5f);
                this.f14814w.setAlpha(com.android.camera.data.data.c.VALUE_ON.equals(str) ? 1.0f : 0.5f);
            }
            ExtraAdapter extraAdapter = this.f14779d0;
            if (extraAdapter != null && this.f14787i) {
                extraAdapter.f14686h = getDegree();
                this.f14779d0.notifyDataSetChanged();
            }
            if (com.android.camera.data.data.v.N()) {
                getCameraMainViewModel().e(str2);
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isVideoModeSupportFastMotion", type = 0)
    public final void Gi() {
        int dimensionPixelSize = C3290b.L() ? getResources().getDimensionPixelSize(R.dimen.dpg) : getResources().getDimensionPixelSize(R.dimen.dom);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14799o.getLayoutParams();
        this.f14748F0 = getResources().getDimensionPixelSize(R.dimen.dol);
        LinearLayout linearLayout = this.f14799o;
        if (C3290b.P()) {
            dimensionPixelSize = 0;
        }
        linearLayout.setPadding(0, dimensionPixelSize, 0, 0);
        Ii();
        Ji();
        int i10 = this.f14819y0 - this.f14748F0;
        marginLayoutParams.width = -1;
        marginLayoutParams.topMargin = i10;
        this.f14745C0 = i10;
    }

    @Override // V3.j1
    public final void H0(int i10) {
        onBackEvent(i10);
    }

    @JacocoIgnore(ignore = false, key = "isVideoModeSupportFastMotion", type = 0)
    public final void Hi() {
        Gi();
        TextView textView = (TextView) getView().findViewById(R.id.iv_fast_motion_title);
        textView.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, Y.a.f10219f.m()));
        if (textView.getPaint().measureText(getContext().getString(R.string.gb5)) + 125.0f > ((((C3294f.f28101g - C3290b.v()) - C3290b.u()) - (getResources().getDimension(R.dimen.dm2) * 2.0f)) - (getResources().getDimension(R.dimen.dls) * 2.0f)) * 2.0f) {
            textView.post(new RunnableC0648x2(textView, 15));
            return;
        }
        textView.setMaxLines(2);
        textView.setSingleLine(false);
        textView.setSelected(false);
    }

    @Override // V3.j1
    public final void I0(int... iArr) {
        if (!this.f14787i || this.f14779d0 == null) {
            return;
        }
        for (int i10 : iArr) {
            int size = this.f14781f.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                } else if (this.f14781f.get(i11).f27820c == i10) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 >= 0 && i11 < this.f14779d0.b.size()) {
                this.f14779d0.notifyItemChanged(i11);
            }
        }
    }

    public final void Ii() {
        if (C3290b.Q() || C3290b.V()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14778c0.getLayoutParams();
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dpa) + this.f14748F0;
            this.f14819y0 = dimensionPixelSize;
            this.f14778c0.e(this.f14743A0, dimensionPixelSize);
            marginLayoutParams.height = this.f14819y0;
            this.f14778c0.setLayoutParams(marginLayoutParams);
            this.f14778c0.setTopVerticalOffset(this.f14819y0 - this.f14820z0);
        }
    }

    public final void Ji() {
        if (C3290b.P()) {
            sf();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14778c0.getLayoutParams();
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.c2e) + this.f14748F0;
            this.f14819y0 = dimensionPixelSize;
            this.f14778c0.e(this.f14743A0, dimensionPixelSize);
            marginLayoutParams.height = this.f14819y0;
            this.f14778c0.setLayoutParams(marginLayoutParams);
            this.f14778c0.setTopVerticalOffset(this.f14819y0 - this.f14820z0);
        }
    }

    @SuppressLint({"RtlHardcoded"})
    public final void Ki() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14774a0.getLayoutParams();
        layoutParams.width = this.f14743A0;
        layoutParams.setMargins(this.f14744B0, 0, 0, 0);
        if (C3290b.Q() || C3290b.T()) {
            layoutParams.gravity = 3;
        } else if (C3290b.X()) {
            layoutParams.gravity = 5;
            layoutParams.setMargins(0, 0, this.f14744B0, 0);
        } else if (C3290b.Y()) {
            layoutParams.gravity = 1;
            layoutParams.width = C3294f.f28101g;
        } else {
            layoutParams.gravity = 1;
        }
        this.f14774a0.setLayoutParams(layoutParams);
    }

    public final void Li() {
        this.f14748F0 = getResources().getDimensionPixelSize(R.dimen.bke);
        Fi(C3290b.P());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14813v0.getLayoutParams();
        int i10 = this.f14819y0 - this.f14748F0;
        marginLayoutParams.width = -1;
        marginLayoutParams.topMargin = i10;
        this.f14745C0 = i10;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f14808s0.getLayoutParams();
        marginLayoutParams2.height = -2;
        this.f14808s0.setLayoutParams(marginLayoutParams2);
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.f14778c0.getLayoutParams();
        marginLayoutParams3.height = this.f14819y0;
        this.f14778c0.setLayoutParams(marginLayoutParams3);
        this.f14778c0.setTopVerticalOffset(this.f14745C0);
    }

    @Override // V3.j1
    public final void M7() {
        if (this.f14753K0 == null || this.f14752J0 == null) {
            return;
        }
        if (!((s4.e) Z.a.g().v(s4.e.class)).c()) {
            this.f14752J0.setVisibility(8);
            this.f14753K0.setVisibility(8);
            return;
        }
        boolean zM = Y.a.f10219f.m();
        this.f14752J0.setTextColor(Y.d.f10231c.a(R.color.timer_burst_tv_shot_count_dot_infinity, zM));
        this.f14753K0.setTextColor(Y.d.f10231c.a(R.color.timer_burst_tv_shot_count_dot_infinity, zM));
        this.f14752J0.setVisibility(0);
        this.f14753K0.setVisibility(0);
    }

    @Override // V3.j1
    public final boolean Mc() {
        return this.f14798n0 || this.f14789j || this.f14800o0 || this.f14796m0 || this.f14764V;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void Mi() {
        Y.a aVar = Y.a.f10219f;
        boolean zM = aVar.m();
        ShapeBackGroundView shapeBackGroundView = this.f14778c0;
        if (shapeBackGroundView != null) {
            shapeBackGroundView.setChangeColor(zM);
            this.f14778c0.i(204, 1);
        }
        MenuExpendViewMM menuExpendViewMM = this.f14769Y;
        if (menuExpendViewMM != null) {
            menuExpendViewMM.updateTheme();
        }
        ExtraAdapter extraAdapter = this.f14779d0;
        if (extraAdapter != null) {
            extraAdapter.f14686h = getDegree();
            ExtraAdapter extraAdapter2 = this.f14779d0;
            extraAdapter2.f14689k = zM;
            extraAdapter2.f14690l = null;
            extraAdapter2.notifyDataSetChanged();
        }
        if (this.f14782f0 != null) {
            this.f14790j0.setColorFilter(aVar.b ? -16777216 : -1);
            ExtraAdapter extraAdapter3 = this.f14782f0;
            extraAdapter3.f14689k = zM;
            extraAdapter3.notifyDataSetChanged();
        }
        if (this.f14789j) {
            Oi();
            ExtraAdapter extraAdapter4 = this.f14780e0;
            extraAdapter4.f14689k = zM;
            extraAdapter4.notifyDataSetChanged();
            this.f14750H0.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, zM));
            this.f14751I0.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, zM));
            this.f14797n.getDrawable().setTint(Y.d.f10231c.a(R.color.top_config_vector_back, zM));
            TimerBurstSeekBar timerBurstSeekBar = this.f14754L0;
            int i10 = R.style.h4f;
            int i11 = zM ? R.style.h4g : R.style.h4f;
            int iX = com.android.camera.data.data.o.x();
            timerBurstSeekBar.f17029v0 = i11;
            timerBurstSeekBar.f17026t0 = iX;
            timerBurstSeekBar.e();
            timerBurstSeekBar.f16988V.setColor(timerBurstSeekBar.f17026t0);
            timerBurstSeekBar.invalidate();
            TimerBurstSeekBar timerBurstSeekBar2 = this.f14755M0;
            if (zM) {
                i10 = R.style.h4g;
            }
            int iX2 = com.android.camera.data.data.o.x();
            timerBurstSeekBar2.f17029v0 = i10;
            timerBurstSeekBar2.f17026t0 = iX2;
            timerBurstSeekBar2.e();
            timerBurstSeekBar2.f16988V.setColor(timerBurstSeekBar2.f17026t0);
            timerBurstSeekBar2.invalidate();
        } else if (this.f14798n0 || this.f14796m0) {
            this.f14792k0.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, zM));
            this.f14790j0.setColorFilter(aVar.b ? -16777216 : -1);
            X x2 = this.f14785h;
            RecyclerView recyclerView = this.f14804q0;
            WatermarkTopAdapter watermarkTopAdapter = x2.b;
            if (watermarkTopAdapter != null) {
                watermarkTopAdapter.notifyDataSetChanged();
                watermarkTopAdapter.b.forEach(new F2.c(watermarkTopAdapter, recyclerView, zM));
            }
            WatermarkTopSimpleAdapter watermarkTopSimpleAdapter = x2.f14884c;
            if (watermarkTopSimpleAdapter != null) {
                watermarkTopSimpleAdapter.notifyDataSetChanged();
            }
        } else if (this.f14800o0) {
            this.f14817x0.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, zM));
            this.f14815w0.getDrawable().setTint(Y.d.f10231c.a(R.color.top_config_vector_back, zM));
            this.f14810t0.notifyDataSetChanged();
        } else if (this.f14764V) {
            Hi();
            ExtraAdapter extraAdapter5 = this.f14818y;
            extraAdapter5.f14689k = zM;
            extraAdapter5.notifyDataSetChanged();
            this.f14807s.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, zM));
            this.f14805r.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, zM));
            this.f14801p.getDrawable().setTint(Y.d.f10231c.a(R.color.top_config_vector_back, zM));
        }
        Ei(!aVar.b);
    }

    public final void Ni() {
        int dimensionPixelSize = C3290b.L() ? getResources().getDimensionPixelSize(R.dimen.dpg) : getResources().getDimensionPixelSize(R.dimen.dom);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14795m.getLayoutParams();
        this.f14748F0 = getResources().getDimensionPixelSize(R.dimen.dol);
        LinearLayout linearLayout = this.f14795m;
        if (C3290b.P()) {
            dimensionPixelSize = 0;
        }
        linearLayout.setPadding(0, dimensionPixelSize, 0, 0);
        Ii();
        Ji();
        getResources().getDimensionPixelSize(R.dimen.dop);
        int i10 = this.f14819y0 - this.f14748F0;
        marginLayoutParams.width = -1;
        marginLayoutParams.topMargin = i10;
        this.f14745C0 = i10;
    }

    @JacocoIgnore(ignore = false, key = "supportTimerBurst", type = 0)
    public final void Oi() {
        Ni();
        TextView textView = (TextView) getView().findViewById(R.id.iv_timer_burst_title);
        textView.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, Y.a.f10219f.m()));
        if (textView.getPaint().measureText(getContext().getString(R.string.gpx)) + 125.0f > ((((C3294f.f28101g - C3290b.v()) - C3290b.u()) - (getResources().getDimension(R.dimen.dm2) * 2.0f)) - (getResources().getDimension(R.dimen.dls) * 2.0f)) * 2.0f) {
            textView.post(new RunnableC1530q(textView, 1));
            return;
        }
        textView.setMaxLines(2);
        textView.setSingleLine(false);
        textView.setSelected(false);
    }

    public final void Pi() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14788i0.getLayoutParams();
        this.f14748F0 = getResources().getDimensionPixelSize(R.dimen.dzw) + getResources().getDimensionPixelSize(R.dimen.dbn) + getResources().getDimensionPixelSize(R.dimen.dzx) + (getResources().getDimensionPixelSize(R.dimen.dzy) * 2) + getResources().getDimensionPixelSize(R.dimen.dzv) + getResources().getDimensionPixelSize(R.dimen.e01);
        Fi(C3290b.P());
        Ii();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f14804q0.getLayoutParams();
        if (C3290b.Z()) {
            this.f14788i0.setPadding(0, 0, 0, 0);
            marginLayoutParams.width = getResources().getDimensionPixelSize(R.dimen.dzn);
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dzi);
            marginLayoutParams.height = dimensionPixelSize;
            int i10 = this.f14819y0 - dimensionPixelSize;
            marginLayoutParams.topMargin = i10;
            this.f14745C0 = i10;
            marginLayoutParams2.width = getResources().getDimensionPixelSize(R.dimen.dzp);
            marginLayoutParams2.height = getResources().getDimensionPixelSize(R.dimen.dzo);
        } else {
            this.f14788i0.setPadding(0, getResources().getDimensionPixelSize(R.dimen.doe), 0, 0);
            marginLayoutParams.width = -1;
            marginLayoutParams2.height = -2;
        }
        this.f14788i0.setLayoutParams(marginLayoutParams);
        this.f14804q0.setLayoutParams(marginLayoutParams2);
    }

    @Override // V3.j1
    public final int R7() {
        return this.f14763U0;
    }

    @Override // V3.j1
    @JacocoIgnore(ignore = false, key = "supportTimerBurst", type = 0)
    public final void R9() {
        Zh();
        if (this.f14780e0 != null) {
            ((d0.d) Z.a.g().v(d0.d.class)).setComponentValue(this.mCurrentMode, com.android.camera.data.data.c.VALUE_OFF);
            Fh();
            this.f14780e0.notifyDataSetChanged();
        }
    }

    @Override // V3.j1
    public final boolean Wh() {
        MenuExpendAnimationComponentMM menuExpendAnimationComponentMM = this.e;
        return menuExpendAnimationComponentMM != null && menuExpendAnimationComponentMM.isExpendAnimRunning();
    }

    public final void Yf(int i10) {
        int i11 = 1;
        Y.a aVar = Y.a.f10219f;
        boolean zM = aVar.m();
        this.f14792k0.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, zM));
        this.f14794l0.f14909p.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, zM));
        this.f14794l0.f14910q.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, zM));
        if (C0628t2.f402f.d) {
            this.f14790j0.postDelayed(new RunnableC0648x2(this, 16), 100L);
        }
        if (i10 == 223) {
            int i12 = 0;
            if (!C3290b.Z()) {
                ArrayList arrayList = new ArrayList();
                int i13 = com.android.camera.module.L.f15593a;
                String strValueOf = String.valueOf(Eh.a.g());
                Log.d("ExtraTopConfigUtils", N2.g("getWaterExtraItemBuilder: currentValue > ", strValueOf), new Object[0]);
                d0.h hVar = (d0.h) Z.a.g().v(d0.h.class);
                hVar.setComponentValue(i13, strValueOf);
                g.a aVar2 = new g.a();
                aVar2.f27827a = 184;
                aVar2.d = new Fc.a(hVar, 10);
                arrayList.add(new r2.g(aVar2));
                this.f14782f0 = new ExtraAdapter(getContext(), arrayList, this, this, this, 0);
                this.f14782f0.f14689k = aVar.m();
                ((SimpleItemAnimator) this.f14806r0.getItemAnimator()).setSupportsChangeAnimations(false);
                this.f14806r0.setAdapter(this.f14782f0);
                int integer = getResources().getInteger(R.integer.e2t);
                GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), integer);
                gridLayoutManager.setSpanSizeLookup(new E(this, integer));
                this.f14806r0.setLayoutManager(gridLayoutManager);
                this.f14806r0.setFocusable(false);
            }
            String str = this.TAG;
            StringBuilder sb2 = new StringBuilder("initTopExtraMenu: zfkkkkkkkk > ");
            sb2.append(this.f14804q0 == null);
            Log.d(str, sb2.toString(), new Object[0]);
            final X x2 = this.f14785h;
            RecyclerView recyclerView = this.f14804q0;
            final Context context = getContext();
            x2.f14883a = this;
            if (C3290b.Z()) {
                GridLayoutManager gridLayoutManager2 = new GridLayoutManager(context, 2);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new F2.g(R.drawable.ic_watermark_top_icon_none_simple, context.getString(R.string.gep), "watermark_off", "watermark_off", (com.xiaomi.cam.watermark.b) null));
                C3012E c3012e = C3012E.f26691a;
                if (C3012E.f26701n) {
                    c3012e.r();
                }
                ((ArrayList) c3012e.h()).forEach(new L9.c(i11, arrayList2));
                if (!L9.r.c()) {
                    Log.d("WatermarkTopMenu", "initWatermarkAdapterSimple: watermark " + c3012e.a().G() + " is on, but not support, turn off it.", new Object[0]);
                    C3012E.b(false);
                }
                x2.f14884c = new WatermarkTopSimpleAdapter(context, arrayList2);
                recyclerView.setLayoutManager(gridLayoutManager2);
                recyclerView.setAdapter(x2.f14884c);
            } else {
                Location locationB = q3.b.j().f27599a.b();
                if (locationB != null) {
                    x2.f14887h = C2972a.d(locationB);
                    kotlin.jvm.internal.l.f(context, "context");
                    String str2 = g.c.f3288a.f3280a;
                    kotlin.jvm.internal.l.e(str2, "getLocationAddress(...)");
                    Log.d("LocationUtil", "getNormalLocationAddress: address is ".concat(str2), new Object[0]);
                    x2.f14888i = str2;
                    Log.d("WatermarkTopMenu", "getLocationData->Latlng:" + x2.f14887h + ", address:" + x2.f14888i, new Object[0]);
                } else {
                    Log.d("WatermarkTopMenu", "getLocationData->currentLocation is null", new Object[0]);
                }
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
                final ArrayList arrayList3 = new ArrayList();
                C3012E c3012e2 = C3012E.f26691a;
                if (C3012E.f26701n) {
                    c3012e2.r();
                }
                final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                kotlin.jvm.internal.l.f(context, "context");
                x2.f14889j = N3.d.c() && q3.b.h(context) && com.android.camera.data.data.o.Y();
                ((ArrayList) c3012e2.h()).forEach(new Consumer() { // from class: com.android.camera.fragment.top.S
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        String str3;
                        final X x6 = x2;
                        x6.getClass();
                        for (final com.xiaomi.cam.watermark.b bVar : ((C3009B) obj).b) {
                            if (bVar.l().f28812c.f30042h && L9.r.d(bVar)) {
                                C1345e.a(bVar, x6.f14889j);
                                Log.d("WatermarkTopMenu", "initWmEffectedImage->isAllowShowLocation->" + x6.f14889j, new Object[0]);
                                boolean zEquals = bVar.o().equals("location_address_list");
                                final Context context2 = context;
                                n9.I i14 = bVar.f18248f;
                                if (zEquals) {
                                    int iJ = i14.j();
                                    if (iJ >= 1) {
                                        String strD = C1345e.d(iJ, true);
                                        if (x6.f14889j) {
                                            bVar.P(context2, iJ, strD);
                                        } else {
                                            bVar.h(false);
                                        }
                                    }
                                } else if (x6.f14889j) {
                                    bVar.Q(context2, x6.f14887h, x6.f14888i);
                                } else {
                                    bVar.h(false);
                                }
                                C1344d.a aVar3 = x6.d;
                                if (aVar3 != null) {
                                    bVar.N(aVar3.f11348a, "1/1000", aVar3.b, 200);
                                }
                                String str4 = x6.e;
                                if (str4 != null && (str3 = x6.f14885f) != null) {
                                    bVar.Y(str4, str3);
                                }
                                bVar.a0(x6.f14886g);
                                if (bVar.y()) {
                                    i14.o().forEach(new BiConsumer() { // from class: com.android.camera.fragment.top.T
                                        @Override // java.util.function.BiConsumer
                                        public final void accept(Object obj2, Object obj3) {
                                            String str5 = (String) obj2;
                                            String str6 = (String) obj3;
                                            X x10 = x6;
                                            x10.getClass();
                                            String strSubstring = str5.substring(str5.lastIndexOf(95) + 1);
                                            com.xiaomi.cam.watermark.b bVar2 = bVar;
                                            bVar2.W(strSubstring, str6);
                                            C1344d.a aVar4 = x10.d;
                                            if (aVar4 != null && str6.equals("exif")) {
                                                bVar2.T(aVar4.f11348a, 200, strSubstring, "1/1000", aVar4.b);
                                            }
                                            if (str6.equals("time")) {
                                                bVar2.X(x10.f14886g, strSubstring);
                                            } else if (str6.equals("custom_text")) {
                                                bVar2.S(context2, strSubstring, bVar2.f18248f.n(strSubstring));
                                            }
                                        }
                                    });
                                    final String str5 = x6.f14887h;
                                    final String str6 = x6.f14888i;
                                    i14.o().forEach(new BiConsumer() { // from class: com.android.camera.fragment.top.U
                                        @Override // java.util.function.BiConsumer
                                        public final void accept(Object obj2, Object obj3) {
                                            String str7 = (String) obj2;
                                            String str8 = (String) obj3;
                                            X x10 = x6;
                                            x10.getClass();
                                            String strSubstring = str7.substring(str7.lastIndexOf(95) + 1);
                                            boolean z4 = x10.f14889j;
                                            com.xiaomi.cam.watermark.b bVar2 = bVar;
                                            if (z4) {
                                                bVar2.U(context2, strSubstring, str5, str6);
                                            } else if (str8.equals("off") || str8.equals("location_latlng") || str8.equals("location_address")) {
                                                bVar2.i(strSubstring, false);
                                            }
                                        }
                                    });
                                }
                                Bitmap bitmapT = bVar.t(context2);
                                if (bitmapT != null) {
                                    Log.d("WatermarkTopMenu", "initWatermarkAdapter: name > ".concat(bVar.G()), new Object[0]);
                                    F2.g gVar = new F2.g(bitmapT, bVar.G(), bVar.z(), bVar.z(), bVar);
                                    if (bVar.z().equals(C3012E.f26691a.a().z())) {
                                        gVar.f2657a = true;
                                        atomicBoolean.set(false);
                                    }
                                    arrayList3.add(gVar);
                                }
                            }
                        }
                    }
                });
                boolean z4 = atomicBoolean.get();
                boolean zM2 = aVar.m();
                Bitmap bitmapB = C1343c.b(context, zM2 ? R.drawable.wm_image_menu_icon_more_black : R.drawable.wm_image_menu_icon_more_normal);
                if (bitmapB != null) {
                    Bitmap bitmapA = C1343c.a(bitmapB, context.getResources().getDimensionPixelSize(R.dimen.e03), context.getResources().getDimensionPixelSize(R.dimen.e02), context.getColor(zM2 ? R.color.alpha12_black : R.color.white_alpha_12));
                    String string = context.getString(R.string.et4);
                    F2.g gVar = new F2.g(bitmapA, string, string, (String) null, (com.xiaomi.cam.watermark.b) null);
                    arrayList3.add(gVar);
                    gVar.b = true;
                    if (z4) {
                        gVar.f2657a = true;
                    }
                }
                WatermarkTopAdapter watermarkTopAdapter = new WatermarkTopAdapter();
                watermarkTopAdapter.f15071a = x2;
                watermarkTopAdapter.b = arrayList3;
                watermarkTopAdapter.f15072c = context;
                watermarkTopAdapter.d = recyclerView;
                if (com.android.camera.data.data.h.V0()) {
                    H2.g gVar2 = g.c.f3288a;
                    gVar2.e("WatermarkTopAdapter", watermarkTopAdapter);
                    gVar2.d();
                }
                x2.b = watermarkTopAdapter;
                recyclerView.setLayoutManager(linearLayoutManager);
                recyclerView.setAdapter(x2.b);
                WatermarkTopAdapter watermarkTopAdapter2 = x2.b;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList4 = watermarkTopAdapter2.b;
                    if (i14 >= arrayList4.size()) {
                        break;
                    }
                    if (((F2.g) arrayList4.get(i14)).f2657a) {
                        i12 = i14;
                        break;
                    }
                    i14++;
                }
                recyclerView.scrollToPosition(i12);
                X.a aVar3 = new X.a(x2, context);
                x2.f14892m = aVar3;
                x2.f14891l.post(aVar3);
            }
            this.f14792k0.setText(R.string.gi0);
            C3012E c3012e3 = C3012E.f26691a;
            vi(C3012E.f());
        } else if (i10 == 225) {
            ArrayList arrayListH = C3215e.h();
            GridLayoutManager gridLayoutManager3 = new GridLayoutManager(getContext(), this.f14765V0);
            ExtraAdapter extraAdapter = new ExtraAdapter(getContext(), arrayListH, this, this, this, 0);
            this.f14784g0 = extraAdapter;
            extraAdapter.f14689k = zM;
            gridLayoutManager3.setSpanSizeLookup(new b());
            this.f14792k0.setText(R.string.gb_);
            this.f14804q0.setLayoutManager(gridLayoutManager3);
            this.f14804q0.setAdapter(this.f14784g0);
        }
        Pi();
    }

    public final void Zh() {
        boolean zEquals = com.android.camera.data.data.c.VALUE_ON.equals(((d0.d) Z.a.g().v(d0.d.class)).getComponentValue(this.mCurrentMode));
        TimerBurstSeekBar timerBurstSeekBar = this.f14754L0;
        Context context = Global.getContext();
        int i10 = Sb.b.white_alpha_12;
        context.getColor(i10);
        int[] iArr = X.i.b;
        int iC = com.android.camera.data.data.s.c();
        float fO = com.android.camera.data.data.v.o("pref_camera_timer_burst_interval");
        I2.p pVar = new I2.p(this, 4);
        Y.a aVar = Y.a.f10219f;
        int i11 = aVar.m() ? R.style.h4g : R.style.h4f;
        Typeface typefaceB = C2634a.b();
        int iX = zEquals ? com.android.camera.data.data.o.x() : getResources().getColor(R.color.white_alpha_12, null);
        i iVar = new i();
        InterfaceC3137c seekBarValueListener = (InterfaceC3137c) Z.a.g().v(s4.e.class);
        kotlin.jvm.internal.l.f(seekBarValueListener, "seekBarValueListener");
        timerBurstSeekBar.setSeekBarConfig(new C3136b(iArr, iC, 0, fO, 1, pVar, false, i11, typefaceB, iX, true, false, iVar, seekBarValueListener));
        int iD = com.android.camera.data.data.s.d() / 10;
        TimerBurstSeekBar timerBurstSeekBar2 = this.f14755M0;
        Global.getContext().getColor(i10);
        int[] iArr2 = X.i.f9982a;
        float fO2 = com.android.camera.data.data.v.o("pref_camera_timer_burst_total_count");
        A.O o10 = new A.O();
        int i12 = aVar.m() ? R.style.h4g : R.style.h4f;
        Typeface typefaceB2 = C2634a.b();
        int iX2 = zEquals ? com.android.camera.data.data.o.x() : getResources().getColor(R.color.white_alpha_12, null);
        j jVar = new j();
        InterfaceC3137c seekBarValueListener2 = (InterfaceC3137c) Z.a.g().v(s4.e.class);
        kotlin.jvm.internal.l.f(seekBarValueListener2, "seekBarValueListener");
        timerBurstSeekBar2.setSeekBarConfig(new C3136b(iArr2, iD, 0, fO2, 10, o10, true, i12, typefaceB2, iX2, true, false, jVar, seekBarValueListener2));
    }

    @Override // V3.j1
    public final void a5(float f10) {
        this.f14756N0.setAlpha(f10);
    }

    public boolean ah() {
        return (this.f14759Q0 || Mc()) ? false : true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(6, new int[0]);
        bVar.a(2, new int[0]);
        bVar.a(4, new int[0]);
        bVar.a(7, new int[0]);
        bVar.a(21, new int[0]);
        if (C3290b.Y()) {
            bVar.a(1, 241);
            bVar.a(11, new int[0]);
        }
    }

    @Override // X3.a
    public final boolean dismiss(int i10, int i11) {
        if (i11 == 7) {
            return onBackEvent(7);
        }
        return onBackEvent(i10 == 4 ? 3 : 6);
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final o3.k getFeatureUIAnimator(boolean z4, int i10) {
        if (i10 == 21) {
            return null;
        }
        if (z4) {
            k.b bVar = new k.b();
            bVar.f27082c = 1.0f;
            bVar.d = 0.0f;
            bVar.f27083f = 8;
            bVar.e = 50L;
            return new o3.k(bVar);
        }
        k.b bVar2 = new k.b();
        bVar2.e = 300L;
        bVar2.f27082c = 0.0f;
        bVar2.d = 1.0f;
        bVar2.f27083f = 0;
        return new o3.k(bVar2);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.edt;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @SuppressLint({"ClickableViewAccessibility"})
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14773a = Xb.I.b(getContext());
        this.f14774a0 = (ViewGroup) view.findViewById(R.id.top_menu_root);
        this.f14777c = (RecyclerView) view.findViewById(R.id.top_menu_recyclerview);
        this.f14776b0 = (BlurBackgroundView) view.findViewById(R.id.top_menu_blur_background);
        this.f14758P0 = new GestureDetector(getContext(), this.f14772Z0);
        this.f14777c.setOnTouchListener(new View.OnTouchListener() { // from class: com.android.camera.fragment.top.t
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f14942a.onTouch(view2, motionEvent);
            }
        });
        this.f14777c.addOnScrollListener(this.f14775a1);
        this.f14771Z = (FrameLayout) view.findViewById(R.id.top_menu);
        this.f14778c0 = (ShapeBackGroundView) view.findViewById(R.id.top_menu_background);
        Y.a aVar = Y.a.f10219f;
        Ei(!aVar.b);
        this.f14778c0.setChangeColor(aVar.m());
        this.f14813v0 = (LinearLayout) view.findViewById(R.id.layout_shutter_style_menu);
        this.f14817x0 = (TextView) view.findViewById(R.id.shutter_style_title);
        ImageView imageView = (ImageView) view.findViewById(R.id.shutter_style_back);
        this.f14815w0 = imageView;
        M.i.n(imageView);
        this.f14815w0.setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.shutter_style_recyclerview);
        this.f14808s0 = recyclerView;
        recyclerView.setOnTouchListener(new View.OnTouchListener() { // from class: com.android.camera.fragment.top.t
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f14942a.onTouch(view2, motionEvent);
            }
        });
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.layout_burst_menu);
        this.f14795m = linearLayout;
        linearLayout.setOnClickListener(null);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.iv_timer_burst_back);
        this.f14797n = imageView2;
        imageView2.setOnClickListener(this);
        this.f14750H0 = (TextView) view.findViewById(R.id.tv_shot_interval);
        this.f14751I0 = (TextView) view.findViewById(R.id.tv_shot_count);
        this.f14752J0 = (TextView) view.findViewById(R.id.tv_shot_count_dot);
        this.f14753K0 = (TextView) view.findViewById(R.id.tv_shot_count_infinity);
        this.f14754L0 = (TimerBurstSeekBar) view.findViewById(R.id.csb_interval);
        TimerBurstSeekBar timerBurstSeekBar = (TimerBurstSeekBar) view.findViewById(R.id.csb_count);
        this.f14755M0 = timerBurstSeekBar;
        timerBurstSeekBar.setVisibility(0);
        this.f14756N0 = view.findViewById(R.id.ll_shot_count);
        this.f14757O0 = view.findViewById(R.id.ll_shot_interval);
        RecyclerView recyclerView2 = (RecyclerView) view.findViewById(R.id.config_extra_timerburst_recyclerview);
        this.d = recyclerView2;
        recyclerView2.setOnTouchListener(new View.OnTouchListener() { // from class: com.android.camera.fragment.top.t
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f14942a.onTouch(view2, motionEvent);
            }
        });
        this.f14769Y = (MenuExpendViewMM) view.findViewById(R.id.top_menu_expand_view);
        this.e = new MenuExpendAnimationComponentMM();
        if (C3290b.T() || C3290b.X()) {
            this.f14788i0 = (LinearLayout) view.findViewById(R.id.layout_watermark_simple);
        } else {
            this.f14788i0 = (LinearLayout) view.findViewById(R.id.layout_watermark_standard);
        }
        this.f14792k0 = (TextView) this.f14788i0.findViewById(R.id.atv_top_extra_menu_title);
        this.f14785h = new X();
        this.f14804q0 = (RecyclerView) this.f14788i0.findViewById(R.id.config_top_extra_menu_recyclerview);
        this.f14806r0 = (RecyclerView) this.f14788i0.findViewById(R.id.config_extra_watermark_switch_recyclerview);
        ImageView imageView3 = (ImageView) this.f14788i0.findViewById(R.id.iv_top_extra_menu_back);
        this.f14790j0 = imageView3;
        M.i.n(imageView3);
        this.f14790j0.setOnClickListener(this);
        this.f14794l0 = new Y(this, this.f14788i0);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.layout_fast_motion_menu);
        this.f14799o = linearLayout2;
        linearLayout2.setOnClickListener(null);
        ImageView imageView4 = (ImageView) view.findViewById(R.id.iv_fast_motion_back);
        this.f14801p = imageView4;
        imageView4.setOnClickListener(this);
        this.f14805r = (TextView) view.findViewById(R.id.tv_motion_duration);
        this.f14807s = (TextView) view.findViewById(R.id.tv_motion_speed);
        this.f14809t = (TimerBurstSeekBar) view.findViewById(R.id.csb_speed);
        TimerBurstSeekBar timerBurstSeekBar2 = (TimerBurstSeekBar) view.findViewById(R.id.csb_duration);
        this.f14811u = timerBurstSeekBar2;
        timerBurstSeekBar2.setVisibility(0);
        this.f14814w = view.findViewById(R.id.ll_motion_speed);
        this.f14816x = view.findViewById(R.id.ll_motion_duration);
        RecyclerView recyclerView3 = (RecyclerView) view.findViewById(R.id.config_extra_fastmotion_recyclerview);
        this.f14803q = recyclerView3;
        recyclerView3.setOnTouchListener(new View.OnTouchListener() { // from class: com.android.camera.fragment.top.t
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f14942a.onTouch(view2, motionEvent);
            }
        });
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // androidx.fragment.app.Fragment, V3.InterfaceC1069f0
    public final boolean isShowing() {
        return this.f14787i;
    }

    public final void mf(final int i10, boolean z4, boolean z7) {
        g gVar;
        if (this.f14777c.getVisibility() == 0 || z7 || this.f14789j || this.f14798n0 || this.f14800o0 || this.f14764V) {
            g gVar2 = new g(z7);
            Folme.clean(this.f14771Z, this.f14778c0);
            if (!z7) {
                AnimState animState = new AnimState("fromScale");
                ViewProperty viewProperty = ViewProperty.TRANSLATION_Y;
                AnimState animStateAdd = animState.add(viewProperty, 0.0d);
                ViewProperty viewProperty2 = ViewProperty.SCALE_X;
                AnimState animStateAdd2 = animStateAdd.add(viewProperty2, 1.0d);
                AnimState animStateAdd3 = new AnimState("toScale").add(viewProperty, -getResources().getDimensionPixelSize(R.dimen.dp0)).add(viewProperty2, 0.9d);
                AnimState animState2 = new AnimState("fromAlpha");
                ViewProperty viewProperty3 = ViewProperty.ALPHA;
                Folme.useAt(this.f14771Z, this.f14778c0, this.f14776b0).state().fromTo(animStateAdd2, animStateAdd3, new AnimConfig().setEase(-2, 0.9f, 0.3f)).fromTo(animState2.add(viewProperty3, 1.0d), K2.j.k("toAlpha", viewProperty3, 0.0d), new AnimConfig().setEase(6, 200.0f).addListeners(new h()));
                return;
            }
            if (z4) {
                ShapeBackGroundView shapeBackGroundView = this.f14778c0;
                int i11 = this.f14819y0;
                int menuBgRadius = MiThemeCompat.getImpl().getOperationNewTopMenu().getMenuBgRadius(getContext());
                ValueAnimator valueAnimator = shapeBackGroundView.f16580p;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                shapeBackGroundView.d = i11;
                shapeBackGroundView.b = menuBgRadius;
                shapeBackGroundView.e.setAlpha(204);
                shapeBackGroundView.invalidate();
                this.f14771Z.setVisibility(0);
                AnimState animState3 = new AnimState("fromScale");
                ViewProperty viewProperty4 = ViewProperty.TRANSLATION_Y;
                AnimState animStateAdd4 = animState3.add(viewProperty4, -getResources().getDimensionPixelSize(R.dimen.dp0));
                ViewProperty viewProperty5 = ViewProperty.SCALE_X;
                AnimState animStateAdd5 = animStateAdd4.add(viewProperty5, this.mCurrentMode == 229 ? 1.0d : 0.8999999761581421d);
                AnimState animStateAdd6 = K2.j.k("toScale", viewProperty4, 0.0d).add(viewProperty5, 1.0d);
                AnimState animState4 = new AnimState("fromAlpha");
                ViewProperty viewProperty6 = ViewProperty.ALPHA;
                Folme.useAt(this.f14771Z, this.f14778c0, this.f14776b0).state().fromTo(animStateAdd5, animStateAdd6, new AnimConfig().setEase(-2, 0.9f, 0.3f)).fromTo(animState4.add(viewProperty6, 0.0d), K2.j.k("toAlpha", viewProperty6, 1.0d), new AnimConfig().setEase(6, 300.0f));
                return;
            }
            final int topVerticalOffset = this.f14778c0.getTopVerticalOffset();
            int i12 = C3290b.Q() ? 0 : 300;
            this.f14778c0.setIsNeedDividingLine(ah());
            ShapeBackGroundView shapeBackGroundView2 = this.f14778c0;
            int menuBgRadius2 = MiThemeCompat.getImpl().getOperationNewTopMenu().getMenuBgRadius(getContext());
            int i13 = this.f14819y0;
            shapeBackGroundView2.a();
            if (shapeBackGroundView2.f16584t == i10) {
                shapeBackGroundView2.invalidate();
                gVar = gVar2;
            } else {
                int i14 = shapeBackGroundView2.d;
                shapeBackGroundView2.b = menuBgRadius2;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                shapeBackGroundView2.f16580p = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(i12);
                C0542c0.p(shapeBackGroundView2.f16580p);
                gVar = gVar2;
                shapeBackGroundView2.f16580p.addListener(gVar);
                shapeBackGroundView2.f16580p.addUpdateListener(new g0(shapeBackGroundView2, topVerticalOffset, i10, i14, i13));
                shapeBackGroundView2.f16580p.start();
            }
            ValueAnimator valueAnimator2 = this.f14786h0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f14786h0.cancel();
                this.f14786h0 = null;
            }
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f14786h0 = valueAnimatorOfFloat2;
            valueAnimatorOfFloat2.setDuration(i12);
            C0542c0.p(this.f14786h0);
            this.f14786h0.addListener(gVar);
            final FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14776b0.getLayoutParams();
            this.f14786h0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.camera.fragment.top.x
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    FragmentTopMenu.We(this.f14948a, layoutParams, topVerticalOffset, i10, valueAnimator3);
                }
            });
            this.f14786h0.start();
        }
    }

    public final void mi() {
        Log.d(this.TAG, "requestLocationPermission: ", new Object[0]);
        this.f14802p0 = true;
        Camera camera = (Camera) getActivity();
        Ue.a aVar = new Ue.a(this);
        ArrayList arrayListE = N3.d.e(N3.d.f(N3.d.b));
        if (arrayListE.isEmpty()) {
            return;
        }
        if (N3.d.k()) {
            for (int i10 = 0; i10 < arrayListE.size(); i10++) {
                if (N3.d.g((String) arrayListE.get(i10)) == -1) {
                    aVar.T("pref_camera_recordlocation_key");
                    return;
                }
            }
        }
        Log.i("PermissionManager", "requestCameraPermissions(), user check", new Object[0]);
        L3.l.g().b(L3.a.f4673d0, L3.a.f4676f0, L3.a.f4674e0);
        camera.requestPermissions((String[]) arrayListE.toArray(new String[arrayListE.size()]), 101);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        sf();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (i10 == 5) {
            if (Y.a.f10219f.b) {
                Mi();
                return;
            }
            return;
        }
        int i12 = this.mCurrentMode;
        int i13 = this.mResetType;
        if (i13 != 64 && (i13 & 256) != 256 && i13 != 16 && i13 != 512) {
            i13 = 2;
        }
        provideAnimateElement(i12, null, i13);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        if (!C3294f.s()) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.t0();
            C0491 c0491 = c3593b.e;
            c0491.getClass();
            if ((c0491 instanceof C0471) && C3594c.d()) {
                InterfaceC1065d0.impl().ifPresent(new P.a(16));
            }
        }
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c()) {
            onBackEvent(10);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @SuppressLint({"NotifyDataSetChanged"})
    public final void notifyThemeChanged(int i10, int i11) {
        Mi();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 != 110 || intent == null) {
            return;
        }
        ActivityBase activityBase = (ActivityBase) getActivity();
        if (activityBase.aj()) {
            return;
        }
        C2329b c2329b = C2329b.C0298b.f21989a;
        FragmentActivity activity = getActivity();
        Uri data = intent.getData();
        c2329b.f21988a = new f();
        Intent intent2 = new Intent();
        intent2.putExtra("key_select_img_uri", data.toString());
        intent2.setClass(activity, ImageCropActivity.class);
        activity.startActivity(intent2);
        activityBase.yh(M9.c.f5197h);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (C3290b.P()) {
            InterfaceC1065d0.impl().ifPresent(new C1527n(2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x00b6  */
    @Override // V3.Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onBackEvent(int i10) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3;
        LinearLayout linearLayout4;
        boolean z4 = false;
        if (i10 == 3 || i10 == 6 || i10 == 1 || i10 == 4 || i10 == 8) {
            this.f14802p0 = false;
        }
        if (!isHidden() && this.f14787i && !this.f14802p0 && !this.e.isExpendAnimRunning()) {
            boolean z7 = i10 == 6 || i10 == 7 || i10 == 2 || i10 == 1;
            if (ti() && z7) {
                return true;
            }
            boolean z10 = i10 == 8 || i10 == 10 || !this.f14791k;
            RecyclerView recyclerView = this.f14777c;
            if ((recyclerView != null && recyclerView.getVisibility() == 0) || (((linearLayout = this.f14795m) != null && linearLayout.getVisibility() == 0 && z10) || (((linearLayout2 = this.f14788i0) != null && linearLayout2.getVisibility() == 0 && z10) || (((linearLayout3 = this.f14813v0) != null && linearLayout3.getVisibility() == 0 && z10) || ((linearLayout4 = this.f14799o) != null && linearLayout4.getVisibility() == 0 && z10))))) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        if (!this.f14787i) {
                            return false;
                        }
                        Cf(6, false);
                    } else if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 6) {
                                if (i10 == 7 || !this.f14787i) {
                                    return false;
                                }
                                Cf(5, true);
                            }
                        } else {
                            if (!this.f14787i) {
                                return false;
                            }
                            Cf(4, true);
                        }
                    } else {
                        if (!this.f14787i) {
                            return false;
                        }
                        Cf(3, true);
                    }
                } else {
                    if (!this.f14787i) {
                        return false;
                    }
                    if (this.f14789j) {
                        zi();
                        this.f14779d0.f14686h = getDegree();
                        this.f14779d0.notifyDataSetChanged();
                        return true;
                    }
                    if (this.f14798n0 || this.f14796m0) {
                        Ai();
                        return true;
                    }
                    if (this.f14800o0) {
                        Ci();
                        return true;
                    }
                    if (this.f14764V) {
                        yi();
                        this.f14779d0.f14686h = getDegree();
                        this.f14779d0.notifyDataSetChanged();
                        return true;
                    }
                    if (this.mCurrentMode == 164 && ((Boolean) InterfaceC1097u.impl().map(new A3.H(12)).orElse(Boolean.FALSE)).booleanValue()) {
                        return false;
                    }
                    Cf(1, false);
                }
                this.f14787i = false;
                Optional<InterfaceC1086o> optionalImpl = InterfaceC1086o.impl();
                if (optionalImpl.isPresent()) {
                    optionalImpl.get().Bc();
                    optionalImpl.get().Uf();
                }
                Y.a aVar = Y.a.f10219f;
                int i11 = this.mCurrentMode;
                aVar.getClass();
                Y.a.n(i11, false, false, false, false);
                LogU.i(this.TAG, "onBackEvent ShowTopMenu:" + this.f14787i);
                j1.A9();
                if (!this.f14787i && i10 != 3) {
                    f1.impl().ifPresent(new C0725s0(z4, 3));
                    if (this.f14789j) {
                        Di();
                    }
                    this.f14789j = false;
                    this.f14798n0 = false;
                    this.f14796m0 = false;
                    this.f14800o0 = false;
                    this.f14777c.setVisibility(8);
                    this.f14776b0.setVisibility(8);
                    this.f14795m.setVisibility(8);
                    rf();
                    this.f14813v0.setVisibility(8);
                    this.f14799o.setVisibility(8);
                    if (this.f14764V) {
                        this.f14764V = false;
                        V3.B.impl().ifPresent(new a2.e(12));
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public final void onClick(View view) {
        LogU.i(this.TAG, "top menu onclick");
        if (!isEnableClick() || this.f14761S0) {
            return;
        }
        switch (view.getId()) {
            case R.id.iv_fast_motion_back /* 2131428399 */:
                if (this.f14764V) {
                    LogU.i(this.TAG, "onClick fast motion back");
                    yi();
                    this.f14779d0.f14686h = getDegree();
                    this.f14779d0.notifyDataSetChanged();
                }
                break;
            case R.id.iv_timer_burst_back /* 2131428417 */:
                if (this.f14789j) {
                    LogU.i(this.TAG, "onClick timer burst back");
                    zi();
                    this.f14779d0.f14686h = getDegree();
                    this.f14779d0.notifyDataSetChanged();
                }
                break;
            case R.id.iv_top_extra_menu_back /* 2131428419 */:
                if (this.f14798n0 || this.f14796m0) {
                    LogU.i(this.TAG, "onClick watermark or shoot style back ;  mIsShowTopWatermarkMenu: " + this.f14798n0 + " mIsShowTopShootStyleMenu: " + this.f14796m0);
                    Ai();
                }
                break;
            case R.id.shutter_style_back /* 2131429266 */:
                if (this.f14800o0) {
                    LogU.i(this.TAG, "onClick custom shutter style back");
                    Ci();
                    this.f14779d0.f14686h = getDegree();
                    this.f14779d0.notifyDataSetChanged();
                }
                break;
            default:
                D0 d0A = D0.a();
                if (d0A != null && d0A.isExpanded()) {
                    d0A.Sf(true);
                    LogU.i(this.TAG, "onClick: moreModePopup shrinking");
                } else {
                    InterfaceC1108z0 interfaceC1108z0A = InterfaceC1108z0.a();
                    if (d0A != null && interfaceC1108z0A.S2()) {
                        LogU.i(this.TAG, "onClick: mode changing");
                    } else if (Z3.a.b()) {
                        LogU.i(this.TAG, "onClick: isDoingAction");
                    } else if (this.f14787i) {
                        int iFindFirstCompletelyVisibleItemPosition = ((GridLayoutManager) this.f14777c.getLayoutManager()).findFirstCompletelyVisibleItemPosition();
                        int iFindLastCompletelyVisibleItemPosition = ((GridLayoutManager) this.f14777c.getLayoutManager()).findLastCompletelyVisibleItemPosition();
                        int childAdapterPosition = this.f14777c.getChildAdapterPosition(view);
                        if (iFindFirstCompletelyVisibleItemPosition > childAdapterPosition) {
                            this.b = true;
                            this.f14770Y0 = view;
                            this.f14777c.smoothScrollToPosition(0);
                        } else if (iFindLastCompletelyVisibleItemPosition >= childAdapterPosition) {
                            this.b = false;
                            this.f14770Y0 = null;
                            zh(view);
                        } else {
                            this.b = true;
                            this.f14770Y0 = view;
                            RecyclerView recyclerView = this.f14777c;
                            recyclerView.smoothScrollToPosition(recyclerView.getAdapter().getItemCount() - 1);
                        }
                    }
                }
                break;
        }
    }

    @Override // V3.j1
    public final void onConfigItemsUpdate() {
        Log.d(this.TAG, "onConfigItemsUpdate: ", new Object[0]);
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Y y10 = this.f14794l0;
        if (y10 != null) {
            y10.f14902i = null;
            y10.f14906m = null;
            y10.f14905l = null;
            y10.f14901h = null;
            y10.e = null;
            y10.f14900g = null;
            y10.f14899f = null;
            y10.d = null;
            this.f14794l0 = null;
        }
        X x2 = this.f14785h;
        if (x2 != null) {
            x2.b();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        InterfaceC1065d0.impl().ifPresent(new i1(12));
        e1.impl().ifPresent(new a2.i(8));
    }

    @Override // com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public final void lambda$exclusiveRequest$1(boolean z4) {
        V3.H.impl().ifPresent(new C0558f1(25));
        if (this.f14768X0 == X.h.f9972a || ((Boolean) a1.impl().map(new C0665b0(12)).orElse(Boolean.FALSE)).booleanValue()) {
            return;
        }
        a4.d.impl().ifPresent(new V1.v(16));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0159  */
    @Override // com.android.camera2.compat.theme.custom.mm.top.MenuExpandAdapterMM.ExpandListener
    @SuppressLint({"NonConstantResourceId"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onExpandValueChange(com.android.camera.data.data.c cVar, final String str, final String name, int i10) {
        byte b4 = 0;
        int i11 = 3;
        int i12 = 1;
        int i13 = 2;
        if (!isEnableClick()) {
            LogU.i(this.TAG, "expandValueChange isEnableClick = false");
            return;
        }
        W0 w0A = Z.a.a();
        if (str != null && name != null && str.equals(name)) {
            ti();
            LogU.i(this.TAG, "expandValueChange same value");
            return;
        }
        if (Z3.a.b()) {
            LogU.i(this.TAG, "expandValueChange isDoingAction");
            return;
        }
        LogU.i(this.TAG, "expandValueChange configItem ：" + i10 + " oldValue：" + str + " newValue: " + name);
        String str2 = "none";
        switch (cVar.getDisplayTitleString()) {
            case R.string.f3a /* 2132017839 */:
                G4.a.f("attr_beauty_type", "female".equals(name) ? "classic" : "texture", "click", "none");
                V3.B.impl().ifPresent(new C0716p(name, 3));
                break;
            case R.string.fep /* 2132018525 */:
                G4.a.d(cVar.getKey(this.mCurrentMode), "attr_color_type", name.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? "vivid" : "classic");
                V3.B.impl().ifPresent(new A3.N0(name, i13));
                break;
            case R.string.fym /* 2132019652 */:
                V3.B.impl().ifPresent(new A3.M(name, str));
                break;
            case R.string.g67 /* 2132020101 */:
                G4.a.d(cVar.getKey(this.mCurrentMode), "auto_exposure", name);
                V3.B.impl().ifPresent(new C0716p(name, 4));
                e1.impl().ifPresent(new i1(11));
                break;
            case R.string.g6y /* 2132020170 */:
                ((C2291D) Z.a.i().v(C2291D.class)).f21751a = str;
                G4.a.a("super_eis_pro", "click", name);
                V3.B.impl().ifPresent(new A3.N(name, i11));
                e1.impl().ifPresent(new V1.x(15));
                break;
            case R.string.g94 /* 2132020259 */:
                if (!str.equals(name)) {
                    Y.a aVar = Y.a.f10219f;
                    int i14 = this.mCurrentMode;
                    aVar.getClass();
                    Y.a.n(i14, false, false, false, false);
                }
                G4.a.f("attr_flash_mode", C1426a.e(name), null, "panel_menu");
                final boolean zR = ((b0.F) w0A.v(b0.F.class)).r(this.mCurrentMode, str, name);
                if (zR) {
                    e1.impl().ifPresent(new C1528o(i12));
                }
                V3.B.impl().ifPresent(new Consumer() { // from class: com.android.camera.fragment.top.w
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ((V3.B) obj).Nh(str, name, zR);
                    }
                });
                c1.impl().ifPresent(new B0(name, i13));
                break;
            case R.string.g9j /* 2132020290 */:
                G4.a.f("attr_hdr", name, null, "panel_menu");
                V3.B.impl().ifPresent(new C1528o(i13));
                if (((b0.D) w0A.v(b0.D.class)).C(this.mCurrentMode, name)) {
                    e1.impl().ifPresent(new Uc.b(14));
                }
                V3.B.impl().ifPresent(new V1(name, 1));
                V3.B.impl().ifPresent(new A3.M(name, i11));
                e1.impl().ifPresent(new Qc.c(19));
                break;
            case R.string.ga4 /* 2132020394 */:
                V3.B.impl().ifPresent(new C1533u(str, name));
                e1.impl().ifPresent(new Y1.d(11));
                break;
            case R.string.gbw /* 2132020553 */:
                G4.a.f("attr_video_fps", cVar.getValueDisplayStringNotFromResource(this.mCurrentMode), "click", "panel_menu");
                V3.B.impl().ifPresent(new Za.d(i10, name, 1));
                e1.impl().ifPresent(new A3.D0(i10, i13));
                break;
            case R.string.gbx /* 2132020555 */:
                G4.a.f("attr_video_quality", cVar.getValueDisplayStringNotFromResource(this.mCurrentMode), "click", "panel_menu");
                V3.B.impl().ifPresent(new C1534v(i10, name, 0));
                e1.impl().ifPresent(new c1.f(i10, 1));
                break;
            case R.string.gea /* 2132020730 */:
                cVar.setComponentValue(this.mCurrentMode, name);
                InterfaceC1083m0 interfaceC1083m0 = (InterfaceC1083m0) g.a.f8386a.c(InterfaceC1083m0.class);
                if (interfaceC1083m0 != null) {
                    interfaceC1083m0.setMaxDuration(Integer.parseInt(name));
                }
                V3.B.impl().ifPresent(new Wc.a(11));
                e1.impl().ifPresent(new P.a(14));
                break;
            case R.string.ghw /* 2132020956 */:
                if (name == null) {
                    C3012E c3012e = C3012E.f26691a;
                    C3012E.b(false);
                } else {
                    boolean zEquals = name.equals("watermark_off");
                    C3012E c3012e2 = C3012E.f26691a;
                    C3012E.b(!zEquals);
                    if (!zEquals) {
                        boolean z4 = C3593b.f29847h;
                        if (C3593b.C0436b.f29857a.e.Y1()) {
                            com.android.camera.data.data.j.r0(false);
                        }
                    }
                }
                if ("watermark_leica".equals(name)) {
                    C3012E c3012e3 = C3012E.f26691a;
                    C3012E.q(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                } else if ("watermark_regular".equals(name)) {
                    C3012E c3012e4 = C3012E.f26691a;
                    C3012E.q("6");
                }
                if (!"watermark_off".equals(name)) {
                    e0.q qVarF = Z.a.f();
                    qVarF.f();
                    qVarF.q("pref_camera_watermark_type_key", name);
                    qVarF.b();
                    V3.B.impl().ifPresent(new com.android.camera.fragment.s(5, b4));
                    String str3 = C1426a.f11683a;
                    kotlin.jvm.internal.l.f(name, "name");
                    switch (name.hashCode()) {
                        case -1580965257:
                            if (name.equals("watermark_westcoast3_evil_queen")) {
                                str2 = "evil_queen";
                            }
                            break;
                        case -1224641772:
                            name.equals("watermark_off");
                            break;
                        case -160935892:
                            if (name.equals("watermark_westcoast")) {
                                str2 = "lecia";
                            }
                            break;
                        case -62498093:
                            if (name.equals("watermark_leica")) {
                            }
                            break;
                        case 287270949:
                            if (name.equals("watermark_westcoast3_snow_white")) {
                                str2 = "snow_white";
                            }
                            break;
                        case 690545791:
                            if (name.equals("watermark_film")) {
                                str2 = "film";
                            }
                            break;
                        case 1097632449:
                            if (name.equals("watermark_regular")) {
                                str2 = "regular";
                            }
                            break;
                        case 1598236601:
                            if (name.equals("watermark_leica_100th")) {
                                str2 = "lecia_100th";
                            }
                            break;
                        case 1975030609:
                            if (name.equals("watermark_punch_in")) {
                                str2 = "punch_in";
                            }
                            break;
                    }
                    G4.a.e("attr_watermark", str2, null, "panel_menu");
                }
                break;
            default:
                if (name != null && !name.equals(str)) {
                    cVar.setComponentValue(this.mCurrentMode, name);
                }
                V3.B.impl().ifPresent(new J0(i10, name, i13));
                e1.impl().ifPresent(new C0612q0(i10, i11));
                break;
        }
        ti();
    }

    @Override // V3.j1
    public final void onFlashClick(View view) {
        b0.D d10 = (b0.D) ((C2784a.C0314a) Z.a.h()).a().v(b0.D.class);
        if (d10.getComponentValue(this.mCurrentMode).equals("108")) {
            b4.e(getActivity(), getResources().getString(R.string.f0d), false);
            return;
        }
        if (d10.isEmpty() || d10.getItems().size() < 2) {
            return;
        }
        G4.a.f("attr_feature_name", "flash_out_button", null, "none");
        if (!d10.disableUpdate()) {
            xa(d10, view, 193);
            return;
        }
        int disableReasonString = d10.getDisableReasonString();
        if (disableReasonString != 0) {
            b4.c(getActivity(), disableReasonString, false);
        }
        Log.w(this.TAG, "ignore click flash for disable update", new Object[0]);
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (!Z.a.f().O() || this.mCurrentMode == 229) {
            return true;
        }
        TopEditorHelperKt.loadTopEditor();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        AlertDialog alertDialog;
        super.onPause();
        CustomShutterAdapter customShutterAdapter = this.f14810t0;
        if (customShutterAdapter == null || (alertDialog = customShutterAdapter.f15876g) == null) {
            return;
        }
        alertDialog.dismiss();
        customShutterAdapter.f15876g = null;
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void onShot(X.h hVar) {
        super.onShot(hVar);
        this.f14768X0 = hVar;
        if (hVar == X.h.f9972a) {
            a4.d.impl().ifPresent(new com.android.camera.features.mode.capture.j(8));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f14761S0) {
            return true;
        }
        return this.f14758P0.onTouchEvent(motionEvent);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        int i12 = 1;
        super.provideAnimateElement(i10, list, i11);
        if (i11 != 2) {
            this.f14802p0 = false;
        }
        onBackEvent((i11 == 64 || i11 == 512) ? 7 : 5);
        ShapeBackGroundView shapeBackGroundView = this.f14778c0;
        if (shapeBackGroundView != null) {
            shapeBackGroundView.i(204, 1);
        }
        if (i11 == 64) {
            ExtraAdapter extraAdapter = this.f14779d0;
            extraAdapter.notifyItemRangeChanged(0, extraAdapter.b.size(), null);
            int iSf = sf();
            if (iSf <= 0 || list == null || !this.f14787i) {
                return;
            }
            this.f14745C0 = this.f14819y0 - this.f14820z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14777c.getLayoutParams();
            layoutParams.topMargin = this.f14745C0;
            this.f14777c.setLayoutParams(layoutParams);
            if (this.f14789j) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14795m.getLayoutParams();
                int i13 = this.f14819y0 - this.f14748F0;
                marginLayoutParams.topMargin = i13;
                this.f14745C0 = i13;
            }
            this.f14777c.clearAnimation();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(iSf, 0.0f);
            valueAnimatorOfFloat.setTarget(this.f14777c);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.setInterpolator(new Ui.g());
            valueAnimatorOfFloat.addUpdateListener(new V1.q(this, i12));
            valueAnimatorOfFloat.start();
            if (iSf < 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f14778c0.getLayoutParams();
                marginLayoutParams2.height = this.f14819y0;
                this.f14778c0.setLayoutParams(marginLayoutParams2);
            }
            mf(this.f14745C0, false, true);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @SuppressLint({"NotifyDataSetChanged"})
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        if (this.mCurrentMode == 229) {
            return;
        }
        MenuExpendViewMM menuExpendViewMM = this.f14769Y;
        if (menuExpendViewMM != null) {
            menuExpendViewMM.provideRotateItem(list, i10);
        }
        ExtraAdapter extraAdapter = this.f14779d0;
        if (extraAdapter != null) {
            extraAdapter.f14686h = i10;
            for (int i11 = 0; i11 < this.f14779d0.b.size(); i11++) {
                if (this.f14777c.getChildAt(i11) != null) {
                    list.add(this.f14777c.getChildAt(i11));
                    View viewFindViewById = this.f14777c.getChildAt(i11).findViewById(R.id.iv_tag_config_layout);
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
                    if (isLandScape()) {
                        layoutParams.rightMargin = getResources().getDimensionPixelSize(R.dimen.dp4) * 3;
                    } else {
                        layoutParams.rightMargin = 0;
                    }
                    viewFindViewById.setLayoutParams(layoutParams);
                }
            }
        }
        wi();
    }

    @Override // V3.j1
    @SuppressLint({"NotifyDataSetChanged"})
    public final void refreshTopMenu() {
        RecyclerView recyclerView;
        ExtraAdapter extraAdapter;
        RecyclerView recyclerView2;
        if (!this.f14787i || (recyclerView = this.f14777c) == null || recyclerView.getAdapter() == null || (extraAdapter = this.f14779d0) == null) {
            return;
        }
        extraAdapter.f14686h = getDegree();
        ExtraAdapter extraAdapter2 = this.f14779d0;
        extraAdapter2.notifyItemRangeChanged(0, extraAdapter2.b.size(), null);
        if (this.f14789j && (recyclerView2 = this.d) != null && recyclerView2.getAdapter() != null) {
            ExtraAdapter extraAdapter3 = this.f14780e0;
            if (extraAdapter3 != null) {
                extraAdapter3.notifyDataSetChanged();
                M7();
                Zh();
            }
            CustomShutterAdapter customShutterAdapter = this.f14810t0;
            if (customShutterAdapter != null) {
                customShutterAdapter.notifyDataSetChanged();
            }
        }
        MenuExpendViewMM menuExpendViewMM = this.f14769Y;
        if (menuExpendViewMM == null || menuExpendViewMM.getVisibility() != 0) {
            return;
        }
        ti();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        registerBackStack(this);
        ((S3.g) fVar).a(j1.class, this);
    }

    public final void rf() {
        WatermarkTopAdapter watermarkTopAdapter;
        LinearLayout linearLayout = this.f14788i0;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        X x2 = this.f14785h;
        if (x2 == null || (watermarkTopAdapter = x2.b) == null) {
            return;
        }
        watermarkTopAdapter.e();
    }

    public final void ri() {
        if (C3290b.V() || C3290b.Q()) {
            sf();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14778c0.getLayoutParams();
            marginLayoutParams.height = this.f14819y0;
            this.f14778c0.setLayoutParams(marginLayoutParams);
            int i10 = this.f14819y0 - this.f14820z0;
            this.f14745C0 = i10;
            this.f14778c0.setTopVerticalOffset(i10);
            this.f14778c0.setCurrentHeight(this.f14819y0);
        }
    }

    @Override // com.android.camera.ui.SlideSwitchButton.b
    public final boolean s() {
        ExtraAdapter extraAdapter;
        if (!isEnableClick() || (extraAdapter = this.f14779d0) == null) {
            return false;
        }
        int i10 = 0;
        while (true) {
            ArrayList arrayList = extraAdapter.f14684f;
            if (i10 >= arrayList.size()) {
                return !Z3.a.b();
            }
            if (((ObjectAnimator) arrayList.get(i10)).isRunning()) {
                return false;
            }
            i10++;
        }
    }

    public final int sf() {
        int i10;
        int dimensionPixelSize;
        int i11;
        int dimensionPixelSize2;
        u0 u0Var = (u0) Z.a.i().v(u0.class);
        int i12 = u0Var.b.d().top;
        C3290b.p(u0Var.b()).height();
        int dimensionPixelSize3 = this.f14759Q0 ? getResources().getDimensionPixelSize(R.dimen.dpo) : getResources().getDimensionPixelSize(R.dimen.dpe);
        int dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.dop);
        if (C3290b.P()) {
            i10 = C3290b.g(13).height();
        } else {
            if (C3290b.Q() || C3290b.V()) {
                i10 = this.f14820z0;
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dpa);
            } else {
                if (this.mCurrentMode == 164 && !C3294f.f28108n) {
                    i11 = C3294f.f28100f;
                    dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.bgp);
                } else if (C3290b.Y()) {
                    i10 = C3294f.f28100f;
                } else if (C3290b.Z()) {
                    i11 = C3294f.f28100f;
                    dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.dp2);
                } else if (C3290b.U()) {
                    boolean z4 = C3294f.f28108n;
                    boolean z7 = C3593b.f29847h;
                    i10 = C3294f.f28108n ? C3290b.p(1).bottom - dimensionPixelSize3 : (C3290b.p(0).bottom - dimensionPixelSize3) - (z4 | C3593b.C0436b.f29857a.O0() ? C3294f.i() : 0);
                } else {
                    i10 = ((C3294f.f28100f - C3290b.i()) - dimensionPixelSize3) + dimensionPixelSize4;
                    boolean z10 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.getClass();
                    if (C3594c.c()) {
                        dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.doq);
                    }
                }
                i10 = i11 - dimensionPixelSize2;
            }
            i10 += dimensionPixelSize;
        }
        this.f14819y0 = i10;
        if (C3290b.N()) {
            int i13 = this.f14819y0;
            int i14 = this.f14820z0;
            float f10 = i13 - i14;
            float f11 = 1.0f - this.f14749G0;
            int i15 = (int) (((f11 * f10) / 2.0f) + ((i14 * f11) / 2.0f) + f10);
            this.f14745C0 = i15;
            this.f14819y0 = i15 + i14;
        } else if (C3290b.P()) {
            if (this.f14789j) {
                int dimensionPixelSize5 = getResources().getDimensionPixelSize(R.dimen.c2e) + this.f14748F0;
                this.f14819y0 = dimensionPixelSize5;
                this.f14745C0 = dimensionPixelSize5 - this.f14748F0;
            } else {
                int i16 = this.f14819y0;
                int i17 = this.f14820z0;
                int iMax = Math.max((i16 - i17) - ((int) (((1.0f - this.f14749G0) * i17) / 2.0f)), 0);
                this.f14745C0 = iMax;
                this.f14819y0 = iMax + this.f14820z0;
            }
        } else if (C3290b.Y()) {
            this.f14745C0 = 0;
        } else {
            this.f14745C0 = this.f14819y0 - this.f14820z0;
        }
        int i18 = ((ViewGroup.MarginLayoutParams) this.f14778c0.getLayoutParams()).height;
        if (this.f14819y0 == i18 || C3290b.Q()) {
            return 0;
        }
        return i18 - this.f14819y0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0104, code lost:
    
        r1 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:?, code lost:
    
        r1 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:?, code lost:
    
        r1 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:?, code lost:
    
        r1 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:?, code lost:
    
        r1 = -1;
     */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v0 int, still in use, count: 2, list:
      (r1v0 int) from 0x012f: PHI (r1v14 int) = (r1v3 int), (r1v4 int), (r1v7 int), (r1v8 int), (r1v11 int), (r1v12 int), (r1v0 int), (r1v13 int), (r1v32 int) binds: [B:98:?, B:66:0x012e, B:97:?, B:62:0x0123, B:96:?, B:58:0x0118, B:53:0x010c, B:95:?, B:51:0x0104] A[DONT_GENERATE, DONT_INLINE, REMOVE]
      (r1v0 int) from 0x00df: CONSTRUCTOR (r3v0 boolean), (r1v0 int) A[MD:(boolean, int):void (m), REMOVE, WRAPPED] call: A3.s0.<init>(boolean, int):void type: CONSTRUCTOR
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
    	at jadx.core.utils.InsnRemover.removeAllMarked(InsnRemover.java:271)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.markCodeForRemoval(SwitchOverStringVisitor.java:160)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:124)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:71)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // X3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void show() {
        com.android.camera.data.data.c cVar;
        int i10;
        final com.android.camera.data.data.c cVar2;
        final int i11;
        final int i12;
        boolean z4 = true;
        if (!isAdded()) {
            LogU.i(this.TAG, "TopMenu added , return");
            return;
        }
        if (this.f14787i) {
            LogU.i(this.TAG, "TopMenu showing , return");
            return;
        }
        if (!isEnableClick()) {
            LogU.i(this.TAG, "TopMenu !isEnableClick , return");
            return;
        }
        if (!Eg(false)) {
            LogU.i(this.TAG, "TopMenu init fail , return");
            j1.A9();
            this.f14787i = false;
            return;
        }
        int i13 = this.mCurrentMode;
        if (i13 == 167 || i13 == 180) {
            c1.impl().ifPresent(new com.android.camera.features.mode.capture.f(6));
        } else if (i13 != 186) {
            switch (i13) {
                case 162:
                    if (!C3290b.Q()) {
                        S3.j.impl().ifPresent(new a2.d(10));
                    }
                    break;
                case 163:
                    if (C3593b.C0436b.f29857a.G0() && com.android.camera.data.data.o.S()) {
                        a.c.f9010g.a();
                    }
                    break;
                case 164:
                    c1 c1VarA = c1.a();
                    if (c1VarA != null) {
                        c1VarA.setMishotTopRightVisibility(false);
                        c1VarA.setMishotLeftTipsVisibility(true);
                    }
                    break;
            }
        } else {
            g.a.f8386a.d(kb.b.class).ifPresent(new Vc.a(12));
        }
        h1 h1Var = (h1) g.a.f8386a.c(h1.class);
        if (h1Var != null) {
            h1Var.Ve();
        }
        e1 e1VarA = e1.a();
        if (e1VarA != null && !e1VarA.isMenuIndicatorExpanding()) {
            e1VarA.expandMenuIndicator();
        }
        mf(this.f14745C0, true, true);
        this.f14777c.setVisibility(0);
        this.f14776b0.setVisibility(0);
        this.f14778c0.setVisibility(0);
        f1.impl().ifPresent(new C0725s0(z4, r1));
        this.f14787i = true;
        if (Z.a.i().g("pref_expand_top_menu_extra", false)) {
            String strC = com.android.camera.data.data.o.c();
            strC.getClass();
            r2.g gVar = null;
            switch (strC) {
                case "attr_format":
                    cVar = (com.android.camera.data.data.c) Z.a.a().v(b0.V.class);
                    i10 = 237;
                    cVar2 = cVar;
                    i11 = i10;
                    break;
                case "attr_auto_exposure":
                    cVar = (com.android.camera.data.data.c) Z.a.a().v(b0.K.class);
                    i10 = 214;
                    cVar2 = cVar;
                    i11 = i10;
                    break;
                case "attr_super_eis":
                    cVar = (com.android.camera.data.data.c) Z.a.i().v(C2291D.class);
                    i10 = 165;
                    cVar2 = cVar;
                    i11 = i10;
                    break;
                case "attr_picture_ration":
                    cVar = (com.android.camera.data.data.c) Z.a.a().v(b0.U.class);
                    i10 = 210;
                    cVar2 = cVar;
                    i11 = i10;
                    break;
                default:
                    i11 = 176;
                    cVar2 = null;
                    break;
            }
            if (cVar2 == null || i11 == 176) {
                i12 = -1;
            } else {
                int i14 = -1;
                for (int i15 = 0; i15 < this.f14781f.size(); i15++) {
                    if (this.f14781f.get(i15).f27820c == i11) {
                        gVar = this.f14781f.get(i15);
                        i14 = i15;
                    }
                }
                i12 = i14;
            }
            final r2.g gVar2 = gVar;
            if (gVar2 != null && i12 != -1) {
                this.f14777c.post(new Runnable() { // from class: com.android.camera.fragment.top.A
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14676a.Af(cVar2, gVar2, i11, i12);
                    }
                });
            }
            Z.a.i().m("pref_expand_top_menu_extra", false);
        }
        LogU.i(this.TAG, "config showTopMenu");
    }

    public final void si() {
        if (C3290b.P()) {
            sf();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14778c0.getLayoutParams();
            marginLayoutParams.height = this.f14819y0;
            this.f14778c0.setLayoutParams(marginLayoutParams);
            this.f14745C0 = this.f14819y0 - this.f14820z0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14777c.getLayoutParams();
            int i10 = this.f14745C0;
            layoutParams.topMargin = i10;
            this.f14778c0.setTopVerticalOffset(i10);
            this.f14778c0.setCurrentHeight(this.f14819y0);
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final boolean ti() {
        if (this.e.isExpendAnimRunning()) {
            return true;
        }
        boolean zReverse = this.e.reverse(false, this.f14773a, yh());
        if (zReverse) {
            ShapeBackGroundView shapeBackGroundView = this.f14778c0;
            if (shapeBackGroundView != null) {
                boolean zYh = yh();
                shapeBackGroundView.f16586w = false;
                shapeBackGroundView.f16588y = 0;
                shapeBackGroundView.f16563a0 = 0;
                shapeBackGroundView.f16567d0 = zYh;
                shapeBackGroundView.invalidate();
            }
            MenuItemDecoration menuItemDecoration = this.f14760R0;
            if (menuItemDecoration != null) {
                menuItemDecoration.f14852h = -1;
            }
            ExtraAdapter extraAdapter = this.f14779d0;
            if (extraAdapter != null) {
                extraAdapter.f14686h = getDegree();
                this.f14779d0.notifyDataSetChanged();
            }
            this.f14763U0 = 176;
        }
        return zReverse;
    }

    @Override // V3.j1
    public final void ue(View view) {
        xi(view);
    }

    public final void ui(View view, View view2, boolean z4, int i10) {
        View viewFindViewById;
        int size = this.f14781f.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            } else if (this.f14781f.get(i11).f27820c == i10) {
                break;
            } else {
                i11++;
            }
        }
        float f10 = (i11 % r5) * this.f14747E0 * 1.0f;
        float f11 = ((i11 / (this.f14765V0 * 1.0f)) + (r5 - this.f14783g)) * this.f14746D0;
        if (z4) {
            view.clearAnimation();
            ScaleAnimation scaleAnimation = new ScaleAnimation(0.2f, 1.0f, 0.2f, 1.0f, f10, f11);
            scaleAnimation.setDuration(330L);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(200L);
            AnimationSet animationSet = new AnimationSet(true);
            animationSet.setInterpolator(new Ui.g());
            animationSet.addAnimation(alphaAnimation);
            animationSet.addAnimation(scaleAnimation);
            view.startAnimation(animationSet);
            view2.setVisibility(8);
            return;
        }
        int i12 = 0;
        while (true) {
            if (i12 >= this.f14779d0.b.size()) {
                viewFindViewById = this.f14777c;
                break;
            }
            if (this.f14777c.getChildAt(i12) != null) {
                View childAt = this.f14777c.getChildAt(i12);
                r2.g gVar = (r2.g) childAt.getTag();
                if (gVar != null && gVar.f27820c == i10) {
                    viewFindViewById = childAt.findViewById(R.id.extra_tootle_layout);
                    break;
                }
            }
            i12++;
        }
        view.clearAnimation();
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, 0.2f, 1.0f, 0.2f, f10, f11);
        scaleAnimation2.setDuration(330L);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setDuration(100L);
        AnimationSet animationSet2 = new AnimationSet(true);
        animationSet2.setInterpolator(new Ui.g());
        animationSet2.addAnimation(alphaAnimation2);
        animationSet2.addAnimation(scaleAnimation2);
        view.startAnimation(animationSet2);
        AnimState animState = new AnimState("fromAlpha");
        ViewProperty viewProperty = ViewProperty.ALPHA;
        AnimState animStateAdd = animState.add(viewProperty, 0.0d);
        AnimState animStateK = K2.j.k("toAlpha", viewProperty, 1.0d);
        AnimState animState2 = new AnimState("fromScaleRV");
        ViewProperty viewProperty2 = ViewProperty.SCALE_X;
        AnimState animStateAdd2 = animState2.add(viewProperty2, 1.100000023841858d);
        ViewProperty viewProperty3 = ViewProperty.SCALE_Y;
        AnimState animStateAdd3 = animStateAdd2.add(viewProperty3, 1.100000023841858d);
        AnimState animStateAdd4 = K2.j.k("toScaleRV", viewProperty2, 1.0d).add(viewProperty3, 1.0d);
        Folme.useAt(view2).state().fromTo(animStateAdd, animStateK, new AnimConfig().setEase(7, 100.0f).setDelay(100L));
        Folme.useAt(viewFindViewById).state().fromTo(animStateAdd3, animStateAdd4, new AnimConfig().setEase(6, 330.0f).setDelay(100L));
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        unRegisterBackStack(this);
        ((S3.g) fVar).b(j1.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        MenuItemDecoration menuItemDecoration = this.f14760R0;
        if (menuItemDecoration != null) {
            menuItemDecoration.f14848a = this.f14767W0;
        }
        this.f14765V0 = getResources().getInteger(R.integer.e2s);
        if (this.mCurrentMode == 229) {
            this.f14765V0 = getResources().getInteger(R.integer.e3u);
        }
        this.f14746D0 = getResources().getDimensionPixelSize(R.dimen.dox);
        this.f14747E0 = getResources().getDimensionPixelSize(R.dimen.dp8);
        this.f14744B0 = 0;
        this.f14749G0 = 1.0f;
        if (C3290b.O() || C3290b.K()) {
            this.f14749G0 = 0.88f;
        } else if (C3290b.M()) {
            this.f14749G0 = 0.84f;
        } else if (C3290b.P()) {
            this.f14749G0 = 0.83f;
            this.f14744B0 = 0;
        } else if (C3290b.Y()) {
            this.f14746D0 = (int) (this.f14746D0 * 0.8f);
            this.f14747E0 = (int) (this.f14747E0 * 0.8f);
            this.f14744B0 = 0;
            this.f14765V0 = getResources().getInteger(R.integer.e2u);
        } else if (C3290b.Z()) {
            this.f14749G0 = 0.9f;
            this.f14746D0 = (int) (this.f14746D0 * 0.9f);
            this.f14747E0 = (int) (this.f14747E0 * 0.9f);
            this.f14744B0 = getResources().getDimensionPixelSize(R.dimen.dp3);
        } else if (C3290b.Q()) {
            this.f14749G0 = 1.0f;
            this.f14774a0.setPivotX(C3290b.g(13).width() / 2.0f);
            this.f14774a0.setPivotY(0.0f);
            this.f14744B0 = getResources().getDimensionPixelSize(R.dimen.dp_);
        } else if (C3290b.V()) {
            this.f14749G0 = 1.0f;
            Rect rectG = C3290b.g(13);
            this.f14774a0.setPivotX(rectG.width() / 2.0f);
            this.f14774a0.setPivotY(rectG.height() - C3290b.E());
        }
        this.f14743A0 = this.f14765V0 * this.f14747E0;
        if (this.f14787i) {
            if (this.f14769Y.getVisibility() == 0) {
                ti();
            }
            Eg(false);
            wi();
            if (this.f14789j) {
                Oi();
            } else if (this.f14798n0 || this.f14796m0) {
                Pi();
            } else if (this.f14800o0) {
                Li();
            } else if (this.f14764V) {
                Hi();
            } else {
                ShapeBackGroundView shapeBackGroundView = this.f14778c0;
                int i10 = this.f14819y0;
                int menuBgRadius = MiThemeCompat.getImpl().getOperationNewTopMenu().getMenuBgRadius(getContext());
                ValueAnimator valueAnimator = shapeBackGroundView.f16580p;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                shapeBackGroundView.d = i10;
                shapeBackGroundView.b = menuBgRadius;
                shapeBackGroundView.e.setAlpha(204);
                shapeBackGroundView.invalidate();
            }
        }
        show();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        if (this.mCurrentMode == 229) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.gravity = GravityCompat.START;
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.dja) - this.f14820z0;
            view.setPivotX(getResources().getDimensionPixelSize(R.dimen.djb));
            view.setPivotY(this.f14745C0 + this.f14820z0);
            view.setRotation(90.0f);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14776b0.getLayoutParams();
            layoutParams2.height = this.f14743A0;
            layoutParams2.width = this.f14820z0;
            this.f14776b0.setLayoutParams(layoutParams2);
            this.f14776b0.setPivotX(this.f14820z0 / 2.0f);
            this.f14776b0.setPivotY(this.f14820z0 / 2.0f);
            this.f14776b0.setRotation(-90.0f);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void vi(boolean z4) {
        Log.d(this.TAG, A.O.b("setWatermarkEnable:", z4), new Object[0]);
        if (z4) {
            C3012E.f26691a.a().H();
        }
        if (((LinearLayoutManager) this.f14804q0.getLayoutManager()) == null) {
            this.f14804q0.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        this.f14804q0.setOnTouchListener(new a(z4));
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0221  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void wi() {
        LinearLayout linearLayout;
        int dimensionPixelSize;
        boolean z4;
        boolean z7;
        boolean Z10;
        int i10;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        int dimensionPixelSize4;
        int degree;
        int dimensionPixelSize5;
        int dimensionPixelSize6;
        int i11;
        int i12;
        int i13 = this.f14743A0;
        if (this.f14789j) {
            linearLayout = this.f14795m;
        } else {
            if (this.f14798n0 || this.f14796m0) {
                linearLayout = this.f14788i0;
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dzi);
                ti();
                z4 = true;
                z7 = (isLandScape() || this.f14798n0 || this.f14796m0) ? false : true;
                Z10 = C3290b.Z();
                if (!C3290b.Y()) {
                    this.f14745C0 = 0;
                    this.f14778c0.e(i13, this.f14819y0);
                    ((FrameLayout.LayoutParams) this.f14774a0.getLayoutParams()).width = i13;
                    this.f14778c0.setTopVerticalOffset(this.f14745C0);
                    dimensionPixelSize2 = i13;
                } else if (Z10) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14774a0.getLayoutParams();
                    if (this.f14798n0 || this.f14796m0) {
                        dimensionPixelSize2 = isLandScape() ? getResources().getDimensionPixelSize(R.dimen.dzi) : getResources().getDimensionPixelSize(R.dimen.dzn);
                        layoutParams.setMargins(getResources().getDimensionPixelSize(R.dimen.dzj), 0, 0, 0);
                    } else {
                        dimensionPixelSize2 = z7 ? dimensionPixelSize : i13;
                    }
                    layoutParams.width = dimensionPixelSize2;
                    this.f14745C0 = this.f14819y0 - (isLandScape() ? getResources().getDimensionPixelSize(R.dimen.dzn) : dimensionPixelSize);
                    this.f14778c0.e(z7 ? dimensionPixelSize : dimensionPixelSize2, z7 ? dimensionPixelSize2 : this.f14819y0);
                    this.f14778c0.setTopVerticalOffset(this.f14745C0);
                } else if (C3290b.V() || C3290b.Q()) {
                    this.f14745C0 = this.f14743A0 - this.f14820z0;
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14778c0.getLayoutParams();
                    if (z7) {
                        if (C3290b.Q()) {
                            dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.dpc) + this.f14748F0;
                            this.f14819y0 = dimensionPixelSize3;
                            dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.dpd);
                        } else {
                            dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.dpk) + this.f14748F0;
                            this.f14819y0 = dimensionPixelSize3;
                            dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.dpl);
                        }
                        i10 = dimensionPixelSize3 - dimensionPixelSize4;
                        ShapeBackGroundView shapeBackGroundView = this.f14778c0;
                        int i14 = this.f14743A0;
                        shapeBackGroundView.e(i14, i14);
                        marginLayoutParams.height = this.f14743A0;
                        this.f14778c0.setTopVerticalOffset(this.f14745C0);
                    } else {
                        if (this.f14798n0 || this.f14796m0) {
                            if (C3290b.Q()) {
                                this.f14819y0 = getResources().getDimensionPixelSize(R.dimen.dq0) + this.f14748F0;
                                this.f14745C0 = getResources().getDimensionPixelSize(R.dimen.dq1);
                            } else {
                                this.f14819y0 = getResources().getDimensionPixelSize(R.dimen.dq2) + this.f14748F0;
                                this.f14745C0 = getResources().getDimensionPixelSize(R.dimen.dq3);
                            }
                        } else if (C3290b.Q()) {
                            this.f14819y0 = getResources().getDimensionPixelSize(R.dimen.dp9) + this.f14748F0;
                            this.f14745C0 = getResources().getDimensionPixelSize(R.dimen.dpb);
                        } else {
                            this.f14819y0 = getResources().getDimensionPixelSize(R.dimen.dpi) + this.f14748F0;
                            this.f14745C0 = getResources().getDimensionPixelSize(R.dimen.dpj);
                        }
                        this.f14778c0.e(this.f14743A0, this.f14819y0);
                        marginLayoutParams.height = this.f14819y0;
                        i10 = this.f14743A0;
                    }
                    dimensionPixelSize2 = i13;
                    i13 = i10;
                } else {
                    int i15 = this.f14743A0;
                    this.f14745C0 = this.f14819y0 - this.f14748F0;
                    dimensionPixelSize2 = i13;
                    i13 = i15;
                }
                degree = getDegree();
                if (this.mCurrentMode != 229 || (((this.f14798n0 || this.f14796m0) && !Z10) || this.f14800o0)) {
                    z7 = false;
                    degree = 0;
                }
                this.f14778c0.setIsNeedDividingLine(ah());
                mf(z7 ? this.f14745C0 : this.f14819y0 - i13, false, true);
                ViewGroup.LayoutParams layoutParams2 = this.f14771Z.getLayoutParams();
                if (Z10 || (!this.f14798n0 && !this.f14796m0)) {
                    z4 = false;
                }
                if (degree != 0) {
                    dimensionPixelSize5 = C3294f.f28101g / 2;
                    dimensionPixelSize6 = 0;
                } else if (degree != 90) {
                    if (degree == 180) {
                        dimensionPixelSize5 = (Z10 ? dimensionPixelSize2 : C3294f.f28101g) / 2;
                        i11 = this.f14819y0;
                        i12 = this.f14745C0;
                        dimensionPixelSize6 = i11 - i12;
                    } else if (degree != 270) {
                        dimensionPixelSize5 = 0;
                        dimensionPixelSize6 = 0;
                    } else if (z4) {
                        dimensionPixelSize5 = getResources().getDimensionPixelSize(R.dimen.dzk);
                        dimensionPixelSize6 = getResources().getDimensionPixelSize(R.dimen.dzm);
                    } else {
                        int i16 = this.f14819y0;
                        int i17 = i16 - this.f14745C0;
                        layoutParams2.height = i16;
                        dimensionPixelSize5 = 0;
                        dimensionPixelSize6 = i17;
                    }
                } else if (z4) {
                    dimensionPixelSize5 = getResources().getDimensionPixelSize(R.dimen.dzl);
                    dimensionPixelSize6 = getResources().getDimensionPixelSize(R.dimen.dzm);
                } else {
                    dimensionPixelSize5 = Z10 ? dimensionPixelSize2 : this.f14743A0;
                    i11 = this.f14819y0;
                    i12 = this.f14745C0;
                    dimensionPixelSize6 = i11 - i12;
                }
                linearLayout.setPivotX(dimensionPixelSize5);
                linearLayout.setPivotY(0.0f);
                ViewCompat.setRotation(linearLayout, degree);
                ViewCompat.setTranslationY(linearLayout, dimensionPixelSize6);
                if (!this.f14798n0 && !this.f14800o0 && !this.f14796m0) {
                    ViewCompat.setAlpha(linearLayout, 0.0f);
                    ViewCompat.animate(linearLayout).setInterpolator(new Ui.g()).alpha(1.0f).setDuration(200L).start();
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams();
                if (z7) {
                    marginLayoutParams2.width = this.f14743A0;
                    marginLayoutParams2.height = this.f14819y0 - this.f14745C0;
                } else {
                    if (!C3290b.Z()) {
                        dimensionPixelSize2 = this.f14743A0;
                    }
                    marginLayoutParams2.width = dimensionPixelSize2;
                    if (!C3290b.Z()) {
                        dimensionPixelSize = this.f14743A0;
                    }
                    marginLayoutParams2.height = dimensionPixelSize;
                }
                Log.d(this.TAG, "showOrRotateTopMenu: mTopMenuBackgroundTopMargin > " + this.f14745C0, new Object[0]);
                marginLayoutParams2.topMargin = this.f14745C0;
                linearLayout.setLayoutParams(marginLayoutParams2);
            }
            if (this.f14800o0) {
                linearLayout = this.f14813v0;
            } else if (!this.f14764V) {
                return;
            } else {
                linearLayout = this.f14799o;
            }
        }
        dimensionPixelSize = 0;
        ti();
        z4 = true;
        if (isLandScape()) {
        }
        Z10 = C3290b.Z();
        if (!C3290b.Y()) {
        }
        degree = getDegree();
        if (this.mCurrentMode != 229) {
            z7 = false;
            degree = 0;
        }
        this.f14778c0.setIsNeedDividingLine(ah());
        mf(z7 ? this.f14745C0 : this.f14819y0 - i13, false, true);
        ViewGroup.LayoutParams layoutParams22 = this.f14771Z.getLayoutParams();
        if (Z10) {
            z4 = false;
        }
        if (degree != 0) {
        }
        linearLayout.setPivotX(dimensionPixelSize5);
        linearLayout.setPivotY(0.0f);
        ViewCompat.setRotation(linearLayout, degree);
        ViewCompat.setTranslationY(linearLayout, dimensionPixelSize6);
        if (!this.f14798n0) {
            ViewCompat.setAlpha(linearLayout, 0.0f);
            ViewCompat.animate(linearLayout).setInterpolator(new Ui.g()).alpha(1.0f).setDuration(200L).start();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams22 = (ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams();
        if (z7) {
        }
        Log.d(this.TAG, "showOrRotateTopMenu: mTopMenuBackgroundTopMargin > " + this.f14745C0, new Object[0]);
        marginLayoutParams22.topMargin = this.f14745C0;
        linearLayout.setLayoutParams(marginLayoutParams22);
    }

    @Override // V3.j1
    public final void xa(com.android.camera.data.data.c cVar, View view, int i10) {
        r2.g gVar = (r2.g) view.getTag();
        Af(cVar, gVar, i10, gVar.b);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void xi(@Nullable View view) {
        if (view == null) {
            return;
        }
        Object tag = view.getTag();
        if (tag instanceof r2.g) {
            int i10 = ((r2.g) tag).f27820c;
            if (this.f14798n0 && i10 != 223) {
                C6();
            }
            if (this.f14789j && i10 != 170) {
                zi();
            }
            if (this.f14800o0 && i10 != 266) {
                Ci();
            }
            if (i10 == 170) {
                if (Z.a.g().f20609l || this.f14789j) {
                    return;
                }
                LogU.i(this.TAG, "showTopTimerBurstMenu");
                M7();
                Ni();
                if (this.mCurrentMode == 167) {
                    this.f14750H0.setText(getString(R.string.gpy));
                } else {
                    this.f14750H0.setText(getString(R.string.gpz));
                }
                boolean zM = Y.a.f10219f.m();
                this.f14750H0.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, zM));
                this.f14751I0.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, zM));
                if (C0628t2.f402f.d) {
                    this.f14797n.postDelayed(new H1(this, 13), 100L);
                }
                Zh();
                int iC = com.android.camera.data.data.s.c();
                this.f14757O0.setContentDescription(getResources().getQuantityString(R.plurals.eom, iC, Integer.valueOf(iC)));
                int iD = com.android.camera.data.data.s.d();
                if (iD / 10 == 214748364) {
                    this.f14756N0.setContentDescription(getResources().getString(R.string.gq0) + getResources().getString(R.string.gq2));
                } else {
                    this.f14756N0.setContentDescription(getResources().getQuantityString(R.plurals.eol, iD, Integer.valueOf(iD)));
                }
                d0.d dVar = (d0.d) Z.a.g().v(d0.d.class);
                e0.q qVarF = Z.a.f();
                if (dVar.getComponentValue(qVarF.B(qVarF.f21573r)).equals(com.android.camera.data.data.c.VALUE_OFF)) {
                    this.f14756N0.setAlpha(0.5f);
                    this.f14757O0.setAlpha(0.5f);
                } else {
                    this.f14756N0.setAlpha(1.0f);
                    this.f14757O0.setAlpha(1.0f);
                }
                this.f14756N0.getLayoutParams().height = getResources().getDimensionPixelSize(R.dimen.dlu);
                this.f14757O0.getLayoutParams().height = C3290b.L() ? getResources().getDimensionPixelSize(R.dimen.dlw) : getResources().getDimensionPixelSize(R.dimen.dly);
                g.a timerBurstItemBuilder = TopConfigItemUtil.INSTANCE.getTimerBurstItemBuilder();
                timerBurstItemBuilder.getClass();
                List<r2.g> list = timerBurstItemBuilder.f27830g;
                getResources().getInteger(R.integer.e2w);
                ExtraAdapter extraAdapter = new ExtraAdapter(getContext(), list, this, this, this, 0);
                this.f14780e0 = extraAdapter;
                extraAdapter.f14689k = zM;
                ((SimpleItemAnimator) this.d.getItemAnimator()).setSupportsChangeAnimations(false);
                this.d.setAdapter(this.f14780e0);
                this.d.setLayoutManager(new I(getContext()));
                this.d.setFocusable(false);
                Oi();
                zi();
                this.f14787i = true;
                V3.B.impl().ifPresent(new Wc.a(13));
                return;
            }
            if (i10 != 223) {
                if (i10 == 225) {
                    LogU.i(this.TAG, "showShootStyleMenu: " + this.f14796m0);
                    Yf(225);
                    this.f14796m0 = this.f14796m0 ^ true;
                    Bi();
                    this.f14787i = true;
                    ui(this.f14788i0, this.f14777c, this.f14796m0, 225);
                    V3.B.impl().ifPresent(new com.android.camera.features.mode.capture.i(7));
                    return;
                }
                if (i10 == 266) {
                    if (this.f14800o0) {
                        return;
                    }
                    LogU.i(this.TAG, "showShootStyleMenu");
                    this.f14817x0.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, true));
                    CustomShutterAdapter customShutterAdapter = new CustomShutterAdapter(this);
                    this.f14810t0 = customShutterAdapter;
                    customShutterAdapter.e = new J(this);
                    customShutterAdapter.f15878i = true;
                    this.f14808s0.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
                    this.f14810t0.f15877h = R.drawable.top_menu_circle_selected;
                    CustomShutterAdapter.SpacesItemDecoration spacesItemDecoration = this.f14812u0;
                    if (spacesItemDecoration != null) {
                        this.f14808s0.removeItemDecoration(spacesItemDecoration);
                    }
                    int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.bkt);
                    int dimensionPixelSize2 = view.getResources().getDimensionPixelSize(R.dimen.bkg);
                    int dimensionPixelSize3 = view.getResources().getDimensionPixelSize(R.dimen.bkf);
                    boolean z4 = this.f14773a;
                    CustomShutterAdapter.SpacesItemDecoration spacesItemDecoration2 = new CustomShutterAdapter.SpacesItemDecoration();
                    spacesItemDecoration2.f15879a = dimensionPixelSize;
                    spacesItemDecoration2.f15880c = dimensionPixelSize2;
                    spacesItemDecoration2.d = dimensionPixelSize3;
                    spacesItemDecoration2.e = z4;
                    this.f14812u0 = spacesItemDecoration2;
                    this.f14808s0.addItemDecoration(spacesItemDecoration2);
                    this.f14808s0.setAdapter(this.f14810t0);
                    this.f14808s0.setFocusable(false);
                    int dimensionPixelSize4 = ((this.f14743A0 - view.getResources().getDimensionPixelSize(R.dimen.bkg)) / 2) - (view.getResources().getDimensionPixelSize(R.dimen.bkd) / 2);
                    CustomShutterAdapter customShutterAdapter2 = this.f14810t0;
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) customShutterAdapter2.f15875f.getLayoutManager();
                    int iE = customShutterAdapter2.e();
                    customShutterAdapter2.f(iE, false, false);
                    linearLayoutManager.scrollToPositionWithOffset(iE, dimensionPixelSize4);
                    Li();
                    Ci();
                    this.f14787i = true;
                    V3.B.impl().ifPresent(new P.a(17));
                    return;
                }
                if (i10 == 521) {
                    V3.B.impl().ifPresent(new C0722r0(((f0.Y) Z.a.i().v(f0.Y.class)).isSwitchOn(this.mCurrentMode), 3));
                } else if (i10 == 3394) {
                    LogU.i(this.TAG, "showFastMotionMenu");
                    Gi();
                    boolean zM2 = Y.a.f10219f.m();
                    this.f14807s.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, zM2));
                    this.f14805r.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, zM2));
                    if (C0628t2.f402f.d) {
                        this.f14801p.postDelayed(new O1(this, 19), 100L);
                    }
                    Z.a.i().t(C2297J.class).ifPresent(new C0745z(this, 12));
                    Z.a.i().t(C2295H.class).ifPresent(new C0655z(this, 19));
                    Z.a.i().t(C2297J.class).ifPresent(new P1(this, 13));
                    Z.a.i().t(C2295H.class).ifPresent(new C0736w(this, 17));
                    if (com.android.camera.data.data.j.K()) {
                        this.f14816x.setAlpha(1.0f);
                        this.f14814w.setAlpha(1.0f);
                    } else {
                        this.f14816x.setAlpha(0.5f);
                        this.f14814w.setAlpha(0.5f);
                    }
                    this.f14816x.getLayoutParams().height = getResources().getDimensionPixelSize(R.dimen.dlu);
                    this.f14814w.getLayoutParams().height = C3290b.L() ? getResources().getDimensionPixelSize(R.dimen.dlw) : getResources().getDimensionPixelSize(R.dimen.dly);
                    ArrayList arrayList = new ArrayList();
                    g.a aVar = new g.a();
                    aVar.f27827a = FUCameraConstants.FRONT_CAMERA_ORIENTATION;
                    aVar.d = new A.M(13);
                    arrayList.add(new r2.g(aVar));
                    ExtraAdapter extraAdapter2 = new ExtraAdapter(getContext(), arrayList, this, this, this, 0);
                    this.f14818y = extraAdapter2;
                    extraAdapter2.f14689k = zM2;
                    ((SimpleItemAnimator) this.f14803q.getItemAnimator()).setSupportsChangeAnimations(false);
                    this.f14803q.setAdapter(this.f14818y);
                    this.f14803q.setLayoutManager(new H(getContext()));
                    this.f14803q.setFocusable(false);
                    Hi();
                    yi();
                    this.f14787i = true;
                    return;
                }
            } else if (!this.f14798n0) {
                if (C3290b.Y()) {
                    xa((C1307k0) Z.a.a().v(C1307k0.class), view, 184);
                    return;
                }
                if (!this.f14789j || this.f14769Y.getVisibility() == 0) {
                    Y y10 = this.f14794l0;
                    y10.getClass();
                    Log.d("WatermarkViewController", "initWatermarkSwitch: ", new Object[0]);
                    y10.f14904k.setVisibility(0);
                    this.f14794l0.getClass();
                    Log.d("WatermarkViewController", "initWatermarkStateV2: ", new Object[0]);
                    if (N3.d.c() && q3.b.j().b) {
                        q3.b.j().f(true);
                    } else {
                        q3.b.j().f(false);
                    }
                    Log.d(this.TAG, "showWatermarkMenu： " + this.f14798n0, new Object[0]);
                    if (C3290b.Z()) {
                        Eg(true);
                    }
                    Yf(223);
                    this.f14798n0 = !this.f14798n0;
                    Bi();
                    this.f14787i = true;
                    ui(this.f14788i0, this.f14777c, this.f14798n0, 223);
                    return;
                }
                return;
            }
            V3.B.impl().ifPresent(new D(i10, 0));
            ExtraAdapter extraAdapter3 = this.f14779d0;
            if (extraAdapter3 != null) {
                extraAdapter3.f14686h = getDegree();
                this.f14779d0.notifyDataSetChanged();
            }
            ExtraAdapter extraAdapter4 = this.f14784g0;
            if (extraAdapter4 != null) {
                extraAdapter4.notifyDataSetChanged();
            }
            CustomShutterAdapter customShutterAdapter3 = this.f14810t0;
            if (customShutterAdapter3 != null) {
                customShutterAdapter3.notifyDataSetChanged();
            }
            c1.impl().ifPresent(new C1527n(1));
        }
    }

    @JacocoIgnore(ignore = false, key = "isVideoModeSupportFastMotion", type = 0)
    public final void yi() {
        boolean z4 = this.f14764V;
        this.f14764V = !z4;
        if (z4) {
            this.f14809t.setEnabled(false);
            this.f14811u.setEnabled(false);
            this.f14777c.setVisibility(0);
            this.f14799o.setVisibility(8);
            this.f14745C0 = this.f14819y0 - this.f14820z0;
            ri();
            si();
            mf(this.f14745C0, false, true);
        } else {
            this.f14809t.setEnabled(true);
            this.f14811u.setEnabled(true);
            this.f14777c.setVisibility(8);
            this.f14799o.setVisibility(0);
            wi();
            this.f14797n.getDrawable().setTint(Y.d.f10231c.a(R.color.top_config_vector_back, Y.a.f10219f.m()));
        }
        boolean zBooleanValue = ((Boolean) Z.a.a().t(C1283A.class).map(new O1.g(this, 3)).orElse(Boolean.FALSE)).booleanValue();
        this.f14809t.g(zBooleanValue ? com.android.camera.data.data.o.x() : getResources().getColor(R.color.white_alpha_12, null), zBooleanValue);
        this.f14811u.g(zBooleanValue ? com.android.camera.data.data.o.x() : getResources().getColor(R.color.white_alpha_12, null), zBooleanValue);
        ui(this.f14799o, this.f14777c, this.f14764V, 3394);
        V3.B.impl().ifPresent(new a2.i(7));
    }

    @Override // V3.j1
    public final void z3(String[] strArr, int[] iArr) {
        boolean zI = N3.d.i(strArr, iArr);
        this.f14794l0.f14900g.setChecked(zI);
        LogU.i(this.TAG, "onPermissionsResult: is location granted = " + zI);
        e0.q qVarF = Z.a.f();
        qVarF.f();
        qVarF.m("pref_cv_watermark_location", zI);
        qVarF.b();
        this.f14802p0 = false;
    }

    @Override // V3.j1
    public final void ze(float f10) {
        this.f14757O0.setAlpha(f10);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void zh(View view) {
        int i10;
        boolean zX;
        View.OnClickListener onClickListener;
        int i11 = 1;
        Object tag = view.getTag();
        if (!(tag instanceof r2.g)) {
            String str = this.TAG;
            StringBuilder sb2 = new StringBuilder("top menu click exception:");
            sb2.append(new RuntimeException("invalid tag: " + getResources().getResourceEntryName(view.getId())));
            LogU.i(str, sb2.toString());
            return;
        }
        r2.g gVar = (r2.g) tag;
        View.OnClickListener onClickListener2 = gVar.f27825j;
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.T0();
        if (gVar.f27825j == null && (onClickListener = gVar.f27824i) != null) {
            onClickListener.onClick(view);
        }
        if (!gVar.d) {
            LogU.i(this.TAG, "onClick: isEnable = false");
            return;
        }
        if (((Boolean) Optional.ofNullable(gVar.f27822g).map(new C1170a(this, i11)).map(new C0635v(16)).orElse(Boolean.FALSE)).booleanValue()) {
            LogU.i(this.TAG, "onClick: resource isDisable=true");
            return;
        }
        int i12 = gVar.f27820c;
        A.X.k(i12, "onClick: itemType = ", this.TAG);
        if (C0628t2.f402f.d) {
            boolean zN = com.android.camera.data.data.v.N();
            if (i12 == 209) {
                i10 = ((C1293d0) Z.a.a().v(C1293d0.class)).d;
                zX = com.android.camera.data.data.j.X();
            } else if (i12 != 262) {
                i11 = 0;
                zX = false;
                i10 = -1;
            } else {
                i10 = R.string.gni;
                zX = zN;
            }
            if (!c3593b.N0() || (i12 != 262 && (!zN || i11 == 0))) {
                view.postDelayed(new RunnableC0640w(4, this, view), 500L);
            } else if (i10 != -1) {
                CameraMainViewModel cameraMainViewModel = getCameraMainViewModel();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(getString(i10));
                sb3.append(ab.b);
                sb3.append(getString(zX ? R.string.eqs : R.string.et8));
                cameraMainViewModel.e(sb3.toString());
            }
        }
        LogU.i(this.TAG, String.format(Locale.ENGLISH, "top menu onClickByTopMenu, ConfigItem=0x%x", Integer.valueOf(i12)));
        xi(view);
    }

    @JacocoIgnore(ignore = false, key = "supportTimerBurst", type = 0)
    public final void zi() {
        boolean z4 = this.f14789j;
        this.f14789j = !z4;
        if (z4) {
            this.f14755M0.setEnabled(false);
            this.f14754L0.setEnabled(false);
            this.f14777c.setVisibility(0);
            this.f14795m.setVisibility(8);
            this.f14745C0 = this.f14819y0 - this.f14820z0;
            ri();
            si();
            mf(this.f14745C0, false, true);
        } else {
            G4.a.f("goto_timer_burst_menu", null, null, "none");
            this.f14755M0.setEnabled(true);
            this.f14754L0.setEnabled(true);
            this.f14777c.setVisibility(8);
            this.f14795m.setVisibility(0);
            wi();
            this.f14797n.getDrawable().setTint(Y.d.f10231c.a(R.color.top_config_vector_back, Y.a.f10219f.m()));
        }
        Fh();
        ui(this.f14795m, this.f14777c, this.f14789j, 170);
    }
}
