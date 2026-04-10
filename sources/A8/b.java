package A8;

import io.reactivex.Observable;
import java.lang.reflect.Type;
import kotlin.jvm.internal.l;
import vj.m;
import wj.f;
import z8.C3763c;

/* JADX INFO: loaded from: classes4.dex */
public final class b<R> implements vj.c<R, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f894a;

    public b(f fVar) {
        this.f894a = fVar;
    }

    @Override // vj.c
    public final Object a(m mVar) {
        Object objA = this.f894a.a(mVar);
        if (objA != null) {
            return new C3763c((Observable) objA);
        }
        throw new NullPointerException("null cannot be cast to non-null type io.reactivex.Observable<*>");
    }

    @Override // vj.c
    public final Type b() {
        Type type = this.f894a.f29967a;
        l.e(type, "rxJavaCallAdapter.responseType()");
        return type;
    }
}
