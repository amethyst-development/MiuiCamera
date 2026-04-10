package com.xiaomi.mediacodec;

import A.C0589l2;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.concurrent.futures.a;
import com.google.android.exoplayer2.C;
import com.xiaomi.mediacodec.EglBase;
import com.xiaomi.mediacodec.MoviePlayer;
import com.xiaomi.mediacodec.VideoEncoder;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes6.dex */
public class MiHWEncoder extends BaseRenderDrawer implements VideoEncoder.VideoEncoderCallBack {
    private static String TAG = "MiHWEncoder";
    private int af_Position;
    private int av_Position;
    long indexframe;
    private AudioEncoder mAudioEncoder;
    private int mBitrate;
    private String mCodecName;
    private EglBase mEgl;
    private boolean mError;
    private int mFps;
    private Handler mMsgHandler;
    private String mPath;
    private EglBase.Context mSharedContext;
    private int mTextureId;
    private HandlerThread mThread;
    private VideoEncoder mVideoEncoder;
    private int s_Texture;
    boolean encoded_end = false;
    long mJniContext = 0;
    private volatile boolean misStarted = false;
    private volatile boolean mEncodeExit = false;
    private volatile boolean mThreadHandlerExit = false;
    private volatile boolean mThreadHandlerStart = false;
    private int sample_rate = 44100;
    private final Semaphore semp = new Semaphore(2);
    private final Object mWaitEvent = new Object();
    private int mRotate = 0;
    long num = 0;
    int mCaptureOne = 0;

    public class MsgHandler extends Handler {
        public static final int MSG_AUDIO_FORMAT = 8;
        public static final int MSG_AUDIO_FRAME = 9;
        public static final int MSG_ENCODER_EOF = 7;
        public static final int MSG_FRAME = 5;
        public static final int MSG_QUIT = 6;
        public static final int MSG_START_RECORD = 1;
        public static final int MSG_STOP_RECORD = 2;
        public static final int MSG_UPDATE_CONTEXT = 3;
        public static final int MSG_UPDATE_SIZE = 4;

