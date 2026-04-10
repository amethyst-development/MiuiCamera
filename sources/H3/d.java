package H3;

import com.android.camera.log.Log;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends g {
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: P */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // H3.b
    public final boolean a() {
        boolean z4 = ((h) this.f3289a).b;
        if (z4) {
            Log.d("ShotTypeHandler", "intent shot type could handle", new Object[0]);
        }
        return z4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: P */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // H3.b
    public final Integer c() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zY0 = c3593b.y0();
        P p10 = this.f3289a;
        if (zY0) {
            return Integer.valueOf(((h) p10).f3296j ? -10 : -9);
        }
        if (c3593b.e.J3()) {
            return -11;
        }
        h hVar = (h) p10;
        int i10 = hVar.f3292f;
        boolean z7 = hVar.f3296j;
        if (i10 != 2) {
            return Integer.valueOf(z7 ? -3 : -2);
        }
        if (g.d(hVar.d)) {
            return Integer.valueOf(z7 ? -7 : -5);
        }
        return Integer.valueOf(z7 ? -6 : -5);
    }
}
