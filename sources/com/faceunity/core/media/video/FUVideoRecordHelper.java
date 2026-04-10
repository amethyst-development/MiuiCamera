package com.faceunity.core.media.video;

import We.s;
import android.media.MediaMetadataRetriever;
import android.opengl.Matrix;
import android.util.Log;
import com.faceunity.core.FURenderConstants;
import com.faceunity.core.media.video.encoder.MediaAudioEncoder;
import com.faceunity.core.media.video.encoder.MediaMuxerWrapper;
import com.faceunity.core.media.video.encoder.MediaVideoEncoder;
import com.faceunity.core.weight.GLTextureView;
import com.faceunity.toolbox.media.FUMediaUtils;
import com.faceunity.toolbox.utils.FUDecimalUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0006*\u00019\u0018\u0000 <2\u00020\u0001:\u0002<=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J%\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u000f\u0010\u0014J%\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0003R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\"R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00105\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lcom/faceunity/core/media/video/FUVideoRecordHelper;", "", "<init>", "()V", "Lcom/faceunity/core/media/video/FUVideoRecordHelper$OnVideoRecordingListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "LWe/s;", "bindListener", "(Lcom/faceunity/core/media/video/FUVideoRecordHelper$OnVideoRecordingListener;)V", "release", "Lcom/faceunity/core/weight/GLTextureView;", "textureView", "", "width", "height", "prepareRecording", "(Lcom/faceunity/core/weight/GLTextureView;II)V", "glSurfaceView", "", "filePath", "(Lcom/faceunity/core/weight/GLTextureView;IILjava/lang/String;)V", "texId", "", "texMatrix", "mvpMatrix", "frameAvailableSoon", "(I[F[F)V", "stopRecording", "mOnVideoRecordingListener", "Lcom/faceunity/core/media/video/FUVideoRecordHelper$OnVideoRecordingListener;", "mGLTextureView", "Lcom/faceunity/core/weight/GLTextureView;", "", "mIsRecording", "Z", "isStopRecording", "", "mFrameAvailableTime", "J", "mOutputFileDir", "Ljava/lang/String;", "Ljava/io/File;", "mOutputFile", "Ljava/io/File;", "Lcom/faceunity/core/media/video/encoder/MediaMuxerWrapper;", "mMuxer", "Lcom/faceunity/core/media/video/encoder/MediaMuxerWrapper;", "Lcom/faceunity/core/media/video/encoder/MediaVideoEncoder;", "mVideoEncoder", "Lcom/faceunity/core/media/video/encoder/MediaVideoEncoder;", "Ljava/util/concurrent/CountDownLatch;", "mCountDownLatch", "Ljava/util/concurrent/CountDownLatch;", "mRecordLock", "Ljava/lang/Object;", "mVideoOrientation", "I", "com/faceunity/core/media/video/FUVideoRecordHelper$mMediaEncoderListener$1", "mMediaEncoderListener", "Lcom/faceunity/core/media/video/FUVideoRecordHelper$mMediaEncoderListener$1;", "Companion", "OnVideoRecordingListener", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUVideoRecordHelper {
    private static final String TAG = "KIT_FUVideoRecordHelper";
    private volatile boolean isStopRecording;
    private volatile CountDownLatch mCountDownLatch;
    private volatile long mFrameAvailableTime;
    private GLTextureView mGLTextureView;
    private volatile boolean mIsRecording;
    private MediaMuxerWrapper mMuxer;
    private OnVideoRecordingListener mOnVideoRecordingListener;
    private volatile File mOutputFile;
    private MediaVideoEncoder mVideoEncoder;
    private int mVideoOrientation;
    private final String mOutputFileDir = "record";
    private final Object mRecordLock = new Object();
    private final FUVideoRecordHelper$mMediaEncoderListener$1 mMediaEncoderListener = new FUVideoRecordHelper$mMediaEncoderListener$1(this);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/faceunity/core/media/video/FUVideoRecordHelper$OnVideoRecordingListener;", "", "LWe/s;", "onPrepared", "()V", "", "time", "onProcess", "(Ljava/lang/Long;)V", "Ljava/io/File;", "file", "onFinish", "(Ljava/io/File;)V", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public interface OnVideoRecordingListener {
        void onFinish(File file);

        void onPrepared();

        void onProcess(Long time);
    }

    public final void bindListener(OnVideoRecordingListener listener) {
        this.mOnVideoRecordingListener = listener;
    }

    public final void frameAvailableSoon(int texId, float[] texMatrix, float[] mvpMatrix) {
        OnVideoRecordingListener onVideoRecordingListener;
        l.f(texMatrix, "texMatrix");
        l.f(mvpMatrix, "mvpMatrix");
        synchronized (this.mRecordLock) {
            try {
                MediaVideoEncoder mediaVideoEncoder = this.mVideoEncoder;
                if (mediaVideoEncoder != null) {
                    if (this.mFrameAvailableTime == 0) {
                        this.mFrameAvailableTime = System.currentTimeMillis();
                    }
                    float[] fArrCopyArray = FUDecimalUtils.copyArray(mvpMatrix);
                    int i10 = this.mVideoOrientation;
                    if (i10 == 90) {
                        Matrix.rotateM(fArrCopyArray, 0, 270.0f, 0.0f, 0.0f, 1.0f);
                    } else if (i10 == 180) {
                        Matrix.rotateM(fArrCopyArray, 0, 180.0f, 0.0f, 0.0f, 1.0f);
                    } else if (i10 == 270) {
                        Matrix.rotateM(fArrCopyArray, 0, 90.0f, 0.0f, 0.0f, 1.0f);
                    }
                    mediaVideoEncoder.frameAvailableSoon(texId, texMatrix, fArrCopyArray);
                    if (!this.isStopRecording && (onVideoRecordingListener = this.mOnVideoRecordingListener) != null) {
                        onVideoRecordingListener.onProcess(Long.valueOf(System.currentTimeMillis() - this.mFrameAvailableTime));
                    }
                    s sVar = s.f9920a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void prepareRecording(GLTextureView textureView, int width, int height) {
        l.f(textureView, "textureView");
        if (this.mIsRecording) {
            Log.e(TAG, "startRecording failed ,VideoRecordHelper has  Recording now");
            return;
        }
        this.mIsRecording = true;
        this.mGLTextureView = textureView;
        this.isStopRecording = false;
        this.mFrameAvailableTime = 0L;
        try {
            this.mOutputFile = FUMediaUtils.getCacheVideoFile(FURenderConstants.getApplication(), this.mOutputFileDir);
            File file = this.mOutputFile;
            l.c(file);
            this.mMuxer = new MediaMuxerWrapper(file.getAbsolutePath());
            this.mCountDownLatch = new CountDownLatch(2);
            new MediaVideoEncoder(this.mMuxer, this.mMediaEncoderListener, (width << 1) >> 1, (height << 1) >> 1);
            new MediaAudioEncoder(this.mMuxer, this.mMediaEncoderListener);
            MediaMuxerWrapper mediaMuxerWrapper = this.mMuxer;
            if (mediaMuxerWrapper != null) {
                mediaMuxerWrapper.prepare();
            }
            MediaMuxerWrapper mediaMuxerWrapper2 = this.mMuxer;
            if (mediaMuxerWrapper2 != null) {
                mediaMuxerWrapper2.startRecording();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public final void release() {
        this.mOnVideoRecordingListener = null;
        this.mGLTextureView = null;
        stopRecording();
    }

    public final void stopRecording() {
        this.isStopRecording = true;
        MediaMuxerWrapper mediaMuxerWrapper = this.mMuxer;
        if (mediaMuxerWrapper != null) {
            synchronized (this.mRecordLock) {
                this.mVideoEncoder = null;
                s sVar = s.f9920a;
            }
            mediaMuxerWrapper.stopRecording();
        }
        this.mMuxer = null;
    }

    public final void prepareRecording(GLTextureView glSurfaceView, int width, int height, String filePath) {
        l.f(glSurfaceView, "glSurfaceView");
        l.f(filePath, "filePath");
        if (this.mIsRecording) {
            Log.e(TAG, "startRecording failed ,VideoRecordHelper has  Recording now");
            return;
        }
        this.mIsRecording = true;
        this.mGLTextureView = glSurfaceView;
        this.isStopRecording = false;
        this.mFrameAvailableTime = 0L;
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    mediaMetadataRetriever.setDataSource(filePath);
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(24);
                    l.c(strExtractMetadata);
                    this.mVideoOrientation = Integer.parseInt(strExtractMetadata);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.mOutputFile = FUMediaUtils.getCacheVideoFile(FURenderConstants.getApplication(), this.mOutputFileDir);
                File file = this.mOutputFile;
                l.c(file);
                this.mMuxer = new MediaMuxerWrapper(file.getAbsolutePath());
                this.mCountDownLatch = new CountDownLatch(2);
                int i10 = this.mVideoOrientation;
                int i11 = (i10 == 0 || i10 == 180) ? width : height;
                if (i10 == 0 || i10 == 180) {
                    width = height;
                }
                new MediaVideoEncoder(this.mMuxer, this.mMediaEncoderListener, (i11 << 1) >> 1, (width << 1) >> 1);
                new MediaAudioEncoder(this.mMuxer, this.mMediaEncoderListener);
                MediaMuxerWrapper mediaMuxerWrapper = this.mMuxer;
                l.c(mediaMuxerWrapper);
                mediaMuxerWrapper.prepare();
                MediaMuxerWrapper mediaMuxerWrapper2 = this.mMuxer;
                l.c(mediaMuxerWrapper2);
                mediaMuxerWrapper2.startRecording();
            } finally {
                mediaMetadataRetriever.release();
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }
}
