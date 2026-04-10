package Xf;

import Vf.u;
import Vf.v;
import Xe.w;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class h {
    public static final h b = new h(w.f10168a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<u> f10213a;

    public static final class a {
        public static h a(v table) {
            l.f(table, "table");
            if (table.b.size() == 0) {
                return h.b;
            }
            List<u> list = table.b;
            l.e(list, "table.requirementList");
            return new h(list);
        }
    }

    public h(List<u> list) {
        this.f10213a = list;
    }
}
