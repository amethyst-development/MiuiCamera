package w4;

import A.C0636v0;
import Eg.V;
import Ib.f;
import Ib.g;
import S5.b;
import com.android.camera.fragment.beauty.C1497p;
import f0.d0;
import java.util.List;
import kotlin.jvm.internal.l;
import v4.C3484b;

/* JADX INFO: renamed from: w4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3585d implements f<C1497p> {
    @Override // Ib.f
    public final String a() {
        return "key_beauty";
    }

    @Override // Ib.f
    public final void b(Object obj, g params) {
        S5.b bVar;
        C1497p c1497p = (C1497p) obj;
        l.f(params, "params");
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        if (d0Var == null || (bVar = d0Var.f21803h) == null) {
            return;
        }
        List<b.a> list = bVar.f8391c;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strA = C0636v0.a(list.get(i10).f8392a);
            String str = (String) C3484b.f29088a.get(strA);
            if (str != null) {
                params.a(V.l(c1497p.a(strA)), str);
            }
        }
    }

    @Override // Ib.f
    public final Class<C1497p> c() {
        return C1497p.class;
    }
}
