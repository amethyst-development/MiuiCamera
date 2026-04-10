package Sc;

import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.milive.ui.FragmentLiveMasterReview;
import io.reactivex.functions.Action;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Action {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8407a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f8407a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Action
    public final void run() throws Exception {
        switch (this.f8407a) {
            case 0:
                ((FragmentLiveMasterReview) this.b).f19303t.h();
                break;
            default:
                ((DualVideoModuleBase) this.b).lambda$onConnectivityStateChanged$65();
                break;
        }
    }
}
