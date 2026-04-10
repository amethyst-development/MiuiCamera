package Hc;

import A.C0587l0;
import Te.a;
import V3.InterfaceC1086o;
import com.android.camera.log.Log;
import com.xiaomi.milab.videosdk.XmsContext;
import m3.k;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3432a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.O1.run():void, com.android.camera.litegallery.GalleryContainerManager.onStart():void] */
    public /* synthetic */ b(int i10) {
        this.f3432a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3432a) {
            case 0:
                XmsContext.getInstance().setExportCallback(null);
                Te.a aVar = a.C0103a.f8632a;
                aVar.e();
                aVar.d();
                break;
            case 1:
                InterfaceC1086o.impl().ifPresent(new C0587l0(22));
                break;
            default:
                String str = k.f24036a;
                Log.d(str, "initDrawableList", new Object[0]);
                Log.w(str, "initDrawableList context == null", new Object[0]);
                break;
        }
    }
}
