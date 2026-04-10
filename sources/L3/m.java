package L3;

import b0.C1293d0;
import b0.C1295e0;
import b0.V;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f4751a = a.b;

    public static a a(f fVar) {
        int i10 = fVar.b;
        boolean z4 = fVar.e;
        boolean z7 = fVar.f4721c;
        if (i10 == 167) {
            if (((V) Z.a.a().v(V.class)).l(i10)) {
                return z4 ? a.f4711x0 : ((C1293d0) Z.a.a().v(C1293d0.class)).w() ? a.f4709w0 : a.f4713y0;
            }
            return z7 ? a.f4714z0 : a.f4713y0;
        }
        boolean z10 = fVar.f4720a;
        boolean z11 = fVar.d;
        if (i10 == 171) {
            return z10 ? z11 ? a.f4703t : a.f4701s : z11 ? a.f4679h : z4 ? a.f4677g : a.f4675f;
        }
        if (i10 == 173) {
            return z10 ? a.f4705u : a.f4681i;
        }
        if (i10 == 175) {
            return z7 ? a.f4693o : a.f4691n;
        }
        if (i10 == 188) {
            return a.f4710x;
        }
        if (i10 == 191) {
            return a.f4695p;
        }
        float fJ = com.android.camera.data.data.h.J(i10);
        if (com.android.camera.data.data.c.VALUE_ON.equals(((C1295e0) Z.a.a().v(C1295e0.class)).getComponentValue(i10))) {
            return z11 ? a.f4685k : a.f4683j;
        }
        if (fJ >= 5.0f) {
            return z7 ? a.f4671c : z4 ? a.f4689m : a.f4687l;
        }
        return z10 ? z4 ? a.f4708w : z11 ? a.f4699r : a.f4697q : z7 ? a.f4671c : z4 ? a.d : z11 ? a.e : a.b;
    }
}
