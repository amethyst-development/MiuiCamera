package com.xiaomi.engine;

import android.content.Context;
import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.xiaomi.engine.TaskSession;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class MiCameraAlgo {
    private static final String TAG = "MiCameraAlgo";

    public static TaskSession createSessionByOutputConfigurations(@NonNull BufferFormat bufferFormat, @NonNull List<OutputConfiguration> list, TaskSession.SessionStatusCallback sessionStatusCallback) {
        String str = TAG;
        Log.d(str, "createSessionByOutputConfigurations: E");
        long jCreateSessionByOutputConfigurations = MiCamAlgoInterfaceJNI.createSessionByOutputConfigurations(bufferFormat, list, sessionStatusCallback);
        if (jCreateSessionByOutputConfigurations == 0) {
            Log.e(str, "createSessionByOutputConfigurations: failed. Session handle is null!");
            return null;
        }
        TaskSession taskSession = new TaskSession(jCreateSessionByOutputConfigurations);
        Log.d(str, "createSessionByOutputConfigurations: succeed. session = " + taskSession);
        return taskSession;
    }

    public static TaskSession createSessionWithSurfaces(@NonNull BufferFormat bufferFormat, @NonNull List<Surface> list, TaskSession.SessionStatusCallback sessionStatusCallback) {
        Log.d(TAG, "createSessionWithSurfaces: start");
        long jCreateSessionWithSurfaces = MiCamAlgoInterfaceJNI.createSessionWithSurfaces(bufferFormat, list, sessionStatusCallback);
        if (jCreateSessionWithSurfaces != 0) {
            return new TaskSession(jCreateSessionWithSurfaces);
        }
        throw new RuntimeException("Create session failed: Session handle is null!");
    }

    public static void deInit() {
        String str = TAG;
        Log.d(str, "deInit: E");
        Util.assertOrNot(MiCamAlgoInterfaceJNI.deInit(), str, "deInit");
        Log.d(str, "deInit: X");
    }

    public static void dumpGcov() {
        MiCamAlgoInterfaceJNI.dumpGcov();
    }

    public static int getVersionCode() {
        return MiCamAlgoInterfaceJNI.getVersionCode();
    }

    public static void init(Context context) {
        String str = TAG;
        Log.d(str, "init: E");
        if (context == null) {
            throw new IllegalArgumentException("context is null!");
        }
        String absolutePath = context.getFilesDir().getAbsolutePath();
        Log.d(str, "init: application file path to algorithm lib: " + absolutePath);
        Util.assertOrNot(MiCamAlgoInterfaceJNI.init(absolutePath), str, "init");
        Log.d(str, "init: X");
    }

    public static boolean setMiViInfo(String str) {
        Log.d(TAG, "setMiViInfo");
        return MiCamAlgoInterfaceJNI.setMiViInfo(str) == 0;
    }
}
