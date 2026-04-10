package com.faceunity.core.camera;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/faceunity/core/camera/FUCameraConstants;", "", "()V", "BACK_CAMERA_ORIENTATION", "", "EXPOSURE_COMPENSATION", "", "FRONT_CAMERA_ORIENTATION", "PREVIEW_BUFFER_SIZE", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUCameraConstants {
    public static final int BACK_CAMERA_ORIENTATION = 90;
    public static final float EXPOSURE_COMPENSATION = 0.5f;
    public static final int FRONT_CAMERA_ORIENTATION = 270;
    public static final FUCameraConstants INSTANCE = new FUCameraConstants();
    public static final int PREVIEW_BUFFER_SIZE = 3;

    private FUCameraConstants() {
    }
}
