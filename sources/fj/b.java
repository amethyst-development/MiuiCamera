package fj;

import J6.l;
import W6.s;
import g9.C2639a;
import java.io.Serializable;
import java.util.HashMap;
import k9.C2841a;
import l9.C2895a;
import z6.C3749j;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22189a;
    public Serializable b;

    public void a(String str, String str2) {
        synchronized (this) {
            ((s) ((s) this.b).A("env")).F(str, str2);
        }
    }

    public void b(C2895a c2895a) {
        W6.a aVarJ;
        synchronized (this) {
            try {
                l lVarA = ((s) this.b).A("data");
                lVarA.getClass();
                if (lVarA instanceof W6.a) {
                    aVarJ = (W6.a) ((s) this.b).A("data");
                } else {
                    aVarJ = C2639a.f22223a.j();
                    ((s) this.b).I("data", aVarJ);
                }
                aVarJ.D(c2895a.f23836a);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void c() {
        synchronized (this) {
            try {
                l lVarA = ((s) this.b).A("data");
                lVarA.getClass();
                if (lVarA instanceof W6.a) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int d() {
        int size;
        synchronized (this) {
            try {
                l lVarA = ((s) this.b).A("data");
                lVarA.getClass();
                size = lVarA instanceof W6.a ? ((s) this.b).A("data").size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return size;
    }

    public String toString() {
        String string;
        switch (this.f22189a) {
            case 1:
                synchronized (this) {
                    try {
                        try {
                            string = C2639a.d((s) this.b);
                        } catch (C3749j e) {
                            C2841a.d("TrackInfo", C2841a.e(e));
                            string = super.toString();
                        }
                    } finally {
                    }
                }
                return string;
            default:
                return super.toString();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public b(Ja.b bVar) {
        this.f22189a = 0;
        this.b = new HashMap();
    }
}
