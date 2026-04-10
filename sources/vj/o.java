package vj;

import java.io.IOException;
import java.util.Iterator;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends q<Iterable<Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f29702a;

    public o(q qVar) {
        this.f29702a = qVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [vj.s, java.lang.Object] */
    @Override // vj.q
    public final void a(s sVar, @Nullable Iterable<Object> iterable) throws IOException {
        Iterable<Object> iterable2 = iterable;
        if (iterable2 == null) {
            return;
        }
        Iterator<Object> it = iterable2.iterator();
        while (it.hasNext()) {
            this.f29702a.a(sVar, it.next());
        }
    }
}
