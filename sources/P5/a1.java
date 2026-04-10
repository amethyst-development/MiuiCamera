package P5;

import e6.l;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6989a = -1;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6990c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6991f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f6992g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6993h;

    public static final class a {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public byte[] f6994A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public boolean f6995B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public boolean f6996C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public boolean f6997D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public int f6998E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public boolean f6999F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public int f7000G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public boolean f7001H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public boolean f7002I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public byte[] f7003J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public e6.t f7004K;
        public int[] L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public l.a f7005M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public boolean f7006N;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public long f7008P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public boolean f7009Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public long f7010R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public long f7011S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public C0087a f7012T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public boolean f7013U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public boolean f7014V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public int f7015W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public ArrayList f7016X;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f7017a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7018c;
        public int d;
        public boolean e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public v9.d f7019f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f7020g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f7021h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f7022i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f7024k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f7025l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f7026m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f7027n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f7028o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f7029p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int[] f7030q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f7031r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f7032s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public boolean f7033t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int[] f7034u;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f7037x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f7038y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f7039z;
        public int b = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f7023j = -1;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f7035v = -1;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f7036w = -1;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public String f7007O = "";

        /* JADX INFO: renamed from: P5.a1$a$a, reason: collision with other inner class name */
        public static final class C0087a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f7040a;
            public boolean b;
        }
    }

    public a1(a aVar) {
        this.f6992g = aVar;
    }

    public final boolean a() {
        return this.f6992g.f7019f.d() == 2 || this.f6992g.f7019f.d() == 3;
    }

    public final a b() {
        if (this.f6992g == null) {
            this.f6992g = new a();
        }
        return this.f6992g;
    }

    public final boolean c() {
        return this.f6989a == 3 && (this.f6992g.f7019f.d() == 2 || this.f6992g.f7019f.d() == 3);
    }
}
