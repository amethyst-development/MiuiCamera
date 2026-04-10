package Ge;

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.xiaomi.gl.MIGLUtil;
import com.xiaomi.renderengine.log.LogRE;

/* JADX INFO: loaded from: classes6.dex */
@WorkerThread
public final class d extends e {
    public d(@NonNull c cVar) {
        super(cVar);
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(cVar.f3130a, cVar.f3131c, new int[]{12375, 1, 12374, 1, 12344}, 0);
        MIGLUtil.checkEglSurface(eGLSurfaceEglCreatePbufferSurface);
        LogRE.d("EglOffscreenSurface", "createOffscreenSurface " + this.f3132a.f3130a.getNativeHandle());
        this.b = eGLSurfaceEglCreatePbufferSurface;
        this.f3133c = 1;
        this.d = 1;
    }
}
