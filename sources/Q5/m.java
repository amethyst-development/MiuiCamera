package Q5;

import A.O;
import P5.C0996g;
import P5.C0998h;
import Q5.a;
import Xb.E;
import android.view.Surface;
import com.android.camera.log.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends e {
    @Override // Q5.e, Q5.a
    public final boolean A() {
        C0996g c0996g = this.b.f6870E;
        if (c0996g.i() == 0) {
            return false;
        }
        boolean zI = Z.a.f().I();
        int i10 = !zI ? 1 : 0;
        String str = this.f7441a;
        if (!zI) {
            Log.e(str, "anchor frame may mistake when remosaic", new Object[0]);
            return super.A();
        }
        boolean zA0 = C0998h.A0(i10, 4, c0996g);
        Log.d(str, O.b("qcfa anchor frame ", zA0), new Object[0]);
        return zA0;
    }

    @Override // Q5.e, Q5.a
    public final a.d E() {
        ArrayList arrayList = new ArrayList();
        a.d dVar = new a.d();
        Surface surfaceN = this.b.f6868D.n(1);
        this.f8004F = E.d(surfaceN);
        Log.i(this.f7441a, "add surface " + surfaceN + " size: " + this.f8004F, new Object[0]);
        arrayList.add(surfaceN);
        dVar.f8012a = arrayList;
        return dVar;
    }

    @Override // Q5.a
    public final void G(P9.o oVar) {
        super.G(oVar);
        oVar.f7762d0 = Z.a.f().I();
    }
}
