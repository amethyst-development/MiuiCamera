package miuix.appcompat.app.floatingactivity.multiapp;

import android.os.Bundle;
import miuix.appcompat.app.floatingactivity.multiapp.MultiAppFloatingActivitySwitcher;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiAppFloatingActivitySwitcher.ActivitySpec f24689a;
    public final /* synthetic */ MultiAppFloatingActivitySwitcher b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public c(MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher, MultiAppFloatingActivitySwitcher.ActivitySpec activitySpec) {
        this.b = multiAppFloatingActivitySwitcher;
        this.f24689a = activitySpec;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MultiAppFloatingActivitySwitcher.ActivitySpec activitySpec = this.f24689a;
        String strValueOf = String.valueOf(activitySpec.f24674c.hashCode());
        Bundle bundle = new Bundle();
        bundle.putInt("key_task_id", activitySpec.f24677h);
        bundle.putString("execute_slide", strValueOf);
        this.b.i(10, bundle);
    }
}
