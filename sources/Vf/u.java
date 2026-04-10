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
import bg.InterfaceC1392q;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends AbstractC1383h implements InterfaceC1392q {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final u f9404k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f9405l = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1378c f9406a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9407c;
    public int d;
    public c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d f9410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte f9411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9412j;

    public static class a extends AbstractC1377b<u> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new u(c1379d);
        }
    }

    public static final class b extends AbstractC1383h.a<u, b> implements InterfaceC1392q {
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9413c;
        public int d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f9414f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f9415g;
        public c e = c.ERROR;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public d f9416h = d.LANGUAGE_VERSION;

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            u uVarG = g();
            if (uVarG.isInitialized()) {
                return uVarG;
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
            k((u) abstractC1383h);
            return this;
        }

        public final u g() {
            u uVar = new u(this);
            int i10 = this.b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            uVar.f9407c = this.f9413c;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            uVar.d = this.d;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            uVar.e = this.e;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            uVar.f9408f = this.f9414f;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            uVar.f9409g = this.f9415g;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            uVar.f9410h = this.f9416h;
            uVar.b = i11;
            return uVar;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        public final void k(u uVar) {
            if (uVar == u.f9404k) {
                return;
            }
            int i10 = uVar.b;
            if ((i10 & 1) == 1) {
                int i11 = uVar.f9407c;
                this.b = 1 | this.b;
                this.f9413c = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = uVar.d;
                this.b = 2 | this.b;
                this.d = i12;
            }
            if ((i10 & 4) == 4) {
                c cVar = uVar.e;
                cVar.getClass();
                this.b = 4 | this.b;
                this.e = cVar;
            }
            int i13 = uVar.b;
            if ((i13 & 8) == 8) {
                int i14 = uVar.f9408f;
                this.b = 8 | this.b;
                this.f9414f = i14;
            }
            if ((i13 & 16) == 16) {
                int i15 = uVar.f9409g;
                this.b = 16 | this.b;
                this.f9415g = i15;
            }
            if ((i13 & 32) == 32) {
                d dVar = uVar.f9410h;
                dVar.getClass();
                this.b = 32 | this.b;
                this.f9416h = dVar;
            }
            this.f11517a = this.f11517a.c(uVar.f9406a);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
            u uVar = null;
            try {
                try {
                    u.f9405l.getClass();
                    k(new u(c1379d));
                } catch (C1385j e) {
                    u uVar2 = (u) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        uVar = uVar2;
                        if (uVar != null) {
                            k(uVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (uVar != null) {
                }
                throw th;
            }
        }
    }

    public enum c implements C1384i.a {
        WARNING(0),
        ERROR(1),
        HIDDEN(2);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9418a;

        c(int i10) {
            this.f9418a = i10;
        }

        @Override // bg.C1384i.a
        public final int getNumber() {
            return this.f9418a;
        }
    }

    public enum d implements C1384i.a {
        LANGUAGE_VERSION(0),
        COMPILER_VERSION(1),
        API_VERSION(2);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9420a;

        d(int i10) {
            this.f9420a = i10;
        }

        @Override // bg.C1384i.a
        public final int getNumber() {
            return this.f9420a;
        }
    }

    static {
        u uVar = new u();
        f9404k = uVar;
        uVar.f9407c = 0;
        uVar.d = 0;
        uVar.e = c.ERROR;
        uVar.f9408f = 0;
        uVar.f9409g = 0;
        uVar.f9410h = d.LANGUAGE_VERSION;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public u(b bVar) {
        this.f9411i = (byte) -1;
        this.f9412j = -1;
        this.f9406a = bVar.f11517a;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        if ((this.b & 1) == 1) {
            c1380e.m(1, this.f9407c);
        }
        if ((this.b & 2) == 2) {
            c1380e.m(2, this.d);
        }
        if ((this.b & 4) == 4) {
            c1380e.l(3, this.e.f9418a);
        }
        if ((this.b & 8) == 8) {
            c1380e.m(4, this.f9408f);
        }
        if ((this.b & 16) == 16) {
            c1380e.m(5, this.f9409g);
        }
        if ((this.b & 32) == 32) {
            c1380e.l(6, this.f9410h.f9420a);
        }
        c1380e.r(this.f9406a);
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.f9412j;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.b & 1) == 1 ? C1380e.b(1, this.f9407c) : 0;
        if ((this.b & 2) == 2) {
            iB += C1380e.b(2, this.d);
        }
        if ((this.b & 4) == 4) {
            iB += C1380e.a(3, this.e.f9418a);
        }
        if ((this.b & 8) == 8) {
            iB += C1380e.b(4, this.f9408f);
        }
        if ((this.b & 16) == 16) {
            iB += C1380e.b(5, this.f9409g);
        }
        if ((this.b & 32) == 32) {
            iB += C1380e.a(6, this.f9410h.f9420a);
        }
        int size = this.f9406a.size() + iB;
        this.f9412j = size;
        return size;
    }

    @Override // bg.InterfaceC1392q
    public final boolean isInitialized() {
        byte b4 = this.f9411i;
        if (b4 == 1) {
            return true;
        }
        if (b4 == 0) {
            return false;
        }
        this.f9411i = (byte) 1;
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

    public u() {
        this.f9411i = (byte) -1;
        this.f9412j = -1;
        this.f9406a = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public u(C1379d c1379d) throws C1385j {
        this.f9411i = (byte) -1;
        this.f9412j = -1;
        boolean z4 = false;
        this.f9407c = 0;
        this.d = 0;
        c cVar = c.ERROR;
        this.e = cVar;
        this.f9408f = 0;
        this.f9409g = 0;
        d dVar = d.LANGUAGE_VERSION;
        this.f9410h = dVar;
        AbstractC1378c.b bVar = new AbstractC1378c.b();
        C1380e c1380eJ = C1380e.j(bVar, 1);
        while (!z4) {
            try {
                try {
                    try {
                        int iN = c1379d.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.b |= 1;
                                this.f9407c = c1379d.k();
                            } else if (iN != 16) {
                                d dVar2 = null;
                                c cVar2 = null;
                                if (iN == 24) {
                                    int iK = c1379d.k();
                                    if (iK == 0) {
                                        cVar2 = c.WARNING;
                                    } else if (iK == 1) {
                                        cVar2 = cVar;
                                    } else if (iK == 2) {
                                        cVar2 = c.HIDDEN;
                                    }
                                    if (cVar2 == null) {
                                        c1380eJ.v(iN);
                                        c1380eJ.v(iK);
                                    } else {
                                        this.b |= 4;
                                        this.e = cVar2;
                                    }
                                } else if (iN == 32) {
                                    this.b |= 8;
                                    this.f9408f = c1379d.k();
                                } else if (iN == 40) {
                                    this.b |= 16;
                                    this.f9409g = c1379d.k();
                                } else if (iN != 48) {
                                    if (!c1379d.q(iN, c1380eJ)) {
                                    }
                                } else {
                                    int iK2 = c1379d.k();
                                    if (iK2 == 0) {
                                        dVar2 = dVar;
                                    } else if (iK2 == 1) {
                                        dVar2 = d.COMPILER_VERSION;
                                    } else if (iK2 == 2) {
                                        dVar2 = d.API_VERSION;
                                    }
                                    if (dVar2 == null) {
                                        c1380eJ.v(iN);
                                        c1380eJ.v(iK2);
                                    } else {
                                        this.b |= 32;
                                        this.f9410h = dVar2;
                                    }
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
                    this.f9406a = bVar.c();
                    throw th3;
                }
                this.f9406a = bVar.c();
                throw th2;
            }
        }
        try {
            c1380eJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f9406a = bVar.c();
            throw th4;
        }
        this.f9406a = bVar.c();
    }
}
