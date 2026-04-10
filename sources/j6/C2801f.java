package j6;

import android.os.Process;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: renamed from: j6.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2801f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f23014a = Process.getTotalMemory() >> 30;
    public static final int b = (int) Math.ceil(Process.getTotalMemory() / Math.pow(1000.0d, 3.0d));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f23015c = (int) (((Process.getTotalMemory() + 1073741823) & (-1073741824)) / IjkMediaMeta.AV_CH_STEREO_RIGHT);

    public static boolean a() {
        return f23014a > 8;
    }
}
