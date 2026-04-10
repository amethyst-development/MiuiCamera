package com.xiaomi.inceptionmediaprocess;

import android.util.Log;
import androidx.appcompat.widget.a;
import java.io.FileDescriptor;

/* JADX INFO: loaded from: classes4.dex */
public class MediaComposeFile {
    private static String TAG = "MediaComposeFile";
    private long m_compose_file;
    private MediaEffectGraph m_media_graph;

    public MediaComposeFile(MediaEffectGraph mediaEffectGraph) {
        this.m_media_graph = mediaEffectGraph;
    }

    private static native void BeginComposeJni();

    private static native void CancelComposeJni();

    private static native boolean ConstructMediaComposeFileJni(long j10, int i10, int i11, int i12, int i13, EffectNotifier effectNotifier);

    private static native void DestructMediaComposeFileJni();

    private static native void SetComposeFileFdJni(FileDescriptor fileDescriptor);

    private static native void SetComposeFileNameJni(String str);

    public void BeginCompose() {
        a.j(this.m_compose_file, TAG, new StringBuilder("begin mComposefile:"));
        BeginComposeJni();
    }

    public void CancelCompose() {
        a.j(this.m_compose_file, TAG, new StringBuilder("cancel mComposefile:"));
        CancelComposeJni();
    }

    public boolean ConstructMediaComposeFile(int i10, int i11, int i12, int i13, EffectNotifier effectNotifier) {
        MediaEffectGraph mediaEffectGraph = this.m_media_graph;
        if (mediaEffectGraph == null) {
            Log.e(TAG, "effect graph is null, failed!");
            return false;
        }
        ConstructMediaComposeFileJni(mediaEffectGraph.GetGraphLine(), i10, i11, i12, i13, effectNotifier);
        a.j(this.m_compose_file, TAG, new StringBuilder("construct compose file: "));
        return true;
    }

    public void DestructMediaComposeFile() {
        a.j(this.m_compose_file, TAG, new StringBuilder("destruct mComposefile:"));
        DestructMediaComposeFileJni();
    }

    public void SetComposeFileFd(FileDescriptor fileDescriptor) {
        if (fileDescriptor == null) {
            throw new IllegalArgumentException("SetComposeFileFd:: is null fd! ");
        }
        SetComposeFileFdJni(fileDescriptor);
    }

    public void SetComposeFileName(String str) {
        Log.d(TAG, "SetComposeFileName " + str);
        SetComposeFileNameJni(str);
    }

    public void SetMediaEffectGraph(MediaEffectGraph mediaEffectGraph) {
        this.m_media_graph = mediaEffectGraph;
    }
}
