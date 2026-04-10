package com.miui.extravideoxmalgo.xaiomiAlogMedia;

import A.C0542c0;
import A.C0589l2;
import A.W;
import A3.C2;
import Wb.f;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.miui.extravideoxmalgo.XiaomiAlgoVideoInterpolatorImp.XiaomiMediaUtils;
import java.nio.ByteBuffer;
import java.util.Locale;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes4.dex */
public class XiaomiAlgoDecoderAsync {
    public static final boolean DEBUG = f.c("camera.debug.slowMotion.dump", false);
    private static final String TAG = "XiaomiAlgoDecoderAsync";
    private int mColorFormat;
    private int mDecodeFrameIndex;
    private int mDecodeOutPutFrameIndex;
    private int mDecodedFramesNumber;
    private MediaCodec mDecoder;
    private long mDuration;
    private Handler mHandler;
    private Exception mInitException;
    private DecodeUpdateListener mListener;
    private final MediaExtractor mMediaExtractor;
    private final MediaParamsHolder mMediaParamsHolder;
    private int mSkipFrameTimes;
    private final String mTargetFile;
    private byte[] mYuvBuffer;

    public class CustomCallback extends MediaCodec.Callback {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoDecoderAsync) A[MD:(com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoDecoderAsync):void (m)] (LINE:1) call: com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoDecoderAsync.CustomCallback.<init>(com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoDecoderAsync):void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ CustomCallback(XiaomiAlgoDecoderAsync xiaomiAlgoDecoderAsync, int i10) {
            this();
        }

