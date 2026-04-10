package com.miui.extravideoxmalgo.XiaomiAlgoVideoInterpolatorImp;

import A.RunnableC0556f;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.concurrent.futures.a;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.miui.extravideoxmalgo.xaiomiAlogMedia.MediaColorConvertUtils;
import com.miui.extravideoxmalgo.xaiomiAlogMedia.MediaParamsHolder;
import com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoDecoderAsync;
import com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoEncoderAsync;
import com.miui.extravideoxmalgo.xiaomiAlgoInterpolator.EncodeListener;
import com.miui.extravideoxmalgo.xiaomiAlgoInterpolator.XiaomiAlgoInterpolatorJNI;
import com.miui.extravideoxmalgo.xiaomiAlgoInterpolator.XiaomiAlgoMediaInterpolator;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import rj.c;

/* JADX INFO: loaded from: classes4.dex */
public class XiaomiAlgoVideoInterpolatorImp {
    private static final int AVOID_BLURRED_SCREEN = 3;
    private static final String DECODE_THREAD_NAME = "DecodeThread";
    private static final String ENCODE_THREAD_NAME = "EncodeThread";
    private static final int FRAME_RATE_NORMAL = 30;
    private static final int INTERPOLATOR_ACCURACY = 1;
    private static final int MAX_BUFFER_SIZE = 15;
    private static final String TAG = "XiaomiAlgoVideoInterpolatorImp";
    private static final int TOTAL_FRAME_SIZE = 425;
    private XiaomiMediaCodecHandlerThread mDecodeThread;
    private int mDecodedFrameNumber;
    private XiaomiAlgoDecoderAsync mDecoder;
    private int mDegree;
    private final String mDstPath;
    private EncodeListener mEncodeListener;
    private XiaomiMediaCodecHandlerThread mEncodeThread;
    private XiaomiAlgoEncoderAsync mEncoder;
    private int mFirstAndInsertFrameQuantity;
    private int mFirstNormalFrameQuantity;
    private int mFrameIndexBeginInterpolation;
    private int mFrameIndexStopInterpolation;
    private int mFrameSizeInterpolation;
    private int mOriginFPS;
    private int mOriginVideoTrack;
    private int mSkipSizeOrigin2Normal;
    private int mSkipSizeTarget2Normal;
    private int mSkipSizeTarget2Origin;
    private final String mSrcPath;
    private final boolean mSupportEditor;
    private int mTargetFPS;
    private int mVideoEndNormalTime;
    private Long seek;
    private final BlockingQueue<XiaomiAlgoEncodeBufferHolder> mQueue = new LinkedBlockingQueue(15);
    private ByteBuffer[] mFrameBuffer = new ByteBuffer[4];
    private int[] mFrameMapping = new int[425];
    private boolean mNeedDump = false;
    private File mYuvFile = null;

    public class DecodeUpdateListener implements XiaomiAlgoDecoderAsync.DecodeUpdateListener {
        private byte[] mEncodeBuffer;
        private int mHeight;
        private XiaomiAlgoMediaInterpolator mMediaInterpolator;
        private MediaParamsHolder mMediaParamsHolder;
        private byte[] mPreviousFrame;
        private int mWidth;
        private byte[] mYuvBuffer;
        MediaParamsHolder mediaParamsHolder;
        private int mDecodeIndex = 0;
        private boolean mBeginInterpolator = false;
        private boolean mStopInterpolator = false;
        private int mRepresentativeIndex = 0;

