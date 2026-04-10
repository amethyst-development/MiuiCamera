package Ge;

import A.X;
import Bg.l;
import Me.C0938e;
import V3.c1;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLES31;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.work.Data;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.gl.core.MIEGL;
import com.xiaomi.renderengine.log.LogRE;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends HandlerThread implements SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HandlerC0043b f3109a;
    public SurfaceTexture b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f3110c;
    public a d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f3113h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f3114i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3115j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3116k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d f3117l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f3118m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Context f3119n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int[] f3120o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int[] f3121p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public FloatBuffer f3122q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public FloatBuffer f3123r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3124s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3125t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3126u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f3127w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f3128x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final float[] f3108y = new float[16];

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final float[] f3104V = new float[16];

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final float[] f3105W = new float[16];

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final float[] f3106Y = new float[16];

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final float[] f3107Z = new float[16];

    public interface a {
    }

    /* JADX INFO: renamed from: Ge.b$b, reason: collision with other inner class name */
    public static class HandlerC0043b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<b> f3129a;

        public HandlerC0043b(b bVar) {
            this.f3129a = new WeakReference<>(bVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            b bVar = this.f3129a.get();
            if (bVar != null && message.what == 32) {
                LogRE.d("ComputeRenderThread", "MSG_QUIT_REQUESTED");
                LogRE.d("ComputeRenderThread", "do ReleaseHistogram");
                a aVar = bVar.d;
                if (aVar != null) {
                    c cVar = bVar.f3118m;
                    com.android.camera.module.video.h hVar = ((C0938e.a) aVar).f5425a;
                    if (hVar != null) {
                        synchronized (hVar) {
                            try {
                                f fVar = hVar.b;
                                if (fVar != null && cVar != null) {
                                    fVar.d();
                                    hVar.b = null;
                                    EGLDisplay eGLDisplay = cVar.f3130a;
                                    EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                                    MIGL.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, cVar.b);
                                }
                            } finally {
                            }
                        }
                    }
                    bVar.d = null;
                }
                int i10 = bVar.e;
                if (i10 != 0) {
                    MIGL.glDeleteProgram(i10, "ComputeRenderThread");
                    bVar.e = 0;
                    int[] iArr = bVar.f3113h;
                    GLES20.glDeleteBuffers(iArr.length, iArr, 0);
                }
                if (GLES20.glIsTexture(bVar.f3110c[0])) {
                    LogRE.d("ComputeRenderThread", "glDeleteTexture: " + bVar.f3110c[0]);
                    MIGL.glDeleteTextures(bVar.f3110c, "ComputeRenderThread");
                    MIGLUtil.resetArray(bVar.f3110c);
                } else {
                    LogRE.d("ComputeRenderThread", "glDeleteTexture: invalid tex: " + bVar.f3110c[0]);
                }
                int[] iArr2 = bVar.f3120o;
                if (iArr2 != null) {
                    MIGL.glDeleteTextures(iArr2, "ComputeRenderThread");
                    MIGLUtil.resetArray(bVar.f3120o);
                }
                int[] iArr3 = bVar.f3121p;
                if (iArr3 != null) {
                    MIGL.glDeleteFramebuffers(iArr3, "ComputeRenderThread");
                    MIGLUtil.resetArray(bVar.f3121p);
                }
                MIGL.glDeleteProgram(bVar.f3124s, "ComputeRenderThread");
                bVar.f3124s = 0;
                MIGL.glDeleteProgram(bVar.f3125t, "ComputeRenderThread");
                bVar.f3125t = 0;
                SurfaceTexture surfaceTexture = bVar.b;
                if (surfaceTexture != null) {
                    surfaceTexture.detachFromGLContext();
                    bVar.b.release();
                    bVar.b = null;
                }
                if (bVar.f3117l != null) {
                    LogRE.d("ComputeRenderThread", "do ReleaseHistogram mEglOffscreenSurface");
                    bVar.f3117l.d();
                    EGL14.eglDestroySurface(bVar.f3118m.f3130a, bVar.f3117l.b);
                    bVar.f3117l = null;
                }
                if (bVar.f3118m != null) {
                    LogRE.d("ComputeRenderThread", "do ReleaseHistogram mEglCore");
                    bVar.f3118m.a();
                    bVar.f3118m = null;
                }
                if (bVar.f3109a != null) {
                    bVar.f3109a = null;
                }
                bVar.f3126u = false;
                Looper.myLooper().quit();
            }
        }
    }

    public b(Context context) {
        super("ComputeRenderer");
        this.f3110c = new int[1];
        this.e = 0;
        this.f3113h = new int[1];
        this.f3114i = new int[256];
        this.f3128x = 1;
        this.f3119n = context;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:6|(2:87|7)|(21:8|(1:10)(1:91)|17|18|(1:20)|21|85|22|(12:23|(1:25)(1:92)|32|33|(1:35)|36|83|37|(4:38|(1:40)(1:93)|46|(1:48)(2:49|50))|43|46|(0)(0))|28|89|29|33|(0)|36|83|37|(5:38|(0)(0)|46|(0)(0)|40)|43|46|(0)(0))|13|81|14|18|(0)|21|85|22|(13:23|(0)(0)|32|33|(0)|36|83|37|(5:38|(0)(0)|46|(0)(0)|40)|43|46|(0)(0)|25)|28|89|29|33|(0)|36|83|37|(5:38|(0)(0)|46|(0)(0)|40)|43|46|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(25:6|87|7|(21:8|(1:10)(1:91)|17|18|(1:20)|21|85|22|(12:23|(1:25)(1:92)|32|33|(1:35)|36|83|37|(4:38|(1:40)(1:93)|46|(1:48)(2:49|50))|43|46|(0)(0))|28|89|29|33|(0)|36|83|37|(5:38|(0)(0)|46|(0)(0)|40)|43|46|(0)(0))|13|81|14|18|(0)|21|85|22|(13:23|(0)(0)|32|33|(0)|36|83|37|(5:38|(0)(0)|46|(0)(0)|40)|43|46|(0)(0)|25)|28|89|29|33|(0)|36|83|37|(5:38|(0)(0)|46|(0)(0)|40)|43|46|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0149, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x01b1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x01b2, code lost:
    
        r5 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x01bc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0236, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0240, code lost:
    
        com.android.camera.log.Log.d("ComputeRenderThread", A.X.h(r0, new java.lang.StringBuilder("EdgeDetector Source Error: ")), new java.lang.Object[0]);
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01aa A[Catch: IOException -> 0x01b1, LOOP:1: B:23:0x01a4->B:25:0x01aa, LOOP_END, TryCatch #2 {IOException -> 0x01b1, blocks: (B:22:0x0191, B:23:0x01a4, B:25:0x01aa, B:28:0x01b4), top: B:85:0x0191 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x022f A[Catch: IOException -> 0x0236, LOOP:2: B:38:0x0229->B:40:0x022f, LOOP_END, TryCatch #1 {IOException -> 0x0236, blocks: (B:37:0x0214, B:38:0x0229, B:40:0x022f, B:43:0x0238), top: B:83:0x0214 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b4 A[EDGE_INSN: B:92:0x01b4->B:28:0x01b4 BREAK  A[LOOP:1: B:23:0x01a4->B:25:0x01aa], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0238 A[EDGE_INSN: B:93:0x0238->B:43:0x0238 BREAK  A[LOOP:2: B:38:0x0229->B:40:0x022f], SYNTHETIC] */
    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        String string;
        int[] iArr;
        int[] iArr2;
        BufferedReader bufferedReader;
        StringBuilder sb2;
        String line;
        BufferedReader bufferedReader2;
        StringBuilder sb3;
        String line2;
        BufferedReader bufferedReader3;
        StringBuilder sb4;
        if (!this.f3126u && this.f3128x == 1) {
            FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f3123r = floatBufferAsFloatBuffer;
            floatBufferAsFloatBuffer.put(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f});
            this.f3123r.position(0);
            FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f3122q = floatBufferAsFloatBuffer2;
            floatBufferAsFloatBuffer2.put(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f});
            this.f3122q.position(0);
            int[] iArrGlGenTextures = MIGL.glGenTextures(2, "ComputeRenderThread");
            this.f3120o = iArrGlGenTextures;
            GLES20.glBindTexture(3553, iArrGlGenTextures[0]);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLES20.glTexParameteri(3553, 10241, 9728);
            GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9728);
            GLES30.glTexStorage2D(3553, 1, 32856, this.f3115j, this.f3116k);
            GLES20.glTexSubImage2D(3553, 0, 0, 0, this.f3115j, this.f3116k, 6408, 5121, null);
            GLES20.glBindTexture(3553, this.f3120o[1]);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLES20.glTexParameteri(3553, 10241, 9728);
            GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9728);
            GLES30.glTexStorage2D(3553, 1, 32856, this.f3115j, 256);
            GLES20.glTexSubImage2D(3553, 0, 0, 0, this.f3115j, 256, 6408, 5121, null);
            int[] iArr3 = new int[2];
            this.f3121p = iArr3;
            GLES20.glGenFramebuffers(2, iArr3, 0);
            int[] iArr4 = new int[2];
            GLES20.glGenRenderbuffers(2, iArr4, 0);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, this.f3120o[0]);
            GLES20.glBindRenderbuffer(36161, iArr4[0]);
            GLES20.glRenderbufferStorage(36161, 33189, this.f3115j, this.f3116k);
            MIGL.glBindFramebuffer(this.f3121p[0]);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.f3120o[0], 0);
            GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, iArr4[0]);
            MIGL.glBindFramebuffer(0);
            String string2 = "";
            int iGlCreateShader = GLES20.glCreateShader(35633);
            Context context = this.f3119n;
            AssetManager assets = context.getAssets();
            try {
                bufferedReader3 = new BufferedReader(new InputStreamReader(assets.open("vertexShader.vert")));
                sb4 = new StringBuilder();
            } catch (IOException e) {
                e = e;
                string = "";
            }
            while (true) {
                String line3 = bufferedReader3.readLine();
                if (line3 == null) {
                    break;
                }
                sb4.append(line3);
                sb4.append("\n");
                Log.d("ComputeRenderThread", X.h(e, new StringBuilder("Error: ")), new Object[0]);
                GLES20.glShaderSource(iGlCreateShader, string);
                GLES20.glCompileShader(iGlCreateShader);
                iArr = new int[1];
                GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
                if (iArr[0] == 0) {
                    Log.e("ComputeRenderThread", "Could not compile vertexShader", new Object[0]);
                    Log.v("ComputeRenderThread", "Could not compile vertexShader:" + GLES20.glGetShaderInfoLog(iGlCreateShader));
                    GLES20.glDeleteShader(iGlCreateShader);
                    iGlCreateShader = 0;
                }
                int iGlCreateShader2 = GLES20.glCreateShader(35632);
                bufferedReader2 = new BufferedReader(new InputStreamReader(assets.open("fragmentShader.frag")));
                sb3 = new StringBuilder();
                while (true) {
                    line2 = bufferedReader2.readLine();
                    if (line2 != null) {
                        break;
                    }
                    sb3.append(line2);
                    sb3.append("\n");
                    Log.d("ComputeRenderThread", X.h(e, new StringBuilder("Error: ")), new Object[0]);
                    GLES20.glShaderSource(iGlCreateShader2, string);
                    GLES20.glCompileShader(iGlCreateShader2);
                    GLES20.glGetShaderiv(iGlCreateShader2, 35713, iArr, 0);
                    if (iArr[0] == 0) {
                        Log.e("ComputeRenderThread", "Could not compile fshader", new Object[0]);
                        Log.v("ComputeRenderThread", "Could not compile fshader:" + GLES20.glGetShaderInfoLog(iGlCreateShader2));
                        GLES20.glDeleteShader(iGlCreateShader2);
                        iGlCreateShader2 = 0;
                    }
                    int iGlCreateProgram = MIGL.glCreateProgram("ComputeRenderThread");
                    GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader);
                    GLES20.glAttachShader(iGlCreateProgram, iGlCreateShader2);
                    GLES20.glLinkProgram(iGlCreateProgram);
                    this.f3124s = iGlCreateProgram;
                    int iGlCreateShader3 = GLES20.glCreateShader(37305);
                    iArr2 = new int[1];
                    bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open("waveformCompute.glsl")));
                    sb2 = new StringBuilder();
                    while (true) {
                        line = bufferedReader.readLine();
                        if (line != null) {
                            break;
                        }
                        sb2.append(line);
                        sb2.append("\n");
                        GLES20.glShaderSource(iGlCreateShader3, string2);
                        GLES20.glCompileShader(iGlCreateShader3);
                        GLES20.glGetShaderiv(iGlCreateShader3, 35713, iArr2, 0);
                        if (iArr2[0] != 0) {
                            Log.e("ComputeRenderThread", "Could not compile computeShader", new Object[0]);
                            Log.v("ComputeRenderThread", "Could not compile computeShader:" + GLES20.glGetShaderInfoLog(iGlCreateShader3));
                            GLES20.glDeleteShader(iGlCreateShader3);
                            throw new IllegalStateException("Could not compile computeShader");
                        }
                        int iGlCreateProgram2 = MIGL.glCreateProgram("ComputeRenderThread");
                        GLES20.glAttachShader(iGlCreateProgram2, iGlCreateShader3);
                        GLES20.glLinkProgram(iGlCreateProgram2);
                        this.f3125t = iGlCreateProgram2;
                        float f10 = this.f3116k;
                        this.f3127w = (f10 * 4.0f) / ((f10 / 256.0f) * 6.0f);
                        this.f3126u = true;
                    }
                    string2 = sb2.toString();
                    bufferedReader.close();
                    GLES20.glShaderSource(iGlCreateShader3, string2);
                    GLES20.glCompileShader(iGlCreateShader3);
                    GLES20.glGetShaderiv(iGlCreateShader3, 35713, iArr2, 0);
                    if (iArr2[0] != 0) {
                    }
                }
                String string3 = sb3.toString();
                bufferedReader2.close();
                GLES20.glShaderSource(iGlCreateShader2, string3);
                GLES20.glCompileShader(iGlCreateShader2);
                GLES20.glGetShaderiv(iGlCreateShader2, 35713, iArr, 0);
                if (iArr[0] == 0) {
                }
                int iGlCreateProgram3 = MIGL.glCreateProgram("ComputeRenderThread");
                GLES20.glAttachShader(iGlCreateProgram3, iGlCreateShader);
                GLES20.glAttachShader(iGlCreateProgram3, iGlCreateShader2);
                GLES20.glLinkProgram(iGlCreateProgram3);
                this.f3124s = iGlCreateProgram3;
                int iGlCreateShader32 = GLES20.glCreateShader(37305);
                iArr2 = new int[1];
                bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open("waveformCompute.glsl")));
                sb2 = new StringBuilder();
                while (true) {
                    line = bufferedReader.readLine();
                    if (line != null) {
                    }
                    GLES20.glShaderSource(iGlCreateShader32, string2);
                    GLES20.glCompileShader(iGlCreateShader32);
                    GLES20.glGetShaderiv(iGlCreateShader32, 35713, iArr2, 0);
                    if (iArr2[0] != 0) {
                    }
                    sb2.append(line);
                    sb2.append("\n");
                }
                string2 = sb2.toString();
                bufferedReader.close();
                GLES20.glShaderSource(iGlCreateShader32, string2);
                GLES20.glCompileShader(iGlCreateShader32);
                GLES20.glGetShaderiv(iGlCreateShader32, 35713, iArr2, 0);
                if (iArr2[0] != 0) {
                }
            }
            string = sb4.toString();
            bufferedReader3.close();
            GLES20.glShaderSource(iGlCreateShader, string);
            GLES20.glCompileShader(iGlCreateShader);
            iArr = new int[1];
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            if (iArr[0] == 0) {
            }
            int iGlCreateShader22 = GLES20.glCreateShader(35632);
            bufferedReader2 = new BufferedReader(new InputStreamReader(assets.open("fragmentShader.frag")));
            sb3 = new StringBuilder();
            while (true) {
                line2 = bufferedReader2.readLine();
                if (line2 != null) {
                }
                Log.d("ComputeRenderThread", X.h(e, new StringBuilder("Error: ")), new Object[0]);
                GLES20.glShaderSource(iGlCreateShader22, string3);
                GLES20.glCompileShader(iGlCreateShader22);
                GLES20.glGetShaderiv(iGlCreateShader22, 35713, iArr, 0);
                if (iArr[0] == 0) {
                }
                int iGlCreateProgram32 = MIGL.glCreateProgram("ComputeRenderThread");
                GLES20.glAttachShader(iGlCreateProgram32, iGlCreateShader);
                GLES20.glAttachShader(iGlCreateProgram32, iGlCreateShader22);
                GLES20.glLinkProgram(iGlCreateProgram32);
                this.f3124s = iGlCreateProgram32;
                int iGlCreateShader322 = GLES20.glCreateShader(37305);
                iArr2 = new int[1];
                bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open("waveformCompute.glsl")));
                sb2 = new StringBuilder();
                while (true) {
                    line = bufferedReader.readLine();
                    if (line != null) {
                    }
                    GLES20.glShaderSource(iGlCreateShader322, string2);
                    GLES20.glCompileShader(iGlCreateShader322);
                    GLES20.glGetShaderiv(iGlCreateShader322, 35713, iArr2, 0);
                    if (iArr2[0] != 0) {
                    }
                    sb2.append(line);
                    sb2.append("\n");
                }
                string2 = sb2.toString();
                bufferedReader.close();
                GLES20.glShaderSource(iGlCreateShader322, string2);
                GLES20.glCompileShader(iGlCreateShader322);
                GLES20.glGetShaderiv(iGlCreateShader322, 35713, iArr2, 0);
                if (iArr2[0] != 0) {
                }
                sb3.append(line2);
                sb3.append("\n");
            }
            String string32 = sb3.toString();
            bufferedReader2.close();
            GLES20.glShaderSource(iGlCreateShader22, string32);
            GLES20.glCompileShader(iGlCreateShader22);
            GLES20.glGetShaderiv(iGlCreateShader22, 35713, iArr, 0);
            if (iArr[0] == 0) {
            }
            int iGlCreateProgram322 = MIGL.glCreateProgram("ComputeRenderThread");
            GLES20.glAttachShader(iGlCreateProgram322, iGlCreateShader);
            GLES20.glAttachShader(iGlCreateProgram322, iGlCreateShader22);
            GLES20.glLinkProgram(iGlCreateProgram322);
            this.f3124s = iGlCreateProgram322;
            int iGlCreateShader3222 = GLES20.glCreateShader(37305);
            iArr2 = new int[1];
            bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open("waveformCompute.glsl")));
            sb2 = new StringBuilder();
            while (true) {
                line = bufferedReader.readLine();
                if (line != null) {
                }
                GLES20.glShaderSource(iGlCreateShader3222, string2);
                GLES20.glCompileShader(iGlCreateShader3222);
                GLES20.glGetShaderiv(iGlCreateShader3222, 35713, iArr2, 0);
                if (iArr2[0] != 0) {
                }
                sb2.append(line);
                sb2.append("\n");
            }
            string2 = sb2.toString();
            bufferedReader.close();
            GLES20.glShaderSource(iGlCreateShader3222, string2);
            GLES20.glCompileShader(iGlCreateShader3222);
            GLES20.glGetShaderiv(iGlCreateShader3222, 35713, iArr2, 0);
            if (iArr2[0] != 0) {
            }
        }
        surfaceTexture.updateTexImage();
        int i10 = this.f3128x;
        int[] iArr5 = this.f3110c;
        if (i10 == 0) {
            if (!GLES20.glIsProgram(this.e)) {
                throw new RuntimeException("Invalid shader program. shaderProgram:" + this.e);
            }
            GLES20.glUseProgram(this.e);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(36197, iArr5[0]);
            GLES20.glUniform1i(this.f3111f, 1);
            GLES20.glUniform2i(this.f3112g, this.f3115j, this.f3116k);
            int[] iArr6 = this.f3113h;
            GLES20.glBindBuffer(37074, iArr6[0]);
            GLES30.glBindBufferBase(37074, 3, iArr6[0]);
            GLES31.glDispatchCompute((this.f3115j + 15) / 16, (this.f3116k + 15) / 16, 1);
            GLES31.glMemoryBarrier(-1);
            GLES20.glBindBuffer(37074, iArr6[0]);
            ByteBuffer byteBuffer = (ByteBuffer) GLES30.glMapBufferRange(37074, 0, 1024, 1);
            int[] iArr7 = this.f3114i;
            if (byteBuffer != null) {
                byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
                for (int i11 = 0; i11 < 256; i11++) {
                    iArr7[i11] = byteBuffer.getInt();
                }
            }
            a aVar = this.d;
            if (aVar != null && ((C0938e.a) aVar).f5425a != null) {
                l.u(CameraSchedulers.sMainThreadScheduler, new com.android.camera.module.video.g(iArr7));
            }
            this.f3109a.obtainMessage(16).sendToTarget();
            GLES30.glUnmapBuffer(37074);
            GLES20.glBindBuffer(37074, 0);
            GLES30.glBindBufferBase(37074, 3, 0);
            return;
        }
        float[] fArr = f3107Z;
        surfaceTexture.getTransformMatrix(fArr);
        if (this.f3121p == null) {
            return;
        }
        GLES20.glUseProgram(this.f3124s);
        MIGL.glBindFramebuffer(this.f3121p[0]);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f3124s, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.f3124s, "aTexCoord");
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 8, (Buffer) this.f3123r);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 8, (Buffer) this.f3122q);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glViewport(0, 0, this.f3115j, this.f3116k);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(36197, iArr5[0]);
        float[] fArr2 = f3104V;
        Matrix.setIdentityM(fArr2, 0);
        float[] fArr3 = f3105W;
        Matrix.setIdentityM(fArr3, 0);
        float[] fArr4 = f3106Y;
        Matrix.setIdentityM(fArr4, 0);
        Matrix.setIdentityM(fArr, 0);
        Matrix.translateM(fArr4, 0, 0.0f, 0.0f, 0.0f);
        Matrix.scaleM(fArr4, 0, this.f3115j, this.f3116k, 1.0f);
        Matrix.orthoM(fArr2, 0, 0.0f, this.f3115j, 0.0f, this.f3116k, -1.0f, 1.0f);
        float[] fArr5 = f3108y;
        Matrix.multiplyMM(fArr5, 0, fArr3, 0, fArr4, 0);
        Matrix.multiplyMM(fArr5, 0, fArr2, 0, fArr5, 0);
        GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(this.f3124s, "uMVPMatrix"), 1, false, fArr5, 0);
        GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(this.f3124s, "uSTMatrix"), 1, false, fArr, 0);
        GLES20.glUniform1i(GLES20.glGetUniformLocation(this.f3124s, "sTexture"), 1);
        GLES20.glUniform1i(GLES20.glGetUniformLocation(this.f3124s, "isOffScreen"), 1);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glFlush();
        GLES20.glFinish();
        GLES20.glUseProgram(this.f3125t);
        MIGL.glBindFramebuffer(0);
        GLES31.glBindImageTexture(1, this.f3120o[0], 0, false, 0, 35000, 32856);
        GLES31.glBindImageTexture(2, this.f3120o[1], 0, false, 0, 35001, 32856);
        GLES30.glBindBufferBase(37074, 5, this.f3121p[0]);
        GLES31.glDispatchCompute((this.f3115j + 15) / 16, (this.f3116k + 15) / 16, 1);
        GLES31.glMemoryBarrier(-1);
        GLES20.glUseProgram(0);
        GLES20.glUseProgram(this.f3124s);
        a aVar2 = this.d;
        if (aVar2 != null) {
            final int i12 = this.f3120o[1];
            final c cVar = this.f3118m;
            final int i13 = this.f3124s;
            final float f11 = this.f3127w;
            final com.android.camera.module.video.h hVar = ((C0938e.a) aVar2).f5425a;
            if (hVar != null) {
                int i14 = hVar.f15764c;
                if (i14 == 180 || i14 == 164) {
                    Optional<c1> optionalImpl = c1.impl();
                    final Context context2 = this.f3119n;
                    optionalImpl.ifPresent(new Consumer() { // from class: com.android.camera.module.video.f
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            Ge.c cVar2 = cVar;
                            h hVar2 = hVar;
                            hVar2.getClass();
                            SurfaceTexture mishotTopSurface = ((c1) obj).getMishotTopSurface();
                            if (hVar2.f15763a && mishotTopSurface != null) {
                                Ge.f fVar = hVar2.b;
                                if (fVar != null) {
                                    fVar.d();
                                    hVar2.b = null;
                                }
                                try {
                                    hVar2.b = new Ge.f(cVar2, mishotTopSurface, h.d);
                                    hVar2.f15763a = false;
                                } catch (RuntimeException unused) {
                                    hVar2.b = null;
                                    return;
                                }
                            }
                            Ge.f fVar2 = hVar2.b;
                            if (fVar2 == null) {
                                return;
                            }
                            fVar2.g();
                            int i15 = i13;
                            GLES20.glUseProgram(i15);
                            Context context3 = context2;
                            GLES20.glViewport(0, 0, context3.getResources().getDimensionPixelSize(R.dimen.e05), context3.getResources().getDimensionPixelSize(R.dimen.e04));
                            MIGL.glBindFramebuffer(0);
                            GLES20.glActiveTexture(33986);
                            GLES20.glBindTexture(3553, i12);
                            GLES20.glUniform1i(GLES20.glGetUniformLocation(i15, "inTexture"), 2);
                            GLES20.glUniform1i(GLES20.glGetUniformLocation(i15, "isOffScreen"), 2);
                            GLES20.glUniform1f(GLES20.glGetUniformLocation(i15, "gain"), f11);
                            GLES20.glDrawArrays(5, 0, 4);
                            GLES20.glDisable(3042);
                            GLES20.glFlush();
                            hVar2.b.h();
                        }
                    });
                }
            }
        }
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() throws Throwable {
        LogRE.d("ComputeRenderThread", "prepare() EGLCore");
        this.f3118m = new c(EGL14.EGL_NO_CONTEXT, MIEGL.EGL_CONFIG_R8G8B8A8S0D0);
        if (MIGLUtil.checkExtensions("EGL_KHR_surfaceless_context")) {
            c cVar = this.f3118m;
            EGLDisplay eGLDisplay = cVar.f3130a;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            MIGL.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, cVar.b);
        } else {
            LogRE.d("ComputeRenderThread", "don't support EGL_KHR_SURFACELESS_CONTEXT");
            d dVar = new d(this.f3118m);
            this.f3117l = dVar;
            EGLSurface eGLSurface2 = dVar.b;
            if (!MIGLUtil.isCurrent(dVar.f3132a.b, eGLSurface2, eGLSurface2)) {
                EGLSurface eGLSurface3 = dVar.b;
                c cVar2 = dVar.f3132a;
                MIGL.eglMakeCurrent(cVar2.f3130a, eGLSurface3, eGLSurface3, cVar2.b);
            }
        }
        int i10 = 0;
        if (this.b == null) {
            int[] iArr = this.f3110c;
            i.d(36197, iArr);
            SurfaceTexture surfaceTexture = new SurfaceTexture(iArr[0]);
            this.b = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(this, new Handler(Looper.myLooper()));
        }
        LogRE.d("ComputeRenderThread", "initHistogramShader");
        String shaderByType = ShaderManager.getShaderByType(4);
        int i11 = i.f3142a;
        try {
            int iB = ShaderManager.b(37305, shaderByType);
            try {
                int iGlCreateProgram = MIGL.glCreateProgram("GLUtils");
                GLES20.glAttachShader(iGlCreateProgram, iB);
                GLES20.glLinkProgram(iGlCreateProgram);
                int[] iArr2 = new int[1];
                GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr2, 0);
                if (iArr2[0] == 0) {
                    String strGlGetProgramInfoLog = GLES20.glGetProgramInfoLog(iGlCreateProgram);
                    MIGL.glDeleteProgram(iGlCreateProgram, "GLUtils");
                    throw new RuntimeException("Failed to create shader program: " + strGlGetProgramInfoLog);
                }
                MIGL.glDeleteShader(iB, "GLUtils");
                this.e = iGlCreateProgram;
                if (iGlCreateProgram == 0) {
                    throw new IllegalArgumentException(K2.j.h(b.class, ": mProgram = 0"));
                }
                GLES20.glUseProgram(iGlCreateProgram);
                this.f3111f = GLES20.glGetUniformLocation(this.e, "sTexture");
                this.f3112g = GLES20.glGetUniformLocation(this.e, "texSize");
                int[] iArr3 = new int[3];
                GLES30.glGetIntegeri_v(37310, 0, iArr3, 0);
                GLES30.glGetIntegeri_v(37310, 1, iArr3, 1);
                GLES30.glGetIntegeri_v(37310, 2, iArr3, 2);
                LogRE.d("ComputeRenderThread", "max global (total) work group counts x: " + iArr3[0] + "    y: " + iArr3[1] + "    z: " + iArr3[2]);
                int[] iArr4 = new int[3];
                GLES30.glGetIntegeri_v(37311, 0, iArr4, 0);
                GLES30.glGetIntegeri_v(37311, 1, iArr4, 1);
                GLES30.glGetIntegeri_v(37311, 2, iArr4, 2);
                LogRE.d("ComputeRenderThread", "max local (in one shader) work group sizes x: " + iArr4[0] + "   y: " + iArr4[1] + "z: " + iArr4[2]);
                int[] iArr5 = new int[1];
                GLES20.glGetIntegerv(37099, iArr5, 0);
                StringBuilder sb2 = new StringBuilder("max local work group invocations: ");
                sb2.append(iArr5[0]);
                LogRE.d("ComputeRenderThread", sb2.toString());
                int[] iArr6 = this.f3113h;
                GLES20.glGenBuffers(1, iArr6, 0);
                GLES20.glBindBuffer(37074, iArr6[0]);
                GLES20.glBufferData(37074, 1024, null, 35044);
                GLES20.glBindBuffer(37074, 0);
                this.f3109a = new HandlerC0043b(this);
                GLES20.glClearColor(1.0f, 1.0f, 1.0f, 1.0f);
            } catch (Throwable th2) {
                th = th2;
                i10 = iB;
                MIGL.glDeleteShader(i10, "GLUtils");
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
