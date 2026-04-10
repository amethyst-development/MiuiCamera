package Hc;

import A.C0644w3;
import A.E1;
import A.N2;
import A.RunnableC0633u2;
import A.X3;
import Fc.m;
import Hc.c;
import Hc.g;
import K2.j;
import Te.a;
import android.os.Handler;
import android.text.TextUtils;
import com.android.camera.ActivityBase;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.milab.videosdk.XmsAudioTrack;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.milab.videosdk.XmsVideoTrack;
import com.xiaomi.milab.videosdk.interfaces.ExportCallback2;
import d0.C2190c;
import d0.k;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.locks.ReentrantLock;
import o5.C3090f;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f3464A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f3465B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public T0.c f3466C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public String f3467D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public XmsVideoTrack f3468E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public volatile boolean f3469F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final a f3470G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3471a;
    public final WeakReference<ActivityBase> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3090f f3472c;
    public final Stack<k> d;
    public final Q0.e e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3474g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3475h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3476i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f3477j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f3478k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f3479l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f3480m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c f3481n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final c.a f3482o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Handler f3483p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public e f3484q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f3485r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile int f3486s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ReentrantLock f3487t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public U0.a f3488u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int[] f3489v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f3490w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3491x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public XmsAudioTrack f3492y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f3493z;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<ActivityBase> f3495a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f3496c;
        public c.a d;
        public List<k> e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Handler f3497f;
    }

    public g(b bVar) {
        String str = "MiLiveProRecorder@" + hashCode();
        this.f3471a = str;
        Stack<k> stack = new Stack<>();
        this.d = stack;
        this.e = new Q0.e();
        this.f3486s = 0;
        this.f3487t = new ReentrantLock();
        this.f3489v = new int[1];
        this.f3493z = 44100;
        this.f3464A = 2;
        this.f3465B = 96000;
        this.f3470G = new a();
        boolean zC = Wb.f.c("camera.debug.dump_milive", false);
        this.f3490w = zC;
        WeakReference<ActivityBase> weakReference = bVar.f3495a;
        this.b = weakReference;
        this.f3475h = bVar.b;
        this.f3476i = bVar.f3496c;
        this.f3482o = bVar.d;
        this.f3483p = bVar.f3497f;
        List<k> list = bVar.e;
        if (list != null) {
            stack.addAll(list);
        }
        Log.d(str, "MiLiveRecorder dump:{" + zC + "} mSegments:{" + Arrays.toString(stack.toArray()) + "}", new Object[0]);
        ActivityBase activityBase = weakReference.get();
        if (activityBase != null) {
            this.f3472c = activityBase.f11988k0;
            MiLiveModule.loadLibs(activityBase.getApplicationContext(), hashCode());
        }
        this.f3469F = true;
    }

    @JacocoForceIgnore
    public static String a(int i10) {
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

    public final void b(String str) {
        Log.d(this.f3471a, N2.g("setAudioPath = ", str), new Object[0]);
        this.f3477j = str;
    }

    public final void c(int i10) {
        if (i10 != this.f3486s) {
            Log.d(this.f3471a, "live state change from " + a(this.f3486s) + " to " + a(i10), new Object[0]);
            this.f3486s = i10;
            c cVar = this.f3481n;
            if (cVar != null) {
                int i11 = this.f3486s;
                cVar.f3441l = i11;
                if (i11 == 3) {
                    cVar.f3437h.post(new X3(cVar, 2));
                    return;
                }
                if (i11 != 8) {
                    if (i11 != 9) {
                        return;
                    }
                    cVar.f3437h.post(new E1(cVar, 3));
                } else {
                    C2190c c2190c = (C2190c) Z.a.g().v(C2190c.class);
                    c2190c.b = true;
                    cVar.f3437h.post(new RunnableC0633u2(1, cVar, c2190c));
                }
            }
        }
    }

    public final void d(c.a aVar) {
        e eVar = this.f3484q;
        if (eVar != null) {
            eVar.cancel();
        }
        long jA = (long) ((this.f3480m - com.xiaomi.microfilm.milive.b.a(this.d)) * this.f3479l);
        this.f3484q = new e(this, jA, (long) (this.f3479l * 1000.0f), aVar);
        this.f3485r = System.currentTimeMillis();
        this.f3484q.start();
        Log.d(this.f3471a, "startRecordingTime " + jA, new Object[0]);
    }

    public final void e() {
        float[] fArr = new float[16];
        this.f3472c.f27132p.f1155q.b(fArr);
        if (this.f3468E.getVideoClip(0) != null) {
            this.f3468E.removeAllClips();
            XmsContext.getInstance().releaseGraphicBuffer(0);
        }
        this.f3468E.appendPreviewClip(this.f3466C.b.f22004a, false, fArr);
        if (this.f3492y.getAudioClip(0) != null) {
            this.f3492y.removeAllClips();
        }
        long jA = com.xiaomi.microfilm.milive.b.a(this.d);
        boolean zIsEmpty = TextUtils.isEmpty(this.f3477j);
        int i10 = this.f3475h;
        if (zIsEmpty) {
            this.f3492y.appendRecorderClipWithFps(i10);
        } else {
            this.f3492y.appendPreviewAudioClipWithFps(this.f3477j, i10).setInAndOut(jA, 2147483647L);
        }
    }

    public class a implements ExportCallback2 {
        public a() {
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
        public final void onExportCancel() {
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
        public final void onExportFail() {
            g gVar = g.this;
            LogK.i(gVar.f3471a, "OnRecordFailed");
            gVar.d.clear();
            gVar.c(9);
            if (gVar.f3486s == 9 || gVar.f3486s == 8) {
                gVar.c(1);
            }
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
        public final void onExportProgress(int i10) {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback2
        public final void onExportSuccess(int i10) {
            g gVar = g.this;
            Log.d(gVar.f3471a, C0644w3.i("record success duration ", i10), new Object[0]);
            ActivityBase activityBase = gVar.b.get();
            if (activityBase == null) {
                return;
            }
            float f10 = gVar.f3479l;
            final int i11 = (int) (i10 / f10);
            Stack<k> stack = gVar.d;
            m.c cVar = new m.c(gVar.f3467D, 0L, i11, f10);
            int iL = C3294f.l(C3294f.f(activityBase), C3294f.e());
            if (C3294f.z()) {
                cVar.e = iL;
            }
            stack.push(cVar);
            final long jA = com.xiaomi.microfilm.milive.b.a(gVar.d);
            final XmsTimeline xmsTimeline = a.C0103a.f8632a.d;
            gVar.f3472c.t(new Runnable() { // from class: Hc.f
                @Override // java.lang.Runnable
                public final void run() {
                    g.a aVar = this.f3462a;
                    XmsTimeline xmsTimeline2 = xmsTimeline;
                    long j10 = jA;
                    int i12 = i11;
                    g.this.f3487t.lock();
                    XmsTimeline xmsTimeline3 = a.C0103a.f8632a.d;
                    if (xmsTimeline3 != null && xmsTimeline2 == xmsTimeline3) {
                        Log.d(g.this.f3471a, "onExportSuccess: stopPreview", new Object[0]);
                        xmsTimeline3.stopPreview();
                        g.this.f3492y.removeAllClips();
                    }
                    if (j10 <= 500 && g.this.f3486s == 5) {
                        Log.d(g.this.f3471a, j.g(i12, "recording time = ", ", it's too short"), new Object[0]);
                        aVar.onExportFail();
                        g.this.f3469F = true;
                        return;
                    }
                    LogK.i(g.this.f3471a, "OnRecordFinish segments = " + Arrays.toString(g.this.d.toArray()));
                    if (g.this.f3486s == 6) {
                        g.this.c(3);
                    } else if (g.this.f3486s == 5) {
                        g.this.c(8);
                    }
                    g.this.f3469F = true;
                    g.this.f3487t.unlock();
                }
            });
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
        public final void onExportSuccess() {
        }
    }
}
