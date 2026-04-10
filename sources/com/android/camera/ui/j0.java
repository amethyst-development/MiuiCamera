package com.android.camera.ui;

import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public interface j0 {
    boolean blockSnap();

    default boolean canMoveWhenProcessing() {
        return false;
    }

    boolean canMultiCaptureByRunningCondition();

    Boolean canMultiCaptureByStableCondition();

    boolean canSnap();

    default int getDragCondition() {
        return 0;
    }

    default boolean handleDragCondition(float f10, float f11, boolean z4) {
        return false;
    }

    boolean isFeatureEnable();

    default void onSnapCancelOut() {
    }

    void onSnapClick();

    void onSnapDragging();

    default void onSnapForceUp() {
    }

    void onSnapLongPress();

    void onSnapLongPressCancelIn();

    void onSnapLongPressCancelOut();

    void onSnapPrepare();

    default void onSuspendShutterDown() {
    }

    void onTrackSnapMissTaken(long j10);

    void onTrackSnapTaken(long j10);

    default void recordTouchDownTime() {
    }
}
