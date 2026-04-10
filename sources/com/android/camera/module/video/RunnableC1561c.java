package com.android.camera.module.video;

import android.media.AudioParaManger;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;

/* JADX INFO: renamed from: com.android.camera.module.video.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC1561c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1560b f15756a;

    public RunnableC1561c(C1560b c1560b) {
        this.f15756a = c1560b;
    }

    @Override // java.lang.Runnable
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioEffect", type = 0)
    public final void run() {
        C1560b c1560b = this.f15756a;
        AudioParaManger audioParaManger = c1560b.b.f1835a;
        if (audioParaManger == null) {
            Log.d("AiAudioParameterManager", "releaseAudioEffects: failed. mAudioParaManager is null.", new Object[0]);
        } else if (D.a.b) {
            Log.d("AiAudioParameterManager", "releaseAudioEffects: E", new Object[0]);
            audioParaManger.releaseAudioEffect();
            Log.d("AiAudioParameterManager", "releaseAudioEffects: X", new Object[0]);
        } else if (((Integer) D.a.f1834c.d()).intValue() < 3) {
            Log.d("AiAudioParameterManager", "releaseOzoEffect: mSupportedVersion is not 3.0", new Object[0]);
        } else {
            Log.d("AiAudioParameterManager", "releaseOzoEffect: E", new Object[0]);
            audioParaManger.releaseOzoEffect();
            Log.d("AiAudioParameterManager", "releaseOzoEffect: X", new Object[0]);
        }
        c1560b.f15739j = false;
    }
}
