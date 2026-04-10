package gd;

import A.E2;
import com.xiaomi.Video2GifEditer.EffectType;
import rb.e;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22236a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22237c;

    public /* synthetic */ f(Object obj, boolean z4, int i10) {
        this.f22236a = i10;
        this.f22237c = obj;
        this.b = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22236a) {
            case 0:
                g gVar = (g) this.f22237c;
                if (this.b) {
                    gVar.f22256p |= 4;
                    long jB = g.b(EffectType.ReverseFilter);
                    gVar.f22254n = jB;
                    if (jB != 0) {
                        gVar.a(jB, gVar.f22252l);
                    }
                } else {
                    gVar.f22256p &= -5;
                    long j10 = gVar.f22254n;
                    if (j10 != 0) {
                        gVar.j(j10, gVar.f22252l);
                        gVar.f22254n = 0L;
                    }
                }
                gVar.f22264y.post(new E2(gVar, 27));
                return;
            default:
                e.f fVar = (e.f) this.f22237c;
                boolean z4 = this.b;
                synchronized (rb.e.this.f27929m) {
                    try {
                        for (rb.f fVar2 : rb.e.this.f27929m) {
                            if (fVar2 != null) {
                                fVar2.onDiscoveryResult(z4);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }
}
