package com.xiaomi.microfilm.vlog.vv;

import A.A2;
import A.C0542c0;
import A.C0594m2;
import A.C0628t2;
import A.C0644w3;
import A.E1;
import A.O;
import A.RunnableC0532a0;
import A.RunnableC0616r0;
import A.RunnableC0648x2;
import A.S;
import A.U3;
import A.X3;
import A.Z2;
import A3.C0671c2;
import A3.C0704l;
import A3.F;
import V1.A;
import V3.InterfaceC1088p;
import V3.Y;
import Xb.C1111a;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;
import cc.C1439d;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.observeable.RxData;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.C1481b;
import com.android.camera.fragment.C1504h;
import com.android.camera.fragment.dialog.RotatableDialogFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.J;
import com.android.camera.ui.CameraSnapView;
import com.android.camera.ui.TextureVideoView;
import com.android.camera.ui.j0;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.vlog.VVProgressView;
import com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV;
import com.xiaomi.microfilm.vlog.vv.page.PageIndicatorView;
import com.xiaomi.microfilm.vlog.vv.page.PagerGridLayoutManager;
import com.xiaomi.microfilm.vlog.vv.page.PagerGridSnapHelper;
import f0.v0;
import hf.C2712j;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import l5.C2882b;
import okio.Utf8;
import p4.C3134a;
import q4.C3177a;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentVVProcess extends BaseFragment implements View.OnClickListener, Y, Y3.g, j0 {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public VVProgressView f18900V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public ArrayList f18901W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public ImageView f18902Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public ImageView f18903Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f18905a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public TextureVideoView f18906b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f18907c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public TextView f18908c0;
    public FrameLayout d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public TextView f18909d0;
    public FrameLayout e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public TextView f18910e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FrameLayout f18911f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public View f18912f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FrameLayout f18913g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public com.android.camera.data.observeable.d f18914g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FrameLayout f18915h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public View f18916h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageView f18917i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public RecyclerView f18918i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageView f18919j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CameraSnapView f18921k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public PagerGridSnapHelper f18922k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f18923l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public PageIndicatorView f18924l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LottieAnimationView f18925m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public VVShareAdapter f18926m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ImageView f18927n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public View f18928n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ImageView f18929o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public CheckBox f18930o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ImageView f18931p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public TextView f18932p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ProgressBar f18933q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public v f18934q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ProgressBar f18935r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public VVItem f18936r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f18937s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public C3134a f18938s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f18939t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Uri f18941u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ContentValues f18942w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Handler f18943x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f18944y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f18904a = new a();
    public final b b = new b();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f18920j0 = false;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f18940t0 = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentVVProcess.this.f18912f0.setVisibility(0);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentVVProcess.this.f18912f0.setVisibility(8);
        }
    }

    public static void Td(FragmentVVProcess fragmentVVProcess, boolean z4, boolean z7) {
        LogU.i(fragmentVVProcess.TAG, "showExitConfirm onClick positive, isChecked=" + fragmentVVProcess.f18930o0.isChecked());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z4);
        sb2.append("_");
        sb2.append(z7);
        sb2.append("_");
        sb2.append(fragmentVVProcess.f18928n0.getVisibility() == 0);
        sb2.append("_");
        sb2.append(fragmentVVProcess.f18930o0.isChecked());
        String string = sb2.toString();
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_vlog";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(string, "attr_key_vv_exit_confirm_2");
        iVar.d();
        fragmentVVProcess.Fh(false);
    }

    public static void We(boolean z4, CameraSnapView cameraSnapView, ImageView imageView) {
        l5.q qVar = cameraSnapView.getCameraSnapAnimateDrawable().f23659g;
        l5.w wVar = cameraSnapView.getCameraSnapAnimateDrawable().d;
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
        qVar.e = 8;
        cameraSnapView.invalidate();
        imageView.setImageResource(R.drawable.ic_vv_start_cv);
    }

    public static void Zc(FragmentVVProcess fragmentVVProcess, RxData.c cVar) {
        fragmentVVProcess.getClass();
        int iIntValue = ((Integer) cVar.f12835a).intValue();
        Log.d(fragmentVVProcess.TAG, C0644w3.i("newState: ", iIntValue), new Object[0]);
        if (!fragmentVVProcess.isAdded()) {
            Log.d(fragmentVVProcess.TAG, "not added", new Object[0]);
            return;
        }
        switch (iIntValue) {
            case 2:
                fragmentVVProcess.animateViews(1, true, (View) fragmentVVProcess.f18917i);
                fragmentVVProcess.f18919j.setVisibility(0);
                fragmentVVProcess.f18933q.setVisibility(8);
                break;
            case 3:
                fragmentVVProcess.f18911f.setVisibility(0);
                fragmentVVProcess.animateViews(-1, true, (View) fragmentVVProcess.f18903Z);
                fragmentVVProcess.animateViews(-1, true, (View) fragmentVVProcess.f18902Y);
                fragmentVVProcess.animateViews(-1, false, (View) fragmentVVProcess.f18931p);
                fragmentVVProcess.animateViews(1, true, (View) fragmentVVProcess.f18927n);
                fragmentVVProcess.animateViews(1, true, (View) fragmentVVProcess.f18929o);
                fragmentVVProcess.animateViews(1, false, (View) fragmentVVProcess.f18925m);
                fragmentVVProcess.f18921k.setVisibility(8);
                fragmentVVProcess.f18925m.setScale(0.38f);
                C1504h.b(fragmentVVProcess.f18921k, fragmentVVProcess.f18925m);
                fragmentVVProcess.f18925m.setImageResource(R.drawable.ic_vv_save_transparent);
                C1504h.a(fragmentVVProcess.f18925m);
                fragmentVVProcess.f18925m.setVisibility(0);
                fragmentVVProcess.animateViews(1, true, (View) fragmentVVProcess.f18933q);
                fragmentVVProcess.f18913g.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                TextureVideoView textureVideoView = fragmentVVProcess.f18906b0;
                if (textureVideoView != null) {
                    textureVideoView.setVisibility(0);
                    break;
                }
                break;
            case 4:
            case 5:
                fragmentVVProcess.animateViews(1, true, (View) fragmentVVProcess.f18917i);
                fragmentVVProcess.f18933q.setVisibility(8);
                break;
            case 6:
                fragmentVVProcess.animateViews(-1, true, (View) fragmentVVProcess.f18917i);
                fragmentVVProcess.f18919j.setVisibility(8);
                fragmentVVProcess.f18933q.setVisibility(8);
                break;
            case 7:
                if (!fragmentVVProcess.f18939t) {
                    fragmentVVProcess.animateViews(-1, true, (View) fragmentVVProcess.f18917i);
                    fragmentVVProcess.f18925m.setVisibility(8);
                    Drawable drawableC = C1504h.c(fragmentVVProcess.f18921k, fragmentVVProcess.f18923l);
                    if (drawableC != null) {
                        fragmentVVProcess.f18923l.setImageDrawable(drawableC);
                    }
                    RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                    rotateAnimation.setDuration(fragmentVVProcess.getResources().getInteger(R.integer.e56));
                    rotateAnimation.setInterpolator(new LinearInterpolator());
                    rotateAnimation.setRepeatMode(1);
                    rotateAnimation.setRepeatCount(-1);
                    fragmentVVProcess.f18923l.setAnimation(rotateAnimation);
                    fragmentVVProcess.f18923l.setVisibility(0);
                } else {
                    fragmentVVProcess.f18929o.setVisibility(8);
                    fragmentVVProcess.f18935r.setVisibility(0);
                }
                break;
            case 8:
                fragmentVVProcess.ah(true);
                break;
            case 9:
                fragmentVVProcess.ah(false);
                break;
        }
    }

    public static void ie(FragmentVVProcess fragmentVVProcess) {
        LogU.i(fragmentVVProcess.TAG, "showReverseConfirmDialog onClick positive");
        si("value_vv_reverse_confirm", fragmentVVProcess.f18936r0.f18951a);
        ActivityBase activityBase = (ActivityBase) fragmentVVProcess.getContext();
        if (activityBase == null || activityBase.Si().f18266i == null || activityBase.Si().f18266i.getModuleIndex() != 179) {
            Log.w(fragmentVVProcess.TAG, "onClick: delete is not allowed!!!", new Object[0]);
        } else {
            ((LiveModuleSubVV) activityBase.Si().f18266i).doReverse();
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportDisplayThin", type = 0)
    public static void mf(View view) {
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

    public static void si(String str, String str2) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_vlog";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        S.l(iVar, "attr_operate_state", str, "attr_vv_template_name", str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Af() {
        if (this.mCurrentMode != 179) {
            y();
            return;
        }
        VVItem vVItem = (VVItem) Z.a.g().v(VVItem.class);
        if (this.f18907c.getVisibility() != 8 || vVItem == null) {
            return;
        }
        v vVarA = this.f18914g0.a(X.g.e, vVItem.f15870id);
        this.f18936r0 = vVItem;
        this.f18934q0 = vVarA;
        Z.a.f().getClass();
        this.f18907c.setVisibility(0);
        this.mCurrentMode = 179;
        this.d.setVisibility(0);
        this.f18921k.setVisibility(0);
        CameraSnapView cameraSnapView = this.f18921k;
        v0 v0VarB = v0.b(this.mCurrentMode);
        v0VarB.e = C0671c2.l(this.mCurrentMode, -1);
        v0VarB.d = C0671c2.o(this.mCurrentMode);
        C0671c2.q(this.mCurrentMode);
        cameraSnapView.setParameters(v0VarB);
        C2882b c2882b = this.f18921k.d;
        l5.w wVar = c2882b.d;
        float f10 = wVar.f22354m;
        int i10 = wVar.f22355n;
        int i11 = wVar.f22356o;
        float f11 = wVar.f22357p;
        l5.q qVar = c2882b.f23659g;
        qVar.l(f10, f11, i10, i11);
        qVar.h();
        qVar.f23731I = 1.0f;
        qVar.e = 0;
        this.f18933q.setVisibility(8);
        this.f18923l.setVisibility(8);
        this.f18935r.setVisibility(8);
        this.f18919j.setVisibility(8);
        this.f18911f.setVisibility(8);
        animateViews(-1, false, (View) this.f18917i);
        animateViews(-1, false, (View) this.f18927n);
        animateViews(-1, false, (View) this.f18929o);
        animateViews(-1, false, (View) this.f18925m);
        animateViews(-1, false, (View) this.f18931p);
        animateViews(-1, false, (View) this.f18902Y);
        animateViews(-1, false, (View) this.f18903Z);
        this.f18908c0.setVisibility(0);
        this.f18909d0.setVisibility(8);
        this.f18901W = new ArrayList(vVItem.f18959l.size());
        int size = vVarA == null ? 0 : vVarA.d.size();
        for (int i12 = 0; i12 < vVItem.f18959l.size(); i12++) {
            Long l8 = (Long) vVItem.f18959l.get(i12);
            long jLongValue = l8.longValue();
            if (i12 < size) {
                this.f18901W.add(l8);
            } else {
                this.f18901W.add(Long.valueOf(-jLongValue));
            }
        }
        if (size > 0) {
            this.f18908c0.setVisibility(8);
            yh();
        } else {
            We(false, this.f18921k, this.f18931p);
        }
        this.f18900V.setDurationList(this.f18901W);
        animateViews(1, false, (View) this.f18900V);
        this.f18906b0 = new TextureVideoView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        Rect rectF = com.android.camera.data.data.v.f();
        if (C3294f.z()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (!C3593b.T() || C3294f.f28108n) {
                layoutParams.topMargin = rectF.top;
                layoutParams.setMarginStart(rectF.left);
                layoutParams.width = rectF.width();
                layoutParams.height = rectF.height();
            } else {
                layoutParams.topMargin = rectF.left;
                layoutParams.setMarginStart(0);
                layoutParams.width = rectF.height();
                layoutParams.height = rectF.width();
            }
        }
        this.f18913g.removeAllViews();
        this.f18913g.setBackground(null);
        this.f18913g.addView(this.f18906b0, layoutParams);
        this.f18915h.setLayoutParams(layoutParams);
        this.f18906b0.setLoop(true);
        this.f18906b0.setClearSurface(true);
        this.f18906b0.setScaleType(6);
        this.f18906b0.setRotateDegrees(C3294f.z() ? 0 : 90);
        this.f18906b0.setVisibility(4);
        this.f18906b0.setMediaPlayerCallback(new k(this));
        this.f18906b0.setOnClickListener(new l(this));
    }

    public final void Cf() {
        if (this.f18905a0 || Yf()) {
            return;
        }
        Log.d(this.TAG, "startConcat", new Object[0]);
        this.f18914g0.updateState(3);
        final int i10 = C3294f.f28108n ? 0 : 90;
        Y3.a aVarA = Y3.a.a();
        String strHg = aVarA != null ? aVarA.Hg(0) : "";
        if (!TextUtils.isEmpty(strHg) && C3177a.a(strHg)) {
            Single.just(strHg).map(new Function() { // from class: com.xiaomi.microfilm.vlog.vv.i
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) throws IOException {
                    int i11;
                    E3.j jVar;
                    String str = (String) obj;
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    try {
                        mediaMetadataRetriever.setDataSource(str);
                        Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L);
                        if (frameAtTime == null || (i11 = i10) == 0) {
                            jVar = new E3.j(frameAtTime);
                        } else {
                            int width = frameAtTime.getWidth();
                            int height = frameAtTime.getHeight();
                            Matrix matrix = new Matrix();
                            matrix.setRotate(i11, width / 2.0f, height / 2.0f);
                            Bitmap bitmap = null;
                            try {
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(frameAtTime, 0, 0, width, height, matrix, true);
                                if (frameAtTime != bitmapCreateBitmap) {
                                    frameAtTime.recycle();
                                    frameAtTime = bitmapCreateBitmap;
                                }
                                bitmap = frameAtTime;
                            } catch (Exception unused) {
                            } catch (OutOfMemoryError unused2) {
                                Log.d("FragmentVVProcess", "rotate out of memory", new Object[0]);
                            }
                            jVar = new E3.j(bitmap);
                        }
                        mediaMetadataRetriever.close();
                        return jVar;
                    } catch (Throwable th2) {
                        try {
                            mediaMetadataRetriever.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            }).subscribeOn(CameraSchedulers.sCameraWorkScheduler).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Qc.q(this, 7));
        }
        if (this.f18906b0.getPreviewSurface() != null) {
            Surface previewSurface = this.f18906b0.getPreviewSurface();
            if (!Yf()) {
                this.f18914g0.updateState(6);
                Y3.a aVarA2 = Y3.a.a();
                if (aVarA2 != null) {
                    aVarA2.Q2(previewSurface);
                }
            }
        } else {
            this.f18905a0 = true;
        }
        Z2.b(getDegree(), 0, getActivity());
    }

    public final boolean Eg() {
        ArrayList arrayList = this.f18901W;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator it = this.f18901W.iterator();
        while (it.hasNext()) {
            if (((Long) it.next()).longValue() <= 0) {
                return false;
            }
        }
        return true;
    }

    public final void Fh(boolean z4) {
        if (this.f18933q.getVisibility() == 0) {
            this.f18933q.setVisibility(8);
        }
        if (this.f18923l.getVisibility() == 0) {
            this.f18923l.setVisibility(8);
            this.f18923l.clearAnimation();
        }
        if (this.f18935r.getVisibility() == 0) {
            this.f18935r.setVisibility(8);
        }
        zh(false, false);
        this.f18914g0.rollbackData();
        ArrayList arrayList = this.f18901W;
        if (arrayList != null) {
            arrayList.clear();
        }
        if (this.f18934q0 != null) {
            if (this.f18940t0 && this.f18928n0.getVisibility() == 0) {
                if (this.f18930o0.isChecked()) {
                    if (this.f18934q0.d.size() > 0) {
                        Log.d(this.TAG, "checked: confirm", new Object[0]);
                        v vVar = this.f18934q0;
                        vVar.getClass();
                        for (File file : new File(vVar.f19025f).listFiles()) {
                            if (file.getName().startsWith("d_")) {
                                C2712j.I(file);
                            }
                        }
                        File file2 = new File(vVar.f19027h);
                        File file3 = new File(vVar.f19026g);
                        if (file2.exists()) {
                            file2.renameTo(file3);
                        }
                    } else {
                        Log.d(this.TAG, "checked: remove", new Object[0]);
                        this.f18934q0.b();
                    }
                } else if (this.f18934q0.e.size() > 0) {
                    Log.d(this.TAG, "uncheck: undo", new Object[0]);
                    this.f18934q0.c();
                } else {
                    Log.d(this.TAG, "uncheck: remove", new Object[0]);
                    this.f18934q0.b();
                }
            } else if (this.f18934q0.e.size() <= 0 || z4) {
                Log.d(this.TAG, "finish: remove", new Object[0]);
                this.f18934q0.b();
            } else {
                Log.d(this.TAG, "finish: undo", new Object[0]);
                this.f18934q0.c();
            }
        }
        InterfaceC1088p.impl().ifPresent(new C0704l(z4, 2));
    }

    @Override // Y3.g
    @JacocoForceIgnore
    public final void H() {
        if (isAdded() && Eg()) {
            onSnapClick();
        }
    }

    @Override // Y3.g
    public final void K1(int i10, long j10) {
        this.f18937s = false;
        if (i10 >= this.f18901W.size()) {
            Log.e(this.TAG, C0594m2.i(this.f18901W, Mf.f.g(i10, "onRecordingFragmentUpdate index : ", " mDurationList.size() : ")), new Object[0]);
            return;
        }
        this.f18901W.set(i10, Long.valueOf(j10));
        VVProgressView vVProgressView = this.f18900V;
        Mc.a aVar = vVProgressView.f18853a;
        if (i10 < aVar.d.size()) {
            aVar.d.set(i10, Long.valueOf(j10));
        }
        vVProgressView.invalidate();
        yh();
    }

    public final boolean Yf() {
        return this.f18914g0.getCurrentState() == 6;
    }

    public final void Zh() {
        int i10;
        this.f18939t = false;
        if (this.f18944y) {
            return;
        }
        zh(false, false);
        Intent intentA = C1111a.a(this.f18941u, true);
        PackageManager packageManager = getContext().getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intentA, 65536);
        if (listQueryIntentActivities == null || listQueryIntentActivities.isEmpty()) {
            Log.d(this.TAG, "no IntentActivities", new Object[0]);
            return;
        }
        if (this.f18926m0 == null && C3290b.f()) {
            mf(this.f18916h0);
            mf(this.f18918i0);
            mf(this.f18924l0);
        }
        if (this.f18920j0) {
            i10 = 0;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f18918i0.getLayoutParams();
            marginLayoutParams.height = C0542c0.e(VVShareAdapter.e(getContext()), getContext().getResources().getDimensionPixelSize(R.dimen.dx1), listQueryIntentActivities.size() > 4 ? 2 : 1, marginLayoutParams.height);
            int i11 = marginLayoutParams.width / 4;
            this.f18920j0 = true;
            i10 = i11;
        }
        VVShareAdapter vVShareAdapter = this.f18926m0;
        if (vVShareAdapter == null || vVShareAdapter.f18963a.size() != listQueryIntentActivities.size()) {
            this.f18926m0 = new VVShareAdapter(getContext(), packageManager, listQueryIntentActivities, this, i10);
            PagerGridLayoutManager pagerGridLayoutManager = new PagerGridLayoutManager();
            pagerGridLayoutManager.f19016s = new m(this);
            int iCeil = (int) Math.ceil(listQueryIntentActivities.size() / 8.0f);
            this.f18924l0.a(iCeil);
            if (iCeil <= 1) {
                this.f18924l0.setVisibility(8);
            } else {
                this.f18924l0.setVisibility(0);
            }
            if (this.f18922k0 == null) {
                this.f18922k0 = new PagerGridSnapHelper();
                this.f18918i0.setLayoutManager(pagerGridLayoutManager);
                this.f18922k0.attachToRecyclerView(this.f18918i0);
            }
            this.f18918i0.setAdapter(this.f18926m0);
        } else {
            VVShareAdapter vVShareAdapter2 = this.f18926m0;
            vVShareAdapter2.f18963a = listQueryIntentActivities;
            vVShareAdapter2.notifyDataSetChanged();
        }
        int i12 = C3294f.f28108n ? 0 : 90;
        RotatableDialogFragment rotatableDialogFragment = new RotatableDialogFragment(getContext(), this.f18916h0, null, new RunnableC0532a0(this, 24), new com.google.android.material.search.k(this, 4));
        rotatableDialogFragment.hb(i12, -1, -1, -1, R.string.gm_);
        rotatableDialogFragment.setDismissCallback(new X0.a(this, rotatableDialogFragment));
        Xb.u.a(getParentFragmentManager(), rotatableDialogFragment, "tag_dialog_fragment_share");
        this.f18940t0 = true;
        animateViews(-1, false, (View) this.f18917i);
    }

    public final void ah(boolean z4) {
        Log.d(this.TAG, O.b("combineFinished ", z4), new Object[0]);
        if (z4) {
            ActivityBase activityBase = (ActivityBase) getContext();
            if (activityBase == null || activityBase.Si().f18266i == null || activityBase.Si().f18266i.getModuleIndex() != 179) {
                Log.w(this.TAG, "combineSuccess and share is not allowed!!!", new Object[0]);
            } else {
                ((LiveModuleSubVV) activityBase.Si().f18266i).startSaveToLocal();
            }
        }
        this.f18912f0.post(this.b);
        this.f18912f0.removeCallbacks(this.f18904a);
        if (this.f18939t && z4) {
            Log.d(this.TAG, "combineFinished and share", new Object[0]);
            return;
        }
        Log.d(this.TAG, "combineFinished and finish", new Object[0]);
        Handler handler = this.f18943x;
        if (handler != null) {
            handler.post(new E1(this, 26));
        }
    }

    @Override // Y3.g
    public final void b() {
        h();
    }

    @Override // com.android.camera.ui.j0
    public final boolean blockSnap() {
        return false;
    }

    @Override // Y3.g
    public final void c() {
        this.f18937s = false;
        if (C0628t2.f402f.d) {
            this.f18921k.setContentDescription(getString(R.string.eu4));
        }
    }

    @Override // com.android.camera.ui.j0
    public final boolean canMultiCaptureByRunningCondition() {
        return false;
    }

    @Override // com.android.camera.ui.j0
    public final Boolean canMultiCaptureByStableCondition() {
        return Boolean.FALSE;
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.ui.j0
    public final boolean canSnap() {
        return true;
    }

    @Override // Y3.g
    public final void d() {
        this.f18937s = true;
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, true, false, false);
        bVarB.a();
        this.f18921k.l(bVarB);
    }

    @Override // Y3.g
    public final void f() {
        this.f18909d0.setVisibility(8);
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, false, false, false);
        bVarB.a();
        this.f18921k.t(bVarB);
        if (C0628t2.f402f.d) {
            this.f18921k.setContentDescription(getString(R.string.eu4));
        }
    }

    @Override // Y3.g
    public final void g(Uri uri, String str) {
        this.f18941u = uri;
        if (this.f18939t) {
            this.f18929o.setVisibility(0);
            this.f18935r.setVisibility(8);
            Zh();
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return Utf8.REPLACEMENT_CODE_POINT;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eeb;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentVVProcess";
    }

    @Override // Y3.g
    public final void h() {
        long jAbs;
        animateViews(-1, true, (View) this.f18902Y);
        animateViews(-1, true, (View) this.f18903Z);
        animateViews(-1, true, (View) this.f18900V);
        this.f18908c0.setVisibility(8);
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, true, false, false);
        bVarB.a();
        Iterator it = this.f18901W.iterator();
        while (true) {
            jAbs = 0;
            if (!it.hasNext()) {
                break;
            }
            long jLongValue = ((Long) it.next()).longValue();
            if (jLongValue < 0) {
                jAbs = Math.abs(jLongValue);
                break;
            }
        }
        bVarB.d((int) jAbs);
        this.f18921k.t(bVarB);
        if (C0628t2.f402f.d) {
            this.f18921k.setContentDescription(getString(R.string.eu_));
        }
    }

    @Override // Y3.g
    public final ContentValues i() {
        return this.f18942w;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @SuppressLint({"WrongConstant"})
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f18907c = view;
        this.f18911f = (FrameLayout) view.findViewById(R.id.vv_preview_top);
        this.f18913g = (FrameLayout) view.findViewById(R.id.vv_preview_layout);
        this.f18915h = (FrameLayout) view.findViewById(R.id.vv_process_video_cover);
        this.f18933q = (ProgressBar) view.findViewById(R.id.vv_concat_progress);
        this.f18935r = (ProgressBar) view.findViewById(R.id.vv_share_progress);
        CameraSnapView cameraSnapView = (CameraSnapView) view.findViewById(R.id.vv_preview_save_circle);
        this.f18921k = cameraSnapView;
        cameraSnapView.setSnapListener(this);
        this.f18923l = (ImageView) view.findViewById(R.id.vv_preview_operation_image);
        this.f18925m = (LottieAnimationView) view.findViewById(R.id.vv_preview_save);
        ImageView imageView = (ImageView) view.findViewById(R.id.vv_preview_back);
        this.f18927n = imageView;
        imageView.setImageDrawable(getContext().getDrawable(R.drawable.ic_vector_close_cv));
        ImageView imageView2 = (ImageView) view.findViewById(R.id.vv_preview_share);
        this.f18929o = imageView2;
        imageView2.setImageDrawable(getContext().getDrawable(R.drawable.ic_vector_share_cv));
        ImageView imageView3 = (ImageView) view.findViewById(R.id.vv_preview_play);
        this.f18917i = imageView3;
        imageView3.setImageDrawable(C1504h.d(R.drawable.ic_vector_play_cv, getContext(), R.drawable.ic_vector_play_cv_bg));
        this.f18919j = (ImageView) view.findViewById(R.id.vv_preview_thumb);
        this.f18931p = (ImageView) view.findViewById(R.id.vv_preview_next);
        this.f18910e0 = (TextView) view.findViewById(R.id.vv_stability_newTip_text);
        this.f18912f0 = view.findViewById(R.id.vv_preview_center);
        ImageView imageView4 = (ImageView) view.findViewById(R.id.vv_segment_reverse);
        this.f18902Y = imageView4;
        imageView4.setImageDrawable(C1504h.d(R.drawable.ic_vector_reverse_cv, getContext(), R.drawable.ic_vector_reverse_cv_bg));
        ImageView imageView5 = (ImageView) view.findViewById(R.id.vv_segment_preview);
        this.f18903Z = imageView5;
        imageView5.setImageDrawable(C1504h.d(R.drawable.ic_vector_play_cv, getContext(), R.drawable.ic_vector_play_cv_bg));
        this.f18908c0 = (TextView) view.findViewById(R.id.vv_process_hint);
        this.f18909d0 = (TextView) view.findViewById(R.id.gwq);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.efj, (ViewGroup) null);
        this.f18928n0 = viewInflate;
        this.f18930o0 = (CheckBox) viewInflate.findViewById(R.id.dialog_checkbox);
        this.f18932p0 = (TextView) this.f18928n0.findViewById(R.id.dialog_checkbox_message);
        this.f18928n0.setOnClickListener(new H1.g(this, 4));
        View viewInflate2 = LayoutInflater.from(getContext()).inflate(R.layout.efk, (ViewGroup) null);
        this.f18916h0 = viewInflate2;
        RecyclerView recyclerView = (RecyclerView) viewInflate2.findViewById(R.id.share_recyclerview);
        this.f18918i0 = recyclerView;
        recyclerView.setFocusable(false);
        this.f18924l0 = (PageIndicatorView) this.f18916h0.findViewById(R.id.share_recyclerview_indicator);
        this.f18900V = (VVProgressView) view.findViewById(R.id.vv_progress);
        this.f18921k.setOnClickListener(this);
        this.f18925m.setOnClickListener(this);
        this.f18927n.setOnClickListener(this);
        this.f18929o.setOnClickListener(this);
        this.f18917i.setOnClickListener(this);
        this.f18902Y.setOnClickListener(this);
        this.f18903Z.setOnClickListener(this);
        this.f18931p.setOnClickListener(this);
        this.f18911f.setOnClickListener(this);
        M.i.j(0.98f, this.f18927n, this.f18929o, this.f18917i, this.f18902Y, this.f18903Z, this.f18931p);
        M.i.j(0.98f, this.f18925m);
        this.d = (FrameLayout) view.findViewById(R.id.vv_preview_bottom_action);
        this.e = (FrameLayout) view.findViewById(R.id.vv_preview_bottom_parent);
        com.android.camera.data.observeable.d dVar = (com.android.camera.data.observeable.d) Z.a.d().a(com.android.camera.data.observeable.d.class);
        this.f18914g0 = dVar;
        dVar.f12839a.a(this).subscribe(new A2(this, 6));
        if (this.mCurrentMode != 179) {
            y();
        } else {
            Af();
        }
    }

    @Override // com.android.camera.ui.j0
    public final boolean isFeatureEnable() {
        return true;
    }

    public final void mi() {
        Log.d(this.TAG, "startSave", new Object[0]);
        if (this.f18905a0) {
            return;
        }
        this.f18912f0.postDelayed(this.f18904a, X.d.f9967a);
        this.f18914g0.updateState(7);
        if (this.f18942w == null) {
            ((LiveModuleSubVV) ((ActivityBase) getContext()).Si().f18266i).showPreview();
        }
        if (this.f18936r0 != null) {
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_vlog";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c(this.f18936r0.f18951a, "attr_vv_template_name_save");
            iVar.d();
        }
        Completable.create(new j(this, this.f18942w.getAsString("_data"))).subscribeOn(CameraSchedulers.sCameraSetupScheduler).subscribe();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        Af();
    }

    @Override // Y3.g
    public final void o() {
        int i10;
        if (this.f18940t0 || this.f18914g0.getCurrentState() == 7) {
            return;
        }
        ArrayList arrayList = this.f18901W;
        if (arrayList == null || arrayList.size() <= 0) {
            i10 = 0;
        } else {
            i10 = 0;
            for (int i11 = 0; i11 < this.f18901W.size(); i11++) {
                if (((Long) this.f18901W.get(i11)).longValue() > 0) {
                    i10++;
                }
            }
        }
        v vVar = this.f18934q0;
        int size = vVar == null ? 0 : vVar.e.size();
        final boolean z4 = size > 0;
        final boolean z7 = this.f18927n.getVisibility() == 0;
        if ((i10 == 0 && size == 0) || z7) {
            this.f18928n0.setVisibility(8);
            this.f18930o0.setChecked(false);
        } else {
            this.f18928n0.setVisibility(0);
            this.f18930o0.setChecked(true);
            this.f18932p0.setText(R.string.fp5);
        }
        this.f18930o0.setOnCheckedChangeListener(new com.android.camera2.compat.theme.custom.mm.cinemaster.view.c(this, 1));
        int i12 = C3294f.f28108n ? 0 : 90;
        RotatableDialogFragment rotatableDialogFragment = new RotatableDialogFragment(getContext(), this.f18928n0.getVisibility() == 0 ? this.f18928n0 : null, new Runnable() { // from class: com.xiaomi.microfilm.vlog.vv.h
            @Override // java.lang.Runnable
            public final void run() {
                FragmentVVProcess.Td(this.f18991a, z4, z7);
            }
        }, new RunnableC0648x2(this, 23), new RunnableC0616r0(this, 29));
        rotatableDialogFragment.hb(i12, R.string.fp4, -1, R.string.fp3, R.string.gm_);
        rotatableDialogFragment.setDismissCallback(new C1481b(this, rotatableDialogFragment));
        Xb.u.a(getParentFragmentManager(), rotatableDialogFragment, "tag_dialog_fragment_exit");
        this.f18940t0 = true;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z4);
        sb2.append("_");
        sb2.append(z7);
        sb2.append("_");
        sb2.append(this.f18928n0.getVisibility() == 0);
        String string = sb2.toString();
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_vlog";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(string, "attr_key_vv_exit_2");
        iVar.d();
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        TextureVideoView textureVideoView = this.f18906b0;
        if (textureVideoView == null || !textureVideoView.c()) {
            return rf("tag_dialog_fragment_exit") || sf();
        }
        ri(true);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10;
        if (this.f18933q.getVisibility() == 0 || this.f18923l.getVisibility() == 0 || this.f18935r.getVisibility() == 0 || this.f18940t0) {
        }
        switch (view.getId()) {
            case R.id.live_share_item /* 2131428511 */:
                LogU.i(this.TAG, "onClick: live_share_item");
                sf();
                C1111a.d(getContext(), this.f18941u, true);
                break;
            case R.id.vv_dialog /* 2131429792 */:
                LogU.i(this.TAG, "onClick: vv_dialog");
                break;
            case R.id.vv_preview_back /* 2131429818 */:
                LogU.i(this.TAG, "onClick: vv_preview_back");
                o();
                break;
            case R.id.vv_preview_next /* 2131429830 */:
                LogU.i(this.TAG, "onClick: vv_preview_next");
                if (Eg()) {
                    C1439d.f().r();
                    si("value_vv_click_play_all", this.f18936r0.f18951a);
                    Cf();
                    break;
                }
                break;
            case R.id.vv_preview_play /* 2131429832 */:
                LogU.i(this.TAG, "onClick: vv_preview_play");
                si("value_vv_click_play_all_resume", this.f18936r0.f18951a);
                if (!Yf()) {
                    if (this.f18914g0.getCurrentState() != 5) {
                        Cf();
                    } else {
                        Y3.a aVarA = Y3.a.a();
                        if (aVarA == null) {
                            Log.w(this.TAG, "resumePlay failed, vv is null", new Object[0]);
                        } else {
                            this.f18914g0.updateState(6);
                            aVarA.q();
                        }
                    }
                    break;
                }
                break;
            case R.id.vv_preview_save /* 2131429833 */:
                LogU.i(this.TAG, "onClick: vv_preview_save");
                si("value_vv_click_play_save", this.f18936r0.f18951a);
                if (this.f18941u != null) {
                    Fh(true);
                } else {
                    mi();
                }
                break;
            case R.id.vv_preview_share /* 2131429835 */:
                LogU.i(this.TAG, "onClick: vv_preview_share");
                si("value_vv_click_play_share", this.f18936r0.f18951a);
                if (this.f18941u != null) {
                    Zh();
                } else {
                    this.f18939t = true;
                    mi();
                }
                break;
            case R.id.vv_segment_preview /* 2131429842 */:
                LogU.i(this.TAG, "onClick: vv_segment_preview");
                com.android.camera.data.observeable.d dVar = this.f18914g0;
                if (dVar == null || dVar.getCurrentState() == 1) {
                    si("value_vv_click_play_segment", this.f18936r0.f18951a);
                    LogU.i(this.TAG, "previewLastSegment");
                    ArrayList arrayList = this.f18901W;
                    if (arrayList == null || arrayList.size() <= 0) {
                        i10 = 0;
                    } else {
                        i10 = 0;
                        for (int i11 = 0; i11 < this.f18901W.size(); i11++) {
                            if (((Long) this.f18901W.get(i11)).longValue() > 0) {
                                i10 = i11;
                            }
                        }
                    }
                    this.d.setVisibility(4);
                    this.f18911f.setVisibility(0);
                    this.f18913g.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                    this.f18906b0.setVisibility(0);
                    Y3.a aVarA2 = Y3.a.a();
                    if (aVarA2 != null) {
                        this.f18906b0.setVideoPath(aVarA2.Hg(i10));
                        this.f18906b0.i();
                    }
                }
                break;
            case R.id.vv_segment_reverse /* 2131429843 */:
                LogU.i(this.TAG, "onClick: vv_segment_reverse");
                com.android.camera.data.observeable.d dVar2 = this.f18914g0;
                if (dVar2 == null || dVar2.getCurrentState() == 1) {
                    si("value_vv_reverse", this.f18936r0.f18951a);
                    this.f18928n0.setVisibility(8);
                    int i12 = C3294f.f28108n ? 0 : 90;
                    RotatableDialogFragment rotatableDialogFragment = new RotatableDialogFragment(getContext(), null, new U3(this, 16), new F(this, 26), new X3(this, 21));
                    rotatableDialogFragment.hb(i12, R.string.fqt, -1, R.string.fqs, R.string.gm_);
                    rotatableDialogFragment.setDismissCallback(new Uc.a(4, this, rotatableDialogFragment));
                    Xb.u.a(getParentFragmentManager(), rotatableDialogFragment, "tag_dialog_fragment_exit");
                    this.f18940t0 = true;
                }
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.f18912f0.removeCallbacks(this.f18904a);
        this.f18912f0.removeCallbacks(this.b);
        if (this.f18912f0.getVisibility() == 0) {
            this.f18912f0.setVisibility(8);
        }
        super.onDestroy();
        this.f18923l.clearAnimation();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.f18944y = true;
        zh(true, false);
        rf("tag_dialog_fragment_exit");
        sf();
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f18944y = false;
        if (getActivity() != null) {
            getActivity().setVolumeControlStream(3);
        }
        if (this.f18914g0.getCurrentState() == 2 || this.f18914g0.getCurrentState() == 5) {
            animateViews(1, true, (View) this.f18917i);
        }
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapClick() {
        if (this.f18933q.getVisibility() == 0 || this.f18923l.getVisibility() == 0 || this.f18935r.getVisibility() == 0) {
            return;
        }
        if (this.f18931p.getVisibility() == 0) {
            this.f18931p.performClick();
            return;
        }
        if (this.f18925m.getVisibility() == 0) {
            this.f18925m.performClick();
            return;
        }
        Camera camera = (Camera) getContext();
        if (camera == null || camera.f11991m) {
            return;
        }
        J j10 = camera.Si().f18266i;
        if ((j10 == null || !j10.getUserEventMgr().isIgnoreTouchEvent() || j10.getCameraManager().i0()) && this.mCurrentMode == 179 && !this.f18937s) {
            si("value_vv_start_segment_" + (this.f18934q0.d.size() + 1), this.f18936r0.f18951a);
            InterfaceC1088p.impl().ifPresent(new com.android.camera.features.mode.capture.j(23));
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
    public final void onTrackSnapTaken(long j10) {
    }

    @Override // Y3.g
    public final void p(ContentValues contentValues) {
        this.f18941u = null;
        this.f18942w = contentValues;
        if (this.f18943x == null) {
            this.f18943x = new Handler(Looper.getMainLooper());
        }
        C3134a c3134a = new C3134a(Global.getApplication());
        this.f18938s0 = c3134a;
        c3134a.a();
        this.f18938s0.d = this.f18942w;
    }

    @Override // Y3.g
    public final void p6(v vVar) {
        this.f18934q0 = vVar;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        Af();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(Y3.g.class, this);
        registerBackStack(this);
    }

    public final boolean rf(String str) {
        DialogFragment dialogFragment = (DialogFragment) getParentFragmentManager().findFragmentByTag(str);
        if (dialogFragment == null) {
            return false;
        }
        dialogFragment.dismissAllowingStateLoss();
        this.f18940t0 = false;
        return true;
    }

    public final void ri(boolean z4) {
        A.i("stopSegmentPreview fromUser=", this.TAG, z4);
        if (z4) {
            si("value_vv_click_play_segement_exit", this.f18936r0.f18951a);
        }
        this.f18906b0.j();
        this.f18906b0.setVideoFileDescriptor(null);
        this.f18906b0.setVisibility(4);
        this.f18911f.setVisibility(8);
        this.d.setVisibility(0);
        this.f18913g.setBackground(null);
    }

    public final boolean sf() {
        if (!rf("tag_dialog_fragment_share")) {
            return false;
        }
        animateViews(1, true, (View) this.f18917i);
        this.f18919j.setVisibility(0);
        return true;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(Y3.g.class, this);
        unRegisterBackStack(this);
    }

    @Override // Y3.g
    public final void updateRecordingTime(String str) {
        this.f18921k.setDurationText(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0030  */
    @Override // com.android.camera.fragment.AbstractFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateView(View view, @Nullable Bundle bundle) {
        boolean z4 = C3294f.z();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f18911f.getLayoutParams();
        marginLayoutParams.topMargin = C3290b.H();
        if (C3290b.b()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                marginLayoutParams.height = 0;
            } else {
                marginLayoutParams.height = C3290b.E();
            }
        }
        this.f18911f.setLayoutParams(marginLayoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f18900V.getLayoutParams();
        Rect rectP = C3290b.p(1);
        if (z4) {
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                ((FrameLayout.LayoutParams) this.f18900V.getLayoutParams()).gravity = 17;
                ViewCompat.setRotation(this.f18900V, -90.0f);
                marginLayoutParams2.topMargin = getContext().getResources().getDimensionPixelSize(R.dimen.dwm) + (rectP.height() / 2);
            } else {
                if (marginLayoutParams2.height > rectP.height()) {
                    marginLayoutParams2.height = (int) (rectP.height() * 0.85f);
                }
                marginLayoutParams2.topMargin = ((rectP.height() - marginLayoutParams2.height) / 2) + rectP.top;
            }
        }
        this.f18912f0.setVisibility(8);
        int i10 = rectP.top;
        int iHeight = (i10 - ((C3294f.f28100f - i10) - rectP.height())) / 2;
        ((ViewGroup.MarginLayoutParams) this.f18908c0.getLayoutParams()).topMargin = iHeight;
        ((ViewGroup.MarginLayoutParams) this.f18909d0.getLayoutParams()).topMargin = iHeight;
        float f10 = z4 ? 0 : 90;
        ViewCompat.setRotation(this.f18917i, f10);
        ViewCompat.setRotation(this.f18921k, f10);
        ViewCompat.setRotation(this.f18925m, f10);
        ViewCompat.setRotation(this.f18927n, f10);
        ViewCompat.setRotation(this.f18929o, f10);
        ViewCompat.setRotation(this.f18931p, f10);
        ViewCompat.setRotation(this.f18902Y, f10);
        ViewCompat.setRotation(this.f18903Z, f10);
        ViewCompat.setRotation(this.f18908c0, f10);
        ViewCompat.setRotation(this.f18909d0, f10);
        ViewCompat.setRotation(this.f18912f0, f10);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f18910e0.getLayoutParams();
        layoutParams.topMargin = androidx.appcompat.widget.a.b(C3294f.f28100f, C3294f.f28101g, 2, getContext().getResources().getDimensionPixelSize(R.dimen.dx8));
        this.f18910e0.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
        if (z4) {
            boolean z11 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                layoutParams2.gravity = GravityCompat.END;
                layoutParams2.width = C3290b.C();
                layoutParams2.setMarginEnd(C3290b.B());
                layoutParams2.setMarginStart(C3294f.f28102h - layoutParams2.width);
                int fatAlignHorizontal = getFatAlignHorizontal();
                alignSnapBottom(fatAlignHorizontal, this.f18927n, this.f18903Z);
                alignSnapTop(fatAlignHorizontal, this.f18902Y, this.f18929o, this.f18935r);
                C1504h.f(!C3294f.f28108n, this.f18927n, this.f18903Z, this.f18902Y, this.f18929o, this.f18935r, this.f18917i);
            } else {
                layoutParams2.gravity = 80;
                layoutParams2.height = C3290b.i();
                marginLayoutParams3.height = Math.round(C3290b.h() * 0.7f);
                marginLayoutParams3.bottomMargin = C3290b.j();
                marginLayoutParams3.topMargin = Math.round(C3290b.h() * 0.3f);
                if (C3290b.f()) {
                    boolean z12 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.k0();
                }
                r5.c.d(getContext(), this.f18927n, this.f18903Z);
                r5.c.e(getContext(), this.f18902Y, this.f18929o, this.f18935r);
                C1504h.f(false, this.f18927n, this.f18903Z, this.f18902Y, this.f18929o, this.f18935r, this.f18917i);
            }
        }
        this.d.setLayoutParams(layoutParams2);
        this.e.setLayoutParams(marginLayoutParams3);
    }

    @Override // Y3.g
    public final C3134a w() {
        return this.f18938s0;
    }

    @Override // Y3.g
    public final void y() {
        View view = this.f18907c;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void yh() {
        Iterator it = this.f18901W.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (((Long) it.next()).longValue() > 0) {
                i10++;
            }
        }
        animateViews(1, true, (View) this.f18900V);
        if (i10 == 0) {
            animateViews(-1, true, (View) this.f18902Y);
            animateViews(-1, true, (View) this.f18903Z);
            animateViews(-1, true, (View) this.f18931p);
            We(false, this.f18921k, this.f18931p);
            return;
        }
        if (i10 == this.f18901W.size()) {
            animateViews(1, true, (View) this.f18902Y);
            animateViews(1, true, (View) this.f18903Z);
            animateViews(1, true, (View) this.f18931p);
            We(true, this.f18921k, this.f18931p);
            return;
        }
        animateViews(1, true, (View) this.f18902Y);
        animateViews(1, true, (View) this.f18903Z);
        animateViews(-1, true, (View) this.f18931p);
        We(false, this.f18921k, this.f18931p);
    }

    public final void zh(boolean z4, boolean z7) {
        TextureVideoView textureVideoView = this.f18906b0;
        if (textureVideoView != null && textureVideoView.c()) {
            ri(z7);
            return;
        }
        if (Yf()) {
            if (z4) {
                this.f18914g0.updateState(2);
            } else {
                this.f18914g0.updateState(5);
            }
            Y3.a aVarA = Y3.a.a();
            if (aVarA != null) {
                if (z7) {
                    si("value_vv_click_play_all_pause", this.f18936r0.f18951a);
                }
                aVarA.k();
                return;
            }
            return;
        }
        if (z4 && this.f18914g0.getCurrentState() == 5) {
            this.f18914g0.updateState(2);
            return;
        }
        TextureVideoView textureVideoView2 = this.f18906b0;
        if (textureVideoView2 != null) {
            if ((textureVideoView2.e == null && textureVideoView2.f16644f == null && textureVideoView2.f16645g == null) || this.f18914g0.getCurrentState() == 5) {
                return;
            }
            ri(z7);
        }
    }
}
