package F3;

import A.C0558f1;
import A.X;
import Tc.u;
import Tc.w;
import V3.B;
import android.util.SparseArray;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.InterfaceC1480a;
import com.android.camera.log.Log;
import com.android.camera.module.VideoModule;
import com.android.camera.module.video.x;
import com.android.camera2.compat.theme.custom.mm.top.X0;
import com.xiaomi.milive.ui.FragmentLiveTemplate;
import com.xiaomi.renderengine.log.LogRE;
import ge.C2648c;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2683a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i10) {
        this.f2683a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.milive.ui.FragmentLiveTemplate.Cf(com.xiaomi.milive.ui.FragmentLiveTemplate, java.lang.Throwable):void */
    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.f2683a) {
            case 0:
                ((k) this.b).b((m) obj);
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                M.g gVar = (M.g) this.b;
                if (!gVar.f5057c.get()) {
                    Log.e("AnimationComposite", "not active, skip notifyAfterFrameAvailable", new Object[0]);
                    break;
                } else {
                    Z.a.f().f21568m = false;
                    e0.q qVarF = Z.a.f();
                    qVarF.f();
                    qVarF.p(0L, "open_camera_fail_key");
                    qVarF.b();
                    SparseArray<InterfaceC1480a> sparseArray = gVar.f5056a;
                    if (sparseArray.size() > 0) {
                        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                            InterfaceC1480a interfaceC1480aValueAt = sparseArray.valueAt(i10);
                            if (interfaceC1480aValueAt.canProvide()) {
                                if (!interfaceC1480aValueAt.isEnableClick()) {
                                    interfaceC1480aValueAt.setClickEnable(true);
                                }
                                interfaceC1480aValueAt.notifyAfterFrameAvailable(iIntValue);
                                gVar.f5062j = (360 - gVar.f5060h) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                                interfaceC1480aValueAt.provideRotateItem(new ArrayList(), gVar.f5062j);
                            }
                        }
                        if (iIntValue != 4 && iIntValue != 8) {
                            e0.q qVarF2 = Z.a.f();
                            int iB = qVarF2.B(qVarF2.f21573r);
                            if (iB != 254 && iB != 209 && iB != 210) {
                                B.impl().ifPresent(new C0558f1(iB, 22));
                                break;
                            }
                        }
                    }
                }
                break;
            case 2:
                Log.e(((FragmentLiveTemplate) this.b).TAG, X.j((Throwable) obj, new StringBuilder("onInstalled: ")), new Object[0]);
                break;
            case 3:
                ((Tc.l) this.b).getClass();
                Log.e("MIMOJI_AvatarRepository", X.j((Throwable) obj, new StringBuilder("onHumanInstalledError: ")), new Object[0]);
                u uVar = ((w) Z.a.d().a(w.class)).f8618a;
                if (uVar != null) {
                    uVar.f11664c = true;
                }
                break;
            case 4:
                ((J2.c) this.b).invoke(obj);
                break;
            case 5:
                Boolean bool = (Boolean) obj;
                x xVar = (x) this.b;
                VideoModule.c cVar = xVar.f15817j;
                if (cVar != null) {
                    VideoModule.this.onMediaRecorderReleased(bool.booleanValue());
                }
                xVar.f15813f.f15802i = false;
                break;
            case 6:
                LogRE.w(((C2648c) this.b).f22282a, "could not be delivered to the consumer when resetMonitor.");
                break;
            default:
                ((X0) this.b).invoke(obj);
                break;
        }
    }
}
