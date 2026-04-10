package wj;

import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import vj.c;
import vj.u;
import vj.v;
import vj.z;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Scheduler f29972a;

    public g(@Nullable Scheduler scheduler) {
        this.f29972a = scheduler;
    }

    @Override // vj.c.a
    @Nullable
    public final vj.c<?, ?> a(Type type, Annotation[] annotationArr, v vVar) {
        Type typeD;
        boolean z4;
        boolean z7;
        Class<?> clsE = z.e(type);
        if (clsE == Completable.class) {
            return new f(Void.class, this.f29972a, false, true, false, false, false, true);
        }
        boolean z10 = clsE == Flowable.class;
        boolean z11 = clsE == Single.class;
        boolean z12 = clsE == Maybe.class;
        if (clsE != Observable.class && !z10 && !z11 && !z12) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            String str = !z10 ? !z11 ? z12 ? "Maybe" : "Observable" : "Single" : "Flowable";
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type typeD2 = z.d(0, (ParameterizedType) type);
        Class<?> clsE2 = z.e(typeD2);
        if (clsE2 == u.class) {
            if (!(typeD2 instanceof ParameterizedType)) {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
            typeD = z.d(0, (ParameterizedType) typeD2);
            z7 = false;
            z4 = false;
        } else if (clsE2 != d.class) {
            typeD = typeD2;
            z4 = true;
            z7 = false;
        } else {
            if (!(typeD2 instanceof ParameterizedType)) {
                throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
            }
            typeD = z.d(0, (ParameterizedType) typeD2);
            z7 = true;
            z4 = false;
        }
        return new f(typeD, this.f29972a, z7, z4, z10, z11, z12, false);
    }
}
