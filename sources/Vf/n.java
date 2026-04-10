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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends AbstractC1383h implements InterfaceC1392q {
    public static final n e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f9290f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1378c f9291a;
    public List<c> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f9292c;
    public int d;

    public static class a extends AbstractC1377b<n> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new n(c1379d, c1381f);
        }
    }

    public static final class b extends AbstractC1383h.a<n, b> implements InterfaceC1392q {
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<c> f9293c = Collections.emptyList();

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            n nVarG = g();
            if (nVarG.isInitialized()) {
                return nVarG;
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
            k((n) abstractC1383h);
            return this;
        }

        public final n g() {
            n nVar = new n(this);
            if ((this.b & 1) == 1) {
                this.f9293c = Collections.unmodifiableList(this.f9293c);
                this.b &= -2;
            }
            nVar.b = this.f9293c;
            return nVar;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        public final void k(n nVar) {
            if (nVar == n.e) {
                return;
            }
            if (!nVar.b.isEmpty()) {
                if (this.f9293c.isEmpty()) {
                    this.f9293c = nVar.b;
                    this.b &= -2;
                } else {
                    if ((this.b & 1) != 1) {
                        this.f9293c = new ArrayList(this.f9293c);
                        this.b |= 1;
                    }
                    this.f9293c.addAll(nVar.b);
                }
            }
            this.f11517a = this.f11517a.c(nVar.f9291a);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
            n nVar = null;
            try {
                try {
                    n.f9290f.getClass();
                    k(new n(c1379d, c1381f));
                } catch (C1385j e) {
                    n nVar2 = (n) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        nVar = nVar2;
                        if (nVar != null) {
                            k(nVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (nVar != null) {
                }
                throw th;
            }
        }
    }

    static {
        n nVar = new n();
        e = nVar;
        nVar.b = Collections.emptyList();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public n(b bVar) {
        this.f9292c = (byte) -1;
        this.d = -1;
        this.f9291a = bVar.f11517a;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.b.size(); i10++) {
            c1380e.o(1, this.b.get(i10));
        }
        c1380e.r(this.f9291a);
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
        int size = this.f9291a.size() + iD;
        this.d = size;
        return size;
    }

    @Override // bg.InterfaceC1392q
    public final boolean isInitialized() {
        byte b4 = this.f9292c;
        if (b4 == 1) {
            return true;
        }
        if (b4 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.b.size(); i10++) {
            if (!this.b.get(i10).isInitialized()) {
                this.f9292c = (byte) 0;
                return false;
            }
        }
        this.f9292c = (byte) 1;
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

    public static final class c extends AbstractC1383h implements InterfaceC1392q {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final c f9294h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f9295i = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC1378c f9296a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9297c;
        public int d;
        public EnumC0124c e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte f9298f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f9299g;

        public static class a extends AbstractC1377b<c> {
            @Override // bg.InterfaceC1393r
            public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
                return new c(c1379d);
            }
        }

        public static final class b extends AbstractC1383h.a<c, b> implements InterfaceC1392q {
            public int b;
            public int d;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f9300c = -1;
            public EnumC0124c e = EnumC0124c.PACKAGE;

            @Override // bg.AbstractC1376a.AbstractC0190a
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
                l(c1379d, c1381f);
                return this;
            }

            @Override // bg.InterfaceC1391p.a
            public final InterfaceC1391p build() {
                c cVarG = g();
                if (cVarG.isInitialized()) {
                    return cVarG;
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
                k((c) abstractC1383h);
                return this;
            }

            public final c g() {
                c cVar = new c(this);
                int i10 = this.b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                cVar.f9297c = this.f9300c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                cVar.d = this.d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                cVar.e = this.e;
                cVar.b = i11;
                return cVar;
            }

            @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
            public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
                l(c1379d, c1381f);
                return this;
            }

            public final void k(c cVar) {
                if (cVar == c.f9294h) {
                    return;
                }
                int i10 = cVar.b;
                if ((i10 & 1) == 1) {
                    int i11 = cVar.f9297c;
                    this.b = 1 | this.b;
                    this.f9300c = i11;
                }
                if ((i10 & 2) == 2) {
                    int i12 = cVar.d;
                    this.b = 2 | this.b;
                    this.d = i12;
                }
                if ((i10 & 4) == 4) {
                    EnumC0124c enumC0124c = cVar.e;
                    enumC0124c.getClass();
                    this.b = 4 | this.b;
                    this.e = enumC0124c;
                }
                this.f11517a = this.f11517a.c(cVar.f9296a);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
                c cVar = null;
                try {
                    try {
                        c.f9295i.getClass();
                        k(new c(c1379d));
                    } catch (C1385j e) {
                        c cVar2 = (c) e.f11526a;
                        try {
                            throw e;
                        } catch (Throwable th2) {
                            th = th2;
                            cVar = cVar2;
                            if (cVar != null) {
                                k(cVar);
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

        /* JADX INFO: renamed from: Vf.n$c$c, reason: collision with other inner class name */
        public enum EnumC0124c implements C1384i.a {
            CLASS(0),
            PACKAGE(1),
            LOCAL(2);


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f9302a;

            EnumC0124c(int i10) {
                this.f9302a = i10;
            }

            @Override // bg.C1384i.a
            public final int getNumber() {
                return this.f9302a;
            }
        }

        static {
            c cVar = new c();
            f9294h = cVar;
            cVar.f9297c = -1;
            cVar.d = 0;
            cVar.e = EnumC0124c.PACKAGE;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public c(b bVar) {
            this.f9298f = (byte) -1;
            this.f9299g = -1;
            this.f9296a = bVar.f11517a;
        }

        @Override // bg.InterfaceC1391p
        public final void a(C1380e c1380e) throws IOException {
            getSerializedSize();
            if ((this.b & 1) == 1) {
                c1380e.m(1, this.f9297c);
            }
            if ((this.b & 2) == 2) {
                c1380e.m(2, this.d);
            }
            if ((this.b & 4) == 4) {
                c1380e.l(3, this.e.f9302a);
            }
            c1380e.r(this.f9296a);
        }

        @Override // bg.InterfaceC1391p
        public final int getSerializedSize() {
            int i10 = this.f9299g;
            if (i10 != -1) {
                return i10;
            }
            int iB = (this.b & 1) == 1 ? C1380e.b(1, this.f9297c) : 0;
            if ((this.b & 2) == 2) {
                iB += C1380e.b(2, this.d);
            }
            if ((this.b & 4) == 4) {
                iB += C1380e.a(3, this.e.f9302a);
            }
            int size = this.f9296a.size() + iB;
            this.f9299g = size;
            return size;
        }

        @Override // bg.InterfaceC1392q
        public final boolean isInitialized() {
            byte b4 = this.f9298f;
            if (b4 == 1) {
                return true;
            }
            if (b4 == 0) {
                return false;
            }
            if ((this.b & 2) == 2) {
                this.f9298f = (byte) 1;
                return true;
            }
            this.f9298f = (byte) 0;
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

        public c() {
            this.f9298f = (byte) -1;
            this.f9299g = -1;
            this.f9296a = AbstractC1378c.f11501a;
        }

        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        public c(C1379d c1379d) throws C1385j {
            EnumC0124c enumC0124c;
            this.f9298f = (byte) -1;
            this.f9299g = -1;
            this.f9297c = -1;
            boolean z4 = false;
            this.d = 0;
            EnumC0124c enumC0124c2 = EnumC0124c.PACKAGE;
            this.e = enumC0124c2;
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
                                    this.f9297c = c1379d.k();
                                } else if (iN == 16) {
                                    this.b |= 2;
                                    this.d = c1379d.k();
                                } else if (iN != 24) {
                                    if (!c1379d.q(iN, c1380eJ)) {
                                    }
                                } else {
                                    int iK = c1379d.k();
                                    if (iK == 0) {
                                        enumC0124c = EnumC0124c.CLASS;
                                    } else if (iK != 1) {
                                        enumC0124c = iK != 2 ? null : EnumC0124c.LOCAL;
                                    } else {
                                        enumC0124c = enumC0124c2;
                                    }
                                    if (enumC0124c == null) {
                                        c1380eJ.v(iN);
                                        c1380eJ.v(iK);
                                    } else {
                                        this.b |= 4;
                                        this.e = enumC0124c;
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
                    try {
                        c1380eJ.i();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f9296a = bVar.c();
                        throw th3;
                    }
                    this.f9296a = bVar.c();
                    throw th2;
                }
            }
            try {
                c1380eJ.i();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f9296a = bVar.c();
                throw th4;
            }
            this.f9296a = bVar.c();
        }
    }

    public n() {
        this.f9292c = (byte) -1;
        this.d = -1;
        this.f9291a = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public n(C1379d c1379d, C1381f c1381f) throws C1385j {
        this.f9292c = (byte) -1;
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
                                this.b.add((c) c1379d.g(c.f9295i, c1381f));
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
                    this.f9291a = bVar.c();
                    throw th3;
                }
                this.f9291a = bVar.c();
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
            this.f9291a = bVar.c();
            throw th4;
        }
        this.f9291a = bVar.c();
    }
}
