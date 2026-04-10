package Uh;

import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Wh.b f8832a;
    public Vh.b b;

    @Override // Uh.a
    public final void a(String str, long j10, String str2, long j11, Th.a aVar) {
        c(str, j10, str2, j11, aVar, null, null);
    }

    @Override // Uh.a
    public final void b(String str, long j10, String str2, long j11, Th.a aVar, String str3, Throwable th2) {
        c(str, j10, str2, j11, aVar, str3, th2);
    }

    public final void c(String str, long j10, String str2, long j11, Th.a aVar, String str3, Throwable th2) {
        Wh.b bVar = this.f8832a;
        if (bVar == null) {
            Log.e("FileAppender", "Fail to append log for formatter is null");
            return;
        }
        Vh.b bVar2 = this.b;
        if (bVar2 == null) {
            Log.e("FileAppender", "Fail to append log for FileManager is null");
            return;
        }
        if (str3 == null) {
            String strB = bVar.b(str, str2, j11, aVar, null, null);
            synchronized (bVar2) {
                bVar2.a();
                bVar2.d(strB);
            }
            return;
        }
        String strB2 = bVar.b(str, str2, j11, aVar, str3, th2);
        synchronized (bVar2) {
            bVar2.a();
            bVar2.d(strB2);
        }
    }
}
