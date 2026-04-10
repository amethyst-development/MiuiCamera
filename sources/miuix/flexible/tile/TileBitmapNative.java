package miuix.flexible.tile;

/* JADX INFO: loaded from: classes6.dex */
public class TileBitmapNative {
    static {
        System.loadLibrary("flexible");
    }

    public static native int getTileCache(long[] jArr, int i10, int i11);
}
