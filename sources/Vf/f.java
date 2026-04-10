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
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends AbstractC1383h.c<f> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f9183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f9184h = new a();
    public final AbstractC1378c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9185c;
    public int d;
    public byte e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9186f;

    public static class a extends AbstractC1377b<f> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new f(c1379d, c1381f);
        }
    }

    public static final class b extends AbstractC1383h.b<f, b> {
        public int d;
        public int e;

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            f fVar = new f(this);
            int i10 = (this.d & 1) != 1 ? 0 : 1;
            fVar.d = this.e;
            fVar.f9185c = i10;
            if (fVar.isInitialized()) {
                return fVar;
            }
            throw new C1397v();
        }

        @Override // bg.AbstractC1383h.a
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            f fVar = new f(this);
            int i10 = (this.d & 1) != 1 ? 0 : 1;
            fVar.d = this.e;
            fVar.f9185c = i10;
            bVar.k(fVar);
            return bVar;
        }

        @Override // bg.AbstractC1383h.a
        /* JADX INFO: renamed from: d */
        public final AbstractC1383h.a clone() {
            b bVar = new b();
            f fVar = new f(this);
            int i10 = (this.d & 1) != 1 ? 0 : 1;
            fVar.d = this.e;
            fVar.f9185c = i10;
            bVar.k(fVar);
            return bVar;
        }

        @Override // bg.AbstractC1383h.a
        public final /* bridge */ /* synthetic */ AbstractC1383h.a e(AbstractC1383h abstractC1383h) {
            k((f) abstractC1383h);
            return this;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        public final void k(f fVar) {
            if (fVar == f.f9183g) {
                return;
            }
            if ((fVar.f9185c & 1) == 1) {
                int i10 = fVar.d;
                this.d = 1 | this.d;
                this.e = i10;
            }
            g(fVar);
            this.f11517a = this.f11517a.c(fVar.b);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
            f fVar = null;
            try {
                try {
                    f.f9184h.getClass();
                    k(new f(c1379d, c1381f));
                } catch (C1385j e) {
                    f fVar2 = (f) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        fVar = fVar2;
                        if (fVar != null) {
                            k(fVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (fVar != null) {
                }
                throw th;
            }
        }
    }

    static {
        f fVar = new f(0);
        f9183g = fVar;
        fVar.d = 0;
    }

    public f() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public f(b bVar) {
        super(bVar);
        this.e = (byte) -1;
        this.f9186f = -1;
        this.b = bVar.f11517a;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        AbstractC1383h.c.a aVar = new AbstractC1383h.c.a(this);
        if ((this.f9185c & 1) == 1) {
            c1380e.m(1, this.d);
        }
        aVar.a(200, c1380e);
        c1380e.r(this.b);
    }

    @Override // bg.InterfaceC1392q
    public final InterfaceC1391p getDefaultInstanceForType() {
        return f9183g;
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.f9186f;
        if (i10 != -1) {
            return i10;
        }
        int size = this.b.size() + e() + ((this.f9185c & 1) == 1 ? C1380e.b(1, this.d) : 0);
        this.f9186f = size;
        return size;
    }

    @Override // bg.InterfaceC1392q
    public final boolean isInitialized() {
        byte b4 = this.e;
        if (b4 == 1) {
            return true;
        }
        if (b4 == 0) {
            return false;
        }
        if (d()) {
            this.e = (byte) 1;
            return true;
        }
        this.e = (byte) 0;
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

    public f(int i10) {
        this.e = (byte) -1;
        this.f9186f = -1;
        this.b = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public f(C1379d c1379d, C1381f c1381f) throws C1385j {
        this.e = (byte) -1;
        this.f9186f = -1;
        boolean z4 = false;
        this.d = 0;
        AbstractC1378c.b bVar = new AbstractC1378c.b();
        C1380e c1380eJ = C1380e.j(bVar, 1);
        while (!z4) {
            try {
                try {
                    try {
                        int iN = c1379d.n();
                        if (iN != 0) {
                            if (iN != 8) {
                                if (!j(c1379d, c1380eJ, c1381f, iN)) {
                                }
                            } else {
                                this.f9185c |= 1;
                                this.d = c1379d.k();
                            }
                        }
                        z4 = true;
                    } catch (C1385j e) {
                        e.f11526a = this;
                        throw e;
                    }
                } catch (IOException e2) {
                    C1385j c1385j = new C1385j(e2.getMessage());
                    c1385j.f11526a = this;
                    throw c1385j;
                }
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
