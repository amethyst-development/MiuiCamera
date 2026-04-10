package h0;

import com.android.camera.data.observeable.VMResource;
import com.android.camera.resource.BaseResourceItem;
import f0.t0;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: h0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2669d implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22299a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.data.observeable.VMResource.startAndGetDownloadDisposable(com.android.camera.resource.BaseResourceItem, androidx.fragment.app.FragmentActivity, io.reactivex.ObservableEmitter<com.android.camera.resource.BaseResourceItem>, boolean):io.reactivex.disposables.Disposable, v3.w.g(android.hardware.camera2.CaptureResult, P5.a1$a, boolean):void] */
    public /* synthetic */ C2669d(int i10) {
        this.f22299a = i10;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.f22299a) {
            case 0:
                return VMResource.lambda$startAndGetDownloadDisposable$1((BaseResourceItem) obj);
            default:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                t0 t0Var = (t0) Z.a.i().v(t0.class);
                if (t0Var != null && t0Var.c() && iIntValue == 2000) {
                    iIntValue = t0Var.b();
                }
                return Observable.just(num).delaySubscription(iIntValue, TimeUnit.MILLISECONDS);
        }
    }
}
