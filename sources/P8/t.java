package P8;

import P8.q;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends q {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f7634h = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f7635g;

    public static final class a implements Iterator<Object>, Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q.b f7636a;
        public final Object[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7637c;

        public a(q.b bVar, Object[] objArr, int i10) {
            this.f7636a = bVar;
            this.b = objArr;
            this.f7637c = i10;
        }

        public final Object clone() throws CloneNotSupportedException {
            return new a(this.f7636a, this.b, this.f7637c);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f7637c < this.b.length;
        }

        @Override // java.util.Iterator
        public final Object next() {
            int i10 = this.f7637c;
            this.f7637c = i10 + 1;
            return this.b[i10];
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    @Override // P8.q
    public final void a() throws IOException {
        List list = (List) y(List.class, q.b.f7611a);
        a aVar = new a(q.b.b, list.toArray(new Object[list.size()]), 0);
        Object[] objArr = this.f7635g;
        int i10 = this.f7607a;
        objArr[i10 - 1] = aVar;
        this.b[i10 - 1] = 1;
        this.d[i10 - 1] = 0;
        if (aVar.hasNext()) {
            w(aVar.next());
        }
    }

    @Override // P8.q
    public final void b() throws IOException {
        Map map = (Map) y(Map.class, q.b.f7612c);
        a aVar = new a(q.b.d, map.entrySet().toArray(new Object[map.size()]), 0);
        Object[] objArr = this.f7635g;
        int i10 = this.f7607a;
        objArr[i10 - 1] = aVar;
        this.b[i10 - 1] = 3;
        if (aVar.hasNext()) {
            w(aVar.next());
        }
    }

    @Override // P8.q
    public final void c() throws IOException {
        q.b bVar = q.b.b;
        a aVar = (a) y(a.class, bVar);
        if (aVar.f7636a != bVar || aVar.hasNext()) {
            throw v(aVar, bVar);
        }
        x();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Arrays.fill(this.f7635g, 0, this.f7607a, (Object) null);
        this.f7635g[0] = f7634h;
        this.b[0] = 8;
        this.f7607a = 1;
    }

    @Override // P8.q
    public final void d() throws IOException {
        q.b bVar = q.b.d;
        a aVar = (a) y(a.class, bVar);
        if (aVar.f7636a != bVar || aVar.hasNext()) {
            throw v(aVar, bVar);
        }
        this.f7608c[this.f7607a - 1] = null;
        x();
    }

    @Override // P8.q
    public final boolean e() throws IOException {
        int i10 = this.f7607a;
        if (i10 == 0) {
            return false;
        }
        Object obj = this.f7635g[i10 - 1];
        return !(obj instanceof Iterator) || ((Iterator) obj).hasNext();
    }

    @Override // P8.q
    public final boolean f() throws IOException {
        Boolean bool = (Boolean) y(Boolean.class, q.b.f7615h);
        x();
        return bool.booleanValue();
    }

    @Override // P8.q
    public final double g() throws IOException {
        double dDoubleValue;
        q.b bVar = q.b.f7614g;
        Object objY = y(Object.class, bVar);
        if (objY instanceof Number) {
            dDoubleValue = ((Number) objY).doubleValue();
        } else {
            if (!(objY instanceof String)) {
                throw v(objY, bVar);
            }
            try {
                dDoubleValue = Double.parseDouble((String) objY);
            } catch (NumberFormatException unused) {
                throw v(objY, bVar);
            }
        }
        if (this.e || !(Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue))) {
            x();
            return dDoubleValue;
        }
        throw new o("JSON forbids NaN and infinities: " + dDoubleValue + " at path " + getPath());
    }

    @Override // P8.q
    public final int h() throws IOException {
        int iIntValueExact;
        q.b bVar = q.b.f7614g;
        Object objY = y(Object.class, bVar);
        if (objY instanceof Number) {
            iIntValueExact = ((Number) objY).intValue();
        } else {
            if (!(objY instanceof String)) {
                throw v(objY, bVar);
            }
            try {
                try {
                    iIntValueExact = Integer.parseInt((String) objY);
                } catch (NumberFormatException unused) {
                    throw v(objY, bVar);
                }
            } catch (NumberFormatException unused2) {
                iIntValueExact = new BigDecimal((String) objY).intValueExact();
            }
        }
        x();
        return iIntValueExact;
    }

    @Override // P8.q
    public final long i() throws IOException {
        long jLongValueExact;
        q.b bVar = q.b.f7614g;
        Object objY = y(Object.class, bVar);
        if (objY instanceof Number) {
            jLongValueExact = ((Number) objY).longValue();
        } else {
            if (!(objY instanceof String)) {
                throw v(objY, bVar);
            }
            try {
                try {
                    jLongValueExact = Long.parseLong((String) objY);
                } catch (NumberFormatException unused) {
                    throw v(objY, bVar);
                }
            } catch (NumberFormatException unused2) {
                jLongValueExact = new BigDecimal((String) objY).longValueExact();
            }
        }
        x();
        return jLongValueExact;
    }

    @Override // P8.q
    public final String j() throws IOException {
        q.b bVar = q.b.e;
        Map.Entry entry = (Map.Entry) y(Map.Entry.class, bVar);
        Object key = entry.getKey();
        if (!(key instanceof String)) {
            throw v(key, bVar);
        }
        String str = (String) key;
        this.f7635g[this.f7607a - 1] = entry.getValue();
        this.f7608c[this.f7607a - 2] = str;
        return str;
    }

    @Override // P8.q
    @Nullable
    public final void k() throws IOException {
        y(Void.class, q.b.f7616i);
        x();
    }

    @Override // P8.q
    public final String l() throws IOException {
        int i10 = this.f7607a;
        Object obj = i10 != 0 ? this.f7635g[i10 - 1] : null;
        if (obj instanceof String) {
            x();
            return (String) obj;
        }
        if (obj instanceof Number) {
            x();
            return obj.toString();
        }
        if (obj == f7634h) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw v(obj, q.b.f7613f);
    }

    @Override // P8.q
    public final q.b m() throws IOException {
        int i10 = this.f7607a;
        if (i10 == 0) {
            return q.b.f7617j;
        }
        Object obj = this.f7635g[i10 - 1];
        if (obj instanceof a) {
            return ((a) obj).f7636a;
        }
        if (obj instanceof List) {
            return q.b.f7611a;
        }
        if (obj instanceof Map) {
            return q.b.f7612c;
        }
        if (obj instanceof Map.Entry) {
            return q.b.e;
        }
        if (obj instanceof String) {
            return q.b.f7613f;
        }
        if (obj instanceof Boolean) {
            return q.b.f7615h;
        }
        if (obj instanceof Number) {
            return q.b.f7614g;
        }
        if (obj == null) {
            return q.b.f7616i;
        }
        if (obj == f7634h) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw v(obj, "a JSON value");
    }

    @Override // P8.q
    public final void n() throws IOException {
        if (e()) {
            w(j());
        }
    }

    @Override // P8.q
    public final int q(q.a aVar) throws IOException {
        q.b bVar = q.b.e;
        Map.Entry entry = (Map.Entry) y(Map.Entry.class, bVar);
        Object key = entry.getKey();
        if (!(key instanceof String)) {
            throw v(key, bVar);
        }
        String str = (String) key;
        int length = aVar.f7610a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (aVar.f7610a[i10].equals(str)) {
                this.f7635g[this.f7607a - 1] = entry.getValue();
                this.f7608c[this.f7607a - 2] = str;
                return i10;
            }
        }
        return -1;
    }

    @Override // P8.q
    public final int r(q.a aVar) throws IOException {
        int i10 = this.f7607a;
        Object obj = i10 != 0 ? this.f7635g[i10 - 1] : null;
        if (!(obj instanceof String)) {
            if (obj != f7634h) {
                return -1;
            }
            throw new IllegalStateException("JsonReader is closed");
        }
        String str = (String) obj;
        int length = aVar.f7610a.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (aVar.f7610a[i11].equals(str)) {
                x();
                return i11;
            }
        }
        return -1;
    }

    @Override // P8.q
    public final void s() throws IOException {
        if (!this.f7609f) {
            this.f7635g[this.f7607a - 1] = ((Map.Entry) y(Map.Entry.class, q.b.e)).getValue();
            this.f7608c[this.f7607a - 2] = "null";
        } else {
            q.b bVarM = m();
            j();
            throw new n("Cannot skip unexpected " + bVarM + " at " + getPath());
        }
    }

    @Override // P8.q
    public final void t() throws IOException {
        if (this.f7609f) {
            throw new n("Cannot skip unexpected " + m() + " at " + getPath());
        }
        int i10 = this.f7607a;
        if (i10 > 1) {
            this.f7608c[i10 - 2] = "null";
        }
        Object obj = i10 != 0 ? this.f7635g[i10 - 1] : null;
        if (obj instanceof a) {
            throw new n("Expected a value but was " + m() + " at path " + getPath());
        }
        if (obj instanceof Map.Entry) {
            Object[] objArr = this.f7635g;
            int i11 = i10 - 1;
            objArr[i11] = ((Map.Entry) objArr[i11]).getValue();
        } else {
            if (i10 > 0) {
                x();
                return;
            }
            throw new n("Expected a value but was " + m() + " at path " + getPath());
        }
    }

    public final void w(Object obj) {
        int i10 = this.f7607a;
        if (i10 == this.f7635g.length) {
            if (i10 == 256) {
                throw new n("Nesting too deep at " + getPath());
            }
            int[] iArr = this.b;
            this.b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f7608c;
            this.f7608c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.d;
            this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
            Object[] objArr = this.f7635g;
            this.f7635g = Arrays.copyOf(objArr, objArr.length * 2);
        }
        Object[] objArr2 = this.f7635g;
        int i11 = this.f7607a;
        this.f7607a = i11 + 1;
        objArr2[i11] = obj;
    }

    public final void x() {
        int i10 = this.f7607a;
        int i11 = i10 - 1;
        this.f7607a = i11;
        Object[] objArr = this.f7635g;
        objArr[i11] = null;
        this.b[i11] = 0;
        if (i11 > 0) {
            int[] iArr = this.d;
            int i12 = i10 - 2;
            iArr[i12] = iArr[i12] + 1;
            Object obj = objArr[i10 - 2];
            if (obj instanceof Iterator) {
                Iterator it = (Iterator) obj;
                if (it.hasNext()) {
                    w(it.next());
                }
            }
        }
    }

    @Nullable
    public final <T> T y(Class<T> cls, q.b bVar) throws IOException {
        int i10 = this.f7607a;
        Object obj = i10 != 0 ? this.f7635g[i10 - 1] : null;
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        if (obj == null && bVar == q.b.f7616i) {
            return null;
        }
        if (obj == f7634h) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw v(obj, bVar);
    }
}
