package Vf;

import A.S;
import Vf.d;
import Vf.p;
import Vf.s;
import androidx.recyclerview.widget.ItemTouchHelper;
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
public final class h extends AbstractC1383h.c<h> {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final h f9204u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f9205w = new a();
    public final AbstractC1378c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9206c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f9208g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<r> f9210i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p f9211j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9212k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List<p> f9213l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List<Integer> f9214m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9215n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List<t> f9216o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public s f9217p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public List<Integer> f9218q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public d f9219r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte f9220s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f9221t;

    public static class a extends AbstractC1377b<h> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new h(c1379d, c1381f);
        }
    }

    public static final class b extends AbstractC1383h.b<h, b> {
        public int d;
        public int e = 6;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f9222f = 6;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f9223g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public p f9224h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f9225i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public List<r> f9226j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public p f9227k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f9228l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public List<p> f9229m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public List<Integer> f9230n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public List<t> f9231o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public s f9232p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public List<Integer> f9233q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public d f9234r;

        public b() {
            p pVar = p.f9307t;
            this.f9224h = pVar;
            this.f9226j = Collections.emptyList();
            this.f9227k = pVar;
            this.f9229m = Collections.emptyList();
            this.f9230n = Collections.emptyList();
            this.f9231o = Collections.emptyList();
            this.f9232p = s.f9384g;
            this.f9233q = Collections.emptyList();
            this.f9234r = d.e;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            h hVarK = k();
            if (hVarK.isInitialized()) {
                return hVarK;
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
            l((h) abstractC1383h);
            return this;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        public final h k() {
            h hVar = new h(this);
            int i10 = this.d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            hVar.d = this.e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            hVar.e = this.f9222f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            hVar.f9207f = this.f9223g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            hVar.f9208g = this.f9224h;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            hVar.f9209h = this.f9225i;
            if ((i10 & 32) == 32) {
                this.f9226j = Collections.unmodifiableList(this.f9226j);
                this.d &= -33;
            }
            hVar.f9210i = this.f9226j;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            hVar.f9211j = this.f9227k;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            hVar.f9212k = this.f9228l;
            if ((this.d & 256) == 256) {
                this.f9229m = Collections.unmodifiableList(this.f9229m);
                this.d &= -257;
            }
            hVar.f9213l = this.f9229m;
            if ((this.d & 512) == 512) {
                this.f9230n = Collections.unmodifiableList(this.f9230n);
                this.d &= -513;
            }
            hVar.f9214m = this.f9230n;
            if ((this.d & 1024) == 1024) {
                this.f9231o = Collections.unmodifiableList(this.f9231o);
                this.d &= -1025;
            }
            hVar.f9216o = this.f9231o;
            if ((i10 & 2048) == 2048) {
                i11 |= 128;
            }
            hVar.f9217p = this.f9232p;
            if ((this.d & 4096) == 4096) {
                this.f9233q = Collections.unmodifiableList(this.f9233q);
                this.d &= -4097;
            }
            hVar.f9218q = this.f9233q;
            if ((i10 & 8192) == 8192) {
                i11 |= 256;
            }
            hVar.f9219r = this.f9234r;
            hVar.f9206c = i11;
            return hVar;
        }

        public final void l(h hVar) {
            d dVar;
            s sVar;
            p pVar;
            p pVar2;
            if (hVar == h.f9204u) {
                return;
            }
            int i10 = hVar.f9206c;
            if ((i10 & 1) == 1) {
                int i11 = hVar.d;
                this.d = 1 | this.d;
                this.e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = hVar.e;
                this.d = 2 | this.d;
                this.f9222f = i12;
            }
            if ((i10 & 4) == 4) {
                int i13 = hVar.f9207f;
                this.d = 4 | this.d;
                this.f9223g = i13;
            }
            if ((i10 & 8) == 8) {
                p pVar3 = hVar.f9208g;
                if ((this.d & 8) != 8 || (pVar2 = this.f9224h) == p.f9307t) {
                    this.f9224h = pVar3;
                } else {
                    p.c cVarN = p.n(pVar2);
                    cVarN.l(pVar3);
                    this.f9224h = cVarN.k();
                }
                this.d |= 8;
            }
            if ((hVar.f9206c & 16) == 16) {
                int i14 = hVar.f9209h;
                this.d = 16 | this.d;
                this.f9225i = i14;
            }
            if (!hVar.f9210i.isEmpty()) {
                if (this.f9226j.isEmpty()) {
                    this.f9226j = hVar.f9210i;
                    this.d &= -33;
                } else {
                    if ((this.d & 32) != 32) {
                        this.f9226j = new ArrayList(this.f9226j);
                        this.d |= 32;
                    }
                    this.f9226j.addAll(hVar.f9210i);
                }
            }
            if (hVar.l()) {
                p pVar4 = hVar.f9211j;
                if ((this.d & 64) != 64 || (pVar = this.f9227k) == p.f9307t) {
                    this.f9227k = pVar4;
                } else {
                    p.c cVarN2 = p.n(pVar);
                    cVarN2.l(pVar4);
                    this.f9227k = cVarN2.k();
                }
                this.d |= 64;
            }
            if ((hVar.f9206c & 64) == 64) {
                int i15 = hVar.f9212k;
                this.d |= 128;
                this.f9228l = i15;
            }
            if (!hVar.f9213l.isEmpty()) {
                if (this.f9229m.isEmpty()) {
                    this.f9229m = hVar.f9213l;
                    this.d &= -257;
                } else {
                    if ((this.d & 256) != 256) {
                        this.f9229m = new ArrayList(this.f9229m);
                        this.d |= 256;
                    }
                    this.f9229m.addAll(hVar.f9213l);
                }
            }
            if (!hVar.f9214m.isEmpty()) {
                if (this.f9230n.isEmpty()) {
                    this.f9230n = hVar.f9214m;
                    this.d &= -513;
                } else {
                    if ((this.d & 512) != 512) {
                        this.f9230n = new ArrayList(this.f9230n);
                        this.d |= 512;
                    }
                    this.f9230n.addAll(hVar.f9214m);
                }
            }
            if (!hVar.f9216o.isEmpty()) {
                if (this.f9231o.isEmpty()) {
                    this.f9231o = hVar.f9216o;
                    this.d &= -1025;
                } else {
                    if ((this.d & 1024) != 1024) {
                        this.f9231o = new ArrayList(this.f9231o);
                        this.d |= 1024;
                    }
                    this.f9231o.addAll(hVar.f9216o);
                }
            }
            if ((hVar.f9206c & 128) == 128) {
                s sVar2 = hVar.f9217p;
                if ((this.d & 2048) != 2048 || (sVar = this.f9232p) == s.f9384g) {
                    this.f9232p = sVar2;
                } else {
                    s.b bVarD = s.d(sVar);
                    bVarD.k(sVar2);
                    this.f9232p = bVarD.g();
                }
                this.d |= 2048;
            }
            if (!hVar.f9218q.isEmpty()) {
                if (this.f9233q.isEmpty()) {
                    this.f9233q = hVar.f9218q;
                    this.d &= -4097;
                } else {
                    if ((this.d & 4096) != 4096) {
                        this.f9233q = new ArrayList(this.f9233q);
                        this.d |= 4096;
                    }
                    this.f9233q.addAll(hVar.f9218q);
                }
            }
            if ((hVar.f9206c & 256) == 256) {
                d dVar2 = hVar.f9219r;
                if ((this.d & 8192) != 8192 || (dVar = this.f9234r) == d.e) {
                    this.f9234r = dVar2;
                } else {
                    d.b bVar = new d.b();
                    bVar.k(dVar);
                    bVar.k(dVar2);
                    this.f9234r = bVar.g();
                }
                this.d |= 8192;
            }
            g(hVar);
            this.f11517a = this.f11517a.c(hVar.b);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m(C1379d c1379d, C1381f c1381f) throws Throwable {
            h hVar = null;
            try {
                try {
                    h.f9205w.getClass();
                    l(new h(c1379d, c1381f));
                } catch (C1385j e) {
                    h hVar2 = (h) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        hVar = hVar2;
                        if (hVar != null) {
                            l(hVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (hVar != null) {
                }
                throw th;
            }
        }
    }

    static {
        h hVar = new h(0);
        f9204u = hVar;
        hVar.m();
    }

    public h() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(b bVar) {
        super(bVar);
        this.f9215n = -1;
        this.f9220s = (byte) -1;
        this.f9221t = -1;
        this.b = bVar.f11517a;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        AbstractC1383h.c.a aVar = new AbstractC1383h.c.a(this);
        if ((this.f9206c & 2) == 2) {
            c1380e.m(1, this.e);
        }
        if ((this.f9206c & 4) == 4) {
            c1380e.m(2, this.f9207f);
        }
        if ((this.f9206c & 8) == 8) {
            c1380e.o(3, this.f9208g);
        }
        for (int i10 = 0; i10 < this.f9210i.size(); i10++) {
            c1380e.o(4, this.f9210i.get(i10));
        }
        if ((this.f9206c & 32) == 32) {
            c1380e.o(5, this.f9211j);
        }
        for (int i11 = 0; i11 < this.f9216o.size(); i11++) {
            c1380e.o(6, this.f9216o.get(i11));
        }
        if ((this.f9206c & 16) == 16) {
            c1380e.m(7, this.f9209h);
        }
        if ((this.f9206c & 64) == 64) {
            c1380e.m(8, this.f9212k);
        }
        if ((this.f9206c & 1) == 1) {
            c1380e.m(9, this.d);
        }
        for (int i12 = 0; i12 < this.f9213l.size(); i12++) {
            c1380e.o(10, this.f9213l.get(i12));
        }
        if (this.f9214m.size() > 0) {
            c1380e.v(90);
            c1380e.v(this.f9215n);
        }
        for (int i13 = 0; i13 < this.f9214m.size(); i13++) {
            c1380e.n(this.f9214m.get(i13).intValue());
        }
        if ((this.f9206c & 128) == 128) {
            c1380e.o(30, this.f9217p);
        }
        for (int i14 = 0; i14 < this.f9218q.size(); i14++) {
            c1380e.m(31, this.f9218q.get(i14).intValue());
        }
        if ((this.f9206c & 256) == 256) {
            c1380e.o(32, this.f9219r);
        }
        aVar.a(19000, c1380e);
        c1380e.r(this.b);
    }

    @Override // bg.InterfaceC1392q
    public final InterfaceC1391p getDefaultInstanceForType() {
        return f9204u;
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.f9221t;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f9206c & 2) == 2 ? C1380e.b(1, this.e) : 0;
        if ((this.f9206c & 4) == 4) {
            iB += C1380e.b(2, this.f9207f);
        }
        if ((this.f9206c & 8) == 8) {
            iB += C1380e.d(3, this.f9208g);
        }
        for (int i11 = 0; i11 < this.f9210i.size(); i11++) {
            iB += C1380e.d(4, this.f9210i.get(i11));
        }
        if ((this.f9206c & 32) == 32) {
            iB += C1380e.d(5, this.f9211j);
        }
        for (int i12 = 0; i12 < this.f9216o.size(); i12++) {
            iB += C1380e.d(6, this.f9216o.get(i12));
        }
        if ((this.f9206c & 16) == 16) {
            iB += C1380e.b(7, this.f9209h);
        }
        if ((this.f9206c & 64) == 64) {
            iB += C1380e.b(8, this.f9212k);
        }
        if ((this.f9206c & 1) == 1) {
            iB += C1380e.b(9, this.d);
        }
        for (int i13 = 0; i13 < this.f9213l.size(); i13++) {
            iB += C1380e.d(10, this.f9213l.get(i13));
        }
        int iC = 0;
        for (int i14 = 0; i14 < this.f9214m.size(); i14++) {
            iC += C1380e.c(this.f9214m.get(i14).intValue());
        }
        int iD = iB + iC;
        if (!this.f9214m.isEmpty()) {
            iD = iD + 1 + C1380e.c(iC);
        }
        this.f9215n = iC;
        if ((this.f9206c & 128) == 128) {
            iD += C1380e.d(30, this.f9217p);
        }
        int iC2 = 0;
        for (int i15 = 0; i15 < this.f9218q.size(); i15++) {
            iC2 += C1380e.c(this.f9218q.get(i15).intValue());
        }
        int iC3 = S.c(2, iD + iC2, this.f9218q);
        if ((this.f9206c & 256) == 256) {
            iC3 += C1380e.d(32, this.f9219r);
        }
        int size = this.b.size() + e() + iC3;
        this.f9221t = size;
        return size;
    }

    @Override // bg.InterfaceC1392q
    public final boolean isInitialized() {
        byte b4 = this.f9220s;
        if (b4 == 1) {
            return true;
        }
        if (b4 == 0) {
            return false;
        }
        int i10 = this.f9206c;
        if ((i10 & 4) != 4) {
            this.f9220s = (byte) 0;
            return false;
        }
        if ((i10 & 8) == 8 && !this.f9208g.isInitialized()) {
            this.f9220s = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f9210i.size(); i11++) {
            if (!this.f9210i.get(i11).isInitialized()) {
                this.f9220s = (byte) 0;
                return false;
            }
        }
        if (l() && !this.f9211j.isInitialized()) {
            this.f9220s = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < this.f9213l.size(); i12++) {
            if (!this.f9213l.get(i12).isInitialized()) {
                this.f9220s = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < this.f9216o.size(); i13++) {
            if (!this.f9216o.get(i13).isInitialized()) {
                this.f9220s = (byte) 0;
                return false;
            }
        }
        if ((this.f9206c & 128) == 128 && !this.f9217p.isInitialized()) {
            this.f9220s = (byte) 0;
            return false;
        }
        if ((this.f9206c & 256) == 256 && !this.f9219r.isInitialized()) {
            this.f9220s = (byte) 0;
            return false;
        }
        if (d()) {
            this.f9220s = (byte) 1;
            return true;
        }
        this.f9220s = (byte) 0;
        return false;
    }

    public final boolean l() {
        return (this.f9206c & 32) == 32;
    }

    public final void m() {
        this.d = 6;
        this.e = 6;
        this.f9207f = 0;
        p pVar = p.f9307t;
        this.f9208g = pVar;
        this.f9209h = 0;
        this.f9210i = Collections.emptyList();
        this.f9211j = pVar;
        this.f9212k = 0;
        this.f9213l = Collections.emptyList();
        this.f9214m = Collections.emptyList();
        this.f9216o = Collections.emptyList();
        this.f9217p = s.f9384g;
        this.f9218q = Collections.emptyList();
        this.f9219r = d.e;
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

    public h(int i10) {
        this.f9215n = -1;
        this.f9220s = (byte) -1;
        this.f9221t = -1;
        this.b = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:138:0x0025 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:164:0x0019 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:182:0x0019 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    public h(C1379d c1379d, C1381f c1381f) throws C1385j {
        this.f9215n = -1;
        this.f9220s = (byte) -1;
        this.f9221t = -1;
        m();
        AbstractC1378c.b bVar = new AbstractC1378c.b();
        C1380e c1380eJ = C1380e.j(bVar, 1);
        boolean z4 = false;
        int i10 = 0;
        while (true) {
            ?? J10 = 1024;
            if (!z4) {
                try {
                    try {
                        int iN = c1379d.n();
                        p.c cVarN = null;
                        d.b bVar2 = null;
                        s.b bVarD = null;
                        p.c cVarN2 = null;
                        switch (iN) {
                            case 0:
                                z4 = true;
                                break;
                            case 8:
                                this.f9206c |= 2;
                                this.e = c1379d.k();
                                break;
                            case 16:
                                this.f9206c |= 4;
                                this.f9207f = c1379d.k();
                                break;
                            case 26:
                                if ((this.f9206c & 8) == 8) {
                                    p pVar = this.f9208g;
                                    pVar.getClass();
                                    cVarN = p.n(pVar);
                                }
                                p pVar2 = (p) c1379d.g(p.f9308u, c1381f);
                                this.f9208g = pVar2;
                                if (cVarN != null) {
                                    cVarN.l(pVar2);
                                    this.f9208g = cVarN.k();
                                }
                                this.f9206c |= 8;
                                break;
                            case 34:
                                int i11 = (i10 == true ? 1 : 0) & 32;
                                i10 = i10;
                                if (i11 != 32) {
                                    this.f9210i = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 32;
                                }
                                this.f9210i.add((r) c1379d.g(r.f9368n, c1381f));
                                break;
                            case 42:
                                if ((this.f9206c & 32) == 32) {
                                    p pVar3 = this.f9211j;
                                    pVar3.getClass();
                                    cVarN2 = p.n(pVar3);
                                }
                                p pVar4 = (p) c1379d.g(p.f9308u, c1381f);
                                this.f9211j = pVar4;
                                if (cVarN2 != null) {
                                    cVarN2.l(pVar4);
                                    this.f9211j = cVarN2.k();
                                }
                                this.f9206c |= 32;
                                break;
                            case 50:
                                int i12 = (i10 == true ? 1 : 0) & 1024;
                                i10 = i10;
                                if (i12 != 1024) {
                                    this.f9216o = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 1024;
                                }
                                this.f9216o.add((t) c1379d.g(t.f9391m, c1381f));
                                break;
                            case 56:
                                this.f9206c |= 16;
                                this.f9209h = c1379d.k();
                                break;
                            case 64:
                                this.f9206c |= 64;
                                this.f9212k = c1379d.k();
                                break;
                            case 72:
                                this.f9206c |= 1;
                                this.d = c1379d.k();
                                break;
                            case 82:
                                int i13 = (i10 == true ? 1 : 0) & 256;
                                i10 = i10;
                                if (i13 != 256) {
                                    this.f9213l = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 256;
                                }
                                this.f9213l.add((p) c1379d.g(p.f9308u, c1381f));
                                break;
                            case 88:
                                int i14 = (i10 == true ? 1 : 0) & 512;
                                i10 = i10;
                                if (i14 != 512) {
                                    this.f9214m = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 512;
                                }
                                this.f9214m.add(Integer.valueOf(c1379d.k()));
                                break;
                            case 90:
                                int iD = c1379d.d(c1379d.k());
                                int i15 = (i10 == true ? 1 : 0) & 512;
                                i10 = i10;
                                if (i15 != 512) {
                                    i10 = i10;
                                    if (c1379d.b() > 0) {
                                        this.f9214m = new ArrayList();
                                        i10 = (i10 == true ? 1 : 0) | 512;
                                    }
                                }
                                while (c1379d.b() > 0) {
                                    this.f9214m.add(Integer.valueOf(c1379d.k()));
                                }
                                c1379d.c(iD);
                                break;
                            case 242:
                                if ((this.f9206c & 128) == 128) {
                                    s sVar = this.f9217p;
                                    sVar.getClass();
                                    bVarD = s.d(sVar);
                                }
                                s sVar2 = (s) c1379d.g(s.f9385h, c1381f);
                                this.f9217p = sVar2;
                                if (bVarD != null) {
                                    bVarD.k(sVar2);
                                    this.f9217p = bVarD.g();
                                }
                                this.f9206c |= 128;
                                break;
                            case 248:
                                int i16 = (i10 == true ? 1 : 0) & 4096;
                                i10 = i10;
                                if (i16 != 4096) {
                                    this.f9218q = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 4096;
                                }
                                this.f9218q.add(Integer.valueOf(c1379d.k()));
                                break;
                            case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                                int iD2 = c1379d.d(c1379d.k());
                                int i17 = (i10 == true ? 1 : 0) & 4096;
                                i10 = i10;
                                if (i17 != 4096) {
                                    i10 = i10;
                                    if (c1379d.b() > 0) {
                                        this.f9218q = new ArrayList();
                                        i10 = (i10 == true ? 1 : 0) | 4096;
                                    }
                                }
                                while (c1379d.b() > 0) {
                                    this.f9218q.add(Integer.valueOf(c1379d.k()));
                                }
                                c1379d.c(iD2);
                                break;
                            case 258:
                                if ((this.f9206c & 256) == 256) {
                                    d dVar = this.f9219r;
                                    dVar.getClass();
                                    bVar2 = new d.b();
                                    bVar2.k(dVar);
                                }
                                d dVar2 = (d) c1379d.g(d.f9166f, c1381f);
                                this.f9219r = dVar2;
                                if (bVar2 != null) {
                                    bVar2.k(dVar2);
                                    this.f9219r = bVar2.g();
                                }
                                this.f9206c |= 256;
                                break;
                            default:
                                J10 = j(c1379d, c1380eJ, c1381f, iN);
                                if (J10 == 0) {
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
                    if (((i10 == true ? 1 : 0) & 32) == 32) {
                        this.f9210i = Collections.unmodifiableList(this.f9210i);
                    }
                    if (((i10 == true ? 1 : 0) & 1024) == J10) {
                        this.f9216o = Collections.unmodifiableList(this.f9216o);
                    }
                    if (((i10 == true ? 1 : 0) & 256) == 256) {
                        this.f9213l = Collections.unmodifiableList(this.f9213l);
                    }
                    if (((i10 == true ? 1 : 0) & 512) == 512) {
                        this.f9214m = Collections.unmodifiableList(this.f9214m);
                    }
                    if (((i10 == true ? 1 : 0) & 4096) == 4096) {
                        this.f9218q = Collections.unmodifiableList(this.f9218q);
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
            } else {
                if (((i10 == true ? 1 : 0) & 32) == 32) {
                    this.f9210i = Collections.unmodifiableList(this.f9210i);
                }
                if (((i10 == true ? 1 : 0) & 1024) == 1024) {
                    this.f9216o = Collections.unmodifiableList(this.f9216o);
                }
                if (((i10 == true ? 1 : 0) & 256) == 256) {
                    this.f9213l = Collections.unmodifiableList(this.f9213l);
                }
                if (((i10 == true ? 1 : 0) & 512) == 512) {
                    this.f9214m = Collections.unmodifiableList(this.f9214m);
                }
                if (((i10 == true ? 1 : 0) & 4096) == 4096) {
                    this.f9218q = Collections.unmodifiableList(this.f9218q);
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
                return;
            }
        }
    }
}