        public DecodeUpdateListener(MediaParamsHolder mediaParamsHolder) {
            this.mediaParamsHolder = XiaomiAlgoVideoInterpolatorImp.this.mDecoder.getMediaParamsHolder();
            this.mMediaParamsHolder = mediaParamsHolder;
            int i10 = mediaParamsHolder.videoWidth;
            this.mWidth = i10;
            int i11 = mediaParamsHolder.videoHeight;
            this.mHeight = i11;
            this.mMediaInterpolator = new XiaomiAlgoMediaInterpolator(i10, i11, 1);
            int i12 = this.mWidth;
            this.mPreviousFrame = new byte[((i12 * i12) * 3) / 2];
            ByteBuffer[] byteBufferArr = XiaomiAlgoVideoInterpolatorImp.this.mFrameBuffer;
            int i13 = this.mWidth;
            byteBufferArr[0] = XiaomiAlgoInterpolatorJNI.allocateBuffer(((i13 * i13) * 3) / 2);
            ByteBuffer[] byteBufferArr2 = XiaomiAlgoVideoInterpolatorImp.this.mFrameBuffer;
            int i14 = this.mWidth;
            byteBufferArr2[1] = XiaomiAlgoInterpolatorJNI.allocateBuffer(((i14 * i14) * 3) / 2);
            ByteBuffer[] byteBufferArr3 = XiaomiAlgoVideoInterpolatorImp.this.mFrameBuffer;
            int i15 = this.mWidth;
            byteBufferArr3[2] = XiaomiAlgoInterpolatorJNI.allocateBuffer(((i15 * i15) * 3) / 2);
            ByteBuffer[] byteBufferArr4 = XiaomiAlgoVideoInterpolatorImp.this.mFrameBuffer;
            int i16 = this.mWidth;
            byteBufferArr4[3] = XiaomiAlgoInterpolatorJNI.allocateBuffer(((i16 * i16) * 3) / 2);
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

        @JacocoForceIgnore
        private void notifyEncodeStop() {
            XiaomiAlgoVideoInterpolatorImp.this.mEncoder.stop();
            XiaomiAlgoVideoInterpolatorImp.this.mQueue.clear();
        }

        private void release() {
            XiaomiAlgoVideoInterpolatorImp.this.mDecoder.release();
            XiaomiAlgoVideoInterpolatorImp.this.mDecodeThread.quitSafely();
        }

        @Override // com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoDecoderAsync.DecodeUpdateListener
        public void onDecodeBuffer(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
            initEncodeBuffer(bufferInfo);
            initYuvBuffer();
            byteBuffer.get(this.mEncodeBuffer);
            byteBuffer.clear();
            byte[] bArr = this.mEncodeBuffer;
            if (bArr.length > 0) {
                MediaColorConvertUtils.convertDecodeColorToEncode(bArr, this.mYuvBuffer, this.mMediaParamsHolder, XiaomiAlgoVideoInterpolatorImp.this.mDecoder.getColorFormat());
                if (this.mBeginInterpolator) {
                    this.mMediaInterpolator.interpolatorFrame(this.mPreviousFrame, this.mYuvBuffer, XiaomiAlgoVideoInterpolatorImp.this.mFrameBuffer[0], XiaomiAlgoVideoInterpolatorImp.this.mFrameBuffer[1], XiaomiAlgoVideoInterpolatorImp.this.mFrameBuffer[2], XiaomiAlgoVideoInterpolatorImp.this.mFrameBuffer[3], this.mediaParamsHolder);
                    for (int i10 = 0; i10 < XiaomiAlgoVideoInterpolatorImp.this.mFrameBuffer.length; i10++) {
                        XiaomiAlgoVideoInterpolatorImp xiaomiAlgoVideoInterpolatorImp = XiaomiAlgoVideoInterpolatorImp.this;
                        xiaomiAlgoVideoInterpolatorImp.putBufferToQueue(xiaomiAlgoVideoInterpolatorImp.mFrameBuffer[i10], this.mWidth, this.mHeight, XiaomiMediaUtils.computePresentationTime(this.mDecodeIndex, XiaomiAlgoVideoInterpolatorImp.this.mEncoder.getFrameRate()), this.mRepresentativeIndex);
                        this.mDecodeIndex++;
                        this.mRepresentativeIndex++;
                    }
                    byte[] bArr2 = this.mYuvBuffer;
                    System.arraycopy(bArr2, 0, this.mPreviousFrame, 0, bArr2.length);
                } else {
                    XiaomiAlgoVideoInterpolatorImp xiaomiAlgoVideoInterpolatorImp2 = XiaomiAlgoVideoInterpolatorImp.this;
                    xiaomiAlgoVideoInterpolatorImp2.putBufferToQueue(this.mYuvBuffer, XiaomiMediaUtils.computePresentationTime(this.mDecodeIndex, xiaomiAlgoVideoInterpolatorImp2.mEncoder.getFrameRate()), this.mRepresentativeIndex);
                    this.mDecodeIndex++;
                    this.mRepresentativeIndex++;
                }
                if (this.mDecodeIndex == XiaomiAlgoVideoInterpolatorImp.this.mFrameIndexBeginInterpolation - 1) {
                    this.mBeginInterpolator = true;
                    byte[] bArr3 = this.mYuvBuffer;
                    System.arraycopy(bArr3, 0, this.mPreviousFrame, 0, bArr3.length);
                } else {
                    if (this.mDecodeIndex != XiaomiAlgoVideoInterpolatorImp.this.mFrameIndexStopInterpolation - 1 || XiaomiAlgoVideoInterpolatorImp.this.mVideoEndNormalTime <= 0) {
                        return;
                    }
                    this.mStopInterpolator = true;
                    this.mBeginInterpolator = false;
                }
            }
        }

        @Override // com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoDecoderAsync.DecodeUpdateListener
        public void onDecodeStop(boolean z4) {
            release();
            if (z4) {
                XiaomiAlgoVideoInterpolatorImp.this.putEndFlagToQueue();
            }
        }

        @Override // com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoDecoderAsync.DecodeUpdateListener
        @JacocoForceIgnore
        public void onError() {
            release();
            notifyEncodeStop();
            XiaomiAlgoVideoInterpolatorImp.this.lambda$doDecodeAndEncode$0();
        }

        @Override // com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoDecoderAsync.DecodeUpdateListener
        public int onFrameDecodeBegin(int i10, long j10) {
            if (i10 < XiaomiAlgoVideoInterpolatorImp.this.mFirstNormalFrameQuantity) {
                return XiaomiAlgoVideoInterpolatorImp.this.mSkipSizeOrigin2Normal;
            }
            if (this.mBeginInterpolator) {
                return 1;
            }
            if (this.mStopInterpolator) {
                XiaomiAlgoVideoInterpolatorImp.this.mDecoder.seekToEndTimer(Long.valueOf(j10));
                this.mStopInterpolator = false;
                return 0;
            }
            if (i10 > XiaomiAlgoVideoInterpolatorImp.this.mFirstAndInsertFrameQuantity) {
                return XiaomiAlgoVideoInterpolatorImp.this.mSkipSizeOrigin2Normal;
            }
            return 1;
        }

        @Override // com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoDecoderAsync.DecodeUpdateListener
        public void onOutputFormatChange(MediaFormat mediaFormat) {
            this.mMediaParamsHolder.setFormat(mediaFormat);
        }
    }

