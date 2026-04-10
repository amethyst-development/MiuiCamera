package com.android.camera.fragment.modeselector;

import A.C0630u;
import A.C0635v;
import A3.H;
import A3.V;
import Ib.g;
import K2.j;
import M.i;
import O.b;
import S3.f;
import S3.g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1098u0;
import V3.R0;
import V3.X0;
import V3.c1;
import Xb.I;
import Xb.x;
import Y.d;
import a4.InterfaceC1160a;
import a4.c;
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
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Range;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.top.C1528o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.android.camera.module.VideoModule;
import com.android.camera.ui.AudioZoomIndicator;
import com.android.camera.ui.ZoomView;
import com.android.camera.ui.w0;
import e0.q;
import gd.C2643b;
import io.reactivex.Completable;
import j4.C2792a;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import l2.C2863a;
import m5.C2955b;
import m5.C2958e;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentZoomView extends BaseFragment implements InterfaceC1160a, ZoomView.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ZoomView f14446a;
    public ViewGroup b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f14447c;
    public ViewGroup d;
    public ImageView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f14448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f14449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AudioZoomIndicator f14450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14451i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f14452j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f14453k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f14454l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f14455m = new a(Looper.getMainLooper());

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 2) {
                return;
            }
            FragmentZoomView.this.resetSlideTip();
        }
    }

    public final int Ac() {
        return C3294f.f28108n ? (androidx.constraintlayout.core.a.d(1, C3290b.p(0).height(), 2) - getResources().getDimensionPixelSize(R.dimen.db_)) / 2 : (j.b(1, C3290b.p(0).width(), 2) - getResources().getDimensionPixelSize(R.dimen.db_)) / 2;
    }

    @Override // com.android.camera.ui.ZoomView.b
    public final void D(float f10) {
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A != null) {
            interfaceC1098u0A.I1(f10, 7);
        }
        String str = Ag.a.z(f10) + "X";
        if (!str.contentEquals(this.f14447c.getText())) {
            this.f14447c.setText(str);
        }
        this.f14451i = Zc();
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewGroup.setRotation(getDegree());
            if (!TextUtils.isEmpty(this.f14447c.getText())) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
                if (C3290b.U()) {
                    layoutParams.gravity = 19;
                    this.d.setTranslationX(getResources().getDimensionPixelSize(R.dimen.e1k) + this.f14446a.getLeft() + this.f14446a.getWidth());
                    if (C3294f.f28108n) {
                        this.d.setTranslationY(0.0f);
                    } else {
                        this.d.setTranslationY(getResources().getDimensionPixelOffset(R.dimen.bdq) / 2);
                    }
                } else {
                    this.f14447c.measure(View.MeasureSpec.getMode(0), View.MeasureSpec.getMode(0));
                    layoutParams.gravity = 81;
                    this.d.setTranslationX(0.0f);
                    if (getDegree() == 0 || getDegree() == 180) {
                        this.d.setTranslationY(-(this.f14451i ? getResources().getDimensionPixelSize(R.dimen.dm5) : getResources().getDimensionPixelSize(R.dimen.e2_)));
                    } else {
                        this.d.setTranslationY(-(this.f14451i ? getResources().getDimensionPixelSize(R.dimen.dm5) : getResources().getDimensionPixelSize(R.dimen.e29)));
                    }
                }
            }
        }
        if (this.f14451i) {
            this.e.setColorFilter(o.x());
            this.f14450h.a(this.f14453k, this.f14454l, f10);
        }
        if (this.f14452j) {
            this.f14455m.removeMessages(2);
            if (this.f14451i) {
                this.f14449g.setVisibility(0);
            }
            this.f14447c.setVisibility(0);
            this.f14452j = false;
        }
    }

    @Override // a4.InterfaceC1160a
    public final void Hh(boolean z4) {
        ZoomView zoomView = this.f14446a;
        if (zoomView == null) {
            return;
        }
        if (!z4) {
            if (zoomView.f16776a) {
                zoomView.f16776a = false;
                zoomView.f16780h = false;
                C2958e c2958e = zoomView.f16777c;
                if (c2958e != null) {
                    c2958e.b();
                }
                zoomView.setVisibility(8);
                return;
            }
            return;
        }
        zoomView.b();
        ZoomView zoomView2 = this.f14446a;
        int degree = getDegree();
        if (!zoomView2.f16776a) {
            zoomView2.f16776a = true;
            C2958e c2958e2 = zoomView2.f16777c;
            if (c2958e2 != null && degree != c2958e2.f24093l) {
                c2958e2.f24088g.f24079l0 = degree;
                c2958e2.f24093l = degree;
                c2958e2.invalidateSelf();
            }
            i.a(zoomView2);
        }
        this.f14446a.d(h.J(this.mCurrentMode), false);
    }

    @Override // a4.InterfaceC1160a
    public final boolean I5() {
        ZoomView zoomView = this.f14446a;
        return zoomView != null && zoomView.f16776a;
    }

    @Override // a4.InterfaceC1160a
    public final void Ig(float f10, boolean z4) {
        ZoomView zoomView = this.f14446a;
        if (zoomView != null) {
            zoomView.d(f10, z4);
        }
    }

    @Override // a4.InterfaceC1160a
    public final boolean K6() {
        ZoomView zoomView = this.f14446a;
        return zoomView != null && zoomView.f16780h;
    }

    @Override // com.android.camera.ui.ZoomView.b
    public final void L4() {
        ud(true);
        if (com.android.camera.data.data.j.B(this.mCurrentMode)) {
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_common";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c(1, "attr_ai_audio_new_video_to_zoom");
            iVar.b(new A4.a(1));
            iVar.d();
        }
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A != null) {
            interfaceC1098u0A.C4(4);
        }
        this.f14455m.removeMessages(2);
        this.f14447c.setText("");
        this.f14447c.setVisibility(0);
        if (Zc()) {
            this.f14449g.setVisibility(0);
        }
        X0 x02 = (X0) g.a.f8386a.c(X0.class);
        if (x02 != null) {
            x02.j3(true);
        }
        InterfaceC1065d0.impl().ifPresent(new C1528o(17));
    }

    @Override // a4.InterfaceC1160a
    @JacocoForceIgnore
    public final void Rd(int i10, KeyEvent keyEvent) {
        C2958e c2958e;
        ZoomView zoomView = this.f14446a;
        if (zoomView == null || !zoomView.f16776a || !zoomView.d || (c2958e = zoomView.f16777c) == null) {
            return;
        }
        if (i10 == 168) {
            c2958e.b = 0.01357699f;
        } else if (i10 == 169) {
            c2958e.b = -0.01357699f;
        }
        if (keyEvent.getAction() == 0) {
            zoomView.f16777c.c(zoomView.f16783k, false);
            zoomView.f16780h = true;
        }
        if (1 == keyEvent.getAction()) {
            zoomView.f16780h = false;
            zoomView.f16777c.d(false);
        }
    }

    @Override // a4.InterfaceC1160a
    public final void Z3() {
        this.f14455m.removeMessages(2);
        this.f14447c.setVisibility(8);
        this.f14447c.setText("");
        this.f14449g.setVisibility(8);
        this.f14452j = true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public final boolean Zc() {
        J j10;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!D.a.b() || C2792a.g() || (j10 = ((ActivityBase) getActivity()).Si().f18266i) == null || !j10.getModuleState().w()) {
            return false;
        }
        VideoModule videoModule = j10 instanceof VideoModule ? (VideoModule) j10 : null;
        return videoModule != null && videoModule.isNeedAlertAudioZoomIndicator();
    }

    @Override // com.android.camera.ui.ZoomView.b
    public final void a1() {
        w0.b((ActivityBase) getContext()).f17092n = false;
        Log.d("CameraGestureRecognizer", "setGestureDetectorEnable: false", new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    @Override // a4.InterfaceC1160a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ab(Range<Float> range) {
        C2958e c2958e;
        boolean z4;
        this.f14453k = ((Float) range.getLower()).floatValue();
        this.f14454l = ((Float) range.getUpper()).floatValue();
        ZoomView zoomView = this.f14446a;
        if (zoomView != null) {
            float f10 = zoomView.f16778f;
            float f11 = zoomView.f16779g;
            zoomView.f16778f = ((Float) range.getLower()).floatValue();
            float fFloatValue = ((Float) range.getUpper()).floatValue();
            zoomView.f16779g = fFloatValue;
            float f12 = zoomView.f16778f;
            if ((f10 == f12 && f11 == fFloatValue) || (c2958e = zoomView.f16777c) == null) {
                return;
            }
            if (zoomView.f16780h) {
                boolean z7 = C3593b.f29847h;
                z4 = C3593b.C0436b.f29857a.a1();
            }
            c2958e.e(f12, fFloatValue, z4);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final boolean autoSwitchLayoutParams() {
        return true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 246;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public final int getLayoutResourceId() {
        return C3290b.U() ? R.layout.ef2 : R.layout.ef1;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentZoomView";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.b = (ViewGroup) view.findViewById(R.id.zoom_view_layout);
        this.f14447c = (TextView) view.findViewById(R.id.zoom_view_tip);
        this.d = (ViewGroup) view.findViewById(R.id.zoom_view_tips_layout);
        d.e(this.f14447c, R.style.h_x);
        View viewInflate = ((ViewStub) view.findViewById(R.id.audio_zoom_indicator_layout)).inflate();
        this.f14448f = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.e75);
        this.f14449g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f14449g.setScaleX(I.b(getContext()) ? -1.0f : 1.0f);
        this.e = (ImageView) this.f14448f.findViewById(R.id.audio_zoom_horn);
        this.f14450h = (AudioZoomIndicator) this.f14448f.findViewById(R.id.audio_zoom_indicator_view);
        this.f14451i = Zc();
        this.f14452j = false;
        ZoomView zoomView = (ZoomView) view.findViewById(R.id.v6_zoom_view_horizontal);
        this.f14446a = zoomView;
        zoomView.setZoomValueChangeListener(this);
        ZoomView zoomView2 = this.f14446a;
        wc();
        zoomView2.e = C3290b.U();
        Context context = zoomView2.getContext();
        C2958e c2958e = new C2958e();
        c2958e.b = 0.0f;
        c2958e.f24086c = 1.0f;
        c2958e.f24093l = 0;
        c2958e.f24091j = context;
        c2958e.f24085a = x.a(C2958e.f24084s, C2958e.f24083r);
        C2955b c2955b = new C2955b(context);
        c2955b.f24058Q = new Point();
        c2955b.f24059R = new Point();
        c2955b.f24060S = new Point();
        c2955b.f24061T = new Rect();
        c2955b.f24065X = new Point();
        c2955b.f24066Y = new Point();
        c2955b.f24067Z = 0;
        c2955b.f24079l0 = 0;
        c2958e.f24088g = c2955b;
        zoomView2.f16777c = c2958e;
        c2958e.setCallback(zoomView2);
        this.f14446a.b();
        this.f14446a.setOrientation(getDegree());
        this.f14446a.d(h.J(this.mCurrentMode), false);
        c.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.g(this, 10));
        if (((Boolean) R0.impl().map(new V(20)).orElse(Boolean.FALSE)).booleanValue()) {
            ZoomView zoomView3 = this.f14446a;
            if (!zoomView3.f16776a) {
                zoomView3.f16776a = true;
                zoomView3.setVisibility(0);
            }
        }
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        C2958e c2958e;
        super.notifyAfterFrameAvailable(i10);
        ZoomView zoomView = this.f14446a;
        if (zoomView != null) {
            zoomView.getClass();
            q qVarF = Z.a.f();
            if (h.J(qVarF.B(qVarF.f21573r)) >= zoomView.f16778f || (c2958e = zoomView.f16777c) == null) {
                return;
            }
            c2958e.b();
            zoomView.c();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        resetSlideTip();
    }

    @Override // androidx.fragment.app.Fragment
    @JacocoForceIgnore
    public final void onHiddenChanged(boolean z4) {
        super.onHiddenChanged(z4);
        if (!z4) {
            c1.impl().ifPresent(new a2.d(4));
        } else {
            resetSlideTip();
            c1.impl().ifPresent(new C2863a(0));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        int i12 = this.mCurrentMode;
        boolean z4 = i11 == 4;
        boolean zT0 = h.T0(i10);
        if (i12 == 183 && !z4) {
            Hh(zT0);
            return;
        }
        boolean zT = Z.a.f().T();
        boolean zK = Z.a.f().K();
        if (zT) {
            Hh(!zK);
        }
        super.provideAnimateElement(i10, list, i11);
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final Animation provideEnterAnimation(int i10) {
        Completable.create(new O.a(this.f14446a)).subscribe();
        return super.provideEnterAnimation(i10);
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final Animation provideExitAnimation(int i10) {
        b.d(this.f14446a);
        return super.provideExitAnimation(i10);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        ZoomView zoomView = this.f14446a;
        if (zoomView != null) {
            zoomView.setOrientation(i10);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(InterfaceC1160a.class, this);
    }

    @Override // a4.InterfaceC1160a
    public final void resetSlideTip() {
        TextView textView = this.f14447c;
        if (textView == null || textView.getVisibility() != 0) {
            return;
        }
        this.f14455m.removeMessages(2);
        this.f14447c.setVisibility(8);
        this.f14449g.setVisibility(8);
        this.f14447c.setText("");
        X0 x02 = (X0) g.a.f8386a.c(X0.class);
        if (x02 != null) {
            x02.j3(false);
        }
        InterfaceC1065d0.impl().ifPresent(new C2643b(3));
    }

    @JacocoIgnore(ignore = false, key = "isSupportSkipTraversal", type = 0)
    public final void ud(boolean z4) {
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

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        ZoomView zoomView = this.f14446a;
        if (zoomView != null && zoomView.f16776a) {
            zoomView.f16776a = false;
            zoomView.f16780h = false;
            C2958e c2958e = zoomView.f16777c;
            if (c2958e != null) {
                c2958e.b();
            }
            zoomView.setVisibility(8);
        }
        super.unRegister(fVar);
        ((S3.g) fVar).b(InterfaceC1160a.class, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0381  */
    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    @SuppressLint({"RtlHardcoded"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateView(View view, @Nullable Bundle bundle) {
        ZoomView zoomView = this.f14446a;
        boolean zU = C3290b.U();
        int iWc = wc();
        zoomView.f16784l = zoomView.e != zU;
        zoomView.e = zU;
        C2958e c2958e = zoomView.f16777c;
        if (c2958e != null) {
            c2958e.f24092k = zU;
            Context context = c2958e.f24091j;
            boolean z4 = I.b(context) && !c2958e.f24092k;
            c2958e.f24095n = z4;
            C2955b c2955b = c2958e.f24088g;
            c2955b.f24080m0 = z4;
            boolean zU2 = C3290b.U();
            Point point = c2955b.f24065X;
            Point point2 = c2955b.f24060S;
            Point point3 = c2955b.f24059R;
            Point point4 = c2955b.f24058Q;
            Rect rect = c2955b.f24061T;
            if (zU2) {
                c2955b.f24072e0 = context.getResources().getDimensionPixelSize(R.dimen.db_);
                c2955b.f24073f0 = C3294f.b(1.818f);
                c2955b.f24071d0 = context.getResources().getDimensionPixelSize(R.dimen.db8);
                c2955b.f24070c0 = iWc;
                c2955b.f24062U = C3294f.b(2.181f);
                c2955b.f24076i0 = (C3294f.b(32.73f) / 2) - (C3294f.b(1.818f) / 2);
                float fB = (C3294f.b(36.36f) / 2) - (C3294f.b(1.818f) / 2);
                c2955b.f24077j0 = fB;
                float f10 = c2955b.f24076i0;
                c2955b.f24075h0 = f10;
                int i10 = c2955b.f24071d0;
                c2955b.f24074g0 = i10 - (f10 * 2.0f);
                int i11 = c2955b.f24072e0 / 2;
                point3.x = i11;
                point4.x = i11;
                int i12 = c2955b.f24070c0 / 2;
                int i13 = i12 - (i10 / 2);
                point4.y = i13;
                point3.y = i10 + i13;
                point2.y = i12;
                point.y = i12;
                point2.x = i11;
                point.x = i11;
                rect.set(0, Math.round(point2.y - fB) - 1, c2955b.f24072e0, Math.round(point2.y + c2955b.f24077j0) + 1);
                TextPaint textPaint = c2955b.f24057P;
                if (textPaint != null) {
                    Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
                    int i14 = fontMetricsInt.bottom;
                    c2955b.f24078k0 = ((i14 - fontMetricsInt.top) / 2) - i14;
                    c2955b.f24063V = d.f10231c.a(R.color.white, true);
                    context.getResources().getColor(R.color.zoom_change_process_mid);
                    context.getResources().getColor(R.color.zoom_change_process_last);
                    c2955b.f24068a0 = context.getResources().getDrawable(R.drawable.ic_zoom_change_process_reduce);
                    c2955b.f24069b0 = context.getResources().getDrawable(R.drawable.ic_zoom_change_process_add);
                    c2955b.f24068a0.setAlpha(127);
                    c2955b.f24069b0.setAlpha(127);
                    Drawable drawable = c2955b.f24069b0;
                    drawable.setBounds((c2955b.f24072e0 / 2) - (drawable.getIntrinsicWidth() / 2), (point4.y - 20) - c2955b.f24069b0.getIntrinsicHeight(), (c2955b.f24069b0.getIntrinsicWidth() / 2) + (c2955b.f24072e0 / 2), point4.y - 20);
                    Drawable drawable2 = c2955b.f24068a0;
                    drawable2.setBounds((c2955b.f24072e0 / 2) - (drawable2.getIntrinsicWidth() / 2), point3.y + 20, (c2955b.f24068a0.getIntrinsicWidth() / 2) + (c2955b.f24072e0 / 2), c2955b.f24068a0.getIntrinsicHeight() + point3.y + 20);
                }
            } else {
                c2955b.f24072e0 = iWc;
                c2955b.f24073f0 = C3294f.b(1.818f);
                if (c2955b.f24080m0) {
                    c2955b.f24068a0 = context.getResources().getDrawable(R.drawable.ic_zoom_change_process_add);
                    c2955b.f24069b0 = context.getResources().getDrawable(R.drawable.ic_zoom_change_process_reduce);
                } else {
                    c2955b.f24068a0 = context.getResources().getDrawable(R.drawable.ic_zoom_change_process_reduce);
                    c2955b.f24069b0 = context.getResources().getDrawable(R.drawable.ic_zoom_change_process_add);
                }
                c2955b.f24071d0 = (iWc - (c2955b.f24068a0.getIntrinsicWidth() * 2)) - 40;
                c2955b.f24070c0 = context.getResources().getDimensionPixelSize(R.dimen.db_);
                c2955b.f24062U = C3294f.b(2.181f);
                c2955b.f24076i0 = (C3294f.b(32.73f) / 2) - (C3294f.b(1.818f) / 2);
                float fB2 = (C3294f.b(36.36f) / 2) - (C3294f.b(1.818f) / 2);
                c2955b.f24077j0 = fB2;
                float f11 = c2955b.f24076i0;
                c2955b.f24075h0 = f11;
                int i15 = c2955b.f24071d0;
                c2955b.f24074g0 = i15 - (f11 * 2.0f);
                int i16 = c2955b.f24070c0 / 2;
                point3.y = i16;
                point4.y = i16;
                int i17 = c2955b.f24072e0 / 2;
                int i18 = i17 - (i15 / 2);
                point4.x = i18;
                point3.x = i15 + i18;
                point2.y = i16;
                point.y = i16;
                point2.x = i17;
                point.x = i17;
                rect.set(Math.round(point2.x - fB2) - 1, 0, Math.round(point2.x + c2955b.f24077j0) + 1, c2955b.f24070c0);
                TextPaint textPaint2 = c2955b.f24057P;
                if (textPaint2 != null) {
                    Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
                    int i19 = c2955b.f24070c0 / 2;
                    int i20 = fontMetricsInt2.bottom;
                    c2955b.f24078k0 = (((i20 - fontMetricsInt2.top) / 2) + i19) - i20;
                    c2955b.f24063V = d.f10231c.a(R.color.white, true);
                    context.getResources().getColor(R.color.zoom_change_process_mid);
                    context.getResources().getColor(R.color.zoom_change_process_last);
                    c2955b.f24068a0.setAlpha(127);
                    c2955b.f24069b0.setAlpha(127);
                    Drawable drawable3 = c2955b.f24068a0;
                    drawable3.setBounds((point4.x - 20) - drawable3.getIntrinsicWidth(), (c2955b.f24070c0 / 2) - (c2955b.f24068a0.getIntrinsicHeight() / 2), point4.x - 20, (c2955b.f24068a0.getIntrinsicHeight() / 2) + (c2955b.f24070c0 / 2));
                    Drawable drawable4 = c2955b.f24069b0;
                    drawable4.setBounds(point3.x + 20, (c2955b.f24070c0 / 2) - (drawable4.getIntrinsicHeight() / 2), c2955b.f24069b0.getIntrinsicWidth() + point3.x + 20, (c2955b.f24069b0.getIntrinsicHeight() / 2) + (c2955b.f24070c0 / 2));
                }
            }
            if (zoomView.f16784l) {
                zoomView.f16784l = false;
                zoomView.f16783k.y7();
                zoomView.f16780h = false;
                zoomView.f16777c.d(true);
            }
        }
        resetSlideTip();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f14446a.getLayoutParams();
        if (C3290b.U()) {
            layoutParams2.height = wc();
            layoutParams2.gravity = 16;
            layoutParams2.setMargins(0, 0, 0, 0);
            if (C3290b.e()) {
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3594c.f29859c) {
                    if (C3294f.f28108n) {
                        layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d4_) + C3290b.p(1).left;
                    } else {
                        layoutParams.leftMargin = C3290b.p(1).left;
                    }
                    layoutParams2.leftMargin = getResources().getDimensionPixelSize(R.dimen.e1k) - ((getResources().getDimensionPixelSize(R.dimen.e16) - layoutParams2.width) / 2);
                } else if (C3290b.d()) {
                    layoutParams.leftMargin = C3290b.p(0).left;
                    layoutParams2.leftMargin = Ac();
                } else {
                    if (this.mCurrentMode == 180) {
                        if (C3294f.f28108n) {
                            layoutParams.leftMargin = C3290b.p(1).top;
                        } else {
                            layoutParams.leftMargin = C3290b.p(1).left;
                        }
                    } else if (C3294f.f28108n) {
                        layoutParams.leftMargin = C3290b.p(4).left;
                    } else {
                        layoutParams.leftMargin = C3290b.p(0).left;
                    }
                    layoutParams2.leftMargin = Ac();
                }
                layoutParams.rightMargin = layoutParams.leftMargin;
                if (C3294f.f28108n) {
                    layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.e28);
                    layoutParams.topMargin = 0;
                    layoutParams2.topMargin = 0;
                } else {
                    int i21 = C3290b.i() - getResources().getDimensionPixelSize(R.dimen.db9);
                    layoutParams.bottomMargin = i21;
                    layoutParams.topMargin = i21;
                    layoutParams2.topMargin = getResources().getDimensionPixelOffset(R.dimen.bdq) / 2;
                }
                layoutParams.leftMargin = 10;
                layoutParams.gravity = 19;
                layoutParams.height = -1;
                layoutParams.width = -1;
            }
        } else if (C3290b.P()) {
            layoutParams2.gravity = 81;
            layoutParams2.width = wc();
            layoutParams2.setMargins(0, 0, 0, 0);
            layoutParams.gravity = 80;
            layoutParams.height = -1;
            layoutParams.width = C3290b.l();
            layoutParams.setMargins(0, 0, 0, 0);
            if (this.mCurrentMode == 180) {
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.cco) + C3290b.i();
            } else {
                layoutParams.bottomMargin = C3290b.i();
            }
        } else if (C3290b.Z()) {
            layoutParams.width = wc();
            int iZ = (C3290b.z() - getResources().getDimensionPixelSize(R.dimen.db_)) - getResources().getDimensionPixelSize(R.dimen.db9);
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.db7);
            layoutParams.setMargins(dimensionPixelSize, 0, dimensionPixelSize, iZ);
            layoutParams.gravity = (C3290b.X() ? 3 : 5) | 80;
        } else {
            layoutParams.width = wc();
            layoutParams.setMargins(0, 0, 0, (C3290b.z() - getResources().getDimensionPixelSize(R.dimen.db_)) - getResources().getDimensionPixelSize(R.dimen.db9));
            layoutParams.gravity = 81;
        }
        this.b.setLayoutParams(layoutParams);
    }

    public final int wc() {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        if (C3290b.S() || C3290b.L()) {
            dimensionPixelSize = C3294f.f28101g - getResources().getDimensionPixelSize(R.dimen.bed);
            dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.bez);
        } else {
            if (C3290b.Z()) {
                return (C3294f.f28101g - ((Integer) Optional.ofNullable(getActivity()).map(new H(4)).map(new C0630u(2)).map(new C0635v(1)).orElse(0)).intValue()) - (getResources().getDimensionPixelSize(R.dimen.db7) * 2);
            }
            dimensionPixelSize = C3290b.l();
            dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.cv1) * 2;
        }
        return dimensionPixelSize - dimensionPixelSize2;
    }

    @Override // com.android.camera.ui.ZoomView.b
    public final void y7() {
        ud(false);
        getBaseModule().ifPresent(new com.android.camera.features.mode.capture.i(29));
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A != null) {
            interfaceC1098u0A.C4(-5);
        }
        a aVar = this.f14455m;
        aVar.removeMessages(2);
        aVar.sendEmptyMessageDelayed(2, 1000L);
    }
}
