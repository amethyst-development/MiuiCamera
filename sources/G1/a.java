package G1;

import A.RunnableC0553e1;
import com.android.camera.SensorStateManager;
import com.android.camera.features.mode.polaroid.ui.ActivityInstantPhoto;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements SensorStateManager.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityInstantPhoto f2976a;

    public a(ActivityInstantPhoto activityInstantPhoto) {
        this.f2976a = activityInstantPhoto;
    }

    @Override // com.android.camera.SensorStateManager.m
    public final void a(int i10) {
        this.f2976a.runOnUiThread(new RunnableC0553e1(2));
    }

    @Override // com.android.camera.SensorStateManager.m
    public final void b(int i10) {
    }
}
