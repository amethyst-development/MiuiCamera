package com.xiaomi.milab.videosdk;

/* JADX INFO: loaded from: classes6.dex */
public class XmsVideoTransition extends XmsTransition {
    public XmsVideoTransition(XmsTrack xmsTrack) {
        super(xmsTrack);
    }

    private native int nativeGetAttchIndex(long j10);

    private native long nativeGetDurtion(long j10);

    private native String nativeGetName(long j10);

    public int getAttchClipIndex() {
        if (isNULL()) {
            return -1;
        }
        return nativeGetAttchIndex(this.mNativePtr);
    }

    public long getDurtion() {
        if (isNULL()) {
            return -1L;
        }
        return nativeGetDurtion(this.mNativePtr);
    }

    public String getGetName() {
        return isNULL() ? "" : nativeGetName(this.mNativePtr);
    }

    @Override // com.xiaomi.milab.videosdk.XmsNativeObject
    public boolean isNULL() {
        long j10 = this.mNativePtr;
        return j10 == 0 || this.mParent.videoTransitionHashMap.get(Long.valueOf(j10)) == null;
    }
}
