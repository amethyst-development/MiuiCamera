package Xb;

import android.os.Looper;

/* JADX INFO: loaded from: classes5.dex */
public final class G {

    public static class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public T f10115a;
    }

    public static void a() {
        if (c()) {
            return;
        }
        throw new IllegalStateException("Expected to be called in the main thread but was " + Thread.currentThread().getName());
    }

    public static void b() {
        if (c()) {
            throw new IllegalStateException("Expected to be called in the worker thread but was main");
        }
    }

    public static boolean c() {
        return Looper.myLooper() == Looper.getMainLooper();
    }
}
