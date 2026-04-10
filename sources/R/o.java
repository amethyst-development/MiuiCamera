package R;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f8127a;

    public o(n nVar) {
        this.f8127a = nVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        com.xiaomi.camera.cta.requester.c.e(this.f8127a);
    }
}
