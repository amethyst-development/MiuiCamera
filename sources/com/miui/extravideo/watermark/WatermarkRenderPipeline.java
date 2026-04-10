package com.miui.extravideo.watermark;

import android.graphics.Bitmap;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.faceunity.core.camera.FUCameraConstants;
import com.miui.extravideo.watermark.gles.EglCore;
import com.miui.extravideo.watermark.gles.GLFrameBuffer;
import com.miui.extravideo.watermark.gles.OpenGlUtils;
import com.miui.extravideo.watermark.gles.PbufferSurface;
import com.miui.extravideo.watermark.render.RgbToYuvRender;
import com.miui.extravideo.watermark.render.WatermarkTextureRenderExt;
import com.miui.extravideo.watermark.render.YuvTextureJNI;
import com.miui.extravideo.watermark.render.YuvToRgbRender;
import com.xiaomi.gl.MIGL;

/* JADX INFO: loaded from: classes4.dex */
public class WatermarkRenderPipeline {
    private EglCore mEglCore;
    private int mParentH;
    private int mParentW;
    private GLFrameBuffer mPostFrameBuffer;
    private GLFrameBuffer mPreFrameBuffer;
    private PbufferSurface mRenderSurface;
    private RgbToYuvRender mRgbToYuvRender;
    private int mWatermarkBitmapTexId;
    private int mWatermarkH;
    private int[] mWatermarkRange;
    private int mWatermarkRotation;
    private WatermarkTextureRenderExt mWatermarkTextureRenderExt;
    private int mWatermarkW;
    private YuvToRgbRender mYuvToRgbRender;

    public static int[] calcDualCameraWatermarkLocation(int i10, int i11, int i12, int i13, float f10, float f11, float f12) {
        float fMin = Math.min(i10, i11) / 720.0f;
        int i14 = (int) (f10 * fMin * 1.0f);
        return new int[]{Math.round(f11 * fMin) & (-2), Math.round(f12 * fMin) & (-2), (int) ((i14 * i12) / i13), i14};
    }

    private void checkPostFrameBuffer(int i10, int i11) {
        GLFrameBuffer gLFrameBuffer = this.mPostFrameBuffer;
        if (gLFrameBuffer != null && gLFrameBuffer.getWidth() == i10 && this.mPostFrameBuffer.getHeight() == i11) {
            return;
        }
        GLFrameBuffer gLFrameBuffer2 = this.mPostFrameBuffer;
        if (gLFrameBuffer2 != null) {
            gLFrameBuffer2.release();
        }
        this.mPostFrameBuffer = new GLFrameBuffer(i10, i11);
    }

    private void checkPreFrameBuffer(int i10, int i11) {
        GLFrameBuffer gLFrameBuffer = this.mPreFrameBuffer;
        if (gLFrameBuffer != null && gLFrameBuffer.getWidth() == i10 && this.mPreFrameBuffer.getHeight() == i11) {
            return;
        }
        GLFrameBuffer gLFrameBuffer2 = this.mPreFrameBuffer;
        if (gLFrameBuffer2 != null) {
            gLFrameBuffer2.release();
        }
        this.mPreFrameBuffer = new GLFrameBuffer(i10, i11);
    }

