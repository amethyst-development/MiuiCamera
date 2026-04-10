package com.faceunity.pta_helper.gif;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.faceunity.pta_helper.NotProguard;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class GifHardEncoderWrapper {
    private static final String TAG = "GifHardEncoderWrapper";
    private static final int WHAT_GIF_ENCODER = 0;
    private static final String data_key_img = "data_key_img";
    private static final String data_key_img_h = "data_key_img_h";
    private static final String data_key_img_o = "data_key_img_o";
    private static final String data_key_img_w = "data_key_img_w";
    private long currentFrameNumber;
    private int discardAFraction;
    private double fps;
    private int[] frameTemplate;
    private AtomicBoolean isCancel;
    private long lastEncodeTime;
    private OnRecordListener listener;
    private GifHardEncoder mGifHardEncoder;
    private int mGifHeight;
    private String mGifPath;
    private int mGifWidth;
    private Handler mHandler;
    private HandlerThread mThread;

    public class GifHardHandler extends Handler {
        public GifHardHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        @NotProguard
        public void handleMessage(Message message) {
            if (message.what != 0 || GifHardEncoderWrapper.this.mGifHardEncoder == null) {
                return;
            }
            long j10 = message.getData().getLong(GifHardEncoderWrapper.data_key_img);
            if (GifHardEncoderWrapper.this.mGifHardEncoder == null) {
                return;
            }
            if (GifHardEncoderWrapper.this.fps <= 0.0d) {
                long jNanoTime = System.nanoTime() / 1000000;
                if (GifHardEncoderWrapper.this.lastEncodeTime > 0) {
                    GifHardEncoderWrapper.this.mGifHardEncoder.encodeFrame(j10, (int) (jNanoTime - GifHardEncoderWrapper.this.lastEncodeTime));
                }
                GifHardEncoderWrapper.this.lastEncodeTime = jNanoTime;
                return;
            }
            if (GifHardEncoderWrapper.this.lastEncodeTime != 0) {
                GifHardEncoderWrapper.this.mGifHardEncoder.encodeFrame(j10, (int) (1000.0d / GifHardEncoderWrapper.this.fps));
            } else {
                GifHardEncoderWrapper.this.lastEncodeTime = System.nanoTime() / 1000000;
            }
        }
    }

    public interface OnRecordListener {
        void OnRecordEnd();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public GifHardEncoderWrapper(String str, int i10, int i11) {
        this(str, i10, i11, 10);
    }

    private boolean needAbandon() {
        int[] iArr = this.frameTemplate;
        if (iArr != null) {
            return iArr[(int) (this.currentFrameNumber % ((long) iArr.length))] == 0;
        }
        int i10 = this.discardAFraction;
        return (i10 == -1 || i10 == 0 || this.currentFrameNumber % ((long) i10) != ((long) (i10 - 1))) ? false : true;
    }

    public void cancel() {
        this.isCancel.set(true);
        this.listener = null;
        this.discardAFraction = -1;
        this.frameTemplate = null;
        this.currentFrameNumber = 0L;
        if (this.mGifHardEncoder == null) {
            return;
        }
        this.mHandler.post(new Runnable() { // from class: com.faceunity.pta_helper.gif.GifHardEncoderWrapper.1
            @Override // java.lang.Runnable
            @NotProguard
            public void run() {
                GifHardEncoderWrapper.this.mGifHardEncoder.cancel();
                GifHardEncoderWrapper.this.mGifHardEncoder = null;
                GifHardEncoderWrapper.this.mHandler.removeMessages(0);
                GifHardEncoderWrapper.this.mThread.quitSafely();
                Log.i(GifHardEncoderWrapper.TAG, "gif cancel record end");
            }
        });
    }

    public void encodeFrame(int i10, float[] fArr, float[] fArr2) {
        this.currentFrameNumber++;
        if (this.mGifHardEncoder == null || needAbandon()) {
            return;
        }
        long jUpdateTexture = this.mGifHardEncoder.updateTexture(i10, fArr, fArr2);
        this.mHandler.removeMessages(0);
        Message messageObtainMessage = this.mHandler.obtainMessage(0);
        Bundle bundle = new Bundle();
        bundle.putLong(data_key_img, jUpdateTexture);
        messageObtainMessage.setData(bundle);
        this.mHandler.sendMessage(messageObtainMessage);
    }

    public void release() {
        if (this.isCancel.get()) {
            return;
        }
        this.discardAFraction = -1;
        this.frameTemplate = null;
        this.currentFrameNumber = 0L;
        if (this.mGifHardEncoder == null) {
            return;
        }
        this.mHandler.post(new Runnable() { // from class: com.faceunity.pta_helper.gif.GifHardEncoderWrapper.2
            @Override // java.lang.Runnable
            @NotProguard
            public void run() {
                if (GifHardEncoderWrapper.this.isCancel.get()) {
                    return;
                }
                GifHardEncoderWrapper.this.mGifHardEncoder.close();
                GifHardEncoderWrapper.this.mGifHardEncoder = null;
                GifHardEncoderWrapper.this.mHandler.removeMessages(0);
                GifHardEncoderWrapper.this.mThread.quitSafely();
                Log.i(GifHardEncoderWrapper.TAG, "release gif record end");
                if (!GifHardEncoderWrapper.this.isCancel.get()) {
                    if (GifHardEncoderWrapper.this.listener != null) {
                        Log.i(GifHardEncoderWrapper.TAG, "release gif file OnRecordEnd");
                        GifHardEncoderWrapper.this.listener.OnRecordEnd();
                        return;
                    }
                    return;
                }
                File file = new File(GifHardEncoderWrapper.this.mGifPath);
                if (!file.isFile()) {
                    Log.i(GifHardEncoderWrapper.TAG, "release gif file is not file");
                } else {
                    file.delete();
                    Log.i(GifHardEncoderWrapper.TAG, "release gif file cancel and delete file");
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setDiscardAFraction(int i10) {
        if (i10 <= 0) {
            return;
        }
        this.discardAFraction = i10;
    }

    public void setFps(double d) {
        this.fps = d * 10.0d;
    }

    public void setGifThreadCount(int i10) {
        this.mGifHardEncoder.setThreadCount(i10);
    }

    public void setImageSizeToComputeColorTable(int i10, int i11) {
        this.mGifHardEncoder.setImageSizeToComputeColorTable(i10, i11);
    }

    public void setListener(OnRecordListener onRecordListener) {
        this.listener = onRecordListener;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public GifHardEncoderWrapper(String str, int i10, int i11, int i12) {
        this(str, i10, i11, 0, 0, i10, i11, i12);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setDiscardAFraction(int[] iArr) {
        if (iArr == null || iArr.length <= 1) {
            return;
        }
        int length = iArr.length;
        int i10 = -1;
        boolean z4 = false;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = iArr[i11];
            if (i12 != 0 && i12 != 1) {
                throw new IllegalArgumentException("The array can only contain 0 and 1");
            }
            if (i10 == -1) {
                i10 = i12;
            }
            if (!z4) {
                z4 = i10 == i12;
            }
        }
        if (!z4) {
            throw new IllegalArgumentException("The array contains only one type of element, and the array must contain both 0 and 1 elements");
        }
        this.frameTemplate = iArr;
    }

    public GifHardEncoderWrapper(String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.currentFrameNumber = 1L;
        this.discardAFraction = -1;
        this.frameTemplate = null;
        GifHardEncoder gifHardEncoder = new GifHardEncoder();
        this.mGifHardEncoder = gifHardEncoder;
        this.mGifWidth = i10;
        this.mGifHeight = i11;
        this.mGifPath = str;
        gifHardEncoder.init(i10, i11, i12, i13, i14, i15, str, EncodingType.ENCODING_TYPE_SIMPLE_FAST, i16);
        this.lastEncodeTime = 0L;
        this.isCancel = new AtomicBoolean(false);
        HandlerThread handlerThread = new HandlerThread(TAG);
        this.mThread = handlerThread;
        handlerThread.start();
        this.mHandler = new GifHardHandler(this.mThread.getLooper());
    }
}
