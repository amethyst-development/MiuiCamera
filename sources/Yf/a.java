package Yf;

import Vf.h;
import Vf.k;
import Vf.m;
import Vf.p;
import Vf.r;
import bg.AbstractC1376a;
import bg.AbstractC1377b;
import bg.AbstractC1378c;
import bg.AbstractC1383h;
import bg.C1379d;
import bg.C1380e;
import bg.C1381f;
import bg.C1384i;
import bg.C1385j;
import bg.C1390o;
import bg.C1397v;
import bg.EnumC1399x;
import bg.InterfaceC1391p;
import bg.InterfaceC1392q;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC1383h.e<Vf.c, b> f10330a;
    public static final AbstractC1383h.e<h, b> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AbstractC1383h.e<h, Integer> f10331c;
    public static final AbstractC1383h.e<m, c> d;
    public static final AbstractC1383h.e<m, Integer> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AbstractC1383h.e<p, List<Vf.a>> f10332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AbstractC1383h.e<p, Boolean> f10333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AbstractC1383h.e<r, List<Vf.a>> f10334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AbstractC1383h.e<Vf.b, Integer> f10335i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AbstractC1383h.e<Vf.b, List<m>> f10336j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AbstractC1383h.e<Vf.b, Integer> f10337k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AbstractC1383h.e<Vf.b, Integer> f10338l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AbstractC1383h.e<k, Integer> f10339m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AbstractC1383h.e<k, List<m>> f10340n;

    static {
        Vf.c cVar = Vf.c.f9158i;
        b bVar = b.f10347g;
        EnumC1399x.c cVar2 = EnumC1399x.f11555f;
        f10330a = AbstractC1383h.c(cVar, bVar, bVar, 100, cVar2, b.class);
        h hVar = h.f9204u;
        b = AbstractC1383h.c(hVar, bVar, bVar, 100, cVar2, b.class);
        EnumC1399x enumC1399x = EnumC1399x.f11554c;
        f10331c = AbstractC1383h.c(hVar, 0, null, 101, enumC1399x, Integer.class);
        m mVar = m.f9259u;
        c cVar3 = c.f10353j;
        d = AbstractC1383h.c(mVar, cVar3, cVar3, 100, cVar2, c.class);
        e = AbstractC1383h.c(mVar, 0, null, 101, enumC1399x, Integer.class);
        p pVar = p.f9307t;
        Vf.a aVar = Vf.a.f9051g;
        f10332f = AbstractC1383h.b(pVar, aVar, 100, cVar2, Vf.a.class);
        f10333g = AbstractC1383h.c(pVar, Boolean.FALSE, null, 101, EnumC1399x.d, Boolean.class);
        f10334h = AbstractC1383h.b(r.f9367m, aVar, 100, cVar2, Vf.a.class);
        Vf.b bVar2 = Vf.b.f9098h0;
        f10335i = AbstractC1383h.c(bVar2, 0, null, 101, enumC1399x, Integer.class);
        f10336j = AbstractC1383h.b(bVar2, mVar, 102, cVar2, m.class);
        f10337k = AbstractC1383h.c(bVar2, 0, null, 103, enumC1399x, Integer.class);
        f10338l = AbstractC1383h.c(bVar2, 0, null, 104, enumC1399x, Integer.class);
        k kVar = k.f9237k;
        f10339m = AbstractC1383h.c(kVar, 0, null, 101, enumC1399x, Integer.class);
        f10340n = AbstractC1383h.b(kVar, mVar, 102, cVar2, m.class);
    }

    /* JADX INFO: renamed from: Yf.a$a, reason: collision with other inner class name */
    public static final class C0146a extends AbstractC1383h implements InterfaceC1392q {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final C0146a f10341g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final C0147a f10342h = new C0147a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC1378c f10343a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10344c;
        public int d;
        public byte e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f10345f;

        /* JADX INFO: renamed from: Yf.a$a$a, reason: collision with other inner class name */
        public static class C0147a extends AbstractC1377b<C0146a> {
            @Override // bg.InterfaceC1393r
            public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
                return new C0146a(c1379d);
            }
        }

        /* JADX INFO: renamed from: Yf.a$a$b */
        public static final class b extends AbstractC1383h.a<C0146a, b> implements InterfaceC1392q {
            public int b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f10346c;
            public int d;

            @Override // bg.AbstractC1376a.AbstractC0190a
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
                l(c1379d, c1381f);
                return this;
            }

            @Override // bg.InterfaceC1391p.a
            public final InterfaceC1391p build() {
                C0146a c0146aG = g();
                if (c0146aG.isInitialized()) {
                    return c0146aG;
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
                k((C0146a) abstractC1383h);
                return this;
            }

            public final C0146a g() {
                C0146a c0146a = new C0146a(this);
                int i10 = this.b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                c0146a.f10344c = this.f10346c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                c0146a.d = this.d;
                c0146a.b = i11;
                return c0146a;
            }

            @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
            public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
                l(c1379d, c1381f);
                return this;
            }

            public final void k(C0146a c0146a) {
                if (c0146a == C0146a.f10341g) {
                    return;
                }
                int i10 = c0146a.b;
                if ((i10 & 1) == 1) {
                    int i11 = c0146a.f10344c;
                    this.b = 1 | this.b;
                    this.f10346c = i11;
                }
                if ((i10 & 2) == 2) {
                    int i12 = c0146a.d;
                    this.b = 2 | this.b;
                    this.d = i12;
                }
                this.f11517a = this.f11517a.c(c0146a.f10343a);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
                C0146a c0146a = null;
                try {
                    try {
                        C0146a.f10342h.getClass();
                        k(new C0146a(c1379d));
                    } catch (C1385j e) {
                        C0146a c0146a2 = (C0146a) e.f11526a;
                        try {
                            throw e;
                        } catch (Throwable th2) {
                            th = th2;
                            c0146a = c0146a2;
                            if (c0146a != null) {
                                k(c0146a);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (c0146a != null) {
                    }
                    throw th;
                }
            }
        }

        static {
            C0146a c0146a = new C0146a();
            f10341g = c0146a;
            c0146a.f10344c = 0;
            c0146a.d = 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public C0146a(b bVar) {
            this.e = (byte) -1;
            this.f10345f = -1;
            this.f10343a = bVar.f11517a;
        }

        @Override // bg.InterfaceC1391p
        public final void a(C1380e c1380e) throws IOException {
            getSerializedSize();
            if ((this.b & 1) == 1) {
                c1380e.m(1, this.f10344c);
            }
            if ((this.b & 2) == 2) {
                c1380e.m(2, this.d);
            }
            c1380e.r(this.f10343a);
        }

        @Override // bg.InterfaceC1391p
        public final int getSerializedSize() {
            int i10 = this.f10345f;
            if (i10 != -1) {
                return i10;
            }
            int iB = (this.b & 1) == 1 ? C1380e.b(1, this.f10344c) : 0;
            if ((this.b & 2) == 2) {
                iB += C1380e.b(2, this.d);
            }
            int size = this.f10343a.size() + iB;
            this.f10345f = size;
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
            this.e = (byte) 1;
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

        public C0146a() {
            this.e = (byte) -1;
            this.f10345f = -1;
            this.f10343a = AbstractC1378c.f11501a;
        }

        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        public C0146a(C1379d c1379d) throws C1385j {
            this.e = (byte) -1;
            this.f10345f = -1;
            boolean z4 = false;
            this.f10344c = 0;
            this.d = 0;
            AbstractC1378c.b bVar = new AbstractC1378c.b();
            C1380e c1380eJ = C1380e.j(bVar, 1);
            while (!z4) {
                try {
                    try {
                        int iN = c1379d.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.b |= 1;
                                this.f10344c = c1379d.k();
                            } else if (iN != 16) {
                                if (!c1379d.q(iN, c1380eJ)) {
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
                    try {
                        c1380eJ.i();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f10343a = bVar.c();
                        throw th3;
                    }
                    this.f10343a = bVar.c();
                    throw th2;
                }
            }
            try {
                c1380eJ.i();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f10343a = bVar.c();
                throw th4;
            }
            this.f10343a = bVar.c();
        }
    }

    public static final class b extends AbstractC1383h implements InterfaceC1392q {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f10347g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final C0148a f10348h = new C0148a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC1378c f10349a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10350c;
        public int d;
        public byte e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f10351f;

        /* JADX INFO: renamed from: Yf.a$b$a, reason: collision with other inner class name */
        public static class C0148a extends AbstractC1377b<b> {
            @Override // bg.InterfaceC1393r
            public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
                return new b(c1379d);
            }
        }

        /* JADX INFO: renamed from: Yf.a$b$b, reason: collision with other inner class name */
        public static final class C0149b extends AbstractC1383h.a<b, C0149b> implements InterfaceC1392q {
            public int b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f10352c;
            public int d;

            @Override // bg.AbstractC1376a.AbstractC0190a
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
                l(c1379d, c1381f);
                return this;
            }

            @Override // bg.InterfaceC1391p.a
            public final InterfaceC1391p build() {
                b bVarG = g();
                if (bVarG.isInitialized()) {
                    return bVarG;
                }
                throw new C1397v();
            }

            @Override // bg.AbstractC1383h.a
            public final Object clone() throws CloneNotSupportedException {
                C0149b c0149b = new C0149b();
                c0149b.k(g());
                return c0149b;
            }

            @Override // bg.AbstractC1383h.a
            /* JADX INFO: renamed from: d */
            public final AbstractC1383h.a clone() {
                C0149b c0149b = new C0149b();
                c0149b.k(g());
                return c0149b;
            }

            @Override // bg.AbstractC1383h.a
            public final /* bridge */ /* synthetic */ AbstractC1383h.a e(AbstractC1383h abstractC1383h) {
                k((b) abstractC1383h);
                return this;
            }

            public final b g() {
                b bVar = new b(this);
                int i10 = this.b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f10350c = this.f10352c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.d = this.d;
                bVar.b = i11;
                return bVar;
            }

            @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
            public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
                l(c1379d, c1381f);
                return this;
            }

            public final void k(b bVar) {
                if (bVar == b.f10347g) {
                    return;
                }
                int i10 = bVar.b;
                if ((i10 & 1) == 1) {
                    int i11 = bVar.f10350c;
                    this.b = 1 | this.b;
                    this.f10352c = i11;
                }
                if ((i10 & 2) == 2) {
                    int i12 = bVar.d;
                    this.b = 2 | this.b;
                    this.d = i12;
                }
                this.f11517a = this.f11517a.c(bVar.f10349a);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b.f10348h.getClass();
                        k(new b(c1379d));
                    } catch (C1385j e) {
                        b bVar2 = (b) e.f11526a;
                        try {
                            throw e;
                        } catch (Throwable th2) {
                            th = th2;
                            bVar = bVar2;
                            if (bVar != null) {
                                k(bVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (bVar != null) {
                    }
                    throw th;
                }
            }
        }

        static {
            b bVar = new b();
            f10347g = bVar;
            bVar.f10350c = 0;
            bVar.d = 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public b(C0149b c0149b) {
            this.e = (byte) -1;
            this.f10351f = -1;
            this.f10349a = c0149b.f11517a;
        }

        public static C0149b d(b bVar) {
            C0149b c0149b = new C0149b();
            c0149b.k(bVar);
            return c0149b;
        }

        @Override // bg.InterfaceC1391p
        public final void a(C1380e c1380e) throws IOException {
            getSerializedSize();
            if ((this.b & 1) == 1) {
                c1380e.m(1, this.f10350c);
            }
            if ((this.b & 2) == 2) {
                c1380e.m(2, this.d);
            }
            c1380e.r(this.f10349a);
        }

        @Override // bg.InterfaceC1391p
        public final int getSerializedSize() {
            int i10 = this.f10351f;
            if (i10 != -1) {
                return i10;
            }
            int iB = (this.b & 1) == 1 ? C1380e.b(1, this.f10350c) : 0;
            if ((this.b & 2) == 2) {
                iB += C1380e.b(2, this.d);
            }
            int size = this.f10349a.size() + iB;
            this.f10351f = size;
            return size;
        }

        @Override // bg.InterfaceC1392q
        public final boolean isInitialized() {
            byte b = this.e;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.e = (byte) 1;
            return true;
        }

        @Override // bg.InterfaceC1391p
        public final InterfaceC1391p.a newBuilderForType() {
            return new C0149b();
        }

        @Override // bg.InterfaceC1391p
        public final InterfaceC1391p.a toBuilder() {
            return d(this);
        }

        public b() {
            this.e = (byte) -1;
            this.f10351f = -1;
            this.f10349a = AbstractC1378c.f11501a;
        }

        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        public b(C1379d c1379d) throws C1385j {
            this.e = (byte) -1;
            this.f10351f = -1;
            boolean z4 = false;
            this.f10350c = 0;
            this.d = 0;
            AbstractC1378c.b bVar = new AbstractC1378c.b();
            C1380e c1380eJ = C1380e.j(bVar, 1);
            while (!z4) {
                try {
                    try {
                        int iN = c1379d.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.b |= 1;
                                this.f10350c = c1379d.k();
                            } else if (iN != 16) {
                                if (!c1379d.q(iN, c1380eJ)) {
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
                    try {
                        c1380eJ.i();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f10349a = bVar.c();
                        throw th3;
                    }
                    this.f10349a = bVar.c();
                    throw th2;
                }
            }
            try {
                c1380eJ.i();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f10349a = bVar.c();
                throw th4;
            }
            this.f10349a = bVar.c();
        }
    }

    public static final class c extends AbstractC1383h implements InterfaceC1392q {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final c f10353j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final C0150a f10354k = new C0150a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC1378c f10355a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C0146a f10356c;
        public b d;
        public b e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public b f10357f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public b f10358g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public byte f10359h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f10360i;

        /* JADX INFO: renamed from: Yf.a$c$a, reason: collision with other inner class name */
        public static class C0150a extends AbstractC1377b<c> {
            @Override // bg.InterfaceC1393r
            public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
                return new c(c1379d, c1381f);
            }
        }

        public static final class b extends AbstractC1383h.a<c, b> implements InterfaceC1392q {
            public int b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public C0146a f10361c = C0146a.f10341g;
            public b d;
            public b e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public b f10362f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public b f10363g;

            public b() {
                b bVar = b.f10347g;
                this.d = bVar;
                this.e = bVar;
                this.f10362f = bVar;
                this.f10363g = bVar;
            }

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
                cVar.f10356c = this.f10361c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                cVar.d = this.d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                cVar.e = this.e;
                if ((i10 & 8) == 8) {
                    i11 |= 8;
                }
                cVar.f10357f = this.f10362f;
                if ((i10 & 16) == 16) {
                    i11 |= 16;
                }
                cVar.f10358g = this.f10363g;
                cVar.b = i11;
                return cVar;
            }

            @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
            public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
                l(c1379d, c1381f);
                return this;
            }

            public final void k(c cVar) {
                b bVar;
                b bVar2;
                b bVar3;
                b bVar4;
                C0146a c0146a;
                if (cVar == c.f10353j) {
                    return;
                }
                if ((cVar.b & 1) == 1) {
                    C0146a c0146a2 = cVar.f10356c;
                    if ((this.b & 1) != 1 || (c0146a = this.f10361c) == C0146a.f10341g) {
                        this.f10361c = c0146a2;
                    } else {
                        C0146a.b bVar5 = new C0146a.b();
                        bVar5.k(c0146a);
                        bVar5.k(c0146a2);
                        this.f10361c = bVar5.g();
                    }
                    this.b |= 1;
                }
                if ((cVar.b & 2) == 2) {
                    b bVar6 = cVar.d;
                    if ((this.b & 2) != 2 || (bVar4 = this.d) == b.f10347g) {
                        this.d = bVar6;
                    } else {
                        b.C0149b c0149bD = b.d(bVar4);
                        c0149bD.k(bVar6);
                        this.d = c0149bD.g();
                    }
                    this.b |= 2;
                }
                if ((cVar.b & 4) == 4) {
                    b bVar7 = cVar.e;
                    if ((this.b & 4) != 4 || (bVar3 = this.e) == b.f10347g) {
                        this.e = bVar7;
                    } else {
                        b.C0149b c0149bD2 = b.d(bVar3);
                        c0149bD2.k(bVar7);
                        this.e = c0149bD2.g();
                    }
                    this.b |= 4;
                }
                if ((cVar.b & 8) == 8) {
                    b bVar8 = cVar.f10357f;
                    if ((this.b & 8) != 8 || (bVar2 = this.f10362f) == b.f10347g) {
                        this.f10362f = bVar8;
                    } else {
                        b.C0149b c0149bD3 = b.d(bVar2);
                        c0149bD3.k(bVar8);
                        this.f10362f = c0149bD3.g();
                    }
                    this.b |= 8;
                }
                if ((cVar.b & 16) == 16) {
                    b bVar9 = cVar.f10358g;
                    if ((this.b & 16) != 16 || (bVar = this.f10363g) == b.f10347g) {
                        this.f10363g = bVar9;
                    } else {
                        b.C0149b c0149bD4 = b.d(bVar);
                        c0149bD4.k(bVar9);
                        this.f10363g = c0149bD4.g();
                    }
                    this.b |= 16;
                }
                this.f11517a = this.f11517a.c(cVar.f10355a);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
                c cVar = null;
                try {
                    try {
                        c.f10354k.getClass();
                        k(new c(c1379d, c1381f));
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

        static {
            c cVar = new c();
            f10353j = cVar;
            cVar.f10356c = C0146a.f10341g;
            b bVar = b.f10347g;
            cVar.d = bVar;
            cVar.e = bVar;
            cVar.f10357f = bVar;
            cVar.f10358g = bVar;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public c(b bVar) {
            this.f10359h = (byte) -1;
            this.f10360i = -1;
            this.f10355a = bVar.f11517a;
        }

        @Override // bg.InterfaceC1391p
        public final void a(C1380e c1380e) throws IOException {
            getSerializedSize();
            if ((this.b & 1) == 1) {
                c1380e.o(1, this.f10356c);
            }
            if ((this.b & 2) == 2) {
                c1380e.o(2, this.d);
            }
            if ((this.b & 4) == 4) {
                c1380e.o(3, this.e);
            }
            if ((this.b & 8) == 8) {
                c1380e.o(4, this.f10357f);
            }
            if ((this.b & 16) == 16) {
                c1380e.o(5, this.f10358g);
            }
            c1380e.r(this.f10355a);
        }

        @Override // bg.InterfaceC1391p
        public final int getSerializedSize() {
            int i10 = this.f10360i;
            if (i10 != -1) {
                return i10;
            }
            int iD = (this.b & 1) == 1 ? C1380e.d(1, this.f10356c) : 0;
            if ((this.b & 2) == 2) {
                iD += C1380e.d(2, this.d);
            }
            if ((this.b & 4) == 4) {
                iD += C1380e.d(3, this.e);
            }
            if ((this.b & 8) == 8) {
                iD += C1380e.d(4, this.f10357f);
            }
            if ((this.b & 16) == 16) {
                iD += C1380e.d(5, this.f10358g);
            }
            int size = this.f10355a.size() + iD;
            this.f10360i = size;
            return size;
        }

        @Override // bg.InterfaceC1392q
        public final boolean isInitialized() {
            byte b4 = this.f10359h;
            if (b4 == 1) {
                return true;
            }
            if (b4 == 0) {
                return false;
            }
            this.f10359h = (byte) 1;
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

        public c() {
            this.f10359h = (byte) -1;
            this.f10360i = -1;
            this.f10355a = AbstractC1378c.f11501a;
        }

        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        public c(C1379d c1379d, C1381f c1381f) throws C1385j {
            this.f10359h = (byte) -1;
            this.f10360i = -1;
            this.f10356c = C0146a.f10341g;
            b bVar = b.f10347g;
            this.d = bVar;
            this.e = bVar;
            this.f10357f = bVar;
            this.f10358g = bVar;
            AbstractC1378c.b bVar2 = new AbstractC1378c.b();
            C1380e c1380eJ = C1380e.j(bVar2, 1);
            boolean z4 = false;
            while (!z4) {
                try {
                    try {
                        int iN = c1379d.n();
                        if (iN != 0) {
                            b.C0149b c0149bD = null;
                            C0146a.b bVar3 = null;
                            b.C0149b c0149bD2 = null;
                            b.C0149b c0149bD3 = null;
                            b.C0149b c0149bD4 = null;
                            if (iN == 10) {
                                if ((this.b & 1) == 1) {
                                    C0146a c0146a = this.f10356c;
                                    c0146a.getClass();
                                    bVar3 = new C0146a.b();
                                    bVar3.k(c0146a);
                                }
                                C0146a c0146a2 = (C0146a) c1379d.g(C0146a.f10342h, c1381f);
                                this.f10356c = c0146a2;
                                if (bVar3 != null) {
                                    bVar3.k(c0146a2);
                                    this.f10356c = bVar3.g();
                                }
                                this.b |= 1;
                            } else if (iN == 18) {
                                if ((this.b & 2) == 2) {
                                    b bVar4 = this.d;
                                    bVar4.getClass();
                                    c0149bD2 = b.d(bVar4);
                                }
                                b bVar5 = (b) c1379d.g(b.f10348h, c1381f);
                                this.d = bVar5;
                                if (c0149bD2 != null) {
                                    c0149bD2.k(bVar5);
                                    this.d = c0149bD2.g();
                                }
                                this.b |= 2;
                            } else if (iN == 26) {
                                if ((this.b & 4) == 4) {
                                    b bVar6 = this.e;
                                    bVar6.getClass();
                                    c0149bD3 = b.d(bVar6);
                                }
                                b bVar7 = (b) c1379d.g(b.f10348h, c1381f);
                                this.e = bVar7;
                                if (c0149bD3 != null) {
                                    c0149bD3.k(bVar7);
                                    this.e = c0149bD3.g();
                                }
                                this.b |= 4;
                            } else if (iN == 34) {
                                if ((this.b & 8) == 8) {
                                    b bVar8 = this.f10357f;
                                    bVar8.getClass();
                                    c0149bD4 = b.d(bVar8);
                                }
                                b bVar9 = (b) c1379d.g(b.f10348h, c1381f);
                                this.f10357f = bVar9;
                                if (c0149bD4 != null) {
                                    c0149bD4.k(bVar9);
                                    this.f10357f = c0149bD4.g();
                                }
                                this.b |= 8;
                            } else if (iN != 42) {
                                if (!c1379d.q(iN, c1380eJ)) {
                                }
                            } else {
                                if ((this.b & 16) == 16) {
                                    b bVar10 = this.f10358g;
                                    bVar10.getClass();
                                    c0149bD = b.d(bVar10);
                                }
                                b bVar11 = (b) c1379d.g(b.f10348h, c1381f);
                                this.f10358g = bVar11;
                                if (c0149bD != null) {
                                    c0149bD.k(bVar11);
                                    this.f10358g = c0149bD.g();
                                }
                                this.b |= 16;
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
                    try {
                        c1380eJ.i();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f10355a = bVar2.c();
                        throw th3;
                    }
                    this.f10355a = bVar2.c();
                    throw th2;
                }
            }
            try {
                c1380eJ.i();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f10355a = bVar2.c();
                throw th4;
            }
            this.f10355a = bVar2.c();
        }
    }

    public static final class d extends AbstractC1383h implements InterfaceC1392q {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final d f10364g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final C0151a f10365h = new C0151a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC1378c f10366a;
        public List<c> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<Integer> f10367c;
        public int d;
        public byte e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f10368f;

        /* JADX INFO: renamed from: Yf.a$d$a, reason: collision with other inner class name */
        public static class C0151a extends AbstractC1377b<d> {
            @Override // bg.InterfaceC1393r
            public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
                return new d(c1379d, c1381f);
            }
        }

        public static final class b extends AbstractC1383h.a<d, b> implements InterfaceC1392q {
            public int b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public List<c> f10369c = Collections.emptyList();
            public List<Integer> d = Collections.emptyList();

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
                    this.f10369c = Collections.unmodifiableList(this.f10369c);
                    this.b &= -2;
                }
                dVar.b = this.f10369c;
                if ((this.b & 2) == 2) {
                    this.d = Collections.unmodifiableList(this.d);
                    this.b &= -3;
                }
                dVar.f10367c = this.d;
                return dVar;
            }

            @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
            public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
                l(c1379d, c1381f);
                return this;
            }

            public final void k(d dVar) {
                if (dVar == d.f10364g) {
                    return;
                }
                if (!dVar.b.isEmpty()) {
                    if (this.f10369c.isEmpty()) {
                        this.f10369c = dVar.b;
                        this.b &= -2;
                    } else {
                        if ((this.b & 1) != 1) {
                            this.f10369c = new ArrayList(this.f10369c);
                            this.b |= 1;
                        }
                        this.f10369c.addAll(dVar.b);
                    }
                }
                if (!dVar.f10367c.isEmpty()) {
                    if (this.d.isEmpty()) {
                        this.d = dVar.f10367c;
                        this.b &= -3;
                    } else {
                        if ((this.b & 2) != 2) {
                            this.d = new ArrayList(this.d);
                            this.b |= 2;
                        }
                        this.d.addAll(dVar.f10367c);
                    }
                }
                this.f11517a = this.f11517a.c(dVar.f10366a);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
                d dVar = null;
                try {
                    try {
                        d.f10365h.getClass();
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
            f10364g = dVar;
            dVar.b = Collections.emptyList();
            dVar.f10367c = Collections.emptyList();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public d(b bVar) {
            this.d = -1;
            this.e = (byte) -1;
            this.f10368f = -1;
            this.f10366a = bVar.f11517a;
        }

        @Override // bg.InterfaceC1391p
        public final void a(C1380e c1380e) throws IOException {
            getSerializedSize();
            for (int i10 = 0; i10 < this.b.size(); i10++) {
                c1380e.o(1, this.b.get(i10));
            }
            if (this.f10367c.size() > 0) {
                c1380e.v(42);
                c1380e.v(this.d);
            }
            for (int i11 = 0; i11 < this.f10367c.size(); i11++) {
                c1380e.n(this.f10367c.get(i11).intValue());
            }
            c1380e.r(this.f10366a);
        }

        @Override // bg.InterfaceC1391p
        public final int getSerializedSize() {
            int i10 = this.f10368f;
            if (i10 != -1) {
                return i10;
            }
            int iD = 0;
            for (int i11 = 0; i11 < this.b.size(); i11++) {
                iD += C1380e.d(1, this.b.get(i11));
            }
            int iC = 0;
            for (int i12 = 0; i12 < this.f10367c.size(); i12++) {
                iC += C1380e.c(this.f10367c.get(i12).intValue());
            }
            int iC2 = iD + iC;
            if (!this.f10367c.isEmpty()) {
                iC2 = iC2 + 1 + C1380e.c(iC);
            }
            this.d = iC;
            int size = this.f10366a.size() + iC2;
            this.f10368f = size;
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
            this.e = (byte) 1;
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

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public static final c f10370m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public static final C0152a f10371n = new C0152a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final AbstractC1378c f10372a;
            public int b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f10373c;
            public int d;
            public Object e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public EnumC0153c f10374f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public List<Integer> f10375g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public int f10376h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public List<Integer> f10377i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public int f10378j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public byte f10379k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public int f10380l;

            /* JADX INFO: renamed from: Yf.a$d$c$a, reason: collision with other inner class name */
            public static class C0152a extends AbstractC1377b<c> {
                @Override // bg.InterfaceC1393r
                public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
                    return new c(c1379d);
                }
            }

            public static final class b extends AbstractC1383h.a<c, b> implements InterfaceC1392q {
                public int b;
                public int d;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f10381c = 1;
                public Object e = "";

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public EnumC0153c f10382f = EnumC0153c.NONE;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public List<Integer> f10383g = Collections.emptyList();

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public List<Integer> f10384h = Collections.emptyList();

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
                    cVar.f10373c = this.f10381c;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    cVar.d = this.d;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    cVar.e = this.e;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    cVar.f10374f = this.f10382f;
                    if ((i10 & 16) == 16) {
                        this.f10383g = Collections.unmodifiableList(this.f10383g);
                        this.b &= -17;
                    }
                    cVar.f10375g = this.f10383g;
                    if ((this.b & 32) == 32) {
                        this.f10384h = Collections.unmodifiableList(this.f10384h);
                        this.b &= -33;
                    }
                    cVar.f10377i = this.f10384h;
                    cVar.b = i11;
                    return cVar;
                }

                @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
                public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
                    l(c1379d, c1381f);
                    return this;
                }

                public final void k(c cVar) {
                    if (cVar == c.f10370m) {
                        return;
                    }
                    int i10 = cVar.b;
                    if ((i10 & 1) == 1) {
                        int i11 = cVar.f10373c;
                        this.b = 1 | this.b;
                        this.f10381c = i11;
                    }
                    if ((i10 & 2) == 2) {
                        int i12 = cVar.d;
                        this.b = 2 | this.b;
                        this.d = i12;
                    }
                    if ((i10 & 4) == 4) {
                        this.b |= 4;
                        this.e = cVar.e;
                    }
                    if ((i10 & 8) == 8) {
                        EnumC0153c enumC0153c = cVar.f10374f;
                        enumC0153c.getClass();
                        this.b = 8 | this.b;
                        this.f10382f = enumC0153c;
                    }
                    if (!cVar.f10375g.isEmpty()) {
                        if (this.f10383g.isEmpty()) {
                            this.f10383g = cVar.f10375g;
                            this.b &= -17;
                        } else {
                            if ((this.b & 16) != 16) {
                                this.f10383g = new ArrayList(this.f10383g);
                                this.b |= 16;
                            }
                            this.f10383g.addAll(cVar.f10375g);
                        }
                    }
                    if (!cVar.f10377i.isEmpty()) {
                        if (this.f10384h.isEmpty()) {
                            this.f10384h = cVar.f10377i;
                            this.b &= -33;
                        } else {
                            if ((this.b & 32) != 32) {
                                this.f10384h = new ArrayList(this.f10384h);
                                this.b |= 32;
                            }
                            this.f10384h.addAll(cVar.f10377i);
                        }
                    }
                    this.f11517a = this.f11517a.c(cVar.f10372a);
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
                    c cVar = null;
                    try {
                        try {
                            c.f10371n.getClass();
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

            /* JADX INFO: renamed from: Yf.a$d$c$c, reason: collision with other inner class name */
            public enum EnumC0153c implements C1384i.a {
                NONE(0),
                INTERNAL_TO_CLASS_ID(1),
                DESC_TO_CLASS_ID(2);


                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final int f10386a;

                EnumC0153c(int i10) {
                    this.f10386a = i10;
                }

                @Override // bg.C1384i.a
                public final int getNumber() {
                    return this.f10386a;
                }
            }

            static {
                c cVar = new c();
                f10370m = cVar;
                cVar.f10373c = 1;
                cVar.d = 0;
                cVar.e = "";
                cVar.f10374f = EnumC0153c.NONE;
                cVar.f10375g = Collections.emptyList();
                cVar.f10377i = Collections.emptyList();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public c(b bVar) {
                this.f10376h = -1;
                this.f10378j = -1;
                this.f10379k = (byte) -1;
                this.f10380l = -1;
                this.f10372a = bVar.f11517a;
            }

            @Override // bg.InterfaceC1391p
            public final void a(C1380e c1380e) throws IOException {
                AbstractC1378c c1390o;
                getSerializedSize();
                if ((this.b & 1) == 1) {
                    c1380e.m(1, this.f10373c);
                }
                if ((this.b & 2) == 2) {
                    c1380e.m(2, this.d);
                }
                if ((this.b & 8) == 8) {
                    c1380e.l(3, this.f10374f.f10386a);
                }
                if (this.f10375g.size() > 0) {
                    c1380e.v(34);
                    c1380e.v(this.f10376h);
                }
                for (int i10 = 0; i10 < this.f10375g.size(); i10++) {
                    c1380e.n(this.f10375g.get(i10).intValue());
                }
                if (this.f10377i.size() > 0) {
                    c1380e.v(42);
                    c1380e.v(this.f10378j);
                }
                for (int i11 = 0; i11 < this.f10377i.size(); i11++) {
                    c1380e.n(this.f10377i.get(i11).intValue());
                }
                if ((this.b & 4) == 4) {
                    Object obj = this.e;
                    if (obj instanceof String) {
                        try {
                            c1390o = new C1390o(((String) obj).getBytes("UTF-8"));
                            this.e = c1390o;
                        } catch (UnsupportedEncodingException e) {
                            throw new RuntimeException("UTF-8 not supported?", e);
                        }
                    } else {
                        c1390o = (AbstractC1378c) obj;
                    }
                    c1380e.x(6, 2);
                    c1380e.v(c1390o.size());
                    c1380e.r(c1390o);
                }
                c1380e.r(this.f10372a);
            }

            @Override // bg.InterfaceC1391p
            public final int getSerializedSize() {
                AbstractC1378c c1390o;
                int i10 = this.f10380l;
                if (i10 != -1) {
                    return i10;
                }
                int iB = (this.b & 1) == 1 ? C1380e.b(1, this.f10373c) : 0;
                if ((this.b & 2) == 2) {
                    iB += C1380e.b(2, this.d);
                }
                if ((this.b & 8) == 8) {
                    iB += C1380e.a(3, this.f10374f.f10386a);
                }
                int iC = 0;
                for (int i11 = 0; i11 < this.f10375g.size(); i11++) {
                    iC += C1380e.c(this.f10375g.get(i11).intValue());
                }
                int iC2 = iB + iC;
                if (!this.f10375g.isEmpty()) {
                    iC2 = iC2 + 1 + C1380e.c(iC);
                }
                this.f10376h = iC;
                int iC3 = 0;
                for (int i12 = 0; i12 < this.f10377i.size(); i12++) {
                    iC3 += C1380e.c(this.f10377i.get(i12).intValue());
                }
                int size = iC2 + iC3;
                if (!this.f10377i.isEmpty()) {
                    size = size + 1 + C1380e.c(iC3);
                }
                this.f10378j = iC3;
                if ((this.b & 4) == 4) {
                    Object obj = this.e;
                    if (obj instanceof String) {
                        try {
                            c1390o = new C1390o(((String) obj).getBytes("UTF-8"));
                            this.e = c1390o;
                        } catch (UnsupportedEncodingException e) {
                            throw new RuntimeException("UTF-8 not supported?", e);
                        }
                    } else {
                        c1390o = (AbstractC1378c) obj;
                    }
                    size += c1390o.size() + C1380e.f(c1390o.size()) + C1380e.h(6);
                }
                int size2 = this.f10372a.size() + size;
                this.f10380l = size2;
                return size2;
            }

            @Override // bg.InterfaceC1392q
            public final boolean isInitialized() {
                byte b4 = this.f10379k;
                if (b4 == 1) {
                    return true;
                }
                if (b4 == 0) {
                    return false;
                }
                this.f10379k = (byte) 1;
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

            public c() {
                this.f10376h = -1;
                this.f10378j = -1;
                this.f10379k = (byte) -1;
                this.f10380l = -1;
                this.f10372a = AbstractC1378c.f11501a;
            }

            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
            public c(C1379d c1379d) throws C1385j {
                EnumC0153c enumC0153c;
                this.f10376h = -1;
                this.f10378j = -1;
                this.f10379k = (byte) -1;
                this.f10380l = -1;
                this.f10373c = 1;
                boolean z4 = false;
                this.d = 0;
                this.e = "";
                EnumC0153c enumC0153c2 = EnumC0153c.NONE;
                this.f10374f = enumC0153c2;
                this.f10375g = Collections.emptyList();
                this.f10377i = Collections.emptyList();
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
                                    this.f10373c = c1379d.k();
                                } else if (iN == 16) {
                                    this.b |= 2;
                                    this.d = c1379d.k();
                                } else if (iN == 24) {
                                    int iK = c1379d.k();
                                    if (iK == 0) {
                                        enumC0153c = enumC0153c2;
                                    } else if (iK != 1) {
                                        enumC0153c = iK != 2 ? null : EnumC0153c.DESC_TO_CLASS_ID;
                                    } else {
                                        enumC0153c = EnumC0153c.INTERNAL_TO_CLASS_ID;
                                    }
                                    if (enumC0153c == null) {
                                        c1380eJ.v(iN);
                                        c1380eJ.v(iK);
                                    } else {
                                        this.b |= 8;
                                        this.f10374f = enumC0153c;
                                    }
                                } else if (iN == 32) {
                                    if ((i10 & 16) != 16) {
                                        this.f10375g = new ArrayList();
                                        i10 |= 16;
                                    }
                                    this.f10375g.add(Integer.valueOf(c1379d.k()));
                                } else if (iN == 34) {
                                    int iD = c1379d.d(c1379d.k());
                                    if ((i10 & 16) != 16 && c1379d.b() > 0) {
                                        this.f10375g = new ArrayList();
                                        i10 |= 16;
                                    }
                                    while (c1379d.b() > 0) {
                                        this.f10375g.add(Integer.valueOf(c1379d.k()));
                                    }
                                    c1379d.c(iD);
                                } else if (iN == 40) {
                                    if ((i10 & 32) != 32) {
                                        this.f10377i = new ArrayList();
                                        i10 |= 32;
                                    }
                                    this.f10377i.add(Integer.valueOf(c1379d.k()));
                                } else if (iN == 42) {
                                    int iD2 = c1379d.d(c1379d.k());
                                    if ((i10 & 32) != 32 && c1379d.b() > 0) {
                                        this.f10377i = new ArrayList();
                                        i10 |= 32;
                                    }
                                    while (c1379d.b() > 0) {
                                        this.f10377i.add(Integer.valueOf(c1379d.k()));
                                    }
                                    c1379d.c(iD2);
                                } else if (iN != 50) {
                                    if (!c1379d.q(iN, c1380eJ)) {
                                    }
                                } else {
                                    C1390o c1390oE = c1379d.e();
                                    this.b |= 4;
                                    this.e = c1390oE;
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
                        if ((i10 & 16) == 16) {
                            this.f10375g = Collections.unmodifiableList(this.f10375g);
                        }
                        if ((i10 & 32) == 32) {
                            this.f10377i = Collections.unmodifiableList(this.f10377i);
                        }
                        try {
                            c1380eJ.i();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.f10372a = bVar.c();
                            throw th3;
                        }
                        this.f10372a = bVar.c();
                        throw th2;
                    }
                }
                if ((i10 & 16) == 16) {
                    this.f10375g = Collections.unmodifiableList(this.f10375g);
                }
                if ((i10 & 32) == 32) {
                    this.f10377i = Collections.unmodifiableList(this.f10377i);
                }
                try {
                    c1380eJ.i();
                } catch (IOException unused2) {
                } catch (Throwable th4) {
                    this.f10372a = bVar.c();
                    throw th4;
                }
                this.f10372a = bVar.c();
            }
        }

        public d() {
            this.d = -1;
            this.e = (byte) -1;
            this.f10368f = -1;
            this.f10366a = AbstractC1378c.f11501a;
        }

        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        public d(C1379d c1379d, C1381f c1381f) throws C1385j {
            this.d = -1;
            this.e = (byte) -1;
            this.f10368f = -1;
            this.b = Collections.emptyList();
            this.f10367c = Collections.emptyList();
            AbstractC1378c.b bVar = new AbstractC1378c.b();
            C1380e c1380eJ = C1380e.j(bVar, 1);
            boolean z4 = false;
            int i10 = 0;
            while (!z4) {
                try {
                    try {
                        int iN = c1379d.n();
                        if (iN != 0) {
                            if (iN == 10) {
                                if ((i10 & 1) != 1) {
                                    this.b = new ArrayList();
                                    i10 |= 1;
                                }
                                this.b.add((c) c1379d.g(c.f10371n, c1381f));
                            } else if (iN == 40) {
                                if ((i10 & 2) != 2) {
                                    this.f10367c = new ArrayList();
                                    i10 |= 2;
                                }
                                this.f10367c.add(Integer.valueOf(c1379d.k()));
                            } else if (iN != 42) {
                                if (!c1379d.q(iN, c1380eJ)) {
                                }
                            } else {
                                int iD = c1379d.d(c1379d.k());
                                if ((i10 & 2) != 2 && c1379d.b() > 0) {
                                    this.f10367c = new ArrayList();
                                    i10 |= 2;
                                }
                                while (c1379d.b() > 0) {
                                    this.f10367c.add(Integer.valueOf(c1379d.k()));
                                }
                                c1379d.c(iD);
                            }
                        }
                        z4 = true;
                    } catch (Throwable th2) {
                        if ((i10 & 1) == 1) {
                            this.b = Collections.unmodifiableList(this.b);
                        }
                        if ((i10 & 2) == 2) {
                            this.f10367c = Collections.unmodifiableList(this.f10367c);
                        }
                        try {
                            c1380eJ.i();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.f10366a = bVar.c();
                            throw th3;
                        }
                        this.f10366a = bVar.c();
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
            if ((i10 & 1) == 1) {
                this.b = Collections.unmodifiableList(this.b);
            }
            if ((i10 & 2) == 2) {
                this.f10367c = Collections.unmodifiableList(this.f10367c);
            }
            try {
                c1380eJ.i();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f10366a = bVar.c();
                throw th4;
            }
            this.f10366a = bVar.c();
        }
    }
}
