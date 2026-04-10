package m;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public final class s<T> {
    public static final ExecutorService e = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f23990a;
    public final LinkedHashSet b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f23991c;

    @Nullable
    public volatile q<T> d;

    public class a extends FutureTask<q<T>> {
        public a(Callable<q<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            s sVar = s.this;
            if (isCancelled()) {
                return;
            }
            try {
                sVar.c(get());
            } catch (InterruptedException | ExecutionException e) {
                sVar.c(new q<>(e));
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public s() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public s(Callable<q<T>> callable) {
        this.f23990a = new LinkedHashSet(1);
        this.b = new LinkedHashSet(1);
        this.f23991c = new Handler(Looper.getMainLooper());
        this.d = null;
        e.execute(new a(callable));
    }

    public final synchronized void a(n nVar) {
        try {
            if (this.d != null && this.d.b != null) {
                nVar.onResult(this.d.b);
            }
            this.b.add(nVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(n nVar) {
        try {
            if (this.d != null && this.d.f23988a != null) {
                nVar.onResult(this.d.f23988a);
            }
            this.f23990a.add(nVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void c(@Nullable q<T> qVar) {
        if (this.d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.d = qVar;
        this.f23991c.post(new r(this));
    }
}
