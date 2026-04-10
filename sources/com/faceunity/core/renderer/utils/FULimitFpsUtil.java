package com.faceunity.core.renderer.utils;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public final class FULimitFpsUtil {
    public static final int DEFAULT_FPS = 30;
    private static final String TAG = "KIT_LimitFpsUtil";
    private static long expectedFrameTimeMs = 33;
    private static long frameStartTimeMs;
    private static long startTimeMs;

    private FULimitFpsUtil() {
    }

    public static double averageFrameRate(int i10) {
        double dElapsedRealtime = (((double) i10) * 1000.0d) / (SystemClock.elapsedRealtime() - startTimeMs);
        startTimeMs = SystemClock.elapsedRealtime();
        return dElapsedRealtime;
    }

    public static void limitFrameRate() {
        long jElapsedRealtime = expectedFrameTimeMs - (SystemClock.elapsedRealtime() - frameStartTimeMs);
        if (jElapsedRealtime > 0) {
            SystemClock.sleep(jElapsedRealtime);
        }
        frameStartTimeMs = SystemClock.elapsedRealtime();
    }

    public static void setTargetFps(int i10) {
        expectedFrameTimeMs = i10 > 0 ? 1000 / i10 : 0L;
        frameStartTimeMs = 0L;
        startTimeMs = 0L;
    }
}
