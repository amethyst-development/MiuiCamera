package com.android.camera.display.manager;

import android.content.res.Configuration;
import androidx.annotation.NonNull;
import androidx.view.Lifecycle;
import androidx.view.OnLifecycleEvent;
import com.android.camera.ActivityBase;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import s0.C3294f;

/* JADX INFO: loaded from: classes.dex */
public abstract class ExtraModuleManagerImpl implements IExtraModuleManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActivityBase f12904a;
    public Configuration b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12905c;

    public ExtraModuleManagerImpl(ActivityBase activityBase) {
        this.f12904a = activityBase;
    }

    @JacocoIgnore(ignore = false, key = "supportMultiWindow", type = 0)
    public final boolean c(@NonNull Configuration configuration) {
        if (this.f12904a == null) {
            return false;
        }
        int iDiff = configuration.diff(this.b);
        this.b.setTo(configuration);
        boolean z4 = (iDiff & 128) == 128;
        boolean z7 = (iDiff & 1024) == 1024;
        int iF = C3294f.f(this.f12904a);
        int i10 = this.f12905c;
        boolean z10 = iF != i10 && Math.abs(iF - i10) == 180;
        Log.d("ExtraModuleManagerImpl", "onConfigurationChanged, oc:" + z4 + ",sc:" + z7 + ",dc:" + z10 + ",diff:" + Integer.toHexString(iDiff) + " ", new Object[0]);
        if (z4 || z7 || z10) {
            return d(configuration);
        }
        return false;
    }

    public abstract boolean d(@NonNull Configuration configuration);

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        Log.d("ExtraModuleManagerImpl", "onCreate", new Object[0]);
        this.b = new Configuration(this.f12904a.getResources().getConfiguration());
        this.f12905c = C3294f.f(this.f12904a);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        Log.d("ExtraModuleManagerImpl", "onDestroy", new Object[0]);
        this.f12904a = null;
        this.b = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        Log.d("ExtraModuleManagerImpl", "onPause", new Object[0]);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        Log.d("ExtraModuleManagerImpl", "onResume", new Object[0]);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        Log.d("ExtraModuleManagerImpl", "onStart", new Object[0]);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        Log.d("ExtraModuleManagerImpl", "onStop", new Object[0]);
    }
}
