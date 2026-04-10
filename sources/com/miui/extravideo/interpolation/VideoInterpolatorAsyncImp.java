package com.miui.extravideo.interpolation;

import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.animation.LinearInterpolator;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.miui.extravideo.common.MediaColorConvertUtils;
import com.miui.extravideo.common.MediaDecoderAsync;
import com.miui.extravideo.common.MediaEncoderAsync;
import com.miui.extravideo.common.MediaParamsHolder;
import com.miui.extravideo.common.MediaUtils;
import com.miui.extravideo.watermark.WatermarkRenderPipeline;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import rj.c;

/* JADX INFO: loaded from: classes4.dex */
class VideoInterpolatorAsyncImp {
    private static final String DECODE_THREAD_NAME = "DecodeThread";
    private static final String ENCODE_THREAD_NAME = "EncodeThread";
    private static final int FRAME_RATE_NORMAL = 30;
    private static final int FRAME_SIZE_ANIMATION_DURING = 8;
    private static final int FRAME_SKIP_SIZE_ANIMATION_BEGIN = 16;
    private static final int INTERPOLATOR_ACCURACY = 1;
    private static final int MAX_BUFFER_SIZE = 15;
    private static final String TAG = "VideoInterpolatorAsyncImp";
    private static final int TOTAL_FRAME_SIZE = 300;
    private static Boolean bInitWatemarkPipeline = Boolean.FALSE;
    private boolean isDecoderNeededStop;
    private MediaCodecHandlerThread mDecodeThread;
    private MediaDecoderAsync mDecoder;
    private int mDegree;
    private final String mDstPath;
    private EncodeListener mEncodeListener;
    private MediaCodecHandlerThread mEncodeThread;
    private MediaEncoderAsync mEncoder;
    private int mFrameIndexBeginInterpolation;
    private int[] mFrameMapping;
    private int mFrameSizeInterpolation;
    private boolean mNeedDump;
    private int mOriginFPS;
    private int mOriginVideoTrack;
    private final BlockingQueue<EncodeBufferHolder> mQueue;
    private int mSkipSizeOrigin2Normal;
    private int mSkipSizeTarget2Normal;
    private int mSkipSizeTarget2Origin;
    private final String mSrcPath;
    private final boolean mSupportEditor;
    private final boolean mSupportWatermark;
    private int mTargetFPS;
    private WatermarkRenderPipeline mWatermarkPipeline;
    private File mYuvFile;

    public class DecodeUpdateListener implements MediaDecoderAsync.DecodeUpdateListener {
        private byte[] mEncodeBuffer;
        private final int mHeight;
        private final MediaInterpolator mMediaInterpolator;
        private MediaParamsHolder mMediaParamsHolder;
        private final int mWidth;
        private byte[] mYuvBuffer;
        private int mDecodeIndex = 0;
        private boolean mBeginInterpolator = false;
        private int mRepresentativeIndex = 0;

        public DecodeUpdateListener(MediaParamsHolder mediaParamsHolder) {
            this.mMediaParamsHolder = mediaParamsHolder;
            int i10 = mediaParamsHolder.videoWidth;
            this.mWidth = i10;
            int i11 = mediaParamsHolder.videoHeight;
            this.mHeight = i11;
            this.mMediaInterpolator = new MediaInterpolator(i10, i11, 1);
        }

        private void initEncodeBuffer(MediaCodec.BufferInfo bufferInfo) {
            byte[] bArr = this.mEncodeBuffer;
            if (bArr != null && bArr.length != bufferInfo.size) {
                this.mEncodeBuffer = null;
            }
            if (this.mEncodeBuffer == null) {
                this.mEncodeBuffer = new byte[bufferInfo.size];
            }
        }

        private void initYuvBuffer() {
            if (this.mYuvBuffer == null) {
                this.mYuvBuffer = new byte[((this.mWidth * this.mHeight) * 3) / 2];
            }
        }

        private void notifyEncodeStop() {
            VideoInterpolatorAsyncImp.this.mEncoder.stop();
            VideoInterpolatorAsyncImp.this.mQueue.clear();
        }

