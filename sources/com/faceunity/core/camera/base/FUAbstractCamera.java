package com.faceunity.core.camera.base;

import android.graphics.SurfaceTexture;
import com.faceunity.core.camera.FUCameraConstants;
import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import com.faceunity.core.camera.listener.OnFUCameraListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0012\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\u0003J7\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\rH&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0010H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0010H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\rH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H&¢\u0006\u0004\b\u001f\u0010\u0003J\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010\u0003J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0010H&¢\u0006\u0004\b\"\u0010\u001aR\"\u0010#\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010)\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R\"\u0010,\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0017\"\u0004\b/\u0010\u001aR\"\u00101\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010>\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010$\u001a\u0004\b?\u0010&\"\u0004\b@\u0010(R\"\u0010A\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010$\u001a\u0004\bB\u0010&\"\u0004\bC\u0010(R\"\u0010D\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010$\u001a\u0004\bE\u0010&\"\u0004\bF\u0010(R\"\u0010G\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010$\u001a\u0004\bH\u0010&\"\u0004\bI\u0010(R\"\u0010J\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010$\u001a\u0004\bK\u0010&\"\u0004\bL\u0010(R\"\u0010M\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010$\u001a\u0004\bN\u0010&\"\u0004\bO\u0010(R$\u0010Q\u001a\u0004\u0018\u00010P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010W\u001a\u0002008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bW\u00102\u001a\u0004\bX\u00104\"\u0004\bY\u00106R\"\u0010Z\u001a\u0002008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bZ\u00102\u001a\u0004\b[\u00104\"\u0004\b\\\u00106R$\u0010]\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010\b¨\u0006b"}, d2 = {"Lcom/faceunity/core/camera/base/FUAbstractCamera;", "", "<init>", "()V", "Lcom/faceunity/core/camera/listener/OnFUCameraListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "LWe/s;", "bindCameraListener", "(Lcom/faceunity/core/camera/listener/OnFUCameraListener;)V", "release", "initCameraInfo", "openCamera", "startPreview", "", "viewWidth", "viewHeight", "", "rawX", "rawY", "areaSize", "handleFocus", "(IIFFI)V", "getExposureCompensation", "()F", "value", "setExposureCompensation", "(F)V", "cameraWidth", "cameraHeight", "changeResolution", "(II)V", "closeCamera", "switchCamera", "zoomRatio", "setZoomRatio", "mFrontCameraId", "I", "getMFrontCameraId", "()I", "setMFrontCameraId", "(I)V", "mBackCameraId", "getMBackCameraId", "setMBackCameraId", "mExposureCompensation", "F", "getMExposureCompensation", "setMExposureCompensation", "", "mIsHighestRate", "Z", "getMIsHighestRate", "()Z", "setMIsHighestRate", "(Z)V", "Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;", "mCameraFacing", "Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;", "getMCameraFacing", "()Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;", "setMCameraFacing", "(Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;)V", "mCameraWidth", "getMCameraWidth", "setMCameraWidth", "mCameraHeight", "getMCameraHeight", "setMCameraHeight", "mBackCameraOrientation", "getMBackCameraOrientation", "setMBackCameraOrientation", "mFrontCameraOrientation", "getMFrontCameraOrientation", "setMFrontCameraOrientation", "mCameraOrientation", "getMCameraOrientation", "setMCameraOrientation", "mCameraTexId", "getMCameraTexId", "setMCameraTexId", "Landroid/graphics/SurfaceTexture;", "mSurfaceTexture", "Landroid/graphics/SurfaceTexture;", "getMSurfaceTexture", "()Landroid/graphics/SurfaceTexture;", "setMSurfaceTexture", "(Landroid/graphics/SurfaceTexture;)V", "mIsPreviewing", "getMIsPreviewing", "setMIsPreviewing", "mIsNeedStopPreviewing", "getMIsNeedStopPreviewing", "setMIsNeedStopPreviewing", "mCameraListener", "Lcom/faceunity/core/camera/listener/OnFUCameraListener;", "getMCameraListener", "()Lcom/faceunity/core/camera/listener/OnFUCameraListener;", "setMCameraListener", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public abstract class FUAbstractCamera {
    private volatile int mBackCameraId;
    private volatile OnFUCameraListener mCameraListener;
    private volatile boolean mIsHighestRate;
    private volatile boolean mIsNeedStopPreviewing;
    private volatile boolean mIsPreviewing;
    private volatile SurfaceTexture mSurfaceTexture;
    private volatile int mFrontCameraId = 1;
    private volatile float mExposureCompensation = 0.5f;
    private volatile FUCameraFacingEnum mCameraFacing = FUCameraFacingEnum.CAMERA_FRONT;
    private volatile int mCameraWidth = 1280;
    private volatile int mCameraHeight = 720;
    private volatile int mBackCameraOrientation = 90;
    private volatile int mFrontCameraOrientation = FUCameraConstants.FRONT_CAMERA_ORIENTATION;
    private volatile int mCameraOrientation = this.mFrontCameraOrientation;
    private volatile int mCameraTexId = 100;

    public final void bindCameraListener(OnFUCameraListener listener) {
        l.f(listener, "listener");
        this.mCameraListener = listener;
    }

    public abstract void changeResolution(int cameraWidth, int cameraHeight);

    public abstract void closeCamera();

    public abstract float getExposureCompensation();

    public final int getMBackCameraId() {
        return this.mBackCameraId;
    }

    public final int getMBackCameraOrientation() {
        return this.mBackCameraOrientation;
    }

    public final FUCameraFacingEnum getMCameraFacing() {
        return this.mCameraFacing;
    }

    public final int getMCameraHeight() {
        return this.mCameraHeight;
    }

    public final OnFUCameraListener getMCameraListener() {
        return this.mCameraListener;
    }

    public final int getMCameraOrientation() {
        return this.mCameraOrientation;
    }

    public final int getMCameraTexId() {
        return this.mCameraTexId;
    }

    public final int getMCameraWidth() {
        return this.mCameraWidth;
    }

    public final float getMExposureCompensation() {
        return this.mExposureCompensation;
    }

    public final int getMFrontCameraId() {
        return this.mFrontCameraId;
    }

    public final int getMFrontCameraOrientation() {
        return this.mFrontCameraOrientation;
    }

    public final boolean getMIsHighestRate() {
        return this.mIsHighestRate;
    }

    public final boolean getMIsNeedStopPreviewing() {
        return this.mIsNeedStopPreviewing;
    }

    public final boolean getMIsPreviewing() {
        return this.mIsPreviewing;
    }

    public final SurfaceTexture getMSurfaceTexture() {
        return this.mSurfaceTexture;
    }

    public abstract void handleFocus(int viewWidth, int viewHeight, float rawX, float rawY, int areaSize);

    public abstract void initCameraInfo();

    public abstract void openCamera();

    public void release() {
        if (this.mIsPreviewing) {
            closeCamera();
        }
        this.mCameraListener = null;
    }

    public abstract void setExposureCompensation(float value);

    public final void setMBackCameraId(int i10) {
        this.mBackCameraId = i10;
    }

    public final void setMBackCameraOrientation(int i10) {
        this.mBackCameraOrientation = i10;
    }

    public final void setMCameraFacing(FUCameraFacingEnum fUCameraFacingEnum) {
        l.f(fUCameraFacingEnum, "<set-?>");
        this.mCameraFacing = fUCameraFacingEnum;
    }

    public final void setMCameraHeight(int i10) {
        this.mCameraHeight = i10;
    }

    public final void setMCameraListener(OnFUCameraListener onFUCameraListener) {
        this.mCameraListener = onFUCameraListener;
    }

    public final void setMCameraOrientation(int i10) {
        this.mCameraOrientation = i10;
    }

    public final void setMCameraTexId(int i10) {
        this.mCameraTexId = i10;
    }

    public final void setMCameraWidth(int i10) {
        this.mCameraWidth = i10;
    }

    public final void setMExposureCompensation(float f10) {
        this.mExposureCompensation = f10;
    }

    public final void setMFrontCameraId(int i10) {
        this.mFrontCameraId = i10;
    }

    public final void setMFrontCameraOrientation(int i10) {
        this.mFrontCameraOrientation = i10;
    }

    public final void setMIsHighestRate(boolean z4) {
        this.mIsHighestRate = z4;
    }

    public final void setMIsNeedStopPreviewing(boolean z4) {
        this.mIsNeedStopPreviewing = z4;
    }

    public final void setMIsPreviewing(boolean z4) {
        this.mIsPreviewing = z4;
    }

    public final void setMSurfaceTexture(SurfaceTexture surfaceTexture) {
        this.mSurfaceTexture = surfaceTexture;
    }

    public abstract void setZoomRatio(float zoomRatio);

    public abstract void startPreview();

    public final void switchCamera() {
        closeCamera();
        FUCameraFacingEnum fUCameraFacingEnum = this.mCameraFacing;
        FUCameraFacingEnum fUCameraFacingEnum2 = FUCameraFacingEnum.CAMERA_FRONT;
        this.mCameraFacing = fUCameraFacingEnum == fUCameraFacingEnum2 ? FUCameraFacingEnum.CAMERA_BACK : fUCameraFacingEnum2;
        this.mCameraOrientation = this.mCameraFacing == fUCameraFacingEnum2 ? this.mFrontCameraOrientation : this.mBackCameraOrientation;
        openCamera();
    }
}
