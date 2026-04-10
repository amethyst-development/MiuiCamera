package Rc;

import A3.C2;
import Te.a;
import com.android.camera.data.observeable.VMResource;
import com.android.camera.resource.BaseResourceItem;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment;
import com.xiaomi.camera.upgrade.UpgradeBean;
import com.xiaomi.milab.videosdk.XmsContext;
import io.reactivex.ObservableEmitter;
import io.reactivex.functions.Function;
import kotlin.jvm.internal.l;
import o5.C3090f;
import rc.RunnableC3235a;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8264a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f8264a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object p02) {
        switch (this.f8264a) {
            case 0:
                e eVar = (e) this.b;
                C3090f c3090f = eVar.f8268a.f11988k0;
                if (!c3090f.f27132p.l(new RunnableC3235a(new C2(eVar, 4)), 0L)) {
                    a.C0103a.f8632a.f();
                    XmsContext.getInstance().setPreviewRecordCallback(null, true);
                    XmsContext.getInstance().unRegisterMessageHandler();
                }
                return Boolean.TRUE;
            case 1:
                l.f(p02, "p0");
                return (UpgradeBean) ((Tb.h) this.b).invoke(p02);
            case 2:
                return ((BaseWorkspaceFragment) this.b).lambda$checkContent$8((String) p02);
            default:
                return VMResource.lambda$startAndGetDownloadDisposable$2((ObservableEmitter) this.b, (BaseResourceItem) p02);
        }
    }
}
