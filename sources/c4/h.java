package c4;

import A.C0644w3;
import A.Q;
import A3.H2;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import okio.Buffer;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements Interceptor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f11666c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0644w3 f11667a;
    public volatile a b = a.f11668a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11668a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f11669c;
        public static final a d;
        public static final /* synthetic */ a[] e;

        static {
            a aVar = new a("NONE", 0);
            f11668a = aVar;
            a aVar2 = new a("BASIC", 1);
            b = aVar2;
            a aVar3 = new a("HEADERS", 2);
            f11669c = aVar3;
            a aVar4 = new a("BODY", 3);
            d = aVar4;
            e = new a[]{aVar, aVar2, aVar3, aVar4};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) e.clone();
        }
    }

    public h(C0644w3 c0644w3) {
        this.f11667a = c0644w3;
    }

    public static boolean a(Buffer buffer) {
        try {
            Buffer buffer2 = new Buffer();
            buffer.copyTo(buffer2, 0L, buffer.size() < 64 ? buffer.size() : 64L);
            for (int i10 = 0; i10 < 16; i10++) {
                if (buffer2.exhausted()) {
                    return true;
                }
                int utf8CodePoint = buffer2.readUtf8CodePoint();
                if (Character.isISOControl(utf8CodePoint) && !Character.isWhitespace(utf8CodePoint)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static String b(HttpUrl httpUrl) {
        if (httpUrl == null) {
            return "";
        }
        List<String> listEncodedPathSegments = httpUrl.encodedPathSegments();
        return (listEncodedPathSegments == null || listEncodedPathSegments.isEmpty()) ? httpUrl.getUrl() : (String) H2.g(1, listEncodedPathSegments);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0126  */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Response intercept(Interceptor.Chain chain) throws Exception {
        boolean z4;
        String str;
        String str2;
        String str3;
        String string;
        String str4;
        String str5;
        int size;
        int i10;
        String str6;
        String str7;
        a aVar = this.b;
        Request request = chain.request();
        if (aVar == a.f11668a) {
            return chain.proceed(request);
        }
        boolean z7 = aVar == a.d;
        boolean z10 = z7 || aVar == a.f11669c;
        RequestBody requestBodyBody = request.body();
        boolean z11 = requestBodyBody != null;
        Connection connection = chain.connection();
        String string2 = "--> " + request.method() + ' ' + b(request.url()) + ' ' + (connection != null ? connection.protocol() : Protocol.HTTP_1_1);
        if (!z10 && z11) {
            StringBuilder sbI = H2.i(string2, " (");
            sbI.append(requestBodyBody.contentLength());
            sbI.append("-byte body)");
            string2 = sbI.toString();
        }
        this.f11667a.e(string2);
        String str8 = "identity";
        if (z10) {
            if (z11) {
                if (requestBodyBody.get$contentType() != null) {
                    z4 = z10;
                    this.f11667a.e("Content-Type: " + requestBodyBody.get$contentType());
                } else {
                    z4 = z10;
                }
                if (requestBodyBody.contentLength() != -1) {
                    C0644w3 c0644w3 = this.f11667a;
                    StringBuilder sb2 = new StringBuilder("Content-Length: ");
                    str4 = "identity";
                    str5 = "-byte body)";
                    sb2.append(requestBodyBody.contentLength());
                    c0644w3.e(sb2.toString());
                }
                Headers headers = request.headers();
                size = headers.size();
                i10 = 0;
                while (i10 < size) {
                    String strName = headers.name(i10);
                    int i11 = size;
                    if ("Content-Type".equalsIgnoreCase(strName) || "Content-Length".equalsIgnoreCase(strName)) {
                        str7 = str5;
                    } else {
                        C0644w3 c0644w32 = this.f11667a;
                        StringBuilder sbI2 = H2.i(strName, ": ");
                        str7 = str5;
                        sbI2.append(headers.value(i10));
                        c0644w32.e(sbI2.toString());
                    }
                    i10++;
                    size = i11;
                    str5 = str7;
                }
                str6 = str5;
                if (z7 || !z11) {
                    str = "";
                    str8 = str4;
                    str2 = str6;
                    this.f11667a.e("--> END " + request.method());
                } else {
                    String str9 = request.headers().get("Content-Encoding");
                    str8 = str4;
                    if (str9 == null || str9.equalsIgnoreCase(str8)) {
                        Buffer buffer = new Buffer();
                        requestBodyBody.writeTo(buffer);
                        Charset charset = f11666c;
                        MediaType mediaType = requestBodyBody.get$contentType();
                        if (mediaType != null) {
                            charset = mediaType.charset(charset);
                        }
                        this.f11667a.e("");
                        if (a(buffer)) {
                            this.f11667a.e(buffer.readString(charset));
                            C0644w3 c0644w33 = this.f11667a;
                            StringBuilder sb3 = new StringBuilder("--> END ");
                            sb3.append(request.method());
                            sb3.append(" (");
                            str = "";
                            sb3.append(requestBodyBody.contentLength());
                            sb3.append(str6);
                            c0644w33.e(sb3.toString());
                            str2 = str6;
                        } else {
                            str = "";
                            C0644w3 c0644w34 = this.f11667a;
                            StringBuilder sb4 = new StringBuilder("--> END ");
                            sb4.append(request.method());
                            sb4.append(" (binary ");
                            str2 = str6;
                            sb4.append(requestBodyBody.contentLength());
                            sb4.append("-byte body omitted)");
                            c0644w34.e(sb4.toString());
                        }
                    } else {
                        this.f11667a.e("--> END " + request.method() + " (encoded body omitted)");
                        str = "";
                        str2 = str6;
                    }
                }
            } else {
                z4 = z10;
            }
            str4 = "identity";
            str5 = "-byte body)";
            Headers headers2 = request.headers();
            size = headers2.size();
            i10 = 0;
            while (i10 < size) {
            }
            str6 = str5;
            if (z7) {
                str = "";
                str8 = str4;
                str2 = str6;
                this.f11667a.e("--> END " + request.method());
            }
        } else {
            z4 = z10;
            str = "";
            str2 = "-byte body)";
        }
        long jNanoTime = System.nanoTime();
        try {
            Response responseProceed = chain.proceed(request);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            ResponseBody responseBodyBody = responseProceed.body();
            long contentLength = responseBodyBody.getContentLength();
            if (contentLength != -1) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(contentLength);
                str3 = str2;
                sb5.append("-byte");
                string = sb5.toString();
            } else {
                str3 = str2;
                string = "unknown-length";
            }
            C0644w3 c0644w35 = this.f11667a;
            StringBuilder sb6 = new StringBuilder("<-- ");
            sb6.append(responseProceed.code());
            sb6.append(' ');
            sb6.append(responseProceed.message());
            sb6.append(' ');
            sb6.append(b(responseProceed.request().url()));
            sb6.append(" (");
            sb6.append(millis);
            sb6.append("ms");
            sb6.append(!z4 ? Q.e(", ", string, " body") : str);
            sb6.append(')');
            c0644w35.e(sb6.toString());
            if (z4) {
                Headers headers3 = responseProceed.headers();
                int size2 = headers3.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    this.f11667a.e(headers3.name(i12) + ": " + headers3.value(i12));
                }
                if (z7 && HttpHeaders.hasBody(responseProceed)) {
                    String str10 = responseProceed.headers().get("Content-Encoding");
                    if (str10 == null || str10.equalsIgnoreCase(str8)) {
                        BufferedSource bodySource = responseBodyBody.getBodySource();
                        bodySource.request(Long.MAX_VALUE);
                        Buffer bufferField = bodySource.getBufferField();
                        Charset charset2 = f11666c;
                        MediaType mediaType2 = responseBodyBody.get$contentType();
                        if (mediaType2 != null) {
                            try {
                                charset2 = mediaType2.charset(charset2);
                            } catch (UnsupportedCharsetException unused) {
                                this.f11667a.e(str);
                                this.f11667a.e("Couldn't decode the response body; charset is likely malformed.");
                                this.f11667a.e("<-- END HTTP");
                                return responseProceed;
                            }
                        }
                        if (!a(bufferField)) {
                            this.f11667a.e(str);
                            this.f11667a.e("<-- END HTTP (binary " + bufferField.size() + "-byte body omitted)");
                            return responseProceed;
                        }
                        if (contentLength != 0) {
                            this.f11667a.e(str);
                            this.f11667a.e(bufferField.clone().readString(charset2));
                        }
                        this.f11667a.e("<-- END HTTP (" + bufferField.size() + str3);
                    } else {
                        this.f11667a.e("<-- END HTTP (encoded body omitted)");
                    }
                } else {
                    this.f11667a.e("<-- END HTTP");
                }
            }
            return responseProceed;
        } catch (Exception e) {
            this.f11667a.e("<-- HTTP FAILED: " + e);
            throw e;
        }
    }
}
