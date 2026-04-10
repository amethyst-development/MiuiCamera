package vj;

import com.android.camera2.compat.theme.custom.mm.top.RunnableC1619l;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import okhttp3.Request;
import vj.c;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Executor f29679a;

    public class a implements c<Object, vj.b<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Type f29680a;
        public final /* synthetic */ Executor b;

        public a(Type type, Executor executor) {
            this.f29680a = type;
            this.b = executor;
        }

        @Override // vj.c
        public final Object a(m mVar) {
            Executor executor = this.b;
            return executor == null ? mVar : new b(executor, mVar);
        }

        @Override // vj.c
        public final Type b() {
            return this.f29680a;
        }
    }

    public static final class b<T> implements vj.b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Executor f29681a;
        public final vj.b<T> b;

        public class a implements d<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ d f29682a;

            /* JADX DEBUG: Incorrect args count in method signature: ()V */
            public a(d dVar) {
                this.f29682a = dVar;
            }

            @Override // vj.d
            public final void a(vj.b<T> bVar, u<T> uVar) {
                b.this.f29681a.execute(new com.android.camera.module.video.o(3, this, this.f29682a, uVar));
            }

            @Override // vj.d
            public final void b(vj.b<T> bVar, Throwable th2) {
                b.this.f29681a.execute(new RunnableC1619l(2, th2, this, this.f29682a));
            }
        }

        public b(Executor executor, vj.b<T> bVar) {
            this.f29681a = executor;
            this.b = bVar;
        }

        @Override // vj.b
        public final void cancel() {
            this.b.cancel();
        }

        @Override // vj.b
        public final u<T> execute() throws IOException {
            return this.b.execute();
        }

        @Override // vj.b
        public final void f(d<T> dVar) {
            this.b.f(new a(dVar));
        }

        @Override // vj.b
        public final boolean isCanceled() {
            return this.b.isCanceled();
        }

        @Override // vj.b
        public final Request request() {
            return this.b.request();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
        @Override // vj.b
        public final vj.b<T> clone() {
            return new b(this.f29681a, this.b.clone());
        }
    }

    public g(@Nullable Executor executor) {
        this.f29679a = executor;
    }

    @Override // vj.c.a
    @Nullable
    public final c<?, ?> a(Type type, Annotation[] annotationArr, v vVar) {
        if (z.e(type) != vj.b.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new a(z.d(0, (ParameterizedType) type), z.h(annotationArr, x.class) ? null : this.f29679a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
