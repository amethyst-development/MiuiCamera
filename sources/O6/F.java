package O6;

import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public class F extends M6.x implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6040a;
    public final Class<?> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public R6.o f6041c;
    public R6.o d;
    public M6.u[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public J6.i f6042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public R6.o f6043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public M6.u[] f6044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public J6.i f6045i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public R6.o f6046j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public M6.u[] f6047k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public R6.o f6048l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public R6.o f6049m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public R6.o f6050n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public R6.o f6051o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public R6.o f6052p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public R6.o f6053q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public R6.o f6054r;

    public F(J6.i iVar) {
        this.f6040a = iVar == null ? "UNKNOWN TYPE" : iVar.toString();
        this.b = iVar == null ? Object.class : iVar.f3983a;
    }

    @Override // M6.x
    public final R6.o A() {
        return this.f6043g;
    }

    @Override // M6.x
    public final J6.i B() {
        return this.f6042f;
    }

    @Override // M6.x
    public final M6.u[] C(J6.f fVar) {
        return this.e;
    }

    @Override // M6.x
    public final Class<?> D() {
        return this.b;
    }

    public final Object E(R6.o oVar, M6.u[] uVarArr, J6.g gVar, Object obj) throws IOException {
        if (oVar == null) {
            throw new IllegalStateException("No delegate constructor for " + this.f6040a);
        }
        try {
            if (uVarArr == null) {
                return oVar.q(obj);
            }
            int length = uVarArr.length;
            Object[] objArr = new Object[length];
            for (int i10 = 0; i10 < length; i10++) {
                M6.u uVar = uVarArr[i10];
                if (uVar != null) {
                    gVar.p(uVar.m());
                    throw null;
                }
                objArr[i10] = obj;
            }
            return oVar.p(objArr);
        } catch (Throwable th2) {
            throw F(gVar, th2);
        }
    }

    public final J6.k F(J6.g gVar, Throwable th2) {
        Throwable cause;
        if (((th2 instanceof ExceptionInInitializerError) || (th2 instanceof InvocationTargetException)) && (cause = th2.getCause()) != null) {
            th2 = cause;
        }
        return th2 instanceof J6.k ? (J6.k) th2 : gVar.I(this.b, th2);
    }

    @Override // M6.x
    public final boolean a() {
        return this.f6053q != null;
    }

    @Override // M6.x
    public final boolean b() {
        return this.f6051o != null;
    }

    @Override // M6.x
    public final boolean c() {
        return this.f6054r != null;
    }

    @Override // M6.x
    public final boolean d() {
        return this.f6052p != null;
    }

    @Override // M6.x
    public final boolean e() {
        return this.f6049m != null;
    }

    @Override // M6.x
    public final boolean f() {
        return this.f6050n != null;
    }

    @Override // M6.x
    public final boolean g() {
        return this.d != null;
    }

    @Override // M6.x
    public final boolean h() {
        return this.f6048l != null;
    }

    @Override // M6.x
    public final boolean i() {
        return this.f6045i != null;
    }

    @Override // M6.x
    public final boolean j() {
        return this.f6041c != null;
    }

    @Override // M6.x
    public final boolean k() {
        return this.f6042f != null;
    }

    @Override // M6.x
    public final boolean l() {
        return j() || k() || i() || g() || h() || e() || f() || d() || c();
    }

    @Override // M6.x
    public final Object m(J6.g gVar, BigDecimal bigDecimal) throws IOException {
        R6.o oVar = this.f6053q;
        if (oVar != null) {
            try {
                return oVar.q(bigDecimal);
            } catch (Throwable th2) {
                gVar.w(this.f6053q.h(), this.F(gVar, th2));
                throw null;
            }
        }
        if (this.f6052p != null) {
            double dDoubleValue = bigDecimal.doubleValue();
            Double dValueOf = Double.isInfinite(dDoubleValue) ? null : Double.valueOf(dDoubleValue);
            if (dValueOf != null) {
                try {
                    return this.f6052p.q(dValueOf);
                } catch (Throwable th3) {
                    gVar.w(this.f6052p.h(), this.F(gVar, th3));
                    throw null;
                }
            }
        }
        super.m(gVar, bigDecimal);
        throw null;
    }

    @Override // M6.x
    public final Object n(J6.g gVar, BigInteger bigInteger) throws IOException {
        R6.o oVar = this.f6051o;
        if (oVar == null) {
            super.n(gVar, bigInteger);
            throw null;
        }
        try {
            return oVar.q(bigInteger);
        } catch (Throwable th2) {
            gVar.w(this.f6051o.h(), this.F(gVar, th2));
            throw null;
        }
    }

    @Override // M6.x
    public final Object o(J6.g gVar, boolean z4) throws IOException {
        if (this.f6054r == null) {
            super.o(gVar, z4);
            throw null;
        }
        try {
            return this.f6054r.q(Boolean.valueOf(z4));
        } catch (Throwable th2) {
            gVar.w(this.f6054r.h(), this.F(gVar, th2));
            throw null;
        }
    }

    @Override // M6.x
    public final Object p(J6.g gVar, double d) throws IOException {
        if (this.f6052p != null) {
            try {
                return this.f6052p.q(Double.valueOf(d));
            } catch (Throwable th2) {
                gVar.w(this.f6052p.h(), this.F(gVar, th2));
                throw null;
            }
        }
        if (this.f6053q == null) {
            super.p(gVar, d);
            throw null;
        }
        try {
            return this.f6053q.q(BigDecimal.valueOf(d));
        } catch (Throwable th3) {
            gVar.w(this.f6053q.h(), this.F(gVar, th3));
            throw null;
        }
    }

    @Override // M6.x
    public final Object q(J6.g gVar, int i10) throws IOException {
        if (this.f6049m != null) {
            try {
                return this.f6049m.q(Integer.valueOf(i10));
            } catch (Throwable th2) {
                gVar.w(this.f6049m.h(), this.F(gVar, th2));
                throw null;
            }
        }
        if (this.f6050n != null) {
            try {
                return this.f6050n.q(Long.valueOf(i10));
            } catch (Throwable th3) {
                gVar.w(this.f6050n.h(), this.F(gVar, th3));
                throw null;
            }
        }
        if (this.f6051o == null) {
            super.q(gVar, i10);
            throw null;
        }
        try {
            return this.f6051o.q(BigInteger.valueOf(i10));
        } catch (Throwable th4) {
            gVar.w(this.f6051o.h(), this.F(gVar, th4));
            throw null;
        }
    }

    @Override // M6.x
    public final Object r(J6.g gVar, long j10) throws IOException {
        if (this.f6050n != null) {
            try {
                return this.f6050n.q(Long.valueOf(j10));
            } catch (Throwable th2) {
                gVar.w(this.f6050n.h(), this.F(gVar, th2));
                throw null;
            }
        }
        if (this.f6051o == null) {
            super.r(gVar, j10);
            throw null;
        }
        try {
            return this.f6051o.q(BigInteger.valueOf(j10));
        } catch (Throwable th3) {
            gVar.w(this.f6051o.h(), this.F(gVar, th3));
            throw null;
        }
    }

    @Override // M6.x
    public final Object s(J6.g gVar, Object[] objArr) throws IOException {
        R6.o oVar = this.d;
        if (oVar == null) {
            super.s(gVar, objArr);
            throw null;
        }
        try {
            return oVar.p(objArr);
        } catch (Exception e) {
            gVar.w(this.b, this.F(gVar, e));
            throw null;
        }
    }

    @Override // M6.x
    public final Object t(J6.g gVar, String str) throws IOException {
        R6.o oVar = this.f6048l;
        if (oVar == null) {
            super.t(gVar, str);
            throw null;
        }
        try {
            return oVar.q(str);
        } catch (Throwable th2) {
            gVar.w(this.f6048l.h(), this.F(gVar, th2));
            throw null;
        }
    }

    @Override // M6.x
    public final Object u(J6.g gVar, Object obj) throws IOException {
        R6.o oVar = this.f6046j;
        return (oVar != null || this.f6043g == null) ? E(oVar, this.f6047k, gVar, obj) : w(gVar, obj);
    }

    @Override // M6.x
    public final Object v(J6.g gVar) throws IOException {
        R6.o oVar = this.f6041c;
        if (oVar == null) {
            super.v(gVar);
            throw null;
        }
        try {
            return oVar.o();
        } catch (Exception e) {
            gVar.w(this.b, this.F(gVar, e));
            throw null;
        }
    }

    @Override // M6.x
    public final Object w(J6.g gVar, Object obj) throws IOException {
        R6.o oVar;
        R6.o oVar2 = this.f6043g;
        return (oVar2 != null || (oVar = this.f6046j) == null) ? E(oVar2, this.f6044h, gVar, obj) : E(oVar, this.f6047k, gVar, obj);
    }

    @Override // M6.x
    public final R6.o x() {
        return this.f6046j;
    }

    @Override // M6.x
    public final J6.i y() {
        return this.f6045i;
    }

    @Override // M6.x
    public final R6.o z() {
        return this.f6041c;
    }
}
