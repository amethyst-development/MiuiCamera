package Vf;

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
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends AbstractC1383h.c<r> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final r f9367m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f9368n = new a();
    public final AbstractC1378c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9369c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f9371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<p> f9372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<Integer> f9373i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9374j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte f9375k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9376l;

    public static class a extends AbstractC1377b<r> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new r(c1379d, c1381f);
        }
    }

    public static final class b extends AbstractC1383h.b<r, b> {
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f9377f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f9378g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public c f9379h = c.INV;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public List<p> f9380i = Collections.emptyList();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public List<Integer> f9381j = Collections.emptyList();

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            r rVarK = k();
            if (rVarK.isInitialized()) {
                return rVarK;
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
            l((r) abstractC1383h);
            return this;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        public final r k() {
            r rVar = new r(this);
            int i10 = this.d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            rVar.d = this.e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            rVar.e = this.f9377f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            rVar.f9370f = this.f9378g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            rVar.f9371g = this.f9379h;
            if ((i10 & 16) == 16) {
                this.f9380i = Collections.unmodifiableList(this.f9380i);
                this.d &= -17;
            }
            rVar.f9372h = this.f9380i;
            if ((this.d & 32) == 32) {
                this.f9381j = Collections.unmodifiableList(this.f9381j);
                this.d &= -33;
            }
            rVar.f9373i = this.f9381j;
            rVar.f9369c = i11;
            return rVar;
        }

        public final void l(r rVar) {
            if (rVar == r.f9367m) {
                return;
            }
            int i10 = rVar.f9369c;
            if ((i10 & 1) == 1) {
                int i11 = rVar.d;
                this.d = 1 | this.d;
                this.e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = rVar.e;
                this.d = 2 | this.d;
                this.f9377f = i12;
            }
            if ((i10 & 4) == 4) {
                boolean z4 = rVar.f9370f;
                this.d = 4 | this.d;
                this.f9378g = z4;
            }
            if ((i10 & 8) == 8) {
                c cVar = rVar.f9371g;
                cVar.getClass();
                this.d = 8 | this.d;
                this.f9379h = cVar;
            }
            if (!rVar.f9372h.isEmpty()) {
                if (this.f9380i.isEmpty()) {
                    this.f9380i = rVar.f9372h;
                    this.d &= -17;
                } else {
                    if ((this.d & 16) != 16) {
                        this.f9380i = new ArrayList(this.f9380i);
                        this.d |= 16;
                    }
                    this.f9380i.addAll(rVar.f9372h);
                }
            }
            if (!rVar.f9373i.isEmpty()) {
                if (this.f9381j.isEmpty()) {
                    this.f9381j = rVar.f9373i;
                    this.d &= -33;
                } else {
                    if ((this.d & 32) != 32) {
                        this.f9381j = new ArrayList(this.f9381j);
                        this.d |= 32;
                    }
                    this.f9381j.addAll(rVar.f9373i);
                }
            }
            g(rVar);
            this.f11517a = this.f11517a.c(rVar.b);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m(C1379d c1379d, C1381f c1381f) throws Throwable {
            r rVar = null;
            try {
                try {
                    r.f9368n.getClass();
                    l(new r(c1379d, c1381f));
                } catch (C1385j e) {
                    r rVar2 = (r) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        rVar = rVar2;
                        if (rVar != null) {
                            l(rVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (rVar != null) {
                }
                throw th;
            }
        }
    }

    public enum c implements C1384i.a {
        IN(0),
        OUT(1),
        INV(2);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9383a;

        c(int i10) {
            this.f9383a = i10;
        }

        @Override // bg.C1384i.a
        public final int getNumber() {
            return this.f9383a;
        }
    }

    static {
        r rVar = new r(0);
        f9367m = rVar;
        rVar.d = 0;
        rVar.e = 0;
        rVar.f9370f = false;
        rVar.f9371g = c.INV;
        rVar.f9372h = Collections.emptyList();
        rVar.f9373i = Collections.emptyList();
    }

    public r() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public r(b bVar) {
        super(bVar);
        this.f9374j = -1;
        this.f9375k = (byte) -1;
        this.f9376l = -1;
        this.b = bVar.f11517a;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        AbstractC1383h.c.a aVar = new AbstractC1383h.c.a(this);
        if ((this.f9369c & 1) == 1) {
            c1380e.m(1, this.d);
        }
        if ((this.f9369c & 2) == 2) {
            c1380e.m(2, this.e);
        }
        if ((this.f9369c & 4) == 4) {
            boolean z4 = this.f9370f;
            c1380e.x(3, 0);
            c1380e.q(z4 ? 1 : 0);
        }
        if ((this.f9369c & 8) == 8) {
            c1380e.l(4, this.f9371g.f9383a);
        }
        for (int i10 = 0; i10 < this.f9372h.size(); i10++) {
            c1380e.o(5, this.f9372h.get(i10));
        }
        if (this.f9373i.size() > 0) {
            c1380e.v(50);
            c1380e.v(this.f9374j);
        }
        for (int i11 = 0; i11 < this.f9373i.size(); i11++) {
            c1380e.n(this.f9373i.get(i11).intValue());
        }
        aVar.a(1000, c1380e);
        c1380e.r(this.b);
    }

    @Override // bg.InterfaceC1392q
    public final InterfaceC1391p getDefaultInstanceForType() {
        return f9367m;
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.f9376l;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f9369c & 1) == 1 ? C1380e.b(1, this.d) : 0;
        if ((this.f9369c & 2) == 2) {
            iB += C1380e.b(2, this.e);
        }
        if ((this.f9369c & 4) == 4) {
            iB += C1380e.h(3) + 1;
        }
        if ((this.f9369c & 8) == 8) {
            iB += C1380e.a(4, this.f9371g.f9383a);
        }
        for (int i11 = 0; i11 < this.f9372h.size(); i11++) {
            iB += C1380e.d(5, this.f9372h.get(i11));
        }
        int iC = 0;
        for (int i12 = 0; i12 < this.f9373i.size(); i12++) {
            iC += C1380e.c(this.f9373i.get(i12).intValue());
        }
        int iC2 = iB + iC;
        if (!this.f9373i.isEmpty()) {
            iC2 = iC2 + 1 + C1380e.c(iC);
        }
        this.f9374j = iC;
        int size = this.b.size() + e() + iC2;
        this.f9376l = size;
        return size;
    }

    @Override // bg.InterfaceC1392q
    public final boolean isInitialized() {
        byte b4 = this.f9375k;
        if (b4 == 1) {
            return true;
        }
        if (b4 == 0) {
            return false;
        }
        int i10 = this.f9369c;
        if ((i10 & 1) != 1) {
            this.f9375k = (byte) 0;
            return false;
        }
        if ((i10 & 2) != 2) {
            this.f9375k = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f9372h.size(); i11++) {
            if (!this.f9372h.get(i11).isInitialized()) {
                this.f9375k = (byte) 0;
                return false;
            }
        }
        if (d()) {
            this.f9375k = (byte) 1;
            return true;
        }
        this.f9375k = (byte) 0;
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

    public r(int i10) {
        this.f9374j = -1;
        this.f9375k = (byte) -1;
        this.f9376l = -1;
        this.b = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public r(C1379d c1379d, C1381f c1381f) throws C1385j {
        c cVar;
        this.f9374j = -1;
        this.f9375k = (byte) -1;
        this.f9376l = -1;
        this.d = 0;
        this.e = 0;
        this.f9370f = false;
        c cVar2 = c.INV;
        this.f9371g = cVar2;
        this.f9372h = Collections.emptyList();
        this.f9373i = Collections.emptyList();
        AbstractC1378c.b bVar = new AbstractC1378c.b();
        C1380e c1380eJ = C1380e.j(bVar, 1);
        boolean z4 = false;
        int i10 = 0;
        while (!z4) {
            try {
                try {
                    int iN = c1379d.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.f9369c |= 1;
                            this.d = c1379d.k();
                        } else if (iN == 16) {
                            this.f9369c |= 2;
                            this.e = c1379d.k();
                        } else if (iN == 24) {
                            this.f9369c |= 4;
                            this.f9370f = c1379d.l() != 0;
                        } else if (iN == 32) {
                            int iK = c1379d.k();
                            if (iK == 0) {
                                cVar = c.IN;
                            } else if (iK != 1) {
                                cVar = iK != 2 ? null : cVar2;
                            } else {
                                cVar = c.OUT;
                            }
                            if (cVar == null) {
                                c1380eJ.v(iN);
                                c1380eJ.v(iK);
                            } else {
                                this.f9369c |= 8;
                                this.f9371g = cVar;
                            }
                        } else if (iN == 42) {
                            if ((i10 & 16) != 16) {
                                this.f9372h = new ArrayList();
                                i10 |= 16;
                            }
                            this.f9372h.add((p) c1379d.g(p.f9308u, c1381f));
                        } else if (iN == 48) {
                            if ((i10 & 32) != 32) {
                                this.f9373i = new ArrayList();
                                i10 |= 32;
                            }
                            this.f9373i.add(Integer.valueOf(c1379d.k()));
                        } else if (iN != 50) {
                            if (!j(c1379d, c1380eJ, c1381f, iN)) {
                            }
                        } else {
                            int iD = c1379d.d(c1379d.k());
                            if ((i10 & 32) != 32 && c1379d.b() > 0) {
                                this.f9373i = new ArrayList();
                                i10 |= 32;
                            }
                            while (c1379d.b() > 0) {
                                this.f9373i.add(Integer.valueOf(c1379d.k()));
                            }
                            c1379d.c(iD);
                        }
                    }
                    z4 = true;
                } catch (Throwable th2) {
                    if ((i10 & 16) == 16) {
                        this.f9372h = Collections.unmodifiableList(this.f9372h);
                    }
                    if ((i10 & 32) == 32) {
                        this.f9373i = Collections.unmodifiableList(this.f9373i);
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
        if ((i10 & 16) == 16) {
            this.f9372h = Collections.unmodifiableList(this.f9372h);
        }
        if ((i10 & 32) == 32) {
            this.f9373i = Collections.unmodifiableList(this.f9373i);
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
