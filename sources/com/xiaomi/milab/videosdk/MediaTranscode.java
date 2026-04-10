package com.xiaomi.milab.videosdk;

import android.graphics.Bitmap;
import com.xiaomi.milab.videosdk.message.TranscodeCallback;

/* JADX INFO: loaded from: classes6.dex */
public class MediaTranscode extends XmsNativeObject {

    public enum DecoderType {
        SOFTWARE_DECODER,
        HARDWARE_DECODER
    }

    public static class EncodeParams {
        public int audioBitrate;
        public int channels;
        public double fps;
        public int frequency;
        public long from;
        public int height;
        public int interval;
        public boolean reverse;
        public long to;
        public int videoBitrate;
        public int width;
    }

    public MediaTranscode() {
        this.mNativePtr = creatMediaTranscode();
    }

    private native int convertMediaFile(long j10, String str, String str2, EncodeParams encodeParams, TranscodeCallback transcodeCallback);

    private native long creatMediaTranscode();

    private native void release(long j10);

    private native void setConfig(long j10, int i10);

    private native void setPreferSoftDecoder(long j10, boolean z4);

    private native void setThumbBitmap(long j10, Bitmap bitmap);

    private native int stop(long j10);

    public int convert(String str, String str2, EncodeParams encodeParams, TranscodeCallback transcodeCallback) {
        return convertMediaFile(this.mNativePtr, str, str2, encodeParams, transcodeCallback);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void release() {
        release(this.mNativePtr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setConfig(int i10) {
        setConfig(this.mNativePtr, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setPreferSoftDecoder(boolean z4) {
        setPreferSoftDecoder(this.mNativePtr, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setThumbBitmap(Bitmap bitmap) {
        setThumbBitmap(this.mNativePtr, bitmap);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int stop() {
        return stop(this.mNativePtr);
    }
}
