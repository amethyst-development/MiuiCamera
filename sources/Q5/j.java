package Q5;

import Q5.a;
import Xb.E;
import android.util.Size;
import android.view.Surface;
import com.android.camera.log.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends e {
    @Override // Q5.e, Q5.a
    public final a.d E() {
        ArrayList arrayList = new ArrayList();
        a.d dVar = new a.d();
        Surface surfaceN = this.b.f6868D.n(15);
        this.f8004F = E.d(surfaceN);
        Log.i(this.f7441a, "add surface " + surfaceN + " size: " + this.f8004F, new Object[0]);
        arrayList.add(surfaceN);
        dVar.f8012a = arrayList;
        return dVar;
    }

    @Override // Q5.a
    public final void G(P9.o oVar) {
        super.G(oVar);
        Size size = this.b.f6871F.f6521a.f6712n;
        int width = size.getWidth();
        int height = size.getHeight();
        oVar.f7748R = width;
        oVar.f7749S = height;
    }
}
