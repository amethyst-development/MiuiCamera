package Y5;

import android.util.Size;
import com.android.camera.log.Log;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends b {
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: P */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    @Override // H3.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        c cVar = (c) this.f3289a;
        if (cVar.f10245j) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.A2()) {
                if ((cVar.f10246k & 8) == 0) {
                    Log.d("ImageReaderHandler", "could normal handle", new Object[0]);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: P */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // H3.b
    public final d c() {
        int i10;
        d dVar = new d();
        c cVar = (c) this.f3289a;
        Size size = cVar.f10239a.f6688i;
        if (size != null) {
            dVar.a(1, b.g(-1, 1, size.getWidth(), size.getHeight(), 35, cVar.f10241f, 0, 1));
            Log.d("ImageReaderHandler", "normal add spec:1 size: " + size, new Object[0]);
        }
        boolean z4 = cVar.e;
        Size size2 = ((z4 && cVar.f10246k == 0) || ((i10 = cVar.f10246k) == 32 && z4) || ((i10 == 16 && cVar.f10247l) || ((i10 == 16 && cVar.f10248m) || ((i10 == 16 && z4) || (i10 == 64 && z4))))) ? cVar.f10239a.f6712n : null;
        if (cVar.f10239a.d()) {
            f(dVar);
            h(dVar);
        } else {
            d(dVar);
        }
        if (cVar.f10246k == 64 && cVar.e) {
            dVar.a(15, b.g(-1, 15, size2.getWidth(), size2.getHeight(), 32, cVar.f10241f, 0, 1));
            Log.d("ImageReaderHandler", "normal add rawSpec:15 size: " + size2, new Object[0]);
        }
        e(dVar, size2);
        return dVar;
    }
}
