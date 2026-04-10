package Oc;

import A.C0582k0;
import A.C0644w3;
import A.N2;
import A.RunnableC0615q3;
import A.S2;
import A.U3;
import A.W0;
import A.X3;
import A.Y0;
import A3.A2;
import Fc.m;
import K2.j;
import Nc.x;
import Oc.h;
import Qc.w;
import Rc.e;
import Te.a;
import V1.A;
import android.graphics.Rect;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.camera.ActivityBase;
import com.android.camera.data.data.s;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.milab.videosdk.XmsAudioTrack;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.milab.videosdk.XmsVideoTrack;
import com.xiaomi.milab.videosdk.interfaces.ExportCallback2;
import com.xiaomi.milive.data.EffectItem;
import com.xiaomi.milive.data.LiveMasterProcessing;
import com.xiaomi.milive.data.LiveVideoClip;
import com.xiaomi.milive.data.LiveWorkspaceItem;
import com.xiaomi.milive.data.VideoSegmentBean;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import d0.C2190c;
import d0.k;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.locks.ReentrantLock;
import o5.C3090f;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements S2 {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f6226V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final int f6227W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final int f6228Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public T0.c f6229Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6230a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public String f6231a0;
    public final C3090f b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public XmsVideoTrack f6232b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LiveMasterProcessing f6233c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f6234c0;
    public final Stack<k> d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f6235d0;
    public final Q0.e e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public XmsVideoTrack f6236e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WeakReference<ActivityBase> f6237f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public LiveWorkspaceItem f6238f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6239g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f6240g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6241h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final a f6242h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6244j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f6245k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f6246l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f6247m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f6248n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f6249o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rc.e f6250p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final e.a f6251q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Handler f6252r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public f f6253s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f6254t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile int f6255u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ReentrantLock f6256w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f6257x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public XmsAudioTrack f6258y;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<ActivityBase> f6260a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Rc.e f6261c;
        public e.a d;
        public List<k> e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Handler f6262f;
    }

    public h(b bVar) {
        String str = "MiLiveMasterRecorder@" + hashCode();
        this.f6230a = str;
        Stack<k> stack = new Stack<>();
        this.d = stack;
        this.e = new Q0.e();
        this.f6255u = 0;
        this.f6256w = new ReentrantLock();
        this.f6226V = 44100;
        this.f6227W = 2;
        this.f6228Y = 96000;
        this.f6242h0 = new a();
        boolean zC = Wb.f.c("camera.debug.dump_milive", false);
        WeakReference<ActivityBase> weakReference = bVar.f6260a;
        this.f6237f = weakReference;
        this.f6243i = bVar.b;
        this.f6250p = bVar.f6261c;
        this.f6251q = bVar.d;
        this.f6252r = bVar.f6262f;
        List<k> list = bVar.e;
        if (list != null) {
            stack.addAll(list);
        }
        Log.d(str, "MiLiveRecorder dump:{" + zC + "} mSegments:{" + Arrays.toString(stack.toArray()) + "}", new Object[0]);
        ActivityBase activityBase = weakReference.get();
        if (activityBase != null) {
            this.b = activityBase.f11988k0;
            MiLiveMasterModule.loadLibs(activityBase.getApplicationContext(), hashCode());
        }
        this.f6233c = (LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        String str2 = C3594c.f29858a;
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

    public final void c() {
        Te.a aVar = a.C0103a.f8632a;
        XmsTimeline xmsTimeline = aVar.d;
        if (xmsTimeline == null) {
            return;
        }
        ActivityBase activityBase = this.f6237f.get();
        if (!aVar.c(xmsTimeline) || this.f6232b0 == null) {
            Log.d(this.f6230a, "initXms ", new Object[0]);
            aVar.f8629c.put(xmsTimeline, Boolean.TRUE);
            XmsContext.getInstance().setContext(activityBase.getApplicationContext());
            XmsContext.getInstance().attachPreviewGLThread();
            XmsContext.getInstance().setPreviewRecordCallback(this.f6242h0, true);
            this.f6232b0 = xmsTimeline.appendVideoTrack();
            this.f6258y = xmsTimeline.appendAudioTrack();
            this.f6236e0 = xmsTimeline.appendVideoTrack();
            this.f6258y.appendPreviewAudioClipWithFps(this.f6246l, this.f6243i);
            xmsTimeline.createRecordConsumer();
            this.b.D(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(EffectItem effectItem) {
        boolean z4;
        ActivityBase activityBase = this.f6237f.get();
        if (this.f6255u != 0) {
            z4 = (this.f6255u == 1 || this.f6255u == 3 || this.f6255u == 8) ? false : true;
        }
        if (activityBase == null || z4) {
            return;
        }
        Log.d(this.f6230a, "onEffectChanged: ", new Object[0]);
        this.b.t(new A2(1, this, activityBase, effectItem));
    }

    public final void f(LiveWorkspaceItem liveWorkspaceItem) {
        List<LiveVideoClip> clipList = liveWorkspaceItem.getVideoSegment().getClipList();
        Stack<k> stack = this.d;
        stack.clear();
        Iterator<LiveVideoClip> it = clipList.iterator();
        while (it.hasNext()) {
            stack.push(it.next());
        }
        i(3);
    }

    public final void g() {
        if (this.f6255u == 9 || this.f6255u == 8) {
            i(1);
        }
    }

    public final void h(String str) {
        Log.d(this.f6230a, N2.g("setAudioPath = ", str), new Object[0]);
        this.f6246l = str;
    }

    public final void i(int i10) {
        if (i10 != this.f6255u) {
            Log.d(this.f6230a, "live state change from " + b(this.f6255u) + " to " + b(i10), new Object[0]);
            this.f6255u = i10;
            Rc.e eVar = this.f6250p;
            if (eVar != null) {
                int i11 = this.f6255u;
                eVar.f8272h = i11;
                if (i11 == 3) {
                    eVar.f8270f.post(new U3(eVar, 8));
                    return;
                }
                if (i11 != 8) {
                    if (i11 != 9) {
                        return;
                    }
                    eVar.f8270f.post(new X3(eVar, 6));
                } else {
                    C2190c c2190c = (C2190c) Z.a.g().v(C2190c.class);
                    c2190c.b = true;
                    eVar.f8270f.post(new RunnableC0615q3(3, eVar, c2190c));
                }
            }
        }
    }

    @Override // A.S2
    public final boolean isGamutMappingSupported(@NonNull Ge.a aVar, @NonNull Ge.a aVar2) {
        if (aVar == Ge.a.f3097a) {
            return aVar2 == Ge.a.b || aVar2 == Ge.a.f3098c;
        }
        return false;
    }

    @Override // A.S2
    public final boolean isNeedCopyPreviewFromExternal() {
        ActivityBase activityBase = this.f6237f.get();
        return this.f6255u == 2 && (activityBase != null && !activityBase.f11991m);
    }

    @Override // A.S2
    public final boolean isProcessorReady() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return !C3593b.f29849j;
    }

    public final void j(long j10) {
        Log.d(this.f6230a, A.c(j10, "setMaxDuration = "), new Object[0]);
        this.f6249o = j10;
    }

    public final void k(e.a aVar) {
        f fVar = this.f6253s;
        if (fVar != null) {
            fVar.cancel();
        }
        long totalDuration = (long) (((this.f6249o + 100) - this.f6238f0.getTotalDuration()) * this.f6248n);
        f fVar2 = new f(this, totalDuration, (long) (this.f6248n * 1000.0f), aVar);
        this.f6253s = fVar2;
        fVar2.start();
        Log.d(this.f6230a, "startRecordingTime " + totalDuration, new Object[0]);
    }

    public final void l() {
        Log.d(this.f6230a, "stopSdkPreview: ", new Object[0]);
        XmsTimeline xmsTimeline = a.C0103a.f8632a.d;
        if (this.f6234c0 && xmsTimeline != null) {
            xmsTimeline.stopPreview();
            this.f6234c0 = false;
        }
        XmsVideoTrack xmsVideoTrack = this.f6232b0;
        if (xmsVideoTrack != null) {
            xmsVideoTrack.removeAllClips();
            XmsContext.getInstance().releaseGraphicBuffer(0);
        }
    }

    public final void m() {
        if (this.f6258y.getAudioClip(0) != null) {
            this.f6258y.removeAllClips();
        }
        this.f6238f0 = this.f6233c.getCurrentWorkspaceItem();
        boolean zIsEmpty = TextUtils.isEmpty(this.f6246l);
        int i10 = this.f6243i;
        if (zIsEmpty) {
            this.f6258y.appendRecorderClipWithFps(i10);
        } else {
            this.f6258y.appendPreviewAudioClipWithFps(this.f6246l, i10).setInAndOut(this.f6238f0.getTotalDuration(), 2147483647L);
            w.d = false;
        }
        this.f6238f0.setOriginalSound(TextUtils.isEmpty(this.f6246l));
    }

    @Override // A.S2
    public final boolean onDrawFrame(Rect rect, int i10, int i11, boolean z4) {
        return this.f6240g0 > 2;
    }

    @Override // A.S2
    public final int skipFrameDrawnNum() {
        return 2;
    }

    public class a implements ExportCallback2 {
        public a() {
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
        public final void onExportCancel() {
            Log.d(h.this.f6230a, "onExportCancel: ", new Object[0]);
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
        public final void onExportFail() {
            h hVar = h.this;
            LogK.i(hVar.f6230a, "OnRecordFailed");
            hVar.d.clear();
            hVar.i(9);
            hVar.g();
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
        public final void onExportProgress(int i10) {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback2
        public final void onExportSuccess(int i10) {
            h hVar = h.this;
            Log.d(hVar.f6230a, C0644w3.i("record success duration ", i10), new Object[0]);
            final int i11 = (int) (i10 / hVar.f6248n);
            LiveWorkspaceItem liveWorkspaceItem = hVar.f6238f0;
            ActivityBase activityBase = hVar.f6237f.get();
            if (activityBase != null && liveWorkspaceItem != null) {
                Stack<k> stack = hVar.d;
                m.c cVar = new m.c(hVar.f6231a0, 0L, i11, hVar.f6248n);
                int iL = C3294f.l(C3294f.f(activityBase), C3294f.e());
                if (C3294f.z()) {
                    cVar.e = iL;
                }
                stack.push(cVar);
                int size = stack.size();
                String str = liveWorkspaceItem.getFolderPath() + File.separator + size + "_thumb_" + System.currentTimeMillis() + FUMediaConstants.IMAGE_FORMAT_JPG;
                int i12 = 2;
                Single.just(hVar.f6231a0).observeOn(Schedulers.io()).map(new x(this, 1)).map(new W0(str, i12)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new C0582k0(this, i12), new Y0(this, 3));
                VideoSegmentBean videoSegment = liveWorkspaceItem.getVideoSegment();
                LiveVideoClip liveVideoClipBuild = new LiveVideoClip.Builder().setSpeed(hVar.f6248n).setSegmentDuration(i11).setSegmentIndex(size).setVideoPath(hVar.f6231a0).setThumbPath(str).build();
                videoSegment.setOrientation(C3294f.f(activityBase));
                videoSegment.setMusic(hVar.f6246l);
                videoSegment.setMaxDuration(hVar.f6249o);
                videoSegment.setMusicName(s.a()[1]);
                videoSegment.getClipList().add(liveVideoClipBuild);
            }
            final long totalDuration = hVar.f6238f0.getTotalDuration();
            final XmsTimeline xmsTimeline = a.C0103a.f8632a.d;
            hVar.b.t(new Runnable() { // from class: Oc.g
                @Override // java.lang.Runnable
                public final void run() {
                    h.a aVar = this.f6224a;
                    long j10 = totalDuration;
                    int i13 = i11;
                    XmsTimeline xmsTimeline2 = xmsTimeline;
                    h.this.f6256w.lock();
                    if (j10 <= 500 && h.this.f6255u == 5) {
                        Log.d(h.this.f6230a, j.g(i13, "recording time = ", ", it's too short"), new Object[0]);
                        aVar.onExportFail();
                        return;
                    }
                    LogK.i(h.this.f6230a, "OnRecordFinish segments = " + Arrays.toString(h.this.d.toArray()));
                    if (h.this.f6255u == 6) {
                        h.this.i(3);
                    } else if (h.this.f6255u == 5) {
                        XmsTimeline xmsTimeline3 = a.C0103a.f8632a.d;
                        if (xmsTimeline3 != null && xmsTimeline2 == xmsTimeline3) {
                            Log.d(h.this.f6230a, "onExportSuccess: stopPreview", new Object[0]);
                            h.this.l();
                            h.this.f6240g0 = 0;
                        }
                        h.this.i(8);
                    }
                    h.this.f6256w.unlock();
                }
            });
        }

        @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
        public final void onExportSuccess() {
            Log.d(h.this.f6230a, "onExportSuccess: ", new Object[0]);
        }
    }
}
