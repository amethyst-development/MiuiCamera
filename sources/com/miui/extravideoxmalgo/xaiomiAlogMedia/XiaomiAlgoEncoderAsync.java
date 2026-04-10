package com.miui.extravideoxmalgo.xaiomiAlogMedia;

import A.E2;
import A.W;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.miui.extravideoxmalgo.XiaomiAlgoVideoInterpolatorImp.XiaomiAlgoEncodeBufferHolder;
import java.lang.Thread;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes4.dex */
public class XiaomiAlgoEncoderAsync {
    private static final int ENCODER_END_OF_FLAG = 4;
    private static final int ENCODER_NUMBER = 425;
    private static final int FRAME_RATE = 30;
    private static final float I_FRAME_INTERVAL = 1.0f;
    private static final String MIME_TYPE = "video/avc";
    private static final String TAG = "XiaomiAlgoEncoderAsync";
    private final int mDegree;
    private XiaomiAlgoEncodeBufferHolder mEncodeBufferHolder;
    private MediaCodec mEncoder;
    private int mEncoderNum;
    private boolean mFlagEncoderNum;
    private Handler mHandler;
    private final int mHeight;
    private Exception mInitException;
    private EncodeUpdateListener mListener;
    private int mSameEncoderFrame;
    private int mSameFrameTimes;
    private int mTrackIndex;
    private final int mWidth;
    private MediaMuxer mediaMuxer;

    public class CustomCallback extends MediaCodec.Callback {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoEncoderAsync) A[MD:(com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoEncoderAsync):void (m)] (LINE:1) call: com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoEncoderAsync.CustomCallback.<init>(com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoEncoderAsync):void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ CustomCallback(XiaomiAlgoEncoderAsync xiaomiAlgoEncoderAsync, int i10) {
            this();
        }

