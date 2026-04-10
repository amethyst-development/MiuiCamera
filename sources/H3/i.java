package H3;

import P5.H;
import com.android.camera.log.Log;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends g {
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: P */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // H3.b
    public final boolean a() {
        boolean z4 = ((h) this.f3289a).f3291c == 173;
        if (z4) {
            Log.d("ShotTypeHandler", "super night shot type could handle", new Object[0]);
        }
        return z4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: P */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // H3.b
    public final Integer c() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.y0()) {
            return 16;
        }
        if (C3594c.f29866l) {
            return 0;
        }
        if (Z.a.f().R() || Z.a.i().f21932B) {
            return 5;
        }
        boolean zQ = Z.a.f().Q();
        P p10 = this.f3289a;
        if (zQ) {
            h hVar = (h) p10;
            hVar.f3290a.f6637V2 = hVar.f3297k;
            return 8;
        }
        h hVar2 = (h) p10;
        H h10 = hVar2.f3290a;
        int i10 = hVar2.f3297k;
        h10.f6637V2 = i10;
        if (i10 != 16) {
            return 0;
        }
        return Z.a.i().f21932B ? 5 : 8;
    }
}
