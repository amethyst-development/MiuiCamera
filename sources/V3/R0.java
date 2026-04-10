package V3;

import S3.g;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface R0 extends S3.a {
    static Optional<R0> impl() {
        return g.a.f8386a.d(R0.class);
    }

    default boolean canDragOutSuspendButton() {
        return false;
    }

    default boolean canMoveWhenProcessing() {
        return false;
    }

    default int getSnapCondition() {
        return 0;
    }

    default boolean isActivityPaused() {
        return false;
    }

    boolean isBlockSnap();

    boolean isDoingAction();

    default boolean isDownCapturing() {
        return false;
    }

    default boolean isMiLiveRecording() {
        return false;
    }

    default boolean isMultiSnapStarted() {
        return false;
    }

    default boolean isPendingMultiCapture() {
        return false;
    }

    default boolean isPrepareRecording() {
        return false;
    }

    boolean isRecorderStoped();

    boolean isRecorderStopping();

    boolean isRecording();

    default boolean isRecordingPaused() {
        return false;
    }

    default boolean isSatCamera() {
        return false;
    }

    boolean isSaving();

    default boolean isStartCountCapture() {
        return false;
    }

    boolean supportMultiCaptureByRunningCondition();

    boolean supportMultiCaptureByStableCondition();
}
