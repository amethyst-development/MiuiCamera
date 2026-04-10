package com.xiaomi.milab.videosdk;

/* JADX INFO: loaded from: classes6.dex */
public class XmsTransition extends XmsNativeObject {
    protected XmsTrack mParent;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XmsTransition() {
    }

    private native void nativeSetColorParam(long j10, String str, int i10, int i11, int i12, int i13);

    private native void nativeSetDoubleParam(long j10, String str, double d);

    private native void nativeSetIntParam(long j10, String str, int i10);

    private native void nativeSetStringParam(long j10, String str, String str2);

    public void setColorParam(String str, int i10, int i11, int i12, int i13) {
        if (isNULL()) {
            return;
        }
        nativeSetColorParam(this.mNativePtr, str, i10, i11, i12, i13);
    }

    public void setDoubleParam(String str, double d) {
        if (isNULL()) {
            return;
        }
        nativeSetDoubleParam(this.mNativePtr, str, d);
    }

    public void setIntParam(String str, int i10) {
        if (isNULL()) {
            return;
        }
        nativeSetIntParam(this.mNativePtr, str, i10);
    }

    public void setStringParam(String str, String str2) {
        if (isNULL()) {
            return;
        }
        nativeSetStringParam(this.mNativePtr, str, str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XmsTransition(XmsTrack xmsTrack) {
        this.mParent = xmsTrack;
    }
}
