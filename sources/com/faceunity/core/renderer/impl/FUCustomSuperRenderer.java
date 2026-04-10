package com.faceunity.core.renderer.impl;

import Ag.a;
import We.f;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.EGLConfig;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.faceunity.core.camera.FUCamera;
import com.faceunity.core.camera.FUCameraConstants;
import com.faceunity.core.camera.entity.FUCameraConfig;
import com.faceunity.core.camera.entity.FUCameraPreviewData;
import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import com.faceunity.core.camera.listener.OnFUCameraListener;
import com.faceunity.core.entity.FURenderInputData;
import com.faceunity.core.entity.FURenderOutputData;
import com.faceunity.core.enumeration.FUExternalInputEnum;
import com.faceunity.core.enumeration.FUInputBufferEnum;
import com.faceunity.core.enumeration.FUInputTextureEnum;
import com.faceunity.core.enumeration.FUTransformMatrixEnum;
import com.faceunity.core.media.photo.FUPhotoRecordHelper;
import com.faceunity.core.renderer.base.FUAbstractRenderer;
import com.faceunity.core.renderer.utils.FULimitFpsUtil;
import com.faceunity.core.weight.GLTextureView;
import com.faceunity.toolbox.program.FUProgramTexture2d;
import com.faceunity.toolbox.program.FUProgramTextureOES;
import com.faceunity.toolbox.utils.FUDecimalUtils;
import com.faceunity.toolbox.utils.FUGLUtils;
import com.xiaomi.onetrack.c.ah;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0097\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\n*\u0003jmp\u0018\u00002\u00020\u0001:\u0002wxB\u001d\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0014\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0014¢\u0006\u0004\b#\u0010\u0013J\u000f\u0010$\u001a\u00020\fH\u0014¢\u0006\u0004\b$\u0010\u0013J\u0015\u0010'\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\f¢\u0006\u0004\b)\u0010\u0013J\u0015\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J)\u0010/\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010.\u001a\u00020\u0019H\u0007¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\fH\u0016¢\u0006\u0004\b1\u0010\u0013J\u000f\u00102\u001a\u00020\fH\u0016¢\u0006\u0004\b2\u0010\u0013J\u000f\u00103\u001a\u00020\fH\u0002¢\u0006\u0004\b3\u0010\u0013J\u000f\u00104\u001a\u00020\fH\u0002¢\u0006\u0004\b4\u0010\u0013J\u000f\u00105\u001a\u00020\fH\u0002¢\u0006\u0004\b5\u0010\u0013J\u000f\u00106\u001a\u00020\fH\u0002¢\u0006\u0004\b6\u0010\u0013J\u000f\u00107\u001a\u00020\fH\u0002¢\u0006\u0004\b7\u0010\u0013J\u000f\u00108\u001a\u00020\fH\u0002¢\u0006\u0004\b8\u0010\u0013R\u0016\u00109\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010DR\u0016\u0010F\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010DR\u0016\u0010G\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010BR\u0018\u0010H\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010M\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010BR\u0016\u0010N\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010DR\u001b\u0010R\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010\"R\u001b\u0010W\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010P\u001a\u0004\bU\u0010VR#\u0010]\u001a\n Y*\u0004\u0018\u00010X0X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010P\u001a\u0004\b[\u0010\\R\u001b\u0010`\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010P\u001a\u0004\b_\u0010\"R\u001b\u0010e\u001a\u00020a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010P\u001a\u0004\bc\u0010dR\u0018\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010i\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010BR\u0014\u0010k\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010n\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010q\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010s\u001a\u0004\bt\u0010uR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010D\u001a\u0004\bv\u0010\u001f¨\u0006y"}, d2 = {"Lcom/faceunity/core/renderer/impl/FUCustomSuperRenderer;", "Lcom/faceunity/core/renderer/base/FUAbstractRenderer;", "Lcom/faceunity/core/renderer/impl/FUCustomSuperRenderer$RendererModeEnum;", "mode", "", "needCacheLastFrame", "<init>", "(Lcom/faceunity/core/renderer/impl/FUCustomSuperRenderer$RendererModeEnum;Z)V", "Lcom/faceunity/core/renderer/impl/FUCustomSuperRenderer$RendererTypeEnum;", "type", "setDefaultRenderType", "(Lcom/faceunity/core/renderer/impl/FUCustomSuperRenderer$RendererTypeEnum;)Lcom/faceunity/core/renderer/impl/FUCustomSuperRenderer;", "LWe/s;", "switchRendererType", "(Lcom/faceunity/core/renderer/impl/FUCustomSuperRenderer$RendererTypeEnum;)V", "enable", "setRendererKitPrepare", "(Z)V", "release", "()V", "releaseGLResource", "Landroid/opengl/EGLConfig;", ah.f20051a, "surfaceCreated", "(Landroid/opengl/EGLConfig;)V", "", "width", "height", "surfaceChanged", "(II)V", "isRenderEnvironmentPrepare", "()Z", "Lcom/faceunity/core/entity/FURenderInputData;", "buildFURenderInputData", "()Lcom/faceunity/core/entity/FURenderInputData;", "drawRenderFrame", "drawFrameComplete", "Lcom/faceunity/core/camera/entity/FUCameraConfig;", "cameraConfig", "bindCameraConfig", "(Lcom/faceunity/core/camera/entity/FUCameraConfig;)Lcom/faceunity/core/renderer/impl/FUCustomSuperRenderer;", "switchCamera", "", "zoomRatio", "setZoomRatio", "(F)V", "fps", "setEmptyTextureConfig", "(III)Lcom/faceunity/core/renderer/impl/FUCustomSuperRenderer;", "resumeRender", "pauseRender", "openCamera", "closeCamera", "releaseCamera", "deleteCacheBitmapTexId", "cacheLastBitmap", "drawCacheBitmap", "mRendererProcessType", "Lcom/faceunity/core/renderer/impl/FUCustomSuperRenderer$RendererTypeEnum;", "Lcom/faceunity/toolbox/program/FUProgramTexture2d;", "mProgramTexture2d", "Lcom/faceunity/toolbox/program/FUProgramTexture2d;", "Lcom/faceunity/toolbox/program/FUProgramTextureOES;", "mProgramTextureOES", "Lcom/faceunity/toolbox/program/FUProgramTextureOES;", "mFaceUnity2DTexId", "I", "isActivityPause", "Z", "hasProgramDrawFaceUnityTexId", "hasRendererKitPrepare", "mCameraTextId", "mFUCameraConfig", "Lcom/faceunity/core/camera/entity/FUCameraConfig;", "Lcom/faceunity/core/camera/FUCamera;", "mFUCamera", "Lcom/faceunity/core/camera/FUCamera;", "mDeviceOrientation", "mFUCameraPrepare", "mFUCameraInputData$delegate", "LWe/f;", "getMFUCameraInputData", "mFUCameraInputData", "Landroid/hardware/SensorManager;", "mSensorManager$delegate", "getMSensorManager", "()Landroid/hardware/SensorManager;", "mSensorManager", "Landroid/hardware/Sensor;", "kotlin.jvm.PlatformType", "mSensor$delegate", "getMSensor", "()Landroid/hardware/Sensor;", "mSensor", "mEmptyTextureInputData$delegate", "getMEmptyTextureInputData", "mEmptyTextureInputData", "Lcom/faceunity/core/media/photo/FUPhotoRecordHelper;", "mFUPhotoRecordHelper$delegate", "getMFUPhotoRecordHelper", "()Lcom/faceunity/core/media/photo/FUPhotoRecordHelper;", "mFUPhotoRecordHelper", "Landroid/graphics/Bitmap;", "mCacheBitmap", "Landroid/graphics/Bitmap;", "mCacheBitmapTexId", "com/faceunity/core/renderer/impl/FUCustomSuperRenderer$mOnFUCameraListener$1", "mOnFUCameraListener", "Lcom/faceunity/core/renderer/impl/FUCustomSuperRenderer$mOnFUCameraListener$1;", "com/faceunity/core/renderer/impl/FUCustomSuperRenderer$mSensorEventListener$1", "mSensorEventListener", "Lcom/faceunity/core/renderer/impl/FUCustomSuperRenderer$mSensorEventListener$1;", "com/faceunity/core/renderer/impl/FUCustomSuperRenderer$mOnPhotoRecordingListener$1", "mOnPhotoRecordingListener", "Lcom/faceunity/core/renderer/impl/FUCustomSuperRenderer$mOnPhotoRecordingListener$1;", "Lcom/faceunity/core/renderer/impl/FUCustomSuperRenderer$RendererModeEnum;", "getMode", "()Lcom/faceunity/core/renderer/impl/FUCustomSuperRenderer$RendererModeEnum;", "getNeedCacheLastFrame", "RendererModeEnum", "RendererTypeEnum", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUCustomSuperRenderer extends FUAbstractRenderer {
    private volatile boolean hasProgramDrawFaceUnityTexId;
    private volatile boolean hasRendererKitPrepare;
    private boolean isActivityPause;
    private volatile Bitmap mCacheBitmap;
    private int mCacheBitmapTexId;
    private int mCameraTextId;
    private int mDeviceOrientation;

    /* JADX INFO: renamed from: mEmptyTextureInputData$delegate, reason: from kotlin metadata */
    private final f mEmptyTextureInputData;
    private FUCamera mFUCamera;
    private FUCameraConfig mFUCameraConfig;

    /* JADX INFO: renamed from: mFUCameraInputData$delegate, reason: from kotlin metadata */
    private final f mFUCameraInputData;
    private volatile boolean mFUCameraPrepare;

    /* JADX INFO: renamed from: mFUPhotoRecordHelper$delegate, reason: from kotlin metadata */
    private final f mFUPhotoRecordHelper;
    private int mFaceUnity2DTexId;
    private final FUCustomSuperRenderer$mOnFUCameraListener$1 mOnFUCameraListener;
    private final FUCustomSuperRenderer$mOnPhotoRecordingListener$1 mOnPhotoRecordingListener;
    private FUProgramTexture2d mProgramTexture2d;
    private FUProgramTextureOES mProgramTextureOES;
    private volatile RendererTypeEnum mRendererProcessType;

    /* JADX INFO: renamed from: mSensor$delegate, reason: from kotlin metadata */
    private final f mSensor;
    private final FUCustomSuperRenderer$mSensorEventListener$1 mSensorEventListener;

    /* JADX INFO: renamed from: mSensorManager$delegate, reason: from kotlin metadata */
    private final f mSensorManager;
    private final RendererModeEnum mode;
    private final boolean needCacheLastFrame;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/faceunity/core/renderer/impl/FUCustomSuperRenderer$RendererModeEnum;", "", "(Ljava/lang/String;I)V", "RAM", "REPLY", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public enum RendererModeEnum {
        RAM,
        REPLY
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/faceunity/core/renderer/impl/FUCustomSuperRenderer$RendererTypeEnum;", "", "(Ljava/lang/String;I)V", "CAMERA", "EMPTY_TEXTURE", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public enum RendererTypeEnum {
        CAMERA,
        EMPTY_TEXTURE
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public FUCustomSuperRenderer() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cacheLastBitmap() {
        FURenderOutputData.FUTexture texture;
        int texId;
        FURenderOutputData mCurrentOutputData = getMCurrentOutputData();
        if (mCurrentOutputData == null || (texture = mCurrentOutputData.getTexture()) == null || (texId = texture.getTexId()) <= 0) {
            return;
        }
        float[] fArr = FUGLUtils.IDENTITY_MATRIX;
        l.e(fArr, "FUGLUtils.IDENTITY_MATRIX");
        float[] fArrCopyArray = FUDecimalUtils.copyArray(fArr);
        FUProgramTexture2d fUProgramTexture2d = this.mProgramTexture2d;
        if (fUProgramTexture2d != null) {
            fUProgramTexture2d.drawFrame(texId, getMFURendererTexMatrix(), fArrCopyArray);
        }
        FUPhotoRecordHelper.RecordData recordData = new FUPhotoRecordHelper.RecordData(texId, getMFURendererTexMatrix(), fArrCopyArray, texture.getWidth(), texture.getHeight());
        recordData.setOES(false);
        recordData.setAlpha(true);
        recordData.setSynchronize(true);
        getMFUPhotoRecordHelper().sendRecordingData(recordData);
    }

    private final void closeCamera() {
        this.mFUCamera.closeCamera();
    }

    private final void deleteCacheBitmapTexId() {
        int i10 = this.mCacheBitmapTexId;
        if (i10 > 0) {
            FUGLUtils.deleteTextures(new int[]{i10});
            this.mCacheBitmapTexId = 0;
        }
    }

    private final void drawCacheBitmap() {
        Bitmap bitmap = this.mCacheBitmap;
        if (bitmap != null) {
            deleteCacheBitmapTexId();
            this.mCacheBitmapTexId = FUGLUtils.createImageTexture(bitmap);
            float[] fArrChangeMvpMatrixCrop = FUGLUtils.changeMvpMatrixCrop(getMGlTextureWidth(), getMGlTextureHeight(), bitmap.getWidth(), bitmap.getHeight());
            Matrix.scaleM(fArrChangeMvpMatrixCrop, 0, 1.0f, -1.0f, 1.0f);
            if (this.mCacheBitmapTexId > 0) {
                GLES20.glClear(16640);
                FUProgramTexture2d fUProgramTexture2d = this.mProgramTexture2d;
                if (fUProgramTexture2d != null) {
                    int i10 = this.mCacheBitmapTexId;
                    float[] fArr = FUGLUtils.IDENTITY_MATRIX;
                    l.e(fArr, "FUGLUtils.IDENTITY_MATRIX");
                    fUProgramTexture2d.drawFrame(i10, FUDecimalUtils.copyArray(fArr), fArrChangeMvpMatrixCrop);
                }
            }
        }
    }

    private final FURenderInputData getMEmptyTextureInputData() {
        return (FURenderInputData) this.mEmptyTextureInputData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FURenderInputData getMFUCameraInputData() {
        return (FURenderInputData) this.mFUCameraInputData.getValue();
    }

    private final FUPhotoRecordHelper getMFUPhotoRecordHelper() {
        return (FUPhotoRecordHelper) this.mFUPhotoRecordHelper.getValue();
    }

    private final Sensor getMSensor() {
        return (Sensor) this.mSensor.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SensorManager getMSensorManager() {
        return (SensorManager) this.mSensorManager.getValue();
    }

    private final void openCamera() {
        this.mFUCameraPrepare = false;
        FUCameraConfig fUCameraConfig = this.mFUCameraConfig;
        if (fUCameraConfig == null || this.mRendererProcessType != RendererTypeEnum.CAMERA) {
            return;
        }
        this.mFUCamera.openCamera(fUCameraConfig, this.mCameraTextId, this.mOnFUCameraListener);
    }

    private final void releaseCamera() {
        this.mFUCamera.releaseCamera();
    }

    public static /* synthetic */ FUCustomSuperRenderer setEmptyTextureConfig$default(FUCustomSuperRenderer fUCustomSuperRenderer, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i12 = 30;
        }
        return fUCustomSuperRenderer.setEmptyTextureConfig(i10, i11, i12);
    }

    public final FUCustomSuperRenderer bindCameraConfig(FUCameraConfig cameraConfig) {
        l.f(cameraConfig, "cameraConfig");
        this.mFUCameraConfig = cameraConfig;
        getMSensorManager().registerListener(this.mSensorEventListener, getMSensor(), 3);
        return this;
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public FURenderInputData buildFURenderInputData() {
        getMInputDataLock().lock();
        try {
            FURenderInputData fURenderInputDataClone = this.mRendererProcessType == RendererTypeEnum.EMPTY_TEXTURE ? getMEmptyTextureInputData().clone() : getMFUCameraInputData().clone();
            getMInputDataLock().unlock();
            return fURenderInputDataClone;
        } catch (Throwable th2) {
            getMInputDataLock().unlock();
            throw th2;
        }
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public void drawFrameComplete() {
        if (this.mRendererProcessType == RendererTypeEnum.EMPTY_TEXTURE) {
            FULimitFpsUtil.limitFrameRate();
            GLTextureView mGLTextureView = getMGLTextureView();
            if (mGLTextureView != null) {
                mGLTextureView.requestRender();
            }
        }
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public void drawRenderFrame() {
        FUCameraFacingEnum cameraFacing;
        FURenderInputData.FURenderConfig renderConfig;
        if (this.needCacheLastFrame && !this.hasRendererKitPrepare && this.mCacheBitmap != null) {
            drawCacheBitmap();
            return;
        }
        FURenderInputData mCurrentInputData = getMCurrentInputData();
        FURenderOutputData mCurrentOutputData = getMCurrentOutputData();
        FURenderOutputData.FUTexture texture = mCurrentOutputData != null ? mCurrentOutputData.getTexture() : null;
        FURenderInputData.FUTexture texture2 = mCurrentInputData != null ? mCurrentInputData.getTexture() : null;
        if (texture != null && texture.getTexId() > 0) {
            float[] rendererMvpMatrix = getRendererMvpMatrix(texture.getWidth(), texture.getHeight());
            FUProgramTexture2d fUProgramTexture2d = this.mProgramTexture2d;
            if (fUProgramTexture2d != null) {
                fUProgramTexture2d.drawFrame(texture.getTexId(), getMFURendererTexMatrix(), rendererMvpMatrix);
            }
            this.hasProgramDrawFaceUnityTexId = true;
            return;
        }
        if (texture2 == null || texture2.getInputTextureType() != FUInputTextureEnum.FU_ADM_FLAG_EXTERNAL_OES_TEXTURE) {
            return;
        }
        float[] rendererMvpMatrix2 = getRendererMvpMatrix(mCurrentInputData.getHeight(), mCurrentInputData.getWidth());
        FURenderInputData mCurrentInputData2 = getMCurrentInputData();
        if (mCurrentInputData2 == null || (renderConfig = mCurrentInputData2.getRenderConfig()) == null || (cameraFacing = renderConfig.getCameraFacing()) == null) {
            cameraFacing = FUCameraFacingEnum.CAMERA_FRONT;
        }
        float[] rendererTexMatrix = getRendererTexMatrix(cameraFacing);
        FUProgramTextureOES fUProgramTextureOES = this.mProgramTextureOES;
        if (fUProgramTextureOES != null) {
            fUProgramTextureOES.drawFrame(this.mCameraTextId, rendererTexMatrix, rendererMvpMatrix2);
        }
    }

    public final RendererModeEnum getMode() {
        return this.mode;
    }

    public final boolean getNeedCacheLastFrame() {
        return this.needCacheLastFrame;
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public boolean isRenderEnvironmentPrepare() {
        SurfaceTexture surfaceTexture;
        if (this.mProgramTexture2d == null || this.mProgramTextureOES == null) {
            return false;
        }
        if (this.mRendererProcessType != RendererTypeEnum.CAMERA) {
            return true;
        }
        if (!this.mFUCameraPrepare || (surfaceTexture = this.mFUCamera.getSurfaceTexture()) == null) {
            return false;
        }
        surfaceTexture.updateTexImage();
        return true;
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public void pauseRender() throws InterruptedException {
        getMSensorManager().unregisterListener(this.mSensorEventListener);
        if (this.mRendererProcessType == RendererTypeEnum.CAMERA) {
            closeCamera();
        }
        if (this.mode == RendererModeEnum.RAM) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            GLTextureView mGLTextureView = getMGLTextureView();
            if (mGLTextureView != null) {
                mGLTextureView.queueEvent(new Runnable() { // from class: com.faceunity.core.renderer.impl.FUCustomSuperRenderer.pauseRender.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (FUCustomSuperRenderer.this.hasProgramDrawFaceUnityTexId && FUCustomSuperRenderer.this.getNeedCacheLastFrame()) {
                            FUCustomSuperRenderer.this.cacheLastBitmap();
                        }
                        FUCustomSuperRenderer.this.releaseGLResource();
                        countDownLatch.countDown();
                    }
                });
            }
            countDownLatch.await(500L, TimeUnit.MILLISECONDS);
            GLTextureView mGLTextureView2 = getMGLTextureView();
            if (mGLTextureView2 != null) {
                mGLTextureView2.onPause();
            }
        } else {
            setDrawFrameSwitch(false);
        }
        this.isActivityPause = true;
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public void release() {
        releaseCamera();
        super.release();
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public void releaseGLResource() {
        super.releaseGLResource();
        int i10 = this.mCameraTextId;
        if (i10 > 0) {
            FUGLUtils.deleteTextures(new int[]{i10});
            this.mCameraTextId = 0;
        }
        int i11 = this.mFaceUnity2DTexId;
        if (i11 != 0) {
            FUGLUtils.deleteTextures(new int[]{i11});
            this.mFaceUnity2DTexId = 0;
        }
        deleteCacheBitmapTexId();
        FUProgramTexture2d fUProgramTexture2d = this.mProgramTexture2d;
        if (fUProgramTexture2d != null) {
            fUProgramTexture2d.release();
        }
        this.mProgramTexture2d = null;
        FUProgramTextureOES fUProgramTextureOES = this.mProgramTextureOES;
        if (fUProgramTextureOES != null) {
            fUProgramTextureOES.release();
        }
        this.mProgramTextureOES = null;
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public void resumeRender() {
        GLTextureView mGLTextureView;
        getMSensorManager().registerListener(this.mSensorEventListener, getMSensor(), 3);
        if (this.mode != RendererModeEnum.RAM) {
            setDrawFrameSwitch(true);
            if (this.mRendererProcessType == RendererTypeEnum.CAMERA) {
                openCamera();
            } else {
                GLTextureView mGLTextureView2 = getMGLTextureView();
                if (mGLTextureView2 != null) {
                    mGLTextureView2.requestRender();
                }
            }
        } else if (this.isActivityPause && (mGLTextureView = getMGLTextureView()) != null) {
            mGLTextureView.onResume();
        }
        this.isActivityPause = false;
    }

    public final FUCustomSuperRenderer setDefaultRenderType(RendererTypeEnum type) {
        l.f(type, "type");
        this.mRendererProcessType = type;
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final FUCustomSuperRenderer setEmptyTextureConfig(int i10, int i11) {
        return setEmptyTextureConfig$default(this, i10, i11, 0, 4, null);
    }

    public final void setRendererKitPrepare(boolean enable) {
        this.hasRendererKitPrepare = enable;
    }

    public final void setZoomRatio(float zoomRatio) {
        if (this.mRendererProcessType == RendererTypeEnum.CAMERA) {
            this.mFUCamera.setZoomRatio(zoomRatio);
        }
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public void surfaceChanged(int width, int height) {
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public void surfaceCreated(EGLConfig config) {
        this.mCameraTextId = FUGLUtils.createTextureObject(36197);
        this.mProgramTexture2d = new FUProgramTexture2d();
        this.mProgramTextureOES = new FUProgramTextureOES();
        if (this.mRendererProcessType == RendererTypeEnum.CAMERA) {
            openCamera();
        }
        this.hasRendererKitPrepare = false;
        this.hasProgramDrawFaceUnityTexId = false;
    }

    public final void switchCamera() {
        if (this.mRendererProcessType == RendererTypeEnum.CAMERA) {
            this.mFUCamera.switchCamera();
            this.mFUCameraPrepare = false;
        }
    }

    public final void switchRendererType(RendererTypeEnum type) {
        l.f(type, "type");
        if (this.mRendererProcessType == type) {
            return;
        }
        this.mRendererProcessType = type;
        if (type != RendererTypeEnum.EMPTY_TEXTURE) {
            openCamera();
            return;
        }
        closeCamera();
        GLTextureView mGLTextureView = getMGLTextureView();
        if (mGLTextureView != null) {
            mGLTextureView.requestRender();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FUCustomSuperRenderer(RendererModeEnum rendererModeEnum) {
        this(rendererModeEnum, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final FUCustomSuperRenderer setEmptyTextureConfig(int width, int height, int fps) {
        getMInputDataLock().lock();
        try {
            getMEmptyTextureInputData().setWidth(width);
            getMEmptyTextureInputData().setHeight(height);
            getMInputDataLock().unlock();
            FULimitFpsUtil.setTargetFps(fps);
            return this;
        } catch (Throwable th2) {
            getMInputDataLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [com.faceunity.core.renderer.impl.FUCustomSuperRenderer$mOnFUCameraListener$1] */
    /* JADX WARN: Type inference failed for: r2v15, types: [com.faceunity.core.renderer.impl.FUCustomSuperRenderer$mSensorEventListener$1] */
    /* JADX WARN: Type inference failed for: r2v16, types: [com.faceunity.core.renderer.impl.FUCustomSuperRenderer$mOnPhotoRecordingListener$1] */
    public FUCustomSuperRenderer(RendererModeEnum mode, boolean z4) {
        l.f(mode, "mode");
        this.mode = mode;
        this.needCacheLastFrame = z4;
        this.mRendererProcessType = RendererTypeEnum.EMPTY_TEXTURE;
        this.mFUCamera = new FUCamera();
        this.mDeviceOrientation = 90;
        this.mFUCameraInputData = a.w(new FUCustomSuperRenderer$mFUCameraInputData$2(this));
        this.mSensorManager = a.w(FUCustomSuperRenderer$mSensorManager$2.INSTANCE);
        this.mSensor = a.w(new FUCustomSuperRenderer$mSensor$2(this));
        this.mEmptyTextureInputData = a.w(FUCustomSuperRenderer$mEmptyTextureInputData$2.INSTANCE);
        this.mFUPhotoRecordHelper = a.w(new FUCustomSuperRenderer$mFUPhotoRecordHelper$2(this));
        this.mOnFUCameraListener = new OnFUCameraListener() { // from class: com.faceunity.core.renderer.impl.FUCustomSuperRenderer$mOnFUCameraListener$1
            @Override // com.faceunity.core.camera.listener.OnFUCameraListener
            public void onPreviewFrame(FUCameraPreviewData previewData) {
                l.f(previewData, "previewData");
                FUCameraConfig fUCameraConfig = this.this$0.mFUCameraConfig;
                if (fUCameraConfig != null) {
                    fUCameraConfig.cameraFacing = previewData.getCameraFacing();
                }
                FUCameraConfig fUCameraConfig2 = this.this$0.mFUCameraConfig;
                if (fUCameraConfig2 != null) {
                    fUCameraConfig2.cameraHeight = previewData.getHeight();
                }
                FUCameraConfig fUCameraConfig3 = this.this$0.mFUCameraConfig;
                if (fUCameraConfig3 != null) {
                    fUCameraConfig3.cameraWidth = previewData.getWidth();
                }
                this.this$0.getMInputDataLock().lock();
                try {
                    FURenderInputData mFUCameraInputData = this.this$0.getMFUCameraInputData();
                    mFUCameraInputData.setWidth(previewData.getWidth());
                    mFUCameraInputData.setHeight(previewData.getHeight());
                    mFUCameraInputData.setImageBuffer(new FURenderInputData.FUImageBuffer(FUInputBufferEnum.FU_FORMAT_NV21_BUFFER, previewData.getBuffer(), null, null, 12, null));
                    FURenderInputData.FURenderConfig renderConfig = mFUCameraInputData.getRenderConfig();
                    renderConfig.setExternalInputType(FUExternalInputEnum.EXTERNAL_INPUT_TYPE_CAMERA);
                    renderConfig.setInputOrientation(previewData.getCameraOrientation());
                    renderConfig.setDeviceOrientation(this.this$0.mDeviceOrientation);
                    renderConfig.setCameraFacing(previewData.getCameraFacing());
                    if (renderConfig.getCameraFacing() == FUCameraFacingEnum.CAMERA_FRONT) {
                        FUTransformMatrixEnum fUTransformMatrixEnum = FUTransformMatrixEnum.CCROT90_FLIPHORIZONTAL;
                        renderConfig.setInputTextureMatrix(fUTransformMatrixEnum);
                        renderConfig.setInputBufferMatrix(fUTransformMatrixEnum);
                    } else {
                        FUTransformMatrixEnum fUTransformMatrixEnum2 = FUTransformMatrixEnum.CCROT270;
                        renderConfig.setInputTextureMatrix(fUTransformMatrixEnum2);
                        renderConfig.setInputBufferMatrix(fUTransformMatrixEnum2);
                    }
                    this.this$0.mFUCameraPrepare = true;
                    GLTextureView mGLTextureView = this.this$0.getMGLTextureView();
                    if (mGLTextureView != null) {
                        mGLTextureView.requestRender();
                    }
                    this.this$0.getMInputDataLock().unlock();
                } catch (Throwable th2) {
                    this.this$0.getMInputDataLock().unlock();
                    throw th2;
                }
            }
        };
        this.mSensorEventListener = new SensorEventListener() { // from class: com.faceunity.core.renderer.impl.FUCustomSuperRenderer$mSensorEventListener$1
            @Override // android.hardware.SensorEventListener
            public void onAccuracyChanged(Sensor sensor, int accuracy) {
                l.f(sensor, "sensor");
            }

            @Override // android.hardware.SensorEventListener
            public void onSensorChanged(SensorEvent event) {
                l.f(event, "event");
                Sensor sensor = event.sensor;
                l.e(sensor, "event.sensor");
                if (sensor.getType() == 1) {
                    float[] fArr = event.values;
                    int i10 = 0;
                    float f10 = fArr[0];
                    float f11 = fArr[1];
                    float f12 = 3;
                    if (Math.abs(f10) > f12 || Math.abs(f11) > f12) {
                        FUCustomSuperRenderer fUCustomSuperRenderer = this.this$0;
                        if (Math.abs(f10) <= Math.abs(f11)) {
                            i10 = f11 > ((float) 0) ? 90 : FUCameraConstants.FRONT_CAMERA_ORIENTATION;
                        } else if (f10 <= 0) {
                            i10 = 180;
                        }
                        fUCustomSuperRenderer.mDeviceOrientation = i10;
                    }
                }
            }
        };
        this.mOnPhotoRecordingListener = new FUPhotoRecordHelper.OnPhotoRecordingListener() { // from class: com.faceunity.core.renderer.impl.FUCustomSuperRenderer$mOnPhotoRecordingListener$1
            @Override // com.faceunity.core.media.photo.FUPhotoRecordHelper.OnPhotoRecordingListener
            public void onRecordSuccess(Bitmap bitmap, String tag) {
                l.f(tag, "tag");
                this.this$0.mCacheBitmap = bitmap;
            }
        };
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000b: CONSTRUCTOR 
      (wrap:com.faceunity.core.renderer.impl.FUCustomSuperRenderer$RendererModeEnum:?: TERNARY null = ((wrap:int:0x0000: ARITH (r3v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (wrap:com.faceunity.core.renderer.impl.FUCustomSuperRenderer$RendererModeEnum:0x0004: SGET  A[WRAPPED] (LINE:15) com.faceunity.core.renderer.impl.FUCustomSuperRenderer.RendererModeEnum.REPLY com.faceunity.core.renderer.impl.FUCustomSuperRenderer$RendererModeEnum) : (r1v0 com.faceunity.core.renderer.impl.FUCustomSuperRenderer$RendererModeEnum))
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x0006: ARITH (r3v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? false : (r2v0 boolean))
     A[MD:(com.faceunity.core.renderer.impl.FUCustomSuperRenderer$RendererModeEnum, boolean):void (m)] (LINE:15) call: com.faceunity.core.renderer.impl.FUCustomSuperRenderer.<init>(com.faceunity.core.renderer.impl.FUCustomSuperRenderer$RendererModeEnum, boolean):void type: THIS */
    public /* synthetic */ FUCustomSuperRenderer(RendererModeEnum rendererModeEnum, boolean z4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? RendererModeEnum.REPLY : rendererModeEnum, (i10 & 2) != 0 ? false : z4);
    }
}
