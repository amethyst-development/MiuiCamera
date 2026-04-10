package qj;

import java.nio.ByteBuffer;
import java.util.HashMap;
import lj.c;
import mj.b;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static int probe(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = 8;
            if (byteBufferDuplicate.remaining() < 8) {
                break;
            }
            int i13 = byteBufferDuplicate.getInt();
            HashMap map = sj.a.f28378a;
            long j10 = ((long) i13) & 4294967295L;
            int i14 = byteBufferDuplicate.getInt();
            if (j10 != 1) {
                if (j10 >= 8) {
                    break;
                    break;
                }
                break;
            }
            j10 = byteBufferDuplicate.getLong();
            i12 = 16;
            if ((i14 == c.f23901a && j10 < 64) || ((i14 == c.f23902c && j10 < 104857600) || i14 == c.b || i14 == c.d || i14 == c.e)) {
                i10++;
            }
            i11++;
            if (j10 >= 2147483647L) {
                break;
            }
            b.g(byteBufferDuplicate, (int) (j10 - ((long) i12)));
        }
        if (i11 == 0) {
            return 0;
        }
        return (i10 * 100) / i11;
    }
}
