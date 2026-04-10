package N6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements M6.r, Serializable {
    public static final q b = new q(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f5661c = new q(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5662a;

    public q(Object obj) {
        this.f5662a = obj;
    }

    public static boolean a(M6.r rVar) {
        return rVar == b;
    }

    @Override // M6.r
    public final Object d(J6.g gVar) {
        return this.f5662a;
    }
}