    public class EncodeUpdateListener implements XiaomiAlgoEncoderAsync.EncodeUpdateListener {
        private int mEncodeIndex;
        private boolean mFlag;
        private boolean mIsEnd;

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 com.miui.extravideoxmalgo.XiaomiAlgoVideoInterpolatorImp.XiaomiAlgoVideoInterpolatorImp) A[MD:(com.miui.extravideoxmalgo.XiaomiAlgoVideoInterpolatorImp.XiaomiAlgoVideoInterpolatorImp):void (m)] (LINE:1) call: com.miui.extravideoxmalgo.XiaomiAlgoVideoInterpolatorImp.XiaomiAlgoVideoInterpolatorImp.EncodeUpdateListener.<init>(com.miui.extravideoxmalgo.XiaomiAlgoVideoInterpolatorImp.XiaomiAlgoVideoInterpolatorImp):void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ EncodeUpdateListener(XiaomiAlgoVideoInterpolatorImp xiaomiAlgoVideoInterpolatorImp, int i10) {
            this();
        }

        private void configFrame(XiaomiAlgoEncodeBufferHolder xiaomiAlgoEncodeBufferHolder, XiaomiAlgoEncodeBufferHolder xiaomiAlgoEncodeBufferHolder2) {
            xiaomiAlgoEncodeBufferHolder.data = xiaomiAlgoEncodeBufferHolder2.data;
            xiaomiAlgoEncodeBufferHolder.presentationTimeUs = XiaomiMediaUtils.computePresentationTime(this.mEncodeIndex, XiaomiAlgoVideoInterpolatorImp.this.mEncoder.getFrameRate());
            xiaomiAlgoEncodeBufferHolder.flag = xiaomiAlgoEncodeBufferHolder2.flag;
        }