        private void release() {
            VideoInterpolatorAsyncImp.this.mDecoder.release();
            this.mMediaInterpolator.release();
            VideoInterpolatorAsyncImp.this.mDecodeThread.quitSafely();
        }

        @Override // com.miui.extravideo.common.MediaDecoderAsync.DecodeUpdateListener
        public boolean isEncoderStopped() {
            return VideoInterpolatorAsyncImp.this.isDecoderNeededStop;
        }

        @Override // com.miui.extravideo.common.MediaDecoderAsync.DecodeUpdateListener
        public void onDecodeBuffer(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) throws Throwable {
            initEncodeBuffer(bufferInfo);
            initYuvBuffer();
            byteBuffer.get(this.mEncodeBuffer);
            byteBuffer.clear();
            byte[] bArr = this.mEncodeBuffer;
            if (bArr.length > 0) {
                MediaColorConvertUtils.convertDecodeColorToEncode(bArr, this.mYuvBuffer, this.mMediaParamsHolder, VideoInterpolatorAsyncImp.this.mDecoder.getColorFormat());
                if (VideoInterpolatorAsyncImp.this.mNeedDump && VideoInterpolatorAsyncImp.this.mYuvFile != null) {
                    try {
                        if (!VideoInterpolatorAsyncImp.this.mYuvFile.exists()) {
                            VideoInterpolatorAsyncImp.this.mYuvFile.mkdir();
                        }
                        Locale locale = Locale.ENGLISH;
                        MediaUtils.dumpYuv(VideoInterpolatorAsyncImp.this.mYuvFile.getPath() + "/decode_out_" + this.mDecodeIndex + "_" + this.mWidth + "X" + this.mHeight + ".yuv", this.mYuvBuffer);
                    } catch (Exception e) {
                        Log.e(VideoInterpolatorAsyncImp.TAG, "Failed to write image", e);
                    }
                }
                if (this.mBeginInterpolator) {
                    this.mMediaInterpolator.configInterpolationSize(VideoInterpolatorAsyncImp.this.mFrameSizeInterpolation, this.mYuvBuffer);
                    while (this.mMediaInterpolator.hasNext()) {
                        this.mMediaInterpolator.nextByteBuffer(this.mYuvBuffer);
                        VideoInterpolatorAsyncImp videoInterpolatorAsyncImp = VideoInterpolatorAsyncImp.this;
                        videoInterpolatorAsyncImp.putBufferToQueue(this.mYuvBuffer, MediaUtils.computePresentationTime(this.mDecodeIndex, videoInterpolatorAsyncImp.mEncoder.getFrameRate()), this.mRepresentativeIndex);
                        this.mDecodeIndex++;
                        this.mRepresentativeIndex++;
                    }
                } else {
                    VideoInterpolatorAsyncImp videoInterpolatorAsyncImp2 = VideoInterpolatorAsyncImp.this;
                    videoInterpolatorAsyncImp2.putBufferToQueue(this.mYuvBuffer, MediaUtils.computePresentationTime(this.mDecodeIndex, videoInterpolatorAsyncImp2.mEncoder.getFrameRate()), this.mRepresentativeIndex);
                    int i10 = this.mDecodeIndex + 1;
                    this.mDecodeIndex = i10;
                    if (i10 >= VideoInterpolatorAsyncImp.this.mFrameIndexBeginInterpolation) {
                        this.mRepresentativeIndex += VideoInterpolatorAsyncImp.this.mSkipSizeTarget2Origin;
                    } else {
                        this.mRepresentativeIndex += VideoInterpolatorAsyncImp.this.mSkipSizeTarget2Normal;
                    }
                }
                if (this.mDecodeIndex == VideoInterpolatorAsyncImp.this.mFrameIndexBeginInterpolation - 1) {
                    this.mBeginInterpolator = true;
                }
            }
        }

        @Override // com.miui.extravideo.common.MediaDecoderAsync.DecodeUpdateListener
        public void onDecodeStop(boolean z4) {
            release();
            if (z4) {
                VideoInterpolatorAsyncImp.this.putEndFlagToQueue();
            }
        }

