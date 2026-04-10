package com.xiaomi.microfilm.milive;

import A.C0589l2;
import A.N;
import android.graphics.SurfaceTexture;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.view.Surface;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.microfilm.milive.FragmentLiveReview;
import com.xiaomi.microfilm.milive.b;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.recordmediaprocess.EffectMediaPlayer;
import com.xiaomi.recordmediaprocess.EffectNotifier;
import com.xiaomi.recordmediaprocess.MediaComposeFile;
import com.xiaomi.recordmediaprocess.MediaEffectGraph;
import d0.k;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import p4.C3134a;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements b.a {
    public MediaEffectGraph b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MediaComposeFile f18815c;
    public EffectMediaPlayer d;
    public ParcelFileDescriptor e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FragmentLiveReview.b f18816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18817g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f18818h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f18819i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f18820j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f18821k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f18822l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18814a = "MiLivePlayer@" + hashCode();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f18823m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f18824n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final a f18825o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b f18826p = new b();

    public class a implements EffectNotifier {
        public a() {
        }

        @Override // com.xiaomi.recordmediaprocess.EffectNotifier
        @JacocoForceIgnore
        public final void OnReceiveFailed() {
            c cVar = c.this;
            Log.d(cVar.f18814a, "player notifier OnReceiveFailed", new Object[0]);
            cVar.r(-1);
        }

        @Override // com.xiaomi.recordmediaprocess.EffectNotifier
        @JacocoForceIgnore
        public final void OnReceiveFinish() {
            Log.d(c.this.f18814a, "player notifier OnReceiveFinish", new Object[0]);
        }
    }

    public class b implements EffectNotifier {
        public b() {
        }

        @Override // com.xiaomi.recordmediaprocess.EffectNotifier
        @JacocoForceIgnore
        public final void OnReceiveFailed() {
            c cVar = c.this;
            Log.d(cVar.f18814a, "Compose notifier OnReceiveFailed", new Object[0]);
            cVar.q(-1);
            cVar.q(1);
            if (cVar.e != null) {
                String str = cVar.f18814a;
                Log.d(str, "close fd", new Object[0]);
                try {
                    cVar.e.close();
                } catch (IOException e) {
                    Log.w(str, e);
                }
            }
        }

        @Override // com.xiaomi.recordmediaprocess.EffectNotifier
        public final void OnReceiveFinish() {
            c cVar = c.this;
            Log.d(cVar.f18814a, "Compose notifier OnReceiveFinish", new Object[0]);
            cVar.q(3);
            if (cVar.e != null) {
                String str = cVar.f18814a;
                Log.d(str, "close fd", new Object[0]);
                try {
                    cVar.e.close();
                } catch (IOException e) {
                    Log.w(str, e);
                }
            }
        }
    }

    public c(FragmentActivity fragmentActivity) {
        MiLiveModule.loadLibs(fragmentActivity.getApplicationContext(), hashCode());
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
        if (this.f18823m == 3) {
            this.d.PausePreView();
            r(4);
        }
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    @JacocoForceIgnore
    public final void b(String str) {
        StringBuilder sbI = N.i("startCompose path = ", str, ", state = ");
        sbI.append(l(this.f18824n));
        String str2 = this.f18814a;
        Log.d(str2, sbI.toString(), new Object[0]);
        if (this.f18824n == 1 || this.f18823m == 4) {
            o();
            q(2);
            Log.d(str2, "startCompose +", new Object[0]);
            this.f18815c.SetComposeFileName(str);
            this.f18815c.BeginCompose();
            Log.d(str2, "startCompose -", new Object[0]);
        }
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void c() {
        Log.d(this.f18814a, "stopPlayer state = ".concat(m(this.f18823m)), new Object[0]);
        int i10 = this.f18823m;
        if (i10 == 3 || i10 == 4) {
            this.d.StopPreView();
            r(1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006f  */
    @Override // com.xiaomi.microfilm.milive.b.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(SurfaceTexture surfaceTexture) {
        String str = this.f18814a;
        Log.d(str, "startPlayer state = " + m(this.f18823m) + ",texture = " + surfaceTexture, new Object[0]);
        if (this.f18823m == 1) {
            int i10 = this.f18819i;
            int i11 = this.f18820j;
            if (this.f18818h > 0 && this.f18817g > 0 && i10 > 0 && i11 > 0) {
                n();
                EffectMediaPlayer effectMediaPlayer = new EffectMediaPlayer(this.b);
                this.d = effectMediaPlayer;
                effectMediaPlayer.ConstructMediaPlayer();
                this.d.SetPlayerNotify(this.f18825o);
                this.d.SetPlayLoop(true);
                if (C3294f.z()) {
                    boolean z4 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.getClass();
                    if (C3593b.T()) {
                        this.d.setGravity(EffectMediaPlayer.SurfaceGravity.SurfaceGravityResizeAspect, i10, i11);
                    } else {
                        this.d.setGravity(EffectMediaPlayer.SurfaceGravity.SurfaceGravityResizeAspectFit, i10, i11);
                    }
                    this.d.SetGraphLoop(true);
                    this.d.EnableUserAdjustRotatePlay(true);
                    Log.d(str, "initMediaPlayer", new Object[0]);
                }
            }
            this.d.SetViewSurface(new Surface(surfaceTexture));
            r(2);
            this.d.StartPreView();
            r(3);
        }
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    @JacocoForceIgnore
    public final void f() {
        if (this.f18824n == 2) {
            this.f18815c.CancelCompose();
        }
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
        Log.d(this.f18814a, sbB.toString(), new Object[0]);
        if (C3294f.f28108n) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                this.f18817g = Math.min(i10, i11);
                this.f18818h = Math.max(i10, i11);
            } else {
                this.f18817g = Math.max(i10, i11);
                this.f18818h = Math.min(i10, i11);
            }
        }
        this.f18819i = i12;
        this.f18820j = i13;
        this.f18821k = arrayList;
        this.f18822l = str;
        r(1);
        q(1);
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void h(C3134a c3134a) {
        String str = this.f18814a;
        Log.d(str, "startCompose videoFile = " + c3134a + ", state = " + l(this.f18824n), new Object[0]);
        if (this.f18824n == 1 || this.f18823m == 4) {
            o();
            q(2);
            this.e = c3134a.e();
            Log.d(str, "startCompose E ", new Object[0]);
            ParcelFileDescriptor parcelFileDescriptor = this.e;
            if (parcelFileDescriptor != null) {
                FileDescriptor fileDescriptor = parcelFileDescriptor.getFileDescriptor();
                Log.d(str, "fileDescriptor.valid = " + fileDescriptor.valid(), new Object[0]);
                this.f18815c.SetComposeFileFd(fileDescriptor);
                this.f18815c.BeginCompose();
            }
            Log.d(str, "startCompose X", new Object[0]);
        }
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void i(FragmentLiveReview.b bVar) {
        this.f18816f = bVar;
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void j() {
        if (this.f18823m == 4) {
            this.d.ResumePreView();
            r(3);
        }
    }

    public final void n() {
        ArrayList arrayList = this.f18821k;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        p();
        Log.d(this.f18814a, "initEffectGraph mSegmentData = " + Arrays.toString(this.f18821k.toArray()), new Object[0]);
        String[] strArr = new String[this.f18821k.size()];
        float[] fArr = new float[this.f18821k.size()];
        for (int i10 = 0; i10 < this.f18821k.size(); i10++) {
            strArr[i10] = ((k) this.f18821k.get(i10)).getPath();
            fArr[i10] = ((k) this.f18821k.get(i10)).getSpeed();
        }
        MediaEffectGraph mediaEffectGraph = new MediaEffectGraph();
        this.b = mediaEffectGraph;
        mediaEffectGraph.ConstructMediaEffectGraph();
        this.b.AddSourcesAndEffectBySourcesPath(strArr, fArr);
        if (TextUtils.isEmpty(this.f18822l)) {
            return;
        }
        this.b.SetAudioMute(true);
        this.b.AddAudioTrack(this.f18822l, false);
    }

    public final void o() {
        if (this.f18818h <= 0 || this.f18817g <= 0) {
            return;
        }
        n();
        MediaComposeFile mediaComposeFile = new MediaComposeFile(this.b);
        this.f18815c = mediaComposeFile;
        mediaComposeFile.ConstructMediaComposeFile(this.f18817g, this.f18818h, 14680064, 30, this.f18826p);
    }

    public final void p() {
        EffectMediaPlayer effectMediaPlayer = this.d;
        if (effectMediaPlayer != null) {
            effectMediaPlayer.DestructMediaPlayer();
            this.d = null;
        }
        MediaComposeFile mediaComposeFile = this.f18815c;
        if (mediaComposeFile != null) {
            mediaComposeFile.DestructMediaComposeFile();
            this.f18815c = null;
        }
        MediaEffectGraph mediaEffectGraph = this.b;
        if (mediaEffectGraph != null) {
            mediaEffectGraph.DestructMediaEffectGraph();
            this.b = null;
        }
    }

    public final void q(int i10) {
        if (this.f18824n != i10) {
            Log.d(this.f18814a, "ComposeState state change from " + l(this.f18824n) + " to " + l(i10), new Object[0]);
            this.f18824n = i10;
            FragmentLiveReview.b bVar = this.f18816f;
            if (bVar != null) {
                bVar.a1(i10);
            }
        }
    }

    public final void r(int i10) {
        if (this.f18823m != i10) {
            Log.d(this.f18814a, "Player state change from " + m(this.f18823m) + " to " + m(i10), new Object[0]);
            this.f18823m = i10;
            FragmentLiveReview.b bVar = this.f18816f;
            if (bVar != null) {
                bVar.a(i10);
            }
        }
    }

    @Override // com.xiaomi.microfilm.milive.b.a
    public final void release() {
        Log.d(this.f18814a, "release", new Object[0]);
        p();
        if (this.f18823m != 0) {
            r(1);
        }
        if (this.f18824n != 0) {
            q(1);
        }
        MiLiveModule.unloadLibs(hashCode());
    }
}
