package F;

import java.util.GregorianCalendar;
import org.apache.poi.ss.usermodel.DateUtil;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long[] f2520a = {19416, 19168, 42352, 21717, 53856, 55632, 91476, 22176, 39632, 21970, 19168, 42422, 42192, 53840, 119381, 46400, 54944, 44450, 38320, 84343, 18800, 42160, 46261, 27216, 27968, 109396, 11104, 38256, 21234, 18800, 25958, 54432, 59984, 28309, 23248, 11104, 100067, 37600, 116951, 51536, 54432, 120998, 46416, 22176, 107956, 9680, 37584, 53938, 43344, 46423, 27808, 46416, 86869, 19872, 42416, 83315, 21168, 43432, 59728, 27296, 44710, 43856, 19296, 43748, 42352, 21088, 62051, 55632, 23383, 22176, 38608, 19925, 19152, 42192, 54484, 53840, 54616, 46400, 46752, 103846, 38320, 18864, 43380, 42160, 45690, 27216, 27968, 44870, 43872, 38256, 19189, 18800, 25776, 29859, 59984, 27480, 21952, 43872, 38613, 37600, 51552, 55636, 54432, 55888, 30034, 22176, 43959, 9680, 37584, 51893, 43344, 46240, 47780, 44368, 21977, 19360, 42416, 86390, 21168, 43312, 31060, 27296, 44368, 23378, 19296, 42726, 42208, 53856, 60005, 54576, 23200, 30371, 38608, 19195, 19152, 42192, 118966, 53840, 54560, 56645, 46496, 22224, 21938, 18864, 42359, 42160, 43600, 111189, 27936, 44448, 84835, 37744, 18936, 18800, 25776, 92326, 59984, 27424, 108228, 43744, 41696, 53987, 51552, 54615, 54432, 55888, 23893, 22176, 42704, 21972, 21200, 43448, 43344, 46240, 46758, 44368, 21920, 43940, 42416, 21168, 45683, 26928, 29495, 27296, 44368, 84821, 19296, 42352, 21732, 53600, 59752, 54560, 55968, 92838, 22224, 19168, 43476, 41680, 53584, 62034, 54560};

    public static final long[] a(int i10, int i11, int i12) {
        long[] jArr;
        char c6;
        long j10;
        long j11;
        int i13;
        long[] jArr2 = new long[7];
        long time = (new GregorianCalendar(i10, i11 - 1, i12).getTime().getTime() - new GregorianCalendar(1900, 0, 31).getTime().getTime()) / DateUtil.DAY_MILLISECONDS;
        jArr2[5] = 40 + time;
        jArr2[4] = 14;
        int i14 = 1900;
        int iB = 0;
        while (true) {
            jArr = f2520a;
            if (i14 >= 2050 || time <= 0) {
                break;
            }
            int i15 = 348;
            for (int i16 = 32768; i16 > 8; i16 >>= 1) {
                if ((((long) i16) & jArr[i14 - 1900]) != 0) {
                    i15++;
                }
            }
            iB = i15 + b(i14);
            time -= (long) iB;
            jArr2[4] = jArr2[4] + 12;
            i14++;
        }
        if (time < 0) {
            time += (long) iB;
            i14--;
            jArr2[4] = jArr2[4] - 12;
        }
        jArr2[0] = i14;
        jArr2[3] = i14 - 1864;
        int i17 = (int) (jArr[i14 - 1900] & 15);
        jArr2[6] = 0;
        int i18 = 1;
        while (i18 < 13 && time > 0) {
            if (i17 > 0 && i18 == i17 + 1 && jArr2[6] == 0) {
                i18--;
                jArr2[6] = 1;
                j11 = time;
                i13 = i17;
                iB = b((int) jArr2[0]);
            } else {
                j11 = time;
                i13 = i17;
                iB = (((long) (65536 >> i18)) & jArr[((int) jArr2[0]) - 1900]) == 0 ? 29 : 30;
            }
            if (jArr2[6] == 1 && i18 == i13 + 1) {
                jArr2[6] = 0;
            }
            long j12 = j11 - ((long) iB);
            if (jArr2[6] == 0) {
                jArr2[4] = jArr2[4] + 1;
            }
            i18++;
            time = j12;
            i17 = i13;
        }
        int i19 = i17;
        long j13 = time;
        if (j13 != 0 || i19 <= 0 || i18 != i19 + 1) {
            c6 = 4;
        } else if (jArr2[6] == 1) {
            jArr2[6] = 0;
            c6 = 4;
        } else {
            jArr2[6] = 1;
            i18--;
            c6 = 4;
            jArr2[4] = jArr2[4] - 1;
        }
        if (j13 < 0) {
            j10 = j13 + ((long) iB);
            i18--;
            jArr2[c6] = jArr2[c6] - 1;
        } else {
            j10 = j13;
        }
        jArr2[1] = i18;
        jArr2[2] = j10 + 1;
        return jArr2;
    }

    public static final int b(int i10) {
        long j10 = f2520a[i10 - 1900];
        if (((int) (15 & j10)) != 0) {
            return (j10 & IjkMediaMeta.AV_CH_TOP_BACK_CENTER) != 0 ? 30 : 29;
        }
        return 0;
    }
}