        @Override // com.miui.extravideo.common.MediaDecoderAsync.DecodeUpdateListener
        public void onError() {
            release();
            notifyEncodeStop();
            VideoInterpolatorAsyncImp.this.notifyTaskError();
        }

        @Override // com.miui.extravideo.common.MediaDecoderAsync.DecodeUpdateListener
        public void onFrameDecodeBegin(int i10, long j10) {
            if (i10 == VideoInterpolatorAsyncImp.this.mFrameIndexBeginInterpolation) {
                VideoInterpolatorAsyncImp.this.mDecoder.setSkipFrameTimes(1);
            }
        }

        @Override // com.miui.extravideo.common.MediaDecoderAsync.DecodeUpdateListener
        public void onOutputFormatChange(MediaFormat mediaFormat) {
            this.mMediaParamsHolder.setFormat(mediaFormat);
        }
    }

    public class EncodeUpdateListener implements MediaEncoderAsync.EncodeUpdateListener {
        private int mEncodeIndex;
        private boolean mIsEnd;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private EncodeUpdateListener() {
            this.mIsEnd = false;
            this.mEncodeIndex = 0;
        }

        private void configFrame(EncodeBufferHolder encodeBufferHolder, EncodeBufferHolder encodeBufferHolder2) {
            encodeBufferHolder.data = encodeBufferHolder2.data;
            encodeBufferHolder.presentationTimeUs = MediaUtils.computePresentationTime(this.mEncodeIndex, VideoInterpolatorAsyncImp.this.mEncoder.getFrameRate());
            encodeBufferHolder.flag = encodeBufferHolder2.flag;
        }

        private void notifyDecodeStop() {
            VideoInterpolatorAsyncImp.this.mDecoder.stop();
            VideoInterpolatorAsyncImp.this.mQueue.clear();
        }

        private void release() {
            VideoInterpolatorAsyncImp.this.mEncoder.release();
            VideoInterpolatorAsyncImp.this.mEncodeThread.quitSafely();
            VideoInterpolatorAsyncImp.this.mQueue.clear();
        }

        @Override // com.miui.extravideo.common.MediaEncoderAsync.EncodeUpdateListener
        public void onEncodeEnd(boolean z4) {
            release();
            if (z4) {
                VideoInterpolatorAsyncImp.this.notifyTaskFinish();
            } else {
                VideoInterpolatorAsyncImp.this.deleteBadFile();
            }
        }

        @Override // com.miui.extravideo.common.MediaEncoderAsync.EncodeUpdateListener
        public void onError() {
            release();
            notifyDecodeStop();
            VideoInterpolatorAsyncImp.this.deleteBadFile();
            VideoInterpolatorAsyncImp.this.notifyTaskError();
        }

        @Override // com.miui.extravideo.common.MediaEncoderAsync.EncodeUpdateListener
        public void onInputBufferAvailable(EncodeBufferHolder encodeBufferHolder) throws Throwable {
            EncodeBufferHolder bufferFromQueue = !this.mIsEnd ? VideoInterpolatorAsyncImp.this.getBufferFromQueue() : null;
            if (bufferFromQueue == null) {
                encodeBufferHolder.flag = 0;
                encodeBufferHolder.data = null;
                return;
            }
            int i10 = bufferFromQueue.flag;
            if (i10 == 4) {
                encodeBufferHolder.flag = i10;
                this.mIsEnd = true;
                return;
            }
            if (this.mEncodeIndex >= 300) {
                encodeBufferHolder.flag = 4;
                this.mIsEnd = true;
                return;
            }
            if (VideoInterpolatorAsyncImp.this.mFrameMapping[this.mEncodeIndex] != bufferFromQueue.representativeIndex) {
                encodeBufferHolder.flag = 0;
                encodeBufferHolder.data = null;
                return;
            }
            configFrame(encodeBufferHolder, bufferFromQueue);
            this.mEncodeIndex++;
            if (!VideoInterpolatorAsyncImp.this.mNeedDump || VideoInterpolatorAsyncImp.this.mYuvFile == null) {
                return;
            }
            try {
                if (!VideoInterpolatorAsyncImp.this.mYuvFile.exists()) {
                    VideoInterpolatorAsyncImp.this.mYuvFile.mkdir();
                }
                MediaParamsHolder mediaParamsHolder = VideoInterpolatorAsyncImp.this.mDecoder.getMediaParamsHolder();
                if (mediaParamsHolder != null) {
                    Locale locale = Locale.ENGLISH;
                    MediaUtils.dumpYuv(VideoInterpolatorAsyncImp.this.mYuvFile.getPath() + "/encode_in_" + this.mEncodeIndex + "_" + mediaParamsHolder.videoWidth + "X" + mediaParamsHolder.videoHeight + ".yuv", bufferFromQueue.data);
                }
            } catch (Exception e) {
                Log.e(VideoInterpolatorAsyncImp.TAG, "Failed to write image", e);
            }
        }

