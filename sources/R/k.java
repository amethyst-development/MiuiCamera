package R;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f8119a;

    public k(j jVar) {
        this.f8119a = jVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        com.xiaomi.camera.cta.requester.c.e(this.f8119a);
    }
}
