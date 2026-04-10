package A;

import com.android.camera.log.Log;
import io.reactivex.functions.Consumer;

/* JADX INFO: renamed from: A.l3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0590l3 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f335a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.module.BaseModule.stopCameraSound():void] */
    public /* synthetic */ C0590l3(int i10) {
        this.f335a = i10;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        Throwable th2 = (Throwable) obj;
        switch (this.f335a) {
            case 0:
                Log.w("MiuiCameraSound", X.j(th2, new StringBuilder("stopSound: onError ")), new Object[0]);
                break;
            default:
                Log.d("CacheImageDecoder", X.j(th2, new StringBuilder("error ")), new Object[0]);
                break;
        }
    }
}
