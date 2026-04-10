package ke;

import androidx.annotation.IntRange;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: ke.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2849a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @IntRange(from = 0)
    public final long f23320a;

    @IntRange(from = 0)
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicLong f23321c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C2849a(long j10, long j11) {
        this(j10, j11, 0L);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        long j10 = this.f23320a;
        sb2.append(j10);
        sb2.append(", ");
        sb2.append((j10 + this.b) - 1);
        sb2.append(")-current:");
        sb2.append(this.f23321c);
        return sb2.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C2849a(long j10, long j11, @IntRange(from = 0) long j12) {
        if (j10 < 0 || ((j11 < 0 && j11 != -1) || j12 < 0)) {
            throw new IllegalArgumentException();
        }
        this.f23320a = j10;
        this.b = j11;
        this.f23321c = new AtomicLong(j12);
    }
}
