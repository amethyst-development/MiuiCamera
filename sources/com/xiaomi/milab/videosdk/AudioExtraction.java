package com.xiaomi.milab.videosdk;

/* JADX INFO: loaded from: classes6.dex */
public class AudioExtraction {
    private static final String TAG = "AudioExtraction";
    private int mChannels;
    private int mFrequency;
    private String mInputFile;
    private String mOutputFile;
    private long mHandler = 0;
    private int mFrom = 0;
    private int mTo = -1;

    public static boolean hasAudioTrack(String str) {
        return nativeHasAudioTrack(str);
    }

    public static native boolean nativeHasAudioTrack(String str);

    public void extract() {
        this.mHandler = nativeExtractAudio(this.mInputFile, this.mFrom, this.mTo, this.mOutputFile, this.mChannels, this.mFrequency);
    }

    public native long nativeExtractAudio(String str, int i10, int i11, String str2, int i12, int i13);

    public native void nativeRelease(long j10);

    public native void nativeStop(long j10);

    public void release() {
        long j10 = this.mHandler;
        if (j10 != 0) {
            nativeRelease(j10);
            this.mHandler = 0L;
        }
    }

    public void setInputFile(String str) {
        this.mInputFile = str;
    }

    public void setOutputFile(String str, int i10, int i11) {
        this.mOutputFile = str;
        this.mChannels = i10;
        this.mFrequency = i11;
    }

    public void setRegion(int i10, int i11) {
        this.mFrom = i10;
        this.mTo = i11;
    }

    public void stop() {
        long j10 = this.mHandler;
        if (j10 != 0) {
            nativeStop(j10);
        }
    }
}
