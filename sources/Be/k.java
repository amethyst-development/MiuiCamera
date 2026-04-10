package Be;

import A.C0589l2;
import A.E2;
import A.O1;
import A.RunnableC0532a0;
import A.RunnableC0578j1;
import A.S2;
import A.S3;
import A.Z;
import A3.R0;
import Ge.a;
import Me.A;
import Me.B;
import Me.C;
import Me.C0951s;
import Me.t;
import Me.u;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.util.Size;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.ui.e0;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.core.MIEGL;
import com.xiaomi.renderengine.log.LogRE;
import e0.q;
import ge.C2648c;
import ge.C2649d;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import javax.microedition.khronos.egl.EGLContext;
import o5.C3085a;
import o5.C3090f;
import o5.C3092h;
import o5.C3093i;
import rc.C3240f;
import rc.RunnableC3235a;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final boolean f1120U = Wb.f.c("camera.debug.dump.preview", false);

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final boolean f1121V = Wb.f.c("cam.app.monitor.fps", true);

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final HandlerThread f1122W = new HandlerThread("PreviewFrameListener", -4);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final u f1123A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ArrayList f1124B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final ArrayList f1125C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final l f1126D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Rect f1127E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final A f1128F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final C0951s f1129G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f1130H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public long f1131I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final AtomicLong f1132J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public volatile boolean f1133K;
    public volatile boolean L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final Se.d f1134M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public De.a f1135N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public De.a f1136O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f1137P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f1138Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final int[] f1139R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f1140S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f1141T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1142a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f1143c = m.f1180a;
    public Ge.k d;
    public Handler e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Ge.c f1144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EGLContext f1145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.opengl.EGLContext f1146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Size f1147i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1148j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Ge.a[] f1149k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Ge.a f1150l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f1151m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile boolean f1152n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public BaseModule.b f1153o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f1154p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Oe.a f1155q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C3093i f1156r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C3085a f1157s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C3092h f1158t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Ge.h f1159u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Ke.a f1160v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Ke.a f1161w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Ce.a f1162x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Ce.b f1163y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Ce.b f1164z;

    public class a implements SurfaceTexture.OnFrameAvailableListener {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x00dd  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0109  */
        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
            int i10;
            S2 s22;
            int i11 = 1;
            LogRE.c("PreviewRenderEngine", "onFrameAvailable start " + surfaceTexture.getTimestamp());
            k kVar = k.this;
            C3093i c3093i = kVar.f1156r;
            C3092h c3092h = kVar.f1158t;
            boolean zDb = false;
            if (k.f1121V && kVar.f1141T) {
                if (!kVar.L) {
                    C2649d c2649d = C2649d.a.f22288a;
                    C2649d.f22286c = 0;
                    C2648c c2648c = c2649d.f22287a;
                    if (c2648c != null) {
                        c2648c.b();
                    }
                    C2648c c2648c2 = c2649d.b;
                    if (c2648c2 != null) {
                        c2648c2.b();
                    }
                }
                C2649d c2649d2 = C2649d.a.f22288a;
                C2649d.f22286c++;
                if (c2649d2.f22287a == null) {
                    c2649d2.f22287a = new C2648c();
                }
                C2648c c2648c3 = c2649d2.f22287a;
                c2648c3.f22283c = C2649d.f22286c;
                c2648c3.a();
            }
            k kVar2 = k.this;
            if (kVar2.e == null || kVar2.f1143c != m.b) {
                Trace.beginSection("RenderEngine::skipFrame_" + k.this.f1143c);
                LogRE.w("PreviewRenderEngine", "skip frame drawing, because gl not ready yet!");
                Trace.endSection();
                return;
            }
            Se.d dVar = kVar2.f1134M;
            synchronized (dVar) {
                i10 = dVar.f8421a;
            }
            if (i10 > 1) {
                Trace.beginSection("RenderEngine::skipFrame_busy");
                LogRE.w("PreviewRenderEngine", "skip frame drawing, because gl handler is busy");
                Trace.endSection();
                return;
            }
            Trace.beginSection("RenderEngine::onFrameAvailable");
            Se.d dVar2 = k.this.f1134M;
            synchronized (dVar2) {
                dVar2.f8421a++;
            }
            RunnableC3235a runnableC3235a = new RunnableC3235a(new f(i11, this, surfaceTexture));
            k kVar3 = k.this;
            if (!kVar3.l(runnableC3235a, 30L)) {
                LogRE.w("PreviewRenderEngine", "startToDraw: updateTexImage timeout!");
            }
            kVar3.k(new Z(this, 2));
            C3085a c3085a = k.this.f1157s;
            if (c3085a != null && !c3085a.c()) {
                WeakReference weakReference = (WeakReference) c3085a.f27113a;
                if (weakReference.get() == null || (s22 = ((e0) weakReference.get()).B().f83y) == null || !s22.blockPreviewForPrepare()) {
                }
            } else if (c3093i != null) {
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.o0()) {
                    C3090f c3090f = (C3090f) c3093i.f27145c;
                    if (c3090f.q() != null) {
                        zDb = c3090f.q().Db();
                    }
                }
                if (zDb) {
                    LogRE.d("PreviewRenderEngine", "skip frame drawing, block notifyAppFirstFrameArrived & mFirstFrameArrived " + k.this.f1133K);
                } else {
                    k.this.h(c3093i);
                    if (c3092h != null) {
                        c3092h.z();
                    }
                }
            }
            k.this.k(new E2(this, 4));
            Trace.endSection();
        }
    }

    public k(Context context, boolean z4) {
        a.C0042a c0042a = Ge.a.f3097a;
        int i10 = 1;
        int i11 = 0;
        this.f1149k = new Ge.a[]{c0042a};
        this.f1150l = c0042a;
        this.f1152n = false;
        Object obj = new Object();
        this.f1154p = obj;
        this.f1155q = new Oe.a(obj);
        u uVar = new u();
        this.f1123A = uVar;
        this.f1124B = new ArrayList();
        this.f1125C = new ArrayList();
        this.f1126D = new l();
        this.f1127E = new Rect();
        this.f1130H = 0;
        this.f1131I = 0L;
        this.f1132J = new AtomicLong();
        this.f1133K = false;
        this.L = false;
        Se.d dVar = new Se.d();
        dVar.f8421a = 0;
        this.f1134M = dVar;
        De.a aVar = De.a.f1929a;
        this.f1135N = aVar;
        this.f1136O = aVar;
        this.f1138Q = true;
        this.f1139R = new int[2];
        this.f1140S = false;
        this.f1141T = false;
        LogRE.d("PreviewRenderEngine", "New PreviewRenderEngine instance isSupport10Bit: " + z4);
        this.f1142a = context;
        this.b = z4;
        Ge.k kVar = new Ge.k("PreviewRenderEngine", EGL14.EGL_NO_CONTEXT, z4 ? MIEGL.EGL_CONFIG_R10G10B10A2S0D0 : MIEGL.EGL_CONFIG_R8G8B8A8S0D0);
        this.d = kVar;
        this.e = kVar.b;
        k(new Be.a(this, i11));
        De.d dVar2 = De.d.f1973y;
        t tVarB = uVar.b(dVar2);
        if (tVarB != null) {
            k(new R0(i10, this, tVarB));
        } else {
            LogRE.w("PreviewRenderEngine", "addInnerGlobalRenderer fail, unknown renderer:" + dVar2);
            tVarB = null;
        }
        this.f1129G = (C0951s) tVarB;
        this.f1128F = (A) uVar.b(De.d.f1942V);
        k(new b(this, i11));
    }

    public final void a() {
        Trace.beginSection("RenderEngine::onDrawFrame_black");
        Ge.f fVarI = this.f1129G.i();
        if (fVarI != null) {
            fVarI.g();
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16384);
        }
        Trace.endSection();
    }

    public final void b(boolean z4) {
        if (!this.f1140S) {
            LogRE.d("PreviewRenderEngine", "Window Surface is not yet available.");
            return;
        }
        for (t tVar : this.f1124B) {
            if (tVar.f5555a) {
                l lVar = this.f1126D;
                Oe.a aVar = this.f1155q;
                Oe.b bVar = aVar.f6267h;
                Ge.a aVar2 = this.f1149k[0];
                Ce.a aVar3 = this.f1162x;
                Ce.b bVar2 = aVar3.f1717a;
                lVar.b(bVar, aVar2, bVar2, aVar3.b, aVar2, bVar2.d.getWidth(), this.f1162x.f1717a.d.getHeight(), this.f1135N, aVar.d, this.f1159u, z4);
                int iE = tVar.e(lVar);
                MIGL.checkGlErrorAndExit(tVar.toString());
                Ce.a aVar4 = this.f1162x;
                if (iE == aVar4.b.b[0]) {
                    aVar4.f();
                }
            }
        }
    }

    public final void c(boolean z4) {
        if (z4) {
            this.f1127E.set(0, 0, this.f1162x.f1717a.d(), this.f1162x.f1717a.b());
            Ke.a aVar = this.f1160v;
            Oe.a aVar2 = this.f1155q;
            int i10 = aVar2.f6267h.b;
            Ge.a aVar3 = this.f1149k[0];
            Ce.b bVar = this.f1162x.f1717a;
            aVar.a(i10, aVar3, bVar.f1719c[0], aVar3, bVar.d(), this.f1162x.f1717a.b(), aVar2.d, this.f1127E, this.f1159u);
        }
    }

    public final Ge.a d() {
        if (!this.f1152n) {
            Log.w("PreviewRenderEngine", "OES Texture ColorSpace not finalized yet: " + this.f1149k[0], new Throwable());
        }
        return this.f1149k[0];
    }

    public final boolean e() {
        Iterator it = this.f1124B.iterator();
        while (it.hasNext()) {
            if (((t) it.next()).f5555a) {
                return true;
            }
        }
        for (t tVar : this.f1125C) {
            if (tVar.a() != De.d.f1973y && tVar.a() != De.d.f1942V && tVar.f5555a) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        int iK = this.f1148j ? bc.f.k(this.f1147i) : bc.f.l(this.f1147i);
        int iL = this.f1148j ? bc.f.l(this.f1147i) : bc.f.k(this.f1147i);
        Ce.a aVar = this.f1162x;
        if (aVar == null) {
            this.f1162x = new Ce.a(iK, iL);
            LogRE.d("PreviewRenderEngine", "initDoubleBuffer new: " + this.f1162x);
            return;
        }
        if (aVar.d() == iK && this.f1162x.a() == iL) {
            return;
        }
        this.f1162x.e();
        this.f1162x = new Ce.a(iK, iL);
        LogRE.d("PreviewRenderEngine", "initDoubleBuffer resize: " + this.f1162x);
    }

    public final void g() {
        if (this.f1155q.e()) {
            Oe.a aVar = this.f1155q;
            Oe.b bVar = aVar.f6267h;
            bVar.getClass();
            int[] iArr = new int[1];
            Ge.i.d(36197, iArr);
            bVar.b = iArr[0];
            aVar.f6264c.detachFromGLContext();
            aVar.f6264c.attachToGLContext(aVar.f6267h.b);
            LogRE.d("SurfaceTextureWrapper", "Create camera surface texture:" + aVar.f6264c + " timestamp:" + aVar.f6268i);
            Oe.a aVar2 = this.f1155q;
            a aVar3 = new a();
            HandlerThread handlerThread = f1122W;
            synchronized (handlerThread) {
                try {
                    if (!handlerThread.isAlive()) {
                        handlerThread.start();
                        this.f1139R[1] = handlerThread.getThreadId();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Handler handler = new Handler(handlerThread.getLooper());
            aVar2.getClass();
            aVar2.f6264c.setOnFrameAvailableListener(aVar3, handler);
        }
        Size size = this.f1147i;
        if (size != null) {
            this.f1155q.d(this.f1148j ? bc.f.l(size) : bc.f.k(size), this.f1148j ? bc.f.k(this.f1147i) : bc.f.l(this.f1147i));
        }
    }

    public final void h(C3093i c3093i) {
        if (this.f1133K) {
            return;
        }
        LogRE.k("PreviewRenderEngine", "onFrameAvailable first frame arrived.");
        if (c3093i != null) {
            C3090f c3090f = (C3090f) c3093i.f27145c;
            if (c3090f.q() != null) {
                c3090f.q().T(1);
            }
            q qVarF = Z.a.f();
            int iB = qVarF.B(qVarF.f21573r);
            c3090f.d = iB;
            c3093i.b = iB;
            Log.d("StateListenerV2", "onFrameAvailable", new Object[0]);
        }
        this.f1133K = true;
        LogRE.k("PreviewRenderEngine", "PreviewRenderEngine isSupport10Bit: " + this.b);
    }

    public final void i() {
        De.a aVar;
        if (this.f1137P) {
            a();
            return;
        }
        MIGL.checkGlErrorAndExit("clear error!");
        boolean zE = e();
        De.a aVar2 = this.f1135N;
        De.a aVar3 = De.a.f1929a;
        if (aVar2 != aVar3) {
            Trace.beginSection("RenderEngine::onDrawFrame_animation");
            if (zE) {
                c(true);
                b(true);
            }
            Ce.a aVar4 = this.f1162x;
            De.a aVar5 = De.a.f1932g;
            if (aVar4 == null || !this.f1140S) {
                aVar = aVar5;
                LogRE.w("PreviewRenderEngine", "processAnimation failed, buffer or surface is not ready yet.!");
            } else {
                Trace.beginSection("RenderEngine::processAnimation_" + this.f1135N);
                C0951s c0951s = this.f1129G;
                l lVar = this.f1126D;
                Oe.a aVar6 = this.f1155q;
                Oe.b bVar = aVar6.f6267h;
                Ge.a aVar7 = this.f1149k[0];
                Ce.a aVar8 = this.f1162x;
                Ce.b bVar2 = aVar8.f1717a;
                lVar.b(bVar, aVar7, bVar2, aVar8.b, aVar7, bVar2.d.getWidth(), this.f1162x.f1717a.d.getHeight(), this.f1135N, aVar6.d, this.f1159u, zE);
                int iE = c0951s.e(lVar);
                int iOrdinal = this.f1135N.ordinal();
                if (iOrdinal == 1) {
                    aVar = aVar5;
                    if (iE > 0) {
                        k(new Z(this, 1));
                    }
                } else if (iOrdinal == 2) {
                    aVar = aVar5;
                    if (iE <= 0) {
                        this.f1135N = aVar3;
                    }
                    RunnableC0532a0 runnableC0532a0 = new RunnableC0532a0(this, 2);
                    Handler handler = this.e;
                    if (handler == null) {
                        LogRE.w("PreviewRenderEngine", "postToGLAndDelay: GL handler released!");
                    } else {
                        handler.postDelayed(runnableC0532a0, 10L);
                    }
                } else if (iOrdinal == 4 || iOrdinal == 6) {
                    aVar = aVar5;
                } else if (iE > 0) {
                    k(new S3(this, 2));
                    aVar = aVar5;
                } else {
                    De.a aVar9 = this.f1136O;
                    aVar = aVar5;
                    if (aVar9 == aVar && this.f1135N == De.a.f1931f) {
                        this.f1135N = aVar9;
                        this.f1136O = aVar3;
                    } else {
                        this.f1135N = aVar3;
                    }
                }
                Trace.endSection();
            }
            if (this.f1135N == aVar) {
                this.f1132J.getAndIncrement();
            }
            Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x045a A[LOOP:1: B:134:0x0454->B:136:0x045a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j() {
        int iIntValue;
        Iterator it;
        char c6;
        String str;
        Ge.h hVar;
        Ge.f fVar;
        Ce.b bVar;
        String str2;
        C0951s c0951s;
        Ce.b bVar2;
        int i10;
        Iterator it2;
        Handler handler;
        k kVar;
        S2 s22;
        int i11 = 8;
        if (this.f1137P) {
            a();
            return;
        }
        MIGL.checkGlErrorAndExit("clear error!");
        boolean zE = e();
        De.a aVar = this.f1135N;
        De.a aVar2 = De.a.f1929a;
        if (aVar != aVar2) {
            return;
        }
        int i12 = 0;
        if (this.f1151m) {
            this.f1129G.j();
            Ge.f fVarI = this.f1129G.i();
            if (fVarI != null) {
                fVarI.g();
                this.f1151m = false;
            }
        }
        AtomicLong atomicLong = this.f1132J;
        String str3 = "PreviewRenderEngine";
        if (atomicLong.get() % 60 == 0) {
            StringBuilder sb2 = new StringBuilder("onDrawFrame rendering count:");
            sb2.append(atomicLong);
            sb2.append(" hasExtRenderer:");
            sb2.append(this.f1157s != null);
            LogRE.d("PreviewRenderEngine", sb2.toString());
        }
        long jNanoTime = System.nanoTime();
        long j10 = this.f1131I;
        if (j10 == 0) {
            this.f1131I = jNanoTime;
        } else if (jNanoTime - j10 > 1000000000) {
            LogRE.d("PreviewRenderEngine", "surface draw fps: " + ((((double) this.f1130H) * 1.0E9d) / (jNanoTime - this.f1131I)));
            this.f1131I = jNanoTime;
            this.f1130H = 0;
        }
        this.f1130H++;
        boolean z4 = f1120U;
        a.C0042a c0042a = Ge.a.f3097a;
        if (z4) {
            this.f1127E.set(0, 0, this.f1162x.f1717a.d(), this.f1162x.f1717a.b());
            Ke.a aVar3 = this.f1160v;
            Oe.a aVar4 = this.f1155q;
            int i13 = aVar4.f6267h.b;
            Ge.a aVar5 = this.f1149k[0];
            Ce.b bVar3 = this.f1162x.f1717a;
            aVar3.a(i13, aVar5, bVar3.f1719c[0], c0042a, bVar3.d(), this.f1162x.f1717a.b(), aVar4.d, this.f1127E, this.f1159u);
            Ce.b bVar4 = this.f1162x.f1717a;
            int i14 = bVar4.f1719c[0];
            int iD = bVar4.d();
            int iB = this.f1162x.f1717a.b();
            C3240f.b(i14, iD, iB, C3240f.c(iD, iB, "preview_dump", FUMediaConstants.IMAGE_FORMAT_JPG));
        }
        SurfaceTexture surfaceTexture = this.f1155q.f6264c;
        if (Build.VERSION.SDK_INT < 31) {
            iIntValue = 0;
        } else {
            try {
                Method declaredMethod = SurfaceTexture.class.getDeclaredMethod("getDataSpace", null);
                declaredMethod.setAccessible(true);
                Integer num = (Integer) declaredMethod.invoke(surfaceTexture, null);
                if (num != null) {
                    iIntValue = num.intValue();
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                LogRE.w("CS", "Failed to get datasapce of the given surface texture", e);
            }
            iIntValue = 0;
        }
        if (!this.f1152n) {
            this.f1149k[0] = this.f1150l;
            StringBuilder sbB = C0589l2.b(4128768 & iIntValue, 130023424 & iIntValue, "OES Texture ColorSpace = (standard: ", ", transfer: ", ", range: ");
            sbB.append(939524096 & iIntValue);
            sbB.append(")");
            LogRE.d("PreviewRenderEngine", sbB.toString());
            this.f1152n = true;
            BaseModule.b bVar5 = this.f1153o;
            if (bVar5 != null) {
                Ge.a aVar6 = (Ge.a) bVar5.apply(Integer.valueOf(iIntValue));
                Ge.a[] aVarArr = this.f1149k;
                if (aVar6 != aVarArr[0]) {
                    aVarArr[0] = aVar6;
                }
            }
        }
        C3085a c3085a = this.f1157s;
        if (c3085a == null || !c3085a.c()) {
            char c10 = 0;
            Trace.beginSection("RenderEngine::onDrawFrame");
            c(zE);
            b(zE);
            if (this.f1140S) {
                Iterator it3 = this.f1125C.iterator();
                while (it3.hasNext()) {
                    t tVar = (t) it3.next();
                    if (tVar.f5555a) {
                        l lVar = this.f1126D;
                        Oe.a aVar7 = this.f1155q;
                        Oe.b bVar6 = aVar7.f6267h;
                        Ge.a aVar8 = this.f1149k[c10];
                        Ce.a aVar9 = this.f1162x;
                        Ce.b bVar7 = aVar9.f1717a;
                        it = it3;
                        lVar.b(bVar6, aVar8, bVar7, aVar9.b, aVar8, bVar7.d.getWidth(), this.f1162x.f1717a.d.getHeight(), this.f1135N, aVar7.d, this.f1159u, zE);
                        int iE = tVar.e(lVar);
                        MIGL.checkGlErrorAndExit(tVar.toString());
                        Ce.a aVar10 = this.f1162x;
                        c6 = 0;
                        if (iE == aVar10.b.b[0]) {
                            aVar10.f();
                        }
                    } else {
                        it = it3;
                        c6 = c10;
                    }
                    c10 = c6;
                    it3 = it;
                }
            } else {
                LogRE.d("PreviewRenderEngine", "Window Surface is not yet available.");
            }
            this.f1132J.getAndIncrement();
            Trace.endSection();
            return;
        }
        Trace.beginSection("RenderEngine::onDrawFrame_extRender");
        Ge.a aVar11 = this.f1149k[0];
        Ge.a aVar12 = this.f1129G.e;
        WeakReference weakReference = (WeakReference) c3085a.f27113a;
        String str4 = "postToGL: GL handler released!";
        if (weakReference.get() == null || (s22 = ((e0) weakReference.get()).B().f83y) == null || !s22.isGamutMappingSupported(aVar11, aVar12)) {
            boolean z7 = aVar11 == Ge.a.d && aVar12 == Ge.a.f3100g;
            boolean z10 = aVar11 == c0042a && aVar12 == Ge.a.f3098c;
            if (z7 || z10) {
                C0951s c0951s2 = this.f1129G;
                int i15 = c0951s2.f5541h;
                int i16 = c0951s2.f5542i;
                if (i15 < 100 || i16 < 100) {
                    LogRE.d("PreviewRenderEngine", "updateWcgBuffer: error size: " + i15 + " x " + i16);
                } else {
                    Ce.b bVar8 = this.f1163y;
                    if (bVar8 == null) {
                        this.f1163y = new Ce.b(i15, i16);
                        C0951s c0951s3 = this.f1129G;
                        this.f1164z = new Ce.b(c0951s3.f5541h, c0951s3.f5542i);
                    } else if (bVar8.d.getWidth() != i15 || this.f1163y.d.getHeight() != i16) {
                        this.f1163y.e();
                        this.f1164z.e();
                        C0951s c0951s4 = this.f1129G;
                        this.f1163y = new Ce.b(c0951s4.f5541h, c0951s4.f5542i);
                        C0951s c0951s5 = this.f1129G;
                        this.f1164z = new Ce.b(c0951s5.f5541h, c0951s5.f5542i);
                    }
                }
                C0951s c0951s6 = this.f1129G;
                Ge.h hVar2 = this.f1159u;
                Ce.b bVar9 = this.f1163y;
                Ce.b bVar10 = this.f1164z;
                Ge.f fVarI2 = c0951s6.i();
                if (fVarI2 == null) {
                    LogRE.d("PreviewRenderer", "onExternalRenderWcg: skip for surface is null ");
                } else {
                    fVarI2.g();
                    MIGL.glBindFramebuffer(bVar9.f1719c[0]);
                    GLES20.glViewport(0, 0, bVar9.d.getWidth(), bVar9.d.getHeight());
                    boolean zD = c3085a.d(0, 0, false, new Size(bVar9.d.getWidth(), bVar9.d.getHeight()));
                    MIGL.glBindFramebuffer(0);
                    if (zD) {
                        k kVar2 = c0951s6.f5556c;
                        if (kVar2.f1140S) {
                            for (t tVar2 : kVar2.f1124B) {
                                if (tVar2.f5555a && (tVar2 instanceof B)) {
                                    l lVar2 = kVar2.f1126D;
                                    Oe.a aVar13 = kVar2.f1155q;
                                    Oe.b bVar11 = aVar13.f6267h;
                                    Ge.a aVar14 = kVar2.f1149k[i12];
                                    Ce.b bVar12 = kVar2.f1163y;
                                    Ce.b bVar13 = bVar9;
                                    Ce.b bVar14 = kVar2.f1164z;
                                    str = str4;
                                    hVar = hVar2;
                                    fVar = fVarI2;
                                    bVar = bVar10;
                                    str2 = str3;
                                    c0951s = c0951s6;
                                    bVar2 = bVar13;
                                    i10 = 0;
                                    lVar2.b(bVar11, aVar14, bVar12, bVar14, aVar14, bVar14.d.getWidth(), kVar2.f1164z.d.getHeight(), aVar2, aVar13.d, kVar2.f1159u, kVar2.e());
                                    int iE2 = tVar2.e(lVar2);
                                    MIGL.checkGlErrorAndExit(tVar2.toString());
                                    i12 = iE2 != -1 ? 1 : 0;
                                    hVar.e();
                                    Ge.h hVar3 = hVar;
                                    Matrix.setIdentityM(hVar3.b, i10);
                                    EGLSurface eGLSurfaceEglGetCurrentSurface = EGL14.eglGetCurrentSurface(12377);
                                    int[] iArr = new int[2];
                                    EGL14.eglQuerySurface(EGL14.eglGetCurrentDisplay(), eGLSurfaceEglGetCurrentSurface, 12375, iArr, i10);
                                    EGL14.eglQuerySurface(EGL14.eglGetCurrentDisplay(), eGLSurfaceEglGetCurrentSurface, 12374, iArr, 1);
                                    Size size = new Size(iArr[i10], iArr[1]);
                                    C0951s c0951s7 = c0951s;
                                    k kVar3 = c0951s7.f5556c;
                                    kVar3.f1161w.a(i12 == 0 ? bVar.b[i10] : bVar2.b[i10], kVar3.d(), 0, c0951s7.e, size.getWidth(), size.getHeight(), c0951s7.f5556c.f1155q.d, new Rect(i10, i10, size.getWidth(), size.getHeight()), hVar3);
                                    it2 = c0951s7.f5554u.iterator();
                                    while (it2.hasNext()) {
                                        ((C) it2.next()).a(c0951s7.e, c0951s7.f5540g, c0951s7.f5541h, c0951s7.f5542i, c0951s7.f5556c.b);
                                    }
                                    k kVar4 = c0951s7.f5556c;
                                    O1 o12 = new O1(fVar, 8);
                                    handler = kVar4.e;
                                    if (handler != null) {
                                        LogRE.w(str2, str);
                                    } else {
                                        handler.postAtFrontOfQueue(o12);
                                    }
                                    hVar3.d();
                                } else {
                                    i12 = i12;
                                    bVar10 = bVar10;
                                    str4 = str4;
                                    hVar2 = hVar2;
                                    fVarI2 = fVarI2;
                                    str3 = str3;
                                    c0951s6 = c0951s6;
                                    bVar9 = bVar9;
                                }
                            }
                        } else {
                            LogRE.d("PreviewRenderEngine", "SoftLightRing：Window Surface is not yet available.");
                        }
                        fVar = fVarI2;
                        bVar = bVar10;
                        bVar2 = bVar9;
                        hVar = hVar2;
                        c0951s = c0951s6;
                        str2 = str3;
                        i10 = i12;
                        str = str4;
                        hVar.e();
                        Ge.h hVar32 = hVar;
                        Matrix.setIdentityM(hVar32.b, i10);
                        EGLSurface eGLSurfaceEglGetCurrentSurface2 = EGL14.eglGetCurrentSurface(12377);
                        int[] iArr2 = new int[2];
                        EGL14.eglQuerySurface(EGL14.eglGetCurrentDisplay(), eGLSurfaceEglGetCurrentSurface2, 12375, iArr2, i10);
                        EGL14.eglQuerySurface(EGL14.eglGetCurrentDisplay(), eGLSurfaceEglGetCurrentSurface2, 12374, iArr2, 1);
                        Size size2 = new Size(iArr2[i10], iArr2[1]);
                        C0951s c0951s72 = c0951s;
                        k kVar32 = c0951s72.f5556c;
                        kVar32.f1161w.a(i12 == 0 ? bVar.b[i10] : bVar2.b[i10], kVar32.d(), 0, c0951s72.e, size2.getWidth(), size2.getHeight(), c0951s72.f5556c.f1155q.d, new Rect(i10, i10, size2.getWidth(), size2.getHeight()), hVar32);
                        it2 = c0951s72.f5554u.iterator();
                        while (it2.hasNext()) {
                        }
                        k kVar42 = c0951s72.f5556c;
                        O1 o122 = new O1(fVar, 8);
                        handler = kVar42.e;
                        if (handler != null) {
                        }
                        hVar32.d();
                    } else {
                        LogRE.d("PreviewRenderer", "onExternalRenderWcg: external render not drawn");
                    }
                }
                kVar = this;
            } else {
                Ce.b bVar15 = this.f1163y;
                if (bVar15 != null) {
                    bVar15.e();
                    this.f1164z.e();
                    this.f1163y = null;
                    this.f1164z = null;
                }
                C0951s c0951s8 = this.f1129G;
                c0951s8.getClass();
                Trace.beginSection("PreviewRenderer::onExternalRender");
                boolean z11 = c0951s8.f5551r;
                Ge.f fVarI3 = c0951s8.i();
                if (fVarI3 != null) {
                    fVarI3.g();
                    MIGL.glBindFramebuffer(0);
                    boolean zD2 = c3085a.d(0, 0, false, null);
                    if (z11 || !zD2) {
                        LogRE.d("PreviewRenderer", "skip draw frame for surface changed");
                        kVar = this;
                    } else {
                        Iterator it4 = c0951s8.f5554u.iterator();
                        while (it4.hasNext()) {
                            ((C) it4.next()).a(c0951s8.e, c0951s8.f5540g, c0951s8.f5541h, c0951s8.f5542i, c0951s8.f5556c.b);
                        }
                        k kVar5 = c0951s8.f5556c;
                        O1 o13 = new O1(fVarI3, i11);
                        Handler handler2 = kVar5.e;
                        if (handler2 == null) {
                            LogRE.w("PreviewRenderEngine", "postToGL: GL handler released!");
                        } else {
                            handler2.postAtFrontOfQueue(o13);
                        }
                    }
                } else {
                    LogRE.w("PreviewRenderer", "skip external preview render, window surface not ready yet!");
                }
                Trace.endSection();
                kVar = this;
            }
        }
        kVar.f1132J.getAndIncrement();
        Trace.endSection();
    }

    public final void k(Runnable runnable) {
        Handler handler = this.e;
        if (handler == null) {
            LogRE.w("PreviewRenderEngine", "postToGL: GL handler released!");
        } else {
            handler.post(runnable);
        }
    }

    public final boolean l(RunnableC3235a runnableC3235a, long j10) {
        Handler handler = this.e;
        if (handler != null) {
            return runnableC3235a.a(handler, j10);
        }
        LogRE.w("PreviewRenderEngine", "postToGLAndWait: GL handler released!");
        return false;
    }

    public final void m(De.c cVar, boolean z4, De.b bVar) {
        A a10 = this.f1128F;
        if (a10 != null) {
            C3093i c3093i = this.f1156r;
            synchronized (a10.f5261f) {
                ArrayList arrayList = a10.d;
                A.a aVar = new A.a();
                aVar.f5269a = cVar;
                aVar.b = bVar;
                aVar.f5270c = z4;
                arrayList.add(aVar);
                a10.e = c3093i;
                LogRE.d("ScreenshotRenderer", "requestScreenshot type:" + cVar + " isFilmCrop:" + z4 + " mirrorType:" + bVar);
            }
            k(new RunnableC0578j1(1, this, cVar));
        }
    }

    @SuppressLint({"WrongConstant"})
    public final void n(A5.a aVar) {
        t tVarB = this.f1123A.b((De.d) aVar.b);
        if (tVarB != null) {
            k(new d(0, tVarB, aVar));
        }
    }
}
