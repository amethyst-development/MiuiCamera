package com.faceunity.pta_helper.video;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.util.Log;
import com.faceunity.pta_helper.video.MediaEncoder;
import java.io.IOException;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes2.dex */
public class MediaAudioFileEncoder extends MediaEncoder {
    private static final String AUDIO = "audio/";
    private static final boolean DEBUG = false;
    private static final String TAG = "MediaAudioFileEncoder";
    private String mFilepath;
    private ByteBuffer mInputBuffer;
    private MediaExtractor mMediaExtractor;

    public MediaAudioFileEncoder(MediaMuxerWrapper mediaMuxerWrapper, MediaEncoder.MediaEncoderListener mediaEncoderListener, String str) {
        super(mediaMuxerWrapper, mediaEncoderListener);
        this.mFilepath = str;
    }

    @Override // com.faceunity.pta_helper.video.MediaEncoder
    public void drain() {
    }

    @Override // com.faceunity.pta_helper.video.MediaEncoder
    public void prepare() throws IOException {
        this.mTrackIndex = -1;
        int i10 = 0;
        this.mIsEOS = false;
        this.mMuxerStarted = false;
        MediaExtractor mediaExtractor = new MediaExtractor();
        this.mMediaExtractor = mediaExtractor;
        mediaExtractor.setDataSource(this.mFilepath);
        MediaMuxerWrapper mediaMuxerWrapper = this.mWeakMuxer.get();
        Log.d(TAG, "getTrackCount: " + this.mMediaExtractor.getTrackCount());
        while (true) {
            if (i10 >= this.mMediaExtractor.getTrackCount()) {
                break;
            }
            MediaFormat trackFormat = this.mMediaExtractor.getTrackFormat(i10);
            if (trackFormat.getString(IMediaFormat.KEY_MIME).startsWith(AUDIO)) {
                this.mInputBuffer = ByteBuffer.allocate(512000);
                this.mMediaExtractor.selectTrack(i10);
                this.mTrackIndex = mediaMuxerWrapper.addTrack(trackFormat);
                break;
            }
            i10++;
        }
        MediaEncoder.MediaEncoderListener mediaEncoderListener = this.mListener;
        if (mediaEncoderListener != null) {
            try {
                mediaEncoderListener.onPrepared(this);
            } catch (Exception e) {
                Log.e(TAG, "prepare:", e);
            }
        }
    }

    @Override // com.faceunity.pta_helper.video.MediaEncoder
    public void release() {
        super.release();
        MediaExtractor mediaExtractor = this.mMediaExtractor;
        if (mediaExtractor != null) {
            mediaExtractor.release();
            this.mMediaExtractor = null;
        }
    }

    @Override // com.faceunity.pta_helper.video.MediaEncoder, java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis;
        boolean z4;
        synchronized (this.mLock) {
            this.mLock.notify();
        }
        MediaMuxerWrapper mediaMuxerWrapper = this.mWeakMuxer.get();
        if (!mediaMuxerWrapper.start()) {
            synchronized (mediaMuxerWrapper) {
                while (!mediaMuxerWrapper.isStarted()) {
                    try {
                        mediaMuxerWrapper.wait(100L);
                    } catch (InterruptedException e) {
                        Log.e(TAG, "start wait", e);
                    }
                }
            }
        }
        this.mMuxerStarted = true;
        long j10 = 0;
        boolean z7 = false;
        while (true) {
            int sampleData = this.mMediaExtractor.readSampleData(this.mInputBuffer, 0);
            long sampleTime = this.mMediaExtractor.getSampleTime();
            int sampleFlags = this.mMediaExtractor.getSampleFlags();
            if (!this.mMediaExtractor.advance() || sampleData <= 0) {
                break;
            }
            if (z7) {
                jCurrentTimeMillis = j10;
                z4 = z7;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
                z4 = true;
            }
            try {
                long jCurrentTimeMillis2 = (sampleTime / 1000) - (System.currentTimeMillis() - jCurrentTimeMillis);
                if (jCurrentTimeMillis2 > 0) {
                    Thread.sleep(jCurrentTimeMillis2);
                }
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            MediaEncoder.TimeListener timeListener = this.timeListener;
            if (timeListener != null) {
                timeListener.onTime(getPTSUs());
            }
            this.mBufferInfo.set(0, sampleData, getPTSUs(), sampleFlags);
            mediaMuxerWrapper.writeSampleData(this.mTrackIndex, this.mInputBuffer, this.mBufferInfo);
            this.prevOutputPTSUs = this.mBufferInfo.presentationTimeUs;
            z7 = z4;
            j10 = jCurrentTimeMillis;
        }
        release();
    }

    @Override // com.faceunity.pta_helper.video.MediaEncoder
    public void signalEndOfInputStream() {
    }
}
