package com.miui.extravideo.common;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.miui.extravideo.interpolation.EncodeBufferHolder;
import com.xiaomi.onetrack.util.ab;
import java.lang.Thread;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes4.dex */
public class MediaEncoderAsync {
    private static final int FRAME_RATE = 30;
    private static final float I_FRAME_INTERVAL = 1.0f;
    private static final String MIME_TYPE = "video/avc";
    private static final String TAG = "MediaEncoderAsync";
    private final int mDegree;
    private EncodeBufferHolder mEncodeBufferHolder;
    private MediaCodec mEncoder;
    private Handler mHandler;
    private final int mHeight;
    private Exception mInitException;
    private EncodeUpdateListener mListener;
    private int mTrackIndex;
    private final int mWidth;
    private MediaMuxer mediaMuxer;

    public class CustomCallback extends MediaCodec.Callback {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private CustomCallback() {
        }

        @Override // android.media.MediaCodec.Callback
        public void onError(@NonNull MediaCodec mediaCodec, @NonNull MediaCodec.CodecException codecException) {
            Log.d(MediaEncoderAsync.TAG, "onError", codecException);
            try {
                if (MediaEncoderAsync.this.mListener != null) {
                    MediaEncoderAsync.this.mListener.onError();
                }
            } catch (Exception e) {
                Log.d(MediaEncoderAsync.TAG, "onError exception", e);
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onInputBufferAvailable(@NonNull MediaCodec mediaCodec, int i10) {
            try {
                if (MediaEncoderAsync.this.mListener != null) {
                    MediaEncoderAsync.this.mListener.onInputBufferAvailable(MediaEncoderAsync.this.mEncodeBufferHolder);
                }
                Log.d(MediaEncoderAsync.TAG, "onInputBufferAvailable", new Object[0]);
                if (MediaEncoderAsync.this.mEncodeBufferHolder.flag == 4) {
                    MediaEncoderAsync.this.mEncoder.queueInputBuffer(i10, 0, 0, 0L, 4);
                    return;
                }
                if (MediaEncoderAsync.this.mEncodeBufferHolder.data == null) {
                    MediaEncoderAsync.this.mEncoder.queueInputBuffer(i10, 0, 0, 0L, 0);
                    return;
                }
                ByteBuffer inputBuffer = MediaEncoderAsync.this.mEncoder.getInputBuffer(i10);
                inputBuffer.clear();
                inputBuffer.put(MediaEncoderAsync.this.mEncodeBufferHolder.data);
                MediaEncoderAsync.this.mEncoder.queueInputBuffer(i10, 0, MediaEncoderAsync.this.mEncodeBufferHolder.data.length, MediaEncoderAsync.this.mEncodeBufferHolder.presentationTimeUs, MediaEncoderAsync.this.mEncodeBufferHolder.flag);
            } catch (Exception e) {
                Log.d(MediaEncoderAsync.TAG, "onInputBufferAvailable exception", e);
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputBufferAvailable(@NonNull MediaCodec mediaCodec, int i10, @NonNull MediaCodec.BufferInfo bufferInfo) {
            try {
                ByteBuffer outputBuffer = MediaEncoderAsync.this.mEncoder.getOutputBuffer(i10);
                if (bufferInfo.size != 0) {
                    outputBuffer.position(bufferInfo.offset);
                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    Log.d(MediaEncoderAsync.TAG, "BufferInfo: " + bufferInfo.offset + ab.b + bufferInfo.size + ab.b + bufferInfo.presentationTimeUs, new Object[0]);
                    try {
                        MediaEncoderAsync.this.mediaMuxer.writeSampleData(MediaEncoderAsync.this.mTrackIndex, outputBuffer, bufferInfo);
                    } catch (Exception e) {
                        Log.i(MediaEncoderAsync.TAG, "Too many frames", e);
                    }
                    MediaEncoderAsync.this.mEncoder.releaseOutputBuffer(i10, false);
                }
                if ((bufferInfo.flags & 4) != 0) {
                    Log.i(MediaEncoderAsync.TAG, "end of stream reached", new Object[0]);
                    if (MediaEncoderAsync.this.mListener != null) {
                        MediaEncoderAsync.this.mListener.setDecoderStop(true);
                        MediaEncoderAsync.this.mListener.onEncodeEnd(true);
                    }
                }
            } catch (Exception e2) {
                Log.d(MediaEncoderAsync.TAG, "onOutputBufferAvailable exception", e2);
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputFormatChanged(@NonNull MediaCodec mediaCodec, @NonNull MediaFormat mediaFormat) {
            MediaFormat outputFormat = MediaEncoderAsync.this.mEncoder.getOutputFormat();
            MediaEncoderAsync mediaEncoderAsync = MediaEncoderAsync.this;
            mediaEncoderAsync.mTrackIndex = mediaEncoderAsync.mediaMuxer.addTrack(outputFormat);
            MediaEncoderAsync.this.mediaMuxer.start();
        }
    }

    public interface EncodeUpdateListener {
        void onEncodeEnd(boolean z4);

        void onError();

        void onInputBufferAvailable(EncodeBufferHolder encodeBufferHolder);

        void setDecoderStop(boolean z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MediaEncoderAsync(int i10, int i11, int i12, String str, String str2) {
        this(i10, i11, i12, str, str2, null);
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
            } catch (Exception unused) {
            }
            this.mediaMuxer.release();
            this.mediaMuxer = null;
        }
    }

    public void setListener(EncodeUpdateListener encodeUpdateListener) {
        this.mListener = encodeUpdateListener;
    }

    public void start() throws Exception {
        Exception exc = this.mInitException;
        if (exc != null) {
            throw exc;
        }
        this.mEncoder.start();
    }

    public void stop() {
        this.mEncoder.stop();
        if (this.mListener != null) {
            Handler handler = this.mHandler;
            if (handler == null || handler.getLooper() == Looper.myLooper()) {
                this.mListener.onEncodeEnd(false);
                return;
            }
            this.mHandler.post(new Runnable() { // from class: com.miui.extravideo.common.MediaEncoderAsync.1
                @Override // java.lang.Runnable
                public void run() {
                    if (MediaEncoderAsync.this.mListener != null) {
                        MediaEncoderAsync.this.mListener.onEncodeEnd(false);
                    }
                }
            });
            Thread thread = this.mHandler.getLooper().getThread();
            if (thread.getState() == Thread.State.WAITING) {
                thread.interrupt();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public MediaEncoderAsync(int i10, int i11, int i12, String str, String str2, Handler handler) {
        this.mTrackIndex = -1;
        this.mEncodeBufferHolder = new EncodeBufferHolder();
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
            mediaCodecCreateEncoderByType.setCallback(new CustomCallback(), handler);
            this.mEncoder.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            MediaMuxer mediaMuxer = new MediaMuxer(str2, 0);
            this.mediaMuxer = mediaMuxer;
            mediaMuxer.setOrientationHint(i12);
        } catch (Exception e) {
            this.mInitException = e;
        }
    }
}
