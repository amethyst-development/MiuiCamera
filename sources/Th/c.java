package Th;

import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8718a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CopyOnWriteArrayList<Uh.a> f8719c;

    public final void a(a aVar, long j10, String str, String str2, Throwable th2) {
        if (aVar.compareTo(this.b) >= 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (Uh.a aVar2 : this.f8719c) {
                if (str2 == null) {
                    aVar2.a(this.f8718a, j10, str, jCurrentTimeMillis, aVar);
                } else {
                    aVar2.b(this.f8718a, j10, str, jCurrentTimeMillis, aVar, str2, th2);
                }
            }
        }
    }
}
