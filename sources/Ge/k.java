package Ge;

import A.O1;
import A.U3;
import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import com.xiaomi.renderengine.log.LogRE;
import rc.RunnableC3235a;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HandlerThread f3146a;
    public Handler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f3147c;
    public d d;

    public k(@NonNull String str, @Nullable final EGLContext eGLContext, @Nullable final int[] iArr) {
        HandlerThread handlerThread = new HandlerThread(str, -19);
        this.f3146a = handlerThread;
        handlerThread.start();
        this.b = new Handler(this.f3146a.getLooper());
        LogRE.d("GlHandlerThread", "new Instance with thread id:" + this.f3146a.getThreadId() + " name:" + this.f3146a.getName());
        this.b.post(new Runnable() { // from class: Ge.j
            @Override // java.lang.Runnable
            public final void run() {
                k kVar = this.f3144a;
                kVar.getClass();
                LogRE.d("GlHandlerThread", "new egl Instance");
                c cVar = new c(eGLContext, iArr);
                kVar.f3147c = cVar;
                d dVar = new d(cVar);
                kVar.d = dVar;
                EGLSurface eGLSurface = dVar.b;
                if (MIGLUtil.isCurrent(dVar.f3132a.b, eGLSurface, eGLSurface)) {
                    return;
                }
                EGLSurface eGLSurface2 = dVar.b;
                c cVar2 = dVar.f3132a;
                MIGL.eglMakeCurrent(cVar2.f3130a, eGLSurface2, eGLSurface2, cVar2.b);
            }
        });
    }

    @Nullable
    public final c a() {
        RunnableC3235a runnableC3235a = new RunnableC3235a(new O1(this, 5));
        Handler handler = this.b;
        if (handler != null) {
            runnableC3235a.a(handler, 0L);
        }
        return this.f3147c;
    }

    public final void b() {
        LogRE.d("GlHandlerThread", "release with thread id:" + this.f3146a.getThreadId() + " name:" + this.f3146a.getName());
        this.b.post(new U3(this, 4));
        this.b = null;
        this.f3146a.quitSafely();
        this.f3146a = null;
        LogRE.d("GlHandlerThread", "release done");
    }
}
