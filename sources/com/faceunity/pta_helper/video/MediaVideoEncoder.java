package com.faceunity.pta_helper.video;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.util.Log;
import android.view.Surface;
import com.faceunity.pta_helper.gles.ProgramTexture2d;
import com.faceunity.pta_helper.gles.core.GlUtil;
import com.faceunity.pta_helper.video.MediaEncoder;
import java.io.IOException;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
public class MediaVideoEncoder extends MediaEncoder {
    private static final float BPP = 0.25f;
    private static final boolean DEBUG = false;
    private static final int FRAME_RATE = 25;
    private static final String MIME_TYPE = "video/avc";
    private static final String TAG = "MediaVideoEncoder";
    protected static int[] recognizedFormats = {2130708361};
    private Map<String, Integer> config;
    private int cropX;
    private int cropY;
    private int[] mFBOId;
    private int mFrameCount;
    private final int mHeight;
    private RenderHandler mRenderHandler;
    private Surface mSurface;
    private int[] mTextureId;
    private final int mWidth;
    private ProgramTexture2d program;
    private int textureHeight;
    private int textureWidth;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MediaVideoEncoder(MediaMuxerWrapper mediaMuxerWrapper, MediaEncoder.MediaEncoderListener mediaEncoderListener, int i10, int i11) {
        this(mediaMuxerWrapper, mediaEncoderListener, i10, i11, 0, 0, i10, i11);
    }

    private int calcBitRate() {
        int i10 = (int) (this.mWidth * 6.25f * this.mHeight);
        Log.i(TAG, String.format("bitrate=%5.2f[Mbps]", Float.valueOf((i10 / 1024.0f) / 1024.0f)));
        return i10;
    }

    private Integer getValueOrDefault(String str, int i10) {
        Integer num;
        Map<String, Integer> map = this.config;
        return (map == null || (num = map.get(str)) == null) ? Integer.valueOf(i10) : num;
    }

    private static final boolean isRecognizedViewoFormat(int i10) {
        int[] iArr = recognizedFormats;
        int length = iArr != null ? iArr.length : 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (recognizedFormats[i11] == i10) {
                return true;
            }
        }
        return false;
    }

    public static final int selectColorFormat(MediaCodecInfo mediaCodecInfo, String str) {
        try {
            Thread.currentThread().setPriority(10);
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
            Thread.currentThread().setPriority(5);
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int[] iArr = capabilitiesForType.colorFormats;
                if (i11 >= iArr.length) {
                    break;
                }
                int i12 = iArr[i11];
                if (isRecognizedViewoFormat(i12)) {
                    i10 = i12;
                    break;
                }
                i11++;
            }
            if (i10 == 0) {
                Log.e(TAG, "couldn't find a good color format for " + mediaCodecInfo.getName() + " / " + str);
            }
            return i10;
        } catch (Throwable th2) {
            Thread.currentThread().setPriority(5);
            throw th2;
        }
    }

    public static final MediaCodecInfo selectVideoCodec(String str) {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i10 = 0; i10 < codecCount; i10++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i10);
            if (codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str2.equalsIgnoreCase(str) && selectColorFormat(codecInfoAt, str) > 0) {
                        return codecInfoAt;
                    }
                }
            }
        }
        return null;
    }

    public boolean frameAvailableSoon(int i10, float[] fArr, float[] fArr2) {
        boolean zFrameAvailableSoon = super.frameAvailableSoon();
        if (zFrameAvailableSoon) {
            int[] iArr = new int[4];
            GLES20.glGetIntegerv(2978, iArr, 0);
            GLES20.glBindFramebuffer(36160, this.mFBOId[0]);
            GLES20.glViewport(this.cropX, this.cropY, this.textureWidth, this.textureHeight);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16384);
            this.program.drawFrame(i10, fArr, fArr2);
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
            int i11 = this.mFrameCount;
            this.mFrameCount = i11 + 1;
            if (i11 < 3) {
                return true;
            }
            this.isEncode = true;
            if (this.interval != 0) {
                getPTSUs();
            }
            this.mRenderHandler.draw(this.mTextureId[0], GlUtil.IDENTITY_MATRIX, fArr2);
            GLES20.glFinish();
        }
        return zFrameAvailableSoon;
    }

    @Override // com.faceunity.pta_helper.video.MediaEncoder
    public void prepare() throws IOException {
        this.mTrackIndex = -1;
        this.mIsEOS = false;
        this.mMuxerStarted = false;
        if (selectVideoCodec("video/avc") == null) {
            Log.e(TAG, "Unable to find an appropriate codec for video/avc");
            return;
        }
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", this.mWidth, this.mHeight);
        mediaFormatCreateVideoFormat.setInteger("color-format", getValueOrDefault("color-format", 2130708361).intValue());
        mediaFormatCreateVideoFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, getValueOrDefault(IjkMediaMeta.IJKM_KEY_BITRATE, calcBitRate()).intValue());
        mediaFormatCreateVideoFormat.setInteger("frame-rate", getValueOrDefault("frame-rate", 25).intValue());
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", getValueOrDefault("i-frame-interval", 10).intValue());
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
        this.mMediaCodec = mediaCodecCreateEncoderByType;
        mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        this.mSurface = this.mMediaCodec.createInputSurface();
        this.mMediaCodec.start();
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
        Surface surface = this.mSurface;
        if (surface != null) {
            surface.release();
            this.mSurface = null;
        }
        RenderHandler renderHandler = this.mRenderHandler;
        if (renderHandler != null) {
            renderHandler.release();
            this.mRenderHandler = null;
        }
        GlUtil.deleteFBO(this.mFBOId);
        GlUtil.deleteTextureId(this.mTextureId);
        ProgramTexture2d programTexture2d = this.program;
        if (programTexture2d != null) {
            programTexture2d.release();
        }
        this.mFrameCount = 0;
        super.release();
    }

    public void setEglContext(EGLContext eGLContext) {
        int[] iArr = new int[1];
        this.mTextureId = iArr;
        int[] iArr2 = new int[1];
        this.mFBOId = iArr2;
        GlUtil.createFBO(iArr, iArr2, this.mWidth, this.mHeight);
        this.program = new ProgramTexture2d();
        this.mRenderHandler.setEglContext(eGLContext, this.mSurface, true);
    }

    public void setMediaFormatConfig(Map<String, Integer> map) {
        this.config = map;
    }

    @Override // com.faceunity.pta_helper.video.MediaEncoder
    public void signalEndOfInputStream() {
        this.mMediaCodec.signalEndOfInputStream();
        this.mIsEOS = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public MediaVideoEncoder(MediaMuxerWrapper mediaMuxerWrapper, MediaEncoder.MediaEncoderListener mediaEncoderListener, int i10, int i11, int i12, int i13, int i14, int i15) {
        super(mediaMuxerWrapper, mediaEncoderListener);
        this.mWidth = i10;
        this.mHeight = i11;
        this.mRenderHandler = RenderHandler.createHandler(TAG);
        this.cropX = i12;
        this.cropY = i13;
        this.textureWidth = i14;
        this.textureHeight = i15;
    }
}
