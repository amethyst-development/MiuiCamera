package yb;

import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: yb.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3718f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f30381a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f30382c;
    public final MediaCodec.BufferInfo d;

    public C3718f(ByteBuffer byteBuffer, int i10, long j10, MediaCodec.BufferInfo bufferInfo) {
        this.f30381a = byteBuffer;
        this.b = i10;
        this.f30382c = j10;
        this.d = bufferInfo;
        byteBuffer.position(0);
    }

    public final String toString() {
        return "MiMediaBuffer{ bufferSize=" + this.b + ", timestampUs=" + this.f30382c + '}';
    }
}
