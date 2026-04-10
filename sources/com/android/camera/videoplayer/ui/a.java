package com.android.camera.videoplayer.ui;

import A.B2;
import A3.C0671c2;
import android.content.res.AssetFileDescriptor;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Surface;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements MediaPlayer.OnErrorListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnInfoListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnVideoSizeChangedListener {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final boolean f17208m = u5.a.f28738a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17209a;
    public ScheduledFuture<?> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Surface f17210c;
    public final Handler d = new Handler(Looper.getMainLooper());
    public final MediaPlayer e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference<f> f17211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public WeakReference f17212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference f17213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ScheduledExecutorService f17214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RunnableC0219a f17215j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f17216k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f17217l;

    /* JADX INFO: renamed from: com.android.camera.videoplayer.ui.a$a, reason: collision with other inner class name */
    public class RunnableC0219a implements Runnable {
        public RunnableC0219a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z4 = a.f17208m;
            a aVar = a.this;
            if (z4) {
                C0671c2.G(aVar.f17209a, ">> run, onVideoPreparedMainThread");
            }
            e eVar = (e) aVar.f17212g.get();
            if (eVar != null) {
                eVar.a();
            }
            if (z4) {
                C0671c2.G(aVar.f17209a, "<< run, onVideoPreparedMainThread");
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z4 = a.f17208m;
            a aVar = a.this;
            if (z4) {
                C0671c2.G(aVar.f17209a, ">> run, onVideoPreparedMainThread");
            }
            e eVar = (e) aVar.f17212g.get();
            if (eVar != null) {
                eVar.c(1, IMediaPlayer.MEDIA_ERROR_IO);
            }
            if (z4) {
                C0671c2.G(aVar.f17209a, "<< run, onVideoPreparedMainThread");
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z4 = a.f17208m;
            a aVar = a.this;
            if (z4) {
                C0671c2.G(aVar.f17209a, ">> run, onVideoStoppedMainThread");
            }
            e eVar = (e) aVar.f17212g.get();
            if (eVar != null) {
                eVar.e();
            }
            if (z4) {
                C0671c2.G(aVar.f17209a, "<< run, onVideoStoppedMainThread");
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            synchronized (aVar.f17211f) {
                try {
                    if (((g) aVar.f17213h.get()) != null && aVar.f17211f.get() == f.d) {
                        aVar.e.getCurrentPosition();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public interface e {
        void a();

        void b(int i10, int i11);

        void c(int i10, int i11);

        void d();

        void e();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f17222a;
        public static final f b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f f17223c;
        public static final f d;
        public static final f e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final f f17224f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final f f17225g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final f f17226h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final /* synthetic */ f[] f17227i;

        static {
            f fVar = new f("IDLE", 0);
            f17222a = fVar;
            f fVar2 = new f("INITIALIZED", 1);
            b = fVar2;
            f fVar3 = new f("PREPARING", 2);
            f fVar4 = new f("PREPARED", 3);
            f17223c = fVar4;
            f fVar5 = new f("STARTED", 4);
            d = fVar5;
            f fVar6 = new f("PAUSED", 5);
            f fVar7 = new f("STOPPED", 6);
            e = fVar7;
            f fVar8 = new f("PLAYBACK_COMPLETED", 7);
            f17224f = fVar8;
            f fVar9 = new f("END", 8);
            f17225g = fVar9;
            f fVar10 = new f("ERROR", 9);
            f17226h = fVar10;
            f17227i = new f[]{fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, fVar9, fVar10};
        }

        public f() {
            throw null;
        }

        public static f valueOf(String str) {
            return (f) Enum.valueOf(f.class, str);
        }

        public static f[] values() {
            return (f[]) f17227i.clone();
        }
    }

    public interface g {
    }

    public a(MediaPlayer mediaPlayer) {
        AtomicReference<f> atomicReference = new AtomicReference<>();
        this.f17211f = atomicReference;
        this.f17214i = Executors.newScheduledThreadPool(1);
        this.f17215j = new RunnableC0219a();
        this.f17216k = new c();
        this.f17217l = new d();
        String str = "" + this;
        this.f17209a = str;
        boolean z4 = f17208m;
        if (z4) {
            C0671c2.G(str, "constructor of MediaPlayerWrapper");
        }
        if (z4) {
            C0671c2.G(str, "constructor of MediaPlayerWrapper, main Looper " + Looper.getMainLooper());
        }
        if (z4) {
            C0671c2.G(str, "constructor of MediaPlayerWrapper, my Looper " + Looper.myLooper());
        }
        if (Looper.myLooper() != null) {
            throw new RuntimeException("myLooper not null, a bug in some MediaPlayer implementation cause that listeners are not called at all. Please use a thread without Looper");
        }
        this.e = mediaPlayer;
        atomicReference.set(f.f17222a);
        mediaPlayer.setOnVideoSizeChangedListener(this);
        mediaPlayer.setOnCompletionListener(this);
        mediaPlayer.setOnErrorListener(this);
        mediaPlayer.setOnBufferingUpdateListener(this);
        mediaPlayer.setOnInfoListener(this);
        this.f17212g = new WeakReference(null);
        this.f17213h = new WeakReference(null);
    }

    public final void a() {
        boolean z4 = f17208m;
        if (z4) {
            C0671c2.G(this.f17209a, ">> clearAll, mState " + this.f17211f);
        }
        synchronized (this.f17211f) {
            this.e.setOnVideoSizeChangedListener(null);
            this.e.setOnCompletionListener(null);
            this.e.setOnErrorListener(null);
            this.e.setOnBufferingUpdateListener(null);
            this.e.setOnInfoListener(null);
        }
        if (z4) {
            C0671c2.G(this.f17209a, "<< clearAll, mState " + this.f17211f);
        }
    }

    public final void b(IOException iOException) {
        if (f17208m) {
            Log.e(this.f17209a, C0671c2.c("catch IO exception [" + iOException + "]"));
        }
        this.f17211f.set(f.f17226h);
        e eVar = (e) this.f17212g.get();
        if (eVar != null) {
            eVar.c(1, IMediaPlayer.MEDIA_ERROR_IO);
        }
        if (this.f17212g.get() != null) {
            this.d.post(new b());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0074 A[Catch: all -> 0x004c, DONT_GENERATE, FALL_THROUGH, TRY_LEAVE, TryCatch #1 {, blocks: (B:7:0x0020, B:10:0x0030, B:12:0x0044, B:27:0x008f, B:28:0x00a2, B:22:0x0074, B:20:0x0052, B:21:0x0056), top: B:31:0x0020, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        if (f17208m) {
            C0671c2.G(this.f17209a, ">> prepare, mState " + this.f17211f);
        }
        synchronized (this.f17211f) {
            switch (this.f17211f.get().ordinal()) {
                case 0:
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 8:
                case 9:
                    throw new IllegalStateException("prepare, called from illegal state " + this.f17211f);
                case 1:
                case 6:
                    try {
                        this.e.prepare();
                        this.f17211f.set(f.f17223c);
                        if (this.f17212g.get() != null) {
                            this.d.post(this.f17215j);
                        }
                        break;
                    } catch (IOException e2) {
                        b(e2);
                        break;
                    } catch (IllegalStateException e4) {
                        Log.e(this.f17209a, C0671c2.c("catch IllegalStateException [" + e4.getMessage() + "]"));
                        break;
                    }
            }
        }
        if (f17208m) {
            C0671c2.G(this.f17209a, "<< prepare, mState " + this.f17211f);
        }
    }

    public final void d() {
        boolean z4 = f17208m;
        if (z4) {
            C0671c2.G(this.f17209a, ">> release, mState " + this.f17211f);
        }
        synchronized (this.f17211f) {
            this.e.release();
            this.f17211f.set(f.f17225g);
        }
        if (z4) {
            C0671c2.G(this.f17209a, "<< release, mState " + this.f17211f);
        }
    }

    public final void e() {
        boolean z4 = f17208m;
        if (z4) {
            C0671c2.G(this.f17209a, ">> reset , mState " + this.f17211f);
        }
        synchronized (this.f17211f) {
            try {
                switch (this.f17211f.get().ordinal()) {
                    case 0:
                    case 1:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                        this.e.reset();
                        this.f17211f.set(f.f17222a);
                        break;
                    case 2:
                    case 8:
                        throw new IllegalStateException("cannot call reset from state " + this.f17211f.get());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z4) {
            C0671c2.G(this.f17209a, "<< reset , mState " + this.f17211f);
        }
    }

    public final void f(AssetFileDescriptor assetFileDescriptor) throws IOException {
        synchronized (this.f17211f) {
            try {
                if (this.f17211f.get().ordinal() != 0) {
                    throw new IllegalStateException("setDataSource called in state " + this.f17211f);
                }
                this.e.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                this.f17211f.set(f.b);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void g(String str) throws IOException {
        synchronized (this.f17211f) {
            try {
                if (f17208m) {
                    C0671c2.G(this.f17209a, "setDataSource, filePath " + str + ", mState " + this.f17211f);
                }
                if (this.f17211f.get().ordinal() != 0) {
                    throw new IllegalStateException("setDataSource called in state " + this.f17211f);
                }
                this.e.setDataSource(str);
                this.f17211f.set(f.b);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h(SurfaceTexture surfaceTexture) {
        String str = this.f17209a;
        boolean z4 = f17208m;
        if (z4) {
            C0671c2.G(str, ">> setSurfaceTexture " + surfaceTexture);
        }
        if (z4) {
            C0671c2.G(str, "setSurfaceTexture mSurface " + this.f17210c);
        }
        MediaPlayer mediaPlayer = this.e;
        if (surfaceTexture != null) {
            Surface surface = new Surface(surfaceTexture);
            this.f17210c = surface;
            mediaPlayer.setSurface(surface);
        } else {
            mediaPlayer.setSurface(null);
        }
        if (z4) {
            C0671c2.G(str, "<< setSurfaceTexture " + surfaceTexture);
        }
    }

    public final void i() {
        boolean z4 = f17208m;
        if (z4) {
            C0671c2.G(this.f17209a, ">> start");
        }
        synchronized (this.f17211f) {
            if (z4) {
                try {
                    C0671c2.G(this.f17209a, "start, mState " + this.f17211f);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            switch (this.f17211f.get().ordinal()) {
                case 0:
                case 1:
                case 2:
                case 4:
                    throw new IllegalStateException("start, called from illegal state " + this.f17211f);
                case 3:
                case 5:
                case 6:
                case 7:
                    if (z4) {
                        C0671c2.G(this.f17209a, "start, video is " + this.f17211f + ", starting playback.");
                    }
                    this.e.start();
                    if (z4) {
                        C0671c2.G(this.f17209a, "startPositionUpdateNotifier, mPositionUpdateNotifier " + this.f17214i);
                    }
                    this.b = this.f17214i.scheduleAtFixedRate(this.f17217l, 0L, 1000L, TimeUnit.MILLISECONDS);
                    this.f17211f.set(f.d);
                    break;
                case 8:
                case 9:
                    throw new IllegalStateException("start, called from illegal state " + this.f17211f);
            }
        }
        if (z4) {
            C0671c2.G(this.f17209a, "<< start");
        }
    }

    public final void j() {
        boolean z4 = f17208m;
        if (z4) {
            C0671c2.G(this.f17209a, ">> stop");
        }
        synchronized (this.f17211f) {
            if (z4) {
                try {
                    C0671c2.G(this.f17209a, "stop, mState " + this.f17211f);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            switch (this.f17211f.get().ordinal()) {
                case 0:
                case 1:
                case 8:
                case 9:
                    throw new IllegalStateException("cannot stop. Player in mState " + this.f17211f);
                case 4:
                case 5:
                    k();
                    break;
                case 6:
                    throw new IllegalStateException("stop, already stopped");
            }
            if (z4) {
                C0671c2.G(this.f17209a, ">> stop");
            }
            this.e.stop();
            if (z4) {
                C0671c2.G(this.f17209a, "<< stop");
            }
            this.f17211f.set(f.e);
            if (this.f17212g.get() != null) {
                this.d.post(this.f17216k);
            }
        }
        if (z4) {
            C0671c2.G(this.f17209a, "<< stop");
        }
    }

    public final void k() {
        if (f17208m) {
            C0671c2.G(this.f17209a, "stopPositionUpdateNotifier, mPositionUpdateNotifier " + this.f17214i);
        }
        this.b.cancel(true);
        this.b = null;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i10) {
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        if (f17208m) {
            C0671c2.G(this.f17209a, "onVideoCompletion, mState " + this.f17211f);
        }
        synchronized (this.f17211f) {
            this.f17211f.set(f.f17224f);
        }
        e eVar = (e) this.f17212g.get();
        if (eVar != null) {
            eVar.d();
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
        boolean z4 = f17208m;
        if (z4) {
            C0671c2.G(this.f17209a, "onErrorMainThread, what " + i10 + ", extra " + i11);
        }
        synchronized (this.f17211f) {
            this.f17211f.set(f.f17226h);
        }
        if (this.b != null) {
            k();
        }
        if (z4) {
            C0671c2.G(this.f17209a, "onErrorMainThread, mListener " + this.f17212g);
        }
        e eVar = (e) this.f17212g.get();
        if (eVar == null) {
            return true;
        }
        eVar.c(i10, i11);
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i10, int i11) {
        String str = this.f17209a;
        boolean z4 = f17208m;
        if (z4) {
            C0671c2.G(str, "onInfo");
        }
        if (i10 == 1) {
            if (!z4) {
                return false;
            }
            C0671c2.m(str, "onInfo, MEDIA_INFO_UNKNOWN");
            return false;
        }
        if (i10 == 3) {
            if (!z4) {
                return false;
            }
            C0671c2.m(str, "onInfo, MEDIA_INFO_VIDEO_RENDERING_START");
            return false;
        }
        if (i10 == 901) {
            if (!z4) {
                return false;
            }
            C0671c2.m(str, "onInfo, MEDIA_INFO_UNSUPPORTED_SUBTITLE");
            return false;
        }
        if (i10 == 902) {
            if (!z4) {
                return false;
            }
            C0671c2.m(str, "onInfo, MEDIA_INFO_SUBTITLE_TIMED_OUT");
            return false;
        }
        switch (i10) {
            case 700:
                if (z4) {
                    C0671c2.m(str, "onInfo, MEDIA_INFO_VIDEO_TRACK_LAGGING");
                }
                break;
            case 701:
                if (z4) {
                    C0671c2.m(str, "onInfo, MEDIA_INFO_BUFFERING_START");
                }
                break;
            case 702:
                if (z4) {
                    C0671c2.m(str, "onInfo, MEDIA_INFO_BUFFERING_END");
                }
                break;
            default:
                switch (i10) {
                    case 800:
                        if (z4) {
                            C0671c2.m(str, "onInfo, MEDIA_INFO_BAD_INTERLEAVING");
                        }
                        break;
                    case IMediaPlayer.MEDIA_INFO_NOT_SEEKABLE /* 801 */:
                        if (z4) {
                            C0671c2.m(str, "onInfo, MEDIA_INFO_NOT_SEEKABLE");
                        }
                        break;
                    case IMediaPlayer.MEDIA_INFO_METADATA_UPDATE /* 802 */:
                        if (z4) {
                            C0671c2.m(str, "onInfo, MEDIA_INFO_METADATA_UPDATE");
                        }
                        break;
                }
                break;
        }
        return false;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i10, int i11) {
        if (f17208m) {
            C0671c2.G(this.f17209a, B2.e(i10, i11, "onVideoSizeChanged, width ", ", height "));
        }
        e eVar = (e) this.f17212g.get();
        if (eVar != null) {
            eVar.b(i10, i11);
        }
    }

    public final String toString() {
        return getClass().getSimpleName() + "@" + hashCode();
    }
}
