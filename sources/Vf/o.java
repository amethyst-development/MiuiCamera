package Vf;

import bg.AbstractC1376a;
import bg.AbstractC1377b;
import bg.AbstractC1378c;
import bg.AbstractC1383h;
import bg.C1379d;
import bg.C1380e;
import bg.C1381f;
import bg.C1385j;
import bg.C1388m;
import bg.C1390o;
import bg.C1397v;
import bg.InterfaceC1389n;
import bg.InterfaceC1391p;
import bg.InterfaceC1392q;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends AbstractC1383h implements InterfaceC1392q {
    public static final o e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f9303f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1378c f9304a;
    public InterfaceC1389n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f9305c;
    public int d;

    public static class a extends AbstractC1377b<o> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new o(c1379d);
        }
    }

    public static final class b extends AbstractC1383h.a<o, b> implements InterfaceC1392q {
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public InterfaceC1389n f9306c = C1388m.b;

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            o oVarG = g();
            if (oVarG.isInitialized()) {
                return oVarG;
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
            k((o) abstractC1383h);
            return this;
        }

        public final o g() {
            o oVar = new o(this);
            if ((this.b & 1) == 1) {
                this.f9306c = this.f9306c.getUnmodifiableView();
                this.b &= -2;
            }
            oVar.b = this.f9306c;
            return oVar;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        public final void k(o oVar) {
            if (oVar == o.e) {
                return;
            }
            if (!oVar.b.isEmpty()) {
                if (this.f9306c.isEmpty()) {
                    this.f9306c = oVar.b;
                    this.b &= -2;
                } else {
                    if ((this.b & 1) != 1) {
                        this.f9306c = new C1388m(this.f9306c);
                        this.b |= 1;
                    }
                    this.f9306c.addAll(oVar.b);
                }
            }
            this.f11517a = this.f11517a.c(oVar.f9304a);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
            o oVar = null;
            try {
                try {
                    o.f9303f.getClass();
                    k(new o(c1379d));
                } catch (C1385j e) {
                    o oVar2 = (o) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        oVar = oVar2;
                        if (oVar != null) {
                            k(oVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (oVar != null) {
                }
                throw th;
            }
        }
    }

    static {
        o oVar = new o();
        e = oVar;
        oVar.b = C1388m.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public o(b bVar) {
        this.f9305c = (byte) -1;
        this.d = -1;
        this.f9304a = bVar.f11517a;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.b.size(); i10++) {
            AbstractC1378c byteString = this.b.getByteString(i10);
            c1380e.x(1, 2);
            c1380e.v(byteString.size());
            c1380e.r(byteString);
        }
        c1380e.r(this.f9304a);
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.d;
        if (i10 != -1) {
            return i10;
        }
        int size = 0;
        for (int i11 = 0; i11 < this.b.size(); i11++) {
            AbstractC1378c byteString = this.b.getByteString(i11);
            size += byteString.size() + C1380e.f(byteString.size());
        }
        int size2 = this.f9304a.size() + this.b.size() + size;
        this.d = size2;
        return size2;
    }

    @Override // bg.InterfaceC1392q
    public final boolean isInitialized() {
        byte b4 = this.f9305c;
        if (b4 == 1) {
            return true;
        }
        if (b4 == 0) {
            return false;
        }
        this.f9305c = (byte) 1;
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

    public o() {
        this.f9305c = (byte) -1;
        this.d = -1;
        this.f9304a = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public o(C1379d c1379d) throws C1385j {
        this.f9305c = (byte) -1;
        this.d = -1;
        this.b = C1388m.b;
        AbstractC1378c.b bVar = new AbstractC1378c.b();
        C1380e c1380eJ = C1380e.j(bVar, 1);
        boolean z4 = false;
        boolean z7 = false;
        while (!z4) {
            try {
                try {
                    int iN = c1379d.n();
                    if (iN != 0) {
                        if (iN != 10) {
                            if (!c1379d.q(iN, c1380eJ)) {
                            }
                        } else {
                            C1390o c1390oE = c1379d.e();
                            if (!z7) {
                                this.b = new C1388m();
                                z7 = true;
                            }
                            this.b.k(c1390oE);
                        }
                    }
                    z4 = true;
                } catch (C1385j e2) {
                    e2.f11526a = this;
                    throw e2;
                } catch (IOException e4) {
                    C1385j c1385j = new C1385j(e4.getMessage());
                    c1385j.f11526a = this;
                    throw c1385j;
                }
            } catch (Throwable th2) {
                if (z7) {
                    this.b = this.b.getUnmodifiableView();
                }
                try {
                    c1380eJ.i();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f9304a = bVar.c();
                    throw th3;
                }
                this.f9304a = bVar.c();
                throw th2;
            }
        }
        if (z7) {
            this.b = this.b.getUnmodifiableView();
        }
        try {
            c1380eJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f9304a = bVar.c();
            throw th4;
        }
        this.f9304a = bVar.c();
    }
}
