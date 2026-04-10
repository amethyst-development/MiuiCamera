package P8;

import A.N;
import A3.H2;
import Eg.E0;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;
import okio.Buffer;
import okio.ByteString;
import okio.Options;

/* JADX INFO: loaded from: classes4.dex */
public abstract class q implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7607a;
    public int[] b = new int[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f7608c = new String[32];
    public int[] d = new int[32];
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7609f;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f7610a;
        public final Options b;

        public a(String[] strArr, Options options) {
            this.f7610a = strArr;
            this.b = options;
        }

        @CheckReturnValue
        public static a a(String... strArr) {
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                Buffer buffer = new Buffer();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    s.t(buffer, strArr[i10]);
                    buffer.readByte();
                    byteStringArr[i10] = buffer.readByteString();
                }
                return new a((String[]) strArr.clone(), Options.of(byteStringArr));
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f7611a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f7612c;
        public static final b d;
        public static final b e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f7613f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f7614g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final b f7615h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final b f7616i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final b f7617j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final /* synthetic */ b[] f7618k;

        static {
            b bVar = new b("BEGIN_ARRAY", 0);
            f7611a = bVar;
            b bVar2 = new b("END_ARRAY", 1);
            b = bVar2;
            b bVar3 = new b("BEGIN_OBJECT", 2);
            f7612c = bVar3;
            b bVar4 = new b("END_OBJECT", 3);
            d = bVar4;
            b bVar5 = new b("NAME", 4);
            e = bVar5;
            b bVar6 = new b("STRING", 5);
            f7613f = bVar6;
            b bVar7 = new b("NUMBER", 6);
            f7614g = bVar7;
            b bVar8 = new b("BOOLEAN", 7);
            f7615h = bVar8;
            b bVar9 = new b("NULL", 8);
            f7616i = bVar9;
            b bVar10 = new b("END_DOCUMENT", 9);
            f7617j = bVar10;
            f7618k = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f7618k.clone();
        }
    }

    public abstract void a() throws IOException;

    public abstract void b() throws IOException;

    public abstract void c() throws IOException;

    public abstract void d() throws IOException;

    @CheckReturnValue
    public abstract boolean e() throws IOException;

    public abstract boolean f() throws IOException;

    public abstract double g() throws IOException;

    @CheckReturnValue
    public final String getPath() {
        return E0.l(this.f7607a, this.b, this.f7608c, this.d);
    }

    public abstract int h() throws IOException;

    public abstract long i() throws IOException;

    @CheckReturnValue
    public abstract String j() throws IOException;

    @Nullable
    public abstract void k() throws IOException;

    public abstract String l() throws IOException;

    @CheckReturnValue
    public abstract b m() throws IOException;

    public abstract void n() throws IOException;

    public final void o(int i10) {
        int i11 = this.f7607a;
        int[] iArr = this.b;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new n("Nesting too deep at " + getPath());
            }
            this.b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f7608c;
            this.f7608c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.d;
            this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.b;
        int i12 = this.f7607a;
        this.f7607a = i12 + 1;
        iArr3[i12] = i10;
    }

    @Nullable
    public final Object p() throws IOException {
        int iOrdinal = m().ordinal();
        if (iOrdinal == 0) {
            ArrayList arrayList = new ArrayList();
            a();
            while (e()) {
                arrayList.add(p());
            }
            c();
            return arrayList;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 5) {
                return l();
            }
            if (iOrdinal == 6) {
                return Double.valueOf(g());
            }
            if (iOrdinal == 7) {
                return Boolean.valueOf(f());
            }
            if (iOrdinal == 8) {
                k();
                return null;
            }
            throw new IllegalStateException("Expected a value but was " + m() + " at path " + getPath());
        }
        w wVar = new w();
        b();
        while (e()) {
            String strJ = j();
            Object objP = p();
            Object objPut = wVar.put(strJ, objP);
            if (objPut != null) {
                StringBuilder sbI = N.i("Map key '", strJ, "' has multiple values at path ");
                sbI.append(getPath());
                sbI.append(": ");
                sbI.append(objPut);
                sbI.append(" and ");
                sbI.append(objP);
                throw new n(sbI.toString());
            }
        }
        d();
        return wVar;
    }

    @CheckReturnValue
    public abstract int q(a aVar) throws IOException;

    @CheckReturnValue
    public abstract int r(a aVar) throws IOException;

    public abstract void s() throws IOException;

    public abstract void t() throws IOException;

    public final void u(String str) throws o {
        StringBuilder sbI = H2.i(str, " at path ");
        sbI.append(getPath());
        throw new o(sbI.toString());
    }

    public final n v(@Nullable Object obj, Object obj2) {
        if (obj == null) {
            return new n("Expected " + obj2 + " but was null at path " + getPath());
        }
        return new n("Expected " + obj2 + " but was " + obj + ", a " + obj.getClass().getName() + ", at path " + getPath());
    }
}
