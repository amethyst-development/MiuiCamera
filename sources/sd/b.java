package sd;

import com.faceunity.core.avatar.business.FrameActionExecutor;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.faceunity.FUSceneKit;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G3.a f28334a;
    public final /* synthetic */ c b;

    public b(c cVar, G3.a aVar, FUAnimationBundleData fUAnimationBundleData) {
        this.b = cVar;
        this.f28334a = aVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        Float animationGraphParamFloat;
        c cVar = this.b;
        Avatar avatar = cVar.f28335a;
        if (avatar == null || (animationGraphParamFloat = avatar.animationGraph.getAnimationGraphParamFloat("DefaultAnimNodeProgress")) == null || animationGraphParamFloat.floatValue() < 0.9999d) {
            return;
        }
        cancel();
        Timer timer = cVar.f28336c;
        if (timer != null) {
            timer.purge();
        }
        c cVar2 = (c) this.f28334a.b;
        Avatar avatar2 = cVar2.f28335a;
        if (avatar2 != null) {
            FrameActionExecutor frameActionExecutor = new FrameActionExecutor();
            frameActionExecutor.playAvatarAnimation(avatar2, cVar2.b);
            FUSceneKit.getInstance().executeFrameAction(frameActionExecutor, null, false);
        }
    }
}
