package Y5;

import P5.H;
import android.util.Size;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends b {
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: P */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // H3.b
    @JacocoForceIgnore
    public final boolean a() {
        P p10 = this.f3289a;
        int i10 = ((c) p10).f10246k;
        if ((i10 & 40) == 0 && (i10 & 16) == 0 && (i10 != 16 || ((c) p10).b != 1)) {
            return false;
        }
        Log.d("ImageReaderHandler", "could other handle", new Object[0]);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: P */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // H3.b
    @JacocoForceIgnore
    public final d c() {
        d dVar = new d();
        H h10 = ((c) this.f3289a).f10239a;
        Size size = h10.f6712n;
        if (h10.d()) {
            f(dVar);
            h(dVar);
        } else {
            d(dVar);
        }
        e(dVar, size);
        return dVar;
    }
}
