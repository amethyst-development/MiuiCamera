package com.xiaomi.camera.imagecodec;

/* JADX INFO: loaded from: classes5.dex */
public final class HashCodeHelpers {
    public static int hashCode(int... iArr) {
        if (iArr == null) {
            return 0;
        }
        int i10 = 1;
        for (int i11 : iArr) {
            i10 = ((i10 << 5) - i10) ^ i11;
        }
        return i10;
    }
}
