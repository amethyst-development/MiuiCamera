package U1;

import A3.C0739x;
import A3.H0;
import S3.g;
import V3.InterfaceC1066e;
import V3.InterfaceC1083m0;
import V3.R0;
import b0.A0;
import b0.C1293d0;
import b0.V;
import d0.C2188a;
import e6.y;
import f0.t0;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8733a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8734c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8738i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8739j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8740k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8741l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f8742m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8743n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8744o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f8745p;

    public static b b(int i10, boolean z4, boolean z7, boolean z10, boolean z11) {
        b bVar = new b();
        bVar.f8734c = z4;
        bVar.f8733a = i10;
        bVar.b = z7;
        bVar.e = z10;
        bVar.f8742m = true;
        bVar.f8735f = z11;
        return bVar;
    }

    public final void a() {
        boolean z4 = this.e;
        if (!z4) {
            String componentValue = ((C2188a) Z.a.g().v(C2188a.class)).getComponentValue(this.f8733a);
            t0 t0Var = (t0) Z.a.i().v(t0.class);
            switch (this.f8733a) {
                case 161:
                    this.f8736g = Integer.parseInt(componentValue);
                    InterfaceC1083m0 interfaceC1083m0 = (InterfaceC1083m0) g.a.f8386a.c(InterfaceC1083m0.class);
                    if (interfaceC1083m0 != null) {
                        this.f8736g = (int) (this.f8736g / interfaceC1083m0.getRecordSpeed());
                    }
                    break;
                case 163:
                case 225:
                    this.f8736g = 15000;
                    if (t0Var != null && t0Var.f21966i) {
                        this.f8741l = true;
                        this.f8736g = t0Var.b();
                    }
                    if (((Boolean) R0.impl().map(new H0(8)).orElse(Boolean.FALSE)).booleanValue()) {
                        this.f8745p = true;
                    }
                    break;
                case 167:
                    if (c()) {
                        this.f8741l = true;
                        this.f8736g = (int) (Long.parseLong(((A0) Z.a.a().v(A0.class)).getComponentValue(this.f8733a)) / 1000000);
                        V v2 = (V) Z.a.a().v(V.class);
                        if (v2.l(this.f8733a)) {
                            this.f8736g = v2.h() * this.f8736g;
                        }
                    } else if (t0Var != null && t0Var.c()) {
                        this.f8736g = t0Var.b();
                        this.f8741l = true;
                    } else {
                        y yVar = ((C1293d0) Z.a.a().v(C1293d0.class)).f11281n;
                        if (yVar != null && yVar.f21653f) {
                            this.f8741l = true;
                            this.f8736g = yVar.b;
                        }
                    }
                    break;
                case 171:
                case 228:
                    if (t0Var != null && t0Var.f21966i) {
                        this.f8741l = true;
                        this.f8736g = t0Var.b();
                    }
                    break;
                case 173:
                    if (t0Var != null && t0Var.c()) {
                        this.f8736g = t0Var.b();
                        this.f8741l = true;
                    } else if (!Z.a.i().E()) {
                        this.f8736g = 2000;
                        this.f8741l = true;
                    } else {
                        this.f8736g = Z.a.i().f21931A;
                    }
                    break;
                case 175:
                    y yVar2 = ((C1293d0) Z.a.a().v(C1293d0.class)).f11281n;
                    if (yVar2 != null && yVar2.f21653f) {
                        this.f8741l = true;
                        this.f8736g = yVar2.b;
                    }
                    break;
                case 183:
                case 190:
                    this.f8736g = Integer.parseInt(componentValue);
                    break;
                case 203:
                    this.f8736g = ((Tc.v) Z.a.d().a(Tc.v.class)).f() ? 5000 : 15000;
                    break;
                case 212:
                    this.f8736g = 10000;
                    break;
                case 217:
                    this.f8736g = 10200;
                    break;
                default:
                    this.f8736g = 10000;
                    break;
            }
        } else {
            this.f8736g = 2000;
        }
        int i10 = this.f8733a;
        this.d = (i10 == 163 || i10 == 161 || i10 == 203 || i10 == 173 || z4 || i10 == 189 || i10 == 217 || i10 == 212) ? false : true;
        this.f8737h = false;
        boolean zB = ((s4.e) Z.a.g().v(s4.e.class)).b();
        this.f8740k = zB;
        if (zB || this.f8741l) {
            this.d = false;
        }
        this.f8738i = z4 && !this.f8734c;
        this.f8742m = true;
        int i11 = this.f8733a;
        if (i11 != 187) {
            if (i11 != 191) {
                if (i11 == 203) {
                    this.f8742m = !((Tc.v) Z.a.d().a(Tc.v.class)).f();
                } else if (i11 == 208) {
                    this.f8742m = false;
                }
            }
            this.f8743n = C3290b.b();
        }
        this.f8741l = true;
        InterfaceC1066e.impl().ifPresent(new C0739x(this, 8));
        this.f8743n = C3290b.b();
    }

    public final boolean c() {
        int i10 = this.f8733a;
        if (i10 == 187) {
            return true;
        }
        if (i10 != 167) {
            return false;
        }
        return ((A0) Z.a.a().v(A0.class)).m(this.f8733a);
    }

    public final void d(int i10) {
        this.f8736g = i10;
        this.d = false;
    }
}
