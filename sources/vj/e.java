package vj;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import vj.c;

/* JADX INFO: loaded from: classes8.dex */
@IgnoreJRERequirement
public final class e extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f29673a = new e();

    @IgnoreJRERequirement
    public static final class a<R> implements vj.c<R, CompletableFuture<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type f29674a;

        /* JADX INFO: renamed from: vj.e$a$a, reason: collision with other inner class name */
        @IgnoreJRERequirement
        public class C0432a implements d<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final b f29675a;

            public C0432a(b bVar) {
                this.f29675a = bVar;
            }

            @Override // vj.d
            public final void a(vj.b<R> bVar, u<R> uVar) {
                boolean zIsSuccessful = uVar.f29770a.isSuccessful();
                b bVar2 = this.f29675a;
                if (zIsSuccessful) {
                    bVar2.complete(uVar.b);
                } else {
                    bVar2.completeExceptionally(new h(uVar));
                }
            }

            @Override // vj.d
            public final void b(vj.b<R> bVar, Throwable th2) {
                this.f29675a.completeExceptionally(th2);
            }
        }

        public a(Type type) {
            this.f29674a = type;
        }

        @Override // vj.c
        public final Object a(m mVar) {
            b bVar = new b(mVar);
            mVar.f(new C0432a(bVar));
            return bVar;
        }

        @Override // vj.c
        public final Type b() {
            return this.f29674a;
        }
    }

    @IgnoreJRERequirement
    public static final class b<T> extends CompletableFuture<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f29676a;

        public b(m mVar) {
            this.f29676a = mVar;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public final boolean cancel(boolean z4) {
            if (z4) {
                this.f29676a.cancel();
            }
            return super.cancel(z4);
        }
    }

    @IgnoreJRERequirement
    public static final class c<R> implements vj.c<R, CompletableFuture<u<R>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type f29677a;

        @IgnoreJRERequirement
        public class a implements d<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final b f29678a;

            public a(b bVar) {
                this.f29678a = bVar;
            }

            @Override // vj.d
            public final void a(vj.b<R> bVar, u<R> uVar) {
                this.f29678a.complete(uVar);
            }

            @Override // vj.d
            public final void b(vj.b<R> bVar, Throwable th2) {
                this.f29678a.completeExceptionally(th2);
            }
        }

        public c(Type type) {
            this.f29677a = type;
        }

        @Override // vj.c
        public final Object a(m mVar) {
            b bVar = new b(mVar);
            mVar.f(new a(bVar));
            return bVar;
        }

        @Override // vj.c
        public final Type b() {
            return this.f29677a;
        }
    }

    @Override // vj.c.a
    @Nullable
    public final vj.c<?, ?> a(Type type, Annotation[] annotationArr, v vVar) {
        if (z.e(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeD = z.d(0, (ParameterizedType) type);
        if (z.e(typeD) != u.class) {
            return new a(typeD);
        }
        if (typeD instanceof ParameterizedType) {
            return new c(z.d(0, (ParameterizedType) typeD));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
