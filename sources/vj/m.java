package vj;

import A.C0542c0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import vj.s;

/* JADX INFO: loaded from: classes8.dex */
public final class m<T> implements vj.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f29690a;
    public final Object[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Call.Factory f29691c;
    public final f<ResponseBody, T> d;
    public volatile boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("this")
    @Nullable
    public Call f29692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @GuardedBy("this")
    @Nullable
    public Throwable f29693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @GuardedBy("this")
    public boolean f29694h;

    public class a implements Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f29695a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(d dVar) {
            this.f29695a = dVar;
        }

        @Override // okhttp3.Callback
        public final void onFailure(Call call, IOException iOException) {
            try {
                this.f29695a.b(m.this, iOException);
            } catch (Throwable th2) {
                z.m(th2);
                th2.printStackTrace();
            }
        }

        @Override // okhttp3.Callback
        public final void onResponse(Call call, Response response) {
            d dVar = this.f29695a;
            m mVar = m.this;
            try {
                try {
                    dVar.a(mVar, mVar.d(response));
                } catch (Throwable th2) {
                    z.m(th2);
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                z.m(th3);
                try {
                    dVar.b(mVar, th3);
                } catch (Throwable th4) {
                    z.m(th4);
                    th4.printStackTrace();
                }
            }
        }
    }

    public static final class b extends ResponseBody {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ResponseBody f29696a;
        public final BufferedSource b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public IOException f29697c;

        public class a extends ForwardingSource {
            public a(BufferedSource bufferedSource) {
                super(bufferedSource);
            }

            @Override // okio.ForwardingSource, okio.Source
            public final long read(Buffer buffer, long j10) throws IOException {
                try {
                    return super.read(buffer, j10);
                } catch (IOException e) {
                    b.this.f29697c = e;
                    throw e;
                }
            }
        }

        public b(ResponseBody responseBody) {
            this.f29696a = responseBody;
            this.b = Okio.buffer(new a(responseBody.getSource()));
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.f29696a.close();
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentLength */
        public final long getContentLength() {
            return this.f29696a.getContentLength();
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentType */
        public final MediaType get$contentType() {
            return this.f29696a.get$contentType();
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: source */
        public final BufferedSource getSource() {
            return this.b;
        }
    }

    public static final class c extends ResponseBody {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final MediaType f29699a;
        public final long b;

        public c(@Nullable MediaType mediaType, long j10) {
            this.f29699a = mediaType;
            this.b = j10;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentLength */
        public final long getContentLength() {
            return this.b;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentType */
        public final MediaType get$contentType() {
            return this.f29699a;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: source */
        public final BufferedSource getSource() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public m(t tVar, Object[] objArr, Call.Factory factory, f<ResponseBody, T> fVar) {
        this.f29690a = tVar;
        this.b = objArr;
        this.f29691c = factory;
        this.d = fVar;
    }

    public final Call a() throws IOException {
        HttpUrl httpUrlResolve;
        t tVar = this.f29690a;
        tVar.getClass();
        Object[] objArr = this.b;
        int length = objArr.length;
        q<?>[] qVarArr = tVar.f29746j;
        if (length != qVarArr.length) {
            throw new IllegalArgumentException(C0542c0.k(Mf.f.g(length, "Argument count (", ") doesn't match expected count ("), ")", qVarArr.length));
        }
        s sVar = new s(tVar.f29741c, tVar.b, tVar.d, tVar.e, tVar.f29742f, tVar.f29743g, tVar.f29744h, tVar.f29745i);
        if (tVar.f29747k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(objArr[i10]);
            qVarArr[i10].a(sVar, objArr[i10]);
        }
        HttpUrl.Builder builder = sVar.d;
        if (builder != null) {
            httpUrlResolve = builder.build();
        } else {
            String str = sVar.f29732c;
            HttpUrl httpUrl = sVar.b;
            httpUrlResolve = httpUrl.resolve(str);
            if (httpUrlResolve == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + httpUrl + ", Relative: " + sVar.f29732c);
            }
        }
        RequestBody aVar = sVar.f29738k;
        if (aVar == null) {
            FormBody.Builder builder2 = sVar.f29737j;
            if (builder2 != null) {
                aVar = builder2.build();
            } else {
                MultipartBody.Builder builder3 = sVar.f29736i;
                if (builder3 != null) {
                    aVar = builder3.build();
                } else if (sVar.f29735h) {
                    aVar = RequestBody.create((MediaType) null, new byte[0]);
                }
            }
        }
        MediaType mediaType = sVar.f29734g;
        Headers.Builder builder4 = sVar.f29733f;
        if (mediaType != null) {
            if (aVar != null) {
                aVar = new s.a(aVar, mediaType);
            } else {
                builder4.add("Content-Type", mediaType.getMediaType());
            }
        }
        Call callNewCall = this.f29691c.newCall(sVar.e.url(httpUrlResolve).headers(builder4.build()).method(sVar.f29731a, aVar).tag(j.class, new j(tVar.f29740a, arrayList)).build());
        if (callNewCall != null) {
            return callNewCall;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    @GuardedBy("this")
    public final Call b() throws IOException {
        Call call = this.f29692f;
        if (call != null) {
            return call;
        }
        Throwable th2 = this.f29693g;
        if (th2 != null) {
            if (th2 instanceof IOException) {
                throw ((IOException) th2);
            }
            if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            }
            throw ((Error) th2);
        }
        try {
            Call callA = a();
            this.f29692f = callA;
            return callA;
        } catch (IOException | Error | RuntimeException e) {
            z.m(e);
            this.f29693g = e;
            throw e;
        }
    }

    @Override // vj.b
    public final void cancel() {
        Call call;
        this.e = true;
        synchronized (this) {
            call = this.f29692f;
        }
        if (call != null) {
            call.cancel();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object clone() throws CloneNotSupportedException {
        return new m(this.f29690a, this.b, this.f29691c, this.d);
    }

    public final u<T> d(Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        Response responseBuild = response.newBuilder().body(new c(responseBodyBody.get$contentType(), responseBodyBody.getContentLength())).build();
        int iCode = responseBuild.code();
        if (iCode < 200 || iCode >= 300) {
            try {
                Buffer buffer = new Buffer();
                responseBodyBody.getSource().readAll(buffer);
                Objects.requireNonNull(ResponseBody.create(responseBodyBody.get$contentType(), responseBodyBody.getContentLength(), buffer), "body == null");
                if (responseBuild.isSuccessful()) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                return new u<>(responseBuild, null);
            } finally {
                responseBodyBody.close();
            }
        }
        if (iCode == 204 || iCode == 205) {
            responseBodyBody.close();
            if (responseBuild.isSuccessful()) {
                return new u<>(responseBuild, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        b bVar = new b(responseBodyBody);
        try {
            T tConvert = this.d.convert(bVar);
            if (responseBuild.isSuccessful()) {
                return new u<>(responseBuild, tConvert);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } catch (RuntimeException e) {
            IOException iOException = bVar.f29697c;
            if (iOException == null) {
                throw e;
            }
            throw iOException;
        }
    }

    @Override // vj.b
    public final u<T> execute() throws IOException {
        Call callB;
        synchronized (this) {
            if (this.f29694h) {
                throw new IllegalStateException("Already executed.");
            }
            this.f29694h = true;
            callB = b();
        }
        if (this.e) {
            callB.cancel();
        }
        return d(callB.execute());
    }

    @Override // vj.b
    public final void f(d<T> dVar) {
        Call call;
        Throwable th2;
        synchronized (this) {
            try {
                if (this.f29694h) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f29694h = true;
                call = this.f29692f;
                th2 = this.f29693g;
                if (call == null && th2 == null) {
                    try {
                        Call callA = a();
                        this.f29692f = callA;
                        call = callA;
                    } catch (Throwable th3) {
                        th2 = th3;
                        z.m(th2);
                        this.f29693g = th2;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (th2 != null) {
            dVar.b(this, th2);
            return;
        }
        if (this.e) {
            call.cancel();
        }
        call.enqueue(new a(dVar));
    }

    @Override // vj.b
    public final boolean isCanceled() {
        boolean z4 = true;
        if (this.e) {
            return true;
        }
        synchronized (this) {
            try {
                Call call = this.f29692f;
                if (call == null || !call.getCanceled()) {
                    z4 = false;
                }
            } finally {
            }
        }
        return z4;
    }

    @Override // vj.b
    public final synchronized Request request() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return b().request();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // vj.b
    public final vj.b clone() {
        return new m(this.f29690a, this.b, this.f29691c, this.d);
    }
}
