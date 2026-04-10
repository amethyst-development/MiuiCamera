package Oa;

import La.c;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c implements Callable<Long> {

    public static class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CountDownLatch f6173a = new CountDownLatch(1);
        public Long b;

        public a() {
            this.b = null;
            this.b = 0L;
        }
    }

    public boolean a(c.C0068c c0068c) {
        return false;
    }

    public abstract long b();

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final Long call() throws Exception {
        return Long.valueOf(b());
    }
}
