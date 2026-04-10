package j2;

import com.android.camera.fragment.mode.FragmentMoreModeBase;
import com.android.camera.ui.ConfirmBar;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.faceunity.FURenderKit;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: j2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2789c implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22932a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C2789c(Object obj, int i10) {
        this.f22932a = i10;
        this.b = obj;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        ConfirmBar confirmBar;
        int i10 = this.f22932a;
        Object obj = this.b;
        switch (i10) {
            case 0:
                FragmentMoreModeBase fragmentMoreModeBase = (FragmentMoreModeBase) obj;
                boolean z4 = false;
                if (fragmentMoreModeBase.f14383g && fragmentMoreModeBase.ke().f() && ((confirmBar = fragmentMoreModeBase.f14386j) == null || confirmBar.getD() == null)) {
                    z4 = true;
                }
                return Boolean.valueOf(z4);
            default:
                nd.e eVar = (nd.e) obj;
                if (eVar.d != null) {
                    if (TtmlNode.TAG_HEAD.equals(eVar.f26757a.f8617r)) {
                        eVar.b.processorConfig.setEnableARModel(true, false);
                        eVar.b.cameraAnimation.setAnimation(null, false);
                        if (((Avatar) eVar.e.b) != null) {
                            ((Avatar) eVar.e.b).processorConfig.setEnableFaceProcessorRotateByHeadCenter(false, false);
                        }
                        eVar.f26775v = 0;
                    } else {
                        FURenderKit.getInstance().setInputCameraTextureCacheCount(0);
                        FURenderKit.getInstance().setInputCameraTextureCacheCount(3);
                        eVar.m(0);
                    }
                    eVar.b.camera.setEnableRenderCamera(true, false);
                    eVar.b.setBackgroundBundle(null, false);
                    eVar.d.f4376c = null;
                }
                return null;
        }
    }
}
