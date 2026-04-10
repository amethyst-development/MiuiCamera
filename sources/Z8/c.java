package Z8;

import java.security.SecureRandom;
import k9.C2841a;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f10500a;

    public c(d dVar) {
        this.f10500a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar;
        synchronized (d.class) {
            try {
                d dVar2 = this.f10500a;
                SecureRandom secureRandom = dVar2.f10507j;
                int iA = (int) dVar2.a("cloud_config_interval");
                dVar2.f10505h = iA;
                if (iA <= 0) {
                    dVar2.f10505h = secureRandom.nextInt(60) + 60;
                }
                d dVar3 = this.f10500a;
                long jC = d.c(dVar3, dVar3.f10505h);
                C2841a.b("CloudControlManager", "mRequestInterval : " + this.f10500a.f10505h + " min");
                if (jC > 0) {
                    dVar = this.f10500a;
                } else {
                    d.d(this.f10500a);
                    dVar = this.f10500a;
                    jC = d.c(dVar, dVar.f10505h);
                }
                d.b(dVar, jC);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
