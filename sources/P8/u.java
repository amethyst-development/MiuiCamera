package P8;

import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends v {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object[] f7638j = new Object[32];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public String f7639k;

    public u() {
        i(6);
    }

    @Override // P8.v
    public final v a() throws IOException {
        if (this.f7644h) {
            throw new IllegalStateException("Array cannot be used as a map key in JSON at path " + getPath());
        }
        int i10 = this.f7640a;
        int i11 = this.f7645i;
        if (i10 == i11 && this.b[i10 - 1] == 1) {
            this.f7645i = ~i11;
            return this;
        }
        c();
        ArrayList arrayList = new ArrayList();
        p(arrayList);
        Object[] objArr = this.f7638j;
        int i12 = this.f7640a;
        objArr[i12] = arrayList;
        this.d[i12] = 0;
        i(1);
        return this;
    }

    @Override // P8.v
    public final v b() throws IOException {
        if (this.f7644h) {
            throw new IllegalStateException("Object cannot be used as a map key in JSON at path " + getPath());
        }
        int i10 = this.f7640a;
        int i11 = this.f7645i;
        if (i10 == i11 && this.b[i10 - 1] == 3) {
            this.f7645i = ~i11;
            return this;
        }
        c();
        w wVar = new w();
        p(wVar);
        this.f7638j[this.f7640a] = wVar;
        i(3);
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i10 = this.f7640a;
        if (i10 > 1 || (i10 == 1 && this.b[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f7640a = 0;
    }

    @Override // P8.v
    public final v d() throws IOException {
        if (h() != 1) {
            throw new IllegalStateException("Nesting problem.");
        }
        int i10 = this.f7640a;
        int i11 = this.f7645i;
        if (i10 == (~i11)) {
            this.f7645i = ~i11;
            return this;
        }
        int i12 = i10 - 1;
        this.f7640a = i12;
        this.f7638j[i12] = null;
        int[] iArr = this.d;
        int i13 = i10 - 2;
        iArr[i13] = iArr[i13] + 1;
        return this;
    }

    @Override // P8.v
    public final v e() throws IOException {
        if (h() != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f7639k != null) {
            throw new IllegalStateException("Dangling name: " + this.f7639k);
        }
        int i10 = this.f7640a;
        int i11 = this.f7645i;
        if (i10 == (~i11)) {
            this.f7645i = ~i11;
            return this;
        }
        this.f7644h = false;
        int i12 = i10 - 1;
        this.f7640a = i12;
        this.f7638j[i12] = null;
        this.f7641c[i12] = null;
        int[] iArr = this.d;
        int i13 = i10 - 2;
        iArr[i13] = iArr[i13] + 1;
        return this;
    }

    @Override // P8.v
    public final v f(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f7640a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        if (h() != 3 || this.f7639k != null || this.f7644h) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.f7639k = str;
        this.f7641c[this.f7640a - 1] = str;
        return this;
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        if (this.f7640a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
    }

    @Override // P8.v
    public final v g() throws IOException {
        if (this.f7644h) {
            throw new IllegalStateException("null cannot be used as a map key in JSON at path " + getPath());
        }
        p(null);
        int[] iArr = this.d;
        int i10 = this.f7640a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // P8.v
    public final v k(double d) throws IOException {
        if (!this.f7642f && (Double.isNaN(d) || d == Double.NEGATIVE_INFINITY || d == Double.POSITIVE_INFINITY)) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
        }
        if (this.f7644h) {
            this.f7644h = false;
            f(Double.toString(d));
            return this;
        }
        p(Double.valueOf(d));
        int[] iArr = this.d;
        int i10 = this.f7640a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // P8.v
    public final v l(long j10) throws IOException {
        if (this.f7644h) {
            this.f7644h = false;
            f(Long.toString(j10));
            return this;
        }
        p(Long.valueOf(j10));
        int[] iArr = this.d;
        int i10 = this.f7640a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // P8.v
    public final v m(@Nullable Float f10) throws IOException {
        if (f10 != null) {
            k(f10.doubleValue());
            return this;
        }
        if (f10 == null) {
            g();
            return this;
        }
        BigDecimal bigDecimal = new BigDecimal(f10.toString());
        if (this.f7644h) {
            this.f7644h = false;
            f(bigDecimal.toString());
            return this;
        }
        p(bigDecimal);
        int[] iArr = this.d;
        int i10 = this.f7640a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // P8.v
    public final v n(@Nullable String str) throws IOException {
        if (this.f7644h) {
            this.f7644h = false;
            f(str);
            return this;
        }
        p(str);
        int[] iArr = this.d;
        int i10 = this.f7640a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // P8.v
    public final v o(boolean z4) throws IOException {
        if (this.f7644h) {
            throw new IllegalStateException("Boolean cannot be used as a map key in JSON at path " + getPath());
        }
        p(Boolean.valueOf(z4));
        int[] iArr = this.d;
        int i10 = this.f7640a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    public final void p(@Nullable Serializable serializable) {
        String str;
        Object objPut;
        int iH = h();
        int i10 = this.f7640a;
        if (i10 == 1) {
            if (iH != 6) {
                throw new IllegalStateException("JSON must have only one top-level value.");
            }
            int i11 = i10 - 1;
            this.b[i11] = 7;
            this.f7638j[i11] = serializable;
            return;
        }
        if (iH != 3 || (str = this.f7639k) == null) {
            if (iH == 1) {
                ((List) this.f7638j[i10 - 1]).add(serializable);
                return;
            } else {
                if (iH != 9) {
                    throw new IllegalStateException("Nesting problem.");
                }
                throw new IllegalStateException("Sink from valueSink() was not closed");
            }
        }
        if ((serializable == null && !this.f7643g) || (objPut = ((Map) this.f7638j[i10 - 1]).put(str, serializable)) == null) {
            this.f7639k = null;
            return;
        }
        throw new IllegalArgumentException("Map key '" + this.f7639k + "' has multiple values at path " + getPath() + ": " + objPut + " and " + serializable);
    }
}
