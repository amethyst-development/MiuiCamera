package Vf;

import Vf.s;
import Vf.v;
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
public final class k extends AbstractC1383h.c<k> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k f9237k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f9238l = new a();
    public final AbstractC1378c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9239c;
    public List<h> d;
    public List<m> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<q> f9240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s f9241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public v f9242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte f9243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9244j;

    public static class a extends AbstractC1377b<k> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new k(c1379d, c1381f);
        }
    }

    public static final class b extends AbstractC1383h.b<k, b> {
        public int d;
        public List<h> e = Collections.emptyList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<m> f9245f = Collections.emptyList();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<q> f9246g = Collections.emptyList();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public s f9247h = s.f9384g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public v f9248i = v.e;

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            k kVarK = k();
            if (kVarK.isInitialized()) {
                return kVarK;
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
            l((k) abstractC1383h);
            return this;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        public final k k() {
            k kVar = new k(this);
            int i10 = this.d;
            if ((i10 & 1) == 1) {
                this.e = Collections.unmodifiableList(this.e);
                this.d &= -2;
            }
            kVar.d = this.e;
            if ((this.d & 2) == 2) {
                this.f9245f = Collections.unmodifiableList(this.f9245f);
                this.d &= -3;
            }
            kVar.e = this.f9245f;
            if ((this.d & 4) == 4) {
                this.f9246g = Collections.unmodifiableList(this.f9246g);
                this.d &= -5;
            }
            kVar.f9240f = this.f9246g;
            int i11 = (i10 & 8) != 8 ? 0 : 1;
            kVar.f9241g = this.f9247h;
            if ((i10 & 16) == 16) {
                i11 |= 2;
            }
            kVar.f9242h = this.f9248i;
            kVar.f9239c = i11;
            return kVar;
        }

        public final void l(k kVar) {
            v vVar;
            s sVar;
            if (kVar == k.f9237k) {
                return;
            }
            if (!kVar.d.isEmpty()) {
                if (this.e.isEmpty()) {
                    this.e = kVar.d;
                    this.d &= -2;
                } else {
                    if ((this.d & 1) != 1) {
                        this.e = new ArrayList(this.e);
                        this.d |= 1;
                    }
                    this.e.addAll(kVar.d);
                }
            }
            if (!kVar.e.isEmpty()) {
                if (this.f9245f.isEmpty()) {
                    this.f9245f = kVar.e;
                    this.d &= -3;
                } else {
                    if ((this.d & 2) != 2) {
                        this.f9245f = new ArrayList(this.f9245f);
                        this.d |= 2;
                    }
                    this.f9245f.addAll(kVar.e);
                }
            }
            if (!kVar.f9240f.isEmpty()) {
                if (this.f9246g.isEmpty()) {
                    this.f9246g = kVar.f9240f;
                    this.d &= -5;
                } else {
                    if ((this.d & 4) != 4) {
                        this.f9246g = new ArrayList(this.f9246g);
                        this.d |= 4;
                    }
                    this.f9246g.addAll(kVar.f9240f);
                }
            }
            if ((kVar.f9239c & 1) == 1) {
                s sVar2 = kVar.f9241g;
                if ((this.d & 8) != 8 || (sVar = this.f9247h) == s.f9384g) {
                    this.f9247h = sVar2;
                } else {
                    s.b bVarD = s.d(sVar);
                    bVarD.k(sVar2);
                    this.f9247h = bVarD.g();
                }
                this.d |= 8;
            }
            if ((kVar.f9239c & 2) == 2) {
                v vVar2 = kVar.f9242h;
                if ((this.d & 16) != 16 || (vVar = this.f9248i) == v.e) {
                    this.f9248i = vVar2;
                } else {
                    v.b bVar = new v.b();
                    bVar.k(vVar);
                    bVar.k(vVar2);
                    this.f9248i = bVar.g();
                }
                this.d |= 16;
            }
            g(kVar);
            this.f11517a = this.f11517a.c(kVar.b);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m(C1379d c1379d, C1381f c1381f) throws Throwable {
            k kVar = null;
            try {
                try {
                    k.f9238l.getClass();
                    l(new k(c1379d, c1381f));
                } catch (C1385j e) {
                    k kVar2 = (k) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        kVar = kVar2;
                        if (kVar != null) {
                            l(kVar);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (kVar != null) {
                }
                throw th;
            }
        }
    }

    static {
        k kVar = new k(0);
        f9237k = kVar;
        kVar.d = Collections.emptyList();
        kVar.e = Collections.emptyList();
        kVar.f9240f = Collections.emptyList();
        kVar.f9241g = s.f9384g;
        kVar.f9242h = v.e;
    }

    public k() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public k(b bVar) {
        super(bVar);
        this.f9243i = (byte) -1;
        this.f9244j = -1;
        this.b = bVar.f11517a;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        AbstractC1383h.c.a aVar = new AbstractC1383h.c.a(this);
        for (int i10 = 0; i10 < this.d.size(); i10++) {
            c1380e.o(3, this.d.get(i10));
        }
        for (int i11 = 0; i11 < this.e.size(); i11++) {
            c1380e.o(4, this.e.get(i11));
        }
        for (int i12 = 0; i12 < this.f9240f.size(); i12++) {
            c1380e.o(5, this.f9240f.get(i12));
        }
        if ((this.f9239c & 1) == 1) {
            c1380e.o(30, this.f9241g);
        }
        if ((this.f9239c & 2) == 2) {
            c1380e.o(32, this.f9242h);
        }
        aVar.a(200, c1380e);
        c1380e.r(this.b);
    }

    @Override // bg.InterfaceC1392q
    public final InterfaceC1391p getDefaultInstanceForType() {
        return f9237k;
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.f9244j;
        if (i10 != -1) {
            return i10;
        }
        int iD = 0;
        for (int i11 = 0; i11 < this.d.size(); i11++) {
            iD += C1380e.d(3, this.d.get(i11));
        }
        for (int i12 = 0; i12 < this.e.size(); i12++) {
            iD += C1380e.d(4, this.e.get(i12));
        }
        for (int i13 = 0; i13 < this.f9240f.size(); i13++) {
            iD += C1380e.d(5, this.f9240f.get(i13));
        }
        if ((this.f9239c & 1) == 1) {
            iD += C1380e.d(30, this.f9241g);
        }
        if ((this.f9239c & 2) == 2) {
            iD += C1380e.d(32, this.f9242h);
        }
        int size = this.b.size() + e() + iD;
        this.f9244j = size;
        return size;
    }

    @Override // bg.InterfaceC1392q
    public final boolean isInitialized() {
        byte b4 = this.f9243i;
        if (b4 == 1) {
            return true;
        }
        if (b4 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.d.size(); i10++) {
            if (!this.d.get(i10).isInitialized()) {
                this.f9243i = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.e.size(); i11++) {
            if (!this.e.get(i11).isInitialized()) {
                this.f9243i = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < this.f9240f.size(); i12++) {
            if (!this.f9240f.get(i12).isInitialized()) {
                this.f9243i = (byte) 0;
                return false;
            }
        }
        if ((this.f9239c & 1) == 1 && !this.f9241g.isInitialized()) {
            this.f9243i = (byte) 0;
            return false;
        }
        if (d()) {
            this.f9243i = (byte) 1;
            return true;
        }
        this.f9243i = (byte) 0;
        return false;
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

    public k(int i10) {
        this.f9243i = (byte) -1;
        this.f9244j = -1;
        this.b = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:110:0x002e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:117:0x002e */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public k(C1379d c1379d, C1381f c1381f) throws C1385j {
        this.f9243i = (byte) -1;
        this.f9244j = -1;
        this.d = Collections.emptyList();
        this.e = Collections.emptyList();
        this.f9240f = Collections.emptyList();
        this.f9241g = s.f9384g;
        this.f9242h = v.e;
        AbstractC1378c.b bVar = new AbstractC1378c.b();
        C1380e c1380eJ = C1380e.j(bVar, 1);
        boolean z4 = false;
        int i10 = 0;
        while (!z4) {
            try {
                try {
                    int iN = c1379d.n();
                    if (iN != 0) {
                        if (iN == 26) {
                            int i11 = (i10 == true ? 1 : 0) & 1;
                            i10 = i10;
                            if (i11 != 1) {
                                this.d = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 1;
                            }
                            this.d.add((h) c1379d.g(h.f9205w, c1381f));
                        } else if (iN == 34) {
                            int i12 = (i10 == true ? 1 : 0) & 2;
                            i10 = i10;
                            if (i12 != 2) {
                                this.e = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 2;
                            }
                            this.e.add((m) c1379d.g(m.f9260w, c1381f));
                        } else if (iN != 42) {
                            v.b bVar2 = null;
                            s.b bVarD = null;
                            if (iN == 242) {
                                if ((this.f9239c & 1) == 1) {
                                    s sVar = this.f9241g;
                                    sVar.getClass();
                                    bVarD = s.d(sVar);
                                }
                                s sVar2 = (s) c1379d.g(s.f9385h, c1381f);
                                this.f9241g = sVar2;
                                if (bVarD != null) {
                                    bVarD.k(sVar2);
                                    this.f9241g = bVarD.g();
                                }
                                this.f9239c |= 1;
                            } else if (iN != 258) {
                                if (!j(c1379d, c1380eJ, c1381f, iN)) {
                                }
                            } else {
                                if ((this.f9239c & 2) == 2) {
                                    v vVar = this.f9242h;
                                    vVar.getClass();
                                    bVar2 = new v.b();
                                    bVar2.k(vVar);
                                }
                                v vVar2 = (v) c1379d.g(v.f9421f, c1381f);
                                this.f9242h = vVar2;
                                if (bVar2 != null) {
                                    bVar2.k(vVar2);
                                    this.f9242h = bVar2.g();
                                }
                                this.f9239c |= 2;
                            }
                        } else {
                            int i13 = (i10 == true ? 1 : 0) & 4;
                            i10 = i10;
                            if (i13 != 4) {
                                this.f9240f = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 4;
                            }
                            this.f9240f.add((q) c1379d.g(q.f9348p, c1381f));
                        }
                    }
                    z4 = true;
                } catch (Throwable th2) {
                    if (((i10 == true ? 1 : 0) & 1) == 1) {
                        this.d = Collections.unmodifiableList(this.d);
                    }
                    if (((i10 == true ? 1 : 0) & 2) == 2) {
                        this.e = Collections.unmodifiableList(this.e);
                    }
                    if (((i10 == true ? 1 : 0) & 4) == 4) {
                        this.f9240f = Collections.unmodifiableList(this.f9240f);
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
        if (((i10 == true ? 1 : 0) & 1) == 1) {
            this.d = Collections.unmodifiableList(this.d);
        }
        if (((i10 == true ? 1 : 0) & 2) == 2) {
            this.e = Collections.unmodifiableList(this.e);
        }
        if (((i10 == true ? 1 : 0) & 4) == 4) {
            this.f9240f = Collections.unmodifiableList(this.f9240f);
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
