package Ge;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.android.camera.log.DumpTrace;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import com.xiaomi.renderengine.log.LogRE;

/* JADX INFO: loaded from: classes6.dex */
@WorkerThread
public final class f extends e {
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f3134f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public f(@NonNull c cVar, Surface surface, @Nullable int[] iArr) {
        super(cVar);
        this.e = false;
        this.f3134f = new Object();
        f(surface, iArr);
    }

    @Override // Ge.e
    public final boolean d() {
        LogRE.d("EglWindowSurface", "EglWindowSurface release start");
        synchronized (this.f3134f) {
            try {
                if (!this.e) {
                    LogRE.d("EglWindowSurface", "EglWindowSurface release end");
                    return false;
                }
                this.e = false;
                return super.d();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final EGLSurface e(@NonNull Object obj, @Nullable int[] iArr) {
        if (iArr == null) {
            iArr = new int[]{12344};
        }
        if (obj instanceof Surface) {
            Surface surface = (Surface) obj;
            if (!surface.isValid()) {
                LogRE.d("EglWindowSurface", "createWindowSurfaceInner surface isValid" + surface.isValid());
            }
        }
        c cVar = this.f3132a;
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(cVar.f3130a, cVar.f3131c, obj, iArr, 0);
        MIGLUtil.checkEglSurface(eGLSurfaceEglCreateWindowSurface);
        LogRE.d("EglWindowSurface", "createWindowSurfaceInner " + this.f3132a.f3130a.getNativeHandle());
        return eGLSurfaceEglCreateWindowSurface;
    }

    public final void f(Object obj, @Nullable int[] iArr) {
        LogRE.d("EglWindowSurface", "EglWindowSurface init start");
        synchronized (this.f3134f) {
            try {
                if (obj instanceof Surface) {
                    this.b = e((Surface) obj, iArr);
                } else {
                    this.b = e((SurfaceTexture) obj, iArr);
                }
                this.e = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        LogRE.d("EglWindowSurface", "EglWindowSurface init end");
    }

    public final boolean g() {
        boolean zEglMakeCurrent;
        synchronized (this.f3134f) {
            try {
                if (!this.e) {
                    return false;
                }
                EGLSurface eGLSurface = this.b;
                if (MIGLUtil.isCurrent(this.f3132a.b, eGLSurface, eGLSurface)) {
                    zEglMakeCurrent = true;
                } else {
                    EGLSurface eGLSurface2 = this.b;
                    c cVar = this.f3132a;
                    zEglMakeCurrent = MIGL.eglMakeCurrent(cVar.f3130a, eGLSurface2, eGLSurface2, cVar.b);
                }
                return zEglMakeCurrent;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean h() {
        synchronized (this.f3134f) {
            try {
                if (!this.e) {
                    return false;
                }
                EGLSurface eGLSurface = this.b;
                LogRE.c("EglSurfaceBase", "swapBuffers from" + DumpTrace.getCallers(3));
                return EGL14.eglSwapBuffers(this.f3132a.f3130a, eGLSurface);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public f(@NonNull c cVar, SurfaceTexture surfaceTexture, @Nullable int[] iArr) {
        super(cVar);
        this.e = false;
        this.f3134f = new Object();
        f(surfaceTexture, iArr);
    }
}
