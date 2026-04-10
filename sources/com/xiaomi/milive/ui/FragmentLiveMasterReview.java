package com.xiaomi.milive.ui;

import A.B;
import A.C0534a2;
import A.C0572i0;
import A.E2;
import A.H2;
import A.N1;
import A.O;
import A.RunnableC0567h0;
import A.X3;
import A.Z2;
import A3.C0684g;
import A3.C0724s;
import A3.C0727t;
import A3.C0736w;
import A3.C0737w0;
import A3.C0741x1;
import A3.C0745z;
import A3.H;
import Bg.l;
import C3.j0;
import Dh.n;
import Qc.q;
import Rc.f;
import Rc.h;
import Rc.i;
import Rc.j;
import S3.g;
import Sc.e;
import V1.A;
import V1.C1055f;
import V1.C1056g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1088p;
import V3.Y;
import Xb.C1111a;
import Y.d;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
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
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.milive.data.LiveMasterProcessing;
import com.xiaomi.milive.data.LiveWorkspaceItem;
import d0.C2190c;
import io.reactivex.Completable;
import io.reactivex.schedulers.Schedulers;
import j3.C2791b;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import l4.C;
import l4.E;
import miuix.androidbasewidget.widget.ProgressBar;
import o3.o;
import o3.x;
import p4.C3134a;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentLiveMasterReview extends BaseFragment implements Y, j, View.OnClickListener {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public ProgressBar f19272V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public View f19273W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public View f19274Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public TextView f19275Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f19276a = new a();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public View f19277a0;
    public View b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public View f19278b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f19279c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ImageView f19280c0;
    public ViewGroup d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f19281d0;
    public ViewGroup e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public View f19282e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FrameLayout f19283f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public n f19284f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FrameLayout f19285g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f19286g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f19287h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f19288h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RelativeLayout f19289i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public CountDownLatch f19290i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RelativeLayout f19291j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f19292j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.widget.ProgressBar f19293k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public String f19294k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextView f19295l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f19296m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ContentValues f19297n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Uri f19298o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextureView f19299p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ImageView f19300q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Bitmap f19301r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f19302s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C3134a f19303t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public LiveMasterProcessing f19304u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f19305w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public LiveWorkspaceItem f19306x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ProgressBar f19307y;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentLiveMasterReview.this.b.setVisibility(0);
        }
    }

    public class b implements TextureView.SurfaceTextureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f19309a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public b(boolean z4) {
            this.f19309a = z4;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            FragmentLiveMasterReview fragmentLiveMasterReview = FragmentLiveMasterReview.this;
            boolean z4 = false;
            Log.d(((BaseFragmentV2) fragmentLiveMasterReview).TAG, "onSurfaceTextureAvailable : " + surfaceTexture + ", size = " + i10 + "x" + i11 + " mWaitingSurfaceTexture " + fragmentLiveMasterReview.f19305w, new Object[0]);
            fragmentLiveMasterReview.f19294k0 = null;
            fragmentLiveMasterReview.f19298o = null;
            boolean z7 = this.f19309a;
            if (z7 && fragmentLiveMasterReview.f19288h0 != 10) {
                z4 = true;
            }
            Z2.b(fragmentLiveMasterReview.getDegree(), (int) (fragmentLiveMasterReview.getResources().getDimension(R.dimen.dsy) + fragmentLiveMasterReview.getResources().getDimensionPixelSize(R.dimen.c3j)), fragmentLiveMasterReview.getActivity());
            if (!z7) {
                fragmentLiveMasterReview.rf();
            }
            if (fragmentLiveMasterReview.f19305w) {
                fragmentLiveMasterReview.We(fragmentLiveMasterReview.f19299p);
                if (z4) {
                    fragmentLiveMasterReview.f19279c.post(new RunnableC0567h0(this, 11));
                } else {
                    fragmentLiveMasterReview.Af();
                }
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            Log.d(((BaseFragmentV2) FragmentLiveMasterReview.this).TAG, "onSurfaceTextureDestroyed : " + surfaceTexture, new Object[0]);
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        @JacocoForceIgnore
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            Log.d(((BaseFragmentV2) FragmentLiveMasterReview.this).TAG, "onSurfaceTextureSizeChanged : " + surfaceTexture + ", size = " + i10 + "x" + i11, new Object[0]);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
        @Override // android.view.TextureView.SurfaceTextureListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            FragmentLiveMasterReview fragmentLiveMasterReview = FragmentLiveMasterReview.this;
            Bitmap bitmap = fragmentLiveMasterReview.f19301r;
            if (bitmap == null || bitmap.isRecycled() || fragmentLiveMasterReview.f19281d0) {
                Log.d(((BaseFragmentV2) fragmentLiveMasterReview).TAG, "capture cover.", new Object[0]);
                fragmentLiveMasterReview.f19281d0 = false;
                fragmentLiveMasterReview.rf();
                Bitmap bitmap2 = fragmentLiveMasterReview.f19299p.getBitmap();
                fragmentLiveMasterReview.f19301r = bitmap2;
                fragmentLiveMasterReview.f19300q.setImageBitmap(bitmap2);
                if (!C3290b.U()) {
                    boolean z4 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.getClass();
                    if (C3594c.c()) {
                        fragmentLiveMasterReview.f19279c.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                    }
                }
            }
            if (fragmentLiveMasterReview.f19304u.getCurrentState() == 9) {
                fragmentLiveMasterReview.f19304u.updateState(10);
            }
        }
    }

    public static void Td(Context context, ImageView imageView) {
        int iA = d.f10231c.a(R.color.vector_picker_cv, true);
        Y.a aVar = Y.a.f10219f;
        if (!aVar.b) {
            imageView.clearColorFilter();
        }
        imageView.setImageDrawable(C1504h.d(R.drawable.ic_vector_play_cv, context, R.drawable.ic_vector_play_cv_bg));
        if (aVar.b) {
            imageView.setColorFilter(iA);
        }
    }

    public static boolean ie() {
        Optional<U> map = h.impl().map(new H(7));
        Boolean bool = Boolean.FALSE;
        if (((Boolean) map.orElse(bool)).booleanValue()) {
            return true;
        }
        return ((Boolean) f.impl().map(new C0737w0(9)).orElse(bool)).booleanValue();
    }

    public static void wc(FragmentLiveMasterReview fragmentLiveMasterReview, int i10) {
        String str;
        String str2 = fragmentLiveMasterReview.TAG;
        if (i10 != 1) {
            switch (i10) {
                case 7:
                    str = "PREVIEW_PAUSE";
                    break;
                case 8:
                    str = "PREVIEW_PREPARED";
                    break;
                case 9:
                    str = "PREVIEW_PENDING_PLAY";
                    break;
                case 10:
                    str = "PREVIEW_PLAYING";
                    break;
                case 11:
                    str = "PREVIEW_PENDING_STOP";
                    break;
                case 12:
                    str = "PREVIEW_STOP";
                    break;
                case 13:
                    str = "EXECUTE_COMBINE";
                    break;
                case 14:
                    str = "SAVE_COMPLETE";
                    break;
                case 15:
                    str = "SAVE_ERROR";
                    break;
                default:
                    str = "UNKNOWN";
                    break;
            }
        } else {
            str = "IDLE";
        }
        Log.d(str2, "newPreviewState: ".concat(str), new Object[0]);
        if (!fragmentLiveMasterReview.isAdded()) {
            Log.d(fragmentLiveMasterReview.TAG, "not added", new Object[0]);
            return;
        }
        if (i10 == 1) {
            fragmentLiveMasterReview.f19302s = false;
            fragmentLiveMasterReview.f19280c0.setEnabled(true);
            fragmentLiveMasterReview.f19307y.setVisibility(8);
            fragmentLiveMasterReview.f19272V.setVisibility(8);
        }
        if (i10 == 7) {
            fragmentLiveMasterReview.sf();
            fragmentLiveMasterReview.f19287h.setVisibility(0);
            fragmentLiveMasterReview.f19272V.setVisibility(8);
            fragmentLiveMasterReview.f19274Y.setVisibility(0);
            fragmentLiveMasterReview.f19307y.setVisibility(8);
            fragmentLiveMasterReview.f19273W.setVisibility(0);
            fragmentLiveMasterReview.f19293k.setVisibility(8);
            fragmentLiveMasterReview.b.setVisibility(8);
            fragmentLiveMasterReview.b.removeCallbacks(fragmentLiveMasterReview.f19276a);
            fragmentLiveMasterReview.f19289i.setVisibility(0);
            fragmentLiveMasterReview.f19291j.setVisibility(0);
            fragmentLiveMasterReview.f19280c0.setEnabled(true);
            fragmentLiveMasterReview.d3();
            return;
        }
        if (i10 == 10) {
            fragmentLiveMasterReview.sf();
            fragmentLiveMasterReview.d3();
            fragmentLiveMasterReview.f19291j.setVisibility(0);
            Log.d(fragmentLiveMasterReview.TAG, "STATE_PENDING_PLAY, mPreviewCombine.getVisibility: " + fragmentLiveMasterReview.f19289i.getVisibility(), new Object[0]);
            if (fragmentLiveMasterReview.f19289i.getVisibility() != 0) {
                fragmentLiveMasterReview.f19289i.setVisibility(0);
                Log.d(fragmentLiveMasterReview.TAG, "STATE_PENDING_PLAY, mPreviewCombine.setVisibility: " + fragmentLiveMasterReview.f19289i.getVisibility(), new Object[0]);
            }
            fragmentLiveMasterReview.f19280c0.setEnabled(true);
            fragmentLiveMasterReview.f19287h.setVisibility(8);
            fragmentLiveMasterReview.f19293k.setVisibility(8);
            fragmentLiveMasterReview.f19307y.setVisibility(8);
            fragmentLiveMasterReview.f19272V.setVisibility(8);
            fragmentLiveMasterReview.f19300q.setVisibility(8);
            return;
        }
        switch (i10) {
            case 13:
                fragmentLiveMasterReview.f19287h.setVisibility(8);
                fragmentLiveMasterReview.f19293k.setVisibility(8);
                Log.d(fragmentLiveMasterReview.TAG, "STATE_SAVE, mPreviewCombine.setVisibility: " + fragmentLiveMasterReview.f19289i.getVisibility(), new Object[0]);
                if (fragmentLiveMasterReview.f19302s) {
                    fragmentLiveMasterReview.f19287h.setVisibility(0);
                    fragmentLiveMasterReview.f19293k.setVisibility(8);
                    fragmentLiveMasterReview.f19307y.setVisibility(0);
                    fragmentLiveMasterReview.f19273W.setVisibility(8);
                } else {
                    fragmentLiveMasterReview.f19272V.setVisibility(0);
                    fragmentLiveMasterReview.f19274Y.setVisibility(8);
                    RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                    rotateAnimation.setDuration(fragmentLiveMasterReview.getResources().getInteger(R.integer.e56));
                    rotateAnimation.setInterpolator(new LinearInterpolator());
                    rotateAnimation.setRepeatMode(1);
                    rotateAnimation.setRepeatCount(-1);
                }
                n nVar = fragmentLiveMasterReview.f19284f0;
                if (nVar != null) {
                    n.a aVar = nVar.d;
                    if (aVar != null ? aVar.isShowing() : false) {
                        fragmentLiveMasterReview.f19284f0.d.dismiss();
                    }
                }
                break;
            case 14:
                fragmentLiveMasterReview.f19294k0 = fragmentLiveMasterReview.f19297n.getAsString("_data");
                fragmentLiveMasterReview.Yf();
                fragmentLiveMasterReview.f19307y.setVisibility(8);
                fragmentLiveMasterReview.f19272V.setVisibility(8);
                fragmentLiveMasterReview.f19274Y.setVisibility(0);
                fragmentLiveMasterReview.f19273W.setVisibility(0);
                break;
            case 15:
                fragmentLiveMasterReview.f19307y.setVisibility(8);
                fragmentLiveMasterReview.f19272V.setVisibility(8);
                fragmentLiveMasterReview.f19274Y.setVisibility(0);
                fragmentLiveMasterReview.f19273W.setVisibility(0);
                fragmentLiveMasterReview.mf(true, true);
                break;
        }
    }

    public final void Af() {
        TextureView textureView = this.f19299p;
        if (textureView == null || textureView.getSurfaceTexture() == null) {
            Log.d(this.TAG, "startPlay: fail", new Object[0]);
            return;
        }
        Log.d(this.TAG, "startPlay", new Object[0]);
        l.u(CameraSchedulers.sMainThreadScheduler, new E2(this, 8));
        Rc.a.impl().ifPresent(new C0741x1(this, 8));
    }

    public final void Cf() {
        if (this.f19304u.getCurrentState() == 13) {
            return;
        }
        this.b.postDelayed(this.f19276a, X.d.f9967a);
        Log.d(this.TAG, "startSave", new Object[0]);
        ContentValues contentValues = this.f19297n;
        if (contentValues == null) {
            Log.d(this.TAG, "save path is NULL, will not save", new Object[0]);
            return;
        }
        String asString = contentValues.getAsString("_data");
        Rc.a.impl().ifPresent(new B(27));
        if (!C.B(asString)) {
            Rc.a.impl().ifPresent(new C0724s(asString, 3));
        } else if (this.f19303t != null) {
            Completable.fromAction(new e(this, 0)).subscribeOn(Schedulers.io()).subscribe(new C0572i0(this, 1));
        }
    }

    public final void Eg(int i10) {
        float f10 = i10;
        this.b.setRotation(f10);
        this.f19296m.setRotation(0.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f19296m.getLayoutParams();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.dx7);
        int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.dx8);
        if (isLandScape()) {
            layoutParams.topMargin = androidx.appcompat.widget.a.b(C3294f.f28100f, C3294f.f28101g, 2, dimensionPixelSize2);
            this.f19296m.setLayoutParams(layoutParams);
        } else {
            if (i10 == 180) {
                this.b.setRotation(0.0f);
                this.f19296m.setRotation(f10);
            }
            layoutParams.topMargin = C3290b.G() + dimensionPixelSize;
            this.f19296m.setLayoutParams(layoutParams);
        }
    }

    @Override // Rc.j
    public final void W() {
        Log.d(this.TAG, "prepare: ", new Object[0]);
        if (We(this.f19299p)) {
            Af();
        }
    }

    public final boolean We(TextureView textureView) {
        Rc.a aVar = (Rc.a) g.a.f8386a.c(Rc.a.class);
        if (aVar == null || textureView == null || textureView.getSurfaceTexture() == null) {
            this.f19305w = true;
            return false;
        }
        aVar.M4(textureView, C3294f.f28108n ? 0 : getDegree());
        return true;
    }

    public final void Yf() {
        Log.d(this.TAG, "startSaveToLocal: " + hashCode(), new Object[0]);
        this.f19297n.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        this.f19303t.j(System.currentTimeMillis());
        if (getActivity() instanceof Camera) {
            Location locationC = q3.b.j().f27599a.c();
            if (locationC == null) {
                locationC = q3.b.j().f27599a.e();
            }
            int iB = r9.d.b();
            if (!"".equals(C3134a.i(getActivity().getContentResolver(), this.f19303t.f27439a))) {
                E.a aVar = new E.a();
                C3134a c3134a = this.f19303t;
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
        } else {
            Log.e(this.TAG, "can't add to db.", new Object[0]);
        }
        if (this.f19302s) {
            return;
        }
        mf(true, false);
    }

    @Override // Rc.j
    public final void d3() {
        String str = s.a()[1];
        if (TextUtils.isEmpty(str)) {
            this.f19275Z.setText(getString(R.string.fq7));
            this.f19275Z.setPadding(0, 0, getResources().getDimensionPixelSize(R.dimen.c41), 0);
            this.f19277a0.setVisibility(8);
        } else {
            this.f19275Z.setText(str);
            this.f19275Z.setPadding(0, 0, 0, 0);
            this.f19277a0.setVisibility(0);
        }
        Optional<U> map = h.impl().map(new C0737w0(11));
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) map.orElse(bool)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) g.a.f8386a.d(i.class).map(new C0737w0(0)).orElse(bool)).booleanValue();
        if (zBooleanValue || zBooleanValue2) {
            this.f19278b0.setVisibility(8);
        } else {
            this.f19278b0.setVisibility(0);
        }
    }

    @Override // Rc.j
    public final void g(Uri uri, String str) {
        this.f19298o = uri;
        if (this.f19302s) {
            this.f19302s = false;
            C1111a.d(getContext(), this.f19298o, true);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 218;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eba;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "LiveMasterReview";
    }

    @Override // Rc.j
    public final void hide() {
        this.f19283f.removeAllViews();
        this.f19279c.setVisibility(8);
        this.f19295l.setVisibility(8);
    }

    @Override // Rc.j
    public final ContentValues i() {
        return this.f19297n;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    @SuppressLint({"WrongConstant"})
    public final void initView(@NonNull View view) {
        super.initView(view);
        Log.d(this.TAG, "initView", new Object[0]);
        this.f19279c = view;
        this.b = view.findViewById(R.id.live_preview_recording_center);
        this.f19296m = (TextView) view.findViewById(R.id.live_preview_newTip_text);
        this.f19283f = (FrameLayout) view.findViewById(R.id.live_preview_layout);
        this.f19300q = (ImageView) view.findViewById(R.id.live_preview_cover);
        this.f19283f.setContentDescription(getContext().getString(R.string.esi));
        this.d = (ViewGroup) view.findViewById(R.id.live_preview_top);
        this.f19285g = (FrameLayout) view.findViewById(R.id.vv_process_video_cover);
        ImageView imageView = (ImageView) view.findViewById(R.id.live_preview_play);
        this.f19287h = imageView;
        imageView.setVisibility(8);
        this.f19275Z = (TextView) view.findViewById(R.id.live_music_title_hint);
        this.f19277a0 = view.findViewById(R.id.live_music_close);
        this.f19278b0 = view.findViewById(R.id.live_master_music_hint);
        View viewFindViewById = view.findViewById(R.id.live_music_icon);
        this.f19277a0.setOnClickListener(this);
        this.f19275Z.setOnClickListener(this);
        viewFindViewById.setOnClickListener(this);
        android.widget.ProgressBar progressBar = (android.widget.ProgressBar) view.findViewById(R.id.live_concat_progress);
        this.f19293k = progressBar;
        progressBar.setVisibility(8);
        this.f19295l = (TextView) view.findViewById(R.id.live_preview_recording_time_view);
        this.f19282e0 = view.findViewById(R.id.exit_layout);
        this.f19280c0 = (ImageView) view.findViewById(R.id.live_review_exit);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.live_preview_save);
        this.f19289i = relativeLayout;
        relativeLayout.setVisibility(0);
        this.f19291j = (RelativeLayout) view.findViewById(R.id.live_preview_share);
        this.f19307y = (ProgressBar) view.findViewById(R.id.live_share_progressbar);
        this.f19272V = (ProgressBar) view.findViewById(R.id.live_save_progressbar);
        this.f19273W = view.findViewById(R.id.live_share_icon);
        this.f19274Y = view.findViewById(R.id.live_save_icon);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.vv_preview_bottom_action);
        this.e = viewGroup;
        viewGroup.setOnClickListener(this);
        this.f19283f.setOnClickListener(this);
        this.f19289i.setOnClickListener(this);
        this.f19291j.setOnClickListener(this);
        this.f19287h.setOnClickListener(this);
        this.f19280c0.setOnClickListener(this);
        int i10 = 1;
        M.i.j(0.98f, this.f19287h);
        M.i.j(0.98f, this.f19289i);
        RelativeLayout relativeLayout2 = this.f19291j;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
        }
        this.e.setBackgroundResource(R.color.fullscreen_background);
        this.f19279c.setVisibility(8);
        Td(getContext(), this.f19287h);
        LiveMasterProcessing liveMasterProcessing = (LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class);
        this.f19304u = liveMasterProcessing;
        liveMasterProcessing.startObservable(this, new q(this, i10));
    }

    public final void ke(boolean z4) {
        Log.d(this.TAG, O.b("initTextureView:isLayoutChange ", z4), new Object[0]);
        this.f19299p = new TextureView(getContext());
        this.f19283f.removeAllViews();
        this.f19283f.setBackground(null);
        this.f19283f.removeAllViews();
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c() && this.f19292j0) {
            this.f19283f.addView(this.f19299p);
        } else {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            Rect rectF = v.f();
            layoutParams.topMargin = rectF.top;
            layoutParams.leftMargin = rectF.left;
            layoutParams.width = rectF.width();
            layoutParams.height = rectF.height();
            this.f19283f.addView(this.f19299p, layoutParams);
            this.f19300q.setLayoutParams(layoutParams);
            if (!this.f19292j0) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, rectF.height());
                layoutParams2.topMargin = rectF.top;
                this.f19285g.setLayoutParams(layoutParams2);
            }
        }
        this.f19299p.setSurfaceTextureListener(new b(z4));
    }

    public final void mf(boolean z4, boolean z7) {
        Log.d(this.TAG, O.b("quitLiveRecordPreview ", z4), new Object[0]);
        o oVar = new o();
        oVar.c(1, 1, 20);
        oVar.f27103c = new x();
        InterfaceC1065d0.impl().ifPresent(new H2(oVar, 7));
        this.f19278b0.setVisibility(8);
        this.f19304u.reset();
        Log.d(this.TAG, "release", new Object[0]);
        this.f19290i0 = new CountDownLatch(1);
        Rc.a.impl().ifPresent(new C0736w(this, 8));
        try {
            if (!this.f19290i0.await(2000L, TimeUnit.MILLISECONDS)) {
                Log.e(this.TAG, "destructPlayer time out ", new Object[0]);
            }
        } catch (InterruptedException e) {
            Log.w(this.TAG, e);
            Thread.currentThread().interrupt();
        }
        l.u(CameraSchedulers.sMainThreadScheduler, new X3(this, 7));
        InterfaceC1088p.impl().ifPresent(new j0(this, z4, z7, 1));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        if (this.f19286g0) {
            return;
        }
        TextureView textureView = this.f19299p;
        if (textureView == null || textureView.getSurfaceTexture() == null) {
            ke(false);
        }
        Log.d(this.TAG, "notifyAfterFrameAvailable: ", new Object[0]);
        We(this.f19299p);
    }

    @Override // com.android.camera.fragment.AbstractFragment, k3.j
    public final void notifyPreviewRectChange(k3.g gVar, Rect rect, float f10, k3.o oVar) {
        int iHeight;
        super.notifyPreviewRectChange(gVar, rect, f10, oVar);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c()) {
            if (!isVisible()) {
                rf();
            }
            this.f19292j0 = true;
            if (oVar.equals(k3.o.f23227a)) {
                Log.d(this.TAG, "notifyPreviewRectChange: start", new Object[0]);
                this.f19286g0 = true;
                int currentState = this.f19304u.getCurrentState();
                this.f19288h0 = currentState;
                if (currentState != 13) {
                    Rc.a.impl().ifPresent(new B(27));
                }
                this.f19300q.setVisibility(0);
                this.f19287h.setVisibility(8);
                this.f19293k.setVisibility(8);
            }
            if (oVar.equals(k3.o.b)) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f19283f.getLayoutParams();
                layoutParams.width = rect.width();
                layoutParams.leftMargin = rect.left;
                layoutParams.rightMargin = rect.right;
                layoutParams.height = rect.height();
                layoutParams.topMargin = rect.top;
                this.f19283f.setLayoutParams(layoutParams);
                this.f19300q.setLayoutParams(layoutParams);
            }
            if (oVar.equals(k3.o.f23228c)) {
                Log.d(this.TAG, "notifyPreviewRectChange: end", new Object[0]);
                int iHeight2 = rect.height();
                if (C3290b.V()) {
                    iHeight = rect.height();
                } else if (C3290b.Q()) {
                    iHeight = 0;
                } else {
                    iHeight = 0;
                    iHeight2 = -1;
                }
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, iHeight2);
                layoutParams2.topMargin = iHeight;
                this.f19285g.setLayoutParams(layoutParams2);
                if (this.f19288h0 != 13) {
                    Rc.a.impl().ifPresent(new B(27));
                    ke(true);
                }
                this.f19286g0 = false;
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void notifyThemeChanged(int i10, int i11) {
        if (C3290b.U()) {
            this.d.setBackgroundResource(R.color.transparent);
        }
        Td(getContext(), this.f19287h);
        C1504h.f(false, this.f19287h);
        int iA = d.f10231c.a(R.color.top_config_color_mm, true);
        if (Y.a.f10219f.b) {
            this.f19280c0.setColorFilter(Y.a.c(iA, true));
        } else {
            this.f19280c0.clearColorFilter();
        }
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if (!isVisible()) {
            return false;
        }
        if (ie()) {
            return true;
        }
        if (!isVisible()) {
            return false;
        }
        int currentState = this.f19304u.getCurrentState();
        if ((currentState == 10 || currentState == 7 || currentState == 8) && i10 == 1) {
            r8(this.f19280c0);
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public final void onClick(View view) {
        int currentState = this.f19304u.getCurrentState();
        switch (view.getId()) {
            case R.id.live_music_close /* 2131428485 */:
                LogU.i(this.TAG, "onClick: live_music_close");
                Rc.a.impl().ifPresent(new C0534a2(26));
                s.e(0L, null, null);
                d3();
                break;
            case R.id.live_music_icon /* 2131428487 */:
            case R.id.live_music_title_hint /* 2131428488 */:
                LogU.i(this.TAG, "onClick: live_music");
                f.impl().ifPresent(new C0727t(29));
                this.f19278b0.setVisibility(8);
                break;
            case R.id.live_preview_layout /* 2131428492 */:
                LogU.i(this.TAG, "onClick: live_preview_layout");
                if (!ie() && currentState == 10) {
                    Rc.a.impl().ifPresent(new P.a(2));
                }
                break;
            case R.id.live_preview_play /* 2131428494 */:
                LogU.i(this.TAG, "onClick: live_preview_play");
                if (!this.f19302s) {
                    Af();
                } else {
                    Log.d(this.TAG, "onClick:ignore play is pendingShare ", new Object[0]);
                }
                break;
            case R.id.live_preview_save /* 2131428497 */:
                LogU.i(this.TAG, "onClick: live_preview_save");
                if (currentState == 10 || currentState == 7 || currentState == 8) {
                    T4.a.b("mi_live_click_done");
                    this.f19278b0.setVisibility(8);
                    if (this.f19298o != null) {
                        mf(true, false);
                    } else {
                        this.f19302s = false;
                        this.f19280c0.setEnabled(false);
                        getBaseModule().ifPresent(new A.C(26));
                        if (this.f19294k0 == null) {
                            Cf();
                        } else {
                            Yf();
                        }
                    }
                }
                break;
            case R.id.live_preview_share /* 2131428499 */:
                if (currentState == 10 || currentState == 7 || currentState == 8) {
                    LogU.i(this.TAG, "onClick: live_preview_share");
                    this.f19278b0.setVisibility(8);
                    T4.a.b("mi_live_click_share");
                    if (this.f19298o == null) {
                        this.f19302s = true;
                        this.f19280c0.setEnabled(false);
                        getBaseModule().ifPresent(new C0684g(23));
                        if (this.f19294k0 == null) {
                            Cf();
                        } else {
                            Yf();
                        }
                    } else {
                        C1111a.d(getContext(), this.f19298o, true);
                    }
                }
                break;
            case R.id.live_review_exit /* 2131428503 */:
                LogU.i(this.TAG, "onClick: live_review_exit");
                if (!ie()) {
                    r8(view);
                    break;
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
        this.f19304u.setCurrentWorkspaceItem(null);
        ((C2190c) Z.a.g().v(C2190c.class)).b(null, getActivity().hashCode());
        this.b.removeCallbacks(this.f19276a);
        if (this.b.getVisibility() == 0) {
            this.b.setVisibility(8);
        }
        rf();
        super.onDestroy();
    }

    @Override // Rc.j
    public final void onHibernate() {
        Log.d(this.TAG, "onHibernate: ", new Object[0]);
        Rc.a.impl().ifPresent(new P.a(2));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        Log.d(this.TAG, "onPause: ", new Object[0]);
        Rc.a.impl().ifPresent(new P.a(2));
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        Bitmap bitmap;
        super.onResume();
        if (this.f19300q == null || (bitmap = this.f19301r) == null || bitmap.isRecycled()) {
            Af();
        } else {
            this.f19300q.setVisibility(0);
            if (this.f19304u.getCurrentState() == 1) {
                this.f19304u.updateState(7);
            }
        }
        if (getActivity() != null && isVisible()) {
            getActivity().setVolumeControlStream(3);
        }
        RelativeLayout relativeLayout = this.f19291j;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        this.f19278b0.setAlpha(1.0f);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (isVisible()) {
            return;
        }
        rf();
    }

    @Override // Rc.j
    public final void p(ContentValues contentValues) {
        Log.d(this.TAG, "onCombinePrepare: " + hashCode(), new Object[0]);
        this.f19297n = contentValues;
        C3134a c3134a = new C3134a(Global.getApplication());
        this.f19303t = c3134a;
        c3134a.a();
        this.f19303t.d = contentValues;
    }

    @Override // Rc.j
    @JacocoForceIgnore
    public final void p0() {
        if (isAdded() && this.f19289i.getVisibility() == 0) {
            this.f19289i.performClick();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        TextureView textureView;
        super.provideAnimateElement(i10, list, i11);
        if (!this.f19286g0 && ((textureView = this.f19299p) == null || textureView.getSurfaceTexture() == null)) {
            ke(false);
        }
        if (i11 == 4) {
            o oVar = new o();
            oVar.c(1, 1, 20);
            oVar.c(2, 242, 20);
            oVar.c(6, 65529, 20);
            oVar.f27103c = new x();
            InterfaceC1065d0.impl().ifPresent(new Qc.g(oVar, 1));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        list.add(this.f19287h);
        Eg(i10);
    }

    public final void r8(View view) {
        int i10;
        if (getContext() == null) {
            return;
        }
        n nVar = new n(getContext(), view, R.style.h66);
        this.f19284f0 = nVar;
        new SupportMenuInflater(nVar.f2083a).inflate(R.menu.eoh, nVar.b);
        this.f19284f0.e = new N1(this);
        if (C3290b.U()) {
            i10 = -(C3294f.f28108n ? getResources().getDimensionPixelOffset(R.dimen.c3i) : getResources().getDimensionPixelOffset(R.dimen.c3h));
        } else {
            i10 = 0;
        }
        this.f19284f0.b(i10, getResources().getDimensionPixelSize(R.dimen.c2k));
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @CallSuper
    public final void register(S3.f fVar) {
        super.register(fVar);
        Log.d(this.TAG, "register", new Object[0]);
        ((g) fVar).a(j.class, this);
        registerBackStack(this);
    }

    public final void rf() {
        Bitmap bitmap = this.f19301r;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f19300q.setImageBitmap(null);
        this.f19301r.recycle();
        this.f19301r = null;
    }

    public final void sf() {
        if (this.f19295l.getVisibility() == 0) {
            return;
        }
        LiveWorkspaceItem currentWorkspaceItem = this.f19304u.getCurrentWorkspaceItem();
        this.f19306x = currentWorkspaceItem;
        long totalDuration = currentWorkspaceItem.getTotalDuration();
        Log.d(this.TAG, A.c(totalDuration, "showTime = "), new Object[0]);
        this.f19295l.setText(Ti.b.d(MathUtils.clamp(totalDuration, 0L, 60000L)));
        this.f19295l.setTextColor(d.f10231c.a(R.color.menu_text_normal, true));
        this.f19295l.setVisibility(0);
    }

    @Override // Rc.j
    public final void show() {
        TextureView textureView;
        if (this.f19279c.getVisibility() == 8) {
            this.f19279c.setVisibility(0);
            if (!this.f19286g0 && ((textureView = this.f19299p) == null || textureView.getSurfaceTexture() == null)) {
                ke(false);
            }
        }
        this.f19281d0 = true;
        boolean zH = Y.a.f10219f.h();
        d.f10231c.c(this.f19287h, R.drawable.bg_thumbnail_background_full, R.color.fullscreen_prime, zH);
        d.f10231c.c(this.f19293k, R.drawable.bg_thumbnail_background_full, R.color.fullscreen_prime, zH);
        o oVar = new o();
        oVar.c(1, 1, 21);
        oVar.f27103c = new x();
        InterfaceC1065d0.impl().ifPresent(new C0745z(oVar, 6));
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @CallSuper
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        Log.d(this.TAG, "unRegister", new Object[0]);
        ((g) fVar).b(j.class, this);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"RtlHardcoded"})
    public final void updateView(View view, @Nullable Bundle bundle) {
        Eg(getDegree());
        this.b.setVisibility(8);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f19282e0.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f19278b0.getLayoutParams();
        marginLayoutParams.height = C3290b.E();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
        if (C3290b.Q() || C3290b.V()) {
            marginLayoutParams.topMargin = C3290b.H() + C3290b.g(1).top;
            marginLayoutParams3.height = C3290b.E();
            marginLayoutParams3.topMargin = C3290b.n().b.G(getContext());
            marginLayoutParams2.topMargin = C3290b.D(getContext());
        } else {
            marginLayoutParams3.height = C3290b.E();
            marginLayoutParams2.topMargin = C3290b.D(view.getContext());
            marginLayoutParams.topMargin = C3290b.H();
            this.f19285g.setLayoutParams(layoutParams);
            marginLayoutParams3.topMargin = C3290b.H();
        }
        if (C3290b.U()) {
            marginLayoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.c3g);
        }
        marginLayoutParams2.leftMargin = 0;
        marginLayoutParams2.rightMargin = 0;
        this.f19278b0.setLayoutParams(marginLayoutParams2);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f19283f.getLayoutParams();
        if (C3294f.z() && C3290b.U()) {
            Optional<c1.l> optionalB = getCameraMainViewModel().b();
            if (!optionalB.isPresent()) {
                return;
            }
            C1055f c1055fC = optionalB.get().c();
            if (c1055fC != null) {
                FrameLayout.LayoutParams layoutParamsA = C1056g.a(getContext(), c1055fC.a(), C3294f.f28108n);
                layoutParams2.topMargin = layoutParamsA.topMargin;
                layoutParams2.bottomMargin = layoutParamsA.bottomMargin;
            }
            layoutParams2.height = Math.round(C3290b.h() * 0.7f);
            layoutParams2.bottomMargin = C3290b.j();
            this.d.setBackgroundResource(R.color.transparent);
            layoutParams3.height = C3294f.f28100f;
            C1504h.f((C3290b.e() || C3294f.f28108n) ? false : true, this.f19287h);
        } else {
            layoutParams2.height = Math.round(C3290b.h() * 0.7f);
            layoutParams2.bottomMargin = C3290b.j();
            layoutParams2.topMargin = Math.round(C3290b.h() * 0.3f);
            if (C3290b.f()) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.k0();
            }
            C1504h.f(false, this.f19287h);
        }
        this.e.setLayoutParams(layoutParams2);
    }
}
