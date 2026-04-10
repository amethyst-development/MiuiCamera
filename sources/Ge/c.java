package Ge;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import com.xiaomi.gl.core.MIEGL;
import com.xiaomi.renderengine.log.LogRE;

/* JADX INFO: loaded from: classes6.dex */
@WorkerThread
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EGLDisplay f3130a;
    public EGLContext b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EGLConfig f3131c;
    public boolean d = false;

    public c(@Nullable EGLContext eGLContext, @Nullable int[] iArr) {
        LogRE.d("EglCore", "new Instance");
        EGLDisplay eGLDisplayEglGetDisplay = MIEGL.eglGetDisplay(0);
        this.f3130a = eGLDisplayEglGetDisplay;
        MIEGL.eglInitialize(eGLDisplayEglGetDisplay);
        EGLConfig eGLConfigEglChooseConfig = MIEGL.eglChooseConfig(iArr, this.f3130a);
        this.f3131c = eGLConfigEglChooseConfig;
        this.b = MIEGL.eglCreateContext(this.f3130a, eGLConfigEglChooseConfig, eGLContext, MIEGL.EGL_CONTEXT_CONFIG);
        MIGLUtil.dumpGLExtensions(this.f3130a);
    }

    public final void a() {
        LogRE.d("EglCore", "release");
        EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
        EGLDisplay eGLDisplay2 = this.f3130a;
        if (eGLDisplay != eGLDisplay2) {
            MIGL.eglMakeNoCurrent(eGLDisplay2);
            EGL14.eglDestroyContext(this.f3130a, this.b);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f3130a);
        }
        this.f3130a = EGL14.EGL_NO_DISPLAY;
        this.b = EGL14.EGL_NO_CONTEXT;
        this.f3131c = null;
    }

    public final String toString() {
        return "Current EGL: display = " + this.f3130a + "; context = " + this.b;
    }
}
