package com.faceunity.core.media.photo;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import com.faceunity.toolbox.async.FUSerialScheduler;
import com.faceunity.toolbox.program.FUProgramTexture2d;
import com.faceunity.toolbox.program.FUProgramTexture2dWithAlpha;
import com.faceunity.toolbox.program.FUProgramTextureOES;
import com.faceunity.toolbox.utils.FUGLUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/faceunity/core/media/photo/FUPhotoRecordHelper;", "", "<init>", "()V", "Lcom/faceunity/core/media/photo/FUPhotoRecordHelper$RecordData;", "recordData", "Ljava/nio/ByteBuffer;", "buffer", "LWe/s;", "getBitmapFromBuffer", "(Lcom/faceunity/core/media/photo/FUPhotoRecordHelper$RecordData;Ljava/nio/ByteBuffer;)V", "Lcom/faceunity/core/media/photo/FUPhotoRecordHelper$OnPhotoRecordingListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "bindListener", "(Lcom/faceunity/core/media/photo/FUPhotoRecordHelper$OnPhotoRecordingListener;)V", "release", "sendRecordingData", "(Lcom/faceunity/core/media/photo/FUPhotoRecordHelper$RecordData;)V", "mOnPhotoRecordingListener", "Lcom/faceunity/core/media/photo/FUPhotoRecordHelper$OnPhotoRecordingListener;", "OnPhotoRecordingListener", "RecordData", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUPhotoRecordHelper {
    private OnPhotoRecordingListener mOnPhotoRecordingListener;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/faceunity/core/media/photo/FUPhotoRecordHelper$OnPhotoRecordingListener;", "", "Landroid/graphics/Bitmap;", "bitmap", "", "tag", "LWe/s;", "onRecordSuccess", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public interface OnPhotoRecordingListener {
        void onRecordSuccess(Bitmap bitmap, String tag);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getBitmapFromBuffer(RecordData recordData, ByteBuffer buffer) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(recordData.getTexWidth(), recordData.getTexHeight(), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(buffer);
        Matrix matrix = new Matrix();
        matrix.preScale(1.0f, -1.0f);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, false);
        bitmapCreateBitmap.recycle();
        OnPhotoRecordingListener onPhotoRecordingListener = this.mOnPhotoRecordingListener;
        if (onPhotoRecordingListener != null) {
            onPhotoRecordingListener.onRecordSuccess(bitmapCreateBitmap2, recordData.getTag());
        }
    }

    public final void bindListener(OnPhotoRecordingListener listener) {
        this.mOnPhotoRecordingListener = listener;
    }

    public final void release() {
        this.mOnPhotoRecordingListener = null;
    }

    public final void sendRecordingData(final RecordData recordData) {
        l.f(recordData, "recordData");
        int texWidth = recordData.getTexWidth();
        int texHeight = recordData.getTexHeight();
        int texId = recordData.getTexId();
        float[] texMatrix = recordData.getTexMatrix();
        float[] mvpMatrix = recordData.getMvpMatrix();
        boolean isOES = recordData.getIsOES();
        boolean isAlpha = recordData.getIsAlpha();
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glActiveTexture(33984);
        GLES20.glTexImage2D(3553, 0, 6408, texWidth, texHeight, 0, 6408, 5121, null);
        int[] iArr2 = new int[1];
        GLES20.glGenFramebuffers(1, iArr2, 0);
        GLES20.glBindFramebuffer(36160, iArr2[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr[0], 0);
        int[] iArr3 = new int[4];
        GLES20.glGetIntegerv(2978, iArr3, 0);
        GLES20.glViewport(0, 0, texWidth, texHeight);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        if (isOES) {
            new FUProgramTextureOES().drawFrame(texId, texMatrix, mvpMatrix);
        } else if (isAlpha) {
            new FUProgramTexture2d().drawFrame(texId, texMatrix, mvpMatrix);
        } else {
            new FUProgramTexture2dWithAlpha().drawFrame(texId, texMatrix, mvpMatrix);
        }
        final ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(texWidth * texHeight * 4);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        GLES20.glFinish();
        GLES20.glReadPixels(0, 0, texWidth, texHeight, 6408, 5121, byteBufferAllocateDirect);
        FUGLUtils.checkGlError("glReadPixels");
        byteBufferAllocateDirect.rewind();
        GLES20.glViewport(iArr3[0], iArr3[1], iArr3[2], iArr3[3]);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteTextures(1, iArr, 0);
        GLES20.glDeleteFramebuffers(1, iArr2, 0);
        if (recordData.getIsSynchronize()) {
            getBitmapFromBuffer(recordData, byteBufferAllocateDirect);
        } else {
            new FUSerialScheduler().execute(new Runnable() { // from class: com.faceunity.core.media.photo.FUPhotoRecordHelper.sendRecordingData.1
                @Override // java.lang.Runnable
                public final void run() {
                    FUPhotoRecordHelper fUPhotoRecordHelper = FUPhotoRecordHelper.this;
                    RecordData recordData2 = recordData;
                    ByteBuffer buffer = byteBufferAllocateDirect;
                    l.e(buffer, "buffer");
                    fUPhotoRecordHelper.getBitmapFromBuffer(recordData2, buffer);
                }
            });
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B/\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tB\u0007\b\u0002¢\u0006\u0002\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!¨\u0006("}, d2 = {"Lcom/faceunity/core/media/photo/FUPhotoRecordHelper$RecordData;", "", "texId", "", "texMatrix", "", "mvpMatrix", "texWidth", "texHeight", "(I[F[FII)V", "()V", "isAlpha", "", "()Z", "setAlpha", "(Z)V", "isOES", "setOES", "isSynchronize", "setSynchronize", "getMvpMatrix", "()[F", "setMvpMatrix", "([F)V", "tag", "", "getTag", "()Ljava/lang/String;", "setTag", "(Ljava/lang/String;)V", "getTexHeight", "()I", "setTexHeight", "(I)V", "getTexId", "setTexId", "getTexMatrix", "setTexMatrix", "getTexWidth", "setTexWidth", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final class RecordData {
        private boolean isAlpha;
        private boolean isOES;
        private boolean isSynchronize;
        private float[] mvpMatrix;
        private String tag;
        private int texHeight;
        private int texId;
        private float[] texMatrix;
        private int texWidth;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private RecordData() {
            this.tag = String.valueOf(System.currentTimeMillis());
        }

        public final float[] getMvpMatrix() {
            return this.mvpMatrix;
        }

        public final String getTag() {
            return this.tag;
        }

        public final int getTexHeight() {
            return this.texHeight;
        }

        public final int getTexId() {
            return this.texId;
        }

        public final float[] getTexMatrix() {
            return this.texMatrix;
        }

        public final int getTexWidth() {
            return this.texWidth;
        }

        /* JADX INFO: renamed from: isAlpha, reason: from getter */
        public final boolean getIsAlpha() {
            return this.isAlpha;
        }

        /* JADX INFO: renamed from: isOES, reason: from getter */
        public final boolean getIsOES() {
            return this.isOES;
        }

        /* JADX INFO: renamed from: isSynchronize, reason: from getter */
        public final boolean getIsSynchronize() {
            return this.isSynchronize;
        }

        public final void setAlpha(boolean z4) {
            this.isAlpha = z4;
        }

        public final void setMvpMatrix(float[] fArr) {
            this.mvpMatrix = fArr;
        }

        public final void setOES(boolean z4) {
            this.isOES = z4;
        }

        public final void setSynchronize(boolean z4) {
            this.isSynchronize = z4;
        }

        public final void setTag(String str) {
            l.f(str, "<set-?>");
            this.tag = str;
        }

        public final void setTexHeight(int i10) {
            this.texHeight = i10;
        }

        public final void setTexId(int i10) {
            this.texId = i10;
        }

        public final void setTexMatrix(float[] fArr) {
            this.texMatrix = fArr;
        }

        public final void setTexWidth(int i10) {
            this.texWidth = i10;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public RecordData(int i10, float[] texMatrix, float[] mvpMatrix, int i11, int i12) {
            this();
            l.f(texMatrix, "texMatrix");
            l.f(mvpMatrix, "mvpMatrix");
            this.texId = i10;
            this.texMatrix = texMatrix;
            this.mvpMatrix = mvpMatrix;
            this.texWidth = i11;
            this.texHeight = i12;
        }
    }
}
