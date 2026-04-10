package Vf;

import A.S;
import Vf.p;
import Vf.s;
import Vf.v;
import androidx.recyclerview.widget.ItemTouchHelper;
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
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends AbstractC1383h.c<b> {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final b f9098h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final a f9099i0 = new a();

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f9100V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public List<Integer> f9101W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f9102Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public List<p> f9103Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public List<Integer> f9104a0;
    public final AbstractC1378c b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f9105b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9106c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public s f9107c0;
    public int d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public List<Integer> f9108d0;
    public int e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public v f9109e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9110f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public byte f9111f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<r> f9112g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f9113g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<p> f9114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<Integer> f9115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List<Integer> f9117k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List<p> f9119m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List<Integer> f9120n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9121o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public List<Vf.c> f9122p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public List<h> f9123q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public List<m> f9124r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List<q> f9125s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public List<f> f9126t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List<Integer> f9127u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f9128w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f9129x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p f9130y;

    public static class a extends AbstractC1377b<b> {
        @Override // bg.InterfaceC1393r
        public final Object a(C1379d c1379d, C1381f c1381f) throws C1385j {
            return new b(c1379d, c1381f);
        }
    }

    /* JADX INFO: renamed from: Vf.b$b, reason: collision with other inner class name */
    public static final class C0123b extends AbstractC1383h.b<b, C0123b> {
        public int d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f9135f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f9136g;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f9149t;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f9151w;
        public int e = 6;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public List<r> f9137h = Collections.emptyList();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public List<p> f9138i = Collections.emptyList();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public List<Integer> f9139j = Collections.emptyList();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<Integer> f9140k = Collections.emptyList();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public List<p> f9141l = Collections.emptyList();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public List<Integer> f9142m = Collections.emptyList();

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public List<Vf.c> f9143n = Collections.emptyList();

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public List<h> f9144o = Collections.emptyList();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public List<m> f9145p = Collections.emptyList();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public List<q> f9146q = Collections.emptyList();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public List<f> f9147r = Collections.emptyList();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public List<Integer> f9148s = Collections.emptyList();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public p f9150u = p.f9307t;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public List<Integer> f9152x = Collections.emptyList();

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public List<p> f9153y = Collections.emptyList();

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public List<Integer> f9131V = Collections.emptyList();

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public s f9132W = s.f9384g;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public List<Integer> f9133Y = Collections.emptyList();

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public v f9134Z = v.e;

        @Override // bg.AbstractC1376a.AbstractC0190a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC1376a.AbstractC0190a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        @Override // bg.InterfaceC1391p.a
        public final InterfaceC1391p build() {
            b bVarK = k();
            if (bVarK.isInitialized()) {
                return bVarK;
            }
            throw new C1397v();
        }

        @Override // bg.AbstractC1383h.a
        public final Object clone() throws CloneNotSupportedException {
            C0123b c0123b = new C0123b();
            c0123b.l(k());
            return c0123b;
        }

        @Override // bg.AbstractC1383h.a
        /* JADX INFO: renamed from: d */
        public final AbstractC1383h.a clone() {
            C0123b c0123b = new C0123b();
            c0123b.l(k());
            return c0123b;
        }

        @Override // bg.AbstractC1383h.a
        public final /* bridge */ /* synthetic */ AbstractC1383h.a e(AbstractC1383h abstractC1383h) {
            l((b) abstractC1383h);
            return this;
        }

        @Override // bg.AbstractC1376a.AbstractC0190a, bg.InterfaceC1391p.a
        public final /* bridge */ /* synthetic */ InterfaceC1391p.a h(C1379d c1379d, C1381f c1381f) throws Throwable {
            m(c1379d, c1381f);
            return this;
        }

        public final b k() {
            b bVar = new b(this);
            int i10 = this.d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            bVar.d = this.e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            bVar.e = this.f9135f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            bVar.f9110f = this.f9136g;
            if ((i10 & 8) == 8) {
                this.f9137h = Collections.unmodifiableList(this.f9137h);
                this.d &= -9;
            }
            bVar.f9112g = this.f9137h;
            if ((this.d & 16) == 16) {
                this.f9138i = Collections.unmodifiableList(this.f9138i);
                this.d &= -17;
            }
            bVar.f9114h = this.f9138i;
            if ((this.d & 32) == 32) {
                this.f9139j = Collections.unmodifiableList(this.f9139j);
                this.d &= -33;
            }
            bVar.f9115i = this.f9139j;
            if ((this.d & 64) == 64) {
                this.f9140k = Collections.unmodifiableList(this.f9140k);
                this.d &= -65;
            }
            bVar.f9117k = this.f9140k;
            if ((this.d & 128) == 128) {
                this.f9141l = Collections.unmodifiableList(this.f9141l);
                this.d &= -129;
            }
            bVar.f9119m = this.f9141l;
            if ((this.d & 256) == 256) {
                this.f9142m = Collections.unmodifiableList(this.f9142m);
                this.d &= -257;
            }
            bVar.f9120n = this.f9142m;
            if ((this.d & 512) == 512) {
                this.f9143n = Collections.unmodifiableList(this.f9143n);
                this.d &= -513;
            }
            bVar.f9122p = this.f9143n;
            if ((this.d & 1024) == 1024) {
                this.f9144o = Collections.unmodifiableList(this.f9144o);
                this.d &= -1025;
            }
            bVar.f9123q = this.f9144o;
            if ((this.d & 2048) == 2048) {
                this.f9145p = Collections.unmodifiableList(this.f9145p);
                this.d &= -2049;
            }
            bVar.f9124r = this.f9145p;
            if ((this.d & 4096) == 4096) {
                this.f9146q = Collections.unmodifiableList(this.f9146q);
                this.d &= -4097;
            }
            bVar.f9125s = this.f9146q;
            if ((this.d & 8192) == 8192) {
                this.f9147r = Collections.unmodifiableList(this.f9147r);
                this.d &= -8193;
            }
            bVar.f9126t = this.f9147r;
            if ((this.d & 16384) == 16384) {
                this.f9148s = Collections.unmodifiableList(this.f9148s);
                this.d &= -16385;
            }
            bVar.f9127u = this.f9148s;
            if ((i10 & 32768) == 32768) {
                i11 |= 8;
            }
            bVar.f9129x = this.f9149t;
            if ((i10 & 65536) == 65536) {
                i11 |= 16;
            }
            bVar.f9130y = this.f9150u;
            if ((i10 & 131072) == 131072) {
                i11 |= 32;
            }
            bVar.f9100V = this.f9151w;
            if ((this.d & 262144) == 262144) {
                this.f9152x = Collections.unmodifiableList(this.f9152x);
                this.d &= -262145;
            }
            bVar.f9101W = this.f9152x;
            if ((this.d & 524288) == 524288) {
                this.f9153y = Collections.unmodifiableList(this.f9153y);
                this.d &= -524289;
            }
            bVar.f9103Z = this.f9153y;
            if ((this.d & 1048576) == 1048576) {
                this.f9131V = Collections.unmodifiableList(this.f9131V);
                this.d &= -1048577;
            }
            bVar.f9104a0 = this.f9131V;
            if ((i10 & 2097152) == 2097152) {
                i11 |= 64;
            }
            bVar.f9107c0 = this.f9132W;
            if ((this.d & 4194304) == 4194304) {
                this.f9133Y = Collections.unmodifiableList(this.f9133Y);
                this.d &= -4194305;
            }
            bVar.f9108d0 = this.f9133Y;
            if ((i10 & 8388608) == 8388608) {
                i11 |= 128;
            }
            bVar.f9109e0 = this.f9134Z;
            bVar.f9106c = i11;
            return bVar;
        }

        public final void l(b bVar) {
            v vVar;
            s sVar;
            p pVar;
            if (bVar == b.f9098h0) {
                return;
            }
            int i10 = bVar.f9106c;
            if ((i10 & 1) == 1) {
                int i11 = bVar.d;
                this.d = 1 | this.d;
                this.e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = bVar.e;
                this.d = 2 | this.d;
                this.f9135f = i12;
            }
            if ((i10 & 4) == 4) {
                int i13 = bVar.f9110f;
                this.d = 4 | this.d;
                this.f9136g = i13;
            }
            if (!bVar.f9112g.isEmpty()) {
                if (this.f9137h.isEmpty()) {
                    this.f9137h = bVar.f9112g;
                    this.d &= -9;
                } else {
                    if ((this.d & 8) != 8) {
                        this.f9137h = new ArrayList(this.f9137h);
                        this.d |= 8;
                    }
                    this.f9137h.addAll(bVar.f9112g);
                }
            }
            if (!bVar.f9114h.isEmpty()) {
                if (this.f9138i.isEmpty()) {
                    this.f9138i = bVar.f9114h;
                    this.d &= -17;
                } else {
                    if ((this.d & 16) != 16) {
                        this.f9138i = new ArrayList(this.f9138i);
                        this.d |= 16;
                    }
                    this.f9138i.addAll(bVar.f9114h);
                }
            }
            if (!bVar.f9115i.isEmpty()) {
                if (this.f9139j.isEmpty()) {
                    this.f9139j = bVar.f9115i;
                    this.d &= -33;
                } else {
                    if ((this.d & 32) != 32) {
                        this.f9139j = new ArrayList(this.f9139j);
                        this.d |= 32;
                    }
                    this.f9139j.addAll(bVar.f9115i);
                }
            }
            if (!bVar.f9117k.isEmpty()) {
                if (this.f9140k.isEmpty()) {
                    this.f9140k = bVar.f9117k;
                    this.d &= -65;
                } else {
                    if ((this.d & 64) != 64) {
                        this.f9140k = new ArrayList(this.f9140k);
                        this.d |= 64;
                    }
                    this.f9140k.addAll(bVar.f9117k);
                }
            }
            if (!bVar.f9119m.isEmpty()) {
                if (this.f9141l.isEmpty()) {
                    this.f9141l = bVar.f9119m;
                    this.d &= -129;
                } else {
                    if ((this.d & 128) != 128) {
                        this.f9141l = new ArrayList(this.f9141l);
                        this.d |= 128;
                    }
                    this.f9141l.addAll(bVar.f9119m);
                }
            }
            if (!bVar.f9120n.isEmpty()) {
                if (this.f9142m.isEmpty()) {
                    this.f9142m = bVar.f9120n;
                    this.d &= -257;
                } else {
                    if ((this.d & 256) != 256) {
                        this.f9142m = new ArrayList(this.f9142m);
                        this.d |= 256;
                    }
                    this.f9142m.addAll(bVar.f9120n);
                }
            }
            if (!bVar.f9122p.isEmpty()) {
                if (this.f9143n.isEmpty()) {
                    this.f9143n = bVar.f9122p;
                    this.d &= -513;
                } else {
                    if ((this.d & 512) != 512) {
                        this.f9143n = new ArrayList(this.f9143n);
                        this.d |= 512;
                    }
                    this.f9143n.addAll(bVar.f9122p);
                }
            }
            if (!bVar.f9123q.isEmpty()) {
                if (this.f9144o.isEmpty()) {
                    this.f9144o = bVar.f9123q;
                    this.d &= -1025;
                } else {
                    if ((this.d & 1024) != 1024) {
                        this.f9144o = new ArrayList(this.f9144o);
                        this.d |= 1024;
                    }
                    this.f9144o.addAll(bVar.f9123q);
                }
            }
            if (!bVar.f9124r.isEmpty()) {
                if (this.f9145p.isEmpty()) {
                    this.f9145p = bVar.f9124r;
                    this.d &= -2049;
                } else {
                    if ((this.d & 2048) != 2048) {
                        this.f9145p = new ArrayList(this.f9145p);
                        this.d |= 2048;
                    }
                    this.f9145p.addAll(bVar.f9124r);
                }
            }
            if (!bVar.f9125s.isEmpty()) {
                if (this.f9146q.isEmpty()) {
                    this.f9146q = bVar.f9125s;
                    this.d &= -4097;
                } else {
                    if ((this.d & 4096) != 4096) {
                        this.f9146q = new ArrayList(this.f9146q);
                        this.d |= 4096;
                    }
                    this.f9146q.addAll(bVar.f9125s);
                }
            }
            if (!bVar.f9126t.isEmpty()) {
                if (this.f9147r.isEmpty()) {
                    this.f9147r = bVar.f9126t;
                    this.d &= -8193;
                } else {
                    if ((this.d & 8192) != 8192) {
                        this.f9147r = new ArrayList(this.f9147r);
                        this.d |= 8192;
                    }
                    this.f9147r.addAll(bVar.f9126t);
                }
            }
            if (!bVar.f9127u.isEmpty()) {
                if (this.f9148s.isEmpty()) {
                    this.f9148s = bVar.f9127u;
                    this.d &= -16385;
                } else {
                    if ((this.d & 16384) != 16384) {
                        this.f9148s = new ArrayList(this.f9148s);
                        this.d |= 16384;
                    }
                    this.f9148s.addAll(bVar.f9127u);
                }
            }
            int i14 = bVar.f9106c;
            if ((i14 & 8) == 8) {
                int i15 = bVar.f9129x;
                this.d |= 32768;
                this.f9149t = i15;
            }
            if ((i14 & 16) == 16) {
                p pVar2 = bVar.f9130y;
                if ((this.d & 65536) != 65536 || (pVar = this.f9150u) == p.f9307t) {
                    this.f9150u = pVar2;
                } else {
                    p.c cVarN = p.n(pVar);
                    cVarN.l(pVar2);
                    this.f9150u = cVarN.k();
                }
                this.d |= 65536;
            }
            if ((bVar.f9106c & 32) == 32) {
                int i16 = bVar.f9100V;
                this.d |= 131072;
                this.f9151w = i16;
            }
            if (!bVar.f9101W.isEmpty()) {
                if (this.f9152x.isEmpty()) {
                    this.f9152x = bVar.f9101W;
                    this.d &= -262145;
                } else {
                    if ((this.d & 262144) != 262144) {
                        this.f9152x = new ArrayList(this.f9152x);
                        this.d |= 262144;
                    }
                    this.f9152x.addAll(bVar.f9101W);
                }
            }
            if (!bVar.f9103Z.isEmpty()) {
                if (this.f9153y.isEmpty()) {
                    this.f9153y = bVar.f9103Z;
                    this.d &= -524289;
                } else {
                    if ((this.d & 524288) != 524288) {
                        this.f9153y = new ArrayList(this.f9153y);
                        this.d |= 524288;
                    }
                    this.f9153y.addAll(bVar.f9103Z);
                }
            }
            if (!bVar.f9104a0.isEmpty()) {
                if (this.f9131V.isEmpty()) {
                    this.f9131V = bVar.f9104a0;
                    this.d &= -1048577;
                } else {
                    if ((this.d & 1048576) != 1048576) {
                        this.f9131V = new ArrayList(this.f9131V);
                        this.d |= 1048576;
                    }
                    this.f9131V.addAll(bVar.f9104a0);
                }
            }
            if ((bVar.f9106c & 64) == 64) {
                s sVar2 = bVar.f9107c0;
                if ((this.d & 2097152) != 2097152 || (sVar = this.f9132W) == s.f9384g) {
                    this.f9132W = sVar2;
                } else {
                    s.b bVarD = s.d(sVar);
                    bVarD.k(sVar2);
                    this.f9132W = bVarD.g();
                }
                this.d |= 2097152;
            }
            if (!bVar.f9108d0.isEmpty()) {
                if (this.f9133Y.isEmpty()) {
                    this.f9133Y = bVar.f9108d0;
                    this.d &= -4194305;
                } else {
                    if ((this.d & 4194304) != 4194304) {
                        this.f9133Y = new ArrayList(this.f9133Y);
                        this.d |= 4194304;
                    }
                    this.f9133Y.addAll(bVar.f9108d0);
                }
            }
            if ((bVar.f9106c & 128) == 128) {
                v vVar2 = bVar.f9109e0;
                if ((this.d & 8388608) != 8388608 || (vVar = this.f9134Z) == v.e) {
                    this.f9134Z = vVar2;
                } else {
                    v.b bVar2 = new v.b();
                    bVar2.k(vVar);
                    bVar2.k(vVar2);
                    this.f9134Z = bVar2.g();
                }
                this.d |= 8388608;
            }
            g(bVar);
            this.f11517a = this.f11517a.c(bVar.b);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m(C1379d c1379d, C1381f c1381f) throws Throwable {
            b bVar = null;
            try {
                try {
                    b.f9099i0.getClass();
                    l(new b(c1379d, c1381f));
                } catch (C1385j e) {
                    b bVar2 = (b) e.f11526a;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        bVar = bVar2;
                        if (bVar != null) {
                            l(bVar);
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
        CLASS(0),
        INTERFACE(1),
        ENUM_CLASS(2),
        /* JADX INFO: Fake field, exist only in values array */
        ENUM_ENTRY(3),
        ANNOTATION_CLASS(4),
        /* JADX INFO: Fake field, exist only in values array */
        OBJECT(5),
        COMPANION_OBJECT(6);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9157a;

        c(int i10) {
            this.f9157a = i10;
        }

        @Override // bg.C1384i.a
        public final int getNumber() {
            return this.f9157a;
        }
    }

    static {
        b bVar = new b(0);
        f9098h0 = bVar;
        bVar.l();
    }

    public b() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(C0123b c0123b) {
        super(c0123b);
        this.f9116j = -1;
        this.f9118l = -1;
        this.f9121o = -1;
        this.f9128w = -1;
        this.f9102Y = -1;
        this.f9105b0 = -1;
        this.f9111f0 = (byte) -1;
        this.f9113g0 = -1;
        this.b = c0123b.f11517a;
    }

    @Override // bg.InterfaceC1391p
    public final void a(C1380e c1380e) throws IOException {
        getSerializedSize();
        AbstractC1383h.c.a aVar = new AbstractC1383h.c.a(this);
        if ((this.f9106c & 1) == 1) {
            c1380e.m(1, this.d);
        }
        if (this.f9115i.size() > 0) {
            c1380e.v(18);
            c1380e.v(this.f9116j);
        }
        for (int i10 = 0; i10 < this.f9115i.size(); i10++) {
            c1380e.n(this.f9115i.get(i10).intValue());
        }
        if ((this.f9106c & 2) == 2) {
            c1380e.m(3, this.e);
        }
        if ((this.f9106c & 4) == 4) {
            c1380e.m(4, this.f9110f);
        }
        for (int i11 = 0; i11 < this.f9112g.size(); i11++) {
            c1380e.o(5, this.f9112g.get(i11));
        }
        for (int i12 = 0; i12 < this.f9114h.size(); i12++) {
            c1380e.o(6, this.f9114h.get(i12));
        }
        if (this.f9117k.size() > 0) {
            c1380e.v(58);
            c1380e.v(this.f9118l);
        }
        for (int i13 = 0; i13 < this.f9117k.size(); i13++) {
            c1380e.n(this.f9117k.get(i13).intValue());
        }
        for (int i14 = 0; i14 < this.f9122p.size(); i14++) {
            c1380e.o(8, this.f9122p.get(i14));
        }
        for (int i15 = 0; i15 < this.f9123q.size(); i15++) {
            c1380e.o(9, this.f9123q.get(i15));
        }
        for (int i16 = 0; i16 < this.f9124r.size(); i16++) {
            c1380e.o(10, this.f9124r.get(i16));
        }
        for (int i17 = 0; i17 < this.f9125s.size(); i17++) {
            c1380e.o(11, this.f9125s.get(i17));
        }
        for (int i18 = 0; i18 < this.f9126t.size(); i18++) {
            c1380e.o(13, this.f9126t.get(i18));
        }
        if (this.f9127u.size() > 0) {
            c1380e.v(130);
            c1380e.v(this.f9128w);
        }
        for (int i19 = 0; i19 < this.f9127u.size(); i19++) {
            c1380e.n(this.f9127u.get(i19).intValue());
        }
        if ((this.f9106c & 8) == 8) {
            c1380e.m(17, this.f9129x);
        }
        if ((this.f9106c & 16) == 16) {
            c1380e.o(18, this.f9130y);
        }
        if ((this.f9106c & 32) == 32) {
            c1380e.m(19, this.f9100V);
        }
        for (int i20 = 0; i20 < this.f9119m.size(); i20++) {
            c1380e.o(20, this.f9119m.get(i20));
        }
        if (this.f9120n.size() > 0) {
            c1380e.v(170);
            c1380e.v(this.f9121o);
        }
        for (int i21 = 0; i21 < this.f9120n.size(); i21++) {
            c1380e.n(this.f9120n.get(i21).intValue());
        }
        if (this.f9101W.size() > 0) {
            c1380e.v(178);
            c1380e.v(this.f9102Y);
        }
        for (int i22 = 0; i22 < this.f9101W.size(); i22++) {
            c1380e.n(this.f9101W.get(i22).intValue());
        }
        for (int i23 = 0; i23 < this.f9103Z.size(); i23++) {
            c1380e.o(23, this.f9103Z.get(i23));
        }
        if (this.f9104a0.size() > 0) {
            c1380e.v(194);
            c1380e.v(this.f9105b0);
        }
        for (int i24 = 0; i24 < this.f9104a0.size(); i24++) {
            c1380e.n(this.f9104a0.get(i24).intValue());
        }
        if ((this.f9106c & 64) == 64) {
            c1380e.o(30, this.f9107c0);
        }
        for (int i25 = 0; i25 < this.f9108d0.size(); i25++) {
            c1380e.m(31, this.f9108d0.get(i25).intValue());
        }
        if ((this.f9106c & 128) == 128) {
            c1380e.o(32, this.f9109e0);
        }
        aVar.a(19000, c1380e);
        c1380e.r(this.b);
    }

    @Override // bg.InterfaceC1392q
    public final InterfaceC1391p getDefaultInstanceForType() {
        return f9098h0;
    }

    @Override // bg.InterfaceC1391p
    public final int getSerializedSize() {
        int i10 = this.f9113g0;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f9106c & 1) == 1 ? C1380e.b(1, this.d) : 0;
        int iC = 0;
        for (int i11 = 0; i11 < this.f9115i.size(); i11++) {
            iC += C1380e.c(this.f9115i.get(i11).intValue());
        }
        int iD = iB + iC;
        if (!this.f9115i.isEmpty()) {
            iD = iD + 1 + C1380e.c(iC);
        }
        this.f9116j = iC;
        if ((this.f9106c & 2) == 2) {
            iD += C1380e.b(3, this.e);
        }
        if ((this.f9106c & 4) == 4) {
            iD += C1380e.b(4, this.f9110f);
        }
        for (int i12 = 0; i12 < this.f9112g.size(); i12++) {
            iD += C1380e.d(5, this.f9112g.get(i12));
        }
        for (int i13 = 0; i13 < this.f9114h.size(); i13++) {
            iD += C1380e.d(6, this.f9114h.get(i13));
        }
        int iC2 = 0;
        for (int i14 = 0; i14 < this.f9117k.size(); i14++) {
            iC2 += C1380e.c(this.f9117k.get(i14).intValue());
        }
        int iD2 = iD + iC2;
        if (!this.f9117k.isEmpty()) {
            iD2 = iD2 + 1 + C1380e.c(iC2);
        }
        this.f9118l = iC2;
        for (int i15 = 0; i15 < this.f9122p.size(); i15++) {
            iD2 += C1380e.d(8, this.f9122p.get(i15));
        }
        for (int i16 = 0; i16 < this.f9123q.size(); i16++) {
            iD2 += C1380e.d(9, this.f9123q.get(i16));
        }
        for (int i17 = 0; i17 < this.f9124r.size(); i17++) {
            iD2 += C1380e.d(10, this.f9124r.get(i17));
        }
        for (int i18 = 0; i18 < this.f9125s.size(); i18++) {
            iD2 += C1380e.d(11, this.f9125s.get(i18));
        }
        for (int i19 = 0; i19 < this.f9126t.size(); i19++) {
            iD2 += C1380e.d(13, this.f9126t.get(i19));
        }
        int iC3 = 0;
        for (int i20 = 0; i20 < this.f9127u.size(); i20++) {
            iC3 += C1380e.c(this.f9127u.get(i20).intValue());
        }
        int iD3 = iD2 + iC3;
        if (!this.f9127u.isEmpty()) {
            iD3 = iD3 + 2 + C1380e.c(iC3);
        }
        this.f9128w = iC3;
        if ((this.f9106c & 8) == 8) {
            iD3 += C1380e.b(17, this.f9129x);
        }
        if ((this.f9106c & 16) == 16) {
            iD3 += C1380e.d(18, this.f9130y);
        }
        if ((this.f9106c & 32) == 32) {
            iD3 += C1380e.b(19, this.f9100V);
        }
        for (int i21 = 0; i21 < this.f9119m.size(); i21++) {
            iD3 += C1380e.d(20, this.f9119m.get(i21));
        }
        int iC4 = 0;
        for (int i22 = 0; i22 < this.f9120n.size(); i22++) {
            iC4 += C1380e.c(this.f9120n.get(i22).intValue());
        }
        int iC5 = iD3 + iC4;
        if (!this.f9120n.isEmpty()) {
            iC5 = iC5 + 2 + C1380e.c(iC4);
        }
        this.f9121o = iC4;
        int iC6 = 0;
        for (int i23 = 0; i23 < this.f9101W.size(); i23++) {
            iC6 += C1380e.c(this.f9101W.get(i23).intValue());
        }
        int iD4 = iC5 + iC6;
        if (!this.f9101W.isEmpty()) {
            iD4 = iD4 + 2 + C1380e.c(iC6);
        }
        this.f9102Y = iC6;
        for (int i24 = 0; i24 < this.f9103Z.size(); i24++) {
            iD4 += C1380e.d(23, this.f9103Z.get(i24));
        }
        int iC7 = 0;
        for (int i25 = 0; i25 < this.f9104a0.size(); i25++) {
            iC7 += C1380e.c(this.f9104a0.get(i25).intValue());
        }
        int iD5 = iD4 + iC7;
        if (!this.f9104a0.isEmpty()) {
            iD5 = iD5 + 2 + C1380e.c(iC7);
        }
        this.f9105b0 = iC7;
        if ((this.f9106c & 64) == 64) {
            iD5 += C1380e.d(30, this.f9107c0);
        }
        int iC8 = 0;
        for (int i26 = 0; i26 < this.f9108d0.size(); i26++) {
            iC8 += C1380e.c(this.f9108d0.get(i26).intValue());
        }
        int iC9 = S.c(2, iD5 + iC8, this.f9108d0);
        if ((this.f9106c & 128) == 128) {
            iC9 += C1380e.d(32, this.f9109e0);
        }
        int size = this.b.size() + e() + iC9;
        this.f9113g0 = size;
        return size;
    }

    @Override // bg.InterfaceC1392q
    public final boolean isInitialized() {
        byte b = this.f9111f0;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.f9106c & 2) != 2) {
            this.f9111f0 = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f9112g.size(); i10++) {
            if (!this.f9112g.get(i10).isInitialized()) {
                this.f9111f0 = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.f9114h.size(); i11++) {
            if (!this.f9114h.get(i11).isInitialized()) {
                this.f9111f0 = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < this.f9119m.size(); i12++) {
            if (!this.f9119m.get(i12).isInitialized()) {
                this.f9111f0 = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < this.f9122p.size(); i13++) {
            if (!this.f9122p.get(i13).isInitialized()) {
                this.f9111f0 = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < this.f9123q.size(); i14++) {
            if (!this.f9123q.get(i14).isInitialized()) {
                this.f9111f0 = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < this.f9124r.size(); i15++) {
            if (!this.f9124r.get(i15).isInitialized()) {
                this.f9111f0 = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < this.f9125s.size(); i16++) {
            if (!this.f9125s.get(i16).isInitialized()) {
                this.f9111f0 = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < this.f9126t.size(); i17++) {
            if (!this.f9126t.get(i17).isInitialized()) {
                this.f9111f0 = (byte) 0;
                return false;
            }
        }
        if ((this.f9106c & 16) == 16 && !this.f9130y.isInitialized()) {
            this.f9111f0 = (byte) 0;
            return false;
        }
        for (int i18 = 0; i18 < this.f9103Z.size(); i18++) {
            if (!this.f9103Z.get(i18).isInitialized()) {
                this.f9111f0 = (byte) 0;
                return false;
            }
        }
        if ((this.f9106c & 64) == 64 && !this.f9107c0.isInitialized()) {
            this.f9111f0 = (byte) 0;
            return false;
        }
        if (d()) {
            this.f9111f0 = (byte) 1;
            return true;
        }
        this.f9111f0 = (byte) 0;
        return false;
    }

    public final void l() {
        this.d = 6;
        this.e = 0;
        this.f9110f = 0;
        this.f9112g = Collections.emptyList();
        this.f9114h = Collections.emptyList();
        this.f9115i = Collections.emptyList();
        this.f9117k = Collections.emptyList();
        this.f9119m = Collections.emptyList();
        this.f9120n = Collections.emptyList();
        this.f9122p = Collections.emptyList();
        this.f9123q = Collections.emptyList();
        this.f9124r = Collections.emptyList();
        this.f9125s = Collections.emptyList();
        this.f9126t = Collections.emptyList();
        this.f9127u = Collections.emptyList();
        this.f9129x = 0;
        this.f9130y = p.f9307t;
        this.f9100V = 0;
        this.f9101W = Collections.emptyList();
        this.f9103Z = Collections.emptyList();
        this.f9104a0 = Collections.emptyList();
        this.f9107c0 = s.f9384g;
        this.f9108d0 = Collections.emptyList();
        this.f9109e0 = v.e;
    }

    @Override // bg.InterfaceC1391p
    public final InterfaceC1391p.a newBuilderForType() {
        return new C0123b();
    }

    @Override // bg.InterfaceC1391p
    public final InterfaceC1391p.a toBuilder() {
        C0123b c0123b = new C0123b();
        c0123b.l(this);
        return c0123b;
    }

    public b(int i10) {
        this.f9116j = -1;
        this.f9118l = -1;
        this.f9121o = -1;
        this.f9128w = -1;
        this.f9102Y = -1;
        this.f9105b0 = -1;
        this.f9111f0 = (byte) -1;
        this.f9113g0 = -1;
        this.b = AbstractC1378c.f11501a;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:289:0x0036 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v23, types: [Vf.v$b] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r9v51, types: [Vf.p$c] */
    /* JADX WARN: Type inference failed for: r9v82, types: [Vf.s$b] */
    public b(C1379d c1379d, C1381f c1381f) throws C1385j {
        boolean z4;
        this.f9116j = -1;
        this.f9118l = -1;
        this.f9121o = -1;
        this.f9128w = -1;
        this.f9102Y = -1;
        this.f9105b0 = -1;
        this.f9111f0 = (byte) -1;
        this.f9113g0 = -1;
        l();
        AbstractC1378c.b bVarL = AbstractC1378c.l();
        C1380e c1380eJ = C1380e.j(bVarL, 1);
        boolean z7 = false;
        int i10 = 0;
        while (true) {
            ?? J10 = 64;
            if (!z7) {
                try {
                    try {
                        int iN = c1379d.n();
                        switch (iN) {
                            case 0:
                                z4 = true;
                                z7 = true;
                                break;
                            case 8:
                                z4 = true;
                                this.f9106c |= 1;
                                this.d = c1379d.f();
                                break;
                            case 16:
                                if ((i10 & 32) != 32) {
                                    this.f9115i = new ArrayList();
                                    i10 |= 32;
                                }
                                this.f9115i.add(Integer.valueOf(c1379d.f()));
                                z4 = true;
                                break;
                            case 18:
                                int iD = c1379d.d(c1379d.k());
                                if ((i10 & 32) != 32 && c1379d.b() > 0) {
                                    this.f9115i = new ArrayList();
                                    i10 |= 32;
                                }
                                while (c1379d.b() > 0) {
                                    this.f9115i.add(Integer.valueOf(c1379d.f()));
                                }
                                c1379d.c(iD);
                                z4 = true;
                                break;
                            case 24:
                                this.f9106c |= 2;
                                this.e = c1379d.f();
                                z4 = true;
                                break;
                            case 32:
                                this.f9106c |= 4;
                                this.f9110f = c1379d.f();
                                z4 = true;
                                break;
                            case 42:
                                if ((i10 & 8) != 8) {
                                    this.f9112g = new ArrayList();
                                    i10 |= 8;
                                }
                                this.f9112g.add((r) c1379d.g(r.f9368n, c1381f));
                                z4 = true;
                                break;
                            case 50:
                                if ((i10 & 16) != 16) {
                                    this.f9114h = new ArrayList();
                                    i10 |= 16;
                                }
                                this.f9114h.add((p) c1379d.g(p.f9308u, c1381f));
                                z4 = true;
                                break;
                            case 56:
                                if ((i10 & 64) != 64) {
                                    this.f9117k = new ArrayList();
                                    i10 |= 64;
                                }
                                this.f9117k.add(Integer.valueOf(c1379d.f()));
                                z4 = true;
                                break;
                            case 58:
                                int iD2 = c1379d.d(c1379d.k());
                                if ((i10 & 64) != 64 && c1379d.b() > 0) {
                                    this.f9117k = new ArrayList();
                                    i10 |= 64;
                                }
                                while (c1379d.b() > 0) {
                                    this.f9117k.add(Integer.valueOf(c1379d.f()));
                                }
                                c1379d.c(iD2);
                                z4 = true;
                                break;
                            case 66:
                                if ((i10 & 512) != 512) {
                                    this.f9122p = new ArrayList();
                                    i10 |= 512;
                                }
                                this.f9122p.add((Vf.c) c1379d.g(Vf.c.f9159j, c1381f));
                                z4 = true;
                                break;
                            case 74:
                                if ((i10 & 1024) != 1024) {
                                    this.f9123q = new ArrayList();
                                    i10 |= 1024;
                                }
                                this.f9123q.add((h) c1379d.g(h.f9205w, c1381f));
                                z4 = true;
                                break;
                            case 82:
                                if ((i10 & 2048) != 2048) {
                                    this.f9124r = new ArrayList();
                                    i10 |= 2048;
                                }
                                this.f9124r.add((m) c1379d.g(m.f9260w, c1381f));
                                z4 = true;
                                break;
                            case 90:
                                if ((i10 & 4096) != 4096) {
                                    this.f9125s = new ArrayList();
                                    i10 |= 4096;
                                }
                                this.f9125s.add((q) c1379d.g(q.f9348p, c1381f));
                                z4 = true;
                                break;
                            case 106:
                                if ((i10 & 8192) != 8192) {
                                    this.f9126t = new ArrayList();
                                    i10 |= 8192;
                                }
                                this.f9126t.add((f) c1379d.g(f.f9184h, c1381f));
                                z4 = true;
                                break;
                            case 128:
                                if ((i10 & 16384) != 16384) {
                                    this.f9127u = new ArrayList();
                                    i10 |= 16384;
                                }
                                this.f9127u.add(Integer.valueOf(c1379d.f()));
                                z4 = true;
                                break;
                            case 130:
                                int iD3 = c1379d.d(c1379d.k());
                                if ((i10 & 16384) != 16384 && c1379d.b() > 0) {
                                    this.f9127u = new ArrayList();
                                    i10 |= 16384;
                                }
                                while (c1379d.b() > 0) {
                                    this.f9127u.add(Integer.valueOf(c1379d.f()));
                                }
                                c1379d.c(iD3);
                                z4 = true;
                                break;
                            case 136:
                                this.f9106c |= 8;
                                this.f9129x = c1379d.f();
                                z4 = true;
                                break;
                            case 146:
                                ?? O4 = (this.f9106c & 16) == 16 ? this.f9130y.toBuilder() : null;
                                p pVar = (p) c1379d.g(p.f9308u, c1381f);
                                this.f9130y = pVar;
                                if (O4 != 0) {
                                    O4.l(pVar);
                                    this.f9130y = O4.k();
                                }
                                this.f9106c |= 16;
                                z4 = true;
                                break;
                            case 152:
                                this.f9106c |= 32;
                                this.f9100V = c1379d.f();
                                z4 = true;
                                break;
                            case 162:
                                if ((i10 & 128) != 128) {
                                    this.f9119m = new ArrayList();
                                    i10 |= 128;
                                }
                                this.f9119m.add((p) c1379d.g(p.f9308u, c1381f));
                                z4 = true;
                                break;
                            case 168:
                                if ((i10 & 256) != 256) {
                                    this.f9120n = new ArrayList();
                                    i10 |= 256;
                                }
                                this.f9120n.add(Integer.valueOf(c1379d.f()));
                                z4 = true;
                                break;
                            case 170:
                                int iD4 = c1379d.d(c1379d.k());
                                if ((i10 & 256) != 256 && c1379d.b() > 0) {
                                    this.f9120n = new ArrayList();
                                    i10 |= 256;
                                }
                                while (c1379d.b() > 0) {
                                    this.f9120n.add(Integer.valueOf(c1379d.f()));
                                }
                                c1379d.c(iD4);
                                z4 = true;
                                break;
                            case 176:
                                if ((i10 & 262144) != 262144) {
                                    this.f9101W = new ArrayList();
                                    i10 |= 262144;
                                }
                                this.f9101W.add(Integer.valueOf(c1379d.f()));
                                z4 = true;
                                break;
                            case 178:
                                int iD5 = c1379d.d(c1379d.k());
                                if ((i10 & 262144) != 262144 && c1379d.b() > 0) {
                                    this.f9101W = new ArrayList();
                                    i10 |= 262144;
                                }
                                while (c1379d.b() > 0) {
                                    this.f9101W.add(Integer.valueOf(c1379d.f()));
                                }
                                c1379d.c(iD5);
                                z4 = true;
                                break;
                            case 186:
                                if ((i10 & 524288) != 524288) {
                                    this.f9103Z = new ArrayList();
                                    i10 |= 524288;
                                }
                                this.f9103Z.add((p) c1379d.g(p.f9308u, c1381f));
                                z4 = true;
                                break;
                            case 192:
                                if ((i10 & 1048576) != 1048576) {
                                    this.f9104a0 = new ArrayList();
                                    i10 |= 1048576;
                                }
                                this.f9104a0.add(Integer.valueOf(c1379d.f()));
                                z4 = true;
                                break;
                            case 194:
                                int iD6 = c1379d.d(c1379d.k());
                                if ((i10 & 1048576) != 1048576 && c1379d.b() > 0) {
                                    this.f9104a0 = new ArrayList();
                                    i10 |= 1048576;
                                }
                                while (c1379d.b() > 0) {
                                    this.f9104a0.add(Integer.valueOf(c1379d.f()));
                                }
                                c1379d.c(iD6);
                                z4 = true;
                                break;
                            case 242:
                                ?? E10 = (this.f9106c & 64) == 64 ? this.f9107c0.e() : null;
                                s sVar = (s) c1379d.g(s.f9385h, c1381f);
                                this.f9107c0 = sVar;
                                if (E10 != 0) {
                                    E10.k(sVar);
                                    this.f9107c0 = E10.g();
                                }
                                this.f9106c |= 64;
                                z4 = true;
                                break;
                            case 248:
                                if ((i10 & 4194304) != 4194304) {
                                    this.f9108d0 = new ArrayList();
                                    i10 |= 4194304;
                                }
                                this.f9108d0.add(Integer.valueOf(c1379d.f()));
                                z4 = true;
                                break;
                            case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                                int iD7 = c1379d.d(c1379d.k());
                                if ((i10 & 4194304) != 4194304 && c1379d.b() > 0) {
                                    this.f9108d0 = new ArrayList();
                                    i10 |= 4194304;
                                }
                                while (c1379d.b() > 0) {
                                    this.f9108d0.add(Integer.valueOf(c1379d.f()));
                                }
                                c1379d.c(iD7);
                                z4 = true;
                                break;
                            case 258:
                                ?? D10 = (this.f9106c & 128) == 128 ? this.f9109e0.d() : null;
                                v vVar = (v) c1379d.g(v.f9421f, c1381f);
                                this.f9109e0 = vVar;
                                if (D10 != 0) {
                                    D10.k(vVar);
                                    this.f9109e0 = D10.g();
                                }
                                this.f9106c |= 128;
                                z4 = true;
                                break;
                            default:
                                J10 = j(c1379d, c1380eJ, c1381f, iN);
                                if (J10 == 0) {
                                    z7 = true;
                                }
                                z4 = true;
                                break;
                        }
                    } catch (Throwable th2) {
                        if ((i10 & 32) == 32) {
                            this.f9115i = Collections.unmodifiableList(this.f9115i);
                        }
                        if ((i10 & 8) == 8) {
                            this.f9112g = Collections.unmodifiableList(this.f9112g);
                        }
                        if ((i10 & 16) == 16) {
                            this.f9114h = Collections.unmodifiableList(this.f9114h);
                        }
                        if ((i10 & 64) == J10) {
                            this.f9117k = Collections.unmodifiableList(this.f9117k);
                        }
                        if ((i10 & 512) == 512) {
                            this.f9122p = Collections.unmodifiableList(this.f9122p);
                        }
                        if ((i10 & 1024) == 1024) {
                            this.f9123q = Collections.unmodifiableList(this.f9123q);
                        }
                        if ((i10 & 2048) == 2048) {
                            this.f9124r = Collections.unmodifiableList(this.f9124r);
                        }
                        if ((i10 & 4096) == 4096) {
                            this.f9125s = Collections.unmodifiableList(this.f9125s);
                        }
                        if ((i10 & 8192) == 8192) {
                            this.f9126t = Collections.unmodifiableList(this.f9126t);
                        }
                        if ((i10 & 16384) == 16384) {
                            this.f9127u = Collections.unmodifiableList(this.f9127u);
                        }
                        if ((i10 & 128) == 128) {
                            this.f9119m = Collections.unmodifiableList(this.f9119m);
                        }
                        if ((i10 & 256) == 256) {
                            this.f9120n = Collections.unmodifiableList(this.f9120n);
                        }
                        if ((i10 & 262144) == 262144) {
                            this.f9101W = Collections.unmodifiableList(this.f9101W);
                        }
                        if ((i10 & 524288) == 524288) {
                            this.f9103Z = Collections.unmodifiableList(this.f9103Z);
                        }
                        if ((i10 & 1048576) == 1048576) {
                            this.f9104a0 = Collections.unmodifiableList(this.f9104a0);
                        }
                        if ((i10 & 4194304) == 4194304) {
                            this.f9108d0 = Collections.unmodifiableList(this.f9108d0);
                        }
                        try {
                            c1380eJ.i();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.b = bVarL.c();
                            throw th3;
                        }
                        this.b = bVarL.c();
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
            } else {
                if ((i10 & 32) == 32) {
                    this.f9115i = Collections.unmodifiableList(this.f9115i);
                }
                if ((i10 & 8) == 8) {
                    this.f9112g = Collections.unmodifiableList(this.f9112g);
                }
                if ((i10 & 16) == 16) {
                    this.f9114h = Collections.unmodifiableList(this.f9114h);
                }
                if ((i10 & 64) == 64) {
                    this.f9117k = Collections.unmodifiableList(this.f9117k);
                }
                if ((i10 & 512) == 512) {
                    this.f9122p = Collections.unmodifiableList(this.f9122p);
                }
                if ((i10 & 1024) == 1024) {
                    this.f9123q = Collections.unmodifiableList(this.f9123q);
                }
                if ((i10 & 2048) == 2048) {
                    this.f9124r = Collections.unmodifiableList(this.f9124r);
                }
                if ((i10 & 4096) == 4096) {
                    this.f9125s = Collections.unmodifiableList(this.f9125s);
                }
                if ((i10 & 8192) == 8192) {
                    this.f9126t = Collections.unmodifiableList(this.f9126t);
                }
                if ((i10 & 16384) == 16384) {
                    this.f9127u = Collections.unmodifiableList(this.f9127u);
                }
                if ((i10 & 128) == 128) {
                    this.f9119m = Collections.unmodifiableList(this.f9119m);
                }
                if ((i10 & 256) == 256) {
                    this.f9120n = Collections.unmodifiableList(this.f9120n);
                }
                if ((i10 & 262144) == 262144) {
                    this.f9101W = Collections.unmodifiableList(this.f9101W);
                }
                if ((i10 & 524288) == 524288) {
                    this.f9103Z = Collections.unmodifiableList(this.f9103Z);
                }
                if ((i10 & 1048576) == 1048576) {
                    this.f9104a0 = Collections.unmodifiableList(this.f9104a0);
                }
                if ((i10 & 4194304) == 4194304) {
                    this.f9108d0 = Collections.unmodifiableList(this.f9108d0);
                }
                try {
                    c1380eJ.i();
                } catch (IOException unused2) {
                } catch (Throwable th4) {
                    this.b = bVarL.c();
                    throw th4;
                }
                this.b = bVarL.c();
                i();
                return;
            }
        }
    }
}
