package sd;

import Bg.l;
import Fc.k;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.listener.OnExecuteListener;
import com.xiaomi.camera.rx.CameraSchedulers;
import vb.AbstractC3502a;
import vb.p;
import vb.r;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements OnExecuteListener, AbstractC3502a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f28333a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, Object obj2) {
        this.f28333a = obj;
        this.b = obj2;
    }

    @Override // vb.AbstractC3502a.b
    public void a(int i10) {
        ((r) this.f28333a).getClass();
        p.b bVar = (p.b) this.b;
        if (bVar != null) {
            bVar.a(i10);
        }
    }

    @Override // com.faceunity.core.listener.OnExecuteListener
    public void onCompleted() {
        c cVar = (c) this.f28333a;
        Avatar avatar = cVar.f28335a;
        if (avatar.animation.getAnimations().isEmpty()) {
            return;
        }
        FUAnimationBundleData currentDefaultNodeAnimation = avatar.animation.getCurrentDefaultNodeAnimation();
        FUAnimationBundleData fUAnimationBundleData = (FUAnimationBundleData) this.b;
        if (currentDefaultNodeAnimation != fUAnimationBundleData || fUAnimationBundleData.getRepeatable()) {
            return;
        }
        l.u(CameraSchedulers.sMainThreadScheduler, new k(12, cVar, fUAnimationBundleData));
    }
}
