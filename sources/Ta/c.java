package Ta;

import Xb.C;
import android.os.SystemClock;
import com.android.camera.log.Log;
import com.xiaomi.ocr.sdk.imgprocess.DocumentProcessJNI;
import ha.C2696a;
import he.C2702a;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements C.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f8520a;

    public c(d dVar) {
        this.f8520a = dVar;
    }

    @Override // Xb.C.a
    public final void a() {
        d dVar = this.f8520a;
        if (dVar.f8522a.c()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2696a c2696a = dVar.f8522a;
        c2696a.getClass();
        if (!DocumentProcessJNI.nativeIsAvailable()) {
            Log.e("DocumentManager", "initProcessInternal: init failed!", new Object[0]);
            return;
        }
        if (!c2696a.c()) {
            C2702a c2702a = new C2702a(dVar.f8523c);
            AtomicReference<C2702a> atomicReference = c2696a.f22393a;
            while (true) {
                if (atomicReference.compareAndSet(null, c2702a)) {
                    break;
                } else if (atomicReference.get() != null) {
                    c2702a.a();
                    break;
                }
            }
        }
        Log.d("DocumentManager", "initProcessInternal: cost time " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", new Object[0]);
        StringBuilder sb2 = new StringBuilder("initProcessInternal: version ");
        c2696a.getClass();
        sb2.append(DocumentProcessJNI.nativeGetVersion());
        Log.i("DocumentManager", sb2.toString(), new Object[0]);
    }

    @Override // Xb.C.a
    public final void b() {
        d dVar = this.f8520a;
        if (dVar.f8522a.c()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C2702a andSet = dVar.f8522a.f22393a.getAndSet(null);
            if (andSet != null) {
                andSet.a();
            }
            Log.d("DocumentManager", "releaseProcessInternal: cost time " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", new Object[0]);
        }
    }
}
