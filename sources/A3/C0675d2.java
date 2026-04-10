package A3;

import A.C0594m2;
import A.RunnableC0549d2;
import A.RunnableC0567h0;
import A.S2;
import P5.AbstractC0984a;
import S3.g;
import Xb.C1113c;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.Image;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.view.Surface;
import androidx.work.Data;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.C1540c;
import com.google.android.play.core.splitinstall.SplitInstallHelper;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.gl.MIGL;
import com.xiaomi.mediaprocess.EffectCameraNotifier;
import com.xiaomi.mediaprocess.EffectMediaPlayer;
import com.xiaomi.mediaprocess.EffectNotifier;
import com.xiaomi.mediaprocess.MediaComposeFile;
import com.xiaomi.mediaprocess.MediaEffectCamera;
import com.xiaomi.mediaprocess.MediaEffectGraph;
import com.xiaomi.mediaprocess.OpenGlRender;
import com.xiaomi.microfilm.vlog.vv.VVItem;
import com.xiaomi.vlog.SystemUtil;
import hf.C2712j;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import o5.C3090f;
import p4.C3134a;
import q4.C3177a;
import s0.C3294f;
import s0.C3299k;

/* JADX INFO: renamed from: A3.d2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0675d2 implements Y3.a, S2, EffectCameraNotifier, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f656x = A.W.h(new StringBuilder(), X.g.f9971g, "watermark.mp4");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f657a;
    public Disposable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Application f658c;
    public MediaEffectCamera d;
    public MediaEffectGraph e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EffectMediaPlayer f659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MediaComposeFile f660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ParcelFileDescriptor f661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.xiaomi.microfilm.vlog.vv.v f663j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public VVItem f664k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f665l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Y3.g f666m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public l2 f667n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public OpenGlRender f668o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Handler f669p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C3090f f670q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.android.camera.data.observeable.d f671r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public SurfaceTexture f672s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile boolean f673t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ByteBuffer f674u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f675w;

    /* JADX INFO: renamed from: A3.d2$a */
    public class a implements EffectNotifier {
    }

    /* JADX INFO: renamed from: A3.d2$b */
    public class b implements EffectNotifier {
    }

    @Override // Y3.c
    public final void B8(int i10, int i11, int i12) {
        synchronized (this) {
            try {
                this.f673t = false;
                SurfaceTexture surfaceTexture = this.f672s;
                if (surfaceTexture != null) {
                    this.f675w = 0L;
                    C3090f c3090f = this.f670q;
                    if (c3090f != null) {
                        c3090f.t(new RunnableC0549d2(1, this, surfaceTexture));
                    }
                }
                SurfaceTexture surfaceTexture2 = new SurfaceTexture(false);
                this.f672s = surfaceTexture2;
                surfaceTexture2.setDefaultBufferSize(i10, i11);
                this.f672s.setOnFrameAvailableListener(this);
                C3090f c3090f2 = this.f670q;
                if (c3090f2 != null) {
                    c3090f2.D(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Y3.f
    public final String Hg(int i10) {
        com.xiaomi.microfilm.vlog.vv.v vVar = this.f663j;
        return vVar != null ? vVar.a(i10) : "";
    }

    @Override // Y3.d
    public final void K3() {
        k1();
    }

    @Override // Y3.f
    public final void Q2(Surface surface) {
        VVItem vVItem = this.f664k;
        if (vVItem == null) {
            return;
        }
        m(vVItem, this.f663j);
        EffectMediaPlayer effectMediaPlayer = new EffectMediaPlayer(this.e);
        this.f659f = effectMediaPlayer;
        effectMediaPlayer.a();
        EffectMediaPlayer effectMediaPlayer2 = this.f659f;
        C0671c2 c0671c2 = new C0671c2();
        effectMediaPlayer2.getClass();
        EffectMediaPlayer.g(c0671c2);
        this.f659f.getClass();
        EffectMediaPlayer.h(surface);
        this.f659f.getClass();
        EffectMediaPlayer.k();
        this.f659f.getClass();
        EffectMediaPlayer.f();
        this.f659f.getClass();
        EffectMediaPlayer.e();
        this.f659f.getClass();
        EffectMediaPlayer.i();
    }

    @Override // Y3.b
    public final void W() {
        Bitmap bitmapDecodeFile;
        Application application = this.f658c;
        SplitInstallHelper.loadLibrary(application, "c++_shared");
        SplitInstallHelper.loadLibrary(application, "ffmpeg");
        SplitInstallHelper.loadLibrary(application, "vvmediaeditor");
        SystemUtil.Init(application, 123, application.getPackageName());
        try {
            C1113c.m(application, "vv/watermark.zip", X.g.f9971g);
        } catch (IOException e) {
            Log.w("LiveSubVVImpl", e);
        }
        VVItem vVItem = (VVItem) Z.a.g().v(VVItem.class);
        if (vVItem != null) {
            this.f664k = vVItem;
            if (this.f671r == null) {
                this.f671r = (com.android.camera.data.observeable.d) Z.a.d().a(com.android.camera.data.observeable.d.class);
            }
            this.f663j = this.f671r.a(X.g.e, this.f664k.f15870id);
            String str = vVItem.e;
            Log.d("LiveSubVVImpl", "initFilter", new Object[0]);
            if (!TextUtils.isEmpty(str) && H2.l(str)) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    options.outWidth = 512;
                    options.outHeight = 512;
                    bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
                } catch (OutOfMemoryError e2) {
                    Log.e("LiveSubVVImpl", "initFilter: " + e2.getMessage(), new Object[0]);
                    bitmapDecodeFile = null;
                }
                if (bitmapDecodeFile != null) {
                    try {
                        boolean zHasAlpha = bitmapDecodeFile.hasAlpha();
                        int[] iArr = new int[262144];
                        int[] iArr2 = new int[262144];
                        bitmapDecodeFile.getPixels(iArr, 0, 512, 0, 0, 512, 512);
                        if (!bitmapDecodeFile.isRecycled()) {
                            bitmapDecodeFile.recycle();
                        }
                        for (int i10 = 0; i10 < 512; i10++) {
                            for (int i11 = 0; i11 < 512; i11++) {
                                int i12 = (i10 * 512) + i11;
                                int i13 = iArr[i12];
                                iArr2[i12] = ((((((zHasAlpha ? Color.alpha(i13) : 255) * 256) + Color.blue(i13)) * 256) + Color.green(i13)) * 256) + Color.red(i13);
                            }
                        }
                        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(8388608);
                        this.f674u = byteBufferAllocateDirect;
                        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
                        this.f674u.asIntBuffer().put(iArr2);
                        this.f674u.position(0);
                        Log.d("LiveSubVVImpl", "initFilter ok", new Object[0]);
                    } catch (OutOfMemoryError e4) {
                        Log.e("LiveSubVVImpl", "initFilter: " + e4.getMessage(), new Object[0]);
                        this.f674u = null;
                    }
                }
            }
            MediaEffectCamera mediaEffectCamera = new MediaEffectCamera();
            this.d = mediaEffectCamera;
            mediaEffectCamera.d(C3299k.f() ? 0 : 90);
            this.d.a(this);
            Log.d("LiveSubVVImpl", "loadLibs version : " + MediaEffectCamera.g(), new Object[0]);
        }
    }

    @Override // Y3.c
    public final SurfaceTexture e3() {
        return this.f672s;
    }

    @Override // Y3.d
    public final void g9() {
        if (this.f666m == null) {
            this.f666m = Y3.g.a();
        }
        if (!this.f657a) {
            int i10 = this.f665l;
            if (i10 >= 0) {
                this.f666m.K1(i10, this.f664k.f(i10));
                return;
            }
            return;
        }
        this.f657a = false;
        this.d.f();
        C1540c.a();
        if (!TextUtils.isEmpty(null)) {
            Log.e("LiveSubVVImpl", "temp path exists", new Object[0]);
            File file = new File((String) null);
            if (file.exists()) {
                file.delete();
            }
        }
        Disposable disposable = this.b;
        if (disposable != null && !disposable.isDisposed()) {
            this.b.dispose();
        }
        this.f665l = this.f663j.d.size();
        Log.d("LiveSubVVImpl", "revert index: " + this.f665l, new Object[0]);
        Y3.g gVar = this.f666m;
        int i11 = this.f665l;
        gVar.K1(i11, -this.f664k.f(i11));
        this.f665l = -1;
    }

    @Override // A.S2
    public final int getProcessorType() {
        return 2;
    }

    @Override // A.S2
    public final boolean isProcessorReady() {
        return this.f673t;
    }

    @Override // Y3.d
    public final boolean isRecording() {
        return this.f657a;
    }

    @Override // Y3.f
    public final void k() {
        if (this.f659f != null) {
            EffectMediaPlayer.c();
        }
    }

    @Override // Y3.d
    public final void k1() {
        C1540c.c();
        if (this.f666m == null) {
            this.f666m = Y3.g.a();
        }
        int size = this.f663j.d.size();
        this.f665l = size;
        if (size == 0) {
            Xb.t.j(this.f663j.f19025f);
        }
        long jF = this.f664k.f(this.f665l);
        VVItem vVItem = this.f664k;
        String str = vVItem.f18955h;
        String str2 = vVItem.f18953f;
        String str3 = vVItem.e;
        long j10 = vVItem.f18958k;
        this.f666m.p6(this.f663j);
        if (j10 == 0) {
            j10 = 0;
        }
        long jF2 = j10;
        for (int i10 = 0; i10 < this.f665l; i10++) {
            ArrayList arrayList = this.f664k.f18960m;
            jF2 = (long) ((this.f664k.f(i10) / (arrayList == null ? 1.0f : ((Float) arrayList.get(i10)).floatValue())) + jF2);
        }
        StringBuilder sb2 = new StringBuilder("start : ");
        sb2.append(jF);
        sb2.append(" | ");
        sb2.append(str);
        A.X.o(sb2, " | ", str2, " | ", str3);
        Log.d("LiveSubVVImpl", C0594m2.c(jF2, " | ", sb2), new Object[0]);
        MediaEffectCamera mediaEffectCamera = this.d;
        if (mediaEffectCamera != null) {
            mediaEffectCamera.d(C3299k.f() ? 0 : 90);
            this.d.e(this.f665l, jF2, this.f663j.f19025f, this.f664k.baseArchivesFolder);
        }
        this.f657a = true;
        long j11 = jF / 100;
        Log.d("LiveSubVVImpl", V1.A.c(jF, "startCountDown: "), new Object[0]);
        Observable.intervalRange(0L, j11, 0L, 100L, TimeUnit.MILLISECONDS).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new C0667b2(this, (j11 * 100) - 100));
    }

    public final void m(VVItem vVItem, com.xiaomi.microfilm.vlog.vv.v vVar) {
        String str = vVItem.f18955h;
        ArrayList arrayList = new ArrayList(vVar.d);
        String str2 = f656x;
        File file = new File(str2);
        if (!file.exists() || file.length() <= 80000) {
            Log.e("LiveSubVVImpl", "watermark file not exists", new Object[0]);
        } else {
            arrayList.add(str2);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        MediaEffectGraph mediaEffectGraph = new MediaEffectGraph();
        this.e = mediaEffectGraph;
        mediaEffectGraph.c();
        this.e.getClass();
        MediaEffectGraph.e();
        MediaEffectGraph mediaEffectGraph2 = this.e;
        String str3 = vVItem.baseArchivesFolder;
        mediaEffectGraph2.getClass();
        MediaEffectGraph.b(strArr, str3);
        this.e.a(str);
    }

    @Override // Y3.d
    @JacocoForceIgnore
    public final int n6() {
        if (this.f657a || this.f675w == 0 || System.currentTimeMillis() - this.f675w < 200) {
            return 1;
        }
        return o0() ? 3 : 2;
    }

    @Override // Y3.d
    public final boolean o0() {
        return this.f663j.d.size() >= this.f664k.f18959l.size();
    }

    @Override // A.S2
    public final boolean onDrawFrame(Rect rect, int i10, int i11, boolean z4) {
        String str;
        if (!this.f673t) {
            return false;
        }
        SurfaceTexture surfaceTexture = this.f672s;
        if (surfaceTexture == null || surfaceTexture.isReleased() || rect == null) {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16384);
            return false;
        }
        int i12 = (C3299k.g() && C3294f.z()) ? rect.top : 0;
        if (this.f668o == null) {
            OpenGlRender openGlRender = new OpenGlRender();
            this.f668o = openGlRender;
            openGlRender.d(rect.left, i12, rect.width(), rect.height());
            OpenGlRender openGlRender2 = this.f668o;
            l2 l2Var = new l2();
            l2Var.f748a = 0;
            l2Var.b = 0;
            l2Var.f749c = 0;
            l2Var.d = 0;
            l2Var.f752h = null;
            l2Var.f753i = null;
            l2Var.f755k = new float[16];
            int[] iArr = new int[1];
            l2Var.f765u = iArr;
            l2Var.f768x = new int[1];
            this.f667n = l2Var;
            l2Var.f769y = this.f674u;
            SurfaceTexture surfaceTexture2 = this.f672s;
            Log.d("MiGLSurfaceViewRender", "init :", new Object[0]);
            MIGL.checkGlError("clear error");
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(32);
            l2Var.f752h = byteBufferAllocateDirect;
            byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
            l2Var.f752h.asFloatBuffer().put(l2.f747z);
            l2Var.f752h.position(0);
            ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(32);
            l2Var.f753i = byteBufferAllocateDirect2;
            byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
            l2Var.f753i.asFloatBuffer().put(l2.f746A);
            l2Var.f753i.position(0);
            int iB = l2.b("#version 310 es\n#extension GL_OES_EGL_image_external_essl3 : enable \nprecision mediump float;uniform samplerExternalOES tex_rgb;in vec2 textureOut;out vec4 outColor;void main() {outColor = texture(tex_rgb, textureOut);}");
            l2Var.e = iB;
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(iB, "vertexIn");
            l2Var.f748a = iGlGetAttribLocation;
            if (iGlGetAttribLocation == -1) {
                Log.d("MiGLSurfaceViewRender", "glGetAttribLocation error ", new Object[0]);
            }
            int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(l2Var.e, "textureIn");
            l2Var.b = iGlGetAttribLocation2;
            if (iGlGetAttribLocation2 == -1) {
                Log.d("MiGLSurfaceViewRender", "glGetAttribLocation error ", new Object[0]);
            }
            GLES20.glUseProgram(l2Var.e);
            l2Var.f757m = GLES20.glGetUniformLocation(l2Var.e, "tex_rgb");
            Log.d("MiGLSurfaceViewRender", "glGetAttribLocation mcamera_fragshader_texture: " + l2Var.f757m, new Object[0]);
            l2Var.f758n = GLES20.glGetUniformLocation(l2Var.e, "modelViewProjectionMatrix");
            int[] iArrGlGenTextures = MIGL.glGenTextures(1, "MiGLSurfaceViewRender cameraTexture");
            l2Var.f768x = iArrGlGenTextures;
            int i13 = iArrGlGenTextures[0];
            l2Var.f756l = i13;
            GLES20.glBindTexture(36197, i13);
            GLES20.glTexParameteri(36197, Data.MAX_DATA_BYTES, 9729);
            GLES20.glTexParameteri(36197, 10241, 9729);
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glTexParameteri(36197, 10243, 33071);
            MIGL.checkGlErrorAndExit();
            Log.d("MiGLSurfaceViewRender", "glGetAttribLocation mcamera_texture: " + l2Var.f756l, new Object[0]);
            int iB2 = l2.b("#version 310 es\nprecision mediump float;uniform sampler2D tex_rgb;in vec2 textureOut;out vec4 outColor;void main() {vec4 res = texture(tex_rgb, textureOut);float r = clamp(1.1643 * (res.r - 0.0625) + 1.5958  * (res.b - 0.5), 0.0, 1.0);float g = clamp(1.1643 * (res.r - 0.0625) - 0.39173 * (res.g - 0.5) - 0.81290 * (res.b - 0.5), 0.0, 1.0);float b = clamp(1.1643 * (res.r - 0.0625) + 2.017   * (res.g - 0.5), 0.0, 1.0);outColor = vec4(r, g, b, 1.0);}");
            l2Var.f750f = iB2;
            int iGlGetAttribLocation3 = GLES20.glGetAttribLocation(iB2, "vertexIn");
            l2Var.f749c = iGlGetAttribLocation3;
            if (iGlGetAttribLocation3 < 0) {
                Log.d("MiGLSurfaceViewRender", "programID_2 glGet vertex Location error ", new Object[0]);
            }
            int iGlGetAttribLocation4 = GLES20.glGetAttribLocation(l2Var.f750f, "textureIn");
            l2Var.d = iGlGetAttribLocation4;
            if (iGlGetAttribLocation4 < 0) {
                Log.d("MiGLSurfaceViewRender", "programID_2 glGet texture bLocation error ", new Object[0]);
            }
            GLES20.glUseProgram(l2Var.f750f);
            MIGL.checkGlErrorAndExit();
            l2Var.f764t = GLES20.glGetUniformLocation(l2Var.f750f, "tex_rgb");
            Log.d("MiGLSurfaceViewRender", "programID_2 param ATTRIB_VERTEX2: " + l2Var.f749c + " ATTRIB_TEXTURE2:" + l2Var.d + " textuer2d samp:" + l2Var.f764t, new Object[0]);
            l2Var.f760p = new int[]{MIGL.glGenFramebuffers("MiGLSurfaceViewRender")};
            MIGL.checkGlErrorAndExit();
            int i14 = l2Var.f760p[0];
            l2Var.f762r = i14;
            MIGL.glBindFramebuffer(i14);
            MIGL.checkGlErrorAndExit();
            l2Var.f761q = MIGL.glGenTextures(1, "MiGLSurfaceViewRender fboTexture");
            MIGL.checkGlErrorAndExit();
            int i15 = l2Var.f761q[0];
            l2Var.f763s = i15;
            GLES20.glBindTexture(3553, i15);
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
            str = "textureIn";
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, l2Var.f763s, 0);
            MIGL.checkGlErrorAndExit();
            GLES20.glClearColor(0.0f, 0.5f, 0.5f, 1.0f);
            MIGL.checkGlErrorAndExit();
            GLES20.glBindTexture(3553, 0);
            MIGL.checkGlErrorAndExit();
            MIGL.glBindFramebuffer(0);
            MIGL.checkGlErrorAndExit();
            Log.d("MiGLSurfaceViewRender", "fbo id:" + l2Var.f762r + " mFramebufferTexture:" + l2Var.f763s, new Object[0]);
            int iB3 = l2.b("#version 310 es\nprecision mediump float;\nuniform sampler2D tex_rgb, filter_rgb;\nuniform bool extraVideoFilter;\nin vec2 textureOut;\nout vec4 outColor;void main() {\n    vec2 uv = vec2(textureOut.x, 1.0 - textureOut.y);\n    vec4 res = texture(tex_rgb, uv);\n    if (extraVideoFilter) {\n        float quadx, quady, x, y;\n        float bi = floor(res.b * 63.0);\n        float mixratio = res.b * 63.0 - floor(res.b * 63.0);\n\n        quady = floor(bi / 8.0);\n        quadx = bi - quady * 8.0;\n        x = quadx * 64.0 + clamp(res.r * 63.0, 1.0, 63.0);\n        y = quady * 64.0 + clamp(res.g * 63.0, 1.0, 63.0);\n        vec2 poss1 = vec2(x / 512.0, y / 512.0);\n\n        bi = bi + 1.0;\n        quady = floor(bi / 8.0);\n        quadx = bi - quady * 8.0;\n        x = quadx * 64.0 + clamp(res.r * 63.0, 1.0, 63.0);\n        y = quady * 64.0 + clamp(res.g * 63.0, 1.0, 63.0);\n        vec2 poss2 = vec2(x / 512.0, y / 512.0);\n\n        vec4 color1 = texture(filter_rgb, poss1);\n        vec4 color2 = texture(filter_rgb, poss2);\n        res = mix(color1, color2, mixratio);\n\n}\n    outColor = res;\n}");
            l2Var.f751g = iB3;
            GLES20.glUseProgram(iB3);
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(l2Var.f751g, "modelViewProjectionMatrix");
            l2Var.f759o = iGlGetUniformLocation;
            if (iGlGetUniformLocation < 0) {
                Log.d("MiGLSurfaceViewRender", "mpreviewFilterProgramID glGet modelViewProjectionMatrix Location error ", new Object[0]);
            }
            l2Var.f766v = GLES20.glGetUniformLocation(l2Var.f751g, "filter_rgb");
            l2Var.f767w = GLES20.glGetUniformLocation(l2Var.f751g, "extraVideoFilter");
            Log.d("MiGLSurfaceViewRender", "glGetAttribLocation filter rgb id: " + l2Var.f766v + " extraVideoFilter id:" + l2Var.f767w, new Object[0]);
            iArr[0] = MIGL.glGenTextures("MiGLSurfaceViewRender rgbTexture");
            StringBuilder sb2 = new StringBuilder("generate texture rgb id: ");
            sb2.append(iArr[0]);
            Log.d("MiGLSurfaceViewRender", sb2.toString(), new Object[0]);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, iArr[0]);
            GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9729);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLES20.glUniform1i(l2Var.f766v, 1);
            GLES20.glTexImage2D(3553, 0, 6408, 512, 512, 0, 6408, 5121, l2Var.f769y);
            GLES20.glUniform1i(l2Var.f767w, l2Var.f769y != null ? 1 : 0);
            MIGL.checkGlErrorAndExit();
            byte[] bArr = new byte[l2Var.f752h.remaining()];
            l2Var.f752h.get(bArr);
            l2Var.f752h.position(0);
            byte[] bArr2 = new byte[l2Var.f753i.remaining()];
            l2Var.f753i.get(bArr2);
            l2Var.f753i.position(0);
            int i16 = l2Var.f750f;
            int i17 = l2Var.f763s;
            int i18 = l2Var.f764t;
            int i19 = l2Var.f749c;
            int i20 = l2Var.d;
            openGlRender2.getClass();
            OpenGlRender.c(i16, i17, i18, i19, i20, bArr, bArr2);
            OpenGlRender.b(l2Var.f763s);
            l2Var.f754j = surfaceTexture2;
            surfaceTexture2.attachToGLContext(l2Var.f756l);
        } else {
            str = "textureIn";
        }
        l2 l2Var2 = this.f667n;
        int i21 = C3299k.f() ? 0 : -90;
        l2Var2.f754j.updateTexImage();
        SurfaceTexture surfaceTexture3 = l2Var2.f754j;
        float[] fArr = l2Var2.f755k;
        surfaceTexture3.getTransformMatrix(fArr);
        Matrix.setIdentityM(fArr, 0);
        Matrix.rotateM(l2Var2.f755k, 0, i21, 0.0f, 0.0f, 1.0f);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        if (this.f675w <= 0) {
            this.f675w = System.currentTimeMillis();
        }
        if (this.f657a) {
            this.f667n.a();
            MediaEffectCamera mediaEffectCamera = this.d;
            if (mediaEffectCamera != null) {
                mediaEffectCamera.c(this.f672s.getTimestamp() / 1000000);
            }
            this.f668o.getClass();
            OpenGlRender.a();
            return true;
        }
        l2 l2Var3 = this.f667n;
        int i22 = rect.left;
        int iWidth = rect.width();
        int iHeight = rect.height();
        l2Var3.getClass();
        MIGL.checkGlError("DrawCameraPreview");
        l2Var3.a();
        GLES20.glViewport(i22, i12, iWidth, iHeight);
        GLES20.glUseProgram(l2Var3.f751g);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, l2Var3.f763s);
        MIGL.checkGlErrorAndExit();
        GLES20.glUniform1i(GLES20.glGetUniformLocation(l2Var3.f751g, "tex_rgb"), 0);
        MIGL.checkGlErrorAndExit();
        float[] fArr2 = l2Var3.f755k;
        Matrix.setIdentityM(fArr2, 0);
        GLES20.glUniformMatrix4fv(l2Var3.f759o, 1, false, fArr2, 0);
        MIGL.checkGlErrorAndExit();
        int iGlGetAttribLocation5 = GLES20.glGetAttribLocation(l2Var3.f751g, "vertexIn");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation5);
        MIGL.checkGlErrorAndExit();
        GLES20.glVertexAttribPointer(iGlGetAttribLocation5, 2, 5126, false, 0, (Buffer) l2Var3.f752h);
        MIGL.checkGlErrorAndExit();
        int iGlGetAttribLocation6 = GLES20.glGetAttribLocation(l2Var3.f751g, str);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation6);
        MIGL.checkGlErrorAndExit();
        GLES20.glVertexAttribPointer(iGlGetAttribLocation6, 2, 5126, false, 0, (Buffer) l2Var3.f753i);
        MIGL.checkGlErrorAndExit();
        GLES20.glDrawArrays(5, 0, 4);
        MIGL.checkGlErrorAndExit();
        GLES20.glFlush();
        MIGL.checkGlErrorAndExit();
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation5);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation6);
        MIGL.checkGlErrorAndExit();
        return true;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this) {
            try {
                if (this.f672s == surfaceTexture) {
                    C3090f c3090f = this.f670q;
                    if (!this.f673t) {
                        this.f673t = true;
                    }
                    if (c3090f != null) {
                        c3090f.f27126j.e();
                        c3090f.requestRender();
                        c3090f.f27126j.f();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Y3.b
    public final void onOrientationChanged(int i10, int i11, int i12) {
        if (this.f662i == i11 || this.d == null || this.f657a) {
            return;
        }
        this.f662i = i11;
    }

    @Override // P5.AbstractC0984a.j
    @JacocoForceIgnore
    public final boolean onPreviewFrame(Image image, AbstractC0984a abstractC0984a, int i10) {
        return true;
    }

    @Override // Y3.f
    public final void q() {
        if (this.f659f != null) {
            EffectMediaPlayer.d();
        }
    }

    @Override // Y3.b
    public final void q7() {
        Xb.t.j(X.g.f9969c, X.g.f9971g, X.g.e);
    }

    @Override // Y3.f
    @JacocoForceIgnore
    public final void r(String str) {
        if (this.f659f != null) {
            Log.d("LiveSubVVImpl", "release mediaPlayer", new Object[0]);
            this.f659f.getClass();
            EffectMediaPlayer.j();
            this.f659f.getClass();
            EffectMediaPlayer.b();
            this.f659f = null;
        }
        m(this.f664k, this.f663j);
        MediaComposeFile mediaComposeFile = new MediaComposeFile(this.e);
        this.f660g = mediaComposeFile;
        mediaComposeFile.c();
        MediaComposeFile mediaComposeFile2 = this.f660g;
        a aVar = new a();
        mediaComposeFile2.getClass();
        MediaComposeFile.f(aVar);
        try {
            C3177a.f27613a.getClass();
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = Global.getApplication().getContentResolver().openFileDescriptor(Uri.fromFile(new File(str)), "rw");
            this.f661h = parcelFileDescriptorOpenFileDescriptor;
            if (parcelFileDescriptorOpenFileDescriptor == null || parcelFileDescriptorOpenFileDescriptor.getFileDescriptor() == null) {
                Log.d("LiveSubVVImpl", "ComposeCameraRecord fd null", new Object[0]);
                this.f671r.updateState(9);
                return;
            }
            MediaComposeFile mediaComposeFile3 = this.f660g;
            FileDescriptor fileDescriptor = this.f661h.getFileDescriptor();
            mediaComposeFile3.getClass();
            MediaComposeFile.e(fileDescriptor);
            this.f660g.getClass();
            MediaComposeFile.a();
        } catch (IOException e) {
            Log.w("LiveSubVVImpl", e);
            Log.d("LiveSubVVImpl", "ComposeCameraRecord fd error", new Object[0]);
            this.f671r.updateState(9);
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(Y3.a.class, this);
    }

    @Override // A.S2
    public final void releaseRender() {
    }

    @Override // Y3.f
    public final void u(C3134a c3134a) {
        Log.d("LiveSubVVImpl", "combineVideoAudio: E", new Object[0]);
        if (this.f659f != null) {
            Log.d("LiveSubVVImpl", "release mediaPlayer", new Object[0]);
            this.f659f.getClass();
            EffectMediaPlayer.j();
            this.f659f.getClass();
            EffectMediaPlayer.b();
            this.f659f = null;
        }
        m(this.f664k, this.f663j);
        MediaComposeFile mediaComposeFile = new MediaComposeFile(this.e);
        this.f660g = mediaComposeFile;
        mediaComposeFile.c();
        MediaComposeFile mediaComposeFile2 = this.f660g;
        b bVar = new b();
        mediaComposeFile2.getClass();
        MediaComposeFile.f(bVar);
        ParcelFileDescriptor parcelFileDescriptorE = c3134a.e();
        this.f661h = parcelFileDescriptorE;
        if (parcelFileDescriptorE != null) {
            FileDescriptor fileDescriptor = parcelFileDescriptorE.getFileDescriptor();
            Log.d("LiveSubVVImpl", "combineVideoAudio: fd valid = " + fileDescriptor.valid(), new Object[0]);
            this.f660g.getClass();
            MediaComposeFile.e(fileDescriptor);
            this.f660g.getClass();
            MediaComposeFile.a();
        }
        Log.d("LiveSubVVImpl", "combineVideoAudio: X", new Object[0]);
    }

    @Override // Y3.c
    public final void u2() {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_vlog";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(this.f664k.f18951a, "attr_vv_template_name_finish");
        iVar.d();
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(Y3.a.class, this);
        if (this.f657a) {
            this.f657a = false;
            this.d.f();
            C1540c.a();
        }
        if (this.d != null) {
            Log.d("LiveSubVVImpl", "release mediaCamera", new Object[0]);
            this.d.b();
            this.d = null;
        }
        if (this.f659f != null) {
            Log.d("LiveSubVVImpl", "release mediaPlayer", new Object[0]);
            this.f659f.getClass();
            EffectMediaPlayer.j();
            this.f659f.getClass();
            EffectMediaPlayer.b();
            this.f659f = null;
        }
        if (this.f660g != null) {
            Log.d("LiveSubVVImpl", "release composeFile", new Object[0]);
            this.f660g.getClass();
            MediaComposeFile.b();
            this.f660g.getClass();
            MediaComposeFile.d();
            this.f660g = null;
        }
        if (this.e != null) {
            Log.d("LiveSubVVImpl", "release mediaEffectGraph", new Object[0]);
            this.e.d();
            this.e = null;
        }
        this.f669p.removeCallbacksAndMessages(null);
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        SystemUtil.UnInit();
        this.f670q.t(new RunnableC0567h0(this, 1));
    }

    @Override // Y3.d
    public final void x() {
        if (this.f663j.d.size() == 0) {
            return;
        }
        boolean z4 = true;
        int size = this.f663j.d.size() - 1;
        com.xiaomi.microfilm.vlog.vv.v vVar = this.f663j;
        int size2 = vVar.d.size() - 1;
        String strA = vVar.a(size2);
        Iterator it = vVar.e.iterator();
        while (true) {
            if (!it.hasNext()) {
                z4 = false;
                break;
            } else if (strA.equals((String) it.next())) {
                break;
            }
        }
        vVar.d.remove(size2);
        if (z4) {
            File file = new File(strA);
            file.renameTo(new File(vVar.f19025f, "d_" + file.getName()));
        } else {
            C2712j.I(new File(strA));
        }
        File file2 = new File(vVar.f19028i);
        if (file2.exists()) {
            C2712j.I(file2);
        }
        try {
            file2.createNewFile();
        } catch (IOException e) {
            Log.w("VVWorkspaceItem", e);
        }
        this.f665l = this.f663j.d.size();
        if (this.f666m == null) {
            this.f666m = Y3.g.a();
        }
        this.f666m.K1(size, -this.f664k.f(size));
    }
}
