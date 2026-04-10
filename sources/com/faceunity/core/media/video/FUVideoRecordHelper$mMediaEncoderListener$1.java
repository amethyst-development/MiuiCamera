package com.faceunity.core.media.video;

import We.s;
import android.opengl.EGL14;
import com.faceunity.core.media.video.FUVideoRecordHelper;
import com.faceunity.core.media.video.encoder.MediaEncoder;
import com.faceunity.core.media.video.encoder.MediaVideoEncoder;
import com.faceunity.core.weight.GLTextureView;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/faceunity/core/media/video/FUVideoRecordHelper$mMediaEncoderListener$1", "Lcom/faceunity/core/media/video/encoder/MediaEncoder$MediaEncoderListener;", "Lcom/faceunity/core/media/video/encoder/MediaEncoder;", "encoder", "LWe/s;", "onPrepared", "(Lcom/faceunity/core/media/video/encoder/MediaEncoder;)V", "onStopped", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUVideoRecordHelper$mMediaEncoderListener$1 implements MediaEncoder.MediaEncoderListener {
    final /* synthetic */ FUVideoRecordHelper this$0;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public FUVideoRecordHelper$mMediaEncoderListener$1(FUVideoRecordHelper fUVideoRecordHelper) {
        this.this$0 = fUVideoRecordHelper;
    }

    @Override // com.faceunity.core.media.video.encoder.MediaEncoder.MediaEncoderListener
    public void onPrepared(final MediaEncoder encoder) {
        GLTextureView gLTextureView;
        l.f(encoder, "encoder");
        if (!(encoder instanceof MediaVideoEncoder) || (gLTextureView = this.this$0.mGLTextureView) == null) {
            return;
        }
        gLTextureView.queueEvent(new Runnable() { // from class: com.faceunity.core.media.video.FUVideoRecordHelper$mMediaEncoderListener$1$onPrepared$1
            @Override // java.lang.Runnable
            public final void run() {
                ((MediaVideoEncoder) encoder).setEglContext(EGL14.eglGetCurrentContext());
                synchronized (this.this$0.this$0.mRecordLock) {
                    this.this$0.this$0.mVideoEncoder = (MediaVideoEncoder) encoder;
                    s sVar = s.f9920a;
                }
                FUVideoRecordHelper.OnVideoRecordingListener onVideoRecordingListener = this.this$0.this$0.mOnVideoRecordingListener;
                if (onVideoRecordingListener != null) {
                    onVideoRecordingListener.onPrepared();
                }
            }
        });
    }

    @Override // com.faceunity.core.media.video.encoder.MediaEncoder.MediaEncoderListener
    public void onStopped(final MediaEncoder encoder) {
        GLTextureView gLTextureView;
        l.f(encoder, "encoder");
        CountDownLatch countDownLatch = this.this$0.mCountDownLatch;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        if ((encoder instanceof MediaVideoEncoder) && (gLTextureView = this.this$0.mGLTextureView) != null) {
            gLTextureView.queueEvent(new Runnable() { // from class: com.faceunity.core.media.video.FUVideoRecordHelper$mMediaEncoderListener$1$onStopped$1
                @Override // java.lang.Runnable
                public final void run() {
                    ((MediaVideoEncoder) encoder).releaseGL();
                }
            });
        }
        CountDownLatch countDownLatch2 = this.this$0.mCountDownLatch;
        if ((countDownLatch2 != null ? countDownLatch2.getCount() : 0L) == 0) {
            this.this$0.mCountDownLatch = null;
            FUVideoRecordHelper.OnVideoRecordingListener onVideoRecordingListener = this.this$0.mOnVideoRecordingListener;
            if (onVideoRecordingListener != null) {
                onVideoRecordingListener.onFinish(this.this$0.mOutputFile);
            }
            this.this$0.mIsRecording = false;
        }
    }
}
