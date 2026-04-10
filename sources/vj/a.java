package vj;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okio.Buffer;
import vj.f;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f29666a;

    /* JADX INFO: renamed from: vj.a$a, reason: collision with other inner class name */
    public static final class C0431a implements vj.f<ResponseBody, ResponseBody> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0431a f29667a = new C0431a();

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // vj.f
        public final ResponseBody convert(ResponseBody responseBody) throws IOException {
            ResponseBody responseBody2 = responseBody;
            try {
                Buffer buffer = new Buffer();
                responseBody2.getSource().readAll(buffer);
                return ResponseBody.create(responseBody2.get$contentType(), responseBody2.getContentLength(), buffer);
            } finally {
                responseBody2.close();
            }
        }
    }

    public static final class b implements vj.f<RequestBody, RequestBody> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f29668a = new b();

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // vj.f
        public final RequestBody convert(RequestBody requestBody) throws IOException {
            return requestBody;
        }
    }

    public static final class c implements vj.f<ResponseBody, ResponseBody> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f29669a = new c();

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // vj.f
        public final ResponseBody convert(ResponseBody responseBody) throws IOException {
            return responseBody;
        }
    }

    public static final class d implements vj.f<Object, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f29670a = new d();

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // vj.f
        public final String convert(Object obj) throws IOException {
            return obj.toString();
        }
    }

    public static final class e implements vj.f<ResponseBody, We.s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f29671a = new e();

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // vj.f
        public final We.s convert(ResponseBody responseBody) throws IOException {
            responseBody.close();
            return We.s.f9920a;
        }
    }

    public static final class f implements vj.f<ResponseBody, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f29672a = new f();

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // vj.f
        public final Void convert(ResponseBody responseBody) throws IOException {
            responseBody.close();
            return null;
        }
    }

    @Override // vj.f.a
    @Nullable
    public final vj.f a(Type type, Annotation[] annotationArr) {
        if (RequestBody.class.isAssignableFrom(z.e(type))) {
            return b.f29668a;
        }
        return null;
    }

    @Override // vj.f.a
    @Nullable
    public final vj.f<ResponseBody, ?> b(Type type, Annotation[] annotationArr, v vVar) {
        if (type == ResponseBody.class) {
            return z.h(annotationArr, zj.w.class) ? c.f29669a : C0431a.f29667a;
        }
        if (type == Void.class) {
            return f.f29672a;
        }
        if (!this.f29666a || type != We.s.class) {
            return null;
        }
        try {
            return e.f29671a;
        } catch (NoClassDefFoundError unused) {
            this.f29666a = false;
            return null;
        }
    }
}
