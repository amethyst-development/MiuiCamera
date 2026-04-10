package O8;

import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileChannel f6163a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6164c;

    public b(FileChannel fileChannel, long j10, long j11) {
        this.f6163a = fileChannel;
        this.b = j10;
        this.f6164c = j11;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // O8.a
    public final long a() {
        return this.f6164c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // O8.a
    public final void a(MessageDigest[] messageDigestArr, long j10, int i10) throws IOException {
        MappedByteBuffer map = this.f6163a.map(FileChannel.MapMode.READ_ONLY, this.b + j10, i10);
        map.load();
        for (MessageDigest messageDigest : messageDigestArr) {
            map.position(0);
            messageDigest.update(map);
        }
    }
}
