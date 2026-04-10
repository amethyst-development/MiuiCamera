package com.android.camera.fragment.dual;

import A.C0548d1;
import A.C0563g1;
import A.C0579j2;
import A.C0591m;
import A.C0592m0;
import A.C0607p0;
import A.C0624s3;
import A.C0628t2;
import A.C0644w3;
import A.E2;
import A.H;
import A.K0;
import A.M2;
import A.RunnableC0567h0;
import A.S;
import A.V0;
import A.r;
import A3.C0714o0;
import A3.C0731u0;
import A3.C0737w0;
import A3.U;
import A3.V;
import F3.f;
import P5.C0996g;
import P5.C0998h;
import S3.g;
import S3.j;
import T.a;
import V3.G0;
import V3.InterfaceC1058a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1098u0;
import V3.InterfaceC1100v0;
import V3.R0;
import V3.W0;
import V3.Y;
import V3.Y0;
import V9.a;
import Wb.g;
import Xb.I;
import Xb.x;
import a2.d;
import a2.e;
import a2.h;
import a2.n;
import a2.p;
import a2.q;
import a2.y;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Range;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.C1297f0;
import cc.C1439d;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.m;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.dual.FragmentZoomPanel;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.J;
import com.android.camera.module.L;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.VideoModule;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.AudioZoomIndicator;
import com.android.camera.ui.zoom.ZoomRatioToggleView;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.StopPointValueListener;
import com.android.camera2.compat.theme.custom.mm.adapter.HorizontalManuallyDualLensSliderDrawAdapter;
import com.android.camera2.compat.theme.custom.mm.adapter.HorizontalNonSATSliderDrawAdapter;
import com.android.camera2.compat.theme.custom.mm.adapter.HorizontalNonSATTypeZoomSliderDrawAdapter;
import com.android.camera2.compat.theme.custom.mm.adapter.HorizontalStopPointScaleZoomSliderDrawAdapter;
import com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView;
import com.android.camera2.compat.theme.custom.mm.zoom.HorizontalCineMasterSliderDrawAdapter;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.WavUtil;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import d6.C2215h;
import d6.K;
import f0.P;
import f0.q0;
import f0.u0;
import g6.C2634a;
import io.reactivex.Completable;
import j4.C2792a;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;
import java.util.function.Function;
import kotlin.jvm.internal.l;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import o5.C3090f;
import r5.C3226a;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentZoomPanel extends BaseFragment implements StopPointValueListener, Y, a4.b, AbstractC1571c.e {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Pair<List<String>, List<Integer>> f14093V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f14094W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f14095Y;
    public BaseScaleZoomView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f14100c;
    public ImageView d;
    public AudioZoomIndicator e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f14103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f14104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f14105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LinearLayout f14106j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f14107k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f14108l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f14110n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f14111o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f14112p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f14113q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public FrameLayout f14114r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Handler f14115s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public HandlerThread f14116t;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public HorizontalStopPointScaleZoomSliderDrawAdapter f14120y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f14097a = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f14109m = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ConcurrentLinkedQueue<Float> f14117u = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConcurrentLinkedQueue<c> f14118w = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final b f14119x = new b();

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final long f14096Z = 400;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final V0 f14098a0 = new V0(2);

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final RunnableC0567h0 f14099b0 = new RunnableC0567h0(this, 16);

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ArrayList f14101c0 = new ArrayList();

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            FragmentZoomPanel fragmentZoomPanel = FragmentZoomPanel.this;
            if (i10 == 1) {
                fragmentZoomPanel.onBackEvent(5);
            } else {
                if (i10 != 2) {
                    return;
                }
                fragmentZoomPanel.resetSlideTip();
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentZoomPanel fragmentZoomPanel = FragmentZoomPanel.this;
            if (fragmentZoomPanel.f14118w.isEmpty()) {
                return;
            }
            final c cVarPoll = fragmentZoomPanel.f14118w.poll();
            cVarPoll.getClass();
            String strK = ((C1297f0) Z.a.a().v(C1297f0.class)).k(((BaseFragment) fragmentZoomPanel).mCurrentMode);
            if (((BaseFragment) fragmentZoomPanel).mCurrentMode == 162 || ((BaseFragment) fragmentZoomPanel).mCurrentMode == 180 || ((BaseFragment) fragmentZoomPanel).mCurrentMode == 164) {
                strK.equals("60");
            }
            String str = ((BaseFragmentV2) fragmentZoomPanel).TAG;
            StringBuilder sb2 = new StringBuilder(" zoomExecuteRunnable(): zoomValue = ");
            final float f10 = cVarPoll.f14123a;
            sb2.append(f10);
            sb2.append(" isInject = false actualDelay = ");
            sb2.append(0);
            Log.d(str, sb2.toString(), new Object[0]);
            InterfaceC1098u0.impl().ifPresent(new Consumer() { // from class: a2.l
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    InterfaceC1098u0 interfaceC1098u0 = (InterfaceC1098u0) obj;
                    float f11 = f10;
                    interfaceC1098u0.I1(f11, 3);
                    if (cVarPoll.f14125f) {
                        interfaceC1098u0.D(f11);
                    }
                }
            });
            fragmentZoomPanel.f14097a.post(new M3.a(1, this, cVarPoll));
            fragmentZoomPanel.f14115s.postDelayed(this, 0);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f14123a;
        public final float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f14124c;
        public final boolean d;
        public final boolean e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f14125f;

        public c(float f10, float f11, float f12, boolean z4, boolean z7, boolean z10) {
            this.f14123a = f10;
            this.b = f11;
            this.f14124c = f12;
            this.d = z4;
            this.e = z7;
            this.f14125f = z10;
        }
    }

    public static /* synthetic */ void Ac(FragmentZoomPanel fragmentZoomPanel, BaseModule baseModule) {
        fragmentZoomPanel.getClass();
        fragmentZoomPanel.f14110n = baseModule.getZoomManager().W3(fragmentZoomPanel.mResetType);
    }

    public static /* synthetic */ void wc(FragmentZoomPanel fragmentZoomPanel, u0 u0Var, G0 g02) {
        fragmentZoomPanel.getClass();
        int i10 = (C3290b.P() ? 0 : u0Var.b() == 4 ? C3290b.i() : C3290b.i()) + fragmentZoomPanel.b.getLayoutParams().height;
        g02.yf(true);
        if (fragmentZoomPanel.mCurrentMode != 164) {
            g02.nd(i10, true);
        } else if (fragmentZoomPanel.isLandScape()) {
            g02.nd(((C3290b.j() * 3) / 4) + fragmentZoomPanel.b.getLayoutParams().height, true);
        } else {
            g02.yf(false);
            g02.nd(0, true);
        }
    }

    public final boolean Af() {
        J j10;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!D.a.b() || C2792a.g() || (j10 = ((ActivityBase) getActivity()).Si().f18266i) == null || !j10.getModuleState().w()) {
            return false;
        }
        VideoModule videoModule = j10 instanceof VideoModule ? (VideoModule) j10 : null;
        return videoModule != null && videoModule.isNeedAlertAudioZoomIndicator();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Cf() {
        boolean z4;
        if (C3290b.S()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            z4 = !C3593b.T();
        }
        ZoomRatioToggleView.d dVarA = y.a(this.mCurrentMode, false, false);
        int i10 = this.mCurrentMode;
        return C0998h.i(f.T().P()) == f.T().F() && Z.a.f().I() && z4 && !dVarA.b && (i10 == 163 || i10 == 162 || i10 == 186) && this.f14094W;
    }

    @Override // a4.b
    public final void D6(MotionEvent motionEvent) {
        if (this.b.getVisibility() == 8) {
            return;
        }
        if (motionEvent.getAction() == 0 && Af()) {
            this.f14100c.setVisibility(0);
        }
        this.b.onTouch(motionEvent);
        if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            getBaseModule().ifPresent(new Wc.a(2));
        }
    }

    public final void Eg(boolean z4) {
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.q4() && this.mCurrentMode == 162) {
            try {
                Method declaredMethod = Class.forName("android.view.Choreographer").getDeclaredMethod("setSkipTraversalCallbackEnable", Boolean.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(Choreographer.getInstance(), Boolean.valueOf(z4));
                Log.d(this.TAG, "setSkipDraw SUCCESS flag = " + z4, new Object[0]);
            } catch (Exception e) {
                Log.e(this.TAG, "setSkipDraw ERROR flag = " + z4 + " msg = " + e.toString(), new Object[0]);
            }
        }
    }

    public final void Fh(FrameLayout.LayoutParams layoutParams) {
        int i10 = this.mCurrentMode;
        boolean z4 = i10 == 167 || i10 == 180;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.ccl);
        if (!z4) {
            if (C3290b.P()) {
                layoutParams.setMargins(0, 0, 0, C3290b.w());
                return;
            } else {
                layoutParams.setMargins(0, 0, 0, 0);
                return;
            }
        }
        if (C3290b.U()) {
            layoutParams.setMargins(0, dimensionPixelSize, 0, dimensionPixelSize);
        } else if (C3290b.P()) {
            layoutParams.setMargins(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.bp9) + getResources().getDimensionPixelSize(R.dimen.cco));
        } else {
            layoutParams.setMargins(0, 0, 0, 0);
        }
    }

    @Override // a4.b
    public final boolean J6(MotionEvent motionEvent) {
        BaseScaleZoomView baseScaleZoomView = this.b;
        if (baseScaleZoomView == null || baseScaleZoomView.getVisibility() == 8) {
            return false;
        }
        return this.b.isTouchInPanelGlobalRegion(motionEvent);
    }

    @Override // a4.b
    public final boolean S0() {
        BaseScaleZoomView baseScaleZoomView = this.b;
        return baseScaleZoomView == null || baseScaleZoomView.isIdle();
    }

    public final void Yf() {
        if (this.mCurrentMode == 188) {
            return;
        }
        a aVar = this.f14097a;
        aVar.removeMessages(1);
        if (C0628t2.f402f.d) {
            return;
        }
        aVar.sendEmptyMessageDelayed(1, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    public final void Zh(c cVar) {
        if (this.f14111o) {
            String strValueOf = String.valueOf(Ag.a.z(((Float) a4.c.impl().map(new C0737w0(17)).orElse(Float.valueOf(cVar.b))).floatValue()));
            int i10 = this.mCurrentMode;
            String strRf = rf((i10 == 167 || i10 == 180 || i10 == 164 || L.m(i10)) ? (float) (Math.floor(r0 * 10.0f) / 10.0d) : cVar.f14124c, cVar.d, cVar.e, strValueOf);
            a aVar = this.f14097a;
            aVar.removeMessages(2);
            if (C0628t2.f402f.d && isAdded()) {
                RunnableC0567h0 runnableC0567h0 = this.f14099b0;
                aVar.removeCallbacks(runnableC0567h0);
                this.b.setContentDescription(L.m(this.mCurrentMode) ? getContext().getString(R.string.erx, strRf) : getContext().getString(R.string.es7, strRf));
                aVar.postDelayed(runnableC0567h0, 500L);
            }
            this.f14107k.setText(androidx.concurrent.futures.a.g(strRf, L.m(this.mCurrentMode) ? "mm" : "x"));
            if (this.f14095Y && i5()) {
                this.f14107k.setText("");
            }
            this.f14102f = Af();
            sf();
            if (this.f14102f) {
                this.d.setColorFilter(o.x());
                this.e.a(this.f14103g, this.f14104h, Float.valueOf(strRf).floatValue());
                this.f14100c.setVisibility(0);
            }
            this.f14108l.setVisibility(0);
            InterfaceC1058a interfaceC1058aA = InterfaceC1058a.a();
            if (interfaceC1058aA != null) {
                interfaceC1058aA.o2(8);
            }
            aVar.sendEmptyMessageDelayed(2, 1000L);
        }
    }

    @Override // a4.b
    public final void a0(float f10) {
        if (g.f9891f == null || (this.mCurrentMode == 171 && !C0998h.z1())) {
            ah(this.f14110n, f10);
            return;
        }
        Log.d(this.TAG, "stopZoomRatioToggleProcessAnimator()", new Object[0]);
        ValueAnimator valueAnimator = this.f14113q;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f14113q.cancel();
        }
        yh(f10);
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final void addExtraExclusionRequest(InterfaceC1065d0 interfaceC1065d0, o3.o oVar, boolean z4) {
        int i10 = 26;
        int i11 = 0;
        super.addExtraExclusionRequest(interfaceC1065d0, oVar, z4);
        if (z4) {
            oVar.d(22, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE, 5);
            oVar.d(20, 4089, 5);
            j.impl().ifPresent(new H(27));
            W0.impl().ifPresent(new Vc.a(4));
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.G0() && o.S()) {
                a.c.f9017n.a();
                return;
            }
            return;
        }
        oVar.d(22, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE, 6);
        oVar.d(20, 4089, 6);
        j.impl().ifPresent(new A.G0(i10));
        InterfaceC1058a.impl().ifPresent(new d(i11));
        g.a.f8386a.d(Y0.class).ifPresent(new r(i10));
        boolean z10 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.G0() && o.S()) {
            a.c.f9017n.b(false);
        }
        W0.impl().ifPresent(new e(i11));
    }

    public final void ah(float f10, float f11) {
        float f12 = Wb.g.f9889a;
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(new LinearInterpolator());
        valueAnimator.setFloatValues(f10, f11);
        this.f14112p = valueAnimator;
        boolean zK = Z.a.f().K();
        if (v.V() || (C3290b.Z() && v.a0())) {
            this.f14112p.setDuration(150L);
        } else if (zK || C3593b.C0436b.f29857a.e.T4() || C3593b.u()) {
            this.f14112p.setDuration(0L);
        } else {
            this.f14112p.setDuration(100L);
        }
        this.f14112p.removeAllUpdateListeners();
        this.f14112p.addUpdateListener(new p(this, f11, zK));
        this.f14112p.removeAllListeners();
        this.f14112p.addListener(new q(this, f11, zK));
        M2.i(this.f14112p);
        this.f14112p.start();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(4, new int[0]);
        bVar.a(6, new int[0]);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final T.a constructConfigItem() {
        int i10 = this.f14111o ? 5 : 0;
        a.C0102a c0102a = new a.C0102a();
        c0102a.e = i10;
        return c0102a.a();
    }

    @Override // a4.b
    public final boolean e0() {
        return ((u0) Z.a.i().v(u0.class)).b() == 4 && !C3290b.P();
    }

    @Override // a4.b
    public final boolean e5() {
        HorizontalStopPointScaleZoomSliderDrawAdapter horizontalStopPointScaleZoomSliderDrawAdapter;
        if (this.b == null || (horizontalStopPointScaleZoomSliderDrawAdapter = this.f14120y) == null) {
            return false;
        }
        return horizontalStopPointScaleZoomSliderDrawAdapter.isEnable();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 184;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eew;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentZoomPanel";
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getPADLayoutResourceId() {
        return R.layout.eex;
    }

    @Override // a4.b
    @JacocoIgnore(ignore = false, key = "!isSupportedOpticalZoom", type = 0)
    public final boolean i5() {
        HorizontalStopPointScaleZoomSliderDrawAdapter horizontalStopPointScaleZoomSliderDrawAdapter = this.f14120y;
        return horizontalStopPointScaleZoomSliderDrawAdapter != null && horizontalStopPointScaleZoomSliderDrawAdapter.isNonSAT();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        HandlerThread handlerThread = new HandlerThread("ZoomExecute", -19);
        this.f14116t = handlerThread;
        handlerThread.start();
        this.f14115s = new Handler(this.f14116t.getLooper());
        this.f14105i = view;
        this.f14108l = view.findViewById(R.id.zoom_panel_tip_layout);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.zoom_panel_tip);
        this.f14106j = linearLayout;
        TextView textView = (TextView) linearLayout.findViewById(R.id.zoom_panel_tip_text);
        this.f14107k = textView;
        Y.d.e(textView, R.style.h_x);
        C2634a.f(this.f14107k, MiThemeCompat.getImpl().getOperationCommon().getCustomFont(), LongExposureModule.NEXT_UPDATE_DELAY);
        ViewStub viewStub = (ViewStub) view.findViewById(R.id.zoom_panel_audio_indicator);
        if (viewStub == null) {
            return;
        }
        View viewInflate = viewStub.inflate();
        View viewFindViewById = viewInflate.findViewById(R.id.e75);
        this.f14100c = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f14100c.setScaleX(I.b(getContext()) ? -1.0f : 1.0f);
        this.d = (ImageView) viewInflate.findViewById(R.id.audio_zoom_horn);
        this.e = (AudioZoomIndicator) viewInflate.findViewById(R.id.audio_zoom_indicator_view);
        this.f14102f = Af();
        this.f14114r = (FrameLayout) view.findViewById(R.id.zoom_panel_layout);
        this.b = (BaseScaleZoomView) view.findViewById(R.id.zoom_panel);
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // a4.b
    public final boolean isInteractive() {
        if (!isEnableClick()) {
            return false;
        }
        Optional<U> map = a4.c.impl().map(new V(7));
        Boolean bool = Boolean.FALSE;
        if (!((Boolean) map.orElse(bool)).booleanValue() || (this.mCurrentMode == 175 && Z.a.i().B())) {
            return false;
        }
        if (C3290b.Z() && this.mCurrentMode == 162) {
            return true;
        }
        int i10 = this.mCurrentMode;
        boolean z4 = i10 == 163 || i10 == 186 || i10 == 167 || i10 == 171 || i10 == 188 || i10 == 173 || i10 == 175;
        final boolean z7 = i10 == 164;
        boolean zBooleanValue = ((Boolean) R0.impl().map(new Function() { // from class: a2.g
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                R0 r02 = (R0) obj;
                return Boolean.valueOf((r02.isDoingAction() || r02.isRecording()) && !z7);
            }
        }).orElse(bool)).booleanValue();
        if (com.android.camera.data.data.j.V() && !z4) {
            zBooleanValue = ((Boolean) R0.impl().map(new h(this.mCurrentMode == 164 || this.f14109m == 180, 0)).orElse(bool)).booleanValue();
        }
        return !zBooleanValue;
    }

    @Override // a4.b
    public final void je(int i10, boolean z4) {
        this.f14110n = com.android.camera.data.data.h.J(this.mCurrentMode);
        si(i10, false);
        Yf();
        if (z4 && i5()) {
            this.f14095Y = true;
        }
    }

    @SuppressLint({"RtlHardcoded"})
    public final void mi() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14114r.getLayoutParams();
        Fh(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f14106j.getLayoutParams();
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f14108l.getLayoutParams();
        if (C3290b.U()) {
            if (this.mCurrentMode == 164) {
                layoutParams2.width = getResources().getDimensionPixelSize(R.dimen.bg6);
                layoutParams2.height = getResources().getDimensionPixelSize(R.dimen.bg5);
                layoutParams3.gravity = 21;
                layoutParams3.setMargins(0, 0, getResources().getDimensionPixelSize(R.dimen.e1k) + getResources().getDimensionPixelSize(R.dimen.bg6), 0);
            } else {
                layoutParams2.width = getResources().getDimensionPixelSize(R.dimen.d64);
                layoutParams2.height = getResources().getDimensionPixelSize(R.dimen.d63);
                layoutParams3.gravity = 19;
                layoutParams3.setMargins(getResources().getDimensionPixelSize(R.dimen.e1k) + layoutParams2.width, 0, 0, 0);
                this.f14105i.setTranslationY(0.0f);
            }
            this.f14114r.setRotation(0.0f);
            this.b.setLayoutParams(layoutParams2);
            this.f14106j.setLayoutParams(layoutParams3);
            return;
        }
        layoutParams.gravity = 80;
        if (this.mCurrentMode != 164) {
            if (e0()) {
                layoutParams2.bottomMargin = 0;
                layoutParams2.height = getResources().getDimensionPixelSize(R.dimen.dcu);
                if (C3290b.M()) {
                    layoutParams2.bottomMargin = 0;
                }
            } else {
                layoutParams2.bottomMargin = 0;
                layoutParams2.height = getResources().getDimensionPixelSize(R.dimen.dct);
            }
            layoutParams4.bottomMargin = layoutParams2.bottomMargin + layoutParams2.height;
            if (C3290b.P()) {
                layoutParams4.bottomMargin = C3290b.w() + layoutParams4.bottomMargin;
            }
            if (this.mCurrentMode != 171 || v.Z()) {
                this.f14105i.setTranslationY(0.0f);
            } else {
                this.f14105i.setTranslationY(0.0f);
            }
            layoutParams.height = -2;
            layoutParams2.topMargin = 0;
            this.f14114r.setRotation(0.0f);
        } else if (isLandScape()) {
            layoutParams2.height = getResources().getDimensionPixelSize(R.dimen.bg7);
            layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bg8);
            layoutParams.height = -2;
            this.f14114r.setRotation(0.0f);
            layoutParams4.bottomMargin = layoutParams2.bottomMargin + layoutParams2.height;
        } else {
            this.f14105i.setTranslationY(110.0f);
            layoutParams2.height = getResources().getDimensionPixelSize(R.dimen.bg6);
            int i10 = C3294f.f28101g;
            layoutParams.height = i10;
            layoutParams2.topMargin = i10 - layoutParams2.height;
            this.f14114r.setRotation(-90.0f);
        }
        layoutParams3.gravity = 17;
        layoutParams3.setMargins(0, getResources().getDimensionPixelSize(R.dimen.bpw), 0, 0);
        this.f14114r.setLayoutParams(layoutParams);
        this.b.setLayoutParams(layoutParams2);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public final boolean needViewClear() {
        return true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        int i11;
        int i12 = 17;
        Log.d(this.TAG, C0644w3.i("notifyAfterFrameAvailable(): arrivedType = ", i10), new Object[0]);
        q0 q0VarL = com.android.camera.data.data.h.l(this.mCurrentMode);
        Range<Float> range = (Range) getBaseModule().map(new C0714o0(12)).orElse(L5.b.f4757a);
        q0VarL.e = range;
        ((q0) Z.a.i().v(q0.class)).e = range;
        if ((com.android.camera.data.data.h.J(this.mCurrentMode) != this.f14110n || (i11 = this.mCurrentMode) == 167 || i11 == 180) && Z.a.f().O()) {
            si(-1, false);
        }
        if (i10 == 4 || i10 == 8) {
            Log.d(this.TAG, "notifyAfterFrameAvailable return.", new Object[0]);
            return;
        }
        super.notifyAfterFrameAvailable(i10);
        if (Z.a.f().K()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.z3()) {
                provideAnimateElement(this.mCurrentMode, null, 2);
            }
        }
        if (Cf()) {
            InterfaceC1065d0.impl().ifPresent(new A.G0(27));
        }
        if (this.f14120y == null || this.b == null) {
            return;
        }
        if (i5() && this.b.getVisibility() == 0) {
            this.f14095Y = false;
            HorizontalStopPointScaleZoomSliderDrawAdapter horizontalStopPointScaleZoomSliderDrawAdapter = this.f14120y;
            float fRound = Math.round(Float.parseFloat(horizontalStopPointScaleZoomSliderDrawAdapter.mapAngleToValue(horizontalStopPointScaleZoomSliderDrawAdapter.getRotateAngle())) * 10.0f) / 10.0f;
            float fFloatValue = ((Float) a4.c.impl().map(new C0737w0(i12)).orElse(Float.valueOf(fRound))).floatValue();
            if ((fRound >= 1.0f && fFloatValue >= 1.0f) || horizontalStopPointScaleZoomSliderDrawAdapter.isActionUp()) {
                Log.d(this.TAG, "revise zoom ratio: slideViewZoomRatio = " + fRound + " actualZoomRatio = " + fFloatValue, new Object[0]);
                onZoomDataChanged(String.valueOf(fRound), 3, true, false, false);
            }
        }
        if (C0628t2.f402f.d) {
            float fFloatValue2 = ((Float) a4.c.impl().map(new C0737w0(i12)).orElse(Float.valueOf(this.f14110n))).floatValue();
            String strRf = rf(fFloatValue2, false, true, String.valueOf(fFloatValue2));
            this.b.setContentDescription(L.m(this.mCurrentMode) ? getContext().getString(R.string.erx, strRf) : getContext().getString(R.string.es7, strRf));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        BaseScaleZoomView baseScaleZoomView;
        if (Z.a.i().f21952s) {
            i11 = 209;
        }
        super.notifyDataChanged(i10, i11);
        if (i10 == 3 && (baseScaleZoomView = this.b) != null) {
            baseScaleZoomView.setBackgroundDrawable(null);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final boolean notifyLayoutResetType() {
        return true;
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        BaseScaleZoomView baseScaleZoomView = this.b;
        if (baseScaleZoomView != null) {
            baseScaleZoomView.setBackgroundDrawable(null);
        }
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        int i11;
        if (!this.f14111o) {
            return false;
        }
        BaseScaleZoomView baseScaleZoomView = this.b;
        if (baseScaleZoomView != null && baseScaleZoomView.getVisibility() != 0) {
            return false;
        }
        if (i10 == 3) {
            if ((this.mCurrentMode == 180 && !com.android.camera.data.data.j.V()) || (i11 = this.mCurrentMode) == 169 || i11 == 183 || i11 == 190) {
                zh(i10, true, false);
            }
            return false;
        }
        if (i10 == 2) {
            zh(i10, true, false);
            return true;
        }
        if (i10 == 1) {
            zh(i10, true, false);
        } else {
            zh(i10, true, true);
        }
        return true;
    }

    @Override // com.android.camera.ui.AbstractC1571c.e
    public final void onClickViewScaleValue(float f10, int i10) {
        Log.d(this.TAG, S.e(f10, "onClickPanelScaleValue(): targetValue = "), new Object[0]);
        if (Wb.g.f9891f == null || (this.mCurrentMode == 171 && !C0998h.z1())) {
            ah(this.f14110n, f10);
            return;
        }
        Log.d(this.TAG, "stopZoomRatioToggleProcessAnimator()", new Object[0]);
        ValueAnimator valueAnimator = this.f14113q;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f14113q.cancel();
        }
        yh(f10);
    }

    @Override // V3.InterfaceC1061b0
    public final void onContainerVisibilityChange(int i10, int i11, boolean z4) {
        if (z4) {
            return;
        }
        onBackEvent(5);
    }

    @Override // com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public final void lambda$exclusiveRequest$1(boolean z4) {
        if (z4) {
            V3.C.impl().ifPresent(new C0563g1(23));
        }
    }

    @Override // com.android.camera.ui.AbstractC1571c.e
    public final boolean onInterceptOtherAction() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.f14097a.removeMessages(1);
        if (com.android.camera.data.data.h.k1()) {
            t4();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void onShot(X.h hVar) {
        super.onShot(hVar);
        int iOrdinal = hVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 4 || iOrdinal == 9) {
            zh(5, false, false);
        }
    }

    @Override // com.android.camera.ui.AbstractC1571c.e
    public final void onTouchDownState(int i10) {
        Eg(true);
    }

    @Override // com.android.camera.ui.AbstractC1571c.e
    public final void onTouchUpState(int i10) {
        if (isAdded()) {
            a4.c.impl().ifPresent(new C0579j2(i10, 3));
        }
        Eg(false);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.StopPointValueListener
    public final void onZoomDataChanged(String str, final int i10, boolean z4, boolean z7, final boolean z10) {
        if (getIsInModeChanging()) {
            return;
        }
        float f10 = Float.parseFloat(str);
        float fRound = Math.round(f10 * 10.0f) / 10.0f;
        final float f11 = (!z7 || (this.f14120y.isNonSAT() && (!this.f14120y.isNonSAT() || z4))) ? f10 : fRound;
        boolean z11 = C3593b.f29847h;
        C3593b.C0436b.f29857a.Z0();
        InterfaceC1098u0.impl().ifPresent(new Consumer() { // from class: a2.f
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                InterfaceC1098u0 interfaceC1098u0 = (InterfaceC1098u0) obj;
                float f12 = f11;
                interfaceC1098u0.I1(f12, i10);
                if (z10) {
                    interfaceC1098u0.D(f12);
                }
            }
        });
        Zh(new c(f11, f10, fRound, z4, z7, z10));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.StopPointValueListener
    @JacocoIgnore(ignore = false, key = "!isSupportedOpticalZoom", type = 0)
    public final void onZoomDataChangedWithoutSetting(String str, int i10, float f10) {
        String str2;
        if (Float.valueOf(str).floatValue() == -1.0f || f10 == -1.0f) {
            str2 = "";
        } else {
            str2 = (Math.round(Float.valueOf(str).floatValue() * 10.0f) / 10.0f) + "x";
        }
        a aVar = this.f14097a;
        aVar.removeMessages(2);
        this.f14107k.setText(str2);
        this.f14102f = Af();
        sf();
        if (this.f14102f) {
            this.d.setColorFilter(o.x());
            this.e.a(this.f14103g, this.f14104h, Float.valueOf(str2).floatValue());
            this.f14100c.setVisibility(0);
        }
        this.f14108l.setVisibility(0);
        InterfaceC1058a interfaceC1058aA = InterfaceC1058a.a();
        if (interfaceC1058aA != null) {
            interfaceC1058aA.o2(8);
        }
        aVar.sendEmptyMessageDelayed(2, 1000L);
        Yf();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.StopPointValueListener
    public final void onZoomItemSlideOn(boolean z4) {
        Optional<BaseModule> baseModule = getBaseModule();
        if ((!baseModule.isPresent() ? false : baseModule.get().isRecording()) || this.b.isIgnoreVibrator() || !isAdded()) {
            return;
        }
        if (C0624s3.c()) {
            C0624s3.a().j(8);
        }
        if (z4) {
            C1439d.f().n();
        } else {
            C1439d.f().d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c8  */
    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        boolean z4;
        Integer[] numArr;
        Integer[] numArr2;
        int i12;
        int i13;
        int i14;
        HorizontalStopPointScaleZoomSliderDrawAdapter horizontalCineMasterSliderDrawAdapter;
        int i15 = 7;
        int i16 = 1;
        if (i11 == 512 || (i11 & 256) == 256 || i11 == 16 || i11 == 8) {
            onBackEvent(10);
            return;
        }
        ActivityBase activityBase = (ActivityBase) getActivity();
        if (activityBase == null || activityBase.Si().f18266i == null) {
            return;
        }
        Trace.beginSection(this.TAG + "::provideAnimateElement");
        int i17 = Z.a.i().f21952s ? 209 : i10;
        Log.d(this.TAG, C0644w3.i("resetType = ", i11), new Object[0]);
        boolean z7 = ((i5() || com.android.camera.data.data.h.R0(this.mCurrentMode)) && i11 == 128) ? false : true;
        this.b.setIsSupportZoomPanelInRecording(com.android.camera.data.data.j.V());
        super.provideAnimateElement(i17, list, i11);
        C0996g c0996gP = f.T().P();
        if (c0996gP == null) {
            z4 = false;
        } else {
            if (c0996gP.f7396u2 == null) {
                d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21030f1;
                if (c0996gP.B0(j10.b())) {
                    Boolean bool = (Boolean) K.g(c0996gP.d, j10, 57005);
                    c0996gP.f7396u2 = Boolean.valueOf(bool != null && bool.booleanValue());
                } else {
                    c0996gP.f7396u2 = Boolean.FALSE;
                }
            }
            if (c0996gP.f7396u2.booleanValue()) {
                z4 = true;
            }
        }
        this.f14094W = z4;
        ArrayList arrayList = this.f14101c0;
        if (c0996gP != null) {
            if (c0996gP.f7343n3 == null) {
                d6.J<CameraCharacteristics.Key<Integer[]>> j11 = C2215h.f21048i2;
                if (c0996gP.B0(j11.b())) {
                    Integer[] numArr3 = (Integer[]) K.g(c0996gP.d, j11, K.f20871a);
                    Log.d("CameraCapabilities", "getSatZoomPanelSpeedUpthreshold -> " + Arrays.asList(numArr3), new Object[0]);
                    if (numArr3 == null || numArr3.length == 0) {
                        c0996gP.f7343n3 = new Integer[]{300, 200};
                    } else {
                        c0996gP.f7343n3 = numArr3;
                    }
                } else {
                    c0996gP.f7343n3 = new Integer[]{300, 200};
                }
            }
            numArr = c0996gP.f7343n3;
        } else {
            numArr = new Integer[]{300, 200};
        }
        arrayList.add(numArr);
        ArrayList arrayList2 = this.f14101c0;
        if (c0996gP != null) {
            if (c0996gP.f7350o3 == null) {
                d6.J<CameraCharacteristics.Key<Integer[]>> j12 = C2215h.f21054j2;
                if (c0996gP.B0(j12.b())) {
                    Integer[] numArr4 = (Integer[]) K.g(c0996gP.d, j12, K.f20871a);
                    Log.d("CameraCapabilities", "getSatZoomPanelSlowDownthreshold -> " + Arrays.asList(numArr4), new Object[0]);
                    if (numArr4 == null || numArr4.length == 0) {
                        c0996gP.f7350o3 = new Integer[]{100};
                    } else {
                        c0996gP.f7350o3 = numArr4;
                    }
                } else {
                    c0996gP.f7350o3 = new Integer[]{100};
                }
            }
            numArr2 = c0996gP.f7350o3;
        } else {
            numArr2 = new Integer[]{100};
        }
        arrayList2.add(numArr2);
        getBaseModule().ifPresent(new K0(this, i15));
        Log.d(this.TAG, "initiateZoomRatio(): mZoomRatio = " + this.f14110n, new Object[0]);
        if (z7) {
            onBackEvent(i11 == 2 ? 5 : 4);
            HorizontalStopPointScaleZoomSliderDrawAdapter horizontalStopPointScaleZoomSliderDrawAdapter = this.f14120y;
            if (horizontalStopPointScaleZoomSliderDrawAdapter != null) {
                horizontalStopPointScaleZoomSliderDrawAdapter.setCurrentZoomRange(null);
            }
            BaseScaleZoomView baseScaleZoomView = this.b;
            if (baseScaleZoomView != null && baseScaleZoomView.getVisibility() == 8) {
                this.b.isSupportedTouchEvent(false);
            }
            BaseScaleZoomView baseScaleZoomView2 = this.b;
            if (baseScaleZoomView2 != null) {
                baseScaleZoomView2.setBackgroundDrawable(null);
            }
            mi();
            Yf();
            LogU.i(this.TAG, "showZoomPanel caller = " + DumpTrace.getCallers(5));
            this.f14115s.removeCallbacks(this.f14119x);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14114r.getLayoutParams();
            int i18 = this.mCurrentMode;
            if (i18 == 167 || i18 == 180) {
                layoutParams.setMargins(0, 0, 0, 0);
            }
            boolean z10 = e0() && !C3290b.U();
            int i19 = this.mCurrentMode;
            if (i19 == 167 || i19 == 180 || i19 == 164 || L.m(i19)) {
                i12 = 164;
                i13 = 167;
                i14 = 180;
                horizontalCineMasterSliderDrawAdapter = this.mCurrentMode == 164 ? new HorizontalCineMasterSliderDrawAdapter(getContext(), this.mCurrentMode, this, C3290b.U()) : new HorizontalManuallyDualLensSliderDrawAdapter(getContext(), this.mCurrentMode, this, z10, C3290b.U(), false);
            } else {
                boolean zM = m.m();
                if (!(Z3.a.i() && com.android.camera.data.data.h.b(this.mCurrentMode)) && (Z3.a.i() || !y.a(this.mCurrentMode, false, false).b || L.e(this.mCurrentMode))) {
                    i12 = 164;
                    if (Z.a.f().K()) {
                        boolean z11 = C3593b.f29847h;
                        C3593b.C0436b.f29857a.e.getClass();
                    }
                    if (zM) {
                        i13 = 167;
                        i14 = 180;
                        horizontalCineMasterSliderDrawAdapter = new HorizontalStopPointScaleZoomSliderDrawAdapter(getContext(), false, this.mCurrentMode, this, z10, C3290b.U(), com.android.camera.data.data.h.d(this.mCurrentMode, false) || com.android.camera.data.data.h.c(this.mCurrentMode, false));
                    } else {
                        i13 = 167;
                        horizontalCineMasterSliderDrawAdapter = new HorizontalNonSATTypeZoomSliderDrawAdapter(getContext(), false, this.mCurrentMode, this, z10, C3290b.U());
                    }
                } else {
                    i12 = 164;
                    horizontalCineMasterSliderDrawAdapter = new HorizontalNonSATSliderDrawAdapter(getContext(), this.mCurrentMode, getBaseModule().isPresent() ? getBaseModule().get().getCameraManager().getActualCameraId() : f.T().f2680a.f2662a, this, C3290b.U());
                    i13 = 167;
                }
                i14 = 180;
            }
            horizontalCineMasterSliderDrawAdapter.setCurrentZoomRange(((q0) Z.a.i().v(q0.class)).e);
            int i20 = this.mCurrentMode;
            if (i20 == i13 || i20 == i14) {
                Optional<BaseModule> baseModule = getBaseModule();
                if (baseModule.isPresent()) {
                    horizontalCineMasterSliderDrawAdapter.setCurrentZoomRange(baseModule.get().getZoomManager().G3(getBaseModule().get().getCameraManager().getActualCameraId(), this.mCurrentMode));
                }
            }
            horizontalCineMasterSliderDrawAdapter.startInit();
            this.f14120y = horizontalCineMasterSliderDrawAdapter;
            horizontalCineMasterSliderDrawAdapter.setVerType(getContext(), C3290b.U(), C3290b.U());
            this.f14120y.setIsShowStrokeArc(C3290b.Q() || C3290b.P() || ((u0) Z.a.i().v(u0.class)).b() == 4);
            this.b.setDrawAdapter(this.f14120y);
            this.b.setPanelSpeedThreshold(this.f14101c0);
            this.b.setTouchUpListener(this);
            this.b.setVerType(getContext(), C3290b.U(), C3290b.U());
            ArrayList arrayList3 = new ArrayList();
            int i21 = this.mCurrentMode;
            if (i21 == i13 || i21 == i14 || i21 == i12) {
                String strF = com.android.camera.data.data.j.f(i21);
                if ("ultra".equals(strF)) {
                    arrayList3.add(Integer.valueOf(f.T().A()));
                    arrayList3.add(Integer.valueOf(f.T().x()));
                } else if ("wide".equals(strF)) {
                    arrayList3.add(Integer.valueOf(f.T().x()));
                } else if ("tele".equals(strF)) {
                    if (f.T().j() >= 0) {
                        arrayList3.add(Integer.valueOf(f.T().j()));
                    }
                } else if ("Standalone".equals(strF)) {
                    int i22 = this.mCurrentMode;
                    if (i22 == i14 || i22 == i12) {
                        boolean z12 = C3593b.f29847h;
                        C3593b.C0436b.f29857a.V0();
                    } else {
                        arrayList3.add(Integer.valueOf(f.T().s()));
                    }
                }
            } else if (i21 == 188) {
                boolean z13 = C3593b.f29847h;
                C3593b.C0436b.f29857a.U0();
                if (f.T().j() >= 0) {
                    arrayList3.add(Integer.valueOf(f.T().j()));
                }
            } else if (L.m(i21)) {
                arrayList3.add(Integer.valueOf(f.T().x()));
            } else {
                int i23 = this.mCurrentMode;
                if (i23 == 173) {
                    boolean z14 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    if (c3593b.e.F4() && c3593b.e.c5()) {
                        arrayList3.add(Integer.valueOf(f.T().A()));
                    }
                    arrayList3.add(Integer.valueOf(f.T().x()));
                } else if (i23 == 172) {
                    boolean z15 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.e.getClass();
                    arrayList3.add(Integer.valueOf(f.T().x()));
                } else if (Z.a.f().I()) {
                    boolean z16 = C3593b.f29847h;
                    C3593b c3593b2 = C3593b.C0436b.f29857a;
                    if (c3593b2.e.F4()) {
                        arrayList3.add(Integer.valueOf(f.T().A()));
                    }
                    arrayList3.add(Integer.valueOf(f.T().x()));
                    if (c3593b2.a1() && f.T().j() >= 0) {
                        arrayList3.add(Integer.valueOf(f.T().j()));
                    }
                    c3593b2.U0();
                } else {
                    boolean z17 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.I();
                }
            }
            SparseArray<Float> sparseArray = ((P) Z.a.i().v(P.class)).f21772c;
            ArrayList arrayList4 = new ArrayList();
            if (sparseArray != null && sparseArray.size() >= arrayList3.size()) {
                int i24 = 0;
                while (true) {
                    if (i24 >= arrayList3.size()) {
                        break;
                    }
                    int iIntValue = ((Integer) arrayList3.get(i24)).intValue();
                    StringBuilder sb2 = new StringBuilder();
                    Float f10 = sparseArray.get(iIntValue);
                    Object obj = f10;
                    if (L.m(this.mCurrentMode)) {
                        Object objValueOf = f10 == null ? null : Integer.valueOf(Math.round(Ag.a.z(f10.floatValue())));
                        if (objValueOf == null) {
                            objValueOf = "";
                        }
                        sb2.append(objValueOf);
                    } else {
                        if (f10 == null) {
                            obj = "";
                        }
                        sb2.append(obj);
                    }
                    if (TextUtils.isEmpty(sb2)) {
                        Log.d(this.TAG, "initEquivalentFocalLengthValue: equivalentFocalLengthValue is null", new Object[0]);
                        arrayList4.clear();
                        break;
                    } else {
                        arrayList4.add(sb2.toString());
                        i24++;
                    }
                }
                if (L.m(this.mCurrentMode) && !arrayList4.isEmpty()) {
                    arrayList4.add("35mm");
                    arrayList4.add("");
                }
            }
            Pair<List<String>, List<Integer>> pair = new Pair<>(arrayList4, arrayList3);
            this.f14093V = pair;
            if (!((List) pair.first).isEmpty()) {
                this.b.setStopPointEquivalentFocalLengthValue(this.f14093V);
            }
            this.b.isVerSmallSize(C3290b.U() && this.mCurrentMode == i12);
            this.b.isSmallSize(!C3290b.U() && this.mCurrentMode == i12);
            this.b.isLandScape(isLandScape());
            this.b.setInRecording(Z3.a.i());
            if (C0628t2.f402f.d) {
                this.b.postDelayed(new E2(this, 10), 400L);
            }
            if (C3290b.U() || this.mCurrentMode != i12) {
                this.b.setRotate(getDegree(), false);
            } else {
                int degree = getDegree();
                if (degree == 0 || degree == 90) {
                    degree = 90;
                } else if (degree == i14 || degree == 270) {
                    degree = -90;
                }
                this.b.setRotate(degree, false);
            }
            HorizontalStopPointScaleZoomSliderDrawAdapter horizontalStopPointScaleZoomSliderDrawAdapter2 = this.f14120y;
            if (horizontalStopPointScaleZoomSliderDrawAdapter2 != null && this.b != null) {
                this.b.setSelection(horizontalStopPointScaleZoomSliderDrawAdapter2.mapValueToAngle(String.valueOf(com.android.camera.data.data.h.J(this.mCurrentMode))));
            }
            if (Cf()) {
                InterfaceC1065d0.impl().ifPresent(new d(i16));
            }
            this.f14111o = true;
            this.f14120y.setEnable(true);
            this.b.isSupportedTouchEvent(true);
            if (C3290b.U()) {
                if (this.mCurrentMode == i12) {
                    this.b.setPivotX(C3294f.f28101g);
                } else {
                    this.b.setPivotX(0.0f);
                }
                BaseScaleZoomView baseScaleZoomView3 = this.b;
                baseScaleZoomView3.setPivotY((baseScaleZoomView3.getHeight() == 0 ? this.b.getLayoutParams().height : this.b.getHeight()) / 2);
            } else {
                BaseScaleZoomView baseScaleZoomView4 = this.b;
                baseScaleZoomView4.setPivotX((baseScaleZoomView4.getWidth() == 0 ? C3294f.f28101g : this.b.getWidth()) / 2);
            }
            AnimState animState = new AnimState("fromscale");
            ViewProperty viewProperty = ViewProperty.SCALE_X;
            AnimState animStateAdd = animState.add(viewProperty, 0.8500000238418579d);
            ViewProperty viewProperty2 = ViewProperty.SCALE_Y;
            AnimState animStateAdd2 = animStateAdd.add(viewProperty2, 0.8500000238418579d);
            AnimState animStateAdd3 = K2.j.k("toscale", viewProperty, 1.0d).add(viewProperty2, 1.0d);
            AnimState animState2 = new AnimState("fromAlpha");
            ViewProperty viewProperty3 = ViewProperty.ALPHA;
            Folme.useAt(this.b).state().fromTo(animState2.add(viewProperty3, 0.0d), K2.j.k("toAlpha", viewProperty3, 1.0d), new AnimConfig().setEase(7, 200.0f)).fromTo(animStateAdd2, animStateAdd3, new AnimConfig().setEase(-2, 0.9f, 0.3f).addListeners(new a2.m(this)));
            this.f14106j.setRotation(getDegree());
            Range range = (Range) a4.c.impl().map(new U(8)).orElse(L5.b.f4757a);
            this.f14103g = ((Float) range.getLower()).floatValue();
            this.f14104h = ((Float) range.getUpper()).floatValue();
            C3593b.C0436b.f29857a.Z0();
            InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
            if (interfaceC1098u0A != null) {
                interfaceC1098u0A.C4(1);
            }
            final u0 u0Var = (u0) Z.a.i().v(u0.class);
            if (C3290b.U()) {
                G0.impl().ifPresent(new C0592m0(u0Var, 5));
            } else {
                G0.impl().ifPresent(new Consumer() { // from class: a2.k
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj2) {
                        FragmentZoomPanel.wc(this.f10676a, u0Var, (G0) obj2);
                    }
                });
            }
            Trace.endSection();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        super.provideRotateItem(list, i10);
        sf();
        if (C3294f.z()) {
            return;
        }
        sf();
        this.b.setVerType(getContext(), C3290b.U(), C3290b.U());
        this.b.isVerSmallSize(C3290b.U() && this.mCurrentMode == 164);
        this.b.isSmallSize(!C3290b.U() && this.mCurrentMode == 164);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14114r.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f14108l.getLayoutParams();
        if (C3290b.U() || this.mCurrentMode != 164) {
            layoutParams.height = -2;
            this.f14105i.setTranslationY(0.0f);
            this.f14114r.setRotation(0.0f);
            this.b.setRotate(getDegree(), true);
        } else {
            boolean zIsLandScape = isLandScape();
            this.b.isLandScape(zIsLandScape);
            if (i10 == 0 || i10 == 90) {
                i10 = 90;
            } else if (i10 == 180 || i10 == 270) {
                i10 = -90;
            }
            this.b.setRotate(i10, false);
            zh(6, true, true);
            if (zIsLandScape) {
                layoutParams.height = -2;
                layoutParams2.height = getResources().getDimensionPixelSize(R.dimen.bg7);
                dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.bg8);
                layoutParams2.bottomMargin = dimensionPixelSize2;
                layoutParams2.topMargin = 0;
                dimensionPixelSize = layoutParams2.height;
                this.f14114r.setRotation(0.0f);
            } else {
                this.f14105i.setTranslationY(110.0f);
                layoutParams.height = C3294f.f28101g;
                int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.bg6);
                layoutParams2.height = dimensionPixelSize3;
                layoutParams2.bottomMargin = 0;
                layoutParams2.topMargin = layoutParams.height - dimensionPixelSize3;
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dct);
                dimensionPixelSize2 = layoutParams2.bottomMargin;
                this.f14114r.setRotation(-90.0f);
            }
            layoutParams3.bottomMargin = dimensionPixelSize + dimensionPixelSize2;
        }
        this.f14114r.setLayoutParams(layoutParams);
        this.b.setLayoutParams(layoutParams2);
    }

    @Override // a4.b
    public final boolean q4() {
        BaseScaleZoomView baseScaleZoomView = this.b;
        if (baseScaleZoomView == null) {
            return false;
        }
        return baseScaleZoomView.isZoomPanelZooming();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(a4.b.class, this);
        registerBackStack(this);
    }

    @Override // a4.b
    @JacocoIgnore(ignore = false, key = "isSupportThemeCV", type = 0)
    public final void resetSlideTip() {
        this.f14097a.removeMessages(2);
        this.f14108l.setVisibility(8);
        this.f14100c.setVisibility(8);
        this.f14107k.setText("");
    }

    public final String rf(float f10, boolean z4, boolean z7, String str) {
        if (L.m(this.mCurrentMode)) {
            return String.valueOf(Math.round((f10 / 1.0f) * Float.parseFloat(((String) ((List) this.f14093V.first).get(0)).replace("mm", ""))));
        }
        return (z4 || !z7) ? str : String.valueOf(f10);
    }

    public final void ri() {
        int i10 = this.mCurrentMode;
        if (i10 == 167 || i10 == 180) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14114r.getLayoutParams();
            Fh(layoutParams);
            this.f14114r.setLayoutParams(layoutParams);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.StopPointValueListener
    public final void setIsSpeedDown(boolean z4, boolean z7) {
        a aVar = this.f14097a;
        V0 v02 = this.f14098a0;
        aVar.removeCallbacks(v02);
        if (z7) {
            InterfaceC1098u0.impl().ifPresent(new C0731u0(z4, 2));
        }
        aVar.postDelayed(v02, this.f14096Z);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.StopPointValueListener
    public final void setIsSpeedUp(boolean z4) {
        a aVar = this.f14097a;
        V0 v02 = this.f14098a0;
        aVar.removeCallbacks(v02);
        InterfaceC1098u0.impl().ifPresent(new C0548d1(z4, 6));
        aVar.postDelayed(v02, this.f14096Z);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void setUIType(o3.p pVar) {
        super.setUIType(pVar);
        if (pVar == o3.p.b) {
            setClickEnable(false);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportThemeCV", type = 0)
    public final void sf() {
        LinearLayout linearLayout;
        Resources resources;
        int i10;
        if (!isAdded() || (linearLayout = this.f14106j) == null) {
            return;
        }
        linearLayout.setRotation(getDegree());
        if (C3290b.U()) {
            this.f14106j.setTranslationY(0.0f);
            return;
        }
        if (TextUtils.isEmpty(this.f14107k.getText())) {
            return;
        }
        if (getDegree() != 0 && getDegree() != 180) {
            this.f14106j.measure(View.MeasureSpec.getMode(0), View.MeasureSpec.getMode(0));
            this.f14106j.setTranslationY((-getResources().getDimensionPixelSize(R.dimen.dhs)) - (this.f14106j.getMeasuredHeight() / 2));
            return;
        }
        LinearLayout linearLayout2 = this.f14106j;
        if (this.mCurrentMode == 164) {
            resources = getResources();
            i10 = R.dimen.dhq;
        } else {
            resources = getResources();
            i10 = R.dimen.di4;
        }
        linearLayout2.setTranslationY(-resources.getDimensionPixelSize(i10));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.StopPointValueListener
    @JacocoIgnore(ignore = false, key = "!isSupportedOpticalZoom", type = 0)
    public final void showBlurCover() {
        C3090f c3090f;
        Log.d(this.TAG, "showBlurCover()", new Object[0]);
        Camera camera = (Camera) getActivity();
        if (camera == null || (c3090f = camera.f11988k0) == null) {
            return;
        }
        boolean zBooleanValue = ((Boolean) getBaseModule().map(new C0607p0(17)).orElse(Boolean.FALSE)).booleanValue();
        De.a aVar = De.a.b;
        if (zBooleanValue) {
            c3090f.z(aVar, true);
        } else {
            c3090f.y(aVar);
        }
    }

    public final void si(int i10, boolean z4) {
        HorizontalStopPointScaleZoomSliderDrawAdapter horizontalStopPointScaleZoomSliderDrawAdapter;
        if (i10 != 3 && (horizontalStopPointScaleZoomSliderDrawAdapter = this.f14120y) != null && this.b != null) {
            this.b.setSelection(horizontalStopPointScaleZoomSliderDrawAdapter.mapValueToAngle(String.valueOf(com.android.camera.data.data.h.J(this.mCurrentMode))));
        }
        if (i10 == 19) {
            float f10 = this.f14110n;
            Zh(new c(f10, f10, f10, false, false, false));
            g.a.f8386a.d(InterfaceC1100v0.class).ifPresent(new V1.v(5));
        } else if (i10 != 4) {
            g.a.f8386a.d(InterfaceC1100v0.class).ifPresent(new V1.v(5));
        } else {
            float f11 = this.f14110n;
            Zh(new c(f11, f11, f11, false, false, false));
        }
    }

    @Override // a4.b
    @JacocoForceIgnore
    public final void t4() {
        zh(6, true, true);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        this.f14097a.removeCallbacksAndMessages(null);
        this.f14115s.removeCallbacks(this.f14119x);
        HandlerThread handlerThread = this.f14116t;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f14116t = null;
        }
        ((S3.g) fVar).b(a4.b.class, this);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14105i.getLayoutParams();
        layoutParams.topMargin = 0;
        if (!C3290b.U()) {
            layoutParams.bottomMargin = C3290b.i();
            layoutParams.width = C3290b.l();
            layoutParams.height = -2;
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
            layoutParams.gravity = 81;
        }
        this.f14105i.setLayoutParams(layoutParams);
        this.b.setVerType(getContext(), C3290b.U(), C3290b.U());
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Flip(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Flip(view, bundle, z4);
        Fh((FrameLayout.LayoutParams) this.f14114r.getLayoutParams());
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        super.updateView4Normal(view, bundle);
        Fh((FrameLayout.LayoutParams) this.f14114r.getLayoutParams());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0084  */
    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    @SuppressLint({"RtlHardcoded"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        super.updateView4Pad(view, bundle);
        boolean z4 = C3294f.f28108n;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14105i.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.topMargin = 0;
        layoutParams.bottomMargin = 0;
        layoutParams.gravity = 19;
        if (C3290b.e()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.f29859c) {
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.e16);
                Context context = view.getContext();
                l.f(context, "context");
                this.f14114r.setMinimumWidth(dimensionPixelSize + C3226a.e(context, R.dimen.bov));
                if (C3294f.f28108n) {
                    Rect rectP = C3290b.p(1);
                    layoutParams.topMargin = C3290b.p(0).top;
                    layoutParams.height = rectP.height();
                } else {
                    layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.d5k) + C3290b.p(0).top;
                    layoutParams.height = C3290b.p(1).width();
                }
                layoutParams.leftMargin = 0;
            } else if (!C3290b.d()) {
                Rect rectP2 = C3290b.p(z4 ? 4 : 0);
                this.f14114r.setMinimumWidth(rectP2.left + getResources().getDimensionPixelSize(R.dimen.e16) + getResources().getDimensionPixelSize(R.dimen.bp6));
                if (C3294f.f28108n) {
                    layoutParams.height = C3290b.p(1).height();
                } else {
                    layoutParams.height = C3290b.p(1).width();
                }
            } else if (C3294f.f28108n) {
                layoutParams.height = C3290b.p(1).height();
                layoutParams.leftMargin = C3290b.p(0).left;
            } else {
                layoutParams.height = C3290b.p(1).width();
                layoutParams.leftMargin = C3290b.p(0).left;
            }
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14114r.getLayoutParams();
        layoutParams2.width = -2;
        layoutParams2.height = -1;
        Fh(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams3.width = getResources().getDimensionPixelSize(R.dimen.d64);
        layoutParams3.height = getResources().getDimensionPixelSize(R.dimen.d63);
        layoutParams3.gravity = 19;
        layoutParams3.topMargin = 0;
        layoutParams3.bottomMargin = 0;
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f14108l.getLayoutParams();
        layoutParams4.width = -1;
        layoutParams4.height = getResources().getDimensionPixelSize(R.dimen.di2);
        layoutParams4.gravity = 17;
        layoutParams4.bottomMargin = 0;
        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f14106j.getLayoutParams();
        layoutParams5.gravity = 17;
        layoutParams5.setMargins(0, 0, 0, 0);
        this.f14106j.setGravity(17);
        mi();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"RtlHardcoded"})
    public final void updateView4Simple(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Simple(view, bundle, z4);
        ((FrameLayout.LayoutParams) this.f14105i.getLayoutParams()).bottomMargin = getResources().getDimensionPixelSize(R.dimen.beh) + (C3294f.f28100f - C3290b.p(0).bottom);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final void updateView4SplitInner(View view, @Nullable Bundle bundle) {
        super.updateView4SplitInner(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14105i.getLayoutParams();
        layoutParams.gravity = 80;
        layoutParams.height = -2;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14114r.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = -1;
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = 0;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams3.width = -1;
        layoutParams3.height = getResources().getDimensionPixelSize(R.dimen.dct);
        layoutParams3.gravity = 81;
        layoutParams3.topMargin = 0;
        layoutParams3.bottomMargin = 0;
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f14108l.getLayoutParams();
        layoutParams4.width = -1;
        layoutParams4.height = getResources().getDimensionPixelSize(R.dimen.di2);
        layoutParams4.gravity = 80;
        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f14106j.getLayoutParams();
        layoutParams5.setMargins(0, 0, 0, 0);
        layoutParams5.gravity = 81;
        mi();
    }

    public final void yh(final float f10) {
        Log.d(this.TAG, "startZoomRatioToggleProcessAnimator(): mZoomRatio = " + this.f14110n + " targetZoomRatio = " + f10, new Object[0]);
        ValueAnimator valueAnimatorI = Wb.g.i(this.f14110n, f10);
        this.f14113q = valueAnimatorI;
        valueAnimatorI.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: a2.j
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                InterfaceC1098u0 interfaceC1098u0A;
                FragmentZoomPanel fragmentZoomPanel = this.f10675a;
                fragmentZoomPanel.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x.a aVar = Wb.g.f9891f;
                if (aVar != null) {
                    float fB = aVar.b(fFloatValue);
                    float f11 = fragmentZoomPanel.f14110n;
                    float f12 = f10;
                    if (fB < Math.min(f11, f12) || fB > Math.max(fragmentZoomPanel.f14110n, f12) || (interfaceC1098u0A = InterfaceC1098u0.a()) == null) {
                        return;
                    }
                    interfaceC1098u0A.I1(fB, 19);
                }
            }
        });
        this.f14113q.addListener(new a2.o(this, f10, 0));
        M2.i(this.f14113q);
        this.f14113q.start();
    }

    public final void zh(int i10, boolean z4, boolean z7) {
        boolean z10;
        InterfaceC1098u0 interfaceC1098u0A;
        int i11 = 6;
        boolean z11 = i10 == 4;
        boolean z12 = i10 == 10;
        Log.d(this.TAG, "toHideZoomPanel(): callingFrom = " + i10 + " showToggle = " + z4 + " cancelZoomAnimators = " + z7 + " caller = " + DumpTrace.getCallers(5), new Object[0]);
        this.f14097a.removeMessages(1);
        this.f14115s.removeCallbacks(this.f14119x);
        if (com.android.camera.data.data.j.V()) {
            this.f14117u.clear();
            this.f14118w.clear();
        }
        resetSlideTip();
        BaseScaleZoomView baseScaleZoomView = this.b;
        if (baseScaleZoomView == null || baseScaleZoomView.getVisibility() != 0) {
            return;
        }
        C3290b.U();
        this.f14111o = false;
        this.f14095Y = false;
        this.b.resetDownAction();
        this.b.clearAnimation();
        this.b.isSupportedTouchEvent(false);
        if (z7) {
            ri();
            z10 = z11;
        } else {
            if (C3290b.U()) {
                if (this.mCurrentMode == 164) {
                    this.b.setPivotX(C3294f.f28101g);
                } else {
                    this.b.setPivotX(0.0f);
                }
                BaseScaleZoomView baseScaleZoomView2 = this.b;
                baseScaleZoomView2.setPivotY((baseScaleZoomView2.getHeight() == 0 ? this.b.getLayoutParams().height : this.b.getHeight()) / 2);
            } else {
                this.b.setPivotX(r3.getWidth() / 2);
                this.b.setPivotY(r3.getHeight());
            }
            AnimState animState = new AnimState("fromscale");
            ViewProperty viewProperty = ViewProperty.SCALE_X;
            AnimState animStateAdd = animState.add(viewProperty, 1.0d);
            ViewProperty viewProperty2 = ViewProperty.SCALE_Y;
            AnimState animStateAdd2 = animStateAdd.add(viewProperty2, 1.0d);
            z10 = z11;
            AnimState animStateAdd3 = K2.j.k("toscale", viewProperty, 0.8500000238418579d).add(viewProperty2, 0.8500000238418579d);
            AnimState animState2 = new AnimState("fromAlpha");
            ViewProperty viewProperty3 = ViewProperty.ALPHA;
            Folme.useAt(this.b).state().fromTo(animState2.add(viewProperty3, 1.0d), K2.j.k("toAlpha", viewProperty3, 0.0d), new AnimConfig().setEase(6, 150.0f)).fromTo(animStateAdd2, animStateAdd3, new AnimConfig().setEase(-2, 0.9f, 0.3f).addListeners(new n(this, z4)));
        }
        this.f14120y.setEnable(false);
        if (!z10 && !z12 && (interfaceC1098u0A = InterfaceC1098u0.a()) != null) {
            interfaceC1098u0A.C4(-2);
        }
        G0.impl().ifPresent(new P.a(i11));
        InterfaceC1065d0.impl().ifPresent(new C0591m(this, 10));
    }
}
