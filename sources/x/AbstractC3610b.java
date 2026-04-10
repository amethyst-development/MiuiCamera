package x;

import A3.H2;
import com.xiaomi.continuity.channel.g;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.Buffer;
import okio.ByteString;
import okio.Options;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: renamed from: x.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3610b implements Closeable {
    public static final String[] e = new String[128];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29973a;
    public int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f29974c;
    public int[] d;

    /* JADX INFO: renamed from: x.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f29975a;
        public final Options b;

        public a(String[] strArr, Options options) {
            this.f29975a = strArr;
            this.b = options;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x003a A[Catch: IOException -> 0x0059, TryCatch #0 {IOException -> 0x0059, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0042, B:19:0x003a, B:20:0x003d, B:23:0x0047, B:24:0x004a, B:27:0x005b), top: B:31:0x0000 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static a a(String... strArr) {
            String str;
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                Buffer buffer = new Buffer();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    String str2 = strArr[i10];
                    String[] strArr2 = AbstractC3610b.e;
                    buffer.writeByte(34);
                    int length = str2.length();
                    int i11 = 0;
                    for (int i12 = 0; i12 < length; i12++) {
                        char cCharAt = str2.charAt(i12);
                        if (cCharAt < 128) {
                            str = strArr2[cCharAt];
                            if (str != null) {
                                if (i11 < i12) {
                                    buffer.writeUtf8(str2, i11, i12);
                                }
                                buffer.writeUtf8(str);
                                i11 = i12 + 1;
                            }
                        } else {
                            if (cCharAt == 8232) {
                                str = "\\u2028";
                            } else if (cCharAt == 8233) {
                                str = "\\u2029";
                            }
                            if (i11 < i12) {
                            }
                            buffer.writeUtf8(str);
                            i11 = i12 + 1;
                        }
                    }
                    if (i11 < length) {
                        buffer.writeUtf8(str2, i11, length);
                    }
                    buffer.writeByte(34);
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
    /* JADX INFO: renamed from: x.b$b, reason: collision with other inner class name */
    public static final class EnumC0443b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EnumC0443b f29976a;
        public static final EnumC0443b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final EnumC0443b f29977c;
        public static final EnumC0443b d;
        public static final EnumC0443b e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final EnumC0443b f29978f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final EnumC0443b f29979g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final EnumC0443b f29980h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final EnumC0443b f29981i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final EnumC0443b f29982j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final /* synthetic */ EnumC0443b[] f29983k;

        static {
            EnumC0443b enumC0443b = new EnumC0443b("BEGIN_ARRAY", 0);
            f29976a = enumC0443b;
            EnumC0443b enumC0443b2 = new EnumC0443b("END_ARRAY", 1);
            b = enumC0443b2;
            EnumC0443b enumC0443b3 = new EnumC0443b("BEGIN_OBJECT", 2);
            f29977c = enumC0443b3;
            EnumC0443b enumC0443b4 = new EnumC0443b("END_OBJECT", 3);
            d = enumC0443b4;
            EnumC0443b enumC0443b5 = new EnumC0443b("NAME", 4);
            e = enumC0443b5;
            EnumC0443b enumC0443b6 = new EnumC0443b("STRING", 5);
            f29978f = enumC0443b6;
            EnumC0443b enumC0443b7 = new EnumC0443b("NUMBER", 6);
            f29979g = enumC0443b7;
            EnumC0443b enumC0443b8 = new EnumC0443b("BOOLEAN", 7);
            f29980h = enumC0443b8;
            EnumC0443b enumC0443b9 = new EnumC0443b("NULL", 8);
            f29981i = enumC0443b9;
            EnumC0443b enumC0443b10 = new EnumC0443b("END_DOCUMENT", 9);
            f29982j = enumC0443b10;
            f29983k = new EnumC0443b[]{enumC0443b, enumC0443b2, enumC0443b3, enumC0443b4, enumC0443b5, enumC0443b6, enumC0443b7, enumC0443b8, enumC0443b9, enumC0443b10};
        }

        public EnumC0443b() {
            throw null;
        }

        public static EnumC0443b valueOf(String str) {
            return (EnumC0443b) Enum.valueOf(EnumC0443b.class, str);
        }

        public static EnumC0443b[] values() {
            return (EnumC0443b[]) f29983k.clone();
        }
    }

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            e[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = e;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public abstract void a() throws IOException;

    public abstract void b() throws IOException;

    public abstract void c() throws IOException;

    public abstract void d() throws IOException;

    public abstract boolean e() throws IOException;

    public abstract boolean f() throws IOException;

    public abstract double g() throws IOException;

    public final String getPath() {
        int i10 = this.f29973a;
        int[] iArr = this.b;
        String[] strArr = this.f29974c;
        int[] iArr2 = this.d;
        StringBuilder sb2 = new StringBuilder("$");
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = iArr[i11];
            if (i12 == 1 || i12 == 2) {
                sb2.append('[');
                sb2.append(iArr2[i11]);
                sb2.append(']');
            } else if (i12 == 3 || i12 == 4 || i12 == 5) {
                sb2.append(NameUtil.PERIOD);
                String str = strArr[i11];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        return sb2.toString();
    }

    public abstract int h() throws IOException;

    public abstract String i() throws IOException;

    public abstract EnumC0443b j() throws IOException;

    public final void k(int i10) {
        int i11 = this.f29973a;
        int[] iArr = this.b;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new g("Nesting too deep at " + getPath());
            }
            this.b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f29974c;
            this.f29974c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.d;
            this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.b;
        int i12 = this.f29973a;
        this.f29973a = i12 + 1;
        iArr3[i12] = i10;
    }

    public abstract int l(a aVar) throws IOException;

    public abstract void m() throws IOException;

    public abstract void n() throws IOException;

    public final void o(String str) throws C3609a {
        StringBuilder sbI = H2.i(str, " at path ");
        sbI.append(getPath());
        throw new C3609a(sbI.toString());
    }
}
