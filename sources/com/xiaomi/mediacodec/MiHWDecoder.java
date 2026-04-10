package com.xiaomi.mediacodec;

import A.C0589l2;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Range;
import android.view.Surface;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.mediacodec.EglBase;
import com.xiaomi.mediacodec.MoviePlayer;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes6.dex */
public class MiHWDecoder implements SurfaceTexture.OnFrameAvailableListener, MoviePlayer.PlayerFeedback, MoviePlayer.FrameCallback {
    private static final String AVC_MIME_TYPE_AVC = "video/avc";
    private static final String AVC_MIME_TYPE_HEVC = "video/hevc";
    private static final String AVC_MIME_TYPE_MPEG4 = "video/mp4v-es";
    private static final int CMD_AUDIO_BYTE = 7;
    private static final int CMD_AUDIO_FORMATE = 6;
    private static final int CMD_FBO_DRAW = 2;
    private static final int CMD_INIT = 1;
    private static final int CMD_READFILE_END = 5;
    private static final int CMD_RECODER_END = 8;
    private static final int CMD_RELEASE = 4;
    private static final int CMD_SCREEN_DRAW = 3;
    private static final int CMD_VIDEO_FRAME = 9;
    private static final String TAG = "MiHWDecoder";
    private int mCameraTextureId;
    private EglBase mEgl;
    private int mFrameBuffer;
    private EGLSurface mGLSurface;
    private GLHandler mGlHandler;
    private OriginalRenderDrawer mOriginalDrawer;
    MoviePlayer.PlayTask mPlayTask;
    private SurfaceTexture mSurfaceTexture;
    private HandlerThread mThread;
    private boolean mVideoOnly;
    private volatile EglBase.Context shader_egl_context;
    private MoviePlayer player = null;
    private String mSourceFile = "";
    private long mContext = 0;
    private int mRecoderWidth = 0;
    private int mRecoderHeight = 0;
    private volatile boolean mPlayerExit = false;
    private long mSeekStartMS = -1;
    private long mSeekEndMS = -1;
    private int mlastCount = 0;
    private int mSourceWidth = 0;
    private int mSourceHeight = 0;
    private boolean mError = false;
    private boolean mIsQcomm = false;
    private boolean mLoop = false;
    private int mFrameNums = 0;
    boolean mIsStarted = false;
    private int mCaptureOne = 0;
    private int mNums = 0;
    private long mStartTime = 0;

