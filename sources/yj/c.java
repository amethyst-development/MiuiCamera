package yj;

import P8.l;
import P8.n;
import P8.q;
import P8.r;
import java.io.IOException;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.ByteString;
import vj.f;

/* JADX INFO: loaded from: classes8.dex */
public final class c<T> implements f<ResponseBody, T> {
    public static final ByteString b = ByteString.decodeHex("EFBBBF");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<T> f30537a;

    public c(l<T> lVar) {
        this.f30537a = lVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // vj.f
    public final Object convert(ResponseBody responseBody) throws IOException {
        ResponseBody responseBody2 = responseBody;
        BufferedSource source = responseBody2.getSource();
        try {
            if (source.rangeEquals(0L, b)) {
                source.skip(r1.size());
            }
            r rVar = new r(source);
            T tFromJson = this.f30537a.fromJson(rVar);
            if (rVar.m() != q.b.f7617j) {
                throw new n("JSON document was not fully consumed.");
            }
            responseBody2.close();
            return tFromJson;
        } catch (Throwable th2) {
            responseBody2.close();
            throw th2;
        }
    }
}
