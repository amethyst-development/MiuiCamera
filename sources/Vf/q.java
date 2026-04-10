package Vf;

import A.S;
import Vf.p;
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
public final class q extends AbstractC1383h.c<q> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final q f9347o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f9348p = new a();
    public final AbstractC1378c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9349c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<r> f9350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p f9351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p f9353i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9354j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List<Vf.a> f9355k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List<Integer> f9356l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte f9357m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9358n;

    public static class a extends AbstractC1377b<q> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new q(c1379d, c1381f);
        }
    }

    public static final class b extends AbstractC1383h.b<q, b> {
        public int d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f9359f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public p f9361h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f9362i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public p f9363j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f9364k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public List<Vf.a> f9365l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public List<Integer> f9366m;
        public int e = 6;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<r> f9360g = Collections.emptyList();

        public b() {
            p pVar = p.f9307t;
            this.f9361h = pVar;
            this.f9363j = pVar;
            this.f9365l = Collections.emptyList();
            this.f9366m = Collections.emptyList();
        }

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            q qVarK = k();
            if (qVarK.isInitialized()) {
                return qVarK;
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
            l((q) abstractC1383h);
            return this;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        public final q k() {
            q qVar = new q(this);
            int i10 = this.d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            qVar.d = this.e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            qVar.e = this.f9359f;
            if ((i10 & 4) == 4) {
                this.f9360g = Collections.unmodifiableList(this.f9360g);
                this.d &= -5;
            }
            qVar.f9350f = this.f9360g;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            qVar.f9351g = this.f9361h;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            qVar.f9352h = this.f9362i;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            qVar.f9353i = this.f9363j;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            qVar.f9354j = this.f9364k;
            if ((this.d & 128) == 128) {
                this.f9365l = Collections.unmodifiableList(this.f9365l);
                this.d &= -129;
            }
            qVar.f9355k = this.f9365l;
            if ((this.d & 256) == 256) {
                this.f9366m = Collections.unmodifiableList(this.f9366m);
                this.d &= -257;
            }
            qVar.f9356l = this.f9366m;
            qVar.f9349c = i11;
            return qVar;
        }

        public final void l(q qVar) {
            p pVar;
            p pVar2;
            if (qVar == q.f9347o) {
                return;
            }
            int i10 = qVar.f9349c;
            if ((i10 & 1) == 1) {
                int i11 = qVar.d;
                this.d = 1 | this.d;
                this.e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = qVar.e;
                this.d = 2 | this.d;
                this.f9359f = i12;
            }
            if (!qVar.f9350f.isEmpty()) {
                if (this.f9360g.isEmpty()) {
                    this.f9360g = qVar.f9350f;
                    this.d &= -5;
                } else {
                    if ((this.d & 4) != 4) {
                        this.f9360g = new ArrayList(this.f9360g);
                        this.d |= 4;
                    }
                    this.f9360g.addAll(qVar.f9350f);
                }
            }
            if ((qVar.f9349c & 4) == 4) {
                p pVar3 = qVar.f9351g;
                if ((this.d & 8) != 8 || (pVar2 = this.f9361h) == p.f9307t) {
                    this.f9361h = pVar3;
                } else {
                    p.c cVarN = p.n(pVar2);
                    cVarN.l(pVar3);
                    this.f9361h = cVarN.k();
                }
                this.d |= 8;
            }
            int i13 = qVar.f9349c;
            if ((i13 & 8) == 8) {
                int i14 = qVar.f9352h;
                this.d |= 16;
                this.f9362i = i14;
            }
            if ((i13 & 16) == 16) {
                p pVar4 = qVar.f9353i;
                if ((this.d & 32) != 32 || (pVar = this.f9363j) == p.f9307t) {
                    this.f9363j = pVar4;
                } else {
                    p.c cVarN2 = p.n(pVar);
                    cVarN2.l(pVar4);
                    this.f9363j = cVarN2.k();
                }
                this.d |= 32;
            }
            if ((qVar.f9349c & 32) == 32) {
                int i15 = qVar.f9354j;
                this.d |= 64;
                this.f9364k = i15;
            }
            if (!qVar.f9355k.isEmpty()) {
                if (this.f9365l.isEmpty()) {
                    this.f9365l = qVar.f9355k;
                    this.d &= -129;
                } else {
                    if ((this.d & 128) != 128) {
                        this.f9365l = new ArrayList(this.f9365l);
                        this.d |= 128;
                    }
                    this.f9365l.addAll(qVar.f9355k);
                }
            }
            if (!qVar.f9356l.isEmpty()) {
                if (this.f9366m.isEmpty()) {
                    this.f9366m = qVar.f9356l;
                    this.d &= -257;
                } else {
                    if ((this.d & 256) != 256) {
                        this.f9366m = new ArrayList(this.f9366m);
                        this.d |= 256;
                    }
                    this.f9366m.addAll(qVar.f9356l);
                }
            }
            g(qVar);
            this.f11517a = this.f11517a.c(qVar.b);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m(C1379d c1379d, C1381f c1381f) throws Throwable {
            q qVar = null;
            try {
                try {
                    q.f9348p.getClass();
                    l(new q(c1379d, c1381f));
                } catch (C1385j e) {
                    q qVar2 = (q) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        qVar = qVar2;
                        if (qVar != null) {
                            l(qVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (qVar != null) {
                }
                throw th;
            }
        }
    }

    static {
        q qVar = new q(0);
        f9347o = qVar;
        qVar.l();
    }

    public q() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public q(b bVar) {
        super(bVar);
        this.f9357m = (byte) -1;
        this.f9358n = -1;
        this.b = bVar.f11517a;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        AbstractC1383h.c.a aVar = new AbstractC1383h.c.a(this);
        if ((this.f9349c & 1) == 1) {
            c1380e.m(1, this.d);
        }
        if ((this.f9349c & 2) == 2) {
            c1380e.m(2, this.e);
        }
        for (int i10 = 0; i10 < this.f9350f.size(); i10++) {
            c1380e.o(3, this.f9350f.get(i10));
        }
        if ((this.f9349c & 4) == 4) {
            c1380e.o(4, this.f9351g);
        }
        if ((this.f9349c & 8) == 8) {
            c1380e.m(5, this.f9352h);
        }
        if ((this.f9349c & 16) == 16) {
            c1380e.o(6, this.f9353i);
        }
        if ((this.f9349c & 32) == 32) {
            c1380e.m(7, this.f9354j);
        }
        for (int i11 = 0; i11 < this.f9355k.size(); i11++) {
            c1380e.o(8, this.f9355k.get(i11));
        }
        for (int i12 = 0; i12 < this.f9356l.size(); i12++) {
            c1380e.m(31, this.f9356l.get(i12).intValue());
        }
        aVar.a(200, c1380e);
        c1380e.r(this.b);
    }

    @Override // bg.InterfaceC1392q
    public final InterfaceC1391p getDefaultInstanceForType() {
        return f9347o;
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.f9358n;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f9349c & 1) == 1 ? C1380e.b(1, this.d) : 0;
        if ((this.f9349c & 2) == 2) {
            iB += C1380e.b(2, this.e);
        }
        for (int i11 = 0; i11 < this.f9350f.size(); i11++) {
            iB += C1380e.d(3, this.f9350f.get(i11));
        }
        if ((this.f9349c & 4) == 4) {
            iB += C1380e.d(4, this.f9351g);
        }
        if ((this.f9349c & 8) == 8) {
            iB += C1380e.b(5, this.f9352h);
        }
        if ((this.f9349c & 16) == 16) {
            iB += C1380e.d(6, this.f9353i);
        }
        if ((this.f9349c & 32) == 32) {
            iB += C1380e.b(7, this.f9354j);
        }
        for (int i12 = 0; i12 < this.f9355k.size(); i12++) {
            iB += C1380e.d(8, this.f9355k.get(i12));
        }
        int iC = 0;
        for (int i13 = 0; i13 < this.f9356l.size(); i13++) {
            iC += C1380e.c(this.f9356l.get(i13).intValue());
        }
        int size = this.b.size() + e() + S.c(2, iB + iC, this.f9356l);
        this.f9358n = size;
        return size;
    }

    @Override // bg.InterfaceC1392q
    public final boolean isInitialized() {
        byte b4 = this.f9357m;
        if (b4 == 1) {
            return true;
        }
        if (b4 == 0) {
            return false;
        }
        if ((this.f9349c & 2) != 2) {
            this.f9357m = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f9350f.size(); i10++) {
            if (!this.f9350f.get(i10).isInitialized()) {
                this.f9357m = (byte) 0;
                return false;
            }
        }
        if ((this.f9349c & 4) == 4 && !this.f9351g.isInitialized()) {
            this.f9357m = (byte) 0;
            return false;
        }
        if ((this.f9349c & 16) == 16 && !this.f9353i.isInitialized()) {
            this.f9357m = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f9355k.size(); i11++) {
            if (!this.f9355k.get(i11).isInitialized()) {
                this.f9357m = (byte) 0;
                return false;
            }
        }
        if (d()) {
            this.f9357m = (byte) 1;
            return true;
        }
        this.f9357m = (byte) 0;
        return false;
    }

    public final void l() {
        this.d = 6;
        this.e = 0;
        this.f9350f = Collections.emptyList();
        p pVar = p.f9307t;
        this.f9351g = pVar;
        this.f9352h = 0;
        this.f9353i = pVar;
        this.f9354j = 0;
        this.f9355k = Collections.emptyList();
        this.f9356l = Collections.emptyList();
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

    public q(int i10) {
        this.f9357m = (byte) -1;
        this.f9358n = -1;
        this.b = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:94:0x001e */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    public q(C1379d c1379d, C1381f c1381f) throws C1385j {
        this.f9357m = (byte) -1;
        this.f9358n = -1;
        l();
        AbstractC1378c.b bVar = new AbstractC1378c.b();
        C1380e c1380eJ = C1380e.j(bVar, 1);
        boolean z4 = false;
        int i10 = 0;
        while (true) {
            ?? J10 = 128;
            if (!z4) {
                try {
                    try {
                        int iN = c1379d.n();
                        p.c cVarN = null;
                        switch (iN) {
                            case 0:
                                z4 = true;
                                break;
                            case 8:
                                this.f9349c |= 1;
                                this.d = c1379d.k();
                                break;
                            case 16:
                                this.f9349c |= 2;
                                this.e = c1379d.k();
                                break;
                            case 26:
                                if ((i10 & 4) != 4) {
                                    this.f9350f = new ArrayList();
                                    i10 |= 4;
                                }
                                this.f9350f.add((r) c1379d.g(r.f9368n, c1381f));
                                break;
                            case 34:
                                if ((this.f9349c & 4) == 4) {
                                    p pVar = this.f9351g;
                                    pVar.getClass();
                                    cVarN = p.n(pVar);
                                }
                                p pVar2 = (p) c1379d.g(p.f9308u, c1381f);
                                this.f9351g = pVar2;
                                if (cVarN != null) {
                                    cVarN.l(pVar2);
                                    this.f9351g = cVarN.k();
                                }
                                this.f9349c |= 4;
                                break;
                            case 40:
                                this.f9349c |= 8;
                                this.f9352h = c1379d.k();
                                break;
                            case 50:
                                if ((this.f9349c & 16) == 16) {
                                    p pVar3 = this.f9353i;
                                    pVar3.getClass();
                                    cVarN = p.n(pVar3);
                                }
                                p pVar4 = (p) c1379d.g(p.f9308u, c1381f);
                                this.f9353i = pVar4;
                                if (cVarN != null) {
                                    cVarN.l(pVar4);
                                    this.f9353i = cVarN.k();
                                }
                                this.f9349c |= 16;
                                break;
                            case 56:
                                this.f9349c |= 32;
                                this.f9354j = c1379d.k();
                                break;
                            case 66:
                                if ((i10 & 128) != 128) {
                                    this.f9355k = new ArrayList();
                                    i10 |= 128;
                                }
                                this.f9355k.add((Vf.a) c1379d.g(Vf.a.f9052h, c1381f));
                                break;
                            case 248:
                                if ((i10 & 256) != 256) {
                                    this.f9356l = new ArrayList();
                                    i10 |= 256;
                                }
                                this.f9356l.add(Integer.valueOf(c1379d.k()));
                                break;
                            case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                                int iD = c1379d.d(c1379d.k());
                                if ((i10 & 256) != 256 && c1379d.b() > 0) {
                                    this.f9356l = new ArrayList();
                                    i10 |= 256;
                                }
                                while (c1379d.b() > 0) {
                                    this.f9356l.add(Integer.valueOf(c1379d.k()));
                                }
                                c1379d.c(iD);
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
                    if ((i10 & 4) == 4) {
                        this.f9350f = Collections.unmodifiableList(this.f9350f);
                    }
                    if ((i10 & 128) == J10) {
                        this.f9355k = Collections.unmodifiableList(this.f9355k);
                    }
                    if ((i10 & 256) == 256) {
                        this.f9356l = Collections.unmodifiableList(this.f9356l);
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
                if ((i10 & 4) == 4) {
                    this.f9350f = Collections.unmodifiableList(this.f9350f);
                }
                if ((i10 & 128) == 128) {
                    this.f9355k = Collections.unmodifiableList(this.f9355k);
                }
                if ((i10 & 256) == 256) {
                    this.f9356l = Collections.unmodifiableList(this.f9356l);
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
