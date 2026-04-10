package com.faceunity.core.renderer.impl;

import Ag.a;
import We.f;
import We.s;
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
import com.faceunity.core.enumeration.FUTransformMatrixEnum;
import com.faceunity.core.renderer.base.FUAbstractRenderer;
import com.faceunity.core.weight.GLTextureView;
import com.faceunity.toolbox.program.FUProgramTexture2d;
import com.faceunity.toolbox.program.FUProgramTextureOES;
import com.faceunity.toolbox.utils.FUGLUtils;
import com.xiaomi.onetrack.c.ah;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0004*\u0002DG\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u0003J\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u0003J\r\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\u0019R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010)R\u0016\u00100\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00105\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010\u0019R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00103\u001a\u0004\b;\u0010<R#\u0010C\u001a\n ?*\u0004\u0018\u00010>0>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u00103\u001a\u0004\bA\u0010BR\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006J"}, d2 = {"Lcom/faceunity/core/renderer/impl/FUCameraRenderer;", "Lcom/faceunity/core/renderer/base/FUAbstractRenderer;", "<init>", "()V", "Lcom/faceunity/core/camera/entity/FUCameraConfig;", "cameraConfig", "bindCameraConfig", "(Lcom/faceunity/core/camera/entity/FUCameraConfig;)Lcom/faceunity/core/renderer/impl/FUCameraRenderer;", "LWe/s;", "pauseRender", "resumeRender", "Landroid/opengl/EGLConfig;", ah.f20051a, "surfaceCreated", "(Landroid/opengl/EGLConfig;)V", "", "width", "height", "surfaceChanged", "(II)V", "", "isRenderEnvironmentPrepare", "()Z", "Lcom/faceunity/core/entity/FURenderInputData;", "buildFURenderInputData", "()Lcom/faceunity/core/entity/FURenderInputData;", "drawRenderFrame", "release", "releaseGLResource", "switchCamera", "openCamera", "closeCamera", "releaseCamera", "getCameraInputData", "Lcom/faceunity/toolbox/program/FUProgramTexture2d;", "mProgramTexture2d", "Lcom/faceunity/toolbox/program/FUProgramTexture2d;", "Lcom/faceunity/toolbox/program/FUProgramTextureOES;", "mProgramTextureOES", "Lcom/faceunity/toolbox/program/FUProgramTextureOES;", "mCameraTextId", "I", "mFUCameraConfig", "Lcom/faceunity/core/camera/entity/FUCameraConfig;", "Lcom/faceunity/core/camera/FUCamera;", "mFUCamera", "Lcom/faceunity/core/camera/FUCamera;", "mDeviceOrientation", "mFUCameraPrepare", "Z", "mFUCameraInputData$delegate", "LWe/f;", "getMFUCameraInputData", "mFUCameraInputData", "Ljava/lang/Object;", "mFUCameraInputDataLock", "Ljava/lang/Object;", "Landroid/hardware/SensorManager;", "mSensorManager$delegate", "getMSensorManager", "()Landroid/hardware/SensorManager;", "mSensorManager", "Landroid/hardware/Sensor;", "kotlin.jvm.PlatformType", "mSensor$delegate", "getMSensor", "()Landroid/hardware/Sensor;", "mSensor", "com/faceunity/core/renderer/impl/FUCameraRenderer$mOnFUCameraListener$1", "mOnFUCameraListener", "Lcom/faceunity/core/renderer/impl/FUCameraRenderer$mOnFUCameraListener$1;", "com/faceunity/core/renderer/impl/FUCameraRenderer$mSensorEventListener$1", "mSensorEventListener", "Lcom/faceunity/core/renderer/impl/FUCameraRenderer$mSensorEventListener$1;", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUCameraRenderer extends FUAbstractRenderer {
    private int mCameraTextId;
    private FUCameraConfig mFUCameraConfig;
    private volatile boolean mFUCameraPrepare;
    private FUProgramTexture2d mProgramTexture2d;
    private FUProgramTextureOES mProgramTextureOES;
    private FUCamera mFUCamera = new FUCamera();
    private int mDeviceOrientation = 90;

    /* JADX INFO: renamed from: mFUCameraInputData$delegate, reason: from kotlin metadata */
    private final f mFUCameraInputData = a.w(new FUCameraRenderer$mFUCameraInputData$2(this));
    private final Object mFUCameraInputDataLock = new Object();

    /* JADX INFO: renamed from: mSensorManager$delegate, reason: from kotlin metadata */
    private final f mSensorManager = a.w(FUCameraRenderer$mSensorManager$2.INSTANCE);

    /* JADX INFO: renamed from: mSensor$delegate, reason: from kotlin metadata */
    private final f mSensor = a.w(new FUCameraRenderer$mSensor$2(this));
    private final FUCameraRenderer$mOnFUCameraListener$1 mOnFUCameraListener = new OnFUCameraListener() { // from class: com.faceunity.core.renderer.impl.FUCameraRenderer$mOnFUCameraListener$1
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
            synchronized (this.this$0.mFUCameraInputDataLock) {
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
                    s sVar = s.f9920a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            GLTextureView mGLTextureView = this.this$0.getMGLTextureView();
            if (mGLTextureView != null) {
                mGLTextureView.requestRender();
            }
        }
    };
    private final FUCameraRenderer$mSensorEventListener$1 mSensorEventListener = new SensorEventListener() { // from class: com.faceunity.core.renderer.impl.FUCameraRenderer$mSensorEventListener$1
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
                    FUCameraRenderer fUCameraRenderer = this.this$0;
                    if (Math.abs(f10) <= Math.abs(f11)) {
                        i10 = f11 > ((float) 0) ? 90 : FUCameraConstants.FRONT_CAMERA_ORIENTATION;
                    } else if (f10 <= 0) {
                        i10 = 180;
                    }
                    fUCameraRenderer.mDeviceOrientation = i10;
                }
            }
        }
    };

    private final void closeCamera() {
        this.mFUCamera.closeCamera();
    }

    private final FURenderInputData getCameraInputData() {
        FURenderInputData fURenderInputDataClone;
        synchronized (this.mFUCameraInputDataLock) {
            fURenderInputDataClone = getMFUCameraInputData().clone();
        }
        return fURenderInputDataClone;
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
        if (fUCameraConfig != null) {
            this.mFUCamera.openCamera(fUCameraConfig, this.mCameraTextId, this.mOnFUCameraListener);
        }
    }

    private final void releaseCamera() {
        this.mFUCamera.releaseCamera();
    }

    public final FUCameraRenderer bindCameraConfig(FUCameraConfig cameraConfig) {
        l.f(cameraConfig, "cameraConfig");
        this.mFUCameraConfig = cameraConfig;
        getMSensorManager().registerListener(this.mSensorEventListener, getMSensor(), 3);
        return this;
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public FURenderInputData buildFURenderInputData() {
        return getCameraInputData();
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public void drawRenderFrame() {
        FUCameraFacingEnum cameraFacing;
        FURenderInputData.FURenderConfig renderConfig;
        FURenderInputData mCurrentInputData = getMCurrentInputData();
        FURenderInputData.FUTexture texture = mCurrentInputData != null ? mCurrentInputData.getTexture() : null;
        FURenderOutputData mCurrentOutputData = getMCurrentOutputData();
        FURenderOutputData.FUTexture texture2 = mCurrentOutputData != null ? mCurrentOutputData.getTexture() : null;
        if (texture2 != null && texture2.getTexId() > 0) {
            float[] rendererMvpMatrix = getRendererMvpMatrix(texture2.getWidth(), texture2.getHeight());
            FUProgramTexture2d fUProgramTexture2d = this.mProgramTexture2d;
            if (fUProgramTexture2d != null) {
                fUProgramTexture2d.drawFrame(texture2.getTexId(), getMFURendererTexMatrix(), rendererMvpMatrix);
                return;
            }
            return;
        }
        if (texture != null) {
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
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public boolean isRenderEnvironmentPrepare() {
        SurfaceTexture surfaceTexture;
        if (this.mProgramTexture2d == null || this.mProgramTextureOES == null || !this.mFUCameraPrepare || (surfaceTexture = this.mFUCamera.getSurfaceTexture()) == null) {
            return false;
        }
        surfaceTexture.updateTexImage();
        return true;
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public void pauseRender() {
        getMSensorManager().unregisterListener(this.mSensorEventListener);
        setDrawFrameSwitch(false);
        closeCamera();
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
        openCamera();
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public void surfaceChanged(int width, int height) {
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public void surfaceCreated(EGLConfig config) {
        this.mCameraTextId = FUGLUtils.createTextureObject(36197);
        this.mProgramTexture2d = new FUProgramTexture2d();
        this.mProgramTextureOES = new FUProgramTextureOES();
        openCamera();
    }

    public final void switchCamera() {
        this.mFUCamera.switchCamera();
        this.mFUCameraPrepare = false;
    }
}
