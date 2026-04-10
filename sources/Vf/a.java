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
public final class a extends AbstractC1383h implements InterfaceC1392q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f9051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0117a f9052h = new C0117a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1378c f9053a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9054c;
    public List<b> d;
    public byte e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9055f;

    /* JADX INFO: renamed from: Vf.a$a, reason: collision with other inner class name */
    public static class C0117a extends AbstractC1377b<a> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new a(c1379d, c1381f);
        }
    }

    public static final class c extends AbstractC1383h.a<a, c> implements InterfaceC1392q {
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9097c;
        public List<b> d = Collections.emptyList();

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            a aVarG = g();
            if (aVarG.isInitialized()) {
                return aVarG;
            }
            throw new C1397v();
        }

        @Override // bg.AbstractC1383h.a
        public final Object clone() throws CloneNotSupportedException {
            c cVar = new c();
            cVar.k(g());
            return cVar;
        }

        @Override // bg.AbstractC1383h.a
        /* JADX INFO: renamed from: d */
        public final AbstractC1383h.a clone() {
            c cVar = new c();
            cVar.k(g());
            return cVar;
        }

        @Override // bg.AbstractC1383h.a
        public final /* bridge */ /* synthetic */ AbstractC1383h.a e(AbstractC1383h abstractC1383h) {
            k((a) abstractC1383h);
            return this;
        }

        public final a g() {
            a aVar = new a(this);
            int i10 = this.b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            aVar.f9054c = this.f9097c;
            if ((i10 & 2) == 2) {
                this.d = Collections.unmodifiableList(this.d);
                this.b &= -3;
            }
            aVar.d = this.d;
            aVar.b = i11;
            return aVar;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            l(c1379d, c1381f);
            return this;
        }

        public final void k(a aVar) {
            if (aVar == a.f9051g) {
                return;
            }
            if ((aVar.b & 1) == 1) {
                int i10 = aVar.f9054c;
                this.b = 1 | this.b;
                this.f9097c = i10;
            }
            if (!aVar.d.isEmpty()) {
                if (this.d.isEmpty()) {
                    this.d = aVar.d;
                    this.b &= -3;
                } else {
                    if ((this.b & 2) != 2) {
                        this.d = new ArrayList(this.d);
                        this.b |= 2;
                    }
                    this.d.addAll(aVar.d);
                }
            }
            this.f11517a = this.f11517a.c(aVar.f9053a);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0019  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
            a aVar = null;
            try {
                try {
                    k((a) a.f9052h.a(c1379d, c1381f));
                } catch (C1385j e) {
                    a aVar2 = (a) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar = aVar2;
                        if (aVar != null) {
                            k(aVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (aVar != null) {
                }
                throw th;
            }
        }
    }

    static {
        a aVar = new a();
        f9051g = aVar;
        aVar.f9054c = 0;
        aVar.d = Collections.emptyList();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public a(c cVar) {
        this.e = (byte) -1;
        this.f9055f = -1;
        this.f9053a = cVar.f11517a;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        if ((this.b & 1) == 1) {
            c1380e.m(1, this.f9054c);
        }
        for (int i10 = 0; i10 < this.d.size(); i10++) {
            c1380e.o(2, this.d.get(i10));
        }
        c1380e.r(this.f9053a);
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.f9055f;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.b & 1) == 1 ? C1380e.b(1, this.f9054c) : 0;
        for (int i11 = 0; i11 < this.d.size(); i11++) {
            iB += C1380e.d(2, this.d.get(i11));
        }
        int size = this.f9053a.size() + iB;
        this.f9055f = size;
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
        if ((this.b & 1) != 1) {
            this.e = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.d.size(); i10++) {
            if (!this.d.get(i10).isInitialized()) {
                this.e = (byte) 0;
                return false;
            }
        }
        this.e = (byte) 1;
        return true;
    }

    @Override // bg.InterfaceC1391p
    public final InterfaceC1391p.a newBuilderForType() {
        return new c();
    }

    @Override // bg.InterfaceC1391p
    public final InterfaceC1391p.a toBuilder() {
        c cVar = new c();
        cVar.k(this);
        return cVar;
    }

    public static final class b extends AbstractC1383h implements InterfaceC1392q {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f9056g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final C0118a f9057h = new C0118a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC1378c f9058a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9059c;
        public c d;
        public byte e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f9060f;

        /* JADX INFO: renamed from: Vf.a$b$a, reason: collision with other inner class name */
        public static class C0118a extends AbstractC1377b<b> {
            @Override // bg.InterfaceC1393r
            public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
                return new b(c1379d, c1381f);
            }
        }

        /* JADX INFO: renamed from: Vf.a$b$b, reason: collision with other inner class name */
        public static final class C0119b extends AbstractC1383h.a<b, C0119b> implements InterfaceC1392q {
            public int b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f9061c;
            public c d = c.f9062p;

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
                C0119b c0119b = new C0119b();
                c0119b.k(g());
                return c0119b;
            }

            @Override // bg.AbstractC1383h.a
            /* JADX INFO: renamed from: d */
            public final AbstractC1383h.a clone() {
                C0119b c0119b = new C0119b();
                c0119b.k(g());
                return c0119b;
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
                bVar.f9059c = this.f9061c;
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
                c cVar;
                if (bVar == b.f9056g) {
                    return;
                }
                int i10 = bVar.b;
                if ((i10 & 1) == 1) {
                    int i11 = bVar.f9059c;
                    this.b = 1 | this.b;
                    this.f9061c = i11;
                }
                if ((i10 & 2) == 2) {
                    c cVar2 = bVar.d;
                    if ((this.b & 2) != 2 || (cVar = this.d) == c.f9062p) {
                        this.d = cVar2;
                    } else {
                        c.C0121b c0121b = new c.C0121b();
                        c0121b.k(cVar);
                        c0121b.k(cVar2);
                        this.d = c0121b.g();
                    }
                    this.b |= 2;
                }
                this.f11517a = this.f11517a.c(bVar.f9058a);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b.f9057h.getClass();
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

        static {
            b bVar = new b();
            f9056g = bVar;
            bVar.f9059c = 0;
            bVar.d = c.f9062p;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public b(C0119b c0119b) {
            this.e = (byte) -1;
            this.f9060f = -1;
            this.f9058a = c0119b.f11517a;
        }

        @Override // bg.InterfaceC1391p
        public final void a(C1380e c1380e) throws IOException {
            getSerializedSize();
            if ((this.b & 1) == 1) {
                c1380e.m(1, this.f9059c);
            }
            if ((this.b & 2) == 2) {
                c1380e.o(2, this.d);
            }
            c1380e.r(this.f9058a);
        }

        @Override // bg.InterfaceC1391p
        public final int getSerializedSize() {
            int i10 = this.f9060f;
            if (i10 != -1) {
                return i10;
            }
            int iB = (this.b & 1) == 1 ? C1380e.b(1, this.f9059c) : 0;
            if ((this.b & 2) == 2) {
                iB += C1380e.d(2, this.d);
            }
            int size = this.f9058a.size() + iB;
            this.f9060f = size;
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
            int i10 = this.b;
            if ((i10 & 1) != 1) {
                this.e = (byte) 0;
                return false;
            }
            if ((i10 & 2) != 2) {
                this.e = (byte) 0;
                return false;
            }
            if (this.d.isInitialized()) {
                this.e = (byte) 1;
                return true;
            }
            this.e = (byte) 0;
            return false;
        }

        @Override // bg.InterfaceC1391p
        public final InterfaceC1391p.a newBuilderForType() {
            return new C0119b();
        }

        @Override // bg.InterfaceC1391p
        public final InterfaceC1391p.a toBuilder() {
            C0119b c0119b = new C0119b();
            c0119b.k(this);
            return c0119b;
        }

        public static final class c extends AbstractC1383h implements InterfaceC1392q {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            public static final c f9062p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final C0120a f9063q = new C0120a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final AbstractC1378c f9064a;
            public int b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public EnumC0122c f9065c;
            public long d;
            public float e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public double f9066f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public int f9067g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public int f9068h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public int f9069i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public a f9070j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public List<c> f9071k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public int f9072l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public int f9073m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public byte f9074n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            public int f9075o;

            /* JADX INFO: renamed from: Vf.a$b$c$a, reason: collision with other inner class name */
            public static class C0120a extends AbstractC1377b<c> {
                @Override // bg.InterfaceC1393r
                public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
                    return new c(c1379d, c1381f);
                }
            }

            /* JADX INFO: renamed from: Vf.a$b$c$b, reason: collision with other inner class name */
            public static final class C0121b extends AbstractC1383h.a<c, C0121b> implements InterfaceC1392q {
                public int b;
                public long d;
                public float e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public double f9077f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public int f9078g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public int f9079h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public int f9080i;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public int f9083l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public int f9084m;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public EnumC0122c f9076c = EnumC0122c.BYTE;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public a f9081j = a.f9051g;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public List<c> f9082k = Collections.emptyList();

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
                    C0121b c0121b = new C0121b();
                    c0121b.k(g());
                    return c0121b;
                }

                @Override // bg.AbstractC1383h.a
                /* JADX INFO: renamed from: d */
                public final AbstractC1383h.a clone() {
                    C0121b c0121b = new C0121b();
                    c0121b.k(g());
                    return c0121b;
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
                    cVar.f9065c = this.f9076c;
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
                    cVar.f9066f = this.f9077f;
                    if ((i10 & 16) == 16) {
                        i11 |= 16;
                    }
                    cVar.f9067g = this.f9078g;
                    if ((i10 & 32) == 32) {
                        i11 |= 32;
                    }
                    cVar.f9068h = this.f9079h;
                    if ((i10 & 64) == 64) {
                        i11 |= 64;
                    }
                    cVar.f9069i = this.f9080i;
                    if ((i10 & 128) == 128) {
                        i11 |= 128;
                    }
                    cVar.f9070j = this.f9081j;
                    if ((i10 & 256) == 256) {
                        this.f9082k = Collections.unmodifiableList(this.f9082k);
                        this.b &= -257;
                    }
                    cVar.f9071k = this.f9082k;
                    if ((i10 & 512) == 512) {
                        i11 |= 256;
                    }
                    cVar.f9072l = this.f9083l;
                    if ((i10 & 1024) == 1024) {
                        i11 |= 512;
                    }
                    cVar.f9073m = this.f9084m;
                    cVar.b = i11;
                    return cVar;
                }

                @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
                public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
                    l(c1379d, c1381f);
                    return this;
                }

                public final void k(c cVar) {
                    a aVar;
                    if (cVar == c.f9062p) {
                        return;
                    }
                    if ((cVar.b & 1) == 1) {
                        EnumC0122c enumC0122c = cVar.f9065c;
                        enumC0122c.getClass();
                        this.b = 1 | this.b;
                        this.f9076c = enumC0122c;
                    }
                    int i10 = cVar.b;
                    if ((i10 & 2) == 2) {
                        long j10 = cVar.d;
                        this.b |= 2;
                        this.d = j10;
                    }
                    if ((i10 & 4) == 4) {
                        float f10 = cVar.e;
                        this.b = 4 | this.b;
                        this.e = f10;
                    }
                    if ((i10 & 8) == 8) {
                        double d = cVar.f9066f;
                        this.b |= 8;
                        this.f9077f = d;
                    }
                    if ((i10 & 16) == 16) {
                        int i11 = cVar.f9067g;
                        this.b = 16 | this.b;
                        this.f9078g = i11;
                    }
                    if ((i10 & 32) == 32) {
                        int i12 = cVar.f9068h;
                        this.b = 32 | this.b;
                        this.f9079h = i12;
                    }
                    if ((i10 & 64) == 64) {
                        int i13 = cVar.f9069i;
                        this.b = 64 | this.b;
                        this.f9080i = i13;
                    }
                    if ((i10 & 128) == 128) {
                        a aVar2 = cVar.f9070j;
                        if ((this.b & 128) != 128 || (aVar = this.f9081j) == a.f9051g) {
                            this.f9081j = aVar2;
                        } else {
                            c cVar2 = new c();
                            cVar2.k(aVar);
                            cVar2.k(aVar2);
                            this.f9081j = cVar2.g();
                        }
                        this.b |= 128;
                    }
                    if (!cVar.f9071k.isEmpty()) {
                        if (this.f9082k.isEmpty()) {
                            this.f9082k = cVar.f9071k;
                            this.b &= -257;
                        } else {
                            if ((this.b & 256) != 256) {
                                this.f9082k = new ArrayList(this.f9082k);
                                this.b |= 256;
                            }
                            this.f9082k.addAll(cVar.f9071k);
                        }
                    }
                    int i14 = cVar.b;
                    if ((i14 & 256) == 256) {
                        int i15 = cVar.f9072l;
                        this.b |= 512;
                        this.f9083l = i15;
                    }
                    if ((i14 & 512) == 512) {
                        int i16 = cVar.f9073m;
                        this.b |= 1024;
                        this.f9084m = i16;
                    }
                    this.f11517a = this.f11517a.c(cVar.f9064a);
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void l(C1379d c1379d, C1381f c1381f) throws Throwable {
                    c cVar = null;
                    try {
                        try {
                            c.f9063q.getClass();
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

            /* JADX INFO: renamed from: Vf.a$b$c$c, reason: collision with other inner class name */
            public enum EnumC0122c implements C1384i.a {
                BYTE(0),
                CHAR(1),
                SHORT(2),
                INT(3),
                LONG(4),
                FLOAT(5),
                DOUBLE(6),
                BOOLEAN(7),
                STRING(8),
                CLASS(9),
                ENUM(10),
                ANNOTATION(11),
                ARRAY(12);


                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final int f9096a;

                EnumC0122c(int i10) {
                    this.f9096a = i10;
                }

                public static EnumC0122c a(int i10) {
                    switch (i10) {
                        case 0:
                            return BYTE;
                        case 1:
                            return CHAR;
                        case 2:
                            return SHORT;
                        case 3:
                            return INT;
                        case 4:
                            return LONG;
                        case 5:
                            return FLOAT;
                        case 6:
                            return DOUBLE;
                        case 7:
                            return BOOLEAN;
                        case 8:
                            return STRING;
                        case 9:
                            return CLASS;
                        case 10:
                            return ENUM;
                        case 11:
                            return ANNOTATION;
                        case 12:
                            return ARRAY;
                        default:
                            return null;
                    }
                }

                @Override // bg.C1384i.a
                public final int getNumber() {
                    return this.f9096a;
                }
            }

            static {
                c cVar = new c();
                f9062p = cVar;
                cVar.d();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public c(C0121b c0121b) {
                this.f9074n = (byte) -1;
                this.f9075o = -1;
                this.f9064a = c0121b.f11517a;
            }

            @Override // bg.InterfaceC1391p
            public final void a(C1380e c1380e) throws IOException {
                getSerializedSize();
                if ((this.b & 1) == 1) {
                    c1380e.l(1, this.f9065c.f9096a);
                }
                if ((this.b & 2) == 2) {
                    long j10 = this.d;
                    c1380e.x(2, 0);
                    c1380e.w((j10 >> 63) ^ (j10 << 1));
                }
                if ((this.b & 4) == 4) {
                    float f10 = this.e;
                    c1380e.x(3, 5);
                    c1380e.t(Float.floatToRawIntBits(f10));
                }
                if ((this.b & 8) == 8) {
                    double d = this.f9066f;
                    c1380e.x(4, 1);
                    c1380e.u(Double.doubleToRawLongBits(d));
                }
                if ((this.b & 16) == 16) {
                    c1380e.m(5, this.f9067g);
                }
                if ((this.b & 32) == 32) {
                    c1380e.m(6, this.f9068h);
                }
                if ((this.b & 64) == 64) {
                    c1380e.m(7, this.f9069i);
                }
                if ((this.b & 128) == 128) {
                    c1380e.o(8, this.f9070j);
                }
                for (int i10 = 0; i10 < this.f9071k.size(); i10++) {
                    c1380e.o(9, this.f9071k.get(i10));
                }
                if ((this.b & 512) == 512) {
                    c1380e.m(10, this.f9073m);
                }
                if ((this.b & 256) == 256) {
                    c1380e.m(11, this.f9072l);
                }
                c1380e.r(this.f9064a);
            }

            public final void d() {
                this.f9065c = EnumC0122c.BYTE;
                this.d = 0L;
                this.e = 0.0f;
                this.f9066f = 0.0d;
                this.f9067g = 0;
                this.f9068h = 0;
                this.f9069i = 0;
                this.f9070j = a.f9051g;
                this.f9071k = Collections.emptyList();
                this.f9072l = 0;
                this.f9073m = 0;
            }

            @Override // bg.InterfaceC1391p
            public final int getSerializedSize() {
                int i10 = this.f9075o;
                if (i10 != -1) {
                    return i10;
                }
                int iA = (this.b & 1) == 1 ? C1380e.a(1, this.f9065c.f9096a) : 0;
                if ((this.b & 2) == 2) {
                    long j10 = this.d;
                    iA += C1380e.g((j10 >> 63) ^ (j10 << 1)) + C1380e.h(2);
                }
                if ((this.b & 4) == 4) {
                    iA += C1380e.h(3) + 4;
                }
                if ((this.b & 8) == 8) {
                    iA += C1380e.h(4) + 8;
                }
                if ((this.b & 16) == 16) {
                    iA += C1380e.b(5, this.f9067g);
                }
                if ((this.b & 32) == 32) {
                    iA += C1380e.b(6, this.f9068h);
                }
                if ((this.b & 64) == 64) {
                    iA += C1380e.b(7, this.f9069i);
                }
                if ((this.b & 128) == 128) {
                    iA += C1380e.d(8, this.f9070j);
                }
                for (int i11 = 0; i11 < this.f9071k.size(); i11++) {
                    iA += C1380e.d(9, this.f9071k.get(i11));
                }
                if ((this.b & 512) == 512) {
                    iA += C1380e.b(10, this.f9073m);
                }
                if ((this.b & 256) == 256) {
                    iA += C1380e.b(11, this.f9072l);
                }
                int size = this.f9064a.size() + iA;
                this.f9075o = size;
                return size;
            }

            @Override // bg.InterfaceC1392q
            public final boolean isInitialized() {
                byte b = this.f9074n;
                if (b == 1) {
                    return true;
                }
                if (b == 0) {
                    return false;
                }
                if ((this.b & 128) == 128 && !this.f9070j.isInitialized()) {
                    this.f9074n = (byte) 0;
                    return false;
                }
                for (int i10 = 0; i10 < this.f9071k.size(); i10++) {
                    if (!this.f9071k.get(i10).isInitialized()) {
                        this.f9074n = (byte) 0;
                        return false;
                    }
                }
                this.f9074n = (byte) 1;
                return true;
            }

            @Override // bg.InterfaceC1391p
            public final InterfaceC1391p.a newBuilderForType() {
                return new C0121b();
            }

            @Override // bg.InterfaceC1391p
            public final InterfaceC1391p.a toBuilder() {
                C0121b c0121b = new C0121b();
                c0121b.k(this);
                return c0121b;
            }

            public c() {
                this.f9074n = (byte) -1;
                this.f9075o = -1;
                this.f9064a = AbstractC1378c.f11501a;
            }

            /* JADX DEBUG: Failed to insert an additional move for type inference into block B:65:0x001b */
            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v0 */
            /* JADX WARN: Type inference failed for: r5v1 */
            /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
            public c(C1379d c1379d, C1381f c1381f) throws C1385j {
                c cVar;
                this.f9074n = (byte) -1;
                this.f9075o = -1;
                d();
                AbstractC1378c.b bVar = new AbstractC1378c.b();
                C1380e c1380eJ = C1380e.j(bVar, 1);
                boolean z4 = false;
                char c6 = 0;
                while (true) {
                    ?? Q10 = 256;
                    if (!z4) {
                        try {
                            try {
                                int iN = c1379d.n();
                                switch (iN) {
                                    case 0:
                                        z4 = true;
                                        break;
                                    case 8:
                                        int iK = c1379d.k();
                                        EnumC0122c enumC0122cA = EnumC0122c.a(iK);
                                        if (enumC0122cA == null) {
                                            c1380eJ.v(iN);
                                            c1380eJ.v(iK);
                                        } else {
                                            this.b |= 1;
                                            this.f9065c = enumC0122cA;
                                        }
                                        break;
                                    case 16:
                                        this.b |= 2;
                                        long jL = c1379d.l();
                                        this.d = (-(jL & 1)) ^ (jL >>> 1);
                                        break;
                                    case 29:
                                        this.b |= 4;
                                        this.e = Float.intBitsToFloat(c1379d.i());
                                        break;
                                    case 33:
                                        this.b |= 8;
                                        this.f9066f = Double.longBitsToDouble(c1379d.j());
                                        break;
                                    case 40:
                                        this.b |= 16;
                                        this.f9067g = c1379d.k();
                                        break;
                                    case 48:
                                        this.b |= 32;
                                        this.f9068h = c1379d.k();
                                        break;
                                    case 56:
                                        this.b |= 64;
                                        this.f9069i = c1379d.k();
                                        break;
                                    case 66:
                                        if ((this.b & 128) == 128) {
                                            a aVar = this.f9070j;
                                            aVar.getClass();
                                            cVar = new c();
                                            cVar.k(aVar);
                                        } else {
                                            cVar = null;
                                        }
                                        a aVar2 = (a) c1379d.g(a.f9052h, c1381f);
                                        this.f9070j = aVar2;
                                        if (cVar != null) {
                                            cVar.k(aVar2);
                                            this.f9070j = cVar.g();
                                        }
                                        this.b |= 128;
                                        break;
                                    case 74:
                                        if ((c6 & 256) != 256) {
                                            this.f9071k = new ArrayList();
                                            c6 = 256;
                                        }
                                        this.f9071k.add((c) c1379d.g(f9063q, c1381f));
                                        break;
                                    case 80:
                                        this.b |= 512;
                                        this.f9073m = c1379d.k();
                                        break;
                                    case 88:
                                        this.b |= 256;
                                        this.f9072l = c1379d.k();
                                        break;
                                    default:
                                        Q10 = c1379d.q(iN, c1380eJ);
                                        if (Q10 == 0) {
                                            z4 = true;
                                        }
                                        break;
                                }
                            } catch (C1385j e) {
                                e.f11526a = this;
                                throw e;
                            } catch (IOException e2) {
                                C1385j c1385j = new C1385j(e2.getMessage());
                                c1385j.f11526a = this;
                                throw c1385j;
                            }
                        } catch (Throwable th2) {
                            if ((c6 & 256) == Q10) {
                                this.f9071k = Collections.unmodifiableList(this.f9071k);
                            }
                            try {
                                c1380eJ.i();
                            } catch (IOException unused) {
                            } catch (Throwable th3) {
                                this.f9064a = bVar.c();
                                throw th3;
                            }
                            this.f9064a = bVar.c();
                            throw th2;
                        }
                    } else {
                        if ((c6 & 256) == 256) {
                            this.f9071k = Collections.unmodifiableList(this.f9071k);
                        }
                        try {
                            c1380eJ.i();
                        } catch (IOException unused2) {
                        } catch (Throwable th4) {
                            this.f9064a = bVar.c();
                            throw th4;
                        }
                        this.f9064a = bVar.c();
                        return;
                    }
                }
            }
        }

        public b() {
            this.e = (byte) -1;
            this.f9060f = -1;
            this.f9058a = AbstractC1378c.f11501a;
        }

        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        public b(C1379d c1379d, C1381f c1381f) throws C1385j {
            c.C0121b c0121b;
            this.e = (byte) -1;
            this.f9060f = -1;
            boolean z4 = false;
            this.f9059c = 0;
            this.d = c.f9062p;
            AbstractC1378c.b bVar = new AbstractC1378c.b();
            C1380e c1380eJ = C1380e.j(bVar, 1);
            while (!z4) {
                try {
                    try {
                        int iN = c1379d.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.b |= 1;
                                this.f9059c = c1379d.k();
                            } else if (iN != 18) {
                                if (!c1379d.q(iN, c1380eJ)) {
                                }
                            } else {
                                if ((this.b & 2) == 2) {
                                    c cVar = this.d;
                                    cVar.getClass();
                                    c0121b = new c.C0121b();
                                    c0121b.k(cVar);
                                } else {
                                    c0121b = null;
                                }
                                c cVar2 = (c) c1379d.g(c.f9063q, c1381f);
                                this.d = cVar2;
                                if (c0121b != null) {
                                    c0121b.k(cVar2);
                                    this.d = c0121b.g();
                                }
                                this.b |= 2;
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
                        this.f9058a = bVar.c();
                        throw th3;
                    }
                    this.f9058a = bVar.c();
                    throw th2;
                }
            }
            try {
                c1380eJ.i();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f9058a = bVar.c();
                throw th4;
            }
            this.f9058a = bVar.c();
        }
    }

    public a() {
        this.e = (byte) -1;
        this.f9055f = -1;
        this.f9053a = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public a(C1379d c1379d, C1381f c1381f) throws C1385j {
        this.e = (byte) -1;
        this.f9055f = -1;
        boolean z4 = false;
        this.f9054c = 0;
        this.d = Collections.emptyList();
        AbstractC1378c.b bVar = new AbstractC1378c.b();
        C1380e c1380eJ = C1380e.j(bVar, 1);
        char c6 = 0;
        while (!z4) {
            try {
                try {
                    try {
                        int iN = c1379d.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.b |= 1;
                                this.f9054c = c1379d.k();
                            } else if (iN != 18) {
                                if (!c1379d.q(iN, c1380eJ)) {
                                }
                            } else {
                                if ((c6 & 2) != 2) {
                                    this.d = new ArrayList();
                                    c6 = 2;
                                }
                                this.d.add((b) c1379d.g(b.f9057h, c1381f));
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
                if ((c6 & 2) == 2) {
                    this.d = Collections.unmodifiableList(this.d);
                }
                try {
                    c1380eJ.i();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f9053a = bVar.c();
                    throw th3;
                }
                this.f9053a = bVar.c();
                throw th2;
            }
        }
        if ((c6 & 2) == 2) {
            this.d = Collections.unmodifiableList(this.d);
        }
        try {
            c1380eJ.i();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f9053a = bVar.c();
            throw th4;
        }
        this.f9053a = bVar.c();
    }
}
