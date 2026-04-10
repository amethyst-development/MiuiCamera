package bc;

import com.android.camera.module.pano.PanoramaModule;
import io.reactivex.functions.Action;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Action {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11484a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f11484a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.f11484a) {
            case 0:
                ((Runnable) this.b).run();
                break;
            default:
                ((PanoramaModule) this.b).onSaveCompleted();
                break;
        }
    }
}
