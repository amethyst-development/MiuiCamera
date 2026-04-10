package F0;

import A.X;
import W2.c;
import com.android.camera.fragment.settings.CameraCamcorderPreferenceFragment;
import com.android.camera.log.Log;
import com.miui.mediaeditor.apiservice.exception.ApiException;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2527a;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.f2527a) {
            case 0:
                break;
            case 1:
                ApiException apiException = (ApiException) obj;
                l.c(apiException);
                Log.e("DialogFontMenu", "onRequestFailed: ", apiException);
                Log.e("MarketFontRequestManager", "request error, reason: " + apiException.getMsg(), apiException);
                break;
            default:
                int i10 = CameraCamcorderPreferenceFragment.f14560e0;
                Log.e("CameraPreferenceFragment", X.j((Throwable) obj, new StringBuilder("checkNeedRequestBluetoothPermission: ")), new Object[0]);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [W2.c.f():void] */
    public /* synthetic */ d(c.a aVar) {
        this.f2527a = 1;
    }
}
