package com.xiaomi.milab.videosdk;

/* JADX INFO: loaded from: classes6.dex */
public class XmsNativeObject {
    protected long mNativePtr = 0;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XmsNativeObject)) {
            return false;
        }
        long j10 = ((XmsNativeObject) obj).mNativePtr;
        long j11 = this.mNativePtr;
        return j10 == j11 && j10 == j11;
    }

    public long getInternalObject() {
        return this.mNativePtr;
    }

    public int hashCode() {
        long j10 = this.mNativePtr;
        return 527 + ((int) (j10 ^ (j10 >>> 32)));
    }

    public boolean isNULL() {
        return this.mNativePtr == 0;
    }
}
