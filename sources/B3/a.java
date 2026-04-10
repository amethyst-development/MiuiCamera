package B3;

import A.X;
import com.android.camera.log.Log;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1060a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.module.BaseModule.initializeMetaDataCallback(M extends com.android.camera.module.BaseModule):void] */
    public /* synthetic */ a(int i10) {
        this.f1060a = i10;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.f1060a) {
            case 0:
                Log.d("ASDInterceptorChain", "drop", new Object[0]);
                break;
            default:
                Log.e("DynamicModeUIHelper", X.j((Throwable) obj, new StringBuilder("showQrCode - getDismissLockScreenTask: ")), new Object[0]);
                break;
        }
    }
}
