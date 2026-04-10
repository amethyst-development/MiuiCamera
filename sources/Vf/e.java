package Vf;

import Vf.g;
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
public final class e extends AbstractC1383h implements InterfaceC1392q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f9170i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f9171j = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1378c f9172a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f9173c;
    public List<g> d;
    public g e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f9174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f9175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9176h;

    public static class a extends AbstractC1377b<e> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new e(c1379d, c1381f);
        }
    }

    public static final class b extends AbstractC1383h.a<e, b> implements InterfaceC1392q {
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c f9177c = c.RETURNS_CONSTANT;
        public List<g> d = Collections.emptyList();
        public g e = g.f9187l;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public d f9178f = d.AT_MOST_ONCE;

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            e eVarG = g();
            if (eVarG.isInitialized()) {
                return eVarG;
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
            k((e) abstractC1383h);
            return this;
        }

        public final e g() {
            e eVar = new e(this);
            int i10 = this.b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            eVar.f9173c = this.f9177c;
            if ((i10 & 2) == 2) {
                this.d = Collections.unmodifiableList(this.d);
                this.b &= -3;
            }
            eVar.d = this.d;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            eVar.e = this.e;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            eVar.f9174f = this.f9178f;
            eVar.b = i11;
            return eVar;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        public final void k(e eVar) {
            g gVar;
            if (eVar == e.f9170i) {
                return;
            }
            if ((eVar.b & 1) == 1) {
                c cVar = eVar.f9173c;
                cVar.getClass();
                this.b |= 1;
                this.f9177c = cVar;
            }
            if (!eVar.d.isEmpty()) {
                if (this.d.isEmpty()) {
                    this.d = eVar.d;
                    this.b &= -3;
                } else {
                    if ((this.b & 2) != 2) {
                        this.d = new ArrayList(this.d);
                        this.b |= 2;
                    }
                    this.d.addAll(eVar.d);
                }
            }
            if ((eVar.b & 2) == 2) {
                g gVar2 = eVar.e;
                if ((this.b & 4) != 4 || (gVar = this.e) == g.f9187l) {
                    this.e = gVar2;
                } else {
                    g.b bVar = new g.b();
                    bVar.k(gVar);
                    bVar.k(gVar2);
                    this.e = bVar.g();
                }
                this.b |= 4;
            }
            if ((eVar.b & 4) == 4) {
                d dVar = eVar.f9174f;
                dVar.getClass();
                this.b |= 8;
                this.f9178f = dVar;
            }
            this.f11517a = this.f11517a.c(eVar.f9172a);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
            e eVar = null;
            try {
                try {
                    e.f9171j.getClass();
                    k(new e(c1379d, c1381f));
                } catch (C1385j e) {
                    e eVar2 = (e) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        eVar = eVar2;
                        if (eVar != null) {
                            k(eVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (eVar != null) {
                }
                throw th;
            }
        }
    }

    public enum c implements C1384i.a {
        RETURNS_CONSTANT(0),
        CALLS(1),
        RETURNS_NOT_NULL(2);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9180a;

        c(int i10) {
            this.f9180a = i10;
        }

        @Override // bg.C1384i.a
        public final int getNumber() {
            return this.f9180a;
        }
    }

    public enum d implements C1384i.a {
        AT_MOST_ONCE(0),
        EXACTLY_ONCE(1),
        AT_LEAST_ONCE(2);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9182a;

        d(int i10) {
            this.f9182a = i10;
        }

        @Override // bg.C1384i.a
        public final int getNumber() {
            return this.f9182a;
        }
    }

    static {
        e eVar = new e();
        f9170i = eVar;
        eVar.f9173c = c.RETURNS_CONSTANT;
        eVar.d = Collections.emptyList();
        eVar.e = g.f9187l;
        eVar.f9174f = d.AT_MOST_ONCE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e(b bVar) {
        this.f9175g = (byte) -1;
        this.f9176h = -1;
        this.f9172a = bVar.f11517a;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        if ((this.b & 1) == 1) {
            c1380e.l(1, this.f9173c.f9180a);
        }
        for (int i10 = 0; i10 < this.d.size(); i10++) {
            c1380e.o(2, this.d.get(i10));
        }
        if ((this.b & 2) == 2) {
            c1380e.o(3, this.e);
        }
        if ((this.b & 4) == 4) {
            c1380e.l(4, this.f9174f.f9182a);
        }
        c1380e.r(this.f9172a);
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.f9176h;
        if (i10 != -1) {
            return i10;
        }
        int iA = (this.b & 1) == 1 ? C1380e.a(1, this.f9173c.f9180a) : 0;
        for (int i11 = 0; i11 < this.d.size(); i11++) {
            iA += C1380e.d(2, this.d.get(i11));
        }
        if ((this.b & 2) == 2) {
            iA += C1380e.d(3, this.e);
        }
        if ((this.b & 4) == 4) {
            iA += C1380e.a(4, this.f9174f.f9182a);
        }
        int size = this.f9172a.size() + iA;
        this.f9176h = size;
        return size;
    }

    @Override // bg.InterfaceC1392q
    public final boolean isInitialized() {
        byte b4 = this.f9175g;
        if (b4 == 1) {
            return true;
        }
        if (b4 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.d.size(); i10++) {
            if (!this.d.get(i10).isInitialized()) {
                this.f9175g = (byte) 0;
                return false;
            }
        }
        if ((this.b & 2) != 2 || this.e.isInitialized()) {
            this.f9175g = (byte) 1;
            return true;
        }
        this.f9175g = (byte) 0;
        return false;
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

    public e() {
        this.f9175g = (byte) -1;
        this.f9176h = -1;
        this.f9172a = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:103:0x0026 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:111:0x0026 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public e(C1379d c1379d, C1381f c1381f) throws C1385j {
        this.f9175g = (byte) -1;
        this.f9176h = -1;
        c cVar = c.RETURNS_CONSTANT;
        this.f9173c = cVar;
        this.d = Collections.emptyList();
        this.e = g.f9187l;
        d dVar = d.AT_MOST_ONCE;
        this.f9174f = dVar;
        AbstractC1378c.b bVar = new AbstractC1378c.b();
        C1380e c1380eJ = C1380e.j(bVar, 1);
        boolean z4 = false;
        char c6 = 0;
        while (!z4) {
            try {
                try {
                    try {
                        int iN = c1379d.n();
                        if (iN != 0) {
                            d dVar2 = null;
                            c cVar2 = null;
                            g.b bVar2 = null;
                            if (iN == 8) {
                                int iK = c1379d.k();
                                if (iK == 0) {
                                    cVar2 = cVar;
                                } else if (iK == 1) {
                                    cVar2 = c.CALLS;
                                } else if (iK == 2) {
                                    cVar2 = c.RETURNS_NOT_NULL;
                                }
                                if (cVar2 == null) {
                                    c1380eJ.v(iN);
                                    c1380eJ.v(iK);
                                } else {
                                    this.b |= 1;
                                    this.f9173c = cVar2;
                                }
                            } else if (iN == 18) {
                                int i10 = (c6 == true ? 1 : 0) & 2;
                                c6 = c6;
                                if (i10 != 2) {
                                    this.d = new ArrayList();
                                    c6 = 2;
                                }
                                this.d.add((g) c1379d.g(g.f9188m, c1381f));
                            } else if (iN == 26) {
                                if ((this.b & 2) == 2) {
                                    g gVar = this.e;
                                    gVar.getClass();
                                    bVar2 = new g.b();
                                    bVar2.k(gVar);
                                }
                                g gVar2 = (g) c1379d.g(g.f9188m, c1381f);
                                this.e = gVar2;
                                if (bVar2 != null) {
                                    bVar2.k(gVar2);
                                    this.e = bVar2.g();
                                }
                                this.b |= 2;
                            } else if (iN != 32) {
                                if (!c1379d.q(iN, c1380eJ)) {
                                }
                            } else {
                                int iK2 = c1379d.k();
                                if (iK2 == 0) {
                                    dVar2 = dVar;
                                } else if (iK2 == 1) {
                                    dVar2 = d.EXACTLY_ONCE;
                                } else if (iK2 == 2) {
                                    dVar2 = d.AT_LEAST_ONCE;
                                }
                                if (dVar2 == null) {
                                    c1380eJ.v(iN);
                                    c1380eJ.v(iK2);
                                } else {
                                    this.b |= 4;
                                    this.f9174f = dVar2;
                                }
                            }
                        }
                        z4 = true;
                    } catch (IOException e) {
                        C1385j c1385j = new C1385j(e.getMessage());
                        c1385j.f11526a = this;
                        throw c1385j;
                    }
                } catch (C1385j e2) {
                    e2.f11526a = this;
                    throw e2;
                }
            } catch (Throwable th2) {
                if (((c6 == true ? 1 : 0) & 2) == 2) {
                    this.d = Collections.unmodifiableList(this.d);
                }
                try {
                    c1380eJ.i();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f9172a = bVar.c();
                    throw th3;
                }
                this.f9172a = bVar.c();
                throw th2;
            }
        }
        if (((c6 == true ? 1 : 0) & 2) == 2) {
            this.d = Collections.unmodifiableList(this.d);
        }
        try {
            c1380eJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f9172a = bVar.c();
            throw th4;
        }
        this.f9172a = bVar.c();
    }
}
