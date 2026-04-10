package com.faceunity.core.camera.infe;

import android.graphics.SurfaceTexture;
import com.faceunity.core.camera.entity.FUCameraConfig;
import com.faceunity.core.camera.entity.FUCameraPreviewData;
import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import com.faceunity.core.camera.listener.OnFUCameraListener;
import com.xiaomi.onetrack.c.ah;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\u0007J\u0011\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0014H&¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0014H&¢\u0006\u0004\b\u001a\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H&¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010%\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020\u0005H&¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020!H&¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00142\u0006\u0010)\u001a\u00020!H&¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00142\u0006\u0010,\u001a\u00020!H&¢\u0006\u0004\b-\u0010+¨\u0006."}, d2 = {"Lcom/faceunity/core/camera/infe/IFaceUnityCamera;", "", "Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;", "getCameraFacing", "()Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;", "", "getCameraWidth", "()I", "getCameraHeight", "Landroid/graphics/SurfaceTexture;", "getSurfaceTexture", "()Landroid/graphics/SurfaceTexture;", "Lcom/faceunity/core/camera/entity/FUCameraPreviewData;", "getCameraByte", "()Lcom/faceunity/core/camera/entity/FUCameraPreviewData;", "Lcom/faceunity/core/camera/entity/FUCameraConfig;", ah.f20051a, "texId", "Lcom/faceunity/core/camera/listener/OnFUCameraListener;", "onCameraListener", "LWe/s;", "openCamera", "(Lcom/faceunity/core/camera/entity/FUCameraConfig;ILcom/faceunity/core/camera/listener/OnFUCameraListener;)V", "closeCamera", "()V", "releaseCamera", "switchCamera", "width", "height", "changeResolution", "(II)V", "viewWidth", "viewHeight", "", "rawX", "rawY", "areaSize", "handleFocus", "(IIFFI)V", "getExposureCompensation", "()F", "value", "setExposureCompensation", "(F)V", "zoomRatio", "setZoomRatio", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public interface IFaceUnityCamera {
    void changeResolution(int width, int height);

    void closeCamera();

    FUCameraPreviewData getCameraByte();

    FUCameraFacingEnum getCameraFacing();

    int getCameraHeight();

    int getCameraWidth();

    float getExposureCompensation();

    SurfaceTexture getSurfaceTexture();

    void handleFocus(int viewWidth, int viewHeight, float rawX, float rawY, int areaSize);

    void openCamera(FUCameraConfig config, int texId, OnFUCameraListener onCameraListener);

    void releaseCamera();

    void setExposureCompensation(float value);

    void setZoomRatio(float zoomRatio);

    void switchCamera();
}
