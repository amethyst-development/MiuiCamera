package Fc;

import A.B2;
import A.C0644w3;
import A.N2;
import A.RunnableC0532a0;
import A.RunnableC0567h0;
import A.RunnableC0571i;
import Fc.j;
import Fc.l;
import V1.A;
import Xb.t;
import android.opengl.GLES20;
import android.os.Handler;
import com.android.camera.ActivityBase;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.gl.MIGL;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.recordmediaprocess.EffectCameraNotifier;
import com.xiaomi.recordmediaprocess.OpenGlRender;
import d0.C2190c;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.locks.ReentrantLock;
import rc.C3240f;
import s0.C3294f;
import w7.C3594c;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Q0.e f2872A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2873a;
    public j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public OpenGlRender f2874c;
    public final Stack<d0.k> d;
    public ActivityBase e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2877h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2878i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public T0.c f2879j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2880k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f2881l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f2882m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f2883n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f2884o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final l f2885p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final l.a f2886q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Handler f2887r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public n f2888s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f2889t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile int f2890u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ReentrantLock f2891v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public U0.a f2892w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f2893x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f2894y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final a f2895z;

    public class a implements EffectCameraNotifier {
        public a() {
        }

        @Override // com.xiaomi.recordmediaprocess.EffectCameraNotifier
        public final void OnNeedStopRecording() {
            m mVar = m.this;
            if (mVar.f2887r != null) {
                Log.d(mVar.f2873a, "OnNeedStopRecording", new Object[0]);
                mVar.f2887r.post(new RunnableC0567h0(this, 2));
            }
        }

        @Override // com.xiaomi.recordmediaprocess.EffectCameraNotifier
        @JacocoForceIgnore
        public final void OnNotifyRender() {
            Log.d(m.this.f2873a, "OnNotifyRender", new Object[0]);
        }

        @Override // com.xiaomi.recordmediaprocess.EffectCameraNotifier
        @JacocoForceIgnore
        public final void OnRecordFailed() {
            m mVar = m.this;
            LogK.i(mVar.f2873a, "OnRecordFailed");
            mVar.d.clear();
            mVar.e(9);
            if (mVar.f2890u == 9 || mVar.f2890u == 8) {
                mVar.e(1);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.xiaomi.recordmediaprocess.EffectCameraNotifier
        @JacocoForceIgnore
        public final void OnRecordFinish(String str) {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // com.xiaomi.recordmediaprocess.EffectCameraNotifier
        public final void OnRecordFinish(String str, long j10, long j11) {
            m mVar = m.this;
            Stack<d0.k> stack = mVar.d;
            c cVar = new c(str, j10, j11, mVar.f2883n);
            int iL = C3294f.l(C3294f.f(mVar.e), C3294f.e());
            if (C3294f.z()) {
                cVar.e = iL;
            }
            stack.push(cVar);
            if (com.xiaomi.microfilm.milive.b.a(m.this.d) <= 500 && m.this.f2890u == 5) {
                Log.d(m.this.f2873a, A.d(j11, "recording time = ", ", it's too short"), new Object[0]);
                OnRecordFailed();
                return;
            }
            LogK.i(m.this.f2873a, "OnRecordFinish segments = " + Arrays.toString(m.this.d.toArray()));
            if (m.this.f2890u == 6) {
                m.this.e(3);
            } else if (m.this.f2890u == 5) {
                m.this.e(8);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ActivityBase f2897a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2898c;
        public String d;
        public l e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public l.a f2899f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<d0.k> f2900g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Handler f2901h;
    }

    public static class c implements d0.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2902a;
        public final long b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f2903c;
        public final float d;
        public int e;

        public c(String str, long j10, long j11, float f10) {
            this.f2902a = str;
            this.b = j10;
            this.f2903c = j11;
            this.d = f10;
        }

        @Override // d0.k
        public final int getDisplayRotation() {
            return this.e;
        }

        @Override // d0.k
        public final long getDuration() {
            return this.f2903c;
        }

        @Override // d0.k
        public final long getNextPos() {
            return this.b;
        }

        @Override // d0.k
        public final String getPath() {
            String str = this.f2902a;
            return str == null ? "" : str;
        }

        @Override // d0.k
        public final float getSpeed() {
            return this.d;
        }

        public final String toString() {
            return "MiLiveItem{mPath='" + this.f2902a + "', mNextPos=" + this.b + ", mDuration=" + this.f2903c + ", mSpeed=" + this.d + '}';
        }
    }

    public m(b bVar) {
        String str = "MiLiveRecorder@" + hashCode();
        this.f2873a = str;
        Stack<d0.k> stack = new Stack<>();
        this.d = stack;
        this.f2890u = 0;
        this.f2891v = new ReentrantLock();
        this.f2893x = new int[1];
        this.f2895z = new a();
        this.f2872A = new Q0.e();
        boolean zC = Wb.f.c("camera.debug.dump_milive", false);
        this.f2894y = zC;
        this.e = bVar.f2897a;
        this.f2877h = bVar.b;
        this.f2878i = bVar.f2898c;
        this.f2880k = bVar.d;
        this.f2885p = bVar.e;
        this.f2886q = bVar.f2899f;
        this.f2887r = bVar.f2901h;
        List<d0.k> list = bVar.f2900g;
        if (list != null) {
            stack.addAll(list);
        }
        Log.d(str, "MiLiveRecorder dump:{" + zC + "} mSegments:{" + Arrays.toString(stack.toArray()) + "}", new Object[0]);
        MiLiveModule.loadLibs(this.e.getApplicationContext(), hashCode());
        j jVar = j.a.f2857a;
        this.b = jVar;
        Log.d(jVar.f2855a, C0644w3.i("increment held obj: ", jVar.f2856c.incrementAndGet()), new Object[0]);
    }

    @JacocoForceIgnore
    public static String b(int i10) {
        switch (i10) {
            case 0:
                return "IDLE";
            case 1:
                return "PREVIEWING";
            case 2:
                return "RECORDING";
            case 3:
                return "RECORDING_PAUSED";
            case 4:
                return "PENDING_START_RECORDING";
            case 5:
                return "PENDING_STOP_RECORDING";
            case 6:
                return "PENDING_PAUSE_RECORDING";
            case 7:
                return "PENDING_RESUME_RECORDING";
            case 8:
                return "RECORDING_DONE";
            case 9:
                return "RECORDING_ERROR";
            default:
                return "UNKNOWN";
        }
    }

    @JacocoForceIgnore
    public final void a(int i10, int i11, int i12, long j10) {
        boolean z4;
        if (!this.f2894y || C3594c.d) {
            return;
        }
        if (this.f2892w instanceof U0.a) {
            z4 = true;
        } else {
            this.f2892w = new U0.a();
            z4 = false;
        }
        int[] iArr = this.f2893x;
        String str = this.f2873a;
        if (!z4) {
            int iGlGenTextures = MIGL.glGenTextures(str);
            GLES20.glBindTexture(3553, iGlGenTextures);
            GLES20.glTexImage2D(3553, 0, 6408, i11, i12, 0, 6408, 5121, null);
            int iGlGenFramebuffers = MIGL.glGenFramebuffers(str);
            iArr[0] = iGlGenFramebuffers;
            MIGL.glBindFramebuffer(iGlGenFramebuffers);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, iGlGenTextures, 0);
            MIGL.glBindFramebuffer(0);
        }
        String str2 = Oc.a.f6192m;
        if (!t.h(str2)) {
            t.j(str2);
        }
        MIGL.glBindFramebuffer(iArr[0]);
        GLES20.glViewport(0, 0, i11, i12);
        this.f2892w.a(i10);
        String strG = B2.g(str2, String.valueOf(j10), "dump.jpg");
        Log.d(str, N2.g("dump ", strG), new Object[0]);
        C3240f.b(-1, i11, i12, strG);
        MIGL.glBindFramebuffer(0);
    }

    public final void c() {
        boolean z4;
        try {
            this.f2891v.lock();
            if (this.f2876g > 0 && this.f2875f > 0) {
                j jVar = this.b;
                if (jVar == null) {
                    Log.e(this.f2873a, "initMediaCamera err", new Object[0]);
                    return;
                }
                synchronized (jVar) {
                    z4 = jVar.b;
                }
                if (z4) {
                    this.b.b();
                }
                this.b.a(this.f2875f, this.f2876g, this.f2877h, this.f2878i, this.f2895z);
            }
        } finally {
            this.f2891v.unlock();
        }
    }

    public final void d(String str) {
        Log.d(this.f2873a, N2.g("setAudioPath = ", str), new Object[0]);
        this.f2881l = str;
    }

    public final void e(int i10) {
        if (i10 != this.f2890u) {
            Log.d(this.f2873a, "live state change from " + b(this.f2890u) + " to " + b(i10), new Object[0]);
            this.f2890u = i10;
            l lVar = this.f2885p;
            if (lVar != null) {
                int i11 = this.f2890u;
                lVar.f2861c = i11;
                if (i11 == 3) {
                    lVar.f2865i.post(new RunnableC0571i(lVar, 3));
                    return;
                }
                if (i11 != 8) {
                    if (i11 != 9) {
                        return;
                    }
                    lVar.f2865i.post(new RunnableC0532a0(lVar, 5));
                } else {
                    C2190c c2190c = (C2190c) Z.a.g().v(C2190c.class);
                    c2190c.b = true;
                    lVar.f2865i.post(new k(0, lVar, c2190c));
                }
            }
        }
    }

    public final void f(l.a aVar) {
        n nVar = this.f2888s;
        if (nVar != null) {
            nVar.cancel();
        }
        long jA = (long) ((this.f2884o - com.xiaomi.microfilm.milive.b.a(this.d)) * this.f2883n);
        this.f2888s = new n(this, jA, (long) (this.f2883n * 1000.0f), aVar);
        this.f2889t = System.currentTimeMillis();
        this.f2888s.start();
        Log.d(this.f2873a, "startRecordingTime " + jA, new Object[0]);
    }
}
