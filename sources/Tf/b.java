package Tf;

import Tf.r;
import ag.C1195b;
import ag.C1199f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Tf.a<Object, Object> f8637a;
    public final /* synthetic */ HashMap<t, List<Object>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f8638c;

    public final class a extends C0105b {
        public a(t tVar) {
            super(tVar);
        }

        public final i c(int i10, C1195b c1195b, Gf.b bVar) {
            t tVar = new t(this.f8639a.f8675a + '@' + i10);
            b bVar2 = b.this;
            List<Object> arrayList = bVar2.b.get(tVar);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                bVar2.b.put(tVar, arrayList);
            }
            return bVar2.f8637a.r(c1195b, bVar, arrayList);
        }
    }

    /* JADX INFO: renamed from: Tf.b$b, reason: collision with other inner class name */
    public class C0105b implements r.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t f8639a;
        public final ArrayList<Object> b = new ArrayList<>();

        public C0105b(t tVar) {
            this.f8639a = tVar;
        }

        @Override // Tf.r.c
        public final void a() {
            ArrayList<Object> arrayList = this.b;
            if (arrayList.isEmpty()) {
                return;
            }
            b.this.b.put(this.f8639a, arrayList);
        }

        @Override // Tf.r.c
        public final r.a b(C1195b c1195b, Gf.b bVar) {
            return b.this.f8637a.r(c1195b, bVar, this.b);
        }
    }

    public b(Tf.a aVar, HashMap map, r rVar, HashMap map2) {
        this.f8637a = aVar;
        this.b = map;
        this.f8638c = rVar;
    }

    public final a a(C1199f name, String str) {
        kotlin.jvm.internal.l.f(name, "name");
        String strB = name.b();
        kotlin.jvm.internal.l.e(strB, "name.asString()");
        return new a(new t(strB.concat(str)));
    }
}
