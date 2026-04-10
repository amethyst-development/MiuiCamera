package A3;

import A.S3;
import A.U3;
import P5.AbstractC0984a;
import S3.g;
import V3.InterfaceC1083m0;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.Image;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
import androidx.work.Data;
import com.android.camera.ActivityBase;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.film.FilmItem;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.C1540c;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.gl.MIGL;
import com.xiaomi.inceptionmediaprocess.EffectCameraNotifier;
import com.xiaomi.inceptionmediaprocess.EffectMediaPlayer;
import com.xiaomi.inceptionmediaprocess.MediaEffectCamera;
import com.xiaomi.inceptionmediaprocess.MediaEffectGraph;
import com.xiaomi.inceptionmediaprocess.OpenGlRender;
import com.xiaomi.inceptionmediaprocess.SystemUtil;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import o5.C3090f;
import p4.C3134a;
import s0.C3294f;
import s0.C3299k;
import tv.danmaku.ijk.media.player.misc.IjkMediaFormat;

/* JADX INFO: loaded from: classes2.dex */
public final class V0 implements V3.N, EffectCameraNotifier, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final String f586V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final String f587W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static int f588Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final Object f589Z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f590x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f591y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f592a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f593c;
    public U0 d;
    public long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ActivityBase f595g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaEffectCamera f596h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaEffectGraph f597i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public EffectMediaPlayer f598j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FilmItem f599k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile boolean f600l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f601m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List<String> f602n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public V3.O f603o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C0703k2 f604p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public OpenGlRender f605q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Handler f606r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C3090f f607s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public com.android.camera.data.observeable.a f608t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public SurfaceTexture f609u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f610w;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            V0 v02 = V0.this;
            v02.f592a = true;
            v02.m();
        }
    }

    static {
        String strH = A.W.h(new StringBuilder(), X.g.f9968a, "/film/");
        f590x = strH;
        f591y = androidx.concurrent.futures.a.g(strH, "template/");
        String strG = androidx.concurrent.futures.a.g(strH, "workspace/");
        f586V = strG;
        f587W = androidx.concurrent.futures.a.g(strG, "segments");
        f588Y = 0;
        f589Z = new Object();
    }

    @Override // Y3.c
    public final void B8(int i10, int i11, int i12) {
        C3090f c3090f;
        this.f593c = false;
        synchronized (this) {
            try {
                this.f600l = false;
                SurfaceTexture surfaceTexture = this.f609u;
                if (surfaceTexture != null && (c3090f = this.f607s) != null) {
                    c3090f.t(new R0(0, this, surfaceTexture));
                }
                SurfaceTexture surfaceTexture2 = new SurfaceTexture(false);
                this.f609u = surfaceTexture2;
                surfaceTexture2.setDefaultBufferSize(i10, i11);
                this.f609u.setOnFrameAvailableListener(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.xiaomi.inceptionmediaprocess.EffectCameraNotifier
    @JacocoForceIgnore
    public final void OnNeedStopRecording() {
        Log.d("FilmDreamImpl", "OnNeedStopRecording", new Object[0]);
        this.f606r.post(new a());
    }

    @Override // com.xiaomi.inceptionmediaprocess.EffectCameraNotifier
    @JacocoForceIgnore
    public final void OnNotifyRender() {
        Log.d("FilmDreamImpl", "OnNotifyRender", new Object[0]);
    }

    @Override // com.xiaomi.inceptionmediaprocess.EffectCameraNotifier
    public final void OnReceiveFirstFrame() {
        C0703k2 c0703k2 = this.f604p;
        c0703k2.getClass();
        Log.d("MiFilmDreamGLSurfaceViewRender", "CanRenderFrame", new Object[0]);
        c0703k2.f724i = true;
    }

    @Override // com.xiaomi.inceptionmediaprocess.EffectCameraNotifier
    @JacocoForceIgnore
    public final void OnRecordFailed() {
        Log.d("FilmDreamImpl", "OnRecordFailed", new Object[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.xiaomi.inceptionmediaprocess.EffectCameraNotifier
    public final void OnRecordFinish(String str) {
        this.f610w = System.currentTimeMillis();
        if (this.f594f == 0) {
            this.f594f = System.currentTimeMillis() - this.e;
        }
        this.f608t.b = this.f594f;
        StringBuilder sbI = A.N.i("OnRecordFinish : ", str, "  mTotalTime=");
        sbI.append(this.f594f);
        Log.d("FilmDreamImpl", sbI.toString(), new Object[0]);
        this.f602n.add(str);
        if (this.f608t.getCurrentState() != 10) {
            this.f606r.post(new S3(this, 1));
        }
    }

    @Override // Y3.f
    public final void Q2(Surface surface) {
        if (this.f603o == null) {
            this.f603o = V3.O.a();
        }
        String[] strArr = (String[]) new ArrayList(this.f602n).toArray(new String[0]);
        MediaEffectGraph mediaEffectGraph = new MediaEffectGraph();
        this.f597i = mediaEffectGraph;
        mediaEffectGraph.ConstructMediaEffectGraph();
        this.f597i.AddSourcesAndEffectBySourcesPath(strArr, new float[]{1.0f});
        EffectMediaPlayer effectMediaPlayer = new EffectMediaPlayer(this.f597i);
        this.f598j = effectMediaPlayer;
        effectMediaPlayer.ConstructMediaPlayer();
        this.f598j.SetPlayerNotify(new W0(this));
        this.f598j.SetViewSurface(surface);
        boolean z4 = C3294f.f28108n;
        boolean z7 = !z4;
        Log.d("FilmDreamImpl", A.O.b("startPlay isNeedAdjustRotate: ", z7), new Object[0]);
        Size size = !z4 ? new Size(1080, 1920) : new Size(1920, 1080);
        this.f598j.setGravity(EffectMediaPlayer.SurfaceGravity.SurfaceGravityResizeAspectFit, size.getWidth(), size.getHeight());
        this.f598j.EnableUserAdjustRotatePlay(z7);
        this.f598j.SetGraphLoop(true);
        this.f598j.StartPreView();
    }

    @Override // Y3.b
    public final void W() {
        synchronized (f589Z) {
            while (f588Y != 0) {
                Log.i("FilmDreamImpl", "waiting checkSDKStatus", new Object[0]);
                try {
                    f589Z.wait(50L);
                } catch (InterruptedException e) {
                    Log.e("FilmDreamImpl", e.getMessage(), new Object[0]);
                }
            }
            System.loadLibrary("c++_shared");
            System.loadLibrary("ffmpeg");
            System.loadLibrary("inception_video");
            SystemUtil.Init(Global.getApplication(), 123);
            f588Y = 1;
        }
        this.f599k = (FilmItem) Z.a.g().v(FilmItem.class);
        if (this.f608t == null) {
            this.f608t = (com.android.camera.data.observeable.a) Z.a.d().a(com.android.camera.data.observeable.a.class);
        }
        this.f608t.getClass();
        this.f602n = null;
        MediaEffectCamera mediaEffectCamera = new MediaEffectCamera();
        this.f596h = mediaEffectCamera;
        mediaEffectCamera.ConstructMediaEffectCamera(1920, 1080, 20971520, 30, this);
        this.f596h.SetEncoderType(2 == com.android.camera.data.data.h.S() ? IjkMediaFormat.CODEC_NAME_H264 : "h265");
        Log.d("FilmDreamImpl", "SDK version: " + MediaEffectCamera.Version(), new Object[0]);
    }

    @Override // V3.P
    public final void a1() {
        EffectMediaPlayer effectMediaPlayer = this.f598j;
        if (effectMediaPlayer != null) {
            effectMediaPlayer.StopPreView();
        }
    }

    @Override // V3.P
    public final void e() {
        this.b = true;
        this.f608t.updateState(1);
        if (this.f603o == null) {
            this.f603o = V3.O.a();
        }
        String str = f587W;
        Xb.t.c(str);
        C1540c.c();
        String str2 = this.f599k.e;
        boolean zX = com.android.camera.data.data.v.x(212);
        this.f596h.SetOrientation(this.f601m, C3299k.f());
        this.f603o.K(this.f601m - 90);
        C0703k2 c0703k2 = this.f604p;
        if (c0703k2 != null) {
            c0703k2.f713B = this.f601m;
            Log.d("MiFilmDreamGLSurfaceViewRender", "mrotate_angle" + c0703k2.f713B, new Object[0]);
            C0703k2 c0703k22 = this.f604p;
            c0703k22.f716E = zX;
            Log.d("MiFilmDreamGLSurfaceViewRender", "ResetRenderFrame", new Object[0]);
            c0703k22.f724i = false;
        }
        this.f596h.EnableFilmPicture(zX);
        this.f596h.StartRecording(str, str2, "", "");
        U0 u02 = this.d;
        if (u02 != null) {
            u02.cancel();
        }
        this.d = new U0(10500L, 1000L);
        this.e = System.currentTimeMillis();
        this.d.start();
    }

    @Override // Y3.c
    public final SurfaceTexture e3() {
        return this.f609u;
    }

    @Override // A.S2
    public final int getProcessorType() {
        return 2;
    }

    @Override // V3.InterfaceC1083m0
    public final float getRecordSpeed() {
        return 1.0f;
    }

    @Override // V3.InterfaceC1083m0
    public final long getStartRecordingTime() {
        return this.e;
    }

    @Override // V3.InterfaceC1083m0
    public final long getTotalRecordingTime() {
        return this.f608t.b;
    }

    @Override // A.S2
    public final boolean isProcessorReady() {
        return this.f600l;
    }

    @Override // V3.P
    public final boolean isRecording() {
        return this.b;
    }

    @Override // Y3.f
    public final void k() {
        EffectMediaPlayer effectMediaPlayer = this.f598j;
        if (effectMediaPlayer != null) {
            effectMediaPlayer.PausePreView();
        }
    }

    @Override // V3.P
    public final void m() {
        if (this.f594f == 0) {
            this.f594f = System.currentTimeMillis() - this.e;
        }
        this.f608t.b = this.f594f;
        U0 u02 = this.d;
        if (u02 != null) {
            u02.cancel();
        }
        this.b = false;
        this.f596h.StopRecording();
        C1540c.a();
    }

    @Override // V3.P
    public final boolean o0() {
        List<String> list = this.f602n;
        return list != null && list.size() > 0;
    }

    @Override // A.S2
    public final boolean onDrawFrame(Rect rect, int i10, int i11, boolean z4) {
        SurfaceTexture surfaceTexture;
        if (!this.f600l || (surfaceTexture = this.f609u) == null || surfaceTexture.isReleased() || rect == null) {
            return false;
        }
        int i12 = (C3299k.g() && C3294f.z()) ? rect.top : 0;
        if (this.f605q == null) {
            OpenGlRender openGlRender = new OpenGlRender();
            this.f605q = openGlRender;
            C0703k2 c0703k2 = new C0703k2(openGlRender);
            this.f604p = c0703k2;
            SurfaceTexture surfaceTexture2 = this.f609u;
            Log.d("MiFilmDreamGLSurfaceViewRender", "init :", new Object[0]);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(32);
            c0703k2.f725j = byteBufferAllocateDirect;
            byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
            c0703k2.f725j.asFloatBuffer().put(C0703k2.f710H);
            c0703k2.f725j.position(0);
            ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(32);
            c0703k2.f726k = byteBufferAllocateDirect2;
            byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
            c0703k2.f726k.asFloatBuffer().put(C0703k2.f711I);
            c0703k2.f726k.position(0);
            int iB = C0703k2.b("#version 310 es\n#extension GL_OES_EGL_image_external_essl3 : enable\nprecision mediump float;uniform samplerExternalOES tex_rgb;in vec2 textureOut;out vec4 outColor;uniform bool isFrontCamera;void main() {vec2 uv = textureOut;if(isFrontCamera) { uv.y = 1.0 - textureOut.y;}outColor = texture(tex_rgb, uv);}");
            c0703k2.e = iB;
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(iB, "vertexIn");
            c0703k2.f719a = iGlGetAttribLocation;
            if (iGlGetAttribLocation == -1) {
                Log.d("MiFilmDreamGLSurfaceViewRender", "glGetAttribLocation error ", new Object[0]);
            }
            int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(c0703k2.e, "textureIn");
            c0703k2.b = iGlGetAttribLocation2;
            if (iGlGetAttribLocation2 == -1) {
                Log.d("MiFilmDreamGLSurfaceViewRender", "glGetAttribLocation error ", new Object[0]);
            }
            GLES20.glUseProgram(c0703k2.e);
            c0703k2.f730o = GLES20.glGetUniformLocation(c0703k2.e, "tex_rgb");
            Log.d("MiFilmDreamGLSurfaceViewRender", "glGetAttribLocation mcamera_fragshader_texture: " + c0703k2.f730o, new Object[0]);
            c0703k2.f735t = GLES20.glGetUniformLocation(c0703k2.e, "modelViewProjectionMatrix");
            c0703k2.f734s = GLES20.glGetUniformLocation(c0703k2.e, "isFrontCamera");
            int iGlGenTextures = MIGL.glGenTextures("MiFilmDreamGLSurfaceViewRender cameraTexture");
            c0703k2.f717F[0] = iGlGenTextures;
            c0703k2.f729n = iGlGenTextures;
            GLES20.glBindTexture(36197, iGlGenTextures);
            GLES20.glTexParameteri(36197, Data.MAX_DATA_BYTES, 9729);
            GLES20.glTexParameteri(36197, 10241, 9729);
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glTexParameteri(36197, 10243, 33071);
            MIGL.checkGlErrorAndExit();
            Log.d("MiFilmDreamGLSurfaceViewRender", "glGetAttribLocation mcamera_texture: " + c0703k2.f729n, new Object[0]);
            int iB2 = C0703k2.b("#version 310 es\nprecision mediump float;uniform sampler2D tex_rgb;in vec2 textureOut;out vec4 outColor;void main() {vec4 res = texture(tex_rgb, textureOut);outColor = vec4(res.rgb, 1.0);}");
            c0703k2.f721f = iB2;
            int iGlGetAttribLocation3 = GLES20.glGetAttribLocation(iB2, "vertexIn");
            c0703k2.f720c = iGlGetAttribLocation3;
            if (iGlGetAttribLocation3 < 0) {
                Log.d("MiFilmDreamGLSurfaceViewRender", "programID_2 glGet vertex Location error ", new Object[0]);
            }
            int iGlGetAttribLocation4 = GLES20.glGetAttribLocation(c0703k2.f721f, "textureIn");
            c0703k2.d = iGlGetAttribLocation4;
            if (iGlGetAttribLocation4 < 0) {
                Log.d("MiFilmDreamGLSurfaceViewRender", "programID_2 glGet texture bLocation error ", new Object[0]);
            }
            GLES20.glUseProgram(c0703k2.f721f);
            MIGL.checkGlErrorAndExit();
            c0703k2.f739x = GLES20.glGetUniformLocation(c0703k2.f721f, "tex_rgb");
            Log.d("MiFilmDreamGLSurfaceViewRender", "programID_2 param ATTRIB_VERTEX2: " + c0703k2.f720c + " ATTRIB_TEXTURE2:" + c0703k2.d + " textuer2d samp:" + c0703k2.f739x, new Object[0]);
            c0703k2.f714C = new int[]{MIGL.glGenFramebuffers("MiFilmDreamGLSurfaceViewRender")};
            int i13 = c0703k2.f714C[0];
            c0703k2.f737v = i13;
            MIGL.glBindFramebuffer(i13);
            MIGL.checkGlErrorAndExit();
            c0703k2.f715D = new int[]{MIGL.glGenTextures("MiFilmDreamGLSurfaceViewRender fboTexture")};
            int i14 = c0703k2.f715D[0];
            c0703k2.f738w = i14;
            GLES20.glBindTexture(3553, i14);
            MIGL.checkGlErrorAndExit();
            GLES20.glTexImage2D(3553, 0, 6408, 3840, 2160, 0, 6408, 5121, null);
            MIGL.checkGlErrorAndExit();
            GLES20.glTexParameterf(3553, Data.MAX_DATA_BYTES, 9729.0f);
            MIGL.checkGlErrorAndExit();
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            MIGL.checkGlErrorAndExit();
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            MIGL.checkGlErrorAndExit();
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            MIGL.checkGlErrorAndExit();
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, c0703k2.f738w, 0);
            MIGL.checkGlErrorAndExit();
            GLES20.glClearColor(0.0f, 0.5f, 0.5f, 1.0f);
            MIGL.checkGlErrorAndExit();
            GLES20.glBindTexture(3553, 0);
            MIGL.checkGlErrorAndExit();
            MIGL.glBindFramebuffer(0);
            MIGL.checkGlErrorAndExit();
            Log.d("MiFilmDreamGLSurfaceViewRender", "fbo id:" + c0703k2.f737v + " mFramebufferTexture:" + c0703k2.f738w, new Object[0]);
            int iB3 = C0703k2.b("#version 310 es\n#extension GL_OES_EGL_image_external_essl3 : enable\nprecision mediump float;\nuniform samplerExternalOES tex_rgb;uniform sampler2D  filter_rgb;\nuniform bool extraVideoFilter;\nin vec2 textureOut;\nout vec4 outColor;\nuniform bool isFrontCamera;uniform int rotate_angle;uniform bool enable_film_picture;vec4 InceptionTransition(vec2 uv) { \n    if(enable_film_picture) { \n        float half_y = (1.0 - 1920.0 /2.39 /1080.0)/2.0; \n        if(uv.y < half_y || uv.y > (1.0 - half_y)) { \n            return vec4(0.0,0.0,0.0,1.0); \n        } \n    } \n    if(rotate_angle == 0 || rotate_angle == 90 || rotate_angle == 270 || rotate_angle == 180) { \n        if(isFrontCamera) { \n            if(uv.y > 0.5) { \n                uv.y = 1.0 - uv.y; \n            } \n        } else { \n            if(uv.y < 0.5) { \n                uv.y = 1.0 - uv.y; \n            } \n        } \n    } else { \n        if(isFrontCamera) { \n            if(uv.y < 0.5) { \n                uv.y =  1.0 - uv.y; \n            } \n        } else { \n            if(uv.y > 0.5) { \n                uv.y =  1.0 - uv.y; \n            } \n        }  \n    } \n    vec4 res = texture(tex_rgb, uv); \n    if (extraVideoFilter) { \n        float quadx, quady, x, y; \n        float bi = floor(res.b * 63.0); \n        float mixratio = res.b * 63.0 - floor(res.b * 63.0); \n        quady = floor(bi / 8.0); \n        quadx = bi - quady * 8.0; \n        x = quadx * 64.0 + clamp(res.r * 63.0, 1.0, 63.0); \n        y = quady * 64.0 + clamp(res.g * 63.0, 1.0, 63.0); \n        vec2 poss1 = vec2(x / 512.0, y / 512.0); \n        bi = bi + 1.0; \n        quady = floor(bi / 8.0); \n        quadx = bi - quady * 8.0; \n        x = quadx * 64.0 + clamp(res.r * 63.0, 1.0, 63.0); \n        y = quady * 64.0 + clamp(res.g * 63.0, 1.0, 63.0); \n        vec2 poss2 = vec2(x / 512.0, y / 512.0); \n        vec4 color1 = texture(filter_rgb, poss1); \n        vec4 color2 = texture(filter_rgb, poss2); \n        res = mix(color1, color2, mixratio); \n    } \n    return res; \n} \nvoid main() {\n    vec2 uv = vec2(textureOut.x, textureOut.y);\n outColor = InceptionTransition(uv);\n}");
            c0703k2.f723h = iB3;
            GLES20.glUseProgram(iB3);
            c0703k2.f741z = GLES20.glGetUniformLocation(c0703k2.f723h, "filter_rgb");
            c0703k2.f712A = GLES20.glGetUniformLocation(c0703k2.f723h, "extraVideoFilter");
            c0703k2.f736u = GLES20.glGetUniformLocation(c0703k2.f723h, "modelViewProjectionMatrix");
            c0703k2.f732q = GLES20.glGetUniformLocation(c0703k2.f723h, "isFrontCamera");
            c0703k2.f733r = GLES20.glGetUniformLocation(c0703k2.f723h, "enable_film_picture");
            Log.d("MiFilmDreamGLSurfaceViewRender", "glGetAttribLocation filter rgb id: " + c0703k2.f741z + " extraVideoFilter id:" + c0703k2.f712A, new Object[0]);
            int iGlGenTextures2 = MIGL.glGenTextures("MiFilmDreamGLSurfaceViewRender rgbTexture");
            int[] iArr = c0703k2.f740y;
            iArr[0] = iGlGenTextures2;
            Log.d("MiFilmDreamGLSurfaceViewRender", "generate texture rgb id: " + iArr[0], new Object[0]);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, iArr[0]);
            GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9729);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLES20.glUniform1i(c0703k2.f741z, 1);
            GLES20.glTexImage2D(3553, 0, 6408, 512, 512, 0, 6408, 5121, null);
            GLES20.glUniform1i(c0703k2.f712A, 0);
            MIGL.checkGlErrorAndExit();
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(c0703k2.f723h, "rotate_angle");
            c0703k2.f722g = iGlGetUniformLocation;
            GLES20.glUniform1i(iGlGetUniformLocation, 0);
            MIGL.checkGlErrorAndExit();
            byte[] bArr = new byte[c0703k2.f725j.remaining()];
            c0703k2.f725j.get(bArr);
            c0703k2.f725j.position(0);
            byte[] bArr2 = new byte[c0703k2.f726k.remaining()];
            c0703k2.f726k.get(bArr2);
            c0703k2.f726k.position(0);
            openGlRender.SetOpengGlRenderParams(c0703k2.f721f, c0703k2.f738w, c0703k2.f739x, c0703k2.f720c, c0703k2.d, bArr, bArr2);
            openGlRender.SetCurrentGLContext(c0703k2.f738w);
            c0703k2.f727l = surfaceTexture2;
            surfaceTexture2.attachToGLContext(c0703k2.f729n);
            boolean zX = com.android.camera.data.data.v.x(212);
            C0703k2 c0703k22 = this.f604p;
            if (c0703k22 != null) {
                c0703k22.f716E = zX;
                Log.d("MiFilmDreamGLSurfaceViewRender", "ResetRenderFrame", new Object[0]);
                c0703k22.f724i = false;
            }
            this.f605q.SetWindowSize(rect.left, i12, rect.width(), rect.height());
            this.f593c = true;
        }
        int i15 = C3299k.f() ? 0 : -90;
        C0703k2 c0703k23 = this.f604p;
        c0703k23.f727l.updateTexImage();
        SurfaceTexture surfaceTexture3 = c0703k23.f727l;
        float[] fArr = c0703k23.f728m;
        surfaceTexture3.getTransformMatrix(fArr);
        Matrix.setIdentityM(fArr, 0);
        Matrix.rotateM(c0703k23.f728m, 0, i15, 0.0f, 0.0f, 1.0f);
        if (this.f610w <= 0) {
            this.f610w = System.currentTimeMillis();
        }
        if (!this.b || this.f592a) {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16384);
            C0703k2 c0703k24 = this.f604p;
            int i16 = rect.left;
            c0703k24.a(i16, i12, rect.right - i16, rect.bottom - rect.top, i15);
            return true;
        }
        C0703k2 c0703k25 = this.f604p;
        int[] iArr2 = c0703k25.f718G;
        GLES20.glGetIntegerv(36006, iArr2, 0);
        GLES20.glViewport(0, 0, 3840, 2160);
        MIGL.glBindFramebuffer(c0703k25.f737v);
        GLES20.glUseProgram(c0703k25.e);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, c0703k25.f729n);
        MIGL.checkGlErrorAndExit();
        GLES20.glUniform1i(c0703k25.f730o, 0);
        MIGL.checkGlErrorAndExit();
        GLES20.glUniform1i(c0703k25.f734s, 0);
        MIGL.checkGlErrorAndExit();
        float[] fArr2 = c0703k25.f728m;
        Matrix.setIdentityM(fArr2, 0);
        GLES20.glUniformMatrix4fv(c0703k25.f735t, 1, false, fArr2, 0);
        MIGL.checkGlErrorAndExit();
        GLES20.glEnableVertexAttribArray(c0703k25.f719a);
        MIGL.checkGlErrorAndExit();
        GLES20.glVertexAttribPointer(c0703k25.f719a, 2, 5126, false, 0, (Buffer) c0703k25.f725j);
        MIGL.checkGlErrorAndExit();
        GLES20.glEnableVertexAttribArray(c0703k25.b);
        MIGL.checkGlErrorAndExit();
        GLES20.glVertexAttribPointer(c0703k25.b, 2, 5126, false, 0, (Buffer) c0703k25.f726k);
        MIGL.checkGlErrorAndExit();
        GLES20.glDrawArrays(5, 0, 4);
        MIGL.checkGlErrorAndExit();
        GLES20.glFinish();
        MIGL.checkGlErrorAndExit();
        GLES20.glDisableVertexAttribArray(c0703k25.f719a);
        GLES20.glDisableVertexAttribArray(c0703k25.b);
        MIGL.checkGlErrorAndExit();
        MIGL.glBindFramebuffer(0);
        MIGL.checkGlErrorAndExit();
        MIGL.glBindFramebuffer(iArr2[0]);
        this.f596h.NeedProcessTexture(this.f609u.getTimestamp() / 1000000, 3840, 2160);
        if (this.f604p.f724i) {
            this.f605q.RenderFrame();
            return true;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        C0703k2 c0703k26 = this.f604p;
        int i17 = rect.left;
        c0703k26.a(i17, i12, rect.right - i17, rect.bottom - rect.top, i15);
        return true;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this) {
            try {
                if (this.f609u == surfaceTexture) {
                    if (!this.f600l) {
                        this.f600l = true;
                    }
                    this.f607s.f27126j.e();
                    this.f607s.requestRender();
                    this.f607s.f27126j.f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Y3.b
    public final void onOrientationChanged(int i10, int i11, int i12) {
        int i13 = this.f601m;
        int i14 = (i11 + i12) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        if (i13 == i14 || this.f596h == null || this.b) {
            return;
        }
        this.f601m = i14;
        C0703k2 c0703k2 = this.f604p;
        if (c0703k2 != null) {
            c0703k2.f713B = i14;
            Log.d("MiFilmDreamGLSurfaceViewRender", "mrotate_angle" + c0703k2.f713B, new Object[0]);
        }
    }

    @Override // P5.AbstractC0984a.j
    @JacocoForceIgnore
    public final boolean onPreviewFrame(Image image, AbstractC0984a abstractC0984a, int i10) {
        return true;
    }

    @Override // Y3.f
    public final void q() {
        EffectMediaPlayer effectMediaPlayer = this.f598j;
        if (effectMediaPlayer != null) {
            effectMediaPlayer.ResumePreView();
        }
    }

    @Override // Y3.b
    public final void q7() {
        Xb.t.j(f590x, f591y, f586V, f587W);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[SYNTHETIC] */
    @Override // Y3.f
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(String str) throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        boolean z4 = false;
        String str2 = this.f602n.size() > 0 ? this.f602n.get(0) : null;
        if (str2 != null && str != null) {
            try {
                fileInputStream = new FileInputStream(str2);
                try {
                    fileOutputStream = new FileOutputStream(str);
                } catch (Exception e) {
                    e = e;
                    fileOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                }
            } catch (Exception e2) {
                e = e2;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i10 = fileInputStream.read(bArr);
                    if (i10 != -1) {
                        fileOutputStream.write(bArr, 0, i10);
                    } else {
                        try {
                            break;
                        } catch (Exception unused) {
                        }
                    }
                }
                fileInputStream.close();
                try {
                    fileOutputStream.close();
                } catch (Exception e4) {
                    Log.w("FilmDreamImpl", "copyFile error", e4);
                }
                z4 = true;
            } catch (Exception e7) {
                e = e7;
                fileInputStream2 = fileInputStream;
                try {
                    Log.w("FilmDreamImpl", "copyFile error", e);
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (Exception unused2) {
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e10) {
                            Log.w("FilmDreamImpl", "copyFile error", e10);
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (Exception unused3) {
                        }
                    }
                    if (fileOutputStream != null) {
                        throw th;
                    }
                    try {
                        fileOutputStream.close();
                        throw th;
                    } catch (Exception e11) {
                        Log.w("FilmDreamImpl", "copyFile error", e11);
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                }
                if (fileOutputStream != null) {
                }
            }
        }
        this.f608t.updateState(z4 ? 7 : 8);
    }

    @Override // S3.a
    public final void registerProtocol() {
        S3.g gVar = g.a.f8386a;
        gVar.a(V3.N.class, this);
        gVar.a(InterfaceC1083m0.class, this);
    }

    @Override // A.S2
    public final void releaseRender() {
    }

    @Override // V3.InterfaceC1083m0
    @JacocoForceIgnore
    public final void setMaxDuration(long j10) {
    }

    @Override // V3.InterfaceC1083m0
    @JacocoForceIgnore
    public final void setRecordSpeed(int i10) {
    }

    @Override // Y3.f
    public final void u(C3134a c3134a) {
        this.f608t.updateState(q4.d.g(Global.getApplication(), c3134a.f27439a, this.f602n.size() > 0 ? this.f602n.get(0) : null) ? 7 : 8);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        S3.g gVar = g.a.f8386a;
        gVar.b(V3.N.class, this);
        gVar.b(InterfaceC1083m0.class, this);
        if (this.b) {
            this.b = false;
            this.f592a = false;
            m();
        }
        final MediaEffectCamera mediaEffectCamera = this.f596h;
        final EffectMediaPlayer effectMediaPlayer = this.f598j;
        if (effectMediaPlayer != null) {
            effectMediaPlayer.StopPreView();
        }
        final MediaEffectGraph mediaEffectGraph = this.f597i;
        Bg.l.u(CameraSchedulers.sSDKScheduler, new Runnable() { // from class: A3.S0
            @Override // java.lang.Runnable
            public final void run() {
                MediaEffectCamera mediaEffectCamera2 = mediaEffectCamera;
                EffectMediaPlayer effectMediaPlayer2 = effectMediaPlayer;
                MediaEffectGraph mediaEffectGraph2 = mediaEffectGraph;
                Log.v("FilmDreamImpl", "[KTP] release: E");
                Object obj = V0.f589Z;
                synchronized (obj) {
                    if (mediaEffectCamera2 != null) {
                        try {
                            Log.d("FilmDreamImpl", "release mediaEffectCamera", new Object[0]);
                            mediaEffectCamera2.DestructMediaEffectCamera();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (effectMediaPlayer2 != null) {
                        Log.d("FilmDreamImpl", "release effectMediaPlayer", new Object[0]);
                        effectMediaPlayer2.DestructMediaPlayer();
                    }
                    if (mediaEffectGraph2 != null) {
                        Log.d("FilmDreamImpl", "release mediaEffectGraph", new Object[0]);
                        mediaEffectGraph2.DestructMediaEffectGraph();
                    }
                    SystemUtil.UnInit();
                    Log.d("FilmDreamImpl", "sSDKStatus=" + V0.f588Y, new Object[0]);
                    V0.f588Y = 0;
                    obj.notifyAll();
                }
                Log.v("FilmDreamImpl", "[KTP] release: X");
            }
        });
        this.f596h = null;
        this.f598j = null;
        this.f597i = null;
        this.f606r.removeCallbacksAndMessages(null);
        synchronized (this) {
            this.f607s.t(new U3(this, 1));
        }
    }

    @Override // V3.P
    public final boolean v() {
        return this.b && System.currentTimeMillis() - this.e > 500;
    }

    @Override // V3.P
    public final boolean x0() {
        return this.f593c;
    }

    @Override // com.xiaomi.inceptionmediaprocess.EffectCameraNotifier
    @JacocoForceIgnore
    public final void OnRecordFinish(String str, long j10, long j11) {
        OnRecordFinish(str);
    }
}
