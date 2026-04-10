package com.xiaomi.mediacodec;

import A.C0644w3;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.Surface;
import androidx.work.WorkRequest;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.Semaphore;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes6.dex */
public class MoviePlayer {
    private static final String TAG = "MoviePlayer";
    private static final boolean VERBOSE = false;
    private MediaFormat mAudioFromate;
    private MediaCodec.BufferInfo mBufferInfo;
    private long mDurationUs;
    private boolean mEndOfDecoder;
    FrameCallback mFrameCallback;
    private volatile boolean mIsPause;
    private volatile boolean mIsStopRequested;
    private volatile boolean mLoop;
    private int mMaxAudioSize;
    private int mMaxSize;
    private long mOutputFrames;
    private Surface mOutputSurface;
    private volatile int mSeekMode;
    private volatile long mSeekPosMS;
    private volatile boolean mSeeking;
    private File mSourceFile;
    private long mStartTime;
    private MediaFormat mVideoFromate;
    private int mVideoHeight;
    private volatile boolean mVideoOnly;
    private int mVideoWidth;
    private final Object mWaitEvent;
    private long mWrittenPresentationTimeUs;
    int maudioTrack;
    private final Semaphore semp;

    public interface FrameCallback {
        void loopReset();

        void onAudioFormat(MediaFormat mediaFormat);

        void onAudioFrame(MediaFrame mediaFrame);

        void onDecoderFinished();

        void onStreamDuration(long j10);

        void onVideoCrop(int i10, int i11, int i12, int i13, int i14, int i15);

        void onVideoFrame(int i10);

        void postRender();

        void preRender(long j10);
    }

    public class MediaFrame {
        public ByteBuffer buffer;
        public MediaCodec.BufferInfo info;

        public MediaFrame() {
        }
    }

    public static class PlayTask implements Runnable {
        private static final int MSG_PLAY_STOPPED = 0;
        private static final int MSG_PLAY_STOPPED_WITH_ERROR = 1;
        private boolean mDoLoop;
        private PlayerFeedback mFeedback;
        private MoviePlayer mPlayer;
        private Thread mThread;
        private final Object mStopLock = new Object();
        private boolean mStopped = false;
        private boolean mError = false;
        private LocalHandler mLocalHandler = new LocalHandler();

        public static class LocalHandler extends Handler {
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            private LocalHandler() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i10 = message.what;
                if (i10 == 0) {
                    ((PlayerFeedback) message.obj).playbackStopped(0);
                } else {
                    if (i10 != 1) {
                        throw new RuntimeException(C0644w3.i("Unknown msg ", i10));
                    }
                    ((PlayerFeedback) message.obj).playbackStopped(1);
                }
            }
        }

        public PlayTask(MoviePlayer moviePlayer, PlayerFeedback playerFeedback) {
            this.mPlayer = moviePlayer;
            this.mFeedback = playerFeedback;
        }

        public void execute() {
            Thread thread = new Thread(this, "Movie Player");
            this.mThread = thread;
            thread.start();
        }

        public void frameReceived() {
            this.mPlayer.frameReceived();
        }

        public void requestStop() {
            Logg.LogI("playtask requestStop! ");
            this.mPlayer.requestStop();
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:47:0x0004 */
        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: com.xiaomi.mediacodec.MoviePlayer$PlayTask */
        /* JADX DEBUG: Multi-variable search result rejected for r5v10, resolved type: com.xiaomi.mediacodec.MoviePlayer$PlayTask */
        /* JADX DEBUG: Multi-variable search result rejected for r5v14, resolved type: com.xiaomi.mediacodec.MoviePlayer$PlayTask */
        /* JADX DEBUG: Multi-variable search result rejected for r5v15, resolved type: com.xiaomi.mediacodec.MoviePlayer$PlayTask */
        /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: com.xiaomi.mediacodec.MoviePlayer$PlayTask */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            try {
                try {
                    this.mPlayer.play();
                    synchronized (this.mStopLock) {
                        this.mStopped = true;
                        this.mStopLock.notifyAll();
                    }
                } catch (Exception e) {
                    Logg.LogE("find exception at mPlayer run:" + e);
                    this.mError = true;
                    synchronized (this.mStopLock) {
                        this.mStopped = true;
                        this.mStopLock.notifyAll();
                        if (!this.mError) {
                        }
                    }
                }
                if (this.mError) {
                    LocalHandler localHandler = this.mLocalHandler;
                    Message messageObtainMessage = localHandler.obtainMessage(1, this.mFeedback);
                    localHandler.sendMessage(messageObtainMessage);
                    this = messageObtainMessage;
                } else {
                    LocalHandler localHandler2 = this.mLocalHandler;
                    Message messageObtainMessage2 = localHandler2.obtainMessage(0, this.mFeedback);
                    localHandler2.sendMessage(messageObtainMessage2);
                    this = messageObtainMessage2;
                }
            } catch (Throwable th2) {
                synchronized (this.mStopLock) {
                    this.mStopped = true;
                    this.mStopLock.notifyAll();
                    if (this.mError) {
                        LocalHandler localHandler3 = this.mLocalHandler;
                        localHandler3.sendMessage(localHandler3.obtainMessage(1, this.mFeedback));
                    } else {
                        LocalHandler localHandler4 = this.mLocalHandler;
                        localHandler4.sendMessage(localHandler4.obtainMessage(0, this.mFeedback));
                    }
                    throw th2;
                }
            }
        }

