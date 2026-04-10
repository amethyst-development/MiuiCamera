package vj;

import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class r {
    public static final r b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Constructor<MethodHandles.Lookup> f29727a;

    public static final class a extends r {

        /* JADX INFO: renamed from: vj.r$a$a, reason: collision with other inner class name */
        public static final class ExecutorC0433a implements Executor {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Handler f29728a = new Handler(Looper.getMainLooper());

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.f29728a.post(runnable);
            }
        }

        @Override // vj.r
        public final Executor a() {
            return new ExecutorC0433a();
        }
    }

    static {
        b = "Dalvik".equals(System.getProperty("java.vm.name")) ? new a() : new r();
    }

    public r() {
        Constructor<MethodHandles.Lookup> declaredConstructor = null;
        try {
            declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
        } catch (NoClassDefFoundError | NoSuchMethodException unused) {
        }
        this.f29727a = declaredConstructor;
    }

    @Nullable
    public Executor a() {
        return null;
    }
}