        @Override // android.media.MediaCodec.Callback
        @JacocoForceIgnore
        public void onError(@NonNull MediaCodec mediaCodec, @NonNull MediaCodec.CodecException codecException) {
            Log.d(XiaomiAlgoEncoderAsync.TAG, "onError", codecException);
            try {
                if (XiaomiAlgoEncoderAsync.this.mListener != null) {
                    XiaomiAlgoEncoderAsync.this.mListener.onError();
                }
            } catch (Exception e) {
                Log.d(XiaomiAlgoEncoderAsync.TAG, "onError exception", e);
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onInputBufferAvailable(@NonNull MediaCodec mediaCodec, int i10) {
            try {
                if (XiaomiAlgoEncoderAsync.this.mListener != null) {
                    XiaomiAlgoEncoderAsync.this.mListener.onInputBufferAvailable(XiaomiAlgoEncoderAsync.this.mEncodeBufferHolder);
                }
                if (XiaomiAlgoEncoderAsync.this.mEncodeBufferHolder.flag == 4 && XiaomiAlgoEncoderAsync.this.mEncodeBufferHolder.data != null) {
                    XiaomiAlgoEncoderAsync.this.mEncoder.queueInputBuffer(i10, 0, 0, 0L, XiaomiAlgoEncoderAsync.this.mEncodeBufferHolder.flag);
                    return;
                }
                if (XiaomiAlgoEncoderAsync.this.mEncodeBufferHolder.data == null) {
                    XiaomiAlgoEncoderAsync.this.mEncoder.queueInputBuffer(i10, 0, 0, 0L, 0);
                    return;
                }
                XiaomiAlgoEncoderAsync.this.mEncoderNum++;
                ByteBuffer inputBuffer = XiaomiAlgoEncoderAsync.this.mEncoder.getInputBuffer(i10);
                inputBuffer.clear();
                inputBuffer.put(XiaomiAlgoEncoderAsync.this.mEncodeBufferHolder.data);
                XiaomiAlgoEncoderAsync.this.mEncoder.queueInputBuffer(i10, 0, XiaomiAlgoEncoderAsync.this.mEncodeBufferHolder.data.length, XiaomiAlgoEncoderAsync.this.mEncodeBufferHolder.presentationTimeUs, XiaomiAlgoEncoderAsync.this.mEncodeBufferHolder.flag);
            } catch (Exception e) {
                Log.d(XiaomiAlgoEncoderAsync.TAG, "    onInputBufferAvailable exception = ", e);
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputBufferAvailable(@NonNull MediaCodec mediaCodec, int i10, @NonNull MediaCodec.BufferInfo bufferInfo) {
            try {
                ByteBuffer outputBuffer = XiaomiAlgoEncoderAsync.this.mEncoder.getOutputBuffer(i10);
                if (bufferInfo.size != 0) {
                    outputBuffer.position(bufferInfo.offset);
                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    XiaomiAlgoEncoderAsync.this.mediaMuxer.writeSampleData(XiaomiAlgoEncoderAsync.this.mTrackIndex, outputBuffer, bufferInfo);
                    XiaomiAlgoEncoderAsync.this.mEncoder.releaseOutputBuffer(i10, false);
                }
                if (XiaomiAlgoEncoderAsync.this.mListener != null && XiaomiAlgoEncoderAsync.this.mListener.getEndOfStreamFlag() && bufferInfo.size == 0) {
                    Log.i(XiaomiAlgoEncoderAsync.TAG, "info.flags  = " + bufferInfo.flags + "    getEndOfStreamFlag  = " + XiaomiAlgoEncoderAsync.this.mListener.getEndOfStreamFlag(), new Object[0]);
                    bufferInfo.flags = 4;
                }
                if ((bufferInfo.flags & 4) != 0 || XiaomiAlgoEncoderAsync.this.mEncoderNum > 425) {
                    Log.i(XiaomiAlgoEncoderAsync.TAG, "mEncoderNum end of stream reached", new Object[0]);
                    if (XiaomiAlgoEncoderAsync.this.mListener != null) {
                        XiaomiAlgoEncoderAsync.this.mListener.onEncodeEnd(true);
                    }
                }
            } catch (Exception e) {
                Log.d(XiaomiAlgoEncoderAsync.TAG, "onOutputBufferAvailable exception", e);
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputFormatChanged(@NonNull MediaCodec mediaCodec, @NonNull MediaFormat mediaFormat) {
            MediaFormat outputFormat = XiaomiAlgoEncoderAsync.this.mEncoder.getOutputFormat();
            XiaomiAlgoEncoderAsync xiaomiAlgoEncoderAsync = XiaomiAlgoEncoderAsync.this;
            xiaomiAlgoEncoderAsync.mTrackIndex = xiaomiAlgoEncoderAsync.mediaMuxer.addTrack(outputFormat);
            XiaomiAlgoEncoderAsync.this.mediaMuxer.start();
        }

        public void setEncoderFrameNum(int i10, @NonNull MediaCodec.BufferInfo bufferInfo) {
            if (XiaomiAlgoEncoderAsync.this.mSameEncoderFrame != i10) {
                XiaomiAlgoEncoderAsync.this.mSameFrameTimes = 0;
                XiaomiAlgoEncoderAsync.this.mSameEncoderFrame = i10;
                return;
            }
            XiaomiAlgoEncoderAsync.this.mSameFrameTimes++;
            if (XiaomiAlgoEncoderAsync.this.mSameFrameTimes % 4 == 0) {
                bufferInfo.flags = 4;
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private CustomCallback() {
        }
    }

    public interface EncodeUpdateListener {
        boolean getEndOfStreamFlag();

        void onEncodeEnd(boolean z4);

        void onError();

        void onInputBufferAvailable(XiaomiAlgoEncodeBufferHolder xiaomiAlgoEncodeBufferHolder);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public XiaomiAlgoEncoderAsync(int i10, int i11, int i12, String str, String str2) {
        this(i10, i11, i12, str, str2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stop$0() {
        EncodeUpdateListener encodeUpdateListener = this.mListener;
        if (encodeUpdateListener != null) {
            encodeUpdateListener.onEncodeEnd(false);
        }
    }

    public int getFrameRate() {
        return 30;
    }

    public void release() {
        MediaCodec mediaCodec = this.mEncoder;
        if (mediaCodec != null) {
            mediaCodec.stop();
            this.mEncoder.release();
            this.mEncoder = null;
        }
        MediaMuxer mediaMuxer = this.mediaMuxer;
        if (mediaMuxer != null) {
            try {
                mediaMuxer.stop();
            } catch (Exception e) {
                Log.w(TAG, e);
            }
            this.mediaMuxer.release();
            this.mediaMuxer = null;
        }
    }

    public void setListener(EncodeUpdateListener encodeUpdateListener) {
        this.mListener = encodeUpdateListener;
    }

    @JacocoForceIgnore
    public void start() throws Exception {
        Exception exc = this.mInitException;
        if (exc != null) {
            throw exc;
        }
        this.mEncoder.start();
    }

    @JacocoForceIgnore
    public void stop() {
        MediaCodec mediaCodec = this.mEncoder;
        if (mediaCodec != null) {
            mediaCodec.stop();
        }
        if (this.mListener != null) {
            Handler handler = this.mHandler;
            if (handler == null || handler.getLooper() == Looper.myLooper()) {
                this.mListener.onEncodeEnd(false);
                return;
            }
            this.mHandler.post(new E2(this, 22));
            Thread thread = this.mHandler.getLooper().getThread();
            if (thread.getState() == Thread.State.WAITING) {
                thread.interrupt();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XiaomiAlgoEncoderAsync(int i10, int i11, int i12, String str, String str2, Handler handler) {
        this.mTrackIndex = -1;
        this.mEncodeBufferHolder = new XiaomiAlgoEncodeBufferHolder();
        int i13 = 0;
        this.mEncoderNum = 0;
        this.mFlagEncoderNum = false;
        this.mHandler = handler;
        this.mWidth = i10;
        this.mHeight = i11;
        this.mDegree = i12;
        str = TextUtils.isEmpty(str) ? "video/avc" : str;
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, i10, i11);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2135033992);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
        mediaFormatCreateVideoFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, i10 * i11 * 10);
        mediaFormatCreateVideoFormat.setFloat("i-frame-interval", 1.0f);
        try {
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(str);
            this.mEncoder = mediaCodecCreateEncoderByType;
            mediaCodecCreateEncoderByType.setCallback(new CustomCallback(this, i13), handler);
            this.mEncoder.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            MediaMuxer mediaMuxer = new MediaMuxer(str2, 0);
            this.mediaMuxer = mediaMuxer;
            mediaMuxer.setOrientationHint(i12);
        } catch (Exception e) {
            Log.d(TAG, W.d(e, "mEncoder.mInitException：      "), new Object[0]);
            this.mInitException = e;
        }
    }
}
