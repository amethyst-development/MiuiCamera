package com.xiaomi.onetrack.api;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import com.xiaomi.onetrack.util.DeviceUtil;

/* JADX INFO: loaded from: classes6.dex */
class m implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f19931a;
    private int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19932c;
    private long d;
    private boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f19933f;

    public m(c cVar) {
        this.f19931a = cVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f19931a.a(activity.getClass().getName(), this.f19932c == System.identityHashCode(activity) ? SystemClock.elapsedRealtime() - this.d : 0L);
        if (com.xiaomi.onetrack.util.r.f20519a) {
            com.xiaomi.onetrack.util.r.a("BaseOneTrackImp", "onActivityPaused:" + activity.getLocalClassName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f19931a.e(this.f19933f);
        this.f19932c = System.identityHashCode(activity);
        this.d = SystemClock.elapsedRealtime();
        this.f19931a.a(activity.getClass().getName(), this.e);
        if (com.xiaomi.onetrack.util.r.f20519a) {
            com.xiaomi.onetrack.util.r.a("BaseOneTrackImp", "onActivityResumed:" + activity.getLocalClassName() + " isAppStart:" + this.e);
        }
        this.e = false;
        this.f19931a.o();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (this.b == 0) {
            this.f19931a.j().a(1);
            this.e = true;
            this.f19933f = false;
            DeviceUtil.a();
        } else {
            this.e = false;
        }
        this.b++;
        com.xiaomi.onetrack.util.r.a("BaseOneTrackImp", "onActivityStarted: " + activity.getLocalClassName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i10 = this.b - 1;
        this.b = i10;
        if (i10 == 0) {
            this.f19931a.j().a(2);
            this.f19931a.q();
            this.f19933f = true;
            this.e = false;
        } else {
            this.f19933f = false;
        }
        this.f19931a.e(this.f19933f);
        com.xiaomi.onetrack.util.r.a("BaseOneTrackImp", "onActivityStopped: " + activity.getLocalClassName());
    }
}
