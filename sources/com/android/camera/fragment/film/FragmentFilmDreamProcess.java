package com.android.camera.fragment.film;

import A.C0628t2;
import A.C0644w3;
import A.D1;
import A.O1;
import A.U3;
import A.X3;
import A.Z;
import A.Z2;
import A3.C0671c2;
import A3.C0741x1;
import M.i;
import S3.g;
import V3.InterfaceC1088p;
import V3.N;
import V3.O;
import V3.Y;
import Xb.C1111a;
import Xb.u;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;
import c2.e;
import c2.f;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.C1504h;
import com.android.camera.fragment.dialog.RotatableDialogFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.FilmDreamModule;
import com.android.camera.module.J;
import com.android.camera.ui.CameraSnapView;
import com.android.camera.ui.TextureVideoView;
import com.android.camera.ui.j0;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.vlog.vv.VVShareAdapter;
import com.xiaomi.microfilm.vlog.vv.page.PageIndicatorView;
import com.xiaomi.microfilm.vlog.vv.page.PagerGridLayoutManager;
import com.xiaomi.microfilm.vlog.vv.page.PagerGridSnapHelper;
import f0.v0;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import java.util.List;
import l4.C;
import l5.C2882b;
import p4.C3134a;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentFilmDreamProcess extends BaseFragment implements View.OnClickListener, Y, O, j0 {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Handler f14177V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f14178W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f14179Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public TextureVideoView f14180Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public com.android.camera.data.observeable.a f14182a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public View f14183b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FrameLayout f14184c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public RecyclerView f14185c0;
    public FrameLayout d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public PagerGridSnapHelper f14186d0;
    public FrameLayout e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public PageIndicatorView f14187e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FrameLayout f14188f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public VVShareAdapter f14189f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FrameLayout f14190g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public C3134a f14191g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FrameLayout f14192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f14194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageView f14195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f14196k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CameraSnapView f14197l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ImageView f14198m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LottieAnimationView f14199n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ImageView f14200o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ImageView f14201p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ImageView f14202q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ProgressBar f14203r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ProgressBar f14204s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f14205t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f14206u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Uri f14207w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f14208x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ContentValues f14209y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f14181a = new a();
    public final b b = new b();

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f14193h0 = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        @JacocoForceIgnore
        public final void run() {
            FragmentFilmDreamProcess.this.f14192h.setVisibility(0);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentFilmDreamProcess.this.f14192h.setVisibility(8);
        }
    }

    public class c implements CompletableOnSubscribe {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f14212a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public c(String str) {
            this.f14212a = str;
        }

        @Override // io.reactivex.CompletableOnSubscribe
        public final void subscribe(CompletableEmitter completableEmitter) throws Exception {
            N n5 = (N) g.a.f8386a.c(N.class);
            if (n5 != null) {
                FragmentFilmDreamProcess fragmentFilmDreamProcess = FragmentFilmDreamProcess.this;
                if (!fragmentFilmDreamProcess.f14206u) {
                    n5.a1();
                }
                String str = this.f14212a;
                if (C.B(str)) {
                    C3134a c3134a = fragmentFilmDreamProcess.f14191g0;
                    if (c3134a == null) {
                        Log.d(((BaseFragmentV2) fragmentFilmDreamProcess).TAG, "videoFile is NULL, will not save", new Object[0]);
                        return;
                    } else {
                        c3134a.h();
                        n5.u(fragmentFilmDreamProcess.f14191g0);
                    }
                } else {
                    n5.r(str);
                }
            }
            completableEmitter.onComplete();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentFilmDreamProcess.this.We(true);
        }
    }

    public static void ud(View view) {
        if (view.getVisibility() != 0) {
            Completable.create(new O.a(view)).subscribe();
        }
    }

    public static /* synthetic */ void wc(FragmentFilmDreamProcess fragmentFilmDreamProcess) {
        LogU.i(fragmentFilmDreamProcess.TAG, "showShareSheet onClick negative");
        fragmentFilmDreamProcess.Gd();
    }

    public final boolean Gd() {
        boolean z4;
        DialogFragment dialogFragment = (DialogFragment) getParentFragmentManager().findFragmentByTag("tag_dialog_fragment_share");
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
            this.f14193h0 = false;
            z4 = true;
        } else {
            z4 = false;
        }
        if (!z4) {
            return false;
        }
        this.f14195j.setVisibility(0);
        this.f14196k.setVisibility(0);
        return true;
    }

    @Override // V3.O
    @JacocoForceIgnore
    public final void H() {
        if (isAdded()) {
            onSnapClick();
        }
    }

    @Override // V3.O
    public final void K(int i10) {
        if (Math.abs(i10) == 90) {
            this.f14205t = -i10;
        } else {
            this.f14205t = i10;
        }
    }

    public final void Td(int i10) {
        Log.d(this.TAG, C0644w3.i("newState: ", i10), new Object[0]);
        switch (i10) {
            case 2:
                this.e.setVisibility(0);
                O.b.e(this.f14202q);
                ud(this.f14200o);
                ud(this.f14201p);
                O.a.d(this.f14199n);
                this.f14197l.setVisibility(8);
                if (this.f14195j.getVisibility() != 0) {
                    this.f14199n.setScale(0.38f);
                    C1504h.b(this.f14197l, this.f14199n);
                    this.f14199n.setVisibility(0);
                    this.f14199n.setAnimation(R.raw.vv_save_cv);
                    this.f14199n.playAnimation();
                } else {
                    this.f14195j.setVisibility(8);
                }
                ud(this.f14203r);
                this.f14180Z.setVisibility(0);
                break;
            case 3:
            case 4:
                this.f14195j.setVisibility(0);
                this.f14203r.setVisibility(8);
                break;
            case 5:
                this.f14195j.setVisibility(8);
                this.f14196k.setVisibility(8);
                this.f14203r.setVisibility(8);
                break;
            case 6:
                if (!this.f14206u) {
                    this.f14195j.setVisibility(8);
                    this.f14199n.setVisibility(8);
                    Drawable drawableC = C1504h.c(this.f14197l, this.f14198m);
                    if (drawableC != null) {
                        this.f14198m.setImageDrawable(drawableC);
                    }
                    RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                    rotateAnimation.setDuration(getResources().getInteger(R.integer.e56));
                    rotateAnimation.setInterpolator(new LinearInterpolator());
                    rotateAnimation.setRepeatMode(1);
                    rotateAnimation.setRepeatCount(-1);
                    this.f14198m.setAnimation(rotateAnimation);
                    this.f14198m.setVisibility(0);
                } else {
                    this.f14201p.setVisibility(8);
                    this.f14204s.setVisibility(0);
                }
                break;
            case 7:
                ie(true);
                break;
            case 8:
                ie(false);
                break;
            case 9:
                this.f14196k.setVisibility(0);
                this.f14195j.setVisibility(0);
                this.f14203r.setVisibility(8);
                if (this.f14206u) {
                    this.f14206u = false;
                    this.f14201p.setVisibility(0);
                    this.f14204s.setVisibility(8);
                }
                break;
            case 10:
                sf(this.f14205t - (C3294f.f28108n ? 90 : 0));
                this.f14196k.setVisibility(0);
                this.f14195j.setVisibility(0);
                this.f14203r.setVisibility(8);
                this.e.setVisibility(0);
                O.b.e(this.f14202q);
                ud(this.f14200o);
                ud(this.f14201p);
                O.a.d(this.f14199n);
                this.f14197l.setVisibility(8);
                this.f14199n.setScale(0.38f);
                C1504h.b(this.f14197l, this.f14199n);
                this.f14199n.setVisibility(0);
                this.f14199n.setAnimation(R.raw.vv_save_cv);
                this.f14199n.playAnimation();
                break;
        }
    }

    public final void We(boolean z4) {
        if (this.f14203r.getVisibility() == 0) {
            this.f14203r.setVisibility(8);
        }
        if (this.f14198m.getVisibility() == 0) {
            this.f14198m.setVisibility(8);
            this.f14198m.clearAnimation();
        }
        if (this.f14204s.getVisibility() == 0) {
            this.f14204s.setVisibility(8);
        }
        ke(false);
        InterfaceC1088p.impl().ifPresent(new P.a(7));
    }

    @Override // V3.O
    public final void b() {
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, true, false, false);
        bVarB.a();
        this.f14197l.t(bVarB);
        if (C0628t2.f402f.d) {
            this.f14197l.setContentDescription(getString(R.string.eu_));
        }
    }

    @Override // com.android.camera.ui.j0
    public final boolean blockSnap() {
        return false;
    }

    @Override // V3.O
    public final void c() {
        if (C0628t2.f402f.d) {
            this.f14197l.setContentDescription(getString(R.string.eu4));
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
        return true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(1, 241);
    }

    @Override // V3.O
    public final void d() {
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, true, false, false);
        bVarB.a();
        this.f14197l.l(bVarB);
    }

    @Override // V3.O
    public final void f() {
        C2882b c2882b = this.f14197l.d;
        ValueAnimator valueAnimator = c2882b.f23653V;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        c2882b.f23653V.pause();
    }

    @Override // V3.O
    public final void g(Uri uri, String str) {
        this.f14207w = uri;
        this.f14208x = str;
        if (this.f14206u) {
            this.f14201p.setVisibility(0);
            this.f14204s.setVisibility(8);
            mf();
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 16777205;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ean;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentFilmDreamProcess";
    }

    @Override // V3.O
    @JacocoForceIgnore
    public final void hh() {
        this.f14177V.post(new Z(this, 14));
    }

    @Override // V3.O
    public final ContentValues i() {
        return this.f14209y;
    }

    public final void ie(boolean z4) {
        Log.d(this.TAG, A.O.b("combineFinished ", z4), new Object[0]);
        this.f14192h.post(this.b);
        this.f14192h.removeCallbacks(this.f14181a);
        if (z4) {
            ActivityBase activityBase = (ActivityBase) getContext();
            if (activityBase == null || activityBase.Si().f18266i == null || activityBase.Si().f18266i.getModuleIndex() != 212) {
                Log.w(this.TAG, "combineSuccess and share is not allowed!!!", new Object[0]);
            } else {
                ((FilmDreamModule) activityBase.Si().f18266i).startSaveToLocal();
            }
        }
        if (this.f14206u && z4) {
            Log.d(this.TAG, "combineFinished and share", new Object[0]);
        } else {
            Log.d(this.TAG, "combineFinished and finish", new Object[0]);
            this.f14177V.post(new d());
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @SuppressLint({"WrongConstant"})
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14192h = (FrameLayout) view.findViewById(R.id.film_dream_preview_center);
        this.e = (FrameLayout) view.findViewById(R.id.film_dream_preview_top);
        this.f14194i = (TextView) view.findViewById(R.id.film_dream_newTip_text);
        this.f14188f = (FrameLayout) view.findViewById(R.id.film_dream_preview_layout);
        this.f14190g = (FrameLayout) view.findViewById(R.id.film_dream_process_video_cover);
        this.f14203r = (ProgressBar) view.findViewById(R.id.film_dream_concat_progress);
        this.f14204s = (ProgressBar) view.findViewById(R.id.film_dream_share_progress);
        CameraSnapView cameraSnapView = (CameraSnapView) view.findViewById(R.id.film_dream_preview_save_circle);
        this.f14197l = cameraSnapView;
        cameraSnapView.setSnapListener(this);
        this.f14198m = (ImageView) view.findViewById(R.id.film_dream_preview_operation_image);
        this.f14199n = (LottieAnimationView) view.findViewById(R.id.film_dream_preview_save);
        ImageView imageView = (ImageView) view.findViewById(R.id.film_dream_preview_back);
        this.f14200o = imageView;
        imageView.setImageDrawable(getContext().getDrawable(R.drawable.ic_vector_close_cv));
        ImageView imageView2 = (ImageView) view.findViewById(R.id.film_dream_preview_share);
        this.f14201p = imageView2;
        imageView2.setImageDrawable(getContext().getDrawable(R.drawable.ic_vector_share_cv));
        ImageView imageView3 = (ImageView) view.findViewById(R.id.film_dream_preview_play);
        this.f14195j = imageView3;
        imageView3.setImageDrawable(C1504h.d(R.drawable.ic_vector_play_cv, getContext(), R.drawable.ic_vector_play_cv_bg));
        this.f14196k = (ImageView) view.findViewById(R.id.film_dream_preview_thumb);
        this.f14202q = (ImageView) view.findViewById(R.id.film_dream_preview_next);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.efk, (ViewGroup) null);
        this.f14183b0 = viewInflate;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.share_recyclerview);
        this.f14185c0 = recyclerView;
        recyclerView.setFocusable(false);
        this.f14187e0 = (PageIndicatorView) this.f14183b0.findViewById(R.id.share_recyclerview_indicator);
        this.f14197l.setOnClickListener(this);
        this.f14199n.setOnClickListener(this);
        this.f14200o.setOnClickListener(this);
        this.f14201p.setOnClickListener(this);
        this.f14195j.setOnClickListener(this);
        this.f14202q.setOnClickListener(this);
        this.e.setOnClickListener(this);
        i.j(0.98f, this.f14200o, this.f14201p, this.f14195j, this.f14202q);
        i.j(0.98f, this.f14199n);
        this.f14184c = (FrameLayout) view.findViewById(R.id.vv_preview_bottom_action);
        this.d = (FrameLayout) view.findViewById(R.id.vv_preview_bottom_parent);
        com.android.camera.data.observeable.a aVar = (com.android.camera.data.observeable.a) Z.a.d().a(com.android.camera.data.observeable.a.class);
        this.f14182a0 = aVar;
        aVar.f12836a.a(this).subscribe(new Fc.g(this, 3));
    }

    @Override // com.android.camera.ui.j0
    public final boolean isFeatureEnable() {
        return true;
    }

    public final void ke(boolean z4) {
        if (z4) {
            if (this.f14182a0.getCurrentState() == 1) {
                this.f14182a0.updateState(10);
                return;
            } else if (this.f14182a0.getCurrentState() < 3) {
                return;
            } else {
                this.f14182a0.updateState(9);
            }
        } else if (this.f14182a0.getCurrentState() == 0) {
            return;
        } else {
            this.f14182a0.updateState(4);
        }
        N n5 = (N) g.a.f8386a.c(N.class);
        if (n5 != null) {
            n5.k();
        }
    }

    public final void mf() {
        this.f14206u = false;
        if (this.f14178W) {
            return;
        }
        ke(false);
        Intent intentA = C1111a.a(this.f14207w, true);
        PackageManager packageManager = getContext().getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intentA, 65536);
        if (listQueryIntentActivities == null || listQueryIntentActivities.isEmpty()) {
            Log.d(this.TAG, "no IntentActivities", new Object[0]);
            return;
        }
        int i10 = this.f14185c0.getLayoutParams().width / 4;
        VVShareAdapter vVShareAdapter = this.f14189f0;
        if (vVShareAdapter == null || vVShareAdapter.f18963a.size() != listQueryIntentActivities.size()) {
            this.f14189f0 = new VVShareAdapter(getContext(), packageManager, listQueryIntentActivities, this, i10);
            PagerGridLayoutManager pagerGridLayoutManager = new PagerGridLayoutManager();
            pagerGridLayoutManager.f19016s = new f(this);
            int iCeil = (int) Math.ceil(listQueryIntentActivities.size() / 8.0f);
            this.f14187e0.a(iCeil);
            if (iCeil <= 1) {
                this.f14187e0.setVisibility(8);
            } else {
                this.f14187e0.setVisibility(0);
            }
            if (this.f14186d0 == null) {
                this.f14186d0 = new PagerGridSnapHelper();
                this.f14185c0.setLayoutManager(pagerGridLayoutManager);
                this.f14186d0.attachToRecyclerView(this.f14185c0);
            }
            this.f14185c0.setAdapter(this.f14189f0);
        } else {
            VVShareAdapter vVShareAdapter2 = this.f14189f0;
            vVShareAdapter2.f18963a = listQueryIntentActivities;
            vVShareAdapter2.notifyDataSetChanged();
        }
        int i11 = C3294f.f28108n ? 0 : 90;
        RotatableDialogFragment rotatableDialogFragment = new RotatableDialogFragment(getContext(), this.f14183b0, null, new X3(this, 11), new D1(this, 13));
        rotatableDialogFragment.hb(i11, -1, -1, -1, R.string.gm_);
        rotatableDialogFragment.setDismissCallback(new V2.b(this, rotatableDialogFragment));
        u.a(getParentFragmentManager(), rotatableDialogFragment, "tag_dialog_fragment_share");
        this.f14193h0 = true;
        this.f14195j.setVisibility(8);
    }

    @Override // V3.O
    public final void o() {
        if (this.f14182a0.getCurrentState() == 0 || this.f14193h0) {
            return;
        }
        int i10 = C3294f.f28108n ? 0 : 90;
        RotatableDialogFragment rotatableDialogFragment = new RotatableDialogFragment(getContext(), null, new Wc.c(2), new O1(this, 15), new U3(this, 9));
        rotatableDialogFragment.hb(i10, R.string.fp4, -1, R.string.fp3, R.string.gm_);
        rotatableDialogFragment.setDismissCallback(new c2.c(0, this, rotatableDialogFragment));
        u.a(getParentFragmentManager(), rotatableDialogFragment, "tag_dialog_fragment_exit");
        this.f14193h0 = true;
    }

    @Override // V3.Y
    @JacocoForceIgnore
    public final boolean onBackEvent(int i10) {
        TextureVideoView textureVideoView = this.f14180Z;
        if (textureVideoView != null && textureVideoView.c()) {
            this.f14180Z.j();
            this.f14180Z.setVisibility(4);
            this.f14184c.setVisibility(0);
            this.f14188f.setBackground(null);
            return true;
        }
        Log.d(this.TAG, "hideExitDialog", new Object[0]);
        DialogFragment dialogFragment = (DialogFragment) getParentFragmentManager().findFragmentByTag("tag_dialog_fragment_exit");
        if (dialogFragment == null) {
            return Gd();
        }
        dialogFragment.dismissAllowingStateLoss();
        this.f14193h0 = false;
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f14203r.getVisibility() == 0 || this.f14198m.getVisibility() == 0 || this.f14204s.getVisibility() == 0) {
            return;
        }
        if (view.getId() == R.id.live_share_item || !this.f14193h0) {
            switch (view.getId()) {
                case R.id.film_dream_preview_back /* 2131428156 */:
                    LogU.i(this.TAG, "onClick: film_dream_preview_back");
                    o();
                    break;
                case R.id.film_dream_preview_play /* 2131428161 */:
                    LogU.i(this.TAG, "onClick: film_dream_preview_play");
                    q();
                    break;
                case R.id.film_dream_preview_save /* 2131428162 */:
                    LogU.i(this.TAG, "onClick: film_dream_preview_save");
                    if (this.f14207w == null) {
                        rf();
                    } else {
                        We(true);
                    }
                    break;
                case R.id.film_dream_preview_share /* 2131428164 */:
                    LogU.i(this.TAG, "onClick: film_dream_preview_share");
                    if (this.f14207w == null) {
                        this.f14206u = true;
                        rf();
                    } else {
                        mf();
                    }
                    break;
                case R.id.live_share_item /* 2131428511 */:
                    LogU.i(this.TAG, "onClick: live_share_item");
                    Gd();
                    ActivityInfo activityInfo = ((ResolveInfo) view.getTag()).activityInfo;
                    C1111a.e(activityInfo.packageName, activityInfo.name, getContext(), this.f14207w, this.f14208x, true);
                    break;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.f14192h.removeCallbacks(this.f14181a);
        this.f14192h.removeCallbacks(this.b);
        if (this.f14192h.getVisibility() == 0) {
            this.f14192h.setVisibility(8);
        }
        super.onDestroy();
        this.f14198m.clearAnimation();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.f14178W = true;
        ke(true);
        Log.d(this.TAG, "hideExitDialog", new Object[0]);
        DialogFragment dialogFragment = (DialogFragment) getParentFragmentManager().findFragmentByTag("tag_dialog_fragment_exit");
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
            this.f14193h0 = false;
        }
        Gd();
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f14178W = false;
        com.android.camera.data.observeable.a aVar = this.f14182a0;
        if (aVar != null) {
            Td(aVar.getCurrentState());
        }
    }

    @Override // com.android.camera.ui.j0
    @JacocoForceIgnore
    public final void onSnapClick() {
        if (this.f14203r.getVisibility() == 0 || this.f14198m.getVisibility() == 0 || this.f14204s.getVisibility() == 0) {
            return;
        }
        if (this.f14202q.getVisibility() == 0) {
            this.f14202q.performClick();
            return;
        }
        if (this.f14199n.getVisibility() == 0) {
            this.f14199n.performClick();
            return;
        }
        Camera camera = (Camera) getContext();
        if (camera == null) {
            return;
        }
        J j10 = camera.Si().f18266i;
        if (j10 == null || !j10.getUserEventMgr().isIgnoreTouchEvent() || j10.getCameraManager().i0()) {
            InterfaceC1088p.impl().ifPresent(new Wc.a(4));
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

    @Override // com.android.camera.ui.j0
    @JacocoForceIgnore
    public final void onTrackSnapMissTaken(long j10) {
    }

    @Override // com.android.camera.ui.j0
    @JacocoForceIgnore
    public final void onTrackSnapTaken(long j10) {
    }

    @Override // V3.O
    public final void p(ContentValues contentValues) {
        this.f14207w = null;
        this.f14209y = contentValues;
        if (this.f14177V == null) {
            this.f14177V = new Handler(Looper.getMainLooper());
        }
        C3134a c3134a = new C3134a(Global.getApplication());
        this.f14191g0 = c3134a;
        c3134a.a();
        this.f14191g0.d = this.f14209y;
    }

    @Override // V3.O
    public final void q() {
        N n5;
        if (this.f14178W || this.f14182a0.getCurrentState() == 5) {
            return;
        }
        if (this.f14182a0.getCurrentState() == 4) {
            g.a.f8386a.d(N.class).ifPresent(new C0741x1(this, 15));
            return;
        }
        if (this.f14179Y || this.f14182a0.getCurrentState() == 5) {
            return;
        }
        Log.d(this.TAG, "startConcat", new Object[0]);
        sf(this.f14205t - (C3294f.f28108n ? 90 : 0));
        this.f14182a0.updateState(2);
        if (this.f14180Z.getPreviewSurface() != null) {
            Surface previewSurface = this.f14180Z.getPreviewSurface();
            if (this.f14182a0.getCurrentState() != 5 && !this.f14178W && (n5 = (N) g.a.f8386a.c(N.class)) != null) {
                n5.Q2(previewSurface);
            }
        } else {
            this.f14179Y = true;
        }
        Z2.b(getDegree(), 0, getActivity());
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((g) fVar).a(O.class, this);
        registerBackStack(this);
    }

    public final void rf() {
        int currentState;
        this.f14192h.postDelayed(this.f14181a, X.d.f9967a);
        Log.d(this.TAG, "startSave", new Object[0]);
        if (this.f14179Y || this.f14209y == null || (currentState = this.f14182a0.getCurrentState()) == 6 || currentState == 7 || currentState == 8) {
            return;
        }
        this.f14182a0.updateState(6);
        Completable.create(new c(this.f14209y.getAsString("_data"))).subscribeOn(CameraSchedulers.sCameraSetupScheduler).subscribe();
    }

    public final void sf(int i10) {
        this.f14182a0.getClass();
        throw null;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(O.class, this);
        unRegisterBackStack(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x009e  */
    @Override // com.android.camera.fragment.AbstractFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateView(View view, @Nullable Bundle bundle) {
        C3290b.p(1);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
        marginLayoutParams.topMargin = C3290b.H();
        marginLayoutParams.height = C3290b.b() ? 0 : C3290b.E();
        this.e.setLayoutParams(marginLayoutParams);
        boolean z4 = C3294f.f28108n;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14184c.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
        if (C3294f.z()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                layoutParams.gravity = GravityCompat.END;
                layoutParams.width = C3290b.C();
                layoutParams.setMarginEnd(C3290b.B());
                layoutParams.setMarginStart(C3294f.f28102h - layoutParams.width);
                int fatAlignHorizontal = getFatAlignHorizontal();
                alignSnapBottom(fatAlignHorizontal, this.f14200o);
                alignSnapTop(fatAlignHorizontal, this.f14201p, this.f14204s);
                boolean z10 = !C3294f.f28108n;
                ImageView imageView = this.f14200o;
                ImageView imageView2 = this.f14201p;
                ProgressBar progressBar = this.f14204s;
                C1504h.f(z10, imageView, imageView2, progressBar, progressBar, this.f14195j);
            } else {
                layoutParams.gravity = 80;
                layoutParams.height = C3290b.i();
                marginLayoutParams2.height = Math.round(C3290b.h() * 0.7f);
                marginLayoutParams2.bottomMargin = C3290b.j();
                marginLayoutParams2.topMargin = Math.round(C3290b.h() * 0.3f);
                if (C3290b.f()) {
                    boolean z11 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.k0();
                }
                r5.c.d(getContext(), this.f14200o);
                r5.c.e(getContext(), this.f14201p, this.f14204s);
                ImageView imageView3 = this.f14200o;
                ImageView imageView4 = this.f14201p;
                ProgressBar progressBar2 = this.f14204s;
                C1504h.f(false, imageView3, imageView4, progressBar2, progressBar2, this.f14195j);
            }
        }
        this.mCurrentMode = 212;
        this.f14197l.setVisibility(0);
        CameraSnapView cameraSnapView = this.f14197l;
        v0 v0VarB = v0.b(this.mCurrentMode);
        v0VarB.e = C0671c2.l(this.mCurrentMode, -1);
        v0VarB.d = C0671c2.o(this.mCurrentMode);
        C0671c2.q(this.mCurrentMode);
        cameraSnapView.setParameters(v0VarB);
        CameraSnapView cameraSnapView2 = this.f14197l;
        C2882b c2882b = cameraSnapView2.d;
        if (c2882b != null) {
            c2882b.f23657c.e = 0;
            c2882b.invalidateSelf();
            C2882b c2882b2 = cameraSnapView2.d;
            c2882b2.d.e = 0;
            c2882b2.invalidateSelf();
        }
        this.f14203r.setVisibility(8);
        this.f14198m.setVisibility(8);
        this.f14204s.setVisibility(8);
        this.f14199n.setVisibility(8);
        this.f14200o.setVisibility(8);
        this.f14201p.setVisibility(8);
        this.f14195j.setVisibility(8);
        this.f14196k.setVisibility(8);
        this.f14202q.setVisibility(8);
        this.f14180Z = new TextureVideoView(getContext());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        Rect rectP = C3290b.p(1);
        layoutParams2.topMargin = rectP.top;
        layoutParams2.setMarginStart(rectP.left);
        layoutParams2.width = rectP.width();
        layoutParams2.height = rectP.height();
        this.f14188f.removeAllViews();
        this.f14188f.setBackground(null);
        this.f14188f.addView(this.f14180Z, layoutParams2);
        this.f14190g.setLayoutParams(layoutParams2);
        this.f14180Z.setContentDescription(getString(R.string.eq6));
        this.f14180Z.setLoop(true);
        this.f14180Z.setClearSurface(true);
        this.f14180Z.setScaleType(6);
        this.f14180Z.setVisibility(4);
        this.f14180Z.setMediaPlayerCallback(new c2.d(this));
        this.f14180Z.setOnClickListener(new e(this));
        provideAnimateElement(this.mCurrentMode, null, 2);
        float f10 = z4 ? 0 : 90;
        this.f14195j.setRotation(f10);
        this.f14197l.setRotation(f10);
        this.f14199n.setRotation(f10);
        this.f14200o.setRotation(f10);
        this.f14201p.setRotation(f10);
        this.f14202q.setRotation(f10);
        this.f14192h.setRotation(f10);
        this.f14192h.setVisibility(8);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f14194i.getLayoutParams();
        layoutParams3.topMargin = androidx.appcompat.widget.a.b(C3294f.f28100f, C3294f.f28101g, 2, getContext().getResources().getDimensionPixelSize(R.dimen.dx8));
        this.f14194i.setLayoutParams(layoutParams3);
    }

    @Override // V3.O
    public final C3134a w() {
        return this.f14191g0;
    }
}
