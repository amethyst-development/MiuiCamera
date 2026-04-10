package Vf;

import Vf.p;
import bg.AbstractC1376a;
import bg.AbstractC1377b;
import bg.AbstractC1378c;
import bg.AbstractC1383h;
import bg.C1379d;
import bg.C1380e;
import bg.C1381f;
import bg.C1384i;
import bg.C1385j;
import bg.C1397v;
import bg.InterfaceC1391p;
import bg.InterfaceC1392q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends AbstractC1383h implements InterfaceC1392q {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final g f9187l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f9188m = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1378c f9189a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9190c;
    public int d;
    public c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p f9191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<g> f9193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<g> f9194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f9195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9196k;

    public static class a extends AbstractC1377b<g> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new g(c1379d, c1381f);
        }
    }

    public static final class b extends AbstractC1383h.a<g, b> implements InterfaceC1392q {
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9197c;
        public int d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f9199g;
        public c e = c.TRUE;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p f9198f = p.f9307t;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public List<g> f9200h = Collections.emptyList();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public List<g> f9201i = Collections.emptyList();

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            g gVarG = g();
            if (gVarG.isInitialized()) {
                return gVarG;
            }
            throw new C1397v();
        }

        @Override // bg.AbstractC1383h.a
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.k(g());
            return bVar;
        }

        @Override // bg.AbstractC1383h.a
        /* JADX INFO: renamed from: d */
        public final AbstractC1383h.a clone() {
            b bVar = new b();
            bVar.k(g());
            return bVar;
        }

        @Override // bg.AbstractC1383h.a
        public final /* bridge */ /* synthetic */ AbstractC1383h.a e(AbstractC1383h abstractC1383h) {
            k((g) abstractC1383h);
            return this;
        }

        public final g g() {
            g gVar = new g(this);
            int i10 = this.b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            gVar.f9190c = this.f9197c;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            gVar.d = this.d;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            gVar.e = this.e;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            gVar.f9191f = this.f9198f;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            gVar.f9192g = this.f9199g;
            if ((i10 & 32) == 32) {
                this.f9200h = Collections.unmodifiableList(this.f9200h);
                this.b &= -33;
            }
            gVar.f9193h = this.f9200h;
            if ((this.b & 64) == 64) {
                this.f9201i = Collections.unmodifiableList(this.f9201i);
                this.b &= -65;
            }
            gVar.f9194i = this.f9201i;
            gVar.b = i11;
            return gVar;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        public final void k(g gVar) {
            p pVar;
            if (gVar == g.f9187l) {
                return;
            }
            int i10 = gVar.b;
            if ((i10 & 1) == 1) {
                int i11 = gVar.f9190c;
                this.b = 1 | this.b;
                this.f9197c = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = gVar.d;
                this.b = 2 | this.b;
                this.d = i12;
            }
            if ((i10 & 4) == 4) {
                c cVar = gVar.e;
                cVar.getClass();
                this.b = 4 | this.b;
                this.e = cVar;
            }
            if ((gVar.b & 8) == 8) {
                p pVar2 = gVar.f9191f;
                if ((this.b & 8) != 8 || (pVar = this.f9198f) == p.f9307t) {
                    this.f9198f = pVar2;
                } else {
                    p.c cVarN = p.n(pVar);
                    cVarN.l(pVar2);
                    this.f9198f = cVarN.k();
                }
                this.b |= 8;
            }
            if ((gVar.b & 16) == 16) {
                int i13 = gVar.f9192g;
                this.b = 16 | this.b;
                this.f9199g = i13;
            }
            if (!gVar.f9193h.isEmpty()) {
                if (this.f9200h.isEmpty()) {
                    this.f9200h = gVar.f9193h;
                    this.b &= -33;
                } else {
                    if ((this.b & 32) != 32) {
                        this.f9200h = new ArrayList(this.f9200h);
                        this.b |= 32;
                    }
                    this.f9200h.addAll(gVar.f9193h);
                }
            }
            if (!gVar.f9194i.isEmpty()) {
                if (this.f9201i.isEmpty()) {
                    this.f9201i = gVar.f9194i;
                    this.b &= -65;
                } else {
                    if ((this.b & 64) != 64) {
                        this.f9201i = new ArrayList(this.f9201i);
                        this.b |= 64;
                    }
                    this.f9201i.addAll(gVar.f9194i);
                }
            }
            this.f11517a = this.f11517a.c(gVar.f9189a);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
            g gVar = null;
            try {
                try {
                    g.f9188m.getClass();
                    k(new g(c1379d, c1381f));
                } catch (C1385j e) {
                    g gVar2 = (g) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        gVar = gVar2;
                        if (gVar != null) {
                            k(gVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (gVar != null) {
                }
                throw th;
            }
        }
    }

    public enum c implements C1384i.a {
        TRUE(0),
        FALSE(1),
        NULL(2);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9203a;

        c(int i10) {
            this.f9203a = i10;
        }

        @Override // bg.C1384i.a
        public final int getNumber() {
            return this.f9203a;
        }
    }

    static {
        g gVar = new g();
        f9187l = gVar;
        gVar.f9190c = 0;
        gVar.d = 0;
        gVar.e = c.TRUE;
        gVar.f9191f = p.f9307t;
        gVar.f9192g = 0;
        gVar.f9193h = Collections.emptyList();
        gVar.f9194i = Collections.emptyList();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(b bVar) {
        this.f9195j = (byte) -1;
        this.f9196k = -1;
        this.f9189a = bVar.f11517a;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        if ((this.b & 1) == 1) {
            c1380e.m(1, this.f9190c);
        }
        if ((this.b & 2) == 2) {
            c1380e.m(2, this.d);
        }
        if ((this.b & 4) == 4) {
            c1380e.l(3, this.e.f9203a);
        }
        if ((this.b & 8) == 8) {
            c1380e.o(4, this.f9191f);
        }
        if ((this.b & 16) == 16) {
            c1380e.m(5, this.f9192g);
        }
        for (int i10 = 0; i10 < this.f9193h.size(); i10++) {
            c1380e.o(6, this.f9193h.get(i10));
        }
        for (int i11 = 0; i11 < this.f9194i.size(); i11++) {
            c1380e.o(7, this.f9194i.get(i11));
        }
        c1380e.r(this.f9189a);
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.f9196k;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.b & 1) == 1 ? C1380e.b(1, this.f9190c) : 0;
        if ((this.b & 2) == 2) {
            iB += C1380e.b(2, this.d);
        }
        if ((this.b & 4) == 4) {
            iB += C1380e.a(3, this.e.f9203a);
        }
        if ((this.b & 8) == 8) {
            iB += C1380e.d(4, this.f9191f);
        }
        if ((this.b & 16) == 16) {
            iB += C1380e.b(5, this.f9192g);
        }
        for (int i11 = 0; i11 < this.f9193h.size(); i11++) {
            iB += C1380e.d(6, this.f9193h.get(i11));
        }
        for (int i12 = 0; i12 < this.f9194i.size(); i12++) {
            iB += C1380e.d(7, this.f9194i.get(i12));
        }
        int size = this.f9189a.size() + iB;
        this.f9196k = size;
        return size;
    }

    @Override // bg.InterfaceC1392q
    public final boolean isInitialized() {
        byte b4 = this.f9195j;
        if (b4 == 1) {
            return true;
        }
        if (b4 == 0) {
            return false;
        }
        if ((this.b & 8) == 8 && !this.f9191f.isInitialized()) {
            this.f9195j = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f9193h.size(); i10++) {
            if (!this.f9193h.get(i10).isInitialized()) {
                this.f9195j = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.f9194i.size(); i11++) {
            if (!this.f9194i.get(i11).isInitialized()) {
                this.f9195j = (byte) 0;
                return false;
            }
        }
        this.f9195j = (byte) 1;
        return true;
    }

    @Override // bg.InterfaceC1391p
    public final InterfaceC1391p.a newBuilderForType() {
        return new b();
    }

    @Override // bg.InterfaceC1391p
    public final InterfaceC1391p.a toBuilder() {
        b bVar = new b();
        bVar.k(this);
        return bVar;
    }

    public g() {
        this.f9195j = (byte) -1;
        this.f9196k = -1;
        this.f9189a = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v12, resolved type: Vf.p$c */
    /* JADX DEBUG: Multi-variable search result rejected for r13v7, resolved type: Vf.g$c */
    /* JADX DEBUG: Multi-variable search result rejected for r13v8, resolved type: Vf.g$c */
    /* JADX DEBUG: Multi-variable search result rejected for r13v9, resolved type: Vf.g$c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public g(C1379d c1379d, C1381f c1381f) throws C1385j {
        c cVar;
        this.f9195j = (byte) -1;
        this.f9196k = -1;
        boolean z4 = false;
        this.f9190c = 0;
        this.d = 0;
        c cVar2 = c.TRUE;
        this.e = cVar2;
        this.f9191f = p.f9307t;
        this.f9192g = 0;
        this.f9193h = Collections.emptyList();
        this.f9194i = Collections.emptyList();
        AbstractC1378c.b bVar = new AbstractC1378c.b();
        C1380e c1380eJ = C1380e.j(bVar, 1);
        int i10 = 0;
        while (!z4) {
            try {
                try {
                    int iN = c1379d.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.b |= 1;
                            this.f9190c = c1379d.k();
                        } else if (iN != 16) {
                            Object objN = null;
                            if (iN == 24) {
                                int iK = c1379d.k();
                                if (iK != 0) {
                                    if (iK == 1) {
                                        objN = c.FALSE;
                                    } else if (iK == 2) {
                                        objN = c.NULL;
                                    }
                                    cVar = objN;
                                } else {
                                    cVar = cVar2;
                                }
                                if (cVar == 0) {
                                    c1380eJ.v(iN);
                                    c1380eJ.v(iK);
                                } else {
                                    this.b |= 4;
                                    this.e = cVar;
                                }
                            } else if (iN == 34) {
                                if ((this.b & 8) == 8) {
                                    p pVar = this.f9191f;
                                    pVar.getClass();
                                    objN = p.n(pVar);
                                }
                                p.c cVar3 = objN;
                                p pVar2 = (p) c1379d.g(p.f9308u, c1381f);
                                this.f9191f = pVar2;
                                if (cVar3 != 0) {
                                    cVar3.l(pVar2);
                                    this.f9191f = cVar3.k();
                                }
                                this.b |= 8;
                            } else if (iN != 40) {
                                a aVar = f9188m;
                                if (iN == 50) {
                                    if ((i10 & 32) != 32) {
                                        this.f9193h = new ArrayList();
                                        i10 |= 32;
                                    }
                                    this.f9193h.add((g) c1379d.g(aVar, c1381f));
                                } else if (iN != 58) {
                                    if (!c1379d.q(iN, c1380eJ)) {
                                    }
                                } else {
                                    if ((i10 & 64) != 64) {
                                        this.f9194i = new ArrayList();
                                        i10 |= 64;
                                    }
                                    this.f9194i.add((g) c1379d.g(aVar, c1381f));
                                }
                            } else {
                                this.b |= 16;
                                this.f9192g = c1379d.k();
                            }
                        } else {
                            this.b |= 2;
                            this.d = c1379d.k();
                        }
                    }
                    z4 = true;
                } catch (C1385j e) {
                    e.f11526a = this;
                    throw e;
                } catch (IOException e2) {
                    C1385j c1385j = new C1385j(e2.getMessage());
                    c1385j.f11526a = this;
                    throw c1385j;
                }
            } catch (Throwable th2) {
                if ((i10 & 32) == 32) {
                    this.f9193h = Collections.unmodifiableList(this.f9193h);
                }
                if ((i10 & 64) == 64) {
                    this.f9194i = Collections.unmodifiableList(this.f9194i);
                }
                try {
                    c1380eJ.i();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f9189a = bVar.c();
                    throw th3;
                }
                this.f9189a = bVar.c();
                throw th2;
            }
        }
        if ((i10 & 32) == 32) {
            this.f9193h = Collections.unmodifiableList(this.f9193h);
        }
        if ((i10 & 64) == 64) {
            this.f9194i = Collections.unmodifiableList(this.f9194i);
        }
        try {
            c1380eJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f9189a = bVar.c();
            throw th4;
        }
        this.f9189a = bVar.c();
    }
}
