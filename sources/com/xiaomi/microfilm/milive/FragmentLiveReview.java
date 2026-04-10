package com.xiaomi.microfilm.milive;

import A.A2;
import A.C0564g2;
import A.O;
import A.RunnableC0648x2;
import A.W;
import A.W2;
import A3.C0671c2;
import A3.F;
import A3.K0;
import Bg.l;
import Fc.e;
import Fc.f;
import Fc.g;
import Fc.h;
import Gc.d;
import M.i;
import Ui.n;
import V1.A;
import V1.C1055f;
import V1.C1056g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1088p;
import V3.Y;
import Xb.C1111a;
import Xb.p;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.s;
import com.android.camera.data.data.v;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.C1504h;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.CameraSnapView;
import com.google.android.exoplayer2.C;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.milive.FragmentLiveReview;
import com.xiaomi.microfilm.milive.b;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import d0.C2190c;
import d0.k;
import f0.v0;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import j3.C2791b;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import l4.E;
import miuix.appcompat.app.AlertDialog;
import o3.o;
import o3.x;
import p4.C3134a;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentLiveReview extends BaseFragment implements d, Y, View.OnClickListener {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public View f18765V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public AlertDialog f18766W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f18767Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public ContentValues f18768Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Uri f18770a0;
    public b.a b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public String f18771b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18772c;
    public int d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f18774d0;
    public ArrayList e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Disposable f18775e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f18776f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ObservableEmitter<Integer> f18777f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f18778g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f18779g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f18780h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Disposable f18781h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ViewGroup f18782i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ObservableEmitter<Integer> f18783i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FrameLayout f18784j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f18785j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FrameLayout f18786k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Disposable f18787k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public FrameLayout f18788l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public ObservableEmitter<Integer> f18789l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CameraSnapView f18790m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public TextureView f18791m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ImageView f18792n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public ImageView f18793n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public LottieAnimationView f18794o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public Bitmap f18795o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ImageView f18796p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public C3134a f18797p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ImageView f18798q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f18799q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ProgressBar f18800r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ImageView f18802s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ProgressBar f18804t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ProgressBar f18806u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public TextView f18808w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TextView f18809x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ViewGroup f18810y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f18769a = new a();

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f18773c0 = 0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final A2 f18801r0 = new A2(this, 1);

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final f f18803s0 = new f();

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final g f18805t0 = new g(this, 0);

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final b f18807u0 = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentLiveReview.this.f18778g.setVisibility(0);
        }
    }

    public class b implements b.InterfaceC0272b {
        public b() {
        }

        public final void a(int i10) {
            FragmentLiveReview fragmentLiveReview = FragmentLiveReview.this;
            if (fragmentLiveReview.f18779g0 != i10) {
                fragmentLiveReview.f18779g0 = i10;
            }
            ObservableEmitter<Integer> observableEmitter = fragmentLiveReview.f18783i0;
            if (observableEmitter != null) {
                observableEmitter.onNext(Integer.valueOf(i10));
            }
        }

        @Override // com.xiaomi.microfilm.milive.b.InterfaceC0272b
        public final void a1(int i10) {
            FragmentLiveReview fragmentLiveReview = FragmentLiveReview.this;
            if (fragmentLiveReview.f18785j0 != i10) {
                fragmentLiveReview.f18785j0 = i10;
            }
            ObservableEmitter<Integer> observableEmitter = fragmentLiveReview.f18789l0;
            if (observableEmitter != null) {
                observableEmitter.onNext(Integer.valueOf(i10));
            }
        }
    }

    public static void Ac(FragmentLiveReview fragmentLiveReview, Integer num) {
        Disposable disposable = fragmentLiveReview.f18787k0;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue == -1) {
            fragmentLiveReview.yh(4);
            return;
        }
        if (iIntValue == 2) {
            int i10 = fragmentLiveReview.f18773c0;
            if (i10 == 6) {
                fragmentLiveReview.yh(7);
                return;
            } else {
                if (i10 == 8) {
                    fragmentLiveReview.yh(9);
                    return;
                }
                return;
            }
        }
        if (iIntValue != 3) {
            return;
        }
        fragmentLiveReview.f18771b0 = fragmentLiveReview.f18768Z.getAsString("_data");
        int i11 = fragmentLiveReview.f18773c0;
        if (i11 == 9) {
            fragmentLiveReview.Zh();
            fragmentLiveReview.Eg(true);
        } else if (i11 == 7) {
            fragmentLiveReview.Zh();
        } else {
            Log.d(fragmentLiveReview.TAG, "onComposed error, state : ".concat(sf(i11)), new Object[0]);
            fragmentLiveReview.yh(4);
        }
    }

    public static void Gd(FragmentLiveReview fragmentLiveReview) {
        int i10 = 0;
        Log.d(fragmentLiveReview.TAG, "initPlayer", new Object[0]);
        if (fragmentLiveReview.b != null) {
            return;
        }
        fragmentLiveReview.f18771b0 = null;
        Observable observableCreate = Observable.create(new C0564g2(fragmentLiveReview, 1));
        Scheduler scheduler = CameraSchedulers.sMainThreadScheduler;
        fragmentLiveReview.f18775e0 = observableCreate.observeOn(scheduler).subscribe(fragmentLiveReview.f18801r0);
        fragmentLiveReview.f18781h0 = Observable.create(new Fc.a(fragmentLiveReview, i10)).observeOn(scheduler).subscribe(fragmentLiveReview.f18803s0);
        fragmentLiveReview.f18787k0 = Observable.create(new Fc.b(fragmentLiveReview, i10)).observeOn(scheduler).subscribe(fragmentLiveReview.f18805t0);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.D0()) {
            fragmentLiveReview.b = new Hc.d(fragmentLiveReview.requireActivity().getApplicationContext());
        } else {
            fragmentLiveReview.b = new c(fragmentLiveReview.requireActivity());
        }
        fragmentLiveReview.b.i(fragmentLiveReview.f18807u0);
        fragmentLiveReview.f18779g0 = 0;
    }

    public static void Zc(FragmentLiveReview fragmentLiveReview, Integer num) {
        Disposable disposable = fragmentLiveReview.f18775e0;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        Log.d(fragmentLiveReview.TAG, W.e("UI state consumer get state : ", num), new Object[0]);
        int iIntValue = num.intValue();
        if (iIntValue == 1 || iIntValue == 2) {
            fragmentLiveReview.f18798q.setVisibility(0);
            fragmentLiveReview.f18790m.setVisibility(8);
            Log.d(fragmentLiveReview.TAG, "STATE_PENDING_PLAY, mPreviewCombine.getVisibility: " + fragmentLiveReview.f18794o.getVisibility(), new Object[0]);
            if (fragmentLiveReview.f18794o.getVisibility() != 0) {
                fragmentLiveReview.f18794o.setScale(0.38f);
                C1504h.b(fragmentLiveReview.f18790m, fragmentLiveReview.f18794o);
                fragmentLiveReview.f18794o.setImageResource(R.drawable.ic_vv_save_transparent);
                C1504h.a(fragmentLiveReview.f18794o);
                fragmentLiveReview.f18794o.setVisibility(0);
                Log.d(fragmentLiveReview.TAG, "STATE_PENDING_PLAY, mPreviewCombine.setVisibility: " + fragmentLiveReview.f18794o.getVisibility(), new Object[0]);
            }
            fragmentLiveReview.f18796p.setVisibility(0);
            ArrayList arrayList = fragmentLiveReview.e;
            if (arrayList != null && !arrayList.isEmpty()) {
                long jA = com.xiaomi.microfilm.milive.b.a(arrayList);
                Log.d(fragmentLiveReview.TAG, A.c(jA, "showTime = "), new Object[0]);
                fragmentLiveReview.f18808w.setText(Ti.b.e(MathUtils.clamp(jA, 1000L, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS)));
                fragmentLiveReview.f18808w.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, true));
                fragmentLiveReview.f18808w.setVisibility(0);
            }
            fragmentLiveReview.f18792n.setVisibility(8);
            fragmentLiveReview.f18802s.clearAnimation();
            fragmentLiveReview.f18802s.setVisibility(8);
            fragmentLiveReview.f18804t.setVisibility(8);
            fragmentLiveReview.f18806u.setVisibility(8);
            fragmentLiveReview.f18810y.setVisibility(4);
            fragmentLiveReview.f18800r.setVisibility(0);
            return;
        }
        if (iIntValue == 3) {
            fragmentLiveReview.f18793n0.setVisibility(8);
            fragmentLiveReview.f18792n.setVisibility(8);
            fragmentLiveReview.f18800r.setVisibility(8);
            return;
        }
        if (iIntValue == 4) {
            fragmentLiveReview.f18792n.setVisibility(0);
            fragmentLiveReview.f18800r.setVisibility(8);
            fragmentLiveReview.f18778g.setVisibility(8);
            fragmentLiveReview.f18778g.removeCallbacks(fragmentLiveReview.f18769a);
            fragmentLiveReview.f18790m.setVisibility(8);
            fragmentLiveReview.f18794o.setVisibility(0);
            fragmentLiveReview.f18802s.clearAnimation();
            fragmentLiveReview.f18802s.setVisibility(8);
            fragmentLiveReview.f18798q.setVisibility(0);
            fragmentLiveReview.f18804t.setVisibility(8);
            return;
        }
        if (iIntValue == 7) {
            fragmentLiveReview.f18792n.setVisibility(0);
            fragmentLiveReview.f18800r.setVisibility(8);
            fragmentLiveReview.f18798q.setVisibility(8);
            fragmentLiveReview.f18804t.setVisibility(0);
            return;
        }
        if (iIntValue != 9) {
            return;
        }
        fragmentLiveReview.f18792n.setVisibility(8);
        fragmentLiveReview.f18800r.setVisibility(8);
        fragmentLiveReview.f18790m.setVisibility(8);
        fragmentLiveReview.f18794o.setVisibility(8);
        Log.d(fragmentLiveReview.TAG, "STATE_SAVE, mPreviewCombine.setVisibility: " + fragmentLiveReview.f18794o.getVisibility(), new Object[0]);
        Drawable drawableC = C1504h.c(fragmentLiveReview.f18790m, fragmentLiveReview.f18802s);
        if (drawableC != null) {
            fragmentLiveReview.f18802s.setImageDrawable(drawableC);
        }
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(fragmentLiveReview.getResources().getInteger(R.integer.e56));
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setRepeatMode(1);
        rotateAnimation.setRepeatCount(-1);
        fragmentLiveReview.f18802s.setAnimation(rotateAnimation);
        fragmentLiveReview.f18802s.setVisibility(0);
    }

    public static void mf(ImageView imageView, ImageView imageView2, ImageView imageView3, Context context) {
        boolean zH = Y.a.f10219f.h();
        int iA = Y.d.f10231c.a(R.color.vector_picker_cv, zH);
        if (!zH) {
            imageView.clearColorFilter();
            imageView2.clearColorFilter();
            imageView3.clearColorFilter();
        }
        imageView.setImageDrawable(context.getDrawable(R.drawable.ic_vector_share_cv));
        imageView2.setImageDrawable(context.getDrawable(R.drawable.ic_vector_close_cv));
        imageView3.setImageDrawable(C1504h.d(R.drawable.ic_vector_play_cv, context, R.drawable.ic_vector_play_cv_bg));
        if (zH) {
            imageView2.setColorFilter(iA);
            imageView.setColorFilter(iA);
            imageView3.setColorFilter(iA);
        }
    }

    @JacocoForceIgnore
    public static String sf(int i10) {
        switch (i10) {
            case 0:
                return "STATE_IDLE";
            case 1:
                return "STATE_WAIT_SURFACE_CREATE";
            case 2:
                return "STATE_PENDING_PLAY";
            case 3:
                return "STATE_PLAYING";
            case 4:
                return "STATE_PAUSED";
            case 5:
                return "STATE_PENDING_RESUME";
            case 6:
                return "STATE_PENDING_SHARE";
            case 7:
                return "STATE_SHARE";
            case 8:
                return "STATE_PENDING_SAVE";
            case 9:
                return "STATE_SAVE";
            case 10:
                return "STATE_PAUSE_AFTER_PLAY";
            default:
                return "STATE_UNKNOWN";
        }
    }

    public static /* synthetic */ void wc(FragmentLiveReview fragmentLiveReview) {
        LogU.i(fragmentLiveReview.TAG, "showExitConfirm onClick positive");
        b.a aVar = fragmentLiveReview.b;
        if (aVar != null) {
            aVar.c();
        }
        AlertDialog alertDialog = fragmentLiveReview.f18766W;
        if (alertDialog != null && alertDialog.isShowing()) {
            fragmentLiveReview.f18766W.dismiss();
            fragmentLiveReview.f18766W = null;
        }
        T4.a.b("mi_live_click_cancel");
        fragmentLiveReview.Eg(false);
    }

    @JacocoForceIgnore
    public final boolean Af() {
        if (this.f18810y.getVisibility() != 0) {
            return false;
        }
        O.f fVar = new O.f(this.f18810y);
        fVar.f5926h = 80;
        fVar.d = new n();
        fVar.f5916c = 200;
        Completable.create(fVar).subscribe();
        return true;
    }

    public final void Cf() {
        this.f18791m0 = new TextureView(getContext());
        ImageView imageView = new ImageView(getContext());
        this.f18793n0 = imageView;
        imageView.setBackground(null);
        this.f18793n0.setVisibility(8);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        Rect rectF = v.f();
        layoutParams.topMargin = rectF.top;
        layoutParams.setMarginStart(rectF.left);
        layoutParams.width = rectF.width();
        layoutParams.height = rectF.height();
        this.f18786k.removeAllViews();
        this.f18786k.setBackground(null);
        this.f18786k.removeAllViews();
        this.f18786k.addView(this.f18791m0, layoutParams);
        this.f18786k.addView(this.f18793n0, layoutParams);
        this.f18788l.setLayoutParams(layoutParams);
        this.f18791m0.setSurfaceTextureListener(new com.xiaomi.microfilm.milive.a(this));
    }

    public final void Eg(boolean z4) {
        Log.d(this.TAG, O.b("quitLiveRecordPreview ", z4), new Object[0]);
        InterfaceC1088p.impl().ifPresent(new K0(this, z4));
    }

    public final void Fh(boolean z4) {
        int i10 = this.f18773c0;
        if ((i10 != 3 && i10 != 4) || this.f18785j0 != 1) {
            Log.d(this.TAG, "skip save, caz ui state is " + sf(this.f18773c0) + ", caz composer state is " + this.f18785j0, new Object[0]);
            return;
        }
        this.f18778g.postDelayed(this.f18769a, X.d.f9967a);
        if (z4) {
            yh(6);
        } else {
            yh(8);
        }
        Log.d(this.TAG, "startSave", new Object[0]);
        ContentValues contentValues = this.f18768Z;
        if (contentValues == null || this.f18771b0 != null) {
            Log.d(this.TAG, "save path is NULL, will not save", new Object[0]);
            return;
        }
        String asString = contentValues.getAsString("_data");
        b.a aVar = this.b;
        if (aVar != null) {
            aVar.c();
            if (!l4.C.B(asString)) {
                this.b.b(asString);
            } else if (this.f18797p0 != null) {
                Completable.fromAction(new Action() { // from class: Fc.c
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        this.f2848a.f18797p0.h();
                    }
                }).subscribeOn(Schedulers.io()).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Action() { // from class: Fc.d
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        FragmentLiveReview fragmentLiveReview = this.f2849a;
                        b.a aVar2 = fragmentLiveReview.b;
                        if (aVar2 != null) {
                            aVar2.h(fragmentLiveReview.f18797p0);
                        }
                    }
                });
            }
        }
    }

    @Override // Gc.d
    public final List<k> Wc() {
        return this.e;
    }

    public final void Yf(boolean z4) {
        b.a aVar = this.b;
        if (aVar != null) {
            aVar.k();
        }
        int i10 = this.f18773c0;
        if (i10 == 3 || i10 == 2) {
            yh(4);
            b.a aVar2 = this.b;
            if (aVar2 != null) {
                if (z4) {
                    aVar2.c();
                    return;
                } else {
                    aVar2.a();
                    return;
                }
            }
            return;
        }
        if (i10 == 8 || i10 == 9 || i10 == 6 || i10 == 7) {
            yh(4);
            return;
        }
        if (i10 != 10) {
            Log.d(this.TAG, "skip pause play, caz state is ".concat(sf(i10)), new Object[0]);
            return;
        }
        yh(4);
        b.a aVar3 = this.b;
        if (aVar3 != null) {
            aVar3.a();
        }
    }

    public final void Zh() {
        if (this.f18767Y || this.f18771b0 == null) {
            return;
        }
        this.f18767Y = true;
        this.f18768Z.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        this.f18797p0.j(System.currentTimeMillis());
        if (!(getActivity() instanceof Camera)) {
            Log.e(this.TAG, "can't add to db.", new Object[0]);
            return;
        }
        Location locationC = q3.b.j().f27599a.c();
        if (locationC == null) {
            locationC = q3.b.j().f27599a.e();
        }
        int iB = r9.d.b();
        E.a aVar = new E.a();
        C3134a c3134a = this.f18797p0;
        aVar.f23509a = c3134a.f27439a;
        aVar.f23474r = null;
        aVar.f23476t = c3134a.d;
        aVar.f23477u = true;
        aVar.f23478v = false;
        aVar.f23517l = locationC;
        aVar.f23479w = iB;
        aVar.f23475s = null;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C2791b.a("com.xiaomi.mi_live", null, C2791b.b(Integer.parseInt(((d0.g) Z.a.g().v(d0.g.class)).h(this.mCurrentMode)))));
        aVar.f23480x = arrayList;
        ((Camera) getActivity()).f12112g1.e(aVar.a(), false);
    }

    public final void ah() {
        Log.d(this.TAG, "release", new Object[0]);
        Disposable disposable = this.f18775e0;
        if (disposable != null) {
            disposable.dispose();
            this.f18775e0 = null;
        }
        Disposable disposable2 = this.f18781h0;
        if (disposable2 != null) {
            disposable2.dispose();
            this.f18781h0 = null;
        }
        Disposable disposable3 = this.f18787k0;
        if (disposable3 != null) {
            disposable3.dispose();
            this.f18787k0 = null;
        }
        l.u(CameraSchedulers.sMainThreadScheduler, new F(this, 4));
    }

    @Override // Gc.d
    public final void g(Uri uri, String str) {
        this.f18770a0 = uri;
        if (this.f18773c0 == 7) {
            C1111a.d(getContext(), this.f18770a0, true);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 1048561;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ebc;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentLiveReview";
    }

    @Override // Gc.d
    public final void gh(ContentValues contentValues, List<k> list, String str) {
        this.f18767Y = false;
        this.f18770a0 = null;
        this.f18768Z = contentValues;
        this.e = new ArrayList(list);
        this.f18776f = str;
        String[] strArrSplit = contentValues.getAsString("resolution").split("x");
        this.f18772c = Integer.valueOf(strArrSplit[0]).intValue();
        int iIntValue = Integer.valueOf(strArrSplit[1]).intValue();
        this.d = iIntValue;
        b.a aVar = this.b;
        if (aVar != null) {
            aVar.g(this.f18772c, iIntValue, this.f18791m0.getWidth(), this.f18791m0.getHeight(), this.e, this.f18776f, getDegree(), this.f18791m0.getSurfaceTexture());
            l.u(CameraSchedulers.sMainThreadScheduler, new h(0, this, this.f18791m0.getSurfaceTexture()));
        } else {
            yh(1);
        }
        C3134a c3134a = new C3134a(Global.getApplication());
        this.f18797p0 = c3134a;
        c3134a.a();
        this.f18797p0.d = this.f18768Z;
    }

    @Override // Gc.d
    public final void hide() {
        this.f18786k.removeAllViews();
        this.f18780h.setVisibility(8);
        this.f18802s.clearAnimation();
        this.f18802s.setVisibility(8);
        this.f18808w.setVisibility(8);
    }

    @Override // Gc.d
    public final ContentValues i() {
        return this.f18768Z;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void initView(@NonNull View view) {
        super.initView(view);
        Log.d(this.TAG, "initView", new Object[0]);
        this.f18780h = view;
        this.f18778g = view.findViewById(R.id.live_preview_recording_center);
        this.f18809x = (TextView) view.findViewById(R.id.live_preview_newTip_text);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.live_preview_layout);
        this.f18786k = frameLayout;
        frameLayout.setContentDescription(getContext().getString(R.string.esi));
        this.f18782i = (ViewGroup) view.findViewById(R.id.live_preview_top);
        this.f18788l = (FrameLayout) view.findViewById(R.id.vv_process_video_cover);
        ImageView imageView = (ImageView) view.findViewById(R.id.live_preview_play);
        this.f18792n = imageView;
        imageView.setVisibility(8);
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.live_concat_progress);
        this.f18800r = progressBar;
        progressBar.setVisibility(0);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.live_save_progress);
        this.f18802s = imageView2;
        imageView2.setVisibility(8);
        ProgressBar progressBar2 = (ProgressBar) view.findViewById(R.id.live_share_progress);
        this.f18804t = progressBar2;
        progressBar2.setVisibility(8);
        ProgressBar progressBar3 = (ProgressBar) view.findViewById(R.id.live_back_progress);
        this.f18806u = progressBar3;
        progressBar3.setVisibility(8);
        this.f18808w = (TextView) view.findViewById(R.id.live_preview_recording_time_view);
        CameraSnapView cameraSnapView = (CameraSnapView) view.findViewById(R.id.live_preview_save_circle);
        this.f18790m = cameraSnapView;
        v0 v0VarB = v0.b(this.mCurrentMode);
        v0VarB.e = C0671c2.l(this.mCurrentMode, -1);
        v0VarB.d = C0671c2.o(this.mCurrentMode);
        C0671c2.q(this.mCurrentMode);
        cameraSnapView.setParameters(v0VarB);
        this.f18790m.b();
        this.f18790m.setSnapClickEnable(false);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(R.id.live_preview_save);
        this.f18794o = lottieAnimationView;
        lottieAnimationView.setScale(0.38f);
        C1504h.b(this.f18790m, this.f18794o);
        this.f18794o.setImageResource(R.drawable.ic_vv_save_transparent);
        C1504h.a(this.f18794o);
        this.f18790m.setVisibility(8);
        this.f18794o.setVisibility(0);
        this.f18796p = (ImageView) view.findViewById(R.id.live_preview_back);
        this.f18798q = (ImageView) view.findViewById(R.id.live_preview_share);
        ImageView imageView3 = (ImageView) view.findViewById(R.id.live_preview_play);
        this.f18792n = imageView3;
        imageView3.setVisibility(8);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.live_share_layout);
        this.f18810y = viewGroup;
        ((RecyclerView) viewGroup.findViewById(R.id.live_share_list)).setFocusable(false);
        View viewFindViewById = this.f18810y.findViewById(R.id.live_share_cancel);
        this.f18765V = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        this.f18786k.setOnClickListener(this);
        this.f18790m.setOnClickListener(this);
        this.f18794o.setOnClickListener(this);
        this.f18796p.setOnClickListener(this);
        this.f18798q.setOnClickListener(this);
        this.f18792n.setOnClickListener(this);
        i.j(0.98f, this.f18796p, this.f18798q, this.f18792n);
        i.j(0.98f, this.f18794o);
        ImageView imageView4 = this.f18798q;
        if (imageView4 != null) {
            imageView4.setVisibility(0);
        }
        this.f18784j = (FrameLayout) view.findViewById(R.id.vv_preview_bottom_action);
        this.f18784j.setOnClickListener(this);
        this.f18784j.setBackgroundResource(R.color.fullscreen_background);
        this.f18780h.setVisibility(8);
        mf(this.f18798q, this.f18796p, this.f18792n, getContext());
    }

    @Override // androidx.fragment.app.Fragment, V3.InterfaceC1069f0
    public final boolean isShowing() {
        return this.f18773c0 != 0 && isVisible();
    }

    public final void mi(int i10) {
        float f10 = i10;
        this.f18778g.setRotation(f10);
        this.f18809x.setRotation(0.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f18809x.getLayoutParams();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.dx7);
        int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.dx8);
        if (isLandScape()) {
            layoutParams.topMargin = androidx.appcompat.widget.a.b(C3294f.f28100f, C3294f.f28101g, 2, dimensionPixelSize2);
            this.f18809x.setLayoutParams(layoutParams);
        } else {
            if (i10 == 180) {
                this.f18778g.setRotation(0.0f);
                this.f18809x.setRotation(f10);
            }
            layoutParams.topMargin = C3290b.G() + dimensionPixelSize;
            this.f18809x.setLayoutParams(layoutParams);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        Bitmap bitmap;
        super.notifyAfterFrameAvailable(i10);
        Log.d(this.TAG, "notifyAfterFrameAvailable ui state : ".concat(sf(this.f18773c0)), new Object[0]);
        if (this.f18773c0 != 3) {
            if (this.f18793n0 != null && (bitmap = this.f18795o0) != null && !bitmap.isRecycled()) {
                this.f18793n0.setVisibility(0);
            } else if (this.f18779g0 == 1) {
                rf();
                yh(10);
            }
        }
        this.f18799q0 = true;
        if (this.b == null || getActivity() == null) {
            return;
        }
        List<k> listA = ((C2190c) Z.a.g().v(C2190c.class)).a(getActivity().hashCode());
        if (this.f18779g0 == 0) {
            if (listA == null || listA.isEmpty()) {
                Eg(false);
            } else if (getBaseModule().isPresent()) {
                ContentValues contentValuesGenContentValues = ((MiLiveModule) getBaseModule().get()).genContentValues(2, 0, false);
                String[] strArrA = s.a();
                String str = !strArrA[0].isEmpty() ? strArrA[0] : "";
                this.f18767Y = false;
                this.f18770a0 = null;
                this.f18768Z = contentValuesGenContentValues;
                this.e = new ArrayList(listA);
                this.f18776f = str;
                String[] strArrSplit = contentValuesGenContentValues.getAsString("resolution").split("x");
                this.f18772c = Integer.parseInt(strArrSplit[0]);
                int i11 = Integer.parseInt(strArrSplit[1]);
                this.d = i11;
                this.b.g(this.f18772c, i11, this.f18791m0.getWidth(), this.f18791m0.getHeight(), this.e, this.f18776f, getDegree(), this.f18791m0.getSurfaceTexture());
                yh(4);
                this.f18779g0 = 1;
            }
        }
        this.b.d();
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void notifyThemeChanged(int i10, int i11) {
        if (C3290b.U()) {
            this.f18782i.setBackgroundResource(R.color.transparent);
        } else {
            this.f18782i.setBackgroundColor(Y.d.f10231c.a(R.color.foreground_normal, true));
        }
        mf(this.f18798q, this.f18796p, this.f18792n, getContext());
        C1504h.f(false, this.f18796p, this.f18806u, this.f18798q, this.f18804t, this.f18792n);
        C1504h.a(this.f18794o);
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if (!isVisible() || this.f18773c0 == 0) {
            return false;
        }
        if (Af()) {
            return true;
        }
        zh();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (view.getId()) {
            case R.id.live_preview_back /* 2131428489 */:
                LogU.i(this.TAG, "onClick: live_preview_back");
                zh();
                break;
            case R.id.live_preview_layout /* 2131428492 */:
                if (this.f18773c0 == 3) {
                    LogU.i(this.TAG, "onClick: live_preview_layout");
                    Yf(false);
                    break;
                }
                break;
            case R.id.live_preview_play /* 2131428494 */:
                if (this.f18773c0 == 4 && this.f18799q0) {
                    LogU.i(this.TAG, "onClick: live_preview_play");
                    Af();
                    int i10 = this.f18779g0;
                    if (i10 == 1) {
                        rf();
                    } else if (i10 != 4) {
                        Log.d(this.TAG, "skip start play~", new Object[0]);
                    } else {
                        int i11 = this.f18773c0;
                        if (i11 == 4) {
                            b.a aVar = this.b;
                            if (aVar != null) {
                                aVar.j();
                            }
                            yh(5);
                        } else {
                            Log.d(this.TAG, "skip resume play, caz state is ".concat(sf(i11)), new Object[0]);
                        }
                    }
                }
                break;
            case R.id.live_preview_save /* 2131428497 */:
            case R.id.live_preview_save_circle /* 2131428498 */:
                LogU.i(this.TAG, "onClick: live_preview_save");
                int i12 = this.f18773c0;
                if ((i12 == 4 || i12 == 3) && this.f18799q0) {
                    AlertDialog alertDialog = this.f18766W;
                    if (alertDialog == null || !alertDialog.isShowing()) {
                        T4.a.b("mi_live_click_done");
                        if (this.f18770a0 != null) {
                            Eg(true);
                        } else if (this.f18771b0 == null) {
                            Fh(false);
                        } else {
                            Zh();
                            Eg(true);
                        }
                    }
                }
                break;
            case R.id.live_preview_share /* 2131428499 */:
                int i13 = this.f18773c0;
                if ((i13 == 4 || i13 == 3) && this.f18799q0) {
                    AlertDialog alertDialog2 = this.f18766W;
                    if (alertDialog2 == null || !alertDialog2.isShowing()) {
                        LogU.i(this.TAG, "onClick: live_preview_share");
                        T4.a.b("mi_live_click_share");
                        if (this.f18771b0 != null && this.f18770a0 == null) {
                            yh(7);
                            Zh();
                        } else if (this.f18770a0 == null) {
                            Fh(true);
                        } else {
                            C1111a.d(getContext(), this.f18770a0, true);
                        }
                    }
                }
                break;
            case R.id.vv_preview_bottom_action /* 2131429819 */:
                LogU.i(this.TAG, "onClick: live_preview_bottom_action");
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @JacocoForceIgnore
    public final void onDestroy() {
        this.f18778g.removeCallbacks(this.f18769a);
        if (this.f18778g.getVisibility() == 0) {
            this.f18778g.setVisibility(8);
        }
        super.onDestroy();
        ImageView imageView = this.f18802s;
        if (imageView != null) {
            imageView.clearAnimation();
        }
        AlertDialog alertDialog = this.f18766W;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f18766W = null;
        }
    }

    @Override // Gc.d
    public final void onHibernate() {
        Log.d(this.TAG, "onHibernate ".concat(sf(this.f18773c0)), new Object[0]);
        if (this.f18773c0 == 3) {
            Yf(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        Log.d(this.TAG, "onPause ui state :".concat(sf(this.f18773c0)), new Object[0]);
        Yf(true);
        Af();
        this.f18774d0 = true;
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        Bitmap bitmap;
        super.onResume();
        Log.d(this.TAG, "onResume ui state :".concat(sf(this.f18773c0)), new Object[0]);
        this.f18774d0 = false;
        if (this.f18793n0 != null && (bitmap = this.f18795o0) != null && !bitmap.isRecycled()) {
            this.f18793n0.setVisibility(0);
        } else if (this.f18779g0 == 1) {
            rf();
            yh(10);
        }
        if (getActivity() != null && isShowing()) {
            getActivity().setVolumeControlStream(3);
        }
        ImageView imageView = this.f18798q;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f18799q0 = false;
    }

    @Override // Gc.d
    @JacocoForceIgnore
    public final void p0() {
        if (isAdded() && this.f18790m.getVisibility() == 0) {
            this.f18790m.performClick();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, @Nullable List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 4 || (i11 == 2 && i10 == 225)) {
            o oVar = new o();
            oVar.c(2, 242, 20);
            oVar.c(6, 65529, 20);
            oVar.f27103c = new x();
            InterfaceC1065d0.impl().ifPresent(new e(oVar, 0));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        list.add(this.f18798q);
        list.add(this.f18796p);
        list.add(this.f18794o);
        list.add(this.f18792n);
        mi(i10);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @CallSuper
    public final void register(S3.f fVar) {
        super.register(fVar);
        Log.d(this.TAG, "register", new Object[0]);
        ((S3.g) fVar).a(d.class, this);
        registerBackStack(this);
    }

    @JacocoForceIgnore
    public final void rf() {
        if (this.f18779g0 != 1) {
            return;
        }
        if (this.f18791m0.getSurfaceTexture() == null || this.b == null) {
            Cf();
        } else {
            l.u(CameraSchedulers.sMainThreadScheduler, new h(0, this, this.f18791m0.getSurfaceTexture()));
        }
    }

    @Override // Gc.d
    public final void show() {
        this.f18780h.setVisibility(0);
        boolean zH = Y.a.f10219f.h();
        Y.d.f10231c.c(this.f18792n, R.drawable.bg_thumbnail_background_full, R.color.fullscreen_prime, zH);
        Y.d.f10231c.c(this.f18800r, R.drawable.bg_thumbnail_background_full, R.color.fullscreen_prime, zH);
        yh(0);
        Cf();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @CallSuper
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        Log.d(this.TAG, "unRegister", new Object[0]);
        ((S3.g) fVar).b(d.class, this);
        unRegisterBackStack(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00db  */
    @Override // com.android.camera.fragment.AbstractFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateView(View view, @Nullable Bundle bundle) {
        C1055f c1055fC;
        mi(getDegree());
        this.f18778g.setVisibility(8);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f18782i.getLayoutParams();
        marginLayoutParams.topMargin = C3290b.H();
        marginLayoutParams.height = C3290b.E();
        ViewCompat.setRotation(this.f18794o, getDegree());
        ViewCompat.setRotation(this.f18798q, getDegree());
        ViewCompat.setRotation(this.f18796p, getDegree());
        Optional<c1.l> optionalB = getCameraMainViewModel().b();
        if (optionalB.isPresent() && (c1055fC = optionalB.get().c()) != null) {
            FrameLayout.LayoutParams layoutParamsA = C1056g.a(getContext(), c1055fC.a(), C3294f.f28108n);
            if (C3294f.z()) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.T()) {
                    this.f18782i.setBackgroundResource(R.color.transparent);
                    ((FrameLayout.LayoutParams) this.f18786k.getLayoutParams()).height = C3294f.f28100f;
                    int fatAlignHorizontal = getFatAlignHorizontal();
                    alignSnapBottom(fatAlignHorizontal, this.f18796p, this.f18806u);
                    alignSnapTop(fatAlignHorizontal, this.f18798q, this.f18804t);
                    C1504h.f((C3290b.e() || C3294f.f28108n) ? false : true, this.f18796p, this.f18806u, this.f18798q, this.f18804t, this.f18792n);
                } else {
                    this.f18782i.setBackgroundColor(Y.d.f10231c.a(R.color.foreground_normal, true));
                    if (C3290b.f()) {
                        boolean z7 = C3593b.f29847h;
                        C3593b.C0436b.f29857a.k0();
                    }
                    r5.c.d(getContext(), this.f18796p, this.f18806u);
                    r5.c.e(getContext(), this.f18798q, this.f18804t);
                    C1504h.f(false, this.f18796p, this.f18806u, this.f18798q, this.f18804t, this.f18792n);
                }
            }
            this.f18784j.setLayoutParams(layoutParamsA);
        }
    }

    public final void yh(int i10) {
        if (this.f18773c0 != i10) {
            Log.d(this.TAG, "ui state change from " + sf(this.f18773c0) + " to " + sf(i10), new Object[0]);
            this.f18773c0 = i10;
            ObservableEmitter<Integer> observableEmitter = this.f18777f0;
            if (observableEmitter != null) {
                observableEmitter.onNext(Integer.valueOf(i10));
            }
        }
    }

    public final void zh() {
        if (this.f18766W == null) {
            int i10 = this.f18773c0;
            if (i10 == 3 || i10 == 4) {
                AlertDialog alertDialogB = p.b(getContext(), null, getString(R.string.fp4), getString(R.string.fp3), new W2(this, 1), null, null, getString(R.string.gm_), new RunnableC0648x2(this, 3));
                this.f18766W = alertDialogB;
                alertDialogB.setOnDismissListener(new Fc.i(this));
            }
        }
    }
}
