package re;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import ie.C2772a;
import ie.C2773b;
import java.io.IOException;
import java.io.InputStream;
import ne.C3038b;
import oe.f;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f27960a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qe.e f27961c;
    public final int d;
    public final C2772a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3038b f27962f = C2773b.a().b;

    public b(int i10, @NonNull InputStream inputStream, @NonNull qe.e eVar, C2772a c2772a) {
        this.d = i10;
        this.f27960a = inputStream;
        this.b = new byte[c2772a.f22742f];
        this.f27961c = eVar;
        this.e = c2772a;
    }

    @Override // re.d
    public final long a(f fVar) throws IOException {
        if (fVar.d.c()) {
            throw pe.c.f27480a;
        }
        C2773b.a().f22771g.c(fVar.b);
        int i10 = this.f27960a.read(this.b);
        if (i10 == -1) {
            return i10;
        }
        qe.e eVar = this.f27961c;
        int i11 = this.d;
        byte[] bArr = this.b;
        synchronized (eVar) {
            if (!eVar.e) {
                eVar.f(i11).a(bArr, i10);
                long j10 = i10;
                eVar.f27729c.addAndGet(j10);
                eVar.b.get(i11).addAndGet(j10);
                IOException iOException = eVar.f27743s;
                if (iOException != null) {
                    throw iOException;
                }
                if (eVar.f27738n == null) {
                    synchronized (eVar.f27741q) {
                        try {
                            if (eVar.f27738n == null) {
                                eVar.f27738n = qe.e.f27727y.submit(eVar.f27741q);
                            }
                        } finally {
                        }
                    }
                }
            }
        }
        long j11 = i10;
        fVar.f27248k += j11;
        C3038b c3038b = this.f27962f;
        C2772a c2772a = this.e;
        c3038b.getClass();
        long j12 = c2772a.f22748l;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (j12 <= 0 || jUptimeMillis - c2772a.f22750n.get() >= j12) {
            fVar.a();
        }
        return j11;
    }
}
