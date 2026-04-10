package com.android.camera.videoplayer.ui;

import A.C0589l2;
import A3.C0671c2;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.view.TextureView;
import android.view.View;
import com.android.camera.videoplayer.ui.a;
import com.android.camera.videoplayer.ui.b;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import y5.C3657a;
import y5.C3658b;
import y5.RunnableC3659c;
import z5.HandlerThreadC3739a;

/* JADX INFO: loaded from: classes2.dex */
public class VideoPlayerView extends com.android.camera.videoplayer.ui.b implements TextureView.SurfaceTextureListener, a.e, a.g {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final boolean f17193x = u5.a.f28738a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f17194m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C3657a f17195n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public HandlerThreadC3739a f17196o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a.g f17197p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public TextureView.SurfaceTextureListener f17198q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AssetFileDescriptor f17199r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f17200s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C3658b f17201t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final HashSet f17202u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final c f17203w;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z4 = VideoPlayerView.f17193x;
            VideoPlayerView videoPlayerView = VideoPlayerView.this;
            videoPlayerView.getClass();
            videoPlayerView.getContentHeight().intValue();
            videoPlayerView.getContentWidth().intValue();
            throw null;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z4 = VideoPlayerView.f17193x;
            VideoPlayerView.this.getClass();
            throw null;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z4 = VideoPlayerView.f17193x;
            if (z4) {
                C0671c2.G(VideoPlayerView.this.f17194m, ">> run, onVideoSizeAvailable");
            }
            synchronized (VideoPlayerView.this.f17201t) {
                if (z4) {
                    try {
                        C0671c2.G(VideoPlayerView.this.f17194m, "onVideoSizeAvailable, mReadyForPlaybackIndicator " + VideoPlayerView.this.f17201t);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                VideoPlayerView videoPlayerView = VideoPlayerView.this;
                C3658b c3658b = videoPlayerView.f17201t;
                Integer contentHeight = videoPlayerView.getContentHeight();
                Integer contentWidth = VideoPlayerView.this.getContentWidth();
                c3658b.getClass();
                c3658b.f30243a = new Pair<>(contentHeight, contentWidth);
                if (VideoPlayerView.this.f17201t.a()) {
                    if (z4) {
                        C0671c2.G(VideoPlayerView.this.f17194m, "run, onVideoSizeAvailable, notifyAll");
                    }
                    VideoPlayerView.this.f17201t.notifyAll();
                }
                if (z4) {
                    C0671c2.G(VideoPlayerView.this.f17194m, "<< run, onVideoSizeAvailable");
                }
            }
            VideoPlayerView.this.getClass();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (VideoPlayerView.this.f17201t) {
                C3658b c3658b = VideoPlayerView.this.f17201t;
                c3658b.b = false;
                c3658b.notifyAll();
            }
        }
    }

    public interface e {
    }

