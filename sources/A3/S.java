package A3;

import com.android.camera.log.Log;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class S implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f572a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.module.BaseModule.initializeMetaDataCallback(M extends com.android.camera.module.BaseModule):void] */
    public /* synthetic */ S(int i10) {
        this.f572a = i10;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.f572a) {
            case 0:
                Log.e("ConfigChangeImpl", A.X.j((Throwable) obj, new StringBuilder("checkNeedRequestBluetoothPermission: ")), new Object[0]);
                break;
            case 1:
                Log.e("ASDInterceptorChain", A.X.j((Throwable) obj, new StringBuilder("RxJava Consumer occur throwable = ")), new Object[0]);
                break;
            default:
                Log.e("VIEW_", "seekbar change too fast :" + ((Integer) obj).toString(), new Object[0]);
                break;
        }
    }
}
