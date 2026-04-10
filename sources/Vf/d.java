package Vf;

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
import bg.InterfaceC1392q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends AbstractC1383h implements InterfaceC1392q {
    public static final d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f9166f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1378c f9167a;
    public List<e> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f9168c;
    public int d;

    public static class a extends AbstractC1377b<d> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new d(c1379d, c1381f);
        }
    }

    public static final class b extends AbstractC1383h.a<d, b> implements InterfaceC1392q {
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<e> f9169c = Collections.emptyList();

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            d dVarG = g();
            if (dVarG.isInitialized()) {
                return dVarG;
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
            k((d) abstractC1383h);
            return this;
        }

        public final d g() {
            d dVar = new d(this);
            if ((this.b & 1) == 1) {
                this.f9169c = Collections.unmodifiableList(this.f9169c);
                this.b &= -2;
            }
            dVar.b = this.f9169c;
            return dVar;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        public final void k(d dVar) {
            if (dVar == d.e) {
                return;
            }
            if (!dVar.b.isEmpty()) {
                if (this.f9169c.isEmpty()) {
                    this.f9169c = dVar.b;
                    this.b &= -2;
                } else {
                    if ((this.b & 1) != 1) {
                        this.f9169c = new ArrayList(this.f9169c);
                        this.b |= 1;
                    }
                    this.f9169c.addAll(dVar.b);
                }
            }
            this.f11517a = this.f11517a.c(dVar.f9167a);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
            d dVar = null;
            try {
                try {
                    d.f9166f.getClass();
                    k(new d(c1379d, c1381f));
                } catch (C1385j e) {
                    d dVar2 = (d) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        dVar = dVar2;
                        if (dVar != null) {
                            k(dVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (dVar != null) {
                }
                throw th;
            }
        }
    }

    static {
        d dVar = new d();
        e = dVar;
        dVar.b = Collections.emptyList();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d(b bVar) {
        this.f9168c = (byte) -1;
        this.d = -1;
        this.f9167a = bVar.f11517a;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.b.size(); i10++) {
            c1380e.o(1, this.b.get(i10));
        }
        c1380e.r(this.f9167a);
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.d;
        if (i10 != -1) {
            return i10;
        }
        int iD = 0;
        for (int i11 = 0; i11 < this.b.size(); i11++) {
            iD += C1380e.d(1, this.b.get(i11));
        }
        int size = this.f9167a.size() + iD;
        this.d = size;
        return size;
    }

    @Override // bg.InterfaceC1392q
    public final boolean isInitialized() {
        byte b4 = this.f9168c;
        if (b4 == 1) {
            return true;
        }
        if (b4 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.b.size(); i10++) {
            if (!this.b.get(i10).isInitialized()) {
                this.f9168c = (byte) 0;
                return false;
            }
        }
        this.f9168c = (byte) 1;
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

    public d() {
        this.f9168c = (byte) -1;
        this.d = -1;
        this.f9167a = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public d(C1379d c1379d, C1381f c1381f) throws C1385j {
        this.f9168c = (byte) -1;
        this.d = -1;
        this.b = Collections.emptyList();
        AbstractC1378c.b bVar = new AbstractC1378c.b();
        C1380e c1380eJ = C1380e.j(bVar, 1);
        boolean z4 = false;
        boolean z7 = false;
        while (!z4) {
            try {
                try {
                    try {
                        int iN = c1379d.n();
                        if (iN != 0) {
                            if (iN != 10) {
                                if (!c1379d.q(iN, c1380eJ)) {
                                }
                            } else {
                                if (!z7) {
                                    this.b = new ArrayList();
                                    z7 = true;
                                }
                                this.b.add((e) c1379d.g(e.f9171j, c1381f));
                            }
                        }
                        z4 = true;
                    } catch (C1385j e2) {
                        e2.f11526a = this;
                        throw e2;
                    }
                } catch (IOException e4) {
                    C1385j c1385j = new C1385j(e4.getMessage());
                    c1385j.f11526a = this;
                    throw c1385j;
                }
            } catch (Throwable th2) {
                if (z7) {
                    this.b = Collections.unmodifiableList(this.b);
                }
                try {
                    c1380eJ.i();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f9167a = bVar.c();
                    throw th3;
                }
                this.f9167a = bVar.c();
                throw th2;
            }
        }
        if (z7) {
            this.b = Collections.unmodifiableList(this.b);
        }
        try {
            c1380eJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f9167a = bVar.c();
            throw th4;
        }
        this.f9167a = bVar.c();
    }
}
