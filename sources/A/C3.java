package A;

import android.R;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.camera.ProximitySensorLock;
import s0.C3294f;

/* JADX INFO: loaded from: classes.dex */
public final class C3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProximitySensorLock f16a;

    public C3(ProximitySensorLock proximitySensorLock) {
        this.f16a = proximitySensorLock;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        ProximitySensorLock proximitySensorLock = this.f16a;
        if (proximitySensorLock.f12154i == null || proximitySensorLock.a() || (frameLayout = (FrameLayout) proximitySensorLock.f12149a.findViewById(R.id.content)) == null) {
            return;
        }
        if (proximitySensorLock.b == null) {
            proximitySensorLock.b = LayoutInflater.from(proximitySensorLock.f12149a).inflate(com.android.camera.R.layout.em3, (ViewGroup) null, false);
        }
        proximitySensorLock.b();
        frameLayout.addView(proximitySensorLock.b);
        if (!C3294f.t()) {
            proximitySensorLock.b.findViewById(com.android.camera.R.id.screen_on_proximity_sensor_hint_animation).setVisibility(0);
        }
        proximitySensorLock.d = 0;
        proximitySensorLock.e = 0;
        proximitySensorLock.f12154i.sendEmptyMessageDelayed(1, 30000L);
    }
}