    public VideoPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17201t = new C3658b();
        this.f17202u = new HashSet();
        new a();
        new b();
        this.f17203w = new c();
        if (isInEditMode()) {
            return;
        }
        String str = "" + this;
        this.f17194m = str;
        if (f17193x) {
            C0671c2.G(str, "initView");
        }
        setScaleType(b.a.f17237a);
        super.setSurfaceTextureListener(this);
    }

    public static void i() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new RuntimeException("cannot be in main thread");
        }
    }

    @Override // com.android.camera.videoplayer.ui.a.e
    public final void a() {
        ArrayList arrayList;
        if (f17193x) {
            C0671c2.G(this.f17194m, "notifyOnVideoPreparedMainThread");
        }
        synchronized (this.f17202u) {
            arrayList = new ArrayList(this.f17202u);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a.e) it.next()).a();
        }
    }

    @Override // com.android.camera.videoplayer.ui.a.e
    public final void b(int i10, int i11) {
        ArrayList arrayList;
        boolean z4 = f17193x;
        if (z4) {
            C0671c2.G(this.f17194m, ">> onVideoSizeChangedMainThread, width " + i10 + ", height " + i11);
        }
        if (i10 == 0 || i11 == 0) {
            if (z4) {
                Log.w(this.f17194m, C0671c2.c("onVideoSizeChangedMainThread, size 0. Probably will be unable to start video"));
            }
            synchronized (this.f17201t) {
                C3658b c3658b = this.f17201t;
                c3658b.f30244c = true;
                c3658b.notifyAll();
            }
        } else {
            setContentWidth(i10);
            setContentHeight(i11);
            if (z4) {
                C0671c2.G(this.f17194m, ">> onVideoSizeAvailable");
            }
            h();
            if (isAttachedToWindow()) {
                this.f17196o.a(this.f17203w);
            }
            if (z4) {
                C0671c2.G(this.f17194m, "<< onVideoSizeAvailable");
            }
        }
        if (z4) {
            C0671c2.G(this.f17194m, "notifyOnVideoSizeChangedMainThread, width " + i10 + ", height " + i11);
        }
        synchronized (this.f17202u) {
            arrayList = new ArrayList(this.f17202u);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a.e) it.next()).b(i10, i11);
        }
        if (f17193x) {
            C0671c2.G(this.f17194m, "<< onVideoSizeChangedMainThread, width " + i10 + ", height " + i11);
        }
    }

    @Override // com.android.camera.videoplayer.ui.a.e
    public final void c(int i10, int i11) {
        ArrayList arrayList;
        boolean z4 = f17193x;
        if (z4) {
            C0671c2.G(this.f17194m, "onErrorMainThread, this " + this);
        }
        if (i10 == 1) {
            if (z4) {
                C0671c2.G(this.f17194m, "onErrorMainThread, what MEDIA_ERROR_UNKNOWN");
            }
            j(i11);
        } else if (i10 == 100) {
            if (z4) {
                C0671c2.G(this.f17194m, "onErrorMainThread, what MEDIA_ERROR_SERVER_DIED");
            }
            j(i11);
        }
        if (z4) {
            C0671c2.G(this.f17194m, "notifyOnErrorMainThread");
        }
        synchronized (this.f17202u) {
            arrayList = new ArrayList(this.f17202u);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a.e) it.next()).c(i10, i11);
        }
    }

    @Override // com.android.camera.videoplayer.ui.a.e
    public final void d() {
        ArrayList arrayList;
        if (f17193x) {
            C0671c2.G(this.f17194m, "notifyVideoCompletionMainThread");
        }
        synchronized (this.f17202u) {
            arrayList = new ArrayList(this.f17202u);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a.e) it.next()).d();
        }
    }

    @Override // com.android.camera.videoplayer.ui.a.e
    public final void e() {
        ArrayList arrayList;
        if (f17193x) {
            C0671c2.G(this.f17194m, "notifyOnVideoStopped");
        }
        synchronized (this.f17202u) {
            arrayList = new ArrayList(this.f17202u);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a.e) it.next()).e();
        }
    }

    public AssetFileDescriptor getAssetFileDescriptorDataSource() {
        return this.f17199r;
    }

    public a.f getCurrentState() {
        a.f fVar;
        synchronized (this.f17201t) {
            C3657a c3657a = this.f17195n;
            synchronized (c3657a.f17211f) {
                fVar = c3657a.f17211f.get();
            }
        }
        return fVar;
    }

    public int getDuration() {
        int duration;
        synchronized (this.f17201t) {
            C3657a c3657a = this.f17195n;
            synchronized (c3657a.f17211f) {
                int iOrdinal = c3657a.f17211f.get().ordinal();
                duration = (iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 6 || iOrdinal == 7) ? c3657a.e.getDuration() : 0;
            }
        }
        return duration;
    }

    public String getVideoUrlDataSource() {
        return this.f17200s;
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f17196o != null;
    }

    public final void j(int i10) {
        boolean z4 = f17193x;
        if (i10 == -1010) {
            if (z4) {
                C0671c2.G(this.f17194m, "error extra MEDIA_ERROR_UNSUPPORTED");
            }
        } else if (i10 == -1007) {
            if (z4) {
                C0671c2.G(this.f17194m, "error extra MEDIA_ERROR_MALFORMED");
            }
        } else if (i10 == -1004) {
            if (z4) {
                C0671c2.G(this.f17194m, "error extra MEDIA_ERROR_IO");
            }
        } else if (i10 == -110 && z4) {
            C0671c2.G(this.f17194m, "error extra MEDIA_ERROR_TIMED_OUT");
        }
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean zIsInEditMode = isInEditMode();
        if (f17193x) {
            C0671c2.G(this.f17194m, ">> onAttachedToWindow " + zIsInEditMode);
        }
        if (!zIsInEditMode) {
            HandlerThreadC3739a handlerThreadC3739a = new HandlerThreadC3739a(this.f17194m);
            this.f17196o = handlerThreadC3739a;
            if (HandlerThreadC3739a.f30557c) {
                Log.v("a", ">> startThread");
            }
            synchronized (handlerThreadC3739a.b) {
                handlerThreadC3739a.start();
                try {
                    handlerThreadC3739a.b.wait();
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
            }
            if (HandlerThreadC3739a.f30557c) {
                Log.v("a", "<< startThread");
            }
        }
        if (f17193x) {
            C0671c2.G(this.f17194m, "<< onAttachedToWindow");
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        boolean zIsInEditMode = isInEditMode();
        boolean z4 = f17193x;
        if (z4) {
            C0671c2.G(this.f17194m, ">> onDetachedFromWindow, isInEditMode " + zIsInEditMode);
        }
        if (!zIsInEditMode) {
            if (z4) {
                Log.v(this.f17194m, "postQuit, run");
            }
            this.f17196o.quit();
            this.f17196o = null;
        }
        if (z4) {
            C0671c2.G(this.f17194m, "<< onDetachedFromWindow");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        boolean z4 = f17193x;
        if (z4) {
            String str = this.f17194m;
            StringBuilder sbB = C0589l2.b(i10, i11, "onSurfaceTextureAvailable, width ", ", height ", ", this ");
            sbB.append(this);
            C0671c2.G(str, sbB.toString());
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f17198q;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i10, i11);
        }
        if (z4) {
            C0671c2.G(this.f17194m, ">> notifyTextureAvailable");
        }
        this.f17196o.a(new RunnableC3659c(this));
        if (z4) {
            C0671c2.G(this.f17194m, "<< notifyTextureAvailable");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        if (f17193x) {
            C0671c2.G(this.f17194m, "onSurfaceTextureDestroyed, surface " + surfaceTexture);
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f17198q;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
        }
        if (isAttachedToWindow()) {
            this.f17196o.a(new d());
        }
        surfaceTexture.release();
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f17198q;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i10, i11);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f17198q;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // android.view.TextureView, android.view.View
    public final void onVisibilityChanged(View view, int i10) {
        String str;
        super.onVisibilityChanged(view, i10);
        boolean zIsInEditMode = isInEditMode();
        boolean z4 = f17193x;
        if (z4) {
            String str2 = this.f17194m;
            StringBuilder sb2 = new StringBuilder(">> onVisibilityChanged ");
            if (i10 == 0) {
                str = "VISIBLE";
            } else if (i10 == 4) {
                str = "INVISIBLE";
            } else {
                if (i10 != 8) {
                    throw new RuntimeException("unexpected");
                }
                str = "GONE";
            }
            sb2.append(str);
            sb2.append(", isInEditMode ");
            sb2.append(zIsInEditMode);
            C0671c2.G(str2, sb2.toString());
        }
        if (!zIsInEditMode && (i10 == 4 || i10 == 8)) {
            synchronized (this.f17201t) {
                this.f17201t.notifyAll();
            }
        }
        if (z4) {
            C0671c2.G(this.f17194m, "<< onVisibilityChanged");
        }
    }

    public void setBackgroundThreadMediaPlayerListener(e eVar) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setDataSource(String str) {
        i();
        synchronized (this.f17201t) {
            if (f17193x) {
                C0671c2.G(this.f17194m, "setDataSource, path " + str + ", this " + this);
            }
            try {
                this.f17195n.g(str);
                this.f17200s = str;
            } catch (IOException e2) {
                C0671c2.g(this.f17194m, e2.getMessage());
                throw new RuntimeException(e2);
            }
        }
    }

    public void setOnVideoStateChangedListener(a.g gVar) {
        this.f17197p = gVar;
        i();
        synchronized (this.f17201t) {
            C3657a c3657a = this.f17195n;
            c3657a.getClass();
            c3657a.f17213h = new WeakReference(gVar);
        }
    }

    @Override // android.view.TextureView
    public final void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.f17198q = surfaceTextureListener;
    }

    @Override // android.view.View
    public final String toString() {
        return getClass().getSimpleName() + "@" + hashCode();
    }

    public void setDataSource(AssetFileDescriptor assetFileDescriptor) {
        i();
        synchronized (this.f17201t) {
            if (f17193x) {
                C0671c2.G(this.f17194m, "setDataSource, assetFileDescriptor " + assetFileDescriptor + ", this " + this);
            }
            try {
                this.f17195n.f(assetFileDescriptor);
                this.f17199r = assetFileDescriptor;
            } catch (IOException e2) {
                C0671c2.g(this.f17194m, e2.getMessage());
                throw new RuntimeException(e2);
            }
        }
    }
}
