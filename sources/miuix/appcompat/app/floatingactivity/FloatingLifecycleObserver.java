package miuix.appcompat.app.floatingactivity;

import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.OnLifecycleEvent;
import miuix.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: classes6.dex */
public class FloatingLifecycleObserver implements LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24662a;
    public final int b;

    public FloatingLifecycleObserver(AppCompatActivity appCompatActivity) {
        this.f24662a = appCompatActivity.b.f24704g0;
        this.b = appCompatActivity.getTaskId();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
    }
}
