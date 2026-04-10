package A;

import com.android.camera.ProximitySensorLock;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A3 implements Q9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProximitySensorLock f6a;

    @Override // Q9.b
    public final void a() {
        ProximitySensorLock proximitySensorLock = this.f6a;
        proximitySensorLock.getClass();
        Log.d("ProximitySensorLock", "CTA onPermitted", new Object[0]);
        proximitySensorLock.i();
    }
}
