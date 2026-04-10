package R;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f8123a;

    public m(l lVar) {
        this.f8123a = lVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        com.xiaomi.camera.cta.requester.c.e(this.f8123a);
    }
}