        @JacocoForceIgnore
        private void doDump(XiaomiAlgoEncodeBufferHolder xiaomiAlgoEncodeBufferHolder) throws Throwable {
            if (!XiaomiAlgoVideoInterpolatorImp.this.mNeedDump || XiaomiAlgoVideoInterpolatorImp.this.mYuvFile == null) {
                return;
            }
            try {
                if (!XiaomiAlgoVideoInterpolatorImp.this.mYuvFile.exists()) {
                    XiaomiAlgoVideoInterpolatorImp.this.mYuvFile.mkdir();
                }
                MediaParamsHolder mediaParamsHolder = XiaomiAlgoVideoInterpolatorImp.this.mDecoder.getMediaParamsHolder();
                if (mediaParamsHolder != null) {
                    Locale locale = Locale.ENGLISH;
                    XiaomiMediaUtils.dumpYuv(XiaomiAlgoVideoInterpolatorImp.this.mYuvFile.getPath() + "/encode_in_" + this.mEncodeIndex + "_" + mediaParamsHolder.videoWidth + "X" + mediaParamsHolder.videoHeight + ".yuv", xiaomiAlgoEncodeBufferHolder.data);
                }
            } catch (Exception e) {
                Log.w(XiaomiAlgoVideoInterpolatorImp.TAG, e);
            }
        }

        @JacocoForceIgnore
        private void notifyDecodeStop() {
            XiaomiAlgoVideoInterpolatorImp.this.mDecoder.stop();
            XiaomiAlgoVideoInterpolatorImp.this.mQueue.clear();
        }

        private void release() {
            if (XiaomiAlgoVideoInterpolatorImp.this.mEncoder != null) {
                XiaomiAlgoVideoInterpolatorImp.this.mEncoder.release();
            }
            XiaomiAlgoVideoInterpolatorImp.this.mEncodeThread.quitSafely();
        }

        @Override // com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoEncoderAsync.EncodeUpdateListener
        public boolean getEndOfStreamFlag() {
            return this.mFlag;
        }

        @Override // com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoEncoderAsync.EncodeUpdateListener
        @JacocoForceIgnore
        public void onEncodeEnd(boolean z4) {
            release();
            if (z4) {
                XiaomiAlgoVideoInterpolatorImp.this.notifyTaskFinish();
            } else {
                XiaomiAlgoVideoInterpolatorImp.this.deleteBadFile();
            }
        }

        @Override // com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoEncoderAsync.EncodeUpdateListener
        @JacocoForceIgnore
        public void onError() {
            release();
            notifyDecodeStop();
            XiaomiAlgoVideoInterpolatorImp.this.deleteBadFile();
        }

