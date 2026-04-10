package com.android.camera.ui;

import A.RunnableC0556f;
import A.RunnableC0616r0;
import A.RunnableC0650y;
import A3.RunnableC0674d1;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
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
import com.android.camera.ui.TextureVideoView;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes2.dex */
public class TextureVideoView extends TextureView implements TextureView.SurfaceTextureListener, Handler.Callback, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnBufferingUpdateListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final HandlerThread f16641s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f16642a;
    public volatile int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16643c;
    public boolean d;
    public Uri e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AssetFileDescriptor f16644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C1589u f16645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f16646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Surface f16647i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public MediaPlayer f16648j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d f16649k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Handler f16650l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Handler f16651m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f16652n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f16653o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f16654p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f16655q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f16656r;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextureVideoView textureVideoView = TextureVideoView.this;
            d dVar = textureVideoView.f16649k;
            if (dVar != null) {
                dVar.d(textureVideoView.getPreviewSurface());
            }
        }
    }

    public class b implements Runnable {
        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public b(SurfaceTexture surfaceTexture) {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d dVar = TextureVideoView.this.f16649k;
            if (dVar != null) {
                dVar.b();
            }
        }
    }

    @JacocoForceIgnore
    public static class c implements d {
        @Override // com.android.camera.ui.TextureVideoView.d
        public void a(int i10, int i11) {
        }

        @Override // com.android.camera.ui.TextureVideoView.d
        public final void b() {
        }

        @Override // com.android.camera.ui.TextureVideoView.d
        public final void d(Surface surface) {
        }

        @Override // com.android.camera.ui.TextureVideoView.d
        public final void f(int i10) {
        }

        @Override // com.android.camera.ui.TextureVideoView.d
        public void g() {
        }

        @Override // com.android.camera.ui.TextureVideoView.d
        public void h() {
        }

        @Override // com.android.camera.ui.TextureVideoView.d
        public void onError(int i10, int i11) {
        }

        @Override // com.android.camera.ui.TextureVideoView.d
        public void onPrepared() {
        }
    }

    public interface d {
        void a(int i10, int i11);

        void b();

        void d(Surface surface);

        void f(int i10);

        void g();

        void h();

        void onError(int i10, int i11);

        void onPrepared();
    }

    @JacocoForceIgnore
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f f16659a;
        public f b;

        public final Matrix a() {
            float f10 = this.f16659a.f16660a;
            f fVar = this.b;
            float f11 = f10 / fVar.f16660a;
            float f12 = r0.b / fVar.b;
            float fMin = Math.min(f11, f12);
            return b(fMin / f11, fMin / f12);
        }

        public final Matrix b(float f10, float f11) {
            f fVar = this.f16659a;
            Matrix matrix = new Matrix();
            matrix.setScale(f10, f11, fVar.f16660a / 2.0f, fVar.b / 2.0f);
            return matrix;
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16660a;
        public final int b;

        public f(int i10, int i11) {
            this.f16660a = i10;
            this.b = i11;
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("TextureVideoView");
        f16641s = handlerThread;
        handlerThread.start();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TextureVideoView(Context context) {
        super(context);
        this.f16642a = 0;
        this.b = 0;
        this.f16653o = true;
        this.f16654p = 4;
        this.f16655q = 90;
        a();
    }

    private synchronized void setPreviewSurface(Surface surface) {
        this.f16647i = surface;
    }

    public final void a() {
        this.f16646h = getContext();
        this.f16642a = 0;
        this.b = 0;
        this.f16650l = new Handler(Looper.getMainLooper());
        this.f16651m = new Handler(f16641s.getLooper(), this);
        setSurfaceTextureListener(this);
    }

    public final boolean b() {
        return (this.f16648j == null || this.f16642a == -1 || this.f16642a == 0 || this.f16642a == 1) ? false : true;
    }

    public final boolean c() {
        boolean zIsPlaying;
        if (this.f16648j != null) {
            try {
                Log.d("TextureVideoView", "E MediaPlayer isPlaying()", new Object[0]);
                zIsPlaying = this.f16648j.isPlaying();
                Log.d("TextureVideoView", "X MediaPlayer isPlaying()", new Object[0]);
            } catch (IllegalStateException unused) {
                return false;
            }
        } else {
            zIsPlaying = false;
        }
        return b() && zIsPlaying;
    }

    public final void d() {
        Surface previewSurface = getPreviewSurface();
        if (!((this.e == null && this.f16644f == null && this.f16645g == null) ? false : true) || previewSurface == null || this.b != 3) {
            Log.e("TextureVideoView", "openVideo error " + this.e + " " + previewSurface + " " + this.b, new Object[0]);
            return;
        }
        Uri uri = this.e;
        if (uri == null && this.f16644f == null && this.f16645g == null) {
            Log.e("TextureVideoView", "openVideo error , no data.", new Object[0]);
            return;
        }
        if (uri != null && uri.getPath() != null && !new File(this.e.getPath()).exists()) {
            try {
                getContext().getContentResolver().openInputStream(this.e).close();
            } catch (Exception unused) {
                Log.e("TextureVideoView", "openVideo error file not found", new Object[0]);
                return;
            }
        }
        f(false);
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f16648j = mediaPlayer;
            mediaPlayer.setOnPreparedListener(this);
            this.f16648j.setOnVideoSizeChangedListener(this);
            this.f16648j.setOnCompletionListener(this);
            this.f16648j.setOnErrorListener(this);
            this.f16648j.setOnInfoListener(this);
            this.f16648j.setOnBufferingUpdateListener(this);
            C1589u c1589u = this.f16645g;
            if (c1589u != null) {
                this.f16648j.setDataSource(c1589u.f17071a, c1589u.b, c1589u.f17072c);
            } else {
                Uri uri2 = this.e;
                if (uri2 != null) {
                    this.f16648j.setDataSource(this.f16646h, uri2);
                } else {
                    AssetFileDescriptor assetFileDescriptor = this.f16644f;
                    if (assetFileDescriptor != null) {
                        this.f16648j.setDataSource(assetFileDescriptor);
                    }
                }
            }
            this.f16648j.setSurface(getPreviewSurface());
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(3);
            this.f16648j.setAudioAttributes(builder.build());
            this.f16648j.setLooping(this.f16643c);
            this.f16648j.prepareAsync();
            if (this.f16652n) {
                this.f16652n = true;
                MediaPlayer mediaPlayer2 = this.f16648j;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.setVolume(0.0f, 0.0f);
                }
            }
            this.f16642a = 1;
            this.b = 1;
            if (this.f16653o) {
                MediaExtractor mediaExtractor = new MediaExtractor();
                C1589u c1589u2 = this.f16645g;
                if (c1589u2 != null) {
                    mediaExtractor.setDataSource(c1589u2.f17071a, c1589u2.b, c1589u2.f17072c);
                } else {
                    Uri uri3 = this.e;
                    if (uri3 != null) {
                        mediaExtractor.setDataSource(this.f16646h, uri3, (Map<String, String>) null);
                    } else {
                        AssetFileDescriptor assetFileDescriptor2 = this.f16644f;
                        if (assetFileDescriptor2 != null) {
                            mediaExtractor.setDataSource(assetFileDescriptor2);
                        }
                    }
                }
                for (int i10 = 0; i10 < mediaExtractor.getTrackCount() && !mediaExtractor.getTrackFormat(i10).getString(IMediaFormat.KEY_MIME).startsWith("audio/"); i10++) {
                }
                mediaExtractor.release();
            }
        } catch (IOException | IllegalArgumentException | IllegalStateException unused2) {
            this.f16642a = -1;
            this.b = -1;
            if (this.f16649k != null) {
                this.f16650l.post(new RunnableC0556f(this, 21));
            }
            Log.e("TextureVideoView", "openVideo Exception", new Object[0]);
        }
    }

    public final void e() {
        this.f16651m.obtainMessage(2).sendToTarget();
    }

    public final void f(boolean z4) {
        Surface previewSurface;
        MediaPlayer mediaPlayer = this.f16648j;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
                this.f16648j.reset();
                this.f16648j.setSurface(null);
                this.f16648j.release();
                this.f16648j = null;
                this.f16642a = 0;
                if (z4) {
                    this.b = 0;
                }
            } catch (Exception e2) {
                Log.w("TextureVideoView", e2);
            }
        }
        if (!this.d || (previewSurface = getPreviewSurface()) == null) {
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
        EGLSurface eGLSurfaceEglCreateWindowSurface = egl10.eglCreateWindowSurface(eGLDisplayEglGetDisplay, eGLConfig, previewSurface, new int[]{12344});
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

    public final void g() {
        this.f16651m.obtainMessage(4).sendToTarget();
    }

    public int getCurrentPosition() {
        MediaPlayer mediaPlayer = this.f16648j;
        if (mediaPlayer == null) {
            return 0;
        }
        try {
            return mediaPlayer.getCurrentPosition();
        } catch (Exception e2) {
            Log.w("TextureVideoView", e2);
            return 0;
        }
    }

    public synchronized Surface getPreviewSurface() {
        return this.f16647i;
    }

    public final void h(int i10, int i11) {
        Matrix matrixB;
        Matrix matrix;
        int width = getWidth();
        int height = getHeight();
        f fVar = new f(width, height);
        f fVar2 = new f(i10, i11);
        e eVar = new e();
        eVar.f16659a = fVar;
        eVar.b = fVar2;
        int i12 = this.f16654p;
        int i13 = this.f16655q;
        switch (i12) {
            case 1:
                float f10 = width / i10;
                float f11 = height / i11;
                float fMax = Math.max(f10, f11);
                matrixB = eVar.b(fMax / f10, fMax / f11);
                break;
            case 2:
                matrixB = eVar.b(i10 / width, i11 / height);
                break;
            case 3:
                matrixB = new Matrix();
                matrixB.setScale(1.0f, 1.0f, 0.0f, 0.0f);
                break;
            case 4:
                matrixB = eVar.a();
                break;
            case 5:
                matrix = new Matrix();
                matrix.setScale(i10 / width, i11 / height, 0.0f, 0.0f);
                matrixB = matrix;
                break;
            case 6:
                matrix = eVar.a();
                float f12 = width / 2;
                float f13 = height / 2;
                matrix.postRotate(i13, f12, f13);
                if (i13 != 0 && Math.abs(i13) != 180) {
                    float f14 = i10 / i11;
                    matrix.postScale(f14, f14, f12, f13);
                }
                matrixB = matrix;
                break;
            default:
                matrixB = null;
                break;
        }
        if (matrixB != null) {
            setTransform(matrixB);
        }
        d dVar = this.f16649k;
        if (dVar != null) {
            dVar.h();
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        synchronized (TextureVideoView.class) {
            try {
                switch (message.what) {
                    case 1:
                        if (!"fromResume".equals(message.obj) || !c()) {
                            this.b = 3;
                            d();
                        }
                        break;
                    case 2:
                        if (c()) {
                            this.b = 4;
                            MediaPlayer mediaPlayer = this.f16648j;
                            if (mediaPlayer != null) {
                                try {
                                    mediaPlayer.pause();
                                    this.f16656r = this.f16648j.getCurrentPosition();
                                } catch (IllegalStateException unused) {
                                    if (this.f16649k != null) {
                                        this.f16650l.post(new RunnableC0556f(this, 21));
                                    }
                                }
                            }
                            this.f16642a = 4;
                        }
                        break;
                    case 3:
                        this.b = 5;
                        f(true);
                        break;
                    case 4:
                        if (!c()) {
                            this.b = 3;
                            MediaPlayer mediaPlayer2 = this.f16648j;
                            if (mediaPlayer2 != null) {
                                try {
                                    mediaPlayer2.start();
                                    this.f16642a = 3;
                                    this.b = 3;
                                } catch (IllegalStateException unused2) {
                                    if (this.f16649k != null) {
                                        this.f16650l.post(new RunnableC0556f(this, 21));
                                    }
                                }
                            }
                        }
                        break;
                    case 5:
                        this.f16652n = true;
                        MediaPlayer mediaPlayer3 = this.f16648j;
                        if (mediaPlayer3 != null) {
                            mediaPlayer3.setVolume(0.0f, 0.0f);
                        }
                        break;
                    case 6:
                        this.f16652n = false;
                        MediaPlayer mediaPlayer4 = this.f16648j;
                        if (mediaPlayer4 != null) {
                            mediaPlayer4.setVolume(1.0f, 1.0f);
                        }
                        break;
                    case 7:
                        int iIntValue = ((Integer) message.obj).intValue();
                        MediaPlayer mediaPlayer5 = this.f16648j;
                        if (mediaPlayer5 != null) {
                            try {
                                mediaPlayer5.seekTo(iIntValue, 3);
                            } catch (Exception e2) {
                                Log.w("TextureVideoView", e2);
                            }
                        }
                        break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
            throw th2;
        }
        return true;
    }

    public final void i() {
        if (b()) {
            this.f16651m.obtainMessage(3).sendToTarget();
        }
        Surface previewSurface = getPreviewSurface();
        if ((this.e == null && this.f16644f == null && this.f16645g == null) || previewSurface == null) {
            this.b = 3;
        } else {
            this.f16651m.sendEmptyMessageDelayed(1, 0L);
        }
    }

    public final void j() {
        this.f16651m.removeMessages(1);
        if (b() || this.b == 3) {
            this.f16651m.obtainMessage(3).sendToTarget();
        } else if (this.b == 1 || this.f16642a == 1) {
            this.b = 5;
            this.f16651m.obtainMessage(3).sendToTarget();
        }
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    @JacocoForceIgnore
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i10) {
        if (this.f16649k != null) {
            this.f16650l.post(new Lc.d(this, mediaPlayer, i10));
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    @JacocoForceIgnore
    public final void onCompletion(MediaPlayer mediaPlayer) {
        this.f16642a = 5;
        this.b = 5;
        this.f16656r = 0;
        if (this.f16649k != null) {
            this.f16650l.post(new RunnableC0650y(this, mediaPlayer));
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Handler handler = this.f16650l;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    @JacocoForceIgnore
    public final boolean onError(final MediaPlayer mediaPlayer, final int i10, final int i11) {
        this.f16642a = -1;
        this.b = -1;
        if (this.f16649k == null) {
            return true;
        }
        this.f16650l.post(new Runnable(mediaPlayer, i10, i11) { // from class: com.android.camera.ui.q0
            public final /* synthetic */ int b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f16983c;

            {
                this.b = i10;
                this.f16983c = i11;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TextureVideoView.d dVar = this.f16982a.f16649k;
                if (dVar != null) {
                    dVar.onError(this.b, this.f16983c);
                }
            }
        });
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(final MediaPlayer mediaPlayer, final int i10, final int i11) {
        if (this.f16649k == null) {
            return true;
        }
        this.f16650l.post(new Runnable(mediaPlayer, i10, i11) { // from class: com.android.camera.ui.r0
            public final /* synthetic */ int b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f16985c;

            {
                this.b = i10;
                this.f16985c = i11;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TextureVideoView.d dVar = this.f16984a.f16649k;
                if (dVar != null) {
                    dVar.a(this.b, this.f16985c);
                }
            }
        });
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        if (this.b == 1 && this.f16642a == 1) {
            this.f16642a = 2;
            if (b()) {
                int i10 = this.f16656r;
                if (i10 != 0) {
                    this.f16648j.seekTo(i10);
                    this.f16656r = 0;
                }
                this.f16648j.start();
                this.f16642a = 3;
                this.b = 3;
            }
            if (this.f16649k != null) {
                this.f16650l.post(new RunnableC0616r0(this, mediaPlayer));
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        setPreviewSurface(new Surface(surfaceTexture));
        if (this.f16649k != null) {
            this.f16650l.post(new a());
        }
        if (this.b == 3) {
            i();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        setPreviewSurface(null);
        j();
        if (this.f16649k == null) {
            return true;
        }
        this.f16650l.post(new b(surfaceTexture));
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
        if (this.f16649k != null) {
            this.f16650l.post(new p0(this, i10, i11, 0));
        }
    }

    public void setClearSurface(boolean z4) {
        this.d = z4;
    }

    public void setFDParams(C1589u c1589u) {
        this.f16645g = c1589u;
    }

    public void setIsNeedAudio(boolean z4) {
        this.f16653o = z4;
    }

    public void setLoop(boolean z4) {
        this.f16643c = z4;
    }

    public void setMediaPlayerCallback(d dVar) {
        this.f16649k = dVar;
        if (dVar == null) {
            this.f16650l.removeCallbacksAndMessages(null);
        }
    }

    public void setRotateDegrees(int i10) {
        this.f16655q = i10;
    }

    public void setScaleType(int i10) {
        this.f16654p = i10;
    }

    public void setSoundMute(boolean z4) {
        this.f16650l.post(new RunnableC0674d1(this, z4, 1));
    }

    public void setVideoFileDescriptor(AssetFileDescriptor assetFileDescriptor) {
        this.f16644f = assetFileDescriptor;
        this.e = null;
    }

    public void setVideoPath(String str) {
        setVideoURI(Uri.parse(str));
    }

    public void setVideoURI(Uri uri) {
        this.e = uri;
    }

    public TextureVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16642a = 0;
        this.b = 0;
        this.f16653o = true;
        this.f16654p = 4;
        this.f16655q = 90;
        a();
    }
}
