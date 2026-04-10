package N7;

import A.B2;
import We.k;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.Lambda;
import lf.l;
import org.apache.poi.ss.formula.ptg.Ref3DPtg;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CharsetDecoder f5686a;
    public static final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f5687c;
    public static final byte[] d;
    public static final byte[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f5688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0077a f5689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f5690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Q7.a f5691i;

    /* JADX INFO: renamed from: N7.a$a, reason: collision with other inner class name */
    public static final class C0077a extends Lambda implements l<Boolean, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0077a f5692a = new C0077a(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final String invoke(Boolean bool) {
            return B2.g(c.a(a.b), bool.booleanValue() ? c.a(a.d) : ((Boolean) X7.a.f10080i.getValue()).booleanValue() ? c.a(a.f5688f) : c.a(a.e), c.a(a.f5687c));
        }
    }

    public static final class b implements G8.b {
        @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
        public final void log(String message) {
            kotlin.jvm.internal.l.f(message, "message");
            Log.e("HttpRequestHandler", message);
        }
    }

    public static final class c {
        /* JADX DEBUG: Finally have unexpected throw blocks count: 0, expect 1 */
        public static final String a(byte[] bArr) {
            Object objA;
            String str;
            CharsetDecoder charsetDecoder = a.f5686a;
            CharsetDecoder charsetDecoder2 = a.f5686a;
            synchronized (charsetDecoder2) {
                try {
                    objA = charsetDecoder2.decode(ByteBuffer.wrap(bArr)).toString();
                } catch (Throwable th2) {
                    objA = We.l.a(th2);
                }
                a.f5686a.reset();
                if (objA instanceof k.a) {
                    objA = null;
                }
                str = (String) objA;
                if (str == null) {
                    str = "";
                }
            }
            return str;
        }
    }

    static {
        CharsetDecoder charsetDecoderNewDecoder = StandardCharsets.UTF_8.newDecoder();
        kotlin.jvm.internal.l.e(charsetDecoderNewDecoder, "UTF_8.newDecoder()");
        f5686a = charsetDecoderNewDecoder;
        b = new byte[]{104, 116, 116, 112, 115, Ref3DPtg.sid, 47, 47};
        f5687c = new byte[]{46, 105, 110, 102, 46, 109, 105, 117, 105, 46, 99, 111, 109};
        d = new byte[]{115, 116, 97, 103, 105, 110, 103, 46, 109, 99, 99};
        e = new byte[]{109, 99, 99};
        f5688f = new byte[]{109, 99, 99, 45, 105, 110, 116, 108};
        f5689g = C0077a.f5692a;
        f5690h = new b();
    }

    public static String a(String str, String str2, String str3) {
        return str + NameUtil.USCORE + str2 + NameUtil.USCORE + str3;
    }
}
