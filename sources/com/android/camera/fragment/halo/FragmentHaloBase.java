package com.android.camera.fragment.halo;

import A.C0535a3;
import A.F2;
import S3.g;
import V3.InterfaceC1089p0;
import V3.X;
import V3.e1;
import Z.a;
import a2.d;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import b0.D;
import com.android.camera.R;
import com.android.camera.data.data.j;
import com.android.camera.data.data.m;
import com.android.camera.features.mode.capture.f;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.ui.FlashHaloView;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import f0.u0;
import f0.v0;
import io.reactivex.Completable;
import java.util.List;
import java.util.function.Consumer;
import k3.k;
import k3.o;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentHaloBase extends BaseFragment implements X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FlashHaloView f14278a;
    public int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14279c = -1;
    public Rect d = new Rect();

    @Override // V3.X
    public final void Ea(boolean z4) {
        FlashHaloView flashHaloView;
        String strO = ((D) a.a().v(D.class)).o(this.mCurrentMode);
        if (this.b == 1 && (ExifInterface.GPS_MEASUREMENT_2D.equals(strO) || "104".equals(strO))) {
            j.q0(this.mCurrentMode, SessionDescription.SUPPORTED_SDP_VERSION);
            getBaseModule().ifPresent(new f(22));
            e1.impl().ifPresent(new d(23));
        } else {
            if (z4 || (flashHaloView = this.f14278a) == null || flashHaloView.getVisibility() != 0) {
                return;
            }
            Y.a aVar = Y.a.f10219f;
            int i10 = this.mCurrentMode;
            aVar.getClass();
            Y.a.n(i10, false, false, false, true);
        }
    }

    @Override // V3.X
    public final void Ef() {
        if (Y.a.f10219f.b) {
            Y.a.n(this.mCurrentMode, false, false, false, true);
        }
    }

    @Override // V3.X
    public final boolean L9() {
        return this.f14278a != null && Y.a.f10219f.f10223a;
    }

    @Override // V3.X
    @JacocoIgnore(ignore = false, key = "isNeedIncreaseBrightnessWithHalo", type = 0)
    public final void O2(boolean z4) {
        FragmentActivity activity;
        if (this.f14278a != null) {
            Y.a aVar = Y.a.f10219f;
            if (!aVar.f10223a || !aVar.b || (activity = getActivity()) == null || activity.getWindow() == null) {
                return;
            }
            WindowManager.LayoutParams attributes = getActivity().getWindow().getAttributes();
            if (z4) {
                F2.e(0);
                attributes.screenBrightness = aVar.b();
                getActivity().getWindow().setAttributes(attributes);
                this.f14278a.i(255, 1);
            } else {
                attributes.screenBrightness = aVar.a();
                getActivity().getWindow().setAttributes(attributes);
                this.f14278a.i(204, 1);
            }
            if (C3290b.Y()) {
                final float fB = z4 ? aVar.b() : aVar.a();
                g.a.f8386a.d(InterfaceC1089p0.class).ifPresent(new Consumer() { // from class: f2.b
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ((InterfaceC1089p0) obj).u5(fB);
                    }
                });
            }
            l4();
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 248;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eb0;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        FlashHaloView flashHaloView = (FlashHaloView) view.findViewById(R.id.screen_shine_halo);
        this.f14278a = flashHaloView;
        boolean zQ = m.q();
        flashHaloView.f16209g0 = zQ;
        Paint paint = new Paint();
        flashHaloView.e = paint;
        paint.setAntiAlias(true);
        Path path = new Path();
        flashHaloView.f16213k0 = path;
        path.setFillType(Path.FillType.EVEN_ODD);
        if (zQ) {
            flashHaloView.e.setColor(flashHaloView.getResources().getColor(R.color.foreground_normal, null));
            flashHaloView.f16212j0 = new Rect();
            flashHaloView.f16210h0 = new Rect();
            flashHaloView.f16211i0 = new Rect();
        } else {
            flashHaloView.e.setColor(DefaultTimeBar.DEFAULT_BUFFERED_COLOR);
            flashHaloView.e.setStyle(Paint.Style.FILL_AND_STROKE);
            flashHaloView.f16215m0 = new ObjectAnimator();
            flashHaloView.f16216n0 = new ObjectAnimator();
            flashHaloView.f16217o0 = new AnimatorSet();
            flashHaloView.f16218p0 = new AnimatorSet();
        }
        wc(1);
        U2();
    }

    @Override // V3.X
    public final void l4() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        if (!Y.a.f10219f.b) {
            window.getDecorView().setSystemUiVisibility(256);
            return;
        }
        window.getDecorView().setSystemUiVisibility(8192);
        if (m.q()) {
            return;
        }
        window.getDecorView().setSystemUiVisibility(16);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (a.f().z() != this.b) {
            this.b = a.f().z();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, k3.j
    public void notifyPreviewRectChange(k3.g gVar, Rect rect, float f10, o oVar) {
        super.notifyPreviewRectChange(gVar, rect, f10, oVar);
        k kVarS = gVar.s();
        boolean z4 = kVarS == k.f23208i || kVarS == k.f23209j;
        if ((C3290b.S() && z4) || (C3290b.L() && kVarS == k.b)) {
            Y.a aVar = Y.a.f10219f;
            int i10 = this.mCurrentMode;
            aVar.getClass();
            Y.a.n(i10, false, false, false, false);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void notifyThemeChanged(int i10, int i11) {
        super.notifyThemeChanged(i10, i11);
        if (this.f14278a == null) {
            return;
        }
        if (i11 == 1) {
            C0535a3.F();
        }
        int iB = ((u0) a.i().v(u0.class)).b();
        if (i11 == 0) {
            iB = this.f14279c;
        }
        this.f14279c = iB;
        this.d = C3290b.p(iB);
        wc(1);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        u0 u0Var = (u0) a.i().v(u0.class);
        this.f14279c = u0Var.b();
        if (i11 == 16 || i11 == 8) {
            v0 v0Var = u0Var.f21976a;
            this.f14279c = v0Var == null ? 0 : v0Var.e;
        }
        if (i11 == 4 || i11 == 2) {
            wc(i11);
        }
        if (i11 == 2) {
            D d = (D) a.a().v(D.class);
            String componentValue = d.getComponentValue(this.mCurrentMode);
            boolean z4 = Y.a.f10219f.b;
            boolean zEquals = "105".equals(componentValue);
            boolean z7 = d.f11184h;
            if (z4 && zEquals && !z7) {
                Y.a.n(this.mCurrentMode, false, false, false, true);
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((g) fVar).a(X.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(X.class, this);
    }

    public final void wc(int i10) {
        final float fA;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        Y.a aVar = Y.a.f10219f;
        if (aVar.b) {
            F2.e(0);
            fA = aVar.a();
        } else {
            fA = -1.0f;
        }
        attributes.screenBrightness = fA;
        window.setAttributes(attributes);
        if (C3290b.Y()) {
            g.a.f8386a.d(InterfaceC1089p0.class).ifPresent(new Consumer() { // from class: f2.a
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((InterfaceC1089p0) obj).u5(fA);
                }
            });
        }
        l4();
        this.f14278a.i(204, i10);
        P8();
    }
}
