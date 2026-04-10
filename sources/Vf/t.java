package Vf;

import Vf.p;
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

/* JADX INFO: loaded from: classes6.dex */
public final class t extends AbstractC1383h.c<t> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final t f9390l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f9391m = new a();
    public final AbstractC1378c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9392c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p f9393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p f9395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9396i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f9397j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9398k;

    public static class a extends AbstractC1377b<t> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new t(c1379d, c1381f);
        }
    }

    public static final class b extends AbstractC1383h.b<t, b> {
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f9399f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public p f9400g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f9401h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public p f9402i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f9403j;

        public b() {
            p pVar = p.f9307t;
            this.f9400g = pVar;
            this.f9402i = pVar;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            t tVarK = k();
            if (tVarK.isInitialized()) {
                return tVarK;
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
            l((t) abstractC1383h);
            return this;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        public final t k() {
            t tVar = new t(this);
            int i10 = this.d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            tVar.d = this.e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            tVar.e = this.f9399f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            tVar.f9393f = this.f9400g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            tVar.f9394g = this.f9401h;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            tVar.f9395h = this.f9402i;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            tVar.f9396i = this.f9403j;
            tVar.f9392c = i11;
            return tVar;
        }

        public final void l(t tVar) {
            p pVar;
            p pVar2;
            if (tVar == t.f9390l) {
                return;
            }
            int i10 = tVar.f9392c;
            if ((i10 & 1) == 1) {
                int i11 = tVar.d;
                this.d = 1 | this.d;
                this.e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = tVar.e;
                this.d = 2 | this.d;
                this.f9399f = i12;
            }
            if ((i10 & 4) == 4) {
                p pVar3 = tVar.f9393f;
                if ((this.d & 4) != 4 || (pVar2 = this.f9400g) == p.f9307t) {
                    this.f9400g = pVar3;
                } else {
                    p.c cVarN = p.n(pVar2);
                    cVarN.l(pVar3);
                    this.f9400g = cVarN.k();
                }
                this.d |= 4;
            }
            int i13 = tVar.f9392c;
            if ((i13 & 8) == 8) {
                int i14 = tVar.f9394g;
                this.d = 8 | this.d;
                this.f9401h = i14;
            }
            if ((i13 & 16) == 16) {
                p pVar4 = tVar.f9395h;
                if ((this.d & 16) != 16 || (pVar = this.f9402i) == p.f9307t) {
                    this.f9402i = pVar4;
                } else {
                    p.c cVarN2 = p.n(pVar);
                    cVarN2.l(pVar4);
                    this.f9402i = cVarN2.k();
                }
                this.d |= 16;
            }
            if ((tVar.f9392c & 32) == 32) {
                int i15 = tVar.f9396i;
                this.d = 32 | this.d;
                this.f9403j = i15;
            }
            g(tVar);
            this.f11517a = this.f11517a.c(tVar.b);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m(C1379d c1379d, C1381f c1381f) throws Throwable {
            t tVar = null;
            try {
                try {
                    t.f9391m.getClass();
                    l(new t(c1379d, c1381f));
                } catch (C1385j e) {
                    t tVar2 = (t) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        tVar = tVar2;
                        if (tVar != null) {
                            l(tVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (tVar != null) {
                }
                throw th;
            }
        }
    }

    static {
        t tVar = new t(0);
        f9390l = tVar;
        tVar.d = 0;
        tVar.e = 0;
        p pVar = p.f9307t;
        tVar.f9393f = pVar;
        tVar.f9394g = 0;
        tVar.f9395h = pVar;
        tVar.f9396i = 0;
    }

    public t() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public t(b bVar) {
        super(bVar);
        this.f9397j = (byte) -1;
        this.f9398k = -1;
        this.b = bVar.f11517a;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        AbstractC1383h.c.a aVar = new AbstractC1383h.c.a(this);
        if ((this.f9392c & 1) == 1) {
            c1380e.m(1, this.d);
        }
        if ((this.f9392c & 2) == 2) {
            c1380e.m(2, this.e);
        }
        if ((this.f9392c & 4) == 4) {
            c1380e.o(3, this.f9393f);
        }
        if ((this.f9392c & 16) == 16) {
            c1380e.o(4, this.f9395h);
        }
        if ((this.f9392c & 8) == 8) {
            c1380e.m(5, this.f9394g);
        }
        if ((this.f9392c & 32) == 32) {
            c1380e.m(6, this.f9396i);
        }
        aVar.a(200, c1380e);
        c1380e.r(this.b);
    }

    @Override // bg.InterfaceC1392q
    public final InterfaceC1391p getDefaultInstanceForType() {
        return f9390l;
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.f9398k;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f9392c & 1) == 1 ? C1380e.b(1, this.d) : 0;
        if ((this.f9392c & 2) == 2) {
            iB += C1380e.b(2, this.e);
        }
        if ((this.f9392c & 4) == 4) {
            iB += C1380e.d(3, this.f9393f);
        }
        if ((this.f9392c & 16) == 16) {
            iB += C1380e.d(4, this.f9395h);
        }
        if ((this.f9392c & 8) == 8) {
            iB += C1380e.b(5, this.f9394g);
        }
        if ((this.f9392c & 32) == 32) {
            iB += C1380e.b(6, this.f9396i);
        }
        int size = this.b.size() + e() + iB;
        this.f9398k = size;
        return size;
    }

    @Override // bg.InterfaceC1392q
    public final boolean isInitialized() {
        byte b4 = this.f9397j;
        if (b4 == 1) {
            return true;
        }
        if (b4 == 0) {
            return false;
        }
        int i10 = this.f9392c;
        if ((i10 & 2) != 2) {
            this.f9397j = (byte) 0;
            return false;
        }
        if ((i10 & 4) == 4 && !this.f9393f.isInitialized()) {
            this.f9397j = (byte) 0;
            return false;
        }
        if ((this.f9392c & 16) == 16 && !this.f9395h.isInitialized()) {
            this.f9397j = (byte) 0;
            return false;
        }
        if (d()) {
            this.f9397j = (byte) 1;
            return true;
        }
        this.f9397j = (byte) 0;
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

    public t(int i10) {
        this.f9397j = (byte) -1;
        this.f9398k = -1;
        this.b = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public t(C1379d c1379d, C1381f c1381f) throws C1385j {
        this.f9397j = (byte) -1;
        this.f9398k = -1;
        boolean z4 = false;
        this.d = 0;
        this.e = 0;
        p pVar = p.f9307t;
        this.f9393f = pVar;
        this.f9394g = 0;
        this.f9395h = pVar;
        this.f9396i = 0;
        AbstractC1378c.b bVar = new AbstractC1378c.b();
        C1380e c1380eJ = C1380e.j(bVar, 1);
        while (!z4) {
            try {
                try {
                    int iN = c1379d.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.f9392c |= 1;
                            this.d = c1379d.k();
                        } else if (iN != 16) {
                            p.c cVarN = null;
                            if (iN == 26) {
                                if ((this.f9392c & 4) == 4) {
                                    p pVar2 = this.f9393f;
                                    pVar2.getClass();
                                    cVarN = p.n(pVar2);
                                }
                                p pVar3 = (p) c1379d.g(p.f9308u, c1381f);
                                this.f9393f = pVar3;
                                if (cVarN != null) {
                                    cVarN.l(pVar3);
                                    this.f9393f = cVarN.k();
                                }
                                this.f9392c |= 4;
                            } else if (iN == 34) {
                                if ((this.f9392c & 16) == 16) {
                                    p pVar4 = this.f9395h;
                                    pVar4.getClass();
                                    cVarN = p.n(pVar4);
                                }
                                p pVar5 = (p) c1379d.g(p.f9308u, c1381f);
                                this.f9395h = pVar5;
                                if (cVarN != null) {
                                    cVarN.l(pVar5);
                                    this.f9395h = cVarN.k();
                                }
                                this.f9392c |= 16;
                            } else if (iN == 40) {
                                this.f9392c |= 8;
                                this.f9394g = c1379d.k();
                            } else if (iN != 48) {
                                if (!j(c1379d, c1380eJ, c1381f, iN)) {
                                }
                            } else {
                                this.f9392c |= 32;
                                this.f9396i = c1379d.k();
                            }
                        } else {
                            this.f9392c |= 2;
                            this.e = c1379d.k();
                        }
                    }
                    z4 = true;
                } catch (Throwable th2) {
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
