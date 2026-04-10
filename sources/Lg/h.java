package Lg;

import Eg.J;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f5010c;

    public h(Runnable runnable, long j10, boolean z4) {
        super(j10, z4);
        this.f5010c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5010c.run();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Task[");
        Runnable runnable = this.f5010c;
        sb2.append(runnable.getClass().getSimpleName());
        sb2.append('@');
        sb2.append(J.c(runnable));
        sb2.append(", ");
        sb2.append(this.f5009a);
        sb2.append(", ");
        return androidx.appcompat.widget.a.h(sb2, this.b ? "Blocking" : "Non-blocking", ']');
    }
}
