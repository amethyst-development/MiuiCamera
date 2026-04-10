package com.xiaomi.mediaprocess;

import android.util.Log;
import java.io.FileDescriptor;

/* JADX INFO: loaded from: classes6.dex */
public class MediaComposeFile {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaEffectGraph f18740a;

    public MediaComposeFile(MediaEffectGraph mediaEffectGraph) {
        this.f18740a = mediaEffectGraph;
    }

    private static native void BeginComposeFileJni();

    private static native void CancelComposeFileJni();

    private static native boolean ConstructMediaComposeFileJni(long j10, int i10, int i11, int i12, int i13);

    private static native void DestructMediaComposeFileJni();

    private static native void SetComposeFileFdJni(FileDescriptor fileDescriptor);

    private static native void SetComposeFileNameJni(String str);

    private static native void SetComposeNotifyJni(EffectNotifier effectNotifier);

    public static void a() {
        Log.d("MediaComposeFile", "begin mComposefile:0");
        BeginComposeFileJni();
    }

    public static void b() {
        Log.d("MediaComposeFile", "cancel mComposefile:0");
        CancelComposeFileJni();
    }

    public static void d() {
        Log.d("MediaComposeFile", "destruct mComposefile:0");
        DestructMediaComposeFileJni();
    }

    public static void e(FileDescriptor fileDescriptor) {
        if (fileDescriptor == null) {
            throw new IllegalArgumentException("SetComposeFileFd:: is null fd! ");
        }
        SetComposeFileFdJni(fileDescriptor);
    }

    public static void f(EffectNotifier effectNotifier) {
        Log.d("MediaComposeFile", "SetComposeNotify mComposefile:0");
        SetComposeNotifyJni(effectNotifier);
    }

    public final void c() {
        MediaEffectGraph mediaEffectGraph = this.f18740a;
        if (mediaEffectGraph == null) {
            Log.e("MediaComposeFile", "effect graph is null, failed!");
        } else {
            ConstructMediaComposeFileJni(mediaEffectGraph.f18742a, 1920, 1088, 14680064, 30);
            Log.d("MediaComposeFile", "construct compose file: 0");
        }
    }
}
