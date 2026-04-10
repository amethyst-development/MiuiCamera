package nd;

import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUCoordinate3DData;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f26755a;
    public final /* synthetic */ String b;

    public /* synthetic */ c(e eVar, String str) {
        this.f26755a = eVar;
        this.b = str;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        e eVar = this.f26755a;
        String str = this.b;
        if (!eVar.f26760g.get() || eVar.d == null) {
            return null;
        }
        FUBundleData fUBundleData = new FUBundleData(str);
        eVar.b.setBackgroundBundle(fUBundleData, false);
        eVar.d.f4376c = fUBundleData;
        String str2 = eVar.f26757a.f8617r;
        if (TtmlNode.TAG_BODY.equals(str2) && eVar.f26775v == 0) {
            eVar.m(1);
            return null;
        }
        if (eVar.f26775v == 0) {
            eVar.f26775v = 1;
        }
        eVar.b.camera.setEnableRenderCamera(false, false);
        eVar.b.processorConfig.setEnableARModel(false, false);
        Avatar avatar = (Avatar) eVar.e.b;
        if (!TtmlNode.TAG_HEAD.equals(str2) || avatar == null) {
            return null;
        }
        avatar.transForm.setPosition(new FUCoordinate3DData(0.0f, 0.0f, 0.0f), false);
        eVar.b.cameraAnimation.setAnimation(new FUAnimationBundleData("pta/camera/ar_cam.bundle"), false);
        avatar.processorConfig.setEnableFaceProcessorRotateByHeadCenter(true, false);
        return null;
    }
}
