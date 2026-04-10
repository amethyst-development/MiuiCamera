package Vf;

import A.S;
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
public final class c extends AbstractC1383h.c<c> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f9158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f9159j = new a();
    public final AbstractC1378c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9160c;
    public int d;
    public List<t> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<Integer> f9161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f9162g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9163h;

    public static class a extends AbstractC1377b<c> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new c(c1379d, c1381f);
        }
    }

    public static final class b extends AbstractC1383h.b<c, b> {
        public int d;
        public int e = 6;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<t> f9164f = Collections.emptyList();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<Integer> f9165g = Collections.emptyList();

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            c cVarK = k();
            if (cVarK.isInitialized()) {
                return cVarK;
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
            l((c) abstractC1383h);
            return this;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        public final c k() {
            c cVar = new c(this);
            int i10 = this.d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            cVar.d = this.e;
            if ((i10 & 2) == 2) {
                this.f9164f = Collections.unmodifiableList(this.f9164f);
                this.d &= -3;
            }
            cVar.e = this.f9164f;
            if ((this.d & 4) == 4) {
                this.f9165g = Collections.unmodifiableList(this.f9165g);
                this.d &= -5;
            }
            cVar.f9161f = this.f9165g;
            cVar.f9160c = i11;
            return cVar;
        }

        public final void l(c cVar) {
            if (cVar == c.f9158i) {
                return;
            }
            if ((cVar.f9160c & 1) == 1) {
                int i10 = cVar.d;
                this.d = 1 | this.d;
                this.e = i10;
            }
            if (!cVar.e.isEmpty()) {
                if (this.f9164f.isEmpty()) {
                    this.f9164f = cVar.e;
                    this.d &= -3;
                } else {
                    if ((this.d & 2) != 2) {
                        this.f9164f = new ArrayList(this.f9164f);
                        this.d |= 2;
                    }
                    this.f9164f.addAll(cVar.e);
                }
            }
            if (!cVar.f9161f.isEmpty()) {
                if (this.f9165g.isEmpty()) {
                    this.f9165g = cVar.f9161f;
                    this.d &= -5;
                } else {
                    if ((this.d & 4) != 4) {
                        this.f9165g = new ArrayList(this.f9165g);
                        this.d |= 4;
                    }
                    this.f9165g.addAll(cVar.f9161f);
                }
            }
            g(cVar);
            this.f11517a = this.f11517a.c(cVar.b);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m(C1379d c1379d, C1381f c1381f) throws Throwable {
            c cVar = null;
            try {
                try {
                    c.f9159j.getClass();
                    l(new c(c1379d, c1381f));
                } catch (C1385j e) {
                    c cVar2 = (c) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        cVar = cVar2;
                        if (cVar != null) {
                            l(cVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (cVar != null) {
                }
                throw th;
            }
        }
    }

    static {
        c cVar = new c(0);
        f9158i = cVar;
        cVar.d = 6;
        cVar.e = Collections.emptyList();
        cVar.f9161f = Collections.emptyList();
    }

    public c() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c(b bVar) {
        super(bVar);
        this.f9162g = (byte) -1;
        this.f9163h = -1;
        this.b = bVar.f11517a;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        AbstractC1383h.c.a aVar = new AbstractC1383h.c.a(this);
        if ((this.f9160c & 1) == 1) {
            c1380e.m(1, this.d);
        }
        for (int i10 = 0; i10 < this.e.size(); i10++) {
            c1380e.o(2, this.e.get(i10));
        }
        for (int i11 = 0; i11 < this.f9161f.size(); i11++) {
            c1380e.m(31, this.f9161f.get(i11).intValue());
        }
        aVar.a(19000, c1380e);
        c1380e.r(this.b);
    }

    @Override // bg.InterfaceC1392q
    public final InterfaceC1391p getDefaultInstanceForType() {
        return f9158i;
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.f9163h;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f9160c & 1) == 1 ? C1380e.b(1, this.d) : 0;
        for (int i11 = 0; i11 < this.e.size(); i11++) {
            iB += C1380e.d(2, this.e.get(i11));
        }
        int iC = 0;
        for (int i12 = 0; i12 < this.f9161f.size(); i12++) {
            iC += C1380e.c(this.f9161f.get(i12).intValue());
        }
        int size = this.b.size() + e() + S.c(2, iB + iC, this.f9161f);
        this.f9163h = size;
        return size;
    }

    @Override // bg.InterfaceC1392q
    public final boolean isInitialized() {
        byte b4 = this.f9162g;
        if (b4 == 1) {
            return true;
        }
        if (b4 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.e.size(); i10++) {
            if (!this.e.get(i10).isInitialized()) {
                this.f9162g = (byte) 0;
                return false;
            }
        }
        if (d()) {
            this.f9162g = (byte) 1;
            return true;
        }
        this.f9162g = (byte) 0;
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

    public c(int i10) {
        this.f9162g = (byte) -1;
        this.f9163h = -1;
        this.b = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public c(C1379d c1379d, C1381f c1381f) throws C1385j {
        this.f9162g = (byte) -1;
        this.f9163h = -1;
        this.d = 6;
        this.e = Collections.emptyList();
        this.f9161f = Collections.emptyList();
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
                            this.f9160c |= 1;
                            this.d = c1379d.k();
                        } else if (iN == 18) {
                            if ((i10 & 2) != 2) {
                                this.e = new ArrayList();
                                i10 |= 2;
                            }
                            this.e.add((t) c1379d.g(t.f9391m, c1381f));
                        } else if (iN == 248) {
                            if ((i10 & 4) != 4) {
                                this.f9161f = new ArrayList();
                                i10 |= 4;
                            }
                            this.f9161f.add(Integer.valueOf(c1379d.k()));
                        } else if (iN != 250) {
                            if (!j(c1379d, c1380eJ, c1381f, iN)) {
                            }
                        } else {
                            int iD = c1379d.d(c1379d.k());
                            if ((i10 & 4) != 4 && c1379d.b() > 0) {
                                this.f9161f = new ArrayList();
                                i10 |= 4;
                            }
                            while (c1379d.b() > 0) {
                                this.f9161f.add(Integer.valueOf(c1379d.k()));
                            }
                            c1379d.c(iD);
                        }
                    }
                    z4 = true;
                } catch (Throwable th2) {
                    if ((i10 & 2) == 2) {
                        this.e = Collections.unmodifiableList(this.e);
                    }
                    if ((i10 & 4) == 4) {
                        this.f9161f = Collections.unmodifiableList(this.f9161f);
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
        if ((i10 & 2) == 2) {
            this.e = Collections.unmodifiableList(this.e);
        }
        if ((i10 & 4) == 4) {
            this.f9161f = Collections.unmodifiableList(this.f9161f);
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
