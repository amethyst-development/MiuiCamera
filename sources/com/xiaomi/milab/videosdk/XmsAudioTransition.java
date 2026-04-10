package com.xiaomi.milab.videosdk;

/* JADX INFO: loaded from: classes6.dex */
public class XmsAudioTransition extends XmsTransition {
    public XmsAudioTransition(XmsTrack xmsTrack) {
        super(xmsTrack);
    }

    @Override // com.xiaomi.milab.videosdk.XmsNativeObject
    public boolean isNULL() {
        long j10 = this.mNativePtr;
        return j10 == 0 || this.mParent.audioTransitionHashMap.get(Long.valueOf(j10)) == null;
    }
}
