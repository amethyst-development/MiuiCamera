package Y5;

import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends b {
    @Override // H3.b
    public final boolean a() {
        Log.d("ImageReaderHandler", "default handler could handle", new Object[0]);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: P */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // H3.b
    public final d c() {
        d dVar = new d();
        if (((c) this.f3289a).f10239a.d()) {
            f(dVar);
            h(dVar);
        } else {
            d(dVar);
        }
        e(dVar, null);
        return dVar;
    }
}
