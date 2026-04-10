package S;

import android.app.Application;
import android.view.OrientationEventListener;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.xiaomi.camera.utils.lifecycle.FreshLiveData;
import s0.C3294f;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f8333a;
    public final FreshLiveData<Integer> b = new FreshLiveData<>();

    public static final class a extends OrientationEventListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f8334a;

        public a(Application application, e eVar) {
            super(application);
            this.f8334a = eVar;
        }

        @Override // android.view.OrientationEventListener
        public final void onOrientationChanged(int i10) {
            e eVar = this.f8334a;
            if (i10 == -1 || !C3294f.w()) {
                eVar.b.setValue(Integer.valueOf(i10));
            } else {
                eVar.b.setValue(Integer.valueOf((360 - i10) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY));
            }
        }
    }
}
