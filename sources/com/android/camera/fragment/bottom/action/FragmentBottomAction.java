package com.android.camera.fragment.bottom.action;

import A.B;
import A.B2;
import A.C0534a2;
import A.C0563g1;
import A.C0576j;
import A.C0587l0;
import A.C0597n0;
import A.C0598n1;
import A.C0607p0;
import A.C0611q;
import A.C0617r1;
import A.C0622s1;
import A.C0627t1;
import A.C0628t2;
import A.C0630u;
import A.C0635v;
import A.C0644w3;
import A.C0655z;
import A.E1;
import A.G0;
import A.H0;
import A.J;
import A.N0;
import A.O;
import A.P0;
import A.RunnableC0532a0;
import A.RunnableC0609p2;
import A.S;
import A.W2;
import A.W3;
import A.X;
import A.X1;
import A.Z;
import A.Z3;
import A3.C0668c;
import A3.C0671c2;
import A3.C0680f;
import A3.C0684g;
import A3.C0693i0;
import A3.C0697j0;
import A3.C0727t;
import A3.C0734v0;
import A3.C0741x1;
import A3.C0742y;
import A3.C0745z;
import A3.K;
import A3.V;
import A3.Y;
import L0.C0917i;
import L0.P;
import S3.g;
import V1.A;
import V1.C;
import V1.C1051b;
import V1.C1055f;
import V1.C1056g;
import V1.D;
import V1.E;
import V1.EnumC1050a;
import V1.F;
import V1.G;
import V1.H;
import V1.m;
import V1.n;
import V1.o;
import V1.p;
import V1.s;
import V1.u;
import V1.x;
import V3.A0;
import V3.D0;
import V3.E0;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1069f0;
import V3.InterfaceC1082m;
import V3.InterfaceC1083m0;
import V3.InterfaceC1086o;
import V3.InterfaceC1088p;
import V3.InterfaceC1089p0;
import V3.InterfaceC1090q;
import V3.InterfaceC1091q0;
import V3.InterfaceC1104x0;
import V3.InterfaceC1108z0;
import V3.Q0;
import V3.R0;
import V3.T0;
import V3.Z0;
import V3.a1;
import V3.e1;
import V3.j1;
import V3.r;
import Xb.C1113c;
import Xb.I;
import a4.InterfaceC1160a;
import a6.C1164c;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Trace;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.cardview.widget.CardView;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import b0.C1297f0;
import cc.C1439d;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.data.observeable.RxData;
import com.android.camera.data.observeable.VMFeature;
import com.android.camera.display.manager.CamLayoutManagerImpl;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.C1504h;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.module.FunModule;
import com.android.camera.module.VideoModule;
import com.android.camera.module.loader.base.StartControl;
import com.android.camera.ui.CameraSnapView;
import com.android.camera.ui.DragLayout;
import com.android.camera.ui.j0;
import com.android.camera.ui.suspendshutter.V9SuspendShutterButton;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.cv.more.DragAnimationConfigCV;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughImageView;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import com.xiaomi.onetrack.util.ab;
import e0.q;
import f0.C2289B;
import f0.t0;
import f0.u0;
import f0.v0;
import g5.InterfaceC2632a;
import h5.AbstractC2686c;
import io.reactivex.Completable;
import j0.C2784a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import kb.InterfaceC2845a;
import l5.C2882b;
import l5.w;
import l5.y;
import miuix.animation.Folme;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import miuix.appcompat.app.AlertDialog;
import q5.C3180a;
import q5.InterfaceC3182c;
import s0.C3290b;
import s0.C3294f;
import s0.C3299k;
import ui.C3435c;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentBottomAction extends BaseFragment implements View.OnClickListener, InterfaceC1064d, r, j0, CameraSnapView.b, DragLayout.c, T0, Z0, InterfaceC1082m {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final int f13776r0 = G.class.hashCode();

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final int f13777s0 = F.class.hashCode();

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final int f13778t0 = C.class.hashCode();

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final int f13779u0 = n.class.hashCode();

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final int f13780v0 = H.class.hashCode();

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final int f13781w0 = E.class.hashCode();

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final int f13782x0 = o.class.hashCode();

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f13783V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public ProgressBar f13784W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public ImageView f13785Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f13786Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13787a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public AlertDialog f13788a0;
    public C1055f b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ImageView f13789b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewGroup f13790c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ImageView f13791c0;
    public FrameLayout d;
    public CameraSnapView e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public C3435c f13793e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public D f13794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LottieAnimationView f13796g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f13797g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FrameLayout f13798h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public InterfaceC3182c f13799h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CardView f13800i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public D f13801i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageView f13802j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public D f13803j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ProgressBar f13804k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public D f13805k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public D f13807l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f13808m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public m f13809m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f13810n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f13812o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public ValueAnimator f13813o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f13814p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public ValueAnimator f13815p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f13816q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public VMFeature f13817q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f13818r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f13819s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ValueAnimator f13820t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f13821u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f13822w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f13823x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f13824y;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13806l = true;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ArrayList f13792d0 = new ArrayList();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    @SuppressLint({"HandlerLeak"})
    public final d f13795f0 = new d(Looper.getMainLooper());

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final e f13811n0 = new e();

    public class a extends ViewPropertyAnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f13825a;

        public a(int i10) {
            this.f13825a = i10;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public final void onAnimationCancel(View view) {
            if (FragmentBottomAction.this.f13794f.d == 193) {
                D.e(this.f13825a, view);
                ViewCompat.animate(view).setListener(null);
            }
        }
    }

    public class b extends Ui.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f13826a;
        public final /* synthetic */ boolean b;

        public b(boolean z4, boolean z7) {
            this.f13826a = z4;
            this.b = z7;
        }

        @Override // Ui.g, android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            ImageView imageView;
            LottieAnimationView lottieAnimationView;
            float interpolation = super.getInterpolation(f10);
            boolean z4 = this.f13826a;
            boolean z7 = this.b;
            FragmentBottomAction fragmentBottomAction = FragmentBottomAction.this;
            if (!z4) {
                fragmentBottomAction.f13800i.setAlpha(z7 ? 1.0f - interpolation : interpolation);
            }
            if (fragmentBottomAction.f13810n && (lottieAnimationView = fragmentBottomAction.f13796g) != null) {
                lottieAnimationView.setAlpha(z7 ? interpolation : 1.0f - interpolation);
            }
            if (fragmentBottomAction.f13816q && (imageView = fragmentBottomAction.f13791c0) != null) {
                imageView.setAlpha(z7 ? interpolation : 1.0f - interpolation);
            }
            return interpolation;
        }
    }

    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f13828a;
        public final /* synthetic */ boolean b;

        public c(boolean z4, boolean z7) {
            this.f13828a = z4;
            this.b = z7;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ImageView imageView;
            LottieAnimationView lottieAnimationView;
            FragmentBottomAction fragmentBottomAction = FragmentBottomAction.this;
            if (fragmentBottomAction.canProvide()) {
                boolean z4 = fragmentBottomAction.f13810n;
                boolean z7 = this.f13828a;
                if (z4 && (lottieAnimationView = fragmentBottomAction.f13796g) != null) {
                    if (fragmentBottomAction.f13819s) {
                        lottieAnimationView.setVisibility(8);
                    } else {
                        Log.d(((BaseFragmentV2) fragmentBottomAction).TAG, O.b("onAnimationEnd：", z7), new Object[0]);
                        fragmentBottomAction.f13796g.setVisibility(z7 ? 0 : 8);
                    }
                }
                if (fragmentBottomAction.f13812o && fragmentBottomAction.f13819s) {
                    if (fragmentBottomAction.f13808m) {
                        fragmentBottomAction.f13794f.a(null, false, 192, false, fragmentBottomAction);
                    } else {
                        fragmentBottomAction.f13794f.a(null, false, 193, false, fragmentBottomAction);
                    }
                }
                if (fragmentBottomAction.f13816q && (imageView = fragmentBottomAction.f13791c0) != null) {
                    fragmentBottomAction.animateViews(z7 ? 1 : -1, (List<Completable>) null, imageView);
                }
                if (z7) {
                    fragmentBottomAction.animateViews(-1, (List<Completable>) null, fragmentBottomAction.f13800i);
                } else if (!this.b) {
                    fragmentBottomAction.animateViews(1, (List<Completable>) null, fragmentBottomAction.f13800i);
                }
                D0 d0A = D0.a();
                if (d0A != null) {
                    if (z7) {
                        d0A.lc();
                    } else {
                        d0A.r2(true);
                    }
                }
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            if (this.f13828a) {
                return;
            }
            FragmentBottomAction fragmentBottomAction = FragmentBottomAction.this;
            if (((BaseFragment) fragmentBottomAction).mCurrentMode == 204) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.n0();
            }
            fragmentBottomAction.f13794f.g(fragmentBottomAction);
        }
    }

    public class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ProgressBar progressBar;
            if (message.what == 1 && (progressBar = FragmentBottomAction.this.f13804k) != null) {
                progressBar.setVisibility(0);
            }
        }
    }

    public class e implements View.OnTouchListener {
        public e() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return true;
            }
            FragmentBottomAction fragmentBottomAction = FragmentBottomAction.this;
            if (fragmentBottomAction.f13802j == view) {
                fragmentBottomAction.onClick(view);
                return true;
            }
            fragmentBottomAction.getClass();
            if (R.id.v9_camera_picker == view.getId()) {
                Object tag = fragmentBottomAction.f13794f.f8909a.getTag(R.id.picker_type);
                if ((tag instanceof Integer) && 193 == ((Integer) tag).intValue()) {
                    fragmentBottomAction.onClick(fragmentBottomAction.f13794f.f8909a);
                }
            }
            return false;
        }
    }

    public class f implements ViewTreeObserver.OnGlobalLayoutListener {
        public f() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            FragmentBottomAction fragmentBottomAction = FragmentBottomAction.this;
            fragmentBottomAction.f13800i.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            fragmentBottomAction.Af();
        }
    }

    public class g extends ViewPropertyAnimatorListenerAdapter {
        public g() {
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public final void onAnimationCancel(View view) {
            super.onAnimationCancel(view);
            FragmentBottomAction fragmentBottomAction = FragmentBottomAction.this;
            fragmentBottomAction.f13800i.setAlpha(1.0f);
            fragmentBottomAction.f13800i.setScaleX(1.0f);
            fragmentBottomAction.f13800i.setScaleY(1.0f);
        }
    }

    public class h extends Ui.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f13834a;

        public h(boolean z4) {
            this.f13834a = z4;
        }

        @Override // Ui.g, android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float interpolation = super.getInterpolation(f10);
            FragmentBottomAction.this.f13800i.setAlpha(this.f13834a ? 1.0f - interpolation : interpolation);
            return interpolation;
        }
    }

    public class i extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f13835a;

        public i(boolean z4) {
            this.f13835a = z4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            FragmentBottomAction fragmentBottomAction = FragmentBottomAction.this;
            if (fragmentBottomAction.canProvide()) {
                boolean z4 = this.f13835a;
                if (z4) {
                    fragmentBottomAction.animateViews(-1, (List<Completable>) null, fragmentBottomAction.f13800i);
                } else {
                    fragmentBottomAction.animateViews(1, (List<Completable>) null, fragmentBottomAction.f13800i);
                }
                D0 d0A = D0.a();
                if (d0A != null) {
                    if (z4) {
                        d0A.lc();
                    } else {
                        d0A.r2(true);
                    }
                }
            }
        }
    }

    public class j extends AnimatorListenerAdapter {
        public j() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            FragmentBottomAction fragmentBottomAction = FragmentBottomAction.this;
            fragmentBottomAction.e.a();
            fragmentBottomAction.f13794f.a(null, true, 193, false, fragmentBottomAction);
            fragmentBottomAction.f13820t.removeListener(this);
            D d = fragmentBottomAction.f13801i0;
            if (d != null) {
                d.a(null, true, 199, false, fragmentBottomAction);
                C1504h.f(C0671c2.C(((u0) Z.a.i().v(u0.class)).b.e, false), fragmentBottomAction.f13801i0.f8909a);
            }
        }
    }

    public class k extends AnimatorListenerAdapter {
        public k() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            FragmentBottomAction fragmentBottomAction = FragmentBottomAction.this;
            fragmentBottomAction.f13794f.a(null, true, 193, false, fragmentBottomAction);
            fragmentBottomAction.f13820t.removeListener(this);
            D d = fragmentBottomAction.f13805k0;
            if (d != null) {
                d.a(null, true, 199, false, fragmentBottomAction);
                D d10 = fragmentBottomAction.f13805k0;
                d10.e = 199;
                d10.b.setImageResource(R.drawable.live_record_reverse_icon);
            }
        }
    }

    public class l extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C2882b f13838a;
        public final /* synthetic */ ProgressBar b;

        public l(C2882b c2882b, ProgressBar progressBar) {
            this.f13838a = c2882b;
            this.b = progressBar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            C2882b c2882b = this.f13838a;
            w wVar = c2882b.d;
            wVar.i(wVar.f22350i);
            c2882b.d.h();
            c2882b.invalidateSelf();
            this.b.setVisibility(8);
            FragmentBottomAction.this.f13785Y.setVisibility(8);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            C2882b c2882b = this.f13838a;
            w wVar = c2882b.d;
            wVar.i(wVar.f22350i);
            c2882b.d.h();
            c2882b.invalidateSelf();
            this.b.setVisibility(8);
            FragmentBottomAction.this.f13785Y.setVisibility(8);
        }
    }

    public static /* synthetic */ void Ac(FragmentBottomAction fragmentBottomAction, long j10, InterfaceC1090q interfaceC1090q) {
        Log.d(fragmentBottomAction.TAG, A.d(j10, "onTrackSnapMissTaken ", "ms"), new Object[0]);
        interfaceC1090q.A2();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Cf() {
        if (!C3299k.a()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (!C3593b.G() || !Z.a.f().O()) {
                if (!C3299k.b()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static float Ci() {
        if (C3290b.Z()) {
            return C3290b.Y() ? 0.75f : 0.857f;
        }
        return 1.0f;
    }

    public static void Gd(FragmentBottomAction fragmentBottomAction, InterfaceC1088p interfaceC1088p) {
        Log.d(fragmentBottomAction.TAG, "onSnapPrepare", new Object[0]);
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.a6()) {
            interfaceC1088p.onShutterButtonFocus(true, 2);
        } else {
            if (fragmentBottomAction.yh(true)) {
                return;
            }
            interfaceC1088p.onShutterButtonFocus(true, 2);
        }
    }

    public static /* synthetic */ void Td(FragmentBottomAction fragmentBottomAction, InterfaceC1088p interfaceC1088p) {
        Log.w(fragmentBottomAction.TAG, "onSnapCancelOut", new Object[0]);
        interfaceC1088p.onShutterButtonCancel(false);
    }

    public static void We(FragmentBottomAction fragmentBottomAction) {
        fragmentBottomAction.e.m();
        LogU.i(fragmentBottomAction.TAG, "showReverseConfirmDialog onClick positive");
        ActivityBase activityBase = (ActivityBase) fragmentBottomAction.getContext();
        if (activityBase == null || !((activityBase.Si().f18266i instanceof MiLiveModule) || (activityBase.Si().f18266i instanceof MiLiveMasterModule))) {
            Log.w(fragmentBottomAction.TAG, "showReverseConfirmDialog skip!!!", new Object[0]);
        } else {
            ((com.android.camera.module.G) activityBase.Si().f18266i).doReverse();
        }
    }

    public static void Yf(Context context, CardView cardView, boolean z4) {
        if (MiThemeCompat.getImpl().getOperationBottom().fitThumbnailLayout(context, cardView, z4)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        if (z4) {
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.bee);
            layoutParams.width = dimensionPixelOffset;
            layoutParams.height = dimensionPixelOffset;
        }
        cardView.setRadius(context.getResources().getDimension(R.dimen.d86));
        if (C3290b.Y()) {
            cardView.setRadius(context.getResources().getDimension(R.dimen.del) / 2.0f);
        }
        cardView.setLayoutParams(layoutParams);
    }

    public static /* synthetic */ void Zc(FragmentBottomAction fragmentBottomAction, long j10, InterfaceC1090q interfaceC1090q) {
        Log.d(fragmentBottomAction.TAG, A.d(j10, "onTrackSnapTaken ", "ms"), new Object[0]);
        interfaceC1090q.ph();
    }

    public static void ie(FragmentBottomAction fragmentBottomAction, RxData.c cVar) {
        fragmentBottomAction.getClass();
        HashMap map = (HashMap) cVar.f12835a;
        if (fragmentBottomAction.isAdded()) {
            for (Map.Entry entry : map.entrySet()) {
                if (((String) entry.getKey()).equals(VMFeature.getFeatureNameByLocalMode(fragmentBottomAction.mCurrentMode))) {
                    int iIntValue = ((Integer) entry.getValue()).intValue();
                    if (VMFeature.getScope(iIntValue) == 16) {
                        if (iIntValue == 17 || iIntValue == 18) {
                            fragmentBottomAction.W9(0);
                        } else if (iIntValue == 22) {
                            fragmentBottomAction.W9(7);
                        }
                    }
                }
            }
        }
    }

    public static /* synthetic */ void ud(FragmentBottomAction fragmentBottomAction, InterfaceC1088p interfaceC1088p) {
        Log.d(fragmentBottomAction.TAG, "onSnapLongPressCancelOut", new Object[0]);
        interfaceC1088p.onShutterButtonLongClickCancel(false);
    }

    public static /* synthetic */ void wc(FragmentBottomAction fragmentBottomAction, InterfaceC1088p interfaceC1088p) {
        Log.w(fragmentBottomAction.TAG, "onSnapForceUp", new Object[0]);
        interfaceC1088p.onShutterButtonCancel(true);
    }

    public final Rect Af() {
        if (!isAdded()) {
            return null;
        }
        ActivityBase activityBase = (ActivityBase) getContext();
        Rect rect = activityBase.Vi().e;
        if (rect != null && rect.width() != 0) {
            return rect;
        }
        Rect rect2 = new Rect();
        this.f13800i.getGlobalVisibleRect(rect2);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bey);
        rect2.inset(dimensionPixelSize, dimensionPixelSize);
        Log.d(this.TAG, B2.f(rect2, "ThumbnailGlobalRect: "), new Object[0]);
        float radius = this.f13800i.getRadius();
        Z3 z3Vi = activityBase.Vi();
        z3Vi.e = rect2;
        z3Vi.f226f = radius;
        return rect2;
    }

    public final boolean Ai() {
        if (this.f13818r || Z.a.f().T()) {
            return true;
        }
        if (this.mCurrentMode == 204) {
            ((C2289B) Z.a.i().v(C2289B.class)).getClass();
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.n0();
        }
        return false;
    }

    @Override // V3.r
    public final void B7(View view) {
        CamLayoutManagerImpl camLayoutManagerImpl;
        q qVar = ((C2784a.C0314a) Z.a.h()).b;
        int iZ = qVar.z();
        int i10 = iZ == 0 ? 1 : 0;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.S0();
        if (Q1.e.c().d()) {
            F0.g.c().f();
            i10 = F0.g.c().d;
        } else if (!F3.f.T().H() && !C3594c.c() && Cf()) {
            F0.g.c().f();
            return;
        }
        C1439d.f().p();
        int i11 = this.mCurrentMode;
        if ((i11 != 183 && i11 != 190 && i11 != 162) || !this.f13808m) {
            v.j0();
        }
        qVar.W(i10);
        if (c3593b.O0() && (camLayoutManagerImpl = getCameraMainViewModel().f18264g) != null) {
            camLayoutManagerImpl.g(k3.l.f23219h);
        }
        if (MiThemeCompat.getImpl().getOperationBottom().pickerNeedAnimation() && view != null) {
            ViewCompat.animate(view).setListener(new a(i10));
            this.f13794f.getClass();
            D.e(i10, view);
        }
        Integer numValueOf = Integer.valueOf(iZ);
        Integer numValueOf2 = Integer.valueOf(i10);
        q qVarF = Z.a.f();
        N9.f.i(11, numValueOf, numValueOf2, Integer.valueOf(qVarF.B(qVarF.f21573r)), Integer.valueOf(F3.f.T().f2680a.f2662a), Long.valueOf(System.currentTimeMillis()));
        String str = this.TAG;
        Locale locale = Locale.ENGLISH;
        LogU.i(str, String.format(locale, "switch camera from %d to %d, for module 0x%x", Integer.valueOf(iZ), Integer.valueOf(i10), Integer.valueOf(this.mCurrentMode)));
        LogK.i(this.TAG, String.format(locale, "switch camera from %d to %d, for module 0x%x", Integer.valueOf(iZ), Integer.valueOf(i10), Integer.valueOf(this.mCurrentMode)));
        L3.l.g().n(L3.a.f4712y);
        L3.l.g().b(L3.a.f4666Y);
        int i12 = this.mCurrentMode;
        long jCurrentTimeMillis = System.currentTimeMillis();
        D4.i.f1852f = iZ;
        D4.i.f1853g = i10;
        D4.i.f1854h = i12;
        D4.i.f1855i = jCurrentTimeMillis;
        e1.impl().ifPresent(new A.C(27));
        j1.impl().ifPresent(new C0684g(24));
        if (C0628t2.f402f.d && isAdded()) {
            this.e.announceForAccessibility(getString(R.string.eqf));
        }
        int i13 = this.mCurrentMode;
        if (i13 == 162) {
            c3593b.h1();
            c3593b.b1(iZ);
            Z.a.f().Y(i13);
            c3593b.S0();
            Log.d(this.TAG, "[VideoSwitch] camera pick: videoRecordState = 0", new Object[0]);
            q qVarF2 = Z.a.f();
            qVarF2.f();
            qVarF2.o(0, "pref_video_recorder_switch_state");
            qVarF2.b();
            ((Camera) requireContext()).ac(StartControl.create(i13).setResetType(16).setViewConfigType(2).setRecording(Z3.a.h()).setNeedBlurAnimation(true));
            return;
        }
        if (i13 == 166) {
            Z.a.f().Y(176);
            ((Camera) getContext()).ac(StartControl.create(176).setResetType(8).setViewConfigType(2).setNeedBlurAnimation(true));
            return;
        }
        if (i13 == 169) {
            c3593b.h1();
            Z.a.f().Y(i13);
            ((Camera) requireContext()).ac(StartControl.create(i13).setResetType(16).setViewConfigType(2).setNeedBlurAnimation(true));
            return;
        }
        if (i13 == 172) {
            c3593b.b1(iZ);
            Z.a.f().Y(i13);
            ((Camera) requireContext()).ac(StartControl.create(i13).setResetType(16).setViewConfigType(2).setNeedBlurAnimation(true));
        } else if (i13 == 176) {
            Z.a.f().Y(166);
            ((Camera) getContext()).ac(StartControl.create(166).setResetType(8).setViewConfigType(2).setNeedBlurAnimation(true));
        } else if (i13 == 184 || i13 == 203) {
            ((Camera) getContext()).ac(StartControl.create(this.mCurrentMode).setResetType(16).setNeedBlurAnimation(true).setViewConfigType(2));
        } else if (i13 != 207) {
            ((Camera) getContext()).ac(StartControl.create(i13).setResetType(16).setViewConfigType(2).setNeedBlurAnimation(true));
        } else {
            Z.a.f().Y(MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD);
            ((Camera) getContext()).ac(StartControl.create(MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD).setResetType(16).setNeedBlurAnimation(true).setViewConfigType(2));
        }
    }

    public final void Bi(boolean z4) {
        InterfaceC1065d0.impl().ifPresent(new K(this, z4, 3));
    }

    @JacocoIgnore(ignore = false, key = "supportSuspendShutter", type = 0)
    public final boolean Di() {
        if (Z.a.f().O()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.Y6() && this.f13799h0 != null && com.android.camera.data.data.o.i0(this.mCurrentMode) && this.f13799h0.getIsBack() == 2) {
                return true;
            }
        }
        return false;
    }

    @Override // V3.Z0
    public final void E0(boolean z4) {
        if (this.f13800i != null) {
            Log.d(this.TAG, O.b("set thumbnail clickable: ", z4), new Object[0]);
            this.f13806l = z4;
        }
    }

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void E8(Z z4) {
        Log.d(this.TAG, "onPromptShrink", new Object[0]);
        Bi(true);
        AnimState animState = new AnimState("trans_start");
        ViewProperty viewProperty = ViewProperty.ALPHA;
        AnimState animStateAdd = animState.add(viewProperty, 0.0d);
        ViewProperty viewProperty2 = ViewProperty.TRANSLATION_Y;
        Folme.useAt(this.f13790c).state().setTo(animStateAdd.add(viewProperty2, -100.0d)).to(K2.j.k("trans_end", viewProperty, 1.0d).add(viewProperty2, 0.0d), DragLayout.getAnimationConfig().getPromptAnimConfig());
    }

    public final C2882b Eg() {
        InterfaceC3182c interfaceC3182c = this.f13799h0;
        return (interfaceC3182c == null || !((V9SuspendShutterButton) interfaceC3182c).f17055n) ? this.e.getCameraSnapAnimateDrawable() : (C2882b) interfaceC3182c.getSuspendShutterAnimateDrawable();
    }

    public final void Ei(boolean z4, boolean z7) {
        int i10;
        if (z4) {
            this.f13795f0.removeMessages(1);
            ProgressBar progressBar = this.f13804k;
            if (progressBar != null && progressBar.getVisibility() != 8) {
                this.f13804k.setVisibility(8);
            }
            this.f13794f.b.cancelAnimation();
        }
        this.f13794f.getClass();
        int i11 = this.mCurrentMode;
        boolean z10 = i11 == 208 || i11 == 207;
        if (i11 != 161) {
            if (i11 == 162) {
                boolean z11 = C3593b.f29847h;
                C3593b.C0436b.f29857a.S0();
            } else if (i11 == 164 || i11 == 169 || i11 == 172) {
                this.f13814p = false;
                this.f13812o = false;
                this.f13810n = false;
                this.f13816q = false;
            } else if (i11 == 183) {
                boolean z12 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.m1()) {
                    this.f13812o = true;
                } else {
                    this.f13812o = false;
                }
                this.f13810n = true;
                this.f13814p = true;
                this.f13816q = false;
            } else if (i11 == 190) {
                boolean z13 = C3593b.f29847h;
                this.f13812o = C3593b.C0436b.f29857a.m1();
                this.f13810n = false;
                this.f13814p = true;
                this.f13816q = false;
            } else if (i11 != 207) {
                if (i11 == 214) {
                    this.f13814p = false;
                    boolean z14 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    this.f13812o = c3593b.e.j7().booleanValue();
                    this.f13810n = c3593b.e.k7().booleanValue();
                    this.f13816q = false;
                } else if (i11 == 219 || i11 == 179) {
                    this.f13812o = false;
                    this.f13810n = true;
                    this.f13814p = true;
                    this.f13816q = false;
                } else if (i11 != 180) {
                    if (i11 == 203) {
                        this.f13810n = false;
                        this.f13812o = false;
                        this.f13814p = false;
                        this.f13816q = ((Tc.v) Z.a.d().a(Tc.v.class)).c();
                    } else if (i11 != 204) {
                        this.f13810n = false;
                        this.f13812o = false;
                        this.f13814p = false;
                        this.f13816q = false;
                    }
                }
            }
            boolean z15 = C3593b.f29847h;
            C3593b c3593b2 = C3593b.C0436b.f29857a;
            c3593b2.v();
            if (!Z.a.f().M()) {
                if (v.T()) {
                    this.f13812o = c3593b2.e.j7().booleanValue();
                } else if (com.android.camera.data.data.h.b1()) {
                    this.f13812o = com.android.camera.data.data.j.c(this.mCurrentMode);
                } else {
                    this.f13812o = (com.android.camera.data.data.h.v0() || com.android.camera.data.data.h.t0() || com.android.camera.data.data.h.u0() || com.android.camera.data.data.j.H()) ? false : true;
                }
            }
            this.f13810n = true;
            this.f13814p = false;
            this.f13816q = false;
        } else {
            this.f13810n = false;
            this.f13814p = false;
            this.f13816q = false;
            boolean z16 = C3593b.f29847h;
            C3593b c3593b3 = C3593b.C0436b.f29857a;
            if (c3593b3.m1()) {
                c3593b3.v();
                this.f13812o = true;
            } else {
                this.f13812o = false;
            }
        }
        if (z4) {
            D d10 = this.f13794f;
            D d11 = this.f13801i0;
            if (d11 != null && d11.e != 192) {
                d11.a(null, false, 192, false, this);
            }
            if (this.f13812o) {
                d10.f8909a.setSoundEffectsEnabled(false);
                if (this.f13819s) {
                    d10.a(null, false, 192, false, this);
                } else {
                    d10.a(null, true, 198, false, this);
                    v0 v0VarA = ((u0) Z.a.i().v(u0.class)).b.clone();
                    if (this.f13794f.f8913h) {
                        C1504h.f(C0671c2.C(v0VarA.e, false), d10.f8909a);
                    }
                }
            } else {
                d10.a(null, true, 192, false, this);
            }
            if (this.mCurrentMode == 162) {
                ((C1297f0) Z.a.a().v(C1297f0.class)).getClass();
            }
            D d12 = this.f13803j0;
            if (d12 != null) {
                d12.a(null, false, 192, false, this);
                this.f13803j0.e = 192;
            }
            D d13 = this.f13807l0;
            if (d13 != null) {
                d13.a(null, false, 192, false, this);
            }
            if (this.f13810n && this.f13796g != null) {
                xi(false);
                this.f13796g.setSoundEffectsEnabled(false);
                if (this.f13819s) {
                    this.f13796g.setVisibility(8);
                } else {
                    this.f13796g.setVisibility(0);
                    ViewCompat.setAlpha(this.f13796g, 0.0f);
                }
            }
        } else {
            InterfaceC1065d0.impl().ifPresent(new B(28));
            D d14 = this.f13794f;
            if (d14 != null && (i10 = d14.e) != 192) {
                d14.a(null, true, i10, false, this);
            }
            si();
            this.f13783V = false;
        }
        ValueAnimator valueAnimator = this.f13820t;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f13820t.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f13820t = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(z7 ? 200L : 0L);
        this.f13820t.setInterpolator(new b(z10, z4));
        this.f13820t.addListener(new c(z4, z10));
        this.f13820t.start();
    }

    public final void Fh(boolean z4) {
        ActivityBase activityBase = (ActivityBase) getContext();
        if (Ai()) {
            Zh();
        } else {
            mi(false, z4, activityBase);
        }
    }

    public final void Fi(boolean z4, boolean z7) {
        D d10;
        if (isAdded()) {
            if (z4) {
                this.f13795f0.removeMessages(1);
                ProgressBar progressBar = this.f13804k;
                if (progressBar != null && progressBar.getVisibility() != 8) {
                    this.f13804k.setVisibility(8);
                }
                this.f13794f.b.cancelAnimation();
            }
            if (this.mCurrentMode != 162) {
                this.f13810n = false;
                this.f13812o = false;
                this.f13814p = false;
                this.f13816q = false;
            } else {
                boolean z10 = C3593b.f29847h;
                C3593b.C0436b.f29857a.v();
                if (!Z.a.f().M()) {
                    if (com.android.camera.data.data.h.b1()) {
                        this.f13812o = com.android.camera.data.data.j.c(this.mCurrentMode);
                    } else {
                        this.f13812o = (com.android.camera.data.data.h.v0() || com.android.camera.data.data.h.t0() || com.android.camera.data.data.h.u0() || com.android.camera.data.data.j.H()) ? false : true;
                    }
                }
                this.f13810n = true;
                this.f13814p = false;
                this.f13816q = false;
            }
            if (z4) {
                v0 v0VarA = ((u0) Z.a.i().v(u0.class)).b.clone();
                if (!this.f13812o || this.f13801i0 == null) {
                    this.f13794f.a(null, true, 192, false, this);
                } else {
                    this.f13794f.f8909a.setSoundEffectsEnabled(false);
                    this.f13794f.a(null, true, 198, false, this);
                    this.f13801i0.f8909a.setSoundEffectsEnabled(false);
                    this.f13801i0.a(null, true, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, false, this);
                    if (this.f13794f.f8913h) {
                        C1504h.f(C0671c2.C(v0VarA.e, false), this.f13794f.f8909a);
                    }
                }
                if (this.f13810n && (d10 = this.f13801i0) != null) {
                    d10.f8909a.setSoundEffectsEnabled(false);
                    this.f13801i0.a(null, true, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, false, this);
                    C1504h.f(C0671c2.C(v0VarA.e, false), this.f13801i0.f8909a);
                }
            } else {
                InterfaceC1065d0.impl().ifPresent(new C0587l0(28));
                D d11 = this.f13794f;
                if (d11 != null && d11.d != 192) {
                    d11.a(null, false, 192, false, this);
                }
                D d12 = this.f13801i0;
                if (d12 != null && d12.d != 192) {
                    d12.a(null, false, 192, false, this);
                }
            }
            A0.impl().ifPresent(new Y(z4, 5));
            ValueAnimator valueAnimator = this.f13820t;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f13820t.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f13820t = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(z7 ? 200L : 0L);
            this.f13820t.setInterpolator(new h(z4));
            this.f13820t.addListener(new i(z4));
            this.f13820t.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Gi(boolean z4) {
        C2882b c2882b;
        this.f13800i.getViewTreeObserver().addOnGlobalLayoutListener(new f());
        u0 u0Var = (u0) Z.a.i().v(u0.class);
        if (u0Var == null) {
            Log.w(this.TAG, "updateLayout: paintConditionReManager is null", new Object[0]);
            return;
        }
        v0 v0Var = u0Var.b;
        v0 v0VarA = v0Var == null ? null : v0Var.clone();
        if (v0VarA == null) {
            Log.w(this.TAG, "updateLayout: conditionReferred is null", new Object[0]);
            return;
        }
        v0VarA.b = z4;
        vi(C0671c2.C(v0VarA.e, false));
        if (((Boolean) a1.impl().map(new C0597n0(12)).orElse(Boolean.FALSE)).booleanValue() || this.f13808m) {
            this.e.h(v0VarA);
            this.e.g();
        } else {
            CameraSnapView cameraSnapView = this.e;
            int i10 = this.mCurrentMode;
            cameraSnapView.getClass();
            if (!CameraSnapView.e(i10) || (c2882b = cameraSnapView.d) == null || !c2882b.isRunning()) {
                this.e.setParameters(v0VarA);
                InterfaceC3182c interfaceC3182c = this.f13799h0;
                if (interfaceC3182c != null) {
                    interfaceC3182c.setParameters(v0VarA);
                }
            }
        }
        q qVarF = Z.a.f();
        Y8(com.android.camera.data.data.o.d0(qVarF.B(qVarF.f21573r)), false);
    }

    @Override // V3.InterfaceC1064d
    public final void Jc(boolean z4) {
        CameraSnapView cameraSnapView = this.e;
        if (cameraSnapView != null) {
            cameraSnapView.f15989m = z4;
        }
    }

    @Override // V3.InterfaceC1064d
    @JacocoForceIgnore
    public final void K0(EnumC1050a enumC1050a) {
        int iOrdinal = enumC1050a.ordinal();
        if (iOrdinal == 0) {
            this.f13794f.f8909a.setBackgroundResource(R.drawable.bg_mode_item);
            this.f13802j.setBackgroundResource(R.drawable.bg_mode_item);
            this.f13796g.setBackgroundResource(R.drawable.bg_mode_item);
        } else {
            if (iOrdinal != 1) {
                return;
            }
            int i10 = Y.a.f10219f.l() ? R.drawable.bg_thumbnail_background_cv_light : R.drawable.bg_thumbnail_background_full_cv;
            this.f13794f.f8909a.setBackgroundResource(i10);
            this.f13802j.setBackgroundResource(i10);
            this.f13796g.setBackgroundResource(i10);
        }
    }

    @Override // V3.InterfaceC1064d
    @JacocoIgnore(ignore = false, key = "supportProVideo", type = 0)
    public final void K5(boolean z4) {
        if (Z3.a.h()) {
            if (z4) {
                if (this.f13810n) {
                    Completable.create(new O.a(this.f13796g)).subscribe();
                }
                if (this.f13812o) {
                    this.f13794f.f8909a.setVisibility(0);
                    return;
                }
                return;
            }
            if (this.f13810n) {
                O.b bVar = new O.b(this.f13796g);
                bVar.e = true;
                Completable.create(bVar).subscribe();
            }
            if (this.f13812o) {
                this.f13794f.f8909a.setVisibility(4);
            }
        }
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void L6(boolean z4) {
        e1 e1VarA = e1.a();
        if (e1VarA != null && e1VarA.isExtraMenuShowing()) {
            e1VarA.hideExtraMenu();
        }
        InterfaceC1086o.impl().ifPresent(new A.C(29));
        ah();
        if (Di()) {
            DragAnimationConfigCV.onDragStart((V9SuspendShutterButton) this.f13799h0, z4, false);
        }
        if (Ih.i.c(getContext())) {
            return;
        }
        InterfaceC1065d0.impl().ifPresent(new C0684g(26));
        ViewGroup viewGroup = this.f13790c;
        if (viewGroup != null) {
            DragAnimationConfigCV.onDragStart(viewGroup, z4, false);
        }
    }

    @Override // V3.r
    @JacocoIgnore(ignore = false, key = "isSupportMimoji", type = 0)
    public final boolean Nd() {
        if (Z.a.f().K()) {
            return false;
        }
        B7(this.f13794f.f8909a);
        return true;
    }

    @Override // V3.InterfaceC1064d
    public final void Rf() {
        this.e.r(true, true);
    }

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void T6(RunnableC0532a0 runnableC0532a0) {
        e1.impl().ifPresent(new C0727t(17));
        Bi(false);
        this.f13790c.setAlpha(0.0f);
    }

    @Override // V3.InterfaceC1064d
    public final boolean Ub() {
        CameraSnapView cameraSnapView = this.e;
        if (cameraSnapView == null) {
            return false;
        }
        return cameraSnapView.f15987l;
    }

    @Override // V3.Z0
    public final void Va() {
        ActivityBase activityBase = (ActivityBase) getContext();
        if (activityBase != null) {
            activityBase.Vi().c();
        }
    }

    @Override // V3.InterfaceC1064d
    @JacocoIgnore(ignore = false, key = "isSupportMimoji", type = 0)
    public final void W0(boolean z4) {
        int i10 = this.mCurrentMode;
        U1.b bVarB = U1.b.b(i10, true, false, com.android.camera.data.data.j.D(i10), ri());
        bVarB.a();
        bVarB.f8739j = true;
        this.e.t(bVarB);
        yi(z4);
    }

    @Override // V3.InterfaceC1064d
    public final float W2() {
        return this.f13800i.getRadius();
    }

    @Override // V3.InterfaceC1064d
    public final void W9(int i10) {
        if (this.e == null) {
            return;
        }
        if (i10 == 0) {
            zi(false);
            if (this.e.getTag() == null || ((Integer) this.e.getTag()).intValue() != -1) {
                M.i.d(this.e);
                this.e.setAlpha(0.5f);
                this.e.setTag(null);
                if (this.f13794f.f8909a.getVisibility() == 0) {
                    this.f13794f.f8909a.setAlpha(0.5f);
                    this.f13794f.f8909a.setTag(R.id.picker_type, 201);
                    return;
                }
                return;
            }
            return;
        }
        if (i10 != 7) {
            return;
        }
        zi(true);
        if (this.e.getTag() == null || ((Integer) this.e.getTag()).intValue() != 1) {
            M.i.d(this.e);
            this.e.setAlpha(1.0f);
            this.e.setTag(1);
            if (this.f13794f.f8909a.getVisibility() == 0) {
                this.f13794f.g(this);
            }
        }
    }

    @Override // V3.InterfaceC1064d
    @JacocoIgnore(ignore = false, key = "isSupportSpeechShutter", type = 0)
    public final void Y8(boolean z4, boolean z7) {
        r5.c.p(Eg(), z4, z4 || z7);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0041  */
    @Override // V3.InterfaceC1064d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int Y9(int i10, int i11, int i12, int i13) {
        CameraSnapView cameraSnapView = this.e;
        if (cameraSnapView == null) {
            return -1;
        }
        int i14 = cameraSnapView.f15996p0;
        if (i14 > 0 && i11 != i14) {
            return -1;
        }
        Rect rect = cameraSnapView.f15998q0;
        if (rect == null || rect.width() == 0) {
            cameraSnapView.f15998q0 = I.a(cameraSnapView);
        }
        Rect rect2 = cameraSnapView.f15998q0;
        if (rect2 == null) {
            return -1;
        }
        int i15 = i12 - rect2.left;
        int i16 = i13 - rect2.top;
        if (i10 == 1) {
            cameraSnapView.f15996p0 = -1;
            i10 = 1;
        } else if (i10 == 5) {
            cameraSnapView.f();
            if (!cameraSnapView.f15994o0.contains(i15, i16)) {
                return -1;
            }
            cameraSnapView.f15996p0 = i11;
            i10 = 0;
        } else if (i10 == 6) {
        }
        cameraSnapView.j(i10, i15, null, i16);
        return cameraSnapView.f15996p0;
    }

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoForceIgnore
    public final void Z(int i10, boolean z4) {
        ViewGroup viewGroup;
        if (Di()) {
            DragAnimationConfigCV.onDragProgress((V9SuspendShutterButton) this.f13799h0, i10, z4, false);
        }
        if (Ih.i.c(getContext()) || C3290b.V() || (viewGroup = this.f13790c) == null) {
            return;
        }
        viewGroup.setTranslationY(i10);
        DragAnimationConfigCV.onDragProgress(this.f13790c, i10, z4, false);
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void Z5() {
    }

    public final void Zh() {
        Log.d(this.TAG, "initThumbnailAsExit: ", new Object[0]);
        Yf(getContext(), this.f13800i, true);
        ((ViewGroup.MarginLayoutParams) this.f13802j.getLayoutParams()).setMargins(0, 0, 0, 0);
        int i10 = this.mCurrentMode;
        boolean zI = Y.a.f10219f.i();
        this.f13802j.setScaleType(ImageView.ScaleType.CENTER);
        if (i10 != 204) {
            this.f13802j.clearColorFilter();
            Drawable drawable = getResources().getDrawable(MiThemeCompat.getImpl().getOperationBottom().getBottomResOverlay(R.drawable.ic_vector_close_mimoji_cv), null);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            if (zI) {
                this.f13802j.setImageDrawable(drawable);
                this.f13802j.setColorFilter(Y.d.f10231c.a(R.color.vector_picker_cv_light, true));
            } else {
                this.f13802j.setImageDrawable(drawable);
            }
        } else {
            this.f13802j.setImageDrawable(getContext().getDrawable(R.drawable.ic_vector_close_cv));
        }
        Y.d.f10231c.f(this.f13802j, R.color.vector_picker, zI);
        this.f13802j.setContentDescription(getString(R.string.esg));
        this.f13797g0 = true;
    }

    public final void ah() {
        C3435c c3435c = this.f13793e0;
        if (c3435c == null || !c3435c.isShowing()) {
            return;
        }
        this.f13793e0.dismiss();
    }

    @Override // V3.InterfaceC1062c
    @JacocoForceIgnore
    public final void announceForAccessibility(@StringRes int i10) {
        if (C0628t2.f402f.d) {
            this.e.postDelayed(new X1(this, i10, 2), 100L);
        }
    }

    @Override // V3.InterfaceC1064d
    public final void b() {
        int i10;
        D d10;
        this.f13808m = true;
        int i11 = this.mCurrentMode;
        U1.b bVarB = U1.b.b(i11, false, true, com.android.camera.data.data.j.D(i11), ri());
        bVarB.a();
        if (this.f13819s) {
            this.e.setVisibility(8);
            this.f13794f.a(null, false, 192, false, this);
        } else {
            this.e.r(bVarB.f8742m, false);
            this.e.t(bVarB);
        }
        if (C0628t2.f402f.d) {
            int i12 = this.mCurrentMode;
            int i13 = R.string.eu_;
            if (i12 == 173) {
                this.e.setContentDescription(getString(R.string.eu_));
            } else if (i12 == 187 || i12 == 191) {
                CameraSnapView cameraSnapView = this.e;
                if (!bVarB.f8737h) {
                    i13 = R.string.eu7;
                }
                cameraSnapView.setContentDescription(getString(i13));
            } else {
                this.e.setContentDescription(getString(R.string.eu7));
            }
        }
        if (this.mCurrentMode == 190 && (d10 = this.f13803j0) != null) {
            d10.a(null, true, 3093, false, this);
            this.f13803j0.e = 3093;
        }
        int i14 = this.mCurrentMode;
        if ((this.f13808m && com.android.camera.data.data.h.T0(i14)) || (i10 = this.mCurrentMode) == 183 || i10 == 190) {
            InterfaceC1065d0.impl().ifPresent(new Qc.c(4));
        }
    }

    @Override // com.android.camera.ui.j0
    public final boolean blockSnap() {
        return ((Boolean) R0.impl().map(new C0611q(11)).orElse(Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01d1  */
    @Override // V3.InterfaceC1064d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        int i10;
        if (isAdded()) {
            v.r0(false);
            g.a.f8386a.d(InterfaceC1091q0.class).ifPresent(new Qc.c(3));
            if (this.f13819s) {
                this.e.setVisibility(0);
                this.f13794f.g(this);
                Log.d(this.TAG, "processingFinish->STATE_SHOW", new Object[0]);
            }
            animateViews(1, (List<Completable>) null, this.e);
            this.f13808m = false;
            yi(false);
            if (C0628t2.f402f.d) {
                if (isAdded() && this.mCurrentMode != 203) {
                    this.e.announceForAccessibility(getString(R.string.eqg));
                }
                this.e.setContentDescription(getString(R.string.eu4));
            }
            Tc.v vVar = (Tc.v) Z.a.d().a(Tc.v.class);
            int i11 = this.mCurrentMode;
            if (i11 == 162) {
                D d10 = this.f13803j0;
                if (d10 != null && d10.e == 193) {
                    Log.d(this.TAG, "[VideoSwitch] processingFinish :: run animation", new Object[0]);
                    D d11 = this.f13803j0;
                    d11.f8914i = true;
                    d11.a(null, true, 193, false, this);
                    D d12 = this.f13803j0;
                    d12.e = 192;
                    d12.c(d12.f8909a);
                }
            } else if (i11 == 163) {
                if (this.f13822w) {
                    this.f13822w = false;
                    this.e.o(false);
                    Ei(false, true);
                    return;
                }
            } else if (i11 == 173) {
                D d13 = this.f13807l0;
                if (d13 != null) {
                    d13.a(null, false, d13.e, false, this);
                }
            } else if (i11 == 184) {
                D d14 = this.f13801i0;
                if (d14 != null) {
                    d14.e = 195;
                }
                ImageView imageView = this.f13791c0;
                if (imageView != null) {
                    animateViews(-1, (List<Completable>) null, imageView);
                }
            } else if (i11 == 190) {
                D d15 = this.f13803j0;
                if (d15 != null) {
                    d15.a(null, true, 197, false, this);
                    this.f13803j0.e = 197;
                }
                D d16 = this.f13805k0;
                if (d16 != null) {
                    d16.a(null, true, 192, false, this);
                    this.f13805k0.e = 192;
                }
                D d17 = this.f13794f;
                if (d17 != null && (i10 = d17.e) != 192) {
                    d17.a(null, true, i10, false, this);
                }
                D d18 = this.f13801i0;
                if (d18 != null) {
                    d18.a(null, true, d18.e, false, this);
                }
                D d19 = this.f13807l0;
                if (d19 != null) {
                    d19.a(null, false, d19.e, false, this);
                }
            } else if (i11 == 203) {
                CameraSnapView cameraSnapView = this.e;
                v0 v0VarB = v0.b(i11);
                v0VarB.e = C0671c2.l(this.mCurrentMode, -1);
                v0VarB.d = C0671c2.o(this.mCurrentMode);
                C0671c2.q(this.mCurrentMode);
                v0 v0Var = cameraSnapView.f15981i;
                if (v0VarB.d != (v0Var != null ? v0Var.d : false)) {
                    cameraSnapView.f15981i = v0VarB;
                    cameraSnapView.d.i(v0VarB);
                    cameraSnapView.d.q();
                }
                D d20 = this.f13801i0;
                if (d20 != null) {
                    d20.e = vVar.f8610k != 2 ? 194 : 192;
                }
                ImageView imageView2 = this.f13791c0;
                if (imageView2 != null) {
                    animateViews(-1, (List<Completable>) null, imageView2);
                }
            } else if (i11 == 207) {
                D d21 = this.f13794f;
                d21.e = 192;
                d21.a(null, false, 192, false, this);
                Drawable drawableC = C1504h.c(this.e, this.f13789b0);
                if (drawableC != null) {
                    this.f13789b0.setImageDrawable(drawableC);
                }
                RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                rotateAnimation.setDuration(getResources().getInteger(R.integer.e56));
                rotateAnimation.setInterpolator(new LinearInterpolator());
                rotateAnimation.setRepeatMode(1);
                rotateAnimation.setRepeatCount(-1);
                this.f13789b0.setAnimation(rotateAnimation);
                this.f13789b0.setVisibility(0);
                this.e.setVisibility(8);
            } else if (i11 != 225 && i11 != 226) {
                D d22 = this.f13794f;
                if (d22 != null) {
                    int i12 = d22.e;
                    d22.a(null, i12 != 192, i12, false, this);
                }
                si();
            }
            int i13 = this.mCurrentMode;
            U1.b bVarB = U1.b.b(i13, false, false, com.android.camera.data.data.j.D(i13), ri());
            bVarB.a();
            if (Z.a.i().f21957x && bVarB.c() && !((s4.e) Z.a.g().v(s4.e.class)).b) {
                animateViews(1, (List<Completable>) null, this.f13800i);
                return;
            }
            bVarB.f8739j = vVar.c();
            Eg().y(bVarB);
            if (!bVarB.f8741l || bVarB.c()) {
                if (C3290b.Z()) {
                    Fi(false, false);
                } else {
                    Ei(false, false);
                }
            }
        }
    }

    @Override // V3.InterfaceC1064d
    public final void c4(boolean z4) {
        this.e.setCinematicDollyZoomSnapEnable(z4);
    }

    @Override // com.android.camera.ui.j0
    public final boolean canMoveWhenProcessing() {
        return ((Boolean) R0.impl().map(new C0607p0(16)).orElse(Boolean.FALSE)).booleanValue();
    }

    @Override // com.android.camera.ui.j0
    public final boolean canMultiCaptureByRunningCondition() {
        if (!InterfaceC1088p.impl().isPresent()) {
            return false;
        }
        int i10 = this.mCurrentMode;
        if (i10 != 163 && i10 != 225) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.a6()) {
            if (Z3.a.c()) {
                Log.w(this.TAG, "MultiCaptureByRunningCondition: down capturing", new Object[0]);
            } else if (Z3.a.a()) {
                InterfaceC1088p.impl().ifPresent(new C0534a2(29));
                Log.w(this.TAG, "MultiCaptureByRunningCondition: down block snap", new Object[0]);
                return false;
            }
        } else if (Z3.a.b()) {
            InterfaceC1088p.impl().ifPresent(new A.E(28));
            Log.w(this.TAG, "MultiCaptureByRunningCondition: isDoingAction", new Object[0]);
            return false;
        }
        if (!((s4.e) Z.a.g().v(s4.e.class)).b()) {
            LogU.i(this.TAG, "MultiCaptureByRunningCondition");
            return ((Boolean) R0.impl().map(new C0576j(9)).orElse(Boolean.FALSE)).booleanValue();
        }
        InterfaceC1088p.impl().ifPresent(new P.a(5));
        Log.w(this.TAG, "MultiCaptureByRunningCondition: isInTimerBurstShotting", new Object[0]);
        return false;
    }

    @Override // com.android.camera.ui.j0
    public final Boolean canMultiCaptureByStableCondition() {
        return (Boolean) R0.impl().map(new C0598n1(7)).orElse(null);
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.ui.j0
    public final boolean canSnap() {
        return isFeatureEnable() && !blockSnap();
    }

    @Override // V3.InterfaceC1062c
    public final void changeViewAccessibility(boolean z4) {
        ViewGroup viewGroup;
        if (isAdded() && (viewGroup = this.f13790c) != null) {
            viewGroup.setImportantForAccessibility(z4 ? 1 : 4);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d1  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    @Override // V3.InterfaceC1064d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        /*
            r14 = this;
            int r0 = r14.mCurrentMode
            r1 = 0
            r2 = 169(0xa9, float:2.37E-43)
            r3 = 190(0xbe, float:2.66E-43)
            r4 = 1
            if (r0 == r2) goto Ld1
            r2 = 172(0xac, float:2.41E-43)
            if (r0 == r2) goto Ld1
            r2 = 187(0xbb, float:2.62E-43)
            if (r0 == r2) goto Ld1
            r2 = 203(0xcb, float:2.84E-43)
            if (r0 == r2) goto L56
            r2 = 211(0xd3, float:2.96E-43)
            if (r0 == r2) goto Ld1
            r2 = 214(0xd6, float:3.0E-43)
            if (r0 == r2) goto Ld1
            r2 = 179(0xb3, float:2.51E-43)
            if (r0 == r2) goto Ld1
            r2 = 180(0xb4, float:2.52E-43)
            if (r0 == r2) goto Ld1
            r2 = 183(0xb7, float:2.56E-43)
            if (r0 == r2) goto Ld1
            r2 = 184(0xb8, float:2.58E-43)
            if (r0 == r2) goto L56
            if (r0 == r3) goto Ld1
            r2 = 191(0xbf, float:2.68E-43)
            if (r0 == r2) goto Ld1
            r2 = 219(0xdb, float:3.07E-43)
            if (r0 == r2) goto Ld1
            r2 = 220(0xdc, float:3.08E-43)
            if (r0 == r2) goto Ld1
            r2 = 225(0xe1, float:3.15E-43)
            if (r0 == r2) goto L4c
            r2 = 226(0xe2, float:3.17E-43)
            if (r0 == r2) goto L4c
            switch(r0) {
                case 161: goto Ld1;
                case 162: goto Ld1;
                case 163: goto L4c;
                case 164: goto Ld1;
                default: goto L47;
            }
        L47:
            switch(r0) {
                case 207: goto Ld1;
                case 208: goto Ld1;
                case 209: goto Ld1;
                default: goto L4a;
            }
        L4a:
            goto L100
        L4c:
            com.android.camera.ui.CameraSnapView r0 = r14.e
            boolean r0 = r0.f16001t
            if (r0 == 0) goto L100
            r14.Ei(r4, r1)
            return
        L56:
            h0.a r0 = Z.a.d()
            java.lang.Class<Tc.v> r2 = Tc.v.class
            h0.c r0 = r0.a(r2)
            Tc.v r0 = (Tc.v) r0
            boolean r0 = r0.c()
            if (r0 == 0) goto Lca
            androidx.cardview.widget.CardView r0 = r14.f13800i
            r2 = -1
            r3 = 0
            r14.animateViews(r2, r3, r0)
            android.widget.ImageView r0 = r14.f13791c0
            r14.animateViews(r4, r3, r0)
            V3.A0 r0 = V3.A0.a()
            if (r0 == 0) goto L7d
            r0.Ga()
        L7d:
            V1.D r3 = r14.f13794f
            r4 = 0
            r7 = 0
            r5 = 0
            r6 = 193(0xc1, float:2.7E-43)
            r8 = r14
            r3.a(r4, r5, r6, r7, r8)
            V1.D r8 = r14.f13801i0
            if (r8 == 0) goto L95
            r9 = 0
            r12 = 0
            r10 = 0
            r11 = 192(0xc0, float:2.69E-43)
            r13 = r14
            r8.a(r9, r10, r11, r12, r13)
        L95:
            com.android.camera.ui.CameraSnapView r0 = r14.e
            int r3 = r14.mCurrentMode
            f0.v0 r3 = f0.v0.b(r3)
            int r4 = r14.mCurrentMode
            int r2 = A3.C0671c2.l(r4, r2)
            r3.e = r2
            int r2 = r14.mCurrentMode
            boolean r2 = A3.C0671c2.o(r2)
            r3.d = r2
            int r14 = r14.mCurrentMode
            A3.C0671c2.q(r14)
            f0.v0 r14 = r0.f15981i
            if (r14 == 0) goto Lb8
            boolean r1 = r14.d
        Lb8:
            boolean r14 = r3.d
            if (r14 != r1) goto Lbd
            goto Lc9
        Lbd:
            r0.f15981i = r3
            l5.b r14 = r0.d
            r14.i(r3)
            l5.b r14 = r0.d
            r14.q()
        Lc9:
            return
        Lca:
            boolean r0 = r14.f13808m
            if (r0 != 0) goto L100
            r14.f13808m = r4
            goto L100
        Ld1:
            java.lang.String r0 = r14.TAG
            boolean r2 = w7.C3593b.f29847h
            w7.b r2 = w7.C3593b.C0436b.f29857a
            r2.S0()
            java.lang.String r2 = "[VideoSwitch] process prepare: false"
            java.lang.Object[] r5 = new java.lang.Object[r1]
            com.android.camera.log.Log.d(r0, r2, r5)
            int r0 = r14.mCurrentMode
            r2 = 162(0xa2, float:2.27E-43)
            if (r0 != r2) goto Lfa
            V1.D r0 = r14.f13803j0
            if (r0 == 0) goto Lfa
            b0.W0 r0 = Z.a.a()
            java.lang.Class<b0.f0> r2 = b0.C1297f0.class
            java.lang.Object r0 = r0.v(r2)
            b0.f0 r0 = (b0.C1297f0) r0
            r0.getClass()
        Lfa:
            boolean r0 = r14.f13808m
            if (r0 != 0) goto L100
            r14.f13808m = r4
        L100:
            f0.s0 r0 = Z.a.i()
            boolean r0 = r0.f21957x
            if (r0 != 0) goto L11d
            d0.j r0 = Z.a.g()
            java.lang.Class<s4.e> r2 = s4.e.class
            java.lang.Object r0 = r0.v(r2)
            s4.e r0 = (s4.e) r0
            boolean r0 = r0.b()
            if (r0 == 0) goto L11b
            goto L11d
        L11b:
            r0 = r1
            goto L11e
        L11d:
            r0 = r4
        L11e:
            boolean r2 = r14.f13808m
            if (r2 != 0) goto L124
            r14.f13808m = r0
        L124:
            int r0 = r14.mCurrentMode
            boolean r2 = com.android.camera.data.data.j.D(r0)
            boolean r5 = r14.ri()
            U1.b r0 = U1.b.b(r0, r1, r4, r2, r5)
            r0.a()
            boolean r1 = s0.C3290b.Z()
            if (r1 == 0) goto L13f
            r14.Fi(r4, r4)
            goto L142
        L13f:
            r14.Ei(r4, r4)
        L142:
            int r1 = r14.mCurrentMode
            if (r1 == r3) goto L14d
            l5.b r14 = r14.Eg()
            r14.n(r0)
        L14d:
            V3.D0 r14 = V3.D0.a()
            if (r14 == 0) goto L156
            r14.lc()
        L156:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.camera.fragment.bottom.action.FragmentBottomAction.d():void");
    }

    @Override // V3.InterfaceC1064d
    public final void d7() {
        if (C0671c2.C(((u0) Z.a.i().v(u0.class)).b.e, false)) {
            return;
        }
        vi(false);
    }

    @Override // V3.InterfaceC1064d
    public final void dc(boolean z4) {
        if (z4) {
            this.f13821u = false;
            this.f13795f0.removeCallbacksAndMessages(null);
            ProgressBar progressBar = this.f13804k;
            if (progressBar == null || progressBar.getVisibility() == 8) {
                return;
            }
            this.f13804k.setVisibility(8);
            return;
        }
        int i10 = this.mCurrentMode;
        if (i10 == 186 || i10 == 182 || ((b0.A0) Z.a.a().v(b0.A0.class)).m(this.mCurrentMode) || ((s4.e) Z.a.g().v(s4.e.class)).b() || this.f13818r) {
            return;
        }
        this.f13821u = true;
        int i11 = this.mCurrentMode;
        if (i11 == 161 || i11 == 162 || i11 == 166 || i11 == 172 || i11 == 176 || i11 == 183 || i11 == 190) {
            this.f13795f0.sendEmptyMessageDelayed(1, this.f13824y);
        } else {
            this.f13795f0.sendEmptyMessageDelayed(1, this.f13823x);
        }
    }

    @Override // V3.InterfaceC1064d
    public final Drawable de() {
        ImageView imageView = this.f13802j;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void delayInflatingViews(View view) {
        super.delayInflatingViews(view);
        View viewInflateViewStub = inflateViewStub(view, R.id.bottom_action_thumb_stub, R.id.e7f);
        View viewInflateViewStub2 = inflateViewStub(view, R.id.bottom_action_snap_stub, R.id.e7e);
        viewInflateViewStub2.setOnTouchListener(new O1.k(this, 1));
        ImageView imageView = (ImageView) viewInflateViewStub.findViewById(R.id.mimoji_create_back);
        this.f13791c0 = imageView;
        imageView.setImageResource(R.drawable.ic_vector_close_mimoji_cv);
        this.f13791c0.setOnClickListener(this);
        ProgressBar progressBar = (ProgressBar) viewInflateViewStub.findViewById(R.id.v9_recording_progress);
        this.f13804k = progressBar;
        progressBar.setBackground(null);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f13804k.getLayoutParams();
        marginLayoutParams.width = getResources().getDimensionPixelSize(R.dimen.bdn) / 2;
        marginLayoutParams.height = getResources().getDimensionPixelSize(R.dimen.bdn) / 2;
        this.f13804k.setIndeterminateDrawable(getResources().getDrawable(R.drawable.waiting_progress_cv, null));
        LottieAnimationView lottieAnimationView = (LottieAnimationView) viewInflateViewStub.findViewById(R.id.v9_recording_pause);
        this.f13796g = lottieAnimationView;
        lottieAnimationView.setOnClickListener(this);
        this.f13789b0 = (ImageView) viewInflateViewStub2.findViewById(R.id.v9_save_processing);
        this.f13784W = (ProgressBar) viewInflateViewStub2.findViewById(R.id.v9_post_processing);
        this.f13785Y = (ImageView) viewInflateViewStub2.findViewById(R.id.v9_post_processing_bg);
    }

    @Override // V3.InterfaceC1064d
    public final void f() {
        C2882b c2882b = this.e.d;
        ValueAnimator valueAnimator = c2882b.f23653V;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            c2882b.f23653V.pause();
        }
        if (this.f13801i0 == null || !C3290b.Z()) {
            xi(true);
            this.f13796g.playAnimation();
            this.f13796g.setContentDescription(getString(R.string.eua));
        } else {
            this.f13801i0.d(true);
            this.f13801i0.b();
        }
        if (this.f13819s) {
            this.e.setVisibility(8);
            this.f13794f.a(null, false, 192, false, this);
            Log.d(this.TAG, "processingPause->STATE_HIDE", new Object[0]);
        }
        ViewCompat.setRotation(this.f13794f.f8909a, getDegree());
        int i10 = this.mCurrentMode;
        if (i10 == 183) {
            j jVar = new j();
            ValueAnimator valueAnimator2 = this.f13820t;
            if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                jVar.onAnimationEnd(null);
                return;
            } else {
                this.f13820t.addListener(jVar);
                this.f13820t.end();
                return;
            }
        }
        if (i10 != 190) {
            if (i10 != 204) {
                return;
            }
            this.f13794f.a(null, true, 196, false, this);
            return;
        }
        k kVar = new k();
        ValueAnimator valueAnimator3 = this.f13820t;
        if (valueAnimator3 == null || !valueAnimator3.isRunning()) {
            kVar.onAnimationEnd(null);
        } else {
            this.f13820t.addListener(kVar);
            this.f13820t.end();
        }
    }

    @Override // V3.InterfaceC1082m
    public final void f1() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.T0();
    }

    @Override // V3.InterfaceC1064d
    public final void f7(boolean z4) {
        CardView cardView;
        if (!isAdded() || (cardView = this.f13800i) == null) {
            return;
        }
        if (z4) {
            cardView.setVisibility(0);
        } else {
            cardView.setVisibility(4);
        }
    }

    @Override // V3.InterfaceC1064d
    public final Rect f9() {
        CardView cardView;
        Rect rect = new Rect();
        if (isAdded() && (cardView = this.f13800i) != null) {
            cardView.getGlobalVisibleRect(rect);
        }
        return rect;
    }

    @Override // V3.InterfaceC1064d
    public final void g1(boolean z4) {
        D d10 = this.f13794f;
        if (d10.d == 202) {
            d10.f(z4);
        }
    }

    @Override // V3.T0
    public final void g6(boolean z4, boolean z7) {
        this.e.q(z4);
        if (!com.android.camera.data.data.o.d0(this.mCurrentMode) || this.f13822w) {
            return;
        }
        boolean z10 = !z4;
        r5.c.p(this.e.getCameraSnapAnimateDrawable(), z10, z10);
    }

    @Override // V3.InterfaceC1082m
    public final m gd(ViewGroup viewGroup, int i10) {
        m mVar = this.f13809m0;
        if (mVar != null) {
            LinearLayout linearLayout = (LinearLayout) viewGroup.findViewById(R.id.cine_config_container);
            mVar.d = linearLayout;
            if (linearLayout == null) {
                ((LinearLayout) viewGroup).setGravity(i10);
                LinearLayout linearLayout2 = new LinearLayout(viewGroup.getContext());
                mVar.d = linearLayout2;
                linearLayout2.setId(R.id.cine_config_container);
                viewGroup.addView(mVar.d);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mVar.d.getLayoutParams();
                if (i10 == 8388613) {
                    layoutParams.setMarginEnd(viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.cg9));
                } else {
                    layoutParams.setMarginStart(viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.cg9));
                }
                layoutParams.gravity = 16;
            }
            int i11 = 0;
            while (true) {
                int i12 = mVar.f8930a;
                if (i11 >= i12) {
                    break;
                }
                int dimensionPixelSize = (i12 > 4 || i11 == 0) ? 0 : viewGroup.getResources().getDimensionPixelSize(R.dimen.cfw);
                StrikethroughImageView strikethroughImageView = new StrikethroughImageView(viewGroup.getContext());
                strikethroughImageView.setOnClickListener(mVar.f8932f);
                strikethroughImageView.setTag(Integer.valueOf(i11));
                mVar.d.addView(strikethroughImageView);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) strikethroughImageView.getLayoutParams();
                layoutParams2.gravity = GravityCompat.END;
                layoutParams2.setMarginStart(dimensionPixelSize);
                m.a((r2.g) mVar.b.get(i11), strikethroughImageView);
                i11++;
            }
        }
        return this.f13809m0;
    }

    @Override // com.android.camera.ui.j0
    public final int getDragCondition() {
        return ((Integer) R0.impl().map(new J(10)).orElse(0)).intValue();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 241;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e_1;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentBottomAction";
    }

    @Override // V3.InterfaceC1064d
    public final void h() {
        if (this.f13819s) {
            this.e.setVisibility(8);
            this.f13794f.a(null, false, 192, false, this);
            Log.d(this.TAG, "processingResume->STATE_HIDE", new Object[0]);
        }
        C2882b c2882b = this.e.d;
        c2882b.getClass();
        InterfaceC1083m0 interfaceC1083m0 = (InterfaceC1083m0) g.a.f8386a.c(InterfaceC1083m0.class);
        if (interfaceC1083m0 != null) {
            c2882b.f23675x = interfaceC1083m0.getRecordSpeed();
            c2882b.f23676y = interfaceC1083m0.getTotalRecordingTime();
            c2882b.f23674w = interfaceC1083m0.getStartRecordingTime();
        }
        ValueAnimator valueAnimator = c2882b.f23653V;
        if (valueAnimator != null && valueAnimator.isPaused()) {
            c2882b.f23653V.resume();
        }
        if (this.f13801i0 != null && C3290b.Z()) {
            this.f13801i0.d(false);
            this.f13801i0.b();
        } else {
            if (this.mCurrentMode == 162 && !this.f13783V) {
                return;
            }
            xi(false);
            this.f13796g.playAnimation();
            this.f13796g.setContentDescription(getString(R.string.eu9));
        }
        this.f13783V = false;
        D0 d0A = D0.a();
        if (d0A != null) {
            d0A.lc();
        }
        int i10 = this.mCurrentMode;
        if (i10 != 183 && i10 != 190) {
            if (i10 != 204) {
                return;
            }
            this.f13794f.a(null, true, 198, false, this);
            return;
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.m1()) {
            this.f13794f.a(null, true, 198, false, this);
            v0 v0VarA = ((u0) Z.a.i().v(u0.class)).b.clone();
            if (this.f13794f.f8913h) {
                C1504h.f(C0671c2.C(v0VarA.e, false), this.f13794f.f8909a);
            }
        } else {
            this.f13794f.a(null, true, 192, false, this);
        }
        D d10 = this.f13801i0;
        if (d10 != null) {
            d10.a(null, true, 192, false, this);
        }
        D d11 = this.f13805k0;
        if (d11 != null) {
            d11.a(null, false, 192, false, this);
            this.f13805k0.e = 192;
        }
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void h0() {
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void h7(boolean z4) {
        if (!Ih.i.c(getContext())) {
            InterfaceC1065d0.impl().ifPresent(new C0622s1(22));
        }
        ViewGroup viewGroup = this.f13790c;
        if (viewGroup != null) {
            if (!z4) {
                viewGroup.setAlpha(1.0f);
                Bi(true);
                this.f13790c.setTranslationY(0.0f);
            } else {
                if (!Ih.i.c(getContext())) {
                    this.f13790c.setAlpha(0.0f);
                    Bi(false);
                }
                G4.a.e("attr_enter_more_mode_type", "value_enter_more_mode_by_pop", "slide", "none");
            }
        }
    }

    @Override // V3.InterfaceC1064d
    public final void h9(boolean z4) {
        yi(z4);
    }

    @Override // com.android.camera.ui.j0
    public final boolean handleDragCondition(final float f10, final float f11, final boolean z4) {
        return ((Boolean) InterfaceC1088p.impl().map(new Function() { // from class: V1.z
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                int i10 = FragmentBottomAction.f13776r0;
                return Boolean.valueOf(((InterfaceC1088p) obj).checkDragBurstEnable(f10, f11, z4));
            }
        }).orElse(Boolean.FALSE)).booleanValue();
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final boolean i8(int i10, int i11) {
        if (Z3.a.e()) {
            return true;
        }
        if (this.f13790c.getVisibility() != 0) {
            return false;
        }
        CameraSnapView cameraSnapView = this.e;
        CardView cardView = this.f13800i;
        ViewGroup viewGroup = this.f13794f.f8909a;
        D d10 = this.f13801i0;
        ViewGroup viewGroup2 = d10 != null ? d10.f8909a : null;
        D d11 = this.f13807l0;
        ViewGroup viewGroup3 = d11 != null ? d11.f8909a : null;
        D d12 = this.f13803j0;
        ViewGroup viewGroup4 = d12 != null ? d12.f8909a : null;
        D d13 = this.f13805k0;
        for (View view : Arrays.asList(cameraSnapView, cardView, viewGroup, viewGroup2, viewGroup3, viewGroup4, d13 != null ? d13.f8909a : null)) {
            if (view != null && view.getVisibility() == 0 && I.a(view).contains(i10, i11)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        this.f13790c = (ViewGroup) view;
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.thumbnail_container);
        this.f13798h = frameLayout;
        frameLayout.setTag(R.id.bottom_type, Integer.valueOf(f13776r0));
        this.f13800i = (CardView) view.findViewById(R.id.v9_thumbnail_layout);
        this.f13802j = (ImageView) view.findViewById(R.id.v9_thumbnail_image);
        FrameLayout frameLayout2 = (FrameLayout) view.findViewById(R.id.snap_layout);
        this.d = frameLayout2;
        frameLayout2.setTag(R.id.bottom_type, Integer.valueOf(f13777s0));
        this.e = (CameraSnapView) view.findViewById(R.id.shutter_button);
        Context context = getContext();
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.v9_capture_picker_layout);
        this.f13794f = new D(context, viewGroup, (LottieAnimationView) view.findViewById(R.id.v9_camera_picker));
        viewGroup.setTag(R.id.bottom_type, Integer.valueOf(f13778t0));
        this.e.setSnapListener(this);
        this.e.setSuspendShutterListener(this);
        this.e.setSnapClickEnable(false);
        if (this.f13819s) {
            this.e.setAlpha(0.5f);
        }
        this.f13823x = getResources().getInteger(R.integer.e35);
        this.f13824y = getResources().getInteger(R.integer.e59);
        this.f13802j.setFocusableInTouchMode(true);
        this.f13802j.setOnTouchListener(this.f13811n0);
        D d10 = this.f13794f;
        e eVar = this.f13811n0;
        LottieAnimationView lottieAnimationView = d10.b;
        if (lottieAnimationView != null) {
            lottieAnimationView.setOnTouchListener(eVar);
        }
        this.f13818r = Z.a.f().M();
        this.f13819s = Z.a.f().T();
        this.f13792d0.add(this.f13798h);
        this.f13792d0.add(this.e);
        this.f13792d0.add(this.f13794f.f8909a);
        super.initView(view);
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // com.android.camera.ui.j0
    public final boolean isFeatureEnable() {
        return this.e.getAlpha() == 1.0f;
    }

    @Override // V3.InterfaceC1064d
    public final void j() {
        if (this.f13810n && this.f13808m) {
            int i10 = this.mCurrentMode;
            if (i10 != 162 && i10 != 164 && i10 != 169 && i10 != 180) {
                if (i10 == 183 || i10 == 190) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.f13786Z;
                    if (jCurrentTimeMillis <= 0 || jCurrentTimeMillis >= 500) {
                        this.f13786Z = System.currentTimeMillis();
                        ActivityBase activityBase = (ActivityBase) getContext();
                        if (activityBase == null || !((activityBase.Si().f18266i instanceof MiLiveModule) || (activityBase.Si().f18266i instanceof MiLiveMasterModule))) {
                            Log.w(this.TAG, "onClick: recording pause is not allowed!!!", new Object[0]);
                            return;
                        } else {
                            ((com.android.camera.module.G) activityBase.Si().f18266i).onPauseButtonClick();
                            return;
                        }
                    }
                    return;
                }
                if (i10 == 204) {
                    com.android.camera.module.J j10 = ((ActivityBase) getContext()).Si().f18266i;
                    if (j10 instanceof DualVideoRecordModule) {
                        ((DualVideoRecordModule) j10).onPauseButtonClick();
                        return;
                    }
                    return;
                }
                if (i10 != 207 && i10 != 214) {
                    return;
                }
            }
            VideoModule videoModule = (VideoModule) ((ActivityBase) getContext()).Si().f18266i;
            this.f13783V = true;
            videoModule.onPauseButtonClick();
        }
    }

    @Override // V3.InterfaceC1064d
    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public final void j7() {
        int i10 = this.mCurrentMode;
        U1.b bVarB = U1.b.b(i10, true, false, com.android.camera.data.data.j.D(i10), ri());
        bVarB.a();
        C2882b c2882b = this.e.d;
        y yVar = c2882b.e;
        yVar.i(204);
        yVar.h();
        c2882b.s(bVarB);
    }

    @Override // V3.InterfaceC1064d
    public final void kd() {
        C2882b c2882b = this.e.d;
        ValueAnimator valueAnimator = c2882b.f23653V;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            c2882b.f23653V.pause();
        }
        this.e.a();
        InterfaceC1065d0.impl().ifPresent(new x(0));
        animateViews(-1, (List<Completable>) null, this.e);
        if (this.f13796g.getVisibility() == 0) {
            O.b.e(this.f13796g);
        }
        D d10 = this.f13803j0;
        if (d10 != null) {
            d10.a(null, false, 192, false, this);
            this.f13803j0.e = 192;
        }
        D d11 = this.f13805k0;
        if (d11 != null) {
            d11.a(null, false, 192, false, this);
            this.f13805k0.e = 192;
        }
        D d12 = this.f13807l0;
        if (d12 != null) {
            d12.a(null, false, 192, false, this);
        }
        D d13 = this.f13801i0;
        if (d13 != null) {
            d13.a(null, false, 192, false, this);
        }
        this.f13794f.a(null, false, 192, false, this);
    }

    @Override // V3.InterfaceC1064d
    public final boolean kg(final boolean z4) {
        if (this.f13822w && Z3.a.d()) {
            return false;
        }
        InterfaceC1088p.impl().filter(new Predicate() { // from class: V1.y
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                int i10 = FragmentBottomAction.f13776r0;
                return !z4;
            }
        }).ifPresent(new p(1));
        CameraSnapView cameraSnapView = this.e;
        cameraSnapView.getClass();
        Log.d("CameraSnapView", "updateMultiCapture: enable: " + z4, new Object[0]);
        if (!z4) {
            cameraSnapView.n();
        } else {
            if (cameraSnapView.f16001t || !cameraSnapView.f15972c0) {
                return false;
            }
            cameraSnapView.f15986k0 = true;
            cameraSnapView.f16001t = true;
            cameraSnapView.f15978g0.removeMessages(2);
            cameraSnapView.f16004x = 0.0f;
            cameraSnapView.f15975f.onSnapDragging();
        }
        return true;
    }

    @Override // V3.InterfaceC1082m
    public final void m1() {
        D d10 = this.f13794f;
        d10.a(null, false, d10.d, true, this);
    }

    public final void mi(boolean z4, boolean z7, ActivityBase activityBase) {
        Log.d(this.TAG, "initThumbnailAsThumbnail: ", new Object[0]);
        Yf(getContext(), this.f13800i, false);
        this.f13797g0 = false;
        E0(true);
        this.f13802j.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (z4) {
            this.f13802j.setImageResource(R.color.black);
        }
        this.f13802j.setContentDescription(getString(R.string.etw));
        if (z7) {
            return;
        }
        if (activityBase.nj()) {
            activityBase.Vi().g(null, true, false, true);
            activityBase.bj();
        } else {
            if (!N3.d.d() || activityBase.f12004s0) {
                return;
            }
            activityBase.Vi().c();
        }
    }

    @Override // V3.InterfaceC1064d
    public final void n5() {
        v0 v0Var = ((u0) Z.a.i().v(u0.class)).b;
        v0Var.f21979c = com.android.camera.data.data.j.D(this.mCurrentMode);
        v0Var.b = false;
        this.e.setParameters(v0Var);
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final boolean na() {
        return true;
    }

    @Override // V3.InterfaceC1064d
    public final void nb() {
        if (this.e != null) {
            int i10 = this.mCurrentMode;
            U1.b bVarB = U1.b.b(i10, false, false, com.android.camera.data.data.j.D(i10), ri());
            bVarB.a();
            CameraSnapView cameraSnapView = this.e;
            C2882b c2882b = cameraSnapView.d;
            c2882b.b();
            ArrayList<AbstractC2686c> arrayList = c2882b.f23663k;
            if (arrayList != null) {
                c2882b.d.b = false;
                for (AbstractC2686c abstractC2686c : arrayList) {
                    float f10 = abstractC2686c.f22348g;
                    int i11 = abstractC2686c.f22351j;
                    int i12 = abstractC2686c.f22356o;
                    float f11 = abstractC2686c.f22349h;
                    abstractC2686c.f22354m = f10;
                    abstractC2686c.f22355n = i11;
                    abstractC2686c.f22356o = i12;
                    abstractC2686c.f22357p = f11;
                    Paint paint = abstractC2686c.f22347f;
                    paint.setColor(i11);
                    paint.setAlpha(abstractC2686c.f22356o);
                    paint.setStrokeWidth(abstractC2686c.f22357p);
                    abstractC2686c.b = false;
                    abstractC2686c.d();
                }
                arrayList.clear();
            }
            cameraSnapView.d.x(bVarB);
        }
    }

    @Override // V3.InterfaceC1064d
    public final void ne(int i10) {
        if (this.e.getVisibility() != 0) {
            animateViews(1, false, (View) this.e);
        }
        if (i10 != 5 && i10 != 6) {
            int i11 = this.mCurrentMode;
            U1.b bVarB = U1.b.b(i11, true, false, com.android.camera.data.data.j.D(i11), ri());
            bVarB.a();
            this.e.t(bVarB);
        }
        if (C0628t2.f402f.d) {
            this.e.setContentDescription(getString(R.string.eub));
        }
        if (i10 != 5 && i10 != 6 && i10 != 3) {
            Ei(false, true);
        }
        yi(true);
        if (i10 != 1 || this.e.getVisibility() == 0) {
            return;
        }
        this.e.setVisibility(0);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        ProgressBar progressBar;
        int i11 = 1;
        super.notifyAfterFrameAvailable(i10);
        if (C0628t2.f402f.d && this.f13787a) {
            this.f13787a = false;
            this.e.sendAccessibilityEvent(8);
        }
        vi(C0671c2.C(((u0) Z.a.i().v(u0.class)).b.e, false));
        if (this.e != null && (progressBar = this.f13784W) != null && progressBar.getVisibility() == 0) {
            boolean z4 = this.mCurrentMode == 172 && Z3.a.k();
            Log.w(this.TAG, O.b("notifyAfterFrameAvailable: shutter process bar is showing, isSlowMotionSaving: ", z4), new Object[0]);
            if (!z4) {
                c();
            }
            CameraSnapView cameraSnapView = this.e;
            v0 v0VarB = v0.b(this.mCurrentMode);
            v0VarB.e = C0671c2.l(this.mCurrentMode, -1);
            v0VarB.d = C0671c2.o(this.mCurrentMode);
            C0671c2.q(this.mCurrentMode);
            v0VarB.f21979c = com.android.camera.data.data.j.D(this.mCurrentMode);
            cameraSnapView.setParameters(v0VarB);
            InterfaceC3182c interfaceC3182c = this.f13799h0;
            if (interfaceC3182c != null) {
                v0 v0VarB2 = v0.b(this.mCurrentMode);
                v0VarB2.e = C0671c2.l(this.mCurrentMode, -1);
                v0VarB2.d = C0671c2.o(this.mCurrentMode);
                C0671c2.q(this.mCurrentMode);
                v0VarB2.f21979c = com.android.camera.data.data.j.D(this.mCurrentMode);
                interfaceC3182c.setParameters(v0VarB2);
            }
        }
        M.i.j(0.9f, this.f13800i, this.f13796g, this.f13791c0, this.f13794f.f8909a);
        if (this.mCurrentMode == 162) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.S0();
        }
        String featureNameByLocalMode = VMFeature.getFeatureNameByLocalMode(this.mCurrentMode);
        if (!TextUtils.isEmpty(featureNameByLocalMode) && !E0.a().e1(featureNameByLocalMode)) {
            W9(0);
            if (this.f13817q0 == null) {
                VMFeature vMFeature = (VMFeature) Z.a.d().a(VMFeature.class);
                this.f13817q0 = vMFeature;
                vMFeature.startObservable(this, new Tc.f(this, i11));
            }
        }
        showOrHideFirstUseBubble();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        boolean zM = Z.a.f().M();
        if (zM != this.f13818r) {
            this.f13818r = zM;
            Fh(false);
        }
        this.f13821u = false;
        if (C0628t2.f402f.d) {
            int i12 = this.mCurrentMode;
            if (i12 != 162) {
                if (i12 == 183 || i12 == 190) {
                    if (this.f13808m) {
                        this.e.setContentDescription(getString(R.string.eu7));
                    } else {
                        this.e.setContentDescription(getString(R.string.eu4));
                    }
                } else if (i12 != 204) {
                    if (i12 != 220) {
                        switch (i12) {
                        }
                    }
                    this.e.setContentDescription(getString(R.string.eu8));
                } else {
                    boolean z4 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.n0();
                    this.e.setContentDescription(getString(R.string.eu4));
                }
            } else if (Z.a.f().T()) {
                if (Ai()) {
                    this.e.setContentDescription(getString(R.string.eu4));
                } else {
                    this.e.setContentDescription(getString(R.string.eu8));
                }
            }
        }
        if (i10 == 4 && Y.a.f10219f.b) {
            m1();
            wi();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public final void notifyLayoutChange() {
        CameraSnapView cameraSnapView = this.e;
        if (cameraSnapView.f15987l) {
            CameraSnapView.a aVar = cameraSnapView.f15978g0;
            aVar.removeCallbacksAndMessages(null);
            aVar.sendEmptyMessage(4);
            cameraSnapView.f15987l = false;
        }
        this.f13822w = false;
        this.e.o(true);
        Optional<c1.l> optionalB = getCameraMainViewModel().b();
        optionalB.ifPresent(new S0.d(1, this, optionalB));
        super.notifyLayoutChange();
        C1055f c1055f = this.b;
        if (c1055f != null) {
            C1056g.c(c1055f, this.f13790c, isLandScape() || C3294f.f28108n, true);
        }
        if (Y.a.f10219f.b) {
            m1();
            wi();
        }
        ah();
        if (isEnableClick()) {
            showOrHideFirstUseBubble();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, k3.j
    public final void notifyPreviewRectChange(k3.g gVar, Rect rect, float f10, k3.o oVar) {
        super.notifyPreviewRectChange(gVar, rect, f10, oVar);
        if (this.b == null) {
            return;
        }
        int iOrdinal = oVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C1056g.b(this.b, this.f13790c, f10);
                return;
            } else {
                if (iOrdinal != 2) {
                    return;
                }
                C1055f c1055f = this.b;
                ViewGroup viewGroup = this.f13790c;
                c1055f.d = -1;
                C1056g.b(c1055f, viewGroup, 1.0f);
                return;
            }
        }
        C1055f c1055f2 = this.b;
        k3.k kVarS = gVar.s();
        if (kVarS == k3.k.e && C3290b.M()) {
            c1055f2.d = 1;
            Log.d("BottomLayoutFactory", "updateAnimationNeeded: 1", new Object[0]);
        } else if (kVarS == k3.k.f23207h && C3290b.P()) {
            c1055f2.d = 2;
            Log.d("BottomLayoutFactory", "updateAnimationNeeded: 2", new Object[0]);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        boolean z4 = true;
        Gi(true);
        m1();
        wi();
        Fh(true);
        if (C3290b.Z()) {
            return;
        }
        if (this.mCurrentMode != 162) {
            xi(true);
            return;
        }
        if (!Z3.a.j() && !this.f13783V) {
            z4 = false;
        }
        xi(z4);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (!isEnableClick()) {
            Log.d(this.TAG, "onClick: disabled", new Object[0]);
        }
        if (!InterfaceC1088p.impl().isPresent()) {
            Log.d(this.TAG, "onClick: null action", new Object[0]);
            return;
        }
        InterfaceC1108z0 interfaceC1108z0A = InterfaceC1108z0.a();
        if (interfaceC1108z0A != null && interfaceC1108z0A.S2()) {
            Log.d(this.TAG, "onClick: mode changing.", new Object[0]);
            return;
        }
        if (((Boolean) j1.impl().map(new C0576j(8)).orElse(Boolean.FALSE)).booleanValue()) {
            Log.d(this.TAG, "onClick: top menu showing", new Object[0]);
            return;
        }
        com.android.camera.module.J j10 = ((ActivityBase) getContext()).Si().f18266i;
        if (j10.getUserEventMgr().isIgnoreTouchEvent() && !this.f13819s && (!j10.isShot2GalleryOrEnableParallel() || view.getId() != R.id.v9_thumbnail_layout)) {
            Log.w(this.TAG, "onClick: ignore click event, because module isn't ready", new Object[0]);
            return;
        }
        if (view.getId() != R.id.v9_thumbnail_layout && view.getId() != R.id.v9_thumbnail_image) {
            d3.m.impl().ifPresent(new A.E(27));
        }
        switch (view.getId()) {
            case R.id.bottom_external_mode_capsule_layout /* 2131427581 */:
                LogU.i(this.TAG, "onClick: bottom_external_mode_layout");
                if (!Z3.a.b() && !Z3.a.i()) {
                    InterfaceC1108z0.impl().ifPresent(new p(0));
                }
                break;
            case R.id.camera_picker_new_layout /* 2131427620 */:
                ti(view, j10, true);
                break;
            case R.id.flat_selfie_layout /* 2131428211 */:
            case R.id.record_reverse_layout /* 2131429087 */:
            case R.id.v9_capture_picker_layout /* 2131429671 */:
            case R.id.work_space_layout /* 2131429926 */:
                ti(view, j10, false);
                break;
            case R.id.mimoji_create_back /* 2131428678 */:
                LogU.i(this.TAG, "onClick: mimoji_create_back");
                if (!Z3.a.b()) {
                    ImageView imageView = this.f13791c0;
                    if (imageView != null) {
                        animateViews(-1, (List<Completable>) null, imageView);
                    }
                    Yc.f.impl().ifPresent(new P.a(4));
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_mimoji_click";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    S.l(iVar, "attr_feature_name", "mimoji_click_create_back", "attr_operate_state", "create");
                    break;
                }
                break;
            case R.id.v9_recording_pause /* 2131429676 */:
                LogU.i(this.TAG, "onClick: v9_recording_pause");
                j();
                break;
            case R.id.v9_thumbnail_image /* 2131429681 */:
                ui();
                break;
            case R.id.v9_thumbnail_layout /* 2131429682 */:
                if (isViewVisible(this.f13802j)) {
                    ui();
                }
                break;
            default:
                Log.w(this.TAG, "onClick: unknown view id " + view.getId(), new Object[0]);
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ah();
        this.e.setCancelRespond(true);
        InterfaceC3182c interfaceC3182c = this.f13799h0;
        if (interfaceC3182c != null) {
            ((V9SuspendShutterButton) interfaceC3182c).k(false);
            V9SuspendShutterButton v9SuspendShutterButton = (V9SuspendShutterButton) this.f13799h0;
            V9SuspendShutterButton.a aVar = v9SuspendShutterButton.f17046d0;
            if (aVar.hasMessages(1)) {
                aVar.removeMessages(1);
            }
            v9SuspendShutterButton.f17057p.A(false, true);
        }
        InterfaceC1160a.impl().ifPresent(new C0727t(21));
        g.a.f8386a.d(InterfaceC1104x0.class).ifPresent(new C0742y(22));
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f13787a = true;
        if (this.f13819s) {
            this.e.setVisibility(0);
            this.e.setSnapClickEnable(false);
            this.e.setAlpha(0.5f);
            this.f13794f.g(this);
            Log.d(this.TAG, "onResume->STATE_SHOW", new Object[0]);
        }
        Fh(false);
        int i10 = this.mCurrentMode;
        if (this.f13808m && com.android.camera.data.data.h.T0(i10)) {
            InterfaceC1160a.impl().ifPresent(new A.r(25));
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void onShot(X.h hVar) {
        super.onShot(hVar);
        g.a.f8386a.d(InterfaceC1091q0.class).ifPresent(new H0(hVar, 7));
        switch (hVar.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
                v.r0(true);
                break;
            case 4:
            case 6:
            case 7:
            case 8:
                v.r0(false);
                break;
            case 9:
                v.r0(false);
                int i10 = this.mCurrentMode;
                U1.b bVarB = U1.b.b(i10, false, true, com.android.camera.data.data.j.D(i10), ri());
                bVarB.a();
                Eg().n(bVarB);
                break;
            case 10:
                v.r0(true);
                int i11 = this.mCurrentMode;
                U1.b bVarB2 = U1.b.b(i11, false, true, com.android.camera.data.data.j.D(i11), ri());
                bVarB2.a();
                C2882b c2882bEg = Eg();
                y yVar = c2882bEg.e;
                yVar.i(204);
                yVar.h();
                c2882bEg.s(bVarB2);
                break;
            case 11:
                v.r0(false);
                int i12 = this.mCurrentMode;
                U1.b bVarB3 = U1.b.b(i12, false, false, com.android.camera.data.data.j.D(i12), ri());
                bVarB3.a();
                C2882b c2882bEg2 = Eg();
                c2882bEg2.getClass();
                if (bVarB3.f8733a == 167 && bVarB3.f8740k) {
                    c2882bEg2.f23658f.s(0);
                    c2882bEg2.f23657c.p(false);
                    l5.r rVar = c2882bEg2.f23657c;
                    rVar.m(rVar.f22348g);
                    l5.r rVar2 = c2882bEg2.f23657c;
                    rVar2.i(rVar2.f22350i);
                    c2882bEg2.f23657c.h();
                    c2882bEg2.invalidateSelf();
                }
                break;
        }
    }

    @Override // com.android.camera.ui.j0
    @JacocoIgnore(ignore = false, key = "supportDownCapture", type = 0)
    public final void onSnapCancelOut() {
        if (isEnableClick()) {
            InterfaceC1088p.impl().ifPresent(new V1.r(this, 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0102  */
    @Override // com.android.camera.ui.j0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSnapClick() {
        InterfaceC3182c interfaceC3182c;
        if (yh(false)) {
            return;
        }
        Optional<InterfaceC1088p> optionalImpl = InterfaceC1088p.impl();
        if (!optionalImpl.isPresent()) {
            Log.w(this.TAG, "onSnapClick: no camera action", new Object[0]);
            return;
        }
        InterfaceC1108z0 interfaceC1108z0A = InterfaceC1108z0.a();
        if (interfaceC1108z0A != null && interfaceC1108z0A.S2()) {
            Log.d(this.TAG, "onSnapClick: mode changing.", new Object[0]);
            return;
        }
        if (Z.a.i().f21957x) {
            if (Z3.a.a()) {
                a1.impl().ifPresent(new a2.e(5));
                return;
            }
            return;
        }
        int i10 = this.mCurrentMode;
        int i11 = 10;
        if (i10 != 161 && i10 != 162 && i10 != 164) {
            if (i10 == 166) {
                if (Z3.a.b()) {
                    Log.w(this.TAG, "onSnapClick: doing action", new Object[0]);
                    return;
                } else {
                    LogU.i(this.TAG, "onSnapClick");
                    optionalImpl.get().onShutterButtonClick(10);
                    return;
                }
            }
            if (i10 != 169 && i10 != 172 && i10 != 187 && i10 != 211 && i10 != 214) {
                if (i10 == 227) {
                    LogU.i(this.TAG, "onSnapClick");
                    v.y();
                    optionalImpl.get().onShutterButtonClick(10);
                    return;
                }
                if (i10 != 179 && i10 != 180 && i10 != 190 && i10 != 191 && i10 != 203 && i10 != 204 && i10 != 219 && i10 != 220) {
                    switch (i10) {
                        case 182:
                            if (!((Boolean) g.a.f8386a.d(InterfaceC2845a.class).map(new u2.d(1)).orElse(Boolean.FALSE)).booleanValue()) {
                            }
                            s4.e eVar = (s4.e) Z.a.g().v(s4.e.class);
                            boolean z4 = C3593b.f29847h;
                            if (!C3593b.C0436b.f29857a.e.a6()) {
                                if (Z3.a.c()) {
                                    Log.w(this.TAG, "onSnapClick: down capturing", new Object[0]);
                                } else if (Z3.a.a() && !eVar.b()) {
                                    Log.w(this.TAG, "onSnapClick: down block snap", new Object[0]);
                                }
                            } else if (Z3.a.a() && !eVar.b()) {
                                Log.w(this.TAG, "onSnapClick: block snap", new Object[0]);
                            }
                            LogU.i(this.TAG, "onSnapClick");
                            q qVarF = Z.a.f();
                            Boolean boolValueOf = Boolean.valueOf(com.android.camera.data.data.h.A0(qVarF.B(qVarF.f21573r)));
                            q qVarF2 = Z.a.f();
                            N9.f.i(16, boolValueOf, Integer.valueOf(qVarF2.B(qVarF2.f21573r)), Integer.valueOf(F3.f.T().f2680a.f2662a), Long.valueOf(System.currentTimeMillis()));
                            interfaceC3182c = this.f13799h0;
                            if (interfaceC3182c != null && interfaceC3182c.getSnapFromSuspendShutter()) {
                                ((V9SuspendShutterButton) this.f13799h0).f17058q = false;
                                i11 = 150;
                            }
                            optionalImpl.get().onShutterButtonClick(i11);
                            break;
                        default:
                            switch (i10) {
                                case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
                                case 208:
                                case 209:
                                    break;
                                default:
                                    s4.e eVar2 = (s4.e) Z.a.g().v(s4.e.class);
                                    boolean z42 = C3593b.f29847h;
                                    if (!C3593b.C0436b.f29857a.e.a6()) {
                                    }
                                    LogU.i(this.TAG, "onSnapClick");
                                    q qVarF3 = Z.a.f();
                                    Boolean boolValueOf2 = Boolean.valueOf(com.android.camera.data.data.h.A0(qVarF3.B(qVarF3.f21573r)));
                                    q qVarF22 = Z.a.f();
                                    N9.f.i(16, boolValueOf2, Integer.valueOf(qVarF22.B(qVarF22.f21573r)), Integer.valueOf(F3.f.T().f2680a.f2662a), Long.valueOf(System.currentTimeMillis()));
                                    interfaceC3182c = this.f13799h0;
                                    if (interfaceC3182c != null) {
                                        ((V9SuspendShutterButton) this.f13799h0).f17058q = false;
                                        i11 = 150;
                                    }
                                    optionalImpl.get().onShutterButtonClick(i11);
                                    break;
                            }
                        case 183:
                        case 184:
                            LogU.i(this.TAG, "onSnapClick");
                            optionalImpl.get().onShutterButtonClick(10);
                            break;
                    }
                    return;
                }
            }
        }
        LogU.i(this.TAG, "onSnapClick");
        optionalImpl.get().onShutterButtonClick(10);
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapDragging() {
        if (!isEnableClick() || this.f13822w) {
            return;
        }
        Optional<InterfaceC1088p> optionalImpl = InterfaceC1088p.impl();
        if (optionalImpl.isPresent()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.a6()) {
                if (Z3.a.c()) {
                    Log.w(this.TAG, "onSnapDragging: down capturing", new Object[0]);
                } else if (Z3.a.b()) {
                    Log.w(this.TAG, "onSnapDragging: down doing action", new Object[0]);
                    return;
                }
            } else if (Z3.a.b()) {
                Log.w(this.TAG, "onSnapDragging: doing action", new Object[0]);
                return;
            }
            Log.d(this.TAG, "onSnapDragging", new Object[0]);
            if (optionalImpl.get().onShutterDragging()) {
                this.f13822w = true;
            }
        }
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapForceUp() {
        if (isEnableClick()) {
            InterfaceC1088p.impl().ifPresent(new C0741x1(this, 9));
        }
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapLongPress() {
        if (!isEnableClick() || getContext() == null) {
            return;
        }
        Optional<InterfaceC1088p> optionalImpl = InterfaceC1088p.impl();
        if (optionalImpl.isPresent()) {
            com.android.camera.module.J j10 = ((ActivityBase) getContext()).Si().f18266i;
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.a6()) {
                if (Z3.a.c()) {
                    Log.w(this.TAG, "onSnapLongPress: down capturing", new Object[0]);
                } else if (((j10 instanceof VideoModule) || (j10 instanceof MimojiVideoModule)) && Z3.a.h()) {
                    Log.w(this.TAG, "onSnapLongPress: recording", new Object[0]);
                } else if (Z3.a.b()) {
                    Log.w(this.TAG, "onSnapLongPress: down doing action", new Object[0]);
                    return;
                }
            } else if (Z3.a.b()) {
                Log.w(this.TAG, "onSnapLongPress: doing action", new Object[0]);
                return;
            }
            Log.d(this.TAG, "onSnapLongPress", new Object[0]);
            optionalImpl.get().onShutterButtonLongClick();
        }
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapLongPressCancelIn() {
        if (isEnableClick()) {
            Optional<InterfaceC1088p> optionalImpl = InterfaceC1088p.impl();
            if (optionalImpl.isPresent()) {
                Log.d(this.TAG, "onSnapLongPressCancelIn", new Object[0]);
                optionalImpl.get().onShutterButtonLongClickCancel(true);
                int i10 = this.mCurrentMode;
                if (i10 == 163) {
                    this.f13822w = false;
                    return;
                }
                if (i10 == 166) {
                    onSnapClick();
                } else if (i10 == 171) {
                    onSnapClick();
                } else {
                    if (i10 != 184) {
                        return;
                    }
                    onSnapClick();
                }
            }
        }
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapLongPressCancelOut() {
        if (isEnableClick()) {
            InterfaceC1088p.impl().ifPresent(new V1.r(this, 1));
        }
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapPrepare() {
        if (isEnableClick()) {
            D0 d0A = D0.a();
            if (d0A != null && d0A.isExpanded()) {
                d0A.Sf(false);
            }
            InterfaceC1088p.impl().ifPresent(new C0693i0(this, 6));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        Log.d(this.TAG, "onStop", new Object[0]);
        this.f13822w = false;
        this.e.o(true);
        this.f13783V = false;
    }

    @Override // com.android.camera.ui.j0
    public final void onSuspendShutterDown() {
        ah();
        recordTouchDownTime();
    }

    @Override // com.android.camera.ui.j0
    public final void onTrackSnapMissTaken(final long j10) {
        if (isEnableClick()) {
            g.a.f8386a.d(InterfaceC1090q.class).ifPresent(new Consumer() { // from class: V1.t
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    FragmentBottomAction.Ac(this.f8941a, j10, (InterfaceC1090q) obj);
                }
            });
        }
    }

    @Override // com.android.camera.ui.j0
    public final void onTrackSnapTaken(long j10) {
        if (isEnableClick()) {
            g.a.f8386a.d(InterfaceC1090q.class).ifPresent(new u(this, j10));
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:171:0x0365 */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x073c  */
    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        D d10;
        int i12;
        int i13;
        boolean z4;
        ArrayList arrayList;
        Object obj;
        int i14;
        int i15;
        boolean z7;
        ArrayList arrayList2;
        Object obj2;
        Object obj3;
        int i16;
        String str;
        int i17;
        List<Completable> list2;
        Object obj4;
        int i18;
        boolean z10 = true;
        boolean z11 = true;
        boolean z12 = true;
        boolean z13 = true;
        Trace.beginSection(this.TAG + "::provideAnimateElement");
        String str2 = this.TAG;
        StringBuilder sbG = Mf.f.g(i10, "provideAnimateElement: newMode = ", ", mCurrentMode = ");
        androidx.concurrent.futures.a.h(sbG, this.mCurrentMode, ", resetType = ", i11, ", animateInElements = ");
        sbG.append(list);
        Log.d(str2, sbG.toString(), new Object[0]);
        int i19 = this.mCurrentMode;
        ActivityBase activityBase = (ActivityBase) getContext();
        if (ignoreAnimateElement(i19, i10, i11, activityBase != null ? activityBase.f11995o : 0)) {
            Trace.endSection();
            return;
        }
        boolean z14 = i11 == 4;
        if (z14 || i19 != i10) {
            View view = getView();
            if (view != null && view.getTranslationY() != 0.0f) {
                view.setTranslationY(0.0f);
            }
            AlertDialog alertDialog = this.f13788a0;
            if (alertDialog != null) {
                alertDialog.dismiss();
                this.f13788a0 = null;
            }
            CameraSnapView cameraSnapView = this.e;
            C2882b c2882b = cameraSnapView.d;
            if (c2882b != null) {
                c2882b.f23657c.e = 0;
                c2882b.invalidateSelf();
                C2882b c2882b2 = cameraSnapView.d;
                c2882b2.d.e = 0;
                c2882b2.invalidateSelf();
            }
            if (this.f13808m) {
                this.f13808m = false;
                this.f13784W.setVisibility(8);
                this.f13796g.setVisibility(8);
            }
        }
        if (i19 == 183 || i19 == 190) {
            if (this.f13808m && !z14) {
                Trace.endSection();
                if (this.mCurrentMode != 162 || (d10 = this.f13803j0) == null) {
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(getContext().getString(R.string.eqe));
                sb2.append(ab.b);
                sb2.append(getContext().getString(Z.a.f().I() ? R.string.g5d : R.string.g5c));
                d10.b.setContentDescription(sb2.toString());
                return;
            }
        } else if (i19 == 162) {
            boolean z15 = C3593b.f29847h;
            C3593b.C0436b.f29857a.S0();
        }
        super.provideAnimateElement(i10, list, i11);
        if (i19 == 226 || this.mCurrentMode == 226) {
            Fh(false);
        }
        ImageView imageView = this.f13789b0;
        if (imageView != null && imageView.getVisibility() == 0) {
            this.f13789b0.clearAnimation();
            this.f13789b0.setVisibility(8);
            this.e.setVisibility(0);
        }
        this.f13822w = false;
        this.e.o(false);
        this.e.f15987l = false;
        u0 u0Var = (u0) Z.a.i().v(u0.class);
        if (u0Var == null) {
            Log.w(this.TAG, "paintConditionReManager is null", new Object[0]);
            Trace.endSection();
            return;
        }
        v0 v0Var = u0Var.b;
        if (v0Var == null) {
            Log.w(this.TAG, "conditionReferred is null", new Object[0]);
            Trace.endSection();
            return;
        }
        v0Var.f21979c = com.android.camera.data.data.j.D(this.mCurrentMode);
        v0Var.b = list != null;
        if (i10 == 254) {
            v0Var.b = false;
        }
        this.e.setParameters(v0Var);
        InterfaceC3182c interfaceC3182c = this.f13799h0;
        if (interfaceC3182c != null) {
            interfaceC3182c.setParameters(v0Var);
        }
        ah();
        Y8(com.android.camera.data.data.o.d0(i10), true);
        ArrayList arrayList3 = this.f13792d0;
        if (i11 == 2 || i11 == 128 || i11 == 16 || i11 == 256 || i11 == 4 || i11 == 8 || i11 == 64) {
            Optional<c1.l> optionalB = getCameraMainViewModel().b();
            if (!optionalB.isPresent()) {
                Trace.endSection();
                return;
            }
            C1055f c1055fC = optionalB.get().c();
            this.b = c1055fC;
            if (c1055fC == null) {
                Bi(false);
                Trace.endSection();
                return;
            }
            if (((Boolean) D0.impl().map(new V(5)).orElse(Boolean.TRUE)).booleanValue()) {
                Bi(true);
                InterfaceC3182c interfaceC3182c2 = this.f13799h0;
                if (interfaceC3182c2 != null && interfaceC3182c2.getSuspendShutterVisibility() == 0 && com.android.camera.data.data.h.B0()) {
                    V9SuspendShutterButton v9SuspendShutterButton = (V9SuspendShutterButton) this.f13799h0;
                    if (v9SuspendShutterButton.getVisibility() != 0) {
                        O.a.d(v9SuspendShutterButton);
                    }
                }
            }
            HashMap<Integer, C1051b> map = this.b.f8925c;
            C1051b c1051b = map.get(this.f13798h.getTag(R.id.bottom_type));
            if (this.f13819s) {
                i12 = -1;
            } else {
                int i20 = this.mCurrentMode;
                if (i20 == 184 || i20 == 203) {
                    if (((Tc.v) Z.a.d().a(Tc.v.class)).c()) {
                        list2 = null;
                    } else {
                        list2 = null;
                        animateViews(1, (List<Completable>) null, this.f13800i);
                    }
                    i12 = -1;
                    if (c1051b.f8922a == -1 || v.K()) {
                        animateViews(-1, list2, this.f13798h);
                    } else {
                        animateViews(1, list, this.f13798h);
                        if (this.mCurrentMode == 207) {
                            animateViews(-1, list2, this.f13800i);
                        }
                    }
                }
            }
            this.f13798h.setImportantForAccessibility(c1051b.f8922a == 1 ? 1 : 4);
            F f10 = (F) map.get(this.d.getTag(R.id.bottom_type));
            if (f10 != null) {
                FrameLayout frameLayout = this.d;
                i13 = f10.f8922a;
                animateViews(i13, false, (View) frameLayout);
                z4 = f10.f8916c;
            } else {
                i13 = i12;
                z4 = false;
            }
            animateViews(i13, z4 ? null : list, this.e.getAlpha(), this.e);
            if (C3290b.Z()) {
                this.d.setScaleX(Ci());
                this.d.setScaleY(Ci());
            }
            C c6 = (C) map.get(this.f13794f.f8909a.getTag(R.id.bottom_type));
            if (c6 != null) {
                boolean z16 = C3294f.f28109o;
                int i21 = c6.f8908c;
                int i22 = (z16 && !F3.f.T().H() && i21 == 193) ? 192 : i21;
                D d11 = this.f13794f;
                d11.e = i22;
                if (c6.f8922a == 1) {
                    boolean z17 = i11 != 2;
                    i14 = -1;
                    arrayList = arrayList3;
                    obj = Tc.v.class;
                    i17 = R.string.eqe;
                    str = ab.b;
                    d11.a(list, z17, i22, false, this);
                } else {
                    arrayList = arrayList3;
                    obj = Tc.v.class;
                    str = ab.b;
                    i17 = R.string.eqe;
                    i14 = -1;
                    d11.a(null, false, i22, false, this);
                }
                D d12 = this.f13794f;
                if (d12.f8913h && d12.f8909a.getBackground() == null) {
                    C1504h.f(C0671c2.C(v0Var.e, false), this.f13794f.f8909a);
                }
                if (i22 == 193) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(getContext().getString(i17));
                    sb3.append(str);
                    sb3.append(getContext().getString(Z.a.f().I() ? R.string.g5d : R.string.g5c));
                    this.f13794f.b.setContentDescription(sb3.toString());
                }
            } else {
                arrayList = arrayList3;
                obj = Tc.v.class;
                i14 = i12;
            }
            int i23 = f13779u0;
            C1051b c1051b2 = map.get(Integer.valueOf(i23));
            if (c1051b2 != null) {
                n nVar = (n) c1051b2;
                i15 = nVar.f8933c;
                z7 = nVar.e;
            } else {
                i15 = 192;
                z7 = false;
            }
            if (c1051b2 == null || ((ViewGroup) this.f13790c.findViewById(R.id.camera_picker_new_layout)) != null) {
                arrayList2 = arrayList;
            } else {
                LayoutInflater.from(getContext()).inflate(R.layout.e7g, this.f13790c);
                ViewGroup viewGroup = (ViewGroup) this.f13790c.findViewById(R.id.camera_picker_new_layout);
                viewGroup.setTag(R.id.bottom_type, Integer.valueOf(i23));
                this.f13801i0 = new D(getContext(), viewGroup, (LottieAnimationView) viewGroup.getChildAt(0));
                arrayList2 = arrayList;
                arrayList2.add(viewGroup);
            }
            boolean z18 = (c1051b2 == null || this.f13801i0 == null) ? false : true;
            boolean z19 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.getClass();
            if (C3594c.d() && i15 == 206 && !C3290b.U()) {
                z18 = false;
            }
            int i24 = this.mCurrentMode;
            if (i24 == 184 || i24 == 203) {
                Object obj5 = obj;
                boolean zC = ((Tc.v) Z.a.d().a(obj5)).c();
                obj2 = obj5;
                if (zC) {
                    z18 = false;
                    obj2 = obj5;
                }
            } else {
                obj2 = obj;
            }
            if (z18) {
                D d13 = this.f13801i0;
                d13.e = i15;
                obj3 = obj2;
                d13.a(null, i15 != 192, i15, false, this);
                this.f13801i0.f8914i = z7;
            } else {
                Object obj6 = obj2;
                D d14 = this.f13801i0;
                obj3 = obj6;
                if (d14 != null) {
                    d14.e = 192;
                    d14.a(null, false, 192, false, this);
                    this.f13801i0.f8914i = false;
                    obj3 = obj6;
                }
            }
            if (c3593b.B0()) {
                int i25 = f13780v0;
                H h10 = (H) map.get(Integer.valueOf(i25));
                if (h10 != null) {
                    ViewGroup viewGroup2 = (ViewGroup) this.f13790c.findViewById(R.id.work_space_layout);
                    if (viewGroup2 == null) {
                        LayoutInflater.from(getContext()).inflate(R.layout.e7h, this.f13790c);
                        viewGroup2 = (ViewGroup) this.f13790c.findViewById(R.id.work_space_layout);
                        viewGroup2.setTag(R.id.bottom_type, Integer.valueOf(i25));
                    }
                    this.f13803j0 = new D(getContext(), viewGroup2, (LottieAnimationView) viewGroup2.getChildAt(0));
                    arrayList2.add(viewGroup2);
                    D d15 = this.f13803j0;
                    int i26 = h10.f8918c;
                    d15.e = i26;
                    d15.a(null, i26 != 192, i26, false, this);
                    this.f13803j0.f8914i = false;
                } else {
                    D d16 = this.f13803j0;
                    if (d16 != null) {
                        d16.e = 192;
                        d16.a(null, false, 192, false, this);
                        this.f13803j0.f8914i = false;
                    }
                }
            } else {
                c3593b.S0();
            }
            if (c3593b.B0()) {
                int i27 = f13781w0;
                E e2 = (E) map.get(Integer.valueOf(i27));
                if (e2 != null) {
                    ViewGroup viewGroup3 = (ViewGroup) this.f13790c.findViewById(R.id.record_reverse_layout);
                    if (viewGroup3 == null) {
                        LayoutInflater.from(getContext()).inflate(R.layout.e7d, this.f13790c);
                        viewGroup3 = (ViewGroup) this.f13790c.findViewById(R.id.record_reverse_layout);
                        viewGroup3.setTag(R.id.bottom_type, Integer.valueOf(i27));
                    }
                    this.f13805k0 = new D(getContext(), viewGroup3, (LottieAnimationView) viewGroup3.getChildAt(0));
                    arrayList2.add(viewGroup3);
                    D d17 = this.f13805k0;
                    int i28 = e2.f8915c;
                    d17.e = i28;
                    d17.a(null, i28 != 192, i28, false, this);
                    this.f13805k0.f8914i = false;
                } else {
                    D d18 = this.f13805k0;
                    if (d18 != null) {
                        d18.e = 192;
                        d18.a(null, false, 192, false, this);
                        this.f13805k0.f8914i = false;
                    }
                }
            }
            i16 = 164;
            if (this.mCurrentMode != 164) {
                m mVar = this.f13809m0;
                if (mVar != null) {
                    if (mVar.f8931c != null) {
                        for (int i29 = 0; i29 < mVar.f8930a; i29++) {
                            arrayList2.remove(mVar.f8931c.getChildAt(i29));
                        }
                        mVar.f8931c.setVisibility(8);
                    }
                    mVar.e = null;
                    this.f13809m0 = null;
                }
            } else if (this.f13809m0 == null) {
                m mVar2 = new m(this.f13790c, isLandScape() || C3294f.f28108n, new Af.m(this, 2));
                this.f13809m0 = mVar2;
                for (int i30 = 0; i30 < mVar2.f8930a; i30++) {
                    arrayList2.add(mVar2.f8931c.getChildAt(i30));
                }
            }
            int i31 = f13782x0;
            o oVar = (o) map.get(Integer.valueOf(i31));
            int i32 = oVar != null ? oVar.f8935c : 192;
            if (oVar != null && ((ViewGroup) this.f13790c.findViewById(R.id.flat_selfie_layout)) == null) {
                LayoutInflater.from(getContext()).inflate(R.layout.e7c, this.f13790c);
                ViewGroup viewGroup4 = (ViewGroup) this.f13790c.findViewById(R.id.flat_selfie_layout);
                viewGroup4.setTag(R.id.bottom_type, Integer.valueOf(i31));
                this.f13807l0 = new D(getContext(), viewGroup4, (LottieAnimationView) viewGroup4.getChildAt(0));
                arrayList2.add(viewGroup4);
            }
            boolean z20 = (oVar == null || this.f13807l0 == null) ? false : true;
            boolean z21 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.d() && i32 == 206 && !C3290b.U()) {
                z20 = false;
            }
            if (z20) {
                D d19 = this.f13807l0;
                d19.e = i32;
                d19.a(null, i32 != 192, i32, false, this);
                this.f13807l0.f8914i = false;
            } else {
                D d20 = this.f13807l0;
                if (d20 != null) {
                    d20.e = 192;
                    d20.a(null, false, 192, false, this);
                    this.f13807l0.f8914i = false;
                }
            }
            C1056g.c(this.b, this.f13790c, isLandScape() || C3294f.f28108n, C3290b.Z() || C3290b.U());
            obj4 = obj3;
        } else {
            arrayList2 = arrayList3;
            obj4 = Tc.v.class;
            i16 = 164;
            i14 = -1;
        }
        if (!isLeftLandscapeMode() || C3294f.z()) {
            for (int i33 = 0; i33 < arrayList2.size(); i33++) {
                ((View) arrayList2.get(i33)).setRotation(getDegree());
            }
        } else {
            for (int i34 = 0; i34 < arrayList2.size(); i34++) {
                ((View) arrayList2.get(i34)).setRotation(90.0f);
            }
        }
        if (C0671c2.C(v0Var.e, false)) {
            vi(true);
        } else if (!Ai()) {
            sf(this.f13802j);
        }
        if (i10 == 203 || i10 == 184) {
            this.f13808m = false;
            i18 = ((Tc.v) Z.a.d().a(obj4)).c() ? 1 : i14;
        }
        this.f13816q = i18 == 1;
        ImageView imageView2 = this.f13791c0;
        if (imageView2 != null && imageView2.getVisibility() != 8) {
            animateViews(i18, list, this.f13791c0);
        }
        if (this.mCurrentMode == i16) {
            if (i19 != i16) {
                Bi(true);
                InterfaceC1065d0.impl().ifPresent(new C0734v0(z10, z13 ? 1 : 0));
                A0.impl().ifPresent(new C0697j0(z12 ? 1 : 0, 3));
            }
        } else if (i19 == i16) {
            Bi(true);
            boolean z22 = false;
            InterfaceC1065d0.impl().ifPresent(new C0734v0(z22, z11 ? 1 : 0));
            A0.impl().ifPresent(new C0697j0(z22, 3));
        }
        Trace.endSection();
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final Animation provideEnterAnimation(int i10) {
        if (i10 == 240) {
            return null;
        }
        AnimationSet animationSetA = M.j.a(161);
        animationSetA.setStartOffset(150L);
        return animationSetA;
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final Animation provideExitAnimation(int i10) {
        return M.j.a(162);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        HashMap<Integer, C1051b> map;
        C1051b c1051b;
        androidx.constraintlayout.core.state.a aVar;
        super.provideRotateItem(list, i10);
        if (this.b == null) {
            return;
        }
        if (!isLeftLandscapeMode()) {
            list.addAll(this.f13792d0);
        }
        C1055f c1055f = this.b;
        if (c1055f == null || (map = c1055f.f8925c) == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f13790c.getChildCount(); i11++) {
            View childAt = this.f13790c.getChildAt(i11);
            Object tag = childAt.getTag(R.id.bottom_type);
            if (tag != null && (c1051b = map.get((Integer) tag)) != null && c1051b.f8922a == 1 && (aVar = c1051b.b) != null) {
                ((F) aVar.f11015a).c(this.b.f8924a, isLandScape(), childAt);
                childAt.clearAnimation();
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(200L);
                alphaAnimation.setInterpolator(new Ui.j());
                childAt.startAnimation(alphaAnimation);
            }
        }
    }

    @Override // V3.InterfaceC1064d
    public final void q0(W3 w32, boolean z4, int i10, boolean z7) {
        if (isAdded()) {
            ActivityBase activityBase = (ActivityBase) getContext();
            if (!Z.a.f().f21572q || i10 == activityBase.hashCode()) {
                Z3 z3Vi = activityBase.Vi();
                boolean z10 = true;
                if (z3Vi != null && z3Vi.f224a != w32) {
                    z3Vi.g(w32, false, false, true);
                    Log.d(this.TAG, "inconsistent thumbnail", new Object[0]);
                }
                this.f13795f0.removeCallbacksAndMessages(null);
                this.f13821u = false;
                ProgressBar progressBar = this.f13804k;
                if (progressBar != null && progressBar.getVisibility() != 8) {
                    this.f13804k.setVisibility(8);
                }
                if (this.f13818r) {
                    return;
                }
                if (w32 == null) {
                    if (z7) {
                        Log.d(this.TAG, "updateThumbnail: remove image", new Object[0]);
                        this.f13802j.setImageDrawable(null);
                        ((FrameLayout.LayoutParams) this.f13800i.getLayoutParams()).setMargins(0, 0, 0, 0);
                        g.a.f8386a.d(InterfaceC1089p0.class).ifPresent(new C0534a2(28));
                        return;
                    }
                    return;
                }
                if (this.f13797g0) {
                    return;
                }
                w32.n();
                Log.d(this.TAG, "updateThumbnail: update image: " + w32, new Object[0]);
                this.f13802j.setImageBitmap(w32.b);
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bey);
                ((FrameLayout.LayoutParams) this.f13800i.getLayoutParams()).setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                boolean zB = ((s4.e) Z.a.g().v(s4.e.class)).b();
                if (z4 && !this.f13808m && !zB && !this.f13822w) {
                    z10 = false;
                }
                g.a.f8386a.d(InterfaceC1089p0.class).ifPresent(new P5.F(w32, z10, 1));
                if (z10) {
                    return;
                }
                this.f13800i.setAlpha(0.3f);
                this.f13800i.setScaleX(1.3f);
                this.f13800i.setScaleY(1.3f);
                ViewCompat.animate(this.f13800i).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setListener(new g()).setDuration(80L).start();
            }
        }
    }

    @Override // V3.T0
    public final void r3(int i10) {
        this.e.setSnapNumValue(i10);
    }

    @Override // V3.r
    @JacocoForceIgnore
    public final void r4() {
        B7(null);
    }

    @Override // com.android.camera.ui.j0
    public final void recordTouchDownTime() {
        InterfaceC1088p.impl().ifPresent(new P0(26));
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        S3.g gVar = (S3.g) fVar;
        gVar.a(InterfaceC1064d.class, this);
        gVar.a(r.class, this);
        gVar.a(T0.class, this);
        gVar.a(Z0.class, this);
        InterfaceC2632a.P3(this.TAG, this);
        gVar.a(InterfaceC1082m.class, this);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public final boolean ri() {
        return com.android.camera.data.data.j.C(this.mCurrentMode) && !Z.a.a().g("pref_motion_detection_animator", false);
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void setClickEnable(boolean z4) {
        super.setClickEnable(z4);
        zi(z4);
    }

    public final void sf(ImageView imageView) {
        Drawable background = imageView.getBackground();
        if (background != null) {
            background.clearColorFilter();
        }
        int bottomResOverlay = MiThemeCompat.getImpl().getOperationBottom().getBottomResOverlay(R.drawable.ic_vector_thumb_bg_cv);
        if (C3290b.Y()) {
            bottomResOverlay = R.drawable.ic_second_screen_thumb_bg_cv;
        }
        Drawable drawable = getResources().getDrawable(bottomResOverlay, null);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        imageView.setBackground(drawable);
        if (Y.a.f10219f.l()) {
            imageView.getBackground().setColorFilter(Y.a.c(Y.d.f10231c.a(R.color.vector_picker_cv, true), true));
        }
    }

    @Override // V3.InterfaceC1064d
    public final void showOrHideFirstUseBubble() {
        FrameLayout frameLayout;
        InterfaceC3182c interfaceC3182c;
        if (C3294f.t() && (frameLayout = this.d) != null && (interfaceC3182c = this.f13799h0) != null && interfaceC3182c.getSuspendShutterVisibility() == 0 && !C3290b.T() && Z.a.f().g("pref_camera_flip_suspend_shutter_use_hint_shown_key", true)) {
            q qVarF = Z.a.f();
            qVarF.f();
            qVarF.m("pref_camera_flip_suspend_shutter_use_hint_shown_key", false);
            qVarF.b();
            C3435c c3435c = new C3435c(getContext());
            this.f13793e0 = c3435c;
            c3435c.b(18);
            TextView textView = new TextView(getContext());
            textView.setSingleLine(false);
            textView.setText(R.string.fns);
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.d88);
            textView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            this.f13793e0.setContentView(textView);
            this.f13793e0.setFocusable(false);
            this.f13793e0.setTouchable(false);
            frameLayout.getLocationOnScreen(new int[2]);
            this.f13793e0.f(frameLayout, C3290b.X() ? (frameLayout.getWidth() / 2) - (dimensionPixelSize * 2) : 0, 0, true);
        }
    }

    public final void si() {
        if (this.f13801i0 == null) {
            return;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        boolean zD = C3594c.d();
        D d10 = this.f13801i0;
        int i10 = d10.e;
        boolean z7 = i10 == 206;
        if (!zD || !z7) {
            d10.a(null, true, i10, false, this);
        } else if (C3290b.U()) {
            D d11 = this.f13801i0;
            d11.a(null, true, d11.e, false, this);
        }
    }

    @Override // V3.InterfaceC1064d
    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    public final void switchThumbnailFunction(boolean z4) {
        if (z4) {
            mi(true, false, (ActivityBase) getContext());
        } else {
            Zh();
        }
    }

    @Override // V3.r
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final boolean t7() {
        if (!Cf() || !F0.g.c().f()) {
            return false;
        }
        q qVar = ((C2784a.C0314a) Z.a.h()).b;
        F0.g.c().d = qVar.z();
        qVar.W(0);
        if (qVar.B(qVar.f21573r) != 224) {
            v.j0();
        }
        G4.a.e("back_shoot", null, "click", "top_bar");
        return true;
    }

    public final void ti(View view, com.android.camera.module.J j10, boolean z4) {
        boolean z7;
        int i10 = 22;
        int i11 = 2;
        int i12 = 25;
        int i13 = 8;
        int i14 = 3;
        int i15 = 0;
        int i16 = 1;
        int iIntValue = ((Integer) view.getTag(R.id.picker_type)).intValue();
        if (iIntValue == 209) {
            V3.B.impl().ifPresent(new C0727t(i10));
        } else if (iIntValue != 3093) {
            switch (iIntValue) {
                case 193:
                    break;
                case 194:
                case 195:
                    if (Z3.a.b() || this.f13808m || ((Tc.v) Z.a.d().a(Tc.v.class)).f()) {
                        return;
                    }
                    if (z4) {
                        this.f13801i0.c(view);
                    }
                    C1439d.f().p();
                    int i17 = this.mCurrentMode;
                    int i18 = R.string.fys;
                    if (i17 == 167) {
                        Z.a.f().Y(180);
                        ((Camera) getContext()).ac(StartControl.create(180).setResetType(8).setNeedBlurAnimation(true).setViewConfigType(2));
                    } else if (i17 != 173) {
                        if (i17 == 180) {
                            Z.a.f().Y(167);
                            ((Camera) getContext()).ac(StartControl.create(167).setResetType(8).setNeedBlurAnimation(true).setViewConfigType(2));
                        } else if (i17 == 184) {
                            Z.a.f().Y(203);
                            InterfaceC1088p.impl().ifPresent(new C0745z(view, i13));
                            ((Camera) getContext()).ac(StartControl.create(203).setResetType(8).setNeedBlurAnimation(true).setViewConfigType(2));
                        } else if (i17 == 203) {
                            Z.a.f().Y(184);
                            InterfaceC1088p.impl().ifPresent(new C0655z(view, 13));
                            ((Camera) getContext()).ac(StartControl.create(184).setResetType(8).setNeedBlurAnimation(true).setViewConfigType(2));
                        } else if (i17 != 214) {
                            i18 = 0;
                        } else {
                            Z.a.f().Y(173);
                            ((Camera) getContext()).ac(StartControl.create(173).setResetType(8).setNeedBlurAnimation(true).setViewConfigType(2));
                        }
                        i18 = R.string.fy_;
                    } else {
                        v.j0();
                        Z.a.f().Y(214);
                        ((Camera) getContext()).ac(StartControl.create(214).setResetType(8).setNeedBlurAnimation(true).setViewConfigType(2));
                    }
                    int i19 = this.mCurrentMode;
                    if (i19 == 167) {
                        Z.a.a().m("pref_camera_from_pro_video_module", false);
                    } else if (i19 == 173) {
                        Z.a.a().m("pref_camera_from_super_nigtht_video_module", false);
                    } else if (i19 == 180) {
                        Z.a.a().m("pref_camera_from_pro_video_module", true);
                    } else if (i19 == 184) {
                        Z.a.f().m("pref_camera_from_mimoji_video_module", false);
                    } else if (i19 == 203) {
                        Z.a.f().m("pref_camera_from_mimoji_video_module", true);
                    } else if (i19 == 214) {
                        Z.a.a().m("pref_camera_from_super_nigtht_video_module", true);
                    }
                    D d10 = this.f13801i0;
                    if (d10 == null || d10.f8909a != view) {
                        D d11 = this.f13794f;
                        if (view == d11.f8909a) {
                            d11.b();
                        }
                    } else {
                        d10.b();
                    }
                    if (C0628t2.f402f.d && isAdded() && i18 != 0) {
                        this.e.announceForAccessibility(getString(R.string.et1, getString(i18)));
                    }
                    LogU.i(this.TAG, "onClick: v9_capture_video_switcher - switch mode " + this.mCurrentMode);
                    break;
                case 196:
                    LogU.i(this.TAG, "onClick: up down switch");
                    if (!Z3.a.b() && !this.f13821u && (!Z3.a.h() || j10.getModuleIndex() == 204 || this.f13819s)) {
                        InterfaceC1088p.impl().ifPresent(new N0(view, 12));
                        D d12 = this.f13794f;
                        boolean z10 = d12.f8910c;
                        LottieAnimationView lottieAnimationView = d12.b;
                        if (z10) {
                            d12.f8910c = false;
                            lottieAnimationView.setAnimation(R.raw.dual_video_win_switch_a_cv);
                            lottieAnimationView.playAnimation();
                        } else {
                            d12.f8910c = true;
                            lottieAnimationView.setAnimation(R.raw.dual_video_win_switch_b_cv);
                            lottieAnimationView.playAnimation();
                        }
                    }
                    break;
                case 197:
                    if (Z3.a.b()) {
                        return;
                    }
                    boolean z11 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.B0()) {
                        V3.B.impl().ifPresent(new C0622s1(21));
                    } else {
                        V3.B.impl().ifPresent(new C0680f(20));
                    }
                    break;
                case 198:
                    LogU.i(this.TAG, "onClick: v9_recording_snap");
                    if (this.f13812o && this.f13808m) {
                        com.android.camera.module.J j11 = ((ActivityBase) getContext()).Si().f18266i;
                        if (getContext() == null || !(((z7 = j11 instanceof VideoModule)) || (j11 instanceof FunModule) || (j11 instanceof MiLiveModule) || (j11 instanceof MiLiveMasterModule) || (j11 instanceof DualVideoRecordModule))) {
                            Log.w(this.TAG, "onClick: recording snap is not allowed!!!", new Object[0]);
                        } else {
                            this.f13794f.b();
                            Z.a.i().s(t0.class);
                            if (z7) {
                                ((VideoModule) j11).takeVideoSnapShoot(true);
                            } else if (j11 instanceof FunModule) {
                                ((FunModule) j11).takePreviewSnapShoot();
                            } else if (j11 instanceof MiLiveModule) {
                                ((MiLiveModule) j11).takePreviewSnapShoot();
                            } else if (j11 instanceof MiLiveMasterModule) {
                                ((MiLiveMasterModule) j11).takePreviewSnapShoot();
                            } else if (j11 instanceof DualVideoRecordModule) {
                                ((DualVideoRecordModule) j11).takeVideoSnapShot();
                            }
                        }
                    }
                    break;
                case 199:
                    LogU.i(this.TAG, "onClick: v9_recording_reverse");
                    if (this.f13788a0 == null && this.f13814p && this.f13808m) {
                        AlertDialog alertDialogB = Xb.p.b(getContext(), null, getString(R.string.fqt), getString(R.string.fqs), new E1(this, i13), null, null, getString(R.string.gm_), new W2(this, 9));
                        this.f13788a0 = alertDialogB;
                        alertDialogB.setOnDismissListener(new V1.w(this, i15));
                    }
                    break;
                case 200:
                    if (Z3.a.b()) {
                        return;
                    } else {
                        V3.B.impl().ifPresent(new C0742y(23));
                    }
                    break;
                default:
                    switch (iIntValue) {
                        case 202:
                            V3.B.impl().filter(new P(i11)).ifPresent(new C0563g1(27));
                            break;
                        case 203:
                            break;
                        case 204:
                            V3.B.impl().filter(new C0917i(i14)).ifPresent(new C0684g(i12));
                            break;
                        case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                            boolean z12 = C3593b.f29847h;
                            if (C3593b.C0436b.f29857a.x1()) {
                                boolean z13 = C1164c.f10706a;
                                String[] strArr = {"lut_portrait_style_black_white", "lut_portrait_style_high_contrast", "lut_portrait_style_high_texture"};
                                for (int i20 = 0; i20 < 3; i20++) {
                                    C1164c.b(strArr[i20]);
                                }
                            }
                            V3.B.impl().filter(new L0.K(i16)).ifPresent(new V1.v(i15));
                            break;
                        case 206:
                            if (Z3.a.b()) {
                                return;
                            }
                            V3.B.impl().ifPresent(new C0617r1(i12));
                            LogU.i(this.TAG, "onClick: v9_capture_video_switcher - enter flat selfie");
                            break;
                        case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
                            j();
                            break;
                        default:
                            Log.w(this.TAG, C0644w3.i("onCameraPickerClick: invalid picker type ", iIntValue), new Object[0]);
                            break;
                    }
                    break;
            }
            LogU.i(this.TAG, "onClick: v9_camera_picker");
            if (!Z3.a.b() && !this.f13821u && (!Z3.a.h() || j10.getModuleIndex() == 204 || j10.getModuleIndex() == 162 || this.f13819s)) {
                D0.impl().ifPresent(new C0668c(28));
                InterfaceC1086o.impl().ifPresent(new G0(i10));
                if (((Tc.v) Z.a.d().a(Tc.v.class)).c()) {
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_mimoji_click";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    S.l(iVar, "attr_feature_name", "mimoji_click_create_switch", "attr_operate_state", "create");
                }
                InterfaceC1088p.impl().ifPresent(new F2.f(i14, this, view));
            }
        } else {
            LogU.i(this.TAG, "onClick: v9_recording_snap");
            if (this.f13808m && getContext() != null) {
                if (Z3.a.i()) {
                    com.android.camera.module.J j12 = ((ActivityBase) getContext()).Si().f18266i;
                    if (j12 instanceof MiLiveMasterModule) {
                        ((MiLiveMasterModule) j12).stopVideoRecording(true, true);
                    }
                } else {
                    Log.w(this.TAG, "skip recording stopped: ", new Object[0]);
                }
            }
        }
        X.k(iIntValue, "onCameraPickerClick: ", this.TAG);
    }

    @Override // V3.InterfaceC1082m
    public final void u8() {
        D d10 = this.f13801i0;
        if (d10 != null && d10.d == 205) {
            wi();
            return;
        }
        D d11 = this.f13794f;
        if (d11 == null || d11.d != 205) {
            return;
        }
        m1();
    }

    public final void ui() {
        LogU.i(this.TAG, "onClick: v9_thumbnail_layout");
        if (this.f13821u) {
            Log.w(this.TAG, "onClick: ignore thumbnail click event as loading thumbnail", new Object[0]);
            return;
        }
        if (this.mCurrentMode == 163 && !this.f13806l) {
            Log.w(this.TAG, "onClick: ignore thumbnail click event as recording", new Object[0]);
            return;
        }
        D0.impl().ifPresent(new Qc.c(2));
        Optional<InterfaceC1088p> optionalImpl = InterfaceC1088p.impl();
        if (Ai()) {
            LogU.i(this.TAG, "onClick: v9_thumbnail_layout, onReviewCancelClicked");
            Y.a aVar = Y.a.f10219f;
            int i10 = this.mCurrentMode;
            aVar.getClass();
            Y.a.n(i10, false, false, false, false);
            optionalImpl.ifPresent(new A.C(28));
        } else {
            LogU.i(this.TAG, "onClick: v9_thumbnail_layout, onThumbnailClicked");
            Af();
            optionalImpl.ifPresent(new B(29));
        }
        L3.l.g().c("shot_thumbnail_gap");
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        this.f13795f0.removeCallbacksAndMessages(null);
        S3.g gVar = (S3.g) fVar;
        gVar.b(InterfaceC1064d.class, this);
        gVar.b(r.class, this);
        gVar.b(T0.class, this);
        gVar.b(Z0.class, this);
        InterfaceC2632a.cg(this.TAG, this);
        gVar.b(InterfaceC1082m.class, this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v8, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        Object[] objArr = 0;
        Gi(false);
        if (this.f13799h0 != null && !((Boolean) InterfaceC1069f0.impl().map(new C0630u(objArr == true ? 1 : 0)).orElse(Boolean.FALSE)).booleanValue()) {
            InterfaceC3182c interfaceC3182c = this.f13799h0;
            int i10 = this.mCurrentMode;
            ((V9SuspendShutterButton) interfaceC3182c).c(i10, com.android.camera.data.data.o.i0(i10));
        }
        C1055f c1055f = this.b;
        if (c1055f != null) {
            C1056g.c(c1055f, this.f13790c, isLandScape() || C3294f.f28108n, C3290b.Z() || C3290b.U());
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.d()) {
            D d10 = this.f13801i0;
            if (d10 != null && d10.e == 206) {
                d10.a(null, false, 192, false, this);
            }
            D d11 = this.f13807l0;
            if (d11 == null || d11.e != 206) {
                return;
            }
            d11.a(null, false, 192, false, this);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        C1055f c1055f;
        super.updateView4Pad(view, bundle);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!C3594c.d() || this.f13808m || (c1055f = this.b) == null) {
            return;
        }
        HashMap<Integer, C1051b> map = c1055f.f8925c;
        n nVar = (n) map.get(Integer.valueOf(f13779u0));
        D d10 = this.f13801i0;
        if (d10 != null && nVar != null && nVar.f8933c == 206) {
            d10.e = 206;
            d10.a(null, false, 206, false, this);
            this.f13801i0.f8914i = nVar.e;
        }
        o oVar = (o) map.get(Integer.valueOf(f13782x0));
        D d11 = this.f13807l0;
        if (d11 == null || oVar == null || oVar.f8935c != 206) {
            return;
        }
        d11.e = 206;
        d11.a(null, false, 206, false, this);
        this.f13807l0.f8914i = false;
    }

    @Override // V3.InterfaceC1064d
    public final void ve(InterfaceC3182c interfaceC3182c, boolean z4) {
        this.f13799h0 = interfaceC3182c;
        if (interfaceC3182c != null) {
            V9SuspendShutterButton v9SuspendShutterButton = (V9SuspendShutterButton) interfaceC3182c;
            if (C3290b.Z()) {
                ViewGroup.LayoutParams layoutParams = v9SuspendShutterButton.getLayoutParams();
                int iCi = (int) (Ci() * getResources().getDimension(R.dimen.bex));
                layoutParams.width = iCi;
                layoutParams.height = iCi;
                View parentView = this.f13799h0.getParentView();
                ViewGroup.LayoutParams layoutParams2 = parentView.getLayoutParams();
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
                parentView.setLayoutParams(layoutParams2);
            }
            ((V9SuspendShutterButton) this.f13799h0).f17045c0 = Ci();
            this.f13799h0.setSuspendShutterSnapListener(this);
            this.f13799h0.setSnapAnimateListener(this.e);
            this.f13799h0.setParameters(((u0) Z.a.i().v(u0.class)).b.clone());
            ((V9SuspendShutterButton) this.f13799h0).c(this.mCurrentMode, z4);
            l5.G suspendShutterAnimateDrawable = v9SuspendShutterButton.getSuspendShutterAnimateDrawable();
            if (suspendShutterAnimateDrawable != null && suspendShutterAnimateDrawable.f23650j0) {
                boolean zD0 = com.android.camera.data.data.o.d0(this.mCurrentMode);
                r5.c.p(suspendShutterAnimateDrawable, zD0, zD0);
            }
            if (com.android.camera.data.data.h.B0() && !((Boolean) D0.impl().map(new V(5)).orElse(Boolean.TRUE)).booleanValue()) {
                O.b.d(v9SuspendShutterButton);
                Log.w(this.TAG, "more mode popup is not in shrink state!", new Object[0]);
            }
            if (isEnableClick()) {
                showOrHideFirstUseBubble();
            }
        }
    }

    public final void vi(boolean z4) {
        if (this.f13791c0 != null) {
            this.f13791c0.getDrawable().setTint(Y.d.f10231c.a(R.color.vector_picker, Y.a.f10219f.l()));
            C1504h.f(z4, this.f13791c0, this.f13802j, this.f13796g);
            this.f13791c0.setBackground(null);
        }
        if (Ai()) {
            int i10 = this.f13794f.d;
            if (i10 == 193 || i10 == 192) {
                this.f13802j.setBackground(null);
            }
        } else {
            sf(this.f13802j);
        }
        D d10 = this.f13794f;
        if (d10.f8913h) {
            C1504h.f(z4, d10.f8909a);
        }
        D d11 = this.f13801i0;
        if (d11 != null && d11.f8913h) {
            C1504h.f(z4, d11.f8909a);
        }
        D d12 = this.f13794f;
        if (d12.d == 202) {
            d12.f(((Boolean) g.a.f8386a.d(Q0.class).map(new C0635v(9)).orElse(Boolean.FALSE)).booleanValue());
        }
    }

    public final void wi() {
        C1055f c1055f;
        C1055f c1055f2;
        if (this.f13801i0 != null && (c1055f2 = this.b) != null) {
            n nVar = (n) c1055f2.f8925c.get(Integer.valueOf(f13779u0));
            D d10 = this.f13801i0;
            d10.a(null, false, nVar == null ? 192 : d10.d, true, this);
        }
        D d11 = this.f13803j0;
        if (d11 != null) {
            d11.a(null, false, d11.e, true, this);
        }
        D d12 = this.f13805k0;
        if (d12 != null) {
            d12.a(null, false, d12.e, true, this);
            if (this.mCurrentMode == 190) {
                D d13 = this.f13805k0;
                if (d13.e == 199) {
                    d13.b.setImageResource(R.drawable.live_record_reverse_icon);
                }
            }
        }
        if (this.f13807l0 == null || (c1055f = this.b) == null) {
            return;
        }
        o oVar = (o) c1055f.f8925c.get(Integer.valueOf(f13782x0));
        D d14 = this.f13807l0;
        d14.a(null, false, oVar == null ? 192 : d14.d, true, this);
    }

    public final void xi(boolean z4) {
        LottieAnimationView lottieAnimationView = this.f13796g;
        if (lottieAnimationView != null) {
            lottieAnimationView.setScale(0.43f);
            this.f13796g.setAnimation(MiThemeCompat.getImpl().getOperationBottom().getBottomResOverlay(Y.a.f10219f.l() ? z4 ? R.raw.switch_pause_play_cv_light : R.raw.switch_play_pause_cv_light : z4 ? R.raw.switch_pause_play_cv : R.raw.switch_play_pause_cv));
            this.f13796g.setProgress(1.0f);
        }
    }

    @Override // V3.InterfaceC1064d
    @JacocoForceIgnore
    public final void ye() {
        dc(true);
        this.f13795f0.post(new RunnableC0609p2(1));
    }

    @JacocoForceIgnore
    public final boolean yh(boolean z4) {
        if (!isEnableClick() && !Di()) {
            Log.w(this.TAG, "onSnapClick: disabled", new Object[0]);
            return true;
        }
        if (((Boolean) g.a.f8386a.d(InterfaceC1091q0.class).map(new C0627t1(8)).orElse(Boolean.FALSE)).booleanValue()) {
            Log.d(this.TAG, "onClick: is swiping screen.", new Object[0]);
            return true;
        }
        if (getContext() == null) {
            Log.w(this.TAG, "onSnapClick: no context", new Object[0]);
            return true;
        }
        Optional<InterfaceC1088p> optionalImpl = InterfaceC1088p.impl();
        if (!optionalImpl.isPresent()) {
            Log.w(this.TAG, "onSnapClick: no camera action", new Object[0]);
            return true;
        }
        if (!optionalImpl.get().checkSnapClickValid()) {
            Log.w(this.TAG, "onSnapClick: snap click invalid", new Object[0]);
            return true;
        }
        com.android.camera.module.J j10 = ((Camera) getContext()).Si().f18266i;
        if (!z4) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.a6() && Z3.a.c()) {
                Log.d(this.TAG, "pass through ACTION_UP when down capture", new Object[0]);
            }
        } else if (j10 != null && j10.getUserEventMgr().isIgnoreTouchEvent()) {
            Log.w(this.TAG, "onSnapClick: ignore onSnapClick event, because module isn't ready", new Object[0]);
            return true;
        }
        return false;
    }

    @JacocoForceIgnore
    public final void yi(boolean z4) {
        int i10 = 0;
        if (this.f13784W != null) {
            if (z4 && Yb.e.b(this.f13813o0)) {
                return;
            }
            if (z4 || !Yb.e.b(this.f13815p0)) {
                C2882b c2882bEg = Eg();
                InterfaceC3182c interfaceC3182c = this.f13799h0;
                ProgressBar progressBar = (interfaceC3182c == null || !((V9SuspendShutterButton) interfaceC3182c).f17055n) ? this.f13784W : ((Camera) getContext()).f12110e1;
                Yb.d dVar = Yb.d.f10301a;
                if (!z4) {
                    C1113c.a(new Animator[]{this.f13813o0}, dVar);
                    w wVar = c2882bEg.d;
                    int i11 = wVar.f22350i;
                    if (i11 != 0 || wVar.f23798c0 != 0) {
                        wVar.i(i11);
                        c2882bEg.d.h();
                        c2882bEg.invalidateSelf();
                        progressBar.setVisibility(8);
                        return;
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    this.f13815p0 = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.setDuration(300L);
                    this.f13815p0.setInterpolator(new Ui.e());
                    this.f13815p0.addUpdateListener(new s(progressBar, 0));
                    this.f13815p0.addListener(new l(c2882bEg, progressBar));
                    this.f13815p0.start();
                    return;
                }
                C1113c.a(new Animator[]{this.f13815p0}, dVar);
                progressBar.setAlpha(0.0f);
                Drawable drawable = Y.a.f10219f.l() ? getResources().getDrawable(R.drawable.post_process_progress_light, null) : getResources().getDrawable(R.drawable.post_process_progress_white, null);
                this.f13785Y.setVisibility(4);
                if (progressBar.getIndeterminateDrawable() != null) {
                    drawable.setBounds(progressBar.getIndeterminateDrawable().getBounds());
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) progressBar.getLayoutParams();
                w wVar2 = c2882bEg.d;
                int i12 = (int) (wVar2.f22337A * wVar2.f22354m * 2.0f);
                marginLayoutParams.width = i12;
                marginLayoutParams.height = i12;
                progressBar.setIndeterminateDrawable(drawable);
                progressBar.setVisibility(0);
                w wVar3 = c2882bEg.d;
                if (wVar3.f22351j == -1) {
                    wVar3.i(102);
                    c2882bEg.d.h();
                    c2882bEg.invalidateSelf();
                }
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.f13813o0 = valueAnimatorOfFloat2;
                valueAnimatorOfFloat2.setDuration(300L);
                this.f13813o0.setStartDelay(160L);
                this.f13813o0.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f));
                this.f13813o0.addUpdateListener(new V1.q(progressBar, i10));
                this.f13813o0.start();
            }
        }
    }

    @Override // V3.InterfaceC1064d
    public final boolean zg() {
        return this.f13822w;
    }

    @JacocoIgnore(ignore = false, key = "supportSuspendShutter", type = 0)
    public final void zh(Rect rect) {
        InterfaceC3182c interfaceC3182c = this.f13799h0;
        if (interfaceC3182c != null) {
            V9SuspendShutterButton v9SuspendShutterButton = (V9SuspendShutterButton) interfaceC3182c;
            v9SuspendShutterButton.getClass();
            v9SuspendShutterButton.f17049h = rect.centerX();
            int iCenterY = rect.centerY();
            v9SuspendShutterButton.f17050i = iCenterY;
            C3180a c3180a = v9SuspendShutterButton.f17042a0;
            int i10 = v9SuspendShutterButton.f17049h;
            Point point = c3180a.d;
            point.x = i10;
            point.y = iCenterY;
        }
    }

    public final void zi(boolean z4) {
        CameraSnapView cameraSnapView = this.e;
        if (cameraSnapView != null) {
            if (this.f13819s) {
                cameraSnapView.setSnapClickEnable(false);
            } else {
                cameraSnapView.setSnapClickEnable(z4);
            }
        }
    }
}
