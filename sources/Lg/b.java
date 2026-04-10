package Lg;

import Eg.AbstractC0838h0;
import Eg.C;
import Jg.w;
import af.C1192i;
import af.InterfaceC1191h;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends AbstractC0838h0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f5006a = new b();
    public static final C b;

    static {
        j jVar = j.f5014a;
        int i10 = w.f4125a;
        if (64 >= i10) {
            i10 = 64;
        }
        b = C.limitedParallelism$default(jVar, bc.f.r("kotlinx.coroutines.io.parallelism", i10, 0, 0, 12), null, 2, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // Eg.C
    public final void dispatch(InterfaceC1191h interfaceC1191h, Runnable runnable) {
        b.dispatch(interfaceC1191h, runnable);
    }

    @Override // Eg.C
    public final void dispatchYield(InterfaceC1191h interfaceC1191h, Runnable runnable) {
        b.dispatchYield(interfaceC1191h, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        dispatch(C1192i.f10857a, runnable);
    }

    @Override // Eg.C
    public final C limitedParallelism(int i10, String str) {
        return j.f5014a.limitedParallelism(i10, str);
    }

    @Override // Eg.C
    public final String toString() {
        return "Dispatchers.IO";
    }
}
