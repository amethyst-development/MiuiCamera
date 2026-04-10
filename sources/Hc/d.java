package Hc;

import A.C0589l2;
import A.C0594m2;
import A.N;
import A.RunnableC0616r0;
import A.RunnableC0648x2;
import A.W2;
import Bg.l;
import Te.a;
import Xb.G;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.view.Surface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.milive.FragmentLiveReview;
import com.xiaomi.microfilm.milive.b;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.milab.videosdk.XmsAudioTrack;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.milab.videosdk.XmsVideoTrack;
import com.xiaomi.milab.videosdk.interfaces.ExportCallback;
import d0.k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p4.C3134a;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements b.a, ExportCallback {
    public ParcelFileDescriptor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FragmentLiveReview.b f3445c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f3448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f3449i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3455o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public SurfaceTexture f3456p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public XmsAudioTrack f3457q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public XmsVideoTrack f3458r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3459s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3444a = "MiLiveProPlayer@" + hashCode();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3450j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3451k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3452l = 44100;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3453m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3454n = 96000;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3460t = -1;

    public d(Context context) {
        MiLiveModule.loadLibs(context, hashCode());
        this.f3459s = false;
    }

    @JacocoForceIgnore
    public static String l(int i10) {
        return i10 != -1 ? i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? "UNKNOWN" : "COMPOSED" : "COMPOSING" : "PREPARE" : "IDLE" : "ERROR";
    }

    @JacocoForceIgnore
    public static String m(int i10) {
        return i10 != -1 ? i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "UNKNOWN" : "PAUSE" : "PREVIEWING" : "PENDING_START" : "PREPARE" : "IDLE" : "ERROR";
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void a() {
        if (this.f3450j == 3) {
            l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0648x2(this, 5));
        }
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    @JacocoForceIgnore
    public final void b(String str) {
        Te.a aVar;
        XmsTimeline xmsTimeline;
        StringBuilder sbI = N.i("startCompose path = ", str, ", state = ");
        sbI.append(l(this.f3451k));
        String str2 = this.f3444a;
        Log.d(str2, sbI.toString(), new Object[0]);
        if ((this.f3451k == 1 || this.f3450j == 4) && (xmsTimeline = (aVar = a.C0103a.f8632a).e) != null) {
            if (!aVar.c(xmsTimeline)) {
                n();
            }
            o(2);
            Log.d(str2, "startCompose +", new Object[0]);
            xmsTimeline.resetInAndOut();
            XmsContext xmsContext = XmsContext.getInstance();
            int i10 = this.f3446f;
            int i11 = this.f3447g;
            xmsContext.exportTimeline(xmsTimeline, str, i10, i11, 30, i10 * i11 * 10, 1, this.f3452l, this.f3453m, this.f3454n);
            Log.d(str2, "startCompose -", new Object[0]);
        }
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void c() {
        Log.d(this.f3444a, "stopPlayer state = ".concat(m(this.f3450j)), new Object[0]);
        int i10 = this.f3450j;
        if (i10 == 3 || i10 == 4) {
            if (!G.c()) {
                l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0616r0(this, 4));
                return;
            }
            XmsTimeline xmsTimeline = a.C0103a.f8632a.e;
            if (xmsTimeline != null) {
                XmsContext.getInstance().stop(xmsTimeline);
                this.f3459s = false;
            }
            p(1);
        }
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void d() {
        Te.a aVar = a.C0103a.f8632a;
        XmsTimeline xmsTimeline = aVar.e;
        if (xmsTimeline == null || aVar.c(xmsTimeline)) {
            return;
        }
        p(4);
        n();
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void e(SurfaceTexture surfaceTexture) {
        String str = this.f3444a;
        Log.d(str, "startPlayer state = " + m(this.f3450j) + ",texture = " + surfaceTexture, new Object[0]);
        if (this.f3450j == 1) {
            int i10 = this.f3446f;
            int i11 = this.f3447g;
            if (this.e > 0 && this.d > 0 && i10 > 0 && i11 > 0) {
                Log.d(str, "initMediaPlayer", new Object[0]);
            }
            this.f3456p = surfaceTexture;
            if (n()) {
                XmsContext.getInstance().resume(a.C0103a.f8632a.e);
                p(2);
                p(3);
            }
        }
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    @JacocoForceIgnore
    public final void f() {
        XmsTimeline xmsTimeline = a.C0103a.f8632a.e;
        if (this.f3451k != 2 || xmsTimeline == null) {
            return;
        }
        XmsContext.getInstance().cancelExport(xmsTimeline);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x004c  */
    @Override // com.xiaomi.microfilm.milive.b.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int i10, int i11, int i12, int i13, ArrayList arrayList, String str, int i14, SurfaceTexture surfaceTexture) {
        StringBuilder sbB = C0589l2.b(i10, i11, "init video size = ", "x", ", preview size = ");
        androidx.concurrent.futures.a.h(sbB, i12, "x", i13, ", data = ");
        sbB.append(Arrays.toString(arrayList.toArray()));
        sbB.append(", audioPath = ");
        sbB.append(str);
        Log.d(this.f3444a, sbB.toString(), new Object[0]);
        if (C3294f.f28108n) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                this.d = Math.min(i10, i11);
                this.e = Math.max(i10, i11);
            } else {
                this.d = Math.max(i10, i11);
                this.e = Math.min(i10, i11);
            }
        }
        this.f3455o = i14;
        this.f3446f = i12;
        this.f3447g = i13;
        this.f3448h = arrayList;
        this.f3449i = str;
        this.f3456p = surfaceTexture;
        p(1);
        o(1);
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void h(C3134a c3134a) {
        Te.a aVar;
        XmsTimeline xmsTimeline;
        String str = this.f3444a;
        Log.d(str, "startCompose videoFile = " + c3134a + ", state = " + l(this.f3451k), new Object[0]);
        if ((this.f3451k == 1 || this.f3450j == 4) && (xmsTimeline = (aVar = a.C0103a.f8632a).e) != null) {
            if (!aVar.c(xmsTimeline)) {
                n();
            }
            o(2);
            this.b = c3134a.e();
            Log.d(str, "startCompose E ", new Object[0]);
            ParcelFileDescriptor parcelFileDescriptor = this.b;
            if (parcelFileDescriptor != null) {
                Log.d(str, "fileDescriptor.valid = " + parcelFileDescriptor.getFileDescriptor().valid(), new Object[0]);
                xmsTimeline.resetInAndOut();
                XmsContext.getInstance().exportTimeline(xmsTimeline, this.b.getFd(), this.e, this.d, 30, this.f3446f * this.f3447g * 10, 1, this.f3452l, this.f3453m, this.f3454n, this.f3455o, false, 2);
            }
            Log.d(str, "startCompose X", new Object[0]);
        }
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void i(FragmentLiveReview.b bVar) {
        this.f3445c = bVar;
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void j() {
        if (this.f3450j == 4) {
            XmsTimeline xmsTimeline = a.C0103a.f8632a.e;
            if (xmsTimeline != null) {
                XmsContext.getInstance().resume(xmsTimeline);
            }
            p(3);
        }
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void k() {
        if (this.f3451k == 2) {
            f();
            o(1);
            p(1);
        }
    }

    public final boolean n() {
        Te.a aVar = a.C0103a.f8632a;
        XmsTimeline xmsTimeline = aVar.e;
        if (xmsTimeline == null) {
            return false;
        }
        String str = this.f3444a;
        Log.d(str, "initPlayTimeLine", new Object[0]);
        if (!aVar.c(xmsTimeline)) {
            aVar.f8629c.put(xmsTimeline, Boolean.TRUE);
            xmsTimeline.setProfile(this.f3446f, this.f3447g, 30.0d);
            this.f3458r = xmsTimeline.appendVideoTrack();
            XmsAudioTrack xmsAudioTrackAppendAudioTrack = xmsTimeline.appendAudioTrack();
            this.f3457q = xmsAudioTrackAppendAudioTrack;
            xmsAudioTrackAppendAudioTrack.addAudioEffect("audio.fadeout", "");
            this.f3459s = false;
        }
        if (this.f3456p != null && !this.f3459s) {
            Log.d(str, C0594m2.i(this.f3448h, new StringBuilder("updateTimeLineClip: mSegmentData size ")), new Object[0]);
            this.f3459s = true;
            XmsContext.getInstance().setExportCallback(this);
            Surface surface = new Surface(this.f3456p);
            xmsTimeline.setAutoForceSync();
            xmsTimeline.attachSurface(surface);
            xmsTimeline.resizeRenderBuffer(this.f3446f, this.f3447g);
            if (this.f3458r == null || this.f3457q == null) {
                this.f3458r = xmsTimeline.getVideoTrack(0);
                this.f3457q = xmsTimeline.getAudioTrack(0);
            }
            if (this.f3458r.getVideoClip(0) != null) {
                this.f3458r.removeAllClips();
                XmsContext.getInstance().releaseGraphicBuffer(1);
            }
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            Iterator it = this.f3448h.iterator();
            while (it.hasNext()) {
                Log.d(str, "append out " + this.f3458r.appendVideoClip(((k) it.next()).getPath()).getOut() + " forceSoftDecoder: false", new Object[0]);
            }
            if (this.f3457q.getAudioClip(0) != null) {
                this.f3457q.removeAllClips();
            }
            if (!TextUtils.isEmpty(this.f3449i)) {
                this.f3458r.addAudioEffect("audio.mute", "");
                this.f3457q.appendAudioClip(this.f3449i, 0L, xmsTimeline.getDuration());
            }
            xmsTimeline.setInAndOut(0L, xmsTimeline.getDuration(), true);
            XmsContext.getInstance().prepareTimeline(xmsTimeline, 0);
        }
        return true;
    }

    public final void o(int i10) {
        if (this.f3451k != i10) {
            Log.d(this.f3444a, "ComposeState state change from " + l(this.f3451k) + " to " + l(i10), new Object[0]);
            this.f3451k = i10;
            FragmentLiveReview.b bVar = this.f3445c;
            if (bVar != null) {
                bVar.a1(i10);
            }
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            if (i10 != -1 && i10 != 1) {
                if (i10 == 2) {
                    this.f3460t = P9.c.b().f(8000, 1);
                    return;
                } else if (i10 != 3) {
                    return;
                }
            }
            P9.c.b().i(this.f3460t);
        }
    }

    @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
    public final void onExportCancel() {
    }

    @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
    public final void onExportFail() {
        String str = this.f3444a;
        Log.d(str, "Compose notifier OnReceiveFailed", new Object[0]);
        o(-1);
        o(1);
        if (this.b != null) {
            Log.d(str, "close fd", new Object[0]);
            try {
                this.b.close();
            } catch (IOException e) {
                Log.w(str, e);
            }
        }
    }

    @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
    public final void onExportProgress(int i10) {
    }

    @Override // com.xiaomi.milab.videosdk.interfaces.ExportCallback
    public final void onExportSuccess() {
        String str = this.f3444a;
        Log.d(str, "Compose notifier OnReceiveFinish", new Object[0]);
        o(3);
        if (this.b != null) {
            Log.d(str, "close fd", new Object[0]);
            try {
                this.b.close();
            } catch (IOException e) {
                Log.w(str, e);
            }
        }
    }

    public final void p(int i10) {
        if (this.f3450j != i10) {
            Log.d(this.f3444a, "Player state change from " + m(this.f3450j) + " to " + m(i10), new Object[0]);
            this.f3450j = i10;
            FragmentLiveReview.b bVar = this.f3445c;
            if (bVar != null) {
                bVar.a(i10);
            }
        }
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void release() {
        Log.d(this.f3444a, "release", new Object[0]);
        if (this.f3450j != 0) {
            p(1);
        }
        if (this.f3451k != 0) {
            o(1);
        }
        l.u(CameraSchedulers.sMainThreadScheduler, new W2(this, 2));
    }
}
