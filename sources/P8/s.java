package P8;

import java.io.IOException;
import javax.annotation.Nullable;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends v {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f7630m = new String[128];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final BufferedSink f7631j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f7632k = ":";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f7633l;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f7630m[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f7630m;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public s(BufferedSink bufferedSink) {
        if (bufferedSink == null) {
            throw new NullPointerException("sink == null");
        }
        this.f7631j = bufferedSink;
        i(6);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void t(BufferedSink bufferedSink, String str) throws IOException {
        String str2;
        String[] strArr = f7630m;
        bufferedSink.writeByte(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        bufferedSink.writeUtf8(str, i10, i11);
                    }
                    bufferedSink.writeUtf8(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                }
                bufferedSink.writeUtf8(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            bufferedSink.writeUtf8(str, i10, length);
        }
        bufferedSink.writeByte(34);
    }

    @Override // P8.v
    public final v a() throws IOException {
        if (this.f7644h) {
            throw new IllegalStateException("Array cannot be used as a map key in JSON at path " + getPath());
        }
        u();
        s(1, 2, '[');
        return this;
    }

    @Override // P8.v
    public final v b() throws IOException {
        if (this.f7644h) {
            throw new IllegalStateException("Object cannot be used as a map key in JSON at path " + getPath());
        }
        u();
        s(3, 5, '{');
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f7631j.close();
        int i10 = this.f7640a;
        if (i10 > 1 || (i10 == 1 && this.b[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f7640a = 0;
    }

    @Override // P8.v
    public final v d() throws IOException {
        q(1, 2, ']');
        return this;
    }

    @Override // P8.v
    public final v e() throws IOException {
        this.f7644h = false;
        q(3, 5, '}');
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
        int iH = h();
        if ((iH != 3 && iH != 5) || this.f7633l != null || this.f7644h) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.f7633l = str;
        this.f7641c[this.f7640a - 1] = str;
        return this;
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        if (this.f7640a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f7631j.flush();
    }

    @Override // P8.v
    public final v g() throws IOException {
        if (this.f7644h) {
            throw new IllegalStateException("null cannot be used as a map key in JSON at path " + getPath());
        }
        if (this.f7633l != null) {
            if (!this.f7643g) {
                this.f7633l = null;
                return this;
            }
            u();
        }
        p();
        this.f7631j.writeUtf8("null");
        int[] iArr = this.d;
        int i10 = this.f7640a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // P8.v
    public final void j(String str) {
        super.j(str);
        this.f7632k = !str.isEmpty() ? ": " : ":";
    }

    @Override // P8.v
    public final v k(double d) throws IOException {
        if (!this.f7642f && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
        }
        if (this.f7644h) {
            this.f7644h = false;
            f(Double.toString(d));
            return this;
        }
        u();
        p();
        this.f7631j.writeUtf8(Double.toString(d));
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
        u();
        p();
        this.f7631j.writeUtf8(Long.toString(j10));
        int[] iArr = this.d;
        int i10 = this.f7640a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // P8.v
    public final v m(@Nullable Float f10) throws IOException {
        if (f10 == null) {
            g();
            return this;
        }
        String string = f10.toString();
        if (!this.f7642f && (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + f10);
        }
        if (this.f7644h) {
            this.f7644h = false;
            f(string);
            return this;
        }
        u();
        p();
        this.f7631j.writeUtf8(string);
        int[] iArr = this.d;
        int i10 = this.f7640a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // P8.v
    public final v n(String str) throws IOException {
        if (str == null) {
            g();
            return this;
        }
        if (this.f7644h) {
            this.f7644h = false;
            f(str);
            return this;
        }
        u();
        p();
        t(this.f7631j, str);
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
        u();
        p();
        this.f7631j.writeUtf8(z4 ? com.xiaomi.onetrack.util.a.f20365i : "false");
        int[] iArr = this.d;
        int i10 = this.f7640a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    public final void p() throws IOException {
        int iH = h();
        int i10 = 2;
        if (iH != 1) {
            BufferedSink bufferedSink = this.f7631j;
            if (iH == 2) {
                bufferedSink.writeByte(44);
                r();
            } else if (iH == 4) {
                bufferedSink.writeUtf8(this.f7632k);
                i10 = 5;
            } else {
                if (iH == 9) {
                    throw new IllegalStateException("Sink from valueSink() was not closed");
                }
                if (iH != 6) {
                    if (iH != 7) {
                        throw new IllegalStateException("Nesting problem.");
                    }
                    if (!this.f7642f) {
                        throw new IllegalStateException("JSON must have only one top-level value.");
                    }
                }
                i10 = 7;
            }
        } else {
            r();
        }
        this.b[this.f7640a - 1] = i10;
    }

    public final void q(int i10, int i11, char c6) throws IOException {
        int iH = h();
        if (iH != i11 && iH != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f7633l != null) {
            throw new IllegalStateException("Dangling name: " + this.f7633l);
        }
        int i12 = this.f7640a;
        int i13 = ~this.f7645i;
        if (i12 == i13) {
            this.f7645i = i13;
            return;
        }
        int i14 = i12 - 1;
        this.f7640a = i14;
        this.f7641c[i14] = null;
        int[] iArr = this.d;
        int i15 = i12 - 2;
        iArr[i15] = iArr[i15] + 1;
        if (iH == i11) {
            r();
        }
        this.f7631j.writeByte(c6);
    }

    public final void r() throws IOException {
        if (this.e == null) {
            return;
        }
        BufferedSink bufferedSink = this.f7631j;
        bufferedSink.writeByte(10);
        int i10 = this.f7640a;
        for (int i11 = 1; i11 < i10; i11++) {
            bufferedSink.writeUtf8(this.e);
        }
    }

    public final void s(int i10, int i11, char c6) throws IOException {
        int i12;
        int i13 = this.f7640a;
        int i14 = this.f7645i;
        if (i13 == i14 && ((i12 = this.b[i13 - 1]) == i10 || i12 == i11)) {
            this.f7645i = ~i14;
            return;
        }
        p();
        c();
        i(i10);
        this.d[this.f7640a - 1] = 0;
        this.f7631j.writeByte(c6);
    }

    public final void u() throws IOException {
        if (this.f7633l != null) {
            int iH = h();
            BufferedSink bufferedSink = this.f7631j;
            if (iH == 5) {
                bufferedSink.writeByte(44);
            } else if (iH != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            r();
            this.b[this.f7640a - 1] = 4;
            t(bufferedSink, this.f7633l);
            this.f7633l = null;
        }
    }
}
