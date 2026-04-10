package xg;

import Bf.d0;
import hg.C2718b;
import java.util.Collection;
import java.util.List;
import xg.f;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f30169a = new p();

    @Override // xg.f
    public final String a(Mf.e eVar) {
        return f.a.a(this, eVar);
    }

    @Override // xg.f
    public final boolean b(Mf.e eVar) {
        List<d0> listE = eVar.e();
        kotlin.jvm.internal.l.e(listE, "functionDescriptor.valueParameters");
        List<d0> list = listE;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (d0 it : list) {
            kotlin.jvm.internal.l.e(it, "it");
            if (C2718b.a(it) || it.v0() != null) {
                return false;
            }
        }
        return true;
    }

    @Override // xg.f
    public final String getDescription() {
        return "should not have varargs or parameters with default values";
    }
}
