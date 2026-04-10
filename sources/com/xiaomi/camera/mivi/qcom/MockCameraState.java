package com.xiaomi.camera.mivi.qcom;

import K2.j;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class MockCameraState {
    public static final int CREATING_SESSION = 3;
    public static final int FINISH = 6;
    public static final int IDLE = 0;
    public static final int OPENED = 2;
    public static final int OPENING = 1;
    public static final int REQUEST = 5;
    public static final int SESSION_READY = 4;

    @JacocoForceIgnore
    private MockCameraState() {
    }

    public static String toString(int i10) {
        switch (i10) {
            case 0:
                return "IDLE";
            case 1:
                return "OPENING";
            case 2:
                return "OPENED";
            case 3:
                return "CREATING_SESSION";
            case 4:
                return "SESSION_READY";
            case 5:
                return "REQUEST";
            case 6:
                return "FINISH";
            default:
                Locale locale = Locale.ENGLISH;
                return j.g(i10, "UNKNOWN(", ")");
        }
    }
}
