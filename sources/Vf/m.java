package Vf;

import A.S;
import Vf.p;
import Vf.t;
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
public final class m extends AbstractC1383h.c<m> {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final m f9259u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f9260w = new a();
    public final AbstractC1378c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9261c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f9263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<r> f9265i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p f9266j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9267k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List<p> f9268l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List<Integer> f9269m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9270n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public t f9271o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f9272p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f9273q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public List<Integer> f9274r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte f9275s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f9276t;

    public static class a extends AbstractC1377b<m> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new m(c1379d, c1381f);
        }
    }

    public static final class b extends AbstractC1383h.b<m, b> {
        public int d;
        public int e = 518;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f9277f = 2054;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f9278g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public p f9279h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f9280i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public List<r> f9281j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public p f9282k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f9283l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public List<p> f9284m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public List<Integer> f9285n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public t f9286o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f9287p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f9288q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public List<Integer> f9289r;

        public b() {
            p pVar = p.f9307t;
            this.f9279h = pVar;
            this.f9281j = Collections.emptyList();
            this.f9282k = pVar;
            this.f9284m = Collections.emptyList();
            this.f9285n = Collections.emptyList();
            this.f9286o = t.f9390l;
            this.f9289r = Collections.emptyList();
        }

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            m mVarK = k();
            if (mVarK.isInitialized()) {
                return mVarK;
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
            l((m) abstractC1383h);
            return this;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        public final m k() {
            m mVar = new m(this);
            int i10 = this.d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            mVar.d = this.e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            mVar.e = this.f9277f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            mVar.f9262f = this.f9278g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            mVar.f9263g = this.f9279h;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            mVar.f9264h = this.f9280i;
            if ((i10 & 32) == 32) {
                this.f9281j = Collections.unmodifiableList(this.f9281j);
                this.d &= -33;
            }
            mVar.f9265i = this.f9281j;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            mVar.f9266j = this.f9282k;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            mVar.f9267k = this.f9283l;
            if ((this.d & 256) == 256) {
                this.f9284m = Collections.unmodifiableList(this.f9284m);
                this.d &= -257;
            }
            mVar.f9268l = this.f9284m;
            if ((this.d & 512) == 512) {
                this.f9285n = Collections.unmodifiableList(this.f9285n);
                this.d &= -513;
            }
            mVar.f9269m = this.f9285n;
            if ((i10 & 1024) == 1024) {
                i11 |= 128;
            }
            mVar.f9271o = this.f9286o;
            if ((i10 & 2048) == 2048) {
                i11 |= 256;
            }
            mVar.f9272p = this.f9287p;
            if ((i10 & 4096) == 4096) {
                i11 |= 512;
            }
            mVar.f9273q = this.f9288q;
            if ((this.d & 8192) == 8192) {
                this.f9289r = Collections.unmodifiableList(this.f9289r);
                this.d &= -8193;
            }
            mVar.f9274r = this.f9289r;
            mVar.f9261c = i11;
            return mVar;
        }

        public final void l(m mVar) {
            t tVar;
            p pVar;
            p pVar2;
            if (mVar == m.f9259u) {
                return;
            }
            int i10 = mVar.f9261c;
            if ((i10 & 1) == 1) {
                int i11 = mVar.d;
                this.d = 1 | this.d;
                this.e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = mVar.e;
                this.d = 2 | this.d;
                this.f9277f = i12;
            }
            if ((i10 & 4) == 4) {
                int i13 = mVar.f9262f;
                this.d = 4 | this.d;
                this.f9278g = i13;
            }
            if ((i10 & 8) == 8) {
                p pVar3 = mVar.f9263g;
                if ((this.d & 8) != 8 || (pVar2 = this.f9279h) == p.f9307t) {
                    this.f9279h = pVar3;
                } else {
                    p.c cVarN = p.n(pVar2);
                    cVarN.l(pVar3);
                    this.f9279h = cVarN.k();
                }
                this.d |= 8;
            }
            if ((mVar.f9261c & 16) == 16) {
                int i14 = mVar.f9264h;
                this.d = 16 | this.d;
                this.f9280i = i14;
            }
            if (!mVar.f9265i.isEmpty()) {
                if (this.f9281j.isEmpty()) {
                    this.f9281j = mVar.f9265i;
                    this.d &= -33;
                } else {
                    if ((this.d & 32) != 32) {
                        this.f9281j = new ArrayList(this.f9281j);
                        this.d |= 32;
                    }
                    this.f9281j.addAll(mVar.f9265i);
                }
            }
            if (mVar.l()) {
                p pVar4 = mVar.f9266j;
                if ((this.d & 64) != 64 || (pVar = this.f9282k) == p.f9307t) {
                    this.f9282k = pVar4;
                } else {
                    p.c cVarN2 = p.n(pVar);
                    cVarN2.l(pVar4);
                    this.f9282k = cVarN2.k();
                }
                this.d |= 64;
            }
            if ((mVar.f9261c & 64) == 64) {
                int i15 = mVar.f9267k;
                this.d |= 128;
                this.f9283l = i15;
            }
            if (!mVar.f9268l.isEmpty()) {
                if (this.f9284m.isEmpty()) {
                    this.f9284m = mVar.f9268l;
                    this.d &= -257;
                } else {
                    if ((this.d & 256) != 256) {
                        this.f9284m = new ArrayList(this.f9284m);
                        this.d |= 256;
                    }
                    this.f9284m.addAll(mVar.f9268l);
                }
            }
            if (!mVar.f9269m.isEmpty()) {
                if (this.f9285n.isEmpty()) {
                    this.f9285n = mVar.f9269m;
                    this.d &= -513;
                } else {
                    if ((this.d & 512) != 512) {
                        this.f9285n = new ArrayList(this.f9285n);
                        this.d |= 512;
                    }
                    this.f9285n.addAll(mVar.f9269m);
                }
            }
            if ((mVar.f9261c & 128) == 128) {
                t tVar2 = mVar.f9271o;
                if ((this.d & 1024) != 1024 || (tVar = this.f9286o) == t.f9390l) {
                    this.f9286o = tVar2;
                } else {
                    t.b bVar = new t.b();
                    bVar.l(tVar);
                    bVar.l(tVar2);
                    this.f9286o = bVar.k();
                }
                this.d |= 1024;
            }
            int i16 = mVar.f9261c;
            if ((i16 & 256) == 256) {
                int i17 = mVar.f9272p;
                this.d |= 2048;
                this.f9287p = i17;
            }
            if ((i16 & 512) == 512) {
                int i18 = mVar.f9273q;
                this.d |= 4096;
                this.f9288q = i18;
            }
            if (!mVar.f9274r.isEmpty()) {
                if (this.f9289r.isEmpty()) {
                    this.f9289r = mVar.f9274r;
                    this.d &= -8193;
                } else {
                    if ((this.d & 8192) != 8192) {
                        this.f9289r = new ArrayList(this.f9289r);
                        this.d |= 8192;
                    }
                    this.f9289r.addAll(mVar.f9274r);
                }
            }
            g(mVar);
            this.f11517a = this.f11517a.c(mVar.b);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m(C1379d c1379d, C1381f c1381f) throws Throwable {
            m mVar = null;
            try {
                try {
                    m.f9260w.getClass();
                    l(new m(c1379d, c1381f));
                } catch (C1385j e) {
                    m mVar2 = (m) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        mVar = mVar2;
                        if (mVar != null) {
                            l(mVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (mVar != null) {
                }
                throw th;
            }
        }
    }

    static {
        m mVar = new m(0);
        f9259u = mVar;
        mVar.m();
    }

    public m() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public m(b bVar) {
        super(bVar);
        this.f9270n = -1;
        this.f9275s = (byte) -1;
        this.f9276t = -1;
        this.b = bVar.f11517a;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        AbstractC1383h.c.a aVar = new AbstractC1383h.c.a(this);
        if ((this.f9261c & 2) == 2) {
            c1380e.m(1, this.e);
        }
        if ((this.f9261c & 4) == 4) {
            c1380e.m(2, this.f9262f);
        }
        if ((this.f9261c & 8) == 8) {
            c1380e.o(3, this.f9263g);
        }
        for (int i10 = 0; i10 < this.f9265i.size(); i10++) {
            c1380e.o(4, this.f9265i.get(i10));
        }
        if ((this.f9261c & 32) == 32) {
            c1380e.o(5, this.f9266j);
        }
        if ((this.f9261c & 128) == 128) {
            c1380e.o(6, this.f9271o);
        }
        if ((this.f9261c & 256) == 256) {
            c1380e.m(7, this.f9272p);
        }
        if ((this.f9261c & 512) == 512) {
            c1380e.m(8, this.f9273q);
        }
        if ((this.f9261c & 16) == 16) {
            c1380e.m(9, this.f9264h);
        }
        if ((this.f9261c & 64) == 64) {
            c1380e.m(10, this.f9267k);
        }
        if ((this.f9261c & 1) == 1) {
            c1380e.m(11, this.d);
        }
        for (int i11 = 0; i11 < this.f9268l.size(); i11++) {
            c1380e.o(12, this.f9268l.get(i11));
        }
        if (this.f9269m.size() > 0) {
            c1380e.v(106);
            c1380e.v(this.f9270n);
        }
        for (int i12 = 0; i12 < this.f9269m.size(); i12++) {
            c1380e.n(this.f9269m.get(i12).intValue());
        }
        for (int i13 = 0; i13 < this.f9274r.size(); i13++) {
            c1380e.m(31, this.f9274r.get(i13).intValue());
        }
        aVar.a(19000, c1380e);
        c1380e.r(this.b);
    }

    @Override // bg.InterfaceC1392q
    public final InterfaceC1391p getDefaultInstanceForType() {
        return f9259u;
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.f9276t;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f9261c & 2) == 2 ? C1380e.b(1, this.e) : 0;
        if ((this.f9261c & 4) == 4) {
            iB += C1380e.b(2, this.f9262f);
        }
        if ((this.f9261c & 8) == 8) {
            iB += C1380e.d(3, this.f9263g);
        }
        for (int i11 = 0; i11 < this.f9265i.size(); i11++) {
            iB += C1380e.d(4, this.f9265i.get(i11));
        }
        if ((this.f9261c & 32) == 32) {
            iB += C1380e.d(5, this.f9266j);
        }
        if ((this.f9261c & 128) == 128) {
            iB += C1380e.d(6, this.f9271o);
        }
        if ((this.f9261c & 256) == 256) {
            iB += C1380e.b(7, this.f9272p);
        }
        if ((this.f9261c & 512) == 512) {
            iB += C1380e.b(8, this.f9273q);
        }
        if ((this.f9261c & 16) == 16) {
            iB += C1380e.b(9, this.f9264h);
        }
        if ((this.f9261c & 64) == 64) {
            iB += C1380e.b(10, this.f9267k);
        }
        if ((this.f9261c & 1) == 1) {
            iB += C1380e.b(11, this.d);
        }
        for (int i12 = 0; i12 < this.f9268l.size(); i12++) {
            iB += C1380e.d(12, this.f9268l.get(i12));
        }
        int iC = 0;
        for (int i13 = 0; i13 < this.f9269m.size(); i13++) {
            iC += C1380e.c(this.f9269m.get(i13).intValue());
        }
        int iC2 = iB + iC;
        if (!this.f9269m.isEmpty()) {
            iC2 = iC2 + 1 + C1380e.c(iC);
        }
        this.f9270n = iC;
        int iC3 = 0;
        for (int i14 = 0; i14 < this.f9274r.size(); i14++) {
            iC3 += C1380e.c(this.f9274r.get(i14).intValue());
        }
        int size = this.b.size() + e() + S.c(2, iC2 + iC3, this.f9274r);
        this.f9276t = size;
        return size;
    }

    @Override // bg.InterfaceC1392q
    public final boolean isInitialized() {
        byte b4 = this.f9275s;
        if (b4 == 1) {
            return true;
        }
        if (b4 == 0) {
            return false;
        }
        int i10 = this.f9261c;
        if ((i10 & 4) != 4) {
            this.f9275s = (byte) 0;
            return false;
        }
        if ((i10 & 8) == 8 && !this.f9263g.isInitialized()) {
            this.f9275s = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f9265i.size(); i11++) {
            if (!this.f9265i.get(i11).isInitialized()) {
                this.f9275s = (byte) 0;
                return false;
            }
        }
        if (l() && !this.f9266j.isInitialized()) {
            this.f9275s = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < this.f9268l.size(); i12++) {
            if (!this.f9268l.get(i12).isInitialized()) {
                this.f9275s = (byte) 0;
                return false;
            }
        }
        if ((this.f9261c & 128) == 128 && !this.f9271o.isInitialized()) {
            this.f9275s = (byte) 0;
            return false;
        }
        if (d()) {
            this.f9275s = (byte) 1;
            return true;
        }
        this.f9275s = (byte) 0;
        return false;
    }

    public final boolean l() {
        return (this.f9261c & 32) == 32;
    }

    public final void m() {
        this.d = 518;
        this.e = 2054;
        this.f9262f = 0;
        p pVar = p.f9307t;
        this.f9263g = pVar;
        this.f9264h = 0;
        this.f9265i = Collections.emptyList();
        this.f9266j = pVar;
        this.f9267k = 0;
        this.f9268l = Collections.emptyList();
        this.f9269m = Collections.emptyList();
        this.f9271o = t.f9390l;
        this.f9272p = 0;
        this.f9273q = 0;
        this.f9274r = Collections.emptyList();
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

    public m(int i10) {
        this.f9270n = -1;
        this.f9275s = (byte) -1;
        this.f9276t = -1;
        this.b = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:123:0x0023 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:149:0x0019 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:167:0x0019 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    public m(C1379d c1379d, C1381f c1381f) throws C1385j {
        this.f9270n = -1;
        this.f9275s = (byte) -1;
        this.f9276t = -1;
        m();
        AbstractC1378c.b bVar = new AbstractC1378c.b();
        C1380e c1380eJ = C1380e.j(bVar, 1);
        boolean z4 = false;
        int i10 = 0;
        while (true) {
            ?? J10 = 256;
            if (!z4) {
                try {
                    try {
                        try {
                            int iN = c1379d.n();
                            p.c cVarN = null;
                            t.b bVar2 = null;
                            p.c cVarN2 = null;
                            switch (iN) {
                                case 0:
                                    z4 = true;
                                    break;
                                case 8:
                                    this.f9261c |= 2;
                                    this.e = c1379d.k();
                                    break;
                                case 16:
                                    this.f9261c |= 4;
                                    this.f9262f = c1379d.k();
                                    break;
                                case 26:
                                    if ((this.f9261c & 8) == 8) {
                                        p pVar = this.f9263g;
                                        pVar.getClass();
                                        cVarN = p.n(pVar);
                                    }
                                    p pVar2 = (p) c1379d.g(p.f9308u, c1381f);
                                    this.f9263g = pVar2;
                                    if (cVarN != null) {
                                        cVarN.l(pVar2);
                                        this.f9263g = cVarN.k();
                                    }
                                    this.f9261c |= 8;
                                    break;
                                case 34:
                                    int i11 = (i10 == true ? 1 : 0) & 32;
                                    i10 = i10;
                                    if (i11 != 32) {
                                        this.f9265i = new ArrayList();
                                        i10 = (i10 == true ? 1 : 0) | 32;
                                    }
                                    this.f9265i.add((r) c1379d.g(r.f9368n, c1381f));
                                    break;
                                case 42:
                                    if ((this.f9261c & 32) == 32) {
                                        p pVar3 = this.f9266j;
                                        pVar3.getClass();
                                        cVarN2 = p.n(pVar3);
                                    }
                                    p pVar4 = (p) c1379d.g(p.f9308u, c1381f);
                                    this.f9266j = pVar4;
                                    if (cVarN2 != null) {
                                        cVarN2.l(pVar4);
                                        this.f9266j = cVarN2.k();
                                    }
                                    this.f9261c |= 32;
                                    break;
                                case 50:
                                    if ((this.f9261c & 128) == 128) {
                                        t tVar = this.f9271o;
                                        tVar.getClass();
                                        bVar2 = new t.b();
                                        bVar2.l(tVar);
                                    }
                                    t tVar2 = (t) c1379d.g(t.f9391m, c1381f);
                                    this.f9271o = tVar2;
                                    if (bVar2 != null) {
                                        bVar2.l(tVar2);
                                        this.f9271o = bVar2.k();
                                    }
                                    this.f9261c |= 128;
                                    break;
                                case 56:
                                    this.f9261c |= 256;
                                    this.f9272p = c1379d.k();
                                    break;
                                case 64:
                                    this.f9261c |= 512;
                                    this.f9273q = c1379d.k();
                                    break;
                                case 72:
                                    this.f9261c |= 16;
                                    this.f9264h = c1379d.k();
                                    break;
                                case 80:
                                    this.f9261c |= 64;
                                    this.f9267k = c1379d.k();
                                    break;
                                case 88:
                                    this.f9261c |= 1;
                                    this.d = c1379d.k();
                                    break;
                                case 98:
                                    int i12 = (i10 == true ? 1 : 0) & 256;
                                    i10 = i10;
                                    if (i12 != 256) {
                                        this.f9268l = new ArrayList();
                                        i10 = (i10 == true ? 1 : 0) | 256;
                                    }
                                    this.f9268l.add((p) c1379d.g(p.f9308u, c1381f));
                                    break;
                                case 104:
                                    int i13 = (i10 == true ? 1 : 0) & 512;
                                    i10 = i10;
                                    if (i13 != 512) {
                                        this.f9269m = new ArrayList();
                                        i10 = (i10 == true ? 1 : 0) | 512;
                                    }
                                    this.f9269m.add(Integer.valueOf(c1379d.k()));
                                    break;
                                case 106:
                                    int iD = c1379d.d(c1379d.k());
                                    int i14 = (i10 == true ? 1 : 0) & 512;
                                    i10 = i10;
                                    if (i14 != 512) {
                                        i10 = i10;
                                        if (c1379d.b() > 0) {
                                            this.f9269m = new ArrayList();
                                            i10 = (i10 == true ? 1 : 0) | 512;
                                        }
                                    }
                                    while (c1379d.b() > 0) {
                                        this.f9269m.add(Integer.valueOf(c1379d.k()));
                                    }
                                    c1379d.c(iD);
                                    break;
                                case 248:
                                    int i15 = (i10 == true ? 1 : 0) & 8192;
                                    i10 = i10;
                                    if (i15 != 8192) {
                                        this.f9274r = new ArrayList();
                                        i10 = (i10 == true ? 1 : 0) | 8192;
                                    }
                                    this.f9274r.add(Integer.valueOf(c1379d.k()));
                                    break;
                                case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                                    int iD2 = c1379d.d(c1379d.k());
                                    int i16 = (i10 == true ? 1 : 0) & 8192;
                                    i10 = i10;
                                    if (i16 != 8192) {
                                        i10 = i10;
                                        if (c1379d.b() > 0) {
                                            this.f9274r = new ArrayList();
                                            i10 = (i10 == true ? 1 : 0) | 8192;
                                        }
                                    }
                                    while (c1379d.b() > 0) {
                                        this.f9274r.add(Integer.valueOf(c1379d.k()));
                                    }
                                    c1379d.c(iD2);
                                    break;
                                default:
                                    J10 = j(c1379d, c1380eJ, c1381f, iN);
                                    if (J10 == 0) {
                                        z4 = true;
                                    }
                                    break;
                            }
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
                    if (((i10 == true ? 1 : 0) & 32) == 32) {
                        this.f9265i = Collections.unmodifiableList(this.f9265i);
                    }
                    if (((i10 == true ? 1 : 0) & 256) == J10) {
                        this.f9268l = Collections.unmodifiableList(this.f9268l);
                    }
                    if (((i10 == true ? 1 : 0) & 512) == 512) {
                        this.f9269m = Collections.unmodifiableList(this.f9269m);
                    }
                    if (((i10 == true ? 1 : 0) & 8192) == 8192) {
                        this.f9274r = Collections.unmodifiableList(this.f9274r);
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
                    this.f9265i = Collections.unmodifiableList(this.f9265i);
                }
                if (((i10 == true ? 1 : 0) & 256) == 256) {
                    this.f9268l = Collections.unmodifiableList(this.f9268l);
                }
                if (((i10 == true ? 1 : 0) & 512) == 512) {
                    this.f9269m = Collections.unmodifiableList(this.f9269m);
                }
                if (((i10 == true ? 1 : 0) & 8192) == 8192) {
                    this.f9274r = Collections.unmodifiableList(this.f9274r);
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
