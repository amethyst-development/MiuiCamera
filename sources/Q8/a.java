package Q8;

import P8.l;
import P8.n;
import P8.q;
import P8.v;
import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class a<T> extends l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<T> f8024a;

    public a(l<T> lVar) {
        this.f8024a = lVar;
    }

    @Override // P8.l
    @Nullable
    public final T fromJson(q qVar) throws IOException {
        if (qVar.m() != q.b.f7616i) {
            return this.f8024a.fromJson(qVar);
        }
        throw new n("Unexpected null at " + qVar.getPath());
    }

    @Override // P8.l
    public final void toJson(v vVar, @Nullable T t10) throws IOException {
        if (t10 != null) {
            this.f8024a.toJson(vVar, t10);
        } else {
            throw new n("Unexpected null at " + vVar.getPath());
        }
    }

    public final String toString() {
        return this.f8024a + ".nonNull()";
    }
}
