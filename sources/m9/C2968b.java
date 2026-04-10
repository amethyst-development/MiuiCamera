package m9;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.GzipSink;
import okio.Okio;

/* JADX INFO: renamed from: m9.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2968b extends RequestBody {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RequestBody f24121a;

    public C2968b(RequestBody requestBody) {
        this.f24121a = requestBody;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        return -1L;
    }

    @Override // okhttp3.RequestBody
    /* JADX INFO: renamed from: contentType */
    public final MediaType get$contentType() {
        return this.f24121a.get$contentType();
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(BufferedSink bufferedSink) throws IOException {
        BufferedSink bufferedSinkBuffer = Okio.buffer(new GzipSink(bufferedSink));
        this.f24121a.writeTo(bufferedSinkBuffer);
        bufferedSinkBuffer.close();
    }
}
