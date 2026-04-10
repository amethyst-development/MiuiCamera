package com.faceunity.core.camera;

import Ag.a;
import We.f;
import We.s;
import android.graphics.SurfaceTexture;
import com.android.camera.module.LongExposureModule;
import com.faceunity.core.camera.base.FUAbstractCamera;
import com.faceunity.core.camera.entity.FUCameraConfig;
import com.faceunity.core.camera.entity.FUCameraPreviewData;
import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import com.faceunity.core.camera.enumeration.FUCameraTypeEnum;
import com.faceunity.core.camera.impl.FUCamera1Impl;
import com.faceunity.core.camera.impl.FUCamera2Impl;
import com.faceunity.core.camera.infe.IFaceUnityCamera;
import com.faceunity.core.camera.listener.OnFUCameraListener;
import com.faceunity.core.camera.scheduler.CustomFpsScheduler;
import com.faceunity.toolbox.utils.FULogger;
import com.xiaomi.onetrack.c.ah;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\u0005*\u0002VY\u0018\u0000 \\2\u00020\u0001:\u0001\\B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010%J7\u0010+\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u001fH\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\r2\u0006\u00100\u001a\u00020\u001fH\u0016¢\u0006\u0004\b1\u0010/R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010:\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010>\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001c\u0010E\u001a\n D*\u0004\u0018\u00010C0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001c\u0010H\u001a\n D*\u0004\u0018\u00010G0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010K\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010N\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010OR\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010Z\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006]"}, d2 = {"Lcom/faceunity/core/camera/FUCamera;", "Lcom/faceunity/core/camera/infe/IFaceUnityCamera;", "<init>", "()V", "Lcom/faceunity/core/camera/entity/FUCameraConfig;", ah.f20051a, "", "texId", "Lcom/faceunity/core/camera/base/FUAbstractCamera;", "initFUCamera", "(Lcom/faceunity/core/camera/entity/FUCameraConfig;I)Lcom/faceunity/core/camera/base/FUAbstractCamera;", "Lcom/faceunity/core/camera/listener/OnFUCameraListener;", "onCameraListener", "LWe/s;", "openCamera", "(Lcom/faceunity/core/camera/entity/FUCameraConfig;ILcom/faceunity/core/camera/listener/OnFUCameraListener;)V", "closeCamera", "switchCamera", "releaseCamera", "Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;", "getCameraFacing", "()Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;", "getCameraWidth", "()I", "getCameraHeight", "Landroid/graphics/SurfaceTexture;", "getSurfaceTexture", "()Landroid/graphics/SurfaceTexture;", "Lcom/faceunity/core/camera/entity/FUCameraPreviewData;", "getCameraByte", "()Lcom/faceunity/core/camera/entity/FUCameraPreviewData;", "", "getExposureCompensation", "()F", "width", "height", "changeResolution", "(II)V", "viewWidth", "viewHeight", "rawX", "rawY", "areaSize", "handleFocus", "(IIFFI)V", "value", "setExposureCompensation", "(F)V", "zoomRatio", "setZoomRatio", "Lcom/faceunity/core/camera/scheduler/CustomFpsScheduler;", "mCustomFpsScheduler$delegate", "LWe/f;", "getMCustomFpsScheduler", "()Lcom/faceunity/core/camera/scheduler/CustomFpsScheduler;", "mCustomFpsScheduler", "mFUCameraConfig", "Lcom/faceunity/core/camera/entity/FUCameraConfig;", "mOnFUCameraListener", "Lcom/faceunity/core/camera/listener/OnFUCameraListener;", "mFaceUnityCamera", "Lcom/faceunity/core/camera/base/FUAbstractCamera;", "mCurrentPreviewData", "Lcom/faceunity/core/camera/entity/FUCameraPreviewData;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "mPreviewDataLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;", "kotlin.jvm.PlatformType", "mPreviewDataReadLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;", "mPreviewDataWriteLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "mCameraLock", "Ljava/util/concurrent/locks/ReentrantLock;", "", "isCameraPreviewing", "Z", "isCameraOpening", "", "mLastSwitchTime", "J", "mSwitchTimeInterval", "I", "com/faceunity/core/camera/FUCamera$mCustomFpsSchedulerListener$1", "mCustomFpsSchedulerListener", "Lcom/faceunity/core/camera/FUCamera$mCustomFpsSchedulerListener$1;", "com/faceunity/core/camera/FUCamera$mCameraListener$1", "mCameraListener", "Lcom/faceunity/core/camera/FUCamera$mCameraListener$1;", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUCamera implements IFaceUnityCamera {
    public static final String TAG = "KIT_FUCameraHelper";
    private volatile boolean isCameraOpening;
    private volatile boolean isCameraPreviewing;
    private final FUCamera$mCameraListener$1 mCameraListener;
    private final ReentrantLock mCameraLock;
    private FUCameraPreviewData mCurrentPreviewData;

    /* JADX INFO: renamed from: mCustomFpsScheduler$delegate, reason: from kotlin metadata */
    private final f mCustomFpsScheduler = a.w(FUCamera$mCustomFpsScheduler$2.INSTANCE);
    private final FUCamera$mCustomFpsSchedulerListener$1 mCustomFpsSchedulerListener;
    private FUCameraConfig mFUCameraConfig;
    private FUAbstractCamera mFaceUnityCamera;
    private volatile long mLastSwitchTime;
    private OnFUCameraListener mOnFUCameraListener;
    private final ReentrantReadWriteLock mPreviewDataLock;
    private final ReentrantReadWriteLock.ReadLock mPreviewDataReadLock;
    private final ReentrantReadWriteLock.WriteLock mPreviewDataWriteLock;
    private volatile int mSwitchTimeInterval;

    /* JADX WARN: Type inference failed for: r0v6, types: [com.faceunity.core.camera.FUCamera$mCustomFpsSchedulerListener$1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.faceunity.core.camera.FUCamera$mCameraListener$1] */
    public FUCamera() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(true);
        this.mPreviewDataLock = reentrantReadWriteLock;
        this.mPreviewDataReadLock = reentrantReadWriteLock.readLock();
        this.mPreviewDataWriteLock = reentrantReadWriteLock.writeLock();
        this.mCameraLock = new ReentrantLock(true);
        this.mSwitchTimeInterval = LongExposureModule.NEXT_UPDATE_DELAY;
        this.mCustomFpsSchedulerListener = new CustomFpsScheduler.CustomFpsSchedulerListener() { // from class: com.faceunity.core.camera.FUCamera$mCustomFpsSchedulerListener$1
            @Override // com.faceunity.core.camera.scheduler.CustomFpsScheduler.CustomFpsSchedulerListener
            public void onRotationTime() {
                OnFUCameraListener onFUCameraListener;
                FUCameraPreviewData cameraByte = this.this$0.getCameraByte();
                if (!this.this$0.isCameraPreviewing || cameraByte == null || (onFUCameraListener = this.this$0.mOnFUCameraListener) == null) {
                    return;
                }
                onFUCameraListener.onPreviewFrame(cameraByte);
            }
        };
        this.mCameraListener = new OnFUCameraListener() { // from class: com.faceunity.core.camera.FUCamera$mCameraListener$1
            @Override // com.faceunity.core.camera.listener.OnFUCameraListener
            public void onPreviewFrame(FUCameraPreviewData previewData) {
                OnFUCameraListener onFUCameraListener;
                l.f(previewData, "previewData");
                ReentrantReadWriteLock.WriteLock mPreviewDataWriteLock = this.this$0.mPreviewDataWriteLock;
                l.e(mPreviewDataWriteLock, "mPreviewDataWriteLock");
                mPreviewDataWriteLock.lock();
                try {
                    this.this$0.mCurrentPreviewData = previewData;
                    s sVar = s.f9920a;
                    mPreviewDataWriteLock.unlock();
                    if (this.this$0.isCameraPreviewing) {
                        FUCameraConfig fUCameraConfig = this.this$0.mFUCameraConfig;
                        if ((fUCameraConfig != null ? fUCameraConfig.cameraFPS : 0) > 0 || (onFUCameraListener = this.this$0.mOnFUCameraListener) == null) {
                            return;
                        }
                        onFUCameraListener.onPreviewFrame(previewData);
                    }
                } catch (Throwable th2) {
                    mPreviewDataWriteLock.unlock();
                    throw th2;
                }
            }
        };
    }

    private final CustomFpsScheduler getMCustomFpsScheduler() {
        return (CustomFpsScheduler) this.mCustomFpsScheduler.getValue();
    }

    private final FUAbstractCamera initFUCamera(FUCameraConfig config, int texId) {
        FUAbstractCamera fUCamera2Impl = config.cameraType == FUCameraTypeEnum.CAMERA2 ? new FUCamera2Impl() : new FUCamera1Impl();
        fUCamera2Impl.bindCameraListener(this.mCameraListener);
        if (config.cameraFPS > 0) {
            getMCustomFpsScheduler().startRotation(config.cameraFPS, this.mCustomFpsSchedulerListener);
        }
        fUCamera2Impl.setMCameraTexId(texId);
        fUCamera2Impl.setMCameraFacing(config.cameraFacing);
        fUCamera2Impl.setMCameraHeight(config.cameraHeight);
        fUCamera2Impl.setMCameraWidth(config.cameraWidth);
        fUCamera2Impl.setMIsHighestRate(config.isHighestRate);
        fUCamera2Impl.initCameraInfo();
        return fUCamera2Impl;
    }

    @Override // com.faceunity.core.camera.infe.IFaceUnityCamera
    public void changeResolution(int width, int height) {
        ReentrantLock reentrantLock = this.mCameraLock;
        reentrantLock.lock();
        try {
            FUAbstractCamera fUAbstractCamera = this.mFaceUnityCamera;
            if (fUAbstractCamera != null) {
                fUAbstractCamera.changeResolution(width, height);
                s sVar = s.f9920a;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.faceunity.core.camera.infe.IFaceUnityCamera
    public void closeCamera() {
        FUAbstractCamera fUAbstractCamera;
        ReentrantLock reentrantLock = this.mCameraLock;
        reentrantLock.lock();
        try {
            getMCustomFpsScheduler().stopRotation();
            this.isCameraPreviewing = false;
            if (this.isCameraOpening && (fUAbstractCamera = this.mFaceUnityCamera) != null) {
                fUAbstractCamera.closeCamera();
            }
            this.isCameraOpening = false;
            ReentrantReadWriteLock.WriteLock mPreviewDataWriteLock = this.mPreviewDataWriteLock;
            l.e(mPreviewDataWriteLock, "mPreviewDataWriteLock");
            mPreviewDataWriteLock.lock();
            try {
                this.mCurrentPreviewData = null;
                s sVar = s.f9920a;
                reentrantLock.unlock();
            } finally {
                mPreviewDataWriteLock.unlock();
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // com.faceunity.core.camera.infe.IFaceUnityCamera
    public FUCameraPreviewData getCameraByte() {
        ReentrantReadWriteLock.ReadLock mPreviewDataReadLock = this.mPreviewDataReadLock;
        l.e(mPreviewDataReadLock, "mPreviewDataReadLock");
        mPreviewDataReadLock.lock();
        try {
            FUCameraPreviewData fUCameraPreviewData = this.mCurrentPreviewData;
            return fUCameraPreviewData != null ? fUCameraPreviewData.clone() : null;
        } finally {
            mPreviewDataReadLock.unlock();
        }
    }

    @Override // com.faceunity.core.camera.infe.IFaceUnityCamera
    public FUCameraFacingEnum getCameraFacing() {
        FUAbstractCamera fUAbstractCamera = this.mFaceUnityCamera;
        if (fUAbstractCamera != null) {
            return fUAbstractCamera.getMCameraFacing();
        }
        return null;
    }

    @Override // com.faceunity.core.camera.infe.IFaceUnityCamera
    public int getCameraHeight() {
        FUAbstractCamera fUAbstractCamera = this.mFaceUnityCamera;
        if (fUAbstractCamera != null) {
            return fUAbstractCamera.getMCameraHeight();
        }
        return 0;
    }

    @Override // com.faceunity.core.camera.infe.IFaceUnityCamera
    public int getCameraWidth() {
        FUAbstractCamera fUAbstractCamera = this.mFaceUnityCamera;
        if (fUAbstractCamera != null) {
            return fUAbstractCamera.getMCameraWidth();
        }
        return 0;
    }

    @Override // com.faceunity.core.camera.infe.IFaceUnityCamera
    public float getExposureCompensation() {
        FUAbstractCamera fUAbstractCamera = this.mFaceUnityCamera;
        if (fUAbstractCamera != null) {
            return fUAbstractCamera.getExposureCompensation();
        }
        return 0.0f;
    }

    @Override // com.faceunity.core.camera.infe.IFaceUnityCamera
    public SurfaceTexture getSurfaceTexture() {
        FUAbstractCamera fUAbstractCamera = this.mFaceUnityCamera;
        if (fUAbstractCamera != null) {
            return fUAbstractCamera.getMSurfaceTexture();
        }
        return null;
    }

    @Override // com.faceunity.core.camera.infe.IFaceUnityCamera
    public void handleFocus(int viewWidth, int viewHeight, float rawX, float rawY, int areaSize) {
        ReentrantLock reentrantLock = this.mCameraLock;
        reentrantLock.lock();
        try {
            FUAbstractCamera fUAbstractCamera = this.mFaceUnityCamera;
            if (fUAbstractCamera != null) {
                fUAbstractCamera.handleFocus(viewWidth, viewHeight, rawX, rawY, areaSize);
                s sVar = s.f9920a;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.faceunity.core.camera.infe.IFaceUnityCamera
    public void openCamera(FUCameraConfig config, int texId, OnFUCameraListener onCameraListener) {
        FUAbstractCamera fUAbstractCamera;
        l.f(config, "config");
        ReentrantLock reentrantLock = this.mCameraLock;
        reentrantLock.lock();
        try {
            if (this.isCameraOpening && (fUAbstractCamera = this.mFaceUnityCamera) != null) {
                fUAbstractCamera.closeCamera();
            }
            this.isCameraOpening = true;
            this.mFUCameraConfig = config;
            this.mOnFUCameraListener = onCameraListener;
            FUAbstractCamera fUAbstractCameraInitFUCamera = initFUCamera(config, texId);
            this.mFaceUnityCamera = fUAbstractCameraInitFUCamera;
            if (fUAbstractCameraInitFUCamera != null) {
                fUAbstractCameraInitFUCamera.openCamera();
            }
            this.isCameraPreviewing = true;
            s sVar = s.f9920a;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // com.faceunity.core.camera.infe.IFaceUnityCamera
    public void releaseCamera() {
        ReentrantLock reentrantLock = this.mCameraLock;
        reentrantLock.lock();
        try {
            closeCamera();
            FUAbstractCamera fUAbstractCamera = this.mFaceUnityCamera;
            if (fUAbstractCamera != null) {
                fUAbstractCamera.release();
            }
            this.mFaceUnityCamera = null;
            this.mOnFUCameraListener = null;
            this.mFUCameraConfig = null;
            s sVar = s.f9920a;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // com.faceunity.core.camera.infe.IFaceUnityCamera
    public void setExposureCompensation(float value) {
        ReentrantLock reentrantLock = this.mCameraLock;
        reentrantLock.lock();
        try {
            FUAbstractCamera fUAbstractCamera = this.mFaceUnityCamera;
            if (fUAbstractCamera != null) {
                fUAbstractCamera.setExposureCompensation(value);
                s sVar = s.f9920a;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.faceunity.core.camera.infe.IFaceUnityCamera
    public void setZoomRatio(float zoomRatio) {
        ReentrantLock reentrantLock = this.mCameraLock;
        reentrantLock.lock();
        try {
            FUAbstractCamera fUAbstractCamera = this.mFaceUnityCamera;
            if (fUAbstractCamera != null) {
                fUAbstractCamera.setZoomRatio(zoomRatio);
                s sVar = s.f9920a;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.faceunity.core.camera.infe.IFaceUnityCamera
    public void switchCamera() {
        if (System.currentTimeMillis() - this.mLastSwitchTime < this.mSwitchTimeInterval) {
            FULogger.e(TAG, "switchCamera failed , it is so frequently");
            return;
        }
        this.mLastSwitchTime = System.currentTimeMillis();
        ReentrantLock reentrantLock = this.mCameraLock;
        reentrantLock.lock();
        try {
            this.isCameraPreviewing = false;
            ReentrantReadWriteLock.WriteLock mPreviewDataWriteLock = this.mPreviewDataWriteLock;
            l.e(mPreviewDataWriteLock, "mPreviewDataWriteLock");
            mPreviewDataWriteLock.lock();
            try {
                this.mCurrentPreviewData = null;
                s sVar = s.f9920a;
                mPreviewDataWriteLock.unlock();
                FUAbstractCamera fUAbstractCamera = this.mFaceUnityCamera;
                if (fUAbstractCamera != null) {
                    fUAbstractCamera.switchCamera();
                }
                this.isCameraPreviewing = true;
                reentrantLock.unlock();
            } catch (Throwable th2) {
                mPreviewDataWriteLock.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            reentrantLock.unlock();
            throw th3;
        }
    }
}
