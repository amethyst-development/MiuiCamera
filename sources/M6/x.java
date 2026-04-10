package M6;

import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import z6.AbstractC3748i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class x {
    public R6.o A() {
        return null;
    }

    public J6.i B() {
        return null;
    }

    public u[] C(J6.f fVar) {
        return null;
    }

    public Class<?> D() {
        return Object.class;
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public boolean c() {
        return false;
    }

    public boolean d() {
        return false;
    }

    public boolean e() {
        return false;
    }

    public boolean f() {
        return false;
    }

    public boolean g() {
        return this instanceof O6.q;
    }

    public boolean h() {
        return false;
    }

    public boolean i() {
        return false;
    }

    public boolean j() {
        return z() != null;
    }

    public boolean k() {
        return false;
    }

    public boolean l() {
        return j() || k() || i() || g() || h() || e() || f() || d() || c();
    }

    public Object m(J6.g gVar, BigDecimal bigDecimal) throws IOException {
        gVar.x(D(), this, "no BigDecimal/double/Double-argument constructor/factory method to deserialize from Number value (%s)", bigDecimal);
        throw null;
    }

    public Object n(J6.g gVar, BigInteger bigInteger) throws IOException {
        gVar.x(D(), this, "no BigInteger-argument constructor/factory method to deserialize from Number value (%s)", bigInteger);
        throw null;
    }

    public Object o(J6.g gVar, boolean z4) throws IOException {
        gVar.x(D(), this, "no boolean/Boolean-argument constructor/factory method to deserialize from boolean value (%s)", Boolean.valueOf(z4));
        throw null;
    }

    public Object p(J6.g gVar, double d) throws IOException {
        gVar.x(D(), this, "no double/Double-argument constructor/factory method to deserialize from Number value (%s)", Double.valueOf(d));
        throw null;
    }

    public Object q(J6.g gVar, int i10) throws IOException {
        gVar.x(D(), this, "no int/Int-argument constructor/factory method to deserialize from Number value (%s)", Integer.valueOf(i10));
        throw null;
    }

    public Object r(J6.g gVar, long j10) throws IOException {
        gVar.x(D(), this, "no long/Long-argument constructor/factory method to deserialize from Number value (%s)", Long.valueOf(j10));
        throw null;
    }

    public Object s(J6.g gVar, Object[] objArr) throws IOException {
        gVar.x(D(), this, "no creator with arguments specified", new Object[0]);
        throw null;
    }

    public Object t(J6.g gVar, String str) throws IOException {
        Class<?> clsD = D();
        AbstractC3748i abstractC3748i = gVar.f3951f;
        gVar.x(clsD, this, "no String-argument constructor/factory method to deserialize from String value ('%s')", str);
        throw null;
    }

    public Object u(J6.g gVar, Object obj) throws IOException {
        gVar.x(D(), this, "no array delegate creator specified", new Object[0]);
        throw null;
    }

    public Object v(J6.g gVar) throws IOException {
        gVar.x(D(), this, "no default no-arguments constructor found", new Object[0]);
        throw null;
    }

    public Object w(J6.g gVar, Object obj) throws IOException {
        gVar.x(D(), this, "no delegate creator specified", new Object[0]);
        throw null;
    }

    public R6.o x() {
        return null;
    }

    public J6.i y() {
        return null;
    }

    public R6.o z() {
        return null;
    }

    public static class a extends x implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f5182a;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a(Class<?> cls) {
            this.f5182a = cls;
        }

        @Override // M6.x
        public final Class<?> D() {
            return this.f5182a;
        }

        public a(J6.i iVar) {
            this.f5182a = iVar.f3983a;
        }
    }
}
