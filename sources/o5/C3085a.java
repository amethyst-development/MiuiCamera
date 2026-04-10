package o5;

import A.J2;
import A.S2;
import android.database.sqlite.SQLiteStatement;
import android.os.Trace;
import android.util.Size;
import com.android.camera.log.Log;
import com.android.camera.ui.e0;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import qg.k;
import w7.C3593b;

/* JADX INFO: renamed from: o5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3085a implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f27113a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Wg.b.y(java.lang.Object):void, com.android.camera.fragment.film.FragmentFilmGallery.initView(android.view.View):void] */
    public /* synthetic */ C3085a(Object obj) {
        this.f27113a = obj;
    }

    public void a(int i10, long j10) {
        ((SQLiteStatement) this.f27113a).bindLong(i10, j10);
    }

    public void b(int i10, String str) {
        ((SQLiteStatement) this.f27113a).bindString(i10, str);
    }

    public boolean c() {
        S2 s22;
        WeakReference weakReference = (WeakReference) this.f27113a;
        return (weakReference.get() == null || (s22 = ((e0) weakReference.get()).B().f83y) == null || !s22.isProcessorReady()) ? false : true;
    }

    public boolean d(int i10, int i11, boolean z4, Size size) {
        e0 e0Var = (e0) ((WeakReference) this.f27113a).get();
        if (e0Var == null) {
            Log.w("ExtRendererV2", "RenderEngineV2_ExtRenderer onDrawFrame fail", new Object[0]);
            return false;
        }
        J2 j2B = e0Var.B();
        S2 s22 = j2B.f83y;
        if (s22 == null) {
            return false;
        }
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.f29849j) {
            return false;
        }
        int processorType = s22.getProcessorType();
        if (processorType != 0) {
            if (processorType == 1) {
                e0Var.getSurfaceTexture().f();
                if (!e0Var.e()) {
                    return false;
                }
                Trace.beginSection("DualVideoRender::onDrawFrame");
                boolean zOnDrawFrame = s22.onDrawFrame(e0Var.j(), e0Var.c(), e0Var.a(), e0Var.h(), size);
                Trace.endSection();
                return zOnDrawFrame;
            }
            if (processorType != 2) {
                return false;
            }
        }
        Trace.beginSection("BlurRender::onDrawFrame");
        boolean zOnDrawFrame2 = s22.onDrawFrame(j2B.f56A, i10, i11, z4);
        Trace.endSection();
        return zOnDrawFrame2;
    }

    @Override // qg.k
    public void lock() {
        ((Lock) this.f27113a).lock();
    }

    @Override // qg.k
    public void unlock() {
        ((Lock) this.f27113a).unlock();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C3085a(C3090f c3090f) {
        this.f27113a = new WeakReference(c3090f);
    }

    public C3085a(int i10) {
        this.f27113a = new ReentrantLock();
    }
}