        @Override // android.media.MediaCodec.Callback
        @JacocoForceIgnore
        public void onError(@NonNull MediaCodec mediaCodec, @NonNull MediaCodec.CodecException codecException) {
            Log.d(XiaomiAlgoDecoderAsync.TAG, "onError", codecException);
            if (XiaomiAlgoDecoderAsync.this.mListener != null) {
                XiaomiAlgoDecoderAsync.this.mListener.onError();
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onInputBufferAvailable(@NonNull MediaCodec mediaCodec, int i10) {
            try {
                int sampleData = XiaomiAlgoDecoderAsync.this.mMediaExtractor.readSampleData(mediaCodec.getInputBuffer(i10), 0);
                long sampleTime = XiaomiAlgoDecoderAsync.this.mMediaExtractor.getSampleTime();
                Log.d(XiaomiAlgoDecoderAsync.TAG, " presentationTimeUs   sampleTime      =  " + sampleTime, new Object[0]);
                XiaomiAlgoDecoderAsync xiaomiAlgoDecoderAsync = XiaomiAlgoDecoderAsync.this;
                xiaomiAlgoDecoderAsync.mDecodeFrameIndex = xiaomiAlgoDecoderAsync.mDecodeFrameIndex + 1;
                if (XiaomiAlgoDecoderAsync.this.mListener != null) {
                    XiaomiAlgoDecoderAsync xiaomiAlgoDecoderAsync2 = XiaomiAlgoDecoderAsync.this;
                    xiaomiAlgoDecoderAsync2.mSkipFrameTimes = xiaomiAlgoDecoderAsync2.mListener.onFrameDecodeBegin(XiaomiAlgoDecoderAsync.this.mDecodeFrameIndex, sampleTime);
                }
                Log.d(XiaomiAlgoDecoderAsync.TAG, "DecodeDecodeFrameIndex12.20  =      " + XiaomiAlgoDecoderAsync.this.mDecodeFrameIndex, new Object[0]);
                if (sampleData < 0) {
                    Log.d(XiaomiAlgoDecoderAsync.TAG, "DecodeDecodeFrameIndex  BUFFER_FLAG_END_OF_STREAM  =      " + XiaomiAlgoDecoderAsync.this.mDecodeFrameIndex, new Object[0]);
                    mediaCodec.queueInputBuffer(i10, 0, 0, 0L, 4);
                    return;
                }
                mediaCodec.queueInputBuffer(i10, 0, sampleData, sampleTime, 0);
                for (int i11 = 0; i11 < XiaomiAlgoDecoderAsync.this.mSkipFrameTimes; i11++) {
                    XiaomiAlgoDecoderAsync.this.mMediaExtractor.advance();
                }
            } catch (Exception e) {
                Log.d(XiaomiAlgoDecoderAsync.TAG, "DecodeDecodeFrameIndex    onInputBufferAvailable exception", e);
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputBufferAvailable(@NonNull MediaCodec mediaCodec, int i10, @NonNull MediaCodec.BufferInfo bufferInfo) throws Throwable {
            try {
                boolean z4 = (bufferInfo.flags & 4) != 0;
                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i10);
                if (z4) {
                    if (XiaomiAlgoDecoderAsync.this.mListener != null) {
                        XiaomiAlgoDecoderAsync.this.mListener.onDecodeStop(true);
                        Log.d(XiaomiAlgoDecoderAsync.TAG, "OutputBuffer BUFFER_FLAG_END_OF_STREAM", new Object[0]);
                        return;
                    }
                    return;
                }
                if (XiaomiAlgoDecoderAsync.this.mListener != null) {
                    XiaomiAlgoDecoderAsync.this.mListener.onDecodeBuffer(outputBuffer, bufferInfo);
                    if (XiaomiAlgoDecoderAsync.DEBUG) {
                        XiaomiAlgoDecoderAsync.this.dumpYuv(outputBuffer);
                    }
                    XiaomiAlgoDecoderAsync.this.mDecodeOutPutFrameIndex++;
                    Locale locale = Locale.ENGLISH;
                    Log.d(XiaomiAlgoDecoderAsync.TAG, "output decode presentation times Us : " + bufferInfo.presentationTimeUs, new Object[0]);
                    outputBuffer.clear();
                    mediaCodec.releaseOutputBuffer(i10, false);
                    Log.d(XiaomiAlgoDecoderAsync.TAG, "OutputBuffer   number = " + XiaomiAlgoDecoderAsync.this.mDecodeOutPutFrameIndex, new Object[0]);
                }
                if (XiaomiAlgoDecoderAsync.this.mListener == null || XiaomiAlgoDecoderAsync.this.mDecodeOutPutFrameIndex <= XiaomiAlgoDecoderAsync.this.mDecodedFramesNumber) {
                    return;
                }
                XiaomiAlgoDecoderAsync.this.mListener.onDecodeStop(true);
                Log.d(XiaomiAlgoDecoderAsync.TAG, "OutputBuffer BUFFER_FLAG_END_OF_STREAM number = " + XiaomiAlgoDecoderAsync.this.mDecodeOutPutFrameIndex, new Object[0]);
            } catch (Exception e) {
                Log.d(XiaomiAlgoDecoderAsync.TAG, "onOutputBufferAvailable exception", e);
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputFormatChanged(@NonNull MediaCodec mediaCodec, @NonNull MediaFormat mediaFormat) {
            Log.d(XiaomiAlgoDecoderAsync.TAG, "onOutputFormatChanged : " + mediaFormat, new Object[0]);
            if (Build.VERSION.SDK_INT > 30) {
                XiaomiAlgoDecoderAsync.this.setColorFormat(mediaFormat.getInteger("color-format"));
            }
            if (XiaomiAlgoDecoderAsync.this.mListener != null) {
                XiaomiAlgoDecoderAsync.this.mListener.onOutputFormatChange(mediaFormat);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private CustomCallback() {
        }
    }

    public interface DecodeUpdateListener {
        void onDecodeBuffer(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo);

        void onDecodeStop(boolean z4);

        void onError();

        int onFrameDecodeBegin(int i10, long j10);

        void onOutputFormatChange(MediaFormat mediaFormat);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public XiaomiAlgoDecoderAsync(String str) {
        this(str, null, 0L, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dumpYuv(ByteBuffer byteBuffer) throws Throwable {
        Locale locale = Locale.ENGLISH;
        int i10 = this.mDecodeOutPutFrameIndex;
        int i11 = this.mMediaParamsHolder.videoHeight;
        String strK = C0542c0.k(C0589l2.b(i10, i11, "/data/user/0/com.android.camera/cache/decode_onOutputBufferAvailable_", "_", "X"), ".yuv", this.mMediaParamsHolder.videoWidth);
        if (this.mYuvBuffer == null) {
            MediaParamsHolder mediaParamsHolder = this.mMediaParamsHolder;
            this.mYuvBuffer = new byte[((mediaParamsHolder.videoHeight * mediaParamsHolder.videoWidth) * 3) / 2];
        }
        byteBuffer.get(this.mYuvBuffer);
        XiaomiMediaUtils.dumpYuv(strK, this.mYuvBuffer);
    }

    @JacocoForceIgnore
    private static final int getInteger(MediaFormat mediaFormat, String str, int i10) {
        try {
            return mediaFormat.getInteger(str);
        } catch (ClassCastException | NullPointerException unused) {
            return i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stop$0() {
        DecodeUpdateListener decodeUpdateListener = this.mListener;
        if (decodeUpdateListener != null) {
            decodeUpdateListener.onDecodeStop(false);
        }
    }

    public int getColorFormat() {
        return this.mColorFormat;
    }

    public MediaParamsHolder getMediaParamsHolder() {
        return this.mMediaParamsHolder;
    }

    public void release() {
        MediaCodec mediaCodec = this.mDecoder;
        if (mediaCodec != null) {
            mediaCodec.stop();
            this.mDecoder.release();
            this.mDecoder = null;
        }
        MediaExtractor mediaExtractor = this.mMediaExtractor;
        if (mediaExtractor != null) {
            mediaExtractor.release();
        }
    }

    public void seekToEndTimer(Long l8) {
        this.mMediaExtractor.seekTo(l8.longValue(), 2);
    }

    public void setColorFormat(int i10) {
        this.mColorFormat = i10;
    }

    public void setListener(DecodeUpdateListener decodeUpdateListener) {
        this.mListener = decodeUpdateListener;
    }

    public void setSkipFrameTimes(int i10) {
        this.mSkipFrameTimes = i10;
    }

    @JacocoForceIgnore
    public void start() throws Exception {
        Exception exc = this.mInitException;
        if (exc != null) {
            throw exc;
        }
        this.mDecoder.start();
    }

    @JacocoForceIgnore
    public void stop() {
        MediaCodec mediaCodec = this.mDecoder;
        if (mediaCodec != null) {
            mediaCodec.stop();
        }
        if (this.mListener != null) {
            Handler handler = this.mHandler;
            if (handler == null || handler.getLooper() == Looper.myLooper()) {
                this.mListener.onDecodeStop(false);
            } else {
                this.mHandler.post(new C2(this, 12));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XiaomiAlgoDecoderAsync(String str, Handler handler, long j10, int i10) {
        this.mSkipFrameTimes = 1;
        this.mDecodeFrameIndex = 0;
        this.mDecodeOutPutFrameIndex = 0;
        this.mColorFormat = 21;
        this.mDecodedFramesNumber = 120;
        this.mHandler = handler;
        this.mTargetFile = str;
        this.mMediaParamsHolder = new MediaParamsHolder();
        MediaExtractor mediaExtractor = new MediaExtractor();
        this.mMediaExtractor = mediaExtractor;
        this.mDecodedFramesNumber = i10 + 5;
        CustomCallback customCallback = new CustomCallback(this, 0);
        try {
            mediaExtractor.setDataSource(str);
            for (int i11 = 0; i11 < this.mMediaExtractor.getTrackCount(); i11++) {
                MediaFormat trackFormat = this.mMediaExtractor.getTrackFormat(i11);
                String string = trackFormat.getString(IMediaFormat.KEY_MIME);
                if (string.startsWith("video/")) {
                    this.mMediaParamsHolder.videoWidth = trackFormat.getInteger("width");
                    this.mMediaParamsHolder.videoHeight = trackFormat.getInteger("height");
                    this.mMediaParamsHolder.videoDegree = getInteger(trackFormat, "rotation-degrees", 0);
                    this.mDuration = trackFormat.getLong("durationUs");
                    this.mMediaParamsHolder.mimeType = string;
                    this.mMediaExtractor.selectTrack(i11);
                    if (j10 > 0) {
                        this.mMediaExtractor.seekTo(j10, 0);
                    }
                    MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string);
                    this.mDecoder = mediaCodecCreateDecoderByType;
                    mediaCodecCreateDecoderByType.setCallback(customCallback, handler);
                    Log.d(TAG, "mMediaExtractormDuration  =  " + this.mDuration, new Object[0]);
                    trackFormat.setInteger("color-format", 21);
                    this.mDecoder.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                    return;
                }
            }
        } catch (Exception e) {
            Log.d(TAG, W.d(e, "mDecoder.Exception：   "), new Object[0]);
            this.mInitException = e;
        }
    }
}