    private void initEGL(EGLContext eGLContext) {
        if (this.mEglCore == null) {
            this.mEglCore = new EglCore(eGLContext, 2);
        }
        if (this.mRenderSurface == null) {
            this.mRenderSurface = new PbufferSurface(this.mEglCore, 1, 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int[] getWatermarkRange(int i10, int i11, int i12, boolean z4, boolean z7) {
        return getWatermarkRange(i10, i11, (i12 + FUCameraConstants.FRONT_CAMERA_ORIENTATION) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY, z4, z7, 0.11f);
    }

    public void init(int i10, int i11, Bitmap bitmap, float[] fArr, int i12) {
        int i13;
        int i14;
        this.mParentW = i10;
        this.mParentH = i11;
        this.mWatermarkRotation = i12;
        initEGL(null);
        int[] watermarkRange = getWatermarkRange(i10, i11, i12, true, false);
        this.mWatermarkRange = watermarkRange;
        this.mWatermarkW = watermarkRange[2];
        this.mWatermarkH = watermarkRange[3];
        this.mRenderSurface.makeCurrent();
        this.mPreFrameBuffer = new GLFrameBuffer(this.mWatermarkW, this.mWatermarkH);
        this.mPostFrameBuffer = new GLFrameBuffer(this.mWatermarkW, this.mWatermarkH);
        this.mYuvToRgbRender = new YuvToRgbRender();
        this.mRgbToYuvRender = new RgbToYuvRender();
        int i15 = this.mWatermarkRotation;
        if ((i15 + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY == 90 || (i15 + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY == 270) {
            i13 = i10;
            i14 = i11;
        } else {
            i14 = i10;
            i13 = i11;
        }
        int[] iArrCalcDualCameraWatermarkLocation = calcDualCameraWatermarkLocation(i14, i13, bitmap.getWidth(), bitmap.getHeight(), fArr[0], fArr[1], fArr[2]);
        int i16 = iArrCalcDualCameraWatermarkLocation[0];
        int[] iArr = this.mWatermarkRange;
        iArrCalcDualCameraWatermarkLocation[0] = i16 - iArr[4];
        iArrCalcDualCameraWatermarkLocation[1] = iArrCalcDualCameraWatermarkLocation[1] - iArr[5];
        int i17 = this.mWatermarkW;
        int i18 = this.mWatermarkH;
        int i19 = i17 > i18 ? i17 : i18;
        if (i17 > i18) {
            i17 = i18;
        }
        this.mWatermarkTextureRenderExt = new WatermarkTextureRenderExt(i19, i17, iArrCalcDualCameraWatermarkLocation);
        this.mWatermarkBitmapTexId = OpenGlUtils.loadTexture(bitmap, -1, true);
        this.mRenderSurface.makeNothingCurrent();
    }

    public void process(byte[] bArr) {
        this.mRenderSurface.makeCurrent();
        checkPreFrameBuffer(this.mWatermarkW, this.mWatermarkH);
        MIGL.glBindFramebuffer(this.mPreFrameBuffer.getFrameBufferId());
        GLES20.glViewport(0, 0, this.mWatermarkW, this.mWatermarkH);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        this.mYuvToRgbRender.draw(bArr, this.mParentW, this.mParentH, this.mWatermarkRange);
        this.mWatermarkTextureRenderExt.draw(this.mWatermarkBitmapTexId, this.mWatermarkRotation);
        MIGL.glBindFramebuffer(0);
        checkPostFrameBuffer(this.mWatermarkW, this.mWatermarkH);
        MIGL.glBindFramebuffer(this.mPostFrameBuffer.getFrameBufferId());
        GLES20.glViewport(0, 0, this.mWatermarkW, this.mWatermarkH);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        this.mRgbToYuvRender.draw(this.mPreFrameBuffer.getFrameBufferTextureId(), this.mWatermarkW, this.mWatermarkH);
        int[] iArr = this.mWatermarkRange;
        int i10 = iArr[1];
        int i11 = this.mParentW;
        int i12 = iArr[0];
        YuvTextureJNI.merge(this.mWatermarkW, this.mWatermarkH, (i10 * i11) + i12, ((i10 >> 1) * i11) + i12);
        MIGL.glBindFramebuffer(0);
        this.mRenderSurface.makeNothingCurrent();
    }

    public void release() {
        PbufferSurface pbufferSurface = this.mRenderSurface;
        if (pbufferSurface != null) {
            pbufferSurface.release();
            this.mRenderSurface = null;
        }
        EglCore eglCore = this.mEglCore;
        if (eglCore != null) {
            eglCore.release();
            this.mEglCore = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int[] getWatermarkRange(int i10, int i11, int i12, boolean z4, boolean z7, float f10) {
        boolean z10;
        boolean z11;
        int[] iArr = new int[6];
        if (i12 != 0) {
            if (i12 != 90) {
                if (i12 != 180) {
                    if (i12 == 270) {
                        if (z4 && z7) {
                            iArr[0] = 0;
                            int i13 = (int) (i11 * f10);
                            iArr[1] = i11 - i13;
                            iArr[2] = i10;
                            iArr[3] = i13;
                        } else if (z4) {
                            iArr[0] = 0;
                            int i14 = (int) (i11 * f10);
                            iArr[1] = i11 - i14;
                            iArr[2] = i10 / 2;
                            iArr[3] = i14;
                        } else {
                            int i15 = i10 / 2;
                            iArr[0] = i15;
                            int i16 = (int) (i11 * f10);
                            iArr[1] = i11 - i16;
                            iArr[2] = i15;
                            iArr[3] = i16;
                            z10 = true;
                            z11 = z10;
                        }
                        z11 = true;
                        z10 = false;
                    }
                } else if (z4 && z7) {
                    iArr[0] = 0;
                    iArr[1] = 0;
                    iArr[2] = (int) (i10 * f10);
                    iArr[3] = i11;
                } else if (z4) {
                    iArr[0] = 0;
                    iArr[1] = 0;
                    iArr[2] = (int) (i10 * f10);
                    iArr[3] = (int) (i11 * 0.6f);
                } else {
                    iArr[0] = 0;
                    int i17 = i11 / 2;
                    iArr[1] = i17;
                    iArr[2] = (int) (i10 * f10);
                    iArr[3] = i17;
                    z11 = true;
                    z10 = false;
                }
            } else if (z4 && z7) {
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = i10;
                iArr[3] = (int) (i11 * f10);
            } else if (z4) {
                int i18 = i10 / 2;
                iArr[0] = i18;
                iArr[1] = 0;
                iArr[2] = i18;
                iArr[3] = (int) (i11 * f10);
                z10 = true;
                z11 = false;
            } else {
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = i10 / 2;
                iArr[3] = (int) (i11 * f10);
            }
            z10 = false;
            z11 = z10;
        } else {
            if (z4 && z7) {
                int i19 = (int) (i10 * f10);
                iArr[0] = i10 - i19;
                iArr[1] = 0;
                iArr[2] = i19;
                iArr[3] = i11;
            } else if (z4) {
                int i20 = (int) (i10 * f10);
                iArr[0] = i10 - i20;
                float f11 = i11;
                iArr[1] = (int) (0.4f * f11);
                iArr[2] = i20;
                iArr[3] = (int) (f11 * 0.6f);
                z10 = true;
                z11 = z10;
            } else {
                int i21 = (int) (i10 * f10);
                iArr[0] = i10 - i21;
                iArr[1] = 0;
                iArr[2] = i21;
                iArr[3] = i11 / 2;
            }
            z10 = true;
            z11 = false;
        }
        int i22 = (iArr[0] / 2) * 2;
        iArr[0] = i22;
        iArr[1] = (iArr[1] / 2) * 2;
        int i23 = (iArr[2] / 4) * 4;
        iArr[2] = i23;
        iArr[3] = (iArr[3] / 4) * 4;
        if (!z10 || i22 + i23 == i10) {
            iArr[4] = 0;
        } else {
            iArr[4] = Math.abs((i10 - i22) - i23);
        }
        if (z11) {
            int i24 = iArr[1];
            int i25 = iArr[3];
            if (i24 + i25 != i11) {
                iArr[5] = Math.abs((i11 - i24) - i25);
            } else {
                iArr[5] = 0;
            }
        }
        return iArr;
    }
}
