package s7;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: s7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3319a<V> extends FutureTask<V> {

    /* JADX INFO: renamed from: s7.a$a, reason: collision with other inner class name */
    public class CallableC0400a implements Callable<V> {
        @Override // java.util.concurrent.Callable
        public final V call() throws Exception {
            throw new IllegalStateException("this should never be called");
        }
    }

    public C3319a() {
        super(new CallableC0400a());
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public final V get() {
        try {
            return (V) super.get();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // java.util.concurrent.FutureTask
    public final void set(V v2) {
        super.set(v2);
    }
}
