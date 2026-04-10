package com.android.camera.fragment.watermark.wmSettingV2.preview;

import A.C0581k;
import A.C0598n1;
import A.C0607p0;
import A.C0611q;
import A.M;
import A.O;
import A.RunnableC0567h0;
import A.S;
import A.S3;
import A3.C0740x0;
import Bg.l;
import F2.a;
import H2.g;
import L9.r;
import Mf.f;
import N3.d;
import S3.b;
import V3.InterfaceC1065d0;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b3.C1342b;
import b3.C1345e;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.fragment.watermark.wmSettingV2.preview.FragmentWatermarkPreview;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.u0;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import n9.C3012E;
import n9.I;
import s0.C3294f;
import vc.EnumC3506b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentWatermarkPreview extends BaseFragmentV2 implements b, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f15264a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap f15265c;
    public boolean d = false;

    public static /* synthetic */ void Cb(FragmentWatermarkPreview fragmentWatermarkPreview, Bitmap bitmap) {
        fragmentWatermarkPreview.getClass();
        boolean zO = Ti.b.o();
        boolean zBooleanValue = ((Boolean) InterfaceC1065d0.impl().map(new C0581k(6)).orElse(Boolean.FALSE)).booleanValue();
        boolean zC = r.c();
        View view = fragmentWatermarkPreview.f15264a;
        if (view == null || fragmentWatermarkPreview.d || !zO || zBooleanValue || !zC) {
            return;
        }
        view.setVisibility(0);
        if (bitmap != null) {
            ((ImageView) fragmentWatermarkPreview.f15264a.findViewById(R.id.preview_watermark)).setImageBitmap(bitmap);
            Log.d(fragmentWatermarkPreview.TAG, "setWatermarkContent success", new Object[0]);
        }
    }

    public static /* synthetic */ void Db(FragmentWatermarkPreview fragmentWatermarkPreview) {
        fragmentWatermarkPreview.getClass();
        try {
            fragmentWatermarkPreview.wc();
        } catch (Exception e) {
            Log.e(fragmentWatermarkPreview.TAG, S.h(e, new StringBuilder("updateWmPreview: error ")), new Object[0]);
        }
    }

    public static /* synthetic */ void Fb(FragmentWatermarkPreview fragmentWatermarkPreview) {
        fragmentWatermarkPreview.getClass();
        try {
            fragmentWatermarkPreview.wc();
        } catch (Exception e) {
            Log.e(fragmentWatermarkPreview.TAG, S.h(e, new StringBuilder("updateWmPreview: error ")), new Object[0]);
        }
    }

    public static void Zb(FragmentWatermarkPreview fragmentWatermarkPreview, boolean z4, boolean z7) {
        fragmentWatermarkPreview.getClass();
        try {
            boolean zBooleanValue = ((Boolean) InterfaceC1065d0.impl().map(new C0607p0(13)).orElse(Boolean.FALSE)).booleanValue();
            Log.d(fragmentWatermarkPreview.TAG, "updateWmPreview：isBeautyShowing > " + zBooleanValue + ", isShowPreview >" + z4 + ", isSupportCurrentWm > " + z7, new Object[0]);
            if (z4 && !zBooleanValue && z7) {
                fragmentWatermarkPreview.jc();
                return;
            }
            View view = fragmentWatermarkPreview.f15264a;
            if (view != null) {
                view.setVisibility(8);
            }
            Bitmap bitmap = fragmentWatermarkPreview.f15265c;
            if (bitmap != null) {
                bitmap.recycle();
                fragmentWatermarkPreview.f15265c = null;
            }
            g.c.f3288a.g(fragmentWatermarkPreview.getClass().getSimpleName());
        } catch (Exception e) {
            Log.e(fragmentWatermarkPreview.TAG, S.h(e, new StringBuilder("updateWmPreview: error ")), new Object[0]);
        }
    }

    public static /* synthetic */ void ac(FragmentWatermarkPreview fragmentWatermarkPreview, int i10, boolean z4) {
        View view;
        String str = fragmentWatermarkPreview.TAG;
        StringBuilder sbG = f.g(i10, "provideRotateItem: newDegree > ", ", mDegree > ");
        sbG.append(fragmentWatermarkPreview.b);
        sbG.append(", isShowPreview > ");
        sbG.append(z4);
        Log.d(str, sbG.toString(), new Object[0]);
        if (z4 || (view = fragmentWatermarkPreview.f15264a) == null) {
            fragmentWatermarkPreview.sc(true);
        } else {
            view.setVisibility(4);
        }
    }

    @Override // S3.b
    public final void Qa(boolean z4) {
        Log.d(this.TAG, O.b("updateWatermarkVisibility: isNeedVisible->", z4), new Object[0]);
        this.d = !z4;
        if (this.f15264a != null) {
            boolean zBooleanValue = ((Boolean) InterfaceC1065d0.impl().map(new C0598n1(4)).orElse(Boolean.FALSE)).booleanValue();
            if (z4 && Ti.b.o() && !zBooleanValue && r.c()) {
                this.f15264a.setVisibility(0);
            } else {
                this.f15264a.setVisibility(4);
            }
        }
    }

    @Override // S3.b
    public final void X3() {
        Log.d(this.TAG, "updateWatermarkContent: ", new Object[0]);
        wc();
    }

    @Override // F2.a
    public final void Z6() {
        Log.d(this.TAG, "onPunchInLocationChanged: ", new Object[0]);
        if (((Boolean) InterfaceC1065d0.impl().map(new C0611q(8)).orElse(Boolean.FALSE)).booleanValue()) {
            return;
        }
        sc(false);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 1048575;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eeg;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentWatermarkPreview";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f15264a = view;
    }

    public final void jc() {
        g gVar = g.c.f3288a;
        gVar.e(getClass().getSimpleName(), this);
        gVar.b(false);
        u0 u0Var = (u0) Z.a.i().v(u0.class);
        if (u0Var != null) {
            Rect rectH = C3294f.h(u0Var.a(false));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f15264a.getLayoutParams();
            layoutParams.setMargins(rectH.left, rectH.top, 0, 0);
            layoutParams.width = rectH.width();
            layoutParams.height = rectH.height();
            this.f15264a.setLayoutParams(layoutParams);
        }
        sc(true);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        Disposable disposable;
        int i11 = 0;
        super.notifyAfterFrameAvailable(i10);
        final g gVar = g.c.f3288a;
        gVar.getClass();
        final boolean zC = d.c();
        C3012E c3012e = C3012E.f26691a;
        boolean zF = C3012E.f();
        Log.d("WatermarkGeocoder", M.f("startLocationAddressUpdate: start, hasPermission is ", ", isWatermarkEnable is ", zC, zF), new Object[0]);
        if (zF && ((disposable = gVar.f3281c) == null || disposable.isDisposed())) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            gVar.f3281c = Observable.timer(1L, timeUnit, Schedulers.io()).concatWith(Observable.interval(30L, timeUnit, Schedulers.io())).map(new Function() { // from class: H2.a
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    g gVar2 = gVar;
                    boolean z4 = zC;
                    gVar2.getClass();
                    Log.d("WatermarkGeocoder", "startLocationAddressUpdate: looping with permission on?" + z4, new Object[0]);
                    if (z4) {
                        Location locationB = o.Y() ? q3.b.j().f27599a.b() : null;
                        gVar2.f3283g = locationB;
                        boolean z7 = g.c(locationB) || TextUtils.isEmpty(gVar2.f3280a);
                        StringBuilder sb2 = new StringBuilder("startLocationAddressUpdate: location is null?");
                        sb2.append(locationB == null);
                        sb2.append(", requireUpdate is ");
                        sb2.append(z7);
                        Log.d("WatermarkGeocoder", sb2.toString(), new Object[0]);
                        if (locationB != null && z7) {
                            gVar2.h(locationB);
                        }
                    }
                    return gVar2.f3280a;
                }
            }).onErrorReturn(new H2.b(gVar, i11)).subscribe();
        }
        View view = this.f15264a;
        if (view != null) {
            view.setVisibility(4);
        }
        l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0567h0(this, 6));
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        l.u(CameraSchedulers.sCameraWorkScheduler, new S3(this, 7));
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.b = getCameraMainViewModel().a().f5062j;
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        View view = this.f15264a;
        if (view != null) {
            view.setVisibility(8);
        }
        Bitmap bitmap = this.f15265c;
        if (bitmap != null) {
            bitmap.recycle();
            this.f15265c = null;
        }
        g.c.f3288a.g(getClass().getSimpleName());
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        if (i10 == this.b) {
            return;
        }
        this.b = i10;
        l.u(Schedulers.io(), new M2.a(this, i10, 0));
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(b.class, this);
    }

    public final void sc(boolean z4) {
        u0 u0Var;
        if (!Ti.b.o()) {
            Log.d(this.TAG, "setWatermarkContent->current watermark not show in preview", new Object[0]);
            return;
        }
        if ((this.f15265c == null || z4) && (u0Var = (u0) Z.a.i().v(u0.class)) != null) {
            Rect rectH = C3294f.h(u0Var.a(false));
            this.f15265c = Bitmap.createBitmap(rectH.width(), rectH.height(), Bitmap.Config.ARGB_8888);
        }
        final com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
        if (bVarA != null) {
            boolean zE = C1345e.e(Global.getApplication());
            I i10 = bVarA.f18248f;
            String strM = i10.m();
            Log.d(this.TAG, O.b("setWatermarkContent->isAllowShowLocation->", zE), new Object[0]);
            int iJ = i10.j();
            if (iJ >= 1) {
                String strD = C1345e.d(iJ, true);
                if (zE && strM.equals("location_address_list")) {
                    bVarA.P(Global.getApplication(), iJ, strD);
                } else {
                    bVarA.h(false);
                }
            }
            bVarA.a0(System.currentTimeMillis());
            C1342b.a(new Callable() { // from class: M2.d
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    FragmentWatermarkPreview fragmentWatermarkPreview = this.f5087a;
                    Bitmap bitmap = fragmentWatermarkPreview.f15265c;
                    if (bitmap == null || bitmap.isRecycled()) {
                        return null;
                    }
                    return bVarA.b(Global.getApplication(), fragmentWatermarkPreview.f15265c, EnumC3506b.d, 360 - fragmentWatermarkPreview.b);
                }
            }, new C0740x0(this, 4));
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(b.class, this);
    }

    public final void wc() {
        final boolean zO = Ti.b.o();
        final boolean zC = r.c();
        l.u(CameraSchedulers.sMainThreadScheduler, new Runnable() { // from class: M2.b
            @Override // java.lang.Runnable
            public final void run() {
                FragmentWatermarkPreview.Zb(this.f5083a, zO, zC);
            }
        });
    }
}
