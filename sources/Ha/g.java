package Ha;

import A.C0644w3;
import Ha.d;
import Ha.f.a;
import Ha.i;
import android.graphics.SurfaceTexture;
import android.media.MediaCrypto;
import android.media.MediaMuxer;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.work.Data;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends i {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3381a;
        public final FileDescriptor b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3382c;
        public final int d;
        public final int e;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Handler f3387j;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f3383f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f3384g = 100;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f3385h = 1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f3386i = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f3388k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f3389l = -1;

        public a(String str, FileDescriptor fileDescriptor, @IntRange(from = 1) int i10, @IntRange(from = 1) int i11, int i12) {
            this.f3381a = str;
            this.b = fileDescriptor;
            this.f3382c = i10;
            this.d = i11;
            this.e = i12;
        }

        @NonNull
        public final g a() throws IOException {
            int i10 = this.f3386i;
            int i11 = this.f3384g;
            Handler handler = this.f3387j;
            int i12 = this.f3388k;
            int i13 = this.f3389l;
            int i14 = this.f3385h;
            boolean z4 = this.f3383f;
            g gVar = new g(i10, this.e, i14, handler);
            gVar.f3396c = 1;
            gVar.f3404m = i12;
            gVar.f3405n = i13;
            String str = this.f3381a;
            gVar.f3398g = str != null ? new MediaMuxer(str, 3) : new MediaMuxer(this.b, 3);
            f fVar = new f(this.f3382c, this.d, z4, i11, gVar.f3395a, gVar.f3404m, gVar.f3405n, gVar.b, new i.c(gVar));
            fVar.f3348f.setCallback(fVar.new a(), fVar.f3354i);
            int i15 = fVar.f3355j;
            boolean z7 = i15 == 1 || i15 == 2;
            fVar.f3348f.configure(fVar.f3350g, (Surface) null, (MediaCrypto) null, 1);
            int i16 = fVar.f3357l;
            int i17 = fVar.f3356k;
            if (z7) {
                Surface surfaceCreateInputSurface = fVar.f3348f.createInputSurface();
                fVar.f3345c0 = surfaceCreateInputSurface;
                boolean z10 = fVar.f3339Y;
                fVar.f3340Z = new d.e(fVar, z10);
                if (z10) {
                    c cVar = new c();
                    cVar.f3335a = EGL14.EGL_NO_DISPLAY;
                    cVar.b = EGL14.EGL_NO_CONTEXT;
                    cVar.f3336c = EGL14.EGL_NO_SURFACE;
                    EGLConfig[] eGLConfigArr = new EGLConfig[1];
                    surfaceCreateInputSurface.getClass();
                    cVar.d = surfaceCreateInputSurface;
                    EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
                    cVar.f3335a = eGLDisplayEglGetDisplay;
                    if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
                        throw new RuntimeException("unable to get EGL14 display");
                    }
                    int[] iArr = new int[2];
                    if (!EGL14.eglInitialize(cVar.f3335a, iArr, 0, iArr, 1)) {
                        cVar.f3335a = null;
                        throw new RuntimeException("unable to initialize EGL14");
                    }
                    if (!EGL14.eglChooseConfig(cVar.f3335a, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 0, 12352, 4, 12610, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                        throw new RuntimeException("unable to find RGB888+recordable ES2 EGL config");
                    }
                    cVar.b = EGL14.eglCreateContext(cVar.f3335a, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
                    c.a("eglCreateContext");
                    if (cVar.b == null) {
                        throw new RuntimeException("null context");
                    }
                    cVar.f3336c = EGL14.eglCreateWindowSurface(cVar.f3335a, eGLConfigArr[0], cVar.d, new int[]{12344}, 0);
                    c.a("eglCreateWindowSurface");
                    EGLSurface eGLSurface = cVar.f3336c;
                    if (eGLSurface == null) {
                        throw new RuntimeException("surface was null");
                    }
                    EGL14.eglQuerySurface(cVar.f3335a, eGLSurface, 12375, new int[1], 0);
                    EGL14.eglQuerySurface(cVar.f3335a, cVar.f3336c, 12374, new int[1], 0);
                    fVar.f3346d0 = cVar;
                    EGLDisplay eGLDisplay = cVar.f3335a;
                    EGLSurface eGLSurface2 = cVar.f3336c;
                    if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, cVar.b)) {
                        throw new RuntimeException("eglMakeCurrent failed");
                    }
                    int i18 = i15 == 2 ? 0 : 1;
                    h hVar = new h();
                    if (i18 == 0) {
                        hVar.f3394f = 3553;
                        hVar.f3392a = h.c("#version 310 es\nprecision mediump float;\nin vec2 vTextureCoord;\nout vec4 outColor;\nuniform sampler2D sTexture;\nvoid main() {\n    outColor = texture(sTexture, vTextureCoord);\n}\n");
                    } else {
                        if (i18 != 1) {
                            throw new RuntimeException(C0644w3.i("Unhandled type ", i18));
                        }
                        hVar.f3394f = 36197;
                        hVar.f3392a = h.c("#version 310 es\n#extension GL_OES_EGL_image_external_essl3 : enable \nprecision mediump float;\nin vec2 vTextureCoord;\nout vec4 outColor;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    outColor = texture(sTexture, vTextureCoord);\n}\n");
                    }
                    int i19 = hVar.f3392a;
                    if (i19 == 0) {
                        throw new RuntimeException("Unable to create program");
                    }
                    int iGlGetAttribLocation = GLES20.glGetAttribLocation(i19, "aPosition");
                    hVar.d = iGlGetAttribLocation;
                    h.b(iGlGetAttribLocation, "aPosition");
                    int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(hVar.f3392a, "aTextureCoord");
                    hVar.e = iGlGetAttribLocation2;
                    h.b(iGlGetAttribLocation2, "aTextureCoord");
                    int iGlGetUniformLocation = GLES20.glGetUniformLocation(hVar.f3392a, "uMVPMatrix");
                    hVar.b = iGlGetUniformLocation;
                    h.b(iGlGetUniformLocation, "uMVPMatrix");
                    int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(hVar.f3392a, "uTexMatrix");
                    hVar.f3393c = iGlGetUniformLocation2;
                    h.b(iGlGetUniformLocation2, "uTexMatrix");
                    b bVar = new b(hVar, i17, i16);
                    fVar.f3347e0 = bVar;
                    h hVar2 = bVar.e;
                    hVar2.getClass();
                    int[] iArr2 = new int[1];
                    GLES20.glGenTextures(1, iArr2, 0);
                    h.a("glGenTextures");
                    int i20 = iArr2[0];
                    int i21 = hVar2.f3394f;
                    GLES20.glBindTexture(i21, i20);
                    h.a("glBindTexture " + i20);
                    GLES20.glTexParameterf(i21, 10241, 9728.0f);
                    GLES20.glTexParameterf(i21, Data.MAX_DATA_BYTES, i21 != 3553 ? 9729.0f : 9728.0f);
                    GLES20.glTexParameteri(i21, 10242, 33071);
                    GLES20.glTexParameteri(i21, 10243, 33071);
                    h.a("glTexParameter");
                    fVar.f3349f0 = i20;
                    if (i15 == 1) {
                        SurfaceTexture surfaceTexture = new SurfaceTexture(fVar.f3349f0, true);
                        fVar.f3342a0 = surfaceTexture;
                        surfaceTexture.setOnFrameAvailableListener(fVar);
                        fVar.f3342a0.setDefaultBufferSize(i17, i16);
                        fVar.f3343b0 = new Surface(fVar.f3342a0);
                    }
                    EGLDisplay eGLDisplay2 = fVar.f3346d0.f3335a;
                    EGLSurface eGLSurface3 = EGL14.EGL_NO_SURFACE;
                    if (!EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface3, eGLSurface3, EGL14.EGL_NO_CONTEXT)) {
                        throw new RuntimeException("eglMakeCurrent failed");
                    }
                } else {
                    fVar.f3343b0 = surfaceCreateInputSurface;
                }
            } else {
                for (int i22 = 0; i22 < 2; i22++) {
                    fVar.f3369y.add(ByteBuffer.allocateDirect(((i17 * i16) * 3) / 2));
                }
            }
            gVar.f3399h = fVar;
            return gVar;
        }

        @NonNull
        public final void b(@IntRange(from = 0, to = 100) int i10) {
            if (i10 < 0 || i10 > 100) {
                throw new IllegalArgumentException(C0644w3.i("Invalid quality: ", i10));
            }
            this.f3384g = i10;
        }

        @NonNull
        public final void c(@IntRange(from = 0) int i10) {
            if (i10 != 0 && i10 != 90 && i10 != 180 && i10 != 270) {
                throw new IllegalArgumentException(C0644w3.i("Invalid rotation angle: ", i10));
            }
            this.f3386i = i10;
        }
    }
}
