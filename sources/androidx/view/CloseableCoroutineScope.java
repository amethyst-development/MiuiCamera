package androidx.view;

import A.C0535a3;
import Eg.F;
import af.InterfaceC1191h;
import java.io.Closeable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/lifecycle/CloseableCoroutineScope;", "Ljava/io/Closeable;", "LEg/F;", "Laf/h;", "context", "<init>", "(Laf/h;)V", "LWe/s;", "close", "()V", "coroutineContext", "Laf/h;", "getCoroutineContext", "()Laf/h;", "lifecycle-viewmodel-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CloseableCoroutineScope implements Closeable, F {
    private final InterfaceC1191h coroutineContext;

    public CloseableCoroutineScope(InterfaceC1191h interfaceC1191h) {
        this.coroutineContext = interfaceC1191h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C0535a3.a(getCoroutineContext());
    }

    @Override // Eg.F
    public InterfaceC1191h getCoroutineContext() {
        return this.coroutineContext;
    }
}
