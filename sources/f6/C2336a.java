package f6;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.xiaomi.gl.MIGL;
import java.util.ArrayList;
import java.util.Stack;

/* JADX INFO: renamed from: f6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2336a implements InterfaceC2342g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.android.camera.effect.renders.o f21995a;
    public com.android.camera.effect.renders.o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final P0.g f21996c;
    public final C2344i d;
    public final C2344i e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2344i f21997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<Integer> f21998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<SurfaceTexture> f21999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22000i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f22001j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f22002k;

    public C2336a() {
        P0.g gVar = new P0.g();
        gVar.f6489a = new Stack<>();
        float[] fArr = new float[16];
        gVar.b = fArr;
        float[] fArr2 = new float[16];
        gVar.f6490c = fArr2;
        float[] fArr3 = new float[16];
        gVar.d = fArr3;
        gVar.e = new float[16];
        gVar.f6491f = new float[16];
        gVar.f6492g = 1.0f;
        gVar.f6493h = -1.0f;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        Matrix.setIdentityM(gVar.e, 0);
        this.f21996c = gVar;
        this.d = new C2344i();
        this.e = new C2344i();
        this.f21997f = new C2344i();
        this.f21998g = new ArrayList<>();
        this.f21999h = new ArrayList<>();
        this.f22002k = true;
    }

    @Override // f6.InterfaceC2342g
    public void b(Q0.b bVar) {
        this.b.draw(bVar);
    }

    public final void d(int i10) {
        synchronized (this.f21997f) {
            this.f21997f.a(i10);
        }
    }

    public void e() {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClearStencil(0);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        GLES20.glPixelStorei(3317, 1);
        GLES20.glPixelStorei(3333, 1);
    }

    public final void f() {
        synchronized (this.d) {
            try {
                C2344i c2344i = this.d;
                if (c2344i.b > 0) {
                    MIGL.glDeleteTextures(c2344i.b(), "BaseGLCanvas");
                    c2344i.b = 0;
                    if (c2344i.f22024a.length != 8) {
                        c2344i.f22024a = new int[8];
                    }
                }
            } finally {
            }
        }
        synchronized (this.e) {
            try {
                C2344i c2344i2 = this.e;
                if (c2344i2.b > 0) {
                    MIGL.glDeleteBuffers(c2344i2.b(), "BaseGLCanvas");
                    c2344i2.b = 0;
                    if (c2344i2.f22024a.length != 8) {
                        c2344i2.f22024a = new int[8];
                    }
                }
            } finally {
            }
        }
        synchronized (this.f21997f) {
            try {
                C2344i c2344i3 = this.f21997f;
                if (c2344i3.b > 0) {
                    MIGL.glDeleteFramebuffers(c2344i3.b(), "BaseGLCanvas");
                    C2344i c2344i4 = this.f21997f;
                    c2344i4.b = 0;
                    if (c2344i4.f22024a.length != 8) {
                        c2344i4.f22024a = new int[8];
                    }
                }
            } finally {
            }
        }
        synchronized (this.f21999h) {
            try {
                for (SurfaceTexture surfaceTexture : this.f21999h) {
                    surfaceTexture.detachFromGLContext();
                    surfaceTexture.release();
                }
                this.f21999h.clear();
            } finally {
            }
        }
        synchronized (this.f21998g) {
            while (!this.f21998g.isEmpty()) {
                try {
                    MIGL.glDeleteProgram(this.f21998g.remove(0).intValue(), "BaseGLCanvas");
                } finally {
                }
            }
        }
    }

    public void g(int i10, int i11) {
        boolean z4 = i10 >= 0 && i11 >= 0;
        long[] jArr = o.f22040a;
        if (!z4) {
            throw new AssertionError();
        }
        this.f22000i = i10;
        this.f22001j = i11;
        this.b.setViewportSize(i10, i11);
        this.b.setPreviewSize(i10, i11);
        P0.g gVar = this.f21996c;
        gVar.b();
        gVar.f6492g = 1.0f;
        gVar.g(0.0f, i11);
        gVar.f(1.0f, -1.0f);
    }
}
