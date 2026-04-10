package com.faceunity.core.renderer.impl;

import Ag.a;
import We.f;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.EGLConfig;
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
import com.faceunity.core.renderer.base.FUAbstractRenderer;
import com.faceunity.core.renderer.utils.FULimitFpsUtil;
import com.faceunity.core.weight.GLTextureView;
import com.faceunity.toolbox.program.FUProgramTexture2d;
import com.faceunity.toolbox.program.FUProgramTextureOES;
import com.faceunity.toolbox.utils.FUGLUtils;
import com.xiaomi.onetrack.c.ah;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0003\n\u0002\b\u0005*\u0002SV\u0018\u00002\u00020\u0001:\u0001YB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\f\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u0019\u0010\u0019\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0012H\u0014¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0012H\u0014¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0012H\u0016¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0012H\u0014¢\u0006\u0004\b&\u0010\u0003J\r\u0010'\u001a\u00020\u0012¢\u0006\u0004\b'\u0010\u0003J\u0015\u0010*\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0012H\u0002¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020\u0012H\u0002¢\u0006\u0004\b-\u0010\u0003J\u000f\u0010.\u001a\u00020\u0012H\u0002¢\u0006\u0004\b.\u0010\u0003R\u0016\u0010/\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u00109\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00108R\u0016\u0010?\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001b\u0010D\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010\"R\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010B\u001a\u0004\bG\u0010HR#\u0010O\u001a\n K*\u0004\u0018\u00010J0J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010B\u001a\u0004\bM\u0010NR\u001b\u0010R\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010B\u001a\u0004\bQ\u0010\"R\u0014\u0010T\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006Z"}, d2 = {"Lcom/faceunity/core/renderer/impl/FUCustomRenderer;", "Lcom/faceunity/core/renderer/base/FUAbstractRenderer;", "<init>", "()V", "Lcom/faceunity/core/camera/entity/FUCameraConfig;", "cameraConfig", "bindCameraConfig", "(Lcom/faceunity/core/camera/entity/FUCameraConfig;)Lcom/faceunity/core/renderer/impl/FUCustomRenderer;", "", "width", "height", "fps", "setEmptyTextureConfig", "(III)Lcom/faceunity/core/renderer/impl/FUCustomRenderer;", "Lcom/faceunity/core/renderer/impl/FUCustomRenderer$RendererTypeEnum;", "type", "setDefaultRenderType", "(Lcom/faceunity/core/renderer/impl/FUCustomRenderer$RendererTypeEnum;)Lcom/faceunity/core/renderer/impl/FUCustomRenderer;", "LWe/s;", "switchRendererType", "(Lcom/faceunity/core/renderer/impl/FUCustomRenderer$RendererTypeEnum;)V", "pauseRender", "resumeRender", "Landroid/opengl/EGLConfig;", ah.f20051a, "surfaceCreated", "(Landroid/opengl/EGLConfig;)V", "surfaceChanged", "(II)V", "", "isRenderEnvironmentPrepare", "()Z", "Lcom/faceunity/core/entity/FURenderInputData;", "buildFURenderInputData", "()Lcom/faceunity/core/entity/FURenderInputData;", "drawRenderFrame", "drawFrameComplete", "release", "releaseGLResource", "switchCamera", "", "zoomRatio", "setZoomRatio", "(F)V", "openCamera", "closeCamera", "releaseCamera", "mRendererProcessType", "Lcom/faceunity/core/renderer/impl/FUCustomRenderer$RendererTypeEnum;", "Lcom/faceunity/toolbox/program/FUProgramTexture2d;", "mProgramTexture2d", "Lcom/faceunity/toolbox/program/FUProgramTexture2d;", "Lcom/faceunity/toolbox/program/FUProgramTextureOES;", "mProgramTextureOES", "Lcom/faceunity/toolbox/program/FUProgramTextureOES;", "mCameraTextId", "I", "mFUCameraConfig", "Lcom/faceunity/core/camera/entity/FUCameraConfig;", "Lcom/faceunity/core/camera/FUCamera;", "mFUCamera", "Lcom/faceunity/core/camera/FUCamera;", "mDeviceOrientation", "mFUCameraPrepare", "Z", "mFUCameraInputData$delegate", "LWe/f;", "getMFUCameraInputData", "mFUCameraInputData", "Landroid/hardware/SensorManager;", "mSensorManager$delegate", "getMSensorManager", "()Landroid/hardware/SensorManager;", "mSensorManager", "Landroid/hardware/Sensor;", "kotlin.jvm.PlatformType", "mSensor$delegate", "getMSensor", "()Landroid/hardware/Sensor;", "mSensor", "mEmptyTextureInputData$delegate", "getMEmptyTextureInputData", "mEmptyTextureInputData", "com/faceunity/core/renderer/impl/FUCustomRenderer$mOnFUCameraListener$1", "mOnFUCameraListener", "Lcom/faceunity/core/renderer/impl/FUCustomRenderer$mOnFUCameraListener$1;", "com/faceunity/core/renderer/impl/FUCustomRenderer$mSensorEventListener$1", "mSensorEventListener", "Lcom/faceunity/core/renderer/impl/FUCustomRenderer$mSensorEventListener$1;", "RendererTypeEnum", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUCustomRenderer extends FUAbstractRenderer {
    private int mCameraTextId;
    private FUCameraConfig mFUCameraConfig;
    private volatile boolean mFUCameraPrepare;
    private FUProgramTexture2d mProgramTexture2d;
    private FUProgramTextureOES mProgramTextureOES;
    private volatile RendererTypeEnum mRendererProcessType = RendererTypeEnum.EMPTY_TEXTURE;
    private FUCamera mFUCamera = new FUCamera();
    private int mDeviceOrientation = 90;

    /* JADX INFO: renamed from: mFUCameraInputData$delegate, reason: from kotlin metadata */
    private final f mFUCameraInputData = a.w(new FUCustomRenderer$mFUCameraInputData$2(this));

    /* JADX INFO: renamed from: mSensorManager$delegate, reason: from kotlin metadata */
    private final f mSensorManager = a.w(FUCustomRenderer$mSensorManager$2.INSTANCE);

    /* JADX INFO: renamed from: mSensor$delegate, reason: from kotlin metadata */
    private final f mSensor = a.w(new FUCustomRenderer$mSensor$2(this));

    /* JADX INFO: renamed from: mEmptyTextureInputData$delegate, reason: from kotlin metadata */
    private final f mEmptyTextureInputData = a.w(FUCustomRenderer$mEmptyTextureInputData$2.INSTANCE);
    private final FUCustomRenderer$mOnFUCameraListener$1 mOnFUCameraListener = new OnFUCameraListener() { // from class: com.faceunity.core.renderer.impl.FUCustomRenderer$mOnFUCameraListener$1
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
    private final FUCustomRenderer$mSensorEventListener$1 mSensorEventListener = new SensorEventListener() { // from class: com.faceunity.core.renderer.impl.FUCustomRenderer$mSensorEventListener$1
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
                    FUCustomRenderer fUCustomRenderer = this.this$0;
                    if (Math.abs(f10) <= Math.abs(f11)) {
                        i10 = f11 > ((float) 0) ? 90 : FUCameraConstants.FRONT_CAMERA_ORIENTATION;
                    } else if (f10 <= 0) {
                        i10 = 180;
                    }
                    fUCustomRenderer.mDeviceOrientation = i10;
                }
            }
        }
    };

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/faceunity/core/renderer/impl/FUCustomRenderer$RendererTypeEnum;", "", "(Ljava/lang/String;I)V", "CAMERA", "EMPTY_TEXTURE", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public enum RendererTypeEnum {
        CAMERA,
        EMPTY_TEXTURE
    }

    private final void closeCamera() {
        this.mFUCamera.closeCamera();
    }

    private final FURenderInputData getMEmptyTextureInputData() {
        return (FURenderInputData) this.mEmptyTextureInputData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FURenderInputData getMFUCameraInputData() {
        return (FURenderInputData) this.mFUCameraInputData.getValue();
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

    public static /* synthetic */ FUCustomRenderer setEmptyTextureConfig$default(FUCustomRenderer fUCustomRenderer, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i12 = 30;
        }
        return fUCustomRenderer.setEmptyTextureConfig(i10, i11, i12);
    }

    public final FUCustomRenderer bindCameraConfig(FUCameraConfig cameraConfig) {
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
        FURenderInputData mCurrentInputData = getMCurrentInputData();
        FURenderOutputData mCurrentOutputData = getMCurrentOutputData();
        FURenderOutputData.FUTexture texture = mCurrentOutputData != null ? mCurrentOutputData.getTexture() : null;
        FURenderInputData.FUTexture texture2 = mCurrentInputData != null ? mCurrentInputData.getTexture() : null;
        if (texture != null && texture.getTexId() > 0) {
            float[] rendererMvpMatrix = getRendererMvpMatrix(texture.getWidth(), texture.getHeight());
            FUProgramTexture2d fUProgramTexture2d = this.mProgramTexture2d;
            if (fUProgramTexture2d != null) {
                fUProgramTexture2d.drawFrame(texture.getTexId(), getMFURendererTexMatrix(), rendererMvpMatrix);
                return;
            }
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
    public void pauseRender() {
        getMSensorManager().unregisterListener(this.mSensorEventListener);
        setDrawFrameSwitch(false);
        if (this.mRendererProcessType == RendererTypeEnum.CAMERA) {
            closeCamera();
        }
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
        getMSensorManager().registerListener(this.mSensorEventListener, getMSensor(), 3);
        setDrawFrameSwitch(true);
        if (this.mRendererProcessType == RendererTypeEnum.CAMERA) {
            openCamera();
            return;
        }
        GLTextureView mGLTextureView = getMGLTextureView();
        if (mGLTextureView != null) {
            mGLTextureView.requestRender();
        }
    }

    public final FUCustomRenderer setDefaultRenderType(RendererTypeEnum type) {
        l.f(type, "type");
        this.mRendererProcessType = type;
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final FUCustomRenderer setEmptyTextureConfig(int i10, int i11) {
        return setEmptyTextureConfig$default(this, i10, i11, 0, 4, null);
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
    public final FUCustomRenderer setEmptyTextureConfig(int width, int height, int fps) {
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
}
