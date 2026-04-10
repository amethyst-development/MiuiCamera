package Je;

import A.Z;
import Ge.c;
import Ge.f;
import Ge.h;
import Ge.k;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.os.Handler;
import android.view.Surface;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import com.xiaomi.renderengine.log.LogRE;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f4072k = {12344};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f4073a;
    public Ke.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f4074c;
    public Handler d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f4075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ge.a f4076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Surface f4077h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f4079j;
    public final Rect e = new Rect();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ReentrantLock f4078i = new ReentrantLock();

    public a(k kVar) {
        LogRE.d("PresentationRenderEngine", "New PresentationRenderEngine instance");
        this.f4073a = kVar;
        this.d = kVar.b;
        this.f4075f = kVar.a();
        this.f4076g = Ge.a.f3097a;
        Z z4 = new Z(this, 6);
        Handler handler = this.d;
        if (handler == null) {
            LogRE.w("PresentationRenderEngine", "postToGL: GL handler released!");
        } else {
            handler.post(z4);
        }
    }

    public static int[] a(Ge.a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal != 4) {
            if (iOrdinal != 6) {
                if (iOrdinal == 7) {
                    LogRE.d("PresentationRenderEngine", "getEglWindowSurfaceAttributes: BT2020_PQ");
                    return new int[]{12445, aVar.a(), 12344};
                }
                if (iOrdinal == 8 && MIGLUtil.checkExtensions(aVar.b())) {
                    LogRE.d("PresentationRenderEngine", "getEglWindowSurfaceAttributes: BT2020_LINEAR");
                    return new int[]{12445, aVar.a(), 12344};
                }
            } else if (MIGLUtil.checkExtensions(aVar.b())) {
                LogRE.d("PresentationRenderEngine", "getEglWindowSurfaceAttributes: BT2020_HLG");
                return new int[]{12445, aVar.a(), 12344};
            }
        } else if (MIGLUtil.checkExtensions(aVar.b())) {
            LogRE.d("PresentationRenderEngine", "getEglWindowSurfaceAttributes: WCG");
            return new int[]{12445, aVar.a(), 12344};
        }
        LogRE.d("PresentationRenderEngine", "getEglWindowSurfaceAttributes: NONE");
        return f4072k;
    }

    public final void b(Ge.a aVar, int i10, float[] fArr, int i11, int i12, int i13, int i14, int i15, int i16) {
        k kVar;
        ReentrantLock reentrantLock = this.f4078i;
        reentrantLock.lock();
        try {
            Surface surface = this.f4077h;
            f fVar = null;
            if (surface == null || !surface.isValid()) {
                reentrantLock.unlock();
            } else {
                if (aVar != this.f4076g || this.f4079j == null) {
                    reentrantLock.lock();
                    f fVar2 = this.f4079j;
                    if (fVar2 != null) {
                        fVar2.d();
                        this.f4079j = null;
                    }
                    reentrantLock.unlock();
                    LogRE.d("PresentationRenderEngine", "getWindowSurface surface:" + this.f4077h + ", colorspace: " + aVar);
                    this.f4079j = new f(this.f4075f, this.f4077h, a(aVar));
                    this.f4076g = aVar;
                }
                reentrantLock.unlock();
                fVar = this.f4079j;
            }
            f fVar3 = fVar;
            if (fVar3 == null || this.f4077h == null || (kVar = this.f4073a) == null || kVar.a() == null) {
                LogRE.w("PresentationRenderEngine", "skip preview render, window surface not ready yet!");
                return;
            }
            fVar3.g();
            MIGL.checkGlErrorAndExit("clear error!");
            MIGL.glBindFramebuffer(0);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16384);
            this.e.set(i13, i14, i13 + i15, i14 + i16);
            this.b.a(i10, aVar, 0, aVar, i11, i12, fArr, this.e, this.f4074c);
            fVar3.h();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
