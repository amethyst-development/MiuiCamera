package A;

import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import com.android.camera.features.mode.idcard.IdCardModule;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import j2.C2788b;

/* JADX INFO: renamed from: A.p2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0609p2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f365a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.Camera.f.onReceive(android.content.Context, android.content.Intent):void, com.android.camera.features.mode.idcard.IdCardModule.handleSaveFinishIfNeed(android.net.Uri, java.lang.String):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.ye():void, com.android.camera.module.AmbilightModule.e.handleMessage(android.os.Message):void, com.xiaomi.mimoji.common.module.f.run():void, s4.i.tryRemoveCountDownMessage():void] */
    public /* synthetic */ RunnableC0609p2(int i10) {
        this.f365a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 29;
        switch (this.f365a) {
            case 0:
                l4.C.g(Global.getApplication());
                break;
            case 1:
                int i11 = FragmentBottomAction.f13776r0;
                InterfaceC1065d0.impl().ifPresent(new E(i10));
                break;
            case 2:
                V3.e1.impl().ifPresent(new Vc.a(13));
                break;
            case 3:
                InterfaceC1086o.impl().ifPresent(new Vc.a(10));
                break;
            case 4:
                Log.d("TimerBurstManager", "run: hide delay number in main thread", new Object[0]);
                V3.b1.impl().ifPresent(new a2.d(i10));
                InterfaceC1087o0.impl().ifPresent(new C2788b(2));
                break;
            default:
                IdCardModule.lambda$handleSaveFinishIfNeed$6();
                break;
        }
    }
}
