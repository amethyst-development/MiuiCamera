package Ge;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import com.xiaomi.renderengine.log.LogRE;

/* JADX INFO: loaded from: classes6.dex */
@WorkerThread
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f3132a;
    public EGLSurface b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3133c = -1;
    public int d = -1;

    public e(@NonNull c cVar) {
        this.f3132a = cVar;
    }

    public final int a() {
        EGLSurface eGLSurface;
        int i10 = this.d;
        return (i10 != -1 || this.f3132a == null || (eGLSurface = this.b) == null) ? i10 : c(eGLSurface, 12374);
    }

    public final int b() {
        EGLSurface eGLSurface;
        int i10 = this.f3133c;
        return (i10 != -1 || this.f3132a == null || (eGLSurface = this.b) == null) ? i10 : c(eGLSurface, 12375);
    }

    public final int c(@NonNull EGLSurface eGLSurface, int i10) {
        int[] iArr = new int[1];
        try {
            EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
            EGLDisplay eGLDisplay2 = this.f3132a.f3130a;
            if (eGLDisplay == eGLDisplay2) {
                return -1;
            }
            EGL14.eglQuerySurface(eGLDisplay2, eGLSurface, i10, iArr, 0);
            return iArr[0];
        } catch (NullPointerException e) {
            LogRE.w("EglSurfaceBase", "querySurface failed！", e);
            return -1;
        }
    }

    public boolean d() {
        EGLSurface eGLSurface;
        c cVar = this.f3132a;
        if (cVar == null || (eGLSurface = this.b) == null) {
            return false;
        }
        LogRE.d("EglCore", "destroy Surface " + cVar.f3130a.getNativeHandle());
        if (MIGLUtil.checkGLEnvironment(cVar.f3130a, eGLSurface, eGLSurface, cVar.b)) {
            MIGL.eglMakeNoCurrent(cVar.f3130a);
            EGLDisplay eGLDisplay = cVar.f3130a;
            EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
            MIGL.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, cVar.b);
        }
        boolean zEglDestroySurface = EGL14.eglDestroySurface(cVar.f3130a, eGLSurface);
        this.f3132a = null;
        this.b = null;
        this.f3133c = -1;
        this.d = -1;
        return zEglDestroySurface;
    }

    @NonNull
    public final String toString() {
        return "EglSurfaceInfo: eglCore =" + this.f3132a + "; eglSurface = " + this.b + "; width = " + this.f3133c + "; height =" + this.d;
    }
}
