package A;

import com.android.camera.log.Log;
import io.reactivex.functions.Consumer;

/* JADX INFO: renamed from: A.p3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0610p3 implements Consumer {
    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        Log.w("MiuiCameraSound", X.j((Throwable) obj, new StringBuilder("play sound: onError: ")), new Object[0]);
    }
}
