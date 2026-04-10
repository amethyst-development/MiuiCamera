package vj;

import A.N2;
import java.io.IOException;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final char[] f29729l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f29730m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29731a;
    public final HttpUrl b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f29732c;

    @Nullable
    public HttpUrl.Builder d;
    public final Request.Builder e = new Request.Builder();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Headers.Builder f29733f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public MediaType f29734g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f29735h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final MultipartBody.Builder f29736i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final FormBody.Builder f29737j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public RequestBody f29738k;

    public static class a extends RequestBody {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RequestBody f29739a;
        public final MediaType b;

        public a(RequestBody requestBody, MediaType mediaType) {
            this.f29739a = requestBody;
            this.b = mediaType;
        }

        @Override // okhttp3.RequestBody
        public final long contentLength() throws IOException {
            return this.f29739a.contentLength();
        }

        @Override // okhttp3.RequestBody
        /* JADX INFO: renamed from: contentType */
        public final MediaType getContentType() {
            return this.b;
        }

        @Override // okhttp3.RequestBody
        public final void writeTo(BufferedSink bufferedSink) throws IOException {
            this.f29739a.writeTo(bufferedSink);
        }
    }

    public s(String str, HttpUrl httpUrl, @Nullable String str2, @Nullable Headers headers, @Nullable MediaType mediaType, boolean z4, boolean z7, boolean z10) {
        this.f29731a = str;
        this.b = httpUrl;
        this.f29732c = str2;
        this.f29734g = mediaType;
        this.f29735h = z4;
        if (headers != null) {
            this.f29733f = headers.newBuilder();
        } else {
            this.f29733f = new Headers.Builder();
        }
        if (z7) {
            this.f29737j = new FormBody.Builder();
        } else if (z10) {
            MultipartBody.Builder builder = new MultipartBody.Builder();
            this.f29736i = builder;
            builder.setType(MultipartBody.FORM);
        }
    }

    public final void a(String str, String str2) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            this.f29733f.add(str, str2);
            return;
        }
        try {
            this.f29734g = MediaType.get(str2);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(N2.g("Malformed content type: ", str2), e);
        }
    }

    public final void b(String str, @Nullable String str2, boolean z4) {
        String str3 = this.f29732c;
        if (str3 != null) {
            HttpUrl httpUrl = this.b;
            HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder(str3);
            this.d = builderNewBuilder;
            if (builderNewBuilder == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + httpUrl + ", Relative: " + this.f29732c);
            }
            this.f29732c = null;
        }
        if (z4) {
            this.d.addEncodedQueryParameter(str, str2);
        } else {
            this.d.addQueryParameter(str, str2);
        }
    }
}
