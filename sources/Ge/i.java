package Ge;

import A.C0589l2;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.annotation.NonNull;
import androidx.work.Data;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f3142a = Wb.f.e("camera.debug.lut", 0);
    public static final float[] b = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float[] f3143c = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
    public static final float[] d = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    public static final int[] e = {12324, 8, 12323, 8, 12322, 8, 12325, 0, 12321, 0, 12352, 4, 12326, 0, 12344};

    public static void a(int i10, int i11, int i12, int i13) throws IllegalStateException {
        GLES20.glBindTexture(3553, i11);
        MIGL.checkGlErrorAndExit("glBindTexture");
        MIGL.checkTextureValid(i11);
        GLES20.glTexImage2D(3553, 0, 6408, i12, i13, 0, 6408, 5121, null);
        MIGL.checkGlErrorAndExit("glTexImage2D");
        MIGL.glBindFramebuffer(i10);
        MIGL.checkGlErrorAndExit("glBindFramebuffer");
        MIGL.checkTextureValid(i11);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i11, 0);
        MIGL.checkTextureValid(i11);
        int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        boolean z4 = MIGL.checkGlError(null) != 0;
        if (iGlCheckFramebufferStatus == 36053 || !z4) {
            MIGL.glBindFramebuffer(0);
            return;
        }
        StringBuilder sbB = C0589l2.b(i10, i11, "fbo: ", " texture: ", " width: ");
        sbB.append(i12);
        sbB.append(" height: ");
        sbB.append(i13);
        LogRE.d("GLUtils", sbB.toString());
        throw new IllegalStateException(K2.j.g(iGlCheckFramebufferStatus, "Failed to create frame buffers: status = ", "; gl error "));
    }

    public static FloatBuffer b(float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        return floatBufferAsFloatBuffer;
    }

    public static boolean c(int i10, int i11, int[] iArr, int[] iArr2) {
        if (iArr.length != 1) {
            return false;
        }
        try {
            d(3553, iArr2);
            MIGL.checkGlErrorAndExit("createTextures2D");
            MIGL.checkTextureValid(iArr2[0]);
            int iGlGenFramebuffers = MIGL.glGenFramebuffers("GLUtils");
            iArr[0] = iGlGenFramebuffers;
            a(iGlGenFramebuffers, iArr2[0], i10, i11);
            return true;
        } catch (IllegalStateException e2) {
            Log.e("GLUtils", "createFrameBuffers: " + e2.getMessage(), new Object[0]);
            MIGL.glDeleteTextures(iArr2, "createFrameBuffers");
            MIGL.glDeleteFramebuffers(iArr, "createFrameBuffers");
            return false;
        }
    }

    public static void d(int i10, @NonNull int[] iArr) {
        for (int i11 = 0; i11 < iArr.length; i11++) {
            int iGlGenTextures = MIGL.glGenTextures("GLUtils");
            GLES20.glBindTexture(i10, iGlGenTextures);
            GLES20.glTexParameteri(i10, 10242, 33071);
            GLES20.glTexParameteri(i10, 10243, 33071);
            GLES20.glTexParameteri(i10, 10241, 9729);
            GLES20.glTexParameteri(i10, Data.MAX_DATA_BYTES, 9729);
            iArr[i11] = iGlGenTextures;
        }
    }

    public static void e(int i10, int i11, float[] fArr) {
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
        Matrix.scaleM(fArr, 0, i10, i11, 1.0f);
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
    }
}
