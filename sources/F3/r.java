package F3;

import A.C0535a3;
import A.C0561g;
import A.C0576j;
import A.C0581k;
import A.C0594m2;
import A.C0628t2;
import A.E0;
import A.G;
import A.G0;
import A.N;
import A.O;
import A.Q;
import A.T2;
import A3.K0;
import P5.C0996g;
import P5.C0998h;
import P9.B;
import S3.g;
import V1.A;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1073h0;
import V3.InterfaceC1087o0;
import V3.c1;
import V9.a;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.MainThread;
import androidx.core.math.MathUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.L;
import com.android.camera.module.loader.camera2.FocusTask;
import com.android.camera.saliencychecker.SaliencyChecker;
import com.android.camera.saliencychecker.data.SaliencyInitInputObject;
import com.android.camera.saliencychecker.data.SaliencyProcessInputObject;
import com.android.camera.saliencychecker.data.SaliencyProcessOutputObject;
import com.android.camera.saliencychecker.data.SaliencyProcessRect;
import com.google.android.exoplayer2.C;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.onetrack.util.ae;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import j6.C2797b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Optional;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends T2 implements s {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static int f2704Y = 5000;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final WeakReference<b> f2705A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f2706B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f2707C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f2709E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public RectF f2710F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f2711G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f2712H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f2713I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f2714J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public SaliencyProcessInputObject f2715K;
    public int L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f2716M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public Rect f2717N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public Rect f2718O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final Point f2719P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final Point f2720Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public ObservableEmitter<FocusTask> f2721R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final Disposable f2722S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f2723T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f2724U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final boolean f2725V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f2726W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public byte[] f2727X;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f2729r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2730s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2731t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2732u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2733v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f2734w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f2735x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final c f2737z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Object f2728q = new Object();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2736y = -1;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f2708D = -1;

    public class a implements Consumer<FocusTask> {
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // io.reactivex.functions.Consumer
        public final void accept(FocusTask focusTask) throws Exception {
            int i10;
            FocusTask focusTask2 = focusTask;
            synchronized (r.this.f2728q) {
                try {
                    if (r.this.f2723T) {
                        return;
                    }
                    LogU.i("FocusManager", "focusResult: getFocusTrigger=" + focusTask2.f15663a + ", isSuccess=" + focusTask2.d + ", isFocusing=" + focusTask2.d() + ", mState=" + r.this.f161j);
                    if (!((Boolean) InterfaceC1065d0.impl().map(new C0561g(21)).orElse(Boolean.FALSE)).booleanValue()) {
                        Log.d("FocusManager", "accept: basic ui is not loaded", new Object[0]);
                        return;
                    }
                    int i11 = focusTask2.f15663a;
                    int i12 = 4;
                    if (i11 != 2 && i11 != 3) {
                        if (i11 == 4) {
                            r rVar = r.this;
                            int i13 = rVar.f161j;
                            if (i13 == 2 || rVar.f2707C) {
                                rVar.f2707C = false;
                                rVar.s(3);
                                r rVar2 = r.this;
                                rVar2.getClass();
                                rVar2.v();
                                r.this.f2737z.removeMessages(1);
                                r.this.f2737z.removeMessages(3);
                                r rVar3 = r.this;
                                rVar3.f160i = true;
                                if (rVar3.f2706B) {
                                    rVar3.p(i13, 3);
                                    r.this.n();
                                } else {
                                    rVar3.g();
                                }
                            } else {
                                rVar.s(5);
                                r rVar4 = r.this;
                                rVar4.getClass();
                                rVar4.f160i = true;
                            }
                            r.d(r.this, focusTask2);
                            return;
                        }
                        r rVar5 = r.this;
                        int i14 = rVar5.f161j;
                        if (i14 == 2) {
                            if (focusTask2.d) {
                                rVar5.s(3);
                                r.this.getClass();
                                i12 = 3;
                            } else {
                                rVar5.s(4);
                                r.this.getClass();
                            }
                            r.this.v();
                            r.this.f2737z.removeMessages(1);
                            r.this.f2737z.removeMessages(3);
                            r rVar6 = r.this;
                            rVar6.f160i = true;
                            if (rVar6.f2706B) {
                                rVar6.p(2, i12);
                                r.this.n();
                            } else {
                                rVar6.g();
                            }
                            r.d(r.this, focusTask2);
                            return;
                        }
                        if (i14 == 1 || i14 == 5) {
                            boolean z4 = focusTask2.d;
                            if (z4) {
                                rVar5.s(3);
                                r.this.getClass();
                            } else if (z4 && focusTask2.f15667h) {
                                rVar5.s(3);
                                r.this.getClass();
                            } else {
                                rVar5.s(4);
                                r.this.getClass();
                            }
                            r.this.v();
                            r.this.f2737z.removeMessages(1);
                            r.this.f2737z.removeMessages(3);
                            r rVar7 = r.this;
                            rVar7.f160i = true;
                            r.d(rVar7, focusTask2);
                            return;
                        }
                        return;
                    }
                    Log.d("FocusManager", "accept: mState=" + r.this.f161j, new Object[0]);
                    r rVar8 = r.this;
                    rVar8.getClass();
                    boolean zD = focusTask2.d();
                    boolean z7 = focusTask2.d;
                    if (!rVar8.b) {
                        Log.d("FocusManager", "onAutoFocusMoving", new Object[0]);
                        return;
                    }
                    InterfaceC1087o0 interfaceC1087o0A = InterfaceC1087o0.a();
                    b bVar = rVar8.f2705A.get();
                    boolean z10 = !focusTask2.f15666g && (bVar == null || bVar.showFocusViewWhenCaf());
                    if (interfaceC1087o0A != null && interfaceC1087o0A.Ne()) {
                        interfaceC1087o0A.Ze(3);
                        z10 = false;
                    }
                    Log.d("FocusManager", "onAutoFocusMoving: mode=" + rVar8.getFocusMode() + " show=" + z10, new Object[0]);
                    if (rVar8.f2717N != null || 1 == rVar8.getFocusMode()) {
                        return;
                    }
                    if (interfaceC1087o0A != null) {
                        interfaceC1087o0A.w9(false);
                    }
                    c cVar = rVar8.f2737z;
                    if (zD) {
                        if (rVar8.f161j != 2) {
                            rVar8.s(1);
                            cVar.removeMessages(0);
                            cVar.removeMessages(1);
                            cVar.sendEmptyMessageDelayed(1, (!rVar8.f2724U || 4 == rVar8.getFocusMode()) ? 2000 : r.f2704Y);
                            cVar.removeMessages(3);
                            boolean z11 = C3593b.f29847h;
                            cVar.sendEmptyMessageDelayed(3, C3593b.C0436b.f29857a.e.t());
                        }
                        Log.v("FocusManager", "Camera KPI: CAF start");
                        rVar8.f2735x = System.currentTimeMillis();
                        if (!z10 || interfaceC1087o0A == null) {
                            return;
                        }
                        interfaceC1087o0A.Yc(2, 1, r.f2704Y);
                        interfaceC1087o0A.u3();
                        return;
                    }
                    int i15 = rVar8.f161j;
                    Log.v("FocusManager", Q.d(System.currentTimeMillis(), rVar8.f2735x, new StringBuilder("Camera KPI: CAF stop: Focus time: ")));
                    if (z7) {
                        rVar8.s(3);
                    } else {
                        rVar8.s(4);
                    }
                    cVar.removeMessages(0);
                    cVar.removeMessages(1);
                    cVar.removeMessages(3);
                    if (!z10 || interfaceC1087o0A == null) {
                        i10 = 2;
                    } else {
                        i10 = 2;
                        interfaceC1087o0A.Yc(2, z7 ? 2 : 3, -1);
                    }
                    if (i15 == i10) {
                        rVar8.s(3);
                        if (!rVar8.f2706B) {
                            rVar8.g();
                        } else {
                            rVar8.p(i10, 3);
                            rVar8.n();
                        }
                    }
                } finally {
                }
            }
        }
    }

    public interface b {
        void cancelFocus(boolean z4);

        int getFocusMode();

        boolean multiCapture();

        @JacocoForceIgnore
        default void notifyFocusAreaUpdate(boolean z4) {
        }

        default void onFocusReset() {
        }

        @JacocoForceIgnore
        default void onFocusSnapCanceled() {
        }

        boolean onWaitingFocusFinished();

        @JacocoForceIgnore
        default boolean onWaitingFocusFinishedFailed() {
            return false;
        }

        boolean shouldCaptureDirectly();

        @JacocoForceIgnore
        default boolean showFocusViewWhenCaf() {
            return true;
        }

        void startFocus();
    }

    public class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            r rVar = r.this;
            if (i10 != 0) {
                if (i10 != 1) {
                    return;
                }
                Log.d("FocusManager", "handleMessage:  reset touch focus trigger by  ".concat(message.arg2 == 5 ? "LOCK" : "TIMEOUT"), new Object[0]);
                rVar.p0(new FocusTask(message.arg2 != 5 ? 4 : 1));
                if (message.arg2 == 5) {
                    rVar.B0();
                    return;
                }
                return;
            }
            InterfaceC1087o0.impl().ifPresent(new G0(15));
            b bVar = rVar.f2705A.get();
            if (bVar != null) {
                bVar.onFocusReset();
            }
            if (message.arg1 == 1) {
                rVar.cancelFocus(true);
            } else {
                rVar.B0();
            }
        }
    }

    public r(C0996g c0996g, BaseModule baseModule, boolean z4, Looper looper, boolean z7) {
        boolean z10 = false;
        a aVar = new a();
        if (Z.a.f().g("pref_camera_touch_focus_delay_key", false)) {
            f2704Y = ae.d;
        }
        Z.a.i().f21959z = 0;
        this.f2737z = new c(looper);
        O0(c0996g);
        this.f2705A = new WeakReference<>(baseModule);
        this.f159h = z4;
        c();
        this.f2713I = z7;
        this.f2719P = new Point();
        this.f2720Q = new Point();
        e0.q qVarF = Z.a.f();
        if (qVarF.B(qVarF.f21573r) == 163 && f.T().f2680a.y()) {
            z10 = true;
        }
        this.f2725V = z10;
        this.f2722S = Observable.create(new q(this)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(aVar);
    }

    public static void d(r rVar, FocusTask focusTask) {
        rVar.getClass();
        final long jC = focusTask.c();
        if (jC > 0) {
            Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new Runnable() { // from class: F3.p
                @Override // java.lang.Runnable
                public final void run() {
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_camera_performance";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    iVar.c(Long.valueOf(jC), "attr_cost_time");
                    iVar.b(new Jb.a());
                    iVar.d();
                }
            });
        }
    }

    @Override // F3.s
    public final Rect A0(int i10, Rect rect, Rect rect2, int i11) {
        k(this.f165n, this.f166o, i10, i11, this.d, this.e);
        return f(this.f2717N, rect, rect2);
    }

    @Override // F3.s
    public final void B0() {
        cancelFocus(o());
    }

    @Override // F3.s
    public final byte[] D0() {
        return this.f2727X;
    }

    @Override // F3.s
    public final void E0(int i10) {
        if (this.b) {
            Locale locale = Locale.ENGLISH;
            LogK.i("FocusManager", "doSnap mState = " + this.f161j + ", fromWhat = " + i10);
            boolean z4 = i10 == 4;
            this.f2707C = z4;
            if (z4) {
                return;
            }
            int i11 = this.f161j;
            if (i11 == 3 || i11 == 4 || i11 == 5 || !o()) {
                g();
                return;
            }
            int i12 = this.f161j;
            if (i12 != 1) {
                if (i12 == 0) {
                    g();
                }
            } else {
                b bVar = this.f2705A.get();
                if (bVar == null || !bVar.shouldCaptureDirectly()) {
                    s(2);
                } else {
                    g();
                }
            }
        }
    }

    @Override // F3.s
    public final int F0() {
        return this.f163l;
    }

    @Override // F3.s
    public final boolean G0() {
        return this.f161j == 2;
    }

    @Override // F3.s
    public final boolean H0() {
        if (!e0()) {
            return true;
        }
        s(2);
        return false;
    }

    @Override // F3.s
    public final void I0(int i10) {
        if (this.b) {
            this.f2717N = null;
            this.f2718O = null;
            this.f160i = false;
            InterfaceC1087o0 interfaceC1087o0A = InterfaceC1087o0.a();
            if (interfaceC1087o0A != null) {
                interfaceC1087o0A.Ze(i10);
            }
        }
    }

    @Override // F3.s
    public final void J0(Rect rect, boolean z4) {
        if (Q0() && !z4) {
            b bVar = this.f2705A.get();
            if (bVar != null) {
                bVar.onFocusReset();
            }
            if (com.android.camera.data.data.o.S()) {
                a.c.f9023t.a();
            }
            t(2);
        } else if (z4) {
            if (com.android.camera.data.data.o.S()) {
                a.c.f9023t.b(true);
            }
            t(0);
            c cVar = this.f2737z;
            if (!cVar.hasMessages(0)) {
                cVar.sendEmptyMessage(0);
            }
        }
        InterfaceC1087o0.impl().ifPresent(new K0(z4, rect, 1));
    }

    @Override // F3.s
    public final void K0() {
        int i10;
        int i11;
        if (this.b) {
            int focusMode = getFocusMode();
            boolean z4 = (1 == focusMode || 2 == focusMode) ? false : true;
            LogK.v("FocusManager", "prepareCapture: false|2|" + focusMode);
            boolean z7 = 4 == focusMode;
            if (!this.b || (i10 = this.f161j) == 2 || i10 == 1 || !o() || z7 || !z4 || (i11 = this.f161j) == 3 || i11 == 4) {
                return;
            }
            InterfaceC1087o0 interfaceC1087o0A = InterfaceC1087o0.a();
            if (interfaceC1087o0A == null || !interfaceC1087o0A.Ne()) {
                r();
                u(0);
                return;
            }
            InterfaceC1087o0 interfaceC1087o0A2 = InterfaceC1087o0.a();
            int focusMode2 = getFocusMode();
            if (1 == focusMode2 || 2 == focusMode2) {
                if (interfaceC1087o0A2 == null || 2 != interfaceC1087o0A2.y9()) {
                    RectF rectFAg = interfaceC1087o0A2 != null ? interfaceC1087o0A2.ag(interfaceC1087o0A2.y9()) : null;
                    if (rectFAg == null || rectFAg.isEmpty()) {
                        return;
                    }
                    RectF rectF = this.f2710F;
                    if (rectF != null && this.f2708D == 1 && Math.abs(rectFAg.left - rectF.left) < 80.0f) {
                        float f10 = rectFAg.right - rectFAg.left;
                        RectF rectF2 = this.f2710F;
                        if (Math.abs(f10 - (rectF2.right - rectF2.left)) < 80.0f) {
                            return;
                        }
                    }
                    this.f2710F = rectFAg;
                    h((int) ((rectFAg.left + rectFAg.right) / 2.0f), (int) ((rectFAg.top + rectFAg.bottom) / 2.0f), 1, false);
                }
            }
        }
    }

    @Override // F3.s
    public final boolean L0() {
        c cVar = this.f2737z;
        return cVar.hasMessages(0) || cVar.hasMessages(1) || this.f160i;
    }

    @Override // F3.s
    public final void M0() {
        c cVar = this.f2737z;
        cVar.removeMessages(0);
        cVar.removeMessages(1);
        cVar.removeMessages(3);
    }

    @Override // F3.s
    @JacocoForceIgnore
    public final void N0() {
        b bVar = this.f2705A.get();
        if (bVar != null) {
            bVar.notifyFocusAreaUpdate(false);
        }
    }

    @Override // F3.s
    public final void O0(C0996g c0996g) {
        boolean z4 = false;
        if (c0996g == null) {
            Log.d("FocusManager", "setCharacteristics got null CameraCapabilities!", new Object[0]);
            return;
        }
        this.f2730s = C0998h.w0(c0996g);
        this.f2731t = C0998h.v0(c0996g);
        if (!C0998h.u0(c0996g)) {
            C0998h.x0(c0996g);
        }
        int[] iArrY = c0996g.Y();
        if (iArrY != null && iArrY.length > 0) {
            this.f2729r = new ArrayList();
            for (int i10 : iArrY) {
                this.f2729r.add(Integer.valueOf(i10));
            }
        }
        this.f156c = C0998h.d(c0996g);
        if (!this.f2730s && this.f2731t && C0998h.u0(c0996g)) {
            z4 = true;
        }
        this.f2732u = z4;
    }

    @Override // F3.s
    public final void P0() {
        this.f2737z.sendEmptyMessage(0);
    }

    @Override // F3.s
    public final boolean Q0() {
        return this.f162k == 1;
    }

    @Override // F3.s
    public final void R0(byte[] bArr) {
        this.f2727X = bArr;
    }

    @Override // F3.s
    public final void S0() {
        RectF rectFAg;
        if (o() && this.b && this.f161j != 2) {
            InterfaceC1087o0 interfaceC1087o0A = InterfaceC1087o0.a();
            boolean zL0 = L0();
            WeakReference<b> weakReference = this.f2705A;
            int i10 = 1;
            if (zL0) {
                b bVar = weakReference.get();
                if (bVar != null) {
                    bVar.cancelFocus(false);
                }
                if (interfaceC1087o0A != null) {
                    interfaceC1087o0A.Ze(2);
                }
                s(0);
                this.f160i = false;
                c cVar = this.f2737z;
                cVar.removeMessages(0);
                cVar.removeMessages(1);
                cVar.removeMessages(3);
            }
            InterfaceC1087o0 interfaceC1087o0A2 = InterfaceC1087o0.a();
            if (interfaceC1087o0A2 == null || !interfaceC1087o0A2.Ne() || (rectFAg = interfaceC1087o0A2.ag(interfaceC1087o0A2.y9())) == null) {
                r();
                i10 = 4;
            } else {
                this.f2710F = rectFAg;
                k((int) rectFAg.width(), (int) rectFAg.height(), (int) ((rectFAg.left + rectFAg.right) / 2.0f), (int) ((rectFAg.top + rectFAg.bottom) / 2.0f), this.d, this.e);
                if (interfaceC1087o0A != null) {
                    interfaceC1087o0A.Ze(9);
                }
            }
            this.f2733v = false;
            b bVar2 = weakReference.get();
            if (bVar2 != null) {
                bVar2.notifyFocusAreaUpdate(false);
            }
            u(i10);
        }
    }

    @Override // F3.s
    public final boolean T0() {
        int i10 = this.f2708D;
        return i10 == -1 || i10 == 0;
    }

    @Override // F3.s
    public final void Z(int i10, int i11) {
        if (this.d == i10 && this.e == i11) {
            return;
        }
        this.d = i10;
        this.e = i11;
        Log.d("FocusManager", "setPreviewSize: " + this.d + "x" + this.e, new Object[0]);
        c();
    }

    @Override // F3.s
    public final boolean a() {
        return this.f2730s;
    }

    @Override // F3.s
    public final int a0(int i10) {
        ArrayList arrayList;
        if (i10 == -1) {
            Log.e("FocusManager", "setFocusMode: null focus mode", new Throwable());
            return -1;
        }
        if (i10 == 1 || (arrayList = this.f2729r) == null || !arrayList.contains(Integer.valueOf(i10))) {
            this.f2736y = 1;
        } else {
            this.f2736y = i10;
        }
        int i11 = this.f2736y;
        if (4 == i11 || 3 == i11) {
            this.f2708D = -1;
        }
        return i11;
    }

    @Override // F3.s
    public final MeteringRectangle[] b0(int i10, Rect rect, Rect rect2, int i11) {
        return t0(i10, i11, rect, rect2, false, false);
    }

    @Override // F3.s
    @JacocoIgnore(ignore = false, key = "isSupportAFSaliencyCheck", type = 0)
    public final void c0(int i10, int i11) {
        this.L = Math.min(i10, i11);
        this.f2716M = Math.max(i10, i11);
        SaliencyInitInputObject saliencyInitInputObject = new SaliencyInitInputObject();
        double d = ((double) this.L) / ((double) this.d);
        saliencyInitInputObject.setRatio(d);
        saliencyInitInputObject.setImgWidth(this.L);
        saliencyInitInputObject.setImgHeight(this.f2716M);
        int iFloor = (int) Math.floor(((double) this.f165n) * d);
        int iFloor2 = (int) Math.floor(((double) this.f166o) * d);
        saliencyInitInputObject.setDefaultBoxHeight(iFloor);
        saliencyInitInputObject.setDefaultBoxWidth(iFloor2);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        saliencyInitInputObject.setAssetPath(B.g(-1898253120, "\uf4ef\uf4af\uf4a4\uf4ad\uf4ef\uf4a5\uf4b4\uf4a3\uf4ef\uf4a3\uf4a1\uf4ad\uf4a5\uf4b2\uf4a1"));
        saliencyInitInputObject.setAdspPath(SaliencyChecker.ADSP_PATH);
        Log.d("FocusManager", "initSaliencyChecker: saliencyInitInputObject = " + saliencyInitInputObject, new Object[0]);
        SaliencyChecker.getInstance().init(saliencyInitInputObject);
    }

    @Override // F3.s
    public final void cancelFocus(boolean z4) {
        A.i("cancelFocus: E, resetFocusMode=", "FocusManager", z4);
        g.a.f8386a.d(InterfaceC1073h0.class).ifPresent(new G(18));
        WeakReference<b> weakReference = this.f2705A;
        a0(((Integer) Optional.ofNullable(weakReference).map(new C0581k(4)).map(new C0576j(5)).orElse(4)).intValue());
        I0(2);
        b bVar = weakReference.get();
        Log.d("FocusManager", "cancelFocus: needAutoFocusCall()=" + o(), new Object[0]);
        if (o() || z4) {
            if (bVar != null) {
                bVar.cancelFocus(z4);
            }
        } else if (bVar != null) {
            bVar.notifyFocusAreaUpdate(false);
        }
        if (2 != this.f161j) {
            s(0);
        } else {
            Log.e("FocusManager", "cancelFocus: waiting focus timeout!", new Object[0]);
            s(0);
            if (bVar != null) {
                bVar.onWaitingFocusFinishedFailed();
            }
        }
        v();
        this.f2714J = false;
        this.f160i = false;
        c cVar = this.f2737z;
        cVar.removeMessages(0);
        cVar.removeMessages(1);
        cVar.removeMessages(3);
        LogU.i("FocusManager", "cancelFocus: X");
    }

    @Override // F3.s
    public final void d0() {
        if (m() || this.f2733v) {
            return;
        }
        this.f2717N = null;
        this.f2718O = null;
        s(0);
        this.f160i = false;
        c cVar = this.f2737z;
        if (cVar.hasMessages(0)) {
            return;
        }
        cVar.sendEmptyMessage(0);
    }

    @Override // F3.s
    public final void destroy() {
        synchronized (this.f2728q) {
            this.f2723T = true;
        }
        M0();
        this.f2722S.dispose();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        if (C3593b.f29848i) {
            SaliencyChecker.getInstance().destroy();
            this.f2727X = null;
            this.f2715K = null;
        }
    }

    public final MeteringRectangle[] e(Rect rect, Rect rect2, Rect rect3) {
        MeteringRectangle meteringRectangle;
        Rect rectF = f(rect, rect2, rect3);
        try {
            meteringRectangle = C0535a3.f(rectF.left, rectF.top, rectF.width(), rectF.height());
        } catch (Exception unused) {
            meteringRectangle = new MeteringRectangle(rectF, 1);
        }
        return new MeteringRectangle[]{meteringRectangle};
    }

    @Override // F3.s
    public final boolean e0() {
        int i10 = this.f161j;
        return i10 == 1 || i10 == 2;
    }

    public final Rect f(Rect rect, Rect rect2, Rect rect3) {
        RectF rectF = new RectF(rect);
        this.f155a.mapRect(rectF);
        Matrix matrix = new Matrix();
        matrix.postTranslate(rect3.width() / 2.0f, rect3.height() / 2.0f);
        matrix.mapRect(rectF);
        float fWidth = rect2.width() / rect3.width();
        float fHeight = rect2.height() / rect3.height();
        float f10 = rectF.left * fWidth;
        float f11 = rect2.left;
        rectF.left = f10 + f11;
        float f12 = rectF.top * fHeight;
        float f13 = rect2.top;
        rectF.top = f12 + f13;
        rectF.right = (rectF.right * fWidth) + f11;
        rectF.bottom = (rectF.bottom * fHeight) + f13;
        Rect rect4 = new Rect();
        rectF.round(rect4);
        rect4.left = MathUtils.clamp(rect4.left, rect2.left, rect2.right);
        rect4.top = MathUtils.clamp(rect4.top, rect2.top, rect2.bottom);
        rect4.right = MathUtils.clamp(rect4.right, rect2.left, rect2.right);
        rect4.bottom = MathUtils.clamp(rect4.bottom, rect2.top, rect2.bottom);
        Log.e("testRect:", rect4.left + " | " + rect4.top + " | " + rect4.right + " | " + rect4.bottom, new Object[0]);
        return rect4;
    }

    public final void g() {
        b bVar = this.f2705A.get();
        if (bVar != null) {
            if (bVar.onWaitingFocusFinished()) {
                this.f2706B = false;
                this.f2737z.removeMessages(0);
            } else {
                bVar.onWaitingFocusFinishedFailed();
                L3.l.g().b(L3.a.f4702s0);
            }
        }
    }

    @Override // F3.s
    public final boolean g0() {
        return this.f162k == 2;
    }

    @Override // F3.s
    public final int getFocusMode() {
        if (this.f2736y == -1) {
            this.f2736y = ((Integer) Optional.ofNullable(this.f2705A).map(new C0581k(4)).map(new C0576j(5)).orElse(4)).intValue();
        }
        Log.d("FocusManager", "getFocusMode=" + this.f2736y, new Object[0]);
        return this.f2736y;
    }

    public final void h(int i10, int i11, int i12, boolean z4) {
        String str;
        if (!this.b || this.f161j == 2) {
            return;
        }
        Z.a.i().f21959z++;
        this.f2711G = i12;
        this.f2712H = z4;
        if (L0()) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.g5()) {
                cancelFocus(false);
            } else {
                this.f160i = false;
                c cVar = this.f2737z;
                cVar.removeMessages(0);
                cVar.removeMessages(1);
                cVar.removeMessages(3);
            }
        }
        StringBuilder sb2 = new StringBuilder("initializeParameters default focus area w*h=");
        int i13 = this.f165n;
        Log.d("FocusManager", O.c(sb2, i13, i13, "x"), new Object[0]);
        boolean zJ = L.j();
        Point point = this.f2720Q;
        if (zJ) {
            Point point2 = this.f2719P;
            point.x = i10;
            point2.x = i10;
            point.y = i11;
            point2.y = i11;
        }
        if (this.f2730s && !z4) {
            k(this.f165n, this.f166o, i10, i11, this.d, this.e);
        }
        if (this.f2731t) {
            int i14 = this.d;
            int i15 = this.e;
            InterfaceC1087o0 interfaceC1087o0A = InterfaceC1087o0.a();
            if (i12 != 1 || interfaceC1087o0A == null || interfaceC1087o0A.F9()) {
                if (this.f2718O == null) {
                    this.f2718O = new Rect();
                }
                point.x = i10;
                point.y = i11;
                str = "FocusManager";
                b(this.f165n, this.f166o, 1.8f, i10, i11, i14, i15, this.f2718O);
                Log.d(str, "initializeMeteringAreas mCameraMeteringArea=" + this.f2718O.toString(), new Object[0]);
            } else {
                this.f2718O = null;
                str = "FocusManager";
            }
        } else {
            str = "FocusManager";
        }
        InterfaceC1087o0 interfaceC1087o0A2 = InterfaceC1087o0.a();
        if (interfaceC1087o0A2 != null) {
            interfaceC1087o0A2.b8(1, i10, i11);
        }
        L3.l.g().m("touch_2_af_lock");
        boolean z10 = i12 == 3 && this.f2713I && SaliencyChecker.getInstance().hasInit();
        b bVar = this.f2705A.get();
        if (bVar != null) {
            bVar.notifyFocusAreaUpdate(z10);
        }
        if (bVar == null || !z10) {
            Log.d(str, "not isAFSaliencyCheck, focusPointAfter", new Object[0]);
            i();
        }
    }

    @Override // F3.s
    public final void h0(boolean z4) {
        this.f2734w = z4;
    }

    public final void i() {
        int i10 = this.f2711G;
        boolean z4 = i10 == 5 && this.f2732u;
        if ((this.f2730s && !this.f2712H) || z4) {
            if (l(i10)) {
                u(this.f2711G);
            }
        } else if (this.f2731t) {
            if (3 == i10 && l(i10)) {
                this.f160i = true;
            }
            int i11 = this.f2711G;
            this.f2708D = i11;
            if (this.f2732u) {
                u(i11);
            } else {
                s(1);
                v();
                s(3);
                v();
            }
            this.f2737z.removeMessages(0);
        }
    }

    @Override // F3.s
    public final boolean i0() {
        return this.f162k == 0;
    }

    public final MeteringRectangle[] j(Rect rect, Rect rect2, boolean z4) {
        Rect rect3 = this.f2717N;
        if (rect3 == null) {
            return null;
        }
        if (z4) {
            q(rect3);
        } else {
            this.f2714J = false;
        }
        return e(this.f2717N, rect, rect2);
    }

    @Override // F3.s
    public final void j0() {
        if (this.b) {
            L3.l.g().b(L3.a.f4702s0);
            int i10 = this.f161j;
            if (i10 == 3 || i10 == 4 || i10 == 5 || !o()) {
                n();
                return;
            }
            int i11 = this.f161j;
            if (i11 == 1) {
                s(2);
                this.f2706B = true;
            } else if (i11 == 0) {
                n();
            } else if (i11 == 2) {
                this.f2706B = true;
            }
        }
    }

    public final void k(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (this.f2717N == null) {
            this.f2717N = new Rect();
        }
        Point point = this.f2719P;
        point.x = i12;
        point.y = i13;
        b(i10, i11, 1.0f, i12, i13, i14, i15, this.f2717N);
        Log.d("FocusManager", "initializeFocusAreas mCameraFocusArea=" + this.f2717N.toString(), new Object[0]);
    }

    @Override // F3.s
    @JacocoForceIgnore
    public final boolean k0() {
        return this.f2708D == 3;
    }

    @JacocoForceIgnore
    public final boolean l(int i10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i11 = this.f2708D;
        long j10 = (i11 == 3 || i11 == 4) ? 5000L : 4000L;
        if (i10 >= 3 || i10 >= i11 || Jg.i.t(jCurrentTimeMillis, this.f2709E, j10)) {
            this.f2709E = System.currentTimeMillis();
            return true;
        }
        if (this.f2708D != 1) {
            return false;
        }
        I0(7);
        return false;
    }

    @Override // F3.s
    public final void l0(boolean z4) {
        this.f2733v = z4;
    }

    public final boolean m() {
        Point point = this.f2720Q;
        if (point.x > 0 && point.y > 0) {
            Point point2 = this.f2719P;
            if (point2.x > 0 && point2.y > 0 && !point2.equals(point)) {
                return true;
            }
        }
        return false;
    }

    @Override // F3.s
    @JacocoIgnore(ignore = false, key = "isSupportAFSaliencyCheck", type = 0)
    public final void m0(int i10, byte[] bArr) {
        if (bArr == null) {
            this.f2715K = null;
            this.f2714J = false;
            return;
        }
        if (this.f2715K == null) {
            this.f2715K = new SaliencyProcessInputObject();
        }
        this.f2715K.setBufferData(bArr);
        this.f2715K.setBufferSize(bArr.length);
        this.f2715K.setImgWidth(this.L);
        this.f2715K.setImgHeight(this.f2716M);
        this.f2715K.setOrientation(i10);
        StringBuilder sb2 = new StringBuilder("setSaliencyCheckerInfo pictureSize=");
        sb2.append(this.L);
        sb2.append("x");
        Log.d("FocusManager", O.c(sb2, this.f2716M, i10, ", orientation="), new Object[0]);
    }

    public final void n() {
        b bVar = this.f2705A.get();
        if (bVar == null || !bVar.multiCapture()) {
            return;
        }
        s(0);
        this.f2706B = false;
        this.f2737z.removeMessages(0);
    }

    @Override // F3.s
    public final MeteringRectangle[] n0(Rect rect, Rect rect2) {
        Rect rect3 = this.f2718O;
        if (rect3 == null) {
            return null;
        }
        return e(rect3, rect, rect2);
    }

    public final boolean o() {
        int focusMode = getFocusMode();
        return (focusMode == 5 || focusMode == 0 || !this.f2730s) ? false : true;
    }

    @Override // F3.s
    public final boolean o0() {
        return this.f2714J;
    }

    @Override // F3.s
    public final void onSingleTapUp(int i10, int i11, boolean z4) {
        A.i("onSingleTapUp isLongPress=", "FocusManager", z4);
        s0(0, false);
        int i12 = z4 ? 5 : 3;
        int focusMode = getFocusMode();
        h(i10, i11, i12, ((focusMode == 5 || focusMode == 0) ? (char) 1 : (char) 2) == 1);
    }

    @JacocoForceIgnore
    public final void p(int i10, int i11) {
        b bVar;
        if (i10 != 2 || i11 == 2 || (bVar = this.f2705A.get()) == null) {
            return;
        }
        Log.d("FocusManager", "notifyMultiSnap", new Object[0]);
        bVar.onFocusSnapCanceled();
    }

    @Override // F3.s
    public final void p0(FocusTask focusTask) {
        if (this.f2722S.isDisposed()) {
            return;
        }
        this.f2721R.onNext(focusTask);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAFSaliencyCheck", type = 0)
    public final void q(Rect rect) {
        SaliencyProcessInputObject saliencyProcessInputObject;
        if (rect == null || (saliencyProcessInputObject = this.f2715K) == null) {
            return;
        }
        double d = ((double) this.L) / ((double) this.d);
        StringBuilder sbJ = N.j("FocusManager", "processSaliencyChecker ratio = " + d, new Object[0], "processSaliencyChecker before: (left=");
        sbJ.append(rect.left);
        sbJ.append(", top=");
        sbJ.append(rect.top);
        sbJ.append(", width=");
        sbJ.append(rect.right - rect.left);
        sbJ.append(", height=");
        sbJ.append(rect.bottom - rect.top);
        sbJ.append(")");
        Log.d("FocusManager", sbJ.toString(), new Object[0]);
        SaliencyProcessRect saliencyProcessRect = new SaliencyProcessRect();
        saliencyProcessRect.setLeft((int) Math.floor(((double) rect.left) * d));
        saliencyProcessRect.setTop((int) Math.floor(((double) rect.top) * d));
        saliencyProcessRect.setWidth((int) Math.floor(((double) (rect.right - rect.left)) * d));
        saliencyProcessRect.setHeight((int) Math.floor(((double) (rect.bottom - rect.top)) * d));
        Log.d("FocusManager", "processSaliencyChecker before ratio: " + saliencyProcessRect.toString(), new Object[0]);
        SaliencyProcessInputObject saliencyProcessInputObject2 = new SaliencyProcessInputObject();
        saliencyProcessInputObject2.setImgFormat(1);
        saliencyProcessInputObject2.setImgWidth(saliencyProcessInputObject.getImgWidth());
        saliencyProcessInputObject2.setImgHeight(saliencyProcessInputObject.getImgHeight());
        saliencyProcessInputObject2.setImgStride(saliencyProcessInputObject.getImgWidth());
        saliencyProcessInputObject2.setOrientation(saliencyProcessInputObject.getOrientation());
        saliencyProcessInputObject2.setBufferSize(saliencyProcessInputObject.getBufferSize());
        saliencyProcessInputObject2.setBufferData(saliencyProcessInputObject.getBufferData());
        saliencyProcessInputObject2.setLeft(saliencyProcessRect.getLeft());
        saliencyProcessInputObject2.setTop(saliencyProcessRect.getTop());
        saliencyProcessInputObject2.setHeight(saliencyProcessRect.getWidth());
        saliencyProcessInputObject2.setWidth(saliencyProcessRect.getHeight());
        Log.d("FocusManager", "processSaliencyChecker input: " + saliencyProcessInputObject2.toString(), new Object[0]);
        SaliencyProcessOutputObject saliencyProcessOutputObject = new SaliencyProcessOutputObject();
        saliencyProcessOutputObject.setBufferSize(saliencyProcessInputObject.getBufferSize());
        saliencyProcessOutputObject.setBufferData(saliencyProcessInputObject.getBufferData());
        boolean zProcess = SaliencyChecker.getInstance().process(saliencyProcessInputObject2, saliencyProcessOutputObject);
        Log.d("FocusManager", "processSaliencyChecker output: " + saliencyProcessOutputObject.toString(), new Object[0]);
        if (zProcess) {
            saliencyProcessRect.setLeft((int) Math.floor(((double) saliencyProcessOutputObject.getLeft()) / d));
            saliencyProcessRect.setTop((int) Math.floor(((double) saliencyProcessOutputObject.getTop()) / d));
            saliencyProcessRect.setWidth((int) Math.floor(((double) saliencyProcessOutputObject.getWidth()) / d));
            saliencyProcessRect.setHeight((int) Math.floor(((double) saliencyProcessOutputObject.getHeight()) / d));
            Log.d("FocusManager", "processSaliencyChecker after ratio: " + saliencyProcessRect.toString(), new Object[0]);
            rect.left = saliencyProcessRect.getLeft();
            rect.top = saliencyProcessRect.getTop();
            rect.right = saliencyProcessRect.getWidth() + saliencyProcessRect.getLeft();
            rect.bottom = saliencyProcessRect.getHeight() + saliencyProcessRect.getTop();
            this.f2714J = saliencyProcessOutputObject.getIsSegmentation() == 1;
        } else {
            this.f2714J = false;
        }
        Log.d("FocusManager", "processSaliencyChecker after: (left=" + rect.left + ", top=" + rect.top + ", width=" + (rect.right - rect.left) + ", height=" + (rect.bottom - rect.top) + "), mIsSaliencyDetected=" + this.f2714J, new Object[0]);
    }

    public final void r() {
        int i10 = this.d;
        int i11 = this.e;
        k(this.f165n, this.f166o, i10 / 2, i11 / 2, i10, i11);
        int i12 = this.d / 2;
        int i13 = this.e / 2;
        InterfaceC1087o0 interfaceC1087o0A = InterfaceC1087o0.a();
        if (interfaceC1087o0A != null) {
            interfaceC1087o0A.b8(5, i12, i13);
        }
    }

    @Override // F3.s
    public final boolean r0() {
        if (!Jg.i.t(System.currentTimeMillis(), this.f2709E, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) || m() || !this.f160i) {
            return false;
        }
        Log.d("FocusManager", "onDeviceKeepMoving", new Object[0]);
        this.f2737z.sendEmptyMessage(0);
        return true;
    }

    public final void s(int i10) {
        C0594m2.k(i10, "setFocusState: ", "FocusManager");
        this.f161j = i10;
    }

    @Override // F3.s
    public final void s0(int i10, boolean z4) {
        t(z4 ? 1 : 0);
        this.f163l = i10;
    }

    public final void t(int i10) {
        C0594m2.k(i10, "setFocusTrackState: ", "FocusManager");
        this.f162k = i10;
    }

    @Override // F3.s
    public final MeteringRectangle[] t0(int i10, int i11, Rect rect, Rect rect2, boolean z4, boolean z7) {
        float f10;
        if (z4) {
            Point point = this.f2719P;
            point.x = i10;
            point.y = i11;
            f10 = 1.0f;
        } else {
            Point point2 = this.f2720Q;
            point2.x = i10;
            point2.y = i11;
            f10 = 1.8f;
        }
        float f11 = f10;
        Rect rect3 = new Rect();
        b(this.f165n, this.f166o, f11, i10, i11, this.d, this.e, rect3);
        if (z4 && z7) {
            q(rect3);
        } else {
            this.f2714J = false;
        }
        return e(rect3, rect, rect2);
    }

    public final void u(int i10) {
        LogU.i("FocusManager", "startFocus: " + i10);
        a0(1);
        b bVar = this.f2705A.get();
        this.f2708D = i10;
        if (bVar != null) {
            bVar.startFocus();
        }
        s(1);
        v();
        c cVar = this.f2737z;
        cVar.removeMessages(0);
        cVar.removeMessages(1);
        Message message = new Message();
        message.what = 1;
        message.arg2 = i10;
        cVar.sendMessageDelayed(message, (!this.f2724U || 4 == getFocusMode()) ? 2000 : f2704Y);
        cVar.removeMessages(3);
        boolean z4 = C3593b.f29847h;
        cVar.sendEmptyMessageDelayed(3, C3593b.C0436b.f29857a.e.t());
    }

    @Override // F3.s
    public final void u0(boolean z4) {
        this.f2724U = z4;
    }

    @MainThread
    public final void v() {
        InterfaceC1087o0 interfaceC1087o0A = InterfaceC1087o0.a();
        if (!this.b || interfaceC1087o0A == null) {
            return;
        }
        InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
        int i10 = 2;
        int iY9 = 1 == this.f2708D ? interfaceC1087o0A.y9() : 2;
        int i11 = this.f161j;
        if (i11 == 0) {
            if (iY9 == 2) {
                interfaceC1087o0A.Ze(7);
                return;
            } else {
                interfaceC1087o0A.l7(iY9);
                return;
            }
        }
        if (i11 == 1 || i11 == 2) {
            interfaceC1087o0A.Yc(iY9, 1, f2704Y);
            return;
        }
        if (i11 != 3) {
            if (i11 != 4) {
                return;
            }
            int i12 = this.f2736y;
            if (4 != i12 && 3 != i12) {
                i10 = 3;
            }
            interfaceC1087o0A.Yc(iY9, i10, -1);
            if (!C0628t2.f402f.d || interfaceC1064dA == null) {
                return;
            }
            interfaceC1064dA.announceForAccessibility(t9.c.accessibility_touch_focus_fail);
            return;
        }
        interfaceC1087o0A.Yc(iY9, 2, -1);
        if (this.f2733v || this.f2734w) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            interfaceC1087o0A.rc();
            c1 c1VarA = c1.a();
            if (c1VarA != null) {
                c1VarA.alertFocusViewDescTip("focus_view_desc", 0, this.f2734w ? t9.c.cinematic_focus_view_bg_tip : t9.c.pref_focus_view_bg_tip, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            }
        }
        if (!C0628t2.f402f.d || interfaceC1064dA == null) {
            return;
        }
        interfaceC1064dA.announceForAccessibility(this.f2733v ? t9.c.accessibility_lock_focus_success : t9.c.accessibility_touch_focus_success);
    }

    @Override // F3.s
    public final void v0(boolean z4) {
        Log.d("FocusManager", O.b("resetFocusState resetFocusMode=", z4), new Object[0]);
        c cVar = this.f2737z;
        if (cVar.hasMessages(0)) {
            return;
        }
        Message messageObtainMessage = cVar.obtainMessage();
        messageObtainMessage.what = 0;
        messageObtainMessage.arg1 = z4 ? 1 : 0;
        cVar.sendMessage(messageObtainMessage);
    }

    @Override // F3.s
    public final void w0(float f10) {
        if (C2797b.f22964G && this.f2725V) {
            boolean z4 = f10 >= Wb.g.d() && f10 <= 10.0f;
            if (this.f2726W != z4) {
                this.f2726W = z4;
                d0();
                InterfaceC1087o0.impl().ifPresent(new E0(this, 3));
            }
        }
    }

    @Override // F3.s
    public final void x0() {
        if (G0()) {
            s(1);
        }
    }

    @Override // F3.s
    public final void y0() {
        s(0);
    }

    @Override // F3.s
    @JacocoIgnore(ignore = false, key = "isSupportAFSaliencyCheck", type = 0)
    public final void z0(boolean z4) {
        this.f2713I = z4;
    }
}
