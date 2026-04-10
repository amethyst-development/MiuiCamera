package l9;

import J6.l;
import W6.s;
import fj.b;
import g9.C2639a;
import k9.C2841a;

/* JADX INFO: renamed from: l9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2895a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f23836a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23837c;

    public C2895a(b bVar) {
        this.b = bVar;
        s sVarK = C2639a.f22223a.k();
        this.f23836a = sVarK;
        sVarK.F("type", "client.perf.log.keep-alive");
    }

    public final void a() {
        C2841a.b("TrackData", "finishTrack:mFinished=" + this.f23837c);
        synchronized (this) {
            try {
                if (!this.f23837c) {
                    this.f23837c = true;
                    this.b.b(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final long b(String str) {
        synchronized (this) {
            try {
                l lVarA = this.f23836a.A("timestamps");
                lVarA.getClass();
                if (!(lVarA instanceof s)) {
                    return 0L;
                }
                return ((s) this.f23836a.A("timestamps")).A(str).j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(String str, int i10) {
        synchronized (this) {
            this.f23836a.D(i10, str);
        }
    }

    public final void d(String str, String str2) {
        synchronized (this) {
            this.f23836a.F(str, str2);
        }
    }

    public final void e(long j10, String str) {
        s sVarK;
        synchronized (this) {
            try {
                l lVarA = this.f23836a.A("timestamps");
                lVarA.getClass();
                if (lVarA instanceof s) {
                    sVarK = (s) this.f23836a.A("timestamps");
                } else {
                    sVarK = C2639a.f22223a.k();
                    this.f23836a.I("timestamps", sVarK);
                }
                sVarK.E(j10, str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String toString() {
        String string;
        synchronized (this) {
            string = this.b.toString();
        }
        return string;
    }
}