        @Override // com.miui.extravideo.common.MediaEncoderAsync.EncodeUpdateListener
        public void setDecoderStop(boolean z4) {
            VideoInterpolatorAsyncImp.this.isDecoderNeededStop = z4;
        }
    }

    public static class MediaCodecHandlerThread extends HandlerThread {
        private Handler mHandler;

        public MediaCodecHandlerThread(String str) {
            super(str, -19);
            start();
            this.mHandler = new Handler(getLooper());
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            Log.d(getName(), "thread exit", new Object[0]);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VideoInterpolatorAsyncImp(int i10, int i11, String str, String str2, Bitmap bitmap, float[] fArr, boolean z4, boolean z7) {
        this(i10, i11, str, str2, bitmap, fArr, z4);
        this.mNeedDump = z7;
        if (z7) {
            this.mYuvFile = new File("sdcard/Android/data/com.android.camera/files/DumpYuv/");
        }
    }

    private void addMetaData() {
        int i10;
        try {
            c cVarA = c.a(new File(this.mDstPath));
            Map<String, org.jcodec.containers.mp4.boxes.c> map = cVarA.f28080a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            map.put("com.xiaomi.capture_framerate", org.jcodec.containers.mp4.boxes.c.a(this.mTargetFPS));
            if (this.mSupportEditor && (i10 = this.mOriginVideoTrack) != -1) {
                map.put("com.xiaomi.capture_origin_track", org.jcodec.containers.mp4.boxes.c.a(i10));
            }
            cVarA.b();
            Log.d("jcodec", "cost: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        } catch (Exception e) {
            Log.w("jcodec", "error \n", e);
        }
    }

    private void addOriginVideoToTrack() throws Exception {
        if (this.mSupportEditor) {
            File file = new File(this.mDstPath);
            File file2 = new File(file.getParent(), ".tempResult");
            file2.delete();
            file.renameTo(file2);
            int iMixVideo = MediaUtils.mixVideo(file.getAbsolutePath(), file2.getAbsolutePath(), this.mSrcPath, this.mDegree);
            this.mOriginVideoTrack = iMixVideo;
            if (iMixVideo != -1) {
                file2.delete();
            } else {
                file.delete();
                file2.renameTo(file);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteBadFile() {
        File file = new File(this.mDstPath);
        if (file.exists()) {
            file.delete();
        }
    }

    private int getAddIndexByFrame(int i10) {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        int i11 = this.mFrameIndexBeginInterpolation;
        if (i10 < i11) {
            return this.mSkipSizeTarget2Normal;
        }
        if (i10 < i11 + 8) {
            return Math.round((1.0f - linearInterpolator.getInterpolation((i10 - i11) / 8.0f)) * 15.0f) + 1;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EncodeBufferHolder getBufferFromQueue() {
        try {
            return this.mQueue.take();
        } catch (InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void initMapping() {
        for (int i10 = 0; i10 < this.mFrameMapping.length; i10++) {
            int addIndexByFrame = getAddIndexByFrame(i10);
            if (i10 < 1) {
                this.mFrameMapping[i10] = 0;
            } else {
                int[] iArr = this.mFrameMapping;
                iArr[i10] = iArr[i10 - 1] + addIndexByFrame;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyTaskError() {
        EncodeListener encodeListener = this.mEncodeListener;
        if (encodeListener != null) {
            encodeListener.onError();
            this.mEncodeListener = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyTaskFinish() {
        try {
            addOriginVideoToTrack();
            addMetaData();
            EncodeListener encodeListener = this.mEncodeListener;
            if (encodeListener != null) {
                encodeListener.onEncodeFinish();
                this.mEncodeListener = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (this.mEncodeListener != null) {
                this.mEncodeListener.onError();
                this.mEncodeListener = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void putBufferToQueue(byte[] bArr, long j10, int i10) {
        WatermarkRenderPipeline watermarkRenderPipeline;
        if (this.mSupportWatermark && (watermarkRenderPipeline = this.mWatermarkPipeline) != null) {
            watermarkRenderPipeline.process(bArr);
        }
        EncodeBufferHolder encodeBufferHolder = new EncodeBufferHolder();
        encodeBufferHolder.data = Arrays.copyOf(bArr, bArr.length);
        encodeBufferHolder.flag = 0;
        encodeBufferHolder.presentationTimeUs = j10;
        encodeBufferHolder.representativeIndex = i10;
        try {
            this.mQueue.put(encodeBufferHolder);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void putEndFlagToQueue() {
        EncodeBufferHolder encodeBufferHolder = new EncodeBufferHolder();
        encodeBufferHolder.flag = 4;
        try {
            this.mQueue.put(encodeBufferHolder);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void doDecodeAndEncode() {
        Log.d(TAG, "doDecodeAndEncode FRAME_SKIP_SIZE_ORIGIN_SPEED_TO_NORMAL=" + this.mSkipSizeOrigin2Normal, new Object[0]);
        this.mDecoder.setSkipFrameTimes(this.mSkipSizeOrigin2Normal);
        try {
            this.mDecoder.start();
            this.mEncoder.start();
        } catch (Exception e) {
            e.printStackTrace();
            if (this.mEncodeListener != null) {
                this.mDecodeThread.mHandler.post(new Runnable() { // from class: com.miui.extravideo.interpolation.VideoInterpolatorAsyncImp.1
                    @Override // java.lang.Runnable
                    public void run() {
                        VideoInterpolatorAsyncImp.this.notifyTaskError();
                    }
                });
            }
            this.mEncodeThread.quitSafely();
            this.mDecodeThread.quitSafely();
        }
    }

    public void setEncodeListener(EncodeListener encodeListener) {
        this.mEncodeListener = encodeListener;
    }

    public VideoInterpolatorAsyncImp(int i10, int i11, String str, String str2, Bitmap bitmap, float[] fArr, boolean z4) {
        this.mTargetFPS = 960;
        this.mOriginFPS = PsExtractor.VIDEO_STREAM_MASK;
        this.mSkipSizeTarget2Normal = 960 / 30;
        int i12 = 960 / PsExtractor.VIDEO_STREAM_MASK;
        this.mSkipSizeTarget2Origin = i12;
        this.mSkipSizeOrigin2Normal = PsExtractor.VIDEO_STREAM_MASK / 30;
        this.mFrameSizeInterpolation = i12;
        this.mFrameIndexBeginInterpolation = 45;
        this.mQueue = new LinkedBlockingQueue(15);
        this.mFrameMapping = new int[300];
        this.mNeedDump = false;
        this.mYuvFile = null;
        this.mOriginFPS = i10;
        this.mTargetFPS = i11;
        this.mSkipSizeTarget2Normal = i11 / 30;
        int i13 = i11 / i10;
        this.mSkipSizeTarget2Origin = i13;
        this.mSkipSizeOrigin2Normal = i10 / 30;
        this.mFrameSizeInterpolation = i13;
        if (i11 != 480) {
            this.mFrameIndexBeginInterpolation = 45;
        } else {
            this.mFrameIndexBeginInterpolation = 36;
        }
        boolean z7 = bitmap != null;
        this.mSupportWatermark = z7;
        this.mSupportEditor = z4;
        this.mDstPath = str2;
        this.mSrcPath = str;
        this.mDecodeThread = new MediaCodecHandlerThread(DECODE_THREAD_NAME);
        this.mEncodeThread = new MediaCodecHandlerThread(ENCODE_THREAD_NAME);
        MediaDecoderAsync mediaDecoderAsync = new MediaDecoderAsync(str, this.mDecodeThread.mHandler);
        this.mDecoder = mediaDecoderAsync;
        MediaParamsHolder mediaParamsHolder = mediaDecoderAsync.getMediaParamsHolder();
        int i14 = mediaParamsHolder.videoDegree;
        this.mDegree = i14;
        this.mEncoder = new MediaEncoderAsync(mediaParamsHolder.videoWidth, mediaParamsHolder.videoHeight, i14, mediaParamsHolder.mimeType, str2, this.mEncodeThread.mHandler);
        this.mDecoder.setListener(new DecodeUpdateListener(mediaParamsHolder));
        this.mEncoder.setListener(new EncodeUpdateListener());
        if (z7) {
            WatermarkRenderPipeline watermarkRenderPipeline = new WatermarkRenderPipeline();
            this.mWatermarkPipeline = watermarkRenderPipeline;
            watermarkRenderPipeline.init(mediaParamsHolder.videoWidth, mediaParamsHolder.videoHeight, bitmap, fArr, mediaParamsHolder.videoDegree);
        }
        initMapping();
    }

    public VideoInterpolatorAsyncImp(String str, String str2, Bitmap bitmap, float[] fArr, boolean z4) {
        this.mTargetFPS = 960;
        this.mOriginFPS = PsExtractor.VIDEO_STREAM_MASK;
        this.mSkipSizeTarget2Normal = 960 / 30;
        int i10 = 960 / PsExtractor.VIDEO_STREAM_MASK;
        this.mSkipSizeTarget2Origin = i10;
        this.mSkipSizeOrigin2Normal = PsExtractor.VIDEO_STREAM_MASK / 30;
        this.mFrameSizeInterpolation = i10;
        this.mFrameIndexBeginInterpolation = 45;
        this.mQueue = new LinkedBlockingQueue(15);
        this.mFrameMapping = new int[300];
        this.mNeedDump = false;
        this.mYuvFile = null;
        boolean z7 = bitmap != null;
        this.mSupportWatermark = z7;
        this.mSupportEditor = z4;
        this.mDstPath = str2;
        this.mSrcPath = str;
        this.mDecodeThread = new MediaCodecHandlerThread(DECODE_THREAD_NAME);
        this.mEncodeThread = new MediaCodecHandlerThread(ENCODE_THREAD_NAME);
        MediaDecoderAsync mediaDecoderAsync = new MediaDecoderAsync(str, this.mDecodeThread.mHandler);
        this.mDecoder = mediaDecoderAsync;
        MediaParamsHolder mediaParamsHolder = mediaDecoderAsync.getMediaParamsHolder();
        int i11 = mediaParamsHolder.videoDegree;
        this.mDegree = i11;
        this.mEncoder = new MediaEncoderAsync(mediaParamsHolder.videoWidth, mediaParamsHolder.videoHeight, i11, mediaParamsHolder.mimeType, str2, this.mEncodeThread.mHandler);
        this.mDecoder.setListener(new DecodeUpdateListener(mediaParamsHolder));
        this.mEncoder.setListener(new EncodeUpdateListener());
        if (z7) {
            WatermarkRenderPipeline watermarkRenderPipeline = new WatermarkRenderPipeline();
            this.mWatermarkPipeline = watermarkRenderPipeline;
            watermarkRenderPipeline.init(mediaParamsHolder.videoWidth, mediaParamsHolder.videoHeight, bitmap, fArr, mediaParamsHolder.videoDegree);
        }
        initMapping();
    }
}
