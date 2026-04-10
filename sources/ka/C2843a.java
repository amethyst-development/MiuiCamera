package ka;

import android.util.LruCache;

/* JADX INFO: renamed from: ka.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2843a extends LruCache<Integer, byte[]> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // android.util.LruCache
    public final int sizeOf(Integer num, byte[] bArr) {
        return bArr.length;
    }
}
