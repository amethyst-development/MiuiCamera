package com.android.camera.fragment.clone;

import A.C0548d1;
import A.C0592m0;
import A.C0628t2;
import A.H0;
import A.H1;
import A.H2;
import A.N2;
import A.O;
import A.RunnableC0567h0;
import A.RunnableC0650y;
import A.S3;
import A.Z;
import A.Z2;
import A3.C0671c2;
import A3.C0736w;
import A3.C0742y;
import Ib.i;
import S3.f;
import S3.g;
import V1.v;
import V3.A;
import V3.InterfaceC1065d0;
import V3.InterfaceC1088p;
import V3.InterfaceC1105y;
import V3.InterfaceC1107z;
import V3.P0;
import V3.Y;
import V3.e1;
import V3.i1;
import W1.k;
import X.d;
import Xb.C1111a;
import Xb.I;
import Xb.u;
import android.animation.ObjectAnimator;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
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
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.C1504h;
import com.android.camera.fragment.clone.DoubleSlideSeekBar;
import com.android.camera.fragment.clone.FragmentCloneProcess;
import com.android.camera.fragment.dialog.RotatableDialogFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.J;
import com.android.camera.ui.CameraSnapView;
import com.android.camera.ui.ScrollTextview;
import com.android.camera.ui.j0;
import com.xiaomi.fenshen.FenShenCam;
import com.xiaomi.microfilm.vlog.vv.VVShareAdapter;
import com.xiaomi.microfilm.vlog.vv.page.PageIndicatorView;
import com.xiaomi.microfilm.vlog.vv.page.PagerGridLayoutManager;
import com.xiaomi.microfilm.vlog.vv.page.PagerGridSnapHelper;
import e0.q;
import f0.v0;
import io.reactivex.Completable;
import java.util.LinkedHashMap;
import java.util.List;
import l5.C2882b;
import l5.p;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentCloneProcess extends BaseFragment implements View.OnClickListener, Y, A, j0 {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public View f13865V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public ScrollTextview f13866W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public TextView f13867Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public View f13868Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public RecyclerView f13870a0;
    public View b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public PagerGridSnapHelper f13871b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f13872c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public PageIndicatorView f13873c0;
    public View d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public VVShareAdapter f13874d0;
    public FrameLayout e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public FenShenCam.Mode f13875e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FrameLayout f13876f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f13877f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CameraSnapView f13878g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f13880h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f13881h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageView f13882i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f13883i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageView f13884j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f13885j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f13886k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public k f13887k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f13888l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public GestureDetector f13889l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LottieAnimationView f13890m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ImageView f13892n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f13893n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ProgressBar f13894o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ImageView f13896p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f13897q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f13898r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ContentValues f13899s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f13900t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Uri f13901u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f13902w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TextView f13903x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TextView f13904y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f13869a = new a();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f13879g0 = -1;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f13891m0 = false;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final b f13895o0 = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        @JacocoForceIgnore
        public final void run() {
            FragmentCloneProcess.this.b.setVisibility(0);
        }
    }

    public class b extends GestureDetector.SimpleOnGestureListener {
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            InterfaceC1105y interfaceC1105yA = InterfaceC1105y.a();
            return interfaceC1105yA != null && interfaceC1105yA.onTouchDown(motionEvent.getX(), motionEvent.getY());
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            InterfaceC1105y interfaceC1105yA = InterfaceC1105y.a();
            return interfaceC1105yA != null && interfaceC1105yA.onScroll(motionEvent, motionEvent2, f10, f11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            InterfaceC1105y interfaceC1105yA = InterfaceC1105y.a();
            return interfaceC1105yA != null && interfaceC1105yA.onTapUp(motionEvent.getX(), motionEvent.getY());
        }
    }

    public class c implements PagerGridLayoutManager.a {
        public c() {
        }

        @Override // com.xiaomi.microfilm.vlog.vv.page.PagerGridLayoutManager.a
        public final void a(int i10) {
            FragmentCloneProcess.this.f13873c0.setSelectedPage(i10);
        }
    }

    public static /* synthetic */ void Ac(FragmentCloneProcess fragmentCloneProcess, boolean z4, InterfaceC1105y interfaceC1105y) {
        Log.d(fragmentCloneProcess.TAG, "onSaveButtonClick", new Object[0]);
        fragmentCloneProcess.b.postDelayed(fragmentCloneProcess.f13869a, d.f9967a);
        fragmentCloneProcess.f13881h0 = true;
        if (!fragmentCloneProcess.f13897q) {
            fragmentCloneProcess.ie(false);
        }
        if (z4) {
            fragmentCloneProcess.f13882i.setVisibility(8);
            fragmentCloneProcess.f13894o.setVisibility(0);
        } else {
            fragmentCloneProcess.f13890m.setVisibility(8);
            fragmentCloneProcess.vi(true);
        }
        interfaceC1105y.onSaveClicked();
    }

    public static void Gd(View view) {
        if (view.getVisibility() != 0) {
            Completable.create(new O.a(view)).subscribe();
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportDisplayThin", type = 0)
    public static void ke(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i10 = marginLayoutParams.height;
        if (i10 > 0) {
            marginLayoutParams.height = (int) (i10 * 0.85f);
        }
        marginLayoutParams.setMarginStart((int) (marginLayoutParams.getMarginStart() * 0.85f));
        marginLayoutParams.setMarginEnd((int) (marginLayoutParams.getMarginEnd() * 0.85f));
        marginLayoutParams.topMargin = (int) (marginLayoutParams.topMargin * 0.85f);
        marginLayoutParams.bottomMargin = (int) (marginLayoutParams.bottomMargin * 0.85f);
    }

    public static void ud(FragmentCloneProcess fragmentCloneProcess, boolean z4) {
        LogU.i(fragmentCloneProcess.TAG, "showExitConfirm onClick positive");
        if (z4) {
            fragmentCloneProcess.ie(true);
            g.a.f8386a.d(InterfaceC1105y.class).ifPresent(new Qc.c(6));
            fragmentCloneProcess.ri();
        } else {
            fragmentCloneProcess.H7(fragmentCloneProcess.f13875e0.name(), false);
            g gVar = g.a.f8386a;
            gVar.d(InterfaceC1105y.class).ifPresent(new v(2));
            gVar.d(P0.class).ifPresent(new i1(2));
        }
    }

    public static void yi(boolean z4) {
        e1.impl().ifPresent(new C0548d1(z4, 5));
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void Af() {
        if (C3294f.z()) {
            int i10 = com.android.camera.data.data.v.f().top;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13865V.getLayoutParams();
            layoutParams.topMargin = i10;
            this.f13865V.setLayoutParams(layoutParams);
        }
    }

    public final void Ai(View view, int i10, int i11, int i12) {
        if (C3294f.f28108n) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                if (view.getVisibility() != 0) {
                    Rect rectP = C3290b.p(1);
                    Context context = getContext();
                    if (context != null) {
                        Resources resources = context.getResources();
                        int iHeight = rectP.height() - i11;
                        if (Z.a.g().f20607j) {
                            i12 += resources.getDimensionPixelOffset(R.dimen.bif);
                        }
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                        layoutParams.gravity = 1;
                        layoutParams.topMargin = iHeight - i12;
                        Gd(view);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (view.getVisibility() != 0) {
            Rect rectF = com.android.camera.data.data.v.f();
            Context context2 = getContext();
            if (context2 != null) {
                Resources resources2 = context2.getResources();
                DisplayMetrics displayMetrics = resources2.getDisplayMetrics();
                int i13 = i11 / 2;
                int iHeight2 = ((rectF.height() / 2) + rectF.top) - i13;
                if (Z.a.g().f20607j) {
                    i12 += resources2.getDimensionPixelOffset(R.dimen.bif);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (I.b(context2)) {
                    layoutParams2.width = i10;
                    layoutParams2.rightMargin = ((i10 / 2) - i13) + ((displayMetrics.widthPixels - i10) - i12);
                } else {
                    layoutParams2.leftMargin = i12 - ((i10 / 2) - i13);
                }
                layoutParams2.topMargin = iHeight2;
                Gd(view);
            }
        }
    }

    public void Bi() {
        yi(true);
        this.f13904y.setVisibility(8);
    }

    public void Cf(FenShenCam.Mode mode) {
        this.mCurrentMode = 185;
        this.f13875e0 = mode;
        Log.d(this.TAG, "initShutterButton " + mode, new Object[0]);
        if (mode == FenShenCam.Mode.VIDEO || mode == FenShenCam.Mode.MCOPY) {
            ui(this.mCurrentMode);
            r5.c.p(this.f13878g.getCameraSnapAnimateDrawable(), false, false);
        } else {
            ui(252);
            C2882b cameraSnapAnimateDrawable = this.f13878g.getCameraSnapAnimateDrawable();
            boolean zD0 = o.d0(this.mCurrentMode);
            r5.c.p(cameraSnapAnimateDrawable, zD0, zD0);
        }
    }

    public final void Ci() {
        this.f13897q = false;
        if (this.f13902w) {
            return;
        }
        Log.d(this.TAG, "showShareSheet " + this.f13900t, new Object[0]);
        Intent intentA = C1111a.a(this.f13901u, Eg());
        PackageManager packageManager = getContext().getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intentA, 65536);
        if (listQueryIntentActivities == null || listQueryIntentActivities.isEmpty()) {
            Log.d(this.TAG, "no IntentActivities", new Object[0]);
            return;
        }
        if (this.f13874d0 == null && C3290b.f()) {
            ke(this.f13868Z);
            ke(this.f13870a0);
            ke(this.f13873c0);
        }
        int i10 = this.f13870a0.getLayoutParams().width / 4;
        VVShareAdapter vVShareAdapter = this.f13874d0;
        if (vVShareAdapter == null || vVShareAdapter.f18963a.size() != listQueryIntentActivities.size()) {
            this.f13874d0 = new VVShareAdapter(getContext(), packageManager, listQueryIntentActivities, this, i10);
            PagerGridLayoutManager pagerGridLayoutManager = new PagerGridLayoutManager();
            pagerGridLayoutManager.f19016s = new c();
            int iCeil = (int) Math.ceil(listQueryIntentActivities.size() / 8.0f);
            this.f13873c0.a(iCeil);
            if (iCeil <= 1) {
                this.f13873c0.setVisibility(8);
            } else {
                this.f13873c0.setVisibility(0);
            }
            if (this.f13871b0 == null) {
                this.f13871b0 = new PagerGridSnapHelper();
                this.f13870a0.setLayoutManager(pagerGridLayoutManager);
                this.f13871b0.attachToRecyclerView(this.f13870a0);
            }
            this.f13870a0.setAdapter(this.f13874d0);
        } else {
            VVShareAdapter vVShareAdapter2 = this.f13874d0;
            vVShareAdapter2.f18963a = listQueryIntentActivities;
            vVShareAdapter2.notifyDataSetChanged();
        }
        int i11 = C3294f.f28108n ? 0 : 90;
        RotatableDialogFragment rotatableDialogFragment = new RotatableDialogFragment(getContext(), this.f13868Z, null, new S3(this, 15), new RunnableC0567h0(this, 13));
        rotatableDialogFragment.hb(i11, -1, -1, -1, R.string.gm_);
        rotatableDialogFragment.setDismissCallback(new Lc.b(3, this, rotatableDialogFragment));
        u.a(getParentFragmentManager(), rotatableDialogFragment, "tag_dialog_fragment_share");
        this.f13891m0 = true;
    }

    @Override // V3.A
    public final void Dc() {
        if (Z3.a.b()) {
            return;
        }
        Fi();
    }

    public final void Di() {
        this.f13904y.setTextSize(0, getContext().getResources().getDimensionPixelSize(R.dimen.bzy));
        Y.d dVar = Y.d.f10231c;
        Drawable drawable = getContext().getDrawable(R.drawable.clone_textview_corner_bg_cv);
        int iX = o.x();
        dVar.getClass();
        this.f13904y.setBackground(Y.d.b(drawable, iX));
    }

    public boolean Eg() {
        FenShenCam.Mode mode = this.f13875e0;
        return mode == FenShenCam.Mode.VIDEO || mode == FenShenCam.Mode.MCOPY;
    }

    public void Ei() {
        FenShenCam.Mode mode = this.f13875e0;
        if (mode == FenShenCam.Mode.VIDEO || mode == FenShenCam.Mode.MCOPY) {
            p4(true);
            return;
        }
        if (mode == FenShenCam.Mode.PHOTO) {
            C2882b c2882b = this.f13878g.d;
            p pVar = c2882b.f23658f;
            if (pVar.f22350i != 0) {
                pVar.e = 8;
                c2882b.invalidateSelf();
            }
            this.f13878g.c();
            wi(false, false);
            vi(true);
        }
    }

    public void Fh(InterfaceC1088p interfaceC1088p) {
        if (this.mCurrentMode != 185) {
            return;
        }
        interfaceC1088p.onShutterButtonClick(10);
    }

    public final void Fi() {
        this.f13893n0 = false;
        Log.d(this.TAG, "updateUiOnOrientationChanged isLandScape = " + Yf(this.f13893n0), new Object[0]);
        if (this.f13887k0 != k.f9775a || this.f13878g.getVisibility() != 0) {
            Log.d(this.TAG, "ignore updateUiOnOrientationChanged when not capturing", new Object[0]);
            return;
        }
        if (!Yf(this.f13893n0)) {
            this.f13903x.setVisibility(0);
            this.f13904y.setVisibility(8);
            wi(false, true);
            return;
        }
        this.f13903x.setVisibility(8);
        if (this.f13904y.getTag() instanceof Boolean) {
            ((Boolean) this.f13904y.getTag()).getClass();
            Di();
        }
        if (!TextUtils.isEmpty(this.f13904y.getText())) {
            zi();
        }
        wi(true, true);
    }

    @Override // V3.A
    public void H7(String str, boolean z4) {
        this.f13893n0 = true;
        if (str == null) {
            Log.e(this.TAG, "prepare:mode is null ", new Object[0]);
            return;
        }
        Log.d(this.TAG, "prepare E " + str.toString() + ", isLandScape " + Yf(this.f13893n0) + ", keepCaptureHintShowing " + z4, new Object[0]);
        this.f13901u = null;
        this.f13900t = null;
        this.f13897q = false;
        if (this.mResetType != 4 && !z4) {
            int i10 = this.mCurrentMode;
            InterfaceC1065d0.impl().ifPresent(new W1.d(this, (i10 == 185 || i10 == 210) ? false : true, 0));
        }
        sf();
        rf("tag_dialog_fragment_exit");
        this.f13872c.setVisibility(0);
        this.f13878g.setVisibility(0);
        Cf(FenShenCam.Mode.valueOf(str));
        vi(false);
        this.f13894o.setVisibility(8);
        this.f13882i.setVisibility(8);
        this.f13890m.setVisibility(8);
        this.f13888l.setVisibility(8);
        this.f13880h.setVisibility(8);
        this.f13884j.setVisibility(8);
        this.f13886k.setVisibility(8);
        this.f13866W.setVisibility(8);
        mf();
        if (!z4) {
            this.f13904y.setText("");
            this.f13904y.setVisibility(8);
        }
        ie(true);
        yi(true);
        this.f13883i0 = false;
        this.f13898r = false;
        if (Yf(this.f13893n0)) {
            this.f13903x.setVisibility(8);
            wi(true, true);
        } else {
            this.f13903x.setVisibility(0);
            wi(false, true);
        }
        Log.d(this.TAG, "prepare X " + str.toString(), new Object[0]);
        this.f13887k0 = k.f9775a;
    }

    @Override // V3.A
    @JacocoForceIgnore
    public void H8(float f10) {
    }

    @Override // V3.A
    public void I(int i10, boolean z4) {
        if (this.f13881h0) {
            this.b.setVisibility(8);
            this.b.removeCallbacks(this.f13869a);
            this.f13881h0 = false;
        }
        if (this.f13902w && i10 == R.string.fak) {
            Log.w(this.TAG, "ignore updateCaptureMessage, paused", new Object[0]);
            return;
        }
        if (this.f13875e0 == FenShenCam.Mode.MCOPY && i10 == R.string.fai) {
            return;
        }
        if (!isAdded()) {
            Log.w(this.TAG, "ignore updateCaptureMessage, fragment not added", new Object[0]);
            return;
        }
        this.f13898r = true;
        if (!Yf(this.f13893n0)) {
            this.f13904y.setTag(Boolean.valueOf(z4));
            this.f13904y.setText(i10);
            return;
        }
        this.f13904y.setTag(Boolean.valueOf(z4));
        Di();
        Af();
        this.f13904y.setText(i10);
        zi();
    }

    @Override // V3.A
    public final void L7() {
        if (this.f13896p.getVisibility() != 0) {
            this.f13896p.setVisibility(0);
        }
    }

    @Override // V3.A
    public final void N(boolean z4) {
        int i10 = 1;
        if (this.mCurrentMode == 185) {
            i iVar = new i();
            iVar.f3746a = "key_clone";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c("value_clone_play_" + W1.c.f9761a, "attr_operate_state");
            iVar.d();
        }
        if (this.f13883i0 || this.f13887k0 != k.f9775a) {
            Log.w(this.TAG, "stopCaptureToPreviewResult ignore", new Object[0]);
            return;
        }
        Log.d("stopCaptureToPreviewResult", "stopCaptureToPreviewResult", new Object[0]);
        this.f13887k0 = k.b;
        if (!z4 && !this.f13898r) {
            this.f13904y.setVisibility(8);
        }
        this.f13903x.setVisibility(8);
        g.a.f8386a.d(InterfaceC1105y.class).ifPresent(new Vc.a(i10));
        this.f13883i0 = true;
        Ei();
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.d()) {
            if (this.f13904y.getVisibility() == 0) {
                this.f13898r = true;
                this.f13904y.postDelayed(new Z(this, 11), 700L);
            } else {
                Z2.b(getDegree(), 0, getActivity());
            }
        }
    }

    @Override // V3.A
    @JacocoForceIgnore
    public void Na() {
    }

    @Override // V3.A
    public final boolean Ob() {
        return this.f13875e0 == FenShenCam.Mode.PHOTO;
    }

    @Override // V3.A
    public final void Q3() {
        this.f13887k0 = k.b;
        Log.d(this.TAG, "resumeCaptureStateCompose", new Object[0]);
        showStopAndCancel();
        Ei();
    }

    @Override // V3.A
    @JacocoForceIgnore
    public void Q8() {
    }

    public void Td() {
        if (this.mCurrentMode != 185) {
            y();
        }
    }

    @Override // V3.A
    public final void U(Uri uri) {
        Log.d(this.TAG, N2.d(uri, "onSaveFinish "), new Object[0]);
        this.b.setVisibility(8);
        this.b.removeCallbacks(this.f13869a);
        this.f13881h0 = false;
        this.f13901u = uri;
        zh(this.f13875e0, uri);
        if (!this.f13897q) {
            ri();
            return;
        }
        vi(false);
        this.f13894o.setVisibility(8);
        this.f13890m.setVisibility(0);
        this.f13890m.setEnabled(true);
        this.f13882i.setVisibility(0);
        Ci();
    }

    @Override // V3.A
    public final void U1() {
        View view = this.b;
        if (view != null) {
            view.removeCallbacks(this.f13869a);
        }
    }

    @Override // V3.A
    @JacocoForceIgnore
    public void V6() {
    }

    public int We() {
        FenShenCam.Mode mode = FenShenCam.Mode.PHOTO;
        return 10000;
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final boolean Yf(boolean z4) {
        if (!C3294f.z()) {
            int i10 = this.mCurrentMode;
            return ((i10 == 213 || i10 == 185) && z4) ? BaseFragment.isLandScape(getCameraMainViewModel().a().f5061i) : isLandScape();
        }
        Camera camera = (Camera) getContext();
        int i11 = camera != null ? camera.f11995o : 0;
        if (C3294f.f28108n) {
            return i11 == 90 || i11 == 270;
        }
        return false;
    }

    public void Zh() {
        if (this.mCurrentMode != 185) {
            this.f13903x.setVisibility(8);
            this.f13904y.setVisibility(8);
            this.f13890m.setVisibility(8);
            this.f13888l.setVisibility(8);
            this.f13878g.setVisibility(8);
            return;
        }
        if (this.f13883i0) {
            this.f13883i0 = false;
            if (this.f13875e0 != null) {
                Log.d(this.TAG, "provideAnimateElement restore ui", new Object[0]);
                H7(this.f13875e0.name(), false);
            }
        }
        Fi();
    }

    @Override // V3.A
    public final void a3(boolean z4) {
        this.f13885j0 = z4;
        if (Yf(true)) {
            wi(z4, true);
        }
    }

    public boolean ah(View view) {
        return false;
    }

    @Override // V3.A
    public void b() {
        Log.d(this.TAG, "processingResume", new Object[0]);
        this.f13903x.setVisibility(8);
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, true, false, false);
        bVarB.a();
        bVarB.d(We());
        this.f13878g.t(bVarB);
        if (C0628t2.f402f.d && Eg()) {
            this.f13878g.setContentDescription(getString(R.string.eu_));
        }
    }

    @Override // com.android.camera.ui.j0
    public final boolean blockSnap() {
        return false;
    }

    @Override // V3.A
    public void c() {
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, false, false, false);
        bVarB.a();
        this.f13878g.t(bVarB);
        if (C0628t2.f402f.d && isAdded()) {
            this.f13878g.announceForAccessibility(getString(R.string.eqg));
            this.f13878g.setContentDescription(getString(R.string.eu4));
        }
        yi(true);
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
        return Yf(this.f13893n0) && (cameraSnapView = this.f13878g) != null && cameraSnapView.isEnabled();
    }

    @Override // V3.A
    public final void d() {
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, true, false, false);
        bVarB.a();
        this.f13878g.l(bVarB);
        yi(false);
    }

    @Override // V3.A
    @JacocoForceIgnore
    public void d2() {
    }

    @Override // V3.A
    @JacocoForceIgnore
    public void e6() {
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return 1048563;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e_p;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentCloneProcess";
    }

    @Override // V3.A
    public final k getStatus() {
        return this.f13887k0;
    }

    public void ie(boolean z4) {
        e1 e1VarA = e1.a();
        if (e1VarA != null) {
            e1VarA.enableTopBarItem(z4, 164);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        this.f13872c = view;
        this.d = view.findViewById(R.id.clone_root);
        this.f13892n = (ImageView) view.findViewById(R.id.clone_snap_view_progress);
        this.f13894o = (ProgressBar) view.findViewById(R.id.clone_share_progress);
        this.f13878g = (CameraSnapView) view.findViewById(R.id.clone_shutter_button);
        this.b = view.findViewById(R.id.time_free_center);
        this.f13867Y = (TextView) view.findViewById(R.id.time_free_vv_stability_newTip);
        this.f13878g.setSnapListener(this);
        wi(false, true);
        ImageView imageView = (ImageView) view.findViewById(R.id.clone_give_up_to_preview);
        this.f13880h = imageView;
        imageView.setImageDrawable(getContext().getDrawable(R.drawable.ic_vector_close_cv));
        ImageView imageView2 = (ImageView) view.findViewById(R.id.clone_save_and_share);
        this.f13882i = imageView2;
        imageView2.setImageDrawable(getContext().getDrawable(R.drawable.ic_vector_share_cv));
        ImageView imageView3 = (ImageView) view.findViewById(R.id.clone_stop_capture);
        this.f13884j = imageView3;
        imageView3.setImageDrawable(C1504h.d(R.drawable.ic_next_step_cv, getContext(), R.drawable.ic_next_step_cv_bg));
        ImageView imageView4 = (ImageView) view.findViewById(R.id.clone_reset_edit);
        this.f13888l = imageView4;
        imageView4.setImageDrawable(C1504h.d(R.drawable.ic_vector_reload_cv, getContext(), R.drawable.ic_vector_reload_cv_bg));
        ScrollTextview scrollTextview = (ScrollTextview) view.findViewById(R.id.f_y);
        this.f13866W = scrollTextview;
        scrollTextview.setTypeface(null, 1);
        this.f13866W.setBackgroundResource(R.drawable.clone_adjust_corner_bg_cv);
        ImageView imageView5 = (ImageView) view.findViewById(R.id.clone_resume_play);
        this.f13896p = imageView5;
        imageView5.setImageDrawable(C1504h.d(R.drawable.ic_vector_play_cv, getContext(), R.drawable.ic_vector_play_cv_bg));
        ImageView imageView6 = (ImageView) view.findViewById(R.id.clone_cancel_capture);
        this.f13886k = imageView6;
        imageView6.setImageDrawable(getContext().getDrawable(R.drawable.ic_vector_close_cv));
        this.f13890m = (LottieAnimationView) view.findViewById(R.id.clone_save_button);
        this.f13903x = (TextView) view.findViewById(R.id.fah);
        this.f13865V = view.findViewById(R.id.clone_capture_hint_parent);
        Af();
        TextView textView = (TextView) view.findViewById(R.id.clone_capture_hint);
        this.f13904y = textView;
        textView.setTextSize(0, getContext().getResources().getDimensionPixelSize(R.dimen.bzy));
        Y.d dVar = Y.d.f10231c;
        Drawable drawable = getContext().getDrawable(R.drawable.clone_textview_corner_bg_cv);
        int iX = o.x();
        dVar.getClass();
        this.f13904y.setBackground(Y.d.b(drawable, iX));
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.efk, (ViewGroup) null);
        this.f13868Z = viewInflate;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.share_recyclerview);
        this.f13870a0 = recyclerView;
        recyclerView.setFocusable(false);
        this.f13873c0 = (PageIndicatorView) this.f13868Z.findViewById(R.id.share_recyclerview_indicator);
        this.f13878g.setOnClickListener(this);
        this.f13880h.setOnClickListener(this);
        this.f13882i.setOnClickListener(this);
        this.f13886k.setOnClickListener(this);
        this.f13884j.setOnClickListener(this);
        this.f13890m.setOnClickListener(this);
        this.f13888l.setOnClickListener(this);
        this.f13866W.setOnClickListener(this);
        this.f13896p.setOnClickListener(this);
        M.i.j(0.98f, this.f13886k, this.f13884j, this.f13880h, this.f13882i, this.f13888l, this.f13866W, this.f13896p);
        M.i.j(0.98f, this.f13890m);
        this.e = (FrameLayout) view.findViewById(R.id.vv_preview_bottom_action);
        this.f13876f = (FrameLayout) view.findViewById(R.id.vv_preview_bottom_parent);
        Td();
    }

    @Override // com.android.camera.ui.j0
    public final boolean isFeatureEnable() {
        return true;
    }

    @Override // V3.A
    @JacocoForceIgnore
    public void kb(float f10, float f11) {
    }

    @Override // V3.A
    @JacocoForceIgnore
    public void m3(DoubleSlideSeekBar.a aVar) {
    }

    public final void mf() {
        if (this.f13896p.getVisibility() != 8) {
            this.f13896p.setVisibility(8);
        }
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void mi() {
        View view = this.d;
        if (view == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams.getMarginStart() == C3290b.v() && marginLayoutParams.getMarginEnd() == C3290b.u()) {
            return;
        }
        if (C3294f.z()) {
            boolean z4 = C3294f.f28108n;
            marginLayoutParams.topMargin = z4 ? C3290b.G() : C3290b.v();
            marginLayoutParams.bottomMargin = z4 ? C3290b.i() : C3290b.u();
        } else {
            marginLayoutParams.setMarginStart(C3290b.v());
            marginLayoutParams.setMarginEnd(C3290b.u());
        }
        this.d.setLayoutParams(marginLayoutParams);
    }

    @Override // V3.A
    public final void n0(ContentValues contentValues) {
        this.f13899s = contentValues;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        if (this.f13877f0) {
            this.f13877f0 = false;
            ri();
            return;
        }
        if (this.f13875e0 == FenShenCam.Mode.PHOTO && Z.a.f().g("first_show_clone_photo", true)) {
            InterfaceC1065d0.impl().ifPresent(new C0742y(26));
            q qVarF = Z.a.f();
            qVarF.f();
            qVarF.m("first_show_clone_photo", false);
            qVarF.b();
            return;
        }
        if (this.f13875e0 == FenShenCam.Mode.VIDEO && Z.a.f().g("first_show_clone_video", true)) {
            InterfaceC1065d0.impl().ifPresent(new C0742y(26));
            q qVarF2 = Z.a.f();
            qVarF2.f();
            qVarF2.m("first_show_clone_video", false);
            qVarF2.b();
            return;
        }
        if (this.f13875e0 == FenShenCam.Mode.MCOPY && Z.a.f().g("first_show_clone_freeze_frame", true)) {
            InterfaceC1065d0.impl().ifPresent(new C0742y(26));
            q qVarF3 = Z.a.f();
            qVarF3.f();
            qVarF3.m("first_show_clone_freeze_frame", false);
            qVarF3.b();
        }
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        return rf("tag_dialog_fragment_exit") || sf();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        if (this.f13892n.getVisibility() == 0 || this.f13894o.getVisibility() == 0) {
            Log.w(this.TAG, "ignore onClick, progress show " + this.f13892n.getVisibility(), new Object[0]);
            return;
        }
        if (view.getId() != R.id.live_share_item && this.f13891m0) {
            Log.w(this.TAG, "ignore onClick, dialog show", new Object[0]);
        }
        if (this.f13872c.getVisibility() != 0) {
            Log.w(this.TAG, "ignore onClick, rootView hidden", new Object[0]);
            return;
        }
        if (ah(view)) {
            return;
        }
        switch (view.getId()) {
            case R.id.f_y /* 2131427711 */:
                LogU.i(this.TAG, "onClick: clone_adjust");
                mf();
                InterfaceC1105y interfaceC1105yA = InterfaceC1105y.a();
                if (interfaceC1105yA != null) {
                    interfaceC1105yA.onAdjustClicked();
                }
                if (this.f13887k0 != k.d) {
                    Log.w(this.TAG, "showResetAndSaveEdit ignore, not stop", new Object[0]);
                } else {
                    Log.d(this.TAG, "showResetAndSaveEdit", new Object[0]);
                    this.f13887k0 = k.f9776c;
                    this.f13878g.b();
                    this.f13878g.c();
                    C2882b c2882b = this.f13878g.d;
                    c2882b.f23658f.e = 8;
                    c2882b.invalidateSelf();
                    O.a.d(this.f13888l);
                    this.f13904y.setVisibility(0);
                    this.f13904y.setText(R.string.fa1);
                    ImageView imageView = this.f13882i;
                    if (imageView.getVisibility() == 0) {
                        Completable.create(new O.b(imageView)).subscribe();
                    }
                    this.f13866W.setVisibility(8);
                    yi(false);
                }
                str = "value_adjust_click";
                i iVar = new i();
                iVar.f3746a = "key_clone";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c(str, "attr_operate_state");
                iVar.d();
                break;
            case R.id.clone_cancel_capture /* 2131427712 */:
                LogU.i(this.TAG, "onClick: clone_cancel_capture");
                if (!this.f13883i0) {
                    ie(true);
                    InterfaceC1105y interfaceC1105yA2 = InterfaceC1105y.a();
                    if (interfaceC1105yA2 != null) {
                        interfaceC1105yA2.onCancelClicked();
                    }
                    H7(this.f13875e0.name(), false);
                    str = "value_clone_click_cancel";
                    i iVar2 = new i();
                    iVar2.f3746a = "key_clone";
                    Ib.g gVar2 = new Ib.g();
                    gVar2.f3742a = new LinkedHashMap();
                    gVar2.b = new LinkedHashMap();
                    gVar2.e = new LinkedHashMap();
                    iVar2.b = gVar2;
                    iVar2.c(str, "attr_operate_state");
                    iVar2.d();
                } else {
                    Log.w(this.TAG, "ignore cancel capture", new Object[0]);
                }
                break;
            case R.id.clone_give_up_to_preview /* 2131427715 */:
                LogU.i(this.TAG, "onClick: clone_give_up_to_preview, sIsEdit=" + FenShenCam.sIsEdit);
                if (FenShenCam.sIsEdit) {
                    InterfaceC1105y interfaceC1105yA3 = InterfaceC1105y.a();
                    if (interfaceC1105yA3 != null) {
                        interfaceC1105yA3.onGiveUpEditClicked();
                    }
                    p4(false);
                    str = "value_cancel_edit_click";
                } else {
                    vc(false);
                    str = "value_clone_click_giveup";
                }
                i iVar22 = new i();
                iVar22.f3746a = "key_clone";
                Ib.g gVar22 = new Ib.g();
                gVar22.f3742a = new LinkedHashMap();
                gVar22.b = new LinkedHashMap();
                gVar22.e = new LinkedHashMap();
                iVar22.b = gVar22;
                iVar22.c(str, "attr_operate_state");
                iVar22.d();
                break;
            case R.id.clone_reset_edit /* 2131427734 */:
                LogU.i(this.TAG, "onClick: clone_reset_edit");
                InterfaceC1105y interfaceC1105yA4 = InterfaceC1105y.a();
                if (interfaceC1105yA4 != null) {
                    interfaceC1105yA4.onResetEditClicked();
                }
                str = "value_reset_edit_click";
                i iVar222 = new i();
                iVar222.f3746a = "key_clone";
                Ib.g gVar222 = new Ib.g();
                gVar222.f3742a = new LinkedHashMap();
                gVar222.b = new LinkedHashMap();
                gVar222.e = new LinkedHashMap();
                iVar222.b = gVar222;
                iVar222.c(str, "attr_operate_state");
                iVar222.d();
                break;
            case R.id.clone_resume_play /* 2131427735 */:
                LogU.i(this.TAG, "onClick: clone_resume_play");
                mf();
                InterfaceC1105y interfaceC1105yA5 = InterfaceC1105y.a();
                if (interfaceC1105yA5 != null) {
                    interfaceC1105yA5.onPlayClicked();
                }
                str = null;
                i iVar2222 = new i();
                iVar2222.f3746a = "key_clone";
                Ib.g gVar2222 = new Ib.g();
                gVar2222.f3742a = new LinkedHashMap();
                gVar2222.b = new LinkedHashMap();
                gVar2222.e = new LinkedHashMap();
                iVar2222.b = gVar2222;
                iVar2222.c(str, "attr_operate_state");
                iVar2222.d();
                break;
            case R.id.clone_save_and_share /* 2131427737 */:
                LogU.i(this.TAG, "onClick: clone_save_and_share");
                if (this.f13901u == null || this.f13900t == null) {
                    this.f13897q = true;
                    yh(true);
                } else {
                    Ci();
                }
                str = "value_clone_click_share";
                i iVar22222 = new i();
                iVar22222.f3746a = "key_clone";
                Ib.g gVar22222 = new Ib.g();
                gVar22222.f3742a = new LinkedHashMap();
                gVar22222.b = new LinkedHashMap();
                gVar22222.e = new LinkedHashMap();
                iVar22222.b = gVar22222;
                iVar22222.c(str, "attr_operate_state");
                iVar22222.d();
                break;
            case R.id.clone_save_button /* 2131427738 */:
                LogU.i(this.TAG, "onClick: clone_save_button");
                if (!FenShenCam.sIsEdit) {
                    yh(false);
                    str = null;
                    i iVar222222 = new i();
                    iVar222222.f3746a = "key_clone";
                    Ib.g gVar222222 = new Ib.g();
                    gVar222222.f3742a = new LinkedHashMap();
                    gVar222222.b = new LinkedHashMap();
                    gVar222222.e = new LinkedHashMap();
                    iVar222222.b = gVar222222;
                    iVar222222.c(str, "attr_operate_state");
                    iVar222222.d();
                } else {
                    InterfaceC1105y interfaceC1105yA6 = InterfaceC1105y.a();
                    if (interfaceC1105yA6 != null) {
                        interfaceC1105yA6.onSaveEditClicked();
                    }
                    p4(true);
                    str = "value_save_edit_click";
                    i iVar2222222 = new i();
                    iVar2222222.f3746a = "key_clone";
                    Ib.g gVar2222222 = new Ib.g();
                    gVar2222222.f3742a = new LinkedHashMap();
                    gVar2222222.b = new LinkedHashMap();
                    gVar2222222.e = new LinkedHashMap();
                    iVar2222222.b = gVar2222222;
                    iVar2222222.c(str, "attr_operate_state");
                    iVar2222222.d();
                }
                break;
            case R.id.clone_stop_capture /* 2131427742 */:
                LogU.i(this.TAG, "onClick: clone_stop_capture");
                if (!this.f13883i0) {
                    N(false);
                    str = "value_clone_click_stop_capture";
                    i iVar22222222 = new i();
                    iVar22222222.f3746a = "key_clone";
                    Ib.g gVar22222222 = new Ib.g();
                    gVar22222222.f3742a = new LinkedHashMap();
                    gVar22222222.b = new LinkedHashMap();
                    gVar22222222.e = new LinkedHashMap();
                    iVar22222222.b = gVar22222222;
                    iVar22222222.c(str, "attr_operate_state");
                    iVar22222222.d();
                } else {
                    Log.w(this.TAG, "ignore stop capture", new Object[0]);
                }
                break;
            case R.id.live_share_item /* 2131428511 */:
                LogU.i(this.TAG, "onClick: live_share_item");
                sf();
                this.f13877f0 = true;
                ActivityInfo activityInfo = ((ResolveInfo) view.getTag()).activityInfo;
                C1111a.e(activityInfo.packageName, activityInfo.name, getContext(), this.f13901u, this.f13900t, Eg());
                str = null;
                i iVar222222222 = new i();
                iVar222222222.f3746a = "key_clone";
                Ib.g gVar222222222 = new Ib.g();
                gVar222222222.f3742a = new LinkedHashMap();
                gVar222222222.b = new LinkedHashMap();
                gVar222222222.e = new LinkedHashMap();
                iVar222222222.b = gVar222222222;
                iVar222222222.c(str, "attr_operate_state");
                iVar222222222.d();
                break;
            default:
                str = null;
                i iVar2222222222 = new i();
                iVar2222222222.f3746a = "key_clone";
                Ib.g gVar2222222222 = new Ib.g();
                gVar2222222222.f3742a = new LinkedHashMap();
                gVar2222222222.b = new LinkedHashMap();
                gVar2222222222.e = new LinkedHashMap();
                iVar2222222222.b = gVar2222222222;
                iVar2222222222.c(str, "attr_operate_state");
                iVar2222222222.d();
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        Log.d(this.TAG, "onCreate", new Object[0]);
        super.onCreate(bundle);
        GestureDetector gestureDetector = new GestureDetector(getContext(), this.f13895o0);
        this.f13889l0 = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.f13881h0 = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.b.removeCallbacks(this.f13869a);
        if (this.b.getVisibility() == 0) {
            this.b.setVisibility(8);
        }
        super.onDestroy();
        ImageView imageView = this.f13892n;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int i10;
        Log.d(this.TAG, "onPause", new Object[0]);
        super.onPause();
        this.f13902w = true;
        rf("tag_dialog_fragment_exit");
        sf();
        InterfaceC1107z interfaceC1107z = (InterfaceC1107z) g.a.f8386a.c(InterfaceC1107z.class);
        if (interfaceC1107z != null && interfaceC1107z.isShow()) {
            Log.d(this.TAG, "skip prepare when show choose dialog", new Object[0]);
            return;
        }
        FenShenCam.Mode mode = this.f13875e0;
        if (mode != null) {
            H7(mode.name(), false);
        }
        FragmentActivity activity = getActivity();
        if (activity == null || (i10 = this.f13879g0) == -1) {
            return;
        }
        activity.setVolumeControlStream(i10);
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        Log.d(this.TAG, "onResume", new Object[0]);
        super.onResume();
        this.f13902w = false;
        ti();
    }

    @Override // com.android.camera.ui.j0
    @JacocoForceIgnore
    public final void onSnapClick() {
        if (!isEnableClick()) {
            Log.w(this.TAG, "onSnapClick: disabled", new Object[0]);
            return;
        }
        if (this.f13892n.getVisibility() == 0 || this.f13894o.getVisibility() == 0) {
            Log.d(this.TAG, "onSnapClick ignore click case 1", new Object[0]);
            return;
        }
        if (this.f13891m0) {
            Log.d(this.TAG, "onSnapClick ignore click case 2", new Object[0]);
            return;
        }
        Camera camera = (Camera) getContext();
        if (camera == null) {
            Log.w(this.TAG, "onSnapClick: no context", new Object[0]);
            return;
        }
        J j10 = camera.Si().f18266i;
        if (j10 != null && j10.getUserEventMgr().isIgnoreTouchEvent() && !j10.getCameraManager().i0()) {
            Log.d(this.TAG, "onSnapClick ignore click case 3", new Object[0]);
            return;
        }
        if (this.f13890m.getVisibility() == 0) {
            Log.d(this.TAG, "onSnapClick performClick mSaveButton", new Object[0]);
            this.f13890m.performClick();
        } else if (this.f13883i0) {
            Log.d(this.TAG, "onSnapClick ignore click case 4", new Object[0]);
        } else {
            Log.d(this.TAG, "onSnapClick", new Object[0]);
            InterfaceC1088p.impl().ifPresent(new H2(this, 8));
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

    @Override // V3.A
    @JacocoForceIgnore
    public void onThumbnailResult(byte[] bArr, int i10, int i11, int i12) {
    }

    @Override // com.android.camera.ui.j0
    @JacocoForceIgnore
    public final void onTrackSnapMissTaken(long j10) {
    }

    @Override // com.android.camera.ui.j0
    @JacocoForceIgnore
    public final void onTrackSnapTaken(long j10) {
    }

    @Override // V3.A
    public final void p4(boolean z4) {
        k kVar = this.f13887k0;
        if (kVar != k.b && kVar != k.f9776c) {
            Log.w(this.TAG, "showSaveAndGiveUp ignore, not stop or edit", new Object[0]);
            return;
        }
        Log.d(this.TAG, O.b("showSaveAndGiveUp showSaveButtonAnimation ", z4), new Object[0]);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.f13879g0 = activity.getVolumeControlStream();
            activity.setVolumeControlStream(3);
            Log.d(this.TAG, "setVolumeControlStream 3", new Object[0]);
        }
        this.f13887k0 = k.d;
        this.f13878g.b();
        this.f13878g.c();
        C2882b c2882b = this.f13878g.d;
        c2882b.f23658f.e = 8;
        c2882b.invalidateSelf();
        P0 p02 = (P0) g.a.f8386a.c(P0.class);
        if (p02 != null) {
            p02.k7();
        }
        if (z4) {
            O.a.d(this.f13890m);
            this.f13890m.setScale(0.38f);
            this.f13890m.setVisibility(0);
            this.f13890m.setAnimation(R.raw.vv_save_cv);
            this.f13890m.playAnimation();
        }
        this.f13890m.setEnabled(true);
        if (this.f13875e0 == FenShenCam.Mode.MCOPY && FenShenCam.getCurrentSubjectCount() > 0) {
            xi();
        }
        this.f13884j.setVisibility(8);
        this.f13886k.setVisibility(8);
        this.f13888l.setVisibility(8);
        this.f13903x.setVisibility(8);
        vi(false);
        Bi();
        Gd(this.f13882i);
        Gd(this.f13880h);
        this.f13883i0 = false;
        wi(false, false);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        this.mCurrentMode = i10;
        this.mResetType = i11;
        Log.d(this.TAG, "provideAnimateElement mCurrentMode " + this.mCurrentMode + ", mIsPendingShowComposeResult " + this.f13883i0, new Object[0]);
        mi();
        Zh();
        if (i11 == 4) {
            InterfaceC1065d0.impl().ifPresent(new C0736w(this, 10));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        if (Z3.a.b()) {
            return;
        }
        Fi();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((g) fVar).a(A.class, this);
        registerBackStack(this);
    }

    public final boolean rf(String str) {
        DialogFragment dialogFragment = (DialogFragment) getParentFragmentManager().findFragmentByTag(str);
        if (dialogFragment == null) {
            return false;
        }
        dialogFragment.dismissAllowingStateLoss();
        this.f13891m0 = false;
        return true;
    }

    public final void ri() {
        Log.d(this.TAG, "resetToPreview", new Object[0]);
        si();
        if (this.f13892n.getVisibility() == 0) {
            vi(false);
        }
        if (this.f13894o.getVisibility() == 0) {
            this.f13894o.setVisibility(8);
        }
        int i10 = this.mCurrentMode;
        if (i10 == 213 || i10 == 185) {
            InterfaceC1088p.impl().ifPresent(new g5.c(3));
        }
    }

    public boolean sf() {
        return rf("tag_dialog_fragment_share");
    }

    @Override // V3.A
    public final void showStopAndCancel() {
        Log.d(this.TAG, "showFinishAndCancel", new Object[0]);
        Gd(this.f13884j);
        Gd(this.f13886k);
    }

    @JacocoForceIgnore
    public void si() {
    }

    public void ti() {
        FenShenCam.Mode mode = W1.c.f9761a;
        if (mode == null || this.mCurrentMode != 185) {
            return;
        }
        H7(mode.name(), true);
        InterfaceC1105y interfaceC1105yA = InterfaceC1105y.a();
        if (interfaceC1105yA != null) {
            interfaceC1105yA.onFragmentResume();
        }
    }

    @Override // V3.A
    @JacocoForceIgnore
    public void u7(int i10) {
    }

    public final void ui(int i10) {
        v0 v0VarB = v0.b(i10);
        v0VarB.e = C0671c2.l(i10, -1);
        v0VarB.d = C0671c2.o(i10);
        C0671c2.q(i10);
        v0VarB.e = 1;
        this.f13878g.setParameters(v0VarB);
        C2882b c2882b = this.f13878g.d;
        c2882b.f23657c.e = 0;
        c2882b.invalidateSelf();
        C2882b c2882b2 = this.f13878g.d;
        c2882b2.d.e = 0;
        c2882b2.invalidateSelf();
        C2882b c2882b3 = this.f13878g.d;
        c2882b3.f23658f.e = 0;
        c2882b3.invalidateSelf();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(A.class, this);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView(View view, @Nullable Bundle bundle) {
        int i10 = 1;
        mi();
        boolean z4 = C3294f.f28108n;
        Rect rectP = C3290b.p(1);
        int i11 = rectP.top;
        int iHeight = (i11 - ((C3294f.f28100f - i11) - rectP.height())) / 2;
        ((ViewGroup.MarginLayoutParams) this.f13903x.getLayoutParams()).topMargin = iHeight;
        ((ViewGroup.MarginLayoutParams) this.f13896p.getLayoutParams()).topMargin = iHeight;
        float f10 = z4 ? 0 : 90;
        ViewCompat.setRotation(this.f13878g, f10);
        ViewCompat.setRotation(this.f13880h, f10);
        ViewCompat.setRotation(this.f13882i, f10);
        ViewCompat.setRotation(this.f13890m, f10);
        ViewCompat.setRotation(this.f13884j, f10);
        ViewCompat.setRotation(this.f13886k, f10);
        ViewCompat.setRotation(this.f13903x, f10);
        ViewCompat.setRotation(this.f13904y, f10);
        ViewCompat.setRotation(this.f13888l, f10);
        ViewCompat.setRotation(this.b, f10);
        this.f13866W.setRotation(f10);
        ViewCompat.setRotation(this.f13896p, f10);
        ViewGroup viewGroup = (ViewGroup) this.f13872c;
        Log.d(this.TAG, "addViewForGestureRecognize: ", new Object[0]);
        View view2 = new View(viewGroup.getContext());
        view2.setOnTouchListener(new E2.d(this, i10));
        Rect rectP2 = C3290b.p(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rectP2.width(), rectP2.height());
        layoutParams.topMargin = C3290b.E() + C3290b.H();
        viewGroup.addView(view2, 0, layoutParams);
        this.b.setVisibility(8);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f13867Y.getLayoutParams();
        layoutParams2.topMargin = androidx.appcompat.widget.a.b(C3294f.f28100f, C3294f.f28101g, 2, getContext().getResources().getDimensionPixelSize(R.dimen.dx8));
        this.f13867Y.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f13876f.getLayoutParams();
        if (C3294f.z()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                layoutParams3.gravity = GravityCompat.END;
                layoutParams3.width = C3290b.C();
                layoutParams3.setMarginEnd(C3290b.B());
                layoutParams3.setMarginStart(C3294f.f28102h - layoutParams3.width);
                int fatAlignHorizontal = getFatAlignHorizontal();
                alignSnapBottom(fatAlignHorizontal, this.f13880h, this.f13886k);
                alignSnapTop(fatAlignHorizontal, this.f13882i, this.f13884j, this.f13894o, this.f13888l);
                C1504h.f(!C3294f.f28108n, this.f13880h, this.f13886k, this.f13882i, this.f13884j, this.f13894o, this.f13888l, this.f13896p);
                return;
            }
        }
        layoutParams3.gravity = 80;
        layoutParams3.height = C3290b.i();
        marginLayoutParams.height = Math.round(C3290b.h() * 0.7f);
        marginLayoutParams.bottomMargin = C3290b.j();
        marginLayoutParams.topMargin = Math.round(C3290b.h() * 0.3f);
        if (C3290b.f()) {
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.k0();
        }
        r5.c.d(getContext(), this.f13880h, this.f13886k);
        r5.c.e(getContext(), this.f13882i, this.f13884j, this.f13894o, this.f13888l);
        C1504h.f(false, this.f13880h, this.f13886k, this.f13882i, this.f13884j, this.f13894o, this.f13888l, this.f13896p);
    }

    @Override // V3.A
    public final void vc(final boolean z4) {
        ProgressBar progressBar;
        int i10;
        int i11;
        if (this.f13891m0) {
            return;
        }
        ImageView imageView = this.f13892n;
        if ((imageView != null && imageView.getVisibility() == 0) || ((progressBar = this.f13894o) != null && progressBar.getVisibility() == 0)) {
            Log.d(this.TAG, "ignore showExitConfirm, is processing", new Object[0]);
            return;
        }
        V1.A.i("showExitConfirm exitToModeList ", this.TAG, z4);
        if (z4) {
            i10 = R.string.fp4;
            i11 = R.string.fp3;
        } else {
            i10 = R.string.fan;
            i11 = R.string.fg5;
        }
        int i12 = i10;
        int i13 = i11;
        int i14 = C3294f.f28108n ? 0 : 90;
        RotatableDialogFragment rotatableDialogFragment = new RotatableDialogFragment(getContext(), null, new Runnable() { // from class: W1.e
            @Override // java.lang.Runnable
            public final void run() {
                FragmentCloneProcess.ud(this.f9764a, z4);
            }
        }, new H1(this, 10), new RunnableC0650y(this, 11));
        rotatableDialogFragment.hb(i14, i12, -1, i13, R.string.gm_);
        rotatableDialogFragment.setDismissCallback(new W1.f(this));
        u.a(getParentFragmentManager(), rotatableDialogFragment, "tag_dialog_fragment_exit");
        this.f13891m0 = true;
    }

    public final void vi(boolean z4) {
        if (z4 && this.f13892n.getVisibility() == 0) {
            return;
        }
        if (z4 || this.f13892n.getVisibility() == 0) {
            if (!z4) {
                this.f13892n.clearAnimation();
                this.f13892n.setVisibility(8);
                return;
            }
            Drawable drawableC = C1504h.c(this.f13878g, this.f13892n);
            if (drawableC != null) {
                this.f13892n.setImageDrawable(drawableC);
            }
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(getResources().getInteger(R.integer.e56));
            rotateAnimation.setInterpolator(new LinearInterpolator());
            rotateAnimation.setRepeatMode(1);
            rotateAnimation.setRepeatCount(-1);
            this.f13892n.setAnimation(rotateAnimation);
            this.f13892n.setVisibility(0);
        }
    }

    public final void wi(boolean z4, boolean z7) {
        if (z4 && (!Yf(this.f13893n0) || !this.f13885j0)) {
            Log.w(this.TAG, "setSnapButtonEnable ignore, is not landScape", new Object[0]);
            return;
        }
        Log.d(this.TAG, O.b("setSnapButtonEnable ", z4), new Object[0]);
        CameraSnapView cameraSnapView = this.f13878g;
        if (cameraSnapView != null) {
            cameraSnapView.setSnapClickEnable(z4);
            this.f13878g.setEnabled(z4);
            if (z4 || z7) {
                this.f13878g.setAlpha(z4 ? 1.0f : 0.5f);
            }
        }
    }

    @Override // V3.A
    public void x3() {
        if (FenShenCam.sIsEdit) {
            this.f13880h.callOnClick();
        } else {
            vc(true);
        }
    }

    public final void xi() {
        Context context = getContext();
        if (context != null) {
            this.f13866W.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            Resources resources = context.getResources();
            Ai(this.f13866W, this.f13866W.getMeasuredWidth(), resources.getDimensionPixelOffset(R.dimen.bi8), Z.a.g().f20607j ? resources.getDimensionPixelOffset(R.dimen.bi_) : resources.getDimensionPixelOffset(R.dimen.bi9));
        }
    }

    @Override // V3.A
    public final void y() {
        Log.d(this.TAG, "quit", new Object[0]);
        View view = this.f13872c;
        if (view != null) {
            view.setVisibility(8);
        }
        this.f13875e0 = null;
        InterfaceC1065d0.impl().ifPresent(new H0(this, 9));
        InterfaceC1065d0.impl().ifPresent(new C0592m0(this, 4));
    }

    public final void yh(boolean z4) {
        if (this.f13901u == null || this.f13900t == null) {
            g.a.f8386a.d(InterfaceC1105y.class).ifPresent(new W1.d(this, z4, 1));
        } else {
            ri();
        }
    }

    public void zh(FenShenCam.Mode mode, Uri uri) {
        if (mode == FenShenCam.Mode.PHOTO) {
            this.f13900t = l4.k.b(getContext(), uri);
            return;
        }
        ContentValues contentValues = this.f13899s;
        if (contentValues != null) {
            this.f13900t = contentValues.getAsString("_data");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zi() {
        ObjectAnimator objectAnimatorOfFloat;
        if (this.f13904y.getVisibility() != 0) {
            int height = this.f13904y.getHeight();
            if (height == 0) {
                height = getResources().getDimensionPixelSize(R.dimen.bic);
            }
            if (C3294f.f28108n) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                objectAnimatorOfFloat = C3593b.T() ? ObjectAnimator.ofFloat(this.f13904y, "translationY", (-height) / 5.0f, 0.0f) : ObjectAnimator.ofFloat(this.f13904y, "translationX", height, 0.0f);
            }
            objectAnimatorOfFloat.setDuration(600L);
            objectAnimatorOfFloat.setInterpolator(new W1.g());
            objectAnimatorOfFloat.start();
            this.f13904y.setVisibility(0);
        }
    }
}
