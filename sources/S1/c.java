package S1;

import A.X;
import com.android.camera.fragment.settings.CameraCommonPreferenceFragment;
import com.android.camera.log.Log;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8371a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [G3.a.d1(int, boolean, android.view.View):void] */
    public /* synthetic */ c(int i10) {
        this.f8371a = i10;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        Throwable th2 = (Throwable) obj;
        switch (this.f8371a) {
            case 0:
                Log.e("WatermarkAdapter", X.j(th2, new StringBuilder("requestLocation: ")), new Object[0]);
                break;
            default:
                int i10 = CameraCommonPreferenceFragment.f14565i0;
                Log.e("CameraPreferenceFragment", X.j(th2, new StringBuilder("onPreferenceChange: ")), new Object[0]);
                break;
        }
    }
}
