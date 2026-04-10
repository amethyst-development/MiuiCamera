package fb;

import A.C0629t3;
import com.android.camera.module.K;
import s3.InterfaceC3310f;
import s3.InterfaceC3314j;
import v3.C3452D;
import v3.C3479w;

/* JADX INFO: renamed from: fb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2586a {
    void animateCapture();

    InterfaceC3314j getCameraManager();

    Object getMateDataParserLock();

    K getModuleCallback();

    int getModuleIndex();

    InterfaceC3310f getModuleState();

    C0629t3 getMutexModePicker();

    C3479w getNightManager();

    C3452D getSuperNightCbImpl();

    L5.a getZoomManager();

    boolean isDeparted();

    boolean isInStartingFocusRecording();

    boolean isMultiCaptureWorking();

    boolean isRecording();

    boolean isRepeatingRequestInProgress();

    boolean isShutterLongClickRecording();

    void lockScreenOrientation(boolean z4);

    void playCameraSound(int i10);

    void stopCameraSound();

    void updatePreferenceInWorkThread(int... iArr);

    void updatePreferenceTrampoline(int... iArr);
}
