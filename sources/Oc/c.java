package Oc;

import A.C0589l2;
import A.C0644w3;
import A.D1;
import A.E1;
import A.RunnableC0549d2;
import A.S3;
import A.U3;
import A.W2;
import A3.F;
import Bg.l;
import Qc.w;
import Te.a;
import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.view.Surface;
import com.android.camera.ActivityBase;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.milive.FragmentLiveReview;
import com.xiaomi.microfilm.milive.b;
import com.xiaomi.milab.videosdk.VideoMerger;
import com.xiaomi.milab.videosdk.XmsAudioTrack;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.milab.videosdk.XmsVideoTrack;
import com.xiaomi.milab.videosdk.interfaces.ExportCallback;
import com.xiaomi.milive.data.LiveMasterProcessing;
import com.xiaomi.milive.data.LiveVideoClip;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p4.C3134a;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements b.a, ExportCallback {
    public final LiveMasterProcessing b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference<ActivityBase> f6200c;
    public ParcelFileDescriptor d;
    public b.InterfaceC0272b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6203h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6204i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f6205j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f6206k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6210o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public SurfaceTexture f6211p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public XmsAudioTrack f6212q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public XmsVideoTrack f6213r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f6214s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List<LiveVideoClip> f6216u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f6217v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6199a = "MiLiveMasterPlayer@" + hashCode();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f6207l = 44100;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f6208m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f6209n = 96000;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile int f6215t = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f6218w = -1;

    public c(ActivityBase activityBase) {
        this.f6200c = new WeakReference<>(activityBase);
        MiLiveMasterModule.loadLibs(activityBase.getApplicationContext(), hashCode());
        this.b = (LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class);
        this.f6214s = false;
    }

    @JacocoForceIgnore
    public static String l(int i10) {
        return i10 != -1 ? i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? "UNKNOWN" : "COMPOSED" : "COMPOSING" : "PREPARE" : "IDLE" : "ERROR";
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void a() {
        l.u(CameraSchedulers.sSDKScheduler, new E1(this, 5));
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    @JacocoForceIgnore
    public final void b(String str) {
        l.u(CameraSchedulers.sSDKScheduler, new RunnableC0549d2(3, this, str));
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void c() {
        l.u(CameraSchedulers.sSDKScheduler, new D1(this, 4));
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void d() {
        Log.d(this.f6199a, "preparePlayer: ", new Object[0]);
        l.u(CameraSchedulers.sSDKScheduler, new U3(this, 6));
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void e(SurfaceTexture surfaceTexture) {
        l.u(CameraSchedulers.sSDKScheduler, new F(this, 9));
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    @JacocoForceIgnore
    public final void f() {
        l.u(CameraSchedulers.sSDKScheduler, new W2(this, 6));
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void g(int i10, int i11, int i12, int i13, ArrayList arrayList, String str, int i14, SurfaceTexture surfaceTexture) {
        StringBuilder sbB = C0589l2.b(i10, i11, "init video size = ", "x", ", preview size = ");
        androidx.concurrent.futures.a.h(sbB, i12, "x", i13, ", audioPath = ");
        sbB.append(str);
        Log.d(this.f6199a, sbB.toString(), new Object[0]);
        if (C3294f.f28108n && C3290b.U()) {
            this.f6201f = Math.min(i10, i11);
            this.f6202g = Math.max(i10, i11);
        } else {
            this.f6201f = Math.max(i10, i11);
            this.f6202g = Math.min(i10, i11);
        }
        this.f6210o = i14;
        this.f6203h = i12;
        this.f6204i = i13;
        this.f6205j = str;
        this.f6211p = surfaceTexture;
        n(1);
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    @SuppressLint({"RestrictedApi"})
    public final void h(C3134a c3134a) {
        boolean z4;
        String str;
        int iF;
        ActivityBase activityBase = this.f6200c.get();
        if (activityBase == null) {
            return;
        }
        List<LiveVideoClip> list = this.f6216u;
        if (list != null && list.size() != 0) {
            this.b.updateState(13);
            VideoMerger videoMerger = new VideoMerger();
            ArrayList<String> arrayList = new ArrayList<>();
            Iterator<LiveVideoClip> it = this.f6216u.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                LiveVideoClip next = it.next();
                if (next.getSpeed() != 1.0f) {
                    arrayList.clear();
                    break;
                }
                arrayList.add(next.getPath());
            }
            if (!arrayList.isEmpty()) {
                boolean z7 = w.d;
                String str2 = this.f6205j;
                if (TextUtils.isEmpty(str2)) {
                    str = null;
                    z4 = false;
                } else {
                    z4 = z7;
                    str = str2;
                }
                int i10 = activityBase.f11995o;
                if (C3294f.f28108n) {
                    iF = i10 == 180 ? 360 - C3294f.f(activityBase) : -i10;
                } else {
                    iF = i10;
                }
                String str3 = this.f6199a;
                Log.d(str3, "videoMerger: begin isMixAudio " + z4 + " audioPath " + str + " orientation " + iF, new Object[0]);
                videoMerger.merger(c3134a.d(), arrayList, str, z4, iF);
                n(3);
                Log.d(str3, "videoMerger: end", new Object[0]);
                return;
            }
        }
        l.u(CameraSchedulers.sSDKScheduler, new I.a(2, this, c3134a));
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void i(FragmentLiveReview.b bVar) {
        this.e = bVar;
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void j() {
        l.u(CameraSchedulers.sSDKScheduler, new S3(this, 10));
    }

    public final boolean m() {
        Te.a aVar = a.C0103a.f8632a;
        XmsTimeline xmsTimeline = aVar.e;
        if (xmsTimeline == null) {
            return false;
        }
        boolean zC = aVar.c(xmsTimeline);
        String str = this.f6199a;
        if (!zC) {
            Log.d(str, "initPlayTimeLine", new Object[0]);
            aVar.f8629c.put(xmsTimeline, Boolean.TRUE);
            xmsTimeline.setProfile(this.f6203h, this.f6204i, 30.0d);
            XmsVideoTrack xmsVideoTrackAppendVideoTrack = xmsTimeline.appendVideoTrack();
            this.f6213r = xmsVideoTrackAppendVideoTrack;
            xmsVideoTrackAppendVideoTrack.addAudioEffect("audio.fadeInAndOutCommon", "");
            XmsAudioTrack xmsAudioTrackAppendAudioTrack = xmsTimeline.appendAudioTrack();
            this.f6212q = xmsAudioTrackAppendAudioTrack;
            xmsAudioTrackAppendAudioTrack.addAudioEffect("audio.fadeout", "");
            this.f6214s = false;
        }
        if (this.f6211p == null || this.f6214s) {
            Log.d(str, "isTimeLinePrepared " + this.f6214s, new Object[0]);
        } else {
            Log.d(str, "updateTimeLineClip: mSegmentData size " + this.f6216u.size(), new Object[0]);
            this.f6214s = true;
            XmsContext.getInstance().setExportCallback(this);
            Surface surface = new Surface(this.f6211p);
            xmsTimeline.setAutoForceSync();
            xmsTimeline.attachSurface(surface);
            xmsTimeline.resizeRenderBuffer(this.f6203h, this.f6204i);
            if (this.f6213r == null || this.f6212q == null) {
                this.f6213r = xmsTimeline.getVideoTrack(0);
                this.f6212q = xmsTimeline.getAudioTrack(0);
            }
            if (this.f6213r.getVideoClip(0) != null) {
                this.f6213r.removeAllClips();
                XmsContext.getInstance().releaseGraphicBuffer(1);
            }
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            Iterator<LiveVideoClip> it = this.f6216u.iterator();
            while (it.hasNext()) {
                Log.d(str, "append out " + this.f6213r.appendVideoClip(it.next().getPath()).getOut() + " forceSoftDecoder: false", new Object[0]);
            }
            if (this.f6212q.getAudioClip(0) != null) {
                this.f6212q.removeAllClips();
            }
            if (!TextUtils.isEmpty(this.f6205j)) {
                this.f6213r.addAudioEffect("audio.mute", "");
                this.f6212q.appendAudioClip(this.f6205j, 0L, xmsTimeline.getDuration());
            }
            xmsTimeline.setInAndOut(0L, xmsTimeline.getDuration(), true);
            XmsContext.getInstance().prepareTimeline(xmsTimeline, 0);
            this.b.updateState(8);
        }
        return true;
    }

    public final void n(int i10) {
        if (this.f6215t != i10) {
            Log.d(this.f6199a, "ComposeState state change from " + l(this.f6215t) + " to " + l(i10), new Object[0]);
            this.f6215t = i10;
            b.InterfaceC0272b interfaceC0272b = this.e;
            if (interfaceC0272b != null) {
                interfaceC0272b.a1(this.f6215t);
            }
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        if (i10 != -1 && i10 != 1) {
            if (i10 == 2) {
                this.f6218w = P9.c.b().f(8000, 1);
                return;
            } else if (i10 != 3) {
                return;
            }
        }
        P9.c.b().i(this.f6218w);
    }

    @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
    public final void onExportCancel() {
        Log.d(this.f6199a, "onExportCancel: ", new Object[0]);
    }

    @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
    public final void onExportFail() {
        String str = this.f6199a;
        Log.d(str, "Compose notifier OnReceiveFailed", new Object[0]);
        n(-1);
        n(1);
        if (this.d != null) {
            Log.d(str, "close fd", new Object[0]);
            try {
                this.d.close();
            } catch (IOException e) {
                Log.w(str, e);
            }
        }
    }

    @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
    public final void onExportProgress(int i10) {
        Log.d(this.f6199a, C0644w3.i("onExportProgress i: ", i10), new Object[0]);
    }

    @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
    public final void onExportSuccess() {
        String str = this.f6199a;
        Log.d(str, "Compose notifier OnReceiveFinish", new Object[0]);
        n(3);
        if (this.d != null) {
            Log.d(str, "close fd", new Object[0]);
            try {
                this.d.close();
            } catch (IOException e) {
                Log.w(str, e);
            }
        }
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void release() {
        Te.a aVar = a.C0103a.f8632a;
        XmsTimeline xmsTimeline = aVar.e;
        if (xmsTimeline != null) {
            Log.d(this.f6199a, "release: ", new Object[0]);
            XmsContext.getInstance().cancelExport(xmsTimeline);
            XmsContext.getInstance().stop(xmsTimeline);
            aVar.e();
            XmsContext.getInstance().releaseGraphicBuffer(1);
            XmsContext.getInstance().setExportCallback(null);
            this.b.updateState(1);
        }
    }
}
