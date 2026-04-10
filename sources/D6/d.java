package D6;

import D6.c;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f1875a = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};

    public static float a(int i10, boolean z4, long j10) {
        if (-10 <= i10 && i10 <= 10 && Long.compareUnsigned(j10, 16777215L) <= 0) {
            float f10 = j10;
            float[] fArr = f1875a;
            float f11 = i10 < 0 ? f10 / fArr[-i10] : f10 * fArr[i10];
            return z4 ? -f11 : f11;
        }
        int i11 = i10 + 325;
        long j11 = c.f1872a[i11];
        long j12 = ((((long) i10) * 217706) >> 16) + 191;
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j10);
        long j13 = j10 << iNumberOfLeadingZeros;
        c.a aVarA = c.a(j13, j11);
        long j14 = aVarA.f1874a;
        if ((j14 & 274877906943L) == 274877906943L) {
            long j15 = aVarA.b;
            if (Long.compareUnsigned(j15 + j13, j15) < 0) {
                c.a aVarA2 = c.a(j13, c.b[i11]);
                long j16 = aVarA2.f1874a + j15;
                if (Long.compareUnsigned(j16, j15) < 0) {
                    j14++;
                }
                if (j16 + 1 == 0 && (j14 & 549755813887L) == 549755813887L) {
                    long j17 = aVarA2.b;
                    if (j17 + ((long) Long.compareUnsigned(j13, j17)) < 0) {
                        return Float.NaN;
                    }
                }
            }
        }
        long j18 = j14 >>> 63;
        long j19 = j14 >>> ((int) (38 + j18));
        int i12 = iNumberOfLeadingZeros + ((int) (j18 ^ 1));
        long j20 = j14 & 274877906943L;
        if (j20 == 274877906943L || (j20 == 0 && (3 & j19) == 1)) {
            return Float.NaN;
        }
        long j21 = (j19 + 1) >>> 1;
        if (j21 >= 16777216) {
            i12--;
            j21 = 8388608;
        }
        long j22 = j21 & (-8388609);
        long j23 = j12 - ((long) i12);
        if (j23 < 1 || j23 > 254) {
            return Float.NaN;
        }
        return Float.intBitsToFloat((int) (j22 | (j23 << 23) | (z4 ? IjkMediaMeta.AV_CH_WIDE_LEFT : 0L)));
    }

    public static float b(int i10, boolean z4, long j10) {
        if (j10 == 0 || i10 < -180) {
            return z4 ? -0.0f : 0.0f;
        }
        if (i10 > 127) {
            return z4 ? Float.NEGATIVE_INFINITY : Float.POSITIVE_INFINITY;
        }
        if (Long.compareUnsigned(j10, 9007199254740991L) > 0) {
            return Float.NaN;
        }
        float fScalb = Math.scalb(1.0f, i10) * j10;
        return z4 ? -fScalb : fScalb;
    }
}
