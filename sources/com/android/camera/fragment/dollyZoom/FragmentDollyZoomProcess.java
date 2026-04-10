package com.android.camera.fragment.dollyZoom;

import A.C0628t2;
import A.N2;
import A.O;
import A.P1;
import A.RunnableC0567h0;
import A.S3;
import A.T0;
import A.X3;
import A.Z2;
import A3.B2;
import A3.C0671c2;
import A3.C0684g;
import A3.C0727t;
import E3.j;
import M.i;
import Qc.q;
import S3.f;
import S3.g;
import V3.E;
import V3.F;
import V3.InterfaceC1065d0;
import V3.InterfaceC1088p;
import V3.Y;
import V3.e1;
import Xb.C1111a;
import Xb.u;
import Z1.c;
import Z1.d;
import android.animation.ObjectAnimator;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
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
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.C1504h;
import com.android.camera.fragment.dialog.RotatableDialogFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.android.camera.ui.CameraSnapView;
import com.android.camera.ui.TextureVideoView;
import com.android.camera.ui.j0;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.vlog.vv.VVShareAdapter;
import com.xiaomi.microfilm.vlog.vv.page.PageIndicatorView;
import com.xiaomi.microfilm.vlog.vv.page.PagerGridLayoutManager;
import com.xiaomi.microfilm.vlog.vv.page.PagerGridSnapHelper;
import f0.v0;
import io.reactivex.Completable;
import io.reactivex.Single;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import l5.C2882b;
import p4.C3134a;
import q4.C3177a;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentDollyZoomProcess extends BaseFragment implements View.OnClickListener, Y, F, j0 {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public VVShareAdapter f14055V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public TextureVideoView f14056W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public ImageView f14057Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public ImageView f14058Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewGroup f14059a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public b f14060a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f14061b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f14062c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f14063c0;
    public ViewGroup d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f14064d0;
    public ViewGroup e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f14065e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewGroup f14066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CameraSnapView f14068g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public C3134a f14069g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f14070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageView f14072i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LottieAnimationView f14073j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f14074k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ProgressBar f14075l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f14076m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ContentValues f14077n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f14078o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Uri f14079p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public TextView f14080q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f14081r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TextView f14082s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public View f14083t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public View f14084u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public RecyclerView f14085w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public PagerGridSnapHelper f14086x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public PageIndicatorView f14087y;
    public final a b = new a();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f14067f0 = -1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f14071h0 = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        @JacocoForceIgnore
        public final void run() {
            FragmentDollyZoomProcess.this.f14059a.setVisibility(0);
        }
    }

    public static class b extends TextureVideoView.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<FragmentDollyZoomProcess> f14089a;

        @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
        public final void a(int i10, int i11) {
            FragmentDollyZoomProcess fragmentDollyZoomProcess = this.f14089a.get();
            if (fragmentDollyZoomProcess == null || !fragmentDollyZoomProcess.f14081r) {
                return;
            }
            fragmentDollyZoomProcess.ke();
        }
    }

    public static j Gd(FragmentDollyZoomProcess fragmentDollyZoomProcess, String str) throws IOException {
        fragmentDollyZoomProcess.getClass();
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(str);
                j jVar = new j(mediaMetadataRetriever.getFrameAtTime(0L));
                mediaMetadataRetriever.close();
                return jVar;
            } finally {
            }
        } catch (RuntimeException e) {
            Log.e(fragmentDollyZoomProcess.TAG, "RuntimeException", e);
            return new j(null);
        }
    }

    public static /* synthetic */ void Zc(FragmentDollyZoomProcess fragmentDollyZoomProcess, InterfaceC1088p interfaceC1088p) {
        if (fragmentDollyZoomProcess.mCurrentMode == 189) {
            interfaceC1088p.onShutterButtonClick(10);
        }
    }

    public static /* synthetic */ void wc(FragmentDollyZoomProcess fragmentDollyZoomProcess, InterfaceC1088p interfaceC1088p) {
        if (fragmentDollyZoomProcess.mCurrentMode == 189) {
            interfaceC1088p.onReviewDoneClicked();
        }
    }

    public final void Af() {
        if (this.f14071h0) {
            return;
        }
        Log.d(this.TAG, "showExitConfirm", new Object[0]);
        rf(false, false);
        int i10 = C3294f.f28108n ? 0 : 90;
        RotatableDialogFragment rotatableDialogFragment = new RotatableDialogFragment(getContext(), null, new B2(this, 8), new S3(this, 18), new RunnableC0567h0(this, 14));
        rotatableDialogFragment.hb(i10, R.string.fp4, -1, R.string.fp3, R.string.gm_);
        rotatableDialogFragment.setDismissCallback(new Lc.b(4, this, rotatableDialogFragment));
        u.a(getParentFragmentManager(), rotatableDialogFragment, "tag_dialog_fragment_exit");
        this.f14071h0 = true;
    }

    public final void Cf() {
        this.f14076m = false;
        if (this.f14081r) {
            return;
        }
        Intent intentA = C1111a.a(this.f14079p, true);
        PackageManager packageManager = getContext().getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intentA, 65536);
        if (listQueryIntentActivities == null || listQueryIntentActivities.isEmpty()) {
            Log.d(this.TAG, "no IntentActivities", new Object[0]);
            return;
        }
        int i10 = this.f14085w.getLayoutParams().width / 4;
        VVShareAdapter vVShareAdapter = this.f14055V;
        if (vVShareAdapter == null || vVShareAdapter.f18963a.size() != listQueryIntentActivities.size()) {
            this.f14055V = new VVShareAdapter(getContext(), packageManager, listQueryIntentActivities, this, i10);
            PagerGridLayoutManager pagerGridLayoutManager = new PagerGridLayoutManager();
            pagerGridLayoutManager.f19016s = new d(this);
            int iCeil = (int) Math.ceil(listQueryIntentActivities.size() / 8.0f);
            this.f14087y.a(iCeil);
            if (iCeil <= 1) {
                this.f14087y.setVisibility(8);
            } else {
                this.f14087y.setVisibility(0);
            }
            if (this.f14086x == null) {
                this.f14086x = new PagerGridSnapHelper();
                this.f14085w.setLayoutManager(pagerGridLayoutManager);
                this.f14086x.attachToRecyclerView(this.f14085w);
            }
            this.f14085w.setAdapter(this.f14055V);
        } else {
            VVShareAdapter vVShareAdapter2 = this.f14055V;
            vVShareAdapter2.f18963a = listQueryIntentActivities;
            vVShareAdapter2.notifyDataSetChanged();
        }
        int i11 = C3294f.f28108n ? 0 : 90;
        RotatableDialogFragment rotatableDialogFragment = new RotatableDialogFragment(getContext(), this.f14084u, null, new A3.F(this, 14), new X3(this, 9));
        rotatableDialogFragment.hb(i11, -1, -1, -1, R.string.gm_);
        rotatableDialogFragment.setDismissCallback(new Uc.a(1, this, rotatableDialogFragment));
        u.a(getParentFragmentManager(), rotatableDialogFragment, "tag_dialog_fragment_share");
        this.f14071h0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    @Override // V3.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(int i10, boolean z4) {
        ObjectAnimator objectAnimatorOfFloat;
        int i11 = this.f14065e0;
        if (i11 == 4 || i11 == 3 || i11 == 2 || !isAdded()) {
            return;
        }
        if (i10 != -1) {
            this.f14082s.setTextSize(0, getContext().getResources().getDimensionPixelSize(R.dimen.bzy));
            Y.d dVar = Y.d.f10231c;
            Drawable drawable = getContext().getDrawable(R.drawable.clone_textview_corner_bg_cv);
            int iX = o.x();
            dVar.getClass();
            this.f14082s.setBackground(Y.d.b(drawable, iX));
            if (C3294f.z()) {
                int i12 = v.f().top;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14083t.getLayoutParams();
                layoutParams.topMargin = i12;
                this.f14083t.setLayoutParams(layoutParams);
            }
            this.f14082s.setText(i10);
            sf();
            return;
        }
        if (this.f14082s.getVisibility() == 0) {
            if (C3294f.f28108n) {
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.T()) {
                    objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f14082s, "translationY", 0.0f, -r5.getHeight());
                } else {
                    objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f14082s, "translationX", 0.0f, r5.getHeight());
                }
            }
            objectAnimatorOfFloat.setDuration(600L);
            objectAnimatorOfFloat.setInterpolator(new Z1.b());
            objectAnimatorOfFloat.addListener(new c(this));
            objectAnimatorOfFloat.start();
        }
    }

    @Override // V3.F
    public final void N(boolean z4) {
        if (this.f14064d0 || this.f14065e0 != 1) {
            Log.w(this.TAG, "stopCaptureToPreviewResult ignore", new Object[0]);
            return;
        }
        Log.d(this.TAG, "stopCaptureToPreviewResult", new Object[0]);
        this.f14065e0 = 2;
        Log.d(this.TAG, "stopCaptureToPreviewResult mStatus = " + this.f14065e0, new Object[0]);
        this.f14082s.setVisibility(8);
        g.a.f8386a.d(E.class).ifPresent(new Wc.a(1));
        this.f14064d0 = true;
        Wf();
        Z2.b(getDegree(), 0, getActivity());
    }

    public final void Td(boolean z4) {
        Log.d(this.TAG, "enableUseGuideMenu", new Object[0]);
        e1 e1VarA = e1.a();
        if (e1VarA != null) {
            e1VarA.enableTopBarItem(z4, 179);
        }
    }

    @Override // V3.F
    public final void U(Uri uri) {
        this.f14059a.setVisibility(8);
        this.f14059a.removeCallbacks(this.b);
        Log.d(this.TAG, N2.d(uri, "onSaveFinish "), new Object[0]);
        this.f14079p = uri;
        ContentValues contentValues = this.f14077n;
        if (contentValues != null) {
            this.f14078o = contentValues.getAsString("_data");
        }
        if (!this.f14076m) {
            We();
            return;
        }
        boolean z4 = this.f14061b0;
        if (z4) {
            if (z4 || this.f14056W.c()) {
                this.f14061b0 = false;
                this.f14056W.j();
                this.f14056W.setVisibility(4);
            }
            Yf(this.f14078o, false);
        }
        this.f14075l.setVisibility(8);
        this.f14073j.setVisibility(0);
        this.f14072i.setVisibility(0);
        Cf();
    }

    public final void We() {
        Log.d(this.TAG, "resetToPreview", new Object[0]);
        ProgressBar progressBar = this.f14075l;
        if (progressBar != null && progressBar.getVisibility() == 0) {
            this.f14075l.setVisibility(8);
        }
        InterfaceC1088p.impl().ifPresent(new P1(this, 10));
    }

    @Override // V3.F
    public final void Wf() {
        if (!this.f14064d0 || this.f14065e0 != 2) {
            Log.w(this.TAG, "ignore showSaveAndGiveUp", new Object[0]);
            return;
        }
        Log.d(this.TAG, "showSaveAndGiveUp", new Object[0]);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.f14067f0 = activity.getVolumeControlStream();
            activity.setVolumeControlStream(3);
            Log.d(this.TAG, "setVolumeControlStream 3", new Object[0]);
        }
        this.f14065e0 = 3;
        Log.d(this.TAG, " showSaveAndGiveUp mStatus = " + this.f14065e0, new Object[0]);
        this.f14068g.b();
        this.f14068g.c();
        O.a.d(this.f14073j);
        this.f14073j.setScale(0.38f);
        C1504h.b(this.f14068g, this.f14073j);
        this.f14073j.setVisibility(0);
        this.f14073j.setAnimation(R.raw.vv_save_cv);
        this.f14073j.playAnimation();
        this.f14082s.setVisibility(8);
        mf(false);
        ImageView imageView = this.f14072i;
        if (imageView.getVisibility() != 0) {
            Completable.create(new O.a(imageView)).subscribe();
        }
        ImageView imageView2 = this.f14070h;
        if (imageView2.getVisibility() != 0) {
            Completable.create(new O.a(imageView2)).subscribe();
        }
        this.f14064d0 = false;
        rf(true, true);
        E e = (E) g.a.f8386a.c(E.class);
        if (e != null) {
            String savePath = e.getSavePath();
            if (!TextUtils.isEmpty(savePath) && C3177a.a(savePath)) {
                Single.just(savePath).map(new X2.d(this, 1)).subscribeOn(CameraSchedulers.sCameraWorkScheduler).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new q(this, 4));
            }
            Yf(savePath, true);
            e.setFinishProcessingState(true);
        }
    }

    @Override // V3.F
    public final void X5() {
        int i10 = this.f14065e0;
        if (i10 == 3 || i10 == 1) {
            return;
        }
        this.f14065e0 = 2;
    }

    public final void Yf(String str, boolean z4) {
        if (this.f14061b0) {
            return;
        }
        this.f14061b0 = true;
        this.f14063c0 = false;
        this.f14056W.setClearSurface(z4);
        this.f14056W.setVideoPath(str);
        this.f14056W.setVisibility(0);
        this.f14056W.i();
    }

    @Override // V3.F
    public final void ad(C3134a c3134a) {
        this.f14069g0 = c3134a;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0099  */
    @Override // V3.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        Log.d(this.TAG, "processingStart", new Object[0]);
        if (this.f14065e0 != 0) {
            Log.w(this.TAG, "processingStart failed because current status not STATUS_PREPARE", new Object[0]);
        }
        this.f14082s.setVisibility(8);
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, true, false, false);
        bVarB.a();
        bVarB.d(15000);
        this.f14068g.t(bVarB);
        if (C0628t2.f402f.d) {
            this.f14068g.setContentDescription(getString(R.string.eu_));
        }
        Camera camera = (Camera) getContext();
        if (camera != null) {
            Rect rectP = C3290b.p(1);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            int i10 = camera.f11995o;
            if (C3294f.z()) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.T()) {
                    if (i10 % 180 != 0) {
                        layoutParams.gravity = 1;
                        layoutParams.width = rectP.width();
                        layoutParams.height = rectP.height();
                        layoutParams.topMargin = rectP.top;
                        i10 = (i10 + 180) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                    } else {
                        layoutParams.gravity = 17;
                        layoutParams.width = rectP.height();
                        layoutParams.height = rectP.width();
                    }
                    i10 -= 90;
                } else {
                    layoutParams.gravity = 1;
                    if (i10 % 180 != 0) {
                        layoutParams.width = rectP.height();
                        int iWidth = rectP.width();
                        layoutParams.height = iWidth;
                        layoutParams.topMargin = androidx.appcompat.widget.a.b(layoutParams.width, iWidth, 2, rectP.top);
                        i10 = (i10 + 180) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                    } else {
                        layoutParams.width = rectP.width();
                        layoutParams.height = rectP.height();
                        layoutParams.topMargin = rectP.top;
                    }
                }
                this.f14056W.setLayoutParams(layoutParams);
                float f10 = i10;
                ViewCompat.setRotation(this.f14056W, f10);
                this.f14058Z.setLayoutParams(layoutParams);
                ViewCompat.setRotation(this.f14058Z, f10);
            }
        }
        this.f14065e0 = 1;
        Log.d(this.TAG, " showSaveAndGiveUp mStatus = " + this.f14065e0, new Object[0]);
    }

    @Override // V3.F
    public final void b0(boolean z4) {
        Log.d(this.TAG, "prepare E isLandScape " + isLandScape(), new Object[0]);
        this.f14079p = null;
        this.f14078o = null;
        this.f14076m = false;
        this.f14062c.setVisibility(0);
        this.mCurrentMode = 189;
        Log.d(this.TAG, "initShutterButton", new Object[0]);
        v0 v0VarB = v0.b(this.mCurrentMode);
        v0VarB.e = C0671c2.l(this.mCurrentMode, -1);
        v0VarB.d = C0671c2.o(this.mCurrentMode);
        C0671c2.q(this.mCurrentMode);
        v0VarB.e = 1;
        this.f14068g.setParameters(v0VarB);
        C2882b c2882b = this.f14068g.d;
        c2882b.f23657c.e = 0;
        c2882b.invalidateSelf();
        C2882b c2882b2 = this.f14068g.d;
        c2882b2.d.e = 0;
        c2882b2.invalidateSelf();
        C2882b c2882b3 = this.f14068g.d;
        c2882b3.f23658f.e = 0;
        c2882b3.invalidateSelf();
        r5.c.p(this.f14068g.getCameraSnapAnimateDrawable(), false, false);
        mf(false);
        this.f14075l.setVisibility(8);
        this.f14072i.setVisibility(8);
        this.f14073j.setVisibility(8);
        this.f14070h.setVisibility(8);
        this.f14057Y.setVisibility(8);
        this.f14058Z.setVisibility(8);
        this.d.setVisibility(8);
        if (z4) {
            this.f14082s.setText(R.string.fgj);
            sf();
        } else {
            this.f14082s.setText("");
            this.f14082s.setVisibility(8);
        }
        e1 e1VarA = e1.a();
        if (e1VarA != null) {
            e1VarA.forceShowConfigMenu();
        }
        Td(true);
        this.f14064d0 = false;
        rf(true, true);
        if (this.f14061b0 || this.f14056W.c()) {
            this.f14061b0 = false;
            this.f14056W.j();
            this.f14056W.setVisibility(4);
        }
        this.f14065e0 = 0;
        Log.d(this.TAG, "prepare X ", new Object[0]);
    }

    @Override // com.android.camera.ui.j0
    public final boolean blockSnap() {
        return false;
    }

    @Override // V3.F
    public final void c() {
        this.d.setVisibility(0);
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, false, false, false);
        bVarB.a();
        this.f14068g.t(bVarB);
        if (C0628t2.f402f.d && isAdded()) {
            this.f14068g.announceForAccessibility(getString(R.string.eqg));
            this.f14068g.setContentDescription(getString(R.string.eu4));
        }
        Log.d(this.TAG, "processingFinish", new Object[0]);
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
    public final boolean canSnap() {
        CameraSnapView cameraSnapView;
        return (this.f14065e0 == 3 || (cameraSnapView = this.f14068g) == null || !cameraSnapView.isEnabled()) ? false : true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(1, 241);
    }

    @Override // V3.F
    public final void d() {
        Log.d(this.TAG, "processingPrepare", new Object[0]);
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, true, false, false);
        bVarB.a();
        this.f14068g.l(bVarB);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 16777211;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eah;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentDollyZoomProcess";
    }

    public final void ie(boolean z4) {
        this.f14059a.postDelayed(this.b, X.d.f9967a);
        if (this.f14079p != null && this.f14078o != null) {
            We();
            return;
        }
        Log.d(this.TAG, "onSaveButtonClick", new Object[0]);
        if (!this.f14076m) {
            Td(false);
        }
        if (z4) {
            this.f14072i.setVisibility(8);
            this.f14075l.setVisibility(0);
        } else {
            this.f14065e0 = 4;
            this.f14073j.setVisibility(8);
            mf(true);
        }
        g.a.f8386a.d(E.class).ifPresent(new C0684g(28));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        Log.d(this.TAG, "initView", new Object[0]);
        this.f14062c = view.findViewById(R.id.dolly_zoom_root);
        this.d = (ViewGroup) view.findViewById(R.id.dolly_zoom_preview_top);
        this.f14059a = (ViewGroup) view.findViewById(R.id.dolly_zoom_preview_center);
        this.f14080q = (TextView) view.findViewById(R.id.dolly_zoom_newTip_text);
        this.f14074k = (ImageView) view.findViewById(R.id.dolly_zoom_snap_view_progress);
        this.f14075l = (ProgressBar) view.findViewById(R.id.dolly_zoom_share_progress);
        CameraSnapView cameraSnapView = (CameraSnapView) view.findViewById(R.id.dolly_zoom_shutter_button);
        this.f14068g = cameraSnapView;
        cameraSnapView.setSnapListener(this);
        ImageView imageView = (ImageView) view.findViewById(R.id.dolly_zoom_give_up_to_preview);
        this.f14070h = imageView;
        imageView.setImageDrawable(getContext().getDrawable(R.drawable.ic_vector_close_cv));
        ImageView imageView2 = (ImageView) view.findViewById(R.id.dolly_zoom_save_and_share);
        this.f14072i = imageView2;
        imageView2.setImageDrawable(getContext().getDrawable(R.drawable.ic_vector_share_cv));
        this.f14073j = (LottieAnimationView) view.findViewById(R.id.dolly_zoom_save_button);
        this.f14082s = (TextView) view.findViewById(R.id.dolly_zoom_capture_hint);
        this.f14083t = view.findViewById(R.id.dolly_zoom_capture_hint_parent);
        if (C3294f.z()) {
            int i10 = v.f().top;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14083t.getLayoutParams();
            layoutParams.topMargin = i10;
            this.f14083t.setLayoutParams(layoutParams);
        }
        this.f14082s.setTextSize(0, getContext().getResources().getDimensionPixelSize(R.dimen.bzy));
        Y.d dVar = Y.d.f10231c;
        Drawable drawable = getContext().getDrawable(R.drawable.clone_textview_corner_bg_cv);
        int iX = o.x();
        dVar.getClass();
        this.f14082s.setBackground(Y.d.b(drawable, iX));
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.efk, (ViewGroup) null);
        this.f14084u = viewInflate;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.share_recyclerview);
        this.f14085w = recyclerView;
        recyclerView.setFocusable(false);
        this.f14087y = (PageIndicatorView) this.f14084u.findViewById(R.id.share_recyclerview_indicator);
        ImageView imageView3 = (ImageView) view.findViewById(R.id.dolly_zoom_resume_play);
        this.f14057Y = imageView3;
        imageView3.setImageDrawable(C1504h.d(R.drawable.ic_vector_play_cv, getContext(), R.drawable.ic_vector_play_cv_bg));
        this.f14058Z = (ImageView) view.findViewById(R.id.dolly_zoom_preview_thumb);
        if (this.f14060a0 == null) {
            b bVar = new b();
            bVar.f14089a = new WeakReference<>(this);
            this.f14060a0 = bVar;
        }
        TextureVideoView textureVideoView = (TextureVideoView) view.findViewById(R.id.dolly_zoom_preview_texture_video);
        this.f14056W = textureVideoView;
        textureVideoView.setContentDescription(getString(R.string.eq6));
        this.f14056W.setVisibility(4);
        this.f14056W.setOnClickListener(this);
        this.f14056W.setLoop(true);
        this.f14056W.setMediaPlayerCallback(this.f14060a0);
        this.f14068g.setOnClickListener(this);
        this.f14070h.setOnClickListener(this);
        this.f14072i.setOnClickListener(this);
        this.f14073j.setOnClickListener(this);
        this.f14057Y.setOnClickListener(this);
        i.j(0.98f, this.f14070h, this.f14072i, this.f14057Y);
        i.j(0.98f, this.f14073j);
        this.e = (ViewGroup) view.findViewById(R.id.vv_preview_bottom_action);
        this.f14066f = (ViewGroup) view.findViewById(R.id.vv_preview_bottom_parent);
        if (this.mCurrentMode != 189) {
            Log.d(this.TAG, "quit", new Object[0]);
            this.f14062c.setVisibility(8);
        }
    }

    @Override // com.android.camera.ui.j0
    public final boolean isFeatureEnable() {
        return true;
    }

    @Override // V3.F
    public final boolean jd() {
        return this.f14065e0 == 3;
    }

    public final void ke() {
        if (this.f14061b0) {
            this.f14063c0 = true;
            this.f14061b0 = false;
            this.f14056W.e();
            this.f14057Y.setVisibility(0);
            this.f14058Z.setVisibility(0);
        }
    }

    @Override // V3.F
    public final C3134a ld() {
        return this.f14069g0;
    }

    public final void mf(boolean z4) {
        if (z4 && this.f14074k.getVisibility() == 0) {
            return;
        }
        if (z4 || this.f14074k.getVisibility() == 0) {
            if (!z4) {
                this.f14074k.clearAnimation();
                this.f14074k.setVisibility(8);
                return;
            }
            Drawable drawableC = C1504h.c(this.f14068g, this.f14074k);
            if (drawableC != null) {
                this.f14074k.setImageDrawable(drawableC);
            }
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(getResources().getInteger(R.integer.e56));
            rotateAnimation.setInterpolator(new LinearInterpolator());
            rotateAnimation.setRepeatMode(1);
            rotateAnimation.setRepeatCount(-1);
            this.f14074k.setAnimation(rotateAnimation);
            this.f14074k.setVisibility(0);
        }
    }

    @Override // V3.F
    public final void n0(ContentValues contentValues) {
        this.f14077n = contentValues;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        if (Z.a.f().g("first_show_dolly_zoom", true)) {
            InterfaceC1065d0.impl().ifPresent(new C0727t(26));
            e0.q qVarF = Z.a.f();
            qVarF.f();
            qVarF.m("first_show_dolly_zoom", false);
            qVarF.b();
        }
    }

    @Override // V3.Y
    @JacocoForceIgnore
    public final boolean onBackEvent(int i10) {
        boolean z4;
        Log.d(this.TAG, "hideExitDialog", new Object[0]);
        DialogFragment dialogFragment = (DialogFragment) getParentFragmentManager().findFragmentByTag("tag_dialog_fragment_exit");
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
            this.f14071h0 = false;
            rf(true, true);
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            return true;
        }
        Log.d(this.TAG, "hideShareSheet", new Object[0]);
        DialogFragment dialogFragment2 = (DialogFragment) getParentFragmentManager().findFragmentByTag("tag_dialog_fragment_share");
        if (dialogFragment2 == null) {
            return false;
        }
        dialogFragment2.dismissAllowingStateLoss();
        this.f14071h0 = false;
        return true;
    }

    @Override // V3.F
    public final void onBackPressed() {
        Log.d(this.TAG, "onBackPressed mStatus:" + this.f14065e0, new Object[0]);
        int i10 = this.f14065e0;
        if (i10 == 0 || i10 == 1 || i10 == 2) {
            We();
        } else {
            if (i10 != 3) {
                return;
            }
            Af();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f14074k.getVisibility() == 0 || this.f14075l.getVisibility() == 0) {
            Log.w(this.TAG, "ignore onClick, progress show " + this.f14074k.getVisibility(), new Object[0]);
            return;
        }
        if (view.getId() != R.id.live_share_item && this.f14071h0) {
            Log.w(this.TAG, "ignore onClick, dialog show", new Object[0]);
        }
        switch (view.getId()) {
            case R.id.dolly_zoom_give_up_to_preview /* 2131427932 */:
                Af();
                break;
            case R.id.dolly_zoom_preview_texture_video /* 2131427935 */:
                if (!this.f14063c0) {
                    ke();
                }
                break;
            case R.id.dolly_zoom_resume_play /* 2131427938 */:
                if (this.f14063c0 && !this.f14061b0) {
                    this.f14063c0 = false;
                    this.f14061b0 = true;
                    this.f14056W.setClearSurface(false);
                    String str = this.f14078o;
                    if (str != null) {
                        this.f14056W.setVideoPath(str);
                    }
                    this.f14056W.f16651m.obtainMessage(1, "fromResume").sendToTarget();
                    this.f14057Y.setVisibility(8);
                    this.f14058Z.setVisibility(8);
                    break;
                }
                break;
            case R.id.dolly_zoom_save_and_share /* 2131427940 */:
                if (this.f14079p == null || this.f14078o == null) {
                    this.f14076m = true;
                    ie(true);
                } else {
                    Cf();
                }
                break;
            case R.id.dolly_zoom_save_button /* 2131427941 */:
                ie(false);
                break;
            case R.id.live_share_item /* 2131428511 */:
                Log.d(this.TAG, "onClick: live_share_item", new Object[0]);
                Log.d(this.TAG, "hideShareSheet", new Object[0]);
                DialogFragment dialogFragment = (DialogFragment) getParentFragmentManager().findFragmentByTag("tag_dialog_fragment_share");
                if (dialogFragment != null) {
                    dialogFragment.dismissAllowingStateLoss();
                    this.f14071h0 = false;
                }
                ActivityInfo activityInfo = ((ResolveInfo) view.getTag()).activityInfo;
                C1111a.e(activityInfo.packageName, activityInfo.name, getContext(), this.f14079p, this.f14078o, true);
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        Log.d(this.TAG, "onCreate", new Object[0]);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.f14059a.removeCallbacks(this.b);
        if (this.f14059a.getVisibility() == 0) {
            this.f14059a.setVisibility(8);
        }
        super.onDestroy();
        ImageView imageView = this.f14074k;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        int i10;
        Log.d(this.TAG, "onPause", new Object[0]);
        super.onPause();
        this.f14081r = true;
        Log.d(this.TAG, "hideExitDialog", new Object[0]);
        DialogFragment dialogFragment = (DialogFragment) getParentFragmentManager().findFragmentByTag("tag_dialog_fragment_exit");
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
            this.f14071h0 = false;
            rf(true, true);
        }
        Log.d(this.TAG, "hideShareSheet", new Object[0]);
        DialogFragment dialogFragment2 = (DialogFragment) getParentFragmentManager().findFragmentByTag("tag_dialog_fragment_share");
        if (dialogFragment2 != null) {
            dialogFragment2.dismissAllowingStateLoss();
            this.f14071h0 = false;
        }
        if (this.f14065e0 == 4) {
            We();
        }
        if (!this.f14063c0) {
            ke();
        }
        FragmentActivity activity = getActivity();
        if (activity == null || (i10 = this.f14067f0) == -1) {
            return;
        }
        activity.setVolumeControlStream(i10);
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        Log.d(this.TAG, "onResume mStatus:" + this.f14065e0, new Object[0]);
        super.onResume();
        this.f14081r = false;
        if (this.f14065e0 == 3) {
            return;
        }
        boolean z4 = !C3294f.z() || C3294f.f28108n;
        int i10 = this.f14065e0;
        if (i10 != 1 && i10 != 3) {
            b0(z4);
        }
        E e = (E) g.a.f8386a.c(E.class);
        if (e != null) {
            e.onFragmentResume();
        }
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapClick() {
        Log.d(this.TAG, "onSnapClick", new Object[0]);
        if (this.f14074k.getVisibility() == 0 || this.f14075l.getVisibility() == 0) {
            Log.d(this.TAG, "onSnapClick ignore click case 1", new Object[0]);
            return;
        }
        if (this.f14071h0) {
            Log.d(this.TAG, "onSnapClick ignore click case 2", new Object[0]);
            return;
        }
        Camera camera = (Camera) getContext();
        if (camera == null) {
            return;
        }
        J j10 = camera.Si().f18266i;
        if (j10 != null && j10.getUserEventMgr().isIgnoreTouchEvent() && !j10.getCameraManager().i0()) {
            Log.d(this.TAG, "onSnapClick ignore click case 3", new Object[0]);
            return;
        }
        if (this.f14073j.getVisibility() == 0) {
            Log.d(this.TAG, "onSnapClick performClick mSaveButton", new Object[0]);
            this.f14073j.performClick();
        } else if (this.f14064d0) {
            Log.d(this.TAG, "onSnapClick ignore click case 4", new Object[0]);
        } else {
            InterfaceC1088p.impl().ifPresent(new T0(this, 7));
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

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        this.mCurrentMode = i10;
        this.mResetType = i11;
        Log.d(this.TAG, "provideAnimateElement mCurrentMode " + this.mCurrentMode + ", mIsPendingShowComposeResult " + this.f14064d0, new Object[0]);
        if (this.mCurrentMode != 189) {
            this.f14082s.setVisibility(8);
            this.f14073j.setVisibility(8);
        } else if (this.f14064d0) {
            this.f14064d0 = false;
            Log.d(this.TAG, "provideAnimateElement restore ui", new Object[0]);
            b0(false);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((g) fVar).a(F.class, this);
        registerBackStack(this);
    }

    public final void rf(boolean z4, boolean z7) {
        Log.d(this.TAG, O.b("setSnapButtonEnable ", z4), new Object[0]);
        CameraSnapView cameraSnapView = this.f14068g;
        if (cameraSnapView != null) {
            cameraSnapView.setSnapClickEnable(z4);
            this.f14068g.setEnabled(z4);
            if (z4 || z7) {
                this.f14068g.setAlpha(z4 ? 1.0f : 0.5f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void sf() {
        ObjectAnimator objectAnimatorOfFloat;
        if (this.f14082s.getVisibility() != 0) {
            int height = this.f14082s.getHeight();
            if (height == 0) {
                height = getResources().getDimensionPixelSize(R.dimen.bic);
            }
            if (C3294f.f28108n) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                objectAnimatorOfFloat = C3593b.T() ? ObjectAnimator.ofFloat(this.f14082s, "translationY", (-height) / 5, 0.0f) : ObjectAnimator.ofFloat(this.f14082s, "translationX", height, 0.0f);
            }
            objectAnimatorOfFloat.setDuration(600L);
            objectAnimatorOfFloat.setInterpolator(new Z1.a());
            objectAnimatorOfFloat.start();
            this.f14082s.setVisibility(0);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(F.class, this);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14062c.getLayoutParams();
        boolean z4 = C3294f.f28108n;
        boolean z7 = C3294f.z();
        this.f14059a.setVisibility(8);
        if (!z7) {
            marginLayoutParams.setMarginStart(C3290b.v());
            marginLayoutParams.setMarginEnd(C3290b.u());
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
        marginLayoutParams2.topMargin = C3290b.H();
        marginLayoutParams2.height = C3290b.E();
        Rect rectP = C3290b.p(1);
        int i10 = rectP.top;
        rectP.height();
        float f10 = z4 ? 0 : 90;
        ViewCompat.setRotation(this.f14068g, f10);
        ViewCompat.setRotation(this.f14070h, f10);
        ViewCompat.setRotation(this.f14072i, f10);
        ViewCompat.setRotation(this.f14073j, f10);
        ViewCompat.setRotation(this.f14082s, z7 ? 0.0f : 90.0f);
        ViewCompat.setRotation(this.f14057Y, f10);
        ViewCompat.setRotation(this.f14059a, f10);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14080q.getLayoutParams();
        layoutParams.topMargin = androidx.appcompat.widget.a.b(C3294f.f28100f, C3294f.f28101g, 2, getContext().getResources().getDimensionPixelSize(R.dimen.dx8));
        this.f14080q.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.f14066f.getLayoutParams();
        if (z7) {
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                layoutParams2.gravity = GravityCompat.END;
                this.d.setBackgroundResource(R.color.transparent);
                layoutParams2.width = C3290b.C();
                layoutParams2.setMarginEnd(C3290b.B());
                layoutParams2.setMarginStart(C3294f.f28102h - layoutParams2.width);
                int fatAlignHorizontal = getFatAlignHorizontal();
                alignSnapBottom(fatAlignHorizontal, this.f14070h);
                alignSnapTop(fatAlignHorizontal, this.f14072i, this.f14075l);
                C1504h.f(!C3294f.f28108n, this.f14070h, this.f14072i, this.f14075l, this.f14057Y);
                return;
            }
        }
        layoutParams2.gravity = 80;
        this.d.setBackgroundResource(R.color.black);
        layoutParams2.height = C3290b.i();
        marginLayoutParams3.height = Math.round(C3290b.h() * 0.7f);
        marginLayoutParams3.bottomMargin = C3290b.j();
        marginLayoutParams3.topMargin = Math.round(C3290b.h() * 0.3f);
        if (C3290b.f()) {
            boolean z11 = C3593b.f29847h;
            C3593b.C0436b.f29857a.k0();
        }
        r5.c.d(getContext(), this.f14070h);
        r5.c.e(getContext(), this.f14072i, this.f14075l);
        C1504h.f(false, this.f14070h, this.f14072i, this.f14075l, this.f14057Y);
    }
}
