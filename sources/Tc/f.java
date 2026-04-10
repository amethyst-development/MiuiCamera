package Tc;

import A.X;
import V3.InterfaceC1086o;
import com.android.camera.data.observeable.RxData;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.mode.FragmentMoreModeBase;
import com.android.camera.log.Log;
import com.android.camera.resource.BaseResourceItem;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV;
import com.xiaomi.microfilm.vlog.vv.FragmentVVGallery;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8543a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f8543a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Exception {
        switch (this.f8543a) {
            case 0:
                l lVar = (l) this.b;
                lVar.getClass();
                AvatarItem avatarItem = (AvatarItem) ((BaseResourceItem) obj);
                if (lVar.f8554h != null) {
                    Log.d("ItemDownloadListener", "onItemDownloadComplete: ", new Object[0]);
                    v vVar = (v) Z.a.d().a(v.class);
                    AvatarItem avatarItem2 = (AvatarItem) vVar.a(1);
                    Yc.b bVarA = Yc.b.a();
                    avatarItem.f19362n = false;
                    if (bVarA != null && avatarItem.f15870id.equals(avatarItem2.f15870id) && vVar.b(0) <= 2) {
                        bVarA.h4(avatarItem);
                        InterfaceC1086o interfaceC1086oA = InterfaceC1086o.a();
                        if (interfaceC1086oA != null && vVar.f8606g < 2) {
                            interfaceC1086oA.Bc();
                            break;
                        }
                    }
                }
                break;
            case 1:
                FragmentBottomAction.ie((FragmentBottomAction) this.b, (RxData.c) obj);
                break;
            case 2:
                ((Bg.o) this.b).invoke(obj);
                break;
            case 3:
                ((DualVideoModuleBase) this.b).lambda$registerRenderManager$8((Integer) obj);
                break;
            case 4:
                ((LiveModuleSubVV) this.b).lambda$setFrameAvailable$4((RxData.c) obj);
                break;
            case 5:
                Log.e(((FragmentVVGallery) this.b).TAG, X.j((Throwable) obj, new StringBuilder("initResource: ")), new Object[0]);
                break;
            case 6:
                FragmentMoreModeBase.wc((FragmentMoreModeBase) this.b, (RxData.c) obj);
                break;
            case 7:
                ((m3.n) this.b).f24041f.remove((com.android.camera.litegallery.a) obj);
                break;
            default:
                ((F0.d) this.b).accept(Ag.c.v((Throwable) obj));
                break;
        }
    }
}
