package Z6;

import J6.InterfaceC0893c;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import y6.InterfaceC3687k;
import z6.AbstractC3745f;

/* JADX INFO: renamed from: Z6.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class C1150v extends P<Number> implements X6.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1150v f10487c = new C1150v(Number.class);

    /* JADX INFO: renamed from: Z6.v$a */
    public static final class a extends W {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f10488c = new a(BigDecimal.class, 0);

        @Override // Z6.W, J6.n
        public final boolean d(J6.C c6, Object obj) {
            return false;
        }

        @Override // Z6.W, J6.n
        public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            String string;
            if (abstractC3745f.h(AbstractC3745f.a.WRITE_BIGDECIMAL_AS_PLAIN)) {
                BigDecimal bigDecimal = (BigDecimal) obj;
                int iScale = bigDecimal.scale();
                if (iScale < -9999 || iScale > 9999) {
                    String str = String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", Integer.valueOf(bigDecimal.scale()), 9999, 9999);
                    c6.getClass();
                    throw new J6.k(((X6.j) c6).f10070o, str, (Throwable) null);
                }
                string = bigDecimal.toPlainString();
            } else {
                string = obj.toString();
            }
            abstractC3745f.O(string);
        }

        @Override // Z6.W
        public final String o(Object obj) {
            throw new IllegalStateException();
        }
    }

    @Override // X6.i
    public final J6.n<?> a(J6.C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        Class<T> cls = this.f10442a;
        InterfaceC3687k.d dVarK = Q.k(c6, interfaceC0893c, cls);
        return (dVarK == null || dVarK.b.ordinal() != 8) ? this : cls == BigDecimal.class ? a.f10488c : V.f10443c;
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        Number number = (Number) obj;
        if (number instanceof BigDecimal) {
            abstractC3745f.z((BigDecimal) number);
            return;
        }
        if (number instanceof BigInteger) {
            abstractC3745f.A((BigInteger) number);
            return;
        }
        if (number instanceof Long) {
            abstractC3745f.x(number.longValue());
            return;
        }
        if (number instanceof Double) {
            abstractC3745f.u(number.doubleValue());
            return;
        }
        if (number instanceof Float) {
            abstractC3745f.v(number.floatValue());
        } else if ((number instanceof Integer) || (number instanceof Byte) || (number instanceof Short)) {
            abstractC3745f.w(number.intValue());
        } else {
            abstractC3745f.y(number.toString());
        }
    }
}
