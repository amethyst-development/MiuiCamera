package com.miui.extravideo.common;

import A.C0594m2;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import androidx.work.WorkRequest;
import com.android.camera.log.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes4.dex */
public final class VideoPostProcessor {
    private static final int MIN_FRAME_INTERVAL = 10000;
    private static final String TAG = "VideoPostProcessor";

    private VideoPostProcessor() {
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Incorrect finally slice size: {[GOTO, INVOKE, INVOKE, INVOKE, INVOKE, CONST_STR, CONSTRUCTOR, INVOKE, NEW_ARRAY, CONST_STR, INVOKE, CONST] complete}, expected: {[GOTO, INVOKE, INVOKE, INVOKE, INVOKE] complete} */
    /* JADX WARN: Finally extract failed */
    public static boolean doRevertVideoSync(String str, String str2) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            int i10 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
            int i11 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            mediaMetadataRetriever.close();
            MediaExtractor mediaExtractor = new MediaExtractor();
            mediaExtractor.setDataSource(str);
            int iSelectTrack = selectTrack(mediaExtractor, false);
            MediaMuxer mediaMuxer = new MediaMuxer(str2, 0);
            mediaExtractor.selectTrack(iSelectTrack);
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(iSelectTrack);
            int iAddTrack = mediaMuxer.addTrack(trackFormat);
            mediaMuxer.setOrientationHint(i11);
            mediaMuxer.start();
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(trackFormat.getInteger("max-input-size"));
            mediaExtractor.seekTo((((long) i10) * 1000) + WorkRequest.MIN_BACKOFF_MILLIS, 0);
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            try {
                long sampleTime = mediaExtractor.getSampleTime();
                long j10 = -1;
                long j11 = 10000;
                long j12 = -1;
                long j13 = -1;
                while (j12 != sampleTime && j11 > 0) {
                    if (j13 == j10) {
                        j13 = sampleTime;
                    }
                    bufferInfo.presentationTimeUs = j13 - sampleTime;
                    bufferInfo.size = mediaExtractor.readSampleData(byteBufferAllocateDirect, 0);
                    bufferInfo.flags = mediaExtractor.getSampleFlags();
                    if (bufferInfo.size < 0) {
                        break;
                    }
                    mediaMuxer.writeSampleData(iAddTrack, byteBufferAllocateDirect, bufferInfo);
                    long j14 = sampleTime - WorkRequest.MIN_BACKOFF_MILLIS;
                    if (j14 > 0) {
                        mediaExtractor.seekTo(j14, 0);
                    }
                    j11 = j14;
                    j10 = -1;
                    long j15 = sampleTime;
                    sampleTime = mediaExtractor.getSampleTime();
                    j12 = j15;
                }
                mediaExtractor.release();
                mediaMuxer.release();
                Log.d(TAG, C0594m2.d(jCurrentTimeMillis, new StringBuilder("doRevertVideoSync success! cost:")), new Object[0]);
                return true;
            } catch (Throwable th2) {
                mediaExtractor.release();
                mediaMuxer.release();
                throw th2;
            }
        } finally {
        }
    }

    private static int selectTrack(MediaExtractor mediaExtractor, boolean z4) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i10 = 0; i10 < trackCount; i10++) {
            String string = mediaExtractor.getTrackFormat(i10).getString(IMediaFormat.KEY_MIME);
            if (z4) {
                if (string.startsWith("audio/")) {
                    return i10;
                }
            } else if (string.startsWith("video/")) {
                return i10;
            }
        }
        return -5;
    }
}
