package F3;

import ca.HandlerThreadC1434a;
import com.android.camera.log.Log;
import io.reactivex.Observable;
import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Function {
    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        Log.d("Camera2OpenManager", "Exception occurs in camera open or close: " + ((Throwable) obj), new Object[0]);
        if (!ca.d.d().f11754a.getLooper().getQueue().isPolling()) {
            Log.d("Camera2OpenManager", "CameraHandlerThread is being stuck...", new Object[0]);
        }
        for (HandlerThreadC1434a.C0197a c0197a : ca.d.c().b()) {
            if (c0197a != null) {
                Log.d("Camera2OpenManager", "open camera timeout cookie.mIsOpening false", new Object[0]);
                c0197a.f11747a = false;
            }
        }
        return Observable.just(new m(236, null));
    }
}
