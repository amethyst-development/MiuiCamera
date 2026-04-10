package Vf;

import Vf.k;
import Vf.n;
import Vf.o;
import bg.AbstractC1376a;
import bg.AbstractC1377b;
import bg.AbstractC1378c;
import bg.AbstractC1383h;
import bg.C1379d;
import bg.C1380e;
import bg.C1381f;
import bg.C1385j;
import bg.C1397v;
import bg.InterfaceC1391p;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends AbstractC1383h.c<l> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final l f9249j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f9250k = new a();
    public final AbstractC1378c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9251c;
    public o d;
    public n e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f9252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<Vf.b> f9253g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f9254h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9255i;

    public static class a extends AbstractC1377b<l> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new l(c1379d, c1381f);
        }
    }

    public static final class b extends AbstractC1383h.b<l, b> {
        public int d;
        public o e = o.e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public n f9256f = n.e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public k f9257g = k.f9237k;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public List<Vf.b> f9258h = Collections.emptyList();

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            l lVarK = k();
            if (lVarK.isInitialized()) {
                return lVarK;
            }
            throw new C1397v();
        }

        @Override // bg.AbstractC1383h.a
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.l(k());
            return bVar;
        }

        @Override // bg.AbstractC1383h.a
        /* JADX INFO: renamed from: d */
        public final AbstractC1383h.a clone() {
            b bVar = new b();
            bVar.l(k());
            return bVar;
        }

        @Override // bg.AbstractC1383h.a
        public final /* bridge */ /* synthetic */ AbstractC1383h.a e(AbstractC1383h abstractC1383h) {
            l((l) abstractC1383h);
            return this;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        public final l k() {
            l lVar = new l(this);
            int i10 = this.d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            lVar.d = this.e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            lVar.e = this.f9256f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            lVar.f9252f = this.f9257g;
            if ((i10 & 8) == 8) {
                this.f9258h = Collections.unmodifiableList(this.f9258h);
                this.d &= -9;
            }
            lVar.f9253g = this.f9258h;
            lVar.f9251c = i11;
            return lVar;
        }

        public final void l(l lVar) {
            k kVar;
            n nVar;
            o oVar;
            if (lVar == l.f9249j) {
                return;
            }
            if ((lVar.f9251c & 1) == 1) {
                o oVar2 = lVar.d;
                if ((this.d & 1) != 1 || (oVar = this.e) == o.e) {
                    this.e = oVar2;
                } else {
                    o.b bVar = new o.b();
                    bVar.k(oVar);
                    bVar.k(oVar2);
                    this.e = bVar.g();
                }
                this.d |= 1;
            }
            if ((lVar.f9251c & 2) == 2) {
                n nVar2 = lVar.e;
                if ((this.d & 2) != 2 || (nVar = this.f9256f) == n.e) {
                    this.f9256f = nVar2;
                } else {
                    n.b bVar2 = new n.b();
                    bVar2.k(nVar);
                    bVar2.k(nVar2);
                    this.f9256f = bVar2.g();
                }
                this.d |= 2;
            }
            if ((lVar.f9251c & 4) == 4) {
                k kVar2 = lVar.f9252f;
                if ((this.d & 4) != 4 || (kVar = this.f9257g) == k.f9237k) {
                    this.f9257g = kVar2;
                } else {
                    k.b bVar3 = new k.b();
                    bVar3.l(kVar);
                    bVar3.l(kVar2);
                    this.f9257g = bVar3.k();
                }
                this.d |= 4;
            }
            if (!lVar.f9253g.isEmpty()) {
                if (this.f9258h.isEmpty()) {
                    this.f9258h = lVar.f9253g;
                    this.d &= -9;
                } else {
                    if ((this.d & 8) != 8) {
                        this.f9258h = new ArrayList(this.f9258h);
                        this.d |= 8;
                    }
                    this.f9258h.addAll(lVar.f9253g);
                }
            }
            g(lVar);
            this.f11517a = this.f11517a.c(lVar.b);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m(C1379d c1379d, C1381f c1381f) throws Throwable {
            l lVar = null;
            try {
                try {
                    l.f9250k.getClass();
                    l(new l(c1379d, c1381f));
                } catch (C1385j e) {
                    l lVar2 = (l) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        lVar = lVar2;
                        if (lVar != null) {
                            l(lVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (lVar != null) {
                }
                throw th;
            }
        }
    }

    static {
        l lVar = new l(0);
        f9249j = lVar;
        lVar.d = o.e;
        lVar.e = n.e;
        lVar.f9252f = k.f9237k;
        lVar.f9253g = Collections.emptyList();
    }

    public l() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public l(b bVar) {
        super(bVar);
        this.f9254h = (byte) -1;
        this.f9255i = -1;
        this.b = bVar.f11517a;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        AbstractC1383h.c.a aVar = new AbstractC1383h.c.a(this);
        if ((this.f9251c & 1) == 1) {
            c1380e.o(1, this.d);
        }
        if ((this.f9251c & 2) == 2) {
            c1380e.o(2, this.e);
        }
        if ((this.f9251c & 4) == 4) {
            c1380e.o(3, this.f9252f);
        }
        for (int i10 = 0; i10 < this.f9253g.size(); i10++) {
            c1380e.o(4, this.f9253g.get(i10));
        }
        aVar.a(200, c1380e);
        c1380e.r(this.b);
    }

    @Override // bg.InterfaceC1392q
    public final InterfaceC1391p getDefaultInstanceForType() {
        return f9249j;
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.f9255i;
        if (i10 != -1) {
            return i10;
        }
        int iD = (this.f9251c & 1) == 1 ? C1380e.d(1, this.d) : 0;
        if ((this.f9251c & 2) == 2) {
            iD += C1380e.d(2, this.e);
        }
        if ((this.f9251c & 4) == 4) {
            iD += C1380e.d(3, this.f9252f);
        }
        for (int i11 = 0; i11 < this.f9253g.size(); i11++) {
            iD += C1380e.d(4, this.f9253g.get(i11));
        }
        int size = this.b.size() + e() + iD;
        this.f9255i = size;
        return size;
    }

    @Override // bg.InterfaceC1392q
    public final boolean isInitialized() {
        byte b4 = this.f9254h;
        if (b4 == 1) {
            return true;
        }
        if (b4 == 0) {
            return false;
        }
        if ((this.f9251c & 2) == 2 && !this.e.isInitialized()) {
            this.f9254h = (byte) 0;
            return false;
        }
        if ((this.f9251c & 4) == 4 && !this.f9252f.isInitialized()) {
            this.f9254h = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f9253g.size(); i10++) {
            if (!this.f9253g.get(i10).isInitialized()) {
                this.f9254h = (byte) 0;
                return false;
            }
        }
        if (d()) {
            this.f9254h = (byte) 1;
            return true;
        }
        this.f9254h = (byte) 0;
        return false;
    }

    @Override // bg.InterfaceC1391p
    public final InterfaceC1391p.a newBuilderForType() {
        return new b();
    }

    @Override // bg.InterfaceC1391p
    public final InterfaceC1391p.a toBuilder() {
        b bVar = new b();
        bVar.l(this);
        return bVar;
    }

    public l(int i10) {
        this.f9254h = (byte) -1;
        this.f9255i = -1;
        this.b = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:93:0x0026 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:99:0x0026 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public l(C1379d c1379d, C1381f c1381f) throws C1385j {
        this.f9254h = (byte) -1;
        this.f9255i = -1;
        this.d = o.e;
        this.e = n.e;
        this.f9252f = k.f9237k;
        this.f9253g = Collections.emptyList();
        AbstractC1378c.b bVar = new AbstractC1378c.b();
        C1380e c1380eJ = C1380e.j(bVar, 1);
        boolean z4 = false;
        char c6 = 0;
        while (!z4) {
            try {
                try {
                    int iN = c1379d.n();
                    if (iN != 0) {
                        k.b bVar2 = null;
                        o.b bVar3 = null;
                        n.b bVar4 = null;
                        if (iN == 10) {
                            if ((this.f9251c & 1) == 1) {
                                o oVar = this.d;
                                oVar.getClass();
                                bVar3 = new o.b();
                                bVar3.k(oVar);
                            }
                            o oVar2 = (o) c1379d.g(o.f9303f, c1381f);
                            this.d = oVar2;
                            if (bVar3 != null) {
                                bVar3.k(oVar2);
                                this.d = bVar3.g();
                            }
                            this.f9251c |= 1;
                        } else if (iN == 18) {
                            if ((this.f9251c & 2) == 2) {
                                n nVar = this.e;
                                nVar.getClass();
                                bVar4 = new n.b();
                                bVar4.k(nVar);
                            }
                            n nVar2 = (n) c1379d.g(n.f9290f, c1381f);
                            this.e = nVar2;
                            if (bVar4 != null) {
                                bVar4.k(nVar2);
                                this.e = bVar4.g();
                            }
                            this.f9251c |= 2;
                        } else if (iN == 26) {
                            if ((this.f9251c & 4) == 4) {
                                k kVar = this.f9252f;
                                kVar.getClass();
                                bVar2 = new k.b();
                                bVar2.l(kVar);
                            }
                            k kVar2 = (k) c1379d.g(k.f9238l, c1381f);
                            this.f9252f = kVar2;
                            if (bVar2 != null) {
                                bVar2.l(kVar2);
                                this.f9252f = bVar2.k();
                            }
                            this.f9251c |= 4;
                        } else if (iN != 34) {
                            if (!j(c1379d, c1380eJ, c1381f, iN)) {
                            }
                        } else {
                            int i10 = (c6 == true ? 1 : 0) & '\b';
                            c6 = c6;
                            if (i10 != 8) {
                                this.f9253g = new ArrayList();
                                c6 = '\b';
                            }
                            this.f9253g.add((Vf.b) c1379d.g(Vf.b.f9099i0, c1381f));
                        }
                    }
                    z4 = true;
                } catch (Throwable th2) {
                    if (((c6 == true ? 1 : 0) & '\b') == 8) {
                        this.f9253g = Collections.unmodifiableList(this.f9253g);
                    }
                    try {
                        c1380eJ.i();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.b = bVar.c();
                        throw th3;
                    }
                    this.b = bVar.c();
                    i();
                    throw th2;
                }
            } catch (C1385j e) {
                e.f11526a = this;
                throw e;
            } catch (IOException e2) {
                C1385j c1385j = new C1385j(e2.getMessage());
                c1385j.f11526a = this;
                throw c1385j;
            }
        }
        if (((c6 == true ? 1 : 0) & '\b') == 8) {
            this.f9253g = Collections.unmodifiableList(this.f9253g);
        }
        try {
            c1380eJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.b = bVar.c();
            throw th4;
        }
        this.b = bVar.c();
        i();
    }
}
