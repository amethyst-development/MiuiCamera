package com.xiaomi.milab.videosdk;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class VideoMerger extends XmsNativeObject {
    public VideoMerger() {
        this.mNativePtr = nativeCreate();
    }

    private native long nativeCreate();

    private native int nativeMerger(long j10, String str, String[] strArr, String str2, boolean z4, int i10);

    private native int nativeRelease(long j10);

    public int merger(String str, ArrayList<String> arrayList, String str2, boolean z4, int i10) {
        if (isNULL()) {
            return -10000;
        }
        return nativeMerger(this.mNativePtr, str, (String[]) arrayList.toArray(new String[arrayList.size()]), str2, z4, i10);
    }

    public void release() {
        if (isNULL()) {
            return;
        }
        nativeRelease(this.mNativePtr);
    }
}
