package com.xiaomi.milive.music;

import A.X3;
import Bg.l;
import androidx.annotation.NonNull;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.LifecycleOwner;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;

/* JADX INFO: loaded from: classes6.dex */
public class LiveMusicOperation implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19254a = 0;

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        l.u(CameraSchedulers.sSDKScheduler, new X3(this, 5));
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onPause(@NonNull LifecycleOwner lifecycleOwner) {
        if (this.f19254a == 1) {
            this.f19254a = 2;
            Log.d("LiveMusicOperation", "pauseTimer ", new Object[0]);
        }
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onResume(@NonNull LifecycleOwner lifecycleOwner) {
        if (this.f19254a == 2) {
            this.f19254a = 1;
            Log.d("LiveMusicOperation", "resumeTimer ", new Object[0]);
        }
    }
}