        public MsgHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    MiHWEncoder.this.prepareVideoEncoder((EglBase.Context) message.obj, message.arg1, message.arg2);
                    break;
                case 2:
                    MiHWEncoder.this.stopVideoEncoder();
                    break;
                case 3:
                    Logg.LogI(" TO update context");
                    MiHWEncoder.this.updateEglContext((EglBase.Context) message.obj);
                    break;
                case 4:
                    MiHWEncoder.this.updateChangedSize(message.arg1, message.arg2);
                    break;
                case 5:
                    MiHWEncoder.this.drawFrame(message.arg1, message.arg2);
                    break;
                case 6:
                    MiHWEncoder.this.quitLooper();
                    break;
                case 7:
                    MiHWEncoder.this.handleEncoderEOF();
                    break;
                case 8:
                    MiHWEncoder.this.handleAudioFormat((MediaFormat) message.obj);
                    break;
                case 9:
                    MiHWEncoder.this.handleAudioFrame((MoviePlayer.MediaFrame) message.obj);
                    break;
            }
        }
    }

    public MiHWEncoder() {
        this.mError = false;
        this.mError = false;
        Logg.LogI("eglGetCurrentContext:" + EglBase.getCurrentContext());
        this.mSharedContext = EglBase.getCurrentContext();
        HandlerThread handlerThread = new HandlerThread("encoder thread");
        this.mThread = handlerThread;
        handlerThread.start();
        this.mMsgHandler = new MsgHandler(this.mThread.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void drawFrame(long j10, int i10) {
        Logg.LogI("drawFrame timetamp:" + j10 + " texture id:" + i10);
        setInputTextureId(i10);
        this.mEgl.makeCurrent();
        VideoEncoder videoEncoder = this.mVideoEncoder;
        if (videoEncoder != null) {
            videoEncoder.drainEncoder(false);
        }
        onDraw();
        this.mEgl.setPresentTime(j10);
        this.mEgl.swapBuffers();
        OnVideoFrameCompeletedJni(this.mJniContext, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAudioFormat(MediaFormat mediaFormat) {
        VideoEncoder videoEncoder = this.mVideoEncoder;
        if (videoEncoder != null) {
            videoEncoder.addMediaTrack(mediaFormat);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAudioFrame(MoviePlayer.MediaFrame mediaFrame) {
        VideoEncoder videoEncoder = this.mVideoEncoder;
        if (videoEncoder != null) {
            videoEncoder.writeAudioSample(mediaFrame);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleEncoderEOF() {
        Logg.LogI("handleEncoderEOF ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void prepareVideoEncoder(EglBase.Context context, int i10, int i11) {
        this.mThreadHandlerStart = true;
        this.mVideoEncoder = new VideoEncoder(i10, i11, this.mFps, this.mBitrate, this.mRotate, this.mPath, this.mCodecName, this);
        if (this.mError) {
            this.mVideoEncoder = null;
        }
        EglBase eglBaseCreate = EglBase.create(context);
        this.mEgl = eglBaseCreate;
        try {
            eglBaseCreate.createSurface(this.mVideoEncoder.getInputSurface());
            this.mEgl.makeCurrent();
            onCreated();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void quitLooper() {
        Logg.LogI("to quitLooper encoder:" + this.mVideoEncoder + " mEgl:" + this.mEgl);
        VideoEncoder videoEncoder = this.mVideoEncoder;
        if (videoEncoder != null) {
            videoEncoder.drainEncoder(true);
            this.mVideoEncoder.release();
            this.mVideoEncoder = null;
            Logg.LogI("to quitLooper encoder222:" + this.mVideoEncoder + " mEgl:" + this.mEgl);
        }
        AudioEncoder audioEncoder = this.mAudioEncoder;
        if (audioEncoder != null) {
            audioEncoder.releaseMedicacodec();
        }
        destroy();
        EglBase eglBase = this.mEgl;
        if (eglBase != null) {
            eglBase.release();
            this.mEgl = null;
        }
        this.mThreadHandlerExit = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopVideoEncoder() {
        Logg.LogI("to signal stop encoder:" + this.mVideoEncoder);
        VideoEncoder videoEncoder = this.mVideoEncoder;
        if (videoEncoder != null) {
            videoEncoder.stopEncoder();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateChangedSize(int i10, int i11) {
        onChanged(i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateEglContext(EglBase.Context context) {
        this.mEgl.release();
        EglBase eglBaseCreate = EglBase.create(context);
        this.mEgl = eglBaseCreate;
        eglBaseCreate.createSurface(this.mVideoEncoder.getInputSurface());
        this.mEgl.makeCurrent();
    }

    public boolean CreateEncoder(int i10, int i11, int i12, int i13, int i14, String str, String str2, long j10) {
        StringBuilder sbB = C0589l2.b(i10, i11, "CreateEncoder: width:", " height:", " fps:");
        a.h(sbB, i12, " bit:", i13, " path:");
        sbB.append(str);
        sbB.append(" codec name:");
        sbB.append(str2);
        Logg.LogI(sbB.toString());
        this.mJniContext = j10;
        setParams(str2, i10, i11, i12, i13, i14, str);
        AudioEncoder audioEncoder = new AudioEncoder();
        this.mAudioEncoder = audioEncoder;
        audioEncoder.SetEncoderDataCallback(this);
        this.mAudioEncoder.initMediacodec(this.sample_rate);
        return true;
    }

    public boolean EncodeAudioData(byte[] bArr, int i10, int i11, int i12, double d) {
        Logg.LogI("jni EncodeAudioData() size: " + i10 + "timeStamp:" + d);
        return this.mAudioEncoder.encodecPcmToAAc(i10, bArr, d);
    }

    public boolean EncodeVideoData(int i10, long j10) {
        Logg.LogI("java EncodeVideoData: texture_id:" + i10 + " timestamp:" + j10);
        drawTexture(j10, null, i10);
        return true;
    }

    public void Flush() {
        Logg.LogI("java Flush():");
        stopRecord();
        if (this.mEncodeExit) {
            return;
        }
        quit();
        this.mThread.quitSafely();
        this.mEncodeExit = true;
    }

    public native void OnVideoEncoderEOFJni(long j10);

    public native void OnVideoEncoderErrorJni(long j10);

    public native void OnVideoFrameCompeletedJni(long j10, long j11);

    public void Release() {
        Logg.LogI("java Release()");
        if (!this.mEncodeExit) {
            quit();
            this.mThread.quitSafely();
        }
        if (this.mThreadHandlerStart) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (!this.mThreadHandlerExit && System.currentTimeMillis() - jCurrentTimeMillis <= C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
            }
        }
    }

    public void addAudioFormat(Object obj) {
        if (obj == null) {
            return;
        }
        this.mMsgHandler.sendMessage(this.mMsgHandler.obtainMessage(8, obj));
    }

    public void addAudioFrame(Object obj) {
        this.mMsgHandler.sendMessage(this.mMsgHandler.obtainMessage(9, obj));
    }

    @Override // com.xiaomi.mediacodec.BaseRenderDrawer
    public void create() {
    }

    @Override // com.xiaomi.mediacodec.BaseRenderDrawer
    public void draw(long j10, float[] fArr) {
        this.mMsgHandler.sendMessage(this.mMsgHandler.obtainMessage(5, (int) j10, this.mTextureId));
    }

    public void drawTexture(long j10, float[] fArr, int i10) {
        try {
            this.semp.acquire();
            StringBuilder sb2 = new StringBuilder("drawTexture timestamp :");
            sb2.append(j10);
            sb2.append(" drawTexture indexframe:");
            long j11 = this.indexframe;
            this.indexframe = j11 + 1;
            sb2.append(j11);
            Logg.LogI(sb2.toString());
            this.mMsgHandler.sendMessage(this.mMsgHandler.obtainMessage(5, (int) j10, i10));
            this.indexframe++;
        } catch (InterruptedException unused) {
            Logg.LogI("drawTexture timestamp faild:" + j10);
        }
    }

    @Override // com.xiaomi.mediacodec.BaseRenderDrawer
    public String getFragmentSource() {
        return "precision mediump float;\nvarying vec2 v_texPo;\nuniform sampler2D s_Texture;\nvoid main() {\n   vec4 tc = texture2D(s_Texture, v_texPo);\n   gl_FragColor = texture2D(s_Texture, v_texPo);\n}";
    }

    @Override // com.xiaomi.mediacodec.BaseRenderDrawer
    public int getOutputTextureId() {
        return this.mTextureId;
    }

    @Override // com.xiaomi.mediacodec.BaseRenderDrawer
    public String getVertexSource() {
        return "attribute vec4 av_Position; attribute vec2 af_Position; varying vec2 v_texPo; void main() {     v_texPo = af_Position;     gl_Position = av_Position; }";
    }

    @Override // com.xiaomi.mediacodec.BaseRenderDrawer
    public void onChanged(int i10, int i11) {
    }

    @Override // com.xiaomi.mediacodec.BaseRenderDrawer
    public void onCreated() {
        this.mProgram = GlesUtil.createProgram(getVertexSource(), getFragmentSource());
        initVertexBufferObjects();
        this.av_Position = GLES20.glGetAttribLocation(this.mProgram, "av_Position");
        this.af_Position = GLES20.glGetAttribLocation(this.mProgram, "af_Position");
        this.s_Texture = GLES20.glGetUniformLocation(this.mProgram, "s_Texture");
        Logg.LogI("onCreated: av_Position " + this.av_Position);
        Logg.LogI("onCreated: af_Position " + this.af_Position);
        Logg.LogI("onCreated: s_Texture " + this.s_Texture);
        Logg.LogI("onCreated: error " + GLES20.glGetError());
    }

    @Override // com.xiaomi.mediacodec.BaseRenderDrawer
    public void onCroped(int i10, int i11, int i12, int i13, int i14, int i15) {
    }

    @Override // com.xiaomi.mediacodec.BaseRenderDrawer
    public void onDraw() {
        clear();
        useProgram();
        viewPort(0, 0, this.width, this.height);
        GLES20.glEnableVertexAttribArray(this.av_Position);
        GLES20.glEnableVertexAttribArray(this.af_Position);
        GLES20.glBindBuffer(34962, this.mVertexBufferId);
        GLES20.glVertexAttribPointer(this.av_Position, 2, 5126, false, 0, 0);
        GLES20.glBindBuffer(34962, this.mDisplayTextureBufferId);
        GLES20.glVertexAttribPointer(this.af_Position, 2, 5126, false, 0, 0);
        GLES20.glBindBuffer(34962, 0);
        GLES20.glGenerateMipmap(3553);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.mTextureId);
        GLES20.glUniform1i(this.s_Texture, 0);
        GLES20.glDrawArrays(5, 0, this.VertexCount);
        GLES20.glFinish();
        GLES20.glDisableVertexAttribArray(this.av_Position);
        GLES20.glDisableVertexAttribArray(this.af_Position);
        GLES20.glBindTexture(3553, 0);
    }

    @Override // com.xiaomi.mediacodec.VideoEncoder.VideoEncoderCallBack
    public void onVideoEncodedFrame(boolean z4) {
        Logg.LogI("video encoded one frame ");
        this.semp.release();
    }

    @Override // com.xiaomi.mediacodec.VideoEncoder.VideoEncoderCallBack
    public void onVideoEncoderEOF() {
        Logg.LogI("on recv encoder eof");
        if (this.encoded_end) {
            OnVideoEncoderEOFJni(this.mJniContext);
        } else {
            this.encoded_end = true;
        }
    }

    @Override // com.xiaomi.mediacodec.VideoEncoder.VideoEncoderCallBack
    public void onVideoEncoderError(int i10) {
        Logg.LogE("video encoder setup failed ");
        this.mError = true;
        OnVideoEncoderErrorJni(this.mJniContext);
    }

    public void quit() {
        Logg.LogI(" to quit Recoder thread ");
        Handler handler = this.mMsgHandler;
        handler.sendMessage(handler.obtainMessage(6));
    }

    @Override // com.xiaomi.mediacodec.BaseRenderDrawer
    public void release() {
    }

    @Override // com.xiaomi.mediacodec.BaseRenderDrawer
    public void setInputTextureId(int i10) {
        this.mTextureId = i10;
        Logg.LogI("setInputTextureId: " + i10);
    }

    public void setParams(String str, int i10, int i11, int i12, int i13, int i14, String str2) {
        this.mPath = str2;
        this.width = i10;
        this.height = i11;
        this.mFps = i12;
        this.mBitrate = i13;
        this.mCodecName = str;
        this.mRotate = i14;
    }

    @Override // com.xiaomi.mediacodec.BaseRenderDrawer
    public void setReserverResolution(boolean z4) {
    }

    public void startRecord() {
        Logg.LogI("java startRecord context : ");
        if (this.mEncodeExit) {
            return;
        }
        this.misStarted = true;
        this.mMsgHandler.sendMessage(this.mMsgHandler.obtainMessage(1, this.width, this.height, this.mSharedContext));
    }

    public void stopRecord() {
        if (this.misStarted) {
            Logg.LogI("stopRecord");
            Handler handler = this.mMsgHandler;
            handler.sendMessage(handler.obtainMessage(2));
            while (!this.encoded_end) {
                synchronized (this.mWaitEvent) {
                    try {
                        Logg.LogI("wait encoder end callback");
                        this.mWaitEvent.wait(10L);
                    } catch (InterruptedException e) {
                        Logg.LogI(" found InterruptedException exception at doExtract " + e);
                    }
                }
            }
            this.misStarted = false;
        }
    }

    @Override // com.xiaomi.mediacodec.BaseRenderDrawer
    public void surfaceChangedSize(int i10, int i11) {
        this.width = i10;
        this.height = i11;
    }
}
