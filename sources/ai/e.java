package ai;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1205c f10921a;

    public e(C1205c c1205c) {
        this.f10921a = c1205c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1205c c1205c = this.f10921a;
        if (!c1205c.f10913o.isRunning()) {
            c1205c.f10913o.start();
        }
        if (c1205c.f10914p.isRunning()) {
            return;
        }
        c1205c.f10914p.start();
    }
}
