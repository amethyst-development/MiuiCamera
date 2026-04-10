package Tf;

import Tf.d;
import Tf.r;
import ag.C1195b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements r.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d<Object, d.a<Object>> f8645a;
    public final /* synthetic */ ArrayList<Object> b;

    public e(d<Object, d.a<Object>> dVar, ArrayList<Object> arrayList) {
        this.f8645a = dVar;
        this.b = arrayList;
    }

    @Override // Tf.r.c
    public final void a() {
    }

    @Override // Tf.r.c
    public final r.a b(C1195b c1195b, Gf.b bVar) {
        return this.f8645a.r(c1195b, bVar, this.b);
    }
}
