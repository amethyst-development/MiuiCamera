package com.xiaomi.microfilm.vlogpro.vp;

import A.B;
import A.C0534a2;
import A.C0558f1;
import A.C0569h2;
import A.C0611q;
import A.C0628t2;
import A.C0644w3;
import A.G;
import A.N2;
import A.O;
import A.S3;
import A.U3;
import A.X;
import A3.C0671c2;
import A3.F;
import Ib.g;
import Ib.i;
import L2.k;
import Nc.f;
import Nc.l;
import Nc.m;
import Nc.n;
import S3.g;
import Ui.j;
import V1.A;
import V1.C1055f;
import V1.C1056g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1088p;
import V3.Y;
import V3.e1;
import V3.p1;
import V3.r1;
import V3.s1;
import Xb.C1111a;
import Xb.C1115e;
import Xb.I;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import cc.C1439d;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.data.observeable.RxData;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.C1504h;
import com.android.camera.fragment.beauty.CenterLayoutManager;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.J;
import com.android.camera.ui.CameraSnapView;
import com.android.camera.ui.EdgeGradientView;
import com.android.camera.ui.TextureVideoView;
import com.android.camera.ui.j0;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.vlogpro.mode.VlogProModule;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess;
import com.xiaomi.microfilm.vlogpro.vp.a;
import com.xiaomi.milab.videosdk.XmsTextureView;
import com.xiaomi.milab.videosdk.interfaces.PlayCallback;
import f0.d0;
import f0.v0;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.function.Consumer;
import l4.C;
import l5.C2882b;
import l5.p;
import l5.q;
import l5.w;
import m.C2933e;
import m.C2938j;
import miuix.appcompat.app.AlertDialog;
import p4.C3134a;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentVlogProProcess extends BaseFragment implements View.OnClickListener, Y, s1, PlayCallback, n, j0 {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public C3134a f19070A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public View f19071B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public int f19072C0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public boolean f19074E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public ObjectAnimator f19075F0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public CenterLayoutManager f19076V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public RecyclerView f19077W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public VlogProSegmentAdapter f19078Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public VlogProSegmentItemPadding f19079Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AnimatorSet f19080a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ProgressBar f19081a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ProgressBar f19082b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f19083c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f19084c0;
    public FrameLayout d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Uri f19085d0;
    public TextView e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ContentValues f19086e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FrameLayout f19087f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f19088f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FrameLayout f19089g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f19090g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FrameLayout f19091h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public ImageView f19092h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FrameLayout f19093i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ImageView f19094i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FrameLayout f19095j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f19096j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f19097k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public TextureVideoView f19098k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f19099l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public XmsTextureView f19100l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CameraSnapView f19101m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f19103n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public FrameLayout f19104n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public FrameLayout f19105o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public LottieAnimationView f19106o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ImageView f19107p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public C2938j f19108p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public TextView f19109q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public C2938j f19110q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ImageView f19111r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public com.android.camera.data.observeable.e f19112r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LottieAnimationView f19113s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public AlertDialog f19114s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ImageView f19115t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public com.xiaomi.microfilm.vlogpro.vp.a f19116t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ImageView f19117u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public VPItem f19118u0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ImageView f19120w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public RelativeLayout f19122x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public EdgeGradientView f19124y;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f19126z0;
    public final a b = new a();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f19102m0 = false;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f19119v0 = false;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f19121w0 = false;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f19123x0 = false;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f19125y0 = false;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public final Handler f19073D0 = new Handler(Looper.getMainLooper());

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentVlogProProcess.this.d.setVisibility(0);
        }
    }

    public class b extends RecyclerView.OnScrollListener {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
            super.onScrollStateChanged(recyclerView, i10);
            FragmentVlogProProcess.this.Af();
        }
    }

    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ VlogProSegmentItemPadding f19129a;
        public final /* synthetic */ int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ViewGroup.MarginLayoutParams f19130c;
        public final /* synthetic */ int d;

        public c(VlogProSegmentItemPadding vlogProSegmentItemPadding, int i10, ViewGroup.MarginLayoutParams marginLayoutParams, int i11) {
            this.f19129a = vlogProSegmentItemPadding;
            this.b = i10;
            this.f19130c = marginLayoutParams;
            this.d = i11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            FragmentVlogProProcess fragmentVlogProProcess = FragmentVlogProProcess.this;
            if (!fragmentVlogProProcess.isAdded() || fragmentVlogProProcess.isRemoving() || fragmentVlogProProcess.getView() == null) {
                return;
            }
            FragmentVlogProProcess.ie(1, true, fragmentVlogProProcess.f19104n0);
            int i10 = this.b;
            VlogProSegmentItemPadding vlogProSegmentItemPadding = this.f19129a;
            vlogProSegmentItemPadding.f19174a = i10;
            fragmentVlogProProcess.f19077W.removeItemDecorationAt(0);
            fragmentVlogProProcess.f19077W.addItemDecoration(vlogProSegmentItemPadding, 0);
            boolean zU = C3290b.U();
            int i11 = this.d;
            ViewGroup.MarginLayoutParams marginLayoutParams = this.f19130c;
            if (zU) {
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.bottomMargin = i11;
                fragmentVlogProProcess.f19124y.setTranslationY(0.0f);
            } else {
                marginLayoutParams.setMarginStart(i11);
                fragmentVlogProProcess.f19124y.setTranslationX(0.0f);
                fragmentVlogProProcess.f19124y.setEdgeFlags(I.b(fragmentVlogProProcess.getContext()) ? 1 : 4);
            }
            fragmentVlogProProcess.f19124y.setLayoutParams(marginLayoutParams);
            fragmentVlogProProcess.f19124y.setVisibility(0);
        }
    }

    public class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f19131a;

        public d(View view) {
            this.f19131a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.f19131a.setVisibility(0);
        }
    }

    public class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f19132a;

        public e(View view) {
            this.f19132a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            this.f19132a.setVisibility(4);
        }
    }

    public static /* synthetic */ void Ac(FragmentVlogProProcess fragmentVlogProProcess, String str, CompletableEmitter completableEmitter) {
        fragmentVlogProProcess.getClass();
        p1 p1VarA = p1.a();
        if (p1VarA != null) {
            if (C.B(str)) {
                C3134a c3134a = fragmentVlogProProcess.f19070A0;
                if (c3134a == null) {
                    Log.d(fragmentVlogProProcess.TAG, "videoFile is NULL, will not save", new Object[0]);
                    return;
                } else {
                    c3134a.h();
                    p1VarA.u(fragmentVlogProProcess.f19070A0);
                }
            } else {
                p1VarA.r(str);
            }
        }
        completableEmitter.onComplete();
    }

    @JacocoIgnore(ignore = false, key = "isSupportFeatureVlogProMode", type = 0)
    public static void Fi(String str, String str2, String str3) {
        i iVar = new i();
        iVar.f3746a = "key_vlog2_click";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Ob.a(str, str2, str3, null, null, null));
        iVar.d();
    }

    public static void Gd(boolean z4, CameraSnapView cameraSnapView, ImageView imageView) {
        C2882b cameraSnapAnimateDrawable = cameraSnapView.getCameraSnapAnimateDrawable();
        if (cameraSnapAnimateDrawable == null) {
            return;
        }
        q qVar = cameraSnapAnimateDrawable.f23659g;
        w wVar = cameraSnapAnimateDrawable.d;
        p pVar = cameraSnapAnimateDrawable.f23658f;
        if (!z4) {
            wVar.f22350i = 255;
            wVar.i(255);
            wVar.h();
            qVar.e = 0;
            cameraSnapView.invalidate();
            return;
        }
        wVar.f22350i = 0;
        wVar.i(0);
        wVar.h();
        wVar.r(wVar.f23795Z, 0);
        pVar.q(C3294f.b(2.75f));
        pVar.i(0);
        pVar.h();
        pVar.s(100);
        qVar.e = 8;
        cameraSnapView.invalidate();
        imageView.setImageResource(R.drawable.ic_vv_start_cv);
        Y.d.f10231c.f(imageView, R.color.white, true);
    }

    public static void Zc(FragmentVlogProProcess fragmentVlogProProcess, CheckBox checkBox, boolean z4, boolean z7) {
        fragmentVlogProProcess.getClass();
        boolean z10 = checkBox.isChecked() || z4;
        A.i("showExitConfirm onClick positive, isChecked=", fragmentVlogProProcess.TAG, z10);
        if (z7) {
            r1 r1VarA = r1.a();
            if (r1VarA != null) {
                r1VarA.La(z10);
            }
        } else {
            Fi("vv_exit_confirm", null, null);
        }
        fragmentVlogProProcess.vi(false, z10);
        fragmentVlogProProcess.Td();
    }

    public static boolean ah() {
        return ((Boolean) InterfaceC1065d0.impl().map(new C0611q(9)).orElse(Boolean.FALSE)).booleanValue();
    }

    public static void ie(int i10, boolean z4, View view) {
        ObjectAnimator objectAnimatorOfFloat;
        view.clearAnimation();
        boolean z7 = i10 == 1;
        if (!z4) {
            view.setVisibility(z7 ? 0 : 4);
            return;
        }
        if (z7) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat.addListener(new d(view));
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
            objectAnimatorOfFloat.addListener(new e(view));
        }
        objectAnimatorOfFloat.setInterpolator(new j());
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
    }

    public static void rf(int i10, View view) {
        boolean z4 = i10 == 1;
        int visibility = view.getVisibility();
        if (z4 && visibility == 0) {
            return;
        }
        if (z4 || visibility != 4) {
            if (z4) {
                M.i.c(view, C3290b.U() ? 0 : 3, 60, 150);
            } else {
                ie(i10, true, view);
            }
        }
    }

    public static FrameLayout.LayoutParams sf(int i10) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        Rect rectP = C3290b.p(i10);
        layoutParams.width = rectP.width();
        layoutParams.height = rectP.height();
        layoutParams.topMargin = rectP.top;
        layoutParams.setMarginStart(rectP.left);
        return layoutParams;
    }

    public static void ud(FragmentVlogProProcess fragmentVlogProProcess) {
        LogU.i(fragmentVlogProProcess.TAG, "showExitConfirm onClick negative");
        Fi("vv_exit_cancel", null, null);
        fragmentVlogProProcess.Td();
    }

    public static void wc(FragmentVlogProProcess fragmentVlogProProcess, RxData.c cVar) {
        fragmentVlogProProcess.getClass();
        int iIntValue = ((Integer) cVar.f12835a).intValue();
        Log.d(fragmentVlogProProcess.TAG, C0644w3.i("newState: ", iIntValue), new Object[0]);
        Log.d(fragmentVlogProProcess.TAG, C0644w3.i("newState: ", iIntValue), new Object[0]);
        if (!fragmentVlogProProcess.isAdded()) {
            Log.d(fragmentVlogProProcess.TAG, "not added", new Object[0]);
            return;
        }
        switch (iIntValue) {
            case 2:
                ie(-1, false, fragmentVlogProProcess.f19103n);
                ie(-1, false, fragmentVlogProProcess.f19120w);
                fragmentVlogProProcess.mf(false);
                fragmentVlogProProcess.ke(true, true);
                ie(1, true, fragmentVlogProProcess.f19092h0);
                fragmentVlogProProcess.zi(true, true);
                fragmentVlogProProcess.f19121w0 = false;
                Gd(false, fragmentVlogProProcess.f19101m, fragmentVlogProProcess.f19120w);
                e1.impl().ifPresent(new C0558f1(23));
                break;
            case 3:
                ie(1, true, fragmentVlogProProcess.f19092h0);
                fragmentVlogProProcess.zi(true, true);
                break;
            case 4:
                ie(-1, false, fragmentVlogProProcess.f19092h0);
                fragmentVlogProProcess.zi(false, false);
                fragmentVlogProProcess.ke(false, true);
                ie(1, true, fragmentVlogProProcess.f19103n);
                break;
            case 5:
                if (!fragmentVlogProProcess.f19121w0) {
                    fragmentVlogProProcess.Ki(false);
                    ie(-1, false, fragmentVlogProProcess.f19103n);
                    fragmentVlogProProcess.ke(true, true);
                    ie(-1, false, fragmentVlogProProcess.f19092h0);
                    fragmentVlogProProcess.zi(false, false);
                    ie(-1, false, fragmentVlogProProcess.f19099l);
                    fragmentVlogProProcess.mf(true);
                    ie(1, true, fragmentVlogProProcess.f19120w);
                    Gd(true, fragmentVlogProProcess.f19101m, fragmentVlogProProcess.f19120w);
                    fragmentVlogProProcess.f19081a0.setVisibility(8);
                } else {
                    fragmentVlogProProcess.f19097k.setVisibility(0);
                    ie(1, true, fragmentVlogProProcess.f19099l);
                }
                break;
            case 6:
                fragmentVlogProProcess.f19091h.setVisibility(0);
                fragmentVlogProProcess.zi(false, false);
                ie(-1, false, fragmentVlogProProcess.f19092h0);
                ie(-1, false, fragmentVlogProProcess.f19120w);
                fragmentVlogProProcess.mf(false);
                fragmentVlogProProcess.ke(false, false);
                ie(1, false, fragmentVlogProProcess.f19115t);
                ie(1, false, fragmentVlogProProcess.f19117u);
                ie(1, false, fragmentVlogProProcess.f19113s);
                fragmentVlogProProcess.f19101m.setVisibility(8);
                fragmentVlogProProcess.f19122x.setVisibility(4);
                fragmentVlogProProcess.f19113s.setScale(0.38f);
                C1504h.b(fragmentVlogProProcess.f19101m, fragmentVlogProProcess.f19113s);
                fragmentVlogProProcess.f19113s.setImageResource(R.drawable.ic_vv_save_transparent);
                C1504h.a(fragmentVlogProProcess.f19113s);
                fragmentVlogProProcess.f19113s.setVisibility(0);
                e1.impl().ifPresent(new B(25));
                ie(1, false, fragmentVlogProProcess.f19081a0);
                fragmentVlogProProcess.f19093i.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                break;
            case 7:
                if (fragmentVlogProProcess.f19121w0) {
                    ie(1, true, fragmentVlogProProcess.f19099l);
                } else {
                    fragmentVlogProProcess.Ki(false);
                }
                fragmentVlogProProcess.f19081a0.setVisibility(8);
                break;
            case 8:
                if (fragmentVlogProProcess.f19121w0) {
                    ie(-1, false, fragmentVlogProProcess.f19099l);
                } else {
                    fragmentVlogProProcess.Ki(true);
                }
                fragmentVlogProProcess.f19097k.setVisibility(8);
                fragmentVlogProProcess.f19081a0.setVisibility(8);
                break;
            case 9:
                fragmentVlogProProcess.Ki(false);
                break;
            case 10:
                fragmentVlogProProcess.f19097k.setVisibility(0);
                if (!fragmentVlogProProcess.f19084c0) {
                    ie(-1, false, fragmentVlogProProcess.f19099l);
                    ie(-1, false, fragmentVlogProProcess.f19115t);
                    ie(-1, false, fragmentVlogProProcess.f19117u);
                    fragmentVlogProProcess.f19113s.setVisibility(8);
                    Drawable drawableC = C1504h.c(fragmentVlogProProcess.f19101m, fragmentVlogProProcess.f19111r);
                    if (drawableC != null) {
                        fragmentVlogProProcess.f19111r.setImageDrawable(drawableC);
                    }
                    RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                    rotateAnimation.setDuration(fragmentVlogProProcess.getResources().getInteger(R.integer.e56));
                    rotateAnimation.setInterpolator(new LinearInterpolator());
                    rotateAnimation.setRepeatMode(1);
                    rotateAnimation.setRepeatCount(-1);
                    fragmentVlogProProcess.f19111r.setAnimation(rotateAnimation);
                    fragmentVlogProProcess.f19111r.setVisibility(0);
                } else {
                    fragmentVlogProProcess.f19117u.setVisibility(8);
                    fragmentVlogProProcess.f19082b0.setVisibility(0);
                }
                break;
            case 11:
                fragmentVlogProProcess.Zh(true);
                break;
            case 12:
                fragmentVlogProProcess.Zh(false);
                break;
        }
    }

    public final boolean Af() {
        if (this.f19105o.getVisibility() != 0) {
            return false;
        }
        if (this.f19077W.isAnimating()) {
            Log.d(this.TAG, "mFVSegmentView isAnimating", new Object[0]);
            return false;
        }
        rf(-1, this.f19105o);
        return true;
    }

    public final void Ai(int i10, boolean z4, boolean z7) {
        XmsTextureView xmsTextureView = this.f19100l0;
        if (xmsTextureView == null || !xmsTextureView.isCreated()) {
            this.f19096j0 = true;
            return;
        }
        p1 p1VarA = p1.a();
        if (p1VarA == null || !p1VarA.S()) {
            return;
        }
        if (z4) {
            this.f19112r0.updateState(8);
        } else {
            this.f19112r0.updateState(7);
        }
        p1VarA.x0(i10, z4, z7);
        this.f19102m0 = z4;
        this.f19125y0 = false;
    }

    public final void Bi() {
        Log.d(this.TAG, "startSave", new Object[0]);
        if (this.f19096j0) {
            return;
        }
        this.d.postDelayed(this.b, X.d.f9967a);
        Di();
        this.f19112r0.updateState(10);
        if (this.f19086e0 == null) {
            ((VlogProModule) ((ActivityBase) getContext()).Si().f18266i).showPreview();
        }
        if (this.f19118u0 != null) {
            int iU = h.u("pref_beautify_skin_smooth_ratio_key");
            i iVar = new i();
            iVar.f3746a = "key_vlog2";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c(this.f19118u0.f19133a, "attr_vv_template_name");
            iVar.c(String.valueOf(iU), "attr_beauty");
            iVar.d();
        }
        Completable.create(new Lc.b(1, this, this.f19086e0.getAsString("_data"))).subscribeOn(CameraSchedulers.sCameraSetupScheduler).subscribe();
    }

    public final void Cf() {
        this.f19093i.removeAllViews();
        this.f19093i.setBackground(null);
        FrameLayout.LayoutParams layoutParamsSf = sf(3);
        this.f19095j.setLayoutParams(layoutParamsSf);
        boolean zYh = yh();
        FrameLayout.LayoutParams layoutParamsSf2 = sf(1);
        if (zYh) {
            XmsTextureView xmsTextureView = new XmsTextureView(getContext());
            this.f19100l0 = xmsTextureView;
            xmsTextureView.setImportantForAccessibility(2);
            this.f19093i.setLayoutParams(layoutParamsSf);
            this.f19093i.addView(this.f19100l0, layoutParamsSf2);
            this.f19097k.setLayoutParams(layoutParamsSf2);
            this.f19100l0.setCreatedLister(new k(this, 2));
            return;
        }
        this.f19098k0 = new TextureVideoView(getContext());
        this.f19093i.setLayoutParams(layoutParamsSf2);
        this.f19093i.addView(this.f19098k0);
        this.f19098k0.setLoop(true);
        this.f19098k0.setClearSurface(false);
        if (C3290b.U() && C3294f.f28108n) {
            this.f19098k0.setScaleType(3);
        } else {
            this.f19098k0.setScaleType(6);
        }
        this.f19098k0.setRotateDegrees(0);
        this.f19098k0.setVisibility(4);
        this.f19098k0.setMediaPlayerCallback(new l(this));
    }

    public final void Ci() {
        String str = this.f19116t0.c(this.f19090g0).f19183a;
        Log.d(this.TAG, N2.g("startSegmentPreview videoPath: ", str), new Object[0]);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        r1 r1VarA = r1.a();
        if (r1VarA != null) {
            r1VarA.Xd();
        }
        this.f19087f.setVisibility(4);
        this.f19098k0.setClearSurface(false);
        this.f19098k0.setVideoPath(str);
        this.f19098k0.i();
        this.f19073D0.postDelayed(new F(this, 8), 300L);
    }

    public final void Di() {
        if (this.f19121w0 && this.f19112r0.getCurrentState() == 10) {
            Log.d(this.TAG, "stopPlay isFullSegmentsCombing...", new Object[0]);
            return;
        }
        boolean zYh = yh();
        Log.d(this.TAG, O.b("stopPlay isRecordFinish: ", zYh), new Object[0]);
        if (!zYh) {
            Ei();
            return;
        }
        p1 p1VarA = p1.a();
        if (p1VarA == null) {
            return;
        }
        p1VarA.t();
    }

    public final void Eg() {
        Log.d(this.TAG, "start video review", new Object[0]);
        this.f19085d0 = null;
        this.f19112r0.updateState(6);
        Ji();
        Ai(0, true, true);
        this.f19100l0.setOnClickListener(new f(this, 0));
    }

    public final void Ei() {
        Log.d(this.TAG, "stopSegmentPreview", new Object[0]);
        r1 r1VarA = r1.a();
        ActivityBase activityBase = (ActivityBase) getContext();
        if (activityBase == null) {
            return;
        }
        J j10 = activityBase.Si().f18266i;
        if (r1VarA != null && j10 != null && j10.getModuleIndex() == 219) {
            r1VarA.B9();
        }
        if (this.f19098k0 == null) {
            return;
        }
        this.f19073D0.removeCallbacksAndMessages(null);
        this.f19098k0.setClearSurface(true);
        this.f19087f.setVisibility(0);
        this.f19098k0.setVisibility(4);
        this.f19093i.setBackground(null);
        this.f19098k0.j();
    }

    @Override // V3.s1
    public final void F8(boolean z4) {
        We(!z4);
        if (z4 || !zh()) {
            ie(-1, false, this.f19103n);
        } else {
            ie(1, true, this.f19103n);
        }
        Gi();
    }

    public final void Fh() {
        Log.d(this.TAG, "onCancelRemoveRecord", new Object[0]);
        this.f19126z0 = true;
        p1 p1VarA = p1.a();
        if (p1VarA != null) {
            p1VarA.a1();
        }
        r1 r1VarA = r1.a();
        if (r1VarA != null) {
            r1VarA.t();
            r1VarA.hide();
        }
        this.f19119v0 = false;
        XmsTextureView xmsTextureView = this.f19100l0;
        if (xmsTextureView != null) {
            xmsTextureView.setVisibility(0);
            this.f19112r0.updateState(5);
        }
    }

    public final void Gi() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        boolean zP0 = h.p0(219, null);
        Log.d(this.TAG, O.b("updateBeautyView beautyOn: ", zP0), new Object[0]);
        Drawable drawable = ResourcesCompat.getDrawable(getResources(), R.drawable.ic_vp_shine, null);
        if (zP0 && drawable != null) {
            drawable.setColorFilter(Y.a.e(o.x(), true));
        }
        ImageView imageView = this.f19094i0;
        if (!MiThemeCompat.getImpl().getOperationBottom().pickerNeedBackGround(193, false)) {
            imageView.setBackground(null);
            imageView.setImageDrawable(null);
        }
        imageView.setImageDrawable(drawable);
    }

    @Override // V3.s1
    public final void Hc() {
        Log.d(this.TAG, "recorderTimeLineReady", new Object[0]);
        if (this.f19121w0) {
            return;
        }
        rf(1, this.f19077W);
        if (this.f19122x.getVisibility() != 0) {
            rf(-1, this.f19105o);
        }
        rf(1, this.f19122x);
    }

    public final void Hi(int i10) {
        float f10 = i10;
        this.d.setRotation(f10);
        this.e.setRotation(0.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.dx7);
        int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.dx8);
        if (isLandScape()) {
            layoutParams.topMargin = androidx.appcompat.widget.a.b(C3294f.f28100f, C3294f.f28101g, 2, dimensionPixelSize2);
            this.e.setLayoutParams(layoutParams);
        } else {
            if (i10 == 180) {
                this.d.setRotation(0.0f);
                this.e.setRotation(f10);
            }
            layoutParams.topMargin = C3290b.G() + dimensionPixelSize;
            this.e.setLayoutParams(layoutParams);
        }
    }

    public final void Ii(int i10) {
        VPItem vPItem = this.f19118u0;
        if (vPItem == null || vPItem.f19139j == null) {
            return;
        }
        if (!C3290b.U()) {
            this.f19124y.setEdgeFlags(0);
            return;
        }
        if (i10 == 0) {
            this.f19124y.setEdgeFlags(2);
        } else if (i10 == this.f19118u0.f19139j.size() - 1) {
            this.f19124y.setEdgeFlags(8);
        } else {
            this.f19124y.setEdgeFlags(10);
        }
    }

    @SuppressLint({"CheckResult"})
    public final void Ji() {
        if (this.f19097k.getVisibility() == 0 || !this.f19121w0) {
            return;
        }
        Map.Entry<Integer, a.b> entryFirstEntry = this.f19116t0.d().firstEntry();
        String str = entryFirstEntry == null ? "" : entryFirstEntry.getValue().b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f19097k.setImageBitmap(C1115e.g(str));
        this.f19097k.setVisibility(0);
    }

    @Override // V3.s1
    public final boolean K4() {
        return this.f19126z0;
    }

    public final void Ki(boolean z4) {
        if (z4) {
            this.f19106o0.setContentDescription(getContext().getString(R.string.esj));
            Drawable drawable = this.f19106o0.getDrawable();
            C2938j c2938j = this.f19110q0;
            if (drawable == c2938j) {
                return;
            }
            this.f19106o0.setImageDrawable(c2938j);
            this.f19110q0.f();
            return;
        }
        this.f19106o0.setContentDescription(getContext().getString(R.string.esi));
        Drawable drawable2 = this.f19106o0.getDrawable();
        C2938j c2938j2 = this.f19108p0;
        if (drawable2 == c2938j2) {
            return;
        }
        this.f19106o0.setImageDrawable(c2938j2);
        this.f19108p0.f();
    }

    public final void Td() {
        AlertDialog alertDialog = this.f19114s0;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.f19114s0.dismiss();
        }
        this.f19114s0 = null;
    }

    public final void We(boolean z4) {
        X3.e eVarA;
        boolean z7 = z4 && !zh();
        if (this.f19119v0) {
            if (z7) {
                ie(1, true, this.f19109q);
                return;
            } else {
                ie(-1, false, this.f19109q);
                return;
            }
        }
        if (X3.e.impl().isPresent() && ah() && (eVarA = X3.e.a()) != null) {
            eVarA.A6();
        }
        if (z4 && this.f19077W.getVisibility() == 0) {
            return;
        }
        if (!z7) {
            ie(-1, false, this.f19077W);
            return;
        }
        RecyclerView recyclerView = this.f19077W;
        boolean zU = C3290b.U();
        AnimatorSet animatorSet = this.f19080a;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.f19080a.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = zU ? ObjectAnimator.ofFloat(recyclerView, "translationX", -60.0f, 0.0f) : ObjectAnimator.ofFloat(recyclerView, "translationY", 60.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(recyclerView, "alpha", 0.01f, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f19080a = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.f19080a.setDuration(300L);
        this.f19080a.addListener(new m(this, recyclerView));
        this.f19080a.start();
    }

    public final void Yf() {
        if (this.mCurrentMode != 219) {
            y();
            return;
        }
        VPItem vPItem = (VPItem) Z.a.g().v(VPItem.class);
        if (this.f19083c.getVisibility() != 8 || vPItem == null) {
            return;
        }
        Log.d(this.TAG, "prepare vpItem : " + vPItem.f15870id, new Object[0]);
        com.xiaomi.microfilm.vlogpro.vp.a aVarA = this.f19112r0.a(X.g.d, vPItem.f15870id);
        this.f19118u0 = vPItem;
        this.f19116t0 = aVarA;
        RecyclerView recyclerView = this.f19077W;
        this.f19126z0 = false;
        FragmentActivity activity = getActivity();
        ArrayList arrayList = this.f19118u0.f19139j;
        VlogProSegmentAdapter vlogProSegmentAdapter = new VlogProSegmentAdapter();
        vlogProSegmentAdapter.f19164a = activity;
        vlogProSegmentAdapter.b = arrayList;
        vlogProSegmentAdapter.d = this;
        RequestOptions requestOptions = new RequestOptions();
        vlogProSegmentAdapter.f19167g = requestOptions;
        requestOptions.skipMemoryCache(true);
        requestOptions.diskCacheStrategy(DiskCacheStrategy.NONE);
        this.f19078Y = vlogProSegmentAdapter;
        vlogProSegmentAdapter.f19166f = this.f19116t0;
        vlogProSegmentAdapter.e = getDegree();
        recyclerView.setAdapter(this.f19078Y);
        recyclerView.setItemAnimator(new Nc.k());
        this.f19078Y.f();
        this.f19083c.setVisibility(0);
        this.mCurrentMode = 219;
        this.f19087f.setVisibility(0);
        this.f19101m.setVisibility(0);
        CameraSnapView cameraSnapView = this.f19101m;
        v0 v0VarB = v0.b(this.mCurrentMode);
        v0VarB.e = C0671c2.l(this.mCurrentMode, -1);
        v0VarB.d = C0671c2.o(this.mCurrentMode);
        C0671c2.q(this.mCurrentMode);
        cameraSnapView.setParameters(v0VarB);
        this.f19101m.s();
        this.f19081a0.setVisibility(8);
        this.f19111r.setVisibility(8);
        this.f19082b0.setVisibility(8);
        this.f19097k.setVisibility(8);
        this.f19091h.setVisibility(8);
        this.f19105o.setVisibility(8);
        ie(-1, false, this.f19099l);
        ie(-1, false, this.f19115t);
        ie(-1, false, this.f19117u);
        ie(-1, false, this.f19113s);
        ie(-1, false, this.f19120w);
        mi();
        Cf();
        r1 r1VarA = r1.a();
        if (yh() && !this.f19119v0) {
            r1VarA.hide();
        }
        r1VarA.o5(false, this.f19116t0.e() == 0);
    }

    public final void Zh(boolean z4) {
        Log.d(this.TAG, O.b("combineFinished ", z4), new Object[0]);
        this.d.setVisibility(8);
        this.d.removeCallbacks(this.b);
        this.f19074E0 = true;
        if (z4) {
            ActivityBase activityBase = (ActivityBase) getContext();
            if (activityBase == null || activityBase.Si().f18266i == null || activityBase.Si().f18266i.getModuleIndex() != 219) {
                Log.w(this.TAG, "combineSuccess and share is not allowed!!!", new Object[0]);
            } else {
                ((VlogProModule) activityBase.Si().f18266i).startSaveToLocal();
            }
        }
        if (this.f19084c0 && z4) {
            Log.d(this.TAG, "combineFinished and share", new Object[0]);
        } else {
            Log.d(this.TAG, "combineFinished and finish", new Object[0]);
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new U3(this, 5));
        }
    }

    @Override // V3.s1
    public final void b() {
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, true, false, false);
        bVarB.a();
        bVarB.d((int) ((Long) this.f19118u0.f19139j.get(this.f19116t0.f19178f)).longValue());
        this.f19101m.t(bVarB);
        r1.a().t();
        r1.a().j9(false);
    }

    @Override // com.android.camera.ui.j0
    public final boolean blockSnap() {
        return false;
    }

    @Override // V3.s1
    public final void c() {
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, false, false, false);
        bVarB.a();
        this.f19101m.t(bVarB);
        if (C0628t2.f402f.d) {
            this.f19101m.setContentDescription(getString(R.string.eu4));
        }
    }

    @Override // com.android.camera.ui.j0
    @JacocoForceIgnore
    public final boolean canMultiCaptureByRunningCondition() {
        return false;
    }

    @Override // com.android.camera.ui.j0
    public final Boolean canMultiCaptureByStableCondition() {
        return Boolean.FALSE;
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.ui.j0
    @JacocoForceIgnore
    public final boolean canSnap() {
        return false;
    }

    @Override // V3.s1
    public final void d() {
        this.f19112r0.updateState(4);
        X3.e eVarA = X3.e.a();
        if (eVarA != null) {
            eVarA.A6();
        }
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, true, false, false);
        bVarB.a();
        this.f19101m.l(bVarB);
        r1.a().Xd();
    }

    @Override // V3.s1
    public final void f() {
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, false, false, false);
        bVarB.a();
        this.f19101m.k(bVarB);
        this.f19101m.a();
        this.f19112r0.updateState(3);
        if (C0628t2.f402f.d) {
            this.f19101m.setContentDescription(getString(R.string.eu4));
        }
        r1.a().k();
    }

    @Override // V3.s1
    public final void g(Uri uri, String str) {
        this.f19085d0 = uri;
        if (this.f19084c0) {
            this.f19117u.setVisibility(0);
            this.f19082b0.setVisibility(8);
            if (this.f19088f0) {
                InterfaceC1088p.impl().ifPresent(new A.C(28));
            } else {
                C1111a.d(getContext(), this.f19085d0, true);
            }
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return -12;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ee0;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentVlogProProcess";
    }

    @Override // V3.s1
    public final void h() {
        if (ah()) {
            yi();
        }
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, true, false, false);
        bVarB.a();
        this.f19101m.p(bVarB);
        this.f19112r0.updateState(4);
        if (C0628t2.f402f.d) {
            this.f19101m.setContentDescription(getString(R.string.eu_));
        }
        r1.a().q();
    }

    @Override // V3.s1
    public final ContentValues i() {
        return this.f19086e0;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @SuppressLint({"WrongConstant"})
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f19083c = view;
        this.d = (FrameLayout) view.findViewById(R.id.vv_preview_center_pro);
        this.e = (TextView) view.findViewById(R.id.vv_stability_newTip_text_pro);
        this.f19091h = (FrameLayout) view.findViewById(R.id.vv_preview_top);
        this.f19093i = (FrameLayout) view.findViewById(R.id.vv_preview_layout);
        this.f19095j = (FrameLayout) view.findViewById(R.id.vv_process_video_cover);
        this.f19097k = (ImageView) view.findViewById(R.id.vv_preview_thumb);
        this.f19081a0 = (ProgressBar) view.findViewById(R.id.vv_concat_progress);
        this.f19082b0 = (ProgressBar) view.findViewById(R.id.vv_share_progress);
        this.f19122x = (RelativeLayout) view.findViewById(R.id.vp_video_segment_layout);
        this.f19124y = (EdgeGradientView) view.findViewById(R.id.vp_video_item_scrollview);
        this.f19077W = (RecyclerView) view.findViewById(R.id.vp_video_item_list);
        this.f19076V = new CenterLayoutManager(getActivity());
        this.f19077W.setFocusable(false);
        this.f19077W.setVisibility(0);
        Context context = getContext();
        VlogProSegmentItemPadding vlogProSegmentItemPadding = new VlogProSegmentItemPadding();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.du6);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.dta);
        vlogProSegmentItemPadding.d = dimensionPixelSize2;
        int i10 = dimensionPixelSize2 - dimensionPixelSize;
        vlogProSegmentItemPadding.b = i10;
        vlogProSegmentItemPadding.f19174a = i10;
        vlogProSegmentItemPadding.f19175c = dimensionPixelSize2 - (dimensionPixelSize * 2);
        vlogProSegmentItemPadding.e = I.b(context);
        this.f19079Z = vlogProSegmentItemPadding;
        this.f19077W.addItemDecoration(vlogProSegmentItemPadding);
        this.f19077W.addOnScrollListener(new b());
        this.f19105o = (FrameLayout) view.findViewById(R.id.vp_segment_reset_view);
        this.f19107p = (ImageView) view.findViewById(R.id.vp_segment_reset_bg);
        this.f19103n = (TextView) view.findViewById(R.id.vp_recording_count_down_text);
        this.f19071B0 = view.findViewById(R.id.count_down_layout);
        this.f19109q = (TextView) view.findViewById(R.id.vp_cancel_reset_record);
        CameraSnapView cameraSnapView = (CameraSnapView) view.findViewById(R.id.vv_preview_save_circle);
        this.f19101m = cameraSnapView;
        cameraSnapView.setSnapListener(this);
        this.f19111r = (ImageView) view.findViewById(R.id.vv_preview_operation_image);
        this.f19113s = (LottieAnimationView) view.findViewById(R.id.vv_preview_save);
        this.f19115t = (ImageView) view.findViewById(R.id.vv_preview_back);
        ImageView imageView = (ImageView) view.findViewById(R.id.vv_preview_share);
        this.f19117u = imageView;
        imageView.setImageDrawable(getContext().getDrawable(R.drawable.ic_vector_share_cv));
        ImageView imageView2 = (ImageView) view.findViewById(R.id.vv_preview_play);
        this.f19099l = imageView2;
        imageView2.setImageDrawable(C1504h.d(R.drawable.ic_vector_play_cv, getContext(), R.drawable.ic_vector_play_cv_bg));
        this.f19120w = (ImageView) view.findViewById(R.id.vv_preview_next);
        this.f19092h0 = (ImageView) view.findViewById(R.id.vp_camera_picker);
        this.f19094i0 = (ImageView) view.findViewById(R.id.vp_beauty_image);
        this.f19104n0 = (FrameLayout) view.findViewById(R.id.vp_video_play_layout);
        this.f19106o0 = (LottieAnimationView) view.findViewById(R.id.vp_video_play);
        M.i.j(0.98f, this.f19115t, this.f19117u, this.f19099l, this.f19092h0, this.f19094i0, this.f19120w);
        M.i.j(0.98f, this.f19113s);
        M.i.g(R.color.vp_cancel_reset_btn_bg, this.f19109q);
        M.i.g(R.color.vp_reset_record_btn_bg, this.f19107p);
        this.f19101m.setOnClickListener(this);
        this.f19113s.setOnClickListener(this);
        this.f19115t.setOnClickListener(this);
        this.f19117u.setOnClickListener(this);
        this.f19099l.setOnClickListener(this);
        this.f19092h0.setOnClickListener(this);
        this.f19120w.setOnClickListener(this);
        this.f19106o0.setOnClickListener(this);
        this.f19107p.setOnClickListener(this);
        this.f19109q.setOnClickListener(this);
        this.f19091h.setOnClickListener(this);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        this.f19094i0.setVisibility(0);
        this.f19094i0.setOnClickListener(this);
        this.f19087f = (FrameLayout) view.findViewById(R.id.vv_preview_bottom_action);
        this.f19089g = (FrameLayout) view.findViewById(R.id.vv_preview_bottom_parent);
        com.android.camera.data.observeable.e eVar = (com.android.camera.data.observeable.e) Z.a.d().a(com.android.camera.data.observeable.e.class);
        this.f19112r0 = eVar;
        eVar.rollbackData();
        this.f19112r0.f12840a.a(this).subscribe(new C0569h2(this, 2));
        if (this.mCurrentMode != 219) {
            y();
        }
        this.f19108p0 = new C2938j();
        this.f19108p0.i(C2933e.d(Global.getApplication().getApplicationContext(), R.raw.vlog_pro_preview_playing).f23988a);
        this.f19108p0.t(0);
        this.f19110q0 = new C2938j();
        this.f19110q0.i(C2933e.d(Global.getApplication().getApplicationContext(), R.raw.vlog_pro_preview_pause).f23988a);
        this.f19110q0.t(0);
        if (7 == this.f19112r0.getCurrentState()) {
            this.f19106o0.setImageDrawable(this.f19108p0);
        } else if (8 == this.f19112r0.getCurrentState()) {
            this.f19106o0.setImageDrawable(this.f19110q0);
        }
        this.d.setVisibility(8);
        M.i.m(this.f19106o0);
    }

    @Override // com.android.camera.ui.j0
    public final boolean isFeatureEnable() {
        return true;
    }

    public final void ke(boolean z4, boolean z7) {
        if (!z4 || zh()) {
            animateViews(-1, false, (View) this.f19109q);
            ie(-1, false, this.f19077W);
        } else {
            int i10 = this.f19119v0 ? -1 : 1;
            ie(i10, z7, this.f19077W);
            animateViews(-i10, z7, this.f19109q);
        }
    }

    public final void mf(boolean z4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f19124y.getLayoutParams();
        VlogProSegmentItemPadding vlogProSegmentItemPadding = (VlogProSegmentItemPadding) this.f19077W.getItemDecorationAt(0);
        if (!z4) {
            ie(-1, false, this.f19104n0);
            this.f19124y.setVisibility(0);
            if (C3290b.U()) {
                marginLayoutParams.bottomMargin = 0;
            } else {
                this.f19124y.setEdgeFlags(0);
            }
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.topMargin = 0;
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.du1);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.duk) - dimensionPixelSize;
        int left = this.f19077W.getLeft();
        int i10 = I.b(getContext()) ? (-dimensionPixelSize2) + left : dimensionPixelSize2 - left;
        ObjectAnimator objectAnimatorOfFloat = C3290b.U() ? ObjectAnimator.ofFloat(this.f19124y, "translationY", 0.0f, i10) : ObjectAnimator.ofFloat(this.f19124y, "translationX", 0.0f, i10);
        this.f19075F0 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.addListener(new c(vlogProSegmentItemPadding, dimensionPixelSize, marginLayoutParams, dimensionPixelSize2));
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
    }

    public final void mi() {
        boolean zYh = yh();
        r1 r1VarA = r1.a();
        Log.d(this.TAG, O.b("onSegmentsChanged isRecordFinish: ", zYh), new Object[0]);
        if (!yh()) {
            if (r1VarA != null) {
                r1VarA.show();
            }
            this.f19112r0.updateState(2);
            return;
        }
        this.f19126z0 = true;
        if (this.f19119v0) {
            this.f19119v0 = false;
            this.f19123x0 = true;
            p1.a().B();
        } else {
            Cf();
        }
        if (r1VarA != null) {
            r1VarA.hide();
        }
        this.f19112r0.updateState(5);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        Yf();
        We(true);
        Gi();
        if (yh()) {
            ui(this.f19100l0);
        }
    }

    @Override // V3.s1
    public final void o() {
        final boolean z4 = false;
        if (!isAdded()) {
            Log.d(this.TAG, "showExitConfirm err, not added", new Object[0]);
            return;
        }
        if (this.f19112r0.getCurrentState() == 10) {
            return;
        }
        AlertDialog alertDialog = this.f19114s0;
        if (alertDialog == null || !alertDialog.isShowing()) {
            final boolean z7 = this.f19115t.getVisibility() == 0;
            com.xiaomi.microfilm.vlogpro.vp.a aVar = this.f19116t0;
            boolean z10 = aVar != null && aVar.f19179g.size() > 0;
            AlertDialog.a aVar2 = new AlertDialog.a(getContext());
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.ee1, (ViewGroup) null);
            final CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.vp_dialog_checkbox);
            if (z10 && !z7) {
                z4 = true;
            }
            if (z4) {
                TextView textView = (TextView) viewInflate.findViewById(R.id.vp_dialog_checkbox_message);
                textView.setText(R.string.fp5);
                textView.setOnClickListener(new Nc.g(checkBox, 0));
                checkBox.setChecked(true);
                aVar2.K(viewInflate);
            }
            Fi("vv_exit", null, null);
            aVar2.H(R.string.fp4);
            aVar2.B(R.string.fp3, new DialogInterface.OnClickListener() { // from class: Nc.h
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    FragmentVlogProProcess.Zc(this.f5776a, checkBox, z7, z4);
                }
            });
            aVar2.s(R.string.gm_, new Nc.i(this, 0));
            this.f19114s0 = aVar2.L();
        }
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        return Af();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f19081a0.getVisibility() == 0 || this.f19111r.getVisibility() == 0 || this.f19082b0.getVisibility() == 0) {
            return;
        }
        Af();
        if (view.getId() != R.id.vp_beauty_image && ah()) {
            yi();
        }
        switch (view.getId()) {
            case R.id.vp_beauty_image /* 2131429752 */:
                LogU.i(this.TAG, "onClick: vp_beauty_image");
                yi();
                break;
            case R.id.vp_camera_picker /* 2131429753 */:
                LogU.i(this.TAG, "onClick: vp_camera_picker");
                InterfaceC1088p.impl().ifPresent(new Nc.j(view, 0));
                break;
            case R.id.vp_cancel_reset_record /* 2131429754 */:
                LogU.i(this.TAG, "onClick: vp_cancel_reset_record");
                Fi("remake_cancel", this.f19118u0.f19133a, null);
                Fh();
                break;
            case R.id.vp_segment_reset_bg /* 2131429771 */:
                LogU.i(this.TAG, "onClick: vp_segment_reset_view index: " + this.f19090g0);
                int i10 = this.f19090g0;
                boolean zYh = yh();
                LogU.i(this.TAG, "onRemoveSelectedItem position=" + i10 + ", recordFinish: " + zYh);
                ti(false);
                this.f19126z0 = false;
                if (zYh) {
                    this.f19119v0 = true;
                    this.f19073D0.postDelayed(new S3(this, 8), 400L);
                    g.a.f8386a.d(r1.class).ifPresent(new G(26));
                    wi(i10);
                    this.f19112r0.updateState(2);
                    Fi("edit_reverse_segment", this.f19118u0.f19133a, null);
                } else {
                    this.f19116t0.b(i10);
                    VlogProSegmentAdapter vlogProSegmentAdapter = this.f19078Y;
                    vlogProSegmentAdapter.f19166f = this.f19116t0;
                    vlogProSegmentAdapter.f19167g.skipMemoryCache(true);
                    vlogProSegmentAdapter.notifyItemChanged(vlogProSegmentAdapter.f19165c);
                    Fi("reverse_segment", this.f19118u0.f19133a, String.valueOf(i10 + 1));
                }
                r1.a().O5(this.f19118u0, i10);
                Af();
                break;
            case R.id.vp_video_play /* 2131429777 */:
                LogU.i(this.TAG, "onClick: vp_video_play");
                Fi("edit_play", this.f19118u0.f19133a, null);
                if (this.f19112r0.getCurrentState() != 8) {
                    VlogProSegmentAdapter vlogProSegmentAdapter2 = this.f19078Y;
                    if (vlogProSegmentAdapter2 != null) {
                        if (this.f19125y0) {
                            vlogProSegmentAdapter2.e(0);
                            xi(0, this.f19076V);
                        } else {
                            vlogProSegmentAdapter2.notifyItemChanged(this.f19090g0);
                        }
                        C1439d.f().r();
                        Ai(this.f19116t0.f19178f, true, false);
                    }
                } else {
                    ti(false);
                }
                break;
            case R.id.vv_preview_back /* 2131429818 */:
                LogU.i(this.TAG, "onClick: vv_preview_back");
                o();
                break;
            case R.id.vv_preview_next /* 2131429830 */:
                LogU.i(this.TAG, "onClick: vv_preview_next");
                p1 p1VarA = p1.a();
                if (yh()) {
                    if (p1VarA == null || p1VarA.S()) {
                        ((VlogProModule) ((ActivityBase) getContext()).Si().f18266i).showPreview();
                        Fi("edit_video_generation", this.f19118u0.f19133a, null);
                        this.f19121w0 = true;
                        this.f19074E0 = false;
                        Eg();
                    }
                }
                break;
            case R.id.vv_preview_play /* 2131429832 */:
                LogU.i(this.TAG, "onClick: vv_preview_play");
                Fi("save_play_segment", this.f19118u0.f19133a, null);
                Log.d(this.TAG, "resumePlay", new Object[0]);
                if (yh()) {
                    if (this.f19112r0.getCurrentState() == 7) {
                        p1 p1VarA2 = p1.a();
                        if (p1VarA2 != null) {
                            this.f19112r0.updateState(8);
                            p1VarA2.q();
                        }
                    } else {
                        Eg();
                    }
                    break;
                }
                break;
            case R.id.vv_preview_save /* 2131429833 */:
                LogU.i(this.TAG, "onClick: vv_preview_save");
                Fi("play_save", this.f19118u0.f19133a, null);
                if (this.f19085d0 == null) {
                    this.f19084c0 = false;
                    Bi();
                } else {
                    vi(true, false);
                }
                break;
            case R.id.vv_preview_share /* 2131429835 */:
                LogU.i(this.TAG, "onClick: vv_preview_share");
                Fi("play_share", this.f19118u0.f19133a, null);
                if (this.f19085d0 == null) {
                    this.f19084c0 = true;
                    Bi();
                } else if (!this.f19088f0) {
                    C1111a.d(getContext(), this.f19085d0, true);
                } else {
                    InterfaceC1088p.impl().ifPresent(new A.C(28));
                }
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.d.removeCallbacks(this.b);
        if (this.d.getVisibility() == 0) {
            this.d.setVisibility(8);
        }
        super.onDestroy();
        Log.d(this.TAG, "onDestroy", new Object[0]);
        VlogProSegmentAdapter vlogProSegmentAdapter = this.f19078Y;
        if (vlogProSegmentAdapter != null) {
            vlogProSegmentAdapter.d = null;
        }
        M.i.d(this.f19109q);
        M.i.d(this.f19107p);
        this.f19111r.clearAnimation();
        Td();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        ObjectAnimator objectAnimator = this.f19075F0;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            return;
        }
        this.f19075F0.cancel();
        this.f19075F0 = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        Log.d(this.TAG, "onPause", new Object[0]);
        this.f19088f0 = true;
        if (this.f19119v0) {
            Fh();
        } else {
            ti(true);
        }
    }

    @Override // com.xiaomi.milab.videosdk.interfaces.PlayCallback
    @SuppressLint({"WrongConstant"})
    public final void onPlayEOF() {
        Log.d(this.TAG, "onPlayEOF", new Object[0]);
        this.f19125y0 = true;
        this.f19112r0.updateState(9);
    }

    @Override // com.xiaomi.milab.videosdk.interfaces.PlayCallback
    @SuppressLint({"WrongConstant"})
    public final void onPlayTimelinePosition(long j10) {
        VlogProSegmentAdapter vlogProSegmentAdapter;
        if (this.f19102m0) {
            ArrayList<Long> arrayList = this.f19118u0.f19140k;
            int i10 = 0;
            for (int i11 = 0; i11 < arrayList.size() && (j10 > arrayList.get(i11).longValue() || j10 <= 0); i11++) {
                if (i11 != arrayList.size() - 1) {
                    i10 = i11;
                }
            }
            Log.d(this.TAG, "onPlayTimelinePosition positionTime: " + j10 + ", index: " + i10, new Object[0]);
            int i12 = this.f19116t0.f19178f;
            if (this.f19112r0.getCurrentState() != 8 || i12 == i10 || (vlogProSegmentAdapter = this.f19078Y) == null) {
                return;
            }
            vlogProSegmentAdapter.e(i10);
            xi(i10, this.f19076V);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Log.d(this.TAG, "onResume", new Object[0]);
        this.f19088f0 = false;
        if (this.f19116t0 != null && !yh()) {
            int iE = this.f19116t0.e();
            int i10 = this.f19072C0;
            if (iE != i10 || this.f19116t0.d().get(Integer.valueOf(i10 + 1)) != null) {
                this.f19072C0 = this.f19116t0.e();
                z0(this.f19116t0);
            }
        }
        if (this.f19074E0) {
            this.f19082b0.setVisibility(8);
            this.f19117u.setVisibility(0);
        }
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapClick() {
        if (this.f19081a0.getVisibility() == 0 || this.f19111r.getVisibility() == 0 || this.f19082b0.getVisibility() == 0) {
            return;
        }
        if (this.f19120w.getVisibility() == 0) {
            this.f19120w.performClick();
            return;
        }
        if (this.f19113s.getVisibility() == 0) {
            this.f19113s.performClick();
            return;
        }
        Camera camera = (Camera) getContext();
        if (camera == null || camera.f11991m) {
            return;
        }
        J j10 = camera.Si().f18266i;
        if ((j10 == null || !j10.getUserEventMgr().isIgnoreTouchEvent() || j10.getCameraManager().i0()) && this.mCurrentMode == 219) {
            InterfaceC1088p.impl().ifPresent(new C0534a2(22));
        }
    }

    @Override // com.android.camera.ui.j0
    @JacocoForceIgnore
    public final void onSnapDragging() {
    }

    @Override // com.android.camera.ui.j0
    @JacocoForceIgnore
    public final void onSnapLongPress() {
    }

    @Override // com.android.camera.ui.j0
    @JacocoForceIgnore
    public final void onSnapLongPressCancelIn() {
    }

    @Override // com.android.camera.ui.j0
    @JacocoForceIgnore
    public final void onSnapLongPressCancelOut() {
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapPrepare() {
    }

    @Override // com.xiaomi.milab.videosdk.interfaces.PlayCallback
    public final void onTimelineSeekComplete(long j10) {
        Log.d(this.TAG, "onTimelineSeekComplete mWaitingPlayerReset: " + this.f19123x0, new Object[0]);
        if (this.f19123x0) {
            this.f19123x0 = false;
            this.f19100l0.setVisibility(0);
        }
    }

    @Override // com.xiaomi.milab.videosdk.interfaces.PlayCallback
    @SuppressLint({"WrongConstant"})
    public final void onTimelineStateChanged(int i10) {
        Log.d(this.TAG, C0644w3.i("onTimelineStateChanged state: ", i10 != 1 ? i10 != 2 ? 9 : 7 : 8), new Object[0]);
    }

    @Override // com.xiaomi.milab.videosdk.interfaces.PlayCallback
    @JacocoForceIgnore
    public final void onTimelineSurfaceChange(int i10) {
        Log.d(this.TAG, C0644w3.i("onTimelineSurfaceChange i", i10), new Object[0]);
    }

    @Override // com.android.camera.ui.j0
    @JacocoForceIgnore
    public final void onTrackSnapMissTaken(long j10) {
    }

    @Override // com.android.camera.ui.j0
    @JacocoForceIgnore
    public final void onTrackSnapTaken(long j10) {
    }

    @Override // V3.s1
    public final void p(ContentValues contentValues) {
        this.f19085d0 = null;
        this.f19086e0 = contentValues;
        C3134a c3134a = new C3134a(Global.getApplication());
        this.f19070A0 = c3134a;
        c3134a.a();
        this.f19070A0.d = this.f19086e0;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        VPItem vPItem = (VPItem) Z.a.g().v(VPItem.class);
        if (vPItem == null) {
            Yf();
            return;
        }
        com.xiaomi.microfilm.vlogpro.vp.a aVarA = this.f19112r0.a(X.g.d, vPItem.f15870id);
        ArrayList arrayList = vPItem.f19139j;
        if (aVarA == null || arrayList == null || aVarA.e() != arrayList.size()) {
            Yf();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        list.add(this.f19101m);
        list.add(this.f19092h0);
        list.add(this.f19094i0);
        list.add(this.f19103n);
        list.add(this.f19106o0);
        list.add(this.f19120w);
        list.add(this.f19099l);
        list.add(this.f19111r);
        list.add(this.f19115t);
        list.add(this.f19117u);
        list.add(this.f19113s);
        Hi(i10);
        RecyclerView recyclerView = this.f19077W;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = this.f19077W.getChildAt(i11);
                list.add(childAt.findViewById(R.id.vp_segment_duration));
                list.add(childAt.findViewById(R.id.vp_segment_index));
                list.add(childAt.findViewById(R.id.vp_long_item_selected_more));
            }
        }
        VlogProSegmentAdapter vlogProSegmentAdapter = this.f19078Y;
        if (vlogProSegmentAdapter == null) {
            return;
        }
        vlogProSegmentAdapter.e = i10;
        int iFindFirstVisibleItemPosition = this.f19076V.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.f19076V.findLastVisibleItemPosition();
        for (int i12 = 0; i12 < iFindFirstVisibleItemPosition; i12++) {
            this.f19078Y.notifyItemChanged(i12);
        }
        while (true) {
            iFindLastVisibleItemPosition++;
            if (iFindLastVisibleItemPosition >= this.f19078Y.b.size()) {
                return;
            } else {
                this.f19078Y.notifyItemChanged(iFindLastVisibleItemPosition);
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(s1.class, this);
        registerBackStack(this);
    }

    public final void ri(int i10, boolean z4) {
        ArrayList arrayList = this.f19118u0.f19139j;
        if (i10 < 0 || i10 >= arrayList.size()) {
            X.k(i10, "onItemSelected position=", this.TAG);
        } else {
            String str = this.TAG;
            StringBuilder sbG = Mf.f.g(i10, "onItemSelected position=", ", duration=");
            sbG.append(arrayList.get(i10));
            LogU.i(str, sbG.toString());
        }
        this.f19072C0 = i10;
        xi(i10, this.f19076V);
        Af();
        Ii(i10);
        boolean zYh = yh();
        boolean z7 = this.f19116t0.c(this.f19090g0) != null;
        if (zYh) {
            Ai(i10, false, false);
        } else {
            wi(i10);
            if (z7) {
                this.f19126z0 = true;
                Ci();
            } else {
                this.f19126z0 = false;
                Ei();
            }
        }
        if (z4) {
            if (zYh) {
                Fi("edit_play_segment", this.f19118u0.f19133a, null);
            } else {
                Fi(z7 ? "play_segment" : "click_segment", this.f19118u0.f19133a, String.valueOf(i10 + 1));
            }
        }
    }

    public final void si(int i10, int i11, int[] iArr) {
        if (this.f19077W.isAnimating() || this.f19105o.getVisibility() == 0) {
            Log.d(this.TAG, "resetRecordBubble show ignore", new Object[0]);
            return;
        }
        int i12 = getResources().getDisplayMetrics().widthPixels;
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.du6);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.duc);
        boolean zB = I.b(getContext());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f19105o.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f19122x.getLayoutParams();
        if (C3290b.U()) {
            marginLayoutParams.leftMargin = iArr[0] + dimensionPixelOffset;
            marginLayoutParams.topMargin = androidx.appcompat.widget.a.b(i11, dimensionPixelOffset2, 2, iArr[1] - marginLayoutParams2.topMargin);
        } else {
            int i13 = iArr[0];
            marginLayoutParams.setMarginStart(zB ? ((i12 - i13) - i10) + dimensionPixelOffset : i13 - dimensionPixelOffset);
        }
        this.f19105o.setLayoutParams(marginLayoutParams);
        rf(1, this.f19105o);
    }

    public final void ti(boolean z4) {
        if (this.f19121w0 && this.f19112r0.getCurrentState() == 10) {
            Log.d(this.TAG, "pausePlay isFullSegmentsCombing...", new Object[0]);
            return;
        }
        boolean zYh = yh();
        Log.d(this.TAG, O.b("pausePlay isRecordFinish: ", zYh), new Object[0]);
        if (!zYh) {
            Ei();
            return;
        }
        p1 p1VarA = p1.a();
        XmsTextureView xmsTextureView = this.f19100l0;
        if (xmsTextureView == null || !xmsTextureView.isCreated() || p1VarA == null) {
            Log.d(this.TAG, "pausePlay err", new Object[0]);
            return;
        }
        if (z4) {
            Ji();
            this.f19112r0.updateState(5);
        } else {
            this.f19112r0.updateState(7);
        }
        p1VarA.k();
    }

    public final void ui(XmsTextureView xmsTextureView) {
        this.f19125y0 = true;
        p1 p1VarA = p1.a();
        if (p1VarA == null || xmsTextureView == null || p1VarA.S()) {
            return;
        }
        Log.d(this.TAG, "preparePlayer", new Object[0]);
        p1VarA.G(xmsTextureView, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(s1.class, this);
        unRegisterBackStack(this);
    }

    @Override // V3.s1
    public final void updateRecordingTime(String str) {
        this.f19103n.setText(str);
    }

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
    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"NotifyDataSetChanged"})
    public final void updateView(View view, @Nullable Bundle bundle) {
        this.f19076V.setOrientation(C3290b.U() ? 1 : 0);
        this.f19076V.f13633a = true;
        Hi(getDegree());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f19087f.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f19089g.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f19122x.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.f19091h.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f19071B0.getLayoutParams();
        marginLayoutParams3.topMargin = C3290b.H();
        this.f19091h.setLayoutParams(marginLayoutParams3);
        if (C3290b.U()) {
            this.f19124y.setEdgeHeight(getResources().getDimensionPixelSize(R.dimen.b9e));
            this.f19124y.setEdgeFlags(10);
            this.f19076V.setReverseLayout(true);
            this.f19077W.setLayoutManager(this.f19076V);
            Ii(this.f19072C0);
            Optional<c1.l> optionalB = getCameraMainViewModel().b();
            if (!optionalB.isPresent()) {
                return;
            }
            C1055f c1055fC = optionalB.get().c();
            if (c1055fC != null) {
                FrameLayout.LayoutParams layoutParamsA = C1056g.a(getContext(), c1055fC.a(), C3294f.f28108n);
                layoutParams.topMargin = layoutParamsA.topMargin;
                layoutParams2.topMargin = layoutParamsA.topMargin;
                layoutParams.bottomMargin = layoutParamsA.bottomMargin;
                layoutParams2.bottomMargin = layoutParamsA.bottomMargin;
            }
            layoutParams.gravity = 5;
            layoutParams.width = C3290b.C();
            layoutParams.rightMargin = C3290b.B();
            layoutParams.leftMargin = C3294f.f28102h - layoutParams.width;
            int fatAlignHorizontal = getFatAlignHorizontal();
            alignSnapBottom(fatAlignHorizontal, this.f19115t, this.f19094i0);
            alignSnapTop(fatAlignHorizontal, this.f19092h0, this.f19117u, this.f19082b0);
            marginLayoutParams2.leftMargin = getResources().getDimensionPixelOffset(R.dimen.dtp);
            marginLayoutParams2.topMargin = getResources().getDimensionPixelOffset(R.dimen.dtq);
            if (C3294f.f28108n) {
                this.f19106o0.setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.play_switch_on_btn, null));
            } else {
                this.f19106o0.setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.play_switch_on_btn_black, null));
            }
            if (this.f19098k0 != null) {
                FrameLayout.LayoutParams layoutParamsSf = sf(1);
                this.f19093i.setLayoutParams(layoutParamsSf);
                this.f19093i.setLayoutParams(layoutParamsSf);
                this.f19093i.removeAllViews();
                this.f19093i.addView(this.f19098k0);
                this.f19098k0.setLoop(true);
                this.f19098k0.setClearSurface(false);
                this.f19098k0.setRotateDegrees(0);
                this.f19098k0.setVisibility(4);
                this.f19098k0.setScaleType(C3294f.f28108n ? 3 : 6);
            }
        }
        if (C3290b.S() || C3290b.L()) {
            this.f19124y.setEdgeFlags(0);
            this.f19076V.setReverseLayout(false);
            this.f19077W.setLayoutManager(this.f19076V);
            layoutParams.gravity = 80;
            layoutParams.height = C3290b.i();
            marginLayoutParams.height = Math.round(C3290b.h() * 0.7f);
            marginLayoutParams.bottomMargin = C3290b.j();
            marginLayoutParams.topMargin = Math.round(C3290b.h() * 0.3f);
            int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.dun) + C3290b.j();
            marginLayoutParams2.bottomMargin = dimensionPixelOffset;
            layoutParams2.bottomMargin = dimensionPixelOffset;
            marginLayoutParams3.height = C3290b.E();
            if (C3290b.f()) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.k0();
            }
            r5.c.d(getContext(), this.f19115t, this.f19094i0);
            r5.c.e(getContext(), this.f19092h0, this.f19117u, this.f19082b0);
            C1504h.f(false, this.f19115t, this.f19117u, this.f19082b0, this.f19099l);
        }
        Drawable drawableD = C1504h.d(R.drawable.ic_vector_picker_vp, getContext(), R.drawable.ic_vector_picker_vp_bg);
        ImageView imageView = this.f19092h0;
        if (!MiThemeCompat.getImpl().getOperationBottom().pickerNeedBackGround(193, false)) {
            imageView.setBackground(null);
            imageView.setImageDrawable(null);
        }
        imageView.setImageDrawable(drawableD);
        VlogProSegmentAdapter vlogProSegmentAdapter = this.f19078Y;
        if (vlogProSegmentAdapter != null) {
            vlogProSegmentAdapter.notifyDataSetChanged();
        }
        F8(false);
    }

    public final void vi(final boolean z4, boolean z7) {
        Log.d(this.TAG, O.b("quitLiveRecordPreview completed: ", z4), new Object[0]);
        this.f19074E0 = false;
        this.f19122x.setVisibility(8);
        this.f19081a0.setVisibility(8);
        this.f19111r.setVisibility(8);
        this.f19111r.clearAnimation();
        this.f19082b0.setVisibility(8);
        this.f19099l.setVisibility(8);
        this.f19097k.setImageBitmap(null);
        this.f19077W.setAdapter(null);
        this.f19078Y = null;
        this.f19121w0 = false;
        this.f19119v0 = false;
        Di();
        this.f19112r0.rollbackData();
        if (this.f19116t0 != null) {
            if (z4) {
                Log.d(this.TAG, "finish: remove", new Object[0]);
                this.f19116t0.i();
            } else {
                Log.d(this.TAG, O.b("checked: confirm cache: ", z7), new Object[0]);
                com.xiaomi.microfilm.vlogpro.vp.a aVar = this.f19116t0;
                TreeMap<Integer, a.b> treeMap = aVar.f19180h;
                if (treeMap != null) {
                    TreeMap<Integer, a.b> treeMap2 = aVar.f19179g;
                    if (z7) {
                        com.xiaomi.microfilm.vlogpro.vp.a.a(treeMap2, treeMap);
                    } else {
                        com.xiaomi.microfilm.vlogpro.vp.a.a(treeMap, treeMap2);
                    }
                } else if (!z7) {
                    aVar.i();
                }
            }
        }
        g.a.f8386a.d(r1.class).ifPresent(new A.C(22));
        this.f19085d0 = null;
        InterfaceC1088p.impl().ifPresent(new Consumer() { // from class: Nc.e
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                InterfaceC1088p interfaceC1088p = (InterfaceC1088p) obj;
                if (z4) {
                    interfaceC1088p.onReviewDoneClicked();
                } else {
                    interfaceC1088p.onReviewCancelClicked();
                }
            }
        });
    }

    @Override // V3.s1
    public final C3134a w() {
        return this.f19070A0;
    }

    public final void wi(int i10) {
        p1 p1VarA = p1.a();
        if (p1VarA != null) {
            p1VarA.Z(i10);
        }
        r1 r1VarA = r1.a();
        if (r1VarA == null || this.f19116t0.c(this.f19090g0) != null || this.f19088f0) {
            return;
        }
        r1VarA.O5(this.f19118u0, i10);
    }

    public final void xi(int i10, CenterLayoutManager centerLayoutManager) {
        this.f19090g0 = i10;
        this.f19116t0.f19178f = i10;
        int itemCount = centerLayoutManager.getItemCount();
        int iFindFirstCompletelyVisibleItemPosition = centerLayoutManager.findFirstCompletelyVisibleItemPosition();
        int iFindLastCompletelyVisibleItemPosition = centerLayoutManager.findLastCompletelyVisibleItemPosition();
        if (iFindFirstCompletelyVisibleItemPosition < 0 || iFindLastCompletelyVisibleItemPosition < 0) {
            return;
        }
        if (i10 > iFindFirstCompletelyVisibleItemPosition) {
            if (i10 >= iFindLastCompletelyVisibleItemPosition) {
                centerLayoutManager.scrollToPosition(Math.min(i10 + 1, itemCount - 1));
                return;
            }
            return;
        }
        int width = this.f19079Z.d;
        View viewFindViewByPosition = centerLayoutManager.findViewByPosition(i10);
        if (i10 >= 0 && viewFindViewByPosition != null) {
            width = viewFindViewByPosition.getWidth() + (this.f19079Z.d * 2);
        }
        centerLayoutManager.scrollToPositionWithOffset(Math.max(0, i10), width);
    }

    @Override // V3.s1
    public final void y() {
        if (this.mCurrentMode == 219) {
            r1.a().o5(true, true);
        }
        View view = this.f19083c;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final boolean yh() {
        com.xiaomi.microfilm.vlogpro.vp.a aVar = this.f19116t0;
        return aVar != null && aVar.e() == this.f19118u0.f19139j.size();
    }

    public final void yi() {
        if (this.f19112r0.getCurrentState() == 4) {
            return;
        }
        boolean zAh = ah();
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        List<com.android.camera.data.data.d> listY = d0Var.y();
        InterfaceC1065d0.impl().ifPresent(new P.a(9));
        V3.B.impl().ifPresent(new com.android.camera.features.mode.capture.w(0, d0Var, listY));
        boolean z4 = false;
        if (!this.f19119v0 ? this.f19077W.getVisibility() != 0 : this.f19109q.getVisibility() != 0) {
            z4 = true;
        }
        if (!zAh || z4) {
            F8(!zAh);
        }
    }

    @Override // V3.s1
    public final void z0(com.xiaomi.microfilm.vlogpro.vp.a aVar) {
        VlogProSegmentAdapter vlogProSegmentAdapter;
        if (!isAdded()) {
            Log.d(this.TAG, "not added", new Object[0]);
            return;
        }
        if (aVar != null && (vlogProSegmentAdapter = this.f19078Y) != null) {
            vlogProSegmentAdapter.f19166f = aVar;
            vlogProSegmentAdapter.f19167g.skipMemoryCache(true);
            vlogProSegmentAdapter.notifyItemChanged(vlogProSegmentAdapter.f19165c);
            int iF = this.f19078Y.f();
            if (!yh()) {
                wi(iF);
            }
        }
        mi();
    }

    public final boolean zh() {
        int currentState = this.f19112r0.getCurrentState();
        return currentState == 3 || currentState == 4;
    }

    public final void zi(boolean z4, boolean z7) {
        boolean z10 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        ie(z4 ? 1 : -1, z7, this.f19094i0);
    }
}
