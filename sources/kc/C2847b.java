package kc;

import A.C0594m2;
import A.U3;
import android.os.Handler;
import android.os.Looper;
import com.android.camera2.compat.theme.custom.mm.top.RunnableC1619l;
import h2.C2677d;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import mc.C2974a;

/* JADX INFO: renamed from: kc.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C2847b<T> extends CompletableFuture<T> {
    public static final androidx.profileinstaller.b e = new androidx.profileinstaller.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Handler f23293f;
    public BiConsumer<? super T, ? super Throwable> b;
    public final Handler d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f23294a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Executor f23295c = e;

    /* JADX INFO: renamed from: kc.b$a */
    public static class a<T, U> extends C2847b<U> implements BiConsumer<T, Throwable>, Runnable {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile T f23296g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Executor f23297h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Function<? super T, ? extends U> f23298i;

        public a(C2847b<T> c2847b, Function<? super T, ? extends U> function, Executor executor) throws ExecutionException, InterruptedException {
            Objects.requireNonNull(executor);
            this.f23297h = executor;
            Objects.requireNonNull(function);
            this.f23298i = function;
            c2847b.g(this, C2847b.e);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Throwable th2) {
            Throwable th3 = th2;
            if (th3 != null) {
                completeExceptionally(th3);
            } else {
                this.f23296g = obj;
                this.f23297h.execute(this);
            }
        }

        @Override // kc.C2847b, java.util.concurrent.CompletableFuture
        public final /* bridge */ /* synthetic */ CompletableFuture orTimeout(long j10, TimeUnit timeUnit) {
            d(j10, timeUnit);
            return this;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                complete(this.f23298i.apply(this.f23296g));
            } catch (Throwable th2) {
                completeExceptionally(th2);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletableFuture thenApply(Function function) {
            return thenApply(function);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletableFuture thenApplyAsync(Function function, Executor executor) {
            return new a(this, function, executor);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletableFuture thenCombine(CompletionStage completionStage, BiFunction biFunction) {
            return new C0328b(this, completionStage, biFunction);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletableFuture thenCompose(Function function) {
            return thenCompose(function);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletableFuture thenComposeAsync(Function function, Executor executor) {
            return new c(this, function, executor);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletableFuture whenComplete(BiConsumer biConsumer) throws ExecutionException, InterruptedException {
            g(biConsumer, C2847b.e);
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletableFuture whenCompleteAsync(BiConsumer biConsumer, Executor executor) throws ExecutionException, InterruptedException {
            g(biConsumer, executor);
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletionStage thenApply(Function function) {
            return thenApply(function);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletionStage thenApplyAsync(Function function, Executor executor) {
            return new a(this, function, executor);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletionStage thenCombine(CompletionStage completionStage, BiFunction biFunction) {
            return new C0328b(this, completionStage, biFunction);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletionStage thenCompose(Function function) {
            return thenCompose(function);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletionStage thenComposeAsync(Function function, Executor executor) {
            return new c(this, function, executor);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletionStage whenComplete(BiConsumer biConsumer) throws ExecutionException, InterruptedException {
            g(biConsumer, C2847b.e);
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletionStage whenCompleteAsync(BiConsumer biConsumer, Executor executor) throws ExecutionException, InterruptedException {
            g(biConsumer, executor);
            return this;
        }
    }

    /* JADX INFO: renamed from: kc.b$b, reason: collision with other inner class name */
    public static class C0328b<T, U, V> extends C2847b<V> implements BiConsumer<Object, Throwable> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile T f23299g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile CompletionStage<? extends U> f23300h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final BiFunction<? super T, ? super U, ? extends V> f23301i;

        public C0328b(C2847b c2847b, CompletionStage completionStage, BiFunction biFunction) throws ExecutionException, InterruptedException {
            Objects.requireNonNull(completionStage);
            this.f23300h = completionStage;
            Objects.requireNonNull(biFunction);
            this.f23301i = biFunction;
            c2847b.whenComplete((BiConsumer) this);
        }

        /* JADX DEBUG: Method merged with bridge method: accept(Ljava/lang/Object;Ljava/lang/Object;)V */
        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.function.BiConsumer
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final void accept(Object obj, Throwable th2) {
            if (th2 != null) {
                completeExceptionally(th2);
                return;
            }
            if (this.f23300h != null) {
                this.f23299g = obj;
                this.f23300h.whenComplete(new C2677d(this, 1));
            } else {
                try {
                    complete(this.f23301i.apply(this.f23299g, obj));
                } catch (Throwable th3) {
                    completeExceptionally(th3);
                }
            }
        }

        @Override // kc.C2847b, java.util.concurrent.CompletableFuture
        public final /* bridge */ /* synthetic */ CompletableFuture orTimeout(long j10, TimeUnit timeUnit) {
            d(j10, timeUnit);
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletableFuture thenApply(Function function) {
            return thenApply(function);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletableFuture thenApplyAsync(Function function, Executor executor) {
            return new a(this, function, executor);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletableFuture thenCombine(CompletionStage completionStage, BiFunction biFunction) {
            return new C0328b(this, completionStage, biFunction);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletableFuture thenCompose(Function function) {
            return thenCompose(function);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletableFuture thenComposeAsync(Function function, Executor executor) {
            return new c(this, function, executor);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletableFuture whenComplete(BiConsumer biConsumer) throws ExecutionException, InterruptedException {
            g(biConsumer, C2847b.e);
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletableFuture whenCompleteAsync(BiConsumer biConsumer, Executor executor) throws ExecutionException, InterruptedException {
            g(biConsumer, executor);
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletionStage thenApply(Function function) {
            return thenApply(function);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletionStage thenApplyAsync(Function function, Executor executor) {
            return new a(this, function, executor);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletionStage thenCombine(CompletionStage completionStage, BiFunction biFunction) {
            return new C0328b(this, completionStage, biFunction);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletionStage thenCompose(Function function) {
            return thenCompose(function);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletionStage thenComposeAsync(Function function, Executor executor) {
            return new c(this, function, executor);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletionStage whenComplete(BiConsumer biConsumer) throws ExecutionException, InterruptedException {
            g(biConsumer, C2847b.e);
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletionStage whenCompleteAsync(BiConsumer biConsumer, Executor executor) throws ExecutionException, InterruptedException {
            g(biConsumer, executor);
            return this;
        }
    }

    /* JADX INFO: renamed from: kc.b$c */
    public static class c<T, U> extends C2847b<U> implements BiConsumer<Object, Throwable>, Runnable {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile T f23302g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Executor f23303h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile Function<? super T, ? extends CompletionStage<U>> f23304i;

        public c(C2847b<T> c2847b, Function<? super T, ? extends CompletionStage<U>> function, Executor executor) throws ExecutionException, InterruptedException {
            Objects.requireNonNull(function);
            this.f23304i = function;
            Objects.requireNonNull(executor);
            this.f23303h = executor;
            c2847b.g(this, C2847b.e);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Throwable th2) {
            Throwable th3 = th2;
            if (th3 != null) {
                completeExceptionally(th3);
            } else if (this.f23304i == null) {
                complete(obj);
            } else {
                this.f23302g = obj;
                this.f23303h.execute(this);
            }
        }

        @Override // kc.C2847b, java.util.concurrent.CompletableFuture
        public final /* bridge */ /* synthetic */ CompletableFuture orTimeout(long j10, TimeUnit timeUnit) {
            d(j10, timeUnit);
            return this;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                CompletionStage<U> completionStageApply = this.f23304i.apply(this.f23302g);
                Objects.requireNonNull(completionStageApply);
                CompletionStage<U> completionStage = completionStageApply;
                this.f23304i = null;
                completionStage.whenComplete(this);
            } catch (Throwable th2) {
                try {
                    completeExceptionally(th2);
                } finally {
                    this.f23304i = null;
                }
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletableFuture thenApply(Function function) {
            return thenApply(function);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletableFuture thenApplyAsync(Function function, Executor executor) {
            return new a(this, function, executor);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletableFuture thenCombine(CompletionStage completionStage, BiFunction biFunction) {
            return new C0328b(this, completionStage, biFunction);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletableFuture thenCompose(Function function) {
            return thenCompose(function);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletableFuture thenComposeAsync(Function function, Executor executor) {
            return new c(this, function, executor);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletableFuture whenComplete(BiConsumer biConsumer) throws ExecutionException, InterruptedException {
            g(biConsumer, C2847b.e);
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletableFuture whenCompleteAsync(BiConsumer biConsumer, Executor executor) throws ExecutionException, InterruptedException {
            g(biConsumer, executor);
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletionStage thenApply(Function function) {
            return thenApply(function);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletionStage thenApplyAsync(Function function, Executor executor) {
            return new a(this, function, executor);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletionStage thenCombine(CompletionStage completionStage, BiFunction biFunction) {
            return new C0328b(this, completionStage, biFunction);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletionStage thenCompose(Function function) {
            return thenCompose(function);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletionStage thenComposeAsync(Function function, Executor executor) {
            return new c(this, function, executor);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final CompletionStage whenComplete(BiConsumer biConsumer) throws ExecutionException, InterruptedException {
            g(biConsumer, C2847b.e);
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
        public final /* bridge */ /* synthetic */ CompletionStage whenCompleteAsync(BiConsumer biConsumer, Executor executor) throws ExecutionException, InterruptedException {
            g(biConsumer, executor);
            return this;
        }
    }

    public C2847b() {
        if (f23293f == null) {
            f23293f = new Handler(Looper.getMainLooper());
        }
        this.d = f23293f;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: TT */
    /* JADX WARN: Multi-variable type inference failed */
    public static <TT> void b(BiConsumer<? super TT, ? super Throwable> biConsumer, TT tt, Throwable th2) {
        try {
            biConsumer.accept(tt, th2);
        } catch (Throwable th3) {
            try {
                if (th2 == null) {
                    biConsumer.accept(null, th3);
                } else {
                    th3.addSuppressed(th2);
                    throw th3;
                }
            } catch (Throwable th4) {
                C2974a.b("AndroidFuture", th4, C0594m2.e(tt, "Failed to call whenComplete listener. res = "), new Object[0]);
            }
        }
    }

    public void c(T t10, Throwable th2) {
        BiConsumer<? super T, ? super Throwable> biConsumer;
        this.d.removeCallbacksAndMessages(this);
        synchronized (this.f23294a) {
            biConsumer = this.b;
            this.b = null;
        }
        if (biConsumer != null) {
            Executor executor = this.f23295c;
            if (executor == e) {
                b(biConsumer, t10, th2);
            } else {
                executor.execute(new RunnableC1619l(1, th2, biConsumer, t10));
            }
        }
    }

    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
    public boolean cancel(boolean z4) {
        boolean zCancel = super.cancel(z4);
        if (zCancel) {
            try {
                get();
                throw new IllegalStateException("Expected CancellationException");
            } catch (CancellationException e2) {
                c(null, e2);
            } catch (Throwable th2) {
                throw new IllegalStateException("Expected CancellationException", th2);
            }
        }
        return zCancel;
    }

    @Override // java.util.concurrent.CompletableFuture
    public final boolean complete(T t10) {
        boolean zComplete = super.complete(t10);
        if (zComplete) {
            c(t10, null);
        }
        return zComplete;
    }

    @Override // java.util.concurrent.CompletableFuture
    public final boolean completeExceptionally(Throwable th2) {
        boolean zCompleteExceptionally = super.completeExceptionally(th2);
        if (zCompleteExceptionally) {
            c(null, th2);
        }
        return zCompleteExceptionally;
    }

    public final void d(long j10, TimeUnit timeUnit) {
        this.d.postDelayed(new U3(this, 21), this, timeUnit.toMillis(j10));
    }

    /* JADX DEBUG: Method merged with bridge method: thenApply(Ljava/util/function/Function;)Ljava/util/concurrent/CompletableFuture; */
    /* JADX DEBUG: Method merged with bridge method: thenApply(Ljava/util/function/Function;)Ljava/util/concurrent/CompletionStage; */
    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final a thenApply(Function function) {
        return new a(this, function, e);
    }

    /* JADX DEBUG: Method merged with bridge method: thenCompose(Ljava/util/function/Function;)Ljava/util/concurrent/CompletableFuture; */
    /* JADX DEBUG: Method merged with bridge method: thenCompose(Ljava/util/function/Function;)Ljava/util/concurrent/CompletionStage; */
    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final c thenCompose(Function function) {
        return new c(this, function, e);
    }

    public final void g(final BiConsumer biConsumer, Executor executor) throws ExecutionException, InterruptedException {
        Objects.requireNonNull(biConsumer);
        Objects.requireNonNull(executor);
        synchronized (this.f23294a) {
            try {
                if (!isDone()) {
                    final BiConsumer<? super T, ? super Throwable> biConsumer2 = this.b;
                    if (biConsumer2 != null && executor != this.f23295c) {
                        super.whenCompleteAsync(biConsumer, executor);
                        return;
                    }
                    this.f23295c = executor;
                    if (biConsumer2 != null) {
                        biConsumer = new BiConsumer() { // from class: kc.a
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                Throwable th2 = (Throwable) obj2;
                                C2847b.b(biConsumer2, obj, th2);
                                C2847b.b(biConsumer, obj, th2);
                            }
                        };
                    }
                    this.b = biConsumer;
                    return;
                }
                T t10 = null;
                try {
                    th = null;
                    t10 = get();
                } catch (ExecutionException e2) {
                    th = e2.getCause();
                } catch (Throwable th2) {
                    th = th2;
                }
                Executor executor2 = this.f23295c;
                if (executor2 == e) {
                    b(biConsumer, t10, th);
                } else {
                    executor2.execute(new RunnableC1619l(1, th, biConsumer, t10));
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // java.util.concurrent.CompletableFuture
    public /* bridge */ /* synthetic */ CompletableFuture orTimeout(long j10, TimeUnit timeUnit) {
        d(j10, timeUnit);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
    public CompletableFuture thenApplyAsync(Function function, Executor executor) {
        return new a(this, function, executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
    public CompletableFuture thenCombine(CompletionStage completionStage, BiFunction biFunction) {
        return new C0328b(this, completionStage, biFunction);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
    public CompletableFuture thenComposeAsync(Function function, Executor executor) {
        return new c(this, function, executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
    public CompletableFuture whenComplete(BiConsumer biConsumer) throws ExecutionException, InterruptedException {
        g(biConsumer, e);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
    public /* bridge */ /* synthetic */ CompletableFuture whenCompleteAsync(BiConsumer biConsumer, Executor executor) throws ExecutionException, InterruptedException {
        g(biConsumer, executor);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
    public CompletionStage thenApplyAsync(Function function, Executor executor) {
        return new a(this, function, executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
    public CompletionStage thenCombine(CompletionStage completionStage, BiFunction biFunction) {
        return new C0328b(this, completionStage, biFunction);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
    public CompletionStage thenComposeAsync(Function function, Executor executor) {
        return new c(this, function, executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
    public CompletionStage whenComplete(BiConsumer biConsumer) throws ExecutionException, InterruptedException {
        g(biConsumer, e);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.CompletionStage
    public /* bridge */ /* synthetic */ CompletionStage whenCompleteAsync(BiConsumer biConsumer, Executor executor) throws ExecutionException, InterruptedException {
        g(biConsumer, executor);
        return this;
    }
}
