package P8;

import Eg.E0;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.util.Arrays;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class v implements Closeable, Flushable {
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7644h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7640a = 0;
    public int[] b = new int[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f7641c = new String[32];
    public int[] d = new int[32];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7645i = -1;

    public abstract v a() throws IOException;

    public abstract v b() throws IOException;

    public final void c() {
        int i10 = this.f7640a;
        int[] iArr = this.b;
        if (i10 != iArr.length) {
            return;
        }
        if (i10 == 256) {
            throw new n("Nesting too deep at " + getPath() + ": circular reference?");
        }
        this.b = Arrays.copyOf(iArr, iArr.length * 2);
        String[] strArr = this.f7641c;
        this.f7641c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        int[] iArr2 = this.d;
        this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
        if (this instanceof u) {
            u uVar = (u) this;
            Object[] objArr = uVar.f7638j;
            uVar.f7638j = Arrays.copyOf(objArr, objArr.length * 2);
        }
    }

    public abstract v d() throws IOException;

    public abstract v e() throws IOException;

    public abstract v f(String str) throws IOException;

    public abstract v g() throws IOException;

    @CheckReturnValue
    public final String getPath() {
        return E0.l(this.f7640a, this.b, this.f7641c, this.d);
    }

    public final int h() {
        int i10 = this.f7640a;
        if (i10 != 0) {
            return this.b[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void i(int i10) {
        int[] iArr = this.b;
        int i11 = this.f7640a;
        this.f7640a = i11 + 1;
        iArr[i11] = i10;
    }

    public void j(String str) {
        if (str.isEmpty()) {
            str = null;
        }
        this.e = str;
    }

    public abstract v k(double d) throws IOException;

    public abstract v l(long j10) throws IOException;

    public abstract v m(@Nullable Float f10) throws IOException;

    public abstract v n(@Nullable String str) throws IOException;

    public abstract v o(boolean z4) throws IOException;
}
