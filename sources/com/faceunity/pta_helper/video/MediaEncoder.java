package com.faceunity.pta_helper.video;

import android.media.MediaCodec;
import android.util.Log;
import androidx.work.WorkRequest;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MediaEncoder implements Runnable {
    private static final boolean DEBUG = false;
    private static final String TAG = "MediaEncoder";
    protected static final int TIMEOUT_USEC = 10000;
    protected long curentTime;
    protected long interval;
    protected boolean isEncode;
    protected MediaCodec.BufferInfo mBufferInfo;
    protected volatile boolean mIsCapturing;
    protected boolean mIsEOS;
    protected final MediaEncoderListener mListener;
    protected final Object mLock;
    protected MediaCodec mMediaCodec;
    protected boolean mMuxerStarted;
    private int mRequestDrain;
    protected volatile boolean mRequestStop;
    protected int mTrackIndex;
    protected final WeakReference<MediaMuxerWrapper> mWeakMuxer;
    protected long oldTime;
    protected long prevOutputPTSUs;
    protected TimeListener timeListener;

    public interface MediaEncoderListener {
        void onError(String str);

        void onPrepared(MediaEncoder mediaEncoder);

        void onStopped(MediaEncoder mediaEncoder);
    }

    public interface TimeListener {
        void onTime(long j10);
    }

    public MediaEncoder(MediaMuxerWrapper mediaMuxerWrapper, MediaEncoderListener mediaEncoderListener) {
        Object obj = new Object();
        this.mLock = obj;
        this.prevOutputPTSUs = 0L;
        this.curentTime = 0L;
        this.oldTime = 0L;
        this.isEncode = false;
        this.interval = 0L;
        if (mediaEncoderListener == null) {
            throw new NullPointerException("MediaDecoderListener is null");
        }
        if (mediaMuxerWrapper == null) {
            throw new NullPointerException("MediaExtractorWrapper is null");
        }
        this.mWeakMuxer = new WeakReference<>(mediaMuxerWrapper);
        mediaMuxerWrapper.addEncoder(this);
        this.mListener = mediaEncoderListener;
        synchronized (obj) {
            this.mBufferInfo = new MediaCodec.BufferInfo();
            new Thread(this, getClass().getSimpleName()).start();
            try {
                obj.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void drain() {
        try {
            MediaCodec mediaCodec = this.mMediaCodec;
            if (mediaCodec == null) {
                return;
            }
            ByteBuffer[] outputBuffers = mediaCodec.getOutputBuffers();
            MediaMuxerWrapper mediaMuxerWrapper = this.mWeakMuxer.get();
            if (mediaMuxerWrapper == null) {
                return;
            }
            int i10 = 0;
            while (this.mIsCapturing) {
                int iDequeueOutputBuffer = this.mMediaCodec.dequeueOutputBuffer(this.mBufferInfo, WorkRequest.MIN_BACKOFF_MILLIS);
                if (iDequeueOutputBuffer == -1) {
                    if (!this.mIsEOS && (i10 = i10 + 1) > 5) {
                        return;
                    }
                } else if (iDequeueOutputBuffer == -3) {
                    outputBuffers = this.mMediaCodec.getOutputBuffers();
                } else if (iDequeueOutputBuffer == -2) {
                    if (this.mMuxerStarted) {
                        throw new RuntimeException("format changed twice");
                    }
                    this.mTrackIndex = mediaMuxerWrapper.addTrack(this.mMediaCodec.getOutputFormat());
                    this.mMuxerStarted = true;
                    if (mediaMuxerWrapper.start()) {
                        continue;
                    } else {
                        synchronized (mediaMuxerWrapper) {
                            while (!mediaMuxerWrapper.isStarted()) {
                                try {
                                    mediaMuxerWrapper.wait(100L);
                                } catch (InterruptedException unused) {
                                    return;
                                }
                            }
                        }
                    }
                } else if (iDequeueOutputBuffer >= 0) {
                    ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                    if (byteBuffer == null) {
                        throw new RuntimeException("encoderOutputBuffer " + iDequeueOutputBuffer + " was null");
                    }
                    MediaCodec.BufferInfo bufferInfo = this.mBufferInfo;
                    if ((bufferInfo.flags & 2) != 0) {
                        bufferInfo.size = 0;
                    }
                    if (bufferInfo.size != 0) {
                        if (!this.mMuxerStarted) {
                            throw new RuntimeException("drain:muxer hasn't started");
                        }
                        bufferInfo.presentationTimeUs = getPTSUs();
                        mediaMuxerWrapper.writeSampleData(this.mTrackIndex, byteBuffer, this.mBufferInfo);
                        this.prevOutputPTSUs = this.mBufferInfo.presentationTimeUs;
                        i10 = 0;
                    }
                    this.mMediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    if ((this.mBufferInfo.flags & 4) != 0) {
                        this.mIsCapturing = false;
                        return;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void encode(ByteBuffer byteBuffer, int i10, long j10) {
        if (this.mIsCapturing) {
            ByteBuffer[] inputBuffers = this.mMediaCodec.getInputBuffers();
            while (this.mIsCapturing) {
                int iDequeueInputBuffer = this.mMediaCodec.dequeueInputBuffer(WorkRequest.MIN_BACKOFF_MILLIS);
                if (iDequeueInputBuffer >= 0) {
                    ByteBuffer byteBuffer2 = inputBuffers[iDequeueInputBuffer];
                    byteBuffer2.clear();
                    if (byteBuffer != null) {
                        byteBuffer2.put(byteBuffer);
                    }
                    if (i10 > 0) {
                        this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, i10, j10, 0);
                        return;
                    } else {
                        this.mIsEOS = true;
                        this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, 0, j10, 4);
                        return;
                    }
                }
            }
        }
    }

    public boolean frameAvailableSoon() {
        synchronized (this.mLock) {
            try {
                if (this.mIsCapturing && !this.mRequestStop) {
                    this.mRequestDrain++;
                    this.mLock.notifyAll();
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    public String getOutputPath() {
        MediaMuxerWrapper mediaMuxerWrapper = this.mWeakMuxer.get();
        if (mediaMuxerWrapper != null) {
            return mediaMuxerWrapper.getOutputPath();
        }
        return null;
    }

    public long getPTSUs() {
        if (this.interval != 0 && !this.isEncode) {
            long j10 = this.curentTime;
            if (j10 != 0) {
                return j10;
            }
        }
        this.oldTime = this.curentTime;
        long jNanoTime = System.nanoTime() / 1000;
        long j11 = this.prevOutputPTSUs;
        if (jNanoTime < j11) {
            jNanoTime += j11 - jNanoTime;
        }
        long j12 = this.oldTime;
        if (j12 != 0) {
            long j13 = this.interval;
            if (j13 != 0) {
                jNanoTime = j12 + j13;
            }
        }
        this.isEncode = false;
        this.curentTime = jNanoTime;
        return jNanoTime;
    }

    public abstract void prepare() throws IOException;

    public void release() {
        this.mIsCapturing = false;
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
                this.mMediaCodec.release();
                this.mMediaCodec = null;
            } catch (Exception e) {
                Log.e(TAG, "failed releasing MediaCodec", e);
            }
        }
        if (this.mMuxerStarted) {
            WeakReference<MediaMuxerWrapper> weakReference = this.mWeakMuxer;
            MediaMuxerWrapper mediaMuxerWrapper = weakReference != null ? weakReference.get() : null;
            if (mediaMuxerWrapper != null) {
                try {
                    mediaMuxerWrapper.stop();
                } catch (Exception e2) {
                    if (this.mListener != null) {
                        this.mListener.onError(e2.getMessage());
                    }
                    Log.e(TAG, "failed stopping muxer", e2);
                }
            }
        }
        this.mBufferInfo = null;
        try {
            this.mListener.onStopped(this);
        } catch (Exception e4) {
            Log.e(TAG, "failed onStopped", e4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean z4;
        boolean z7;
        synchronized (this.mLock) {
            this.mRequestStop = false;
            this.mRequestDrain = 0;
            this.mLock.notify();
        }
        while (true) {
            synchronized (this.mLock) {
                try {
                    z4 = this.mRequestStop;
                    int i10 = this.mRequestDrain;
                    z7 = i10 > 0;
                    if (z7) {
                        this.mRequestDrain = i10 - 1;
                    }
                } finally {
                }
            }
            if (z4) {
                break;
            }
            if (z7) {
                drain();
            } else {
                synchronized (this.mLock) {
                    try {
                        try {
                            this.mLock.wait();
                        } catch (InterruptedException unused) {
                            synchronized (this.mLock) {
                            }
                        }
                    } finally {
                    }
                }
            }
            synchronized (this.mLock) {
                this.mRequestStop = true;
                this.mIsCapturing = false;
            }
            return;
        }
        drain();
        signalEndOfInputStream();
        drain();
        release();
        synchronized (this.mLock) {
        }
    }

    public void setInterval(long j10) {
        this.interval = j10;
    }

    public void setListener(TimeListener timeListener) {
        this.timeListener = timeListener;
    }

    public void signalEndOfInputStream() {
        this.isEncode = true;
        encode(null, 0, getPTSUs());
    }

    public void startRecording() {
        synchronized (this.mLock) {
            this.mIsCapturing = true;
            this.mRequestStop = false;
            this.mLock.notifyAll();
        }
    }

    public void stopRecording() {
        synchronized (this.mLock) {
            try {
                if (this.mIsCapturing && !this.mRequestStop) {
                    this.mRequestStop = true;
                    this.mLock.notifyAll();
                }
            } finally {
            }
        }
    }
}
