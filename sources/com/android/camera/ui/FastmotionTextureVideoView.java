package com.android.camera.ui;

import A.E2;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.media.MediaExtractor;
import android.media.MediaPlayer;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.io.File;
import java.util.Map;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes2.dex */
public class FastmotionTextureVideoView extends TextureView implements TextureView.SurfaceTextureListener, Handler.Callback, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnBufferingUpdateListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final HandlerThread f16184p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f16185a;
    public volatile int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16186c;
    public boolean d;
    public Uri e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f16187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Surface f16188g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaPlayer f16189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaExtractor f16190i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AudioAttributes.Builder f16191j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i f16192k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f16193l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Handler f16194m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f16195n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f16196o;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            i iVar = FastmotionTextureVideoView.this.f16192k;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            i iVar = FastmotionTextureVideoView.this.f16192k;
        }
    }

    public class c implements Runnable {
        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public c(MediaPlayer mediaPlayer) {
        }

        @Override // java.lang.Runnable
        public final void run() {
            i iVar = FastmotionTextureVideoView.this.f16192k;
        }
    }

    public class d implements Runnable {
        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public d(MediaPlayer mediaPlayer, int i10, int i11) {
        }

        @Override // java.lang.Runnable
        public final void run() {
            i iVar = FastmotionTextureVideoView.this.f16192k;
        }
    }

    public class e implements Runnable {
        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public e(MediaPlayer mediaPlayer) {
        }

        @Override // java.lang.Runnable
        public final void run() {
            i iVar = FastmotionTextureVideoView.this.f16192k;
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f16202a;
        public final /* synthetic */ int b;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public f(int i10, int i11) {
            this.f16202a = i10;
            this.b = i11;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10;
            Matrix matrixB;
            Matrix matrix;
            int i11 = this.f16202a;
            if (i11 == 0 || (i10 = this.b) == 0) {
                return;
            }
            FastmotionTextureVideoView fastmotionTextureVideoView = FastmotionTextureVideoView.this;
            int width = fastmotionTextureVideoView.getWidth();
            int height = fastmotionTextureVideoView.getHeight();
            k kVar = new k(width, height);
            k kVar2 = new k(i11, i10);
            j jVar = new j();
            jVar.f16206a = kVar;
            jVar.b = kVar2;
            switch (fastmotionTextureVideoView.f16196o) {
                case 1:
                    float f10 = width / i11;
                    float f11 = height / i10;
                    float fMax = Math.max(f10, f11);
                    matrixB = jVar.b(fMax / f10, fMax / f11);
                    break;
                case 2:
                    matrixB = jVar.b(i11 / width, i10 / height);
                    break;
                case 3:
                    matrixB = new Matrix();
                    matrixB.setScale(1.0f, 1.0f, 0.0f, 0.0f);
                    break;
                case 4:
                    matrixB = jVar.a();
                    break;
                case 5:
                    matrix = new Matrix();
                    matrix.setScale(i11 / width, i10 / height, 0.0f, 0.0f);
                    matrixB = matrix;
                    break;
                case 6:
                    matrixB = jVar.a();
                    float f12 = width / 2;
                    float f13 = height / 2;
                    matrixB.postRotate(90.0f, f12, f13);
                    matrixB.postScale(1.7777778f, 1.7777778f, f12, f13);
                    break;
                case 7:
                    matrix = jVar.a();
                    float f14 = width / 2;
                    float f15 = height / 2;
                    matrix.postRotate(90.0f, f14, f15);
                    float f16 = i11 / i10;
                    matrix.postScale(f16, f16, f14, f15);
                    matrixB = matrix;
                    break;
                default:
                    matrixB = null;
                    break;
            }
            if (matrixB != null) {
                fastmotionTextureVideoView.setTransform(matrixB);
            }
        }
    }

    public class g implements Runnable {
        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public g(MediaPlayer mediaPlayer, int i10) {
        }

        @Override // java.lang.Runnable
        public final void run() {
            i iVar = FastmotionTextureVideoView.this.f16192k;
        }
    }

    public class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f16205a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public h(MediaPlayer mediaPlayer, int i10, int i11) {
            this.f16205a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            i iVar = FastmotionTextureVideoView.this.f16192k;
            if (iVar != null) {
                iVar.a(this.f16205a);
            }
        }
    }

    public interface i {
        void a(int i10);

        void stop();
    }

    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public k f16206a;
        public k b;

        public final Matrix a() {
            float f10 = this.f16206a.f16207a;
            k kVar = this.b;
            float f11 = f10 / kVar.f16207a;
            float f12 = r0.b / kVar.b;
            float fMin = Math.min(f11, f12);
            return b(fMin / f11, fMin / f12);
        }

        public final Matrix b(float f10, float f11) {
            k kVar = this.f16206a;
            Matrix matrix = new Matrix();
            matrix.setScale(f10, f11, kVar.f16207a / 2.0f, kVar.b / 2.0f);
            return matrix;
        }
    }

    public static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16207a;
        public final int b;

        public k(int i10, int i11) {
            this.f16207a = i10;
            this.b = i11;
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("FastmotionTextureVideoView");
        f16184p = handlerThread;
        handlerThread.start();
    }

    public FastmotionTextureVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16185a = 0;
        this.b = 0;
        this.f16195n = false;
        this.f16196o = 4;
        this.f16187f = getContext();
        this.f16185a = 0;
        this.b = 0;
        this.f16193l = new Handler(Looper.getMainLooper());
        this.f16194m = new Handler(f16184p.getLooper(), this);
        setSurfaceTextureListener(this);
    }

    public final boolean a() {
        return (this.f16189h == null || this.f16185a == -1 || this.f16185a == 0 || this.f16185a == 1) ? false : true;
    }

    public final void b() {
        if (this.e == null || this.f16188g == null || this.b != 3) {
            Log.e("FastmotionTextureVideoView", "openVideo error " + this.e + " " + this.f16188g + " " + this.b, new Object[0]);
            return;
        }
        if (!"android.resource".equals(this.e.getScheme()) && this.e.getPath() != null && !new File(this.e.getPath()).exists()) {
            Log.e("FastmotionTextureVideoView", "openVideo error file not found", new Object[0]);
            return;
        }
        c(false);
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f16189h = mediaPlayer;
            mediaPlayer.setOnPreparedListener(this);
            this.f16189h.setOnVideoSizeChangedListener(this);
            this.f16189h.setOnCompletionListener(this);
            this.f16189h.setOnErrorListener(this);
            this.f16189h.setOnInfoListener(this);
            this.f16189h.setOnBufferingUpdateListener(this);
            this.f16189h.setDataSource(this.f16187f, this.e);
            this.f16189h.setSurface(this.f16188g);
            if (this.f16191j == null) {
                AudioAttributes.Builder builder = new AudioAttributes.Builder();
                this.f16191j = builder;
                builder.setLegacyStreamType(3);
                this.f16189h.setAudioAttributes(this.f16191j.build());
            }
            this.f16189h.setLooping(this.f16186c);
            this.f16189h.prepareAsync();
            this.f16185a = 1;
            this.b = 1;
            if (this.f16195n) {
                if (this.f16190i == null) {
                    MediaExtractor mediaExtractor = new MediaExtractor();
                    this.f16190i = mediaExtractor;
                    mediaExtractor.setDataSource(this.f16187f, this.e, (Map<String, String>) null);
                }
                for (int i10 = 0; i10 < this.f16190i.getTrackCount() && !this.f16190i.getTrackFormat(i10).getString(IMediaFormat.KEY_MIME).startsWith("audio/"); i10++) {
                }
            }
        } catch (Exception unused) {
            Log.e("FastmotionTextureVideoView", "openVideo error", new Object[0]);
            this.f16185a = -1;
            this.b = -1;
            if (this.f16192k != null) {
                this.f16193l.post(new a());
            }
        }
    }

    public final void c(boolean z4) {
        MediaPlayer mediaPlayer = this.f16189h;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
                this.f16189h.reset();
                this.f16189h.setSurface(null);
                this.f16189h.release();
                this.f16189h = null;
                this.f16185a = 0;
                if (z4) {
                    this.b = 0;
                }
                MediaExtractor mediaExtractor = this.f16190i;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    this.f16190i = null;
                }
                if (this.f16191j != null) {
                    this.f16191j = null;
                }
            } catch (Exception unused) {
            }
        }
        if (!this.d || this.f16188g == null) {
            return;
        }
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        egl10.eglInitialize(eGLDisplayEglGetDisplay, null);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344, 0, 12344}, eGLConfigArr, 1, new int[1]);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, eGLContext, new int[]{12440, 2, 12344});
        EGLSurface eGLSurfaceEglCreateWindowSurface = egl10.eglCreateWindowSurface(eGLDisplayEglGetDisplay, eGLConfig, this.f16188g, new int[]{12344});
        egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, eGLContextEglCreateContext);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        egl10.eglSwapBuffers(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface);
        egl10.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface);
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, eGLContext);
        egl10.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
        egl10.eglTerminate(eGLDisplayEglGetDisplay);
    }

    public final void d() {
        if (a()) {
            this.f16194m.obtainMessage(3).sendToTarget();
        }
        if (this.e == null || this.f16188g == null) {
            this.b = 3;
        } else {
            this.f16194m.sendEmptyMessageDelayed(1, 0L);
        }
    }

    public Surface getPreviewSurface() {
        return this.f16188g;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        synchronized (FastmotionTextureVideoView.class) {
            try {
                int i10 = message.what;
                if (i10 == 1) {
                    this.b = 3;
                    b();
                } else if (i10 == 2) {
                    this.b = 4;
                    MediaPlayer mediaPlayer = this.f16189h;
                    if (mediaPlayer != null) {
                        try {
                            mediaPlayer.pause();
                        } catch (IllegalStateException unused) {
                            if (this.f16192k != null) {
                                this.f16193l.post(new E2(this, 15));
                            }
                        }
                    }
                    this.f16185a = 4;
                } else if (i10 == 3) {
                    this.b = 5;
                    c(true);
                }
            } finally {
            }
        }
        return true;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i10) {
        if (this.f16192k != null) {
            this.f16193l.post(new g(mediaPlayer, i10));
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        this.f16185a = 5;
        this.b = 5;
        if (this.f16192k != null) {
            this.f16193l.post(new c(mediaPlayer));
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MediaExtractor mediaExtractor = this.f16190i;
        if (mediaExtractor != null) {
            mediaExtractor.release();
            this.f16190i = null;
        }
        if (this.f16191j != null) {
            this.f16191j = null;
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
        this.f16185a = -1;
        this.b = -1;
        if (this.f16192k == null) {
            return true;
        }
        this.f16193l.post(new d(mediaPlayer, i10, i11));
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i10, int i11) {
        if (this.f16192k == null) {
            return true;
        }
        this.f16193l.post(new h(mediaPlayer, i10, i11));
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        if (this.b == 1 && this.f16185a == 1) {
            this.f16185a = 2;
            if (a()) {
                this.f16189h.start();
                this.f16185a = 3;
                this.b = 3;
            }
            if (this.f16192k != null) {
                this.f16193l.post(new e(mediaPlayer));
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        this.f16188g = new Surface(surfaceTexture);
        if (this.f16192k != null) {
            this.f16193l.post(new b());
        }
        d();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f16188g = null;
        if (a()) {
            this.f16194m.removeMessages(1);
            this.f16194m.obtainMessage(3).sendToTarget();
        }
        i iVar = this.f16192k;
        if (iVar != null) {
            iVar.stop();
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i10, int i11) {
        if (this.f16192k != null) {
            this.f16193l.post(new f(i10, i11));
        }
    }

    @JacocoForceIgnore
    public void setClearSurface(boolean z4) {
        this.d = z4;
    }

    @JacocoForceIgnore
    public void setIsNeedAudio(boolean z4) {
        this.f16195n = z4;
    }

    public void setLoop(boolean z4) {
        this.f16186c = z4;
    }

    public void setMediaPlayerCallback(i iVar) {
        this.f16192k = iVar;
        if (iVar == null) {
            this.f16193l.removeCallbacksAndMessages(null);
        }
    }

    @JacocoForceIgnore
    public void setScaleType(int i10) {
        this.f16196o = i10;
    }

    @JacocoForceIgnore
    public void setVideoPath(String str) {
        setVideoURI(Uri.parse(str));
    }

    public void setVideoURI(Uri uri) {
        this.e = uri;
    }
}
