package H3;

import com.android.camera.data.data.j;
import com.android.camera.log.Log;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends g {
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: P */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // H3.b
    public final boolean a() {
        int i10 = ((h) this.f3289a).f3291c;
        if (i10 != 163 && i10 != 167 && i10 != 175 && i10 != 182 && i10 != 186 && i10 != 191 && i10 != 205 && i10 != 224 && i10 != 225 && i10 != 228 && i10 != 229) {
            return false;
        }
        Log.d("ShotTypeHandler", "capture shot type could handle", new Object[0]);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v1, resolved type: P */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // H3.b
    public final Integer c() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zY0 = c3593b.y0();
        P p10 = this.f3289a;
        if (zY0) {
            h hVar = (h) p10;
            return (hVar.f3291c == 167 && hVar.f3297k == 1) ? 20 : 16;
        }
        h hVar2 = (h) p10;
        int i10 = hVar2.f3292f;
        int i11 = hVar2.f3291c;
        boolean z7 = hVar2.f3295i;
        if (i10 == 1) {
            if (z7) {
                return 3;
            }
            if ((i11 != 167 || hVar2.f3297k != 1) && !j.Z()) {
                return 0;
            }
            return 1;
        }
        if (i10 != 2) {
            return 5;
        }
        if (z7) {
            return 9;
        }
        if ((hVar2.f3290a.f6593K0.f8164a & 8) != 0 && hVar2.f3300n) {
            return 19;
        }
        if (hVar2.f3294h) {
            Log.d("ShotTypeHandler", "multi raw case", new Object[0]);
            if (c3593b.L()) {
                hVar2.f3290a.f6637V2 = 32;
            } else if (c3593b.M()) {
                hVar2.f3290a.f6637V2 = 48;
            } else if (c3593b.U()) {
                hVar2.f3290a.f6637V2 = 64;
            } else {
                hVar2.f3290a.f6637V2 = 16;
            }
            return 8;
        }
        if (hVar2.f3293g) {
            Log.d("ShotTypeHandler", "multi frame case", new Object[0]);
            hVar2.f3290a.f6637V2 = 0;
            return 8;
        }
        if (!hVar2.f3298l) {
            return (i11 == 167 && hVar2.f3297k == 1 && hVar2.f3299m) ? 14 : 5;
        }
        Log.d("ShotTypeHandler", "multi raw case for cup", new Object[0]);
        hVar2.f3290a.f6637V2 = 16;
        return 8;
    }
}
