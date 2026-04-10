package com.miui.extravideo.common;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes4.dex */
public class MediaDecoderAsync {
    private static final String TAG = "MediaDecoderAsync";
    private int mColorFormat;
    private int mDecodeFrameIndex;
    private MediaCodec mDecoder;
    private Handler mHandler;
    private Exception mInitException;
    private DecodeUpdateListener mListener;
    private final MediaExtractor mMediaExtractor;
    private final MediaParamsHolder mMediaParamsHolder;
    private int mSkipFrameTimes;
    private final String mTargetFile;

    public class CustomCallback extends MediaCodec.Callback {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private CustomCallback() {
        }

        @Override // android.media.MediaCodec.Callback
        public void onError(@NonNull MediaCodec mediaCodec, @NonNull MediaCodec.CodecException codecException) {
            Log.d(MediaDecoderAsync.TAG, "onError", codecException);
            if (MediaDecoderAsync.this.mListener != null) {
                MediaDecoderAsync.this.mListener.onError();
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onInputBufferAvailable(@NonNull MediaCodec mediaCodec, int i10) {
            try {
                int sampleData = MediaDecoderAsync.this.mMediaExtractor.readSampleData(mediaCodec.getInputBuffer(i10), 0);
                long sampleTime = MediaDecoderAsync.this.mMediaExtractor.getSampleTime();
                MediaDecoderAsync.access$208(MediaDecoderAsync.this);
                Log.d(MediaDecoderAsync.TAG, String.format("input  decode index : %d time : %d simple size : %d", Integer.valueOf(MediaDecoderAsync.this.mDecodeFrameIndex), Long.valueOf(sampleTime), Integer.valueOf(sampleData)), new Object[0]);
                if (MediaDecoderAsync.this.mListener != null) {
                    MediaDecoderAsync.this.mListener.onFrameDecodeBegin(MediaDecoderAsync.this.mDecodeFrameIndex, sampleTime);
                }
                if (sampleData < 0) {
                    mediaCodec.queueInputBuffer(i10, 0, 0, 0L, 4);
                    return;
                }
                mediaCodec.queueInputBuffer(i10, 0, sampleData, sampleTime, 0);
                for (int i11 = 0; i11 < MediaDecoderAsync.this.mSkipFrameTimes; i11++) {
                    MediaDecoderAsync.this.mMediaExtractor.advance();
                }
            } catch (Exception e) {
                Log.d(MediaDecoderAsync.TAG, "onInputBufferAvailable exception", e);
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputBufferAvailable(@NonNull MediaCodec mediaCodec, int i10, @NonNull MediaCodec.BufferInfo bufferInfo) {
            try {
                boolean z4 = (bufferInfo.flags & 4) != 0;
                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i10);
                if (z4) {
                    if (MediaDecoderAsync.this.mListener != null) {
                        MediaDecoderAsync.this.mListener.onDecodeStop(true);
                        Log.d(MediaDecoderAsync.TAG, "OutputBuffer BUFFER_FLAG_END_OF_STREAM", new Object[0]);
                        return;
                    }
                    return;
                }
                if (MediaDecoderAsync.this.mListener != null) {
                    MediaDecoderAsync.this.mListener.onDecodeBuffer(outputBuffer, bufferInfo);
                    Log.d(MediaDecoderAsync.TAG, String.format("output decode presentation time : %d", Long.valueOf(bufferInfo.presentationTimeUs)), new Object[0]);
                    outputBuffer.clear();
                    mediaCodec.releaseOutputBuffer(i10, false);
                }
                if (MediaDecoderAsync.this.mListener == null || !MediaDecoderAsync.this.mListener.isEncoderStopped()) {
                    return;
                }
                MediaDecoderAsync.this.mListener.onDecodeStop(true);
                Log.d(MediaDecoderAsync.TAG, " Enough Decode frames BUFFER_FLAG_END_OF_STREAM", new Object[0]);
            } catch (Exception e) {
                Log.d(MediaDecoderAsync.TAG, "onOutputBufferAvailable exception", e);
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputFormatChanged(@NonNull MediaCodec mediaCodec, @NonNull MediaFormat mediaFormat) {
            Log.d(MediaDecoderAsync.TAG, "onOutputFormatChanged : " + mediaFormat, new Object[0]);
            if (Build.VERSION.SDK_INT > 30) {
                MediaDecoderAsync.this.setColorFormat(mediaFormat.getInteger("color-format"));
            }
            if (MediaDecoderAsync.this.mListener != null) {
                MediaDecoderAsync.this.mListener.onOutputFormatChange(mediaFormat);
            }
        }
    }

    public interface DecodeUpdateListener {
        boolean isEncoderStopped();

        void onDecodeBuffer(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo);

        void onDecodeStop(boolean z4);

        void onError();

        void onFrameDecodeBegin(int i10, long j10);

        void onOutputFormatChange(MediaFormat mediaFormat);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MediaDecoderAsync(String str) {
        this(str, null);
    }

    public static /* synthetic */ int access$208(MediaDecoderAsync mediaDecoderAsync) {
        int i10 = mediaDecoderAsync.mDecodeFrameIndex;
        mediaDecoderAsync.mDecodeFrameIndex = i10 + 1;
        return i10;
    }

    private static final int getInteger(MediaFormat mediaFormat, String str, int i10) {
        try {
            return mediaFormat.getInteger(str);
        } catch (ClassCastException | NullPointerException unused) {
            return i10;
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

    public void setColorFormat(int i10) {
        this.mColorFormat = i10;
    }

    public void setListener(DecodeUpdateListener decodeUpdateListener) {
        this.mListener = decodeUpdateListener;
    }

    public void setSkipFrameTimes(int i10) {
        this.mSkipFrameTimes = i10;
    }

    public void start() throws Exception {
        Exception exc = this.mInitException;
        if (exc != null) {
            throw exc;
        }
        this.mDecoder.start();
    }

    public void stop() {
        this.mDecoder.stop();
        if (this.mListener != null) {
            Handler handler = this.mHandler;
            if (handler == null || handler.getLooper() == Looper.myLooper()) {
                this.mListener.onDecodeStop(false);
            } else {
                this.mHandler.post(new Runnable() { // from class: com.miui.extravideo.common.MediaDecoderAsync.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (MediaDecoderAsync.this.mListener != null) {
                            MediaDecoderAsync.this.mListener.onDecodeStop(false);
                        }
                    }
                });
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public MediaDecoderAsync(String str, Handler handler) {
        this.mSkipFrameTimes = 1;
        this.mDecodeFrameIndex = 0;
        this.mColorFormat = 21;
        this.mHandler = handler;
        this.mTargetFile = str;
        this.mMediaParamsHolder = new MediaParamsHolder();
        MediaExtractor mediaExtractor = new MediaExtractor();
        this.mMediaExtractor = mediaExtractor;
        try {
            mediaExtractor.setDataSource(str);
            for (int i10 = 0; i10 < this.mMediaExtractor.getTrackCount(); i10++) {
                MediaFormat trackFormat = this.mMediaExtractor.getTrackFormat(i10);
                String string = trackFormat.getString(IMediaFormat.KEY_MIME);
                if (string.startsWith("video/")) {
                    this.mMediaParamsHolder.videoWidth = trackFormat.getInteger("width");
                    this.mMediaParamsHolder.videoHeight = trackFormat.getInteger("height");
                    this.mMediaParamsHolder.videoDegree = getInteger(trackFormat, "rotation-degrees", 0);
                    this.mMediaParamsHolder.mimeType = string;
                    this.mMediaExtractor.selectTrack(i10);
                    MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string);
                    this.mDecoder = mediaCodecCreateDecoderByType;
                    mediaCodecCreateDecoderByType.setCallback(new CustomCallback(), handler);
                    this.mDecoder.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                    return;
                }
            }
        } catch (Exception e) {
            this.mInitException = e;
        }
    }
}