        public boolean seekTo(long j10, int i10) {
            return this.mPlayer.seekTo(j10, i10);
        }

        public void setLoopMode(boolean z4) {
            this.mDoLoop = z4;
            this.mPlayer.setLoopMode(z4);
        }

        public void waitForStop() {
            synchronized (this.mStopLock) {
                while (!this.mStopped) {
                    try {
                        this.mStopLock.wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }

    public interface PlayerFeedback {
        void playbackStopped(int i10);
    }

    public class SpeedControlCallback implements FrameCallback {
        private static final boolean CHECK_SLEEP_TIME = false;
        private static final long ONE_MILLION = 1000000;
        private static final String TAG = "SpeedControlCallback";
        private long mFixedFrameDurationUsec;
        private boolean mLoopReset;
        private long mPrevMonoUsec;
        private long mPrevPresentUsec;

        public SpeedControlCallback() {
        }

        @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
        public void loopReset() {
            this.mLoopReset = true;
        }

        @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
        public void onAudioFormat(MediaFormat mediaFormat) {
        }

        @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
        public void onAudioFrame(MediaFrame mediaFrame) {
        }

        @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
        public void onDecoderFinished() {
        }

        @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
        public void onStreamDuration(long j10) {
        }

        @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
        public void onVideoCrop(int i10, int i11, int i12, int i13, int i14, int i15) {
        }

        @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
        public void onVideoFrame(int i10) {
        }

        @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
        public void postRender() {
        }

        /* JADX DEBUG: Move duplicate insns, count: 1 to block B:22:0x0070 */
        @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
        public void preRender(long j10) {
            long j11 = 0;
            if (this.mPrevMonoUsec == 0) {
                this.mPrevMonoUsec = System.nanoTime() / 1000;
                this.mPrevPresentUsec = j10;
                return;
            }
            if (this.mLoopReset) {
                this.mPrevPresentUsec = j10 - 33333;
                this.mLoopReset = false;
            }
            long j12 = this.mFixedFrameDurationUsec;
            if (j12 == 0) {
                j12 = j10 - this.mPrevPresentUsec;
            }
            if (j12 < 0) {
                Log.w(TAG, "Weird, video times went backward");
            } else {
                if (j12 == 0) {
                    Logg.LogI("Warning: current frame and previous frame had same timestamp");
                } else if (j12 > 10000000) {
                    Logg.LogI("Inter-frame pause was " + (j12 / 1000000) + "sec, capping at 5 sec");
                    j11 = 5000000;
                }
                j11 = j12;
            }
            long j13 = this.mPrevMonoUsec + j11;
            long jNanoTime = System.nanoTime();
            while (true) {
                long j14 = jNanoTime / 1000;
                if (j14 >= j13 - 100) {
                    this.mPrevMonoUsec += j11;
                    this.mPrevPresentUsec += j11;
                    return;
                } else {
                    long j15 = j13 - j14;
                    if (j15 > 500000) {
                        j15 = 500000;
                    }
                    try {
                        Thread.sleep(j15 / 1000, ((int) (j15 % 1000)) * 1000);
                    } catch (InterruptedException unused) {
                    }
                    jNanoTime = System.nanoTime();
                }
            }
        }

        public void setFixedPlaybackRate(int i10) {
            this.mFixedFrameDurationUsec = 1000000 / ((long) i10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MoviePlayer() {
        this.mBufferInfo = new MediaCodec.BufferInfo();
        this.mOutputFrames = 0L;
        this.mEndOfDecoder = false;
        this.mStartTime = 0L;
        this.mLoop = false;
        this.mIsPause = false;
        this.mSeekPosMS = 0L;
        this.mSeeking = false;
        this.mVideoOnly = false;
        this.mSeekMode = 2;
        this.mWaitEvent = new Object();
        this.semp = new Semaphore(1);
        this.mAudioFromate = null;
        this.mVideoFromate = null;
        this.mMaxSize = 0;
        this.mMaxAudioSize = 0;
        this.mDurationUs = 0L;
        this.maudioTrack = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x0376, code lost:
    
        r27.mEndOfDecoder = true;
        com.xiaomi.mediacodec.Logg.LogI(" end of decoder ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x037d, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void doExtract(MediaExtractor mediaExtractor, int i10, MediaCodec mediaCodec, FrameCallback frameCallback) {
        long j10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iDequeueInputBuffer;
        ByteBuffer[] inputBuffers = mediaCodec.getInputBuffers();
        long j11 = 1000;
        mediaExtractor.seekTo(this.mSeekPosMS * 1000, 0);
        boolean z4 = false;
        boolean z7 = false;
        long jNanoTime = -1;
        while (true) {
            if (z4) {
                break;
            }
            if (this.mIsStopRequested) {
                Logg.LogI("Stop requested");
                break;
            }
            if (this.mIsPause) {
                synchronized (this.mWaitEvent) {
                    try {
                        this.mWaitEvent.wait(10L);
                    } catch (InterruptedException e) {
                        Logg.LogI(" found InterruptedException exception at doExtract " + e);
                    }
                }
            } else {
                if (this.mSeeking) {
                    Logg.LogI("doExtract seekTo: mSeekPos: " + this.mSeekPosMS + " seekMode: " + this.mSeekMode);
                    mediaExtractor.seekTo(this.mSeekPosMS * j11, this.mSeekMode);
                    this.mSeeking = false;
                }
                if (mediaExtractor.getSampleTrackIndex() == this.maudioTrack) {
                    MediaFrame mediaFrame = new MediaFrame();
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.mMaxAudioSize);
                    mediaFrame.buffer = byteBufferAllocate;
                    int sampleData = mediaExtractor.readSampleData(byteBufferAllocate, 0);
                    if (sampleData > 0 && mediaExtractor.getSampleTrackIndex() == this.maudioTrack) {
                        if (!this.mVideoOnly) {
                            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                            mediaFrame.info = bufferInfo;
                            bufferInfo.set(0, sampleData, mediaExtractor.getSampleTime(), mediaExtractor.getSampleFlags());
                            this.mFrameCallback.onAudioFrame(mediaFrame);
                        }
                        mediaExtractor.advance();
                    }
                }
                if (z7 || (iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(WorkRequest.MIN_BACKOFF_MILLIS)) < 0) {
                    j10 = 10000;
                } else {
                    if (jNanoTime == -1) {
                        jNanoTime = System.nanoTime();
                    }
                    long j12 = jNanoTime;
                    int sampleData2 = mediaExtractor.readSampleData(inputBuffers[iDequeueInputBuffer], 0);
                    System.currentTimeMillis();
                    if (sampleData2 < 0 || this.mIsStopRequested) {
                        j10 = 10000;
                        mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                        Logg.LogI("sent input EOS");
                        z7 = true;
                    } else {
                        if (mediaExtractor.getSampleTrackIndex() != i10) {
                            Log.w(TAG, "WEIRD: got sample from track " + mediaExtractor.getSampleTrackIndex() + ", expected " + i10);
                        }
                        long sampleTime = mediaExtractor.getSampleTime();
                        if (this.mStartTime == 0) {
                            this.mStartTime = sampleTime;
                        }
                        j10 = WorkRequest.MIN_BACKOFF_MILLIS;
                        mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, sampleData2, sampleTime, 0);
                        mediaExtractor.advance();
                    }
                    jNanoTime = j12;
                }
                if (!z4) {
                    int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(this.mBufferInfo, j10);
                    if (iDequeueOutputBuffer == -1) {
                        Logg.LogI("no output from decoder available");
                    } else if (iDequeueOutputBuffer != -3) {
                        if (iDequeueOutputBuffer == -2) {
                            MediaFormat outputFormat = mediaCodec.getOutputFormat();
                            Logg.LogI("== AMEDIACODEC_INFO_OUTPUT_FORMAT_CHANGED " + outputFormat.toString());
                            Logg.LogI("decoder output format changed: " + outputFormat);
                            if (outputFormat.containsKey("crop-top")) {
                                int integer = outputFormat.getInteger("crop-top");
                                Logg.LogI("Crop-top:" + integer);
                                i11 = integer;
                            } else {
                                i11 = 0;
                            }
                            if (outputFormat.containsKey("crop-bottom")) {
                                int integer2 = outputFormat.getInteger("crop-bottom");
                                Logg.LogI("Crop-bottom:" + integer2);
                                i12 = integer2;
                            } else {
                                i12 = 0;
                            }
                            if (outputFormat.containsKey("crop-left")) {
                                int integer3 = outputFormat.getInteger("crop-left");
                                Logg.LogI("Crop-left:" + integer3);
                                i13 = integer3;
                            } else {
                                i13 = 0;
                            }
                            if (outputFormat.containsKey("crop-right")) {
                                int integer4 = outputFormat.getInteger("crop-right");
                                Logg.LogI("Crop-right:" + integer4);
                                i14 = integer4;
                            } else {
                                i14 = 0;
                            }
                            int integer5 = outputFormat.getInteger("width");
                            int integer6 = outputFormat.getInteger("height");
                            Logg.LogI("width :" + integer5 + " height:" + integer6);
                            if (outputFormat.containsKey("color-format")) {
                                outputFormat.getInteger("color-format");
                                Logg.LogI("Color format:" + outputFormat.getInteger("color-format"));
                            }
                            int integer7 = outputFormat.getInteger("stride");
                            int integer8 = outputFormat.getInteger("slice-height");
                            this.mFrameCallback.onVideoCrop(integer5, integer6, i11, i13, i12, i14);
                            Logg.LogI(" stride:" + integer7 + " height stride:" + integer8);
                        } else {
                            if (iDequeueOutputBuffer < 0) {
                                throw new RuntimeException(C0644w3.i("unexpected result from decoder.dequeueOutputBuffer: ", iDequeueOutputBuffer));
                            }
                            if (jNanoTime != 0) {
                                long jNanoTime2 = System.nanoTime();
                                Logg.LogI("startup lag " + ((jNanoTime2 - jNanoTime) / 1000000.0d) + " ms");
                                jNanoTime = 0;
                            }
                            if ((this.mBufferInfo.flags & 4) != 0) {
                                Logg.LogI("output EOS");
                                if (!this.mLoop) {
                                    this.mFrameCallback.onDecoderFinished();
                                    Logg.LogI("output EOS onDecoderFinished!");
                                }
                                z4 = true;
                            }
                            MediaCodec.BufferInfo bufferInfo2 = this.mBufferInfo;
                            this.mWrittenPresentationTimeUs = bufferInfo2.presentationTimeUs;
                            mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, bufferInfo2.size != 0);
                            System.currentTimeMillis();
                            this.mOutputFrames++;
                            FrameCallback frameCallback2 = this.mFrameCallback;
                            long j13 = this.mDurationUs;
                            frameCallback2.onVideoFrame((int) (j13 == 0 ? 0L : (this.mWrittenPresentationTimeUs * 100) / j13));
                            Logg.LogI("onVideoFrame mDurationUs: " + this.mDurationUs + " mWrittenPresentationTimeUs: " + this.mWrittenPresentationTimeUs + " stop:" + this.mIsStopRequested);
                            if (!z4) {
                                try {
                                    this.semp.acquire();
                                } catch (InterruptedException unused) {
                                    Logg.LogI("semp faild!");
                                }
                            }
                            if (this.mLoop) {
                                Logg.LogI("Reached EOS, looping");
                                mediaExtractor.seekTo(0L, 2);
                                mediaCodec.flush();
                                frameCallback.loopReset();
                                z4 = false;
                                z7 = false;
                            }
                        }
                    }
                }
                j11 = 1000;
            }
        }
    }

    private void getMetadata() throws IOException {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(this.mSourceFile.toString());
        GlUtil.locationString = mediaMetadataRetriever.extractMetadata(23);
        Logg.LogI("get location: " + GlUtil.locationString);
        String str = GlUtil.locationString;
        if (str != null) {
            float[] fArrISO6709LocationParser = ISO6709LocationParser(str);
            GlUtil.location = fArrISO6709LocationParser;
            if (fArrISO6709LocationParser == null) {
                Logg.LogI("Failed to parse the location metadata: " + GlUtil.locationString);
            }
        }
        try {
            this.mDurationUs = Long.parseLong(mediaMetadataRetriever.extractMetadata(9)) * 1000;
        } catch (NumberFormatException unused) {
            this.mDurationUs = -1L;
        }
        this.mFrameCallback.onStreamDuration(this.mDurationUs);
        mediaMetadataRetriever.release();
        Logg.LogI("Duration (us): " + this.mDurationUs);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int selectTrack(MediaExtractor mediaExtractor) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i10 = 0; i10 < trackCount; i10++) {
            if (mediaExtractor.getTrackFormat(i10).getString(IMediaFormat.KEY_MIME).startsWith("video/")) {
                return i10;
            }
        }
        return -1;
    }

    public float[] ISO6709LocationParser(String str) {
        Pattern patternCompile = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)");
        if (str == null) {
            return null;
        }
        Matcher matcher = patternCompile.matcher(str);
        if (matcher.find() && matcher.groupCount() == 2) {
            try {
                return new float[]{Float.parseFloat(matcher.group(1)), Float.parseFloat(matcher.group(2))};
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public void frameReceived() {
        Logg.LogI("MoviePlayer frameReceived: semp.release() ");
        this.semp.release();
    }

    public MediaFormat getAudioFromate() {
        return this.mAudioFromate;
    }

    public void getOneFrame() {
        if (this.mEndOfDecoder) {
            return;
        }
        synchronized (this.mWaitEvent) {
            this.mWaitEvent.notifyAll();
        }
    }

    public long getVideoDuration() {
        return this.mDurationUs;
    }

    public MediaFormat getVideoFromate() {
        return this.mVideoFromate;
    }

    public int getVideoHeight() {
        return this.mVideoHeight;
    }

    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:23:0x00a4 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: android.media.MediaCodec */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public void play() throws Exception {
        MediaExtractor mediaExtractor;
        MediaCodec mediaCodec = "No video track found in ";
        if (!this.mSourceFile.canRead()) {
            throw new FileNotFoundException("Unable to read " + this.mSourceFile);
        }
        try {
            try {
                mediaExtractor = new MediaExtractor();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e) {
            e = e;
        } catch (Throwable th3) {
            th = th3;
            mediaCodec = 0;
            mediaExtractor = null;
        }
        try {
            mediaExtractor.setDataSource(this.mSourceFile.toString());
            int iSelectTrack = selectTrack(mediaExtractor);
            if (iSelectTrack < 0) {
                throw new RuntimeException("No video track found in " + this.mSourceFile);
            }
            int iSelectTrack2 = selectTrack(mediaExtractor, "audio");
            this.maudioTrack = iSelectTrack2;
            if (iSelectTrack2 != -1) {
                this.mMaxAudioSize = mediaExtractor.getTrackFormat(iSelectTrack2).getInteger("max-input-size");
                Logg.LogI(" get audio input size  " + this.mMaxAudioSize);
                mediaExtractor.selectTrack(this.maudioTrack);
            }
            mediaExtractor.selectTrack(iSelectTrack);
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(iSelectTrack);
            this.mMaxSize = trackFormat.getInteger("max-input-size");
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(trackFormat.getString(IMediaFormat.KEY_MIME));
            try {
                mediaCodecCreateDecoderByType.configure(trackFormat, this.mOutputSurface, (MediaCrypto) null, 0);
                mediaCodecCreateDecoderByType.start();
                doExtract(mediaExtractor, iSelectTrack, mediaCodecCreateDecoderByType, this.mFrameCallback);
                try {
                    mediaCodecCreateDecoderByType.flush();
                    mediaCodecCreateDecoderByType.stop();
                    mediaCodecCreateDecoderByType.release();
                    this.mOutputSurface.release();
                    this.mOutputSurface = null;
                    mediaExtractor.release();
                } catch (Exception e2) {
                    Logg.LogI("find exception at mPlayer stop:" + e2);
                    throw e2;
                }
            } catch (Exception e4) {
                e = e4;
                Logg.LogI("find exception at mPlayer play:" + e);
                throw e;
            }
        } catch (Exception e7) {
            e = e7;
        } catch (Throwable th4) {
            th = th4;
            mediaCodec = 0;
            if (mediaCodec != 0) {
                try {
                    mediaCodec.flush();
                    mediaCodec.stop();
                    mediaCodec.release();
                    this.mOutputSurface.release();
                    this.mOutputSurface = null;
                } catch (Exception e10) {
                    Logg.LogI("find exception at mPlayer stop:" + e10);
                    throw e10;
                }
            }
            if (mediaExtractor != null) {
                mediaExtractor.release();
            }
            throw th;
        }
    }

    public void requestPause() {
        Logg.LogI("MoviePlayer requestPause! ");
        this.mIsPause = true;
    }

    public void requestResume() {
        Logg.LogI("MoviePlayer requestResume! ");
        this.mIsPause = false;
        synchronized (this.mWaitEvent) {
            this.mWaitEvent.notifyAll();
        }
    }

    public void requestStop() {
        Logg.LogI("MoviePlayer requestStop! ");
        this.mIsStopRequested = true;
        this.semp.release();
        Logg.LogI("MoviePlayer requestStop: semp.release() ");
    }

    public boolean seekTo(long j10, int i10) {
        Logg.LogI("MoviePlayer seekTo: msec: " + j10 + " seekMode: " + i10);
        this.mSeekPosMS = j10;
        this.mSeeking = true;
        if (i10 == 0) {
            this.mSeekMode = 2;
        } else if (i10 == 2) {
            this.mSeekMode = 0;
        }
        return true;
    }

    public void setLoopMode(boolean z4) {
        Logg.LogI("MoviePlayer setLoopMode: " + z4);
        this.mLoop = z4;
    }

    private static int selectTrack(MediaExtractor mediaExtractor, String str) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i10 = 0; i10 < trackCount; i10++) {
            if (mediaExtractor.getTrackFormat(i10).getString(IMediaFormat.KEY_MIME).startsWith(str + "/")) {
                return i10;
            }
        }
        return -1;
    }

    public MoviePlayer(File file, Surface surface, FrameCallback frameCallback, long j10, boolean z4) throws Throwable {
        this.mBufferInfo = new MediaCodec.BufferInfo();
        this.mOutputFrames = 0L;
        this.mEndOfDecoder = false;
        this.mStartTime = 0L;
        this.mLoop = false;
        this.mIsPause = false;
        this.mSeekPosMS = 0L;
        this.mSeeking = false;
        this.mVideoOnly = false;
        this.mSeekMode = 2;
        this.mWaitEvent = new Object();
        this.semp = new Semaphore(1);
        MediaExtractor mediaExtractor = null;
        this.mAudioFromate = null;
        this.mVideoFromate = null;
        this.mMaxSize = 0;
        this.mMaxAudioSize = 0;
        this.mDurationUs = 0L;
        this.maudioTrack = -1;
        this.mSourceFile = file;
        this.mSeekPosMS = j10;
        this.mVideoOnly = z4;
        frameCallback = frameCallback == null ? new SpeedControlCallback() : frameCallback;
        Logg.LogI("  == " + file.getAbsolutePath());
        this.mOutputSurface = surface;
        this.mFrameCallback = frameCallback;
        try {
            MediaExtractor mediaExtractor2 = new MediaExtractor();
            try {
                mediaExtractor2.setDataSource(file.toString());
                if (!this.mVideoOnly) {
                    Logg.LogI("Need audio format when mVideoOnly " + this.mVideoOnly);
                    int iSelectTrack = selectTrack(mediaExtractor2, "audio");
                    if (iSelectTrack != -1) {
                        MediaFormat trackFormat = mediaExtractor2.getTrackFormat(iSelectTrack);
                        this.mAudioFromate = trackFormat;
                        this.mFrameCallback.onAudioFormat(trackFormat);
                    }
                }
                int iSelectTrack2 = selectTrack(mediaExtractor2);
                if (iSelectTrack2 >= 0) {
                    mediaExtractor2.selectTrack(iSelectTrack2);
                    MediaFormat trackFormat2 = mediaExtractor2.getTrackFormat(iSelectTrack2);
                    this.mVideoFromate = trackFormat2;
                    GlUtil.mPictureRotation = 0;
                    if (trackFormat2.containsKey("rotation-degrees")) {
                        GlUtil.mPictureRotation = trackFormat2.getInteger("rotation-degrees");
                    }
                    this.mVideoWidth = trackFormat2.getInteger("width");
                    int integer = trackFormat2.getInteger("height");
                    this.mVideoHeight = integer;
                    GlUtil.mWidht = this.mVideoWidth;
                    GlUtil.mHeight = integer;
                    getMetadata();
                    Logg.LogI(" MoviePlayer play url " + file.getAbsolutePath() + " width " + this.mVideoWidth + " height " + this.mVideoHeight + " rotation " + GlUtil.mPictureRotation);
                    mediaExtractor2.release();
                    return;
                }
                throw new RuntimeException("No video track found in " + this.mSourceFile);
            } catch (Throwable th2) {
                th = th2;
                mediaExtractor = mediaExtractor2;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