    public class GLHandler extends Handler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            boolean z4 = false;
            if (i10 == 1) {
                Logg.LogI(" createPbufferSurface width " + GlUtil.mWidht + " height " + GlUtil.mHeight + " shader_egl_context:" + MiHWDecoder.this.shader_egl_context);
                try {
                    MiHWDecoder miHWDecoder = MiHWDecoder.this;
                    miHWDecoder.mEgl = EglBase.create(miHWDecoder.shader_egl_context);
                } catch (Exception e) {
                    e.printStackTrace();
                    MiHWDecoder.this.mEgl = EglBase.create();
                }
                MiHWDecoder.this.mEgl.createPbufferSurface(GlUtil.mWidht, GlUtil.mHeight);
                MiHWDecoder.this.mEgl.makeCurrent();
                MiHWDecoder.this.mFrameBuffer = GlesUtil.createFrameBuffer();
                if (MiHWDecoder.this.mRecoderWidth == GlUtil.mWidht && MiHWDecoder.this.mRecoderHeight == GlUtil.mHeight) {
                    z4 = true;
                }
                MiHWDecoder.this.mOriginalDrawer.setReserverResolution(z4);
                MiHWDecoder.this.mCameraTextureId = GlesUtil.createCameraTexture(z4);
                MiHWDecoder.this.mSurfaceTexture = new SurfaceTexture(MiHWDecoder.this.mCameraTextureId);
                MiHWDecoder.this.mSurfaceTexture.setOnFrameAvailableListener(MiHWDecoder.this);
                MiHWDecoder.this.Play();
                MiHWDecoder.this.mOriginalDrawer.create();
                MiHWDecoder.this.mOriginalDrawer.setInputTextureId(MiHWDecoder.this.mCameraTextureId);
                MiHWDecoder.this.mOriginalDrawer.surfaceChangedSize(GlUtil.mWidht, GlUtil.mHeight);
                MiHWDecoder.this.mOriginalDrawer.getOutputTextureId();
                MiHWDecoder.this.mPlayTask.execute();
                return;
            }
            if (i10 != 2) {
                if (i10 == 4) {
                    if (MiHWDecoder.this.mOriginalDrawer != null) {
                        GlesUtil.deleteFrameBuffer(MiHWDecoder.this.mFrameBuffer, MiHWDecoder.this.mOriginalDrawer.getOutputTextureId());
                        GLES20.glDeleteTextures(1, new int[]{MiHWDecoder.this.mCameraTextureId}, 0);
                        MiHWDecoder.this.mOriginalDrawer.destroy();
                        Logg.LogI(" detete frame ");
                    }
                    if (MiHWDecoder.this.mSurfaceTexture != null) {
                        MiHWDecoder.this.mSurfaceTexture.release();
                        MiHWDecoder.this.mSurfaceTexture = null;
                    }
                    MiHWDecoder.this.mOriginalDrawer = null;
                    if (MiHWDecoder.this.mEgl != null) {
                        MiHWDecoder.this.mEgl.release();
                    }
                    MiHWDecoder.this.mPlayerExit = true;
                    MiHWDecoder.this.mEgl = null;
                    Logg.LogI(" recoder end " + MiHWDecoder.this.mPlayerExit);
                    return;
                }
                if (i10 == 6) {
                    MediaFormat mediaFormat = (MediaFormat) message.obj;
                    int integer = mediaFormat.getInteger("channel-count");
                    int integer2 = mediaFormat.getInteger("sample-rate");
                    MiHWDecoder miHWDecoder2 = MiHWDecoder.this;
                    miHWDecoder2.onAudioFormatJni(miHWDecoder2.mContext, integer, integer2);
                    return;
                }
                if (i10 != 7) {
                    return;
                }
                MoviePlayer.MediaFrame mediaFrame = (MoviePlayer.MediaFrame) message.obj;
                int iRemaining = mediaFrame.buffer.remaining();
                byte[] bArr = new byte[iRemaining];
                mediaFrame.buffer.get(bArr, 0, iRemaining);
                MiHWDecoder miHWDecoder3 = MiHWDecoder.this;
                long j10 = miHWDecoder3.mContext;
                MediaCodec.BufferInfo bufferInfo = mediaFrame.info;
                miHWDecoder3.onAudioFrameJni(j10, bArr, bufferInfo.size, bufferInfo.presentationTimeUs / 1000);
                return;
            }
            MiHWDecoder.this.mSurfaceTexture.updateTexImage();
            GlesUtil.checkError();
            float[] fArr = new float[16];
            MiHWDecoder.this.mSurfaceTexture.getTransformMatrix(fArr);
            long timestamp = MiHWDecoder.this.mSurfaceTexture.getTimestamp();
            GlesUtil.bindFrameBuffer(MiHWDecoder.this.mFrameBuffer, MiHWDecoder.this.mOriginalDrawer.getOutputTextureId());
            GlesUtil.checkError();
            MiHWDecoder.this.mOriginalDrawer.draw(timestamp, fArr);
            GlesUtil.checkError();
            GLES20.glFlush();
            GlesUtil.checkError();
            GlesUtil.unBindFrameBuffer();
            GlesUtil.checkError();
            if (MiHWDecoder.this.mCaptureOne < 0) {
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(GlUtil.mWidht * GlUtil.mHeight * 4);
                GLES20.glBindFramebuffer(36160, MiHWDecoder.this.mFrameBuffer);
                byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                GLES20.glReadPixels(0, 0, GlUtil.mWidht, GlUtil.mHeight, 6408, 5121, byteBufferAllocateDirect);
                byteBufferAllocateDirect.rewind();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(GlUtil.mWidht, GlUtil.mHeight, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
                GLES20.glBindFramebuffer(36160, 0);
                MiHWDecoder.access$908(MiHWDecoder.this);
                GlUtil.saveFile(bitmapCreateBitmap, "/sdcard/kk", "kkk" + MiHWDecoder.this.mCaptureOne + FUMediaConstants.IMAGE_FORMAT_JPEG);
            }
            MiHWDecoder.access$1008(MiHWDecoder.this);
            if ((MiHWDecoder.this.mSeekStartMS != -1 && timestamp < MiHWDecoder.this.mSeekStartMS * 1000000) || (MiHWDecoder.this.mSeekEndMS != -1 && timestamp > MiHWDecoder.this.mSeekEndMS * 1000000)) {
                MiHWDecoder.this.getPlayer().getOneFrame();
            } else {
                MiHWDecoder miHWDecoder4 = MiHWDecoder.this;
                miHWDecoder4.onVideoFrameJni(miHWDecoder4.mContext, MiHWDecoder.this.mOriginalDrawer.getOutputTextureId(), GlUtil.mWidht, GlUtil.mHeight, timestamp / 1000000);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private GLHandler(Looper looper) {
            super(looper);
        }
    }

    public MiHWDecoder(boolean z4) {
        this.mVideoOnly = false;
        Logg.LogI("eglGetCurrentContext:" + EglBase.getCurrentContext());
        this.shader_egl_context = EglBase.getCurrentContext();
        this.mVideoOnly = z4;
    }

    public static /* synthetic */ int access$1008(MiHWDecoder miHWDecoder) {
        int i10 = miHWDecoder.mNums;
        miHWDecoder.mNums = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int access$908(MiHWDecoder miHWDecoder) {
        int i10 = miHWDecoder.mCaptureOne;
        miHWDecoder.mCaptureOne = i10 + 1;
        return i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:3:0x0004, B:4:0x001e, B:7:0x0027, B:9:0x002d, B:24:0x007b, B:17:0x003f, B:19:0x0047, B:21:0x0073, B:23:0x0078, B:14:0x0038, B:26:0x007f, B:28:0x0085, B:30:0x008b, B:44:0x00c6, B:36:0x0099, B:38:0x00a1, B:40:0x00bb, B:45:0x00c9, B:47:0x00e7, B:48:0x0104, B:50:0x013c, B:52:0x0148, B:54:0x017c, B:58:0x018f, B:60:0x0196, B:62:0x01a1, B:64:0x01a7, B:67:0x01b3, B:61:0x019c, B:41:0x00c0, B:33:0x0092), top: B:72:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:3:0x0004, B:4:0x001e, B:7:0x0027, B:9:0x002d, B:24:0x007b, B:17:0x003f, B:19:0x0047, B:21:0x0073, B:23:0x0078, B:14:0x0038, B:26:0x007f, B:28:0x0085, B:30:0x008b, B:44:0x00c6, B:36:0x0099, B:38:0x00a1, B:40:0x00bb, B:45:0x00c9, B:47:0x00e7, B:48:0x0104, B:50:0x013c, B:52:0x0148, B:54:0x017c, B:58:0x018f, B:60:0x0196, B:62:0x01a1, B:64:0x01a7, B:67:0x01b3, B:61:0x019c, B:41:0x00c0, B:33:0x0092), top: B:72:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0196 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:3:0x0004, B:4:0x001e, B:7:0x0027, B:9:0x002d, B:24:0x007b, B:17:0x003f, B:19:0x0047, B:21:0x0073, B:23:0x0078, B:14:0x0038, B:26:0x007f, B:28:0x0085, B:30:0x008b, B:44:0x00c6, B:36:0x0099, B:38:0x00a1, B:40:0x00bb, B:45:0x00c9, B:47:0x00e7, B:48:0x0104, B:50:0x013c, B:52:0x0148, B:54:0x017c, B:58:0x018f, B:60:0x0196, B:62:0x01a1, B:64:0x01a7, B:67:0x01b3, B:61:0x019c, B:41:0x00c0, B:33:0x0092), top: B:72:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019c A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:3:0x0004, B:4:0x001e, B:7:0x0027, B:9:0x002d, B:24:0x007b, B:17:0x003f, B:19:0x0047, B:21:0x0073, B:23:0x0078, B:14:0x0038, B:26:0x007f, B:28:0x0085, B:30:0x008b, B:44:0x00c6, B:36:0x0099, B:38:0x00a1, B:40:0x00bb, B:45:0x00c9, B:47:0x00e7, B:48:0x0104, B:50:0x013c, B:52:0x0148, B:54:0x017c, B:58:0x018f, B:60:0x0196, B:62:0x01a1, B:64:0x01a7, B:67:0x01b3, B:61:0x019c, B:41:0x00c0, B:33:0x0092), top: B:72:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a7 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:3:0x0004, B:4:0x001e, B:7:0x0027, B:9:0x002d, B:24:0x007b, B:17:0x003f, B:19:0x0047, B:21:0x0073, B:23:0x0078, B:14:0x0038, B:26:0x007f, B:28:0x0085, B:30:0x008b, B:44:0x00c6, B:36:0x0099, B:38:0x00a1, B:40:0x00bb, B:45:0x00c9, B:47:0x00e7, B:48:0x0104, B:50:0x013c, B:52:0x0148, B:54:0x017c, B:58:0x018f, B:60:0x0196, B:62:0x01a1, B:64:0x01a7, B:67:0x01b3, B:61:0x019c, B:41:0x00c0, B:33:0x0092), top: B:72:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean findHwCodec(String str, int i10, int i11, float f10, boolean z4) {
        String name;
        float f11;
        boolean z7;
        try {
            int iMax = Math.max(i10, i11);
            int iMin = Math.min(i10, i11);
            Logg.LogI("sdk version is: " + Build.VERSION.SDK_INT);
            for (int i12 = 0; i12 < MediaCodecList.getCodecCount(); i12++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i12);
                if (z4) {
                    if (codecInfoAt.isEncoder()) {
                        for (String str2 : codecInfoAt.getSupportedTypes()) {
                            Logg.LogI("codec name: " + str2 + " company:" + codecInfoAt.getName());
                            if (codecInfoAt.getName().contains("qcom")) {
                                this.mIsQcomm = true;
                            }
                        }
                    }
                } else if (codecInfoAt.isEncoder()) {
                }
            }
            int i13 = 0;
            while (true) {
                if (i13 >= MediaCodecList.getCodecCount()) {
                    break;
                }
                MediaCodecInfo codecInfoAt2 = MediaCodecList.getCodecInfoAt(i13);
                if (z4) {
                    if (codecInfoAt2.isEncoder()) {
                        String[] supportedTypes = codecInfoAt2.getSupportedTypes();
                        int length = supportedTypes.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length) {
                                name = null;
                                break;
                            }
                            String str3 = supportedTypes[i14];
                            Logg.LogI("codec name: " + str3);
                            if (str3.equals(str)) {
                                name = codecInfoAt2.getName();
                                break;
                            }
                            i14++;
                        }
                        if (name != null) {
                            Logg.LogI("Found candidate encoder " + name);
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt2.getCapabilitiesForType(str);
                            for (int i15 : capabilitiesForType.colorFormats) {
                                Logg.LogI("   Color: 0x" + Integer.toHexString(i15));
                            }
                            MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                            Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
                            Logg.LogI("support width lower: " + supportedWidths.getLower() + " upper: " + supportedWidths.getUpper());
                            if (iMax > ((Integer) supportedWidths.getUpper()).intValue() || iMax < ((Integer) supportedWidths.getLower()).intValue()) {
                                f11 = f10;
                                z7 = false;
                                if (videoCapabilities.areSizeAndRateSupported(iMax, iMin, f11)) {
                                    Logg.LogI("videoCapblility.areSizeAndRateSupported failed");
                                } else {
                                    Logg.LogI("videoCapblility.areSizeAndRateSupported OK");
                                }
                                if (!videoCapabilities.isSizeSupported(iMax, iMin)) {
                                    Logg.LogI("videoCapblility.isSizeSupported OK, :");
                                    GlUtil.mWidht = i10;
                                    GlUtil.mHeight = i11;
                                    return true;
                                }
                                if (z7) {
                                    Logg.LogI("videoCapblility.isSizeSupported failed but resolution OK");
                                    GlUtil.mWidht = i10;
                                    GlUtil.mHeight = i11;
                                    return true;
                                }
                            } else {
                                Range<Integer> supportedHeightsFor = videoCapabilities.getSupportedHeightsFor(iMax);
                                Logg.LogI("support height lower: " + supportedHeightsFor.getLower() + " upper:" + supportedHeightsFor.getUpper());
                                if (iMin <= ((Integer) supportedHeightsFor.getUpper()).intValue() && iMin >= ((Integer) supportedHeightsFor.getLower()).intValue()) {
                                    f11 = f10;
                                    z7 = true;
                                }
                                if (videoCapabilities.areSizeAndRateSupported(iMax, iMin, f11)) {
                                }
                                if (!videoCapabilities.isSizeSupported(iMax, iMin)) {
                                }
                            }
                        }
                    }
                    i13++;
                } else {
                    if (codecInfoAt2.isEncoder()) {
                    }
                    i13++;
                }
            }
            return false;
        } catch (Exception e) {
            Logg.LogE("find exception at findHwEncoder:" + e);
            return false;
        }
    }

    private static int selectTrack(MediaExtractor mediaExtractor) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i10 = 0; i10 < trackCount; i10++) {
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(i10);
            String string = trackFormat.getString(IMediaFormat.KEY_MIME);
            if (string.startsWith("video/")) {
                Logg.LogI("Extractor selected track " + i10 + " (" + string + "): " + trackFormat);
                return i10;
            }
        }
        return -1;
    }

    public void Play() {
        Surface surface = new Surface(this.mSurfaceTexture);
        try {
            MoviePlayer moviePlayer = new MoviePlayer(new File(this.mSourceFile), surface, this, this.mSeekStartMS, this.mVideoOnly);
            this.player = moviePlayer;
            if (this.mRecoderWidth == 0 || this.mRecoderHeight == 0) {
                this.mRecoderWidth = moviePlayer.getVideoWidth();
                this.mRecoderHeight = this.player.getVideoHeight();
            }
            MoviePlayer.PlayTask playTask = new MoviePlayer.PlayTask(this.player, this);
            this.mPlayTask = playTask;
            playTask.setLoopMode(this.mLoop);
            Logg.LogI("start play");
        } catch (IOException e) {
            Logg.LogE("Unable to play movie" + e);
            surface.release();
        }
    }

    public void frameReceived() {
        Logg.LogI("MiHWDecoder frameReceived! ");
        MoviePlayer.PlayTask playTask = this.mPlayTask;
        if (playTask != null) {
            playTask.frameReceived();
        }
    }

    public MoviePlayer getPlayer() {
        return this.player;
    }

    public int getVideoHeight() {
        Logg.LogI("getVideoHeight: " + GlUtil.mHeight);
        return GlUtil.mHeight;
    }

    public boolean getVideoInfo(String str) {
        MediaExtractor mediaExtractor;
        File file = new File(str);
        MediaExtractor mediaExtractor2 = null;
        try {
            mediaExtractor = new MediaExtractor();
        } catch (Exception unused) {
        }
        try {
            mediaExtractor.setDataSource(file.toString());
            int iSelectTrack = selectTrack(mediaExtractor);
            if (iSelectTrack < 0) {
                return false;
            }
            mediaExtractor.selectTrack(iSelectTrack);
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(iSelectTrack);
            GlUtil.mPictureRotation = 0;
            if (trackFormat.containsKey("rotation-degrees")) {
                GlUtil.mPictureRotation = trackFormat.getInteger("rotation-degrees");
            }
            GlUtil.mWidht = trackFormat.getInteger("width");
            GlUtil.mHeight = trackFormat.getInteger("height");
            Logg.LogI(" MoviePlayer play url " + file.getAbsolutePath() + " width " + GlUtil.mWidht + " height " + GlUtil.mHeight + " rotation " + GlUtil.mPictureRotation);
            mediaExtractor.release();
            return true;
        } catch (Exception unused2) {
            mediaExtractor2 = mediaExtractor;
            if (mediaExtractor2 != null) {
                mediaExtractor2.release();
            }
            return false;
        }
    }

    public int getVideoWidth() {
        Logg.LogI("getVideoWidth: " + GlUtil.mWidht);
        return GlUtil.mWidht;
    }

    public boolean isAvcDecoderSupported(int i10, int i11, float f10) {
        StringBuilder sbB = C0589l2.b(i10, i11, "width: ", ", height: ", ", frameRate: ");
        sbB.append(f10);
        Logg.LogI(sbB.toString());
        return findHwCodec("video/avc", i10, i11, f10, false);
    }

    public boolean isHevcDecoderSupported(int i10, int i11, float f10) {
        StringBuilder sbB = C0589l2.b(i10, i11, "width: ", ", height: ", ", frameRate: ");
        sbB.append(f10);
        Logg.LogI(sbB.toString());
        return findHwCodec("video/hevc", i10, i11, f10, false);
    }

    public boolean isMpeg4DecoderSupported(int i10, int i11, float f10) {
        StringBuilder sbB = C0589l2.b(i10, i11, "width: ", ", height: ", ", frameRate: ");
        sbB.append(f10);
        Logg.LogI(sbB.toString());
        return findHwCodec("video/avc", i10, i11, f10, false);
    }

    @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
    public void loopReset() {
    }

    @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
    public void onAudioFormat(MediaFormat mediaFormat) {
        this.mGlHandler.sendMessage(this.mGlHandler.obtainMessage(6, mediaFormat));
    }

    public native void onAudioFormatJni(long j10, int i10, int i11);

    @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
    public void onAudioFrame(MoviePlayer.MediaFrame mediaFrame) {
        this.mGlHandler.sendMessage(this.mGlHandler.obtainMessage(7, mediaFrame));
    }

    public native void onAudioFrameJni(long j10, byte[] bArr, int i10, long j11);

    @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
    public void onDecoderFinished() {
        Logg.LogE("onDecoderFinished! ");
        onDecoderFinishedJni(this.mContext);
    }

    public native void onDecoderFinishedJni(long j10);

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        Logg.LogI("MiHWDecoder onFrameAvailable ");
        if (this.mIsStarted) {
            this.mGlHandler.removeMessages(2);
            this.mGlHandler.sendEmptyMessage(2);
        }
    }

    @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
    public void onStreamDuration(long j10) {
        onStreamDurationJni(this.mContext, j10);
    }

    public native void onStreamDurationJni(long j10, long j11);

    @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
    public void onVideoCrop(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.mOriginalDrawer.cropSize(i10, i11, i12, i13, i14, i15);
    }

    @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
    public void onVideoFrame(int i10) {
        int i11 = this.mlastCount;
        if (i10 < i11) {
            i10 = i11 + 1;
        } else {
            this.mlastCount = i10;
        }
        this.mGlHandler.sendMessage(this.mGlHandler.obtainMessage(9, Integer.valueOf(i10)));
    }

    public native void onVideoFrameJni(long j10, int i10, int i11, int i12, long j11);

    public void pauseDecoder() {
        MoviePlayer moviePlayer;
        Logg.LogI("pauseDecoder");
        if (this.mIsStarted && (moviePlayer = this.player) != null) {
            moviePlayer.requestPause();
        }
    }

    @Override // com.xiaomi.mediacodec.MoviePlayer.PlayerFeedback
    public void playbackStopped(int i10) {
        Logg.LogI(" playbackStopped " + i10);
        if (i10 > 0) {
            this.mError = true;
        }
        GLHandler gLHandler = this.mGlHandler;
        if (gLHandler != null) {
            gLHandler.sendEmptyMessage(5);
            this.mGlHandler.sendEmptyMessage(4);
        }
    }

    @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
    public void postRender() {
    }

    @Override // com.xiaomi.mediacodec.MoviePlayer.FrameCallback
    public void preRender(long j10) {
    }

    public void resumeDecoder() {
        MoviePlayer moviePlayer;
        Logg.LogI("resumeDecoder");
        if (this.mIsStarted && (moviePlayer = this.player) != null) {
            moviePlayer.requestResume();
        }
    }

    public boolean seekTo(long j10, int i10) {
        Logg.LogI("MiHWDecoder seekTo: msec: " + j10 + " seekMode: " + i10);
        if (!this.mIsStarted) {
            this.mSeekStartMS = j10;
            startDecoder(this.mSourceFile, this.mContext);
        }
        MoviePlayer.PlayTask playTask = this.mPlayTask;
        if (playTask != null) {
            return playTask.seekTo(j10, i10);
        }
        return false;
    }

    public void setLoopMode(boolean z4) {
        Logg.LogI("setLoopMode: " + z4);
        this.mLoop = z4;
        MoviePlayer.PlayTask playTask = this.mPlayTask;
        if (playTask != null) {
            playTask.setLoopMode(z4);
        }
    }

    public void setTransferDurationTime(long j10, long j11) {
        StringBuilder sbC = C0589l2.c(j10, " startTransfer mSeekStartMS ", " mSeekEndMS ");
        sbC.append(j11);
        Logg.LogI(sbC.toString());
        this.mSeekStartMS = j10;
        this.mSeekEndMS = j11;
        Logg.LogI(" startTransfer mSeekStartMS " + this.mSeekStartMS + " mSeekEndMS " + this.mSeekEndMS);
    }

    public void startDecoder(String str, long j10) {
        if (str.isEmpty()) {
            Logg.LogI(" startDecoder sourcePath is empty !");
            return;
        }
        Logg.LogI(" startDecoder sourcePath: " + str + " context: " + j10);
        this.mOriginalDrawer = new OriginalRenderDrawer();
        this.mSourceFile = str;
        this.mContext = j10;
        this.mlastCount = 0;
        this.mIsStarted = true;
        this.mError = false;
        HandlerThread handlerThread = new HandlerThread("GL thread");
        this.mThread = handlerThread;
        handlerThread.start();
        GLHandler gLHandler = new GLHandler(this.mThread.getLooper());
        this.mGlHandler = gLHandler;
        Message messageObtainMessage = gLHandler.obtainMessage(1);
        this.mGlHandler.removeMessages(1);
        this.mGlHandler.sendMessage(messageObtainMessage);
        Logg.LogI(" startDecoder done");
        this.mPlayerExit = false;
    }

    public void stopDecoder() {
        Logg.LogI("stopDecoder");
        if (this.mIsStarted) {
            MoviePlayer moviePlayer = this.player;
            if (moviePlayer != null) {
                moviePlayer.requestStop();
            }
            this.mIsStarted = false;
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (!this.mPlayerExit && System.currentTimeMillis() - jCurrentTimeMillis <= 2000) {
            }
            HandlerThread handlerThread = this.mThread;
            if (handlerThread != null) {
                handlerThread.quitSafely();
                this.mGlHandler.removeCallbacksAndMessages(null);
                this.mThread = null;
                this.mGlHandler = null;
            }
            if (this.player != null) {
                this.player = null;
            }
            if (this.mPlayTask != null) {
                this.mPlayTask = null;
            }
            Logg.LogI("stopDecoder done");
        }
    }
}
