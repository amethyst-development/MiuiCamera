package Q8;

import P8.l;
import P8.q;
import P8.v;
import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class b<T> extends l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<T> f8025a;

    public b(l<T> lVar) {
        this.f8025a = lVar;
    }

    @Override // P8.l
    @Nullable
    public final T fromJson(q qVar) throws IOException {
        if (qVar.m() != q.b.f7616i) {
            return this.f8025a.fromJson(qVar);
        }
        qVar.k();
        return null;
    }

    @Override // P8.l
    public final void toJson(v vVar, @Nullable T t10) throws IOException {
        if (t10 == null) {
            vVar.g();
        } else {
            this.f8025a.toJson(vVar, t10);
        }
    }

    public final String toString() {
        return this.f8025a + ".nullSafe()";
    }
}
