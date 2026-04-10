package L6;

import b7.C1359e;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements Serializable {
    public static final X6.q[] d = new X6.q[0];
    public static final X6.g[] e = new X6.g[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X6.q[] f4798a;
    public final X6.q[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X6.g[] f4799c;

    public r(X6.q[] qVarArr, X6.q[] qVarArr2, X6.g[] gVarArr) {
        X6.q[] qVarArr3 = d;
        this.f4798a = qVarArr == null ? qVarArr3 : qVarArr;
        this.b = qVarArr2 == null ? qVarArr3 : qVarArr2;
        this.f4799c = gVarArr == null ? e : gVarArr;
    }

    public final boolean a() {
        return this.f4799c.length > 0;
    }

    public final C1359e b() {
        return new C1359e(this.f4799c);
    }
}
