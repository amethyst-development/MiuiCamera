package com.faceunity.pta_helper.pic;

import K2.j;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import com.faceunity.pta_helper.NotProguard;
import com.faceunity.pta_helper.gles.ProgramTexture2d;
import com.faceunity.pta_helper.gles.ProgramTextureOES;
import com.faceunity.pta_helper.gles.core.GlUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PictureEncoder {
    private static int[] sFBOId = new int[1];
    private static int[] sFBOTextureId = new int[1];

    public interface OnEncoderPictureListener {
        void onEncoderPictureListener(Bitmap bitmap);
    }

    static {
        System.loadLibrary("FUP2AHelper");
    }

    private static native int authCheck();

    public static void encodeYUV420SP(byte[] bArr, int[] iArr, int i10, int i11) {
        int i12 = i10 * i11;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = 0;
            while (i16 < i10) {
                int i17 = iArr[i14];
                int i18 = (16711680 & i17) >> 16;
                int i19 = (65280 & i17) >> 8;
                int i20 = 255;
                int i21 = i17 & 255;
                int iC = (j.c(i21, 25, (i19 * 129) + (i18 * 66), 128) >> 8) + 16;
                int iC2 = (j.c(i21, 112, (i18 * (-38)) - (i19 * 74), 128) >> 8) + 128;
                int i22 = (((((i18 * 112) - (i19 * 94)) - (i21 * 18)) + 128) >> 8) + 128;
                int i23 = i13 + 1;
                if (iC < 0) {
                    iC = 0;
                } else if (iC > 255) {
                    iC = 255;
                }
                bArr[i13] = (byte) iC;
                if (i15 % 2 == 0 && i14 % 2 == 0) {
                    int i24 = i12 + 1;
                    if (i22 < 0) {
                        i22 = 0;
                    } else if (i22 > 255) {
                        i22 = 255;
                    }
                    bArr[i12] = (byte) i22;
                    i12 += 2;
                    if (iC2 < 0) {
                        i20 = 0;
                    } else if (iC2 <= 255) {
                        i20 = iC2;
                    }
                    bArr[i24] = (byte) i20;
                }
                i14++;
                i16++;
                i13 = i23;
            }
        }
    }

    public static void encoderPicture(int i10, float[] fArr, float[] fArr2, final int i11, final int i12, final OnEncoderPictureListener onEncoderPictureListener) {
        if (authCheck() == 0) {
            throw new RuntimeException("Authentication failure");
        }
        final IntBuffer intBufferAllocate = IntBuffer.allocate(i11 * i12);
        GlUtil.createFBO(sFBOTextureId, sFBOId, i11, i12);
        GLES20.glBindFramebuffer(36160, sFBOId[0]);
        int[] iArr = new int[4];
        GLES20.glGetIntegerv(2978, iArr, 0);
        GLES20.glViewport(0, 0, i11, i12);
        new ProgramTexture2d().drawFrame(i10, fArr, fArr2);
        GLES20.glReadPixels(0, 0, i11, i12, 6408, 5121, intBufferAllocate);
        GLES20.glFinish();
        new Thread(new Runnable() { // from class: com.faceunity.pta_helper.pic.PictureEncoder.1
            @Override // java.lang.Runnable
            @NotProguard
            public void run() {
                int i13;
                int[] iArr2 = new int[i11 * i12];
                int[] iArrArray = intBufferAllocate.array();
                int i14 = 0;
                while (true) {
                    i13 = i12;
                    if (i14 >= i13) {
                        break;
                    }
                    int i15 = i11;
                    int i16 = i14 * i15;
                    int i17 = ((i13 - i14) - 1) * i15;
                    for (int i18 = 0; i18 < i11; i18++) {
                        int i19 = iArrArray[i16 + i18];
                        iArr2[i17 + i18] = (i19 & (-16711936)) | ((i19 << 16) & 16711680) | ((i19 >> 16) & 255);
                    }
                    i14++;
                }
                int i20 = i11;
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap bitmapCopy = Bitmap.createBitmap(iArr2, i20, i13, config).copy(config, true);
                OnEncoderPictureListener onEncoderPictureListener2 = onEncoderPictureListener;
                if (onEncoderPictureListener2 != null) {
                    onEncoderPictureListener2.onEncoderPictureListener(bitmapCopy);
                }
            }
        }).start();
        GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteTextures(1, sFBOTextureId, 0);
        GLES20.glDeleteFramebuffers(1, sFBOId, 0);
    }

    public static byte[] getNV21(int i10, int i11, Bitmap bitmap) {
        int i12 = i10 * i11;
        int[] iArr = new int[i12];
        bitmap.getPixels(iArr, 0, i10, 0, 0, i10, i11);
        byte[] bArr = new byte[(i12 * 3) / 2];
        encodeYUV420SP(bArr, iArr, i10, i11);
        bitmap.recycle();
        return bArr;
    }

    public static void glReadBitmap(int i10, float[] fArr, float[] fArr2, final int i11, final int i12, final OnEncoderPictureListener onEncoderPictureListener, boolean z4) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexImage2D(3553, 0, 6408, i11, i12, 0, 6408, 5121, null);
        int[] iArr2 = new int[1];
        GLES20.glGenFramebuffers(1, iArr2, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glBindFramebuffer(36160, iArr2[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr[0], 0);
        int[] iArr3 = new int[4];
        GLES20.glGetIntegerv(2978, iArr3, 0);
        GLES20.glViewport(0, 0, i11, i12);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        if (z4) {
            new ProgramTextureOES().drawFrame(i10, fArr, fArr2);
        } else {
            new ProgramTexture2d().drawFrame(i10, fArr, fArr2);
        }
        final ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i11 * i12 * 4);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        GLES20.glFinish();
        GLES20.glReadPixels(0, 0, i11, i12, 6408, 5121, byteBufferAllocateDirect);
        GlUtil.checkGlError("glReadPixels");
        byteBufferAllocateDirect.rewind();
        GLES20.glViewport(iArr3[0], iArr3[1], iArr3[2], iArr3[3]);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteTextures(1, iArr, 0);
        GLES20.glDeleteFramebuffers(1, iArr2, 0);
        new Thread(new Runnable() { // from class: com.faceunity.pta_helper.pic.PictureEncoder.2
            @Override // java.lang.Runnable
            @NotProguard
            public void run() {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
                Matrix matrix = new Matrix();
                matrix.preScale(1.0f, -1.0f);
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, false);
                bitmapCreateBitmap.recycle();
                OnEncoderPictureListener onEncoderPictureListener2 = onEncoderPictureListener;
                if (onEncoderPictureListener2 != null) {
                    onEncoderPictureListener2.onEncoderPictureListener(bitmapCreateBitmap2);
                }
            }
        }).start();
    }
}
