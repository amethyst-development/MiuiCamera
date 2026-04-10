package De;

import com.faceunity.core.camera.FUCameraConstants;

/* JADX INFO: loaded from: classes6.dex */
public enum f {
    OUTER_BORDER_LEFT("outer_border_left", FUCameraConstants.FRONT_CAMERA_ORIENTATION),
    OUTER_BORDER_RIGHT("outer_border_right", FUCameraConstants.FRONT_CAMERA_ORIENTATION),
    /* JADX INFO: Fake field, exist only in values array */
    OUTER_BORDER_BOTTOM("outer_border_bottom", 90),
    /* JADX INFO: Fake field, exist only in values array */
    OUTER_BORDER_TOP("outer_border_top", 90),
    INNER_BORDER_LEFT("inner_border_left", FUCameraConstants.FRONT_CAMERA_ORIENTATION),
    INNER_BORDER_RIGHT("inner_border_right", FUCameraConstants.FRONT_CAMERA_ORIENTATION),
    /* JADX INFO: Fake field, exist only in values array */
    INNER_BORDER_BOTTOM("inner_border_bottom", 90),
    /* JADX INFO: Fake field, exist only in values array */
    INNER_BORDER_TOP("inner_border_top", 90);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1978a;

    f(String str, int i10) {
        this.f1978a = str;
    }
}
