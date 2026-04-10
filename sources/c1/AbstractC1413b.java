package c1;

import P5.C0998h;
import V1.A;
import com.android.camera.log.Log;
import w7.C3593b;

/* JADX INFO: renamed from: c1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1413b extends AbstractC1415d {
    @Override // c1.AbstractC1415d, c1.m
    public int b(o oVar) {
        int i10;
        if (((p) oVar).e) {
            i10 = 32772;
        } else if (C0998h.X2(oVar.d)) {
            i10 = 32777;
        } else {
            boolean z4 = C3593b.f29847h;
            i10 = C3593b.C0436b.f29857a.e.d2() ? 32816 : 0;
        }
        Log.d(this.f11614a, A.b(i10, new StringBuilder("getOperatingMode: ")), new Object[0]);
        return i10;
    }
}
