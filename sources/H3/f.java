package H3;

import b0.F;
import com.android.camera.data.data.m;
import com.android.camera.data.data.v;
import com.android.camera.log.Log;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends g {
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: P */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // H3.b
    public final boolean a() {
        boolean z4 = ((h) this.f3289a).f3291c == 171;
        if (z4) {
            Log.d("ShotTypeHandler", "portrait shot type could handle", new Object[0]);
        }
        return z4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: P */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // H3.b
    public final Integer c() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.y0()) {
            if (!v.D()) {
                return 18;
            }
            Log.d("ShotTypeHandler", "ShotType = 21", new Object[0]);
            return Integer.valueOf(m.g() ? 18 : 16);
        }
        h hVar = (h) this.f3289a;
        int i10 = hVar.f3292f;
        boolean z7 = hVar.f3296j;
        if (i10 != 2) {
            return Integer.valueOf(z7 ? 2 : 0);
        }
        if (hVar.e == 0 && hVar.f3294h) {
            return 15;
        }
        if (hVar.f3293g) {
            return (((F) Z.a.a().v(F.class)).f11204c && hVar.f3290a.f6593K0.a()) ? 11 : 8;
        }
        if (v.D()) {
            Log.d("ShotTypeHandler", "ShotType = 21", new Object[0]);
            return 21;
        }
        if (g.d(hVar.d)) {
            return Integer.valueOf(z7 ? 6 : 5);
        }
        if (!hVar.f3298l) {
            return Integer.valueOf(z7 ? 7 : 5);
        }
        hVar.f3290a.f6637V2 = 16;
        return Integer.valueOf(z7 ? 13 : 8);
    }
}
