package yj;

import P8.l;
import P8.s;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import vj.f;

/* JADX INFO: loaded from: classes8.dex */
public final class b<T> implements f<T, RequestBody> {
    public static final MediaType b = MediaType.get("application/json; charset=UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<T> f30536a;

    public b(l<T> lVar) {
        this.f30536a = lVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // vj.f
    public final RequestBody convert(Object obj) throws IOException {
        Buffer buffer = new Buffer();
        this.f30536a.toJson(new s(buffer), obj);
        return RequestBody.create(b, buffer.readByteString());
    }
}