        @Override // com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoEncoderAsync.EncodeUpdateListener
        public void onInputBufferAvailable(XiaomiAlgoEncodeBufferHolder xiaomiAlgoEncodeBufferHolder) throws Throwable {
            XiaomiAlgoEncodeBufferHolder bufferFromQueue = !this.mIsEnd ? XiaomiAlgoVideoInterpolatorImp.this.getBufferFromQueue() : null;
            if (bufferFromQueue == null) {
                Log.d(XiaomiAlgoVideoInterpolatorImp.TAG, "EncodeUpdateListener second mEncodeIndex：      " + this.mEncodeIndex, new Object[0]);
                this.mFlag = true;
                xiaomiAlgoEncodeBufferHolder.flag = 4;
                xiaomiAlgoEncodeBufferHolder.data = null;
                return;
            }
            int i10 = bufferFromQueue.flag;
            if (i10 == 4) {
                xiaomiAlgoEncodeBufferHolder.flag = i10;
                this.mFlag = true;
                this.mIsEnd = true;
                return;
            }
            if (this.mEncodeIndex > 425) {
                xiaomiAlgoEncodeBufferHolder.flag = 4;
                this.mIsEnd = true;
                notifyDecodeStop();
            } else if (XiaomiAlgoVideoInterpolatorImp.this.mFrameMapping[this.mEncodeIndex] == bufferFromQueue.representativeIndex) {
                configFrame(xiaomiAlgoEncodeBufferHolder, bufferFromQueue);
                this.mEncodeIndex++;
                doDump(bufferFromQueue);
            } else {
                Log.d(XiaomiAlgoVideoInterpolatorImp.TAG, "EncodeUpdateListener first mEncodeIndex：      " + this.mEncodeIndex, new Object[0]);
                xiaomiAlgoEncodeBufferHolder.flag = 0;
                xiaomiAlgoEncodeBufferHolder.data = null;
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private EncodeUpdateListener() {
            this.mIsEnd = false;
            this.mFlag = false;
            this.mEncodeIndex = 0;
        }
    }

    public static class XiaomiMediaCodecHandlerThread extends HandlerThread {
        private Handler mHandler;

        public XiaomiMediaCodecHandlerThread(String str) {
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

    public XiaomiAlgoVideoInterpolatorImp(int i10, int i11, String str, String str2, int i12, int i13, int i14, long j10, Bitmap bitmap, float[] fArr, boolean z4, boolean z7) {
        this.mTargetFPS = 960;
        this.mOriginFPS = PsExtractor.VIDEO_STREAM_MASK;
        this.mFirstNormalFrameQuantity = 29;
        this.mFirstAndInsertFrameQuantity = 120;
        this.mDecodedFrameNumber = 150;
        this.mVideoEndNormalTime = 1;
        this.mSkipSizeTarget2Normal = 32;
        this.mSkipSizeTarget2Origin = 4;
        this.mSkipSizeOrigin2Normal = 8;
        this.mFrameSizeInterpolation = 4;
        this.mFrameIndexBeginInterpolation = 30;
        this.mFrameIndexStopInterpolation = 390;
        this.mOriginFPS = i10;
        this.mTargetFPS = i11;
        this.mSkipSizeTarget2Normal = i11 / 30;
        int i15 = i11 / i10;
        this.mSkipSizeTarget2Origin = i15;
        this.mSkipSizeOrigin2Normal = i10 / 30;
        this.mFrameSizeInterpolation = i15;
        int i16 = i12 * 30;
        this.mFrameIndexBeginInterpolation = i16;
        this.mFrameIndexStopInterpolation = (i12 + i13) * 30;
        this.mFirstNormalFrameQuantity = i16 - 3;
        int iD = a.d(i13, 30, 4, i16);
        this.mFirstAndInsertFrameQuantity = iD;
        this.mDecodedFrameNumber = (i14 * 30) + iD;
        this.mVideoEndNormalTime = i14;
        this.mSupportEditor = z4;
        this.mDstPath = str2;
        this.mSrcPath = str;
        this.seek = Long.valueOf(j10);
        this.mDecodeThread = new XiaomiMediaCodecHandlerThread(DECODE_THREAD_NAME);
        this.mEncodeThread = new XiaomiMediaCodecHandlerThread(ENCODE_THREAD_NAME);
        XiaomiAlgoDecoderAsync xiaomiAlgoDecoderAsync = new XiaomiAlgoDecoderAsync(str, this.mDecodeThread.mHandler, j10, this.mDecodedFrameNumber);
        this.mDecoder = xiaomiAlgoDecoderAsync;
        MediaParamsHolder mediaParamsHolder = xiaomiAlgoDecoderAsync.getMediaParamsHolder();
        int i17 = mediaParamsHolder.videoDegree;
        this.mDegree = i17;
        this.mEncoder = new XiaomiAlgoEncoderAsync(mediaParamsHolder.videoWidth, mediaParamsHolder.videoHeight, i17, mediaParamsHolder.mimeType, str2, this.mEncodeThread.mHandler);
        this.mDecoder.setListener(new DecodeUpdateListener(mediaParamsHolder));
        this.mEncoder.setListener(new EncodeUpdateListener(this, 0));
        initMapping();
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
            int iMixVideo = XiaomiMediaUtils.mixVideo(file.getAbsolutePath(), file2.getAbsolutePath(), this.mSrcPath, this.mDegree, this.seek);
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
    @JacocoForceIgnore
    public void deleteBadFile() {
        File file = new File(this.mDstPath);
        if (file.exists()) {
            file.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public XiaomiAlgoEncodeBufferHolder getBufferFromQueue() {
        try {
            return this.mQueue.take();
        } catch (InterruptedException e) {
            Log.w(TAG, e);
            return null;
        }
    }

    private void initMapping() {
        int i10 = 0;
        while (true) {
            int[] iArr = this.mFrameMapping;
            if (i10 >= iArr.length) {
                return;
            }
            iArr[i10] = i10;
            i10++;
        }
    }

    /* JADX DEBUG: Method merged with bridge method: lambda$doDecodeAndEncode$0()V */
    /* JADX INFO: Access modifiers changed from: private */
    @JacocoForceIgnore
    /* JADX INFO: renamed from: notifyTaskError, reason: merged with bridge method [inline-methods] */
    public void lambda$doDecodeAndEncode$0() {
        EncodeListener encodeListener = this.mEncodeListener;
        if (encodeListener != null) {
            encodeListener.onError();
            this.mEncodeListener = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JacocoForceIgnore
    public void notifyTaskFinish() {
        try {
            releaseFrameBuffer();
            addOriginVideoToTrack();
            addMetaData();
            EncodeListener encodeListener = this.mEncodeListener;
            if (encodeListener != null) {
                encodeListener.onEncodeFinish();
                this.mEncodeListener = null;
            }
        } catch (Exception e) {
            Log.w(TAG, e);
            EncodeListener encodeListener2 = this.mEncodeListener;
            if (encodeListener2 != null) {
                encodeListener2.onError();
                this.mEncodeListener = null;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public void putBufferToQueue(byte[] bArr, long j10, int i10) {
        XiaomiAlgoEncodeBufferHolder xiaomiAlgoEncodeBufferHolder = new XiaomiAlgoEncodeBufferHolder();
        xiaomiAlgoEncodeBufferHolder.data = Arrays.copyOf(bArr, bArr.length);
        xiaomiAlgoEncodeBufferHolder.flag = 0;
        xiaomiAlgoEncodeBufferHolder.presentationTimeUs = j10;
        xiaomiAlgoEncodeBufferHolder.representativeIndex = i10;
        try {
            this.mQueue.put(xiaomiAlgoEncodeBufferHolder);
        } catch (InterruptedException e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void putEndFlagToQueue() {
        XiaomiAlgoEncodeBufferHolder xiaomiAlgoEncodeBufferHolder = new XiaomiAlgoEncodeBufferHolder();
        xiaomiAlgoEncodeBufferHolder.flag = 4;
        try {
            this.mQueue.put(xiaomiAlgoEncodeBufferHolder);
        } catch (InterruptedException e) {
            Log.w(TAG, e);
        }
    }

    private void releaseFrameBuffer() {
        for (int i10 = 0; i10 < this.mFrameBuffer.length; i10++) {
            Log.d(TAG, "release Jnis Graphic buffer", new Object[0]);
            XiaomiAlgoInterpolatorJNI.freeBuffer(this.mFrameBuffer[i10]);
        }
    }

    @JacocoForceIgnore
    public void doDecodeAndEncode() {
        this.mDecoder.setSkipFrameTimes(this.mSkipSizeOrigin2Normal);
        try {
            this.mDecoder.start();
            this.mEncoder.start();
        } catch (Exception e) {
            Log.w(TAG, e);
            if (this.mEncodeListener != null) {
                this.mDecodeThread.mHandler.post(new RunnableC0556f(this, 24));
            }
            this.mEncodeThread.quitSafely();
            this.mDecodeThread.quitSafely();
        }
    }

    public void setEncodeListener(EncodeListener encodeListener) {
        this.mEncodeListener = encodeListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void putBufferToQueue(ByteBuffer byteBuffer, int i10, int i11, long j10, int i12) {
        XiaomiAlgoEncodeBufferHolder xiaomiAlgoEncodeBufferHolder = new XiaomiAlgoEncodeBufferHolder();
        byte[] bArr = new byte[((i10 * i11) * 3) / 2];
        xiaomiAlgoEncodeBufferHolder.data = bArr;
        byteBuffer.get(bArr);
        byteBuffer.rewind();
        xiaomiAlgoEncodeBufferHolder.flag = 0;
        xiaomiAlgoEncodeBufferHolder.presentationTimeUs = j10;
        xiaomiAlgoEncodeBufferHolder.representativeIndex = i12;
        try {
            this.mQueue.put(xiaomiAlgoEncodeBufferHolder);
        } catch (InterruptedException e) {
            Log.w(TAG, e);
        }
    }
}
