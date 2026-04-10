package Be;

import android.opengl.EGL14;
import android.os.Process;
import android.os.Trace;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1103a;
    public final /* synthetic */ k b;

    public /* synthetic */ a(k kVar, int i10) {
        this.f1103a = i10;
        this.b = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f1103a;
        k kVar = this.b;
        kVar.getClass();
        switch (i10) {
            case 0:
                Trace.beginSection("RenderEngine::init");
                Ge.k kVar2 = kVar.d;
                if (kVar2 == null) {
                    return;
                }
                kVar.f1144f = kVar2.a();
                kVar.f1159u = new Ge.h();
                kVar.f1145g = ((EGL10) EGLContext.getEGL()).eglGetCurrentContext();
                kVar.f1146h = EGL14.eglGetCurrentContext();
                kVar.f1160v = new Ke.a(De.e.b);
                kVar.f1161w = new Ke.a(De.e.f1974a);
                kVar.f1139R[0] = Process.myTid();
                Trace.endSection();
                return;
            default:
                Trace.beginSection("RenderEngine::setPreviewSize");
                synchronized (kVar.f1154p) {
                    try {
                        if (kVar.f1138Q) {
                            kVar.g();
                        }
                        kVar.f();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                Trace.endSection();
                return;
        }
    }
}
