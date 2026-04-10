package lc;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes5.dex */
public final class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.xiaomi.continuity.netbus.d f23874a;

    public z(com.xiaomi.continuity.netbus.d dVar) {
        this.f23874a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.xiaomi.continuity.netbus.d dVar = this.f23874a;
        ReentrantLock reentrantLock = dVar.f18669f.f18674a;
        reentrantLock.lock();
        try {
            try {
                if (dVar.d() != null) {
                    dVar.f18667a.unbindService(dVar.f18671h);
                    dVar.e(null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
