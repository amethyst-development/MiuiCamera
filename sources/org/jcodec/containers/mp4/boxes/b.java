package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;
import java.util.HashMap;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public static final byte[] d = {102, 114, 101, 101};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27322a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27323c;

    public b(String str) {
        this.f27322a = str;
    }

    public static b a(long j10, String str) {
        b bVar = new b(str);
        bVar.b = j10;
        return bVar;
    }

    public static b d(ByteBuffer byteBuffer) {
        boolean z4;
        long j10 = 0;
        while (byteBuffer.remaining() >= 4) {
            int i10 = byteBuffer.getInt();
            HashMap map = sj.a.f28378a;
            j10 = ((long) i10) & 4294967295L;
            if (j10 != 0) {
                break;
            }
        }
        if (byteBuffer.remaining() < 4) {
            return null;
        }
        if (j10 < 8 && j10 != 1) {
            return null;
        }
        String strD = sj.a.d(mj.b.h(mj.b.c(byteBuffer, 4)));
        if (j10 != 1) {
            z4 = false;
        } else {
            if (byteBuffer.remaining() < 8) {
                return null;
            }
            j10 = byteBuffer.getLong();
            z4 = true;
        }
        b bVar = new b(strD);
        bVar.b = j10;
        bVar.f27323c = z4;
        return bVar;
    }

    public final long b() {
        return this.b - c();
    }

    public final long c() {
        return (this.f27323c || this.b > IjkMediaMeta.AV_CH_WIDE_RIGHT) ? 16L : 8L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        String str = ((b) obj).f27322a;
        String str2 = this.f27322a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        String str = this.f27322a;
        return 31 + (str == null ? 0 : str.hashCode());
    }
}
