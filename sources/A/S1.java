package A;

import A3.RunnableC0666b1;
import com.android.camera.Camera;
import com.android.camera.log.LogK;
import com.android.camera.module.loader.base.StartControl;
import com.xiaomi.camera.mivi.mtk.OfflineSessionManager;
import io.reactivex.CompletableEmitter;
import io.reactivex.functions.Action;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class S1 implements Action {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f149a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f150c;

    public /* synthetic */ S1(int i10, Object obj, Object obj2) {
        this.f149a = i10;
        this.b = obj;
        this.f150c = obj2;
    }

    @Override // io.reactivex.functions.Action
    public final void run() {
        Object obj = this.f150c;
        Object obj2 = this.b;
        switch (this.f149a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                ((Camera) obj2).Vj((StartControl) obj);
                break;
            default:
                P5.Z z4 = (P5.Z) obj2;
                z4.getClass();
                boolean zIsExitCamera = OfflineSessionManager.getInstance().isExitCamera();
                LogK.d("MiCamera2", "onOfflineSessionClosed: post");
                z4.f6910s.post(new RunnableC0666b1(z4, zIsExitCamera, 1));
                ((CompletableEmitter) obj).onComplete();
                break;
        }
    }
}
