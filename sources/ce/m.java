package ce;

import Tc.t;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.log.FileLogger;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.faceunity.FUSceneKit;
import java.io.File;
import java.util.Objects;
import rd.C3241a;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11821a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11822c;
    public final /* synthetic */ Object d;

    public /* synthetic */ m(Object obj, int i10, int i11, Object obj2) {
        this.f11821a = i11;
        this.f11822c = obj;
        this.b = i10;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Ad.f fVar;
        switch (this.f11821a) {
            case 0:
                q qVar = (q) this.f11822c;
                int i10 = this.b;
                p pVar = (p) this.d;
                if (!qVar.f11833k) {
                    Kd.b bVar = (Kd.b) qVar.f11829g.get(C3241a.f27957a[i10]);
                    Objects.requireNonNull(bVar);
                    FUAnimationBundleData fUAnimationBundleData = bVar.f4368c;
                    StringBuilder sb2 = new StringBuilder();
                    String str = t.f8598n;
                    sb2.append(str);
                    sb2.append(C3241a.a(i10));
                    String string = sb2.toString();
                    File file = new File(str);
                    if (!file.exists()) {
                        file.mkdir();
                    }
                    if (i10 < 6) {
                        fVar = new Ad.f(CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY, CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY, fUAnimationBundleData, string);
                        fVar.f913g = new FUAnimationBundleData("pta/camera/cam_mengpai_bqt.bundle", "camera");
                    } else {
                        fVar = new Ad.f(CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY, CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY, fUAnimationBundleData, string);
                        fVar.f913g = new FUAnimationBundleData("pta/camera/cam_quanshen_11.bundle", "camera");
                    }
                    Ad.f fVar2 = fVar;
                    fVar2.f914h = new FUBundleData("pta/light/light04.bundle", "light");
                    fVar2.f916j = C3241a.b[i10];
                    Ad.c cVar = qVar.f11827c;
                    Scene scene = qVar.d;
                    Avatar avatar = qVar.f11832j;
                    if (i10 < 6) {
                        avatar = q.a(avatar);
                    }
                    cVar.getClass();
                    kotlin.jvm.internal.l.f(scene, "scene");
                    kotlin.jvm.internal.l.f(avatar, "avatar");
                    Avatar avatarC = Ad.c.c(avatar, fVar2);
                    Scene sceneD = Ad.c.d(scene, fVar2);
                    FUSceneKit.INSTANCE.getInstance().replaceScene(scene, sceneD, new Ad.d(sceneD, avatarC, fVar2, cVar, pVar, scene), false);
                    break;
                }
                break;
            default:
                FileLogger.lambda$e$12((String) this.f11822c, this.b, (String) this.d);
                break;
        }
    }
}
