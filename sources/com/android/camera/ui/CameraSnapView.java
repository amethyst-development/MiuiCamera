package com.android.camera.ui;

import A.C0561g;
import A.C0628t2;
import A.C0630u;
import A.C0644w3;
import A3.H2;
import S3.g;
import V3.InterfaceC1066e;
import V3.InterfaceC1083m0;
import V3.R0;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import androidx.annotation.IntRange;
import androidx.core.math.MathUtils;
import com.android.camera.R;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.ui.CameraSnapView;
import com.android.camera.ui.suspendshutter.V9SuspendShutterButton;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.List;
import l5.C2882b;
import l5.C2884d;
import l5.C2887g;
import q5.InterfaceC3181b;
import q5.InterfaceC3182c;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class CameraSnapView extends View implements InterfaceC3181b {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final Rect f15965r0 = new Rect();

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f15966V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f15967W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15968a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f15969a0;
    public int b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f15970b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15971c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f15972c0;
    public C2882b d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f15973d0;
    public int e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f15974e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j0 f15975f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f15976f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15977g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final a f15978g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15979h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f15980h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f0.v0 f15981i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f15982i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f15983j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f15984j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ViewTreeObserverOnGlobalLayoutListenerC1577h f15985k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f15986k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f15987l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float f15988l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f15989m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public float f15990m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b f15991n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public Rect f15992n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f15993o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public Rect f15994o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f15995p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f15996p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f15997q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public Rect f15998q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f15999r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Boolean f16000s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f16001t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f16002u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f16003w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f16004x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f16005y;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            InterfaceC3182c interfaceC3182c;
            CameraSnapView cameraSnapView = CameraSnapView.this;
            j0 j0Var = cameraSnapView.f15975f;
            if (j0Var == null) {
                return;
            }
            int i10 = message.what;
            if (i10 == 1) {
                j0Var.onSnapClick();
                return;
            }
            if (i10 == 2) {
                cameraSnapView.f16004x = Float.MAX_VALUE;
                cameraSnapView.n();
                b bVar = cameraSnapView.f15991n;
                if (bVar != null && (interfaceC3182c = ((FragmentBottomAction) bVar).f13799h0) != null) {
                    ((V9SuspendShutterButton) interfaceC3182c).k(false);
                }
                cameraSnapView.f15975f.onSnapLongPress();
                return;
            }
            if (i10 == 4) {
                cameraSnapView.f15984j0 = true;
                j0Var.onSnapLongPressCancelOut();
            } else {
                if (i10 == 5) {
                    j0Var.onSnapLongPressCancelIn();
                    return;
                }
                if (i10 == 6) {
                    cameraSnapView.f15984j0 = true;
                    j0Var.onSnapCancelOut();
                } else {
                    if (i10 != 7) {
                        return;
                    }
                    j0Var.onSnapForceUp();
                }
            }
        }
    }

    @JacocoForceIgnore
    public interface b {
    }

    public CameraSnapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15968a = true;
        this.f15987l = false;
        this.f15997q = 0;
        this.f15999r = 0;
        this.f16002u = 400.0f;
        this.f16003w = 50.0f;
        this.f16004x = Float.MAX_VALUE;
        this.f15970b0 = false;
        this.f15972c0 = false;
        this.f15978g0 = new a(Looper.getMainLooper());
        this.f15984j0 = false;
        this.f15986k0 = false;
        this.f15996p0 = -1;
        d(context);
    }

    public static boolean e(int i10) {
        if (i10 != 163) {
            if (i10 == 167) {
                return ((b0.A0) Z.a.a().v(b0.A0.class)).m(i10);
            }
            if (i10 != 171 && i10 != 228) {
                return false;
            }
        }
        f0.t0 t0Var = (f0.t0) Z.a.i().v(f0.t0.class);
        return t0Var != null && t0Var.f21966i;
    }

    public final void a() {
        C2882b c2882b = this.d;
        ValueAnimator valueAnimator = c2882b.f23653V;
        if (valueAnimator == null) {
            return;
        }
        l5.r rVar = c2882b.f23657c;
        long currentPlayTime = valueAnimator.getCurrentPlayTime();
        if (rVar.L == null) {
            rVar.L = new ArrayList();
        }
        rVar.L.add(Float.valueOf(rVar.f22345a));
        if (rVar.f23739M == null) {
            rVar.f23739M = new ArrayList();
        }
        rVar.f23739M.add(Long.valueOf(currentPlayTime));
        c2882b.invalidateSelf();
    }

    public final void b() {
        C2882b c2882b = this.d;
        c2882b.f23657c.e = 8;
        c2882b.invalidateSelf();
    }

    public final void c() {
        C2882b c2882b = this.d;
        c2882b.d.e = 8;
        c2882b.invalidateSelf();
    }

    public final void d(Context context) {
        if (C3290b.P()) {
            this.f15983j = (C3290b.l() / 2) - (getResources().getDimensionPixelSize(R.dimen.bex) / 2);
        } else {
            this.f15983j = (C3290b.l() / 2) - (r5.c.k(context) * 5);
        }
        this.f16003w = ViewConfiguration.get(context).getScaledTouchSlop();
        boolean z4 = C3593b.f29847h;
        this.f15974e0 = C3593b.C0436b.f29857a.e.Y6();
    }

    public final void f() {
        Rect rect = this.f15992n0;
        if (rect == null || rect.width() == 0 || this.b == 0) {
            Log.d("CameraSnapView", "judgeRegionRect", new Object[0]);
            Rect rect2 = new Rect();
            getDrawingRect(rect2);
            this.f15992n0 = rect2;
            this.f15994o0 = new Rect(this.f15992n0);
            int iMin = Math.min(this.b, this.f15971c);
            int i10 = -(((int) this.f15967W) - (iMin / 2));
            this.f15992n0.inset(i10, i10);
            if (this.e != 164 || C3290b.b()) {
                return;
            }
            int i11 = (int) ((iMin * 0.35310003f) / 2.0f);
            this.f15994o0.inset(i11, i11);
        }
    }

    public final void g() {
        Log.d("CameraSnapView", "onScreenOrientationChanged", new Object[0]);
        this.f15992n0 = null;
        this.f15973d0 = 0;
        b bVar = this.f15991n;
        if (bVar != null) {
            ((FragmentBottomAction) bVar).zh(f15965r0);
        }
        this.f15997q = 1;
        this.f15999r = 4;
        if (C3290b.U()) {
            this.f15997q = 4;
            this.f15999r = 1;
        } else if (C3290b.Z()) {
            this.f15997q = 0;
            this.f15999r = 5;
        }
    }

    public C2882b getCameraSnapAnimateDrawable() {
        return this.d;
    }

    public Rect getClickRegion() {
        f();
        return this.f15994o0;
    }

    public int getRoundPaintItemBaseWidth() {
        l5.w wVar = this.d.d;
        return (int) (wVar.f22337A * wVar.f22348g * 2.0f);
    }

    public int getRoundPaintItemCurrentWidth() {
        l5.w wVar = this.d.d;
        return (int) (wVar.f22337A * wVar.f22354m * 2.0f);
    }

    @JacocoForceIgnore
    public final void h(f0.v0 v0Var) {
        C2882b c2882b = this.d;
        c2882b.getClass();
        boolean zL = Y.a.f10219f.l();
        c2882b.f23658f.f23730e0 = zL;
        int i10 = zL ? -13421773 : -1;
        int i11 = zL ? 1296319556 : -1;
        int i12 = zL ? 3355443 : -1;
        int i13 = v0Var.f21978a;
        if (i13 == 162) {
            l5.r rVar = c2882b.f23657c;
            rVar.j(i11);
            rVar.i(c2882b.f23657c.f22356o);
            rVar.h();
            c2882b.invalidateSelf();
            return;
        }
        if (i13 != 163 && i13 != 167 && i13 != 171) {
            if (i13 == 183 || i13 == 190) {
                l5.r rVar2 = c2882b.f23657c;
                rVar2.j(i11);
                rVar2.i(c2882b.f23657c.f22356o);
                rVar2.h();
                l5.w wVar = c2882b.d;
                wVar.r(wVar.f23795Z, i10);
                l5.w wVar2 = c2882b.d;
                wVar2.s(0);
                wVar2.h();
                l5.p pVar = c2882b.f23658f;
                pVar.j(i12);
                pVar.i(c2882b.f23658f.f22356o);
                pVar.h();
                c2882b.f23658f.o(zL ? 0 : 620756992);
                c2882b.invalidateSelf();
                return;
            }
            if (i13 != 205 && i13 != 228) {
                return;
            }
        }
        l5.r rVar3 = c2882b.f23657c;
        rVar3.j(i11);
        rVar3.i(c2882b.f23657c.f22356o);
        rVar3.h();
        c2882b.f23662j = 0.625f;
        c2882b.d.l(0.625f, 15.0f, i10, 255);
        l5.w wVar3 = c2882b.d;
        wVar3.r(wVar3.f23794Y, i10);
        l5.w wVar4 = c2882b.d;
        wVar4.s(0);
        wVar4.h();
        l5.p pVar2 = c2882b.f23658f;
        pVar2.j(i12);
        pVar2.i(c2882b.f23658f.f22356o);
        pVar2.h();
        c2882b.f23658f.o(zL ? 0 : 620756992);
        c2882b.invalidateSelf();
    }

    public final boolean i(int i10) {
        j0 j0Var = this.f15975f;
        if (j0Var != null && !j0Var.canSnap()) {
            if (!this.f15977g) {
                this.f15977g = true;
                if (this.f15982i0 > 0) {
                    this.f15975f.onTrackSnapMissTaken(System.currentTimeMillis() - this.f15982i0);
                }
            }
            if (!this.f15975f.canMoveWhenProcessing()) {
                Log.d("CameraSnapView", "can not snap", new Object[0]);
                return false;
            }
            Log.d("CameraSnapView", "can not snap, but return true for dragging", new Object[0]);
        }
        C2882b c2882b = this.d;
        if (c2882b != null) {
            c2882b.u(i10);
        }
        return true;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidate();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x032e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04a4 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x05ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(int i10, int i11, MotionEvent motionEvent, int i12) {
        InterfaceC3182c interfaceC3182c;
        float fClamp;
        float f10;
        float fClamp2;
        f();
        boolean zContains = this.f15994o0.contains(i11, i12);
        if (this.f15976f0) {
            InterfaceC3182c interfaceC3182c2 = ((FragmentBottomAction) this.f15991n).f13799h0;
            if ((interfaceC3182c2 == null ? 0 : interfaceC3182c2.getIsBack()) == -1) {
                Rect rect = this.f15994o0;
                int i13 = this.f15973d0;
                int i14 = rect.left;
                int i15 = rect.right;
                int i16 = rect.top;
                int i17 = rect.bottom;
                Rect rectA = Xb.I.a(this);
                if (C3290b.b()) {
                    i14 -= i13;
                }
                rectA.left = i14;
                rectA.right = i15;
                if (!C3290b.b()) {
                    i16 -= i13;
                }
                rectA.top = i16;
                rectA.bottom = i17;
                zContains = rectA.contains(i11, i12);
            } else {
                InterfaceC3182c interfaceC3182c3 = ((FragmentBottomAction) this.f15991n).f13799h0;
                if ((interfaceC3182c3 == null ? 0 : interfaceC3182c3.getIsBack()) == 1) {
                }
            }
        }
        boolean zContains2 = this.f15992n0.contains(i11, i12);
        if (!this.f15968a || this.f15989m) {
            Log.d("CameraSnapView", C0644w3.i("this view is disabled. action=", i10), new Object[0]);
            return false;
        }
        if (i10 == 0) {
            Log.d("CameraSnapView", "snap click action_down", new Object[0]);
            this.f15980h0 = System.currentTimeMillis();
            if (!zContains) {
                this.f15987l = false;
                Log.d("CameraSnapView", "snap click action_down not in click region", new Object[0]);
                return false;
            }
            this.f15987l = true;
            j0 j0Var = this.f15975f;
            if (j0Var != null) {
                j0Var.recordTouchDownTime();
            }
            this.f15986k0 = false;
            this.f15988l0 = i11;
            this.f15990m0 = i12;
            if (this.f15976f0) {
                b bVar = this.f15991n;
                int i18 = this.b / 2;
                int i19 = this.f15971c / 2;
                InterfaceC3182c interfaceC3182c4 = ((FragmentBottomAction) bVar).f13799h0;
                if (interfaceC3182c4 != null) {
                    V9SuspendShutterButton v9SuspendShutterButton = (V9SuspendShutterButton) interfaceC3182c4;
                    v9SuspendShutterButton.f17047f = i18;
                    v9SuspendShutterButton.f17048g = i19;
                    if (v9SuspendShutterButton.e()) {
                        v9SuspendShutterButton.f17040W.cancel();
                    }
                    v9SuspendShutterButton.f17044c = false;
                    if (v9SuspendShutterButton.f17041a == 2) {
                        v9SuspendShutterButton.f17063w = Integer.MAX_VALUE;
                    }
                }
            }
            int i20 = this.e;
            switch (i20) {
                case 161:
                case 162:
                case 164:
                case 169:
                case 172:
                case 179:
                case 180:
                case 183:
                case 185:
                case 189:
                case 190:
                case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
                case 208:
                case 212:
                case 213:
                case 214:
                case 217:
                case 219:
                case 227:
                    this.d.u(i20);
                    break;
                case 166:
                    this.d.u(i20);
                    break;
                case 171:
                    boolean z4 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    if ((c3593b.e.I5() || c3593b.e.Z6()) && !this.f15975f.canSnap()) {
                        this.d.u(this.e);
                        this.f15986k0 = true;
                    } else if (!i(this.e)) {
                        return zContains;
                    }
                    break;
                case 173:
                    if (Z.a.f().P()) {
                        boolean z7 = C3593b.f29847h;
                        if (C3593b.C0436b.f29857a.e.s1()) {
                            if (!Z.a.i().f21932B) {
                                this.d.u(this.e);
                            } else {
                                boolean z10 = C3593b.f29847h;
                                if (C3593b.C0436b.f29857a.e.Z6() && !this.f15975f.canSnap()) {
                                    this.d.u(this.e);
                                    this.f15986k0 = true;
                                } else if (!i(this.e)) {
                                    return zContains;
                                }
                            }
                            break;
                        }
                    }
                    break;
                case 176:
                    this.d.u(i20);
                    break;
                case 184:
                case 203:
                    this.d.u(i20);
                    break;
                case 187:
                    boolean zBooleanValue = ((Boolean) InterfaceC1066e.impl().map(new C0630u(16)).orElse(Boolean.FALSE)).booleanValue();
                    C2882b c2882b = this.d;
                    if (!(c2882b.e.f22350i != 0) || zBooleanValue) {
                        c2882b.u(this.e);
                    }
                    break;
                case 191:
                    C2882b c2882b2 = this.d;
                    if (!(c2882b2.e.f22350i != 0)) {
                        c2882b2.u(i20);
                    }
                    break;
                case 204:
                    boolean z11 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.n0();
                    break;
                default:
                    boolean zB = ((s4.e) Z.a.g().v(s4.e.class)).b();
                    boolean z12 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.Z6() && !this.f15975f.canSnap() && !this.f15975f.canMoveWhenProcessing() && !e(this.e)) {
                        Log.d("CameraSnapView", "can not snap, start down anim", new Object[0]);
                        this.d.u(this.e);
                        this.f15986k0 = !zB;
                    } else if (zB) {
                        this.d.u(this.e);
                    } else if (!Z.a.i().f21957x && !i(this.e)) {
                        Log.d("CameraSnapView", "default return", new Object[0]);
                        return zContains;
                    }
                    break;
            }
            if (Z.a.i().f21957x) {
                this.f15986k0 = false;
            }
            this.f15977g = false;
            boolean z13 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.a6()) {
                int i21 = this.e;
                if ((163 != i21 && !com.android.camera.module.L.m(i21) && 171 != i21) || !this.f15986k0) {
                    this.f15975f.onSnapPrepare();
                }
            } else {
                this.f15975f.onSnapPrepare();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f15980h0 = jCurrentTimeMillis;
            long j10 = this.f15982i0;
            if (j10 > 0) {
                this.f15975f.onTrackSnapTaken(jCurrentTimeMillis - j10);
            }
            if (!this.f15986k0) {
                Log.d("CameraSnapView", "send long press delay", new Object[0]);
                if (this.f16000s == null) {
                    this.f16000s = this.f15975f.canMultiCaptureByStableCondition();
                }
                Boolean bool = this.f16000s;
                if (bool != null && bool.booleanValue() && this.f15975f.canMultiCaptureByRunningCondition()) {
                    this.f15969a0 = this.f15967W;
                } else {
                    Log.d("CameraSnapView", "mStickyDistance = " + this.f15967W, new Object[0]);
                    this.f15969a0 = 0.0f;
                }
                this.f15970b0 = true;
                this.f16004x = this.f16003w;
                if (this.f15975f.handleDragCondition(-1.0f, this.f15967W, false)) {
                    Log.d("CameraSnapView", "handle drag condition init: " + this.f15975f.getDragCondition(), new Object[0]);
                    if (this.f15975f.getDragCondition() == 3) {
                        this.f15970b0 = false;
                        this.f15969a0 = 0.0f;
                        this.f16002u = this.f15967W;
                    } else {
                        this.f15969a0 = this.f15967W;
                        this.f16002u = this.f15983j;
                    }
                }
                if (this.f15978g0.hasMessages(2)) {
                    this.f15978g0.removeMessages(2);
                }
                int i22 = this.f15979h;
                if (i22 > 0) {
                    this.f15978g0.sendEmptyMessageDelayed(2, i22);
                }
            }
            this.f15984j0 = false;
            e0.q qVarF = Z.a.f();
            Boolean boolValueOf = Boolean.valueOf(com.android.camera.data.data.h.A0(qVarF.B(qVarF.f21573r)));
            e0.q qVarF2 = Z.a.f();
            N9.f.i(17, boolValueOf, Integer.valueOf(qVarF2.B(qVarF2.f21573r)), Integer.valueOf(F3.f.T().f2680a.f2662a), Long.valueOf(System.currentTimeMillis()));
        } else if (i10 == 1) {
            this.f15987l = false;
            this.f15978g0.removeCallbacksAndMessages(null);
            if (this.f15976f0 && i10 != 2 && (interfaceC3182c = ((FragmentBottomAction) this.f15991n).f13799h0) != null && motionEvent != null) {
                ((V9SuspendShutterButton) interfaceC3182c).b(motionEvent, true);
            }
            if (!this.f15984j0) {
                Log.d("CameraSnapView", "snap canceled twice", new Object[0]);
                return false;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            this.f15982i0 = jCurrentTimeMillis2;
            if (jCurrentTimeMillis2 - this.f15980h0 < this.f15979h) {
                if (zContains) {
                    if (this.f15986k0) {
                        Log.d("CameraSnapView", "snap click force action_up", new Object[0]);
                        this.f15978g0.sendEmptyMessage(7);
                    } else {
                        Log.d("CameraSnapView", "snap click action_up", new Object[0]);
                        this.f15978g0.sendEmptyMessage(1);
                    }
                } else if (!zContains) {
                    Log.d("CameraSnapView", "snap cancel out", new Object[0]);
                    this.f15978g0.sendEmptyMessage(6);
                }
            }
            this.f15987l = false;
            if (!this.f15984j0) {
                return true;
            }
            n();
            if (this.f16001t) {
                o(true);
                this.f15975f.onSnapLongPressCancelOut();
                return true;
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            this.f15982i0 = jCurrentTimeMillis3;
            long j11 = jCurrentTimeMillis3 - this.f15980h0;
            Log.d("CameraSnapView", V1.A.c(j11, "timeDiffer = "), new Object[0]);
            if (j11 >= this.f15979h && !this.f15986k0) {
                if (motionEvent != null) {
                    long eventTime = motionEvent.getEventTime() - motionEvent.getDownTime();
                    if (motionEvent.getAction() == 1 && eventTime < this.f15979h && j11 - eventTime > 100) {
                        StringBuilder sb2 = new StringBuilder();
                        L3.a aVar = L3.a.f4656M0;
                        sb2.append(aVar);
                        sb2.append(" click event ");
                        sb2.append(motionEvent);
                        Log.w("CameraSnapView", sb2.toString(), new Object[0]);
                        L3.l.g().a(aVar, j11, new String[0]);
                    }
                }
                if (zContains) {
                    Log.d("CameraSnapView", "send long cancel in", new Object[0]);
                    this.f15978g0.sendEmptyMessage(5);
                } else {
                    Log.d("CameraSnapView", "send long cancel out", new Object[0]);
                    this.f15978g0.sendEmptyMessage(4);
                }
            }
            boolean z14 = C3593b.f29847h;
            C3593b c3593b2 = C3593b.C0436b.f29857a;
            long j12 = c3593b2.e.Z6() ? 50L : 120L;
            long j13 = j11 > j12 ? 0L : j12 - j11;
            int i23 = this.e;
            if (i23 == 161 || i23 == 162 || i23 == 164 || i23 == 166 || i23 == 169 || i23 == 176) {
                this.d.v(i23, j13);
            } else if (i23 == 187) {
                boolean zBooleanValue2 = ((Boolean) InterfaceC1066e.impl().map(new C0630u(16)).orElse(Boolean.FALSE)).booleanValue();
                C2882b c2882b3 = this.d;
                if (!(c2882b3.e.f22350i != 0) || zBooleanValue2) {
                    c2882b3.v(this.e, j13);
                }
            } else if (i23 == 217 || i23 == 219 || i23 == 227 || i23 == 172 || i23 == 173 || i23 == 179 || i23 == 180) {
                this.d.v(i23, j13);
            } else if (i23 == 203) {
                if (this.f15981i != null) {
                    this.d.v(i23, j13);
                }
            } else if (i23 == 204) {
                c3593b2.n0();
            } else if (i23 != 207 && i23 != 208) {
                switch (i23) {
                    case 183:
                    case 185:
                        break;
                    case 184:
                        break;
                    default:
                        switch (i23) {
                            case 189:
                            case 190:
                                break;
                            case 191:
                                C2882b c2882b4 = this.d;
                                if (!(c2882b4.e.f22350i != 0)) {
                                    c2882b4.v(i23, j13);
                                }
                                break;
                            default:
                                switch (i23) {
                                    case 212:
                                    case 213:
                                    case 214:
                                        break;
                                    default:
                                        if (this.d != null) {
                                            Log.d("CameraSnapView", "start scale up anim", new Object[0]);
                                            this.d.v(this.e, j13);
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 6) {
                    }
                }
                this.f15987l = false;
                if (!this.f15984j0) {
                }
            } else {
                if (zContains2 || this.f15972c0 || zContains) {
                    float f11 = i11;
                    float f12 = f11 - this.f15988l0;
                    float f13 = i12;
                    float f14 = f13 - this.f15990m0;
                    if (Math.abs(f12) < this.f16004x && Math.abs(f14) < this.f16004x && !this.f15972c0) {
                        return false;
                    }
                    if (!this.f15972c0) {
                        this.f15995p = Math.abs(f12) > Math.abs(f14) ? 1 : 4;
                        Log.v("CameraSnapView", "onTouchEvent: mDraggingHorizontal: " + this.f15995p);
                        if ((this.f15995p & this.f15999r) > 0) {
                            if (this.f15991n != null && this.f15976f0) {
                                if (((Boolean) R0.impl().map(new C0561g(9)).orElse(Boolean.FALSE)).booleanValue()) {
                                    this.f15970b0 = true;
                                } else {
                                    this.f16004x = Float.MAX_VALUE;
                                }
                            }
                            Log.d("CameraSnapView", "onTouchEvent: can't move shutter now", new Object[0]);
                            return false;
                        }
                        if ((this.f15995p & this.f15997q) > 0 && !this.f15975f.handleDragCondition(0.0f, this.f15967W, false)) {
                            this.f16004x = Float.MAX_VALUE;
                            Log.d("CameraSnapView", "onTouchEvent: can't move shutter now", new Object[0]);
                            return false;
                        }
                        this.f15972c0 = true;
                    }
                    boolean z15 = this.f15995p == 1;
                    if (this.f15997q > 0) {
                        if (z15) {
                            float f15 = f11 - this.f15988l0;
                            float f16 = this.f16002u;
                            fClamp2 = MathUtils.clamp(f15, -f16, f16);
                            float f17 = this.f16002u;
                            fClamp = MathUtils.clamp(f11 - (this.b / 2.0f), -f17, f17);
                        } else {
                            float f18 = f13 - this.f15990m0;
                            float f19 = this.f16002u;
                            float fClamp3 = MathUtils.clamp(f18, -f19, f19);
                            float f20 = this.f16002u;
                            float fClamp4 = MathUtils.clamp(f13 - (this.f15971c / 2.0f), -f20, f20);
                            fClamp2 = fClamp3;
                            fClamp = fClamp4;
                        }
                        if (z15) {
                            this.f16005y = fClamp2;
                            this.f15966V = 0.0f;
                        } else {
                            this.f16005y = 0.0f;
                            this.f15966V = fClamp2;
                        }
                        if (Math.abs(fClamp2) > this.f15967W / 3.0f && this.f15978g0.hasMessages(2)) {
                            this.f15978g0.removeMessages(2);
                        }
                        f10 = fClamp2;
                    } else {
                        fClamp = 0.0f;
                        f10 = 0.0f;
                    }
                    float f21 = z15 ? this.b : this.f15971c;
                    int i24 = this.f15995p;
                    if ((this.f15997q & i24) > 0) {
                        if (!this.f16001t && !this.f15975f.handleDragCondition(Math.abs(fClamp), this.f15967W, false)) {
                            if (Math.abs(fClamp) >= this.f15967W) {
                                this.f15978g0.removeMessages(2);
                                Log.d("CameraSnapView", "snap cancel out, disable multi capture", new Object[0]);
                                this.f15978g0.sendEmptyMessage(6);
                                n();
                            }
                            this.f16004x = Float.MAX_VALUE;
                            return false;
                        }
                        if (Math.abs(fClamp) < this.f15969a0) {
                            Log.d("CameraSnapView", "onTouchEvent: move sticky ----- ", new Object[0]);
                            this.d.w(z15, f21, f10, fClamp, this.f15969a0, this.f15967W, false);
                            this.f15970b0 = true;
                        } else {
                            if (this.f15970b0) {
                                q(true);
                                setSnapNumValue(0);
                                this.f15978g0.removeMessages(2);
                                Log.d("CameraSnapView", "snap view separate", new Object[0]);
                                this.d.w(z15, f21, fClamp, fClamp, this.f15969a0, this.f15967W, true);
                                this.f15970b0 = false;
                                this.f15969a0 = 0.0f;
                            } else {
                                this.d.r(z15, f21, fClamp, this.f15967W, false, this.f15975f.getDragCondition() != 3, false);
                            }
                            if (this.f15975f.getDragCondition() == 1 || com.android.camera.module.L.m(this.e)) {
                                this.f15978g0.removeMessages(2);
                                this.f16001t = true;
                                this.f16004x = 0.0f;
                                LogC.v("CameraSnapView", "onSnapDragging", new Object[0]);
                                this.f15986k0 = true;
                                this.f15975f.onSnapDragging();
                            }
                        }
                    } else if ((this.f15999r & i24) > 0) {
                        if (!zContains2) {
                            this.f15978g0.removeMessages(2);
                        }
                        if (this.f15976f0 && (Z3.a.c() || this.f15975f.canSnap())) {
                            InterfaceC3182c interfaceC3182c5 = ((FragmentBottomAction) this.f15991n).f13799h0;
                            if (interfaceC3182c5 != null && motionEvent != null) {
                                ((V9SuspendShutterButton) interfaceC3182c5).b(motionEvent, true);
                            }
                            this.d.v(this.e, 0L);
                        }
                    }
                    return true;
                }
                if (this.f15978g0.hasMessages(4) || this.f15984j0) {
                    return false;
                }
            }
            this.f15987l = false;
            this.f15978g0.removeCallbacksAndMessages(null);
            if (this.f15976f0) {
                ((V9SuspendShutterButton) interfaceC3182c).b(motionEvent, true);
            }
            if (!this.f15984j0) {
            }
        }
        return true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportFeatureVlogProMode", type = 0)
    public final void k(U1.b bVar) {
        C2882b c2882b = this.d;
        c2882b.getClass();
        int i10 = bVar.f8733a;
        if (i10 == 190 || i10 == 219) {
            l5.q qVar = c2882b.f23659g;
            qVar.b = bVar.b;
            qVar.q(0.28f);
            ValueAnimator valueAnimator = c2882b.f23672t;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            c2882b.f23672t = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(150L);
            c2882b.f23672t.setInterpolator(new C2884d(c2882b));
            c2882b.f23672t.start();
        }
        ValueAnimator valueAnimator2 = c2882b.f23653V;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            return;
        }
        c2882b.f23653V.pause();
    }

    public final void l(U1.b bVar) {
        this.d.n(bVar);
    }

    public final void m() {
        C2882b c2882b = this.d;
        ArrayList arrayList = c2882b.f23657c.L;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        l5.r rVar = c2882b.f23657c;
        if (!rVar.L.isEmpty()) {
            ArrayList arrayList2 = rVar.L;
            arrayList2.remove(arrayList2.size() - 1);
            if (!rVar.f23739M.isEmpty()) {
                ArrayList arrayList3 = rVar.f23739M;
                arrayList3.remove(arrayList3.size() - 1);
            }
            if (rVar.L.isEmpty()) {
                rVar.f22345a = 0.0f;
            } else {
                rVar.f22345a = ((Float) H2.f(1, rVar.L)).floatValue();
                if (!rVar.f23739M.isEmpty()) {
                    ((Long) H2.f(1, rVar.f23739M)).getClass();
                }
            }
        }
        c2882b.invalidateSelf();
    }

    public final void n() {
        this.f16004x = Float.MAX_VALUE;
        this.f15970b0 = false;
        this.f15972c0 = false;
        if (this.f16005y != 0.0f || this.f15966V != 0.0f) {
            Log.d("CameraSnapView", "resetDraggingDistance", new Object[0]);
            this.f16005y = 0.0f;
            this.f15966V = 0.0f;
            C2882b c2882b = this.d;
            int i10 = this.f15995p;
            c2882b.r(i10 == 1, i10 == 1 ? this.b : this.f15971c, 0.0f, this.f15967W, true, this.f15975f.getDragCondition() != 3, false);
        }
        j0 j0Var = this.f15975f;
        if (j0Var != null) {
            j0Var.handleDragCondition(0.0f, 0.0f, true);
        }
    }

    public final void o(boolean z4) {
        if (this.f15986k0 || z4) {
            n();
            if (this.f16001t) {
                Log.d("CameraSnapView", "resetTriggerDragging", new Object[0]);
                this.f16001t = false;
                this.f16004x = Float.MAX_VALUE;
                this.f15984j0 = true;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f15992n0 = null;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2882b c2882b = this.d;
        if (c2882b != null) {
            c2882b.b();
            this.d.setCallback(null);
        }
        if (this.f15985k != null) {
            getViewTreeObserver().removeOnGlobalLayoutListener(this.f15985k);
            this.f15985k = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C2882b c2882b = this.d;
        if (c2882b != null) {
            c2882b.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            super.onMeasure(i10, i11);
            return;
        }
        this.b = View.MeasureSpec.getSize(i10);
        int size = View.MeasureSpec.getSize(i11);
        this.f15971c = size;
        setMeasuredDimension(this.b, size);
        this.f15967W = Math.min(this.b, this.f15971c) * 0.58f;
        C2882b c2882b = this.d;
        if (c2882b != null) {
            float f10 = this.b;
            float f11 = this.f15971c;
            c2882b.f23667o = (int) f10;
            float f12 = f10 / 2.0f;
            float f13 = f11 / 2.0f;
            float fMin = Math.min(f10, f11) / 2.0f;
            c2882b.f23657c.g(f12, f13, fMin);
            c2882b.d.g(f12, f13, fMin);
            c2882b.e.g(f12, f13, fMin);
            c2882b.f23658f.g(f12, f13, fMin);
            c2882b.f23659g.g(f12, f13, fMin);
            c2882b.f23660h.g(f12, f13, fMin);
            c2882b.f23661i.g(f12, f13, fMin);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return j(motionEvent.getAction(), (int) motionEvent.getX(), motionEvent, (int) motionEvent.getY());
    }

    @JacocoIgnore(ignore = false, key = "isSupportFeatureVlogProMode", type = 0)
    public final void p(U1.b bVar) {
        C2882b c2882b = this.d;
        c2882b.getClass();
        int i10 = bVar.f8733a;
        if (i10 == 190 || i10 == 219) {
            l5.q qVar = c2882b.f23659g;
            qVar.b = bVar.b;
            qVar.q(0.2f);
            ValueAnimator valueAnimator = c2882b.f23672t;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            c2882b.f23672t = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(150L);
            c2882b.f23672t.setInterpolator(new V.c(c2882b, 1));
            c2882b.f23672t.start();
        }
        InterfaceC1083m0 interfaceC1083m0 = (InterfaceC1083m0) g.a.f8386a.c(InterfaceC1083m0.class);
        if (interfaceC1083m0 != null) {
            c2882b.f23675x = interfaceC1083m0.getRecordSpeed();
            c2882b.f23676y = interfaceC1083m0.getTotalRecordingTime();
            c2882b.f23674w = interfaceC1083m0.getStartRecordingTime();
        }
        ValueAnimator valueAnimator2 = c2882b.f23653V;
        if (valueAnimator2 == null || !valueAnimator2.isPaused()) {
            return;
        }
        c2882b.f23653V.resume();
    }

    @Override // android.view.View
    public final boolean performClick() {
        C0628t2 c0628t2 = C0628t2.f402f;
        if (!c0628t2.d && !c0628t2.e) {
            return super.performClick();
        }
        super.performClick();
        a aVar = this.f15978g0;
        aVar.removeCallbacksAndMessages(null);
        aVar.sendEmptyMessage(1);
        return true;
    }

    public final void q(boolean z4) {
        Log.d("CameraSnapView", A.O.b("setSnapNumVisible ", z4), new Object[0]);
        C2882b c2882b = this.d;
        if (c2882b != null && z4) {
            l5.p pVar = c2882b.f23658f;
            pVar.f23718S = pVar.f23719T;
            pVar.f23720U = 255;
            pVar.f23716Q = null;
            pVar.h();
            c2882b.invalidateSelf();
        }
        if (z4) {
            return;
        }
        this.f15992n0 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(boolean z4, boolean z7) {
        int i10 = this.e;
        if (i10 == 187 || i10 == 191) {
            C2882b c2882b = this.d;
            if (z4) {
                c2882b.d.e(77);
                c2882b.d.i(77);
                c2882b.f23658f.p(77);
                c2882b.f23658f.r(77);
            } else {
                c2882b.d.e(255);
                c2882b.f23658f.p(255);
                if (z7) {
                    c2882b.f23658f.r(255);
                    c2882b.d.i(255);
                }
            }
            c2882b.invalidateSelf();
        } else if (i10 != 203) {
            if (i10 != 208) {
                return;
            }
            C2882b c2882b2 = this.d;
            if (z4) {
            }
            c2882b2.invalidateSelf();
        }
        setSnapClickEnable(z4);
    }

    @JacocoIgnore(ignore = false, key = "isSupportFeatureVlogProMode", type = 0)
    public final void s() {
        C2882b c2882b = this.d;
        l5.w wVar = c2882b.d;
        float f10 = wVar.f22354m;
        int i10 = wVar.f22355n;
        int i11 = wVar.f22356o;
        float f11 = wVar.f22357p;
        l5.q qVar = c2882b.f23659g;
        qVar.l(f10, f11, i10, i11);
        qVar.h();
        l5.u uVar = new l5.u(qVar);
        uVar.b = 1.0f;
        uVar.f23769c = 0.75f;
        uVar.f23770f = 0.12f;
        Paint paint = new Paint();
        uVar.f23774j = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(qVar.f22355n);
        uVar.d = new RectF();
        uVar.e = new RectF();
        uVar.f23775k = C3294f.b(0.364f);
        qVar.f23735N = uVar;
        qVar.e = 0;
    }

    public void setCancelRespond(boolean z4) {
        this.f15986k0 = z4;
    }

    public void setCinematicDollyZoomSnapEnable(boolean z4) {
        setSnapClickEnable(z4);
        C2882b c2882b = this.d;
        if (z4) {
            c2882b.d.e(77);
            c2882b.f23658f.r(77);
            c2882b.d.i(255);
            c2882b.f23658f.r(255);
        } else {
            c2882b.d.e(255);
            c2882b.f23658f.r(255);
            c2882b.d.i(77);
            c2882b.f23658f.r(77);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        c2882b.f23665m = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(400L).setInterpolator(new Ui.f());
        c2882b.f23665m.addUpdateListener(new N0.a(c2882b, 4));
        c2882b.f23665m.addListener(new C2887g(c2882b, z4));
        c2882b.f23665m.start();
    }

    @JacocoForceIgnore
    public void setDurationText(String str) {
        C2882b c2882b = this.d;
        if (c2882b != null) {
            c2882b.f23659g.L = str;
            c2882b.invalidateSelf();
        }
    }

    public void setParameters(f0.v0 v0Var) {
        this.f15981i = v0Var;
        this.f15982i0 = 0L;
        this.e = v0Var.f21978a;
        this.f15976f0 = this.f15974e0 && Z.a.f().O() && com.android.camera.data.data.o.i0(this.e);
        C2882b c2882b = this.d;
        if (c2882b == null) {
            C2882b c2882b2 = new C2882b(getContext());
            this.d = c2882b2;
            c2882b2.f23656a = this.f15993o;
            c2882b2.invalidateSelf();
            this.d.setCallback(this);
            C2882b c2882b3 = this.d;
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.Z6();
            c2882b3.getClass();
            this.d.j(v0Var);
        } else {
            c2882b.f23657c.d();
            c2882b.d.d();
            c2882b.e.d();
            c2882b.f23658f.d();
            c2882b.f23659g.d();
            c2882b.f23660h.h();
            c2882b.f23661i.d();
            if (v0Var.b) {
                this.d.i(v0Var);
                this.d.q();
            } else {
                this.d.j(v0Var);
                if (getVisibility() == 0) {
                    invalidate();
                }
            }
        }
        this.f15979h = 600;
        g();
    }

    @Override // android.view.View
    public void setRotation(float f10) {
        this.f15993o = f10;
        C2882b c2882b = this.d;
        if (c2882b != null) {
            c2882b.f23656a = f10;
            c2882b.invalidateSelf();
        }
    }

    public void setSegmentRatios(List<Float> list) {
        C2882b c2882b = this.d;
        c2882b.f23657c.o();
        c2882b.f23657c.p(true);
        l5.r rVar = c2882b.f23657c;
        rVar.f23741O = 0;
        ArrayList arrayList = rVar.L;
        if (arrayList == null) {
            rVar.L = new ArrayList();
        } else if (!arrayList.isEmpty()) {
            rVar.L.clear();
        }
        rVar.f22345a = ((Float) H2.g(1, list)).floatValue();
        rVar.f22346c = true;
        rVar.L.addAll(list);
        c2882b.invalidateSelf();
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [com.android.camera.ui.h] */
    public void setSnapClickEnable(boolean z4) {
        Log.d("CameraSnapView", A.O.b("setClickEnable: ", z4), new Object[0]);
        this.f15968a = z4;
        if (!z4) {
            this.f16000s = Boolean.FALSE;
            n();
            this.f15978g0.removeCallbacksAndMessages(null);
        } else {
            this.f16000s = this.f15975f.canMultiCaptureByStableCondition();
            if (this.f15985k == null) {
                this.f15985k = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.android.camera.ui.h
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        Rect rect = CameraSnapView.f15965r0;
                        CameraSnapView cameraSnapView = this.f16917a;
                        cameraSnapView.getClass();
                        Rect rect2 = new Rect();
                        cameraSnapView.getGlobalVisibleRect(rect2);
                        CameraSnapView.b bVar = cameraSnapView.f15991n;
                        if (bVar != null) {
                            ((FragmentBottomAction) bVar).zh(rect2);
                        }
                        cameraSnapView.f15973d0 = (int) (Math.min(cameraSnapView.b, cameraSnapView.f15971c) * 0.4688f);
                    }
                };
                getViewTreeObserver().addOnGlobalLayoutListener(this.f15985k);
            }
        }
    }

    public void setSnapListener(j0 j0Var) {
        this.f15975f = j0Var;
    }

    public void setSnapNumValue(int i10) {
        C2882b c2882b = this.d;
        if (c2882b != null) {
            c2882b.f23658f.f23716Q = String.valueOf(i10);
            c2882b.invalidateSelf();
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoSky", type = 0)
    public void setSpecificProgress(@IntRange(from = 0, to = 100) int i10) {
        C2882b c2882b = this.d;
        l5.r rVar = c2882b.f23657c;
        rVar.b = true;
        rVar.f22345a = Math.round((i10 / 100.0f) * 360.0f);
        c2882b.invalidateSelf();
    }

    public void setSuspendShutterListener(b bVar) {
        this.f15991n = bVar;
    }

    public final void t(U1.b bVar) {
        C2882b c2882b = this.d;
        if (c2882b != null) {
            c2882b.y(bVar);
        }
    }

    public final void u(int i10) {
        C2882b c2882b = this.d;
        l5.q qVar = c2882b.f23659g;
        qVar.e(255);
        qVar.i(255);
        qVar.e = 0;
        c2882b.d.f23786Q = true;
        qVar.p(c2882b.f23664l, i10);
        c2882b.invalidateSelf();
    }
}
