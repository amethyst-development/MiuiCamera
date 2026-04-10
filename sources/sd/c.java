package sd;

import com.faceunity.core.avatar.business.FrameActionExecutor;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.faceunity.FUSceneKit;
import java.util.Timer;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Avatar f28335a;
    public FUAnimationBundleData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Timer f28336c;

    public final void a(FUAnimationBundleData fUAnimationBundleData) {
        Avatar avatar = this.f28335a;
        if (avatar != null) {
            Timer timer = this.f28336c;
            if (timer != null) {
                timer.cancel();
                this.f28336c.purge();
                this.f28336c = new Timer();
            }
            FrameActionExecutor frameActionExecutor = new FrameActionExecutor();
            frameActionExecutor.playAvatarAnimation(avatar, fUAnimationBundleData);
            FUSceneKit.getInstance().executeFrameAction(frameActionExecutor, new a(this, fUAnimationBundleData), false);
        }
    }
}
