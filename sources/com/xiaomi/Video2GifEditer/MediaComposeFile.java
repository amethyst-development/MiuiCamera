package com.xiaomi.Video2GifEditer;

import android.util.Log;
import androidx.appcompat.widget.a;

/* JADX INFO: loaded from: classes4.dex */
public class MediaComposeFile {
    private static String TAG = "MediaComposeFile";
    private long mComposeFile;
    private MediaEffectGraph mMediaEffectGraph;

    public MediaComposeFile(MediaEffectGraph mediaEffectGraph) {
        this.mMediaEffectGraph = mediaEffectGraph;
    }

    private static native void BeginComposeFileJni();

    private static native void CancelComposeFileJni();

    private static native boolean ConstructMediaComposeFileJni(long j10, int i10, int i11, int i12, int i13);

    private static native void DestructMediaComposeFileJni();

    private static native void SetComposeFileNameJni(String str);

    private static native void SetComposeNotifyJni(EffectNotifier effectNotifier);

    public void BeginComposeFile() {
        a.j(this.mComposeFile, TAG, new StringBuilder("begin mComposefile:"));
        BeginComposeFileJni();
    }

    public void CancelComposeFile() {
        a.j(this.mComposeFile, TAG, new StringBuilder("cancel mComposefile:"));
        CancelComposeFileJni();
    }

    public boolean ConstructMediaComposeFile(int i10, int i11, int i12, int i13) {
        MediaEffectGraph mediaEffectGraph = this.mMediaEffectGraph;
        if (mediaEffectGraph == null) {
            Log.e(TAG, "effect graph is null, failed!");
            return false;
        }
        ConstructMediaComposeFileJni(mediaEffectGraph.GetGraphLine(), i10, i11, i12, i13);
        a.j(this.mComposeFile, TAG, new StringBuilder("construct compose file: "));
        return true;
    }

    public void DestructMediaComposeFile() {
        a.j(this.mComposeFile, TAG, new StringBuilder("destruct mComposefile:"));
        DestructMediaComposeFileJni();
    }

    public void SetComposeFileName(String str) {
        Log.d(TAG, "SetComposeFileName " + str);
        SetComposeFileNameJni(str);
    }

    public void SetComposeNotify(EffectNotifier effectNotifier) {
        a.j(this.mComposeFile, TAG, new StringBuilder("SetComposeNotify mComposefile:"));
        SetComposeNotifyJni(effectNotifier);
    }

    public void SetMediaEffectGraph(MediaEffectGraph mediaEffectGraph) {
        this.mMediaEffectGraph = mediaEffectGraph;
    }
}
