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
public final class s extends AbstractC1383h implements InterfaceC1392q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final s f9384g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f9385h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1378c f9386a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<p> f9387c;
    public int d;
    public byte e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9388f;

    public static class a extends AbstractC1377b<s> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new s(c1379d, c1381f);
        }
    }

    public static final class b extends AbstractC1383h.a<s, b> implements InterfaceC1392q {
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<p> f9389c = Collections.emptyList();
        public int d = -1;

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            s sVarG = g();
            if (sVarG.isInitialized()) {
                return sVarG;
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
            k((s) abstractC1383h);
            return this;
        }

        public final s g() {
            s sVar = new s(this);
            int i10 = this.b;
            if ((i10 & 1) == 1) {
                this.f9389c = Collections.unmodifiableList(this.f9389c);
                this.b &= -2;
            }
            sVar.f9387c = this.f9389c;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            sVar.d = this.d;
            sVar.b = i11;
            return sVar;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        public final void k(s sVar) {
            if (sVar == s.f9384g) {
                return;
            }
            if (!sVar.f9387c.isEmpty()) {
                if (this.f9389c.isEmpty()) {
                    this.f9389c = sVar.f9387c;
                    this.b &= -2;
                } else {
                    if ((this.b & 1) != 1) {
                        this.f9389c = new ArrayList(this.f9389c);
                        this.b |= 1;
                    }
                    this.f9389c.addAll(sVar.f9387c);
                }
            }
            if ((sVar.b & 1) == 1) {
                int i10 = sVar.d;
                this.b |= 2;
                this.d = i10;
            }
            this.f11517a = this.f11517a.c(sVar.f9386a);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
            s sVar = null;
            try {
                try {
                    s.f9385h.getClass();
                    k(new s(c1379d, c1381f));
                } catch (C1385j e) {
                    s sVar2 = (s) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        sVar = sVar2;
                        if (sVar != null) {
                            k(sVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (sVar != null) {
                }
                throw th;
            }
        }
    }

    static {
        s sVar = new s();
        f9384g = sVar;
        sVar.f9387c = Collections.emptyList();
        sVar.d = -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public s(b bVar) {
        this.e = (byte) -1;
        this.f9388f = -1;
        this.f9386a = bVar.f11517a;
    }

    public static b d(s sVar) {
        b bVar = new b();
        bVar.k(sVar);
        return bVar;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.f9387c.size(); i10++) {
            c1380e.o(1, this.f9387c.get(i10));
        }
        if ((this.b & 1) == 1) {
            c1380e.m(2, this.d);
        }
        c1380e.r(this.f9386a);
    }

    public final b e() {
        return d(this);
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.f9388f;
        if (i10 != -1) {
            return i10;
        }
        int iB = 0;
        for (int i11 = 0; i11 < this.f9387c.size(); i11++) {
            iB += C1380e.d(1, this.f9387c.get(i11));
        }
        if ((this.b & 1) == 1) {
            iB += C1380e.b(2, this.d);
        }
        int size = this.f9386a.size() + iB;
        this.f9388f = size;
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
        for (int i10 = 0; i10 < this.f9387c.size(); i10++) {
            if (!this.f9387c.get(i10).isInitialized()) {
                this.e = (byte) 0;
                return false;
            }
        }
        this.e = (byte) 1;
        return true;
    }

    @Override // bg.InterfaceC1391p
    public final InterfaceC1391p.a newBuilderForType() {
        return new b();
    }

    @Override // bg.InterfaceC1391p
    public final InterfaceC1391p.a toBuilder() {
        return d(this);
    }

    public s() {
        this.e = (byte) -1;
        this.f9388f = -1;
        this.f9386a = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public s(C1379d c1379d, C1381f c1381f) throws C1385j {
        this.e = (byte) -1;
        this.f9388f = -1;
        this.f9387c = Collections.emptyList();
        this.d = -1;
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
                            if (iN == 10) {
                                if (!z7) {
                                    this.f9387c = new ArrayList();
                                    z7 = true;
                                }
                                this.f9387c.add((p) c1379d.g(p.f9308u, c1381f));
                            } else if (iN != 16) {
                                if (!c1379d.q(iN, c1380eJ)) {
                                }
                            } else {
                                this.b |= 1;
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
                if (z7) {
                    this.f9387c = Collections.unmodifiableList(this.f9387c);
                }
                try {
                    c1380eJ.i();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f9386a = bVar.c();
                    throw th3;
                }
                this.f9386a = bVar.c();
                throw th2;
            }
        }
        if (z7) {
            this.f9387c = Collections.unmodifiableList(this.f9387c);
        }
        try {
            c1380eJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f9386a = bVar.c();
            throw th4;
        }
        this.f9386a = bVar.c();
    }
}
