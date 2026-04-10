package L6;

import M6.y;
import O6.D;
import b7.C1359e;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final M6.p[] f4779f = new M6.p[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final M6.g[] f4780g = new M6.g[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Cc.b[] f4781h = new Cc.b[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final y[] f4782i = new y[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final M6.q[] f4783j = {new D()};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M6.p[] f4784a;
    public final M6.q[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M6.g[] f4785c;
    public final Cc.b[] d;
    public final y[] e;

    public k(M6.p[] pVarArr, M6.q[] qVarArr, M6.g[] gVarArr, Cc.b[] bVarArr, y[] yVarArr) {
        this.f4784a = pVarArr == null ? f4779f : pVarArr;
        this.b = qVarArr == null ? f4783j : qVarArr;
        this.f4785c = gVarArr == null ? f4780g : gVarArr;
        this.d = bVarArr == null ? f4781h : bVarArr;
        this.e = yVarArr == null ? f4782i : yVarArr;
    }

    public final C1359e a() {
        return new C1359e(this.f4785c);
    }

    public final C1359e b() {
        return new C1359e(this.f4784a);
    }

    public final boolean c() {
        return this.f4785c.length > 0;
    }
}
