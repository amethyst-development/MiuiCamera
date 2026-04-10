package c2;

import com.android.camera.fragment.film.FragmentTimeBackflowProcess;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule;
import io.reactivex.functions.Action;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Action {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11643a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i10) {
        this.f11643a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Action
    public final void run() throws Exception {
        switch (this.f11643a) {
            case 0:
                ((FragmentTimeBackflowProcess) this.b).ke(false);
                break;
            case 1:
                ((DualVideoModuleBase) this.b).lambda$switchRemoteCamera$58();
                break;
            default:
                ((DualVideoRecordModule) this.b).lambda$startVideoRecording$6();
                break;
        }
    }
}
