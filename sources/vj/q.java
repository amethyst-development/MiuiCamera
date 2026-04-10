package vj;

import A.Q;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okio.Buffer;
import vj.a;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q<T> {

    public static final class a<T> extends q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f29704a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final vj.f<T, RequestBody> f29705c;

        public a(Method method, int i10, vj.f<T, RequestBody> fVar) {
            this.f29704a = method;
            this.b = i10;
            this.f29705c = fVar;
        }

        @Override // vj.q
        public final void a(s sVar, @Nullable T t10) {
            int i10 = this.b;
            Method method = this.f29704a;
            if (t10 == null) {
                throw z.j(method, i10, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                sVar.f29738k = this.f29705c.convert(t10);
            } catch (IOException e) {
                throw z.k(method, e, i10, "Unable to convert " + t10 + " to RequestBody", new Object[0]);
            }
        }
    }

    public static final class b<T> extends q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f29706a;
        public final a.d b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f29707c;

        public b(String str, boolean z4) {
            a.d dVar = a.d.f29670a;
            Objects.requireNonNull(str, "name == null");
            this.f29706a = str;
            this.b = dVar;
            this.f29707c = z4;
        }

        @Override // vj.q
        public final void a(s sVar, @Nullable T t10) throws IOException {
            if (t10 == null) {
                return;
            }
            this.b.getClass();
            String string = t10.toString();
            if (string == null) {
                return;
            }
            FormBody.Builder builder = sVar.f29737j;
            String str = this.f29706a;
            if (this.f29707c) {
                builder.addEncoded(str, string);
            } else {
                builder.add(str, string);
            }
        }
    }

    public static final class c<T> extends q<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f29708a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f29709c;

        public c(int i10, Method method, boolean z4) {
            this.f29708a = method;
            this.b = i10;
            this.f29709c = z4;
        }

        @Override // vj.q
        public final void a(s sVar, @Nullable Object obj) throws IOException {
            Map map = (Map) obj;
            int i10 = this.b;
            Method method = this.f29708a;
            if (map == null) {
                throw z.j(method, i10, "Field map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw z.j(method, i10, "Field map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw z.j(method, i10, Q.e("Field map contained null value for key '", str, "'."), new Object[0]);
                }
                String string = value.toString();
                if (string == null) {
                    throw z.j(method, i10, "Field map value '" + value + "' converted to null by " + a.d.class.getName() + " for key '" + str + "'.", new Object[0]);
                }
                FormBody.Builder builder = sVar.f29737j;
                if (this.f29709c) {
                    builder.addEncoded(str, string);
                } else {
                    builder.add(str, string);
                }
            }
        }
    }

    public static final class d<T> extends q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f29710a;
        public final a.d b;

        public d(String str) {
            a.d dVar = a.d.f29670a;
            Objects.requireNonNull(str, "name == null");
            this.f29710a = str;
            this.b = dVar;
        }

        @Override // vj.q
        public final void a(s sVar, @Nullable T t10) throws IOException {
            if (t10 == null) {
                return;
            }
            this.b.getClass();
            String string = t10.toString();
            if (string == null) {
                return;
            }
            sVar.a(this.f29710a, string);
        }
    }

    public static final class e<T> extends q<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f29711a;
        public final int b;

        public e(Method method, int i10) {
            this.f29711a = method;
            this.b = i10;
        }

        @Override // vj.q
        public final void a(s sVar, @Nullable Object obj) throws IOException {
            Map map = (Map) obj;
            int i10 = this.b;
            Method method = this.f29711a;
            if (map == null) {
                throw z.j(method, i10, "Header map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw z.j(method, i10, "Header map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw z.j(method, i10, Q.e("Header map contained null value for key '", str, "'."), new Object[0]);
                }
                sVar.a(str, value.toString());
            }
        }
    }

    public static final class f extends q<Headers> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f29712a;
        public final int b;

        public f(Method method, int i10) {
            this.f29712a = method;
            this.b = i10;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [vj.s, java.lang.Object] */
        @Override // vj.q
        public final void a(s sVar, @Nullable Headers headers) throws IOException {
            Headers headers2 = headers;
            if (headers2 != null) {
                sVar.f29733f.addAll(headers2);
            } else {
                throw z.j(this.f29712a, this.b, "Headers parameter must not be null.", new Object[0]);
            }
        }
    }

    public static final class g<T> extends q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f29713a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Headers f29714c;
        public final vj.f<T, RequestBody> d;

        public g(Method method, int i10, Headers headers, vj.f<T, RequestBody> fVar) {
            this.f29713a = method;
            this.b = i10;
            this.f29714c = headers;
            this.d = fVar;
        }

        @Override // vj.q
        public final void a(s sVar, @Nullable T t10) {
            if (t10 == null) {
                return;
            }
            try {
                sVar.f29736i.addPart(this.f29714c, this.d.convert(t10));
            } catch (IOException e) {
                throw z.j(this.f29713a, this.b, "Unable to convert " + t10 + " to RequestBody", e);
            }
        }
    }

    public static final class h<T> extends q<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f29715a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final vj.f<T, RequestBody> f29716c;
        public final String d;

        public h(Method method, int i10, vj.f<T, RequestBody> fVar, String str) {
            this.f29715a = method;
            this.b = i10;
            this.f29716c = fVar;
            this.d = str;
        }

        @Override // vj.q
        public final void a(s sVar, @Nullable Object obj) throws IOException {
            Map map = (Map) obj;
            int i10 = this.b;
            Method method = this.f29715a;
            if (map == null) {
                throw z.j(method, i10, "Part map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw z.j(method, i10, "Part map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw z.j(method, i10, Q.e("Part map contained null value for key '", str, "'."), new Object[0]);
                }
                sVar.f29736i.addPart(Headers.of(HttpHeaders.CONTENT_DISPOSITION, Q.e("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", this.d), this.f29716c.convert((T) value));
            }
        }
    }

    public static final class i<T> extends q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f29717a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f29718c;
        public final a.d d;
        public final boolean e;

        public i(Method method, int i10, String str, boolean z4) {
            a.d dVar = a.d.f29670a;
            this.f29717a = method;
            this.b = i10;
            Objects.requireNonNull(str, "name == null");
            this.f29718c = str;
            this.d = dVar;
            this.e = z4;
        }

        /* JADX WARN: Removed duplicated region for block: B:51:0x00dd  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00e0  */
        @Override // vj.q
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a(s sVar, @Nullable T t10) throws IOException {
            String utf8;
            String strReplace;
            String str = this.f29718c;
            if (t10 == null) {
                throw z.j(this.f29717a, this.b, Q.e("Path parameter \"", str, "\" value must not be null."), new Object[0]);
            }
            this.d.getClass();
            String string = t10.toString();
            if (sVar.f29732c == null) {
                throw new AssertionError();
            }
            int length = string.length();
            int iCharCount = 0;
            while (iCharCount < length) {
                int iCodePointAt = string.codePointAt(iCharCount);
                boolean z4 = this.e;
                int i10 = 47;
                if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z4 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    Buffer buffer = new Buffer();
                    buffer.writeUtf8(string, 0, iCharCount);
                    Buffer buffer2 = null;
                    while (iCharCount < length) {
                        int iCodePointAt2 = string.codePointAt(iCharCount);
                        if (!z4 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                            if (iCodePointAt2 < 32 || iCodePointAt2 >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt2) != -1 || (!z4 && (iCodePointAt2 == i10 || iCodePointAt2 == 37))) {
                                if (buffer2 == null) {
                                    buffer2 = new Buffer();
                                }
                                buffer2.writeUtf8CodePoint(iCodePointAt2);
                                while (!buffer2.exhausted()) {
                                    byte b = buffer2.readByte();
                                    buffer.writeByte(37);
                                    char[] cArr = s.f29729l;
                                    buffer.writeByte((int) cArr[((b & 255) >> 4) & 15]);
                                    buffer.writeByte((int) cArr[b & 15]);
                                }
                            } else {
                                buffer.writeUtf8CodePoint(iCodePointAt2);
                            }
                        }
                        iCharCount += Character.charCount(iCodePointAt2);
                        i10 = 47;
                    }
                    utf8 = buffer.readUtf8();
                    strReplace = sVar.f29732c.replace("{" + str + "}", utf8);
                    if (!s.f29730m.matcher(strReplace).matches()) {
                        throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(string));
                    }
                    sVar.f29732c = strReplace;
                    return;
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            utf8 = string;
            strReplace = sVar.f29732c.replace("{" + str + "}", utf8);
            if (!s.f29730m.matcher(strReplace).matches()) {
            }
        }
    }

    public static final class j<T> extends q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f29719a;
        public final a.d b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f29720c;

        public j(String str, boolean z4) {
            a.d dVar = a.d.f29670a;
            Objects.requireNonNull(str, "name == null");
            this.f29719a = str;
            this.b = dVar;
            this.f29720c = z4;
        }

        @Override // vj.q
        public final void a(s sVar, @Nullable T t10) throws IOException {
            if (t10 == null) {
                return;
            }
            this.b.getClass();
            String string = t10.toString();
            if (string == null) {
                return;
            }
            sVar.b(this.f29719a, string, this.f29720c);
        }
    }

    public static final class k<T> extends q<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f29721a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f29722c;

        public k(int i10, Method method, boolean z4) {
            this.f29721a = method;
            this.b = i10;
            this.f29722c = z4;
        }

        @Override // vj.q
        public final void a(s sVar, @Nullable Object obj) throws IOException {
            Map map = (Map) obj;
            int i10 = this.b;
            Method method = this.f29721a;
            if (map == null) {
                throw z.j(method, i10, "Query map was null", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw z.j(method, i10, "Query map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw z.j(method, i10, Q.e("Query map contained null value for key '", str, "'."), new Object[0]);
                }
                String string = value.toString();
                if (string == null) {
                    throw z.j(method, i10, "Query map value '" + value + "' converted to null by " + a.d.class.getName() + " for key '" + str + "'.", new Object[0]);
                }
                sVar.b(str, string, this.f29722c);
            }
        }
    }

    public static final class l<T> extends q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f29723a;

        public l(boolean z4) {
            this.f29723a = z4;
        }

        @Override // vj.q
        public final void a(s sVar, @Nullable T t10) throws IOException {
            if (t10 == null) {
                return;
            }
            sVar.b(t10.toString(), null, this.f29723a);
        }
    }

    public static final class m extends q<MultipartBody.Part> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f29724a = new m();

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [vj.s, java.lang.Object] */
        @Override // vj.q
        public final void a(s sVar, @Nullable MultipartBody.Part part) throws IOException {
            MultipartBody.Part part2 = part;
            if (part2 != null) {
                sVar.f29736i.addPart(part2);
            }
        }
    }

    public static final class n extends q<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f29725a;
        public final int b;

        public n(Method method, int i10) {
            this.f29725a = method;
            this.b = i10;
        }

        @Override // vj.q
        public final void a(s sVar, @Nullable Object obj) {
            if (obj != null) {
                sVar.f29732c = obj.toString();
            } else {
                int i10 = this.b;
                throw z.j(this.f29725a, i10, "@Url parameter is null.", new Object[0]);
            }
        }
    }

    public static final class o<T> extends q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f29726a;

        public o(Class<T> cls) {
            this.f29726a = cls;
        }

        @Override // vj.q
        public final void a(s sVar, @Nullable T t10) {
            sVar.e.tag(this.f29726a, t10);
        }
    }

    public abstract void a(s sVar, @Nullable T t10) throws IOException;
}
