package com.faceunity.core.camera.entity;

import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import com.faceunity.core.camera.enumeration.FUCameraTypeEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fR\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/faceunity/core/camera/entity/FUCameraConfig;", "", "()V", "cameraFPS", "", "cameraFacing", "Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;", "cameraHeight", "cameraType", "Lcom/faceunity/core/camera/enumeration/FUCameraTypeEnum;", "cameraWidth", "isHighestRate", "", "setCameraFPS", "setCameraFacing", "setCameraHeight", "setCameraType", "setCameraWidth", "setHighestRate", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUCameraConfig {
    public boolean isHighestRate;
    public FUCameraTypeEnum cameraType = FUCameraTypeEnum.CAMERA2;
    public FUCameraFacingEnum cameraFacing = FUCameraFacingEnum.CAMERA_FRONT;
    public int cameraFPS = -1;
    public int cameraWidth = 1280;
    public int cameraHeight = 720;

    public final FUCameraConfig setCameraFPS(int cameraFPS) {
        this.cameraFPS = cameraFPS;
        return this;
    }

    public final FUCameraConfig setCameraFacing(FUCameraFacingEnum cameraFacing) {
        l.f(cameraFacing, "cameraFacing");
        this.cameraFacing = cameraFacing;
        return this;
    }

    public final FUCameraConfig setCameraHeight(int cameraHeight) {
        this.cameraHeight = cameraHeight;
        return this;
    }

    public final FUCameraConfig setCameraType(FUCameraTypeEnum cameraType) {
        l.f(cameraType, "cameraType");
        this.cameraType = cameraType;
        return this;
    }

    public final FUCameraConfig setCameraWidth(int cameraWidth) {
        this.cameraWidth = cameraWidth;
        return this;
    }

    public final FUCameraConfig setHighestRate(boolean isHighestRate) {
        this.isHighestRate = isHighestRate;
        return this;
    }
}
