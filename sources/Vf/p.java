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
public final class p extends AbstractC1383h.c<p> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final p f9307t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f9308u = new a();
    public final AbstractC1378c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9309c;
    public List<b> d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f9311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9313i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9314j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9315k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9316l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p f9317m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9318n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p f9319o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f9320p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f9321q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public byte f9322r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9323s;

    public static class a extends AbstractC1377b<p> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new p(c1379d, c1381f);
        }
    }

    public static final class c extends AbstractC1383h.b<p, c> {
        public int d;
        public List<b> e = Collections.emptyList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f9334f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f9335g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public p f9336h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f9337i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f9338j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f9339k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f9340l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f9341m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public p f9342n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f9343o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public p f9344p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f9345q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f9346r;

        public c() {
            p pVar = p.f9307t;
            this.f9336h = pVar;
            this.f9342n = pVar;
            this.f9344p = pVar;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            p pVarK = k();
            if (pVarK.isInitialized()) {
                return pVarK;
            }
            throw new C1397v();
        }

        @Override // bg.AbstractC1383h.a
        public final Object clone() throws CloneNotSupportedException {
            c cVar = new c();
            cVar.l(k());
            return cVar;
        }

        @Override // bg.AbstractC1383h.a
        /* JADX INFO: renamed from: d */
        public final AbstractC1383h.a clone() {
            c cVar = new c();
            cVar.l(k());
            return cVar;
        }

        @Override // bg.AbstractC1383h.a
        public final /* bridge */ /* synthetic */ AbstractC1383h.a e(AbstractC1383h abstractC1383h) {
            l((p) abstractC1383h);
            return this;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        public final p k() {
            p pVar = new p(this);
            int i10 = this.d;
            if ((i10 & 1) == 1) {
                this.e = Collections.unmodifiableList(this.e);
                this.d &= -2;
            }
            pVar.d = this.e;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            pVar.e = this.f9334f;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            pVar.f9310f = this.f9335g;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            pVar.f9311g = this.f9336h;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            pVar.f9312h = this.f9337i;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            pVar.f9313i = this.f9338j;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            pVar.f9314j = this.f9339k;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            pVar.f9315k = this.f9340l;
            if ((i10 & 256) == 256) {
                i11 |= 128;
            }
            pVar.f9316l = this.f9341m;
            if ((i10 & 512) == 512) {
                i11 |= 256;
            }
            pVar.f9317m = this.f9342n;
            if ((i10 & 1024) == 1024) {
                i11 |= 512;
            }
            pVar.f9318n = this.f9343o;
            if ((i10 & 2048) == 2048) {
                i11 |= 1024;
            }
            pVar.f9319o = this.f9344p;
            if ((i10 & 4096) == 4096) {
                i11 |= 2048;
            }
            pVar.f9320p = this.f9345q;
            if ((i10 & 8192) == 8192) {
                i11 |= 4096;
            }
            pVar.f9321q = this.f9346r;
            pVar.f9309c = i11;
            return pVar;
        }

        public final c l(p pVar) {
            p pVar2;
            p pVar3;
            p pVar4;
            p pVar5 = p.f9307t;
            if (pVar == pVar5) {
                return this;
            }
            if (!pVar.d.isEmpty()) {
                if (this.e.isEmpty()) {
                    this.e = pVar.d;
                    this.d &= -2;
                } else {
                    if ((this.d & 1) != 1) {
                        this.e = new ArrayList(this.e);
                        this.d |= 1;
                    }
                    this.e.addAll(pVar.d);
                }
            }
            int i10 = pVar.f9309c;
            if ((i10 & 1) == 1) {
                boolean z4 = pVar.e;
                this.d |= 2;
                this.f9334f = z4;
            }
            if ((i10 & 2) == 2) {
                int i11 = pVar.f9310f;
                this.d |= 4;
                this.f9335g = i11;
            }
            if ((i10 & 4) == 4) {
                p pVar6 = pVar.f9311g;
                if ((this.d & 8) != 8 || (pVar4 = this.f9336h) == pVar5) {
                    this.f9336h = pVar6;
                } else {
                    c cVarN = p.n(pVar4);
                    cVarN.l(pVar6);
                    this.f9336h = cVarN.k();
                }
                this.d |= 8;
            }
            if ((pVar.f9309c & 8) == 8) {
                int i12 = pVar.f9312h;
                this.d |= 16;
                this.f9337i = i12;
            }
            if (pVar.l()) {
                int i13 = pVar.f9313i;
                this.d |= 32;
                this.f9338j = i13;
            }
            int i14 = pVar.f9309c;
            if ((i14 & 32) == 32) {
                int i15 = pVar.f9314j;
                this.d |= 64;
                this.f9339k = i15;
            }
            if ((i14 & 64) == 64) {
                int i16 = pVar.f9315k;
                this.d |= 128;
                this.f9340l = i16;
            }
            if ((i14 & 128) == 128) {
                int i17 = pVar.f9316l;
                this.d |= 256;
                this.f9341m = i17;
            }
            if ((i14 & 256) == 256) {
                p pVar7 = pVar.f9317m;
                if ((this.d & 512) != 512 || (pVar3 = this.f9342n) == pVar5) {
                    this.f9342n = pVar7;
                } else {
                    c cVarN2 = p.n(pVar3);
                    cVarN2.l(pVar7);
                    this.f9342n = cVarN2.k();
                }
                this.d |= 512;
            }
            int i18 = pVar.f9309c;
            if ((i18 & 512) == 512) {
                int i19 = pVar.f9318n;
                this.d |= 1024;
                this.f9343o = i19;
            }
            if ((i18 & 1024) == 1024) {
                p pVar8 = pVar.f9319o;
                if ((this.d & 2048) != 2048 || (pVar2 = this.f9344p) == pVar5) {
                    this.f9344p = pVar8;
                } else {
                    c cVarN3 = p.n(pVar2);
                    cVarN3.l(pVar8);
                    this.f9344p = cVarN3.k();
                }
                this.d |= 2048;
            }
            int i20 = pVar.f9309c;
            if ((i20 & 2048) == 2048) {
                int i21 = pVar.f9320p;
                this.d |= 4096;
                this.f9345q = i21;
            }
            if ((i20 & 4096) == 4096) {
                int i22 = pVar.f9321q;
                this.d |= 8192;
                this.f9346r = i22;
            }
            g(pVar);
            this.f11517a = this.f11517a.c(pVar.b);
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m(C1379d c1379d, C1381f c1381f) throws Throwable {
            p pVar = null;
            try {
                try {
                    p.f9308u.getClass();
                    l(new p(c1379d, c1381f));
                } catch (C1385j e) {
                    p pVar2 = (p) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        pVar = pVar2;
                        if (pVar != null) {
                            l(pVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (pVar != null) {
                }
                throw th;
            }
        }
    }

    static {
        p pVar = new p(0);
        f9307t = pVar;
        pVar.m();
    }

    public p() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public p(c cVar) {
        super(cVar);
        this.f9322r = (byte) -1;
        this.f9323s = -1;
        this.b = cVar.f11517a;
    }

    public static c n(p pVar) {
        c cVar = new c();
        cVar.l(pVar);
        return cVar;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        AbstractC1383h.c.a aVar = new AbstractC1383h.c.a(this);
        if ((this.f9309c & 4096) == 4096) {
            c1380e.m(1, this.f9321q);
        }
        for (int i10 = 0; i10 < this.d.size(); i10++) {
            c1380e.o(2, this.d.get(i10));
        }
        if ((this.f9309c & 1) == 1) {
            boolean z4 = this.e;
            c1380e.x(3, 0);
            c1380e.q(z4 ? 1 : 0);
        }
        if ((this.f9309c & 2) == 2) {
            c1380e.m(4, this.f9310f);
        }
        if ((this.f9309c & 4) == 4) {
            c1380e.o(5, this.f9311g);
        }
        if ((this.f9309c & 16) == 16) {
            c1380e.m(6, this.f9313i);
        }
        if ((this.f9309c & 32) == 32) {
            c1380e.m(7, this.f9314j);
        }
        if ((this.f9309c & 8) == 8) {
            c1380e.m(8, this.f9312h);
        }
        if ((this.f9309c & 64) == 64) {
            c1380e.m(9, this.f9315k);
        }
        if ((this.f9309c & 256) == 256) {
            c1380e.o(10, this.f9317m);
        }
        if ((this.f9309c & 512) == 512) {
            c1380e.m(11, this.f9318n);
        }
        if ((this.f9309c & 128) == 128) {
            c1380e.m(12, this.f9316l);
        }
        if ((this.f9309c & 1024) == 1024) {
            c1380e.o(13, this.f9319o);
        }
        if ((this.f9309c & 2048) == 2048) {
            c1380e.m(14, this.f9320p);
        }
        aVar.a(200, c1380e);
        c1380e.r(this.b);
    }

    @Override // bg.InterfaceC1392q
    public final InterfaceC1391p getDefaultInstanceForType() {
        return f9307t;
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.f9323s;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f9309c & 4096) == 4096 ? C1380e.b(1, this.f9321q) : 0;
        for (int i11 = 0; i11 < this.d.size(); i11++) {
            iB += C1380e.d(2, this.d.get(i11));
        }
        if ((this.f9309c & 1) == 1) {
            iB += C1380e.h(3) + 1;
        }
        if ((this.f9309c & 2) == 2) {
            iB += C1380e.b(4, this.f9310f);
        }
        if ((this.f9309c & 4) == 4) {
            iB += C1380e.d(5, this.f9311g);
        }
        if ((this.f9309c & 16) == 16) {
            iB += C1380e.b(6, this.f9313i);
        }
        if ((this.f9309c & 32) == 32) {
            iB += C1380e.b(7, this.f9314j);
        }
        if ((this.f9309c & 8) == 8) {
            iB += C1380e.b(8, this.f9312h);
        }
        if ((this.f9309c & 64) == 64) {
            iB += C1380e.b(9, this.f9315k);
        }
        if ((this.f9309c & 256) == 256) {
            iB += C1380e.d(10, this.f9317m);
        }
        if ((this.f9309c & 512) == 512) {
            iB += C1380e.b(11, this.f9318n);
        }
        if ((this.f9309c & 128) == 128) {
            iB += C1380e.b(12, this.f9316l);
        }
        if ((this.f9309c & 1024) == 1024) {
            iB += C1380e.d(13, this.f9319o);
        }
        if ((this.f9309c & 2048) == 2048) {
            iB += C1380e.b(14, this.f9320p);
        }
        int size = this.b.size() + e() + iB;
        this.f9323s = size;
        return size;
    }

    @Override // bg.InterfaceC1392q
    public final boolean isInitialized() {
        byte b4 = this.f9322r;
        if (b4 == 1) {
            return true;
        }
        if (b4 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.d.size(); i10++) {
            if (!this.d.get(i10).isInitialized()) {
                this.f9322r = (byte) 0;
                return false;
            }
        }
        if ((this.f9309c & 4) == 4 && !this.f9311g.isInitialized()) {
            this.f9322r = (byte) 0;
            return false;
        }
        if ((this.f9309c & 256) == 256 && !this.f9317m.isInitialized()) {
            this.f9322r = (byte) 0;
            return false;
        }
        if ((this.f9309c & 1024) == 1024 && !this.f9319o.isInitialized()) {
            this.f9322r = (byte) 0;
            return false;
        }
        if (d()) {
            this.f9322r = (byte) 1;
            return true;
        }
        this.f9322r = (byte) 0;
        return false;
    }

    public final boolean l() {
        return (this.f9309c & 16) == 16;
    }

    public final void m() {
        this.d = Collections.emptyList();
        this.e = false;
        this.f9310f = 0;
        p pVar = f9307t;
        this.f9311g = pVar;
        this.f9312h = 0;
        this.f9313i = 0;
        this.f9314j = 0;
        this.f9315k = 0;
        this.f9316l = 0;
        this.f9317m = pVar;
        this.f9318n = 0;
        this.f9319o = pVar;
        this.f9320p = 0;
        this.f9321q = 0;
    }

    @Override // bg.InterfaceC1391p
    public final InterfaceC1391p.a newBuilderForType() {
        return new c();
    }

    /* JADX DEBUG: Method merged with bridge method: toBuilder()Lbg/p$a; */
    @Override // bg.InterfaceC1391p
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final c toBuilder() {
        return n(this);
    }

    public static final class b extends AbstractC1383h implements InterfaceC1392q {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final b f9324h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f9325i = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC1378c f9326a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c f9327c;
        public p d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte f9328f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f9329g;

        public static class a extends AbstractC1377b<b> {
            @Override // bg.InterfaceC1393r
            public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
                return new b(c1379d, c1381f);
            }
        }

        /* JADX INFO: renamed from: Vf.p$b$b, reason: collision with other inner class name */
        public static final class C0125b extends AbstractC1383h.a<b, C0125b> implements InterfaceC1392q {
            public int b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public c f9330c = c.INV;
            public p d = p.f9307t;
            public int e;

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
                C0125b c0125b = new C0125b();
                c0125b.k(g());
                return c0125b;
            }

            @Override // bg.AbstractC1383h.a
            /* JADX INFO: renamed from: d */
            public final AbstractC1383h.a clone() {
                C0125b c0125b = new C0125b();
                c0125b.k(g());
                return c0125b;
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
                bVar.f9327c = this.f9330c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.d = this.d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                bVar.e = this.e;
                bVar.b = i11;
                return bVar;
            }

            @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
            public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
                l(c1379d, c1381f);
                return this;
            }

            public final void k(b bVar) {
                p pVar;
                if (bVar == b.f9324h) {
                    return;
                }
                if ((bVar.b & 1) == 1) {
                    c cVar = bVar.f9327c;
                    cVar.getClass();
                    this.b = 1 | this.b;
                    this.f9330c = cVar;
                }
                if ((bVar.b & 2) == 2) {
                    p pVar2 = bVar.d;
                    if ((this.b & 2) != 2 || (pVar = this.d) == p.f9307t) {
                        this.d = pVar2;
                    } else {
                        c cVarN = p.n(pVar);
                        cVarN.l(pVar2);
                        this.d = cVarN.k();
                    }
                    this.b |= 2;
                }
                if ((bVar.b & 4) == 4) {
                    int i10 = bVar.e;
                    this.b = 4 | this.b;
                    this.e = i10;
                }
                this.f11517a = this.f11517a.c(bVar.f9326a);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b.f9325i.getClass();
                        k(new b(c1379d, c1381f));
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

        public enum c implements C1384i.a {
            IN(0),
            OUT(1),
            INV(2),
            STAR(3);


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f9333a;

            c(int i10) {
                this.f9333a = i10;
            }

            @Override // bg.C1384i.a
            public final int getNumber() {
                return this.f9333a;
            }
        }

        static {
            b bVar = new b();
            f9324h = bVar;
            bVar.f9327c = c.INV;
            bVar.d = p.f9307t;
            bVar.e = 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public b(C0125b c0125b) {
            this.f9328f = (byte) -1;
            this.f9329g = -1;
            this.f9326a = c0125b.f11517a;
        }

        @Override // bg.InterfaceC1391p
        public final void a(C1380e c1380e) throws IOException {
            getSerializedSize();
            if ((this.b & 1) == 1) {
                c1380e.l(1, this.f9327c.f9333a);
            }
            if ((this.b & 2) == 2) {
                c1380e.o(2, this.d);
            }
            if ((this.b & 4) == 4) {
                c1380e.m(3, this.e);
            }
            c1380e.r(this.f9326a);
        }

        @Override // bg.InterfaceC1391p
        public final int getSerializedSize() {
            int i10 = this.f9329g;
            if (i10 != -1) {
                return i10;
            }
            int iA = (this.b & 1) == 1 ? C1380e.a(1, this.f9327c.f9333a) : 0;
            if ((this.b & 2) == 2) {
                iA += C1380e.d(2, this.d);
            }
            if ((this.b & 4) == 4) {
                iA += C1380e.b(3, this.e);
            }
            int size = this.f9326a.size() + iA;
            this.f9329g = size;
            return size;
        }

        @Override // bg.InterfaceC1392q
        public final boolean isInitialized() {
            byte b = this.f9328f;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            if ((this.b & 2) != 2 || this.d.isInitialized()) {
                this.f9328f = (byte) 1;
                return true;
            }
            this.f9328f = (byte) 0;
            return false;
        }

        @Override // bg.InterfaceC1391p
        public final InterfaceC1391p.a newBuilderForType() {
            return new C0125b();
        }

        @Override // bg.InterfaceC1391p
        public final InterfaceC1391p.a toBuilder() {
            C0125b c0125b = new C0125b();
            c0125b.k(this);
            return c0125b;
        }

        public b() {
            this.f9328f = (byte) -1;
            this.f9329g = -1;
            this.f9326a = AbstractC1378c.f11501a;
        }

        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        public b(C1379d c1379d, C1381f c1381f) throws C1385j {
            this.f9328f = (byte) -1;
            this.f9329g = -1;
            c cVar = c.INV;
            this.f9327c = cVar;
            this.d = p.f9307t;
            boolean z4 = false;
            this.e = 0;
            AbstractC1378c.b bVar = new AbstractC1378c.b();
            C1380e c1380eJ = C1380e.j(bVar, 1);
            while (!z4) {
                try {
                    try {
                        try {
                            int iN = c1379d.n();
                            if (iN != 0) {
                                c cVarN = null;
                                c cVar2 = null;
                                if (iN == 8) {
                                    int iK = c1379d.k();
                                    if (iK == 0) {
                                        cVar2 = c.IN;
                                    } else if (iK == 1) {
                                        cVar2 = c.OUT;
                                    } else if (iK == 2) {
                                        cVar2 = cVar;
                                    } else if (iK == 3) {
                                        cVar2 = c.STAR;
                                    }
                                    if (cVar2 == null) {
                                        c1380eJ.v(iN);
                                        c1380eJ.v(iK);
                                    } else {
                                        this.b |= 1;
                                        this.f9327c = cVar2;
                                    }
                                } else if (iN == 18) {
                                    if ((this.b & 2) == 2) {
                                        p pVar = this.d;
                                        pVar.getClass();
                                        cVarN = p.n(pVar);
                                    }
                                    p pVar2 = (p) c1379d.g(p.f9308u, c1381f);
                                    this.d = pVar2;
                                    if (cVarN != null) {
                                        cVarN.l(pVar2);
                                        this.d = cVarN.k();
                                    }
                                    this.b |= 2;
                                } else if (iN != 24) {
                                    if (!c1379d.q(iN, c1380eJ)) {
                                    }
                                } else {
                                    this.b |= 4;
                                    this.e = c1379d.k();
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
                        this.f9326a = bVar.c();
                        throw th3;
                    }
                    this.f9326a = bVar.c();
                    throw th2;
                }
            }
            try {
                c1380eJ.i();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f9326a = bVar.c();
                throw th4;
            }
            this.f9326a = bVar.c();
        }
    }

    public p(int i10) {
        this.f9322r = (byte) -1;
        this.f9323s = -1;
        this.b = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public p(C1379d c1379d, C1381f c1381f) throws C1385j {
        this.f9322r = (byte) -1;
        this.f9323s = -1;
        m();
        AbstractC1378c.b bVar = new AbstractC1378c.b();
        C1380e c1380eJ = C1380e.j(bVar, 1);
        boolean z4 = false;
        boolean z7 = false;
        while (!z4) {
            try {
                try {
                    int iN = c1379d.n();
                    a aVar = f9308u;
                    c cVarN = null;
                    switch (iN) {
                        case 0:
                            break;
                        case 8:
                            this.f9309c |= 4096;
                            this.f9321q = c1379d.k();
                            continue;
                        case 18:
                            if (!z7) {
                                this.d = new ArrayList();
                                z7 = true;
                            }
                            this.d.add((b) c1379d.g(b.f9325i, c1381f));
                            continue;
                        case 24:
                            this.f9309c |= 1;
                            this.e = c1379d.l() != 0;
                            continue;
                        case 32:
                            this.f9309c |= 2;
                            this.f9310f = c1379d.k();
                            continue;
                        case 42:
                            if ((this.f9309c & 4) == 4) {
                                p pVar = this.f9311g;
                                pVar.getClass();
                                cVarN = n(pVar);
                            }
                            p pVar2 = (p) c1379d.g(aVar, c1381f);
                            this.f9311g = pVar2;
                            if (cVarN != null) {
                                cVarN.l(pVar2);
                                this.f9311g = cVarN.k();
                            }
                            this.f9309c |= 4;
                            continue;
                        case 48:
                            this.f9309c |= 16;
                            this.f9313i = c1379d.k();
                            continue;
                        case 56:
                            this.f9309c |= 32;
                            this.f9314j = c1379d.k();
                            continue;
                        case 64:
                            this.f9309c |= 8;
                            this.f9312h = c1379d.k();
                            continue;
                        case 72:
                            this.f9309c |= 64;
                            this.f9315k = c1379d.k();
                            continue;
                        case 82:
                            if ((this.f9309c & 256) == 256) {
                                p pVar3 = this.f9317m;
                                pVar3.getClass();
                                cVarN = n(pVar3);
                            }
                            p pVar4 = (p) c1379d.g(aVar, c1381f);
                            this.f9317m = pVar4;
                            if (cVarN != null) {
                                cVarN.l(pVar4);
                                this.f9317m = cVarN.k();
                            }
                            this.f9309c |= 256;
                            continue;
                        case 88:
                            this.f9309c |= 512;
                            this.f9318n = c1379d.k();
                            continue;
                        case 96:
                            this.f9309c |= 128;
                            this.f9316l = c1379d.k();
                            continue;
                        case 106:
                            if ((this.f9309c & 1024) == 1024) {
                                p pVar5 = this.f9319o;
                                pVar5.getClass();
                                cVarN = n(pVar5);
                            }
                            p pVar6 = (p) c1379d.g(aVar, c1381f);
                            this.f9319o = pVar6;
                            if (cVarN != null) {
                                cVarN.l(pVar6);
                                this.f9319o = cVarN.k();
                            }
                            this.f9309c |= 1024;
                            continue;
                        case 112:
                            this.f9309c |= 2048;
                            this.f9320p = c1379d.k();
                            continue;
                        default:
                            if (!j(c1379d, c1380eJ, c1381f, iN)) {
                            }
                            break;
                    }
                    z4 = true;
                } catch (Throwable th2) {
                    if (z7) {
                        this.d = Collections.unmodifiableList(this.d);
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
        if (z7) {
            this.d = Collections.unmodifiableList(this.d);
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
